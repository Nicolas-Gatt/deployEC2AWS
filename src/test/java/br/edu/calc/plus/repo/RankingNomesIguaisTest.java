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
public class RankingNomesIguaisTest {

  @Autowired private PartidaRepo partidaRepo;

  @Autowired private UsuarioRepo usuarioRepo;

  @Test
  public void testarSeparacaoUsuariosComMesmoNome() {
    Usuario maria1 =
        usuarioRepo.save(
            new Usuario(
                null,
                "Maria Silva",
                "maria1",
                "maria1@teste.com",
                "123456",
                "JF",
                LocalDate.of(2026, 11, 14)));
    Usuario maria2 =
        usuarioRepo.save(
            new Usuario(
                null,
                "Maria Silva",
                "maria2",
                "maria2@teste.com",
                "123456",
                "JF",
                LocalDate.of(2026, 11, 14)));

    Partida p1 = new Partida(null, LocalDateTime.now(), 300.0, 200L);
    p1.setUsuario(maria1);
    partidaRepo.save(p1);

    Partida p2 = new Partida(null, LocalDateTime.now(), 150.0, 180L);
    p2.setUsuario(maria2);
    partidaRepo.save(p2);

    List<RankingDto> ranking = partidaRepo.getRanking();

    assertEquals(2, ranking.size());
    assertEquals(300.0, ranking.get(0).getBonusTotal());
    assertEquals(150.0, ranking.get(1).getBonusTotal());
  }
}
