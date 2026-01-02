package edu.janiru;

abstract class Units {

    protected UnitFrame unitFrame;

    public Units(String unitName) {
        this.unitFrame = new UnitFrame(unitName);
    }

    public void deploy() {
        unitFrame.setVisible(true);
    }

    public void reciveChat() {
        unitFrame.reciveChat();
    }

    public void checkAreaClearance() {
        unitFrame.reciveAreaClearStatus();
    }

    public void updateSliderValues() {
        unitFrame.reciverSliderValues();
    }

    public void disableFunctions() {
        unitFrame.disableElements();
    }

    public void enableFunctions() {
        unitFrame.enableElements();
    }

    public void updateLog(String logText) {
        unitFrame.updatelog(logText);
    }
}

class Tank extends Units {

    public Tank() {
        super("Tank");
    }
}

class Submarine extends Units {

    public Submarine() {
        super("Submarine");
    }
}

class Helicopter extends Units {

    public Helicopter() {
        super("Helicopter");
    }
}

class MainController {

    MainControllerFrame controllerUnit = new MainControllerFrame();

    private final Units[] unitsArray = new Units[100];
    private int nextIndex = 0;

    public void addUnit(Units units) {
        unitsArray[nextIndex++] = units;
    }

    public void deployUnits() {
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.deploy();
        }
        controllerUnit.setVisible(true);
    }

    public void setChat(String chat) {
        Main.mainComs.updateChat(chat);
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.reciveChat();
        }
        controllerUnit.reciveChat();
    }

    public void setAreaClearedStatus(int status) {
        Main.mainComs.updateAreaClearedCode(status);
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.checkAreaClearance();
        }
    }

    public void setsliderValues(int values) {
        Main.mainComs.updatesliderValues(values);
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.updateSliderValues();
        }
    }

    public void disableFunctions() {
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.disableFunctions();
        }
    }

    public void enableFunctions() {
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.enableFunctions();
        }
    }

    public void updateLog(String logText) {
        for (int i = 0; i < nextIndex; i++) {
            Units ob = unitsArray[i];
            ob.updateLog(logText);
        }
    }

    public void updateUnitInfo() {
        controllerUnit.unitsInfoUpdate();
    }

    public void setEmergencyMessege(String message, int level, int unit) {
        controllerUnit.EStatus(message, level, unit);
    }

    public void setEmergencyMessegeStop() {
        controllerUnit.tankEStatusStop();
    }
}

public class Main {

    public static MainController controlRoom = new MainController();
    public static CommunicationCenter mainComs = new CommunicationCenter();

    public static void main(String[] args) {
        controlRoom.addUnit(new Tank());
        controlRoom.addUnit(new Submarine());
        controlRoom.addUnit(new Helicopter());
        controlRoom.deployUnits();
    }

}
