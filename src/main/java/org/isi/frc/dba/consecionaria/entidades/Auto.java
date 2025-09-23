package org.isi.frc.dba.consecionaria.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "fabricante")
@Entity
@Table(name="autos", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"numeroChasis"}),
    @UniqueConstraint(columnNames = {"numeroMotor"}),
    @UniqueConstraint(columnNames = {"patente"})
})

public class Auto {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false)
    private String marca;

    @Column(nullable=false)
    private String modelo;

    @Column(nullable=false)
    private String version;

    @Column(nullable = false)
    private String anioMomdelo;

    @Column(nullable = false)
    private String numeroChasis;

    @Column(nullable = false)
    private String numeroMotor;

    @Column(nullable = false)
    private String patente;

    //Relación: Auto -> Fabricante (muchos autos de un fabricante)
    @ManyToOne(optional = false)
    @JoinColumn(name="fabricante_id", nullable = false)
    private Fabricante fabricante;

    //Constructores de conveniente si lo sacas del CSV
    public Auto(String marca, String modelo, String version, 
                String anioMomdelo, String numeroChasis, 
                String numeroMotor, String patente, Fabricante fabricante) {
        this.marca = marca;
        this.modelo = modelo;
        this.version = version;
        this.anioMomdelo = anioMomdelo;
        this.numeroChasis = numeroChasis;
        this.numeroMotor = numeroMotor;
        this.patente = patente;
        this.fabricante = fabricante;
    }
}
