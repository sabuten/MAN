module org.project.reflect {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.project.reflect to javafx.fxml;
    exports org.project.reflect;
}