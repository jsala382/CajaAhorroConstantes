package cajaAhorro;

public class CajaAhorro {
    private final String documentFinal;
    private double monto;

    public CajaAhorro(String documentFinalConstructor, double montoConstructor){
        this.documentFinal = documentFinalConstructor;
        this.monto = montoConstructor;
    }

    public CajaAhorro( String documentFinalConstructor){
        this.documentFinal = documentFinalConstructor;
        this.monto = 0;
    }

    public void depositarFondo(double cantidad){
        if(cantidad > 0){
            monto = monto + cantidad;
        }else{
            System.out.print("LA CANTIDAD DEDBE SER POSITIVA");
        }
    }

    public void debitarFondo(double cantidad){
        if(cantidad > 0 && cantidad <= monto){
            monto = monto - cantidad;
        }else{
            System.out.println("FONDOS INSUFICIENTES");
        }
    }

    public void mostrarDatosCuenta(){
        System.out.println("Documento " +documentFinal);
        System.out.println("Monto "+ monto);
    }

    public String getDocumentFinal() {
        return documentFinal;
    }

    public double getMonto() {
        return monto;
    }
}
