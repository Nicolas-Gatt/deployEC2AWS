




package br.edu.calc.plus.domain;





public enum EOperator {

    soma("+"),
    subtracao("-"),
    multiplicacao("*"),
    divisao("/");
















    public String getOperador() {
        return operator;
    }
    public final String operator;

    private EOperator(String operator) {
        this.operator = operator;
    }

    public double calcular(int v1, int v2) {
        if ("+".equals(operator)) {
            return v1 + v2;
        } else if ("/".equals(operator)) {
            return v2 == 0 ? 0 : (double) (v1 / v2);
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
