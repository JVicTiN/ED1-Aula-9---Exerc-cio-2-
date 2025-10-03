import java.util.*;

public class calcu {

    // Avalia expressão pós-fixa
    public static double avaliarPosfixa(String expr) {
        Stack<Double> pilha = new Stack<>();
        for (String token : expr.split(" ")) {
            if (isNumero(token)) {
                pilha.push(Double.parseDouble(token));
            } else {
                double b = pilha.pop();
                double a = pilha.pop();
                pilha.push(operar(a, b, token.charAt(0)));
            }
        }
        return pilha.pop();
    }

    // Avalia expressão prefixa
    public static double avaliarPrefixa(String expr) {
        Stack<Double> pilha = new Stack<>();
        String[] tokens = expr.split(" ");
        for (int i = tokens.length - 1; i >= 0; i--) {
            if (isNumero(tokens[i])) {
                pilha.push(Double.parseDouble(tokens[i]));
            } else {
                double a = pilha.pop();
                double b = pilha.pop();
                pilha.push(operar(a, b, tokens[i].charAt(0)));
            }
        }
        return pilha.pop();
    }

    // Avalia expressão infixa usando pós-fixa
    public static double avaliarInfixa(String expr) {
        return avaliarPosfixa(infixaParaPosfixa(expr));
    }

    // Converte infixa -> pós-fixa (Shunting Yard)
    public static String infixaParaPosfixa(String expr) {
        StringBuilder saida = new StringBuilder();
        Stack<Character> pilha = new Stack<>();
        for (char c : expr.replace(" ", "").toCharArray()) {
            if (Character.isDigit(c)) {
                saida.append(c).append(" ");
            } else if (c == '(') {
                pilha.push(c);
            } else if (c == ')') {
                while (!pilha.isEmpty() && pilha.peek() != '(') {
                    saida.append(pilha.pop()).append(" ");
                }
                pilha.pop();
            } else { // operador
                while (!pilha.isEmpty() && precedencia(pilha.peek()) >= precedencia(c)) {
                    saida.append(pilha.pop()).append(" ");
                }
                pilha.push(c);
            }
        }
        while (!pilha.isEmpty()) {
            saida.append(pilha.pop()).append(" ");
        }
        return saida.toString().trim();
    }

    // Converte pós-fixa -> prefixa
    public static String posfixaParaPrefixa(String expr) {
        Stack<String> pilha = new Stack<>();
        for (String token : expr.split(" ")) {
            if (isNumero(token)) {
                pilha.push(token);
            } else {
                String b = pilha.pop();
                String a = pilha.pop();
                pilha.push(token + " " + a + " " + b);
            }
        }
        return pilha.pop();
    }

    // Converte prefixa -> pós-fixa
    public static String prefixaParaPosfixa(String expr) {
        Stack<String> pilha = new Stack<>();
        String[] tokens = expr.split(" ");
        for (int i = tokens.length - 1; i >= 0; i--) {
            if (isNumero(tokens[i])) {
                pilha.push(tokens[i]);
            } else {
                String a = pilha.pop();
                String b = pilha.pop();
                pilha.push(a + " " + b + " " + tokens[i]);
            }
        }
        return pilha.pop();
    }

    // Utilitários
    public static boolean isNumero(String s) {
        return s.matches("-?\\d+(\\.\\d+)?");
    }

    public static int precedencia(char op) {
        return (op == '+' || op == '-') ? 1 : 2;
    }

    public static double operar(double a, double b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> throw new IllegalArgumentException("Operador inválido: " + op);
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a expressão:");
        String expr = sc.nextLine();
        System.out.println("Qual é a notação? (infixa, posfixa ou prefixa)");
        String tipo = sc.nextLine().toLowerCase();

        String infixa = "";
        String posfixa = "";
        String prefixa = "";
        double resultado = 0;

        switch (tipo) {
            case "infixa" -> {
                infixa = expr;
                posfixa = infixaParaPosfixa(expr);
                prefixa = posfixaParaPrefixa(posfixa);
                resultado = avaliarInfixa(expr);
            }
            case "posfixa" -> {
                posfixa = expr;
                infixa = "Conversão direta completa é complexa (use parênteses manualmente)";
                prefixa = posfixaParaPrefixa(expr);
                resultado = avaliarPosfixa(expr);
            }
            case "prefixa" -> {
                prefixa = expr;
                posfixa = prefixaParaPosfixa(expr);
                infixa = "Conversão direta completa é complexa (use parênteses manualmente)";
                resultado = avaliarPrefixa(expr);
            }
            default -> System.out.println("Tipo inválido!");
        }

        System.out.println("\n--- Resultado ---");
        System.out.println("Infixa : " + infixa);
        System.out.println("Pós-fixa : " + posfixa);
        System.out.println("Pré-fixa : " + prefixa);
        System.out.println("Resultado: " + resultado);
    }
}
