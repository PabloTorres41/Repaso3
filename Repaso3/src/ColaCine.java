import java.util.*;

public class ColaCine {
    public static final int CAPACIDAD = 17;
    public static final float PRECIO = 5f;

    // Historial en orden de registro
    private final Queue<Comprar> cola = new LinkedList<>();

    // Control de cédulas únicas (int)
    private final Set<Integer> cedulasUsadas = new HashSet<>();

    // Contadores por película
    // Claves válidas: "PIRATAS", "NARUTO", "ANTMAN"
    private final Map<String, Integer> vendidas = new HashMap<>();
    private final Map<String, Float>   recaudado = new HashMap<>();

    public ColaCine() {
        for (String p : Arrays.asList("PIRATAS", "NARUTO", "ANTMAN")) {
            vendidas.put(p, 0);
            recaudado.put(p, 0f);
        }
    }

    // ---------- VALIDACIONES ----------
    public boolean cedulasYaRegistradas(int cedula) {
        return cedulasUsadas.contains(cedula);
    }

    // Disponibles por película = CAPACIDAD - vendidas(pelicula)
    public int disponibles(String pelicula) {
        int v = vendidas.getOrDefault(pelicula, 0);
        return CAPACIDAD - v;
    }

    // ---------- OPERACIONES ----------
    // Registra la compra y actualiza solo la película correspondiente
    public void encolarCompra(Comprar c) {
        cola.add(c);
        cedulasUsadas.add(c.getCedula());

        String peli = c.getPelicula();
        vendidas.put(peli, vendidas.get(peli) + c.getEntradas());
        recaudado.put(peli, recaudado.get(peli) + c.getTotal());
    }

    // ---------- GETTERS PARA LA UI ----------
    public int getVendidas(String pelicula) {
        return vendidas.getOrDefault(pelicula, 0);
    }

    public float getTotal(String pelicula) {
        return recaudado.getOrDefault(pelicula, 0f);
    }

    @Override
    public String toString() {
        if (cola.isEmpty()) return "(sin compras registradas)";
        StringBuilder sb = new StringBuilder("=== Lista de Compras ===\n");
        for (Comprar c : cola) {
            sb.append(c.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
