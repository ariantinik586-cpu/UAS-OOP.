/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author HYPE
 */

import dao.Userdao;
import model.User;

public class UserController {
    private Userdao userdao = new Userdao();
    
    public User login(String username, String password) {
        return userdao.login(username, password);
    }
    
    public boolean register(User user) {
        return userdao.register(user);
    }
}
