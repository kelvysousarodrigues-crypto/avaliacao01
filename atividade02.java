import java.util.Scanner;
import java.util.Locale;

public class ConversorTemperatura {

    public static void main(String[] args) {
        // Define o local como US para aceitar ponto decimal em vez de vírgula
        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = input.nextDouble();

        // Realizando os cálculos baseados nas fórmulas
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        // Exibindo os resultados
        System.out.println("\n--- Resultados da Conversão ---");
        System.out.printf("Temperatura em Celsius: %.2f °C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);

        input.close();
    }
}
