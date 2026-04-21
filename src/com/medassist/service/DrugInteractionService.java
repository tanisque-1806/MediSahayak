package com.medassist.service;

import com.medassist.data.DrugDatabase;
import com.medassist.model.DrugInteraction;

import java.util.*;

public class DrugInteractionService {

    /**
     * Checks all pairs from the provided drug list for known interactions.
     * @param drugs list of drug names entered by the user
     * @return list of found interactions (may be empty)
     */
    public List<DrugInteraction> checkInteractions(List<String> drugs) {
        List<DrugInteraction> found = new ArrayList<>();

        for (int i = 0; i < drugs.size(); i++) {
            for (int j = i + 1; j < drugs.size(); j++) {
                DrugInteraction di = DrugDatabase.findInteraction(
                        drugs.get(i).trim(), drugs.get(j).trim());
                if (di != null) {
                    found.add(di);
                }
            }
        }
        return found;
    }

    /**
     * Returns a formatted, coloured console report for found interactions.
     */
    public String generateReport(List<String> drugs, List<DrugInteraction> interactions) {
        StringBuilder sb = new StringBuilder();
        String line = "═".repeat(60);

        sb.append("\n").append(line).append("\n");
        sb.append("   DRUG INTERACTION ANALYSIS REPORT\n");
        sb.append(line).append("\n");
        sb.append("   Drugs entered: ").append(String.join(", ", drugs)).append("\n");
        sb.append(line).append("\n\n");

        if (interactions.isEmpty()) {
            sb.append("  ✅  NO KNOWN INTERACTIONS FOUND\n\n");
            sb.append("  The combination of the entered medications has no recorded\n");
            sb.append("  interactions in our database. However, always consult your\n");
            sb.append("  doctor or pharmacist before combining any medications.\n");
        } else {
            sb.append("  ⚠  INTERACTIONS DETECTED (").append(interactions.size()).append(")\n\n");

            int idx = 1;
            for (DrugInteraction di : interactions) {
                String icon = switch (di.getSeverity()) {
                    case "DANGEROUS" -> "🔴 DANGEROUS";
                    case "MODERATE"  -> "🟠 MODERATE";
                    default          -> "🟡 MILD";
                };

                sb.append("  [").append(idx++).append("] ")
                  .append(capitalise(di.getDrug1())).append("  +  ")
                  .append(capitalise(di.getDrug2())).append("\n");
                sb.append("      Severity    : ").append(icon).append("\n");
                sb.append("      Effect      : ").append(di.getDescription()).append("\n");
                sb.append("      Advice      : ").append(di.getRecommendation()).append("\n\n");
            }

            boolean hasDangerous = interactions.stream()
                    .anyMatch(d -> d.getSeverity().equals("DANGEROUS"));
            if (hasDangerous) {
                sb.append("  ⛔  CRITICAL WARNING: One or more DANGEROUS interactions\n");
                sb.append("      detected. Do NOT take this combination without\n");
                sb.append("      explicit guidance from a qualified physician.\n");
            }
        }

        sb.append("\n").append(line).append("\n");
        sb.append("  Disclaimer: This tool is for educational purposes only.\n");
        sb.append("  Always consult a licensed healthcare professional.\n");
        sb.append(line).append("\n");
        return sb.toString();
    }

    private String capitalise(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
