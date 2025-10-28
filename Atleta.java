package TareaEncapsulamiento;

public class Atleta {

    private String nombre;
    private String deporte;
    private int edad;
    private  double peso;
    private  double altura;
    private  int medallas;
    // el constructor

    public Atleta (String nombre, String deporte, int edad, double peso, double altura, int medallas) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.medallas = medallas;
    }
    //metodos

    public double calcularImc(){
        double Imc= peso/ (altura* altura);
        return Imc;
    }
    public String esJoven() {
        if (edad > 25){ ;
            return "el atleta es joven";
        }else {
            return "el atleta no es joven";
        }
    }

    public void agregarMedallas(int cantidad ){
        medallas += cantidad;

    }

    public String esAtletaDestacado() {
        if (medallas > 5) {
            return "el atleta es destacado";
        } else {
            return "el atleta aún no es destacado";
        }
    }

    public void MostrarInfo(){
        System.out.println(" El atleta se llama " +nombre+ "tiene años" +edad+ "su peso es " + peso+ " y su talla " +altura+ " cuenta con " +medallas);
    }

    //GUETTER Y SETTER


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getMedallas() {
        return medallas;
    }

    public void setMedallas(int medallas) {
        this.medallas = medallas;

    }

    // toString

    @Override
    public String toString() {
        return "AtletaMain{" +
                "nombre='" + nombre + '\'' +
                ", deporte='" + deporte + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", altura=" + altura +
                ", medallas=" + medallas +
                '}';
    }
}
