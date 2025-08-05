package cajero;

public class Cajero {
    private int saldoCajero;

    public Cajero(int saldoInicial){
        this.saldoCajero = saldoInicial;
    }

    public String extraerDinero(int monto, String tipoCuenta){
        if(monto > saldoCajero){
            return "Fuera de servicio";
        }
        if(tipoCuenta.equals("Caja de Ahorro") && monto > 200){
            return "Monto no permitido para caja de ahorro";
        }
        if(tipoCuenta.equals("Cuenta Corriente") && monto > 500){
            return "Monto no permitido para Cuenta Corriente";
        }
        saldoCajero = saldoCajero - monto;
        return "Correcto";
    }

    public int getSaldoCajero() {
        return saldoCajero;
    }

}
