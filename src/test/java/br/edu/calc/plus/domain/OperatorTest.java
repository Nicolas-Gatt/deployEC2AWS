package br.edu.calc.plus.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class OperatorTest {

  @Test
  void divisaoDeSetePorDoisConsideraTresUmaRespostaCorreta() {
    double resultado = Operator.divisao.calcular(7, 2);
    Jogo jogo = new Jogo(null, 7, 2, Operator.divisao, resultado, 3, 0);

    assertEquals(3, resultado);
    assertTrue(jogo.isCorrect());
  }

  @Test
  void divisaoPorZeroLancaExcecao() {
    assertThrows(ArithmeticException.class, () -> Operator.divisao.calcular(7, 0));
  }

  @Test
  void operadoresBasicosCalculamOsResultadosEsperados() {
    assertEquals(9, Operator.soma.calcular(7, 2));
    assertEquals(5, Operator.subtracao.calcular(7, 2));
    assertEquals(14, Operator.multiplicacao.calcular(7, 2));
  }
}
