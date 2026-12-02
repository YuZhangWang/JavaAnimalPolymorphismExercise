/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:41
 * @link: https://yuzhang.wang/
 */

public class Zoo
{
    public static void main(String[] args)
    {
        Animal Animal1 = new Animal("Rats", 4);
        Animal Animal2 = new Animal("Fishes", 0);
        Animal Animal3 = new Animal("Birds", 2);
        Fish Fish1 = new Fish("Catfish");
        Fish Fish2 = new Fish("Weever");
        Fish Fish3 = new Fish("Salmon");
        Bird Bird1 = new Bird("Eagle");
        Bird Bird2 = new Bird("Penguin");
        Bird Bird3 = new Bird("Parrot");
        Animal1.Move();
        Animal2.Move();
        Animal3.Move(3);
        Fish1.Move();
        Fish2.Move();
        Fish3.Move();
        Bird1.Move();
        Bird2.Move();
        Bird3.Move();
    }
}
