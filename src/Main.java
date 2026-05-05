public class Main {
    public static void main(String[] args) {

        RegistroDisquera departamentoMarketing;
        departamentoMarketing = RegistroDisquera.getInstance();

        RegistroDisquera departamentoProduccion;
        departamentoProduccion= RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Dua Lipa");
        departamentoMarketing.registrarArtista("The Weeknd");

        departamentoProduccion.registrarArtista("Rosalia");

        departamentoProduccion.mostrarArtistas();

       System.out.println(departamentoProduccion==departamentoMarketing);

    }
}