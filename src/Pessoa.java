public class Pessoa {
    String nome;
    String cidade;
    int idade;

    public Pessoa(String nome, String cidade, int idade) {
        this.nome = nome;
        this.cidade = cidade;
        this.idade = idade;
    }

    public void exibirNome(){
        System.out.println(nome);
    }

    @Override
    public String toString() {
        return nome + " - " + cidade + " - " + idade;
    }
}