import java.util.List;

public class PageOPT extends PageReplacer{

    public PageOPT(List<Integer> referenceString, int numFrames)
    {
        super(referenceString, numFrames);
    }

    @Override
    protected void replacePage(int newPage, int currentIndex)
    {
        int farthestIndex = -1;
        int frameToReplace = -1;

        for(int i = 0; i < frames.size(); i++)
        {
             int currentFramePage = frames.get(i);
             int nextUseTime = Integer.MAX_VALUE;

             for(int j = currentIndex+1; j < referenceString.size();j++)
             {
                if(referenceString.get(j).equals(currentFramePage))
                {
                    nextUseTime = j;
                    break;
                }

             }

             if(nextUseTime > farthestIndex)
             {
                 farthestIndex = nextUseTime;
                 frameToReplace = i;
             }
        }

        frames.remove(frameToReplace);
        frames.add(newPage);
    }




}
