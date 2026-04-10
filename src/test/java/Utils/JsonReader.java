package Utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonReader {

    private static JsonNode data;

    private JsonReader() {
        // prevent instantiation
    }

    private static void loadJsonIfRequired() {
        if (data != null) return;

        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream = JsonReader.class
                    .getClassLoader()
                    .getResourceAsStream("testdata/testdata.json");

            if (inputStream == null) {
                throw new RuntimeException(
                        "❌ testdata/testdata.json NOT FOUND in classpath.\n" +
                                "✅ Ensure file is under src/test/resources/testdata/\n" +
                                "✅ Ensure src/test/resources is marked as Test Resources Root"
                );
            }

            data = mapper.readTree(inputStream);

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load JSON test data", e);
        }
    }

    public static String get(String section, String key) {
        loadJsonIfRequired();
        return data.get(section).get(key).asText();
    }
}