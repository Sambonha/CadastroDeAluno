package repositories;

import java.sql.DriverManager;

import entities.Aluno;

public class AlunoRepository {

	public void inserirAluno(Aluno aluno) {

		try {

			var host = "jdbc:mysql://localhost:3306/bd_aluno?useSSL=false&serverTimezone=UTC";
			var user = "root";
			var pass = "coti";

			var connection = DriverManager.getConnection(host, user, pass);

			var stmt = connection.prepareStatement("insert into aluno(id, nome, matricula, cpf) values (?,?,?,?)");

			stmt.setInt(1, aluno.getId());
			stmt.setString(2, aluno.getNome());
			stmt.setString(3, aluno.getMatricula());
			stmt.setString(4, aluno.getCpf());
			stmt.execute();

			connection.close();

			System.out.println("\nALUNO INSERIDO COM SUCESSO!");

		} catch (Exception e) {
			System.out.println("\nERRO AO INSERIR O ALUNO: " + e.getMessage());

		}
	}
}
