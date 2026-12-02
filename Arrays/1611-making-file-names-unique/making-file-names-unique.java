class Solution {
    public String[] getFolderNames(String[] names) {
        int n=names.length;
        Map<String, Integer> map = new HashMap<>();
        String res[]=new String[n];
        for (int i = 0; i < n; i++) {
            String str = names[i];
            if(!map.containsKey(str)){
                map.put(str,1);
                res[i]=str;
            }
            else{
                while(map.containsKey(str+"("+map.get(str)+")")){
                    int cnt = map.get(str);
                    map.put(str,cnt+1);
                }
                int count =map.get(str);
                map.put(str,count+1);
                String temp = str+"("+count+")";
                res[i]=temp;
                map.put(temp,1);
            }
        }
        for(String str:res){
            System.out.print(str+" ");
        }
        return res;
    }
}