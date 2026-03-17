package nombre;

public class apellido {
    private String Nombre,Apellido;

    public apellido (String Nombre, String Apellido){
        this.Nombre=Nombre;
        this.Apellido = Apellido;
    }

    public void nombrar (){
        System.out.println("mi nombre es " + Nombre + " y mi apellido es " + Apellido);
    }
}
