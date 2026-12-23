package com.example.prova01transportedepassageiros.Model;

public class CorridaDinamica extends TipoCorrida{
    private String acrescimo;

    public CorridaDinamica(String acrescimo) {
        if (!"50%".equals(acrescimo) && !"100%".equals(acrescimo)) {
            throw new IllegalArgumentException("Acréscimo inválido para corrida Dinâmica!");
        }
        this.acrescimo = acrescimo;
    }
    @Override
    public String nome() {
        return "Dinâmica";
    }

    @Override
    public String detalhes() {
        return "Acréscimo aplicado: " + acrescimo;
    }

    @Override
    public double ajusteValor(double valorBase) {
        double percentual = acrescimo.equals("50%") ? 0.50 : 1.00;
        return valorBase * percentual;
    }

    @Override
    public double valorFinal(double valorBase) {
        return valorBase + ajusteValor(valorBase);
    }
}
