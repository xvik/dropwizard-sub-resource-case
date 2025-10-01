package ru.sample;

import io.dropwizard.core.Configuration;
import io.dropwizard.testing.junit5.DropwizardAppExtension;
import io.dropwizard.testing.junit5.DropwizardExtensionsSupport;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

/**
 * @author Vyacheslav Rusakov
 * @since 01.10.2025
 */
@ExtendWith(DropwizardExtensionsSupport.class)
public class SubResourceTest {
    private static DropwizardAppExtension<Configuration> EXT = new DropwizardAppExtension<>(App.class);


    @Test
    void testSubResourceCall() {
        Client client = EXT.client();

        Response response = client.target(
                        String.format("http://localhost:%d/instance/ok", EXT.getLocalPort()))
                .request()
                .get();
        Assertions.assertEquals(200, response.getStatus());

        response = client.target(
                        String.format("http://localhost:%d/class/ok", EXT.getLocalPort()))
                .request()
                .get();
        Assertions.assertEquals(200, response.getStatus());
    }

    @Test
    void testSubResourcePathIgnored() {
        Client client = EXT.client();

        Response response = client.target(
                        String.format("http://localhost:%d/instance/sub/ok", EXT.getLocalPort()))
                .request()
                .get();
        Assertions.assertEquals(404, response.getStatus());

        response = client.target(
                        String.format("http://localhost:%d/class/sub/ok", EXT.getLocalPort()))
                .request()
                .get();
        Assertions.assertEquals(404, response.getStatus());
    }
}
