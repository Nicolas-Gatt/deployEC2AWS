package br.edu.calc.plus.service;

import br.edu.calc.plus.domain.Jogo;
import br.edu.calc.plus.domain.Partida;
import br.edu.calc.plus.domain.dto.JogoListDto;
import br.edu.calc.plus.domain.dto.RankingDto;
import br.edu.calc.plus.repo.JogoRepo;
import br.edu.calc.plus.repo.PartidaRepo;
import br.edu.calc.plus.repo.UsuarioRepo;
import br.edu.calc.plus.util.Util;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Manages competition attempts, answers, scores, and rankings. */
@Service
public class PartidaService {

  @Autowired private PartidaRepo partidaRepo;

  @Autowired private JogoRepo jogoRepo;

  @Autowired private UsuarioRepo usuarioRepo;

  @Autowired private JogoService jogoService;

  public String getPremioUsers() {
    Double premio = partidaRepo.getAllBonus();
    return Util.formatarMoeda(premio == null ? 0 : premio);
  }

  /**
   * Retrieves the competition summaries belonging to a user.
   *
   * @param idUserLogado the authenticated user's identifier
   * @return the user's competition summaries
   */
  @Transactional
  public List<JogoListDto> getMeusJogos(int idUserLogado) {

    List<JogoListDto> lista = new ArrayList<>();

    List<Partida> partidas = partidaRepo.findByUsuarioId(idUserLogado);

    partidas.forEach(
        p -> {
          lista.add(
              new JogoListDto(
                  p.getId(),
                  p.getData(),
                  p.getBonificacao(),
                  p.getAcertos(),
                  p.getErros(),
                  p.getTempo()));
        });

    return lista;
  }

  /**
   * Checks whether a user has already competed today.
   *
   * @param idUserLogado the user's identifier
   * @return {@code true} if the user has a competition today
   */
  public boolean userJaCompetiuHoje(Integer idUserLogado) {

    LocalDateTime dtIni = LocalDate.now().atStartOfDay();
    LocalDateTime dtFim = LocalDate.now().atTime(23, 59, 59);

    return partidaRepo.getUsuarioCompetil(idUserLogado, dtIni, dtFim) >= 1;
  }

  /**
   * Creates a competition and its randomly generated games.
   *
   * @param idUser the user's identifier
   * @return the created competition
   * @throws Exception if the competition or its games cannot be created
   */
  @Transactional(rollbackFor = Exception.class)
  public Partida iniciarPartida(Integer idUser) throws Exception {

    Partida part = new Partida(null, LocalDateTime.now(), 0, 0);
    part.setUsuario(usuarioRepo.getById(idUser));
    try {

      partidaRepo.save(part);

      part.setJogoList(jogoService.criarJogosAleatorio(10, idUser));

      for (Jogo jogo : part.getJogoList()) {
        jogo.setPartida(part);
        jogoRepo.save(jogo);
      }
      partidaRepo.save(part);
      return part;
    } catch (Exception e) {
      throw new Exception("Erro ao criar a partida :: " + e.getMessage());
    }
  }

  /**
   * Records an answer and updates the competition's bonus.
   *
   * @param idPartida the competition identifier
   * @param idUser the user's identifier
   * @param posicao the one-based question position
   * @param idJogo the game identifier
   * @param valor the submitted answer
   * @return the updated competition
   * @throws Exception if the competition or question position is invalid
   */
  @Transactional(rollbackFor = Exception.class)
  public Partida savePartida(int idPartida, Integer idUser, int posicao, int idJogo, double valor)
      throws Exception {

    Partida p = partidaRepo.findByIdAndUsuarioId(idPartida, idUser);

    if (p == null) {
      throw new Exception("partida não encontrada ");
    }

    if (posicao < 1 || posicao > p.getJogoList().size()) {
      throw new Exception("posição de questão inválida");
    }

    Jogo j = p.getJogoList().get(posicao - 1);
    j.setResposta(valor);

    if (j.isCorrect()) {
      p.addBonus(j.getBonus());
    } else {
      p.removeBonus(j.getBonus() / 2);
    }

    jogoRepo.save(j);
    partidaRepo.save(p);

    return p;
  }

  /**
   * Completes a competition and records its elapsed time.
   *
   * @param idPartida the competition identifier
   * @param idUser the user's identifier
   * @param inicio the competition start time
   * @return the completed competition
   * @throws Exception if the competition or start time is invalid
   */
  @Transactional(rollbackFor = Exception.class)
  public Partida finalizaPartida(int idPartida, Integer idUser, LocalDateTime inicio)
      throws Exception {

    Partida p = partidaRepo.findByIdAndUsuarioId(idPartida, idUser);

    if (p == null) {
      throw new Exception("partida não encontrada ");
    }

    if (inicio == null) {
      throw new Exception("horário de início inválido");
    }

    long segundos = inicio.until(LocalDateTime.now(), ChronoUnit.SECONDS);
    p.setTempo(Math.max(0, segundos));

    if (p.getAcertos() == p.getJogoList().size()) {
      p.setBonificacao(p.getBonificacao() * 2);
    }

    partidaRepo.save(p);

    return p;
  }

  /**
   * Retrieves a competition owned by the specified user.
   *
   * @param idPartida the competition identifier
   * @param idUser the user's identifier
   * @return the matching competition with its games initialized
   * @throws Exception if no matching competition exists
   */
  @Transactional(rollbackFor = Exception.class)
  public Partida getPartida(int idPartida, Integer idUser) throws Exception {
    Partida p = partidaRepo.findByIdAndUsuarioId(idPartida, idUser);

    if (p == null) {
      throw new Exception("partida não encontrada ");
    }
    Hibernate.initialize(p.getJogoList());
    return p;
  }

  public List<RankingDto> getRanking() {

    return partidaRepo.getRanking();
  }
}
