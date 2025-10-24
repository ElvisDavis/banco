package com.elvis.cuentaBancaria;

/*
* Author: Elvis Pachacama
* Fecha: 23/10/2025
* Descripción: Esta clase denominada CuentaCorriente modela una cuenta bancaria que es una
* subclase de Cuenta. Tiene un nuevo atributo: sobregiro
* */


public class CuentaCorriente extends Cuenta{
    float sobregiro;
    /*
    * Constructor de la clase CuentaCorriente
    * @param saldo Parámetro que define el saldo de la cuenta coriente
    * @param tasa Parámetro que define la tasa anual de interes de la cuenta corriente
    * */
    public CuentaCorriente(float saldo, float tasa){
        super(saldo, tasa);
        sobregiro=0;
    }
    public void retira(float cantidad){
        float resultado = saldo - cantidad;
        if (resultado<=0){
            sobregiro = sobregiro-resultado;
            saldo = 0;
        }else{
            super.retirar(cantidad);
        }
    }

    public void depositar(float cantidad){
        float residuo = sobregiro-cantidad;
        if(sobregiro>0){
            if (residuo>0){
                sobregiro=0;
                saldo = residuo;
            }else{
                sobregiro=-residuo;
                saldo=0;
            }

        }else{
           super.depositar(cantidad);
        }
    }

    public void imprimir(){
        System.out.println("saldo: $" + saldo);
        System.out.println("Cargo mensual: $" +comisionMensual);
        System.out.println("Número de transacciones : " +(numeroDepositos+numeroRetiro));
        System.out.println("valor de sobregiros = $" + sobregiro);
        System.out.println();
    }
}
