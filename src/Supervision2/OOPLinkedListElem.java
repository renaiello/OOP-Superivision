package Supervision2;

public class OOPLinkedListElem implements  Cloneable{
    private int value;
    private OOPLinkedListElem next;
    // James: a constructor for an int by itself would also be useful
    public OOPLinkedListElem(int value, OOPLinkedListElem next){
        this.value = value;
        this.next = next;
    }
    
    public int getValue(){return this.value;}
    public OOPLinkedListElem getNext(){return this.next;}
    public void setValue(int newValue){this.value = newValue;}
    public void setNext(OOPLinkedListElem newNext){this.next = newNext;}

    // James: this is never null; but next might be...
    // Hence:  return next == null;
    public boolean NextisNull(){return (this.next == null);}

    public OOPLinkedListElem clone(){
        OOPLinkedListElem clone;
        if (this.NextisNull()) {clone = new OOPLinkedListElem(this.value,null);}
        else {clone = new OOPLinkedListElem(this.value,(this.next).clone());}
        return clone;
    }

    public OOPLinkedListElem(OOPLinkedListElem e) {
        this.value = e.value;
        if (e.NextisNull()) {this.next = null;}
        else {this.next = new OOPLinkedListElem(e.next);}
    }
}
