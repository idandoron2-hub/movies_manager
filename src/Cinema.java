public class Cinema
{
    private String name;
    private Movie[] movies = new Movie[10];
    private Screening[] screenings = new Screening[20];

    public boolean addMovie(Movie movie)
    {
        if (movie == null)
            return false;

        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] == null) {
                movies[i] = movie;
                return true;
            }
        }
        return false;
    }

    public Movie findMovie(String title)
    {
        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] != null && this.movies[i].getTitle().equalsIgnoreCase(title))
                return this.movies[i];
        }
        return null;
    }

    public void printMovies()
    {
        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] != null)
                System.out.println(this.movies[i].toString() + "\n\n\n ----------------------");
        }
    }

    public void printMovies(String genre)
    {
        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] != null && this.movies[i].getGenre().equalsIgnoreCase(genre))
                System.out.println(this.movies[i].toString() + "\n\n\n ----------------------");
        }
    }

    public double getAverageDuration()
    {
        int sum = 0;
        int count = 0;
        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] != null) {
                sum += this.movies[i].getDuration();
                count++;
            }
        }
        if (count == 0)
            return 0;
        return (double) sum / count;
    }

    // ---------- החלק החדש ----------

    public boolean addScreening(Screening screening)
    {
        if (screening == null)
            return false;

        // הקרנה שכבר קיימת (אותו מזהה)
        if (findScreening(screening.getId()) != null)
            return false;

        // הסרט של ההקרנה חייב להימצא במערך הסרטים (השוואת הפניות)
        boolean movieExists = false;
        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] != null && this.movies[i] == screening.getMovie()) {
                movieExists = true;
                break;
            }
        }
        if (!movieExists)
            return false;

        for (int i = 0; i < this.screenings.length; i++)
        {
            if (this.screenings[i] == null) {
                this.screenings[i] = screening;
                return true;
            }
        }
        return false; // אין מקום פנוי
    }

    public Screening findScreening(int id)
    {
        for (int i = 0; i < this.screenings.length; i++)
        {
            if (this.screenings[i] != null && this.screenings[i].getId() == id)
                return this.screenings[i];
        }
        return null;
    }

    public void printScreenings()
    {
        for (int i = 0; i < this.screenings.length; i++)
        {
            if (this.screenings[i] != null)
                System.out.println(this.screenings[i].toString());
        }
    }

    public void printScreenings(Movie movie)
    {
        if (movie == null)
            return;

        for (int i = 0; i < this.screenings.length; i++)
        {
            if (this.screenings[i] != null && this.screenings[i].getMovie() == movie)
                System.out.println(this.screenings[i].toString());
        }
    }

    public boolean removeMovie(int id)
    {
        for (int i = 0; i < this.movies.length; i++)
        {
            if (this.movies[i] != null && this.movies[i].getId() == id)
            {
                Movie removed = this.movies[i];
                this.movies[i] = null;

                // הסרת ההקרנות של הסרט
                for (int j = 0; j < this.screenings.length; j++)
                {
                    if (this.screenings[j] != null && this.screenings[j].getMovie() == removed)
                        this.screenings[j] = null;
                }
                return true;
            }
        }
        return false;
    }
}