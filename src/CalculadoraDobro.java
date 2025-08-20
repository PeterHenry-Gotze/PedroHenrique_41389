/* Materia: Engenharia de Software
Aluno: Pedro Henrique
RA: 41389
Atividade: Calculadora do Dobro
 */

import java.util.Scanner;
import static java.lang.System.*;
import java.util.Random;

public class CalculadoraDobro {
    public static void main(String[] args) {

        out.println(" _____   ______   _____   _____ ");
        out.println("|  ___| |  ____| |  ___| |  ___|");
        out.println("| |___  | |____  | |___  | |    ");
        out.println("|  ___| |_____ | |  ___| | | __ ");
        out.println("| |___   ____| | | |___  | |_| | ");
        out.println("|_____| |______| |_____| |_____|");

        Scanner teclado = new Scanner(in);
        out.print("\nCalculadora dos 40 anos, digite 1 e insira o tamanho do seu dedo e seja" +
                " qual o tamanho do dedo do doutor " +
                "\nOu digite 2 e deixei o sistema escolher: ");
        int opção = teclado.nextInt();

        if (opção == 1){
            out.println("Insira o tamanho do seu dedo em cm: ");
            int dedo = teclado.nextInt();
            dedo = dedo * 2;
            out.println("Tamanho do dedo do médido: \nDr. Kid Bengala, \ntamanho: "+ dedo +" cm");

        } else if (opção == 2) {
            float DedoRamdo = new Random().nextFloat(15)+1;
            DedoRamdo = DedoRamdo * 2;
            out.println("Tamanho do dedo do médido: \nDr. Kid Bengala, \ntamanho: "+ DedoRamdo +" cm");

        }
        else{
            out.println("Opção inválida.");
        }
        out.println("Possilmente doa o exame \nBoa consulta!");




    }
}