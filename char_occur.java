
public class char_occur {
    char[] S;
    public  static int Nb_occur(char[] S,char c){
        int resolt=0;
        for(int i=0;i<S.length;i++){
           if(S[i]==c){
            resolt++;
           }
        }
        return(resolt);
    }
    public static void main(String[] args) {
        char[] S={'W','o','r','d'};
        char z ='D';
        if(Nb_occur(S,z)==0){
        System.out.println("This character don't exist");
        }
        else{
             System.out.println("This character exist :"+ Nb_occur(S,z));
        }
       
    }
}
