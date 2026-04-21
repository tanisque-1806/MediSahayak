package com.medassist.model;

public class DrugInteraction {
    private String drug1;
    private String drug2;
    private String severity;   // DANGEROUS, MODERATE, MILD
    private String description;
    private String recommendation;

    public DrugInteraction(String drug1, String drug2, String severity,
                           String description, String recommendation) {
        this.drug1 = drug1.toLowerCase();
        this.drug2 = drug2.toLowerCase();
        this.severity = severity;
        this.description = description;
        this.recommendation = recommendation;
    }

    public boolean involves(String a, String b) {
        String x = a.toLowerCase(), y = b.toLowerCase();
        return (drug1.equals(x) && drug2.equals(y)) ||
               (drug1.equals(y) && drug2.equals(x));
    }

    public String getSeverity()      { return severity; }
    public String getDescription()   { return description; }
    public String getRecommendation(){ return recommendation; }
    public String getDrug1()         { return drug1; }
    public String getDrug2()         { return drug2; }
}
