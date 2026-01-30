/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fisico.fisico3.model;
import com.fisico.fisico3.dao.UserDao;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author POSITIVO
 */
public class User {

    private Integer id;
    private String nome;
    private String senha;

    public User() {
    }

    public User(String nome, String senha) {
        this.nome = nome;
        this.senha = senha;

    }

    public User(Integer id, String nome, String senha) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;

    }
      private static UserDao userDao = new UserDao();

    // ----------------DAO----------------------------------
    public void save() throws SQLException {
            if (getId() != null && userDao.find(getId()).get() != null) {
                userDao.update(this);
            } else {
                userDao.create(this);
            }
            
     
    }

    public void delete() throws SQLException {
        if ( userDao.find(getId()).get() != null) {
             userDao.delete(this);
        }
    }

    public static List<User> getAll() throws SQLException {
        return  userDao.getAll();
    }

    //public static Aluno find(int pk) throws SQLException {
        //return  userDao.find(pk).get();
    //}

    public Integer getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return  this.nome;
    }

   
    public void setNome(String nome) {
        this.nome = nome;
    }
     public String getSenha() {
        return  this.senha;
    }

   
    public void setSenha(String senha) {
        this.senha = senha;
    }
   

   

}
