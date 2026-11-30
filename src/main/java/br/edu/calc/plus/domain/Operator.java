package br.edu.calc.plus.domain;

/** Defines supported arithmetic operations and calculates their results. */
public enum Operator {
  soma("+"),
  subtracao("-"),
  multiplicacao("*"),
  divisao("/");

  public String getOperador() {
    return operator;
  }

  public final String operator;

  private Operator(String operator) {
    this.operator = operator;
  }

  /**
   * Calculates this operation using the supplied operands.
   *
   * @param v1 the first operand
   * @param v2 the second operand
   * @return the calculated result
   * @throws ArithmeticException if division is requested with a zero divisor
   */
  public int calcular(int v1, int v2) {
    if ("+".equals(operator)) {
      return v1 + v2;
    } else if ("/".equals(operator)) {
      return v1 / v2;
    }
    if ("*".equals(operator)) {
      return v1 * v2;
    }
    if ("-".equals(operator)) {
      return v1 - v2;
    }
    return 0;
  }
}
