package org.acme.resource;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.entity.Project;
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

    @POST
    public Uni<RestResponse<Project>> createProject(Project project) {
        return Panache.withTransaction(project::persist).replaceWith(RestResponse.status(RestResponse.Status.CREATED, project));
    }
}
