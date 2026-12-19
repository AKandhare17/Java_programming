/*
  ParkingLot Automation System

  Step-1:Create Required Enums
  Step-2:Vehicle Hirearchy Creation
  Step-3:Vehicle Factory Creation
  Step-4:ParkingSpot Hirearchy
  Step-5:Parking Observer
  Step-6:ParkingFloor Class
  Step-7:ParkingDisplayBoard (Observer Pattern)
  Step-8:ParkingStrategy Class(Strategy Pattern)
  Step-9:PricingStrategy Class(Strategy Pattern)
  Step-10:Payment Strategy Class 
  Step-11:ParkingTicket Class
  Step-12:EntryGet Class
  Step-13:ExitGate Class
  Step-14:ParkingLot Class(Singelton Pattern)
  Step-15:Main Class(Controller)
 
 */

import java.util.*;

import javax.management.RuntimeErrorException;

import java.lang.classfile.constantpool.StringEntry;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

////////////////////////////////////////////////////////////////////////////////////////////////
///                                                                                          ///
/// Step 1:Creating Enums(Used To Create Fixed Constant which are required throuout Project) ///
///                                                                                          ///
////////////////////////////////////////////////////////////////////////////////////////////////

//represents Diffrent Types Of Vehicle Supported By Project
public enum VehicleType
{
BIKE,CAR,TRUCK
    
}

//Diffrent Types Of ParkingSpot
public enum SpotType
{
BIKE,CAR,TRUCK
}

//Represents Currunt State Of ParkingTicket
public enum TicketStatus
{
 ACTIVE,CLOSED
}


//////////////////////////////////////////////////////////////////////////
///                                                                    ///
/// Step 2:Creating Vehicle Class Hirearchy                            ///
///(Used To Create Multiple classes which represents type of vehicles) ///
/// Concepts:Abstrction,polymorphism,Encapsulation,Inheritance         ///
//////////////////////////////////////////////////////////////////////////

// Class Represents Generic VehicleType
abstract class Vehicle
{
    //Abstracted(Hidden) Charecteristics
    private String vehicleNumber;
    private VehicleType vehicleType;


    //Parameterised Constructor
    public Vehicle(String vehicleno ,VehicleType vehicletype)
    {
        this.vehicleNumber=vehicleno;
        this.vehicleType=vehicletype;
    }

    public String getVehicleNumber()
    {
        return this.vehicleNumber;     //Getter Method
    }

    public VehicleType getVehicleType()
    {
        return this.vehicleType;        //Getter Method
    }

    //every concreate class will provide its own defination for this method
    public abstract void display();

}


//class represents VehicleType(Bike)
class Bike extends  Vehicle
{
    public Bike(String vehicleno)
    {
        super(vehicleno,VehicleType.BIKE);      //call to superclass(Vehicle)Constructor
    }

    @Override 
    public void display()
    {
         System.out.println("Bike Number:"+getVehicleNumber());
    }

}

//class represents VehicleType(Car)
class Car extends  Vehicle
{
    public Car(String vehicleno)
    {
        super(vehicleno,VehicleType.CAR);     //call to superclass(Vehicle)Constructor
    }

    @Override 
    public void display()
    {
        System.out.println("Car Number:"+getVehicleNumber());
    }
}

//class represents VehicleType(Truck)
class Truck extends  Vehicle
{
    public Truck(String vehicleno)
    {
        super(vehicleno,VehicleType.TRUCK);  //call to superclass(Vehicle)Constructor
    }

    @Override 
    public void display()
    {
        System.out.println("Truck Number:"+getVehicleNumber());
    }
    
}


//////////////////////////////////////////////////////////
///                                                    ///
/// Step 3:Creating VehicleFactory class               ///
/// (Used To Centralise Creation Of Vehicle Objects)   ///
/// Concepts:FactoryDesignPattern                      ///
//////////////////////////////////////////////////////////
class VehicleFactory 
{
    //creates and returns desired class object
    public static Vehicle creatVehicle(VehicleType type,String vehicleno)
    {
        switch (type) {
            case BIKE:
                       return  new Bike(vehicleno);
            case CAR:
                        return  new Car(vehicleno);
             case TRUCK:
                         return  new Truck(vehicleno);      
            default:
                    throw  new IllegalArgumentException("Invalid Vehicle Type!");
        }

    }

}


