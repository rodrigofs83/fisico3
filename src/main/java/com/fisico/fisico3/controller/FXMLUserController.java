/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fisico.fisico3.controller;

import com.fisico.fisico3.Academia;
import com.fisico.fisico3.erro.Alerta;
import com.fisico.fisico3.erro.ApagaMsgError;
import com.fisico.fisico3.model.User;
import com.fisico.fisico3.util.Tela;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 *
 * @author POSITIVO
 */
public class FXMLUserController implements Initializable {

    ApagaMsgError apagaMsg = new ApagaMsgError();
    @FXML
    private TableColumn<User, Integer> columnId = new TableColumn<>();
    ;

    @FXML
    private TableColumn<User, String> columnNome = new TableColumn<>();
    ;

    @FXML
    private Button btn_close;

    @FXML
    private Button btn_login;

    @FXML
    private Label labelErroMenssage;

    @FXML
    private PasswordField passWord;

    @FXML
    private TextField userName;

    @FXML
    void closeAction(ActionEvent event) {
        Academia.fecharJanelaPorTitulo(Tela.CADASTRA_USER);
    }

    @FXML
    void loginAction(ActionEvent event) {
        try {
            if (salvarAction()) {
                limparForm();
                atualizarTable();

                labelErroMenssage.setText("Salvo com sucesso!");
                labelErroMenssage.setTextFill(Color.GREEN);
                apagaMsg.apagaMsg(labelErroMenssage);
            }
        } catch (SQLException ex) {
            labelErroMenssage.setText("Erro de banco de dados.");
            apagaMsg.apagaMsg(labelErroMenssage);
            Logger.getLogger(FXMLUserController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    @FXML
    private TableView<User> userTablle = new TableView<User>();

    private ObservableList<User> userList = FXCollections.observableArrayList();

    private boolean verificaCamposVazios(String nome, String senha) {
        boolean result = false;
        if (nome.isEmpty()) {
            labelErroMenssage.setText("Preencha o campos nome!");
            apagaMsg.apagaMsg(labelErroMenssage);
            result = true;
        }
        if (senha.isEmpty()) {
            labelErroMenssage.setText("Preencha o campos senha!");
            apagaMsg.apagaMsg(labelErroMenssage);
            result = true;
        }
        return result;
    }

    @FXML
    private void limparForm() {

        userName.setText("");
        passWord.setText("");

    }

    @FXML
    private void limparMensagemErro(Label labelErro) {
        labelErroMenssage.setText("");
    }

    private User pegaUser() {
        String nome = userName.getText().trim(); // .trim() remove espaços antes e depois
        String senha = passWord.getText().trim();

        // 1. Verifica se os campos estão preenchidos
        if (verificaCamposVazios(nome, senha)) {
            return null;
        }

        try {
            // 2. Busca todos os usuários para evitar duplicados
            List<User> users = User.getAll();

            // 3. Verifica se o nome já existe (Case Insensitive)
            boolean jaExiste = users.stream()
                    .anyMatch(u -> u.getNome().equalsIgnoreCase(nome));

            if (jaExiste) {
                labelErroMenssage.setText("Este nome de usuário já está em uso.");
                limparForm();
                apagaMsg.apagaMsg(labelErroMenssage);
                return null;
            }

            // 4. Se passou em tudo, retorna o novo objeto pronto para o save()
            return new User(nome, senha);

        } catch (SQLException ex) {
            labelErroMenssage.setText("Erro ao conectar com o banco de dados.");
            apagaMsg.apagaMsg(labelErroMenssage);
            Logger.getLogger(FXMLUserController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public boolean salvarAction() throws SQLException {
        User u = pegaUser();
        if (u == null) {
            // Se u é null, o erro já foi definido dentro do pegaUser()
            return false;
        }
        u.save();
        return true;
    }

    @FXML
    public void atualizarTable() {
        try {
            userTablle.getItems().clear();
            List<User> users = User.getAll();
            userList.addAll(users);
            userTablle.setItems(userList);
        } catch (SQLException ex) {
            Logger.getLogger(FXMLUserController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        try {
            List<User> users = User.getAll();
            userList.addAll(users);
            userTablle.setItems(userList);
        } catch (SQLException ex) {
            Logger.getLogger(FXMLUserController.class.getName()).log(Level.SEVERE, null, ex);
        }
        /*
        btn_login.setOnMouseClicked((MouseEvent e) -> {
            try {
                if (salvarAction()) {
                    this.atualizarTable();
                }
            } catch (SQLException ex) {
                Logger.getLogger(FXMLUserController.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
         */
        userTablle.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2 && userTablle.getSelectionModel().getSelectedItem() != null) {
                User u = userTablle.getSelectionModel().getSelectedItem();
                if (u.getNome().equalsIgnoreCase("admin")) {
                    String title = "Excluir";
                    String headerText = " você nao pode excluir o esse usuario " + u.getNome() + "?";
                    String contentText = "Esta ação foi Bloqueada";
                    Alerta.confirmationAlert(title, headerText, contentText);
                } else {
                    String title = "Confirmação de Exclusão";
                    String headerText = "Deseja realmente excluir o usuario " + u.getNome() + "?";
                    String contentText = "Esta ação é irreversível.";
                    if (Alerta.confirmationAlert(title, headerText, contentText)) {
                        try {

                            u.delete();
                            this.atualizarTable();
                        } catch (SQLException ex) {
                            Logger.getLogger(FXMLUserController.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                }
            }
        });

    }

}
