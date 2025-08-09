package main;

import java.util.Scanner;

import controllers.AlunoController;

public class Main {

	public static void main(String[] args) {
		
		var scanner = new Scanner(System.in);
		
		System.out.println("\n----- Sistema de Cadastro de Alunos -----\n");
		System.out.println("\t1. Cadastrar Aluno");
		System.out.println("\t2. Consultar Aluno");
		
        System.out.print("\nINFORME A OPÇÃO DESEJADA:");
        
        var opcao = scanner.nextInt();
        
        var alunoController = new AlunoController();
		switch (opcao) {
		case 1:
			alunoController.cadastrarAluno();
			break;
		case 2:
			alunoController.consultarAluno();
			break;
		default:
			System.out.println("\nOPÇÃO INVÁLIDA!");
			break;
		}
        
		scanner.close();
		

	}
}
