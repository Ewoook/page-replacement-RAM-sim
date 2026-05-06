import java.util.ArrayList;
import java.util.List;

public abstract class PageReplacer {
    protected List<Integer> referenceString;
    protected int numFrames;

    protected List<Integer> frames;
    protected int pageFaults;

    public PageReplacer(List<Integer> referenceString, int numFrames)
    {
        this.referenceString = new ArrayList<>(referenceString);
        this.numFrames = numFrames;

        this.frames = new ArrayList<>();
        this.pageFaults = 0;
    }

    protected abstract void replacePage(int newPage, int currentIndex);

    protected void pageHit(int page)
    {

    }

    public void runSimulation()
    {
        for(int i = 0; i < referenceString.size(); i++)
        {
            int currentPage = referenceString.get(i);
            if(!frames.contains(currentPage))
            {
                pageFaults++;

                if(frames.size() < numFrames)
                {
                    frames.add(currentPage);
                }
                else
                {
                    replacePage(currentPage, i);
                }
            }
            else
            {
                pageHit(currentPage);
            }

        }
    }

    public int getPageFaults()
    {
        return pageFaults;
    }
}
