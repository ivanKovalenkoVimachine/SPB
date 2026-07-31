package org.no.utils;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.logging.Logger;

public class SimpleBondJsonParser {

    private static final Logger LOGGER = Logger.getLogger(SimpleBondJsonParser.class.getName());

    private SimpleBondJsonParser() {
    }

    public static String getBondIdFromJson(String idJson) {
        final JsonNode node = new ObjectMapper().readTree(idJson);

        if (!node.has("bond")) {
            LOGGER.severe("Could not get bond id from json!");
            return "";
        }
        idJson = node.get("bond").asString();
        return idJson;
    }
}
