package com.Tiare_Canceco.Peliculas_y_Directores.Controlador;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class ControladorPeliculas {
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();
        
    public ControladorPeliculas() {
	    listaPeliculas.put("Winnie the Pooh", "Don Hall");	
	    listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	    listaPeliculas.put("Tarzán", "Kevin Lima");		
	    listaPeliculas.put("Mulán", "Barry Cook");
	    listaPeliculas.put("Oliver", "Kevin Lima");	
	    listaPeliculas.put("Big Hero 6", "Don Hall");	
    }

    // Obtener todas las peliculas
    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas(){
        String peliculas = "";
        for (String pelicula : listaPeliculas.keySet()) {
            String director = listaPeliculas.get(pelicula);
            peliculas += pelicula + " " + director + "<br>";
        }

        return peliculas;
    }

    // Obtener pelicula por nombre
    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculas(@PathVariable String nombre){
        for (String pelicula : listaPeliculas.keySet()) {
            if(pelicula.equalsIgnoreCase(nombre)){
                String director =listaPeliculas.get(pelicula);
                return "Pelicula: " + pelicula + ", Director: " + director;
            }
        }
        return "La pelicula no se encuentra en nuestra lista.";
    }

    // Obtener peliculas por director
    @GetMapping("/peliculas/directores/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre){
        String peliculasDelDirector = "";
        for (String pelicula : listaPeliculas.keySet()) {
            String director = listaPeliculas.get(pelicula);
            if(director.equalsIgnoreCase(nombre)){
                peliculasDelDirector += "Pelicula: " + pelicula + "<br>";
            }
        }

        if(peliculasDelDirector.equals("")){
            return "El director no se encuentra en nuestra lista.";
        }

        return peliculasDelDirector;
    }

}
