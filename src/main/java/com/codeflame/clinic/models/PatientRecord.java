
package com.codeflame.clinic.models;

public class PatientRecord {

    private int id;
    private int tokenNumber;
    private String patientName;
    private int age;
    private String mobile;
    private String symptoms;
    private String status;

    public PatientRecord(int id, int tokenNumber, String patientName,
                         int age, String mobile,
                         String symptoms, String status) {

        this.id = id;
        this.tokenNumber = tokenNumber;
        this.patientName = patientName;
        this.age = age;
        this.mobile = mobile;
        this.symptoms = symptoms;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getMobile() {
        return mobile;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public String getStatus() {
        return status;
    }
}
