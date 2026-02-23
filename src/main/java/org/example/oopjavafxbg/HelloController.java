package org.example.oopjavafxbg;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class HelloController {

    @FXML
    private TableView<Student> tableView;
    @FXML
    private TableColumn<Student, Integer> idCol;
    @FXML
    private TableColumn<Student, String> firstNameCol;
    @FXML
    private TableColumn<Student, String> lastNameCol;
    @FXML
    private TableColumn<Student, String> deptCol;
    @FXML
    private TableColumn<Student, String> majorCol;
    @FXML
    private TableColumn<Student, String> emailCol;
    @FXML
    private TableColumn<Student, String> imageCol;

    @FXML
    public TextField firstNameField;
    @FXML
    public TextField lastNameField;
    @FXML
    public TextField deptField;
    @FXML
    public TextField majorField;
    @FXML
    public TextField emailField;
    @FXML
    private TextField imageURLField;
    @FXML
    private ImageView studentImage;


    private ObservableList<Student> data = FXCollections.observableArrayList();
    private int idCounter = 1;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));
        majorCol.setCellValueFactory(new PropertyValueFactory<>("major"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        imageCol.setCellValueFactory(new PropertyValueFactory<>("imageURL"));

        tableView.setItems(data);

        tableView.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, selected) -> {
                    if (selected != null) {
                        firstNameField.setText(selected.getFirstName());
                        lastNameField.setText(selected.getLastName());
                        deptField.setText(selected.getDepartment());
                        majorField.setText(selected.getMajor());
                        emailField.setText(selected.getEmail());
                        imageURLField.setText(selected.getImageURL());

                        if(selected.getImageURL() != null && !selected.getImageURL().isEmpty()) {
                            studentImage.setImage(new Image(selected.getImageURL(), true));
                        }
                    }
                }
        );

        // Preloaded sample data
        data.add(new Student(idCounter++, "John", "Doe", "BCS", "Computer Science", "john@email.com", "https://cdn.pixabay.com/photo/2015/10/05/22/37/blank-profile-picture-973460_1280.png"));
    }

    @FXML
    private void handleAdd() {
        if (firstNameField.getText().isEmpty()) return;
        Student student = new Student(
                idCounter++,
                firstNameField.getText(),
                lastNameField.getText(),
                deptField.getText(),
                majorField.getText(),
                emailField.getText(),
                imageURLField.getText()
        );

        data.add(student);
        clearFields();
    }

    @FXML
    private void handleDelete() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            data.remove(selected);
            clearFields();
        }
    }

    @FXML
    private void handleEdit() {
        Student selected = tableView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            selected.setFirstName(firstNameField.getText());
            selected.setLastName(lastNameField.getText());
            selected.setDepartment(deptField.getText());
            selected.setMajor(majorField.getText());
            selected.setEmail(emailField.getText());
            selected.setImageURL(imageURLField.getText());
            tableView.refresh();
        }
    }

    @FXML
    private void handleClear() {
        clearFields();
    }

    @FXML
    private void handleExit() {
        System.exit(0);
    }

    @FXML
    private void handleAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Student Management System");
        alert.setContentText("CSC 325 JavaFX project\n using JavaFX + CSS.");
        alert.showAndWait();
    }

    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        deptField.clear();
        majorField.clear();
        emailField.clear();
        imageURLField.clear();
    }

}
