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
public class Computadora extends Dispositivo {
    private Integer memoriaRam;
    
    public Computadora(String codigoRef, String marca, BigDecimal costoRevisonBase) {
        super(codigoRef, marca, costoRevisonBase);
    }

    /**
     * @return the memoriaRam
     */
    public Integer getMemoriaRam() {
        return memoriaRam;
    }

    /**
     * @param memoriaRam the memoriaRam to set
     */
    public void setMemoriaRam(Integer memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    @Override
    public BigDecimal calcularCostoTotal(){
        BigDecimal costo=BigDecimal.ZERO;
        costo=getCostoRevisonBase().add(new BigDecimal(150));
        return costo;
    }

    
    
    
}
