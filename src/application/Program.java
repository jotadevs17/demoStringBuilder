package application;

import entities.Comment;
import entities.Post;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Program {

    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Comment c1 = new Comment("Have a nice trip!");
        Comment c2 = new Comment("Wow that's awesome!");

        Post p1 = new Post (sdf.parse("21/06/2018 13:05:44"),
                "Traveling to New Zealand", "I'm going to visit this wonderful country!", 12);

        p1.addComment(c1);
        p1.addComment(c2);

        Comment c3 = new Comment("I'm so glad you liked it!");
        Comment c4 = new Comment("I'll be back!");
        Post p2 = new Post (sdf.parse("28/07/2018 23:14:19"),
                "Good night guys", "See you tomorrow", 5);

        p2.addComment(c3);
        p2.addComment(c4);

        System.out.println(p1);
        System.out.println();
        System.out.println(p2);
    }
}
