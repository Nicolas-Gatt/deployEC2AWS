package br.edu.calc.plus.domain.dto;

import br.edu.calc.plus.util.Util;
import groovy.transform.builder.Builder;
import java.time.LocalDateTime;

/** Transfers a competition's summary data for display in a game list. */
@Builder
public class JogoListDto {

  private int idPartida;

  private LocalDateTime dataJogo;

  private double bonificacao;

  private int acertos;

  private int erros;

  private long tempo;

  public String getDataFormatada() {
    return Util.formatarData(dataJogo);
  }

  public JogoListDto() {}

  /**
   * Creates a game-list entry with the supplied competition summary.
   *
   * @param idPartida the competition identifier
   * @param dataJogo the competition date and time
   * @param bonificacao the accumulated bonus
   * @param acertos the number of correct answers
   * @param erros the number of incorrect answers
   * @param tempo the elapsed time in seconds
   */
  public JogoListDto(
      int idPartida,
      LocalDateTime dataJogo,
      double bonificacao,
      int acertos,
      int erros,
      long tempo) {
    this.idPartida = idPartida;
    this.dataJogo = dataJogo;
    this.bonificacao = bonificacao;
    this.acertos = acertos;
    this.erros = erros;
    this.tempo = tempo;
  }

  public int getIdPartida() {
    return idPartida;
  }

  public void setIdPartida(int idPartida) {
    this.idPartida = idPartida;
  }

  public LocalDateTime getDataJogo() {
    return dataJogo;
  }

  public void setDataJogo(LocalDateTime dataJogo) {
    this.dataJogo = dataJogo;
  }

  public double getBonificacao() {
    return bonificacao;
  }

  public void setBonificacao(double bonificacao) {
    this.bonificacao = bonificacao;
  }

  public int getAcertos() {
    return acertos;
  }

  public void setAcertos(int acertos) {
    this.acertos = acertos;
  }

  public int getErros() {
    return erros;
  }

  public void setErros(int erros) {
    this.erros = erros;
  }

  public long getTempo() {
    return tempo;
  }

  public void setTempo(long tempo) {
    this.tempo = tempo;
  }
}
