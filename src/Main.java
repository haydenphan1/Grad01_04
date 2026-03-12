public class Main
{
    public static void main(String[] args)
    {
        int i = countDownByTwo();
    }

    // This method will return a sequence that counts down from 18 to 0 by 2
    public static int countDownByTwo()
    {
        int i = 18;
        while (i >= 0)
        {
            System.out.print(i + " ");
            i = i - 2;
        }
        return i;
    }
}