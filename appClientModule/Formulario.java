import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Formulario {
	private JTextField txtNome;
	private JTextField txtIdade;
	private JTextField txtCpf;
	private JTextField txtEndereco;
	private JTextField txtTel;
	private JTextField txtEmail;
	private JTextField txtSenha;
	private JTextArea areaTxt; 
	
	public Formulario(
			JTextField txtNome, 
			JTextField txtIdade, 
			JTextField txtCpf, 
			JTextField txtEndereco,
			JTextField txtTel, 
			JTextField txtEmail, 
			JTextField txtSenha,
			JTextArea areaTxt) { 
	
	this.txtNome = txtNome;
	this.txtIdade = txtIdade;
	this.txtCpf = txtIdade;
	this.txtEndereco = txtEndereco;
	this.txtTel = txtTel;
	this.txtEmail = txtEmail;
	this.txtSenha = txtSenha;
	this.areaTxt = areaTxt;
	}
	
	public ActionListener adiciona() {
		return new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = txtNome.getText();
				String idade = txtIdade.getText();
				String cpf = txtCpf.getText();
				String endereco = txtEndereco.getText();
				String tel = txtTel.getText();
				String email = txtEmail.getText();
				String senha = txtSenha.getText();
				
				String mensagem = "Dados Pessoais \n\n"
                        + "Nome: " + nome + "\n"
                        + "Idade: " + idade + "\n"
                        + "CPF: " + cpf + "\n"
                        + "Endereço: " + endereco + "\n"
                        + "Telefone: " + tel + "\n"
                        + "E-mail: " + email + "\n"
                        + "Senha: " + senha + "\n";
				
				areaTxt.setText(mensagem);
			}
		};
		
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getIdade() {
		return idade;
	}
	public void setIdade(String idade) {
		this.idade = idade;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	private String nome;
	private String idade;
	private String cpf;
	private String endereco;
	private String telefone;
	private String email;
	private String senha;
}
