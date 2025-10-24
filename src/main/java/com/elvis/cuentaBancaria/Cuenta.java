package com.elvis.cuentaBancaria;
/*
* author: Ing. Elvis Pachacama
* Fecha y versión: 23/10/2025 Versión:1.0
* Descripción: Iplementamos una clase cuenta que va
* a tener los siguientes atributos: saldo tipo flotante
* se inicia en 0, número de consignaciones tipo
* entero, número de retiros tipo entero, tasa anual
* tipo flotante*/

public class Cuenta {
    // Atributo saldo
    protected float saldo;
    // Atributo número de depositos
    protected int numeroDepositos=0;
    //Atributo número de Retiros
    protected int numeroRetiro=0;
    //Atributo tasa anual
    protected float tasaAnual;
    //Atributo comisión Mensual
    protected float comisionMensual=0;
    /*
    * Constructor de la clase Cuenta
    * @param saldo Parámetro que define el saldo la cuenta
    * @param tasaAnual Paraámetro que define la tasa anual de in
    * interes de la cuenta
    * */
    public Cuenta(float saldo, float tasaAnual){
        this.saldo=saldo;
        this.tasaAnual=tasaAnual;
    }
    /*
    * El método depositar recibe una cantidad de
    * a depositar y
    * actualiza el saldo
    * @param catidad Parámetro que deposita el usuario
    * */
    public void depositar(float cantidad){
        //Actualizar el saldo
        saldo = cantidad + saldo;
        // Actualizo el número de depositos
        numeroDepositos=numeroDepositos + 1;
    }
    /*
    * El método
    * @param cantidad
    * */
    public void retirar(float cantidad){
        //actualizo el saldo
        float nuevoSaldo = saldo- cantidad;
        //Hago una condición para verificar el saldo
        //de la cuenta
        if (nuevoSaldo>=0) {
            //Actualizo el saldo
            saldo = saldo -cantidad;
            //Sumamos el número de retiro
            numeroRetiro=numeroRetiro+1;
        }else{
            System.out.println("EL monto a retirar es mayor a saldo actual");
        }
    }

    /*
    * Método para el interes anual
    * */

    public void calcularInteres(){
        //Tasa mensual
        float tasaMensual = tasaAnual/12;
        //Interes Mensual
        float interesMensual = saldo*(tasaMensual/100);
        //Actualizamos el saldo
        saldo = saldo+interesMensual;

    }
    /*

    * Método par genrerar el extracto
    *
    */
    public void extraxtoMensual(){
        saldo = saldo -comisionMensual;
        calcularInteres();
    }

}
