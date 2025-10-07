/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.sistemasolar;

/**
 *
 * @author Nicolas
 */
public class SistemaSolar {

        public static void main(String[] args) {
            // Planeta Uno
            Planetas planetaUno = new Planetas();
            planetaUno.nombre = "Tierra";
            planetaUno.cantidadDeSatelites = 1;
            planetaUno.masa = 5.972e24;
            planetaUno.volumen = 1.08321e12;
            planetaUno.diametro = 12742;
            planetaUno.distanciaDeSol = 149597870; 
            planetaUno.tipoPlaneta = TipoPlaneta.TERRESTRE;

            planetaUno.impriPlanets();
            planetaUno.impInfoPlanet();
            

            // Planeta Dos
            Planetas planetaDos = new Planetas();
            planetaDos.nombre = "Jupiter";
            planetaDos.cantidadDeSatelites = 79;
            planetaDos.masa= 1.898e27;
            planetaDos.volumen = 1.43128e15;
            planetaDos.diametro = 139820;
            planetaDos.distanciaDeSol = 778500000;
            planetaDos.tipoPlaneta = TipoPlaneta.GASEOSO;

            planetaDos.impriPlanets();
            planetaDos.impInfoPlanet();
        }
}