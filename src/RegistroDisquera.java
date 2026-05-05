import java.util.ArrayList;

public class RegistroDisquera {

    private static RegistroDisquera instance;

    private ArrayList<String> listaArtistas;

    private RegistroDisquera() {
        listaArtistas = new ArrayList<>();
    }

    public static synchronized RegistroDisquera getInstance() {
        if (instance == null) {
            instance = new RegistroDisquera();
        }
        return instance;
    }

    public void registrarArtista(String artista) {
        listaArtistas.add(artista);
    }

    public void mostrarArtistas() {
        for (String artista : listaArtistas) {
            System.out.println(artista);
        }
    }
}