import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        int idade = 10;
        String nome = "Mário";
        idade = idade + 2;
        double peso = 72.5;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite sua idade, peso e nome:");
        idade = teclado.nextInt();
        peso = teclado.nextDouble();
        nome = teclado.next();

        System.out.println("Meu nome é: " + nome);
        System.out.println("Minha idade é: " + idade);
        System.out.println("Meu peso é: " + peso + "kg");

        if (idade > 18) {
            System.out.println("Acesso bloqueado");
        } else if (idade < 18) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("");
        }

        // array
        // lista
        // ArrayList
        int megasena[] = { 11, 14, 21, 30, 37, 56 };
        int numeros[] = new int[200];

        numeros[60] = 50;
        megasena[0] = 10;

    }
}
