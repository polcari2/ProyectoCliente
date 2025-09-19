package pe.edu.upeu.cliente.modelo;
import javafx.beans.property.StringProperty;
import lombok.*;
import pe.edu.upeu.cliente.enums.TipoCliente;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Cliente {
    private StringProperty dni;
    private StringProperty nombre;
    private StringProperty apellidos;
    private TipoCliente tipoCliente;
    private StringProperty gmail;
    private StringProperty ruc;
    private StringProperty direccion;
    private StringProperty telefono;


}
