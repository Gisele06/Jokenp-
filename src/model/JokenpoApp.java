package model;

import java.util.Scanner;
public class JokenpoApp {
    public static void main(String[] args) {
        System.out.println("Iniciando o programa! ◝(ᵔᗜᵔ)◜");

        Scanner scanner = new Scanner(System.in);
        Jogador jogador = new Jogador();

        String jogarNovamente;

        do {
            jogador.jogarPartida(scanner);

            System.out.println("------------------------");
            System.out.println("Deseja jogar novamente? (S/N)");

            jogarNovamente = scanner.nextLine().trim().toLowerCase();
        } while (jogarNovamente.equals("s"));

        System.out.println("Obrigado por jogar! Programa encerrado. (˵ •̀ ᴗ - ˵ ) ✧");
        scanner.close();


    }

}





