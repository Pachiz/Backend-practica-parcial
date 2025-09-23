package org.isi.frc.dba.consecionaria.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;  
import jakarta.persistence.Index;



@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"auto", "vendedor"})
@Entity
@Table(name="ventas",
    indexes = {
        @Index(name= "ventas_fecha", columnList = "fechaVenta"),
        @Index(name = "ventas_ciudad", columnList = "preciociudad")
    }
)

public class Venta {

}
