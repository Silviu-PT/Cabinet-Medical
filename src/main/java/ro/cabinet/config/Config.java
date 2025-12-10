package ro.cabinet.config;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties props = new Properties();

    static {
            try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
                if (is == null) {
                    throw new RuntimeException("Nu s-a gasit fisierul config.properties in resources!");
                }
                props.load(is);
            } catch (IOException e) {
                throw new RuntimeException("Eroare la citirea config.properties: " + e.getMessage());
            }
        }

    public static String get(String key) {
            return props.getProperty(key);
    }
}

