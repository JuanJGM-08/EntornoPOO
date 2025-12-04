package test.java.test;

import modelo.Audifono;
import modelo.Libro;
import modelo.PerfilVideojuego;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

public class test {
    public static void main(String[] args) {

        System.out.println("=== PRUEBAS DE FUNCIONAMIENTO ===");


        System.out.println("\n--- Probando Audifono ---");

        Audifono a1 = new Audifono();
        Audifono a2 = new Audifono(
                "Sony",
                "Blanco",
                299.99,
                85,
                true,
                LocalDate.of(2023, 5, 20),
                new BigDecimal("0.25")
        );

        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\n--- Probando Libro ---");

        Libro l1 = new Libro();
        Libro l2 = new Libro(
                "El Principito",
                "Saint-Exupéry",
                120,
                "Salamandra",
                1943,
                new BigDecimal("35.5")
        );

        System.out.println(l1);
        System.out.println(l2);


        System.out.println("\n--- Probando PerfilVideoJuego ---");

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

        System.out.println("\n=== FIN DE PRUEBAS ===");
    }
}
