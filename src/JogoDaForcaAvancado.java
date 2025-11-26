import java.util.*;

public class JogoDaForcaAvancado {

    // Desenho da forca
    public static String[] forca = {
            """
           +---+
           |   |
               |
               |
               |
               |
        =========
        """,
            """
           +---+
           |   |
           O   |
               |
               |
               |
        =========
        """,
            """
           +---+
           |   |
           O   |
           |   |
               |
               |
        =========
        """,
            """
           +---+
           |   |
           O   |
          /|   |
               |
               |
        =========
        """,
            """
           +---+
           |   |
           O   |
          /|\\  |
               |
               |
        =========
        """,
            """
           +---+
           |   |
           O   |
          /|\\  |
          /    |
               |
        =========
        """,
            """
           +---+
           |   |
           O   |
          /|\\  |
          / \\  |
               |
        =========
        """
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Lista de palavras
        String[] palavras = {
                "PROGRAMACAO", "JAVA", "BANANA", "COMPUTADOR",
                "TECLADO", "DESENVOLVIMENTO", "JOGADOR", "INTERNET", "GOOGLE" ,"INTELIGENCIA","EXTERMINADOR","HARRY " +
                "POTTER"
        };

        // Escolhe palavra aleatória
        String palavra = palavras[random.nextInt(palavras.length)].toUpperCase();

        char[] progresso = new char[palavra.length()];
        Arrays.fill(progresso, '_');

        Set<Character> letrasTentadas = new HashSet<>();

        int erros = 0;
        int maxErros = forca.length - 1;
        boolean venceu = false;

        System.out.println("===== JOGO DA FORCA =====\n");

        while (!venceu && erros < maxErros) {
            System.out.println(forca[erros]); // Mostra desenho
            System.out.println("Palavra: " + String.valueOf(progresso));
            System.out.println("Letras usadas: " + letrasTentadas);
            System.out.println("Erros: " + erros + "/" + maxErros);

            System.out.print("\nDigite uma letra: ");
            char letra = scanner.next().toUpperCase().charAt(0);

            // Verifica se já foi tentada
            if (letrasTentadas.contains(letra)) {
                System.out.println("⚠ Você já usou essa letra!");
                continue;
            }

            letrasTentadas.add(letra);
            boolean encontrou = false;

            // Verifica se a letra existe
            for (int i = 0; i < palavra.length(); i++) {
                if (palavra.charAt(i) == letra) {
                    progresso[i] = letra;
                    encontrou = true;
                }
            }

            if (!encontrou) {
                erros++;
                System.out.println("❌ Letra errada!");
            } else {
                System.out.println("✔ Boa! A letra existe na palavra!");
            }

            // Verifica vitória
            if (String.valueOf(progresso).equals(palavra)) {
                venceu = true;
            }

            System.out.println("\n------------------------------\n");
        }

        // Resultado final
        if (venceu) {
            System.out.println("🎉 PARABÉNS! Você venceu!");
        } else {
            System.out.println(forca[maxErros]);
            System.out.println("💀 Você perdeu!");
        }

        System.out.println("A palavra era: " + palavra);
        scanner.close();
    }
}
