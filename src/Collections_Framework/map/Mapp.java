package Collections_Framework.map;

import java.util.HashMap;
import java.util.Map;

public class Mapp {
    static void main() {


        Map<Integer,String> Clientes = new HashMap<>();

        Clientes.put(1,null);
        Clientes.put(2,"Jose");
        Clientes.put(null,null);
        Clientes.put(1,"Maria"); // Substitui "Ana", não garante a ordem
        Clientes.putIfAbsent(4,"Renata");
        Clientes.replace(1,"Nathalia");
        Clientes.computeIfAbsent(3,nome ->"Mariana");

        System.out.println(Clientes);

        for (Map.Entry<Integer, String> entry: Clientes.entrySet()) {
            System.out.println("Indice:"+entry.getKey()+" Nome:"+entry.getValue());
        }




        // Cliente.get inserindo a chave ele busca o valor  chave :  2  valor: "José"
        //clientes.isEmpty() -> Valor logico verdadeiro ou falso , Testa se esta vazio , se estiver vazio verdadeiro , se não falso .
        //Cliente.clear() -> Limpa toda a lista .
        //Cliente.size()  -> Mostra a quantidade de itens ou valor que tem na lista .
        //Cliente.getkey() -> Mostra a chave (Chave , valor )
        //Cliente.getValue() -> Mostra o valor (Chave ,Valor)
        //Cliente.entreyset() -> Mostra Chave e valor (Chave , Valor)
        //Cliente.Ifabsent() ->Só insere o valor se a chave ainda não existir (ou estiver associada a null).
        //Cliente.ContainsKey(Object key) Mostra se chave existe no mapa
        //Clinte.ContainsValue -> Mostra se valor existe no mapa
        //Clintesres.replace(K key, V value): Atualiza o valor apenas se a chave já existir no mapa.
        // Clientes.computeIfAbsent(chave , função ) Se a chave não existir, executa uma função para calcular/criar o valor e já insere no mapa.



    }


}
