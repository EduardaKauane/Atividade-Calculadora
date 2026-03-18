import java.util.Scanner;

public class CalculadoraProg {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        System.out.printf("Calculadora...\n");
        boolean condition = true;
        int num1, num2;
        double resultado = 0.0;
        boolean gravado = false;

        while(condition) {
            System.out.print("Digite um valor para calcular ou 'sair' para encerrar\n");
            if (scan.hasNextInt()) {
                num1 = scan.nextInt();
                System.out.print("Digite outro valor:\n");
                if (scan.hasNextInt()) {
                    num2 = scan.nextInt();
                    resultado = calc.soma(num1, num2);
                    gravado = calc.gravarHistorico(num1 + "+" + num2, resultado);
                    if (!gravado) {
                        System.out.println("Dados não foram salvos, verifique!");
                    }
                    System.out.printf("Resultado: %.0f%n", resultado);
                } else {
                    System.out.println("Segundo valor inválido. Tente novamente");
                    scan.next();
                }
            } else {
                String input = scan.next();
                if (input.equalsIgnoreCase("sair")) {
                    System.out.println("Encerrando a calculadora.");
                    condition = false;
                } else {
                    System.out.println("Valor inválido. Tente novamente");
                }
            }
        }
        scan.close();
    }
}
