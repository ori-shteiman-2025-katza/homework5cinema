public class Cinema {
    private Movie[] movies = new Movie[10];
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
}
