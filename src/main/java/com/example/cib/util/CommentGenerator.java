package com.example.cib.util;

import com.example.cib.model.Client;
import java.util.List;

public class CommentGenerator {
    public static String generate(Client c, double riskScore, double utilization, List<String> signals) {
        StringBuilder sb = new StringBuilder();
        sb.append("Audit-ready commentary (auto-generated): \n");
        sb.append("Client: ").append(c.getName()).append(" (" + c.getClientId() + ")\n");
        sb.append(String.format("Current CG Rating: %s; Limits: %.2f; Exposure: %.2f; Utilization: %.2f%%\n",
            c.getCgRating(), c.getLimits(), c.getExposure(), utilization * 100.0));
        sb.append(String.format("Computed risk score: %.1f / 100\n", riskScore));

        if (riskScore > 75.0) {
            sb.append("Recommendation: Immediate review of facility and consideration for collateral top-up or limit reduction.\n");
        } else if (riskScore > 50.0) {
            sb.append("Recommendation: Schedule credit manager review. Consider increased monitoring and covenants.\n");
        } else {
            sb.append("Recommendation: Standard monitoring. No immediate action required.\n");
        }

        if (signals != null && signals.size() > 0) {
            sb.append("External signals detected (included in analysis):\n");
            for (String s : signals) {
                sb.append(" - ").append(s).append("\n");
            }
        }
        sb.append("Audit: generation-timestamp=" + java.time.Instant.now().toString() + "; engine=v1.0\n");
        return sb.toString();
    }
}