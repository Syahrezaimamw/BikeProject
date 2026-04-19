package bikeproject;

public class BikeDriver {

    public static void main(String[] args) {

        // Creating objects
        RoadBike bike1 = new RoadBike();
        RoadBike bike2 = new RoadBike("Drop", "Tourer", "Semi-grip", "Comfort", 14, 25, 18);
        MountainBike bike3 = new MountainBike();
        Bike bike4 = new Bike();

        // Display descriptions
        bike1.printDescription();
        bike2.printDescription();
        bike3.printDescription();
        bike4.printDescription();
        bike1.setPostHeight(20);
        System.out.println("Updated Post Height: " + bike1.getPostHeight());

    }

}