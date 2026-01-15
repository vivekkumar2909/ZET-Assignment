public class Main {
    public static void main(String[] args) {
        GameControl controller = new VRController();
        controller.setController("VR");
        System.out.println(controller.getControllerType());
        System.out.println(controller.getInputType());
    }
}
