package br.edu.calc.plus.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/** Provides shared date, number, and duration formatting helpers. */
public class Util {

  public static Date localDateTimeToDate(LocalDateTime dateToConvert) {
    return java.sql.Timestamp.valueOf(dateToConvert);
  }

  public static String formatarMoeda(double valor) {
    return new DecimalFormat("Cr$ #,##0.00").format(valor);
  }

  /**
   * Formats counts of one thousand or more using a {@code k} suffix.
   *
   * @param numero the count to format
   * @return the compact count string
   */
  public static String formatEmK(long numero) {
    if (numero >= 1000) {
      int valor = (int) (numero / 1000);
      return "+" + valor + "k";
    } else {
      return numero + "";
    }
  }

  /**
   * Parses a date formatted as {@code yyyy-MM-dd}.
   *
   * @param parameter the date string
   * @return the parsed date
   * @throws ParseException if the string cannot be parsed
   */
  public static Date toDate(String parameter) throws ParseException {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    return sdf.parse(parameter);
  }

  /**
   * Formats a date using the {@code dd/MM/yyyy} pattern.
   *
   * @param data the date to format
   * @return the formatted date
   */
  public static String formatarData(Date data) {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    return sdf.format(data);
  }

  public static String formatarData(LocalDateTime data) {
    return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss"));
  }

  /**
   * Truncates a decimal value to the requested scale without rounding away from zero.
   *
   * @param x the value to truncate
   * @param numberofDecimals the number of fractional digits to retain
   * @return the truncated decimal value
   */
  public static BigDecimal truncateDecimal(double x, int numberofDecimals) {
    if (x > 0) {
      return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
    } else {
      return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
    }
  }

  public static long tempoEmMinutos(LocalTime entrada, LocalTime saida) {
    Duration duracao = Duration.between(entrada, saida);
    return duracao.toMinutes();
  }

}
