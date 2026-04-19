package bikeproject;

public class MountainBike extends Bike implements MountainParts {

    private String suspension;
    private String type;
    private int frameSize;

    @Override
    public String getSuspension() {
        return suspension;
    }

    @Override
    public void setSuspension(String newValue) {
        suspension = newValue;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void setType(String newValue) {
        type = newValue;
    }
    // Default constructor
    public MountainBike() {
        this("Bull Horn", "Hardtail", "Maxxis", "dropper", 27,
             "RockShox XC32", "Trail", 19);
    }

    // Parameterized constructor
    public MountainBike(String handleBars, String frame, String tyres,
                        String seatType, int numGears,
                        String suspension, String type, int frameSize) {

        super(handleBars, frame, tyres, seatType, numGears);

        this.suspension = suspension;
        this.type = type;
        this.frameSize = frameSize;
    }

//    @Override
//    public void printDescription() {
//        super.printDescription();
//
//        System.out.println("This mountain bike is a " + this.type +
//                " bike designed for " + MountainParts.TERRAIN +
//                " and has a " + this.suspension +
//                " suspension and a frame size of " + this.frameSize + " inches.");
//    }
    
    @Override
    public void printDescription() {
        super.printDescription();

        System.out.println("This mountain bike is a " + this.type +
                " bike and has a " + this.suspension +
                " suspension and a frame size of " + this.frameSize + " inches.");

        System.out.println("This bike is best for " + MountainParts.TERRAIN);
    }
}