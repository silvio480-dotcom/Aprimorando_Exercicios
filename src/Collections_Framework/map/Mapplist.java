package Collections_Framework.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mapplist {
    static void main() {

        Map<String, List<String>> ClientesPorCidade = new HashMap<>();

        ClientesPorCidade.computeIfAbsent("BalnearioCamburiu", N -> new ArrayList<>()).add("Julia");
        ClientesPorCidade.computeIfAbsent("BalnearioCamburiu", N -> new ArrayList<>()).add("Fernanda");
        ClientesPorCidade.computeIfAbsent("BalnearioGaivota", N -> new ArrayList<>()).add("Pedro");
        ClientesPorCidade.computeIfAbsent("BalnearioBarrasul", N -> new ArrayList<>()).add("Joanna");

        System.out.println("Mapa Bruto: " + ClientesPorCidade);

        for (Map.Entry<String, List<String>> entry : ClientesPorCidade.entrySet()) {
            System.out.println("Cidade: " + entry.getKey() + " Nome: " + entry.getValue());
        }
        System.out.println("\n");


        //Com forEach() + Lambda (Mais curto e limpo):
        ClientesPorCidade.forEach((Cidade ,Cliente  )-> {
                    System.out.println("Cidade:"+Cidade+" Cliente:"+Cliente);

                });
        System.out.println("\n");

        //Percorrendo até os clientes de dentro da lista

        ClientesPorCidade.forEach((Cidade,Cliente)->{
            System.out.println("Cidade: "+Cidade);
            Cliente.forEach(nome -> System.out.println(" -"+nome));
                });

        /*
          A nalogia rápida

         • Map: É uma agenda telefônica inteira.
         • Map.Entry: É uma única linha da agenda (contendo Nome + Telefone).
         • entrySet(): É o conjunto de todas as linhas da agenda para você ler uma por uma. */


    }
}
