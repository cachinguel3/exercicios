import java.util.Scanner;

public class Imc {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite seu peso: ");
        var peso = scanner.nextDouble();
        System.out.println("Digite sua altura: ");
        var altura = scanner.nextDouble();
        var imc = peso / (altura * altura);

        System.out.println(imc);

    }
}
