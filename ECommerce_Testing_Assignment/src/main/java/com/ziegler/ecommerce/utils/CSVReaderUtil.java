package com.ziegler.ecommerce.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class CSVReaderUtil {

    public static Map<String, String> firstRow(String path) {
        try (FileReader reader = new FileReader(path);
             CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader)) {
            CSVRecord r = parser.getRecords().get(0);
            Map<String, String> map = new HashMap<>();
            for (String h : parser.getHeaderNames()) {
                map.put(h, r.get(h));
            }
            return map;
        } catch (Exception e) {
            throw new RuntimeException("Failed to read CSV: " + path, e);
        }
    }

    public static String projectPath(String relative) {
        return Paths.get(System.getProperty("user.dir"), relative).toString();
    }
}
