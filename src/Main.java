//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String marca = "Oster";
        int capacidadAguaMililitros = 1000;
        int capacidadCafeGramos = 200;
        int capacidadLecheMililitros = 500;

        Cafetera cafetera = new Cafetera(marca, capacidadAguaMililitros, capacidadCafeGramos, capacidadLecheMililitros);

        System.out.println("Estado:");

        cafetera.mostrarEstado();
        System.out.println();

        System.out.println("Cargar la cafetera:");

        cafetera.cargarAgua(600);
        cafetera.cargarCafe(150);
        cafetera.cargarLeche(200);


        cafetera.encender();
        cafetera.mostrarEstado();
        cafetera.prepararCafe();
        cafetera.mostrarEstado();

    }
}