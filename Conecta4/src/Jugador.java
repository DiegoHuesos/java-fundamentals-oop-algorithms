
public class Jugador {
    private String nombre;

    public Jugador(){
    }

    public Jugador(String nombre){
        this.nombre=nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean altaJugador(String nombre, Jugador otro) {
        boolean resp;

        if(!nombre.equalsIgnoreCase(otro.getNombre())) {
            Jugador aux = new Jugador(nombre);
            resp=true;
        }
        else
            resp=false;
        return resp;
    }

    public String bajaJugador(String nombre, Jugador aux) {
        String resp;

        if(nombre.equals(aux.getNombre())) {
            resp=aux.toString();
            aux.setNombre(nombre);
        }
        else
            resp="No existe un Jugador con ese nombre";
        return resp;
    }

    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
        return result;
    }
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Jugador other = (Jugador) obj;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        return true;
    }
    public String toString() {
        StringBuilder sb;
        sb= new StringBuilder();
        sb.append(nombre);
        return sb.toString();
    }

}
