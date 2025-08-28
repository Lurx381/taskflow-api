package org.acme.resource;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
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
    public Uni<RestResponse<Task>> createTask(Task task) {
        return Panache.withTransaction(task::persist).replaceWith(RestResponse.status(RestResponse.Status.CREATED, task));
    }
}
