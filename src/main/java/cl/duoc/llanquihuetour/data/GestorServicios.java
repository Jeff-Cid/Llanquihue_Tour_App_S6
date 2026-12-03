package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.ExcursionCultural;
import cl.duoc.llanquihuetour.model.PaseoLacustre;
import cl.duoc.llanquihuetour.model.RutaGastronomica;

public class GestorServicios {

    private RutaGastronomica ruta1, ruta2;
    private PaseoLacustre paseo1, paseo2;
    private ExcursionCultural excursion1, excursion2;

    public void crearServiciosDePrueba() {
        ruta1 = new RutaGastronomica("Sabores del Sur", 4, 5);
        ruta2 = new RutaGastronomica("Ruta del Kuchen", 3, 3);

        paseo1 = new PaseoLacustre("Paseo Lago Llanquihue", 2, "Catamarán");
        paseo2 = new PaseoLacustre("Atardecer en el lago", 3, "Lancha");

        excursion1 = new ExcursionCultural("Herencia Alemana", 5, "Museo Colonial Alemán");
        excursion2 = new ExcursionCultural("Historia de Frutillar", 4, "Casco histórico de Frutillar");
    }

    public RutaGastronomica getRuta1() { return ruta1; }
    public RutaGastronomica getRuta2() { return ruta2; }
    public PaseoLacustre getPaseo1() { return paseo1; }
    public PaseoLacustre getPaseo2() { return paseo2; }
    public ExcursionCultural getExcursion1() { return excursion1; }
    public ExcursionCultural getExcursion2() { return excursion2; }
}

