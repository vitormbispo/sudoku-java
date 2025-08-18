import java.util.Scanner;

public class Main {

    private final static Scanner scan = new Scanner(System.in);
    private static Tabuleiro tabuleiro;

    public static void main(String[] args) {
        menuPrincipal();
    }

    /**
     * Verifica se a entrada é válida (está entre 1 e 9)
     * @param in entrada
     * @return {@code true} se a entrada estiver correta.
     */
    static Boolean verificarEntrada(int in,int inicio,int fim) {
        return in >= inicio && in <= fim;
    }

    /**
     * Coleta uma entrada numérica do usuário num intervalo.
     * @param titulo Título da entrada para o usuário
     * @param inicio Início do intervalo
     * @param fim Fim do intervalo
     * @return Entrada do usuário
     */
    static int entradaNumerica(String titulo,int inicio,int fim) {
        int x = 0;
        do {
            System.out.printf("%s: ->   ",titulo);
            try {
                x = scan.nextInt(); scan.nextLine();
            } catch (RuntimeException e) {
                System.out.println("Entrada inválida!");
                scan.nextLine();
                continue;
            }
            if(!verificarEntrada(x,inicio,fim)) System.out.printf("Apenas números entre %s e %s!\n",inicio,fim);
        } while (!verificarEntrada(x,inicio,fim));
        return x;
    }

    /**
     * Menu principal do jogo e escolha de dificuldade
     */
    static void menuPrincipal() {
        System.out.println("\n\n          === SUDOKU ===\n");
        System.out.println("Seja bem-vindo ao Sudoku!");
        System.out.println("""
                - Regras:
                1) Preencha os quadrados com números de 1 a 9;
                2) Para uma jogada ser válida, não pode haver nenhum dígito igual na linha, coluna, ou quadrante (3x3);
                3) Você pode remover dígitos do tabuleiro para corrigir suas jogadas;
                4) Dígitos brancos no tabuleiro são fixos e não podem ser removidos, os dígitos azuis são removíveis;
                5) O jogo acaba quando todo o tabuleiro for preenchido;
                6) Digite 'reiniciar' na escolha de operação para reiniciar o tabuleiro.
                6) Digite 'sair' na escolha de operação para encerrar a partida.
                
                - Dificuldade:
                1) Fácil
                2) Média
                3) Difícil
                4) Customizado
                """);
        int dificuldade = entradaNumerica("Selecione a dificuldade",1,4);

        switch (dificuldade) {
            case 1 -> {
                tabuleiro = new Tabuleiro();
                tabuleiro.gerarJogo(50);
            }
            case 2 -> {
                tabuleiro = new Tabuleiro();
                tabuleiro.gerarJogo(30);
            }
            case 3 -> {
                tabuleiro = new Tabuleiro();
                tabuleiro.gerarJogo(15);
            }
            case 4 -> {
                int dificuldadeCustomizada = entradaNumerica("Insira a quantidade de quadrados iniciais (0-80)",0,80);
                tabuleiro = new Tabuleiro();
                tabuleiro.gerarJogo(dificuldadeCustomizada);
            }
        }
        jogo();

        System.out.print("\n\n Continuar? (s/n) ->   ");
        boolean continuar = scan.nextLine().equalsIgnoreCase("s");
        if(continuar) menuPrincipal();

        System.out.println("Fim de jogo!");
    }

    /**
     * Ciclo do jogo
     */
    static void jogo() {
        while (!tabuleiro.jogoVencido()) {
            tabuleiro.imprimirTabuleiro();
            System.out.println("\nPreenchidos: "+tabuleiro.getPreenchidos());
            tabuleiro.barraDeProgresso();
            System.out.print("\nAdicionar ou remover? (a/r) ->   ");
            String op = scan.nextLine();
            if (op.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando jogo.");
                return;
            }
            if(op.equalsIgnoreCase("reiniciar")) {
                System.out.println("Reiniciando jogo...");
                tabuleiro.reiniciar();
                continue;
            }

            if (!op.equalsIgnoreCase("a")
                    && !op.equalsIgnoreCase("r")) {
                System.out.println("Operação inválida!");
                continue;
            }
            int n = 0;
            if(op.equalsIgnoreCase("a")){n = entradaNumerica("Número",1,9);}
            int x = entradaNumerica("Linha",1,9);
            int y = entradaNumerica("Coluna",1,9);

            if (op.equalsIgnoreCase("a")) {
                if(!tabuleiro.adicionarNumero(n,x-1,y-1)) System.out.println("\nJogada inválida!\n");
            }
            else  tabuleiro.removerNumero(x-1,y-1);
        }
        System.out.println("\n\n  === PARABÉNS! Você venceu! ===\n");
        tabuleiro.imprimirTabuleiro();
    }
}