///////////////////////////////////////////////////////////////////////
///                                                               ////
/// Step 4:Creating ParkingSpot Hirearchy                         ////
// (Used To Create hirearchy of parking spots)                    ////
/// Concepts:Abstrction,polymorphism,Encapsulation,Inheritance    ////
//////////////////////////////////////////////////////////////////////
//
abstract class ParkingSpot
{
    private int spotNO;//unique No For Parking Spot(primary key)

    private SpotType spotType;//type of parking spot

    private boolean occupied;//indicates wheather parkingspot is currently occupied or not

    private Vehicle vehicle;//Stores Information About Vehicle

   //Paremeterised Constructor 
  public ParkingSpot(int spotno,SpotType spottype)
  {
      this.spotNO=spotno;
      this.spotType=spottype;
      //initialised with deafault values
      this.occupied=false;
      this.vehicle=null;
  }

  public int getspotNO()
  {
    return this.spotNO;  //getter method
  }

  public SpotType getSpotType()
  {
     return  this.spotType;       //getter method
  }

 public boolean isOccupied()
 { 
   return this.occupied;            //getter method
 }

 public Vehicle getVehicle()
 {
    return this.vehicle;           //getter method
 }


 //it is used to Park the vehicle
 public void parkVehicle(Vehicle vehicle)
 {
    if(this.occupied==true)
      {
       throw new RuntimeException("Parking Spot Is Already Occupied");
      }
      else
      {
        this.vehicle=vehicle;
        this.occupied=true;
      }
 }

public Vehicle removeVehicle()
{
    if(this.occupied==true)
    {
         Vehicle temp =vehicle;

        this.vehicle=null;
        this.occupied=false;

        return  temp;
    }
    else
    {
      throw new RuntimeException("Parking Spot Is Already Empty");
    }
}

//this method decides weather we can park this in on that parkingspot or not
public abstract boolean canFitVehicle(Vehicle vehicle);

public void display()
{
    System.out.println("Spot No:"+this.spotNO+"Spot Type:["+this.spotType+"]");

    if(this.occupied==true)
    {
        System.out.println("Occupied By:"+this.vehicle.getVehicleNumber());
    }
    else
    {
         

        System.out.print("Spot is Available");
    }
}


}//ParkingSpot class End





class BikeSpot extends ParkingSpot
{
    public BikeSpot(int spotno)
    {
        super(spotno,SpotType.BIKE);
    }
     
    @Override 
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType()==VehicleType.BIKE)
        {
            return  true;
        }
        else
        {
            return  false;
        }
    }
}

class CarSpot extends ParkingSpot
{
    public CarSpot(int spotno)
    {
        super(spotno,SpotType.CAR);
    }
     
    @Override 
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType()==VehicleType.CAR)
        {
            return  true;
        }
        else
        {
            return  false;
        }
    }
}


class TruckSpot extends ParkingSpot
{
    public TruckSpot(int spotno)
    {
        super(spotno,SpotType.TRUCK);
    }
     
    @Override 
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType()==VehicleType.TRUCK)
        {
            return  true;
        }
        else
        {
            return  false;
        }
    }
}



///////////////////////////////////////////////////////////////////////////////////////
///                                                                                ////
/// Step 5:ParkingObserver Class                                                   ////
// (Used To Automatically Update DisplayBaoard When ParkingAvailability Changes )  ////
/// Concepts:Observer Design Pattern                                               ////
///////////////////////////////////////////////////////////////////////////////////////
/// 
interface ParkingObserver
{
    void update();

}


////////////////////////////////////////////////////////////////
///                                                         ////
/// Step 6:ParkingFloor Class                               ////
// (It Used To Manage ParkingFloor)                         ////
/// Concepts:Composition,ArrayList,Object Management        ////
////////////////////////////////////////////////////////////////
/// 
class ParkingFloor
{
    private int floorNo;//unique floor no(primary key)

    //collection of all parking Spots
    private List<ParkingSpot>  parkingspots;

    //collection of Observers Registerd for floor
    private List<ParkingObserver> observer;

