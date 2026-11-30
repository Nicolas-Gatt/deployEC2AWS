package br.edu.calc.plus.domain;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.validation.constraints.NotNull;

/** Represents one arithmetic question and its submitted answer. */
@Entity
@NamedQueries({
  @NamedQuery(name = "Jogo.findAll", query = "SELECT j FROM Jogo j"),
  @NamedQuery(name = "Jogo.findByIdjogo", query = "SELECT j FROM Jogo j WHERE j.idjogo = :idjogo"),
  @NamedQuery(name = "Jogo.findByValor1", query = "SELECT j FROM Jogo j WHERE j.valor1 = :valor1"),
  @NamedQuery(name = "Jogo.findByValor2", query = "SELECT j FROM Jogo j WHERE j.valor2 = :valor2"),
  @NamedQuery(
      name = "Jogo.findByOperador",
      query = "SELECT j FROM Jogo j WHERE j.operador = :operador"),
  @NamedQuery(
      name = "Jogo.findByResultado",
      query = "SELECT j FROM Jogo j WHERE j.resultado = :resultado"),
  @NamedQuery(
      name = "Jogo.findByResposta",
      query = "SELECT j FROM Jogo j WHERE j.resposta = :resposta")
})
public class Jogo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Basic(optional = false)
  @Column(nullable = false)
  private Integer idjogo;

  @Basic(optional = false)
  @NotNull
  @Column(nullable = false)
  private double valor1;

  @Basic(optional = false)
  @NotNull
  @Column(nullable = false)
  private double valor2;

  @Basic(optional = false)
  @NotNull
  @Enumerated(EnumType.STRING)
  private Operator operador;

  @Basic(optional = false)
  @NotNull
  @Column(nullable = false)
  private double resultado;

  @Basic(optional = false)
  @NotNull
  @Column(nullable = false)
  private double resposta;

  @Basic(optional = false)
  @NotNull
  @Column(nullable = false)
  private double bonus;

  @JoinColumn(name = "partida", referencedColumnName = "id", nullable = false)
  @ManyToOne(optional = false)
  private Partida partida;

  public Jogo() {}

  public Jogo(Integer idjogo) {
    this.idjogo = idjogo;
  }

  /**
   * Creates a game with its operands, operation, expected result, answer, and bonus.
   *
   * @param idjogo the game identifier
   * @param valor1 the first operand
   * @param valor2 the second operand
   * @param operador the arithmetic operation
   * @param resultado the expected result
   * @param resposta the submitted answer
   * @param bonus the score bonus
   */
  public Jogo(
      Integer idjogo,
      double valor1,
      double valor2,
      Operator operador,
      double resultado,
      double resposta,
      double bonus) {
    this.idjogo = idjogo;
    this.valor1 = valor1;
    this.valor2 = valor2;
    this.operador = operador;
    this.resultado = resultado;
    this.resposta = resposta;
    this.bonus = bonus;
  }

  public Integer getIdjogo() {
    return idjogo;
  }

  public void setIdjogo(Integer idjogo) {
    this.idjogo = idjogo;
  }

  public double getValor1() {
    return valor1;
  }

  public void setValor1(double valor1) {
    this.valor1 = valor1;
  }

  public double getValor2() {
    return valor2;
  }

  public void setValor2(double valor2) {
    this.valor2 = valor2;
  }

  public Operator getOperador() {
    return operador;
  }

  public void setOperador(Operator operador) {
    this.operador = operador;
  }

  public double getResultado() {
    return resultado;
  }

  public void setResultado(double resultado) {
    this.resultado = resultado;
  }

  public double getResposta() {
    return resposta;
  }

  public void setResposta(double resposta) {
    this.resposta = resposta;
  }

  public Partida getPartida() {
    return partida;
  }

  public void setPartida(Partida partida) {
    this.partida = partida;
  }

  public double getBonus() {
    return bonus;
  }

  public void setBonus(double bonus) {
    this.bonus = bonus;
  }

  @Override
  public int hashCode() {
    int hash = 7;
    hash = 61 * hash + Objects.hashCode(this.idjogo);
    hash =
        61 * hash
            + (int)
                (Double.doubleToLongBits(this.valor1)
                    ^ (Double.doubleToLongBits(this.valor1) >>> 32));
    hash =
        61 * hash
            + (int)
                (Double.doubleToLongBits(this.valor2)
                    ^ (Double.doubleToLongBits(this.valor2) >>> 32));
    hash = 61 * hash + Objects.hashCode(this.operador);
    hash =
        61 * hash
            + (int)
                (Double.doubleToLongBits(this.resultado)
                    ^ (Double.doubleToLongBits(this.resultado) >>> 32));
    return hash;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null || getClass() != object.getClass()) {
      return false;
    }
    Jogo other = (Jogo) object;
    return Objects.equals(idjogo, other.idjogo);
  }

  public boolean estaCerto() {
    return resposta == resultado;
  }

  public boolean isCorrect() {
    return resultado == resposta;
  }
}
