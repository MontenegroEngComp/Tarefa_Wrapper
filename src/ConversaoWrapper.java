import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConversaoWrapper {

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int numeroPrimitivo = lerInteiro(entrada);
            System.out.println("Tipo primitivo (int): " + numeroPrimitivo);

            // Boxing: o valor do int passa a ser guardado em um objeto Integer.
            Integer numeroWrapper = Integer.valueOf(numeroPrimitivo);
            System.out.println("Tipo wrapper (" + numeroWrapper.getClass().getSimpleName() + "): " + numeroWrapper);

            // Unboxing: o objeto Integer devolve o valor primitivo que guarda.
            int numeroDeVolta = numeroWrapper.intValue();
            System.out.println("De volta ao primitivo (int): " + numeroDeVolta);
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("A entrada foi encerrada antes de um número ser informado. Nenhuma conversão foi feita.");
        }
    }

    // Repete a pergunta até receber um número inteiro que caiba em um int.
    // Remove o BOM que o PowerShell acrescenta ao início da entrada redirecionada.
    static int lerInteiro(Scanner entrada) {
        while (true) {
            System.out.print("Digite um número inteiro: ");
            String texto = entrada.nextLine().replace("\uFEFF", "").trim();

            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                if (texto.matches("[+-]?\\d+")) {
                    System.out.println("O número deve estar entre " + Integer.MIN_VALUE + " e " + Integer.MAX_VALUE + ", o limite do int.");
                } else {
                    System.out.println("Valor inválido. Digite um número inteiro, como 42 ou -7.");
                }
            }
        }
    }
}
