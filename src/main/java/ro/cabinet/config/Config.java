package ro.cabinet.config;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Clasă utilitară pentru citirea configurațiilor aplicației.
 * <p>
 * Această clasă încarcă proprietățile din fișierul {@code config.properties}
 * aflat în directorul {@code resources} și oferă acces la acestea
 * prin metode statice.
 * </p>
 */
public class Config {

    /**
     * Obiect {@link Properties} care conține valorile din fișierul de configurare.
     */
    private static final Properties props = new Properties();

    /**
     * Bloc static pentru încărcarea fișierului {@code config.properties}.
     * <p>
     * Fișierul este citit o singură dată la inițializarea clasei.
     * </p>
     *
     * @throws RuntimeException dacă fișierul nu este găsit sau apare o eroare la citire
     */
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
    /**
     * Returnează valoarea asociată unei chei din fișierul de configurare.
     *
     * @param key cheia proprietății
     * @return valoarea asociată cheii sau {@code null} dacă nu există
     */
    public static String get(String key) {
            return props.getProperty(key);
    }
}

