package bikeproject;

public class RoadBike extends Bike implements RoadParts {

    private int tyreWidth;
    private int postHeight;
    
    @Override
    public int getTyreWidth() {
        return tyreWidth;
    }

    @Override
    public void setTyreWidth(int newValue) {
        tyreWidth = newValue;
    }

    @Override
    public int getPostHeight() {
        return postHeight;
    }

    @Override
    public void setPostHeight(int newValue) {
        postHeight = newValue;
    }
    // Default constructor
    public RoadBike() {
        this("Drop", "Racing", "Treadless", "Razor", 19, 20, 22);
    }

    // Constructor with custom post height
    public RoadBike(int postHeight) {
        this("Drop", "Racing", "Treadless", "Razor", 19, 20, postHeight);
    }

    // Full constructor
    public RoadBike(String handleBars, String frame, String tyres,
                    String seatType, int numGears,
                    int tyreWidth, int postHeight) {

        super(handleBars, frame, tyres, seatType, numGears);

        this.tyreWidth = tyreWidth;
        this.postHeight = postHeight;
    }

//    @Override
//    public void printDescription() {
//
//        super.printDescription();
//
//        System.out.println("This road bike is designed for " + RoadParts.TERRAIN +
//                " and has " + this.tyreWidth
//                + "mm tyres and a post height of " + this.postHeight + ".");
//    }
    @Override
    public void printDescription() {

        super.printDescription();

        System.out.println("This road bike has " + this.tyreWidth
                + "mm tyres and a post height of " + this.postHeight + ".");

        System.out.println("This bike is best for " + RoadParts.TERRAIN);
    }
}