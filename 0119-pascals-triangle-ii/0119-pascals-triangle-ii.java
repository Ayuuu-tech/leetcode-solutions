class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> lst = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1));
        if(rowIndex == 0){
            return list1;
        }
        List<Integer> list2 = new ArrayList<>(Arrays.asList(1,1));
        lst.add(list1);
        lst.add(list2);
        for(int i = 2 ; i<=rowIndex ; i++){
            List<Integer> lists = new ArrayList<>();
            lists.add(1);
            List<Integer>losts = lst.get(i-1);
            for(int j = 1; j<losts.size(); j++){
                lists.add(losts.get(j)+losts.get(j-1));
            }
            lists.add(1);
            lst.add(lists);
        }
        return lst.get(rowIndex);
    }
}