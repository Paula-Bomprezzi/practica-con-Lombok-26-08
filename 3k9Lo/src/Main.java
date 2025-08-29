public class Main {
    public static void main(String[] args) {
System.out.println("3K9");

        RegistroPropiedad registro1 = RegistroPropiedad.builder()
                .idRegistro(1)
                .nombreRegistro("Capital Mendoza")
                .build();

        Lote lote1 = Lote.builder()
                .idPadron(123)
                .domicilio("Suipacha 239")
                .superficie(100)
                .build();

        registro1.registrarLote(lote1, "02/08/2025");


        Edificio edificio1 = Edificio.builder()
                .idEdificio(1)
                .nombre("presidente")
                .superficieConstruida(50)
                .build();

        registro1.construirEdificio(lote1, edificio1);


        Lote lote2 = Lote.builder()
                .idPadron(22)
                .domicilio("Rodriguez 45")
                .superficie(100)
                .build();

        Edificio edificio2 = Edificio.builder()
                .idEdificio(22)
                .nombre("presidente 2")
                .superficieConstruida(75)
                .build();

        registro1.construirEdificio(lote2, edificio2);

            //Visualizar listado de escrituras
            System.out.println("Escrituras del registro: "); for(Escritura escritura : registro1.getEscrituras()){ System.out.println(escritura); }


        }
    }