    public ParkingFloor(int floorno)
    {
        this.floorNo=floorno;
        
        this.parkingspots = new ArrayList<>();

        this.observer = new ArrayList<>();

    }

    public int getFloorNo()
    {
           return  this.floorNo;         //getter method
    }

    //adding parkingSpot on floor
    public void addParkingSpot(ParkingSpot spot)
    {
      this.parkingspots.add(spot);
    }

    //adding observers
    public void addObserver(ParkingObserver pobserver)
    {
       this.observer.add(pobserver);
    }

    //notify to all 
    private void notifyObservers()
    {
        for(ParkingObserver pobserver:observer)
        {
                pobserver.update();
        }
    }

    //finding available Spots for specific type of vehicle
    public ParkingSpot findAvailableSpot(Vehicle vehicle)
    {
         for(ParkingSpot spot:parkingspots)
         {
            if(!spot.isOccupied()&&spot.canFitVehicle(vehicle))
            {
                return  spot;
            }

         }
         return  null;
    }


    //update status of particular type of parkingspot(called when new vehicle gets parked)
    public void occupySpot(ParkingSpot spot,Vehicle vehicle)
    {
       spot.parkVehicle(vehicle);//allocates Spots for vehicle
       this.notifyObservers();//notify all observers about availability of Spots
    }


     //update status of particular type of parkingspot(called when any vehicle gets out)
    public void releaseSpot(ParkingSpot spot)
    {
      spot.removeVehicle();//deallocates spots for vehicle

      this.notifyObservers();//notify all observers about availability of Spots
    }


    //return total available Spots specific SpotType
    public int getAvailableCount( SpotType type)
    {
       int count=0;
       for(ParkingSpot spot:parkingspots)
       {
         if(spot.getSpotType()==type&&!spot.isOccupied())
         {
            count++;
         }
       }
       return count;
    }

    //display all parkingSpots on specific floor(shows status of whole floor)
    public void displayFloor()
    {
        System.out.println();
        System.out.println("Floor:"+this.floorNo);
        for(ParkingSpot spot:parkingspots)
        {
            spot.display();
        }
         System.out.println();  
    }
}


///////////////////////////////////////////////////////////////////////////////////////////////////
///                                                                                            ////
/// Step 7:create ParkingDisplayBoard class                                                    ////
// (Used To Create A class Wich display parking status)                                       ////
//                                                                                             ////
//(Note:Any Observer Can Observe the Subject/There Can Be Multiple Observers For One Subject)  ////
//                                                                                             ////
// Subject -> ParkingFloor                                                                     ////
// Observer -> ParkingDisplayBoard                                                             ////
//                                                                                             ////
/// Concepts:Observer Design Pattern                                                           ////  
///////////////////////////////////////////////////////////////////////////////////////////////////
//
class ParkingDisplayBoard implements ParkingObserver
{
   private ParkingFloor floor;//floor whoes availability is displayed by this board

   public ParkingDisplayBoard(ParkingFloor floor)
   {
     this.floor=floor;
   }

   @Override 
   public void update()     //automatically called when floor availability changes
   {
        System.out.println();                        
        System.out.println("==================Display Board========================"); 
        System.out.println("=========================================================");  
        System.out.println("FLOOR:"+floor.getFloorNo());      

          System.out.println("Available Bike Spots:"+floor.getAvailableCount(SpotType.BIKE));                       
          System.out.println("Available Car Spots:"+floor.getAvailableCount(SpotType.CAR));                       
          System.out.println("Available Truck Spots:"+floor.getAvailableCount(SpotType.TRUCK));                       
         System.out.println("=========================================================");
          System.out.println();                          
   }

}

/*
We Can Create New Observers for Same Subject

class ParkingWebsite implements ParkingObserver
{

@override
public void update()
{

}

}

*/

///////////////////////////////////////////////////////////////////////////////////////////////
///                                                                                         ///
/// Step 8:ParkingStrategy class                                                            ///
// (Used To Create class ParkingStrategy Which responsible to deside Parkingspot selection) ///
/// Concepts:Strategy Design Pattern                                                        ///
///////////////////////////////////////////////////////////////////////////////////////////////
/// Defines Common Concepts For ParkingSpot Selection Algorithm
interface ParkingStrategy
{       
    ParkingSpot  findSpot(List<ParkingFloor> floors,Vehicle vehicle);
}



