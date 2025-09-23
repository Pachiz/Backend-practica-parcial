package org.isi.frc.dba.consecionaria.entidades;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.criteria.CriteriaBuilder.In;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="fabricantes", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"nombre"})
})

public class Fabricante {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)private Integer id;
    @Column(nullable=false) private String nombre; 

    //constructor de conveniencia si lo sacas del CSV
    public Fabricante(String nombre) {
        this.nombre = nombre;
    }

}
