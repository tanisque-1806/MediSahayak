package com.medassist.service;

import com.medassist.data.SymptomDatabase;
import com.medassist.model.SymptomProfile;

import java.util.*;

public class SymptomRecommenderService {

    /**
     * Returns the top specialist recommendations sorted by match score.
     * @param userSymptoms list of symptom strings from the user
     * @return sorted list of (SymptomProfile, score) pairs, best first
     */
    public List<Map.Entry<SymptomProfile, Integer>> recommend(List<String> userSymptoms) {
        List<Map.Entry<SymptomProfile, Integer>> results = new ArrayList<>();

        for (SymptomProfile profile : SymptomDatabase.getProfiles()) {
            int score = profile.matchScore(userSymptoms);
            if (score > 0) {
                results.add(new AbstractMap.SimpleEntry<>(profile, score));
            }
        }

        // Sort descending by score
        results.sort((a, b) -> b.getValue() - a.getValue());
        return results;
    }

    /**
     * Generates a formatted console report for the specialist recommendations.
     */
    public String generateReport(List<String> symptoms,
                                  List<Map.Entry<SymptomProfile, Integer>> results) {
        StringBuilder sb = new StringBuilder();
        String line = "═".repeat(60);

        sb.append("\n").append(line).append("\n");
        sb.append("   SMART SYMPTOM → SPECIALIST RECOMMENDER\n");
        sb.append(line).append("\n");
        sb.append("   Symptoms entered: ").append(String.join(", ", symptoms)).append("\n");
        sb.append(line).append("\n\n");

        if (results.isEmpty()) {
            sb.append("  ℹ  No specialist match found for the entered symptoms.\n\n");
            sb.append("  Please consult a General Physician (GP) who can evaluate\n");
            sb.append("  your condition and refer you to the right specialist.\n");
        } else {
            int show = Math.min(results.size(), 3);   // top 3
            sb.append("  🏥  TOP RECOMMENDED SPECIALISTS\n\n");

            for (int i = 0; i < show; i++) {
                SymptomProfile p = results.get(i).getKey();
                int score       = results.get(i).getValue();
                String rank     = (i == 0) ? "  ★  PRIMARY RECOMMENDATION" :
                                  (i == 1) ? "  ☆  SECONDARY"             : "  ☆  TERTIARY";

                String urgencyIcon = switch (p.getUrgencyLevel()) {
                    case "EMERGENCY" -> "🚨 EMERGENCY — Seek care immediately!";
                    case "HIGH"      -> "🔴 HIGH — Consult within 24–48 hours";
                    case "MODERATE"  -> "🟠 MODERATE — Schedule appointment soon";
                    default          -> "🟢 LOW — Can schedule at convenience";
                };

                sb.append(rank).append("\n");
                sb.append("  Specialist  : ").append(p.getSpecialist()).append("\n");
                sb.append("  Description : ").append(p.getSpecialistDescription()).append("\n");
                sb.append("  Match Score : ").append(score)
                  .append(" symptom(s) matched\n");
                sb.append("  Urgency     : ").append(urgencyIcon).append("\n\n");
            }

            // Emergency flag
            boolean emergency = results.stream()
                    .anyMatch(e -> e.getKey().getUrgencyLevel().equals("EMERGENCY") ||
                                  e.getKey().getUrgencyLevel().equals("HIGH"));
            if (emergency && results.get(0).getKey().getUrgencyLevel().equals("EMERGENCY")) {
                sb.append("  🚨  CALL EMERGENCY SERVICES (112/102) IMMEDIATELY!\n\n");
            }
        }

        sb.append(line).append("\n");
        sb.append("  Disclaimer: AI-based recommendation only. Always consult\n");
        sb.append("  a qualified medical professional for proper diagnosis.\n");
        sb.append(line).append("\n");
        return sb.toString();
    }
}
