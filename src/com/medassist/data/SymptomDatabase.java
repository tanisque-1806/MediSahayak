package com.medassist.data;

import com.medassist.model.SymptomProfile;
import java.util.*;

public class SymptomDatabase {

    private static final List<SymptomProfile> profiles = new ArrayList<>();

    static {
        add("Cardiologist",
            "Heart & Cardiovascular System Specialist",
            Arrays.asList("chest pain", "chest tightness", "palpitations", "shortness of breath",
                          "irregular heartbeat", "heart racing", "swollen ankles", "dizziness",
                          "fainting", "high blood pressure", "hypertension", "breathlessness on exertion"),
            "HIGH");

        add("Neurologist",
            "Brain, Spinal Cord & Nervous System Specialist",
            Arrays.asList("headache", "migraine", "seizure", "numbness", "tingling",
                          "memory loss", "confusion", "tremor", "weakness in limbs",
                          "difficulty speaking", "vision changes", "loss of balance",
                          "dizziness", "paralysis", "blackout"),
            "HIGH");

        add("Gastroenterologist",
            "Digestive System & GI Tract Specialist",
            Arrays.asList("stomach pain", "abdominal pain", "nausea", "vomiting", "diarrhoea",
                          "constipation", "bloating", "heartburn", "acid reflux",
                          "blood in stool", "difficulty swallowing", "weight loss",
                          "jaundice", "indigestion"),
            "MODERATE");

        add("Pulmonologist",
            "Lungs & Respiratory System Specialist",
            Arrays.asList("cough", "chronic cough", "shortness of breath", "wheezing",
                          "chest pain on breathing", "coughing blood", "sputum",
                          "difficulty breathing", "breathlessness", "asthma symptoms",
                          "sleep apnea", "snoring", "low oxygen"),
            "HIGH");

        add("Dermatologist",
            "Skin, Hair & Nail Specialist",
            Arrays.asList("rash", "itching", "skin lesion", "acne", "eczema",
                          "psoriasis", "hair loss", "nail changes", "mole changes",
                          "hives", "dry skin", "skin darkening", "blisters", "warts"),
            "LOW");

        add("Endocrinologist",
            "Hormones & Metabolic Disorders Specialist",
            Arrays.asList("excessive thirst", "frequent urination", "weight gain", "weight loss",
                          "fatigue", "hair thinning", "cold intolerance", "heat intolerance",
                          "diabetes symptoms", "thyroid swelling", "irregular periods",
                          "excessive sweating", "mood swings", "high blood sugar"),
            "MODERATE");

        add("Orthopaedic Surgeon",
            "Bones, Joints & Musculoskeletal Specialist",
            Arrays.asList("joint pain", "knee pain", "back pain", "neck pain",
                          "fracture", "bone pain", "muscle pain", "swollen joint",
                          "limited movement", "stiffness", "sports injury",
                          "hip pain", "shoulder pain", "spine pain"),
            "MODERATE");

        add("Psychiatrist",
            "Mental Health & Psychiatric Disorders Specialist",
            Arrays.asList("depression", "anxiety", "panic attacks", "hallucinations",
                          "delusions", "mood swings", "suicidal thoughts", "insomnia",
                          "eating disorder", "obsessive thoughts", "phobia",
                          "schizophrenia", "bipolar", "psychosis", "stress"),
            "HIGH");

        add("Ophthalmologist",
            "Eye & Vision Specialist",
            Arrays.asList("blurred vision", "double vision", "eye pain", "eye redness",
                          "vision loss", "floaters", "flashes of light",
                          "watery eyes", "dry eyes", "sensitivity to light",
                          "itchy eyes", "discharge from eyes"),
            "MODERATE");

        add("ENT Specialist",
            "Ear, Nose & Throat Specialist",
            Arrays.asList("ear pain", "hearing loss", "ringing in ears", "tinnitus",
                          "sore throat", "runny nose", "blocked nose", "sinusitis",
                          "voice hoarseness", "difficulty swallowing",
                          "frequent nosebleeds", "sneezing", "nasal polyps"),
            "MODERATE");

        add("Urologist",
            "Urinary Tract & Male Reproductive Specialist",
            Arrays.asList("burning urination", "frequent urination", "blood in urine",
                          "lower back pain", "pelvic pain", "kidney stone symptoms",
                          "urinary incontinence", "difficulty urinating",
                          "urinary tract infection", "testicular pain"),
            "MODERATE");

        add("Gynaecologist",
            "Female Reproductive Health Specialist",
            Arrays.asList("irregular periods", "pelvic pain", "vaginal discharge",
                          "missed period", "pregnancy symptoms", "ovarian cyst",
                          "endometriosis", "heavy bleeding", "menstrual cramps",
                          "fertility issues", "menopause symptoms"),
            "MODERATE");

        add("Haematologist",
            "Blood Disorders Specialist",
            Arrays.asList("fatigue", "easy bruising", "excessive bleeding",
                          "anaemia", "low platelets", "swollen lymph nodes",
                          "pale skin", "dizziness", "blood clots",
                          "leukaemia symptoms", "frequent infections"),
            "HIGH");

        add("Oncologist",
            "Cancer Specialist",
            Arrays.asList("unexplained weight loss", "persistent fatigue", "lump",
                          "unexplained bleeding", "night sweats", "persistent pain",
                          "skin changes", "chronic cough", "difficulty swallowing"),
            "HIGH");

        add("General Physician",
            "Primary Care & General Medicine",
            Arrays.asList("fever", "cold", "flu", "body ache", "weakness",
                          "mild cough", "mild headache", "sore throat",
                          "general fatigue", "loss of appetite", "mild nausea"),
            "LOW");
    }

    private static void add(String specialist, String desc,
                             List<String> symptoms, String urgency) {
        profiles.add(new SymptomProfile(specialist, desc, symptoms, urgency));
    }

    public static List<SymptomProfile> getProfiles() {
        return profiles;
    }
}
