import java.util.*;

public class Guess
{
public int random()
{
    Random random= new Random();
    return random.nextInt(100)+1;
    
}
public String hint(int num,int guess)
{
    if(num==guess){
        return "Right";
    }
    else if(guess>(num+10) || guess<(num-10))
    {
        return "Cold";
    }
    else{
        return "Hot";
    }
}

public void guessnum()
{
    int snum=random();
    int gues;
    String hint;
    Scanner s= new Scanner(System.in);
    System.out.println(" Enter number from 1 - 100");
    int attempt=0;
    do{
        gues=s.nextInt();
        hint=hint(snum,gues);
        if(hint.equals("Right"))
        {
            System.out.println(" You are Right ....");
            break;
        }
        else
        {
            System.out.println(hint);
            
            attempt++;
        }

    }while(!hint.equals("Right"));
    System.out.println("Number of attempts: " + attempt);
    s.close();
}
public static void main(String args[])
{
    Guess obj = new Guess();
    obj.guessnum();
}
}