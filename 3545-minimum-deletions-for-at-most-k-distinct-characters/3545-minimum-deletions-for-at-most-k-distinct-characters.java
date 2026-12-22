class Solution {
    public int minDeletion(String s, int k) {
        int arr[] = new int[26];
        int cnt = 0;
        for(char c:s.toCharArray())
        {
            if(arr[c-'a']==0) cnt++;
            arr[c-'a']++;
        }
        if(cnt<=k) return 0;
        int ans=0;
        while(cnt>k)
        {
            int min =18;
            int ind =0;
            for(int i=0;i<26;i++)
            {
                if(arr[i]!=0 && arr[i]<min)
                {
                    min=arr[i];
                    ind=i;
                }
            }
            arr[ind]=0;
            ans+=min;
            cnt--;
        }
        return ans;
    }
}