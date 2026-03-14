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
public class Tablet extends Dispositivo {
    private BigDecimal pulgadasPantalla;

    public Tablet(BigDecimal pulgadasPantalla, String codigoRef, String marca, BigDecimal costoRevisonBase) {
        super(codigoRef, marca, costoRevisonBase);
        this.pulgadasPantalla = pulgadasPantalla;
    }

    /**
     * @return the pulgadasPantalla
     */
    public BigDecimal getPulgadasPantalla() {
        return pulgadasPantalla;
    }

    /**
     * @param pulgadasPantalla the pulgadasPantalla to set
     */
    public void setPulgadasPantalla(BigDecimal pulgadasPantalla) {
        this.pulgadasPantalla = pulgadasPantalla;
    }

    @Override
    public BigDecimal calcularCostoTotal() {
        BigDecimal costo=BigDecimal.ZERO;
        costo=getCostoRevisonBase().subtract(new BigDecimal(25));
        return costo;    
    }
    
    
    
}
