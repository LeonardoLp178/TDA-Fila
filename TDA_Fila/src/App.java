import java.util.ArrayDeque;
import java.util.Queue;
public class App {
    public static void main(String[] args) throws Exception {
        Queue<String> colaImpresion = new ArrayDeque<>();

        colaImpresion.offer("Documento1");
        colaImpresion.offer("Documento2");
        colaImpresion.offer("Documento3");
        System.out.println("Cola despues de agregar 3 documentos: " + colaImpresion);

        String atendido = colaImpresion.poll();
        System.out.println("Documento atendido: " + atendido);
        System.out.println("Cola despues de atender el primero: " + colaImpresion);

        colaImpresion.offer("Documento4");
        System.out.println("Cola despues de agregar Documento4: " + colaImpresion);

        System.out.println("Estado final de la cola:");
        for (String doc : colaImpresion) {
            System.out.println("- " + doc);
        }
    }
}