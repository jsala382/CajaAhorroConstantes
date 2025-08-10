import cajaAhorro.CajaAhorro;

public class Main {
    public static void main(String[] args) {
        CajaAhorro cuenta1 = new CajaAhorro("12364821", 4444);
        cuenta1.mostrarDatosCuenta();
        cuenta1.debitarFondo(100000000);



        CajaAhorro cuenta2 = new CajaAhorro("102452852", 500);
        cuenta2.mostrarDatosCuenta();
        cuenta2.depositarFondo(500);
        cuenta2.debitarFondo(20);
        cuenta2.mostrarDatosCuenta();
    }
}