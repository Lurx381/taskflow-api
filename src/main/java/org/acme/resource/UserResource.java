package org.acme.resource;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.entity.User;
import org.jboss.resteasy.reactive.RestResponse;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class UserResource {

    @GET
    public Uni<List<User>> getUsers() {
        return User.listAll(Sort.by("id"));
    }

    @GET
    @Path("{id}")
    public Uni<User> getUserById(@PathParam("id") Long id) {
        return User.findById(id);
    }

    @POST
    public Uni<RestResponse<User>> createUser(User user) {
        return Panache.withTransaction(user::persist).replaceWith(RestResponse.status(RestResponse.Status.CREATED, user));
    }
}
