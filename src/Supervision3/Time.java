package Supervision3;

public class Time {
    
    static int minutes(String text){
        if (text.isBlank() || text == null) {throw new IllegalArgumentException();}
        int hIndex = -1;
        int mIndex = -1;
        for (int i=0; i<text.length();i++) {
            switch (text.charAt(i)) {
                case ' ' : 
                    throw new IllegalArgumentException();
                case 'h':
                    if (hIndex==-1) {hIndex = i;}
                    else {throw new IllegalArgumentException();}
                case 'm':
                    if (mIndex==-1) {mIndex = i;}
                    else {throw new IllegalArgumentException();}
            }
        }
        try {
            int hours = Integer.parseInt(text.substring(0, hIndex));
            int mins = Integer.parseInt(text.substring(hIndex+1, mIndex));
            if (mins > 60) {throw new IllegalArgumentException();}
            int totalMins = 60*hours + mins;
            return totalMins;
        } catch (NumberFormatException e){
            throw new IllegalArgumentException();
        }
        
    }
}
