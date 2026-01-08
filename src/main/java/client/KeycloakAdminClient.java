package client;

import dto.RoleRepresentationDto;
import dto.UserRepresentationDto;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/admin/realms/{realm}")
@RegisterRestClient(configKey = "keycloak-admin-api")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface KeycloakAdminClient {

    @POST
    @Path("/users")
    Response createUser(
            @PathParam("realm") String realm,
            UserRepresentationDto user,
            @HeaderParam("Authorization") String bearerToken
    );

    @GET
    @Path("/users")
    List<UserRepresentationDto> findByUsername(
            @PathParam("realm") String realm,
            @QueryParam("username") String username,
            @HeaderParam("Authorization") String auth
    );

    @GET
    @Path("/roles/{roleName}")
    RoleRepresentationDto getRealmRole(
            @PathParam("realm") String realm,
            @PathParam("roleName") String roleName,
            @HeaderParam("Authorization") String auth
    );

    @POST
    @Path("/users/{userId}/role-mappings/realm")
    void assignRealmRole(
            @PathParam("realm") String realm,
            @PathParam("userId") String userId,
            List<RoleRepresentationDto> roles,
            @HeaderParam("Authorization") String auth
    );
}