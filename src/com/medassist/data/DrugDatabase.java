package com.medassist.data;

import com.medassist.model.DrugInteraction;
import java.util.ArrayList;
import java.util.List;

public class DrugDatabase {

    private static final List<DrugInteraction> interactions = new ArrayList<>();

    static {
        // ─── DANGEROUS COMBINATIONS ───────────────────────────────────────────
        add("warfarin",     "aspirin",
            "DANGEROUS",
            "Both are blood thinners. Combined use drastically increases risk of severe internal bleeding and haemorrhage.",
            "Avoid combination. Consult a haematologist or cardiologist immediately.");

        add("warfarin",     "ibuprofen",
            "DANGEROUS",
            "NSAIDs like ibuprofen inhibit platelet function and can potentiate warfarin's anticoagulant effect.",
            "Use paracetamol instead. Monitor INR closely if combination is unavoidable.");

        add("metformin",    "alcohol",
            "DANGEROUS",
            "Alcohol combined with metformin raises the risk of lactic acidosis, a life-threatening condition.",
            "Avoid all alcohol while on metformin. Seek emergency care if symptoms occur.");

        add("sildenafil",   "nitrates",
            "DANGEROUS",
            "Combining sildenafil (Viagra) with nitrates causes severe, potentially fatal hypotension.",
            "This combination is absolutely contraindicated. Never combine these drugs.");

        add("ssri",         "maoi",
            "DANGEROUS",
            "SSRIs with MAOIs can cause serotonin syndrome — a potentially life-threatening condition.",
            "A washout period of at least 14 days is required between these medications.");

        add("clopidogrel",  "omeprazole",
            "DANGEROUS",
            "Omeprazole significantly reduces clopidogrel's antiplatelet effect, increasing clot risk.",
            "Switch to pantoprazole if a PPI is needed alongside clopidogrel.");

        add("lithium",      "ibuprofen",
            "DANGEROUS",
            "Ibuprofen raises lithium plasma levels to potentially toxic concentrations.",
            "Use paracetamol for pain relief. Monitor lithium levels closely.");

        add("digoxin",      "amiodarone",
            "DANGEROUS",
            "Amiodarone inhibits digoxin clearance, leading to digoxin toxicity.",
            "Reduce digoxin dose by 50% and monitor ECG and serum levels regularly.");

        add("tramadol",     "ssri",
            "DANGEROUS",
            "This combination significantly increases the risk of serotonin syndrome and seizures.",
            "Avoid combination. Discuss alternative analgesics with your doctor.");

        add("methotrexate", "aspirin",
            "DANGEROUS",
            "Aspirin reduces methotrexate excretion, increasing the risk of methotrexate toxicity.",
            "Avoid NSAIDs during methotrexate therapy. Monitor blood counts regularly.");

        // ─── MODERATE COMBINATIONS ────────────────────────────────────────────
        add("paracetamol",  "alcohol",
            "MODERATE",
            "Chronic alcohol use combined with paracetamol increases risk of liver damage.",
            "Limit alcohol intake. Do not exceed recommended paracetamol dosage.");

        add("ciprofloxacin","antacids",
            "MODERATE",
            "Antacids containing aluminium or magnesium reduce ciprofloxacin absorption significantly.",
            "Take ciprofloxacin 2 hours before or 6 hours after antacids.");

        add("atorvastatin", "erythromycin",
            "MODERATE",
            "Erythromycin inhibits CYP3A4, increasing atorvastatin levels and myopathy risk.",
            "Consider temporarily stopping the statin during antibiotic course.");

        add("amlodipine",   "simvastatin",
            "MODERATE",
            "Amlodipine raises simvastatin blood levels, increasing the risk of muscle damage.",
            "Limit simvastatin dose to 20 mg/day when used with amlodipine.");

        add("metronidazole","alcohol",
            "MODERATE",
            "Causes a disulfiram-like reaction: flushing, nausea, vomiting, and palpitations.",
            "Absolutely avoid alcohol during and 48 hours after metronidazole therapy.");

        add("fluconazole",  "warfarin",
            "MODERATE",
            "Fluconazole inhibits warfarin metabolism, increasing the risk of bleeding.",
            "Monitor INR closely and reduce warfarin dose as necessary.");

        add("lisinopril",   "potassium",
            "MODERATE",
            "ACE inhibitors like lisinopril can cause hyperkalaemia when combined with potassium supplements.",
            "Monitor serum potassium levels regularly. Avoid high-potassium diet.");

        // ─── MILD / INFORMATIONAL ─────────────────────────────────────────────
        add("ibuprofen",    "paracetamol",
            "MILD",
            "Generally safe to combine for short periods under medical guidance.",
            "Use minimum effective doses. Avoid long-term combined use without supervision.");

        add("cetirizine",   "alcohol",
            "MILD",
            "Both have CNS-depressant effects. Combination may increase drowsiness.",
            "Avoid alcohol while taking antihistamines, especially if driving.");

        add("omeprazole",   "calcium",
            "MILD",
            "Long-term omeprazole use may reduce calcium absorption.",
            "Consider calcium supplementation if on long-term PPI therapy.");
    }

    private static void add(String d1, String d2, String severity,
                             String desc, String rec) {
        interactions.add(new DrugInteraction(d1, d2, severity, desc, rec));
    }

    public static List<DrugInteraction> getInteractions() {
        return interactions;
    }

    public static DrugInteraction findInteraction(String a, String b) {
        for (DrugInteraction di : interactions) {
            if (di.involves(a, b)) return di;
        }
        return null;
    }
}
