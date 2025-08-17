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

        System.out.printf("Seu IMC é: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Peso ideal");
        } else if (imc >= 25 && imc <= 29.9) {
            System.out.println("Levemente acima do peso");
        } else if (imc >= 30 && imc <= 34.9) {
            System.out.println("Obesidade grau I");
        } else if (imc >= 35 && imc <= 39.9) {
            System.out.println("Obesidade grau II (Severa)");
        } else {
            System.out.println("Obesidade grau III (Mórnida)");
        }
    }
}
