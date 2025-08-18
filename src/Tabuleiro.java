import java.util.*;

public class Tabuleiro {
    private int[][] tabuleiro;
    private int[][] tabuleiroInicial;

    private final boolean[][] fixados;

    private int preenchidos;
    private int preenchidosInicial;

    private boolean venceu;

    public Tabuleiro() {
        tabuleiro = new int[9][9];
        fixados = new boolean[9][9];
        preenchidos = 0;
        venceu = false;
    }

    /**
     * Retorna todos os números contidos na linha, exceto o 0.
     * @param linha Linha
     * @return Uma lista {@code List<Integer>} com os números da linha
     */
    private List<Integer> numerosLinha(int linha) {
        return Arrays.stream(tabuleiro[linha]).boxed().toList();
    }

    /**
     * Retorna todos os números contidos na coluna, exceto o 0.
     * @param coluna Coluna
     * @return Uma lista {@code List<Integer>} com os números da coluna
     */
    private List<Integer> numerosColuna(int coluna) {
        List<Integer> numeros = new ArrayList<>();
        for(int[] linha : tabuleiro) {
            if(linha[coluna] == 0) continue;
            numeros.add(linha[coluna]);
        }
        return numeros;
    }

    /**
     * Retorna todos os números contidos no quadrante da {@code linha} e {@code coluna}, exceto o 0.
     * @param linha Linha
     * @param coluna Coluna
     * @return Uma lista {@code List<Integer>} com os números da coluna
     */
    private List<Integer> numerosQuadrante(int linha, int coluna) {
        int quadranteLinha = linha / 3;
        int quadranteColuna = coluna / 3;
        List<Integer> numeros = new ArrayList<>();

        for (int j = quadranteLinha * 3; j < (quadranteLinha * 3) + 3; j++) {
            for (int k = quadranteColuna * 3; k < (quadranteColuna * 3) + 3; k++) {
                int num = tabuleiro[j][k];
                if (num == 0) continue;
                numeros.add(num);
            }
        }
        return numeros;
    }

    /**
     * Retorna uma lista com todos os números ainda válidos na {@code linha} e {@code coluna}
     * @param linha Linha
     * @param coluna Coluna
     * @return Uma {@code List<Integer>} de números válidos.
     */
    private List<Integer> numerosPossiveis(int linha, int coluna) {
        List<Integer> possiveis = Arrays.asList(1,2,3,4,5,6,7,8,9);

        List<Integer> numerosLinha = numerosLinha(linha);
        List<Integer> numerosColuna = numerosColuna(coluna);
        List<Integer> numerosQuadrante = numerosQuadrante(linha,coluna);

        possiveis = possiveis.stream().filter((n)-> !numerosLinha.contains(n) &&
                        !numerosColuna.contains(n) &&
                        !numerosQuadrante.contains(n))
                .toList();
        return possiveis;
    }

    /**
     * Verifica se um {@code numero} é válido no quadrado da {@code linha} e {@code coluna}
     *
     * @param numero Número
     * @param linha  Linha
     * @param coluna Coluna
     * @return {@code true} se a posição do {@code numero} for válida.
     */
    private boolean verificarQuadrado(int numero,int linha, int coluna) {
        return verificarLinha(numero,linha) && verificarColuna(numero,coluna) && verificarQuadrante(numero, linha, coluna);
    }

    /**
     * Verifica se o {@code numero} é válido em determinada {@code linha} do tabuleiro.
     *
     * @param linha linha
     * @return {@code true} se a posição for válida
     */
    private boolean verificarLinha(int numero,int linha) {
        for(int num : tabuleiro[linha]) {if(num == numero) return false;}
        return true;
    }

    /**
     * Preenche o tabuleiro iniciando da posição 0,0.
     */
    private void preencherTabuleiro() {
        preencherTabuleiro(0,0);
    }

    /**
     * Preenche o tabuleiro iniciando da posição {@code linha} {@code coluna} e preenchendo
     * o restante linha a linha.
     * @param linha Linha inicial
     * @param coluna Coluna inicial
     * @return {@code true} quando o tabuleiro for preenchido com sucesso.
     */
    private boolean preencherTabuleiro(int linha, int coluna) {
        if (coluna >= 9) {
            coluna = 0;
            linha++;
            if (linha >= 9) return true;
        }

        if(quadradoOcupado(linha,coluna)) {
            return preencherTabuleiro(linha,coluna+1);
        }

        Stack<Integer> possiveis = new Stack<>();
        numerosPossiveis(linha,coluna).forEach(possiveis::push);
        Collections.shuffle(possiveis);
        do {
            tabuleiro[linha][coluna] = 0;
            if (possiveis.isEmpty()) return false;
            tabuleiro[linha][coluna] = possiveis.pop();
        } while (!preencherTabuleiro(linha, coluna+1));
        return true;
    }

    /**
     * Verifica se o {@code numero} é válido em determinada {@code coluna} do tabuleiro.
     *
     * @param coluna linha
     * @return {@code true} se a posição for válida
     */
    private boolean verificarColuna(int numero, int coluna) {
        for (int k = 0; k < 9; k++) {
            if(tabuleiro[k][coluna] == numero) return false;
        }
        return true;
    }

