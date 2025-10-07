
package ec.edu.espoch.sistemasolar;

public class Planetas {
    //atributos

    public String nombre;
    public int cantidadDeSatelites;
    public double masa;
    public double volumen;
    public double diametro;
    public double distanciaDeSol;
    public TipoPlaneta tipoPlaneta;

     //metodos
    public void impriPlanets() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Satelites: " + cantidadDeSatelites);
        System.out.println("Masa: " + masa);
        System.out.println("Volumen : " + volumen);
        System.out.println("Diametro : " + diametro);
        System.out.println("Distancia media al Sol: " + distanciaDeSol);
        System.out.println("Tipo de planeta: " + tipoPlaneta);
    }

    // Calcular la densidad del planeta
    public double calDensiPlanet() {
        return masa / volumen;
    }

    // Determinar si el planeta es exterior (usando solo if y else)
    public boolean exte() {
        double distancia = 149597870;
        double limiteInferior = 2.1 * distancia;
        double limiteSuperior = 3.4 * distancia;
        boolean exte;

        if (distancia >= limiteInferior && distancia <= limiteSuperior) 
        {
            exte = true;
        }
        else {
            exte = false;
        }
        return exte;

    }

    // Imprimir densidad, también si es exterior
    public void impInfoPlanet() {
        System.out.println("Densidad del planeta: " + calDensiPlanet());

        if (exte() == true) {
            System.out.println("El planeta es EXTERIOR al sistema solar.");
        } else {
            System.out.println("El planeta es INTERIOR al sistema solar.");
        }
    }
}