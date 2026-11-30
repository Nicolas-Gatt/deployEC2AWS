package br.edu.calc.plus.domain.dto;

/** Transfers a user's competition totals for ranking displays. */
public class RankingDto {

  private Integer idUser;

  private String nome;

  private double bonusTotal;

  private long competicoes;

  private long tempoTotal;

  public RankingDto() {}

  /**
   * Creates a ranking entry with the user's aggregate competition statistics.
   *
   * @param idUser the user identifier
   * @param nome the user's display name
   * @param bonusTotal the user's total bonus
   * @param competicoes the number of competitions
   * @param tempoTotal the user's total competition time
   */
  public RankingDto(
      Integer idUser, String nome, double bonusTotal, long competicoes, long tempoTotal) {
    this.idUser = idUser;
    this.nome = nome;
    this.bonusTotal = bonusTotal;
    this.competicoes = competicoes;
    this.tempoTotal = tempoTotal;
  }

  public Integer getIdUser() {
    return idUser;
  }

  public void setIdUser(Integer idUser) {
    this.idUser = idUser;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public double getBonusTotal() {
    return bonusTotal;
  }

  public void setBonusTotal(double bonusTotal) {
    this.bonusTotal = bonusTotal;
  }

  public long getCompeticoes() {
    return competicoes;
  }

  public void setCompeticoes(long competicoes) {
    this.competicoes = competicoes;
  }

  public long getTempoTotal() {
    return tempoTotal;
  }

  public void setTempoTotal(long tempoTotal) {
    this.tempoTotal = tempoTotal;
  }
}
