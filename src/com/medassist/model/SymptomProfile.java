package com.medassist.model;

import java.util.List;

public class SymptomProfile {
    private String specialist;
    private String specialistDescription;
    private List<String> symptoms;
    private String urgencyLevel;  // EMERGENCY, HIGH, MODERATE, LOW

    public SymptomProfile(String specialist, String specialistDescription,
                          List<String> symptoms, String urgencyLevel) {
        this.specialist = specialist;
        this.specialistDescription = specialistDescription;
        this.symptoms = symptoms;
        this.urgencyLevel = urgencyLevel;
    }

    public String getSpecialist()            { return specialist; }
    public String getSpecialistDescription() { return specialistDescription; }
    public List<String> getSymptoms()        { return symptoms; }
    public String getUrgencyLevel()          { return urgencyLevel; }

    public int matchScore(List<String> userSymptoms) {
        int score = 0;
        for (String us : userSymptoms) {
            for (String ms : symptoms) {
                if (ms.toLowerCase().contains(us.toLowerCase()) ||
                    us.toLowerCase().contains(ms.toLowerCase())) {
                    score++;
                }
            }
        }
        return score;
    }
}
