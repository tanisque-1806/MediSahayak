package com.medassist;

import com.medassist.ui.ConsoleUI;

/**
 * MediSahayak — Intelligent Health Assistant
 *
 * Features:
 *   1. Drug Interaction Checker
 *      – Warns users about dangerous, moderate, or mild drug combinations
 *      – Covers 20+ real-world interactions with clinical recommendations
 *
 *   2. Smart Symptom → Specialist Recommender
 *      – Maps user-entered symptoms to the most appropriate medical specialist
 *      – Covers 15 specialties with urgency scoring
 *
 * Project Structure: *   com.medassist
 *   ├── Main.java                      (Entry point)
 *   ├── model/
 *   │   ├── DrugInteraction.java
 *   │   └── SymptomProfile.java
 *   ├── data/
 *   │   ├── DrugDatabase.java
 *   │   └── SymptomDatabase.java
 *   ├── service/
 *   │   ├── DrugInteractionService.java
 *   │   └── SymptomRecommenderService.java
 *   └── ui/
 *       └── ConsoleUI.java
 *
 * How to compile:
 *   javac -d out -sourcepath src src/com/medassist/Main.java
 *
 * How to run:
 *   java -cp out com.medassist.Main
 */
public class Main {
    public static void main(String[] args) {
        new ConsoleUI().start();
    }
}
