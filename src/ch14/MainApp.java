package ch14;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class MainApp extends Application 
{

    private TaskManager manager = new TaskManager();
    private TableView<Task> table = new TableView<>();

    @Override
    public void start(Stage stage) 
    {

        TableColumn<Task, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<Task, String> subjectCol = new TableColumn<>("Subject");
        subjectCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getSubject()));

        TableColumn<Task, String> dueCol = new TableColumn<>("Due Date");
        dueCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getDueDate().toString()));

        table.getColumns().addAll(titleCol, subjectCol, dueCol);

        TextField titleField = new TextField();
        titleField.setPromptText("Title");

        TextField subjectField = new TextField();
        subjectField.setPromptText("Subject");

        DatePicker datePicker = new DatePicker();

        Button addBtn = new Button("Add Task");
        Button deleteBtn = new Button("Delete Task");

        addBtn.setOnAction(e -> 
        {
            Task task = new Task(
                    titleField.getText(),
                    "",
                    datePicker.getValue(),
                    subjectField.getText()
            );

            manager.addTask(task);
            table.getItems().add(task);

            titleField.clear();
            subjectField.clear();
        });

        deleteBtn.setOnAction(e -> 
        {
            Task selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) 
            {
                manager.removeTask(selected);
                table.getItems().remove(selected);
            }
        });

        HBox inputBox = new HBox(10, titleField, subjectField, datePicker, addBtn, deleteBtn);
        VBox root = new VBox(10, table, inputBox);

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Smart Study Planner");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) 
    {
        launch();
    }
}