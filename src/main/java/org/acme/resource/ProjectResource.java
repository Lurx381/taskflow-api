package org.acme.resource;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.dto.ProjectDTO;
import org.acme.entity.Project;
import org.acme.entity.Task;
import org.acme.entity.User;
import org.jboss.resteasy.reactive.RestResponse;

import java.util.List;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class ProjectResource {
    @GET
    public Uni<List<Project>> getProjects() {
        return Project.listAll(Sort.by("name"));
    }

    @GET
    @Path("{id}")
    public Uni<Project> getProjectById(@QueryParam("id") Long id) {
        return Project.findById(id);
    }

    @GET
    @Path("{id}/tasks")
    public Uni<List<Task>> getProjectTasks(@PathParam("id") Long id) {
        return Project.findById(id)
                .onItem().ifNull().failWith(() -> new WebApplicationException("Project not found", 404))
                .flatMap(project -> Task.list("project = ?1", Sort.by("name"), project));
    }

    @POST
    public Uni<RestResponse<Project>> createProject(ProjectDTO projectDTO) {
        return User.findById(projectDTO.ownerId)
                .onItem().ifNull().failWith(() -> new WebApplicationException("Owner not found", 404))
                .flatMap(owner -> {
                    Project project = new Project();
                    project.name = projectDTO.name;
                    project.owner = (User) owner;

                    return Panache.withTransaction(project::persist)
                            .replaceWith(RestResponse.status(RestResponse.Status.CREATED, project));
                });
    }

    @DELETE
    @Path("{id}")
    public Uni<RestResponse<Void>> deleteProject(@PathParam("id") Long id) {
        return Project.findById(id)
                .onItem().ifNull().failWith(() -> new WebApplicationException("Project not found", 404))
                .flatMap(project -> Panache.withTransaction(project::delete))
                .replaceWith(RestResponse.notFound());
    }
}
