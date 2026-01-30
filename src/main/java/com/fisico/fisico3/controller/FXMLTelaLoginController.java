package com.fisico.fisico3.controller;

import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import com.fisico.fisico3.Academia;
import com.fisico.fisico3.Academia;
import com.fisico.fisico3.TelaLogin;
import com.fisico.fisico3.dao.MatriculaDAO;
import com.fisico.fisico3.erro.Alerta;
import com.fisico.fisico3.model.Aluno;
import com.fisico.fisico3.model.Matricula;
import com.fisico.fisico3.model.Modalidade;
import com.fisico.fisico3.model.VerificaLogin;
import com.fisico.fisico3.sqlite.ConexaoSQLiteJDBC;
import com.fisico.fisico3.sqlite.Create;
import com.fisico.fisico3.util.Tela;
import javafx.scene.input.MouseEvent;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

/**
 *
 * @author POSITIVO
 */
public class FXMLTelaLoginController implements Initializable {

    private VerificaLogin verifica = new VerificaLogin();
    Alerta alerta = new Alerta();
    @FXML
    private Button btn_close;

    @FXML
    private Button btn_login;

    @FXML
    private Hyperlink forgiotPass;

    @FXML
    private PasswordField passWord;

    @FXML
    private TextField userName;

    @FXML
    private Label labelErroMenssage;

    //função ao clica botão  fecha 
    @FXML
    void closeAction(ActionEvent event) {
        telaClose();
    }

//função ao clica botão login 
    @FXML
    void loginAction(ActionEvent event) throws IOException, Exception {

        verificaLogin();

    }

    public void telaClose() {
        TelaLogin.getStage().close();
        Academia.fecharJanelaPorTitulo(Tela.CADASTRA_USER);

    }

    public void verificaLogin() throws Exception {

        if (userName.getText().trim().isEmpty() == false && passWord.getText().trim().isEmpty() == false) {
            boolean v = this.verifica.verificarLogin(userName.getText(), passWord.getText());
            if (v) {
                labelErroMenssage.setText("Login bem-sucedido!");
                labelErroMenssage.setTextFill(Color.GREEN);

                if (Academia.trocarTela(Tela.HOME) == null) {
                    labelErroMenssage.setText("erro ao abri app");
                }

            } else {
                labelErroMenssage.setText("Credenciais inválidas. Tente novamente.");

            }
        } else {
            labelErroMenssage.setText("please entre user nome and password");
            alerta.showAlertBox("erro", labelErroMenssage.getText());
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            // TODo
            Create.createTables();
            ConexaoSQLiteJDBC.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FXMLTelaLoginController.class.getName()).log(Level.SEVERE, null, ex);
        }

        btn_login.setOnMouseClicked((MouseEvent e) -> {

            try {
                verificaLogin();
            } catch (Exception ex) {
                labelErroMenssage.setText(ex.getMessage());
                Logger.getLogger(FXMLTelaLoginController.class.getName()).log(Level.SEVERE, null, ex);
            }

        });

        btn_login.setOnKeyPressed((KeyEvent e) -> {
            if (e.getCode() == KeyCode.ENTER) {

            }

        });
        forgiotPass.setOnMouseClicked((MouseEvent e) -> {
            if (userName.getText().trim().isEmpty() == false && passWord.getText().trim().isEmpty() == false) {
                if (userName.getText().trim().equalsIgnoreCase("admin") && passWord.getText().trim().equalsIgnoreCase("admin")) {
                    Academia.abrirJanela(Tela.CADASTRA_USER);
                }
            }   
        });

    }

}
