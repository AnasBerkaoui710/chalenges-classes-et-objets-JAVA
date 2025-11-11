public class Book {
    String title;
    String author;
    double price;

    Book(String title,String author,double price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
void diplayDetails(){
    System.out.println(title+" written by "+author+" ,is worth "+price+"DHs");
}

//public static void main(String[] args){
//        Book book1= new Book("AlIhssane","ABDESSALAM", 60.0);
//        Book book2= new Book("AlAttaâ","Ibrahim", 35);
//        Book book3= new Book("THE ART OF NOT GIVING A ...","HETLER", 560);
//
//        book1.diplayDetails();
//        book2.diplayDetails();
//        book3.diplayDetails();
//
//}



}
