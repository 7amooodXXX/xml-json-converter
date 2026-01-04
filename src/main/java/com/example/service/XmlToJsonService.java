package com.example.service;

import org.json.JSONObject;
import org.json.XML;
import com.example.service.ValidatorService;


public class XmlToJsonService {

    public static String convert(String xmlContent) {

        if (!ValidatorService.isValidXML(xmlContent)) {
            throw new IllegalArgumentException("XML invalide");
        }

        JSONObject jsonObject = XML.toJSONObject(xmlContent);
        return jsonObject.toString(4);
    }
}
