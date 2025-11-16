package com.tnsif.placementservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "placements")
public class Placement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String registerNumber;
    private String department;
    private double cgpa;
    private String companyName;
    private String jobRole;
    private String placementStatus;

    public Placement() {}

    public Placement(String studentName, String registerNumber, String department, double cgpa,
                     String companyName, String jobRole, String placementStatus) {
        this.studentName = studentName;
        this.registerNumber = registerNumber;
        this.department = department;
        this.cgpa = cgpa;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.placementStatus = placementStatus;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }

    public String getPlacementStatus() { return placementStatus; }
    public void setPlacementStatus(String placementStatus) { this.placementStatus = placementStatus; }
}