/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.fisico.fisico3.controller;

import com.fisico.fisico3.VisualizarAluno;
import com.fisico.fisico3.model.Aluno;
import com.fisico.fisico3.util.Formata;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author POSITIVO
 */
public class FXMLVisualizarAlunoController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @FXML
    private Button btn_close;

    @FXML
    private ImageView fotoView;

    @FXML
    private Label labelCpf;

    @FXML
    private Label labelDataNasc;

    @FXML
    private Label labelEmail;

    @FXML
    private Label labelEndereco;

    @FXML
    private Label labelFone;

    @FXML
    private Label labelId;

    @FXML
    private Label labelNome;

    @FXML
    private Label labelStatus;
    @FXML
    private byte[] imagemBytes;

    @FXML
    void closeAction(ActionEvent event) {
        this.telaClose();

    }

    public void telaClose() {
        VisualizarAluno.closeStage();

    }

    @FXML
    public void preencherLabelAluno(Aluno aluno) {
        labelId.setText(Integer.toString(aluno.getId()));
        labelNome.setText(aluno.getNome());
        if (aluno.getFone() != "") {
            String fone = Formata.formatarTelefone(aluno.getFone());
            labelFone.setText(fone);

        } else {
            labelFone.setText(aluno.getFone());
        }
        if (aluno.getCpf() != "") {
            String cpf = Formata.formatarCPF(aluno.getCpf());
            labelCpf.setText(cpf);

        } else {
            labelCpf.setText(aluno.getCpf());
        }
        java.util.Date utilDate = new java.util.Date(aluno.getDataNasc().getTime());
        SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy");
        String dataFormatada = formatador.format(utilDate);
        labelDataNasc.setText(dataFormatada);
        labelEmail.setText(aluno.getEmail());
        labelEndereco.setText(aluno.getEndereco());
        String statusTexto = aluno.getStatus() ? "Ativo" : "Inativo";
        labelStatus.setText(statusTexto);
        if (aluno.getFoto() != null && aluno.getFoto().length > 0) {
            try {
                // Converte o byte[] em um InputStream e depois em Image
                InputStream is = new ByteArrayInputStream(aluno.getFoto());
                Image imagemDoBanco = new Image(is);
                fotoView.setImage(imagemDoBanco);

                // Sincroniza a variável global de bytes para caso o usuário salve sem mudar a foto
                this.imagemBytes = aluno.getFoto();
            } catch (Exception e) {
                System.err.println("Erro ao carregar foto do aluno: " + e.getMessage());
            }
        } else {
            // Se não houver foto no banco, você pode opcionalmente carregar a default aqui
            // carregarImagemDefault(); 
        }

    }

    public void initialize(URL url, ResourceBundle rb) {

        // TODO
        btn_close.setOnMouseClicked((MouseEvent e) -> {
            Stage stage = (Stage) btn_close.getScene().getWindow(); // Obtém o Stage atual
            stage.close();
        });
    }

}
