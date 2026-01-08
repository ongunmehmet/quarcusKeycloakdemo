
import dto.LoginRequest;
import dto.RegisterRequest;
import dto.TokenResponse;
import io.quarkus.security.Authenticated;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.inject.Inject;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import jakarta.ws.rs.core.SecurityContext;
import service.AuthService;

import java.util.HashMap;
import java.util.Map;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    SecurityIdentity identity;

    @Inject
    AuthService authService;

    @GET
    public String hello() {
        return "Auth service is running";
    }

    @POST
    @Path("/register")
    public Response register(RegisterRequest request) {
        authService.register(request);
        return Response.status(Response.Status.CREATED).build();
    }

    @POST
    @Path("/login")
    public TokenResponse login(LoginRequest request) {

        return authService.login(request);
    }

    @GET
    @Path("/debug")
    @Authenticated
    public Map<String, Object> debug(@Context SecurityContext ctx) {
        Map<String, Object> map = new HashMap<>();
        map.put("principal", ctx.getUserPrincipal().getName());
        map.put("isUser", ctx.isUserInRole("user"));
        map.put("isAdmin", ctx.isUserInRole("admin"));
        return map;
    }
}
