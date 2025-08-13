package com.example.universityapp;

import com.example.universityapp.model.Student;
import com.example.universityapp.model.StudyProfile;
import com.example.universityapp.model.University;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        University upv = new University("UNI-001", "Universitat Politècnica de València", "UPV", 1968, StudyProfile.ENGINEERING);
        University uv  = new University("UNI-002", "Universitat de València", "UV", 1499, StudyProfile.MEDICINE);
        University itmo = new University()
                .setId("UNI-003")
                .setFullName("ITMO University")
                .setShortName("ITMO")
                .setYearOfFoundation(1900)
                .setMainProfile(StudyProfile.COMPUTER_SCIENCE);

        List<University> universities = List.of(upv, uv, itmo);

        List<Student> students = new ArrayList<>();
        students.add(new Student("Ana García", "UNI-001", 2, 8.6f));
        students.add(new Student("Daria Ivanova", "UNI-002", 1, 9.1f));
        students.add(new Student()
                .setFullName("Luis Pérez")
                .setUniversityId("UNI-001")
                .setCurrentCourseNumber(3)
                .setAvgExamScore(7.8f));

        System.out.println("=== Universities ===");
        universities.forEach(System.out::println);

        System.out.println("\n=== Students ===");
        students.forEach(System.out::println);
    }
}
