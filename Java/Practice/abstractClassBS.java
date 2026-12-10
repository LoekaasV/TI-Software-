abstract class Measurement{
    float dataR;
    String unit;
    String quan;
    Measurement(float data){}
    abstract float convert();
    void print(){
        System.out.println("Quantity in: " + quan);
        System.out.println(convert() + " " + unit);
    }
}

class Luminosity extends Measurement{
    float VCC = 3.3f;
    float RSU = 10000.0f;
    


    Luminosity(float data, String uni, String qua) {
        super(data);
        unit = uni;
        quan = qua;
    }

    float convert(){
        float dataC = 500.0f * (VCC - dataR)/(RSU * VCC);
        return dataC;
    }
}
class Wattage extends Measurement{

    float RSH = 5.0f;
    Wattage(float data, String uni, String qua) {
        super(data);
        unit = uni;
        quan = qua;
    }

    float convert() {
        float dataC = (dataR * dataR)/(RSH);
        return dataC;
    }

}

class Temperature extends Measurement{

    Temperature(float data, String uni, String qua) {
        super(data);
        unit = uni;
        quan = qua;
    }

    float convert() {
        return dataR;
    }

}


public class abstractClassBS {
    public static void main(String[] args){
        Luminosity x = new Luminosity(0.00f, "Lux", "Luminosity");
        x.dataR = 2.0f;
        Wattage y = new Wattage(0.00f, "W", "Wattage");
        y.dataR = 3.0f;
        Temperature z = new Temperature(0.0f, "°C", "Temperature");
        z.dataR = 22.0f;

        x.print();
        y.print();
        z.print();
    }
}
