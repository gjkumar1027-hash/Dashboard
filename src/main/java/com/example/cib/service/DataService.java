package com.example.cib.service;

import com.example.cib.model.Client;
import com.example.cib.repository.ClientRepository;
import com.example.cib.util.CommentGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DataService {
    @Autowired
    private ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return new ArrayList<Client>(clientRepository.findAll());
    }

    public Map<String,Object> analyzeClient(String clientId) {
        Client c = clientRepository.findById(clientId);
        if (c == null) {
            return null;
        }

        List<String> externalSignals = fetchExternalSignals(c);
        c.setRecentNews(externalSignals);

        double utilization = 0.0;
        if (c.getLimits() > 0.0) {
            utilization = c.getExposure() / c.getLimits();
        }

        double riskScore = computeRiskScore(c, utilization, externalSignals);

        String commentary = CommentGenerator.generate(c, riskScore, utilization, externalSignals);

        Map<String,Object> out = new HashMap<String,Object>();
        out.put("client", c);
        out.put("riskScore", riskScore);
        out.put("utilization", utilization);
        out.put("commentary", commentary);
        out.put("audit", Arrays.asList("loaded-client","computed-riskScore","generated-commentary"));
        return out;
    }

    private double computeRiskScore(Client c, double utilization, List<String> signals) {
        double score = 50.0;
        if ("AAA".equalsIgnoreCase(c.getCgRating())) score -= 20;
        else if ("AA".equalsIgnoreCase(c.getCgRating())) score -= 10;
        else if ("BB".equalsIgnoreCase(c.getCgRating())) score += 10;
        else if ("B".equalsIgnoreCase(c.getCgRating())) score += 20;

        score += Math.min(30.0, utilization * 30.0);

        if (c.getRevenue() < 0) score += 10;
        if (c.getRoe() < 0) score += 10;

        for (String s : signals) {
            if (s.toLowerCase().contains("downgrade")) score += 15;
            if (s.toLowerCase().contains("regulator")) score += 10;
            if (s.toLowerCase().contains("ipo") || s.toLowerCase().contains("expansion")) score -= 5;
        }

        return Math.max(0.0, Math.min(100.0, score));
    }

    private List<String> fetchExternalSignals(Client c) {
        List<String> signals = new ArrayList<String>();
        if (c.getName().toLowerCase().contains("alpha")) {
            signals.add("Regulator advisory: sector review scheduled");
        }
        if (c.getRevenue() < 100.0) {
            signals.add("Analyst downgrade: revenue below expectations");
        }
        return signals;
    }
}