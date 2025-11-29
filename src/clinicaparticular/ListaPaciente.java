package clinicaparticular;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import clinicahospitalar.model.Paciente;
import java.util.ArrayList;

/**
 *
 * @author Pcs
 */
public class ListaPaciente {
    
    private  ArrayList<Paciente> pacientes = new  ArrayList<>();
     
     public boolean salvar (Paciente p) {
         
         if (p != null){
             pacientes.add(p);
            return true; 
         }
         else {
         
         return false;
         } 
     }
    public ArrayList<Paciente> retornarTodos() {
        return pacientes;
    }
    public boolean remover (Paciente p) {
         
         if (p != null){
             pacientes.remove(p);
            return true; 
         }
         else {
         
         return false;
         } 
}
    }

    

