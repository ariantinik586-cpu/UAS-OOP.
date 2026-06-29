/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author HYPE
 */
package controller;

import dao.Studentdao;
import model.Student;
import java.util.List;

public class StudentController {
    
    private Studentdao dao = new Studentdao();
    
    public boolean create(Student s) {
        return dao.create(s);
    }
    
    public List<Student> getAll() {
        return dao.getAll();
    }
    
    public boolean update(Student s, String nimLama) {
        return dao.update(s, nimLama);
    }
    
    public boolean delete(String nim) {
        return dao.delete(nim);
    }
}