public class DisplayProduct {
    int id;
    String name;
    double price;

    DisplayProduct(String name, int id, double price){
        this.name=name;
        this.id=id;
        this.price=price;

        System.out.println("the "+id+"."+name+" is $"+price);

    }

}
