/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author HYPE
 */

import dao.Paketdao;
import model.Paket;
import java.util.List;

public class PaketController {
    private Paketdao paketdao = new Paketdao();
    
    public boolean create(Paket paket) {
        return paketdao.create(paket);
    }
    
    public List<Paket> getAll() {
        return paketdao.getAll();
    }
    
    public Paket getById(int id) {
        return paketdao.getById(id);
    }
    
    public boolean update(Paket paket) {
        return paketdao.update(paket);
    }
    
    public boolean delete(int id) {
        return paketdao.delete(id);
    }
}
