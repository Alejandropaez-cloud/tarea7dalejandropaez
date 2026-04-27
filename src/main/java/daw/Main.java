package daw;

// Imports de Jackson para procesar JSON
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

// Imports estándar de Java
import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) throws Exception {

        // ObjectMapper es la clase de Jackson que permite leer/escribir JSON
        ObjectMapper mapper = new ObjectMapper();

        // ============================================================
        // 1. LEER EL JSON Y CARGAR EN UNA LISTA DE OBJETOS POJO
        // ============================================================
        // Lee el archivo JSON y lo convierte en una List<Precipitacion>
        // Cada objeto Precipitacion representa un registro del JSON
        List<Precipitacion> lista = mapper.readValue(
                new File("precipitacionesBadajoz.json"),  // Archivo JSON de entrada
                new TypeReference<List<Precipitacion>>() {} // Indica que queremos una lista
        );

        // Mostrar todos los registros por consola
        System.out.println("=== LISTA DE REGISTROS ===");
        lista.forEach(System.out::println);

        // ============================================================
        // 2. CREAR UN MAPA: nombre estación -> precipitación
        // ============================================================
        // Un Map es como un diccionario: clave -> valor
        // Aquí guardamos: nombre de estación (String) -> precipitación (Double)
        System.out.println("\n=== MAPA ESTACION -> PRECIPITACION ===");
        Map<String, Double> mapa = new HashMap<>(); // HashMap es implementación de Map
        
        // Recorremos cada objeto Precipitacion de la lista
        for (Precipitacion p : lista) {
            // put() añade o actualiza una entrada en el Map
            // Clave: nombre de la estación meteorológica
            // Valor: cantidad de precipitación
            mapa.put(p.getEstacionMeteorologica(), p.getPrecipitacion());
        }
        
        // Mostramos el contenido del Map
        mapa.forEach((estacion, precip) ->
                System.out.println(estacion + " -> " + precip + " mm"));

        // ============================================================
        // 3. GUARDAR EL MAPA EN UN FICHERO JSON
        // ============================================================
        // Escribimos el Map en un nuevo archivo JSON con formato bonito
        mapper.writerWithDefaultPrettyPrinter() // PrettyPrinter = formato indentado
              .writeValue(new File("resultado.json"), mapa); // Guarda en resultado.json
        System.out.println("\nFichero resultado.json generado correctamente.");

        // ============================================================
        // 4. API STREAM: estación con mayor precipitación
        // ============================================================
        // La API Stream permite procesar colecciones de forma funcional
        // .stream() convierte la lista en un flujo de datos
        // .max() encuentra el elemento máximo según un criterio
        // Comparator.comparingDouble() compara según el valor de precipitación
        System.out.println("\n=== ESTACION CON MAYOR PRECIPITACION ===");
        Precipitacion mayor = lista.stream()
                .max(Comparator.comparingDouble(Precipitacion::getPrecipitacion))
                .orElseThrow(); // Si no hay elementos, lanza excepción
        System.out.println(mayor);

        // ============================================================
        // 5. Contar estaciones leídas entre el 10 y 20 de octubre
        // ============================================================
        // .filter() filtra elementos según una condición
        // .count() cuenta cuántos elementos cumplen el filtro
        // La fecha se guarda como List<Integer>: [año, mes, día]
        // get(2) obtiene el día (índice 2 porque empieza en 0)
        System.out.println("\n=== ESTACIONES LEIDAS ENTRE EL 10 Y 20 DE OCTUBRE ===");
        long cantidad = lista.stream()
                .filter(p -> {
                    int dia = p.getFecha().get(2); // índice 2 = día (0=año, 1=mes, 2=día)
                    return dia >= 10 && dia <= 20; // Filtramos solo días entre 10 y 20
                })
                .count();
        System.out.println("Número de estaciones: " + cantidad);

        // ============================================================
        // 6. Media de precipitaciones entre el 10 y 20 de octubre
        // ============================================================
        // .mapToDouble() transforma cada elemento en un double
        // .average() calcula la media de todos los valores
        // OptionalDouble puede estar vacío si no hay datos
        System.out.println("\n=== MEDIA DE PRECIPITACIONES ENTRE EL 10 Y 20 DE OCTUBRE ===");
        OptionalDouble media = lista.stream()
                .filter(p -> {
                    int dia = p.getFecha().get(2);
                    return dia >= 10 && dia <= 20;
                })
                .mapToDouble(Precipitacion::getPrecipitacion) // Extrae solo la precipitación
                .average(); // Calcula la media
        System.out.println("Media: " + media.orElse(0) + " mm"); // orElse(0) si no hay datos
    }
}