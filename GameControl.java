abstract class GameControl {
    private String controllerType;

    public void setController(String controllerType) {
        this.controllerType = controllerType;
    }

    public String getControllerType() {
        return this.controllerType;
    }

    public abstract String getInputType();
}
