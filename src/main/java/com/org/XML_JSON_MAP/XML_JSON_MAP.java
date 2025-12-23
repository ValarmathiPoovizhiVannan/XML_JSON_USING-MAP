package com.org.XML_JSON_MAP;

import java.io.*;
import java.util.LinkedHashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class XML_JSON_MAP {

	public static void main(String[] args) throws IOException {
		XmlMapper xmlmapper = new XmlMapper();
		
		FileInputStream file= new FileInputStream("src/main/java/com/org/XML_JSON_MAP/limit-api.xml");
		JsonNode root = xmlmapper.readTree(file);
		Map<String, Object> jsonMap = new LinkedHashMap<>();
		jsonMap.put("userCRN", root.path("userCRN").asText());
		jsonMap.put("corpCRN", root.path("corpCRN").asText());
		Map<String, Object> productsConfigs = new LinkedHashMap<>();
		Map<String, Object> PYMT = new LinkedHashMap<>();
		Map<String, Object> PLT = new LinkedHashMap<>();

		for (JsonNode limit : root.path("limits").path("limit")) {
			String type = limit.path("type").asText();

			Map<String, Object> amountConfiguration = new LinkedHashMap<>();
			amountConfiguration.put("userDailyLimit", limit.path("amountConfiguration").path("userDailyLimit").asInt());
			amountConfiguration.put("userPerTxnLimit",
					limit.path("amountConfiguration").path("userPerTxnLimit").asInt());

			Map<String, Object> velocityConfiguration = new LinkedHashMap<>();
			velocityConfiguration.put("userDailyCount",
					limit.path("velocityConfiguration").path("userDailyCount").asInt());

			Map<String, Object> authoriser = new LinkedHashMap<>();
			authoriser.put("amountConfiguration", amountConfiguration);
			authoriser.put("velocityConfiguration", velocityConfiguration);

			Map<String, Object> definedLimits = new LinkedHashMap<>();
			definedLimits.put("authoriser", authoriser);

			Map<String, Object> configs = new LinkedHashMap<>();
			configs.put("definedLimits", definedLimits);

			Map<String, Object> Limit = new LinkedHashMap<>();
			Limit.put("configs", configs);

			PLT.put(type, Limit);
		}
		PYMT.put("PLT", PLT);
		productsConfigs.put("PYMT", PYMT);
		jsonMap.put("productsConfigs", productsConfigs);
		jsonMap.put("statuscode", 0);
		jsonMap.put("message", "Sucess");

		File file_json = new File("src/main/java/com/org/XML_JSON_MAP");
		if (!file_json.exists()) {
		    file_json.mkdirs();  
		}

 		File outputFile = new File(file_json, "output.json");
		FileOutputStream fos = new FileOutputStream(outputFile);

 		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper
		        .writerWithDefaultPrettyPrinter()
		        .writeValue(fos, jsonMap);

 		fos.close();

		System.out.println("output.json created successfully");

		

	}
}
