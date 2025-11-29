package clinicaparticular;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */




/**
 *
 * @author Pcs
 */
public class Paciente {
    
    private String nome;
    private String telefone;
    private String CPF;
    private Integer idade;
    private Integer dataConsulta;
    private String boxPaciente;
    private String boxConsulta;

    public Paciente() {
    }
    
    

    public Paciente(String nome, String telefone, String CPF, Integer idade, Integer dataConsulta, String boxPaciente, String boxConsulta) {
        this.nome = nome;
        this.telefone = telefone;
        this.CPF = CPF;
        this.idade = idade;
        this.dataConsulta = dataConsulta;
        this.boxPaciente = boxPaciente;
        this.boxConsulta = boxConsulta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Integer getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(Integer dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public String getBoxPaciente() {
        return boxPaciente;
    }

    public void setBoxPaciente(String boxPaciente) {
        this.boxPaciente = boxPaciente;
    }

    public String getBoxConsulta() {
        return boxConsulta;
    }

    public void setBoxConsulta(String boxConsulta) {
        this.boxConsulta = boxConsulta;
    }

    
}
