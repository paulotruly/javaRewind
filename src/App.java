import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // DECLARAÇÃO POR VARIAVÉIS
        int num1;
        int num2;
        
        // COLETANDO DADOS
        System.out.println("Digite o valor do primeiro número: ");
        num1 = scanner.nextInt();
        System.out.println("Digite o valor do segundo número: ");
        num2 = scanner.nextInt();
        
        // PRINTANDO
        String resultado = String.format("A soma de %d + %d é %d", num1, num2, num1 + num2);
        System.out.println(resultado);

        // CONDICIONAIS COM IF E ELSE
        if (num1 > num2) {
            System.out.println("O número 1 é maior que o número 2!");
        } else {
            System.out.println("O número 1 é menor que o número 2");
        }

        // CRIAÇÃO DE ARRAYS FIXOS
        String[] nomes = {"Paulo", "Maria", "José", "Pedro", "Isabela"};

        // PERCORRENDO UMA ARRAY COM UM FOR
        for (int i = 0; i <= nomes.length; i++) {
            System.out.println(nomes[i]);
        }

        int contador = 10;

        // ESTRUTURA DE WHILE
        while (contador > 0) {
            System.out.println("Decrementando a variável 'contador' até chegar a 0!");
            contador--;
        }  

        // ESTRUTURA DE WHILE INFINITO
        int escolha = 0;

        while (true) {
            System.out.println("Digite 1 para exibir uma mensangem");
            System.out.println("Digite 2 para eibir uma mensagem");
            System.out.println("Digite 3 para encerrar o loop infinito");
            System.out.println("Digite 4 para pular a operação");
            
            System.out.println("Digite uma opção: ");
            escolha = scanner.nextInt();
            
            if (escolha == 3) {
                break;
            } else if (escolha == 1) {
                System.out.println("Você escolheu a opção 1!");
            } else if (escolha == 2) {
                System.out.println("Você escolheu a opção 2!");
            } else if (escolha == 4) {
                continue;
            } else {
                System.out.println("Escolha inválida!");
            }
        }

        // CRIANDO ARRAYS DINÂMICAS

        ArrayList<Integer> listaDinamica = new ArrayList<>();
        listaDinamica.add(1);
        listaDinamica.add(2);
        listaDinamica.add(3);

        System.out.println(listaDinamica);

        // CRIANDO DICIONÁRIOS
        // MAPA, COM A CHAVE DO TIPO STRING E OBJETO (VALOR)
        Map<String, Object> dicionario = new HashMap<>();
        dicionario.put("nome", "Ana");
        dicionario.put("idade", 25);
        System.out.println(dicionario.get("nome"));

        scanner.close();
    }
}