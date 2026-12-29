package Collections_Framework.Queue;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
record Cliente (String nome , int idade ){}
public class Filadeatendimento {
    static void main() {
        //Define a regra: compara pela idade e inverte (.reversed()) para o MAIOR sair primeiro
        Queue<Cliente> filadeatendimento = new PriorityQueue<>(Comparator.comparing(Cliente::idade).reversed());

        // Adicionando clientes fora de ordem
        filadeatendimento.offer(new Cliente("Pedro",25));
        filadeatendimento.offer(new Cliente("Dona Maria",78));
        filadeatendimento.offer(new Cliente("Aline",34));
        filadeatendimento.offer(new Cliente("Seu Jose",65));


        // Atendendo por ordem de prioridade (idade)
        while (!filadeatendimento.isEmpty()){
            Cliente proximo = filadeatendimento.poll();
            System.out.println("Atendendo: "+proximo.nome()+" ("+ proximo.idade()+" anos)");
        }





    }
}
