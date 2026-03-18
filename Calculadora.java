import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Calculadora {
    private static final String ARQUIVO_HISTORICO = "historico.txt";
    public double soma(int num1, int num2) {
        return num1 + num2;
    }

    public boolean gravarHistorico (String expressao, double resultado) {
        try (FileWriter fw = new FileWriter(ARQUIVO_HISTORICO, true);

        BufferedWriter bw = new BufferedWriter(fw)) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            bw.write(timestamp = "|" + expressao + "=" + resultado);
            bw.newLine();
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}