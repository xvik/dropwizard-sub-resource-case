# Dropwizard resources logging case reproducer

Sub resources are logged incorrectly: dropwizard count sub resource @Path,
but jersey ignores it.

So if sub resource would be like this:

```java
@Path("/sub/")
public class SubResource {
```

And the main resource is:

```java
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
```

Then logs will show:

```
INFO  [2025-10-01 11:04:46,564] io.dropwizard.jersey.DropwizardResourceConfig: The following paths were found for the configured resources:

    GET     /class/sub/ok (ru.sample.resource.SubResource)
    GET     /instance/sub/ok (ru.sample.resource.SubResource)
```

When real calls:

http://localhost:8080/instance/sub/ok  - 404
http://localhost:8080/class/sub/ok  - 404

http://localhost:8080/instance/ok  - 200
http://localhost:8080/class/ok  - 200



