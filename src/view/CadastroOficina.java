package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import controller.ClienteController;
import model.Cliente;

public class CadastroOficina extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Nome;
	private JTextField Email;
	private JTextField Cpf;
	private JTextField Telefone;
	private JTextField Endereco;
	private JTextField Cidade;
	private JTextField Modelo;
	private JTextField Placa;
	private JTextField Km;
	private JComboBox<String> Estado;
	private JComboBox<String> Marca;
	private JComboBox<String> Ano;
	private JComboBox<String> Servico;
	private JComboBox<String> Pagamento;
	private JRadioButton rdbGasolina;
	private JRadioButton rdbEtanol;
	private JRadioButton rdbFlex;
	private JRadioButton rdbDiesel;
	private JRadioButton rdbManha;
	private JRadioButton rdbTarde;
	private JTextArea Observacoes;
	private JCheckBox chkPromocoes;
	private JTable tabela;
	private DefaultTableModel modeloTabela;
	private JLabel lblResultado;

	// o controller é quem guarda e mexe nos dados (MVC)
	private ClienteController controller = new ClienteController();

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
					CadastroOficina frame = new CadastroOficina();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public CadastroOficina() {

		setTitle("Cadastro de Cliente - Oficina Mecânica");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 20, 1050, 740);

		// ---------- CORES DA TELA ----------
		Color corFundo = new Color(44, 62, 80);
		Color corTexto = Color.WHITE;
		Color corDestaque = new Color(243, 156, 18);

		contentPane = new JPanel();
		contentPane.setBackground(corFundo);
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitulo = new JLabel("Cadastro de Cliente");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitulo.setForeground(corDestaque);
		lblTitulo.setBounds(140, 10, 300, 30);
		contentPane.add(lblTitulo);

		// ---------- DADOS PESSOAIS ----------

		JLabel lblNome = new JLabel("Nome:");
		lblNome.setForeground(corTexto);
		lblNome.setBounds(30, 50, 100, 20);
		contentPane.add(lblNome);

		Nome = new JTextField();
		Nome.setBounds(140, 50, 320, 20);
		contentPane.add(Nome);

		JLabel lblEmail = new JLabel("E-mail:");
		lblEmail.setForeground(corTexto);
		lblEmail.setBounds(30, 82, 100, 20);
		contentPane.add(lblEmail);

		Email = new JTextField();
		Email.setBounds(140, 82, 320, 20);
		contentPane.add(Email);

		JLabel lblCpf = new JLabel("CPF:");
		lblCpf.setForeground(corTexto);
		lblCpf.setBounds(30, 114, 100, 20);
		contentPane.add(lblCpf);

		Cpf = new JTextField();
		Cpf.setBounds(140, 114, 320, 20);
		contentPane.add(Cpf);

		JLabel lblTelefone = new JLabel("Telefone:");
		lblTelefone.setForeground(corTexto);
		lblTelefone.setBounds(30, 146, 100, 20);
		contentPane.add(lblTelefone);

		Telefone = new JTextField();
		Telefone.setBounds(140, 146, 320, 20);
		contentPane.add(Telefone);

		JLabel lblEndereco = new JLabel("Endereço:");
		lblEndereco.setForeground(corTexto);
		lblEndereco.setBounds(30, 178, 100, 20);
		contentPane.add(lblEndereco);

		Endereco = new JTextField();
		Endereco.setBounds(140, 178, 320, 20);
		contentPane.add(Endereco);

		JLabel lblCidade = new JLabel("Cidade:");
		lblCidade.setForeground(corTexto);
		lblCidade.setBounds(30, 210, 100, 20);
		contentPane.add(lblCidade);

		Cidade = new JTextField();
		Cidade.setBounds(140, 210, 160, 20);
		contentPane.add(Cidade);

		JLabel lblEstado = new JLabel("Estado:");
		lblEstado.setForeground(corTexto);
		lblEstado.setBounds(320, 210, 50, 20);
		contentPane.add(lblEstado);

		Estado = new JComboBox<String>();
		Estado.addItem("SC");
		Estado.addItem("PR");
		Estado.addItem("RS");
		Estado.addItem("SP");
		Estado.addItem("RJ");
		Estado.addItem("MG");
		Estado.addItem("Outro");
		Estado.setBounds(375, 210, 85, 20);
		contentPane.add(Estado);

		// ---------- DADOS DO VEÍCULO ----------

		JLabel lblMarca = new JLabel("Marca do carro:");
		lblMarca.setForeground(corTexto);
		lblMarca.setBounds(30, 242, 110, 20);
		contentPane.add(lblMarca);

		Marca = new JComboBox<String>();
		Marca.addItem("Selecione");
		Marca.addItem("Chevrolet");
		Marca.addItem("Fiat");
		Marca.addItem("Ford");
		Marca.addItem("Honda");
		Marca.addItem("Hyundai");
		Marca.addItem("Renault");
		Marca.addItem("Toyota");
		Marca.addItem("Volkswagen");
		Marca.addItem("Outra");
		Marca.setBounds(140, 242, 320, 20);
		contentPane.add(Marca);

		JLabel lblModelo = new JLabel("Modelo:");
		lblModelo.setForeground(corTexto);
		lblModelo.setBounds(30, 274, 100, 20);
		contentPane.add(lblModelo);

		Modelo = new JTextField();
		Modelo.setBounds(140, 274, 320, 20);
		contentPane.add(Modelo);

		JLabel lblPlaca = new JLabel("Placa:");
		lblPlaca.setForeground(corTexto);
		lblPlaca.setBounds(30, 306, 100, 20);
		contentPane.add(lblPlaca);

		Placa = new JTextField();
		Placa.setBounds(140, 306, 320, 20);
		contentPane.add(Placa);

		JLabel lblAno = new JLabel("Ano:");
		lblAno.setForeground(corTexto);
		lblAno.setBounds(30, 338, 100, 20);
		contentPane.add(lblAno);

		Ano = new JComboBox<String>();
		Ano.addItem("Selecione");
		for (int i = 2026; i >= 1990; i--) {
			Ano.addItem("" + i);
		}
		Ano.setBounds(140, 338, 110, 20);
		contentPane.add(Ano);

		JLabel lblKm = new JLabel("Km rodados:");
		lblKm.setForeground(corTexto);
		lblKm.setBounds(280, 338, 80, 20);
		contentPane.add(lblKm);

		Km = new JTextField();
		Km.setBounds(365, 338, 95, 20);
		contentPane.add(Km);

		JLabel lblCombustivel = new JLabel("Combustível:");
		lblCombustivel.setForeground(corTexto);
		lblCombustivel.setBounds(30, 370, 100, 20);
		contentPane.add(lblCombustivel);

		rdbGasolina = new JRadioButton("Gasolina");
		rdbGasolina.setForeground(corTexto);
		rdbGasolina.setBackground(corFundo);
		rdbGasolina.setBounds(140, 370, 80, 20);
		contentPane.add(rdbGasolina);

		rdbEtanol = new JRadioButton("Etanol");
		rdbEtanol.setForeground(corTexto);
		rdbEtanol.setBackground(corFundo);
		rdbEtanol.setBounds(225, 370, 70, 20);
		contentPane.add(rdbEtanol);

		rdbFlex = new JRadioButton("Flex");
		rdbFlex.setForeground(corTexto);
		rdbFlex.setBackground(corFundo);
		rdbFlex.setSelected(true);
		rdbFlex.setBounds(300, 370, 60, 20);
		contentPane.add(rdbFlex);

		rdbDiesel = new JRadioButton("Diesel");
		rdbDiesel.setForeground(corTexto);
		rdbDiesel.setBackground(corFundo);
		rdbDiesel.setBounds(365, 370, 80, 20);
		contentPane.add(rdbDiesel);

		ButtonGroup grupoCombustivel = new ButtonGroup();
		grupoCombustivel.add(rdbGasolina);
		grupoCombustivel.add(rdbEtanol);
		grupoCombustivel.add(rdbFlex);
		grupoCombustivel.add(rdbDiesel);

		// ---------- SERVIÇO ----------

		JLabel lblServico = new JLabel("Serviço:");
		lblServico.setForeground(corTexto);
		lblServico.setBounds(30, 402, 100, 20);
		contentPane.add(lblServico);

		Servico = new JComboBox<String>();
		Servico.addItem("Selecione");
		Servico.addItem("Troca de óleo");
		Servico.addItem("Revisão completa");
		Servico.addItem("Freios");
		Servico.addItem("Suspensão");
		Servico.addItem("Alinhamento e balanceamento");
		Servico.addItem("Parte elétrica");
		Servico.addItem("Ar-condicionado");
		Servico.addItem("Outro");
		Servico.setBounds(140, 402, 320, 20);
		contentPane.add(Servico);

		JLabel lblPeriodo = new JLabel("Período:");
		lblPeriodo.setForeground(corTexto);
		lblPeriodo.setBounds(30, 434, 100, 20);
		contentPane.add(lblPeriodo);

		rdbManha = new JRadioButton("Manhã");
		rdbManha.setForeground(corTexto);
		rdbManha.setBackground(corFundo);
		rdbManha.setSelected(true);
		rdbManha.setBounds(140, 434, 100, 20);
		contentPane.add(rdbManha);

		rdbTarde = new JRadioButton("Tarde");
		rdbTarde.setForeground(corTexto);
		rdbTarde.setBackground(corFundo);
		rdbTarde.setBounds(250, 434, 100, 20);
		contentPane.add(rdbTarde);

		ButtonGroup grupoPeriodo = new ButtonGroup();
		grupoPeriodo.add(rdbManha);
		grupoPeriodo.add(rdbTarde);

		JLabel lblPagamento = new JLabel("Pagamento:");
		lblPagamento.setForeground(corTexto);
		lblPagamento.setBounds(30, 466, 100, 20);
		contentPane.add(lblPagamento);

		Pagamento = new JComboBox<String>();
		Pagamento.addItem("Selecione");
		Pagamento.addItem("Dinheiro");
		Pagamento.addItem("Pix");
		Pagamento.addItem("Cartão de débito");
		Pagamento.addItem("Cartão de crédito");
		Pagamento.setBounds(140, 466, 320, 20);
		contentPane.add(Pagamento);

		JLabel lblObs = new JLabel("Observações:");
		lblObs.setForeground(corTexto);
		lblObs.setBounds(30, 498, 100, 20);
		contentPane.add(lblObs);

		Observacoes = new JTextArea();
		Observacoes.setLineWrap(true);
		JScrollPane scrollObs = new JScrollPane(Observacoes);
		scrollObs.setBounds(140, 498, 320, 60);
		contentPane.add(scrollObs);

		chkPromocoes = new JCheckBox("Quero receber promoções por e-mail");
		chkPromocoes.setForeground(corTexto);
		chkPromocoes.setBackground(corFundo);
		chkPromocoes.setBounds(140, 570, 320, 20);
		contentPane.add(chkPromocoes);

		// ---------- TABELA (lista de clientes gravados) ----------

		JLabel lblLista = new JLabel("Clientes cadastrados");
		lblLista.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblLista.setForeground(corDestaque);
		lblLista.setBounds(490, 15, 300, 25);
		contentPane.add(lblLista);

		modeloTabela = new DefaultTableModel(new String[] { "Nome", "CPF", "Telefone", "Veículo", "Serviço" }, 0) {
			private static final long serialVersionUID = 1L;

			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};

		tabela = new JTable(modeloTabela);
		tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabela.setBackground(new Color(236, 240, 241));
		tabela.setSelectionBackground(corDestaque);
		tabela.setSelectionForeground(Color.BLACK);
		tabela.getTableHeader().setBackground(new Color(52, 73, 94));
		tabela.getTableHeader().setForeground(Color.WHITE);

		JScrollPane scrollTabela = new JScrollPane(tabela);
		scrollTabela.setBounds(490, 50, 520, 540);
		contentPane.add(scrollTabela);

		// ---------- BOTÕES ----------

		JButton btnGravar = new JButton("Gravar");
		btnGravar.setBackground(new Color(39, 174, 96));
		btnGravar.setForeground(Color.WHITE);
		btnGravar.setOpaque(true);
		btnGravar.setBorderPainted(false);
		btnGravar.setBounds(130, 625, 140, 30);
		contentPane.add(btnGravar);

		JButton btnEditar = new JButton("Editar");
		btnEditar.setBackground(new Color(41, 128, 185));
		btnEditar.setForeground(Color.WHITE);
		btnEditar.setOpaque(true);
		btnEditar.setBorderPainted(false);
		btnEditar.setBounds(295, 625, 140, 30);
		contentPane.add(btnEditar);

		JButton btnApagar = new JButton("Apagar");
		btnApagar.setBackground(new Color(192, 57, 43));
		btnApagar.setForeground(Color.WHITE);
		btnApagar.setOpaque(true);
		btnApagar.setBorderPainted(false);
		btnApagar.setBounds(460, 625, 140, 30);
		contentPane.add(btnApagar);

		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.setBackground(new Color(127, 140, 141));
		btnLimpar.setForeground(Color.WHITE);
		btnLimpar.setOpaque(true);
		btnLimpar.setBorderPainted(false);
		btnLimpar.setBounds(625, 625, 140, 30);
		contentPane.add(btnLimpar);

		JButton btnSair = new JButton("Sair");
		btnSair.setBackground(new Color(52, 73, 94));
		btnSair.setForeground(Color.WHITE);
		btnSair.setOpaque(true);
		btnSair.setBorderPainted(false);
		btnSair.setBounds(790, 625, 140, 30);
		contentPane.add(btnSair);

		lblResultado = new JLabel("");
		lblResultado.setForeground(corDestaque);
		lblResultado.setBounds(30, 670, 700, 20);
		contentPane.add(lblResultado);

		// ---------- CLICAR NA TABELA (carrega o cliente na tela) ----------

		tabela.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {

				int linha = tabela.getSelectedRow();

				if (linha >= 0) {
					mostrarNaTela(controller.buscar(linha));
					lblResultado.setText("Cliente selecionado. Você pode editar ou apagar.");
				}
			}
		});

		// ---------- BOTÃO GRAVAR ----------

		btnGravar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				Cliente cliente = pegarDadosDaTela();

				String erro = controller.validar(cliente, -1);

				if (!erro.equals("")) {
					JOptionPane.showMessageDialog(null, erro, "Atenção", JOptionPane.WARNING_MESSAGE);
					return;
				}

				int resposta = JOptionPane.showConfirmDialog(null,
					"Deseja gravar o cliente " + cliente.getNome() + "?",
					"Confirmar gravação", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

				if (resposta == JOptionPane.YES_OPTION) {
					controller.gravar(cliente);
					atualizarTabela();
					limparCampos();
					lblResultado.setText("Cliente " + cliente.getNome() + " gravado com sucesso!");
					JOptionPane.showMessageDialog(null, "Cliente gravado com sucesso!",
						"Sucesso", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});

		// ---------- BOTÃO EDITAR ----------

		btnEditar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tabela.getSelectedRow();

				if (linha < 0) {
					JOptionPane.showMessageDialog(null,
						"Clique em um cliente da tabela para editar!", "Atenção", JOptionPane.WARNING_MESSAGE);
					return;
				}

				Cliente cliente = pegarDadosDaTela();

				String erro = controller.validar(cliente, linha);

				if (!erro.equals("")) {
					JOptionPane.showMessageDialog(null, erro, "Atenção", JOptionPane.WARNING_MESSAGE);
					return;
				}

				int resposta = JOptionPane.showConfirmDialog(null,
					"Deseja salvar as alterações de " + cliente.getNome() + "?",
					"Confirmar edição", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

				if (resposta == JOptionPane.YES_OPTION) {
					controller.editar(linha, cliente);
					atualizarTabela();
					limparCampos();
					lblResultado.setText("Cliente " + cliente.getNome() + " editado com sucesso!");
					JOptionPane.showMessageDialog(null, "Cliente editado com sucesso!",
						"Sucesso", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});

		// ---------- BOTÃO APAGAR ----------

		btnApagar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tabela.getSelectedRow();

				if (linha < 0) {
					JOptionPane.showMessageDialog(null,
						"Clique em um cliente da tabela para apagar!", "Atenção", JOptionPane.WARNING_MESSAGE);
					return;
				}

				String nome = controller.buscar(linha).getNome();

				int resposta = JOptionPane.showConfirmDialog(null,
					"Tem certeza que deseja apagar o cliente " + nome + "?",
					"Confirmar exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

				if (resposta == JOptionPane.YES_OPTION) {
					controller.apagar(linha);
					atualizarTabela();
					limparCampos();
					lblResultado.setText("Cliente " + nome + " apagado!");
					JOptionPane.showMessageDialog(null, "Cliente apagado com sucesso!",
						"Sucesso", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});

		// ---------- BOTÃO LIMPAR ----------

		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				limparCampos();
				lblResultado.setText("");
			}
		});

		// ---------- BOTÃO SAIR ----------

		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int resposta = JOptionPane.showConfirmDialog(null,
					"Deseja realmente sair?", "Sair", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

				if (resposta == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});
	}

	// ================= MÉTODOS AUXILIARES DA TELA =================

	// lê o que foi digitado na tela e monta um Cliente
	private Cliente pegarDadosDaTela() {

		Cliente c = new Cliente();

		c.setNome(Nome.getText().trim());
		c.setEmail(Email.getText().trim());
		c.setCpf(Cpf.getText().trim());
		c.setTelefone(Telefone.getText().trim());
		c.setEndereco(Endereco.getText().trim());
		c.setCidade(Cidade.getText().trim());
		c.setEstado((String) Estado.getSelectedItem());
		c.setMarca((String) Marca.getSelectedItem());
		c.setModelo(Modelo.getText().trim());
		c.setPlaca(Placa.getText().trim());
		c.setAno((String) Ano.getSelectedItem());
		c.setKm(Km.getText().trim());
		c.setServico((String) Servico.getSelectedItem());
		c.setPagamento((String) Pagamento.getSelectedItem());
		c.setObservacoes(Observacoes.getText().trim());
		c.setPromocoes(chkPromocoes.isSelected());

		if (rdbGasolina.isSelected()) {
			c.setCombustivel("Gasolina");
		} else if (rdbEtanol.isSelected()) {
			c.setCombustivel("Etanol");
		} else if (rdbFlex.isSelected()) {
			c.setCombustivel("Flex");
		} else {
			c.setCombustivel("Diesel");
		}

		if (rdbManha.isSelected()) {
			c.setPeriodo("Manhã");
		} else {
			c.setPeriodo("Tarde");
		}

		return c;
	}

	// pega um Cliente e coloca os dados nos campos da tela
	private void mostrarNaTela(Cliente c) {

		Nome.setText(c.getNome());
		Email.setText(c.getEmail());
		Cpf.setText(c.getCpf());
		Telefone.setText(c.getTelefone());
		Endereco.setText(c.getEndereco());
		Cidade.setText(c.getCidade());
		Estado.setSelectedItem(c.getEstado());
		Marca.setSelectedItem(c.getMarca());
		Modelo.setText(c.getModelo());
		Placa.setText(c.getPlaca());
		Ano.setSelectedItem(c.getAno());
		Km.setText(c.getKm());
		Servico.setSelectedItem(c.getServico());
		Pagamento.setSelectedItem(c.getPagamento());
		Observacoes.setText(c.getObservacoes());
		chkPromocoes.setSelected(c.isPromocoes());

		if (c.getCombustivel().equals("Gasolina")) {
			rdbGasolina.setSelected(true);
		} else if (c.getCombustivel().equals("Etanol")) {
			rdbEtanol.setSelected(true);
		} else if (c.getCombustivel().equals("Flex")) {
			rdbFlex.setSelected(true);
		} else {
			rdbDiesel.setSelected(true);
		}

		if (c.getPeriodo().equals("Manhã")) {
			rdbManha.setSelected(true);
		} else {
			rdbTarde.setSelected(true);
		}
	}

	// deixa todos os campos vazios
	private void limparCampos() {

		Nome.setText("");
		Email.setText("");
		Cpf.setText("");
		Telefone.setText("");
		Endereco.setText("");
		Cidade.setText("");
		Estado.setSelectedIndex(0);
		Marca.setSelectedIndex(0);
		Modelo.setText("");
		Placa.setText("");
		Ano.setSelectedIndex(0);
		Km.setText("");
		rdbFlex.setSelected(true);
		Servico.setSelectedIndex(0);
		rdbManha.setSelected(true);
		Pagamento.setSelectedIndex(0);
		Observacoes.setText("");
		chkPromocoes.setSelected(false);
		tabela.clearSelection();
	}

	// atualiza a tabela com os clientes que estão no controller
	private void atualizarTabela() {

		modeloTabela.setRowCount(0);

		ArrayList<Cliente> clientes = controller.listar();

		for (int i = 0; i < clientes.size(); i++) {
			Cliente c = clientes.get(i);
			modeloTabela.addRow(new Object[] {
				c.getNome(),
				c.getCpf(),
				c.getTelefone(),
				c.getMarca() + " " + c.getModelo(),
				c.getServico()
			});
		}
	}
}
