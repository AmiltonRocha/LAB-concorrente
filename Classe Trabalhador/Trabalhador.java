import java.io.*;
import java.net.*;

public class Trabalhador {
    public static void main(String[] args) {
        // Endereço IP da Máquina onde o BalanceadorDeCarga está rodando
        // Se for na mesma máquina, use "127.0.0.1"
        String ipServidor = "172.19.7.95"; 
        int porta = 12345;

        // Exemplo de matrizes para enviar
        int[][] matrizA = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] matrizB = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        try (Socket socket = new Socket(ipServidor, porta)) {
            System.out.println("Conectado ao Balanceador em " + ipServidor);

            // Criar as streams (Atenção: a ordem de criação importa para não travar o socket)
            ObjectOutputStream saida = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());

            // 1. Envia as matrizes para o Balanceador
            System.out.println("Enviando matrizes para cálculo...");
            saida.writeObject(matrizA);
            saida.writeObject(matrizB);
            saida.flush();

            // 2. Recebe o resultado do Balanceador
            int[][] resultado = (int[][]) entrada.readObject();

            // 3. Exibe o resultado na tela
            System.out.println("Resultado recebido do servidor:");
            imprimirMatriz(resultado);

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro na comunicação: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Método auxiliar para imprimir a matriz no console
     */
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] linha : matriz) {
            for (int valor : linha) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
