/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/module-info.java to edit this template
 */

module Fisico3{
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires javafx.base;
    requires org.xerial.sqlitejdbc;
    requires org.slf4j;
    requires lombok;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    // ADICIONE ESTAS DUAS LINHAS ABAIXO:
    requires java.desktop;   // Permite usar BufferedImage e ImageIO
    requires javafx.swing;   // Permite usar SwingFXUtils para converter a imagem
    opens com.fisico.fisico3 to javafx.fxml;
    exports com.fisico.fisico3;
}
 