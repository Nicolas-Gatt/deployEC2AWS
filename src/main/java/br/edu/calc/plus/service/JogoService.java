package br.edu.calc.plus.service;

import br.edu.calc.plus.domain.Jogo;
import br.edu.calc.plus.domain.Operator;
import br.edu.calc.plus.repo.JogoRepo;
import br.edu.calc.plus.util.Util;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/** Creates arithmetic games and calculates their scoring bonuses. */
@Service
public class JogoService {

  @Autowired private JogoRepo jogoRepo;

  @Autowired private Random rand;

  public String getAllErros() {

    return Util.formatEmK(jogoRepo.getAllErros());
  }

  public long getAllAcertos() {
    return jogoRepo.getAllAcertos();
  }

  /**
   * Returns the daily correct-answer totals for the last ten days.
   *
   * @return one correct-answer count for each day, oldest first
   */
  public long[] getAcertosUltimos10Dias() {
    long[] values = new long[10];
    for (int i = 1; i <= 10; i++) {
      LocalDateTime dtIni = LocalDate.now().minusDays(10 - i).atStartOfDay();
      LocalDateTime dtFim = LocalDate.now().minusDays(10 - i).atTime(23, 59, 59);
      values[i - 1] = jogoRepo.getAcertosDia(dtIni, dtFim);
    }
    return values;
  }

  /**
   * Returns the daily incorrect-answer totals for the last ten days.
   *
   * @return one incorrect-answer count for each day, oldest first
   */
  public long[] getErrosUltimos10Dias() {
    long[] values = new long[10];
    for (int i = 1; i <= 10; i++) {
      LocalDateTime dtIni = LocalDate.now().minusDays(10 - i).atStartOfDay();
      LocalDateTime dtFim = LocalDate.now().minusDays(10 - i).atTime(23, 59, 59);
      values[i - 1] = jogoRepo.getErrosDia(dtIni, dtFim);
    }
    return values;
  }

  private double bonusOperacao(Operator operador) {
    if (operador == Operator.soma) {
      return 0.1;
    } else if (operador == Operator.divisao) {
      return 0.9;
    }
    if (operador == Operator.multiplicacao) {
      return 0.5;
    }
    if (operador == Operator.subtracao) {
      return 0.2;
    }
    return 0;
  }

  private double bonusUsuario(int id) {
    final long tot = jogoRepo.getAllAcertosUser(id);
    double perc =
        (tot <= 10)
            ? 0
            : (tot <= 50)
                ? 0.1
                : (tot <= 100) ? 0.2 : (tot <= 150) ? 0.3 : (tot <= 200) ? 0.5 : 0.8;
    return perc;
  }

  /**
   * Calculates the initial bonus for an operation and user.
   *
   * @param operador the operation used in the game
   * @param id the user identifier
   * @return the initial bonus rounded down to two decimal places
   */
  public BigDecimal bonusInicial(Operator operador, int id) {
    double valor = rand.nextDouble();
    valor *= 9;
    valor += bonusOperacao(operador);
    valor *= (1 + bonusUsuario(id));
    return Util.truncateDecimal(valor, 2);
  }

  /**
   * Creates a list of randomly generated games for a user.
   *
   * @param idx the number of games to create
   * @param idUser the user identifier
   * @return the generated games
   */
  public List<Jogo> criarJogosAleatorio(int idx, int idUser) {
    List<Jogo> jogos = new ArrayList<>();
    for (int j = 0; j < idx; j++) {
      final int v1 = rand.nextInt(50);
      int v2 = rand.nextInt(50);
      final int pos = rand.nextInt(4);
      final Operator op = Operator.values()[pos];
      if (op == Operator.divisao && v2 == 0) {
        v2 = 1;
      }
      Jogo jogo = new Jogo(null, v1, v2, op, op.calcular(v1, v2), -1111, 0);
      jogo.setBonus(bonusInicial(op, idUser).doubleValue());
      jogos.add(jogo);
    }

    return jogos;
  }
}
