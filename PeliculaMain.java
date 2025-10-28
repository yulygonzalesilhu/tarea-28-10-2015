package TareaEncapsulamiento;

public class PeliculaMain {
    public static void main(String[] args) {
        Pelicula pelicula1 = new Pelicula("Harry Poter","juan mendosa", 10,2012,"ficcion",4);
        Pelicula pelicula2 = new Pelicula("Avantar","Maria fernandini", 10,2012,"ficcion",1);
        Pelicula pelicula3 = new Pelicula("Vanpiros","Juan carlos", 10,2012,"ficcion",2);
        Pelicula pelicula4 = new Pelicula("Crepusculo","Maria eduarda", 10,2012,"novela",0);
        Pelicula pelicula5 = new Pelicula("Raton peres","luisa fere", 10,2012,"ficcion",3);

        System.out.println(pelicula1.esReciente());
        System.out.println(pelicula3.calcularDuracionHoras());
        System.out.println(pelicula2.esPeliculaLarga());






    }

}




