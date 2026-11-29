package repositorio;

import com.google.api.core.ApiFuture;
import java.util.concurrent.TimeUnit;

/** Espera a resposta do Firebase, com limite de tempo (para não travar sem internet). */
final class FirebaseUtil {

    private static final int SEGUNDOS = 10;

    private FirebaseUtil() {
    }

    static <T> T aguardar(ApiFuture<T> futuro) {
        try {
            return futuro.get(SEGUNDOS, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Operação interrompida", e);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao falar com o Firebase: " + e.getMessage(), e);
        }
    }
}
