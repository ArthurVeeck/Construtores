

package com.mycompany.exercicio01;


public class Exercicio01 {

    public static void main(String[] args) {
        Aluno objAluno = new Aluno("Arthur", 15, 5);
        objAluno.getNome();
        objAluno.getNota1();
        objAluno.getNota2();
        objAluno.calcularMedia();
        objAluno.verificarAprovacao();
    }
}
