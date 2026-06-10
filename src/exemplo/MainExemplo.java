package exemplo;

import java.util.ArrayList;
import java.util.List;

public class MainExemplo {
    public static void main(String[] args) {

        // Criando objetos das classes filhas
        Cachorro rex = new Cachorro("Rex", 5, "Labrador");
        Gato felix = new Gato("Felix", 3);

        rex.apresentar();
        felix.apresentar();

        System.out.println("Raça do Rex: " + rex.getRaca());

        System.out.println("\n--- Polimorfismo em ação ---");

        // Lista de Animal pode guardar Cachorro E Gato (ambos SÃO Animal).
        List<Animal> animais = new ArrayList<>();
        animais.add(rex);
        animais.add(felix);
        animais.add(new Cachorro("Toto", 2, "Poodle"));

        // Mesmo método (emitirSom), comportamento diferente para cada tipo.
        for (Animal a : animais) {
            System.out.println(a.getNome() + " diz: " + a.emitirSom());
        }

        // Animal a = new Animal("X", 1); // ERRO: classe abstrata não instancia
    }
}
