package Try_Catch;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Random;
import java.util.Scanner;

public class try_catch2_while {
    static void main() {
        Scanner sc = new Scanner(System.in);
        boolean percorre = false;
        Random aleatorio = new Random();

        while (percorre == false) {
            try {
                System.out.print("Digite sua idade :");
                int idade = Integer.parseInt(sc.nextLine());
                idade /= aleatorio.nextInt(10);
                System.out.println("Sua idade é : " + idade);
                percorre=true;

            } catch (NumberFormatException n) {
                System.out.println("Formatação do numero:" + n.getMessage());
                System.out.println(n.getClass());
                System.out.println("Erro formatação do numero");
            } catch (ArithmeticException A) {
                System.out.println("Erro Aritimético:" + A.getMessage());
                System.out.println(A.getClass());
                System.out.println("Erro Aritimético");

            } catch (Exception erro) {
                System.out.println(erro.getMessage());
                System.out.println(erro.getClass());
                erro.printStackTrace();

            }

        }
    }
}
