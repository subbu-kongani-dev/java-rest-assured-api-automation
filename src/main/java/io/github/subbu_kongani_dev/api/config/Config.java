
package io.github.subbu_kongani_dev.api.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Centralized configuration manager for the API automation framework.
 *
 * <p>This class loads application configuration from the
 * {@code config.properties} file available on the classpath.</p>
 *
 * <p>Configuration values can be overridden using JVM system properties
 * or environment variables. The resolution order is:</p>
 *
 * <ol>
 *     <li>JVM system property</li>
 *     <li>Environment variable</li>
 *     <li>config.properties value</li>
 *     <li>Default value</li>
 * </ol>
 *
 * <p>This class provides centralized access to environment settings,
 * API credentials, request headers, and HTTP timeout configurations.</p>
 *
 * <p>This is a utility class and cannot be instantiated.</p>
 */
public final class Config {

    private static final String CONFIG_FILE = "config.properties";

    private static final Properties PROPERTIES = new Properties();

    /**
     * Private constructor to prevent instantiation.
     */
    private Config() {
        throw new UnsupportedOperationException(
            "Config is a utility class and cannot be instantiated");
    }

    /*
     * Static initialization loads configuration once when the class
     * is first accessed.
     */
    static {
        loadProperties();
    }

    /**
     * Loads configuration properties from the classpath.
     *
     * @throws ExceptionInInitializerError if the configuration file
     *                                     cannot be found or loaded
     */
    private static void loadProperties() {
        try (InputStream inputStream = Config.class.getClassLoader()
            .getResourceAsStream(CONFIG_FILE)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                    "Configuration file not found: " + CONFIG_FILE);
            }

            PROPERTIES.load(inputStream);

        } catch (IOException exception) {
            throw new ExceptionInInitializerError(exception);
        } catch (IllegalStateException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    /**
     * Resolves a configuration value using the framework's
     * configuration precedence.
     *
     * <p>Resolution order:</p>
     * <ol>
     *     <li>JVM system property</li>
     *     <li>Environment variable</li>
     *     <li>Configuration file</li>
     *     <li>Provided default value</li>
     * </ol>
     *
     * @param propertyKey       key defined in config.properties
     * @param environmentVariable corresponding environment variable name
     * @param defaultValue      fallback value when no configuration exists
     * @return resolved configuration value
     */
    private static String getProperty(
        String propertyKey,
        String environmentVariable,
        String defaultValue) {

        String value = System.getProperty(propertyKey);

        if (value != null && !value.isBlank()) {
            return value.trim();
        }

        value = System.getenv(environmentVariable);

        if (value != null && !value.isBlank()) {
            return value.trim();
        }

        value = PROPERTIES.getProperty(propertyKey);

        if (value != null && !value.isBlank()) {
            return value.trim();
        }

        return defaultValue;
    }

    /**
     * Returns the configured execution environment.
     *
     * @return environment name, such as qa or staging
     */
    public static String getEnvironment() {
        return getProperty("environment", "ENVIRONMENT", "qa");
    }

    /**
     * Returns the base URL of the API under test.
     *
     * @return configured API base URL
     */
    public static String getBaseUrl() {
        return getProperty(
            "base.url",
            "BASE_URL",
            "https://restful-booker.herokuapp.com");
    }

    /**
     * Returns the API authentication username.
     *
     * @return configured API username
     */
    public static String getUsername() {
        return getProperty("api.username", "API_USERNAME", "admin");
    }

    /**
     * Returns the API authentication password.
     *
     * @return configured API password
     */
    public static String getPassword() {
        return getProperty("api.password", "API_PASSWORD", "password123");
    }

    /**
     * Returns the configured HTTP request content type.
     *
     * @return HTTP content type
     */
    public static String getContentType() {
        return getProperty(
            "content.type",
            "CONTENT_TYPE",
            "application/json");
    }

    /**
     * Returns the configured HTTP response accept type.
     *
     * @return HTTP accept header value
     */
    public static String getAcceptType() {
        return getProperty(
            "accept.type",
            "ACCEPT_TYPE",
            "application/json");
    }

    /**
     * Returns the HTTP connection timeout.
     *
     * @return connection timeout in milliseconds
     * @throws IllegalArgumentException if the configured value is not
     *                                  a valid positive integer
     */
    public static int getConnectionTimeout() {
        return getPositiveIntegerProperty(
            "connection.timeout",
            "CONNECTION_TIMEOUT",
            10000);
    }

    /**
     * Returns the HTTP response timeout.
     *
     * @return response timeout in milliseconds
     * @throws IllegalArgumentException if the configured value is not
     *                                  a valid positive integer
     */
    public static int getResponseTimeout() {
        return getPositiveIntegerProperty(
            "response.timeout",
            "RESPONSE_TIMEOUT",
            15000);
    }

    /**
     * Resolves and validates a positive integer configuration property.
     *
     * @param propertyKey        key defined in config.properties
     * @param environmentVariable corresponding environment variable name
     * @param defaultValue       fallback timeout value
     * @return validated positive integer value
     * @throws IllegalArgumentException if the value is not a valid
     *                                  positive integer
     */
    private static int getPositiveIntegerProperty(
        String propertyKey,
        String environmentVariable,
        int defaultValue) {

        String value = getProperty(
            propertyKey,
            environmentVariable,
            String.valueOf(defaultValue));

        try {
            int parsedValue = Integer.parseInt(value);

            if (parsedValue <= 0) {
                throw new IllegalArgumentException(
                    "Configuration property '" + propertyKey
                            + "' must be greater than zero. Provided value: "
                            + value);
            }

            return parsedValue;

        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                "Configuration property '" + propertyKey
                        + "' must be a valid integer. Provided value: "
                        + value,
                exception);
        }
    }
}
