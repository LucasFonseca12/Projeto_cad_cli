package model;

public class Cliente {

    private int id;
    private String nome;
    private String sobrenome;
    private String nomeMae;
    private String nomePai;
    private String CPF;
    private String dataNascimento;
    private String endereco;
    private String CEP;
       

    public Cliente() {
    }


	public Cliente( String nome, String sobrenome, String nomeMae, String nomePai, String CPF,
			String dataNascimento, String endereco, String CEP) {
		
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.nomeMae = nomeMae;
		this.nomePai = nomePai;
		this.CPF = CPF;
		this.dataNascimento = dataNascimento;
		this.endereco = endereco;
		this.CEP = CEP;
	}
	
	public Cliente(int id, String nome, String sobrenome, String nomeMae, String nomePai, String CPF,
			String dataNascimento, String endereco, String CEP) {
		
		this.id = id;
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.nomeMae = nomeMae;
		this.nomePai = nomePai;
		this.CPF = CPF;
		this.dataNascimento = dataNascimento;
		this.endereco = endereco;
		this.CEP = CEP;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getSobrenome() {
		return sobrenome;
	}


	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}


	public String getNomeMae() {
		return nomeMae;
	}


	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}


	public String getNomePai() {
		return nomePai;
	}


	public void setNomePai(String nomePai) {
		this.nomePai = nomePai;
	}


	public String getCPF() {
		return CPF;
	}


	public void setCPF(String CPF) {
		this.CPF = CPF;
	}


	public String getDataNascimento() {
		return dataNascimento;
	}


	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}


	public String getEndereco() {
		return endereco;
	}


	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}


	public String getCEP() {
		return CEP;
	}


	public void setCEP(String CEP) {
		this.CEP = CEP;
	}  
	
	
 
}
