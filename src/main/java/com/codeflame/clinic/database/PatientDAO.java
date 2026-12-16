
package com.codeflame.clinic.database;

import com.codeflame.clinic.models.Patient;
import com.codeflame.clinic.models.PatientRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    // Register patient and generate token
    public int addPatient(Patient patient) throws SQLException {

        String tokenQuery = """
                SELECT COALESCE(MAX(token_number), 0) + 1
                FROM patients
                WHERE queue_date = date('now')
                """;

        String insertQuery = """
                INSERT INTO patients
                (token_number, patient_name, age, mobile, symptoms)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = Database.getConnection()) {

            int tokenNumber;

            try (PreparedStatement tokenStatement = connection.prepareStatement(tokenQuery);
                    ResultSet result = tokenStatement.executeQuery()) {

                tokenNumber = result.getInt(1);
            }

            try (PreparedStatement statement = connection.prepareStatement(insertQuery)) {

                statement.setInt(1, tokenNumber);
                statement.setString(2, patient.getPatientName());
                statement.setInt(3, patient.getAge());
                statement.setString(4, patient.getMobile());
                statement.setString(5, patient.getSymptoms());

                statement.executeUpdate();
            }

            return tokenNumber;
        }
    }

    // Fetch all patients
    public List<PatientRecord> getAllPatients() throws SQLException {

        List<PatientRecord> patients = new ArrayList<>();

        String query = """
                SELECT id, token_number, patient_name, age,
                       mobile, symptoms, status
                FROM patients
                ORDER BY id DESC
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                PatientRecord patient = new PatientRecord(
                        result.getInt("id"),
                        result.getInt("token_number"),
                        result.getString("patient_name"),
                        result.getInt("age"),
                        result.getString("mobile"),
                        result.getString("symptoms"),
                        result.getString("status"));

                patients.add(patient);
            }
        }

        return patients;
    }

    // Find the first waiting patient
    public PatientRecord getNextWaitingPatient() throws SQLException {

        String query = """
                SELECT id, token_number, patient_name, age,
                       mobile, symptoms, status
                FROM patients
                WHERE status = 'WAITING'
                AND queue_date = date('now')
                ORDER BY id ASC
                LIMIT 1
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                return new PatientRecord(
                        result.getInt("id"),
                        result.getInt("token_number"),
                        result.getString("patient_name"),
                        result.getInt("age"),
                        result.getString("mobile"),
                        result.getString("symptoms"),
                        result.getString("status"));
            }
        }

        return null;
    }

    // Update patient status
    public void updatePatientStatus(int patientId, String status)
            throws SQLException {

        String query = """
                UPDATE patients
                SET status = ?
                WHERE id = ?
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, status);
            statement.setInt(2, patientId);

            statement.executeUpdate();
        }
    }

    // Get total patients registered today
    public int getTotalPatients() throws SQLException {

        String query = """
                SELECT COUNT(*)
                FROM patients
                WHERE queue_date = date('now')
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet result = statement.executeQuery()) {

            return result.getInt(1);
        }
    }

    // Get waiting patients count
    public int getWaitingPatients() throws SQLException {

        String query = """
                SELECT COUNT(*)
                FROM patients
                WHERE status = 'WAITING'
                AND queue_date = date('now')
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet result = statement.executeQuery()) {

            return result.getInt(1);
        }
    }

    // Get patients currently in consultation
    public int getInProgressPatients() throws SQLException {

        String query = """
                SELECT COUNT(*)
                FROM patients
                WHERE status = 'IN_PROGRESS'
                AND queue_date = date('now')
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet result = statement.executeQuery()) {

            return result.getInt(1);
        }
    }

    // Get completed patients count
    public int getCompletedPatients() throws SQLException {

        String query = """
                SELECT COUNT(*)
                FROM patients
                WHERE status = 'COMPLETED'
                AND queue_date = date('now')
                """;

        try (Connection connection = Database.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet result = statement.executeQuery()) {

            return result.getInt(1);
        }
    }
}