//Selects First Available Parking Spot
class FirstAvailableParkingStrategy implements  ParkingStrategy
{
    //finding spot availability on floors
    @Override 
    public ParkingSpot  findSpot(List<ParkingFloor> floors,Vehicle vehicle)
    {
        //iterate over all available floors
             for(ParkingFloor floor: floors)
             {
               ParkingSpot spot=floor.findAvailableSpot(vehicle);
               if(spot!=null)
               {
                return spot;
               }
             }
             return null;
    }

}
/*
//can be done in future
class NearestAvailableParkingStrategy implements ParkingStrategy
{
}

*/

//////////////////////////////////////////////////////////////////////////////////////////////////
///                                                                                            ///
/// Step 8:PricingStrategy class                                                               /// 
// (Used To Create class PrisingStrategy it keeps pricing algorithm independent of exit logic) ///
/// Concepts:Strategy Design Pattern                                                           ///
//////////////////////////////////////////////////////////////////////////////////////////////////
/// 
interface PricingStrategy
{
    double calculatePrice(Vehicle vehicle,long hours);
}

class NormalPricingStrategy implements  PricingStrategy
{
    @Override 
    public double calculatePrice(Vehicle vehicle,long hours)
    {
        if(hours<=0)
        {
          hours=1;
        }
        switch (vehicle.getVehicleType()) {
            case BIKE:
                          return hours*20;

            case CAR:
                         return hours*50;

            case TRUCK:
                        return hours*100;      
        
            default:
                     return  0;
        }
    }
}

class WeekEndPricingStrategy implements  PricingStrategy
{
    @Override 
    public double calculatePrice(Vehicle vehicle,long hours)
    {
        if(hours<=0)
        {
          hours=1;
        }
        switch (vehicle.getVehicleType()) {
            case BIKE:
                          return hours*40;

            case CAR:
                         return hours*100;

            case TRUCK:
                        return hours*200;      
        
            default:
                     return  0;
        }
    }
}

////////////////////////////////////////////////////////////////////////////////////////////
///                                                                                      ///
/// Step 10:PaymentStrategy class                                                        ///
// (Used To Create class PaymentStrategy it supports diifrent types of payment methods)  ///
/// Concepts:Strategy Design Pattern                                                     ///
/////////////////////////////////////////////////////////////////////////////////////////////
/// common contract for all kind of payment methods
interface PaymentStrategy
{
    void pay(double amount);
}

class UPIpayments implements PaymentStrategy
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("UPI Payment Sucessfull... ₹."+amount);
    }
}

class Cardpayments implements PaymentStrategy
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("Card Payment Sucessfull... ₹."+amount);
    }
}

class Cashpayments implements PaymentStrategy
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("Cash Payment Sucessfull... ₹."+amount);
    }
}

////////////////////////////////////////////////////////////////
///                                                          ///
/// Step 11: ParkingTicket class                             ///
// (Used To Represent One Complete Parking Transaction )     ///
/// Concepts:                                                ///
////////////////////////////////////////////////////////////////
/// 
class ParkingTicket//(should be generated at exit time)
{
    private static int counter=1000;//for generating unique ticket

    private int ticketNo;//ticket no for parkingticket

    private Vehicle vehicle;//spacific type of that vehicle

    private ParkingFloor floor;//floor where vehicle is parked

    private  ParkingSpot spot;//spot where vehicle is parked

    private LocalDateTime entryTime;//vehicle arrival time

    private LocalDateTime exitTime;//vehicle out time

    private TicketStatus status;//maintains ticket status
    
    //parameterised constructor
    public ParkingTicket(Vehicle vehicle,ParkingFloor floor,ParkingSpot spot)
    {
       this.ticketNo=(++counter);
       this.vehicle=vehicle;
       this.floor=floor;
       this.spot=spot;
       this.entryTime=LocalDateTime.now();
       this.status=TicketStatus.ACTIVE;
       
    }
    

    

    public  int getTicketNo()
    {
        
        return  this.ticketNo;   //getter method for ticket no
    }

    public  Vehicle getVehicle()
    {
        return  this.vehicle;   //getter method for vehicle
    }

    public  ParkingFloor getFloorNo()
    {
        return  this.floor;   //getter method for Parking floor
    }
    
