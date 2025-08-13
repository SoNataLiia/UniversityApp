package com.example.universityapp.model;

import java.util.Objects;

public class Student {
    private String fullName;
    private String universityId;
    private int currentCourseNumber;
    private float avgExamScore;

    public Student() {}

    public Student(String fullName, String universityId, int currentCourseNumber, float avgExamScore) {
        this.fullName = fullName;
        this.universityId = universityId;
        this.currentCourseNumber = currentCourseNumber;
        this.avgExamScore = avgExamScore;
    }

    public String getFullName() { return fullName; }
    public String getUniversityId() { return universityId; }
    public int getCurrentCourseNumber() { return currentCourseNumber; }
    public float getAvgExamScore() { return avgExamScore; }

    public Student setFullName(String fullName) { this.fullName = fullName; return this; }
    public Student setUniversityId(String universityId) { this.universityId = universityId; return this; }
    public Student setCurrentCourseNumber(int currentCourseNumber) { this.currentCourseNumber = currentCourseNumber; return this; }
    public Student setAvgExamScore(float avgExamScore) { this.avgExamScore = avgExamScore; return this; }

    @Override public String toString() {
        return "Student{" +
                "fullName='" + fullName + '\'' +
                ", universityId='" + universityId + '\'' +
                ", currentCourseNumber=" + currentCourseNumber +
                ", avgExamScore=" + avgExamScore +
                '}';
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(fullName, student.fullName) &&
                Objects.equals(universityId, student.universityId);
    }

    @Override public int hashCode() { return Objects.hash(fullName, universityId); }
}
