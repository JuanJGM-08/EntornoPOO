package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Audifono a1 = new Audifono();
        Audifono a2 = new Audifono("Sony", "Blanco", 299.99, 85, true,
                LocalDate.of(2023, 5, 20), new BigDecimal("0.25"));

        System.out.println(a1);
        System.out.println(a2);

        Libro l1 = new Libro();
        Libro l2 = new Libro("El Principito", "Saint-Exupéry", 120,
                "Salamandra", 1943, new BigDecimal("35.5"));

        System.out.println(l1);
        System.out.println(l2);

        PerfilVideojuego p1 = new PerfilVideojuego();
        PerfilVideojuego p2 = new PerfilVideojuego(
                "JuanGamer",
                25,
                15000,
                true,
                "Minecraft",
                Arrays.asList("Diamante", "Maestro Constructor")
        );

        System.out.println(p1);
        System.out.println(p2);
    }
}
