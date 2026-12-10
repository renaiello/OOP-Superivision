package Supervision3;

public class RetValTest {
    public static String sEmail = "";

    public static String extractCamEmail(String sentence) throws IllegalArgumentException, CamEmailNotFoundException {
        if (sentence == null || sentence.length() == 0)
            // James: Always worth including a useful error message in any Exception; otherwise you make debugging unnecessarily hard
            throw new IllegalArgumentException();
        String tokens[] = sentence.split(" "); // split into tokens
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].endsWith("@cam.ac.uk")) {
                sEmail = tokens[i];
                return sEmail;
            }
        }
        throw new CamEmailNotFoundException();
    }
    public static void main(String[] args) {
        try {
            String sEmail = RetValTest.extractCamEmail("My email is rkh23@cam.ac.uk");
            System.out.println("Success: " + sEmail);
        }
        catch (IllegalArgumentException em){
            System.out.println("Supplied string empty");
        }
        catch (CamEmailNotFoundException enf) { 
            System.out.println("No @cam address in supplied string");
        }
    }
}
