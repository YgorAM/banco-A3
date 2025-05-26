//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao

import java.security.Timestamp;

public class Transacao {
    private int id;
    private String numeroConta;
    private String tipo;
    private double valor;
    private java.sql.Timestamp data;
    private String descricao;

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumeroConta() { return numeroConta; }
    public void setNumeroConta(String numeroConta) { this.numeroConta = numeroConta; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public java.sql.Timestamp getData() { return data; }
    public void setData(java.sql.Timestamp data) { this.data = data; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return String.format("[%s] %s - R$ %.2f (%s)", data, tipo, valor, descricao);
    }
}