    public ParkingSpot getSpotNo()
    {
        return  this.spot;   //getter method for ParkingSpot type
    }
    
    public  LocalDateTime getEntryTime()
    {
        return  this.entryTime;   //getter method for entrytime
    }

    public  LocalDateTime getExitTime()
    {
        return  this.exitTime;   //getter method for exittime
    }

    public TicketStatus getStatus()
    {
        return this.status;     
                                  //getter method for parking status
    }

//used to close deactivate ticket (after payment) At exit time
    public  void closeTicket()
    {
        this.exitTime=LocalDateTime.now();
        this.status=TicketStatus.CLOSED;
    }

    public long calculateHours()//calculate total no of hours (for which Vehicle is parked)
    {
        LocalDateTime endtime;
         long minuites,hours;

        if(this.exitTime==null)
        {
            endtime=LocalDateTime.now();
        }
        else
        {
            endtime=exitTime;
        }
        minuites=Duration.between(this.entryTime, endtime).toMinutes();//calculte actual time

        hours=minuites/60;//converts minutes to hours

        if(minuites%60!=0)
        {
            hours++;
        }
        if(hours==0)
        {
            hours=1;
        }

       return  hours;
    }

    public void displayTicket()//display/prints ticket
    {
        System.out.println("=========================================================");
          System.out.println("===================Parking Ticket========================"); 
          
        System.out.println("=========================================================");

        System.out.println("Ticket Number::"+this.ticketNo);
        System.out.println("Vehicle Number::"+this.vehicle.getVehicleNumber());
        System.out.println("Vehicle Type::"+this.vehicle.getVehicleType());
        System.out.println("Parking Floor Number::"+this.floor.getFloorNo());
        System.out.println("Parking Spot Number::"+this.spot.getspotNO());
        System.out.println("Entry Time::"+this.entryTime);
        System.out.println("Exit Time::"+this.exitTime);
        System.out.println("Status::"+this.status);
  
        System.out.println("=========================================================");
        System.out.println("=========================================================");
        System.out.println();

    }

}

//////////////////////////////////////////////////////////////////////////
///                                                                    ///
/// Step 12:Creating EntryGate Class                                    ///
///(Used To handel entry of vehicle and its ticket generation)         ///
/// Concepts:                                                          ///
//////////////////////////////////////////////////////////////////////////

class EntryGate
{
    private int gateNo;

    public EntryGate(int gateno)
    {
       this.gateNo=gateno;
    }

    public int getGateNo()
    {
        return this.gateNo;
    }

    //generates new parkingticket where vehicle enters
    public ParkingTicket generateTicket(Vehicle vehicle,ParkingFloor floor,ParkingSpot spot)
    {
        System.out.println("Vehicle Entering From Gate No:"+this.gateNo);

        //new ParkingTicket Generated For vehicle
        return new ParkingTicket(vehicle,floor,spot);

    }
}

//////////////////////////////////////////////////////////////////////////
///                                                                    ///
/// Step 13:Creating ExitGate class                                     ///
///(Used To handel exit of vehicle and billing,payment of vehicle)      ///
/// Concepts:                                                          ///
//////////////////////////////////////////////////////////////////////////

class ExitGate
{
    private int gateNo;

    public ExitGate(int gateno)
    {
        this.gateNo=gateno;
    }

    public int getGateNo()
    {
        return this.gateNo;
    }

    //performs complete operation
    public void processExit(ParkingTicket ticket,PricingStrategy pricingstrategy,PaymentStrategy paymentstrategy)
    {
        //step 1: Closes parking ticket record at exit time
        ticket.closeTicket();

       //step 2: Calculate Parking Duration
       long hours = ticket.calculateHours();

         //step 3: Calculate Parking Charges
         double amount = pricingstrategy.calculatePrice(ticket.getVehicle(), hours);

         //info of vehicle at exittime
         System.out.println();
         System.out.println("Vehicle Exiting From Gate No:"+this.gateNo);
         System.out.println("Parking Duration "+hours+" hrs");
         System.out.println("Total Parking Charges:"+amount+"₹");

      //step 4:process payment using selected payment strategy
       paymentstrategy.pay(amount);

    }
}

