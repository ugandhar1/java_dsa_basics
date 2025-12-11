class Sort_character{
    public static void main(String []args){


        String str="tree";
        String reverse="";
        for(int i=str.length()-1;i>=0;i--){
            reverse=reverse+str.charAt(i);
        }
      System.out.println("Reversed string is: "+reverse);
    }
}