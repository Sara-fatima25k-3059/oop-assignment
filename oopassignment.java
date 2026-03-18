public class oopassignment {
    public static void main(String[] args){
        watch w1 = new luxurywatch();
        watch w2 = new nonluxury();
        System.out.println("                                                   ");
        w1.setnameaddress("sara","karachi");
        w1.capitalamount = 70000.99;
        System.out.println("                                                   ");

        w2.setnameaddress("zainab","karachi");
        w2.capitalamount = 45000.98;
        System.out.println("                                                   ");
        System.out.println("Watch ID (Luxury): " + w1.getWatchID());
        System.out.println("total amount of luxury watch(tax inc): " + w1.gettotalamount());
        System.out.println("retail price of luxury watch(profit inc): " + w1.retailprice());
        System.out.println("                                                   ");
        System.out.println("Watch ID (Non-Luxury): " + w2.getWatchID());
        System.out.println("total amount of non luxury watch(tax inc): " + w2.gettotalamount());
        System.out.println("retail price of non luxury watch(profit inc): " + w2.retailprice());
        System.out.println("                                                   ");
        System.out.println("Total Watches: " + watch.totalWatches);
        System.out.println("Luxury Watches: " + luxurywatch.luxuryCount);
        System.out.println("Non-Luxury Watches: " + nonluxury.nonLuxuryCount);
    }
}


interface TaxCalculator {
    double getimportdutytax();
    double getsalestax();
    double calculateGST(double amount);   // fixed
}

abstract class watch implements TaxCalculator {
    private String name;
    private String address;
    public double capitalamount;
    static final double IMPORT_DUTY = 0.15;
    private final int Watch_ID;
    static int totalWatches = 0;
    private double importdutytax;

    public watch() {
        totalWatches++;
        Watch_ID = totalWatches;
    }

    public int getWatchID() {
        return Watch_ID;
    }

    public void setnameaddress(String name,String address){
        this.name=name;
        this.address=address;
        System.out.println("Customer name:"+name+"  customer address:"+address);
    }

    public double getimportdutytax(){
        importdutytax = capitalamount * IMPORT_DUTY;
        return importdutytax;
    }

    // made abstract (important fix)
    public abstract double getsalestax();

    public double gettotalamount(){
        double totalamount = getimportdutytax() + getsalestax() + capitalamount;
        return totalamount;
    }

    public double getprofit(){
        double totalprof = gettotalamount() * 0.75;
        return totalprof;
    }

    // fixed GST method
    public double calculateGST(double amount){
        return amount * 0.06;
    }

    public double retailprice(){
        double subtotal = gettotalamount() + getprofit();
        double gst = calculateGST(subtotal);
        double retailpr = subtotal + gst;
        return retailpr;
    }
}

class luxurywatch extends watch {
    static int luxuryCount = 0;

    public luxurywatch() {
        super();
        luxuryCount++;
    }

    @Override
    public double getsalestax(){
        double salestax = capitalamount * 0.10;
        return salestax;
    }
}

class nonluxury extends watch {
    static int nonLuxuryCount = 0;

    public nonluxury() {
        super();
        nonLuxuryCount++;
    }

    @Override
    public double getsalestax(){
        double salestax = capitalamount * 0.065;
        return salestax;
    }
}

class theroaticalques{
    
}