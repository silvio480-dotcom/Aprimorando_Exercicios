package Try_Catch;

public class Finally {
    static void main() {

         try {
             System.out.println("Menssagem antes da exceção ");
             //int resultato = 10 /0;
             System.out.println("Messagem após a exceção ");
         } catch (Exception erro ){
             System.out.println("Erro:"+ erro.getMessage());
         } finally {
             // sempre vai ser executado
             System.out.println("Vou ser executado independente se deu erro ou não ");
             // file.close
         }
        System.out.println("Menssagem final ");
    }
}
