import java.util.Scanner;

public class ConversaoWrapper {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numeroPrimitivo = entrada.nextInt();
        System.out.println("Tipo primitivo (int): " + numeroPrimitivo);

        // Boxing: o valor do int passa a ser guardado em um objeto Integer.
        Integer numeroWrapper = Integer.valueOf(numeroPrimitivo);
        System.out.println("Tipo wrapper (" + numeroWrapper.getClass().getSimpleName() + "): " + numeroWrapper);

        // Unboxing: o objeto Integer devolve o valor primitivo que guarda.
        int numeroDeVolta = numeroWrapper.intValue();
        System.out.println("De volta ao primitivo (int): " + numeroDeVolta);

        entrada.close();
    }
}
