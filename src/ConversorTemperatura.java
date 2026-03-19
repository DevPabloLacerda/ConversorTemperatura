import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);
        int celcius = 0;

        System.out.println("Conversor X Temp");
        System.out.println("Digite a o número da temperatura em °C para ser convertida");
        celcius = c.nextInt();

        double temperature = (celcius *1.8) + 32;

        System.out.println(String.format("A temperatura convertira é de %.1f °F.", temperature));
    }

}