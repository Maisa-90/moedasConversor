import java.util.Scanner;

public class Main {

    private static final String[] MOEDAS = {"ARS", "BOB", "BRL", "CLP", "COP", "USD"};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Conversor de Moedas ===");
            System.out.println("Escolhe a moeda base:");
            for (int i = 0; i < MOEDAS.length; i++) {
                System.out.printf("%d - %s%n", i+1, MOEDAS[i]);
            }
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            int op = sc.nextInt();
            if (op == 0) {
                System.out.println("Tchau!");
                break;
            }
            if (op < 1 || op > MOEDAS.length) {
                System.out.println("Opção inválida!");
                continue;
            }
            String base = MOEDAS[op-1];

            System.out.println("Escolhe a moeda para converter (target):");
            for (int i = 0; i < MOEDAS.length; i++) {
                System.out.printf("%d - %s%n", i+1, MOEDAS[i]);
            }
            System.out.print("Opção: ");
            int op2 = sc.nextInt();
            if (op2 < 1 || op2 > MOEDAS.length) {
                System.out.println("Opção inválida!");
                continue;
            }
            String target = MOEDAS[op2-1];

            System.out.print("Valor a converter (" + base + "): ");
            double amount = sc.nextDouble();

            try {
                String json = ApiService.getRatesJson(base);
                double rate = CurrencyConverter.getRateFromJson(json, target);
                double result = CurrencyConverter.convert(amount, rate);
                System.out.printf("Resultado: %.2f %s (1 %s = %.6f %s)%n",
                        result, target, base, rate, target);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}

