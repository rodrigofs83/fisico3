/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.fisico.fisico3;

import java.io.IOException;

import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

/**
 *
 * @author POSITIVO
 */
public class MatriculaTable extends Application {
    private static Stage stage;//uma janela
    @Override
    public void start(Stage stage) throws IOException {
        FontAwesomeSolid.values();
        Parent root = FXMLLoader.load(getClass().getResource("/view/FXMLMatriculaTable.fxml"));//carrega FXML        
        Scene scene = new Scene(root);//coloca o FXML em uma sena 
        stage.setTitle("Matriculas");
         // Carregar o arquivo CSS
      
        stage.setScene(scene);//coloca a cena em uma janela 
        stage.show();//abre a janela 
        setStage(stage);//seta janela 
    }
    public static Stage getStage(){
        return stage;
    }
    public void setStage(Stage stage){
        
       MatriculaTable.stage = stage;
    }
     
    public static void main(String[] args) {
        launch(args);
    }
    
}
