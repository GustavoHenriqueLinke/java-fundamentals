public class Main {
    public static void main(String[] args) {
        System.out.println("=== Java Fundamentals ===");

        // Variáveis
        int idade = 20;
        String nome = "Gustavo";
        System.out.println("Nome: " + nome + " | Idade: " + idade);

        // Laço
        System.out.println("Contando até 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // Orientação a Objetos
        Pessoa pessoa = new Pessoa("Gustavo", 20);
        pessoa.apresentar();
    }
}

class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome + " e tenho " + idade + " anos.");
    }
}

