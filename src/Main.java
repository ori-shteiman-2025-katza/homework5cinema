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
    Screening s1 = new Screening(movie1, "18:00");
    Screening s2 = new Screening(movie1, "21:00", 6);
    Screening s3 = new Screening(movie2, "20:30", 8);

    cinema.addScreening(s1);
    cinema.addScreening(s2);
    cinema.addScreening(s3);

    System.out.println(s1.reserveSeat(1));
    System.out.println(s1.reserveSeat(1));
    System.out.println(s2.reserveSeat(1));

    System.out.println(s1.reserveSeat(0));
    System.out.println(s1.reserveSeat(15));
    System.out.println(s1.cancelReservation(1));
    System.out.println(s1.cancelReservation(1));
    System.out.println(s1.getAvailableSeats());

    Screening found = cinema.findScreening(s2.getId());
    if (found != null) {
        System.out.println(found);
        found.printSeats();
    }

    s1.getMovie().setDuration(150);
    System.out.println(s2.getMovie().getDuration());
    System.out.println(cinema.findMovie("spiderMan").getDuration());

    cinema.removeMovie(movie1.getId());
    System.out.println(cinema.findMovie("spiderMan"));
    System.out.println(s1.getMovie().getTitle());
    System.out.println(s2.getMovie().getTitle());

    /*
    1. הקשר בין Screening ל Movie הוא קשר של צבירה. ההקרנה רק שומרת הפניה לאובייקט הסרט ולא יוצרת אותו, ולכן כמה הקרנות יכולות להצביע לאותו סרט בדיוק.
    2. הקשר בין Screening ל-Seat הוא קשר של הכלה. כל הקרנה יוצרת מערך כיסאות חדש ונפרד משלה בבנאי, ולכן כיסא 1 בהקרנה אחת הוא אובייקט שונה לגמרי מכיסא 1 בהקרנה אחרת.
    3. לא, האובייקט לא בהכרח מועמד לפינוי על ידי ה-Garbage Collector כי עדיין קיימות אליו הפניות פעילות גם דרך השדה movie של ההקרנות s1 ו-s2 וגם דרך המשתנה movie1 ב-main.
    4. המונה מוגדר כ-static כדי שיהיה משותף לכל האובייקטים של המחלקה וידע לספור ברצף בין יצירה ליצירה, ולעומת זאת הid מוגדר כ-final כדי שברגע שכל אובייקט מקבל מספר משלו בבנאי אי אפשר יהיה לשנות אותו יותר.
    */
}

