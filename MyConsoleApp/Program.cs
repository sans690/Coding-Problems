using System;
class Program
{
    static void Main(string[] args)
    {
        Helper1 helper1 = new Helper1();
        helper1.AddBinary("11", "1");
        Helper2 helper2 = new Helper2();
        int[] nums = { 2, 2, 1 };
        helper2.SingleNumber(nums);
    }
}
