import java.util.Scanner;
public class avaliacao2erick {
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);

       //entrada de temperatura em celsius
        System.out.print("digite a temperatura em celsius (°C):");
        double celsius = entrada.nextDouble();

        //conversões
        double fahrenheit = (celsius *9/5) + 32;
        double kelvin = celsius  + 273.15;

        //saida formatada
        System.out.println("\nTemperatura em celsius:" + celsius + " °C");

        System.out.println("Temperatura em fahrenheit:" + fahrenheit + "°F");
        System.out.println("Temperatura em kelvin:" + kelvin  + "k");

        entrada.close();

       }
    }

































































































