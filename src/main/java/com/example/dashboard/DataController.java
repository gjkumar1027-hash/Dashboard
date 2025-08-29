package com.example.dashboard;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class DataController {
    private final DataService service;

    public DataController(DataService service) {
        this.service = service;
    }

    @GetMapping("/api/columns")
    public List<Map<String, String>> columns() {
        return service.getColumns();
    }

    @GetMapping("/api/data")
    public List<Map<String, Object>> data(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "") String sort,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "50") int limit
    ) {
        List<Map<String, Object>> rows = service.getRows();

        if (!q.isEmpty()) {
            String query = q.toLowerCase();
            rows = rows.stream().filter(r -> r.values().stream()
                    .filter(Objects::nonNull)
                    .map(Object::toString)
                    .anyMatch(v -> v.toLowerCase().contains(query)))
                    .collect(Collectors.toList());
        }

        if (!sort.isEmpty()) {
            Comparator<Map<String, Object>> comparator = Comparator.comparing(m -> m.get(sort) != null ? m.get(sort).toString() : "");
            if ("desc".equalsIgnoreCase(order)) {
                comparator = comparator.reversed();
            }
            rows = rows.stream().sorted(comparator).collect(Collectors.toList());
        }

        int toIndex = Math.min(offset + limit, rows.size());
        if (offset > toIndex) return Collections.emptyList();
        return rows.subList(offset, toIndex);
    }
}
