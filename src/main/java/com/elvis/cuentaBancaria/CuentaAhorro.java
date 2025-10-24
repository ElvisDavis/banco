package com.elvis.cuentaBancaria;
/*
* Author = Ing. Elvis Pachacama
* Fecha: 23/10/2025
* Descripción Esta clase denominada CuentaAhorros modela una cuenta de ahorros
* que es una subclase de Cuenta. Tiene un nuevo atributo activa*/

public class CuentaAhorro extends Cuenta{
    /*Atributo que identifica si una cuenta está activa, lo esta si su saldo es superior a 10 dolares
    * */
    private boolean activa;
    /*
    * Constructor de la clase Cuenta Ahorros
    * @param saldo Parámetro que defibe el saldo de lacuenta de ahoros
    * @param tas Parámetro que define la tasa anual de interés de la cuenta de ahorro
    * */
    public CuentaAhorro(float saldo, float tasa){
        super(saldo, tasa);
        if(saldo < 10){
            activa=false;
        }
        else
            activa=true;
    }
    /*
    * Método que receibe una cnatidad de dinero a consignar o depositar y actualiza
    * el saldo de la cuenta
    * @param saldo Parámetro que define la cantidad a consignar en una cuenta de ahorros
    *
    */
    public void depositar(float cantidad){
        if (activa){
            super.depositar(cantidad);
        }
    }

    /*
    * Método que recibe una cantidad de dienro a retirar y actualiza el saldo de la cuenta
    * @param saldo Parámetro que define la cantidad a retirar de una cuenta de ahorros
    *
    */
    public void retirar(float cantidad){
        if (activa)
            super.retirar(cantidad);
    }

    /*
    * Mérodo que genra el extracto mensual de una cuenta de ahorros
    *
    */
    public void extractoMensual(){
        if(numeroRetiro>4){
            comisionMensual =numeroRetiro+((numeroRetiro-4)*1);
        }
        super.extraxtoMensual();
        if (saldo<10)
            activa=false;
    }

    /*
    * Método que muestra eb pantalla los datos de una cuenta de ahorros
    *
    */
    public void imprimir(){
        System.out.println("Saldo = $ "+saldo);
        System.out.println("Comisión mensual = $ " +comisionMensual);
        System.out.println("Número de transacciones : " +(numeroDepositos+numeroRetiro));
        System.out.println();
    }
}
