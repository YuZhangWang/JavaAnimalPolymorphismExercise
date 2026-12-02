/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:41
 * @link: https://yuzhang.wang/
 */

public class Fish extends Animal
{
    public Fish(String Name)
    {
        super(Name, 0);
    }

    @Override public void Move()
    {
        System.out.println(getName() + " which has " + getLegs() + " legs is "
                           + "swimming.");
    }
}
