package mis.javafxtemperature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * 畫面程式：負責輸入、按鈕事件與顯示結果，計算交給 Temperature 類別。
 */
public class AppTemperature extends Application {

    // 建立一個 Temperature 物件，負責換算與判斷體感
    private Temperature temp = new Temperature();

    @Override
    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setId("mainGrid");
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        Label title = new Label("溫度換算");
        title.setId("titleText");

        Label celsiusLabel = new Label("攝氏溫度 (°C):");
        celsiusLabel.getStyleClass().add("label-default");
        TextField celsiusField = new TextField();
        celsiusField.getStyleClass().add("text-field-default");

        Button convertButton = new Button("換算");
        convertButton.setId("calcButton");

        Label resultLabel = new Label();
        resultLabel.setId("resultText");

        // 按下按鈕：讀取輸入 → 交給 Temperature 計算 → 顯示結果
        convertButton.setOnAction(event -> {
            try {
                // 1. 讀取輸入（溫度可以是小數）
                double c = Double.parseDouble(celsiusField.getText().trim());
                // 2. 把攝氏溫度交給 Temperature 物件
                temp.setCelsius(c);
                // 3. 向 Temperature 物件拿結果，顯示在畫面上
                resultLabel.setText(String.format("%.1f °F，%s", temp.toFahrenheit(), temp.suggest()));
                resultLabel.getStyleClass().removeAll("result-normal", "result-error");
                resultLabel.getStyleClass().add("result-normal");
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入數字！");
                resultLabel.getStyleClass().removeAll("result-normal", "result-error");
                resultLabel.getStyleClass().add("result-error");
            }
        });

        grid.add(title, 0, 0, 2, 1);
        grid.add(celsiusLabel, 0, 1);
        grid.add(celsiusField, 1, 1);
        grid.add(convertButton, 1, 2);
        grid.add(resultLabel, 0, 3, 2, 1);

        Scene scene = new Scene(grid, 380, 280);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
