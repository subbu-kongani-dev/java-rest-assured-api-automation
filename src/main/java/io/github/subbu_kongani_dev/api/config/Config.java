package io.github.subbu_kongani_dev.api.config;

// Java IO imports
import java.io.IOException;
import java.io.InputStream;

// Java utility imports
import java.util.Properties;

public final class Config {

    // ============================================
    // 1. PROPERTIES OBJECT
    // ============================================

    private static final Properties PROPERTIES = new Properties();

    // ============================================
    // 2. STATIC BLOCK - LOAD CONFIGURATION
    // ============================================

    static {
        try (InputStream inputStream = Config.class.getClassLoader()
            .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new IllegalStateException("config.properties file not found in classpath");
            }

            PROPERTIES.load(inputStream);
        } catch (IOException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    // ==============================================
    // 3. PRIVATE CONSTRUCTOR
    // ==============================================

    private Config() {
        // Prevent object creation
    }

    // ===============================================
    // 4. GENERIC CONFIGURATION READER
    // ===============================================

    private static String getProperty(
        String propertyKey,
        String environmentVariable,
        String defaultValue) {

        // Priority 1: JVM System Property
        String systemValue = System.getProperty(propertyKey);

        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }

        // Priority 2: Environment Variable
        String environmentValue = System.getenv(environmentVariable);

        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue.trim();
        }

        // Priority 3: config.properties
        String propertyValue = PROPERTIES.getProperty(propertyKey);

        if (propertyValue != null && !propertyValue.isBlank()) {
            return propertyValue.trim();
        }

        // Priority 4: Default Value
        return defaultValue;

    }

    // ==========================================
    // 5. ENVIRONMENT CONFIGURTION
    // ==========================================

    public static String getEnvironment() {

        return getProperty(
            "environment",
            "ENVIRONMENT",
            "qa");
    }

    // ===========================================
    // 6. BASE URL
    // ===========================================

    public static String getBaseUrl() {

        return getProperty(
            "base.url",
            "BASE_URL",
            "https://restful-booker.herokuapp.com");
    }

    // =============================================
    // 7. API CREDENTIALS
    // =============================================

    public static String getUsername() {

        return getProperty(
            "api.username",
            "API_USERNAME",
            "admin");
    }

    public static String getPassword() {

        return getProperty(
            "api.password",
            "API_PASSWORD",
            "password123");
    }

    // ==============================================
    // 8. REQUEST CONTENT TYPE
    // ==============================================

    public static String getContentType() {

        return getProperty(
            "content.type",
            "CONTENT_TYPE",
            "applicaation/json");
    }

    // ===============================================
    // 9. RESPONSE ACCEPT TYPE
    // ===============================================

    public static String getAcceptType() {

        return getProperty(
            "accept.type",
            "ACCEPT_TYPE",
            "application/json");
    }

    // ===============================================
    // 10. CONTENT TIMEOUT
    // ===============================================

    public static int getConnectionTimeout() {

        String timeout = getProperty(
            "connection.timeout",
            "CONNECTION_TIMEOUT",
            "10000");

        return Integer.parseInt(timeout);
    }

    // ===============================================
    // 11. RESPONSE TIMEOUT
    // ===============================================

    public static int getResponseTimeout() {

        String timeout = getProperty(
            "response.timeout",
            "RESPONSE_TIMEOUT",
            "15000");

        return Integer.parseInt(timeout);
    }

}
