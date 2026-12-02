public class Main {

    public static void main(String[] args) {

        TarjetaCredito basica = new TarjetaCredito("4000-1111-2222-3333", "Ana Pérez", 100000);
        TarjetaGold gold = new TarjetaGold("5000-1111-2222-3333", "Luis Gómez", 100000);
        TarjetaBlack black = new TarjetaBlack("6000-1111-2222-3333", "Marta Díaz", 100000);

        TarjetaCredito[] tarjetas = {basica, gold, black};

        System.out.println("=== Compras nacionales de $40000 ===");
        for (TarjetaCredito tarjeta : tarjetas) {
            tarjeta.realizarCompra(40000);
        }

        System.out.println("\n=== Compras internacionales de $50000 ===");
        for (TarjetaCredito tarjeta : tarjetas) {
            tarjeta.realizarCompra(50000, true);
        }

        System.out.println("\n=== Compras que exceden el límite ($15000) ===");
        for (TarjetaCredito tarjeta : tarjetas) {
            tarjeta.realizarCompra(15000);
        }

        System.out.println("\n=== Compra que excede incluso la tolerancia ($20000) ===");
        for (TarjetaCredito tarjeta : tarjetas) {
            tarjeta.realizarCompra(20000);
        }

        System.out.println("\n=== Monto inválido ===");
        basica.realizarCompra(-100);

        System.out.println();
        for (TarjetaCredito tarjeta : tarjetas) {
            System.out.println(tarjeta.obtenerEstadoCuenta());
            System.out.println();
        }
    }
}