package Utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public final class JsonReader {

    private static volatile JsonNode data;

    private JsonReader() {

    }

    private static void loadJson() {
        if (data != null) {
            return;
        }

        synchronized (JsonReader.class) {
            if (data == null) {
                try {
                    ObjectMapper mapper = new ObjectMapper();

                    InputStream inputStream =
                            JsonReader.class.getClassLoader()
                                    .getResourceAsStream("testdata/testdata.json");

                    if (inputStream == null) {
                        throw new RuntimeException(
                                "testdata/testdata.json file NOT found in classpath"
                        );
                    }

                    data = mapper.readTree(inputStream);

                } catch (Exception e) {
                    throw new RuntimeException(
                            "Failed to load test data JSON", e
                    );
                }
            }
        }
    }

    public static String get(String section, String key) {
        loadJson();

        JsonNode sectionNode = data.path(section);
        JsonNode valueNode = sectionNode.path(key);

        if (valueNode.isMissingNode()) {
            throw new RuntimeException(
                    "Missing test data for [" + section + " -> " + key + "]"
            );
        }

        return valueNode.asText();
    }
}