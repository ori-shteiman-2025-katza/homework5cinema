//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Cinema cinema = new Cinema("hotCinema");
    Movie movie1 = new Movie("spiderMan", 134, Movie.Genre.ACTION);
    Movie movie2 = new Movie("batman", 120, Movie.Genre.DRAMA);
    Movie movie3 = new Movie("lebron", 160, Movie.Genre.COMEDY);
    Movie movie4 = new Movie("oriShteiman", 100, Movie.Genre.ACTION);

    cinema.addMovie(movie1);
    cinema.addMovie(movie2);
    cinema.addMovie(movie3);
    cinema.addMovie(movie4);
    cinema.printMovies(Movie.Genre.COMEDY);
    System.out.println(cinema.getAverageDuration());
    movie1.setDuration(-90);
    System.out.println((movie1.getDuration()));
    cinema.printMovies(Movie.Genre.ACTION);
    movie1.setGenre(Movie.Genre.COMEDY);
    cinema.printMovies(Movie.Genre.ACTION);
    //זה משפיע גם על הסרט השמור בקלונוע כי שניהם מצביעים לאותו אובייקט אז כל שינוי באובייקט משפיע על שניהם
}

