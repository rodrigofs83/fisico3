/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fisico.fisico3.controller;

import com.fisico.fisico3.AlunoForm;
import com.fisico.fisico3.AlunoTable;
import com.fisico.fisico3.erro.Alerta;
import com.fisico.fisico3.erro.ApagaMsgError;
import com.fisico.fisico3.model.Aluno;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.fisico.fisico3.Academia;
import com.fisico.fisico3.VisualizarAluno;
import com.fisico.fisico3.dao.AlunoDAO;
import com.fisico.fisico3.util.Tela;
import javafx.scene.control.TextField;

/**
 *
 *
 * @author POSITIVO
 */
public class FXMLAlunoTableController extends Observable implements Initializable, Observer {

    ApagaMsgError apagaMsg = new ApagaMsgError();
    @FXML
    private VBox alunoFormContainer;
    @FXML
    private Stage curretStage;
    @FXML
    private Label lbAluno;
    @FXML
    private Label msgError;
    @FXML
    private TextField textFieldPesq;
    @FXML
    private Button btnPesq;
    @FXML
    private Button btnMatricular;

    @FXML
    private Button btn_visualizarAluno1;
    @FXML
    private Button btn_cadastra;
    @FXML
    private Button btnRefresh;
    @FXML
    private Button btn_editarAluno;
    @FXML
    private Button btn_excluirAluno;
    @FXML
    private Button btn_home;

    private static FXMLAlunoTableController instance;

    public static FXMLAlunoTableController getInstance() {
        return instance;
    }

    public FXMLAlunoTableController() {
        instance = this;
    }
    @FXML
    private TableColumn<Aluno, Integer> columnId = new TableColumn<>();
    @FXML
    private TableColumn<Aluno, String> columnNome = new TableColumn<>();
    @FXML
    private TableColumn<Aluno, Date> columnDataNasc = new TableColumn<>();
    @FXML
    private TableColumn<Aluno, String> columnFone = new TableColumn<>();

    @FXML
    private TableView<Aluno> tvAluno = new TableView<Aluno>();

    private ObservableList<Aluno> alunosList = FXCollections.observableArrayList();

    SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

    @FXML
    private Button btn_close;

    @FXML
    void closeAction(ActionEvent event) {
        this.telaClose();

    }

    public void telaClose() {
      Academia.fecharJanelaPorTitulo(Tela.EDITA_ALUNO);
        Academia.fecharJanelaPorTitulo(Tela.ALUNO);
        Academia.fecharJanelaPorTitulo(Tela.MATRICULAR);
        Academia.trocarTela(Tela.HOME);

    }

    @FXML
    void home(ActionEvent event) {
        
    }

    public Aluno selectAluno(Aluno aluno) {
        if (aluno != null) {
            System.out.println(aluno.getId());
            return aluno;
        } else {
            return null;
        }
    }

    @FXML
    public boolean editaAluno(Aluno aluno) throws SQLException {
        // Obtém o aluno selecionado na tabela    
        boolean result = false;
        Aluno alunoSelecionado = this.selectAluno(aluno);
        if (alunoSelecionado == null) {
            //  Se for nulo, exibe uma mensagem de erro
            System.out.println("erro ao remover aluno ");

        } else {
            try {
                alunoSelecionado.save();
                result = true;
            } catch (SQLException ex) {
                Logger.getLogger(FXMLAlunoTableController.class.getName()).log(Level.SEVERE, null, ex);
            }
//          
        }

        System.out.println(result);
        return result;
    }

    ;

    @FXML
    public boolean removerAction(Aluno aluno) throws SQLException {
        boolean result = false;
        Aluno alunoSelecionado = this.selectAluno(aluno);
        if (alunoSelecionado == null) {
            //  Se for nulo, exibe uma mensagem de erro
            System.out.println("erro ao remover aluno ");
        } else {
            if (aluno.getStatus()) {
                msgError.setText("aluno matriculado não pode se excluidor");
                apagaMsg.apagaMsg(msgError);
            } else {
                alunoSelecionado.delete();
                setChanged();
                notifyObservers(true);
                result = true;
            }

        }
        System.out.println(result);
        return result;
    }

