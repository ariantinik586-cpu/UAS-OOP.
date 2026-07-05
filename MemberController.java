/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author HYPE
 */

import dao.Memberdao;
import model.Member;
import java.util.List;

public class MemberController {
    private Memberdao memberdao = new Memberdao();
    
    public boolean create(Member member) {
        return memberdao.create(member);
    }
    
    public List<Member> getAll() {
        return memberdao.getAll();
    }
    
    public Member getById(int id) {
        return memberdao.getById(id);
    }
    
    public boolean update(Member member) {
        return memberdao.update(member);
    }
    
    public boolean delete(int id) {
        return memberdao.delete(id);
    }
    
    public void updateStatusOtomatis() {
        memberdao.updateStatusOtomatis();
    }
}
