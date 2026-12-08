package Supervision2;

public class OOPLinkedList implements Cloneable {
    protected OOPLinkedListElem start;

    // James: Good. One safety issue is that you do not check that start is not null; it would be more consistent to have
    // the constructor take an int in the same way that he add does

    public OOPLinkedList(OOPLinkedListElem start) {
        this.start = start;
    }

    public OOPLinkedListElem getStart() {
        return this.start;
    }

    public void setStart(OOPLinkedListElem newStart) {
        this.start = newStart;
    }

    public void add(int newValue) {
        OOPLinkedListElem oldStart = this.start;
        OOPLinkedListElem newStart = new OOPLinkedListElem(newValue, oldStart);
        this.setStart(newStart);
    }

    public void remove() {
        OOPLinkedListElem newStart = (this.start).getNext();
        this.setStart(newStart);
    }

    public int hd() {
        return (this.start).getValue();
    }

    public OOPLinkedListElem getNth(int n) {
        OOPLinkedListElem currentElem = this.start;
        while (n > 1) {
            if (start.NextisNull()) {
                return null;
            }
            OOPLinkedListElem nextElem = currentElem.getNext();
            n -= 1;
            currentElem = nextElem;
        }
        return currentElem;
    }

    public int length() {
        int length = 0;
        OOPLinkedListElem currentElem = this.start;
        while (!(currentElem.NextisNull())) {
            currentElem = currentElem.getNext();
            length += 1;
        }
        currentElem = currentElem.getNext();
        return length;
    }


    // James: Yes
    public OOPLinkedList clone() {
        OOPLinkedList clone = new OOPLinkedList((this.start).clone());
        return clone;
    }

    // James: This does not actually work. Changing the old list will change the new list (and vice versa)
    public OOPLinkedList(OOPLinkedList l) {
        this.start = new OOPLinkedListElem(l.start);
    }
}
