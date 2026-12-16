
package com.codeflame.clinic;

import com.codeflame.clinic.database.Database;
import com.codeflame.clinic.database.PatientDAO;
import com.codeflame.clinic.models.Patient;
import com.codeflame.clinic.models.PatientRecord;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

public class App extends Application {

    private TableView<PatientRecord> patientTable;
    private PatientDAO patientDAO;

    @Override
    public void start(Stage stage) throws Exception {

        Database.initializeDatabase();

        patientDAO = new PatientDAO();

        // Heading
        Label heading = new Label("Clinic Queue Management System");
        heading.setStyle("-fx-font-size: 23px; -fx-font-weight: bold;");

        Label subHeading = new Label("Patient Registration");
        subHeading.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        // Input fields
        TextField nameField = new TextField();
        nameField.setPromptText("Enter patient name");

        TextField ageField = new TextField();
        ageField.setPromptText("Enter age");

        TextField mobileField = new TextField();
        mobileField.setPromptText("Enter mobile number");

        TextArea symptomsField = new TextArea();
        symptomsField.setPromptText("Enter patient symptoms");
        symptomsField.setPrefRowCount(2);
        symptomsField.setWrapText(true);

        // Form
        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(12);

        form.add(new Label("Patient Name:"), 0, 0);
        form.add(nameField, 1, 0);

        form.add(new Label("Age:"), 0, 1);
        form.add(ageField, 1, 1);

        form.add(new Label("Mobile:"), 0, 2);
        form.add(mobileField, 1, 2);

        form.add(new Label("Symptoms:"), 0, 3);
        form.add(symptomsField, 1, 3);

        nameField.setPrefWidth(280);
        ageField.setPrefWidth(280);
        mobileField.setPrefWidth(280);
        symptomsField.setPrefWidth(280);

        // Register button
        Button registerButton = new Button("Register Patient");

        registerButton.setStyle(
            "-fx-background-color: #2563eb;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;"
        );

        Label statusLabel = new Label();

        // Patient table
        patientTable = new TableView<>();

        TableColumn<PatientRecord, Integer> tokenColumn =
                new TableColumn<>("Token");

        tokenColumn.setCellValueFactory(
                new PropertyValueFactory<>("tokenNumber")
        );

        TableColumn<PatientRecord, String> nameColumn =
                new TableColumn<>("Patient Name");

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("patientName")
        );

        TableColumn<PatientRecord, Integer> ageColumn =
                new TableColumn<>("Age");

        ageColumn.setCellValueFactory(
                new PropertyValueFactory<>("age")
        );

        TableColumn<PatientRecord, String> mobileColumn =
                new TableColumn<>("Mobile");

        mobileColumn.setCellValueFactory(
                new PropertyValueFactory<>("mobile")
        );

        TableColumn<PatientRecord, String> symptomsColumn =
                new TableColumn<>("Symptoms");

        symptomsColumn.setCellValueFactory(
                new PropertyValueFactory<>("symptoms")
        );

        TableColumn<PatientRecord, String> statusColumn =
                new TableColumn<>("Status");

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        patientTable.getColumns().addAll(
            tokenColumn,
            nameColumn,
            ageColumn,
            mobileColumn,
            symptomsColumn,
            statusColumn
        );

        patientTable.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        patientTable.setPrefHeight(260);

        Label listHeading = new Label("Registered Patients");
        listHeading.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Refresh patient table
        refreshPatients();

        // Register patient action
        registerButton.setOnAction(event -> {

            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            String mobile = mobileField.getText().trim();
            String symptoms = symptomsField.getText().trim();

            if (name.isEmpty() || ageText.isEmpty()
                    || mobile.isEmpty() || symptoms.isEmpty()) {

                statusLabel.setText("Please fill all fields.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            if (!mobile.matches("[0-9]{10}")) {

                statusLabel.setText("Enter a valid 10-digit mobile number.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            try {
                int age = Integer.parseInt(ageText);

                if (age < 1 || age > 120) {
                    statusLabel.setText("Age must be between 1 and 120.");
                    statusLabel.setStyle("-fx-text-fill: red;");
                    return;
                }

                Patient patient = new Patient(
                    name, age, mobile, symptoms
                );

                int token = patientDAO.addPatient(patient);

                refreshPatients();

                statusLabel.setText(
                    "Patient registered! Token: " + token
                );

                statusLabel.setStyle("-fx-text-fill: green;");

                nameField.clear();
                ageField.clear();
                mobileField.clear();
                symptomsField.clear();

            } catch (NumberFormatException exception) {

                statusLabel.setText("Please enter a valid age.");

            } catch (Exception exception) {

                exception.printStackTrace();
                statusLabel.setText("Error saving patient.");
            }
        });

        // Main layout
        VBox root = new VBox(15);

        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(25));

        root.getChildren().addAll(
            heading,
            new Separator(),
            subHeading,
            form,
            registerButton,
            statusLabel,
            new Separator(),
            listHeading,
            patientTable
        );

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 1000, 750);

        stage.setTitle("Clinic Queue Management");
        stage.setScene(scene);
        stage.show();
    }

    // Load patient records into table
    private void refreshPatients() throws Exception {

        List<PatientRecord> records =
                patientDAO.getAllPatients();

        ObservableList<PatientRecord> data =
                FXCollections.observableArrayList(records);

        patientTable.setItems(data);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
