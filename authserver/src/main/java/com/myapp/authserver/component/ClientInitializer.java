package com.myapp.authserver.component;

import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Component;

@Component
public class ClientInitializer implements CommandLineRunner {

    private final RegisteredClientRepository repository;

    public ClientInitializer(RegisteredClientRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.findByClientId("demo-client") == null) {
            RegisteredClient client = RegisteredClient.withId(UUID.randomUUID().toString())
                    .clientId("demo-client")
                    .clientSecret("{noop}demo-secret")
                    .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                    .scope("read")
                    .clientName("Demo Client")
                    .clientSecretExpiresAt(null)
                    .build();

            repository.save(client);
        }
    }
    
    
}
