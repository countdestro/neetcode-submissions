class TimeMap {
    HashMap<String,List<Pair<Integer,String>>> map=new HashMap<>();
    

    public TimeMap() 
    {
    }

    public void set(String key, String value, int timestamp) 
    {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair<>(timestamp, value));
    }

    public String get(String key, int timestamp) {

        if (!map.containsKey(key)) {
            return "";
        }

        List<Pair<Integer,String>> list = map.get(key);

        String ans = "";

        for (Pair<Integer,String> p : list) {
            if (p.getKey() <= timestamp) {
                ans = p.getValue();
            }
            else {
                break;
            }
        }

        return ans;
    }
}


