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
            Productora magenta = new Productora("Magenta Discos");
            Productora dbn = new Productora("DBN");

            Artista damasGratis = new Artista("Damas Gratis", magenta);
            Artista malaFama = new Artista("Mala Fama", magenta);
            Artista pibesChorros = new Artista("Pibes Chorros", dbn);
            Artista rafaga = new Artista("Rafaga", dbn);

            Album paraLosPibes = new Album("Para los Pibes", damasGratis, magenta, LocalDate.of(2000, 7, 15));
            Album ritmosUrbanos = new Album("Ritmos Urbanos", malaFama, magenta, LocalDate.of(2001, 4, 5));
            Album llegaronLosPibes = new Album("Llegaron los Pibes Chorros", pibesChorros, dbn, LocalDate.of(2002, 8, 20));
            Album unaCerveza = new Album("Una Cerveza", rafaga, dbn, LocalDate.of(1996, 9, 12));

            Cancion c1 = new Cancion("No Te Creas Tan Importante", damasGratis, paraLosPibes, magenta, Genero.CUMBIA, 221, 4.8, LocalDate.of(2000, 7, 15));
            Cancion c2 = new Cancion("Se Te Ve la Tanga", damasGratis, paraLosPibes, magenta, Genero.CUMBIA, 213, 4.7, LocalDate.of(2000, 7, 15));
            Cancion c3 = new Cancion("La Marca de la Gorra", malaFama, ritmosUrbanos, magenta, Genero.CUMBIA, 205, 4.5, LocalDate.of(2001, 4, 5));
            Cancion c4 = new Cancion("Soy Mala Fama", malaFama, ritmosUrbanos, magenta, Genero.CUMBIA, 212, 4.3, LocalDate.of(2001, 4, 5));
            Cancion c5 = new Cancion("Que Calor", pibesChorros, llegaronLosPibes, dbn, Genero.CUMBIA, 230, 4.6, LocalDate.of(2002, 8, 20));
            Cancion c6 = new Cancion("Duraznito", pibesChorros, llegaronLosPibes, dbn, Genero.CUMBIA, 225, 4.4, LocalDate.of(2002, 8, 20));
            Cancion c7 = new Cancion("Una Cerveza", rafaga, unaCerveza, dbn, Genero.CUMBIA, 236, 4.9, LocalDate.of(1996, 9, 12));
            Cancion c8 = new Cancion("Mentirosa", rafaga, unaCerveza, dbn, Genero.CUMBIA, 241, 4.8, LocalDate.of(1996, 9, 12));
            Cancion c9 = new Cancion("Laura", damasGratis, paraLosPibes, magenta, Genero.CUMBIA, 226, 4.2, LocalDate.of(2001, 2, 14));
            Cancion c10 = new Cancion("El Amor Es Asi", malaFama, ritmosUrbanos, magenta, Genero.CUMBIA, 219, 4.1, LocalDate.of(2003, 3, 18));
            Cancion c11 = new Cancion("Sentimiento Villero", pibesChorros, llegaronLosPibes, dbn, Genero.CUMBIA, 228, 4.5, LocalDate.of(2002, 8, 20));
            Cancion c12 = new Cancion("No Te Vayas", rafaga, unaCerveza, dbn, Genero.CUMBIA, 215, 4.2, LocalDate.of(2024, 8, 1));

            for (int i = 0; i < 1500; i++) c3.reproducir();
            for (int i = 0; i < 1200; i++) c5.reproducir();
            for (int i = 0; i < 900; i++) c2.reproducir();
            for (int i = 0; i < 300; i++) c12.reproducir();
            for (int i = 0; i < 450; i++) c1.reproducir();
            for (int i = 0; i < 700; i++) c7.reproducir();

            magenta.agregarArtista(damasGratis);
            magenta.agregarArtista(malaFama);
            dbn.agregarArtista(pibesChorros);
            dbn.agregarArtista(rafaga);

            damasGratis.agregarAlbum(paraLosPibes);
            malaFama.agregarAlbum(ritmosUrbanos);
            pibesChorros.agregarAlbum(llegaronLosPibes);
            rafaga.agregarAlbum(unaCerveza);

            paraLosPibes.agregarCancion(c1);
            paraLosPibes.agregarCancion(c2);
            paraLosPibes.agregarCancion(c9);
            ritmosUrbanos.agregarCancion(c3);
            ritmosUrbanos.agregarCancion(c4);
            ritmosUrbanos.agregarCancion(c10);
            llegaronLosPibes.agregarCancion(c5);
            llegaronLosPibes.agregarCancion(c6);
            llegaronLosPibes.agregarCancion(c11);
            unaCerveza.agregarCancion(c7);
            unaCerveza.agregarCancion(c8);
            unaCerveza.agregarCancion(c12);

            magenta.agregarAlbum(paraLosPibes);
            magenta.agregarAlbum(ritmosUrbanos);
            dbn.agregarAlbum(llegaronLosPibes);
            dbn.agregarAlbum(unaCerveza);

            catalogoService.agregarProductora(magenta);
            catalogoService.agregarProductora(dbn);
            catalogoService.agregarArtista(damasGratis);
            catalogoService.agregarArtista(malaFama);
            catalogoService.agregarArtista(pibesChorros);
            catalogoService.agregarArtista(rafaga);
            catalogoService.agregarAlbum(paraLosPibes);
            catalogoService.agregarAlbum(ritmosUrbanos);
            catalogoService.agregarAlbum(llegaronLosPibes);
            catalogoService.agregarAlbum(unaCerveza);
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
