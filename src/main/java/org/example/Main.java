package org.example;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        //spotify
        //Necesitamos registrar N canciones en la base de datos de Spotify
        //Cada cancion debe tener:
        //ID, NOMBRE, ARTISTA, DURACIÓN, GENERO, AÑO DE LANZAMIENTO y CLASIFICACION DE EDAD

        //Necesidades: intentar no pasarme de 50 linea de codigo

        Scanner pedirDato = new Scanner(System.in);
        ArrayList<HashMap<String,Object>>canciones=new ArrayList<>();

        String decision="entrar";

        while(!decision.equals("salir")){

            System.out.print("Digita salir si quieres salir o de lo contrario digita cualquier cosa apra continuar: ");
            decision=pedirDato.nextLine();
            System.out.println("Digitaste" + decision);

            if (decision.equals("salir")){
                break;
            }else {

                HashMap<String, Object> cancion = new HashMap<>();

                //Cargando el direccionario
                System.out.print("Digita el Nombre de la canción: ");
                cancion.put("Nombre", pedirDato.nextLine());

                System.out.print("Digita el Artista de la canción: ");
                cancion.put("Artista", pedirDato.nextLine());

                System.out.print("Digita el Genero de la canción: ");
                cancion.put("Genero", pedirDato.nextLine());

                System.out.print("Digita el año de lanzamiento de la canción: ");
                cancion.put("Añodelanzamiento", pedirDato.nextLine());

                System.out.print("Digita la clasificación de edad de la canción: ");
                cancion.put("ClasificacióndeEdad", pedirDato.nextLine());

                System.out.print("Digita el ID de la canción: ");
                cancion.put("ID", pedirDato.nextInt());

                System.out.print("Digita la Duración de la canción en minutos: ");
                cancion.put("Duración", pedirDato.nextDouble());
                pedirDato.nextLine();

                //Cargando la lista
                canciones.add(cancion);
                System.out.println("cancion agregada a la lista con exito exitoso 👌");
                //Mostrando la lista
                System.out.println(canciones);
            }
        }

    }
}