public class App {
    public static void main(String[] args) throws Exception {
        //saludar("mauro");
        //saludar("maureen");
        //imprimirMensajeRepetido("Este es el mensaje", 5);

        int miNumero = 30;
        cambiarValor(miNumero);
        System.out.println(miNumero);
    
    }
    
    public static void cambiarValor(int numero) {
        numero = 10;
    }

    public static void saludar(String nombre) {
        System.out.println("hola " + nombre.toUpperCase());
    }

    public static void imprimirMensajeRepetido(String mensaje, int veces) {
        for(int i = 0; i < veces; i++){
            System.out.println(mensaje);
        }
    }

}
