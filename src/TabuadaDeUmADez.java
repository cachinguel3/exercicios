import java.util.Scanner;

public class TabuadaDeUmADez {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        var numero = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            var n = numero * i;
            System.out.printf("%s * %s = %d\n", numero, i, n);

            //adicionar se deseja continuar
        }
    }
}