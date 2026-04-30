import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;          // Importación explícita de List
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ProcesamientoDatosGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextArea areaTexto;
    private JButton botonMostrar;

    public ProcesamientoDatosGUI() {
        setTitle("Procesamiento de Datos con Lambdas y Collectors");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Arial", Font.PLAIN, 14));
        areaTexto.setBackground(new Color(240, 248, 255));

        botonMostrar = new JButton("Mostrar resultados");

        add(new JScrollPane(areaTexto), BorderLayout.CENTER);
        add(botonMostrar, BorderLayout.SOUTH);

        botonMostrar.addActionListener(e -> mostrarResultados());
    }

    private void mostrarResultados() {
        Map<String, Integer> estudiantes = new HashMap<>();
        estudiantes.put("JORDANY", 99);
        estudiantes.put("JOSUE", 70);
        estudiantes.put("KIKO", 95);
        estudiantes.put("CRISTIAN", 60);

        // Lambda para filtrar aprobados
        List<String> aprobados = estudiantes.entrySet().stream()
                .filter(est -> est.getValue() >= 70)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        // Collector personalizado para promedio
        Collector<Integer, AverageAccumulator, Double> promedioCollector =
            Collector.of(
                AverageAccumulator::new,
                AverageAccumulator::addNota,
                AverageAccumulator::combinar,
                AverageAccumulator::getPromedio
            );

        double promedio = estudiantes.values().stream().collect(promedioCollector);

        // Mostrar resultados
        StringBuilder texto = new StringBuilder();
        texto.append("=== PROCESAMIENTO DE DATOS ===\n\n");
        texto.append("Estudiantes aprobados:\n");
        aprobados.forEach(n -> texto.append("- ").append(n).append("\n"));
        texto.append("\nPromedio general: ").append(String.format("%.2f", promedio)).append("\n");
        texto.append("\n(Usando Lambdas JORDANY 100599903)");

        areaTexto.setText(texto.toString());
    }

    public static void main(String[] args) {
        ProcesamientoDatosGUI ventana = new ProcesamientoDatosGUI();
        ventana.setVisible(true);
    }
}

class AverageAccumulator {
    private int suma = 0;
    private int cantidad = 0;

    public void addNota(int nota) {
        suma += nota;
        cantidad++;
    }

    public AverageAccumulator combinar(AverageAccumulator otro) {
        this.suma += otro.suma;
        this.cantidad += otro.cantidad;
        return this;
    }

    public double getPromedio() {
        return cantidad == 0 ? 0 : (double) suma / cantidad;
    }
}
