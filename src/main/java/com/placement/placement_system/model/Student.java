package com.placement.placement_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String rollNumber;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private Double cgpa;

    @Column(nullable = false)
    private String phone;

    // ✅ Placement-related fields from first code
    @Column(nullable = false, columnDefinition = "TINYINT DEFAULT 0")
    private Boolean isPlaced = false; // 0 = not placed, 1 = placed

    @Column
    private Double placedPackage;

    @Column
    private String placedCompany;

    // Authentication and resume
    @Column(nullable = false)
    private String password;

    @Column
    private String resumePath;

    // Default constructor
    public Student() {}

    // Constructor
    public Student(String name, String email, String rollNumber, String department,
                   Double cgpa, String phone, String password) {
        this.name = name;
        this.email = email;
        this.rollNumber = rollNumber;
        this.department = department;
        this.cgpa = cgpa;
        this.phone = phone;
        this.password = password;
        this.isPlaced = false; // default not placed
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    // ✅ Placement field getters/setters
    public Boolean getIsPlaced() { return isPlaced; }
    public void setIsPlaced(Boolean isPlaced) { this.isPlaced = isPlaced; }

    public Double getPlacedPackage() { return placedPackage; }
    public void setPlacedPackage(Double placedPackage) { this.placedPackage = placedPackage; }

    public String getPlacedCompany() { return placedCompany; }
    public void setPlacedCompany(String placedCompany) { this.placedCompany = placedCompany; }

    // Password and resume
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", rollNumber='" + rollNumber + '\'' +
                ", department='" + department + '\'' +
                ", cgpa=" + cgpa +
                ", phone='" + phone + '\'' +
                ", isPlaced=" + isPlaced +
                ", placedPackage=" + placedPackage +
                ", placedCompany='" + placedCompany + '\'' +
                ", password='" + password + '\'' +
                ", resumePath='" + resumePath + '\'' +
                '}';
    }
}
