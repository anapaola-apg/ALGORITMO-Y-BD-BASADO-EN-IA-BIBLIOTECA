package sistemagestionbiblioteca;

// Actividad 7: Arbol Binario de Decision basado en IA Basica
// Evalua perfil del lector (area, enfoque/nivel y disponibilidad) para clasificar y recomendar libros
public class ArbolRecomendacion {

    private static class NodoDecision {
        String idNodo;
        String preguntaOCriterio;
        boolean esHoja;
        int seccionObjetivo;       // 0: Ciencias, 1: Literatura, 2: Historia, 3: Tecnologia
        String palabraClave;
        boolean requiereDisponible;
        String etiquetaDecision;
        NodoDecision izquierda;    // Rama SI (true)
        NodoDecision derecha;      // Rama NO (false)

        public NodoDecision(String idNodo, String preguntaOCriterio) {
            this.idNodo = idNodo;
            this.preguntaOCriterio = preguntaOCriterio;
            this.esHoja = false;
        }

        public NodoDecision(String idNodo, int seccionObjetivo, String palabraClave,
                            boolean requiereDisponible, String etiquetaDecision) {
            this.idNodo = idNodo;
            this.esHoja = true;
            this.seccionObjetivo = seccionObjetivo;
            this.palabraClave = palabraClave;
            this.requiereDisponible = requiereDisponible;
            this.etiquetaDecision = etiquetaDecision;
        }
    }

    private NodoDecision raiz;

    public ArbolRecomendacion() {
        construirArbolDecision();
    }

    private void construirArbolDecision() {
        raiz = new NodoDecision("N1-RAIZ", "El usuario busca un area Tecnica o Cientifica?");

        NodoDecision n2Tecnico = new NodoDecision("N2-IZQ", "Su interes es Programacion, Algoritmos o IA?");
        NodoDecision n2Humanidades = new NodoDecision("N2-DER", "Su interes es Literatura Narrativa?");

        raiz.izquierda = n2Tecnico;
        raiz.derecha = n2Humanidades;

        NodoDecision n3Tec = new NodoDecision("N3-TEC", "Requiere disponibilidad inmediata en sala?");
        NodoDecision n3Cie = new NodoDecision("N3-CIE", "Requiere disponibilidad inmediata en sala?");
        NodoDecision n3Lit = new NodoDecision("N3-LIT", "Requiere disponibilidad inmediata en sala?");
        NodoDecision n3His = new NodoDecision("N3-HIS", "Requiere disponibilidad inmediata en sala?");

        n2Tecnico.izquierda = n3Tec;
        n2Tecnico.derecha = n3Cie;
        n2Humanidades.izquierda = n3Lit;
        n2Humanidades.derecha = n3His;

        n3Tec.izquierda = new NodoDecision("H1", 3, "tecnologia", true,
                "Seccion 3 (Tecnologia) - Ejemplar disponible para prestamo inmediato");
        n3Tec.derecha = new NodoDecision("H2", 3, "tecnologia", false,
                "Seccion 3 (Tecnologia) - Catalogo completo (incluye prestados para reserva)");

        n3Cie.izquierda = new NodoDecision("H3", 0, "ciencias", true,
                "Seccion 0 (Ciencias) - Ejemplar cientifico disponible");
        n3Cie.derecha = new NodoDecision("H4", 0, "ciencias", false,
                "Seccion 0 (Ciencias) - Catalogo cientifico general");

        n3Lit.izquierda = new NodoDecision("H5", 1, "literatura", true,
                "Seccion 1 (Literatura) - Obra literaria disponible");
        n3Lit.derecha = new NodoDecision("H6", 1, "literatura", false,
                "Seccion 1 (Literatura) - Obra literaria (disponible o para reserva)");

        n3His.izquierda = new NodoDecision("H7", 2, "historia", true,
                "Seccion 2 (Historia) - Texto historico disponible");
        n3His.derecha = new NodoDecision("H8", 2, "historia", false,
                "Seccion 2 (Historia) - Texto historico general");
    }

