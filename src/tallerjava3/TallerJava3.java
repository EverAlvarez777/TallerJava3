/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerjava3;

import javax.print.DocFlavor;
import javax.swing.JOptionPane;

/**
 *
 * @author UIS
 */
public class TallerJava3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Ejercicio4();
    }

    public static void Ejercicio1() {
        /*1. Escriba un programa que muestre un menú ofreciendo las siguientes opciones.
        *1- Saludar
        *2- Despedirse
        *3- Salir
         */
        while (true) {
            int opcion = 0;
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog("Menu:"
                        + "\n 1- Saludar"
                        + "\n 2- Despedirse"
                        + "\n 3- Salir"
                        + "\n Digite una opcion (1-3): "));
                if (opcion != 1 && opcion != 2 && opcion != 3) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido del menu.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, "¡Hola a Todos!");
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "¡Adios a Todos!");
                    break;
            }
            if (opcion == 3) {
                break;
            }
        }
    }

    public static void Ejercicio2() {
        /*
        2. Programa que muestre un menú ofreciendo las siguientes opciones.
1. Calcular área del cuadrado
2. Calcular área del  círculo
3. Calcular área del  triángulo.
4. Calcular área del rectángulo.
5. Salir.
         */
        while (true) {
            int opcion = 0;
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog("Menu:"
                        + "\n 1. Calcular área del cuadrado"
                        + "\n 2. Calcular área del  círculo"
                        + "\n 3. Calcular área del  triángulo"
                        + "\n 4. Calcular área del rectángulo"
                        + "\n 5. Salir."
                        + "\n Digite una opcion (1-5): "));
                if (opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4 && opcion != 5) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            switch (opcion) {
                case 1:
                    double lado = 0;
                    while (true) {
                        try {
                            lado = Double.parseDouble(JOptionPane.showInputDialog("Digite la longitud de uno de sus lados (cm): "));

                            if (lado < 0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una longitud valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una longitud valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    double areaCuadrado = Math.pow(lado, 2);
                    areaCuadrado = Math.round(areaCuadrado * 100.0) / 100.0;
                    JOptionPane.showMessageDialog(null, "El area del cuadrado es: " + areaCuadrado + " cm^2");
                    break;
                case 2:
                    double radio = 0;
                    while (true) {
                        try {
                            radio = Double.parseDouble(JOptionPane.showInputDialog("Digite la longitud del radio (cm): "));
                            if (radio < 0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una longitud valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una longitud valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    double areaCirculo = Math.PI * (Math.pow(radio, 2));
                    areaCirculo = Math.round(areaCirculo * 100.0) / 100.0;
                    JOptionPane.showMessageDialog(null, "El area del circulo es: " + areaCirculo + " cm^2");
                    break;
                case 3:
                    double baseT = 0;
                    double alturaT = 0;
                    while (true) {
                        try {
                            baseT = Double.parseDouble(JOptionPane.showInputDialog("Digite la base del triangulo (cm): "));
                            if (baseT < 0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una longitud valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una longitud valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    while (true) {
                        try {
                            alturaT = Double.parseDouble(JOptionPane.showInputDialog("Digite la altura del triangulo (cm): "));
                            if (alturaT < 0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una longitud valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una longitud valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    double areaTriangulo = (baseT * alturaT) / 2;
                    areaTriangulo = Math.round(areaTriangulo * 100.0) / 100.0;
                    JOptionPane.showMessageDialog(null, "El area del triangulo es: " + areaTriangulo + " cm^2");
                    break;
                case 4:
                    double baseR = 0;
                    while (true) {
                        try {
                            baseR = Double.parseDouble(JOptionPane.showInputDialog("Digite la base del rectangulo (cm): "));
                            if (baseR < 0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una longitud valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una longitud valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    double alturaR = 0;
                    while (true) {
                        try {
                            alturaR = Double.parseDouble(JOptionPane.showInputDialog("Digite la altura del rectangulo (cm): "));
                            if (alturaR < 0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una longitud valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una longitud valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    double areaRectangulo = baseR * alturaR;
                    areaRectangulo = Math.round(areaRectangulo * 100.0) / 100.0;
                    JOptionPane.showMessageDialog(null, "El area del rectangulo es: " + areaRectangulo + " cm^2");
                    break;
                default:
                    break;
            }
            if (opcion == 5) {
                break;
            }

        }

    }

    public static void Ejercicio3() {
        /*
        3.Desarrolle un algoritmo muestre un menú con las siguientes opciones:
        Registrar notas (cada estudiante tiene un nombre y tres notas matemáticas, inglés, español).
        Calcular promedio por materia
        Calcular promedio total del curso.
        Mostrar los estudiantes aprobados y los reprobados.
        salir
         */
        String[] nombres = new String[100];
        double[] notasMat = new double[100];
        double[] notasIng = new double[100];
        double[] notasEsp = new double[100];
        int opcion = 0;
        int contador = 0;
        double promMat = 0;
        double promIng = 0;
        double promEsp = 0;

        double notaMatematicas = 0;
        double notaIngles = 0;
        double notaEspañol = 0;
        while (true) {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog("Menu:"
                        + "\n 1. Registrar notas"
                        + "\n 2. Calcular promedio por materia"
                        + "\n 3. Calcular promedio total del curso"
                        + "\n 4. Mostrar los estudiantes aprobados y los reprobados."
                        + "\n 5. Salir."
                        + "\n Digite una opcion (1-5): "));
                if (opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4 && opcion != 5) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            switch (opcion) {
                case 1:
                    String name = JOptionPane.showInputDialog("Digite su nombre: ");
                    nombres[contador] = name;
                    while (true) {
                        try {
                            notaMatematicas = Double.parseDouble(JOptionPane.showInputDialog("Digite su nota obtenida en Matematicas: "));

                            if (notaMatematicas < 0 || notaMatematicas > 5.0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una nota valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una nota valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    notasMat[contador] = notaMatematicas;
                    while (true) {
                        try {
                            notaIngles = Double.parseDouble(JOptionPane.showInputDialog("Digite su nota obtenida en Ingles: "));
                            if (notaIngles < 0 || notaIngles > 5.0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una nota valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una nota valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    notasIng[contador] = notaIngles;
                    while (true) {
                        try {
                            notaEspañol = Double.parseDouble(JOptionPane.showInputDialog("Digite su nota obtenida en Español: "));
                            if (notaEspañol < 0 || notaEspañol > 5.0) {
                                JOptionPane.showMessageDialog(null, "Ingrese una nota valida", "Error", JOptionPane.ERROR_MESSAGE);
                                continue;
                            }
                            break;

                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese una nota valida.", "Error", JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    notasEsp[contador] = notaEspañol;
                    contador += 1;
                    break;
                case 2:
                    if (contador == 0) {
                        JOptionPane.showMessageDialog(null, "No hay estudiantes registrados.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }

                    double sumaMatematicas = 0;
                    double sumaIngles = 0;
                    double sumaEspañol = 0;
                    for (int i = 0; i < contador; i += 1) {
                        sumaMatematicas += notasMat[i];
                        sumaIngles += notasIng[i];
                        sumaEspañol += notasEsp[i];
                    }
                    promMat = sumaMatematicas / contador;
                    promIng = sumaIngles / contador;
                    promEsp = sumaEspañol / contador;
                    promMat = Math.round(promMat * 100) / 100.0;
                    promIng = Math.round(promIng * 100) / 100.0;
                    promEsp = Math.round(promEsp * 100) / 100.0;
                    JOptionPane.showMessageDialog(null, "Promedio de Matematicas: " + promMat
                            + "\nPromedio de Ingles: " + promIng
                            + "\nPromedio de ESpañol: " + promEsp);
                    break;
                case 3:
                    if (contador == 0) {
                        JOptionPane.showMessageDialog(null, "No hay estudiantes registrados.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }

                    double promTotal = (promMat + promIng + promEsp) / 3;
                    promTotal = Math.round(promTotal * 100.0) / 100.0;
                    JOptionPane.showMessageDialog(null, "Promedio Total del curso: " + promTotal);
                    break;
                case 4:
                    if (contador == 0) {
                        JOptionPane.showMessageDialog(null, "No hay estudiantes registrados.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }

                    String resultado = "";
                    for (int i = 0; i < contador; i += 1) {
                        double promEstudiante = (notasMat[i] + notasIng[i] + notasEsp[i]) / 3;
                        if (promEstudiante >= 3.0) {
                            resultado += nombres[i] + " --> APROBADO\n";
                        } else {
                            resultado += nombres[i] + " --> REPROBADO\n";
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Estado Final:"
                            + "\n" + resultado);
                    break;
            }
            if (opcion == 5) {
                break;
            }
        }
    }

    public static void Ejercicio4() {
        /*
        Realice un algoritmo en el que se creen dos listas. 
        La primera contiene nombres de personas y la segunda contiene los sexos de las personas de la primera lista, codificados como ´f´ (femenino) y ´m´ (masculino). 
        Dichos valores deben ser solicitados al usuario. 
        Obtener a partir de las dos listas otras dos, la primera de los cuales debe contener todos los nombres de los varones y la segunda, el nombre de todas las mujeres.
         */
        int contador = 0;
        String[] nombres = new String[100];
        String[] sexos = new String[100];
        String[] hombres = new String[100];
        String[] mujeres = new String[100];
        int opcion = 0;
        while (true) {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog("Menu:"
                        + "\n 1. Registrar persona"
                        + "\n 2. Mostrar hombres registrados"
                        + "\n 3. Mostrar mujeres registradas"
                        + "\n 4. Salir."
                        + "\n Digite una opcion (1-4): "));
                if (opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            switch (opcion) {
                case 1:
                    String nombre = JOptionPane.showInputDialog("Ingrese su nombre: ");
                    nombres[contador] = nombre;
                    String sexo = "";
                    while (true) {
                        sexo = JOptionPane.showInputDialog("Ingrese su sexo. ('f' si es femenino o 'm' si es masculino): ");
                        if (sexo.equals("m") || sexo.equals("f")) {
                            break;
                        }
                        JOptionPane.showMessageDialog(null, "Sexo inválido. Use 'm' o 'f'.", "Error", JOptionPane.ERROR_MESSAGE);

                    }

                    sexos[contador] = sexo;
                    contador += 1;
                    break;
                case 2:
                    if (contador == 0) {
                        JOptionPane.showMessageDialog(null, "No hay personas registradas.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }
                    String listaHombres = "";
                    for (int i = 0; i < contador; i += 1) {
                        if (sexos[i].equals("m")) {
                            listaHombres += nombres[i] + "\n";
                        }
                    }

                    JOptionPane.showMessageDialog(null, "Hombres registrados:\n" + listaHombres);
                    break;
                case 3:
                    if (contador == 0) {
                        JOptionPane.showMessageDialog(null, "No hay personas registradas.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }
                    String listaMujeres = "";
                    for (int i = 0; i < contador; i += 1) {
                        if (sexos[i].equals("f")) {
                            listaMujeres += nombres[i] + "\n";
                        }
                    }

                    JOptionPane.showMessageDialog(null, "Mujeres registradas:\n" + listaMujeres);
                    break;
            }
            if (opcion==4){
                break;
            }
        }
    }

}
