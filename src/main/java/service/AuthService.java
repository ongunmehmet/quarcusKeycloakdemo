package service;

import client.KeycloakAdminClient;
import client.KeycloakTokenClient;
import dto.CredentialDto;
import dto.LoginRequest;
import dto.RegisterRequest;
import dto.TokenResponse;
import dto.UserRepresentationDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;


import java.util.List;

@ApplicationScoped
public class AuthService {
    @ConfigProperty(name = "keycloak.client-id")
    String clientId;

    @ConfigProperty(name = "keycloak.client-secret")
    String clientSecret;

    @ConfigProperty(name = "keycloak.admin-client-id")
    String clientAdminId;

    @ConfigProperty(name = "keycloak.admin-client-secret")
    String clientAdminSecret;


    @ConfigProperty(name = "keycloak.realm")
    String realm;

    @Inject
    @RestClient
    KeycloakTokenClient keycloakClient;

    @Inject
    @RestClient
    KeycloakAdminClient adminClient;

    public TokenResponse login(LoginRequest request) {

        return keycloakClient.token(
                "password",
                clientId,
                clientSecret,
                request.username,
                request.password
        );
    }
    public void register(RegisterRequest req) {


        TokenResponse adminToken = keycloakClient.token(
                "client_credentials",
                clientAdminId,
                clientAdminSecret,
                null,
                null
        );

        UserRepresentationDto user = new UserRepresentationDto();
        user.username = req.getUsername();
        user.email = req.getEmail();
        user.enabled = true;
        user.emailVerified = true;
        user.credentials = List.of(new CredentialDto(req.getPassword()));


        adminClient.createUser(
                realm,
                user,
                "Bearer " + adminToken.getAccessToken()
        );
    }
}