    public void mostrarEstructuraArbol() {
        System.out.println("\n--- ESTRUCTURA DEL ARBOL DE DECISION (IA BASICA) ---");
        imprimirNodo(raiz, 0, "RAIZ");
    }

    private void imprimirNodo(NodoDecision nodo, int nivel, String rama) {
        if (nodo == null) {
            return;
        }
        String sangria = crearSangria(nivel);
        if (nodo.esHoja) {
            System.out.println(sangria + "[" + rama + "] (" + nodo.idNodo + ") -> DECISION: " + nodo.etiquetaDecision);
        } else {
            System.out.println(sangria + "[" + rama + "] (" + nodo.idNodo + ") " + nodo.preguntaOCriterio);
            imprimirNodo(nodo.izquierda, nivel + 1, "SI");
            imprimirNodo(nodo.derecha, nivel + 1, "NO");
        }
    }

    private String crearSangria(int nivel) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nivel; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }

    public Libro evaluarYRecomendar(CatalogoVector catalogo, String areaPreferencia,
                                    String temaEspecifico, boolean soloDisponibles,
                                    GrafoBiblioteca grafo) {
        System.out.println("\n--- EJECUCION DE INFERENCIA EN ARBOL DE DECISION ---");
        System.out.println("Entrada -> Area: '" + areaPreferencia + "' | Tema: '" + temaEspecifico
                + "' | Solo disponibles: " + soloDisponibles);

        if (catalogo == null || catalogo.libros == null || catalogo.cantidad <= 0) {
            System.out.println("Error: El catalogo esta vacio.");
            return null;
        }

        String areaNorm = normalizar(areaPreferencia);
        String temaNorm = normalizar(temaEspecifico);

        boolean esTecnicoOCientifico = areaNorm.contains("tec")
                || areaNorm.contains("cie")
                || areaNorm.contains("ingenier")
                || areaNorm.contains("comput")
                || temaNorm.contains("java")
                || temaNorm.contains("alg")
                || tienePalabra(temaNorm, "ia")
                || temaNorm.contains("inteligencia")
                || temaNorm.contains("tiempo")
                || temaNorm.contains("especies");

        NodoDecision actual = raiz;
        System.out.println("Paso 1 [" + actual.idNodo + "] " + actual.preguntaOCriterio
                + " -> " + (esTecnicoOCientifico ? "SI" : "NO"));
        actual = esTecnicoOCientifico ? actual.izquierda : actual.derecha;

        boolean ramaIzquierdaNivel2;
        if (esTecnicoOCientifico) {
            ramaIzquierdaNivel2 = areaNorm.contains("tec")
                    || temaNorm.contains("java")
                    || temaNorm.contains("alg")
                    || tienePalabra(temaNorm, "ia")
                    || temaNorm.contains("estruct")
                    || temaNorm.contains("program");
        } else {
            ramaIzquierdaNivel2 = areaNorm.contains("lit")
                    || temaNorm.contains("novela")
                    || temaNorm.contains("soledad")
                    || temaNorm.contains("perros")
                    || temaNorm.contains("marquez")
                    || temaNorm.contains("llosa");
        }

        System.out.println("Paso 2 [" + actual.idNodo + "] " + actual.preguntaOCriterio
                + " -> " + (ramaIzquierdaNivel2 ? "SI" : "NO"));
        actual = ramaIzquierdaNivel2 ? actual.izquierda : actual.derecha;

        System.out.println("Paso 3 [" + actual.idNodo + "] " + actual.preguntaOCriterio
                + " -> " + (soloDisponibles ? "SI" : "NO"));
        actual = soloDisponibles ? actual.izquierda : actual.derecha;

        System.out.println("Decision alcanzada [" + actual.idNodo + "]: " + actual.etiquetaDecision);

        Libro recomendado = buscarMejorLibro(catalogo, actual.seccionObjetivo, temaNorm, actual.requiereDisponible);

        if (recomendado == null) {
            System.out.println("Aviso: No hubo coincidencia directa en la seccion principal. Buscando alternativa en el catalogo...");
            recomendado = buscarAlternativa(catalogo, temaNorm, actual.requiereDisponible);
        }

        if (recomendado != null) {
            System.out.print("Libro recomendado -> ");
            recomendado.mostrar();

            if (recomendado.disponible) {
                System.out.println("Accion sugerida   -> Disponible para prestamo inmediato.");
            } else {
                System.out.println("Accion sugerida   -> Ejemplar prestado. Registrar en ColaReservas (FIFO).");
            }

            if (grafo != null) {
                String nombreSeccion = convertirSeccionANombre(recomendado.seccion);
                grafo.mostrarRutaParaLibro(
                        recomendado.codigo,
                        recomendado.titulo,
                        nombreSeccion,
                        recomendado.estante
                );
            }
        } else {
            System.out.println("No se encontro un libro que cumpla con las restricciones actuales.");
        }

        return recomendado;
    }

    public void listarRecomendacionesPorCategoria(CatalogoVector catalogo, String categoria) {
        System.out.println("\n--- RECOMENDACIONES RELACIONADAS (" + categoria + ") ---");
        String catNorm = normalizar(categoria);
        int encontrados = 0;

        for (int i = 0; i < catalogo.cantidad; i++) {
            Libro l = catalogo.libros[i];
            if (l != null && normalizar(l.categoria).contains(catNorm)) {
                l.mostrar();
                encontrados++;
            }
        }

        if (encontrados == 0) {
            System.out.println("No se encontraron libros en la categoria indicada.");
        }
    }

    private Libro buscarMejorLibro(CatalogoVector catalogo, int seccionObjetivo,
                                   String temaNorm, boolean soloDisponibles) {
        if (!temaNorm.isEmpty()) {
            for (int i = 0; i < catalogo.cantidad; i++) {
                Libro l = catalogo.libros[i];
                if (l != null && l.seccion == seccionObjetivo) {
                    boolean coincideTema = normalizar(l.titulo).contains(temaNorm)
                            || normalizar(l.autor).contains(temaNorm)
                            || normalizar(l.categoria).contains(temaNorm);
                    if (coincideTema && (!soloDisponibles || l.disponible)) {
                        return l;
                    }
                }
            }
        }

        for (int i = 0; i < catalogo.cantidad; i++) {
            Libro l = catalogo.libros[i];
            if (l != null && l.seccion == seccionObjetivo) {
                if (!soloDisponibles || l.disponible) {
                    return l;
                }
            }
        }

        return null;
    }

    private Libro buscarAlternativa(CatalogoVector catalogo, String temaNorm, boolean soloDisponibles) {
        for (int i = 0; i < catalogo.cantidad; i++) {
            Libro l = catalogo.libros[i];
            if (l != null && (!soloDisponibles || l.disponible) && !temaNorm.isEmpty()
                    && (normalizar(l.titulo).contains(temaNorm)
                    || normalizar(l.autor).contains(temaNorm)
                    || normalizar(l.categoria).contains(temaNorm))) {
                return l;
            }
        }
        for (int i = 0; i < catalogo.cantidad; i++) {
            Libro l = catalogo.libros[i];
            if (l != null && (!soloDisponibles || l.disponible)) {
                return l;
            }
        }
        return null;
    }

    private String convertirSeccionANombre(int seccion) {
        switch (seccion) {
            case 0:
                return "Ciencias";
            case 1:
                return "Literatura";
            case 2:
                return "Historia";
            case 3:
                return "Tecnologia";
            default:
                return "Recepcion";
        }
    }

    // Coincide solo con la palabra completa: "ia" ya no coincide con "historia".
    private boolean tienePalabra(String texto, String palabra) {
        for (String parte : texto.split(" ")) {
            if (parte.equals(palabra)) {
                return true;
            }
        }
        return false;
    }

    private String normalizar(String texto) {
        return (texto == null) ? "" : texto.trim().toLowerCase();
    }
}