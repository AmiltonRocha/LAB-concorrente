import java.io.*;
import java.net.*;

public class BalanceadorDeCarga {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(12345);
            System.out.println("Balanceador de Carga iniciado. Aguardando conexões...");

            while (true) {
                // Aceita a conexão do cliente
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clientSocket.getInetAddress());

                // Streams para entrada e saída de objetos (matrizes)
                ObjectInputStream entrada = new ObjectInputStream(clientSocket.getInputStream());
                ObjectOutputStream saida = new ObjectOutputStream(clientSocket.getOutputStream());

                try {
                    // 1. Recebe as matrizes do cliente
                    int[][] matrizA = (int[][]) entrada.readObject();
                    int[][] matrizB = (int[][]) entrada.readObject();
                    System.out.println("Matrizes recebidas. Calculando...");

                    // 2. Realiza a multiplicação das matrizes
                    int[][] resultado = multiplicarMatrizes(matrizA, matrizB);

                    // 3. Envia o resultado de volta ao cliente
                    saida.writeObject(resultado);
                    saida.flush();
                    System.out.println("Resultado enviado com sucesso.");

                } catch (ClassNotFoundException e) {
                    System.err.println("Erro ao converter os dados recebidos.");
                } finally {
                    // 4. Feche a conexão com o cliente
                    clientSocket.close();
                    System.out.println("Conexão encerrada.\n---");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Método auxiliar para multiplicar duas matrizes
     */
    public static int[][] multiplicarMatrizes(int[][] A, int[][] B) {
        int linhasA = A.length;
        int colunasA = A[0].length;
        int colunasB = B[0].length;
        int[][] C = new int[linhasA][colunasB];

        for (int i = 0; i < linhasA; i++) {
            for (int j = 0; j < colunasB; j++) {
                for (int k = 0; k < colunasA; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }
}