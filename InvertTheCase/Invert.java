

public class Invert {
    public static void main(String[] args) {
        invertTheCase("my Name is Richu");
    }

    private static void invertTheCase(String sentence){
        String[] spliString = sentence.trim().split("[ ]");
        for(String s: spliString){
            char lastChar = s.charAt(s.length()-1);
            if(Character.isLowerCase(lastChar)){
                lastChar = Character.toUpperCase(lastChar);
            } else{
                lastChar = Character.toLowerCase(lastChar);
            }
            System.out.print(s.substring(0,s.length()-1) + lastChar+" ");
        }

    }
}