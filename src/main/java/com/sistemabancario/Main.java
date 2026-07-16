package com.sistemabancario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int numeroCuenta = -1; // se ingresa un id actual el cual siempre sera -1 hasta que se cambie
        Cuenta account = new Cuenta();
        Questionario ques = new Questionario(account);
        boolean menu = true;
        do {
            System.out.println("Bienvenido");
            System.out.println("1. Iniciar sesion" + System.lineSeparator() + "2. Salir" + System.lineSeparator());
            int accion = read.nextInt();
            switch (accion) {
                case 1 -> {
                    System.out.println("1. Ya tienes cuenta?"+ System.lineSeparator() + "2. Crear cuenta" + System.lineSeparator());
                    int loginIn = read.nextInt();
                    switch (loginIn) {
                        case 1 -> {
                            System.out.println("Ingrese su numero de cuenta:");
                            numeroCuenta = read.nextInt();
                            read.nextLine();
                            if (!account.BuscarUsuario(numeroCuenta)) {
                                System.out.println("Esta cuenta no existe");
                                break;
                            }
                            if (!account.VeficarActiviad(numeroCuenta)) {
                                System.out.println("Esta cuenta fue desactivada");
                                break;
                            }

                            // se comprueba el pin
                            boolean auth = ques.Autentificacion(numeroCuenta, read, account);
                            if (!auth) { // si la autentificacion dio false cerrara
                                break;
                            }
                            menu = ques.MenuDelCajero(numeroCuenta, read); // ejecuta todo el bucle del programa solo con el numero de cuenta
                            break; // en caso de que retorne true volvera al inicio del programa
                        }
                        case 2 -> {
                            System.out.println("Ingrese un usuario");
                            read.nextLine();
                            String userTag = read.nextLine();
                            if (account.confirmarUser(userTag)) {
                                System.out.println("Este user ya esta vinculado a una cuenta");
                                break;
                            }
                            String userPin = ques.SolicitarPin(read);
                            double saldo_inicial = ques.SolicitarSaldo(read);

                            // se crea la cuenta en la base de datos y se obtiene el ultimo para tener el id activo
                            numeroCuenta = account.CreateNewAccount(userTag, userPin, saldo_inicial);
                            menu = ques.MenuDelCajero(numeroCuenta, read);
                            break;
                        }
                    }
                    break;
                }
                case 2 -> {
                    menu = false;
                }
            }
        } while (menu);
        read.close();
    }
}