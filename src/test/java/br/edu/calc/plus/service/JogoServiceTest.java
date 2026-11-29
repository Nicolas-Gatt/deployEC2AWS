package br.edu.calc.plus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.edu.calc.plus.domain.EOperator;
import br.edu.calc.plus.domain.Jogo;
import br.edu.calc.plus.repo.JogoRepo;

@ExtendWith(MockitoExtension.class)
class JogoServiceTest {

    @Mock
    private JogoRepo jDao;

    @Mock
    private Random rand;

    @InjectMocks
    private JogoService jogoService;

    @Test
    void bonusInicialParaMultiplicacaoAplicaIndiceDoUsuario() {
        when(rand.nextDouble()).thenReturn(0.0);
        when(jDao.getAllAcertosUser(42)).thenReturn(11L);

        BigDecimal bonus = jogoService.bonusInicial(EOperator.multiplicacao, 42);

        assertEquals(new BigDecimal("0.55"), bonus);
    }

    @Test
    void criarJogosAleatoriosEvitaDivisaoPorZero() {
        when(rand.nextInt(50)).thenReturn(7, 0);
        when(rand.nextInt(4)).thenReturn(3);
        when(rand.nextDouble()).thenReturn(0.0);
        when(jDao.getAllAcertosUser(42)).thenReturn(0L);

        List<Jogo> jogos = jogoService.criarJogosAleatorio(1, 42);

        assertEquals(1, jogos.size());
        assertEquals(EOperator.divisao, jogos.get(0).getOperador());
        assertEquals(1.0, jogos.get(0).getValor2(), 0.0);
    }
}
