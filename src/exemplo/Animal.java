package exemplo;

// Classe ABSTRATA: não pode ser instanciada diretamente (new Animal() dá erro).
// Serve como "molde" para as classes filhas.
public abstract class Animal {

    // ENCAPSULAMENTO: atributos privados, acessados só por getters/métodos.
    private String nome;
    private int idade;

    // Construtor: chamado quando fazemos "new ContaCorrente(...)"
    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Getters (sem setters porque não queremos deixar mudar de fora)
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    // Método ABSTRATO: não tem corpo. Cada filha é OBRIGADA a implementar.
    public abstract String emitirSom();

    // Método concreto (normal) — todas as filhas herdam pronto.
    public void apresentar() {
        System.out.println("Sou o " + nome + ", tenho " + idade + " anos e faço: " + emitirSom());
    }
}
