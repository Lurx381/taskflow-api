package org.acme.resource;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.dto.TaskDTO;
import org.acme.entity.Project;
import org.acme.entity.Task;
import org.jboss.resteasy.reactive.RestResponse;

import java.util.List;

@Path("/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class TaskResource {
    @GET
    public Uni<List<Task>> getTasks() {
        return Task.listAll(Sort.by("id"));
    }

    @GET
    @Path("{id}")
    public Uni<Task> getTaskById(@QueryParam("id") String id) {
        return Task.findById(id);
    }

    @POST
    public Uni<RestResponse<Task>> createTask(TaskDTO taskDTO) {
        return Project.findById(taskDTO.projectId)
                .onItem().ifNull().failWith(() -> new WebApplicationException("Project not found", 404))
                .flatMap(project -> {
                    Task task = new Task();
                    task.name = taskDTO.name;
                    task.description = taskDTO.description;
                    task.status = taskDTO.status;
                    task.deadline = taskDTO.deadline;
                    task.project = (Project) project;

                    return Panache.withTransaction(task::persist)
                            .replaceWith(RestResponse.status(RestResponse.Status.CREATED, task));
                });
    }

    @DELETE
    @Path("{id}")
    public Uni<RestResponse<Void>> deleteTaskById(@PathParam("id") Long id) {
        return Task.findById(id)
                .onItem().ifNull().failWith(() -> new WebApplicationException("Task not found", 404))
                .flatMap(task -> Panache.withTransaction(task::delete))
                .replaceWith(RestResponse.noContent());
    }
}
