# MediSahayak — Intelligent Health Assistant

MediSahayak is a smart, rule-based health assistance system designed to support informed medical decision-making. It provides two core features: a Drug Interaction Checker that evaluates the safety of medication combinations, and a Symptom-to-Specialist Recommender that guides users toward the right medical professional based on their symptoms.

The system references a curated clinical database of over 20 known drug interactions — classified as Dangerous, Moderate, or Mild — and maps user-reported symptoms against profiles of 15 medical specialties using a keyword-based scoring algorithm. Each result is accompanied by a severity rating, clinical explanation, and actionable recommendation.

MediSahayak is built in Java following a layered architecture with clear separation between data, service, and UI layers, demonstrating core software engineering principles including encapsulation, abstraction, the Service Layer pattern, and the Data Access Object (DAO) pattern. A standalone interactive web interface is also included for demonstration purposes.

---

## Features

**1. Drug Interaction Checker**
- Detects interactions across multiple medications entered simultaneously
- Classifies severity as Dangerous, Moderate, or Mild
- Provides clinical description and actionable recommendation for each interaction
- Covers 20+ real-world drug combinations

**2. Symptom to Specialist Recommender**
- Maps user-reported symptoms to the most relevant medical specialist
- Scores and ranks up to 15 specialties by symptom match count
- Returns top 3 recommendations with urgency level (High / Moderate / Low)
- Covers Cardiologist, Neurologist, Dermatologist, Psychiatrist, and more

---

## Tech Stack

- **Language:** Java 17
- **Concepts:** OOP, Collections Framework, Service Layer, DAO Pattern
- **Demo Interface:** HTML, CSS, JavaScript

---

## Project Structure

```
MediSahayak/
├── src/
│   └── com/
│       └── medassist/
│           ├── Main.java
│           ├── model/
│           │   ├── DrugInteraction.java
│           │   └── SymptomProfile.java
│           ├── data/
│           │   ├── DrugDatabase.java
│           │   └── SymptomDatabase.java
│           ├── service/
│           │   ├── DrugInteractionService.java
│           │   └── SymptomRecommenderService.java
│           └── ui/
│               └── ConsoleUI.java
├── out/
├── MediSahayak_Demo.html
└── README.md
```

---

## How to Run

**Prerequisites:** Java JDK 17 or above

**Compile:**
```bash
javac -d out -sourcepath src src/com/medassist/Main.java
```

**Run:**
```bash
java -cp out com.medassist.Main
```

**Web Demo:**
Simply open `MediSahayak_Demo.html` in any browser — no server needed.

---

## Sample Test Cases

| Drugs Entered | Result |
|---|---|
| `warfarin, aspirin` | DANGEROUS — severe bleeding risk |
| `sildenafil, nitrates` | DANGEROUS — fatal hypotension |
| `ibuprofen, paracetamol` | MILD — generally safe with care |
| `amoxicillin, cetirizine` | No known interactions |

| Symptoms Entered | Top Specialist |
|---|---|
| `chest pain, palpitations` | Cardiologist |
| `headache, seizure, numbness` | Neurologist |
| `rash, itching, acne` | Dermatologist |
| `depression, anxiety, insomnia` | Psychiatrist |

---

## Disclaimer

MediSahayak is for informational purposes only. It does not replace professional medical advice. Always consult a qualified healthcare professional for diagnosis and treatment.