//////////////////////////////////////////////////////////////////////////
///                                                                    ///
/// Step 13:Creating ParkingLot class                                  ///
///(this class is main controller of complete parking system)          ///
/// Concepts: Singleton Design Pattern                                 ///
//////////////////////////////////////////////////////////////////////////
/// 
class ParkingLot
{
   //instance of class
   private static ParkingLot instance;

   //strores parkinglot name
   private String parkingLotName;

   //store all floors  of parkingLot
   private List<ParkingFloor> floors;

   //Maps the ticket no with active parkinglot
   private Map<Integer,ParkingTicket> activeTickets;

   //Maps vehicle no with active tickets(prevents Duplicate parking)
   private Map<String,ParkingTicket> vehicleTicketMap;//used for available searching vehicle

   //Algorithm used for selecting ParkingSpot
   private ParkingStrategy parkingstrategy;

   //Algorithm used for calculating parking charges
   private PricingStrategy pricingstrategy;


//private constructor for singleton class
  private ParkingLot()
  {
    this.floors= new ArrayList<>();
    this.activeTickets = new HashMap<>();
    this.vehicleTicketMap = new HashMap<>();

    //default parking strategy

    this.parkingstrategy = new FirstAvailableParkingStrategy();

     //default pricing strategy

     this.pricingstrategy = new NormalPricingStrategy();

  }

  public static ParkingLot geParkingLotInstance()
  {
    if(instance==null)
    {
        instance= new ParkingLot();
    }
    
    return instance;
  }

//used to set name for complete parkingLot
  public void setParkingLotName(String parkinglotname)
  {
     this.parkingLotName=parkinglotname;                 //setter method
  }

  //used to add new parkingfloor
  public void addFloor(ParkingFloor floor)
  {
      this.floors.add(floor);//inserted in  arraylist of parkingfloor
  }

  public List<ParkingFloor> getFloors()
  {
    return this.floors;//get list All Floors
  }

  //method can be used to change default parking strategy
  public void setParkingStrategy(ParkingStrategy strategy)
  {
    this.parkingstrategy = strategy;
  }

  //method can be used to change default pricing strategy
  public void setPricingStrategy(PricingStrategy strategy)
  {
    this.pricingstrategy = strategy;
  }
/*

steps to park vehicle:-

check duplicate vehicle
       |
 find available spot
        |
 identify Floor for vehicle
       |
 occupy spot for vehicle
         |
Generate Ticket For Vehicle
          |
Store Final Ticket           


*/
  public ParkingTicket parkVehicle(Vehicle vehicle,EntryGate entrygate)
  {
     ParkingTicket ticket=null;
      ParkingFloor selectedFloor=null;
      ParkingSpot temp=null;
        
     
    //step:1
     //prevent same vehicle for being parked multiple times(Again)
     if(this.vehicleTicketMap.containsKey(vehicle.getVehicleNumber()))
     {
        System.out.println("Vehicle Already Parked with No:"+vehicle.getVehicleNumber());
        throw new RuntimeException("This Vehicle is Alredy Parked");
     }

     //step:2
     //find avialable spot
          
     ParkingSpot spot = parkingstrategy.findSpot(this.floors, vehicle);
     

     if(spot==null)//parking is full
     {
       throw new RuntimeException("Parking Space Is Full");
     }

     //step:3
     // Identify the exact floor for vehicle
    for(ParkingFloor floor: this.floors)
    {
      temp=floor.findAvailableSpot(vehicle);
      if(temp==spot)
      {
        selectedFloor=floor;
        break;
      }
    } 
      if(selectedFloor==null)
      {
        throw new RuntimeException("Unable To Identify Floor");
      }

      //step:4
      //occupy the spot    
       selectedFloor.occupySpot(spot, vehicle);

       //step:5
       //generate parkingticket from entrygate
        ticket = entrygate.generateTicket(vehicle, selectedFloor, spot);

       //step:6
       //store the ticket (by ticketno)
        this.activeTickets.put(ticket.getTicketNo(), ticket);
        

        //step:7
        //store ticket using vehicle no
       
        this.vehicleTicketMap.put(vehicle.getVehicleNumber(), ticket);
         

        
    

        return ticket;

  }

