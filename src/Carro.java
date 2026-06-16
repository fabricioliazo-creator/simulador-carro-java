public class Carro {
    // Estado inicial do carro
    private boolean ligado = false;
    private int velocidade = 0;
    private int marcha = 0; // Ponto morto

    // Função Ligar o carro
    public void ligar(){
        if (!ligado){
            ligado = true;
            System.out.println("-> Carro Ligado com sucesso!");
        } else {
            System.out.println("-> Erro: O carro já está ligado.");
        }
    }

    // Função desligar o carro
    public void desligar() {
        // Só desliga em ponto morto (0) e velocidade 0
        if (marcha == 0 && velocidade == 0) {
            ligado = false;
            System.out.println("Carro Desligado com sucesso!");
        } else {
            System.out.println("-> Alerta de Segurança: Coloque em Ponto Morto (Marcha 0) e pare o carro para desligar!");
        }
    }
    // Função: Trocar a Marcha
    public void trocarMarcha(int novaMarcha){
        if (!ligado){
            System.out.println("-> Erro: O carro está desligado. Ligue o carro primeiro.");
            return;
        }
        if (novaMarcha < 0 || novaMarcha > 6){
            System.out.println("-> Erro: Marcha invalida! Escolha de 0 (Ponto Morto) a 6.");
            return;
        }
        // Não pode pular Marcha
        int diferenca = Math.abs(novaMarcha - marcha);
        if (diferenca != 1){
            System.out.println("-> Erro: Você não pode pular marchas! Vá de uma em uma (subindo ou reduzindo).");
            return;
        }
        // Se o carro estiver em Ponto Morto (0) e for tentar acelerar sem marcha, a velocidade bloqueia
        this.marcha = novaMarcha;
        System.out.println("-> Marcha alterada para: " + (this.marcha == 0 ? "Ponto Morto" : this.marcha + "a"));

    }
    // Função: Acelerar (Incrementa 1km)
    public void acelerar(){
        if (!ligado){
            System.out.println("-> Erro: O carro está desligado.");
            return;
        }
        if (marcha == 0){
            System.out.println("-> Vrummm! O motor acelerou, mas o carro está em Ponto Morto. Engate a 1 marcha.");
            return;
        }
        int proximaVelocidade = velocidade + 1;

        // Validação dos limites estritos de volocidade por marcha
        if (marcha == 1 && proximaVelocidade > 20){
            System.out.println("-> Limite da 1 marcha atingido (20km/h). Mude para a 2 marcha!");
        } else if (marcha == 2 && proximaVelocidade > 40){
            System.out.println("-> Limite 2 marcha atingido (40km/h). Mude para a 3 marcha!");
        } else if (marcha == 3 && proximaVelocidade > 60){
            System.out.println("-> Limite 3 marcha atingido (60km/h). Mude para a 4 marcha!");
        } else if (marcha == 4 && proximaVelocidade > 80){
            System.out.println("-> Limite 4 marcha atingido (80km/h). Mude para a 5 marcha!");
        } else if (marcha == 5 && proximaVelocidade > 100){
            System.out.println("-> Limite 5 marcha atingido (100km/h). Mude para a 6 marcha!");
        } else if (marcha == 6 && proximaVelocidade > 120){
            System.out.println("-> Velocidade maxima permitida pelo veiculo atingida (120km/h)!");
        } else {
            velocidade = proximaVelocidade;
            System.out.println("-> Acelerando... Velocidade atual: " + velocidade + "km/h");
        }

    }
    // Função: Diminuir a velocidade (decrementa 1km)
    public void diminuirVelocidade(){
        if (!ligado){
            System.out.println("-> Erro: O carro está desligado.");
            return;

        }
        if (velocidade <= 0){
            System.out.println("-> O carro já está completamente parado (0km/h).");
            return;
        }
        int proximaVelocidade = velocidade - 1;

        // Garante que o motorista reduza a marcha se a velocidade cair muito
        if (marcha == 2 && proximaVelocidade < 21){
            System.out.println("-> Velocidade minina da 2 marcha é 21km/h. Reduza para a 1 marcha primeiro!");
        } else if (marcha == 3 && proximaVelocidade < 41){
            System.out.println("-> Velocidade minina da 3 marcha é 41km/h. Reduza para a 2 marcha primeiro!");
        } else if (marcha == 4 && proximaVelocidade < 61){
            System.out.println("-> Velocidade minina da 4 marcha é 41km/h. Reduza para a 3 marcha primeiro!");
        } else if (marcha == 5 && proximaVelocidade < 81){
            System.out.println("-> Velocidade minina da 5 marcha é 41km/h. Reduza para a 4 marcha primeiro!");
        } else if (marcha == 6 && proximaVelocidade < 101){
            System.out.println("-> Velocidade minina da 6 marcha é 41km/h. Reduza para a 5 marcha primeiro!");
        } else {
            velocidade = proximaVelocidade;
            System.out.println("-> Desacelerando... Velocidade atual: " + velocidade + " km/h");
        }
    }
    // Função: Virar para a Esquerda
    public void virarEsquerda(){
        if (!ligado){
            System.out.println("-> Erro: O carro está desligado.");
            return;
        }
        // Regra: Velocidade entre 1km/h e 4okm/h para fazer a curva com segurança
        if (velocidade >= 1 && velocidade <= 40){
            System.out.println("->[MANOBRA] Carro fazendo a curva para a esquerda com segurança.");
        } else if (velocidade == 0){
            System.out.println("->[BLOQUEIO] O carro está parado. Você precisa se movimentar para virar.");
        } else {
            System.out.println("->[PERIGO] Velocidade muito alta (" + velocidade + "km/h) para fazer a curva! Reduza para menos de 40km/h");
        }
    }
    // Função: Verificar o Painel do Carro
    public void verificarPainel(){
        System.out.println("\n================================");
        System.out.println("          PAINEL VIRTUAL          ");
        System.out.println("==================================");
        System.out.println(" Status do Motor : " + (ligado ? "LIGADO [ON]" : "DESLIGADO [OFF]"));
        System.out.println(" Transmissão :" +(marcha == 0 ? "Ponto Morto" : marcha + "Marcha"));
        System.out.println(" Velocidade Atual: " + velocidade + "km/h");
        System.out.println("==================================");
    }
}
