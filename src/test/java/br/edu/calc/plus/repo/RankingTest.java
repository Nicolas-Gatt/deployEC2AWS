package br.edu.calc.plus.repo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import br.edu.calc.plus.domain.Partida;
import br.edu.calc.plus.domain.Usuario;
import br.edu.calc.plus.domain.dto.RankingDto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
public class RankingTest {

  @Autowired private PartidaRepo partidaRepo;

  @Autowired private UsuarioRepo usuarioRepo;

  @Test
  public void testarDesempateRanking() {
    Usuario maisLento =
        usuarioRepo.save(
            new Usuario(
                null,
                "Empate Mais Lento",
                "lento",
                "lento@teste.com",
                "123456",
                "JF",
                LocalDate.of(2026, 11, 14)));
    Usuario primeiro =
        usuarioRepo.save(
            new Usuario(
                null,
                "Primeiro Lugar",
                "primeiro",
                "primeiro@teste.com",
                "123456",
                "JF",
                LocalDate.of(2026, 11, 14)));
    Usuario maisRapido =
        usuarioRepo.save(
            new Usuario(
                null,
                "Empate Mais Rapido",
                "rapido",
                "rapido@teste.com",
                "123456",
                "JF",
                LocalDate.of(2026, 11, 14)));

    Partida p1 = new Partida(null, LocalDateTime.now(), 150.0, 300L);
    p1.setUsuario(maisLento);
    partidaRepo.save(p1);

    Partida p2 = new Partida(null, LocalDateTime.now(), 200.0, 400L);
    p2.setUsuario(primeiro);
    partidaRepo.save(p2);

    Partida p3 = new Partida(null, LocalDateTime.now(), 150.0, 180L);
    p3.setUsuario(maisRapido);
    partidaRepo.save(p3);

    List<RankingDto> ranking = partidaRepo.getRanking();

    assertEquals("Primeiro Lugar", ranking.get(0).getNome());
    assertEquals("Empate Mais Rapido", ranking.get(1).getNome());
    assertEquals("Empate Mais Lento", ranking.get(2).getNome());
  }
}
