package gui;

import core.DataProcessor;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class WindowApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("DataProcessor - Вариант 25 (Пропущенные числа в диапазоне)");

        Label inputLabel = new Label("Входные данные (каждое число на новой строке):");
        TextArea inputArea = new TextArea();
        inputArea.setPrefHeight(200);

        Button processButton = new Button("Обработать");
        processButton.setStyle("-fx-font-size: 14px; -fx-padding: 10px;");

        Label outputLabel = new Label("Результат обработки (пропущенные числа):");
        ListView<String> outputList = new ListView<>();
        outputList.setPrefHeight(200);

        Button clearButton = new Button("Очистить");
        clearButton.setStyle("-fx-font-size: 14px; -fx-padding: 10px;");

        processButton.setOnAction(e -> {
            String text = inputArea.getText();
            if (text == null || text.trim().isEmpty()) {
                outputList.getItems().clear();
                outputList.getItems().add("Ошибка: введите данные!");
                return;
            }

            String[] lines = text.split("\\n");
            try {
                List<String> result = DataProcessor.processPipeline(lines);
                outputList.getItems().clear();
                if (result.isEmpty()) {
                    outputList.getItems().add("Пропущенных чисел нет");
                } else {
                    outputList.getItems().addAll(result);
                }
            } catch (Exception ex) {
                outputList.getItems().clear();
                outputList.getItems().add("Ошибка: " + ex.getMessage());
            }
        });

        clearButton.setOnAction(e -> {
            inputArea.clear();
            outputList.getItems().clear();
        });

        VBox buttonBox = new VBox(10, processButton, clearButton);
        buttonBox.setStyle("-fx-padding: 10px;");

        BorderPane root = new BorderPane();
        VBox topBox = new VBox(10, inputLabel, inputArea);
        topBox.setStyle("-fx-padding: 10px;");
        root.setTop(topBox);

        BorderPane centerPane = new BorderPane();
        centerPane.setLeft(buttonBox);

        VBox rightBox = new VBox(10, outputLabel, outputList);
        rightBox.setStyle("-fx-padding: 10px;");
        centerPane.setCenter(rightBox);

        root.setCenter(centerPane);

        Scene scene = new Scene(root, 600, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
