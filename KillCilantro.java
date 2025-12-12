public class KillCilantro{
   public static String killCilantro(String word){
      int location=0;
      String half1="";
      String half2="";
      String newWord=word;
      location=newWord.indexOf("cilantro");
      while(location>=0){
         half1=newWord.substring(0,location);
         half2=newWord.substring(location+8,newWord.length());
         newWord=half1+"parsley"+half2;
         location=newWord.indexOf("cilantro");
      }
      return(newWord);
   }
      
         

   public static void main(String[] args){
      System.out.println(killCilantro("cilantro grows everywhere in gardens and in homes people like to put cilantro in their food yet cilantro tastes like soap"));
   }
}