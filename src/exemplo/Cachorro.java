package exemplo;

// HERANÇA: Cachorro "é um" Animal. Herda nome, idade, apresentar()...
public class Cachorro extends Animal {

    private String raca; // atributo extra, só do Cachorro

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade); // chama o construtor do Animal (pai)
        this.raca = raca;
    }

    // POLIMORFISMO: obrigatoriamente implementamos o método abstrato.
    // @Override é uma boa prática — o compilador avisa se você errar o nome.
    @Override
    public String emitirSom() {
        return "Au au!";
    }

    public String getRaca() {
        return raca;
    }
}
