package MutiThread;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Currency {
    private String code;
    private String country;

    public Currency(String code, String country) {
        this.code = code;
        this.country = country;
    }

    public String getCode() {
        return code;
    }

    public String getCountry() {
        return country;
    }
}

class Address {
    private String city;
    private String country;

    public Address(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }
}



final class Person {

    private final int id;
    private final String name;
    private final Address address;
    private final List<Currency> currencies;

    public Person(int id, String name, Address address, List<Currency> currencies) {
        this.id = id;
        this.name = name;

        // Defensive copy for Address
        this.address = new Address(
                address.getCity(),
                address.getCountry()
        );

        // Deep copy for List of Objects
        List<Currency> tempList = new ArrayList<>();
        for (Currency c : currencies) {
            tempList.add(new Currency(c.getCode(), c.getCountry()));
        }
        this.currencies = Collections.unmodifiableList(tempList);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        // Defensive copy
        return new Address(
                address.getCity(),
                address.getCountry()
        );
    }

    public List<Currency> getCurrencies() {
        // Safe to return unmodifiable list
        return currencies;
    }
}
public class Immutability {
   public static void main(String arg[]){
       Address add = new Address("delhi","india");
       Currency currency =new Currency("101","india");
       List<Currency> l = new ArrayList<>();
       l.add(currency);


       Person p1= new Person(1,"test",add, l);
       Thread t1 = new Thread(()->{
           System.out.println("thread1 "+p1.getCurrencies().size());
       });
       Thread t2 = new Thread(()->{
           System.out.println("thread2 "+p1.getCurrencies().size());
       });

       t1.start();
       t2.start();
   }
}
