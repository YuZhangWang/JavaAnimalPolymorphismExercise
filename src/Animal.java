/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:41
 * @link: https://yuzhang.wang/
 */

public class Animal
{
    private String Name;
    private int Legs;

    public Animal()
    {
        this.Name = "AAA";
        this.Legs = 4;
    }

    public Animal(String Count, int L)
    {
        this.Name = Count;
        this.Legs = L;
    }

    public void Move()
    {
        System.out.println(Name + " which have " + Legs + " legs are "
                           + "moving.");
    }

    public void Move(int Count)
    {
        while (Count > 0)
        {
            System.out.println(Name + " which have " + Legs + " legs are "
                               + "moving.");
            Count = Count - 1;
        }
    }

    String getName()
    {
        return Name;
    }

    int getLegs()
    {
        return Legs;
    }
}
