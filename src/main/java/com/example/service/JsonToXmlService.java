package com.example.service;

import org.json.JSONObject;
import com.example.service.ValidatorService;


public class JsonToXmlService {

    public static String convert(String jsonContent) {
        if (jsonContent == null || jsonContent.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON vide");
        }
         if (!ValidatorService.isValidJSON(jsonContent)) {
        throw new IllegalArgumentException("JSON invalide");
        }

        JSONObject jsonObject = new JSONObject(jsonContent);

        StringBuilder xml = new StringBuilder();
        xml.append("<root>\n");
        build(xml, jsonObject, "  ");
        xml.append("</root>");
        return xml.toString();
    }

    private static void build(StringBuilder xml, JSONObject json, String indent) {
        for (String key : json.keySet()) {
            Object value = json.get(key);

            if (value instanceof JSONObject) {
                xml.append(indent).append("<").append(key).append(">\n");
                build(xml, (JSONObject) value, indent + "  ");
                xml.append(indent).append("</").append(key).append(">\n");
            } else {
                xml.append(indent)
                        .append("<").append(key).append(">")
                        .append(value)
                        .append("</").append(key).append(">\n");
            }
        }
    }
}
