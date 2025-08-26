import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Pessoa> pessoas = new ArrayList<>();

        Pessoa m = new Pessoa("Maria", "Recife",  23);
        Pessoa j = new Pessoa("José", "Olinda",  19);
        
        pessoas.add(m);
        pessoas.add(j);

        System.out.println(pessoas);

        // ISSO PELO INCRÍVEL QUE PAREÇA É UMA ESTRUTURA forEach
        // for indice in pessoas: 
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
    }
}
