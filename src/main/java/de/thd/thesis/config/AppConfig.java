package de.thd.thesis.config; // the folder address of this file, which is src/main/java/de/thd/thesis/config

import java.util.List; 
import java.util.Map; // import list and map to store collections of objects data

/** Everything the framework needs to know about one application under test.  */
public record AppConfig(    //small class that only contains data, no methods. It is immutable and final by default.
        String name,
        ComposeConfig compose,  // how to strt the app with Docker Compose and where its API is
        AuthConfig auth,
        List<ResourceConfig> resources) {  // which API resources to test ?

    /** starting the app with Docker Compose and where its API is. */
    public record ComposeConfig(
            List<String> files,
            String apiService,
            int apiPort,
            String readinessPath) {}

    /** log in. */
    public record AuthConfig(
            String type,
            String loginPath,
            String tokenField,
            Map<String, UserCredentials> users) {}

    /** One test user. */
    public record UserCredentials(String username, String password) {}

    /** One API resource to test, e.g. catalog items. */
    public record ResourceConfig(String name, String path, String listField) {}
}