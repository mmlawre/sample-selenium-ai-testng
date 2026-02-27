package core; // Declares this class is in the "core" package (shared/common code).

import java.io.IOException;      // Used for handling file-reading related exceptions.
import java.io.InputStream;      // Represents an input stream (reading bytes) from a file/resource.
import java.util.Properties;     // A built-in Java class for key=value configuration files.

public class Config {

    // We store all config values (key=value pairs) in a Properties object.
    // "static final" means:
    // - static: one shared copy for the whole test run
    // - final: we won't reassign the "props" variable
    private static final Properties props = new Properties();

    // A "static block" runs once automatically when the class is first loaded.
    // We use it so config is loaded one time, early, and all tests can use it.
    static {
        // try-with-resources automatically closes the InputStream when done,
        // preventing resource leaks.
        try (InputStream input = Config.class
                .getClassLoader()                     // Gets the class loader (used to load resources)
                .getResourceAsStream("config.properties")) { // Looks for config.properties on the classpath

            // If the file isn't found, input will be null.
            // We fail fast with a clear message (better than mysterious null pointers later).
            if (input == null) {
                throw new RuntimeException("config.properties not found in src/test/resources");
            }

            // Load all key=value pairs from the file into the "props" object.
            props.load(input);

        } catch (IOException e) {
            // If reading/parsing the file fails, we stop the run with a clear error.
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {

        // 1) First, check if the value was passed as a "system property"
        // Example: mvn test -Dheadless=true
        // In that case, System.getProperty("headless") returns "true".
        String override = System.getProperty(key);

        // If an override exists and is not blank, use it.
        if (override != null && !override.isBlank()) {
            return override.trim();
        }

        // 2) If no override was provided, fall back to config.properties
        String value = props.getProperty(key);

        // If still missing, fail fast with a clear error message.
        if (value == null || value.isBlank()) {
            throw new RuntimeException("Missing config key: " + key);
        }

        return value.trim();
    }
}