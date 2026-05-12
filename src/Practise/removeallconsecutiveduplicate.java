package Practise;

public class removeallconsecutiveduplicate {
    public static void main(String[] args) {
        System.out.println(remove("aaaaabbbbbb"));

    }
    private static String remove(String s){
        if(s==null ||s.length()==0){
            return s;
        }
        StringBuilder res=new StringBuilder();
        res.append(s.charAt(0));


        for(int i=1;i<s.length();i++){
            if(s.charAt(i)!=s.charAt(i-1)){
                res.append(s.charAt(i));
            }
        }
        return res.toString();
    }
}
