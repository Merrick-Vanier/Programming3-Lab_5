/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package task1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 *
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
        
        ListView bagType = new ListView();
        bagType.getItems().addAll("Full Decorative", "Beaded", "Pirate Design", "Fringed", "Leather",  "Plain");
        gp.add(bagType, 0, 0);
        
//        ComboBox 
        
        Button b = new Button("lalala");
        Scene s = new Scene(gp, 600,800);
        

        
        
        
        stage.setScene(s);
        stage.show();
    }
    
}
