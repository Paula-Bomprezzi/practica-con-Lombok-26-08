import lombok.*;
import lombok.EqualsAndHashCode;
import lombok.ToString;
@Data
@Builder

@ToString(exclude = "registro")
@EqualsAndHashCode(exclude = "registro")

public class Escritura {
    private int numeroEscritura;
    private Lote lote; //idLote
    private RegistroPropiedad registro; //IdRegistro
    private String fechaEscritura;
//idLote + idRegistro es la clave primaria de la Escritura
}
