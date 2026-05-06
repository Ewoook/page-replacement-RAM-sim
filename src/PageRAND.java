import java.util.List;
import java.util.Random;

public class PageRAND extends PageReplacer{

    private Random rand;

    public PageRAND(List<Integer> referenceString, int numFrames)
    {
        super(referenceString, numFrames);
        this.rand = new Random();
    }

    @Override
    protected void replacePage(int newPage, int currentIndex)
    {

       int randIndex = rand.nextInt(frames.size());
       frames.remove(randIndex);
       frames.add(randIndex, newPage);

    }

}
