package Try_Catch;

import javax.swing.*;

public class Fundamentos {
    static void main() {
        Matematica matematica=new Matematica();
        int numeros[] = new int[]{10, 20, 30, 100}; // 0 1 2
        int peso[] = new int[]{2, 0, 4};

        for (int i = 0; i < 4; i++) {
            try { // try -> tentar
                // ele vai tentar executar


                 /*
            10 / 2
            20/ 0
            30/4
            100/ -> exceção
             */
               // int resultado = numeros[i] / peso[i];

                matematica.dividir(numeros[i],peso[i]);
                //System.out.printf(" %d / %d = %d \n", numeros[i], peso[i], resultado);


            /*System.out.println("Numeros:");
            System.out.println(numeros[5]);
            System.out.println("Menssagem após a exceção ");*/
                // se tiver mais codido abaixo e ele encontrar um erro ele vai direto para catch
                //..
            }  catch (ArithmeticException erro ) {
                // trata somente os erros de aritimetica , de calculos matemáticos
               // System.out.println("Erro de cálculo :"+ erro.getMessage());
                JOptionPane.showMessageDialog(null,"Erro de Calculo", erro.getMessage(),JOptionPane.ERROR_MESSAGE);
            } catch (ArrayIndexOutOfBoundsException erro ) {
               // trata os erros relacionado a ultrapassar o tamanho do vetor
                System.out.println("Erro de Vetor: "+erro.getMessage());
                JOptionPane.showMessageDialog(null,"Erro de Vetor",erro.getMessage(),JOptionPane.ERROR_MESSAGE);
            } catch (Exception erro) { // capturar ->
                // tratar os erros Capturados no bloco try
                // imprimir no console o erro que aconteceu
                // Criar  um arquivo  de log
                //Exception Especilistas primeiro e generalistas no final
                //System.out.println("Erro da exceção genérico " + erro.getMessage());
                JOptionPane.showMessageDialog(null,"Erros genericos",erro.getMessage(),JOptionPane.ERROR_MESSAGE);
                erro.printStackTrace(); // print de rastreio de pilhas
                // catch (<ClassDaExeção> <nome>)
            }
        }
        System.out.println("Menssagem final ");

    }
}
