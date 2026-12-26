class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> li = new ArrayList<>();

        for( Integer bulb : bulbs ) {
            map.put(bulb, map.getOrDefault(bulb, 0)+1);
        }
        Collections.sort(bulbs);
        for( Integer bulb : bulbs ) {
            if( map.containsKey(bulb) && map.get(bulb) % 2 != 0 ) {
                li.add(bulb);
                map.remove(bulb);
            }
        }

        return li;
    }
}