  /*
  steps to realese vehicle:-

   find ticket
      |
    process exit of vehicle
       |
    calculate charges
        |
    payment
       |
   release spot
        |
  remove active records
  
  
  
  */

  public void removeVehicle(int ticketno,ExitGate exitgate,PaymentStrategy paymentstrategy)
  {
    //step:1
    //find active ticket using ticketno
    ParkingTicket ticket = activeTickets.get(ticketno);//exception thrown
    
    
    if(ticket==null)
    {
        throw new  RuntimeException("Ticket Does Not Exitsts");
    }

    //step:2
    //perform billing and payment
    exitgate.processExit(ticket, pricingstrategy, paymentstrategy);

    //step:3
    //Realese the occupied spot
    ticket.getFloorNo().releaseSpot(ticket.getSpotNo());

    //step:4
    //remove ticket
    this.activeTickets.remove(ticketno);

    //step:5
    //remove ticket from active vehicle s
    this.vehicleTicketMap.remove(ticket.getVehicle().getVehicleNumber());


    System.out.println("Vehicle Removed Sucessfully........");
    
  }

  //search specified vehicle
  public ParkingTicket searchVehicle(String vehicleno)
  {
      
     return this.vehicleTicketMap.get(vehicleno);
   
  }

  //display complete parkinglot info
  public void displayParkingLot()
  {
    System.out.println();
    System.out.println("=========================================================");
     System.out.println("===================Parking Lot Details====================");
    System.out.println("=========================================================");

    for(ParkingFloor floor: this.floors)
    {
        floor.displayFloor();
    }
   

  }
}//end of Prkinglot class




