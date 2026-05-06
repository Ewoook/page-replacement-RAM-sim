import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PageGenerator {

    public static List<Integer> generateReferenceString(int sequenceLength, int maxPages)
    {
        List<Integer> references = new ArrayList<>();
        Random rand = new Random();

        int currentBase = rand.nextInt(maxPages);

        for(int i = 0; i < sequenceLength; i++)
        {
             if(rand.nextDouble() < 0.15)
             {
                 currentBase = rand.nextInt(maxPages);
             }

             int offset = rand.nextInt(5) - 2;
             int requestedPage = currentBase + offset;

             requestedPage = Math.abs(requestedPage) % maxPages;
             references.add(requestedPage);
        }

        return references;
    }

}
