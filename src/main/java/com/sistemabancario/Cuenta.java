package com.sistemabancario;

public class Cuenta {
    private int id;
    private String user;
    private String pin;
    private double saldo;
    private boolean status;
    private BaseDeDatos db = new BaseDeDatos();

    // metodo para verificar que exite la cuenta o que esta desactivada
    public boolean BuscarUsuario(int id) {
        return db.GetAccountInformation(id) != null; // si la cuenta es igual diferente a null dara true, osea existe, si no false
    }

    // metodo para buscar si un user esta ocupado o no
    public boolean confirmarUser(String userName) {
        return db.ExisteUser(userName);
    }

    // metodo para saber si un pin es correcto o no
    public boolean VerificarPIN(String pin, int id) {
        Cuenta datos = db.GetAccountInformation(id);
        if (datos == null) {
            return false;
        }
        return datos.pin.equals(pin); // devulve true o false 
    }

    public boolean VeficarActiviad(int id) {
        Cuenta datos = db.GetAccountInformation(id);
        return datos != null && datos.status;
    }

    // metodo para crear la cuenta
    public int CreateNewAccount(String nombre, String pin, double saldo_inical) {
        return db.CrearCuenta(nombre, pin, saldo_inical);
    }

    public void CerrarCuenta(int id) {
        db.DesactivarCuenta(id);
    }
    
    public void ChangePin(String pin, int id) {
        db.CambiarPin(pin, id);
    }
    
    public boolean DepositarEnCuenta(int id, double monto) {
        db.DepositarSaldo(monto, id);
        return false;
    }

    public boolean RetirarEnCuenta(int id, double monto) {
        Cuenta datos = db.GetAccountInformation(id);
        if (monto > datos.saldo) {
            return true;
        }
        db.RetirarSaldo(monto, id);
        return false;
    }

    public void MostrarCuenta(int id) {
        Cuenta datos = db.GetAccountInformation(id);
        String cuenta = String.format("Numero de cuenta: %d\nNombre: %s\nSaldo: %.2f", datos.id, datos.user, datos.saldo);
        System.out.println(cuenta);
    }

    // metodos para actualizar la informacion de cuenta
    public void SetID(int id) {
        this.id = id;
    }
    public void SetUser(String user) {
        this.user = user;
    }
    public void SetPIN(String pin) {
        this.pin = pin;
    }
    public void SetSaldo(double saldo) {
        this.saldo = saldo;
    }
    public void SetStatus(boolean status) {
        this.status = status;
    }
}