    /**
     * Verifica se o {@code numero} é válido em determinada coordenada {@code linha} {@code coluna} do tabuleiro.
     *
     * @param numero Número
     * @param linha  Linha
     * @param coluna Coluna
     * @return {@code true} se a posição for válida
     */
    private boolean verificarQuadrante(int numero,int linha,int coluna) {
        return !numerosQuadrante(linha,coluna).contains(numero);
    }

    /**
     * Verifica se o quadrado está ocupado.
     *
     * @param x Linha
     * @param y Coluna
     * @return {@code true} se o quadrado estiver ocupado
     */
    private Boolean quadradoOcupado(int x, int y) {
        return tabuleiro[x][y] != 0;
    }

    /**
     * Verifica se um quadrado é fixo
     *
     * @param x Linha
     * @param y Coluna
     * @return {@code true} se o quadrado for fixo
     */
    private Boolean quadradoFixo(int x, int y) {
        return fixados[x][y];
    }

    /**
     * Faz uma cópia completa do {@code tabuleiro}.
     * @param tabuleiro Tabuleiro
     * @return Uma cópia do tabuleiro.
     */
    private int[][] clonarTabuleiro(int[][] tabuleiro) {
        int [][] novoTabuleiro = new int[9][9];
        for (int i = 0; i < 9; i++) {
            novoTabuleiro[i] = tabuleiro[i].clone();
        }
        return novoTabuleiro;
    }

    /**
     * Gera um tabuleiro com certa {@code quantidade} de casas preenchidas.
     * @param quantidade Quantidade de casas preenchidas
     */
    public void gerarJogo(int quantidade) {
        preencherTabuleiro();

        Stack<int[]> coordenadasRestantes = new Stack<>();

        for(int j = 0; j < 9; j++) {
            for (int k = 0; k < 9; k++) {
                int[] coordenadas = {j,k};
                coordenadasRestantes.push(coordenadas);
            }
        }
        Collections.shuffle(coordenadasRestantes);

        for (int i = 0; i < 81-quantidade;i++) {
            int[] coordenada = coordenadasRestantes.pop();
            tabuleiro[coordenada[0]][coordenada[1]] = 0;
        }
        coordenadasRestantes.forEach(coordenada -> fixados[coordenada[0]][coordenada[1]] = true);
        tabuleiroInicial = clonarTabuleiro(tabuleiro);
        preenchidos = quantidade;
        preenchidosInicial = quantidade;
    }

    /**
     * Reinicia o tabuleiro ao estado inicial.
     */
    public void reiniciar() {
        tabuleiro = clonarTabuleiro(tabuleiroInicial);
        preenchidos = preenchidosInicial;
    }

    /**
     * Adiciona um número no tabuleiro em determinada posição.
     *
     * @param numero número a adicionar
     * @param linha  linha
     * @param coluna coluna
     * @return Retorna {@code true} se o número for adicionado com sucesso.
     */
    public Boolean adicionarNumero(int numero, int linha, int coluna) {
        if (quadradoOcupado(linha, coluna)) {
            System.out.println("\nEsse quadrado está ocupado!");
            return false;
        }

        if (verificarQuadrado(numero,linha,coluna)) {
            tabuleiro[linha][coluna] = numero;
            preenchidos++;
            if (preenchidos == 81) venceu = true;
            return true;
        }
        else return false;
    }

    /**
     * Remove o número do tabuleiro que ocupa determinada posição
     *
     * @param linha  linha
     * @param coluna coluna
     */
    public void removerNumero(int linha, int coluna) {
        if (!quadradoOcupado(linha, coluna)) {
            System.out.println("\nEsse quadrado já está livre!");
            return;
        }
        if (quadradoFixo(linha, coluna)) {
            System.out.println("\nEsse quadrado é fixo e não pode ser removido!");
            return;
        }
        tabuleiro[linha][coluna] = 0;
        preenchidos--;
    }

    /**
     * Imprime o tabuleiro no terminal.
     */
    public void imprimirTabuleiro() {
        final String AZUL = "\u001B[34m";
        final String RESET = "\u001B[0m";
        System.out.print("\nC:    |1|2|3|   |4|5|6|   |7|8|9|");

        for (int j = 0; j < 9; j++) {
            if (j % 3 == 0) System.out.print("\n###################################");
            System.out.printf("\n%s ", j + 1);

            for (int k = 0; k < 9; k++) {
                int n = tabuleiro[j][k];
                if (k % 3 == 0) System.out.print("| # ");
                System.out.printf("|%s%s%s", quadradoFixo(j,k) ? RESET : AZUL, n != 0 ? n : ".",RESET);
            }
            System.out.print("|#");
        }
        System.out.println("\n###################################");
    }

    /**
     * Exibe uma barra com o progresso do jogo.
     */
    public void barraDeProgresso() {
        final int TAMANHO = 30;
        final String PREENCHIDO = "#";
        final String RESTANTE = "-";
        final float progresso = preenchidos/81.0f;
        System.out.printf("%s [%s%s]%n",(int)(progresso*100)+"%",PREENCHIDO.repeat((int)(TAMANHO*progresso)),RESTANTE.repeat((int)(TAMANHO*(1-progresso))));
    }

    // Getters
    public Boolean jogoVencido() {
        return venceu;
    }

    public int getPreenchidos() {
        return preenchidos;
    }
}
