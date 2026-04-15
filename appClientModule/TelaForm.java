import javax.swing.*;

public class TelaForm extends JFrame {
	private static final long serialVersionUID = 1L;
	
	JTextArea areaTxt;
	JTextField txtNome,txtIdade, txtCpf, txtEndereco, txtTel, txtEmail, txtSenha;
	JLabel lblNome, lblIdade, lblCpf, lblEndereco, lblTel, lblEmail, lblSenha, lblTitle;
	JButton addTxt;

	public TelaForm() {
		setTitle("Formulario");
		setSize(450, 730);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		
		lblTitle = new JLabel("Formulário");
		lblTitle.setBounds(186, 10, 200, 30);
		add(lblTitle);
		
		lblNome = new JLabel("Nome:");
		lblNome.setBounds(116, 45, 200, 30);
		add(lblNome);
		txtNome = new JTextField();
		txtNome.setBounds(116,70,200,30);
		add(txtNome);
		
		lblIdade = new JLabel("Idade:");
		lblIdade.setBounds(116, 105, 200, 30);
		add(lblIdade);
		txtIdade = new JTextField();
		txtIdade.setBounds(116,130,200,30);
		add(txtIdade);
		
		lblCpf = new JLabel("CPF:");
		lblCpf.setBounds(116,165,200,30);
		add(lblCpf);
		txtCpf = new JTextField();
		txtCpf.setBounds(116,190,200,30);
		add(txtCpf);
		
		lblEndereco = new JLabel("Endereço:");
		lblEndereco.setBounds(116,225,200,30);
		add(lblEndereco);
		txtEndereco = new JTextField();
		txtEndereco.setBounds(116,250,200,30);
		add(txtEndereco);
		
		lblTel = new JLabel("Telefone");
		lblTel.setBounds(116,285,200,30);
		add(lblTel);
		txtTel = new JTextField();
		txtTel.setBounds(116,310,200,30);
		add(txtTel);
		
		lblEmail = new JLabel("Email");
		lblEmail.setBounds(116,345,200,30);
		add(lblEmail);
		txtEmail = new JTextField();
		txtEmail.setBounds(116,370,200,30);
		add(txtEmail);
		
		lblSenha = new JLabel("Senha");
		lblSenha.setBounds(116,405,200,30);
		add(lblSenha);
		txtSenha = new JTextField();
		txtSenha.setBounds(116,430,200,30);
		add(txtSenha);
		
		addTxt = new JButton("Adicionar");
		addTxt.setBounds(116,480,200,30);
		add(addTxt);
		
		areaTxt = new JTextArea();
		areaTxt.setBounds(116,530,200,150);
		areaTxt.setEditable(false);
		add(areaTxt);
		
		Formulario form = new Formulario(
			txtNome,
			txtIdade, 
			txtCpf, 
			txtEndereco, 
			txtTel, 
			txtEmail,
			txtSenha,
			areaTxt);
		
		addTxt.addActionListener(form.adiciona());
	}
	
	
	public static void main(String[] args) {
		TelaForm tela = new TelaForm();
		tela.setVisible(true);
	}


}