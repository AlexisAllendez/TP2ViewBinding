package com.ulp.tp2_ViewBinding.ViewModel;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.tp2_ViewBinding.Model.LibroModel;
import com.ulp.tp2_ViewBinding.R;


import java.util.ArrayList;

public class MainActivityViewModel extends AndroidViewModel {
    MutableLiveData<String> muMensaje;
    MutableLiveData<LibroModel> muLibro;
    ArrayList<LibroModel> biblioteca = new ArrayList<>();


    public MainActivityViewModel(@NonNull Application application) {
        super(application);
        cargarLibros();
       
    }

    //Carga los libros
    private void cargarLibros() {
        biblioteca.add(new LibroModel(1, "Sapiens: De animales a dioses", "Yuval Noah Harari", "Historia", 2011, 512,
                "Un recorrido por la historia de la humanidad desde los orígenes hasta la actualidad.", R.drawable.sapiens));

        biblioteca.add(new LibroModel(2, "El hombre en busca de sentido", "Viktor Frankl", "Psicología", 1946, 184,
                "Reflexión sobre la vida a partir de la experiencia en campos de concentración nazis.", R.drawable.el_hombre_en_busca_de_sentido));

        biblioteca.add(new LibroModel(3, "La insoportable levedad del ser", "Milan Kundera", "Filosofía", 1984, 312,
                "Una novela que explora el amor, la libertad y el destino en la Checoslovaquia comunista.", R.drawable.la_insoportable_levedad_del_ser));

        biblioteca.add(new LibroModel(4, "El nombre de la rosa", "Umberto Eco", "Misterio", 1980, 592,
                "Un fraile investiga una serie de muertes misteriosas en una abadía medieval.", R.drawable.elnombredelarosa));

        biblioteca.add(new LibroModel(5, "Cumbres Borrascosas", "Emily Brontë", "Romance gótico", 1847, 416,
                "Una historia de pasiones y venganza en los páramos de Inglaterra.", R.drawable.cumbresborrascosas));

        biblioteca.add(new LibroModel(6, "La carretera", "Cormac McCarthy", "Distopía", 2006, 287,
                "Un padre y su hijo sobreviven en un mundo devastado tras un apocalipsis.", R.drawable.lacarretera));

        biblioteca.add(new LibroModel(7, "El silencio de los corderos", "Thomas Harris", "Thriller", 1988, 352,
                "La agente Clarice Starling busca ayuda del doctor Hannibal Lecter para atrapar a un asesino.", R.drawable.elsilenciodeloscorderos));

        biblioteca.add(new LibroModel(8, "Ensayo sobre la ceguera", "José Saramago", "Ficción", 1995, 368,
                "Una epidemia de ceguera repentina colapsa la sociedad y revela lo peor del ser humano.", R.drawable.ensayosobrelaseguera));

        biblioteca.add(new LibroModel(9, "Rayuela", "Julio Cortázar", "Novela experimental", 1963, 600,
                "Una obra revolucionaria que propone múltiples formas de lectura.", R.drawable.rayuela));

        biblioteca.add(new LibroModel(10, "Rebelión en la granja", "George Orwell", "Sátira política", 1945, 144,
                "Los animales de una granja se rebelan contra sus dueños para crear su propio sistema.", R.drawable.rebelionenlagrnaja));

        biblioteca.add(new LibroModel(11, "It", "Stephen King", "Terror", 1986, 1138,
                "Un grupo de amigos se enfrenta a una entidad maligna que adopta la forma de un payaso.", R.drawable.it));

        biblioteca.add(new LibroModel(12, "El Conde de Montecristo", "Alexandre Dumas", "Aventura", 1844, 1243,
                "La historia de Edmond Dantès y su venganza tras ser encarcelado injustamente.", R.drawable.elcondedemontecristo));

        biblioteca.add(new LibroModel(13, "Las aventuras de Sherlock Holmes", "Arthur Conan Doyle", "Misterio", 1892, 307,
                "Historias del detective más famoso del mundo resolviendo casos imposibles.", R.drawable.lasaventurasdesherlockholmes));

        biblioteca.add(new LibroModel(14, "Moby Dick", "Herman Melville", "Aventura", 1851, 635,
                "La obsesión del capitán Ahab por cazar a la gran ballena blanca.", R.drawable.mobydick));

        biblioteca.add(new LibroModel(15, "Crimen y castigo", "Fiódor Dostoyevski", "Novela psicológica", 1866, 671,
                "Un estudiante comete un asesinato y enfrenta las consecuencias morales y legales.", R.drawable.crimenycastigo));

        biblioteca.add(new LibroModel(16, "El guardián entre el centeno", "J.D. Salinger", "Drama", 1951, 277,
                "La visión cínica y desencantada de un adolescente en Nueva York.", R.drawable.elguardianentreelcenteno));

        biblioteca.add(new LibroModel(17, "Frankenstein", "Mary Shelley", "Ciencia ficción", 1818, 280,
                "Un científico da vida a una criatura que se vuelve incontrolable.", R.drawable.frankestein));

        biblioteca.add(new LibroModel(18, "Los pilares de la Tierra", "Ken Follett", "Histórica", 1989, 1076,
                "La construcción de una catedral en la Edad Media y las intrigas alrededor de ella.", R.drawable.lospilaresdelatierra));

        biblioteca.add(new LibroModel(19, "Meditaciones", "Marco Aurelio", "Filosofía", 180, 256,
                "Reflexiones del emperador romano sobre la vida, el deber y la virtud.", R.drawable.meditaciones));

        biblioteca.add(new LibroModel(20, "El retrato de Dorian Gray", "Oscar Wilde", "Ficción gótica", 1890, 288,
                "La historia de un hombre que no envejece mientras su retrato refleja su corrupción moral.", R.drawable.elretratodedoriangray));
        Log.d("DEBUG_LIBROS", "Cantidad de libros cargados: " + biblioteca.size());
    }


    //Mutables - Getters
    public LiveData<String> getMensaje() {
        if(muMensaje == null)
            muMensaje = new MutableLiveData<>();

        return muMensaje;
    }

    public LiveData<LibroModel> getmLibro() {
        if(muLibro == null)
            muLibro = new MutableLiveData<>();

        return muLibro;
    }

    public void buscarLibro(String libro){
        if(libro == null || libro.trim().isEmpty()){
            muMensaje.setValue("Por favor, ingrese un nombre de libro");
            return;
        }


        String libroBuscado = libro.trim().toLowerCase();
        boolean encontrado = false;


        for(LibroModel libroActual : biblioteca)
        {
            if(libroActual.getTitulo().toLowerCase().contains(libroBuscado)){
                muLibro.setValue(libroActual);
                encontrado = true;
                break;
            }
        }

        if(!encontrado){
            muMensaje.setValue("No se encontraron resultados para: " + libro);
        }

    }

}
