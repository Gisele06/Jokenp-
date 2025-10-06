package model;

import java.util.Random;
import java.util.Scanner;

public class Jogador {

    //pedra vence tesoura
    //papel vence pedra
    //tesoura vence papel


       public void jogarPartida(Scanner scanner) {
           Random random = new Random();

           System.out.println("----------------------------------");
           System.out.println(" Olá! :) ");
           System.out.println(" **Vamos jogar Jokenpô!** ");
           System.out.println("----------------------------------");

           //Obtendo a escolha do jogador
           System.out.println(" Escolha uma das opções: ");
           System.out.println(" (1) Pedra ");
           System.out.println(" (2) Papel ");
           System.out.println(" (3) Tesoura ");
           System.out.println("-------------------------------------");

           System.out.println("Sua escolha: ");
           int escolhaDoJogador = scanner.nextInt();
           scanner.nextLine();

           if (escolhaDoJogador < 1 || escolhaDoJogador > 3) {
               System.out.println("Inválido. Por favor reinicie o jogo. (ᵕ—ᴗ—)");
           } else {
               int escolhaDoComputador = random.nextInt(3) + 1;

               System.out.print("Você escolheu: ");
               if (escolhaDoJogador == 1) System.out.println("Pedra ");
               else if (escolhaDoJogador == 2) System.out.println("Papel");
               else System.out.println("Tesoura ✂");

               System.out.println("O computador escolheu:");
               if (escolhaDoComputador == 1) System.out.println("Pedra");
               else if (escolhaDoComputador == 2) System.out.println("Papel");
               else System.out.println("Tesoura");


               System.out.println("----------------------------------");


               if (escolhaDoJogador == escolhaDoComputador) {
                   System.out.println("Empate! 🤝");
               } else if (
                       (escolhaDoJogador == 1 && escolhaDoComputador == 3) ||
                               (escolhaDoJogador == 2 && escolhaDoComputador == 1) ||
                               (escolhaDoJogador == 3 && escolhaDoComputador == 2)) {
                   System.out.println(" Você venceu! ദ്ദി(ᵔᗜᵔ) ");
               } else System.out.println(" O computador venceu! ˙◠˙ ");


           }
       }

}






