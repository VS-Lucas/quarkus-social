package io.github.vslucas.quarkussocial.rest;

import io.github.vslucas.quarkussocial.rest.dto.user.CreateUserRequest;
import io.github.vslucas.quarkussocial.rest.dto.user.UserResponse;
import io.github.vslucas.quarkussocial.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    @POST
    public Response createUser( CreateUserRequest createUserRequest) {
        UserResponse response = userService.createUser(createUserRequest);

        return Response.status(Response.Status.CREATED)
                .entity(response)
                .build();
    }

    @GET
    public Response findAllUsers() {
        List<UserResponse> response = userService.findAllUsers();

        return Response.ok()
                .entity(response)
                .build();
    }
}