    @FXML
    public void atualizarTable() {
        tvAluno.getItems().clear();

        try {

            List<Aluno> alunos = Aluno.getAll();
            System.out.println(alunos);
            alunosList.addAll(alunos);
//            // Associar a lista de alunos à tabela
            tvAluno.setItems(alunosList);
        } catch (SQLException ex) {
            Logger.getLogger(FXMLAlunoTableController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void abrirFormularioEdicao(Aluno aluno, boolean edicao) {
        if (edicao == true) {
            FXMLAlunoFormController alunoFormController = Academia.abrirJanela(Tela.EDITA_ALUNO);
            if (alunoFormController != null) {
                // ESSA LINHA É A CHAVE: Diz ao formulário para avisar ESTA tabela quando salvar
                alunoFormController.addObserver(this);
                alunoFormController.preencherCampos(aluno);
            }
        }

    }

    private void abrirFormularioMatricula(Aluno aluno) {
        FXMLMatriculaController matriculaController = Academia.abrirJanela(Tela.MATRICULAR);
        if (matriculaController != null) {
            // ESSA LINHA É A CHAVE: Diz ao formulário para avisar ESTA tabela quando salvar
            matriculaController.addObserver(this);
            matriculaController.preencherLabelAluno(aluno);
        }
    }

    private void abrirVisualizAluno(Aluno aluno) {
        FXMLVisualizarAlunoController visualizaAlunoController = Academia.abrirJanela(Tela.VISUALIZA);
        if (visualizaAlunoController != null) {
            // ESSA LINHA É A CHAVE: Diz ao formulário para avisar ESTA tabela quando salvar
            visualizaAlunoController.preencherLabelAluno(aluno);
        }

    }

    @Override
    public void update(Observable o, Object arg) {
        System.out.println("AlunoTableController  Método update chamado!");
        if (arg instanceof Boolean && (Boolean) arg) {
            Platform.runLater(() -> {
                atualizarTable();
            });
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        // Garante que a instância de FXMLAlunoFormController seja inicializada antes de chamar registerObserver

        // Configuring column resizing policy
        tvAluno.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));

        columnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        columnDataNasc.setCellValueFactory(new PropertyValueFactory<>("dataNasc"));
        // Configurando a formatação da célula para a coluna de data de nascimento
        columnDataNasc.setCellFactory(column -> {
            TableCell<Aluno, Date> cell = new TableCell<Aluno, Date>() {
                //private SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

                @Override
                protected void updateItem(Date item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(format.format(item));
                    }
                }
            };
            return cell;
        });
        columnFone.setCellValueFactory(new PropertyValueFactory<>("fone"));
        columnFone.setCellFactory(column -> {
            TableCell<Aluno, String> cell = new TableCell<Aluno, String>() {
                //private SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {

                        setText(FXMLAlunoFormController.formatarTelefone(item));
                    }
                }
            };
            return cell;
        });

