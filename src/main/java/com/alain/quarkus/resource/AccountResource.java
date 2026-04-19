package com.alain.quarkus.resource;

import com.alain.quarkus.model.Account;
import com.alain.quarkus.model.dto.CreateAccountRequest;
import com.alain.quarkus.service.AccountService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.util.List;

@Path("/accounts")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AccountResource {

    @Inject
    AccountService accountService;

    @POST
    public Response createAccount(CreateAccountRequest request){

        if (request.userId == null) {
            throw new BadRequestException("userId is required");
        }

        Account savedAccount = accountService.createAccount(request.userId);

        return Response.created(
                        UriBuilder.fromPath("/accounts/" + savedAccount.id).build()
                ).entity(savedAccount)
                .build();
    }

    @GET
    @Path("/user/{userId}")
    public List<Account> getAccountsByUserId(@PathParam("userId") Long userId){
        return accountService.getAccountsByUser(userId);
    }
}