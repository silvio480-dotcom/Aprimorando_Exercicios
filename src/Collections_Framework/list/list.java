package Collections_Framework.list;

import java.util.ArrayList;

public class list {
    static void main() {

        ArrayList<String> clientes = new ArrayList<String>();

        clientes.add("Aline");
        clientes.add("Jose");
        clientes.add("Pedro");


        System.out.println(clientes.indexOf("Jose"));

        // List - permite elementos duplicados e mantém a ordem

        //clientes.toString() -> Mostra tudo que tem dentro da lista .
        //clientes.get(0) -> Mostra o valor que esta no indice 0 "Aline".
        //clientes.isEmpty() -> Valor logico verdadeiro ou falso , Testa se esta vazio , se estiver vazio verdadeiro , se não falso .
        //Cliente.clear() -> Limpa toda a lista .
        //Cliente.remove(0) -> Remove um valor , no exemplo no indice 0 "Aline ".
        //Cliente.contains("Aline") -> Analiza se contém o valor indicado no parametro dentro do Array  , se sim verdadeiro
        //Cliente.size()  -> Mostra a quantidade de itens ou valor que tem na lista .
        //Cliente.indexof("Jose") -> Retorna a posição de algum valor na lista , Ex. "Jose" indice 1 .





    }
}
