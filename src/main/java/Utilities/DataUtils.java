package Utilities;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class DataUtils {

    private static final String TEST_DATA_PATH = "src/test/resources/enviroments.properties";

    /**
     * Reads data from a JSON file inside src/test/resources
     * @param jsonFilename file name without extension
     * @param field        JSON key to read
     * @return value as String, or empty string if not found
     */
    public static String getJsonData(String jsonFilename, String field) {
        try (FileReader reader = new FileReader(TEST_DATA_PATH + jsonFilename + ".json")) {
            JsonElement jsonElement = JsonParser.parseReader(reader);
            if (jsonElement != null && jsonElement.getAsJsonObject().has(field)) {
                return jsonElement.getAsJsonObject().get(field).getAsString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    /**
     * Reads a value from a .properties file inside src/test/resources
     * @param fileName file name without extension
     * @param key      property key
     * @return value, or null if not found
     * @throws IOException if file not found or cannot be read
     */
    public static String getPropertyValue(String fileName, String key) throws IOException {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(TEST_DATA_PATH + fileName + ".properties")) {
            props.load(fis);
        }
        return props.getProperty(key);
    }
}
