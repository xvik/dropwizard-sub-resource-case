package ru.sample;

import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Environment;
import ru.sample.resource.Resource;

/**
 * @author Vyacheslav Rusakov
 * @since 01.10.2025
 */
public class App extends Application<Configuration> {

    public static void main(String[] args) throws Exception {
        new App().run(args);
    }

    @Override
    public void run(Configuration configuration, Environment environment) throws Exception {
        environment.jersey().register(Resource.class);
    }
}
