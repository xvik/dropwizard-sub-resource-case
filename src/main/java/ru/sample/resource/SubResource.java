package ru.sample.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

/**
 * @author Vyacheslav Rusakov
 * @since 01.10.2025
 */
@Path("/sub/")
public class SubResource {

    @GET
    @Path("/ok")
    public String get() {
        return "ok";
    }
}
