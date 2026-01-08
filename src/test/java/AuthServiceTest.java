import client.KeycloakAdminClient;
import client.KeycloakTokenClient;
import dto.RegisterRequest;
import dto.TokenResponse;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;

import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;

import service.AuthService;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@QuarkusTest
class AuthServiceTest {

    @Inject
    AuthService authService;

    @InjectMock
    @RestClient
    KeycloakTokenClient tokenClient;

    @InjectMock
    @RestClient
    KeycloakAdminClient adminClient;

    @Test
    void register_success() {
        // given - admin token
        TokenResponse adminToken = new TokenResponse();
        adminToken.setAccessToken("admin-token");

        when(tokenClient.token(
                eq("client_credentials"),
                any(),
                any(),
                isNull(),
                isNull()
        )).thenReturn(adminToken);

        when(adminClient.createUser(
                any(),
                any(),
                eq("Bearer admin-token")
        )).thenReturn(Response.status(201).build());

        RegisterRequest request =
                new RegisterRequest("mehmet", "mehmet@gmal.com","1234");

        // when
        authService.register(request);

        // then
        verify(tokenClient).token(
                eq("client_credentials"),
                any(),
                any(),
                isNull(),
                isNull()
        );

        verify(adminClient).createUser(
                any(),
                any(),
                eq("Bearer admin-token")
        );
    }
}