package com.example.prova01transportedepassageiros.Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Corrida {
    private String nomePassageiro;
    private String cpfPassageiro;
    private String origemViagem;
    private String destinyViagem;
    private LocalDate dataCorrida;
    private double distancia;
    private String tipoVeiculo;
    private TipoCorrida tipoCorrida;

    public Corrida(String nomePassageiro, String cpfPassageiro, String origemViagem, String destinyViagem, LocalDate dataCorrida, double distancia, String tipoVeiculo, TipoCorrida tipoCorrida) {

        if (distancia <= 0) {
            throw new IllegalArgumentException("A distância deve ser maior que zero!");
        }

        this.nomePassageiro = nomePassageiro;
        this.cpfPassageiro = cpfPassageiro;
        this.origemViagem = origemViagem;
        this.destinyViagem = destinyViagem;
        this.dataCorrida = dataCorrida;
        this.distancia = distancia;
        this.tipoVeiculo = tipoVeiculo;
        this.tipoCorrida = tipoCorrida;
    }

    public double valorInicial() {
        return tipoVeiculo.equalsIgnoreCase("Carro") ? 5.0 : 3.0;
    }

    public double valorPorKm() {
        return tipoVeiculo.equalsIgnoreCase("Carro") ? 2.50 : 1.50;
    }

    public double valorBase() {
        return valorInicial() + (distancia * valorPorKm());
    }

    public double ajusteAplicado() {
        return tipoCorrida.ajusteValor(valorBase());
    }

    public double valorFinal() {
        return tipoCorrida.valorFinal(valorBase());
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("""
                Nome do Passageiro: %s
                CPF: %s
                Origem: %s
                Destino: %s
                Data da Corrida: %s
                Veículo: %s
                Tipo de Corrida: %s
                %s
                Distância: %.2f km
                Valor Base: R$%.2f
                Ajuste Aplicado: R$%.2f
                Valor Final: R$%.2f
                """,
                nomePassageiro, cpfPassageiro,origemViagem , destinyViagem,
                dataCorrida.format(formato), tipoVeiculo, tipoCorrida.nome(), tipoCorrida.detalhes(),
                distancia, valorBase(), ajusteAplicado(), valorFinal());
    }

    public String getNomePassageiro() {
        return nomePassageiro;
    }

    public String getCpfPassageiro() {
        return cpfPassageiro;
    }

    public String getDestinyViagem() {
        return destinyViagem;
    }

    public LocalDate getDataCorrida() {
        return dataCorrida;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    public TipoCorrida getTipoCorrida() {
        return tipoCorrida;
    }

    public String getOrigemViagem() {
        return origemViagem;
    }
}
