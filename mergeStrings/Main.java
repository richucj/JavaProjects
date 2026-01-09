package mergeStrings;
// Program: Merge Strings like a1b2c3d4
public class Main {
    public static void main(String[] args) {
        String firsString = "abcd";
        String secondString = "1234";
        System.out.println(mergeStrings(firsString,secondString));

    }

    private static StringBuilder mergeStrings(String a, String b)
    {
        int n=0;
        StringBuilder str = new StringBuilder();
        if(a.length() == b.length()){
            n= a.length();
        } 
        for(int i = 0; i<n; i++){
            str.append(a.charAt(i)).append(b.charAt(i));
        }
        return str;
    }
}
