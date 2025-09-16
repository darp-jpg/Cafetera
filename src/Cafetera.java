public class Cafetera {
    private String marca;
    private boolean encendida;
    private int cafeActual;
    private int aguaActual;
    private int lecheActual;

    private int MaxCafe;
    private int MaxAgua;
    private int MaxLeche;

    public Cafetera(String marca, int MaxAgua, int MaxCafe, int MaxLeche) {
        this.marca = marca;
        this.encendida = false;
        this.cafeActual = 0;
        this.aguaActual = 0;
        this.lecheActual = 0;
        this.MaxAgua = MaxAgua;
        this.MaxCafe = MaxCafe;
        this.MaxLeche = MaxLeche;
    }

    public void encender() {
        encendida = true;
        System.out.println("encendida.");
    }

    public void apagar() {
        encendida = false;
        System.out.println("apagada.");
    }

    public void cargarAgua(int cantidad) {
        if (!encendida) {
            aguaActual = Math.min(aguaActual + cantidad, MaxAgua);
            System.out.println("Se lleno agua con " + cantidad + " mililitros");
        } else {
            System.out.println(" No se puede cargar agua con la cafetera encendida.");
        }
    }

    public void cargarCafe(int cantidad) {
        if (!encendida) {
            cafeActual = Math.min(cafeActual + cantidad, MaxCafe);
            System.out.println("Se lleno cafe con " + cantidad + " gramos");
        } else {
            System.out.println(" No se puede cargar café con la cafetera encendida.");
        }
    }

    public void cargarLeche(int cantidad) {
        if (!encendida) {
            lecheActual = Math.min(lecheActual + cantidad, MaxLeche);
            System.out.println("Se lleno leche con " + cantidad + " mililitros");
        } else {
            System.out.println(" No se puede cargar leche con la cafetera encendida.");
        }
    }

    private boolean verificarInsumos(int cafe, int agua, int leche) {
        return cafeActual >= cafe && aguaActual >= agua && lecheActual >= leche;
    }

    public void prepararCafe() {
        if (encendida && verificarInsumos(10, 100, 0)) {
            cafeActual -= 10;
            aguaActual -= 100;
            System.out.println(" Se preparó un café.");
        } else {
            System.out.println(" No se pudo preparar café (revise insumos o estado).");
        }

    }

    public void prepararCapuchino() {
        if (encendida && verificarInsumos(12, 80, 50)) {
            cafeActual -= 12;
            aguaActual -= 80;
            lecheActual -= 50;
            System.out.println(" Se preparó un capuchino.");
        } else {
            System.out.println(" No se pudo preparar capuchino (revise insumos o estado).");
        }
    }

    public void prepararLatte() {
        if (encendida && verificarInsumos(8, 50, 100)) {
            cafeActual -= 8;
            aguaActual -= 50;
            lecheActual -= 100;
            System.out.println(" Se preparó un latte.");
        } else {
            System.out.println(" No se pudo preparar latte (revise insumos o estado).");
        }
    }

    public void mostrarEstado() {
        System.out.println("Marca: " + marca);
        System.out.println("Estado: " + encendida);
        System.out.println("Cafe: " + cafeActual + "/" + MaxCafe + " gramos");
        System.out.println("Agua: " + aguaActual + "/" + MaxAgua + " mililitros");
        System.out.println("Leche: " + lecheActual + "/" + MaxLeche + " mililitros");
    }

}
