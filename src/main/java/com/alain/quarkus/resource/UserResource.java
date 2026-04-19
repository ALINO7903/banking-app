package com.alain.quarkus.resource;

import com.alain.quarkus.model.User;
import com.alain.quarkus.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.util.List;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    @POST
    public Response createUser(User user){
        User saved = userService.createUser(user);

        return Response
                .created(UriBuilder.fromPath("/users/" + saved.id).build())
                .entity(saved)
                .build();
    }

    @GET
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GET
    @Path("/{id}")
    public User findUserById(@PathParam("id") Long userId){
        return userService.getUserById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }
}