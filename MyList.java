import java.util.ArrayList;

public class MyList extends ArrayList{
    public MyList(){}

    public void printAll() {
        if (!(this.isEmpty())) {
            for(Object element : this){
                System.out.println(element);
            }
        }
    }
    public static void main(String[] args){
        MyList myList = new MyList();

        myList.add("Happy");
        myList.add("Thanksgiving");
        myList.add(2025);
        myList.printAll();
    }
}