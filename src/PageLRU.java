import java.util.List;

public class PageLRU extends PageReplacer{

    public PageLRU(List<Integer> referenceString, int numFrames)
    {
        super(referenceString, numFrames);
    }

    @Override
    protected void pageHit(int page)
    {
        frames.remove(Integer.valueOf(page));
        frames.add(page);
    }

    @Override
    protected void replacePage(int newPage, int currentIndex)
    {
        frames.remove(0);
        frames.add(newPage);
    }

}
