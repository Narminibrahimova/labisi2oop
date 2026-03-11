package org.example;

public class Customer {
    int id;
    String name;
    double points;
    String group;
    double avg=0;

    Customer(int id, String name) {
        this.id = id;
        this.name = name;
        this.points = 0;
        this.group = "Silver";
        this.avg = 0;
    }
    //Default constructor
    Customer() {
        id = 0;
        name = "Unknown";
        points = 0;
        group = "Silver";
        avg = 0;
    }

  public double addPoints(double amount){
        points=amount+points;
        return points ;
    }

    public double upgradePoints(double faiz){
        points=points+((points*faiz)/100);
        return points;
    }

    public double removePoints(double amount){
        points=points-amount;
        if(points<0){
            points=0;
        }
        return points;
    }

    public void computeGroup(){
      if(points<100){
          System.out.println("Silver");
      }
      else if(points<500){
          System.out.println("Gold");
      }
      else if(points<=2000){
          System.out.println("Platinum");
      }
      else{
          System.out.println("Diamond");
      }
    }

    public void display(){
        System.out.println("points= "+points);
    System.out.println("id = " + id);
    System.out.println("name = " + name);
    System.out.println("points = " + points);
    System.out.println("group = " + group);
    System.out.println("avg = " + avg);    }
    //Bu yazilisda men metodların bir dəyər qaytaran kimi yazmisam.Amma
    // bu tip metodlar adətən obyektin vəziyyətini dəyişir ona görə də çox vaxt void ilə yazılır
    //Compute group metodunda mən ekrana yazdirmisam hamisini amma sadəcə ekrana yazdırmamalıdı
   //group dəyişənini dəyişməlidir.Sonra displayin içində çap edə bilərik
}
