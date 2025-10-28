package TareaEncapsulamiento;

public class Pelicula {

    //datos privados
    private String titulo;
    private String director;
    private int duracion;
    private int ano;
    private String genero;
    private int calificaciones;


    //Constructor


    public Pelicula(String titulo, String director, int duracion, int ano, String genero, int calificaciones) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.ano = ano;
        this.genero = genero;
        this.calificaciones = calificaciones;

    }
    //metodos
     public String esReciente(){
        if(ano >= 2020 ){
             return "la pelicula es resiente";
         }else{
             return "la pelicula es antigua";
         }
     }


    public boolean esPeliculaLarga() {
        if (duracion > 150) {
            return true;
        }else{
            return false;
        }

    }
    public double calcularDuracionHoras() {
        return duracion / 60.0;
    }

    public int esBienCalificada() {
        if (calificaciones >= 4) {
            return 1; //bien calificada
        } else {
            return 0;// mal calificada
        }
    }




    //getter y setter

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCalificaciones() {
        return calificaciones;
    }

    public void setCalificaciones(int calificaciones) {
        this.calificaciones = calificaciones;
    }


    //tostring


    @Override
    public String toString() {
        return "PeliculaMain{" +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", duracion=" + duracion +
                ", ano=" + ano +
                ", genero='" + genero + '\'' +
                ", calificaciones=" + calificaciones +
                '}';
    }
}


