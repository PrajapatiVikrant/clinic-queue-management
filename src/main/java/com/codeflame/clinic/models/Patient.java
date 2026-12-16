
package com.codeflame.clinic.models;

public class Patient {

    private String patientName;
    private int age;
    private String mobile;
    private String symptoms;

    public Patient(String patientName, int age,
                   String mobile, String symptoms) {

        this.patientName = patientName;
        this.age = age;
        this.mobile = mobile;
        this.symptoms = symptoms;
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
}
