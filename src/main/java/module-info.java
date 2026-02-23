module org.example.oopjavafxbg {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.oopjavafxbg to javafx.fxml;
    exports org.example.oopjavafxbg;
}