package com.example.universityapp.model;
/**
 * RU: Профили обучения с «человеческим» названием на русском (profileName).
 * ES: Perfiles de estudio con nombre "humano" en ruso (profileName).
 */
public enum StudyProfile {
    MEDICINE("Медицина"),
    ENGINEERING("Инженерия"),
    LAW("Юриспруденция"),
    MATHEMATICS("Математика"),
    PHYSICS("Физика"),
    LINGUISTICS("Лингвистика"),
    COMPUTER_SCIENCE("Информатика");

    private final String profileName;

    StudyProfile(String profileName) {
        this.profileName = profileName;
    }

    public String getProfileName() {
        return profileName;
    }
}
