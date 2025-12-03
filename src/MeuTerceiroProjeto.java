import java.util.Locale;
import java.util.Scanner;

public class MeuTerceiroProjeto {
    public static void main(String[] args) {

        // Calculadora

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite dois numero para poder fazer a operação matemática: ");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();

        System.out.println("Escolha a operação (+, -, *, /): ");
        char operacao = sc.next().charAt(0);

        double resultado;
        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                System.out.println("Resultado = " + resultado);
                break;

            case '-':
                resultado = num1 - num2;
                System.out.println("Resultado = " + resultado);
                break;

            case '*':
                resultado = num1 * num2;
                System.out.println("Resultado = " + resultado);
                break;

            case '/':
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado = " + resultado);
                } else {
                    System.out.println("Erro: divisão por zero!");
                }
                break;

            default:
                System.out.println("Operação invalida!");
                break;
        }
        sc.close();
    }
}
