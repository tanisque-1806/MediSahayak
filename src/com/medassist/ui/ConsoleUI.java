package com.medassist.ui;

import com.medassist.model.DrugInteraction;
import com.medassist.model.SymptomProfile;
import com.medassist.service.DrugInteractionService;
import com.medassist.service.SymptomRecommenderService;

import java.util.*;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);
    private final DrugInteractionService drugService = new DrugInteractionService();
    private final SymptomRecommenderService symptomService = new SymptomRecommenderService();

    public void start() {
        printBanner();
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> runDrugInteractionChecker();
                case "2" -> runSymptomRecommender();
                case "3" -> {
                    System.out.println("\n  Thank you for using MedAssist. Stay healthy! 💊\n");
                    running = false;
                }
                default  -> System.out.println("\n  ❌  Invalid option. Please enter 1, 2, or 3.\n");
            }
        }
    }

    // ────────────────────────────────────────────────────────────────
    //  Feature 1 – Drug Interaction Checker
    // ────────────────────────────────────────────────────────────────
    private void runDrugInteractionChecker() {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("   DRUG INTERACTION CHECKER");
        System.out.println("─".repeat(60));
        System.out.println("  Enter drug names separated by commas.");
        System.out.println("  Example: warfarin, aspirin, ibuprofen");
        System.out.print("\n  Drugs > ");

        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("\n  ❌  No drugs entered. Returning to main menu.\n");
            return;
        }

        List<String> drugs = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();

        if (drugs.size() < 2) {
            System.out.println("\n  ❌  Please enter at least TWO drug names to check for interactions.\n");
            return;
        }

        List<DrugInteraction> interactions = drugService.checkInteractions(drugs);
        System.out.println(drugService.generateReport(drugs, interactions));
        promptContinue();
    }

    // ────────────────────────────────────────────────────────────────
    //  Feature 2 – Smart Symptom → Specialist Recommender
    // ────────────────────────────────────────────────────────────────
    private void runSymptomRecommender() {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("   SMART SYMPTOM → SPECIALIST RECOMMENDER");
        System.out.println("─".repeat(60));
        System.out.println("  Enter your symptoms separated by commas.");
        System.out.println("  Example: chest pain, shortness of breath, dizziness");
        System.out.print("\n  Symptoms > ");

        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("\n  ❌  No symptoms entered. Returning to main menu.\n");
            return;
        }

        List<String> symptoms = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();

        List<Map.Entry<SymptomProfile, Integer>> results = symptomService.recommend(symptoms);
        System.out.println(symptomService.generateReport(symptoms, results));
        promptContinue();
    }

    // ────────────────────────────────────────────────────────────────
    //  Helpers
    // ────────────────────────────────────────────────────────────────
    private void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                      ║");
        System.out.println("  ║          MediSahayak — Intelligent Health Assistant  ║");
        System.out.println("  ║                                                      ║");
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  This tool provides two AI-assisted health features:");
        System.out.println("  1. Drug Interaction Checker");
        System.out.println("  2. Smart Symptom → Specialist Recommender");
        System.out.println();
        System.out.println("  ⚠  For educational purposes only. Always consult a doctor.");
        System.out.println();
    }

    private void printMainMenu() {
        System.out.println("  ┌─────────────────────────────────────────┐");
        System.out.println("  │              MAIN MENU                  │");
        System.out.println("  ├─────────────────────────────────────────┤");
        System.out.println("  │  1.  Drug Interaction Checker           │");
        System.out.println("  │  2.  Symptom → Specialist Recommender   │");
        System.out.println("  │  3.  Exit                               │");
        System.out.println("  └─────────────────────────────────────────┘");
        System.out.print("\n  Enter choice (1/2/3) > ");
    }

    private void promptContinue() {
        System.out.print("  Press ENTER to return to main menu...");
        scanner.nextLine();
        System.out.println();
    }
}
