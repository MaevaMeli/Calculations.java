package calculation;

/**
 * Fahrenheit-werte in Celsius-werte umrechnen .
 */
public class Calculations {

  /**
   * Fahrenheit-werte in Celsius-werte umrechnen .
   *
   * @param args not used
   */
  public static void main(String[] args) {

    System.out.println((5 * (40 - 32)) / 9);
    System.out.println((5 * (41 - 32)) / 9);

    /*
     * Zu einer Anzahl Minuten ,die vollen Studen und verbleibende Minuten angeben.
     * h=vollen Stunde; mm=verbleibende Minuten ;a=Anzahlminuten.
     */
    //System.out.println(h*100+mm);h=a/60 ;mm=a%60,
    System.out.println((5 / 60) * 100 + (5 % 60)); //a=5
    System.out.println((59 / 60) * 100 + (59 % 60)); //a=59
    System.out.println((60 / 60) * 100 + (60 % 60)); //a=60
    System.out.println((61 / 60) * 100 + (61 % 60)); //a=61
    System.out.println((825 / 60) * 100 + (825 % 60)); //a=825

  }
}
















