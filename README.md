# XML to JSON Mapper

## Overview
This Java program reads an XML file (`limit-api.xml`), extracts user and product limit details, and converts it into a structured JSON file (`output.json`).

---


## How it Works
1. Reads XML file from `src/main/java/com/org/XML_JSON_MAP/limit-api.xml`.
2. Extracts `userCRN`, `corpCRN`, and `limits`.
3. Creates a JSON structure with all limits and configurations.
4. Saves the output as `output.json` in the same folder.

---

## Dependencies
- Jackson Databind
- Jackson Dataformat XML


```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.16.0</version>
</dependency>
<dependency>
    <groupId>com.fasterxml.jackson.dataformat</groupId>
    <artifactId>jackson-dataformat-xml</artifactId>
    <version>2.16.0</version>
</dependency>
