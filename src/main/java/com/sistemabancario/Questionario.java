package com.sistemabancario;

import java.util.Scanner;

public class Questionario {
    private Cuenta account;

    public Questionario(Cuenta account) {
        this.account = account;
    }

    public String SolicitarPin(Scanner scann) {
        boolean pin_aceptado = true;
        String pin;
        do { // se confirma que el pin tenga 5 caracteres
            System.out.println("Ingrese un numero de pin (el pin debe tener 5 caracteres): ");
            pin = scann.nextLine();
            if (pin.length() == 5) {
                pin_aceptado = false;
            }
        } while (pin_aceptado);
        return pin;
    }

    public boolean Autentificacion(int id, Scanner scann, Cuenta account) {
        int intentos = 1;
        boolean resultado = false;

        do {
            System.out.println("Comprueba tu pin");
            if (intentos > 1) { //  si lleva mas de 1 intento mostra esto
                String advertencia = String.format("Llevas: %d intentos", intentos);
                System.out.println(advertencia + System.lineSeparator() + "Solo tienes 3 intentos");
            }
            System.out.println("Ingresa tu pin: ");
            String pin = scann.nextLine();
            if (account.VerificarPIN(pin, id)) {
                return true;
            }
            intentos++;
            
        } while (intentos < 4);

        return resultado;
    }

    public double SolicitarSaldo(Scanner scann) {
        boolean ingresarSaldo = true;
        double saldoInicial = 0;
        do {
            System.out.println("Desea ingresar un saldo inicial?");
            String question = scann.nextLine();
            if (question.equalsIgnoreCase("si")) {
                System.out.println("Ingrese la cantidad de dinero que desea ingresar: ");
                saldoInicial = scann.nextDouble();
                ingresarSaldo = false;
            } else if (question.equalsIgnoreCase("no")) {
                ingresarSaldo = false;
            }
        } while (ingresarSaldo);
        return saldoInicial;
    }

    // questionario se encargara de evaluar los 2 campos por igual simplemente utilizando el id
    public boolean MenuDelCajero(int id, Scanner scann) {
        boolean sistema = true;
        do {
            System.out.println("Bienvenido al sistema" + System.lineSeparator() + "Que desea hacer hoy?");
            System.out.println(
                "1. Hacer un movimiento" + System.lineSeparator()
                + "2. Mostrar Saldo" + System.lineSeparator()
                + "3. Cambiar de pin" + System.lineSeparator() 
                + "4. Desactivar Cuenta" + System.lineSeparator() 
                + "5. Cerrar sesion" + System.lineSeparator() 
                + "6. Salir del sistema" + System.lineSeparator()
            );
            int opcion = scann.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.println("TIPO DE TRANSACCION QUE DESEA HACER:");
                    System.out.println(
                        "1. Deposito" + System.lineSeparator() + "2. Retiro" + System.lineSeparator() + "3. Transferencia"
                    );
                    int tipo = scann.nextInt();
                    switch (tipo) {
                        case 1 -> {
                            HacerDeposito(scann, id);
                            break;
                        }

                        case 2 -> {
                            HacerRetiro(scann, id);
                            break;
                        }

                        case 3 -> {
                            HacerTransferencia(scann, id);
                            break;
                        }

                        default -> {
                            System.out.println("OPERACION NO VALIDA");
                        }
                    }
                    break;
                }

                case 2 -> {
                    account.MostrarCuenta(id);
                    break;
                }
                
                case 3 -> {
                    AutentificacioPin(id, scann);
                    String newPin = NuevoPin(id, scann);
                    account.ChangePin(newPin, id);
                    System.out.println("Cambio realizado con exito");
                    String mensaje = String.format("Su nuevo pin es: %s", newPin);
                    System.out.println(mensaje);
                    break;
                }

                case 4 -> {
                    account.CerrarCuenta(id);
                    return true;
                }

                case 5 -> {
                    return true; // si solo quiere cerrar sesion al devolver true el otro bucle continuara
                }

                case 6 -> {
                    sistema = false; // al terminar el bucle atrapara el false para devolverlo y que cierre todo
                }
            }

        } while (sistema);
        return false; // al terminar con el bucle retornara false para que el bucle del main se cierre
    }

    public void AutentificacioPin(int id, Scanner scann) {
        boolean verificacion = true;
        do {
            System.out.println("Ingrese su pin");
            scann.nextLine();
            String pin = scann.nextLine();
            boolean comprobar = account.VerificarPIN(pin, id);
            if (comprobar) { // si es correcto se saldra del bucle
                verificacion = false;
            } else {
                System.out.println("Pin incorrecto");
            }
        } while (verificacion);
    }
    
    public String NuevoPin(int id, Scanner scann) {
        boolean verificacion = true;
        String newPin = null;
        do {
            System.out.println("Ingrese su nuevo Pin");
            newPin = scann.nextLine();
            if (newPin.length() == 5) {
                return newPin;
            }
            System.out.println("Pin incorrecto");
        } while (verificacion);
        return newPin;
    }

    public void HacerDeposito(Scanner scann, int id) {
        boolean respuesta = true;
        do {
            System.out.println("Ingrese la cantidad que desea depositar");
            double monto = scann.nextDouble();
            if (monto <= 0) {
                System.out.println("cantidad invalida");
            } else {
                respuesta = account.DepositarEnCuenta(id, monto);
            }
        } while (respuesta);
    }

    public void HacerRetiro(Scanner scann, int id) {
        boolean respuesta = true;
        do {
            System.out.println("Ingrese la cantidad de dinero que desea retirar");
            double monto = scann.nextDouble();
            if (!account.RetirarEnCuenta(id, monto)) {
                System.out.println("Saldo retirado");
                respuesta = false;
            } else {
                System.out.println("Saldo insuficiente");
            }
        } while (respuesta);
    }

    public void HacerTransferencia(Scanner scann, int id) {
        boolean respuesta = true;
        do{
            System.out.println("Ingrese el numero de cuenta de la persona a transferir");
            int numeroDeCuenta = scann.nextInt();
            if (account.BuscarUsuario(numeroDeCuenta)) {
                System.out.println("Ingrese la cantidad a transferir");
                double monto = scann.nextDouble();
                if (monto <= 0) {
                    System.out.println("Cantidad invalida");
                } else if (account.RetirarEnCuenta(id, monto)) { // si es true es que el dinero es insuficiente
                    System.out.println("Saldo insuficiente");
                } else {
                    boolean rtr = account.RetirarEnCuenta(id, monto); // se quita el dinero de la cuenta
                    boolean dpst = account.DepositarEnCuenta(numeroDeCuenta, monto); // se envia el dinero a la cuenta
                    if (!rtr && !dpst) { // si no hubo problema terminara el bucle
                        respuesta = false;
                    }
                }
            } else {
                System.out.println("Este usuario no existe");
            }
        } while (respuesta);
    }
}