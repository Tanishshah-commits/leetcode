class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                map.put(s.charAt(i),map.get(s.charAt(i)) + 1);
            }   
            else{
                map.put(s.charAt(i) , 1);
            }
        }
            PriorityQueue<Character> pq = new PriorityQueue<>(
                (a,b) -> map.get(b) - map.get(a)
                );
            pq.addAll(map.keySet());
            while(!pq.isEmpty()){
                char ch = pq.poll();
                for(int i=0;i<map.get(ch);i++){
                    sb.append(ch);
                }
                
            }
            return sb.toString();
        
    }
}