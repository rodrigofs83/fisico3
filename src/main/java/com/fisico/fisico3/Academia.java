/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package com.fisico.fisico3;

import com.fisico.fisico3.util.Tela;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

/**
 *
 * @author POSITIVO
 */
public class Academia extends Application {

    private static Stage stage;//uma janela

    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(getClass().getResource("/view/FXMLAcademia.fxml"));//carrega FXML        
        Scene scene = new Scene(root);//coloca o FXML em uma sena 
        stage.setTitle("Fisico Academia ");
        stage.setScene(scene);//coloca a cena em uma janela 
        stage.show();//abre a janela 
        setStage(stage);//seta janela 
    }

    public static Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        Academia.stage = stage;

    }

    public static void closeStage() {
        if (stage != null && stage.isShowing()) {
            stage.close();
            stage = null; // Set the reference to null after closing
        }
    }
    // O <T> permite que este único método sirva para todas as suas 9 telas

    public static <T> T trocarTela(Tela tela) {
        try {
            // Se o stage da Academia estiver nulo, tentamos pegar o da TelaLogin

            if (stage == null) {
                stage = TelaLogin.getStage();
            }

            FXMLLoader loader = new FXMLLoader(Academia.class.getResource(tela.getFxml()));
            Parent root = loader.load();

            if (stage != null) {
                // Se não tiver cena ainda, cria uma. Se tiver, troca o Root.
                if (stage.getScene() == null) {
                    stage.setScene(new Scene(root));
                } else {
                    stage.getScene().setRoot(root);
                }

                stage.setTitle(tela.getTitulo());
                stage.sizeToScene();
                stage.centerOnScreen();
                stage.show();
            } else {
                System.err.println("Erro: Stage não inicializado em nenhuma classe!");
            }

            return loader.getController();

        } catch (IOException ex) {
            Logger.getLogger(Academia.class.getName()).log(Level.SEVERE, "Erro ao carregar FXML", ex);
        }
        return null;
    }

    public static <T> T abrirJanela(Tela tela) {
        // 1. Verificar se a janela já está aberta pelo CAMINHO DO FXML
        for (Window window : Stage.getWindows()) {
            if (window instanceof Stage stageAberto) {
                // Comparamos o FXML guardado no UserData
                if (tela.getFxml().equals(stageAberto.getUserData()) && stageAberto.getTitle().equals(tela.getTitulo())) {
                    stageAberto.toFront();
                    stageAberto.requestFocus();

                    // Retorna o controller da janela que já existe
                    return (T) stageAberto.getProperties().get("controller");

                }
            }

            try {
                FXMLLoader loader = new FXMLLoader(Academia.class.getResource(tela.getFxml()));
                Parent root = loader.load();
                T controller = loader.getController();

                Stage novoStage = new Stage();
                novoStage.setTitle(tela.getTitulo());
                novoStage.setScene(new Scene(root));

                // IMPORTANTE: Guardamos o FXML no UserData para a verificação acima
                novoStage.setUserData(tela.getFxml());
                novoStage.getProperties().put("controller", controller);

                novoStage.show();
                return controller;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static <T> T getControllerAberto(Tela tela) {
        for (Window window : Stage.getWindows()) {
            if (window instanceof Stage stage) {
                // Verifica se é a janela certa pelo FXML salvo no UserData
                if (tela.getFxml().equals(stage.getUserData())) {
                    return (T) stage.getProperties().get("controller");
                }
            }
        }
        return null; // Retorna null se a janela não estiver aberta
    }

    public static void fecharJanelaPorTitulo(Tela tela) {
        // 1. Percorre todas as janelas abertas no sistema
        for (Window window : Stage.getWindows()) {
            // 2. Verifica se a janela é um Stage (palco)
            if (window instanceof Stage stageAberto) {

                // 3. Compara o título da janela aberta com o título da tela recebida
                if (stageAberto.getTitle().equals(tela.getTitulo())) {
                    stageAberto.toFront();
                    stageAberto.close(); // Fecha a janela
                    break; // Para o loop assim que encontrar e fechar
                }
            }
        }
    }

    public static void fecharTodasExceto(String tituloParaManter) {
        // 1. Criamos uma lista temporária para evitar o erro "ConcurrentModificationException"
        // Já que não podemos fechar janelas enquanto percorremos a lista original do JavaFX
        List<Window> janelas = new ArrayList<>(Stage.getWindows());

        for (Window window : janelas) {
            if (window instanceof Stage stage) {
                // 2. Se o título da janela NÃO for o que queremos manter, nós a fechamos
                if (!stage.getTitle().equals(tituloParaManter)) {
                    stage.close();
                }
            }
        }
    }

    /*
    public static <T> T abrirJanela(Tela tela) {
        // 1. Verificar se a janela já está aberta pelo título
        for (Window window : Stage.getWindows()) {
            if (window instanceof Stage) {
                Stage stageAberto = (Stage) window;
                if (tela.getTitulo().equals(stageAberto.getTitle())) {

                    // Se achou, traz para frente e foca nela
                    stageAberto.toFront();
                    stageAberto.requestFocus();

                    // Retornamos null ou poderíamos buscar o controller via UserData se necessário
                    return null;
                }
            }
        }
        try {
            FXMLLoader loader = new FXMLLoader(Academia.class.getResource(tela.getFxml()));
            Parent root = loader.load();

            // Criamos uma nova janela (Stage)
            Stage novoStage = new Stage();
            novoStage.setTitle(tela.getTitulo());
            novoStage.setScene(new Scene(root));

            return loader.getController();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
     */
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

}
