package edu.janiru;

public class CommunicationCenter {

    private String Chat = "";
    private String tankLog = "";
    private String submarineLog = "";
    private String helicopterLog = "";
    private int areaClearedCode = 0;
    private int sliderValues = 0;
    private int tankHealth = 100;
    private int tankFuel = 100;
    private int tankAmmo = 100;
    private int submarineHealth = 100;
    private int submarineFuel = 100;
    private int submarineAmmo = 100;
    private int helicopterHealth = 100;
    private int helicopterFuel = 100;
    private int helicopterAmmo = 100;

    //Setters///////////////////////
    public void updateChat(String chat) {
        this.Chat = chat;
    }

    //Logs
    public void updateTankLog(String tankLog) {
        this.tankLog = tankLog;
    }
    public void updateSubmarineLog(String submarineLog) {
        this.submarineLog = submarineLog;
    }
    public void updateHelicopterLog(String helicopterLog) {
        this.helicopterLog = helicopterLog;
    }

    //Area Cleared
    public void updateAreaClearedCode(int areaClearedCode) {
        this.areaClearedCode = areaClearedCode;
    }

    //Slider Values
    public void updatesliderValues(int sliderValues) {
        this.sliderValues = sliderValues;
    }

    //Unit Infomations
    public void setTankHealth(int tankHealth) {
        this.tankHealth = tankHealth;
    }

    public void setHelicopterHealth(int helicopterHealth) {
        this.helicopterHealth = helicopterHealth;
    }

    public void setSubmarineHealth(int submarineHealth) {
        this.submarineHealth = submarineHealth;
    }

    public void setTankAmmo(int tankAmmo) {
        this.tankAmmo = tankAmmo;
    }

    public void setHelicopterAmmo(int helicopterAmmo) {
        this.helicopterAmmo = helicopterAmmo;
    }

    public void setSubmarineAmmo(int submarineAmmo) {
        this.submarineAmmo = submarineAmmo;
    }

    public void setTankFuel(int tankFuel) {
        this.tankFuel = tankFuel;
    }

    public void setHelicopterFuel(int helicopterFuel) {
        this.helicopterFuel = helicopterFuel;
    }

    public void setSubmarineFuel(int submarineFuel) {
        this.submarineFuel = submarineFuel;
    }

    //Getters///////////////////////
    //Main Chat
    public String reciveChat() {
        return Chat;
    }

    //Logs
    public String reciveTankLog() {
        return tankLog;
    }
    public String reciveHelicopterLog() {
        return helicopterLog;
    }
    public String reciveSubmarineLog() {
        return submarineLog;
    }

    //Area cleared
    public int reciveChatAreaClearedCode() {
        return areaClearedCode;
    }

    public int reciversliderValues() {
        return sliderValues;
    }

    //Units info
    public int getTankHelth() {
        return tankHealth;
    }

    public int getHelicopterHelth() {
        return helicopterHealth;
    }

    public int getSubmarineHelth() {
        return submarineHealth;
    }

    public int getTankFuel() {
        return tankFuel;
    }

    public int getHelicopterFuel() {
        return helicopterFuel;
    }

    public int getSubmarineFuel() {
        return submarineFuel;
    }

    public int getTankAmmo() {
        return tankAmmo;
    }

    public int getHelicopterAmmo() {
        return helicopterAmmo;
    }

    public int getSubmarineAmmo() {
        return submarineAmmo;
    }
}
