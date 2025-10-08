/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package task1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Github link: https://github.com/Merrick-Vanier/Programming3-Lab_5 
 * @author 6237800
 */
public class Task1 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) {
        
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);
        gp.setPadding(new Insets(25, 25, 25, 25));
        
        Label bagTypeLabel = new Label("Select bag Style: ");
        
        ListView bagType = new ListView();
        bagType.setPrefSize(150, 140);
        bagType.getItems().addAll("Full Decorative", "Beaded", "Pirate Design", "Fringed", "Leather",  "Plain");
        
        HBox bagTypeElements = new HBox(10, bagTypeLabel, bagType);
        gp.add(bagTypeElements, 0, 0);
        
        Label quantityLabel = new Label("select quantity:");
        
        ComboBox quantity = new ComboBox();
        quantity.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        HBox quantityElements = new HBox(10, quantityLabel, quantity);
        gp.add(quantityElements, 1, 0);
        
        //Size Buttons
        ToggleGroup sizes = new ToggleGroup();
        
        RadioButton small = new RadioButton("Small");
        small.setToggleGroup(sizes);
        
        RadioButton medium = new RadioButton("Medium");
        medium.setToggleGroup(sizes);
        
        RadioButton large = new RadioButton("Large");
        large.setToggleGroup(sizes);
        
        HBox sizeButtons = new HBox(10, small, medium, large);
        gp.add(sizeButtons, 0, 1);
        
        Button order = new Button("Place Order");
        Button clear = new Button("Clear");
        HBox buttons = new HBox(10, order, clear);
        
        gp.add(buttons, 1, 1);
        
        Label completeOrder = new Label("");
        gp.add(completeOrder, 0, 2);
        
        order.setOnAction(e -> {
            if (sizes.getSelectedToggle() != null && 
                    quantity.getSelectionModel().getSelectedItem() != null && 
                    bagType.getSelectionModel().getSelectedItem() != null) {
            completeOrder.setText("You ordered: " + quantity.getSelectionModel().getSelectedItem() + " " 
                    + bagType.getSelectionModel().getSelectedItem().toString() + " bags in the " 
                    + ((RadioButton)sizes.getSelectedToggle()).getText() + " size.");
            }
        });
        
        clear.setOnAction(e -> {
            bagType.getSelectionModel().clearSelection();
            quantity.getSelectionModel().clearSelection();
            sizes.getSelectedToggle().setSelected(false);
            completeOrder.setText("");
        });
        
        
        Scene s = new Scene(gp, 500,600);
        
        stage.setScene(s);
        stage.show();
    }
    
}
