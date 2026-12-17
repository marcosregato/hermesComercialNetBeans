package com.br.hermescomercialnetbeans.model;

/**
 * Model class for Fluxo de Caixa (Cash Flow)
 * @author Sistema
 */
public class FluxoCaixa {
    
    private int id;
    private String descricao;
    private String tipo;
    private String valor;
    private String data;
    
    public FluxoCaixa() {
    }
    
    public FluxoCaixa(String descricao, String tipo, String valor, String data) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.valor = valor;
        this.data = data;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getValor() {
        return valor;
    }
    
    public void setValor(String valor) {
        this.valor = valor;
    }
    
    public String getData() {
        return data;
    }
    
    public void setData(String data) {
        this.data = data;
    }
    
    @Override
    public String toString() {
        return "FluxoCaixa{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", tipo='" + tipo + '\'' +
                ", valor='" + valor + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
