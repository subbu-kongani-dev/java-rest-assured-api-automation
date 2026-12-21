package io.github.subbu_kongani_dev.api.spec;

// Rest Assured imports
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.specification.RequestSpecification;

// Project configuration
import io.github.subbu_kongani_dev.api.config.Config;

public final class RequestSpecFactory {

    // Prevent object creation
    private RequestSpecFactory() {

    }

    /**
     * Creates the common request specification used by API clients.
     * 
     * @return reusable RequestSpecification
     */
    public static RequestSpecification getRequestSpec() {

        // Configure HTTP connection and response timeouts
        HttpClientConfig httpClientConfig = HttpClientConfig.httpClientConfig()
            .setParam(
                "http.connection.timeout",
                Config.getConnectionTimeout())
            .setParam(
                "http.socket.timeout",
                Config.getResponseTimeout());

        // Configure Rest Assured logging
        RestAssuredConfig restAssuredConfig = RestAssuredConfig.config()
            .httpClient(
                httpClientConfig)
            .logConfig(
                LogConfig.logConfig()
                    .enableLoggingOfRequestAndResponseIfValidationFails());

        // Build the reusable request specification
        return new RequestSpecBuilder().setBaseUri(
            Config.getBaseUrl())
            .setContentType(
                Config.getContentType())
            .setAccept(
                Config.getAcceptType())
            .addHeader(
                "User-Agent",
                "Java-RestAssured-API-Automation")
            .setConfig(
                restAssuredConfig)
            .build();

    }

}
