package com.example.prova01transportedepassageiros.Model;

import com.example.prova01transportedepassageiros.Model.TipoCorrida;

public class CorridaNormal extends TipoCorrida {
    private String cupom;

    public CorridaNormal(String cupom) {
        if (cupom != null && !cupom.isBlank()) {
            if (!cupom.equalsIgnoreCase("APP10") && !cupom.equalsIgnoreCase("CLIENTE20")) {
                throw new IllegalArgumentException("Cupom inválido!");
            }
        }
        this.cupom = cupom;
    }

    @Override
    public String nome() {
        return "Normal";
    }

    @Override
    public String detalhes() {
        if (cupom == null || cupom.isBlank()) {
            return "Sem cupom aplicado";
        }
        return "Cupom aplicado: " + cupom;
    }

    @Override
    public double ajusteValor(double valorBase) {
        if (cupom == null || cupom.isBlank()) return 0.0;
        if (cupom.equalsIgnoreCase("APP10")) return valorBase * 0.10;
        return valorBase * 0.20;
    }

    @Override
    public double valorFinal(double valorBase) {
        return valorBase - ajusteValor(valorBase);
    }
}