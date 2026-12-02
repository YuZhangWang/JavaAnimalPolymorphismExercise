/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:41
 * @link: https://yuzhang.wang/
 */

public class Bird extends Animal
{
    public Bird(String Name)
    {
        super(Name, 2);
    }

    @Override public void Move()
    {
        System.out.println(getName() + " which has " + getLegs() + " legs is "
                           + "flying.");
    }
}
