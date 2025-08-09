package controllers;

import java.util.Scanner;

import entities.Aluno;
import repositories.AlunoRepository;

public class AlunoController {

	private Scanner scanner = new Scanner(System.in);

	public void cadastrarAluno() {
		System.out.println("\n----- Cadastro de Aluno -----\n");

		var aluno = new Aluno();

		System.out.print("\nInforme o ID do aluno: ");
		aluno.setId(scanner.nextInt());

		System.out.print("\nInforme o nome do aluno: ");
		aluno.setNome(scanner.next());

		System.out.print("\nInforme a matrícula do aluno: ");
		aluno.setMatricula(scanner.next());

		System.out.print("\nInforme o CPF do aluno: ");
		aluno.setCpf(scanner.next());

		var alunoRepository = new AlunoRepository();

		alunoRepository.inserirAluno(aluno);

	}

	public void consultarAluno() {
		System.out.println("\n----- Consulta de Aluno -----\n");
	}

}
