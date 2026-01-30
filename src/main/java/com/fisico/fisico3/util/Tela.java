/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.fisico.fisico3.util;

/**
 *
 * @author POSITIVO
 */
public enum Tela {
    // Registre suas 9 telas aqui
    LOGIN("Login", "/view/FXMLTelaLogin.fxml"),
    HOME("Academia", "/view/FXMLAcademia.fxml"),
    ALUNO("Cadastra_Aluno", "/view/FXMLAlunoForm.fxml"),
    EDITA_ALUNO("Edita_Aluno", "/view/FXMLAlunoForm.fxml"),
    ALUNOS("Alunos", "/view/FXMLAlunoTable.fxml"),
    MATRICULAR("Matricula_Aluno", "/view/FXMLMatricula.fxml"),
    EDITA_MATRICULAR("Edita_Matricula", "/view/FXMLMatricula.fxml"),
    MATRICULAS("Matriculas", "/view/FXMLMatriculaTable.fxml"),
    MODALIDADE("Cadastra_Modalidade", "/view/FXMLModalidadeForm.fxml"),
    PAGAMENTOS("Pagamentos", "/view/FXMLPagamentoTable.fxml"),
    PAGAMENTO("Pagamento", "/view/FXMLPagamentoForm.fxml"),
    VISUALIZA("AlunoInfo", "/view/FXMLVisualizarAluno.fxml"),
    CADASTRA_USER("Cadastra_User", "/view/FXMLUser.fxml");
    private final String titulo;
    private final String fxml;

    // Construtor do Enum
    Tela(String titulo, String fxml) {
        this.titulo = titulo;
        this.fxml= fxml;
    }

    public String getFxml() {
        return fxml;
    }

    public String getTitulo() {
        return titulo;
    }

}
