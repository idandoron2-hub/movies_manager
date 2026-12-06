public class Movie
{
    private String title;
    private final int id;
    private int duration;
    private String genre;
    private static int COUNTER = 0;

    public Movie(String title , int duration , String genre)
    {
        this.title = title;
        if(duration >0)
            this.duration=duration;
        else
            this.duration=90;

       this.genre = genre;

       this.id =COUNTER++;

    }
    public Movie(String title , int duration)
    {
        this(title, duration, "Unknown");
    }
    public int getDuration()
    {
        return this.duration;
    }
    public String getTitle()
    {
        return this.title;
    }
    public String getGenre()
    {
        return this.genre;
    }
    public int getId()
    {
            return this.id;
    }
    public void  setTitle(String title)
    {
      this.title = title;
    }


    public void setDuration(int duration)
    {
        if(duration>0)
          this.duration = duration;
    }

    @Override
    public String toString()
    {
        return "movie : "+this.title +"\nduration : "+this.duration + "\ngenre : "+ this.genre;
    }
}
