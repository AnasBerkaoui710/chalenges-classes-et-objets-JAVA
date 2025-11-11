public class Temperature {
    double celcius;
    double Fahrenheit;


    Temperature(double celcius){
    this.celcius=celcius;
    }

    double toFahrenheit(double celcius){
        Fahrenheit= celcius*9/5 +32;
        return Fahrenheit;
    }

    void display(){
        System.out.println(celcius+" C to Fahrenheit is "+Fahrenheit+" F");
    }


    public static void main(String[] args){
        Temperature temperature1= new Temperature(32);

        temperature1.toFahrenheit(temperature1.celcius);
        temperature1.display();

    }

}
