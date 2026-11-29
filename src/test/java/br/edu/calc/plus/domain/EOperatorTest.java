package br.edu.calc.plus.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EOperatorTest {

    @Test
    void divisaoDeSetePorDoisConsideraTresUmaRespostaCorreta() {
        double resultado = EOperator.divisao.calcular(7, 2);
        Jogo jogo = new Jogo(null, 7, 2, EOperator.divisao, resultado, 3, 0);

        assertEquals(3, resultado);
        assertTrue(jogo.isCorrect());
    }

    @Test
    void divisaoPorZeroLancaExcecao() {
        assertThrows(ArithmeticException.class, () -> EOperator.divisao.calcular(7, 0));
    }

    @Test
    void operadoresBasicosCalculamOsResultadosEsperados() {
        assertEquals(9, EOperator.soma.calcular(7, 2));
        assertEquals(5, EOperator.subtracao.calcular(7, 2));
        assertEquals(14, EOperator.multiplicacao.calcular(7, 2));
    }
}
