package ru.sample.resource;

import jakarta.ws.rs.Path;

/**
 * @author Vyacheslav Rusakov
 * @since 01.10.2025
 */
@Path("/")
public class Resource {

    @Path("/instance/")
    public SubResource byInstance() {
        return new SubResource();
    }

    @Path("/class/")
    public Class<SubResource> byClass() {
        return SubResource.class;
    }
}