        try {
            List<Aluno> alunos = Aluno.getAll();
            System.out.println(alunos);
            alunosList.addAll(alunos);
            // Associar a lista de alunos à tabela
            tvAluno.setItems(alunosList);
        } catch (SQLException ex) {
            Logger.getLogger(FXMLAlunoTableController.class.getName()).log(Level.SEVERE, null, ex);
        }

//        
        // Adicionar um ouvinte de evento para capturar a seleção do usuário na tabela
        tvAluno.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> selectAluno(newSelection));
        btn_editarAluno.setOnMouseClicked((MouseEvent e) -> {
            // (Usando o método de busca que criamos anteriormente)

            Aluno alunoSelecionado = tvAluno.getSelectionModel().getSelectedItem();
            if (alunoSelecionado != null) {
                this.abrirFormularioEdicao(alunoSelecionado, true);
                Academia.fecharJanelaPorTitulo(Tela.MATRICULAR);
                Academia.fecharJanelaPorTitulo(Tela.ALUNO);
                Academia.fecharJanelaPorTitulo(Tela.VISUALIZA);
                this.atualizarTable();
            } else {
                msgError.setText("selecione um aluno na tabela para edição");
                apagaMsg.apagaMsg(msgError);
            }
        });
        btn_excluirAluno.setOnMouseClicked(
                (MouseEvent e) -> {
                    Academia.fecharJanelaPorTitulo(Tela.EDITA_ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.VISUALIZA);
                    Academia.fecharJanelaPorTitulo(Tela.MATRICULAR);
                    Aluno alunoSelecionado = tvAluno.getSelectionModel().getSelectedItem();
                    if (alunoSelecionado != null) {
                        String title = "Confirmação de Exclusão";
                        String headerText = "Deseja realmente excluir o aluno " + alunoSelecionado.getNome() + "?";
                        String contentText = "Esta ação é irreversível.";
                        if (Alerta.confirmationAlert(title, headerText, contentText)) {
                            try {
                                if (this.removerAction(alunoSelecionado)) {
                                    System.out.println("AlunoTableController remover com sucesso");
                                    // Atualiza a tabela
                                    alunosList.remove(alunoSelecionado);
                                    tvAluno.refresh();
                                } else {
                                    // User clicked "Cancelar" or closed the alert
                                    System.out.println(" AlunoTableController Exclusão cancelada.");
                                }
                            } catch (SQLException ex) {
                                Logger.getLogger(FXMLAlunoTableController.class.getName()).log(Level.SEVERE, null, ex);
                            }

                        }
                    } else {
                        System.out.println(" AlunoTableController Nenhum aluno selecionado.");
                        msgError.setText("selecione um aluno na tabela para exclusão");
                        apagaMsg.apagaMsg(msgError);
                    }

                }
        );
        btn_cadastra.setOnMouseClicked(
                (MouseEvent e) -> {
                    FXMLAlunoFormController formController = Academia.abrirJanela(Tela.ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.EDITA_ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.VISUALIZA);
                    Academia.fecharJanelaPorTitulo(Tela.MATRICULAR);
                    if (formController != null) {
                        formController.addObserver(this);
                        formController.addObserver(FXMLAcademiaController.getInstance());

                    } else {
                        System.err.println("Instância de FXMLAlunoFormController é nula.");
                    }

                }
        );
        btn_home.setOnMouseClicked(
                (MouseEvent e) -> {
                    Academia.fecharJanelaPorTitulo(Tela.EDITA_ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.MATRICULAR);
                    Academia.trocarTela(Tela.HOME);
                }
        );
        btn_visualizarAluno1.setOnMouseClicked(
                (MouseEvent e) -> {
                    Academia.fecharJanelaPorTitulo(Tela.EDITA_ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.ALUNO);

                    Aluno alunoSelecionado = tvAluno.getSelectionModel().getSelectedItem();
                    if (alunoSelecionado != null) {

                        this.abrirVisualizAluno(alunoSelecionado);

                    } else {
                        msgError.setText("selecione um aluno na tabela para visualizar");
                        apagaMsg.apagaMsg(msgError);
                    }
                }
        );
        btnRefresh.setOnMouseClicked(
                (MouseEvent e) -> {
                    this.atualizarTable();
                }
        );
        btnMatricular.setOnMouseClicked(
                (MouseEvent e) -> {
                    Academia.fecharJanelaPorTitulo(Tela.EDITA_ALUNO);
                    Academia.fecharJanelaPorTitulo(Tela.VISUALIZA);
                    Academia.fecharJanelaPorTitulo(Tela.ALUNO);

                    Aluno alunoSelecionado = tvAluno.getSelectionModel().getSelectedItem();

                    if (alunoSelecionado == null) {
                        msgError.setText("Selecione um aluno na tabela para matricular.");
                        apagaMsg.apagaMsg(msgError);
                        return; // Sai da função se nenhum aluno foi selecionado
                    }
                    if (alunoSelecionado.getStatus()) {
                        msgError.setText("O aluno selecionado já está matriculado.");
                        apagaMsg.apagaMsg(msgError);
                        return; // Sai da função se o aluno já está matriculado
                    }

                    // Caso contrário, tenta abrir a janela de matrícula
                    this.abrirFormularioMatricula(alunoSelecionado);
                    this.atualizarTable();

                }
        );

        textFieldPesq.textProperty()
                .addListener((observable, oldValue, newValue) -> {
                    new Thread(() -> {
                        try {
                            List<Aluno> resultados = AlunoDAO.getByAlunoNome(newValue);
                            // Atualize a lista na thread da UI
                            Platform.runLater(() -> {
                                tvAluno.setItems(FXCollections.observableArrayList(resultados));
                            });
                        } catch (SQLException e) {
                            // Trate a exceção
                            e.printStackTrace();
                        }
                    }).start();
                });

    }

}
