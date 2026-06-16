import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Carro meuCarro = new Carro();
        int opcao = 0;

        System.out.println("=========================================");
        System.out.println("    SIMULADOR DE CONDUÇÃO VEHICLE-ONE    ");
        System.out.println("=========================================");

        // Exibe o painel estático inicial do carro desligado
        meuCarro.verificarPainel();

        while (opcao != 8) {
            System.out.println("--- COMANDOS DE DIREÇÃO ---");
            System.out.println("1 [ Key ] -> Ligar o Carro");
            System.out.println("2 [ Shift] -> Mudar de Marcha (0 a 6)");
            System.out.println("3 [  ▲  ] -> Acelerar (+1 km/h)");
            System.out.println("4 [  ▼  ] -> Frear / Reduzir (-1 km/h)");
            System.out.println("5 [  ◀  ] -> Virar para a Esquerda");
            System.out.println("6 [ Info] -> Olhar para o Painel");
            System.out.println("7 [ Stop] -> Desligar o Carro");
            System.out.println("8 [ Exit] -> Sair do Simulador");
            System.out.print("Pressione um comando: ");

            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    meuCarro.ligar();
                    break;
                case 2:
                    System.out.print("Selecione a marcha (0 para Ponto Morto): ");
                    int novaMarcha = teclado.nextInt();
                    meuCarro.trocarMarcha(novaMarcha);
                    break;
                case 3:
                    meuCarro.acelerar();
                    break;
                case 4:
                    meuCarro.diminuirVelocidade();
                    break;
                case 5:
                    meuCarro.virarEsquerda();
                    break;
                case 6:
                    meuCarro.verificarPainel();
                    break;
                case 7:
                    meuCarro.desligar();
                    break;
                case 8:
                    System.out.println("\nDesligando computadores de bordo. Simulador encerrado.");
                    break;
                default:
                    System.out.println("Comando inválido no painel! Escolha de 1 a 8.");
                    break;
            }

            // Exibe o painel automaticamente após o comando, facilitando a visualização
            if (opcao != 8 && opcao != 6) {
                meuCarro.verificarPainel();
            }
        }

        teclado.close();
    }
}
