
package io.github.subbu_kongani_dev.api.spec;

import io.github.subbu_kongani_dev.api.config.Config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.specification.RequestSpecification;

/**
 * Factory responsible for creating reusable Rest Assured request
 * specifications for API requests.
 *
 * <p>This class centralizes common HTTP request configuration,
 * including the base URI, content type, accept header, user agent,
 * connection timeout, response timeout, and conditional logging.</p>
 *
 * <p>API clients can reuse the generated request specification
 * to maintain consistent request behavior across the framework.</p>
 *
 * <p>This is a utility class and cannot be instantiated.</p>
 */
public final class RequestSpecFactory {

    /**
     * Private constructor to prevent instantiation.
     */
    private RequestSpecFactory() {
        throw new UnsupportedOperationException(
            "RequestSpecFactory is a utility class and cannot be instantiated");
    }

    /**
     * Creates a reusable Rest Assured request specification.
     *
     * <p>The specification includes:</p>
     * <ul>
     *     <li>Configured API base URL</li>
     *     <li>Common HTTP headers</li>
     *     <li>HTTP connection and response timeouts</li>
     *     <li>Request and response logging when validation fails</li>
     * </ul>
     *
     * @return configured Rest Assured request specification
     */
    public static RequestSpecification getRequestSpec() {

        HttpClientConfig httpClientConfig = HttpClientConfig.httpClientConfig()
            .setParam(
                "http.connection.timeout",
                Config.getConnectionTimeout())
            .setParam(
                "http.socket.timeout",
                Config.getResponseTimeout());

        RestAssuredConfig restAssuredConfig = RestAssuredConfig.config()
            .httpClient(httpClientConfig)
            .logConfig(
                io.restassured.config.LogConfig.logConfig()
                    .enableLoggingOfRequestAndResponseIfValidationFails());

        return new RequestSpecBuilder()
            .setBaseUri(Config.getBaseUrl())
            .setContentType(Config.getContentType())
            .setAccept(Config.getAcceptType())
            .addHeader("User-Agent", "Java-RestAssured-API-Automation")
            .setConfig(restAssuredConfig)
            .build();
    }
}