//////////////////////////////////////////////////////////////////////////
///                                                                    ///        
/// Concepts: Controller Of  whole Project                              ///
//////////////////////////////////////////////////////////////////////////
/*
step 1: create parkinglot

step 2: create floors

step 3: add parking spots

step 4: create display boards

step 5: register observers(displayboard)

step 6: add floor to parkinglot


step 7: create entry exit gate

step 8: display menue




*/
public class ParkingAllocator
{
    public static void main(String sargs[]) throws Exception
    {
        Scanner sobj = new Scanner(System.in);
        int choice=0,type=0,ticketno=0,paymenttype=0;
        String vehicleNumber=null;
        Vehicle vehicle;
          PaymentStrategy paymentstrategy=null;
          ParkingTicket ticket=null;




        ///////////////////////////////////////////////
        /// 
        ///   1.create single parkingLot class object
        ////////////////////////////////////////////////
        
        ParkingLot parkinglot=ParkingLot.geParkingLotInstance();

        parkinglot.setParkingLotName("ParkEngine");

         ///////////////////////////////////////////////
        /// 
        ///   2 .create multiple floors 
        ////////////////////////////////////////////////
        
        ParkingFloor floor1 =new ParkingFloor(1);

        ///////////////////////////////////////////////
        /// 
        ///   3 .create multiple spots 
        ////////////////////////////////////////////////

        floor1.addParkingSpot(new BikeSpot(101));
        floor1.addParkingSpot(new BikeSpot(102));

        floor1.addParkingSpot(new CarSpot(103));
        floor1.addParkingSpot(new CarSpot(104));

        floor1.addParkingSpot(new TruckSpot(105));
         floor1.addParkingSpot(new TruckSpot(106));

        ///////////////////////////////////////////////
        /// 
        ///   3.create Display Board
        ////////////////////////////////////////////////
        
        ParkingDisplayBoard board1 = new ParkingDisplayBoard(floor1);


        //register display board with observer
        floor1.addObserver(board1);

///////////////////////////////////////////////////////////////////////////////////////
        //Add second floor

         ParkingFloor floor2 =new ParkingFloor(2);

        ///////////////////////////////////////////////
        /// 
        ///   3 .create multiple spots 
        ////////////////////////////////////////////////

        floor2.addParkingSpot(new BikeSpot(201));
        floor2.addParkingSpot(new BikeSpot(202));

        floor2.addParkingSpot(new CarSpot(203));
        floor2.addParkingSpot(new CarSpot(204));

        floor2.addParkingSpot(new TruckSpot(205));
         floor2.addParkingSpot(new TruckSpot(206));

        ///////////////////////////////////////////////
        /// 
        ///   3.create Display Board
        ////////////////////////////////////////////////
        
        ParkingDisplayBoard board2 = new ParkingDisplayBoard(floor2);


        //register display board with observer
        floor2.addObserver(board2);



        ///////////////////////////////////////////////
        /// 
        ///   6.Add floors to parkinglot
        ////////////////////////////////////////////////
        parkinglot.addFloor(floor2);
        parkinglot.addFloor(floor1);

         ///////////////////////////////////////////////
        /// 
        ///   7.create entrygate and exitgate
        ////////////////////////////////////////////////
        
        EntryGate entryGate = new  EntryGate(1);
        ExitGate exitGate = new ExitGate(1);


         ///////////////////////////////////////////////
        /// 
        ///   8.Display Menu
        ////////////////////////////////////////////////
        

        while (true)
        {
        System.out.println("==============================================================");
        System.out.println("===================ParkEngine===================================");
         System.out.println("==============================================================");

         System.out.println("1.Park Vehicle");
         System.out.println("2.Exit Vehicle");
         System.out.println("3.Search Vehicle");
         System.out.println("4.Display Parking Lot");
         System.out.println("5.Exit");

         System.out.println("Enter Your Choice:");

         choice=sobj.nextInt();

         try
         {
           switch (choice)
            {
            case 1:
                {
                    System.out.println("Select Vehicle Type:");
                    System.out.println("1.Bike");
                    System.out.println("2.Car");
                    System.out.println("3.Truck");
                    type=sobj.nextInt();

                    System.out.println("Enter Vehicle Number:");
                    vehicleNumber=sobj.next();


                    //Factory Pattern is used
                    switch (type)
                     {
                        case 1:
                            //BIKE
                            vehicle = VehicleFactory.creatVehicle(VehicleType.BIKE, vehicleNumber);
                            
                            break;

                         case 2:
                            //CAR
                             vehicle = VehicleFactory.creatVehicle(VehicleType.CAR, vehicleNumber);
                            
                              break;
                              
                         case 3:
                            //TRUCK
                             vehicle = VehicleFactory.creatVehicle(VehicleType.TRUCK, vehicleNumber);
                            
                              break;     
                    
                        default:
                            System.out.println("Invalid Vehicle Type");
                            continue;
                    }//end of inner switch

                    //park vehicle and generate ticket
                     
                     ticket = parkinglot.parkVehicle(vehicle, entryGate);

                    //display generated ticket
                    ticket.displayTicket();

                    break;

                
                }//end of case 1

                

            case 2://Exit vehicle
                  System.out.println("Enter Ticket Number:");
                  ticketno=sobj.nextInt();

                  System.out.println();

                  System.out.println("Enter Payment Option:");
                  System.out.println("1.CASH PAyment");
                  System.out.println("2.UPI Payment");
                  System.out.println("3.CARD Payment");

                  paymenttype= sobj.nextInt();

                
                  switch (paymenttype) 
                  {
                    case 1://CASH
                          paymentstrategy = new Cashpayments();
                            
                          break;

                   case 2://UPI
                     paymentstrategy = new  UPIpayments();

                       break;

                  case 3://CASH
                        paymentstrategy = new Cardpayments();
                          break;  
                default:
                    System.out.println("Invalid Payment Option");
                        break;
                  }//end of paymentgateway switch

                  parkinglot.removeVehicle(ticketno, exitGate, paymentstrategy);
                  break;

             case 3://Search vehicle
                   System.out.println("Search Vehicle No:");
                   vehicleNumber=sobj.next();
                     ParkingTicket Ticket = parkinglot.searchVehicle(vehicleNumber);
                     
                   if(Ticket==null)
                   {
                    System.out.println("This vehicle is not parked");
                   }
                   else
                   {
                    Ticket.displayTicket();
                   }
                   
                   break;
             case 4://Display parkinglot
                   parkinglot.displayParkingLot();
                    break;
              case 5:
                System.out.println("Thank You!!!!!!..... For Using ParkEngine....");
                 break;                     
           
            default:
                System.out.println("Invalid Option");
                break;

           }//end of swich

         }//end of try block
         catch(Exception e)
         {
            System.out.println(e);
         }//end of catch
           
        }//end of while
          

    }//end of main method
}//end of main class
