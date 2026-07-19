import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * Reads the API key from config/config.properties.
 *
 * Keeping the key in a separate file (instead of writing it directly in the
 * code) makes the project safe to upload to GitHub.
 */
public class ConfigLoader {

    /**
     * Returns the API key found in config/config.properties, or an empty
     * string if the file or key is missing.
     */
    public static String getApiKey() {
        Path path = Paths.get("config", "config.properties");
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(path)) {
            props.load(in);
        } catch (Exception e) {
            return ""; // file not found or unreadable
        }
        return props.getProperty("api.key", "").trim();
    }
}

