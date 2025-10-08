package task1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 6237800
 */
public class Task2 extends Application {
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) {
        
        double[] totals = new double[3];
        
        double[] bPrices = {2.50, 2.00, 1.75, 2.95, 1.5, 2.5};
        double[] aPrices = {4.50, 3.75, 5.25, 3.00, 6.95};
        double[] mcPrices = {15.00, 13.50, 13.95, 11.90, 18.99, 11.75, 12.25};
        double[] dPrices = {5.95, 4.50, 4.75, 3.25, 5.98};
        
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);
        gp.setPadding(new Insets(25, 25, 25, 25));
        
        Label l1 = new Label("Beverages: ");
        gp.add(l1, 0, 0);
        ComboBox beverages = new ComboBox();
        gp.add(beverages, 1, 0);
        beverages.getItems().addAll("Coffee 2.50", "Tea 2.00", "Soft Drink 1.75", "Water 2.95", "Milk 1.50", "Juice 2.50");
        
        Label l2 = new Label("Appetizers: ");
        gp.add(l2, 0, 1);
        ComboBox appetizers = new ComboBox();
        gp.add(appetizers, 1, 1);
        appetizers.getItems().addAll("Soup 4.50", "Salad 3.75", "Spring Rolls 5.25", "Garlic Bread, 3.00", "Chips & Salsa 6.95");
        
        Label l3 = new Label("Main Course: ");
        gp.add(l3, 0, 2);
        ComboBox mainCourse = new ComboBox();
        gp.add(mainCourse, 1, 2);
        mainCourse.getItems().addAll("Steak 15.00", "Grilled Chicken 13.50", "Chicken Alfredo 13.95", "Turkey Club 11.90", "Shrimp Scampi 18.99", "Pasta 11.75", "Fish & Chips 12.25");
        
        Label l4 = new Label("Dessert: ");
        gp.add(l4, 0, 3);
        ComboBox dessert = new ComboBox();
        gp.add(dessert, 1, 3);
        dessert.getItems().addAll("Apple Pie 5.95", "Carrot Cake 4.50", "Mud Pie 4.75", "Pudding 3.25", "Apple Crisp 5.98");
        
        Label l5 = new Label("Tip percentage: ");
        gp.add(l5, 0, 4);
        
        Slider slider = new Slider(0, 20, 10);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMinorTickCount(4);
        slider.snapToTicksProperty().set(true);
        gp.add(slider, 1, 4);
        
        Button clear = new Button("clear");
        gp.add(clear, 0, 5);
        
        Label lsubTotal = new Label("SubTotal: 0.00");
        gp.add(lsubTotal, 0, 6);
        
        Label tax = new Label("Tax: 0.00");
        gp.add(tax, 0, 7);
        
        Label tip = new Label("Tip: 0%");
        gp.add(tip, 0, 8);
        
        Label ltotal = new Label("Total: 0.00");
        gp.add(ltotal, 0, 9);
        
        slider.valueProperty().addListener((ov, oldvalue, newvalue) -> {
            tip.setText("Tip: " + slider.getValue() + "%");
            totals[2] = totals[0] + slider.getValue() * totals[0] * 0.01 + totals[1];
            ltotal.setText("Total: " + totals[2]);
        });
        
        beverages.setOnAction(e -> {
            totals[0] = 0;
            if(beverages.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += bPrices[beverages.getSelectionModel().getSelectedIndex()];
            }
            if(appetizers.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += aPrices[appetizers.getSelectionModel().getSelectedIndex()];
            }
            if(mainCourse.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += mcPrices[mainCourse.getSelectionModel().getSelectedIndex()];
            }
            if(dessert.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += dPrices[dessert.getSelectionModel().getSelectedIndex()];
            }
            totals[1] = totals[0] * 0.15;
            totals[2] = totals[0] + slider.getValue() * totals[0] * 0.01 + totals[1];
            
            lsubTotal.setText("Subtotal: " + totals[0]);
            tax.setText("Tax: " + totals[1]);
            ltotal.setText("Total: " + totals[2]);
       });
        
        appetizers.setOnAction(e -> {
            totals[0] = 0;
            if(beverages.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += bPrices[beverages.getSelectionModel().getSelectedIndex()];
            }
            if(appetizers.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += aPrices[appetizers.getSelectionModel().getSelectedIndex()];
            }
            if(mainCourse.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += mcPrices[mainCourse.getSelectionModel().getSelectedIndex()];
            }
            if(dessert.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += dPrices[dessert.getSelectionModel().getSelectedIndex()];
            }
            totals[1] = totals[0] * 0.15;
            totals[2] = totals[0] + slider.getValue() * totals[0] * 0.01 + totals[1];
            
            lsubTotal.setText("Subtotal: " + totals[0]);
            tax.setText("Tax: " + totals[1]);
            ltotal.setText("Total: " + totals[2]);
       });
         
        mainCourse.setOnAction(e -> {
            totals[0] = 0;
            if(beverages.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += bPrices[beverages.getSelectionModel().getSelectedIndex()];
            }
            if(appetizers.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += aPrices[appetizers.getSelectionModel().getSelectedIndex()];
            }
            if(mainCourse.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += mcPrices[mainCourse.getSelectionModel().getSelectedIndex()];
            }
            if(dessert.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += dPrices[dessert.getSelectionModel().getSelectedIndex()];
            }
            totals[1] = totals[0] * 0.15;
            totals[2] = totals[0] + slider.getValue() * totals[0] * 0.01 + totals[1];
            
            lsubTotal.setText("Subtotal: " + totals[0]);
            tax.setText("Tax: " + totals[1]);
            ltotal.setText("Total: " + totals[2]);
       });
        
        dessert.setOnAction(e -> {
            totals[0] = 0;
            if(beverages.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += bPrices[beverages.getSelectionModel().getSelectedIndex()];
            }
            if(appetizers.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += aPrices[appetizers.getSelectionModel().getSelectedIndex()];
            }
            if(mainCourse.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += mcPrices[mainCourse.getSelectionModel().getSelectedIndex()];
            }
            if(dessert.getSelectionModel().getSelectedIndex() != -1) {
                totals[0] += dPrices[dessert.getSelectionModel().getSelectedIndex()];
            }
            totals[1] = totals[0] * 0.15;
            totals[2] = totals[0] + slider.getValue() * totals[0] * 0.01 + totals[1];
            
            lsubTotal.setText("Subtotal: " + totals[0]);
            tax.setText("Tax: " + totals[1]);
            ltotal.setText("Total: " + totals[2]);
       });
           
        clear.setOnAction(e -> {
            beverages.getSelectionModel().select(-1);
            appetizers.getSelectionModel().select(-1);
            mainCourse.getSelectionModel().select(-1);
            dessert.getSelectionModel().select(-1);
            slider.setValue(0);
        });
        
        Scene s = new Scene(gp, 500, 500);
        stage.setScene(s);
        stage.show();
    }
    
}
