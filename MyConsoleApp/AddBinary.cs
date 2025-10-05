using System;
// not complete, question is odd
public class Helper1
{
    // take the binary of a and b, then add them together
    public string AddBinary(string a, string b)
    {
        int value1 = Convert.ToInt32(a, 2);
        int value2 = Convert.ToInt32(b, 2);

        int sum = value1 + value2;

        string final = Convert.ToString(sum, 2);
        Console.WriteLine($"{a} + {b} = + {sum}");
        return final;
    }
}