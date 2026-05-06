import java.util.List;

public class PageFIFO extends PageReplacer{

    public PageFIFO(List<Integer> referenceString, int numFrames)
    {
        super(referenceString, numFrames);
    }

    @Override
    protected void replacePage(int newPage, int currentIndex)
    {
        frames.remove(0);
        frames.add(newPage);
    }

}
