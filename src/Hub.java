public class Hub<T> {
    private T device;

    public void storeDevice(T device){
        this.device=device;
    };
    public T getDevice(){
        return device;
    }
    public void statusReport() {
        if (device == null) {
            System.out.println("No device connected.");
        } else {
            System.out.println("Device connected: " + device.toString());
        }
    }
}
