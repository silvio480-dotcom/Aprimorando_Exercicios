package Collections_Framework.Queue;

<<<<<<< HEAD
import java.util.LinkedList;
import java.util.Queue;

public class Queue_exercicios {
    static void main() {

        Queue<String> queue = new LinkedList<>();

        // Adicionando pessoas no final da fila
        queue.add("Aline");
        queue.add("Francine");
        queue.add("Francine");

         /*// Vendo a lista completa
        System.out.println("Quem esta na lista "+queue);

        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue); */

        // Escpiando quem é o próximo da sem tirar da fila
        System.out.println(queue.peek());

        //Atendendo (removendo) um por um na ordem de chegada
        while (!queue.isEmpty()) {
            String atendido = queue.poll();
            System.out.println("Atendimento agora:"+atendido);
        }

        System.out.println("Fila vazia:"+queue.poll());







    }
=======
public class Queue_exercicios {
>>>>>>> fbad9960c44647e5664756124d9d961dae87d437
}
