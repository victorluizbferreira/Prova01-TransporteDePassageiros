package com.example.prova01transportedepassageiros.Model;

public class CorridaPromocional extends  TipoCorrida{
    @Override
    public String nome() {
        return "Promocional";
    }

    @Override
    public String detalhes() {
        return "Desconto fixo de 40%";
    }

    @Override
    public double ajusteValor(double valorBase) {
        return valorBase * 0.40;
    }

    @Override
    public double valorFinal(double valorBase) {
        return valorBase - ajusteValor(valorBase);
    }
}
