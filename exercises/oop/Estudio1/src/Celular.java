public class Celular {
    String marca;
    int año;

    public Celular() {
        this.marca = "";
        this.año = 2000;
    }

    @Override
    public String toString() {
        return "Celular (marca: " + (marca.isEmpty() ? "sin registrar" : marca) + ", año: " + año + ")";
    }

    public static void main(String[] args) {
        System.out.println(new Celular());
    }
}
