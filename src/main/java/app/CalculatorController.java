package app;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {
    @FXML private TextField display;
    private double currentResult = 0;
    private String pendingOperator = "";
    private boolean startNewNumber = true;

    @FXML
    private void handleDigit(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();
        if (startNewNumber) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + digit);
        }
    }

    @FXML
    private void handleOperator(ActionEvent event) {
        if (!startNewNumber && !pendingOperator.isEmpty()) {
            calculate();
        }
        if (startNewNumber && !display.getText().isEmpty()) {
            currentResult = Double.parseDouble(display.getText());
        } else if (!display.getText().isEmpty()) {
            currentResult = Double.parseDouble(display.getText());
        }
        pendingOperator = ((Button) event.getSource()).getText();
        startNewNumber = true;
    }

    @FXML
    private void handleEquals(ActionEvent event) {
        calculate();
        pendingOperator = "";
        startNewNumber = true;
    }

    private void calculate() {
        if (pendingOperator.isEmpty() || display.getText().isEmpty()) return;
        double secondOperand = Double.parseDouble(display.getText());
        try {
            switch (pendingOperator) {
                case "+" -> currentResult += secondOperand;
                case "-" -> currentResult -= secondOperand;
                case "*" -> currentResult *= secondOperand;
                case "/" -> {
                    if (secondOperand == 0) throw new ArithmeticException("Деление на ноль!");
                    currentResult /= secondOperand;
                }
            }
            display.setText(String.valueOf(currentResult));
        } catch (ArithmeticException e) {
            showError(e.getMessage());
            currentResult = 0;
            display.setText("");
            startNewNumber = true;
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {
        display.setText("");
        currentResult = 0;
        pendingOperator = "";
        startNewNumber = true;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}