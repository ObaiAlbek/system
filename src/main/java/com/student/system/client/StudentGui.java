package com.student.system.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.system.model.Student;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class StudentGui extends Application {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String API_URL = "http://localhost:8080/api/v1/students";

    private TableView<Student> table = new TableView<>();
    private ObservableList<Student> data = FXCollections.observableArrayList();

    // Felder
    private TextField txtVorname = new TextField();
    private TextField txtNachname = new TextField();
    private TextField txtEmail = new TextField();
    private TextField txtAddress = new TextField();
    private ComboBox<String> cmbGender = new ComboBox<>();
    private CheckBox chkMaths = new CheckBox("Maths");
    private CheckBox chkGames = new CheckBox("Games");
    private CheckBox chkDataScience = new CheckBox("Data Sci");

    private Long currentStudentId = null;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Student Management System 2026 - Dark Edition");

        // --- 1. Tabelle konfigurieren (MIT ALLEN SPALTEN) ---
        TableColumn<Student, Long> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Student, String> colVorname = new TableColumn<>("Vorname");
        colVorname.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        
        TableColumn<Student, String> colNachname = new TableColumn<>("Nachname");
        colNachname.setCellValueFactory(new PropertyValueFactory<>("surname"));

        TableColumn<Student, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        // --- NEU: Diese Spalten hatten gefehlt ---
        TableColumn<Student, String> colAddress = new TableColumn<>("Adresse");
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        TableColumn<Student, String> colGender = new TableColumn<>("Gender");
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));

        // Für Fächer machen wir eine schlaue Spalte, die alles zusammenfasst
        TableColumn<Student, String> colSubjects = new TableColumn<>("Fächer");
        colSubjects.setCellValueFactory(cellData -> {
            Student s = cellData.getValue();
            String subjects = "";
            if (s.isMaths()) subjects += "Math ";
            if (s.isGames()) subjects += "Games ";
            if (s.isDataScience()) subjects += "DataSci";
            return new javafx.beans.property.SimpleStringProperty(subjects.trim());
        });

        TableColumn<Student, Void> colAction = new TableColumn<>("Aktion");
        colAction.setCellFactory(getDeleteButtonCellFactory());

        // WICHTIG: Hier alle neuen Spalten in die Liste packen
        table.getColumns().setAll(colId, colVorname, colNachname, colEmail, colAddress, colGender, colSubjects, colAction);
        table.setItems(data);

        // MODERN: Tabelle nutzt die volle Breite!
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Listener für Edit
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) fillForm(newSelection);
        });

        // --- 2. Formular (Card Layout) ---
        GridPane formGrid = new GridPane();
        formGrid.setHgap(15); 
        formGrid.setVgap(15); 
        formGrid.setPadding(new Insets(20));
        
        // Styling für Labels damit sie im Dark Mode lesbar sind
        Label lblVorname = new Label("Vorname:"); lblVorname.setStyle("-fx-text-fill: white;");
        Label lblNachname = new Label("Nachname:"); lblNachname.setStyle("-fx-text-fill: white;");
        Label lblEmail = new Label("Email:"); lblEmail.setStyle("-fx-text-fill: white;");
        Label lblAddress = new Label("Adresse:"); lblAddress.setStyle("-fx-text-fill: white;");
        Label lblGender = new Label("Gender:"); lblGender.setStyle("-fx-text-fill: white;");
        Label lblSubjects = new Label("Fächer:"); lblSubjects.setStyle("-fx-text-fill: white;");

        formGrid.add(lblVorname, 0, 0); formGrid.add(styledTextField(txtVorname), 1, 0);
        formGrid.add(lblNachname, 2, 0); formGrid.add(styledTextField(txtNachname), 3, 0);
        formGrid.add(lblEmail, 0, 1); formGrid.add(styledTextField(txtEmail), 1, 1);
        formGrid.add(lblAddress, 2, 1); formGrid.add(styledTextField(txtAddress), 3, 1);
        
        cmbGender.getItems().addAll("Male", "Female", "Diverse");
        cmbGender.setValue("Male");
        formGrid.add(lblGender, 0, 2); formGrid.add(cmbGender, 1, 2);

        // Checkboxen Styling
        chkMaths.setStyle("-fx-text-fill: white;");
        chkGames.setStyle("-fx-text-fill: white;");
        chkDataScience.setStyle("-fx-text-fill: white;");
        HBox subjectsBox = new HBox(15, chkMaths, chkGames, chkDataScience);
        formGrid.add(lblSubjects, 0, 3); formGrid.add(subjectsBox, 1, 3, 3, 1);

        // --- 3. Buttons ---
        Button btnAdd = createModernButton("Add New", "#27ae60");
        btnAdd.setOnAction(e -> addStudent());

        Button btnUpdate = createModernButton("Update Selected", "#f39c12");
        btnUpdate.setOnAction(e -> updateStudent());

        Button btnClear = createModernButton("Clear Form", "#7f8c8d");
        btnClear.setOnAction(e -> clearFields());

        HBox buttonBox = new HBox(20, btnAdd, btnUpdate, btnClear);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20));

        // Container für das Formular (Sieht aus wie eine Karte)
        VBox formContainer = new VBox(formGrid, buttonBox);
        formContainer.setStyle("-fx-background-color: #2c3e50; -fx-background-radius: 10 10 0 0; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 10, 0, 0, -5);");
        formContainer.setPadding(new Insets(10));

        // --- 4. Layout ---
        BorderPane layout = new BorderPane();
        layout.setCenter(table);
        layout.setBottom(formContainer);
        layout.setStyle("-fx-background-color: #34495e;"); // Gesamthintergrund Dunkel

        Scene scene = new Scene(layout, 1100, 700);
        
        // CSS INJECTION (Trick für Dark Mode Table)
        scene.getStylesheets().add("data:text/css," + 
                ".table-view { -fx-base: #2c3e50; -fx-control-inner-background: #2c3e50; -fx-background-color: #2c3e50; -fx-table-cell-border-color: transparent; }" +
                ".table-view .column-header-background { -fx-background-color: #2c3e50; }" +
                ".table-view .column-header, .table-view .filler { -fx-background-color: #34495e; -fx-border-color: #2c3e50; }" +
                ".table-view .column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
                ".table-row-cell { -fx-background-color: #2c3e50; -fx-text-fill: white; }" +
                ".table-row-cell:odd { -fx-background-color: #34495e; }" +
                ".table-row-cell:selected { -fx-background-color: #3498db; }" +
                ".text-field { -fx-background-color: #34495e; -fx-text-fill: white; -fx-prompt-text-fill: gray; }" +
                ".text-field:focused { -fx-background-color: #34495e; -fx-border-color: #3498db; }" +
                ".combo-box { -fx-background-color: #34495e; -fx-mark-color: white; } .combo-box .list-cell { -fx-text-fill: white; }" 
        );

        primaryStage.setScene(scene);
        primaryStage.show();

        loadData();
    }

    // --- Helper für schönes Design ---
    private TextField styledTextField(TextField tf) {
        tf.setPrefHeight(35); // Höhere Input Felder wirken moderner
        return tf;
    }

    private Button createModernButton(String text, String colorHex) {
        Button btn = new Button(text);
        // Modernes Flat Design
        String styleNormal = "-fx-background-color: " + colorHex + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 5; -fx-cursor: hand;";
        String styleHover = "-fx-background-color: derive(" + colorHex + ", 20%); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 5; -fx-cursor: hand;";
        
        btn.setStyle(styleNormal);
        
        // Hover Effekt
        btn.setOnMouseEntered(e -> btn.setStyle(styleHover));
        btn.setOnMouseExited(e -> btn.setStyle(styleNormal));
        btn.setMinWidth(120);
        btn.setMinHeight(40);
        return btn;
    }

    // --- Button Factory für Tabelle ---
    private Callback<TableColumn<Student, Void>, TableCell<Student, Void>> getDeleteButtonCellFactory() {
        return param -> new TableCell<>() {
            private final Button btnDelete = new Button("DELETE");

            {
                btnDelete.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-size: 10px; -fx-font-weight: bold; -fx-background-radius: 3; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    deleteStudent(student.getId());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btnDelete);
                }
            }
        };
    }

    // --- Formular Logik ---
    private void fillForm(Student s) {
        currentStudentId = s.getId();
        txtVorname.setText(s.getFirstName());
        txtNachname.setText(s.getSurname());
        txtEmail.setText(s.getEmail());
        txtAddress.setText(s.getAddress());
        cmbGender.setValue(s.getGender());
        chkMaths.setSelected(s.isMaths());
        chkGames.setSelected(s.isGames());
        chkDataScience.setSelected(s.isDataScience());
    }

    // --- API Calls (Standard) ---
    private void loadData() {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL)).GET().build();
        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(response -> {
                    if (response.statusCode() == 200) {
                        try {
                            List<Student> students = objectMapper.readValue(response.body(), new TypeReference<List<Student>>(){});
                            Platform.runLater(() -> {
                                data.clear();
                                data.addAll(students);
                            });
                        } catch (Exception e) { e.printStackTrace(); }
                    }
                });
    }

    private void addStudent() { sendRequest(API_URL, "POST"); }
    private void updateStudent() { 
        if (currentStudentId != null) sendRequest(API_URL + "/" + currentStudentId, "PUT"); 
    }
    private void deleteStudent(Long id) {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL + "/" + id)).DELETE().build();
        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(r -> Platform.runLater(() -> { loadData(); clearFields(); }));
    }

    private void sendRequest(String url, String method) {
        try {
            Student s = Student.builder()
                    .firstName(txtVorname.getText()).surname(txtNachname.getText())
                    .email(txtEmail.getText().trim()).address(txtAddress.getText())
                    .gender(cmbGender.getValue())
                    .maths(chkMaths.isSelected()).games(chkGames.isSelected()).dataScience(chkDataScience.isSelected())
                    .build();
            String json = objectMapper.writeValueAsString(s);
            HttpRequest.Builder builder = HttpRequest.newBuilder().uri(URI.create(url)).header("Content-Type", "application/json");
            if (method.equals("POST")) builder.POST(HttpRequest.BodyPublishers.ofString(json));
            else if (method.equals("PUT")) builder.PUT(HttpRequest.BodyPublishers.ofString(json));
            
            httpClient.sendAsync(builder.build(), HttpResponse.BodyHandlers.ofString())
                    .thenAccept(r -> Platform.runLater(() -> { 
                        if(r.statusCode() == 200 || r.statusCode() == 201) { loadData(); clearFields(); }
                        else showAlert("Info", r.body());
                    }));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void clearFields() {
        currentStudentId = null;
        txtVorname.clear(); txtNachname.clear(); txtEmail.clear(); txtAddress.clear();
        chkMaths.setSelected(false); chkGames.setSelected(false); chkDataScience.setSelected(false);
        table.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title); alert.setHeaderText(null); alert.setContentText(content);
        alert.showAndWait();
    }
}