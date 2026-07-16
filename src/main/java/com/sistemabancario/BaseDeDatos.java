package com.sistemabancario;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class BaseDeDatos {
    private Connection conexion; // se crea un atributo para la conexion con sql

    // metodos para manipular los datos
    public void conectar() { // metodo para abrir SQLite
        try {
            conexion = DriverManager.getConnection(
                    "jdbc:sqlite:banco.db" // se da la url para conectar la base de datos
            );
        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }
    }

    public void CrearTablaUsers() { // metodo para crear la tabla
        // primero se crea el comando que ejecutara sql
        String sql = """
        CREATE TABLE IF NOT EXISTS users (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            user TEXT UNIQUE,
            pin TEXT,
            saldo REAL,
            status BOOLEAN DEFAULT TRUE
        );
        """;

        try {
            // luego se crea el elemento de sql para que ejecute la tabla creda
            Statement stmt = conexion.createStatement();
            stmt.execute(sql);

        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }
    }

    // el constructor para que siempre que se cree un objeto con la base de datos use conectar y cree la tabla
    public BaseDeDatos() {
        conectar();
        CrearTablaUsers();
    }

    public int CrearCuenta(
        String nombre, String pin, double saldo
    ) { // metodo para crear una cuenta
        String sql = "INSERT INTO users(user, pin, saldo) VALUES(?, ?, ?)";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            // luego se ingresan todos los datos a la tabla
            ps.setString(1, nombre);
            ps.setString(2, pin);
            ps.setDouble(3, saldo);
            ps.executeUpdate(); // se actualiza la tabla
            ResultSet rs = ps.getGeneratedKeys(); // se obtiene la ultima llave que se acaba de generr para luego devolverla
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }
        return -1; //si no pudo crearlo devolvera un -1
    }

    public void DepositarSaldo(double monto, int id_user) { // metodo para depositar dinero a alguien
        String sql = "UPDATE users SET saldo = saldo + ? WHERE id = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setDouble(1, monto);
            ps.setInt(2, id_user);
            ps.executeUpdate();

        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }

    }

    public void RetirarSaldo(double monto, int id_user) { // metodo para retirar dinero
        String sql = "UPDATE users SET saldo = saldo - ? WHERE id = ?";
        
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setDouble(1, monto);
            ps.setInt(2, id_user);
            ps.executeUpdate();

        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }

    }

    public Cuenta GetAccountInformation(int id) { // metodo para enviar la informacion de la cuenta ej: nombre, id, el pin para comprobar, el saldo
        String sql = "SELECT * FROM users WHERE id = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // ahora se obtiene toda la informacion de la cuenta
                Cuenta cuenta = new Cuenta();
                cuenta.SetID(rs.getInt("id"));
                cuenta.SetUser(rs.getString("user"));
                cuenta.SetPIN(rs.getString("pin"));
                cuenta.SetSaldo(rs.getDouble("saldo"));
                cuenta.SetStatus(rs.getBoolean("status"));

                return cuenta;
            }

        } catch (Exception e) {
            String advertencia = String.format("Error detectado %s", e);
            System.out.println(advertencia);
        }
        return null; // si los datos no existen
    }

    public boolean ExisteUser(String nombre) {
        String sql = "SELECT id FROM users WHERE user = ?";
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }

        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }
        return false;
    }

    public void CambiarPin(String new_pin, int id) { // metodo para cambiar el pin
        String sql = "UPDATE users SET pin = ? WHERE id = ?";
        
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, new_pin);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }

    }

    public void DesactivarCuenta(int id) {
        String sql = "UPDATE users SET status = FALSE WHERE id = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        
        } catch (Exception e) {
            String advertencia = String.format("Error detectado: %s", e);
            System.out.println(advertencia);
        }

    }
}   