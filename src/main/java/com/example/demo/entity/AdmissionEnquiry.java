package com.example.demo.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "admission_enquiry")
public class AdmissionEnquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String address;

    private String mobile;

    private String email;

    private String dob;

    private String qualification;

    // 🔥 COURSE
    private String course;

    // 🔥 ADMISSION YEAR
    private String enquiryYear;

    private String marks;

    private String passoutYear;

    private String yearGap;

    private String gapYears;

    @Column(length = 1000)
    private String goals;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();
    }

    // ================= GETTERS & SETTERS =================

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    // ================= COURSE =================

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // ================= ENQUIRY YEAR =================

    public String getEnquiryYear() {
        return enquiryYear;
    }

    public void setEnquiryYear(String enquiryYear) {
        this.enquiryYear = enquiryYear;
    }

    // ================= MARKS =================

    public String getMarks() {
        return marks;
    }

    public void setMarks(String marks) {
        this.marks = marks;
    }

    // ================= PASSOUT YEAR =================

    public String getPassoutYear() {
        return passoutYear;
    }

    public void setPassoutYear(String passoutYear) {
        this.passoutYear = passoutYear;
    }

    // ================= YEAR GAP =================

    public String getYearGap() {
        return yearGap;
    }

    public void setYearGap(String yearGap) {
        this.yearGap = yearGap;
    }

    // ================= GAP YEARS =================

    public String getGapYears() {
        return gapYears;
    }

    public void setGapYears(String gapYears) {
        this.gapYears = gapYears;
    }

    // ================= GOALS =================

    public String getGoals() {
        return goals;
    }

    public void setGoals(String goals) {
        this.goals = goals;
    }

    // ================= CREATED AT =================

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}