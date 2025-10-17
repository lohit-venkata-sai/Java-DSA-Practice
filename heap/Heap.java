import java.util.*;
// import java.lang.*;
class Heap{
    public static void main(String []args){

    }
}
class Minheap {
    ArrayList<Integer> arr = new ArrayList<>();

    void add(int val){
        if(arr.size()==0){
            arr.add(val);
            return ;
        }
        arr.add(val);
        if(arr.get(0)>arr.get(arr.size()-1)){
            int temp = arr.get(0);
            arr.set(0,arr.get(arr.size()-1));
            arr.set(arr.get(arr.size()-1),temp);
        }
    }
    int getMin(){
        return arr.get(0);
    }
}