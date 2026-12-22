class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        HashMap<String,ArrayList<String>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int N=strs[i].length();
            char[] ch=new char[N];
            for(int j=0;j<N;j++){
                ch[j]=strs[i].charAt(j);
            }
            Arrays.sort(ch);
            String res="";
            for(int j=0;j<N;j++){
                res=res+ch[j];
            }
            if(map.containsKey(res)){
                map.get(res).add(strs[i]);
            }
            else{
                ArrayList<String> list=new ArrayList<>();
                list.add(strs[i]);
                map.put(res,list);
            }



        }
        return new ArrayList<>(map.values());
    }
}
