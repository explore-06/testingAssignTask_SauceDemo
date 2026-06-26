package com.qa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;

public class TestDataReader {

    private static final Logger logger = LogManager.getLogger(TestDataReader.class);
    private static final String DATA_PATH = "src/test/resources/data/testdata.json";
    private static JsonNode rootNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(new File(DATA_PATH));
            logger.info("Test data loaded from: {}", DATA_PATH);
        } catch (IOException e) {
            logger.error("Failed to load test data: {}", e.getMessage());
            throw new RuntimeException("Cannot load test data file: " + DATA_PATH, e);
        }
    }

    private TestDataReader() {}

    public static JsonNode getValidUser(int index) {
        return rootNode.path("validUsers").get(index);
    }

    public static JsonNode getInvalidUser(int index) {
        return rootNode.path("invalidUsers").get(index);
    }

    public static JsonNode getEdgeCases() {
        return rootNode.path("edgeCases");
    }

    public static JsonNode getEdgeCase(int index) {
        return rootNode.path("edgeCases").get(index);
    }

    public static JsonNode getProducts() {
        return rootNode.path("products");
    }

    public static Object[][] getEdgeCaseDataProvider() {
        JsonNode edgeCases = getEdgeCases();
        Object[][] data = new Object[edgeCases.size()][3];
        for (int i = 0; i < edgeCases.size(); i++) {
            JsonNode ec = edgeCases.get(i);
            data[i][0] = ec.path("username").asText();
            data[i][1] = ec.path("password").asText();
            data[i][2] = ec.path("expectedError").asText();
        }
        return data;
    }
}
