public class Cinema {
    private Movie[] movies = new Movie[10];
    private Screening[] screenings = new Screening[20];
    private String name;

    public Cinema(String name) {
        this.name = name;
    }

    boolean addMovie(Movie movie) {
        if (movie == null)
            return false;
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] == null) {
                movies[i] = movie;
                return true;
            }
        }
        return false;
    }

    public Movie findMovie(String title) {
        for (Movie movie : movies) {
            if (movie == null)
                return null;
            if (movie.getTitle().equalsIgnoreCase(title))
                return movie;
        }
        return null;
    }

    public void printMovies(){
        for (int i = 0; i < movies.length; i++) {
            Movie movie = movies[i];
            if (movie == null)
                break;
            System.out.println(movie.toString());

        }
    }

    void printMovies(Movie.Genre genre){
        for (int i = 0; i < movies.length; i++) {
            Movie movie = movies[i];
            if (movie == null)
                break;
            if (movie.getGenre() == genre) {
                System.out.println(movie.toString());
            }
        }
    }

    public double getAverageDuration(){
        double sum=0;
        int count=0;
        for (Movie movie : movies) {
            if(movie==null)
                break;
            sum=movie.getDuration();
            count++;
        }
        return (sum/count);
    }
    private boolean hasMovie(Movie movie) {
        for (Movie m : movies) {
            if (m == movie) {
                return true;
            }
        }
        return false;
    }

    public boolean addScreening(Screening screening) {
        if (screening == null || screening.getMovie() == null) {
            return false;
        }
        if (!hasMovie(screening.getMovie())) {
            return false;
        }
        if (findScreening(screening.getId()) != null) {
            return false;
        }
        for (int i = 0; i < screenings.length; i++) {
            if (screenings[i] == null) {
                screenings[i] = screening;
                return true;
            }
        }
        return false;
    }

    public Screening findScreening(int id) {
        for (Screening s : screenings) {
            if (s != null && s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void printScreenings() {
        for (Screening s : screenings) {
            if (s != null) {
                System.out.println(s.toString());
            }
        }
    }

    public void printScreenings(Movie movie) {
        if (movie == null) {
            return;
        }
        for (Screening s : screenings) {
            if (s != null && s.getMovie() == movie) {
                System.out.println(s.toString());
            }
        }
    }

    public boolean removeMovie(int id) {
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null && movies[i].getId() == id) {
                movies[i] = null;
                return true;
            }
        }
        return false;
    }
}

