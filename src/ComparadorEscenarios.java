public class ComparadorEscenarios {

    // TODO 3: Ejecutar bubble.ordenar(datos) e insertion.ordenar(datos) e imprimir en dos lineas
    // nombres, resultado, comparaciones y movimientos de cada algoritmo.
    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        MetricasOrdenamiento mBubble = bubble.ordenar(datos);
        MetricasOrdenamiento mInsertion = insertion.ordenar(datos);

        System.out.println("[" + nombreEscenario + "] BubbleSortOptimizado -> resultado=" + mBubble.resumenDatos()
                + ", comparaciones=" + mBubble.getComparaciones()
                + ", movimientos=" + mBubble.getMovimientos());
        System.out.println("[" + nombreEscenario + "] InsertionSort        -> resultado=" + mInsertion.resumenDatos()
                + ", comparaciones=" + mInsertion.getComparaciones()
                + ", movimientos=" + mInsertion.getMovimientos());
    }
}
