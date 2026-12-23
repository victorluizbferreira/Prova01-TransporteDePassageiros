package com.example.prova01transportedepassageiros.Model;

public abstract class TipoCorrida {
    public abstract String nome();
    public abstract String detalhes();
    public abstract double ajusteValor(double valorBase);
    public abstract double valorFinal(double valorBase);
}
