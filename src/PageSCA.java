import java.util.ArrayList;
import java.util.List;

public class PageSCA extends PageReplacer{

    private List<Boolean> referenceBits;

    public PageSCA(List<Integer> referenceString, int numFrames)
    {
        super(referenceString, numFrames);
        this.referenceBits = new ArrayList<>();
    }

    @Override
    public void runSimulation()
    {
        for (int i = 0; i < referenceString.size(); i++) {
            int currentPage = referenceString.get(i);

            if (!frames.contains(currentPage)) {
                pageFaults++;
                if (frames.size() < numFrames) {
                    frames.add(currentPage);
                    referenceBits.add(true);
                } else {
                    replacePage(currentPage, i);
                }
            } else {
                pageHit(currentPage);
            }
        }
    }

    @Override
    protected void pageHit(int page)
    {
        int index = frames.indexOf(page);
        referenceBits.set(index, true);
    }

    @Override
    protected void replacePage(int newPage, int currentIndex)
    {
        while(true)
        {
            if(referenceBits.get(0) == true)
            {
                int savedPage = frames.remove(0);
                referenceBits.remove(0);

                frames.add(savedPage);
                referenceBits.add(false);
            }
            else
            {
                frames.remove(0);
                referenceBits.remove(0);
                break;
            }
        }

        frames.add(newPage);
        referenceBits.add(true);
    }
}
