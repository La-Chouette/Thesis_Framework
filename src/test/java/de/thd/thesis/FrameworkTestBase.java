package de.thd.thesis;

import de.thd.thesis.config.AppConfig; 
import de.thd.thesis.config.ConfigLoader; 
import java.nio.file.Path; // this is java tool for file path handling  

import org.testcontainers.containers.ComposeContainer; // to start a docker compose setup 
import org.testcontainers.containers.wait.strategy.Wait; // to wait for the app to be ready before running tests
import org.testcontainers.junit.jupiter.Container;          // to start and stop containers automatically before and after tests
import org.testcontainers.junit.jupiter.Testcontainers;     // to enable the use of Testcontainers in JUnit 5 tests

import java.io.File;  //
import java.time.Duration;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

import io.restassured.http.ContentType;
import java.util.Map;
import static io.restassured.RestAssured.given;

@Testcontainers(disabledWithoutDocker = true)  // Turns on automatic start and stop of containers; skips the tests if Docker isn't running

/** Create one shared app's config for all framework tests. */
abstract class FrameworkTestBase {   //  this means it has no tests itself, other test classes will build on it 
    // The abstract keyword is used to create an abstract class.
    // An abstract class is a class that cannot be instantiated on its own, but can be extended by other classes.
    // Other tests can extend this class to inherit its functionality and configuration.

    static final AppConfig CONFIG = ConfigLoader.load( // load the config.yaml file of the app under test
            Path.of("apps", System.getProperty("app", "eshoponweb"), "config.yaml")); // result will be like Path.of("apps", "eshoponweb", "config.yaml")

            @Container  //start this container before any tests run and stop it after all tests have finished
    static final ComposeContainer APP = createApp(CONFIG);

    static ComposeContainer createApp(AppConfig config) { 
        AppConfig.ComposeConfig c = config.compose();
        File[] composeFiles = c.files().stream().map(File::new).toArray(File[]::new);

        return new ComposeContainer(composeFiles)
                .withLocalCompose(true)
                .withExposedService(c.apiService(), c.apiPort(),
                        Wait.forHttp(c.readinessPath())
                                .forStatusCode(200)
                                .withStartupTimeout(Duration.ofMinutes(5)));
    }

    @BeforeAll  // this method will be run once before any tests are run
    static void connectToApi() {
        AppConfig.ComposeConfig c = CONFIG.compose();
        String host = APP.getServiceHost(c.apiService(), c.apiPort());
        int port = APP.getServicePort(c.apiService(), c.apiPort());
        RestAssured.baseURI = "http://" + host + ":" + port;
        System.out.println("API under test: " + RestAssured.baseURI);
    }
}