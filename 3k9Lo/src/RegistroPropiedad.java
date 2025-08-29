import lombok.Builder;
import lombok.Data;
import java.util.*;

@Data
@Builder



public class RegistroPropiedad {
    private int idRegistro;
    private String nombreRegistro;
    @Builder.Default
    private List<Escritura> escrituras = new ArrayList<>();
    private static int nextNumeroEscritura = 0; //contador para ir numerando las escrituras



    public void registrarLote(Lote lote,String fechaEscritura){
        nextNumeroEscritura = nextNumeroEscritura + 1;
        System.out.println(nextNumeroEscritura);
        Escritura escritura = new Escritura( nextNumeroEscritura, lote,this, fechaEscritura);
        escrituras.add(escritura);
        System.out.println("Lote registrado en " + nombreRegistro + ", con Escritura número:" + nextNumeroEscritura);
    }

    public void construirEdificio (Lote lote, Edificio edificio){
if (lote.isConstruible()){
    lote.setEdificioConstruido(edificio);
    System.out.println("Edificio " + edificio.getNombre() + " construido en el lote " + lote.getIdPadron());   }
else {
    System.out.println("No se puede construir en el lote " + lote.getIdPadron() + " porque ya tiene une dificio.");
}
    }

    public List<Escritura> getEscrituras(){
        System.out.println( "estoy en escrituras");
        System.out.println( escrituras );
        return escrituras;
    }
}
