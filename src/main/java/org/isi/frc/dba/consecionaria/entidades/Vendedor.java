package org.isi.frc.dba.consecionaria.entidades;

import java.math.BigDecimal;

import jakarta.annotation.Generated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="vendedores")

public class Vendedor {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false, unique = true)
    private String nombre;

    /**
     * Porcentaje de comisión 0.05 = 5%
     * Usamos BigDecimal para evitar problemas de precisión
     */

    @Column(precision = 7, scale = 4)
    private BigDecimal comision;

    //constructor de conveniencia si lo sacas del CSV
    public Vendedor(String nombre, BigDecimal comision) {
        this.nombre = nombre;
        this.comision = comision;
    }


}
