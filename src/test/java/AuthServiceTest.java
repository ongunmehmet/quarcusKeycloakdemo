
import client.KeycloakTokenClient;
import dto.TokenResponse;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@QuarkusTest
public class AuthResourceTest {
    @InjectMock
    @RestClient
    KeycloakTokenClient keycloakClient;

    @Test
    void login_success() {
        TokenResponse mockResponse = new TokenResponse();
        mockResponse.setAccessToken("fake-jwt");

        Mockito.when(
                keycloakClient.login(
                        any(), any(), any(), any(), any()
                )
        ).thenReturn(mockResponse);

        given()
                .contentType(ContentType.JSON)
                .body("""
            {
              "username": "admin",
              "password": "1234"
            }
          """)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue());
    }
}
