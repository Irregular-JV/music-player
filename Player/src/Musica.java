import java.io.File;

public class Musica {
    private final String name;
    private final float tempo_musica;
    private final String Autor;
    private final File path;

    public Musica(String name, float tempo_musica, String autor, File path) {
        this.name = name;
        this.tempo_musica = tempo_musica;
        this.Autor = autor;
        this.path = path;
    }


    public String getName() {
        return name;
    }

    public String getAutor() {
        return Autor;
    }

    public float getTempo_musica(){
        return tempo_musica;
    }

    public File getPath() {
        return path;
    }
}
