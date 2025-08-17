import java.util.Scanner;
import java.util.Locale;

public class Imc {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in).useLocale(Locale.forLanguageTag("pt-BR"));
        System.out.println("Digite seu peso: ");
        var peso = scanner.nextDouble();
        System.out.println("Digite sua altura: ");
        var altura = scanner.nextDouble();
        // Se a altura for informada em centímetros (ex.: 175), converte para metros
        if (altura > 3) {
            altura = altura / 100.0;
        }
        var imc = peso / (altura * altura);

        System.out.println(imc);

        System.out.printf("Seu IMC é: %.2f%n", imc);
    }
}
