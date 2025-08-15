
package com.asif.cse.doctor_prescription;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
public class Prescription {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String patientName;
    private double patientAge;
    private String patientGender;
    private String patientDiagnosis;
    private String patientMedicins;
    private String patientNextVisitDate;
    private String createdDate;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public double getPatientAge() {
        return patientAge;
    }

    public void setPatientAge(double patientAge) {
        this.patientAge = patientAge;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPatientDiagnosis() {
        return patientDiagnosis;
    }

    public void setPatientDiagnosis(String patientDiagnosis) {
        this.patientDiagnosis = patientDiagnosis;
    }

    public String getPatientMedicins() {
        return patientMedicins;
    }

    public void setPatientMedicins(String patientMedicins) {
        this.patientMedicins = patientMedicins;
    }

    public String getPatientNextVisitDate() {
        return patientNextVisitDate;
    }

    public void setPatientNextVisitDate(String patientNextVisitDate) {
        this.patientNextVisitDate = patientNextVisitDate;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
    
    
}
