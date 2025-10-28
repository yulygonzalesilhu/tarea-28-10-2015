package TareaEncapsulamiento;

public class AtletaMain {
    public static void main(String[] args) {
        Atleta atleta1 = new Atleta("Juana","Futbol",23, 69,1.78, 5);
        Atleta atleta2 = new Atleta("Maria","Futsal",29, 79,1.68, 2);
        Atleta atleta3 = new Atleta("Juana","Baloncesto",24, 69,1.78, 3);
        Atleta atleta4 = new Atleta("Juana","voley",33, 79,1.78, 4);
        Atleta atleta5 = new Atleta("Juana","Atletismo",23, 67,1.78, 5);


        System.out.println(atleta1.getMedallas());
        System.out.println(atleta2.calcularImc());
        System.out.println(atleta3.esAtletaDestacado());
        System.out.println(atleta4.esJoven());
        System.out.println(atleta5.getDeporte());



    }


}
