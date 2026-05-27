package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import controller.ClienteController;

public class TelaCliente extends JFrame {

    private static final long serialVersionUID = 1L;
    private JLabel lblId;
    private JLabel lblNome;
    private JLabel lblSobrenome;
    private JLabel lblNomeMae;
    private JLabel lblNomePai;
    private JLabel lblCPF;
    private JLabel lblDataNascimento;
    private JLabel lblEndereco;
    private JLabel lblCEP;
    
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtSobrenome;
    private JTextField txtNomeMae;
    private JTextField txtNomePai;
    private JTextField txtCPF;
    private JTextField txtDataNascimento;
    private JTextField txtEndereco;
    private JTextField txtCEP;


    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnExcluir;
    private JButton btnLimpar;

    private JTable tabelaClientes;
    private DefaultTableModel modeloTabela;

    private ClienteController controller;

    public TelaCliente() {
        setTitle("Cadastro de Clientes - Ira do GRANDE JEFF");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        criarComponentes();

        controller = new ClienteController(this);
        configurarEventos();
        controller.carregarTabela();
    }

    private void criarComponentes() {
        JPanel painelCadastro = new JPanel(new GridLayout(3, 2, 10, 10));
        painelCadastro.setBorder(BorderFactory.createTitledBorder("Dados do Cliente"));

        lblId = new JLabel("ID:");
        txtId = new JTextField();
        txtId.setEditable(false);

        lblNome = new JLabel("Nome:");
        txtNome = new JTextField();

        lblSobrenome = new JLabel("Sobrenome:");
        txtSobrenome = new JTextField();
        
        lblNomeMae = new JLabel("Nome da mãe:");
        txtNomeMae = new JTextField();
        
        lblNomePai = new JLabel("Nome do pai:");
        txtNomePai = new JTextField();
        
        lblCPF = new JLabel("CPF:");
        txtCPF = new JTextField();
        
        lblDataNascimento = new JLabel("Data de nascimento:");
        txtDataNascimento = new JTextField();
        
        lblEndereco = new JLabel("Endereço:");
        txtEndereco = new JTextField();
        
        lblCEP = new JLabel("CEP:");
        txtCEP = new JTextField();

        painelCadastro.add(lblId);
        painelCadastro.add(txtId);
        painelCadastro.add(lblNome);
        painelCadastro.add(txtNome);
        painelCadastro.add(lblSobrenome);
        painelCadastro.add(txtSobrenome);
        painelCadastro.add(lblNomeMae);
        painelCadastro.add(txtNomeMae);
        painelCadastro.add(lblNomePai);
        painelCadastro.add(txtNomePai);
        painelCadastro.add(lblCPF);
        painelCadastro.add(txtCPF);
        painelCadastro.add(lblDataNascimento);
        painelCadastro.add(txtDataNascimento);
        painelCadastro.add(lblEndereco);
        painelCadastro.add(txtEndereco);
        painelCadastro.add(lblCEP);
        painelCadastro.add(txtCEP);
        

        add(painelCadastro, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new Object[] { "ID", "Nome", "Sobrenome", "Nome da Mãe", "Nome do Pai", "CPF", "Data de Nascimento", "Endereço", "CEP" }, 0) {
            private static final long serialVersionUID = 1L;

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaClientes = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabelaClientes);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Clientes"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnNovo = new JButton("Novo");
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.limpar();
            }
        });

        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.salvar();
            }
        });

        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.excluir();
            }
        });

        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.limpar();
            }
        });

        tabelaClientes.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                controller.preencherFormulario();
            }
        });
    }

	public JTextField getTxtId() {
		return txtId;
	}

	public void setTxtId(JTextField txtId) {
		this.txtId = txtId;
	}

	public JTextField getTxtNome() {
		return txtNome;
	}

	public void setTxtNome(JTextField txtNome) {
		this.txtNome = txtNome;
	}

	public JTextField getTxtSobrenome() {
		return txtSobrenome;
	}

	public void setTxtSobrenome(JTextField txtSobrenome) {
		this.txtSobrenome = txtSobrenome;
	}

	public JTextField getTxtNomeMae() {
		return txtNomeMae;
	}

	public void setTxtNomeMae(JTextField txtNomeMae) {
		this.txtNomeMae = txtNomeMae;
	}

	public JTextField getTxtNomePai() {
		return txtNomePai;
	}

	public void setTxtNomePai(JTextField txtNomePai) {
		this.txtNomePai = txtNomePai;
	}

	public JTextField getTxtCPF() {
		return txtCPF;
	}

	public void setTxtCPF(JTextField txtCPF) {
		this.txtCPF = txtCPF;
	}

	public JTextField getTxtDataNascimento() {
		return txtDataNascimento;
	}

	public void setTxtDataNascimento(JTextField txtDataNascimento) {
		this.txtDataNascimento = txtDataNascimento;
	}

	public JTextField getTxtEndereco() {
		return txtEndereco;
	}

	public void setTxtEndereco(JTextField txtEndereco) {
		this.txtEndereco = txtEndereco;
	}

	public JTextField getTxtCEP() {
		return txtCEP;
	}

	public void setTxtCEP(JTextField txtCEP) {
		this.txtCEP = txtCEP;
	}

	public JTable getTabelaClientes() {
		return tabelaClientes;
	}

	public void setTabelaClientes(JTable tabelaClientes) {
		this.tabelaClientes = tabelaClientes;
	}

    
}
