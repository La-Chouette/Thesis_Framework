package de.thd.thesis;

import de.thd.thesis.config.AppConfig;
import de.thd.thesis.config.ConfigLoader;

import java.nio.file.Path; // this is java tool for file path handling  

/** Create one shared app's config for all framework tests. */
abstract class FrameworkTestBase {   
    // The abstract keyword is used to create an abstract class.
    // An abstract class is a class that cannot be instantiated on its own, but can be extended by other classes.
    // Other tests can extend this class to inherit its functionality and configuration.

    static final AppConfig CONFIG = ConfigLoader.load(
            Path.of("apps", System.getProperty("app", "eshoponweb"), "config.yaml")); // result will be like Path.of("apps", "eshoponweb", "config.yaml")
}