/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clinicatec;

import java.math.BigDecimal;

/**
 *
 * @author juanh
 */
abstract class Dispositivo {
    private String codigoRef;
    private String marca;
    private BigDecimal costoRevisonBase;

    public Dispositivo(String codigoRef, String marca, BigDecimal costoRevisonBase) {
        this.codigoRef = codigoRef;
        this.marca = marca;
        this.costoRevisonBase = costoRevisonBase;
    }

    /**
     * @return the codigoRef
     */
    public String getCodigoRef() {
        return codigoRef;
    }

    /**
     * @param codigoRef the codigoRef to set
     */
    public void setCodigoRef(String codigoRef) {
        this.codigoRef = codigoRef;
    }

    /**
     * @return the marca
     */
    public String getMarca() {
        return marca;
    }

    /**
     * @param marca the marca to set
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * @return the costoRevisonBase
     */
    public BigDecimal getCostoRevisonBase() {
        return costoRevisonBase;
    }

    /**
     * @param costoRevisonBase the costoRevisonBase to set
     */
    public void setCostoRevisonBase(BigDecimal costoRevisonBase) {
       if(( costoRevisonBase.compareTo(new BigDecimal("50"))==-1)){
            System.out.println("El valor no es aceptado");
        }else{
        this.costoRevisonBase = costoRevisonBase;
       }
    }
    
    public abstract BigDecimal calcularCostoTotal();
    
}
