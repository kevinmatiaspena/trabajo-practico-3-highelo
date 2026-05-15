package com.example.highelo.universidad.trabajopractico3.config;

import com.example.highelo.universidad.trabajopractico3.model.Album;
import com.example.highelo.universidad.trabajopractico3.model.Artista;
import com.example.highelo.universidad.trabajopractico3.model.Cancion;
import com.example.highelo.universidad.trabajopractico3.model.Genero;
import com.example.highelo.universidad.trabajopractico3.model.Productora;
import com.example.highelo.universidad.trabajopractico3.services.CatalogoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatos(CatalogoService catalogoService) {
        return args -> {
            Productora sony = new Productora("Sony Music");
            Productora universal = new Productora("Universal Music");

            Artista coldplay = new Artista("Coldplay", sony);
            Artista adele = new Artista("Adele", sony);
            Artista daftPunk = new Artista("Daft Punk", universal);
            Artista miles = new Artista("Miles Davis", universal);

            Album ghostStories = new Album("Ghost Stories", coldplay, sony, LocalDate.of(2014, 5, 16));
            Album twentyFive = new Album("25", adele, sony, LocalDate.of(2015, 11, 20));
            Album randomAccess = new Album("Random Access Memories", daftPunk, universal, LocalDate.of(2013, 5, 17));
            Album kindOfBlue = new Album("Kind of Blue", miles, universal, LocalDate.of(1959, 8, 17));

            Cancion c1 = new Cancion("A Sky Full of Stars", coldplay, ghostStories, sony, Genero.ROCK, 268, 4.7, LocalDate.of(2014, 5, 2));
            Cancion c2 = new Cancion("Magic", coldplay, ghostStories, sony, Genero.ROCK, 285, 4.5, LocalDate.of(2014, 3, 3));
            Cancion c3 = new Cancion("Hello", adele, twentyFive, sony, Genero.POP, 295, 4.9, LocalDate.of(2015, 10, 23));
            Cancion c4 = new Cancion("Send My Love", adele, twentyFive, sony, Genero.POP, 223, 4.3, LocalDate.of(2015, 11, 20));
            Cancion c5 = new Cancion("Get Lucky", daftPunk, randomAccess, universal, Genero.ELECTRONICA, 369, 4.8, LocalDate.of(2013, 4, 19));
            Cancion c6 = new Cancion("Instant Crush", daftPunk, randomAccess, universal, Genero.ELECTRONICA, 337, 4.6, LocalDate.of(2013, 11, 22));
            Cancion c7 = new Cancion("So What", miles, kindOfBlue, universal, Genero.JAZZ, 545, 4.9, LocalDate.of(1959, 8, 17));
            Cancion c8 = new Cancion("Freddie Freeloader", miles, kindOfBlue, universal, Genero.JAZZ, 589, 4.7, LocalDate.of(1959, 8, 17));
            Cancion c9 = new Cancion("Adventure of a Lifetime", coldplay, ghostStories, sony, Genero.POP, 263, 4.2, LocalDate.of(2015, 11, 6));
            Cancion c10 = new Cancion("Easy On Me", adele, twentyFive, sony, Genero.POP, 224, 4.6, LocalDate.of(2021, 10, 15));
            Cancion c11 = new Cancion("Blue in Green", miles, kindOfBlue, universal, Genero.JAZZ, 337, 4.8, LocalDate.of(1959, 8, 17));
            Cancion c12 = new Cancion("New Waves", daftPunk, randomAccess, universal, Genero.ELECTRONICA, 180, 4.2, LocalDate.of(2024, 8, 1));

            for (int i = 0; i < 1500; i++) c3.reproducir();
            for (int i = 0; i < 1200; i++) c5.reproducir();
            for (int i = 0; i < 900; i++) c2.reproducir();
            for (int i = 0; i < 300; i++) c12.reproducir();
            for (int i = 0; i < 450; i++) c1.reproducir();
            for (int i = 0; i < 700; i++) c7.reproducir();

            sony.agregarArtista(coldplay);
            sony.agregarArtista(adele);
            universal.agregarArtista(daftPunk);
            universal.agregarArtista(miles);

            coldplay.agregarAlbum(ghostStories);
            adele.agregarAlbum(twentyFive);
            daftPunk.agregarAlbum(randomAccess);
            miles.agregarAlbum(kindOfBlue);

            ghostStories.agregarCancion(c1);
            ghostStories.agregarCancion(c2);
            ghostStories.agregarCancion(c9);
            twentyFive.agregarCancion(c3);
            twentyFive.agregarCancion(c4);
            twentyFive.agregarCancion(c10);
            randomAccess.agregarCancion(c5);
            randomAccess.agregarCancion(c6);
            randomAccess.agregarCancion(c12);
            kindOfBlue.agregarCancion(c7);
            kindOfBlue.agregarCancion(c8);
            kindOfBlue.agregarCancion(c11);

            sony.agregarAlbum(ghostStories);
            sony.agregarAlbum(twentyFive);
            universal.agregarAlbum(randomAccess);
            universal.agregarAlbum(kindOfBlue);

            catalogoService.agregarProductora(sony);
            catalogoService.agregarProductora(universal);
            catalogoService.agregarArtista(coldplay);
            catalogoService.agregarArtista(adele);
            catalogoService.agregarArtista(daftPunk);
            catalogoService.agregarArtista(miles);
            catalogoService.agregarAlbum(ghostStories);
            catalogoService.agregarAlbum(twentyFive);
            catalogoService.agregarAlbum(randomAccess);
            catalogoService.agregarAlbum(kindOfBlue);
            catalogoService.agregarCancion(c1);
            catalogoService.agregarCancion(c2);
            catalogoService.agregarCancion(c3);
            catalogoService.agregarCancion(c4);
            catalogoService.agregarCancion(c5);
            catalogoService.agregarCancion(c6);
            catalogoService.agregarCancion(c7);
            catalogoService.agregarCancion(c8);
            catalogoService.agregarCancion(c9);
            catalogoService.agregarCancion(c10);
            catalogoService.agregarCancion(c11);
            catalogoService.agregarCancion(c12);
        };
    }
}
