
import java.awt.geom.Point2D;

public class App {
    public static void main(String[] args) throws Exception {

        int pesetas = 0;
        System.out.print("Introduzca la cantidad de pesetas que quiere convertir: ");
        pesetas = Integer.parseInt(System.console().readLine());
        System.out.printf("%d pesetas son %.2f euros", pesetas, (pesetas*0.00601f));
    }
}