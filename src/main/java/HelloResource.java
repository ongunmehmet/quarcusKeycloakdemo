import io.quarkus.security.Authenticated;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/hello")
public class HelloResource {

    @GET
    @RolesAllowed("admin")
    @Path("/admin")
    public String admin() {
        return "admin merhaba";
    }

    @GET
    @RolesAllowed("user")
    @Path("/user")
    public String user() {
        return "user merhaba";
    }

    @GET
    public String publicHello() {
        return "public endpoint";
    }

    @GET
    @Path("/secure")
    @Authenticated
    public String secureHello() {
        return "secured endpoint works";
    }
}
