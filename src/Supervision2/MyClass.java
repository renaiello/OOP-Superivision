package Supervision2;

import java.util.Arrays;

public class MyClass implements Cloneable{
    private String mName;
    private int[] mData;
    //Normal constructor
    public MyClass(String mName, int[] mData){
        this.mName = mName;
        this.mData = mData;
    }
    // Copy constructor
    public MyClass(MyClass toCopy) {
        this.mName = toCopy.mName;
        this.mData = Arrays.copyOf(toCopy.mData,toCopy.mData.length);
    }

    // James: This has to be clone()!
    public MyClass copy(){
        MyClass Copy = new MyClass(mName,Arrays.copyOf(mData,mData.length));
        return Copy;
    }
}
