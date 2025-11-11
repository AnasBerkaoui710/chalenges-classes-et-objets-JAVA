public class Movie {
    String title;
    double rating;


    Movie(String title, double rating){
        this.title=title;
        this.rating=rating;
    }

    void displayRating(double rating){
        if(rating>8){
            System.out.println("Excellent");
        } else if (rating>5) {
            System.out.println("Good");
        }else{
            System.out.println("Poor");
        }
    }

//public static void main(String[] args){
//        Movie movie1 = new Movie("interstellar", 9.4);
//        movie1.displayRating(movie1.rating);
//
//}


}
