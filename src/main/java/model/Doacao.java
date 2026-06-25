package model;

import java.time.LocalDate;

public class Doacao {

    private int idDoacao;
    private int idFamilia;
    private int codigoProduto;
    private LocalDate dataDoacao;
    private int quantidadeEntregue;

    public Doacao() {
    }

    public Doacao(int idDoacao,
                  int idFamilia,
                  int codigoProduto,
                  LocalDate dataDoacao,
                  int quantidadeEntregue) {

        this.idDoacao = idDoacao;
        this.idFamilia = idFamilia;
        this.codigoProduto = codigoProduto;
        this.dataDoacao = dataDoacao;
        this.quantidadeEntregue = quantidadeEntregue;
    }

    public int getIdDoacao() {
        return idDoacao;
    }

    public void setIdDoacao(int idDoacao) {
        this.idDoacao = idDoacao;
    }

    public int getIdFamilia() {
        return idFamilia;
    }

    public void setIdFamilia(int idFamilia) {
        this.idFamilia = idFamilia;
    }

    public int getCodigoProduto() {
        return codigoProduto;
    }

    public void setCodigoProduto(int codigoProduto) {
        this.codigoProduto = codigoProduto;
    }

    public LocalDate getDataDoacao() {
        return dataDoacao;
    }

    public void setDataDoacao(LocalDate dataDoacao) {
        this.dataDoacao = dataDoacao;
    }

    public int getQuantidadeEntregue() {
        return quantidadeEntregue;
    }

    public void setQuantidadeEntregue(int quantidadeEntregue) {
        this.quantidadeEntregue = quantidadeEntregue;
    }

    @Override
    public String toString() {
        return "Doacao{" +
                "idDoacao=" + idDoacao +
                ", idFamilia=" + idFamilia +
                ", codigoProduto=" + codigoProduto +
                ", dataDoacao=" + dataDoacao +
                ", quantidadeEntregue=" + quantidadeEntregue +
                '}';
    }
}