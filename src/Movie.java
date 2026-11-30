public class Movie {
    private static int counter = 1;

    private final int id;
    private String title;
    private int duration;
    enum Genre {
        ACTION,
        COMEDY,
        DRAMA,
        SCI_FI,
        UNKNOWN
    }
    private Genre genre;

    public Movie(String title, int duration, Genre genre) {
        this.id=counter++;
        this.title = title;
        if(duration<0){
            this.duration = 90;
        }
        else {
            this.duration = duration;
        }
        this.genre = genre;
        counter++;
    }

    public Movie(String title, int duration) {
        this.id=counter++;
        this.title = title;
        if(duration<0){
            this.duration = 90;
        }
        else {
            this.duration = duration;
        }
        this.genre=Genre.UNKNOWN;
    }

    public static int getCounter() {
        return counter;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setDuration(int duration) {
        if(duration>0) {
            this.duration = duration;
        }
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", duration=" + duration +
                ", genre=" + genre +
                '}';
    }
}
