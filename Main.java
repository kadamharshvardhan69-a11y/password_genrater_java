import java.util.Scanner;
 class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

    //Ask the uer for how many passwords they want and the length of the password.
    System.out.print("How many random  passwords do you want to Generate? ");
    int total=in.nextInt();
    System.out.print("How many characters long do you want the password to be? ");
    int length=in.nextInt();

    //create array to store passwords
    String[] randompasswords=new String[total];
    //Loop through total number of passwords
    for (int i = 0; i < total; i++) {
        //generate one password
        String randompassword="";
        for (int j = 0; j < length; j++) {
             //generate one random character
             randompassword+=randomCharacter();
    }
    //add random password to array
    randompasswords[i]=randompassword;
         }
         //print our array of passwords
         printpasswords(randompasswords);

         //print our password strength
         System.out.println(getpasswordStrength(length));
    }
    public static String getpasswordStrength(int length){
      if (length<5) {
        return "Weak";
      }else if (length<=10) {
        return "Medium";
        }else {
            return "Strong";
            }
    }

    public static void printpasswords(String[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }

    //'0'-'9' => 48-57 in ASCII
    //'A'-'Z' => 65-90 in ASCII
    //'a'-'z' => 97-122 in ASCII

    public static char randomCharacter(){

        //Generate a random number that represent all possible character in our password
        //10digit+26upper+26lower=62
        //letters =62 possible characters
        int rand = (int)(Math.random()*62);

        //break up rand into intervals to represent number, upper case, lower case
        //rand is between 0-61 inclusive
        //if rand is between 0-9 => number
        //if rand is between 10-35 => upper case
        //if rand is between 36-61 => lower case
        if (rand<=9){
            //number:rand is between 0-9
            int ascii=rand+48;
            return (char)ascii;
        } else if (rand<=35) {
            //upper case:rand is between 10-35
            int ascii=rand+10+55;
            return (char)ascii;
        } else {
            //lower case:rand is between 36-61
            int ascii=rand +61;
            return (char)ascii;
        }

   
}
}
