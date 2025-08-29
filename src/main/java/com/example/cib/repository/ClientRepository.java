package com.example.cib.repository;

import com.example.cib.model.Client;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.annotation.PostConstruct;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.InputStreamReader;
import java.io.Reader;

@Repository
public class ClientRepository {
    private Map<String, Client> store = new ConcurrentHashMap<String, Client>();

    @PostConstruct
    public void load() {
        try {
            ClassPathResource res = new ClassPathResource("data/clients.csv");
            Reader in = new InputStreamReader(res.getInputStream(), "UTF-8");
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(in);
            for (CSVRecord r : records) {
                Client c = new Client();
                c.setClientId(r.get("clientId"));
                c.setName(r.get("clientName"));
                c.setCgRating(r.get("rating"));
                c.setLimits(Double.parseDouble(r.get("limit")));
                c.setExposure(Double.parseDouble(r.get("exposure")));
                c.setRwa(Double.parseDouble(r.get("rwa")));
                c.setRevenue(Double.parseDouble(r.get("roi")));
                c.setRoe(Double.parseDouble(r.get("roe")));
                store.put(c.getClientId(), c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Client findById(String clientId) {
        return store.get(clientId);
    }

    public java.util.Collection<Client> findAll() {
        return store.values();
    }
}