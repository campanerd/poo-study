package sistemaBancario;

// Classe ABSTRATA: não pode ser instanciada diretamente (new Animal() dá erro).
// Serve como "molde" para as classes filhas.
public abstract class Conta {

    // ENCAPSULAMENTO: atributos privados, acessados só por getters/métodos.
    private String titular;
    private int numero;
    private double saldo;

    // Construtor: chamado quando fazemos "new ContaCorrente(...)"
    public Conta(String titular, int numero) {
        this.titular = titular;
        this.numero = numero;
    }

    // Getters (sem setters porque não queremos deixar mudar de fora)
    public String getTitular() {
        return titular;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println("Seu saldo atual é de " + this.saldo);
    }

    public boolean sacar(double valor) {
        if (this.saldo < valor) {
            System.out.print("Saldo insuficiente");
            return false;
        }

        else {
            this.saldo -= valor;
            System.out.println("Seu saldo atual é de " + this.saldo);
            return true;
        }
    }

    public abstract String render();
}
