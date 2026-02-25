//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class  Main {
    public static void main(String[] args){
        //problem 1
        BoardingPass blabla= new BoardingPass("23","45");
        Flight me=new Flight("123","scotland","34","6");
        System.out.println(me);


        //problem 2
        SmartDevice device = new SmartDevice("Samsung", true);

        Hub<SmartDevice> hub = new Hub<>();
        hub.storeDevice(device);

        hub.statusReport();

        //problem 3
        Book fav=new Book("Ikki eshik orasi","Tohir Malik");
        Professor Pinto=new Professor("Pinto");
        LibrarySystem yangi=new LibrarySystem(Pinto,fav);
        yangi.checkout(Pinto,fav);
    }

}
