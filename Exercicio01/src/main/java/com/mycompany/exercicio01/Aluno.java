
package com.mycompany.exercicio01;


public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;
    private double resultado;
    
    public Aluno(String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }
    
    public double getNota1(){
        return nota1;
    }
    
    public double getNota2(){
        return nota2;
    }
    
    public void setNota1(double nota1){
        if(nota1 >= 0 && nota1 <= 10){
            this.nota1 = nota1;
        }else{
            System.out.println("Nota invalida!");
        }
    }
    
    public void setNota2(double nota2){
        if(nota2 >= 0 && nota2 <= 10){
            this.nota2 = nota2;
        }else{
            System.out.println("Nota invalida!");
        }
    }
    
    public void calcularMedia(){
        resultado = (nota1 + nota2) / 2;
        System.out.println("Media: "+ resultado);
    }
    
    public void verificarAprovacao(){
        if(resultado >= 6){
            System.out.println("Aprovado!");
        }else{
            System.out.println("Reprovado!");
        }
    }
}
