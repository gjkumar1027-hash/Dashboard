package com.example.dashboard;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class DataService {
    private final List<Map<String, Object>> rows = new ArrayList<>();
    private final List<Map<String, String>> columns = new ArrayList<>();

    @PostConstruct
    public void init() {
        try {
            ClassPathResource resource = new ClassPathResource("data/data_export.csv");
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8));

            CSVParser parser = CSVFormat.DEFAULT
                    .builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .setIgnoreEmptyLines(true)
                    .build()
                    .parse(reader);

            for (CSVRecord rec : parser) {
                Map<String, Object> row = new LinkedHashMap<>();
                for (String h : parser.getHeaderNames()) {
                    String raw = rec.get(h);
                    row.put(h, raw != null ? raw : null);
                }
                rows.add(row);
            }

            for (String h : parser.getHeaderNames()) {
                Map<String, String> col = new LinkedHashMap<>();
                col.put("name", h);
                col.put("type", "string");
                columns.add(col);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Map<String, String>> getColumns() {
        return columns;
    }

    public List<Map<String, Object>> getRows() {
        return rows;
    }
}
