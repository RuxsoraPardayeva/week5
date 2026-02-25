public class BoardingPass {
    private String seatNumber;
    private String gate;
    public BoardingPass(String seatNumber ,String gate){
        this.gate=gate;
        this.seatNumber=seatNumber;
    }

    @Override
    public String toString() {
        return "Boarding Pass [Seat Number: " + seatNumber + ", Gate: " + gate + "]";
    }
    }

