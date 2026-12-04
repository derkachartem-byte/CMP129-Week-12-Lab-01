import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;


public class CalculatorApp extends Application{
    private double firstOperand = 0;
    private String operator = "";
    private boolean startNewNumber = true;
    public static void main(String[] args){
        launch(args);
    }
    @Override 
    public void start(Stage primaryStage){

        primaryStage.setTitle("Calculator");

        TextField inputField = new TextField("");
        inputField.setEditable(false);
        inputField.setAlignment(Pos.CENTER_RIGHT);
        inputField.setPrefHeight(45);

        Button one = new Button("1");
        Button two = new Button("2");
        Button three = new Button("3");
        Button four = new Button("4");
        Button five = new Button("5");
        Button six = new Button("6");
        Button seven = new Button("7");
        Button eight = new Button("8");
        Button nine = new Button("9");
        Button zero = new Button("0");
        Button plus = new Button("+");
        Button subtract = new Button("-");
        Button multiply = new Button("*");
        Button divide = new Button("/");
        Button equals = new Button("=");
        Button clear = new Button("C");

        one.setPrefSize(30, 30);
        two.setPrefSize(30, 30);
        three.setPrefSize(30, 30);
        four.setPrefSize(30, 30);
        five.setPrefSize(30, 30);
        six.setPrefSize(30, 30);
        seven.setPrefSize(30, 30);
        eight.setPrefSize(30, 30);
        nine.setPrefSize(30, 30);
        zero.setPrefSize(30, 30);
        plus.setPrefSize(30, 30);
        subtract.setPrefSize(30, 30);
        multiply.setPrefSize(30, 30);
        divide.setPrefSize(30, 30);
        equals.setPrefSize(30, 30);
        clear.setPrefSize(30, 30);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(inputField, 0, 0, 5, 1);
        grid.add(seven, 1, 1);
        grid.add(four, 1, 2);
        grid.add(one, 1, 3);
        grid.add(clear, 1, 4);
        grid.add(eight, 2, 1);
        grid.add(five, 2, 2);
        grid.add(two, 2, 3);
        grid.add(zero, 2, 4);
        grid.add(nine, 3, 1);
        grid.add(six, 3, 2);
        grid.add(three, 3, 3);
        grid.add(equals, 3, 4);
        grid.add(plus, 4, 1);
        grid.add(subtract, 4, 2);
        grid.add(multiply, 4, 3);
        grid.add(divide, 4, 4);

        EventHandler<ActionEvent> buttonHandler = new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent event) {
                Button sourceButton = (Button) event.getSource();
                String buttonText = sourceButton.getText();
                if (startNewNumber) {
                    inputField.setText("");
                    startNewNumber = false;
                }
                inputField.appendText(buttonText);
            }
        };

        one.setOnAction(buttonHandler);
        two.setOnAction(buttonHandler);
        three.setOnAction(buttonHandler);
        four.setOnAction(buttonHandler);
        five.setOnAction(buttonHandler);
        six.setOnAction(buttonHandler);
        seven.setOnAction(buttonHandler);
        eight.setOnAction(buttonHandler);
        nine.setOnAction(buttonHandler);
        zero.setOnAction(buttonHandler);

        EventHandler<ActionEvent> operatorHandler = new EventHandler<ActionEvent>(){
            @Override 
            public void handle(ActionEvent event){
                if (!inputField.getText().isEmpty()) {
                    firstOperand = Double.parseDouble(inputField.getText());
                    Button sourceButton = (Button) event.getSource();
                    operator = sourceButton.getText();
                    startNewNumber = true;
                }
            }
        };

        plus.setOnAction(operatorHandler);
        subtract.setOnAction(operatorHandler);
        multiply.setOnAction(operatorHandler);
        divide.setOnAction(operatorHandler);

        equals.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if (!inputField.getText().isEmpty() && !operator.isEmpty()) {
                    double secondOperand = Double.parseDouble(inputField.getText());
                    double result = 0;
                    switch (operator) {
                        case "+":
                            result = firstOperand + secondOperand;
                            break;
                        case "-":
                            result = firstOperand - secondOperand;
                            break;
                        case "*":
                            result = firstOperand * secondOperand;
                            break;
                        case "/":
                            if (secondOperand != 0) {
                                result = firstOperand / secondOperand;
                            } else {
                                inputField.setText("Error");
                                return;
                            }
                            break;
                    }
                    inputField.setText(String.valueOf(result));
                    operator = "";
                    startNewNumber = true;
                }
            }
        });

        clear.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                inputField.setText("");
                firstOperand = 0;
                operator = "";
                startNewNumber = true;
            }
        });

        VBox layout = new VBox(10);
        layout.getChildren().addAll(grid);
        Scene scene = new Scene(layout, 200, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
}
