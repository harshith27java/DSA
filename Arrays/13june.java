package Arrays;

public class 13june {
    
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder ans=new StringBuilder();
        HashMap<Character,Integer> mpp=new HashMap<>();
            for(int i=97;i<=122;i++)
            {
                char ch=(char) i;
                mpp.put(ch,weights[i-97]);
            }
        for(int i=0;i<words.length;i++)
        {
            int sum=0;
            
            for(char C:words[i].toCharArray())
            {
            sum+=mpp.get(C);
            }
           char sh=(char)(122-(sum%26));
        ans.append(sh);

        }

        return ans.toString();
    }
}

