package pooBase.clases.ejemploClases.ejemploUno;

import java.time.LocalDate;

public class Libro {
    private String autor;
    private String nombreLibro;
    private LocalDate añoPublicacion;
    private LocalDate añoActual;

    public Libro(String autor, LocalDate añoPublicacion, String nombreLibro) {
        this.autor = autor;
        if (añoPublicacion == null) {
            añoActual = LocalDate.now();
            this.añoPublicacion = añoActual;
        }else
            this.añoPublicacion = añoPublicacion;
        this.nombreLibro = nombreLibro;
    }

    public void mostrarLibro(){
        System.out.println("El libro "+nombreLibro+
                "\nDel autor "+autor+
                "\nCon año de publicaion "+añoPublicacion);
    }




}
