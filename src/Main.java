//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
      Movie m1 = new Movie("spider man 3",150,"action");
      Movie m2 = new Movie("obsession",120,"horror");
      Movie m3 = new Movie("iron man",125,"action");
      Movie m4 = new Movie("free shuli",100,"comedy");

      Cinema c1 = new Cinema();

      c1.addMovie(m1);
      c1.addMovie(m2);
      c1.addMovie(m3);
      c1.addMovie(m4);

      c1.printMovies();
      c1.printMovies("action");
      System.out.println(c1.getAverageDuration());

      Movie m = c1.findMovie("obsession");
      if(m != null)
          System.out.println(m.toString());

      m.setDuration(-90);
      System.out.println(m.toString());

      m1.setDuration(159);

      c1.printMovies(); // הפלט ישתנה בגלל שהמחלקות מצביעות על אותו עצם ולכן השינוי יתבצע גם בסינימה

        Screening s1 = new Screening(m1, "18:00");
        Screening s2 = new Screening(m1, "21:00", 5);
        Screening s3 = new Screening(m2, "20:00", 8);

        System.out.println(c1.addScreening(s1));
        System.out.println(c1.addScreening(s2));
        System.out.println(c1.addScreening(s3));

        System.out.println(s1.reserveSeat(1));
        System.out.println(s1.reserveSeat(1));
        System.out.println(s2.reserveSeat(1));

        System.out.println(s1.reserveSeat(0));
        System.out.println(s1.reserveSeat(11));
        System.out.println(s1.cancelReservation(1));
        System.out.println(s1.cancelReservation(1));
        System.out.println("Available seats in s1: " + s1.getAvailableSeats());

        Screening found = c1.findScreening(s2.getId());
        if (found != null)
        {
            System.out.println(found.toString());
            found.printSeats();
        }

        s1.getMovie().setTitle("spider man: no way home");
        System.out.println(s2.getMovie().getTitle());
        System.out.println(c1.findMovie("spider man: no way home") != null);

        System.out.println(c1.removeMovie(m1.getId()));
        System.out.println(c1.findMovie("spider man: no way home"));
        System.out.println(s1.getMovie().getTitle());
        System.out.println(s2.getMovie().getTitle());
        c1.printScreenings();
    }
}
/* 1. בscreening יש שדה המפנה לעצם movie והיא לא יוצרת אותו לכן סרט אחד יכול להיות בכמה הקרנות*
2. screening יוצרת בעצמה את seat ולכן כלומר כל מושב שנוצר בהקרנה מסוימת שייך לה ולכן הערך בהם יכול להיות זהה אבל האובייקט עצמו שונה/
3. אחרי הסרט סרט מהמערך הוא לא ימחק מאוסף הזבל כי הוא עדיין שמור בעצמו מישהו מצביע אליו
4. final הוא ערך מסוים לכל אובייקט בפני עצמו ואי אפשר לשנותו
ולעומת זאת static הוא ערך עבור כלל המחלקה כלומר לא משויך לאובייקט מסוים וכן אפשר לשנות אותו במקרה הצורך
 */






      





