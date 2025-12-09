package br.edu.infnet.testeAT.ex03;

public class Endereco {
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;
    private String ibge;
    private String gia;
    private String ddd;
    private String siafi;
    private boolean erro; 
    
    public String getCep() { return cep; }
    public String getLogradouro() { return logradouro; }
    public String getLocalidade() { return localidade; }
    public String getUf() {return uf;}
    public boolean isErro() { return erro; }
}
