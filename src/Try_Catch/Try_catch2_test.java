package Try_Catch;

import java.util.Scanner;

public class Try_catch2_test {
    static void main() {
        Scanner sc= new Scanner (System.in);
        int idade = 0 ;


        try {
            System.out.println("Qual sua idade ");
            idade= sc.nextInt();
            System.out.println("Sua idade é "+idade);

        }catch (Exception erro){
            System.out.println("Idade é invalida!");

        }finally {
            System.out.println("O processo foi finalizado ");
        }




    }
}
