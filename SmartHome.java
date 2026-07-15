package smarthome_appliances;

abstract class Appliance {
    String applianceName;
    int hoursUsed;

    Appliance(String applianceName, int hoursUsed) {
        this.applianceName = applianceName;
        this.hoursUsed = hoursUsed;
    }

    abstract double calculatePowerConsumption();
}

class Fan extends Appliance {
    Fan(String applianceName, int hoursUsed) {
        super(applianceName, hoursUsed);
    }

    double calculatePowerConsumption() {
        return 75 * hoursUsed;
    }
}

class AirConditioner extends Appliance {
    AirConditioner(String applianceName, int hoursUsed) {
        super(applianceName, hoursUsed);
    }

    double calculatePowerConsumption() {
        return 1500 * hoursUsed;
    }
}

class WashingMachine extends Appliance {
    WashingMachine(String applianceName, int hoursUsed) {
        super(applianceName, hoursUsed);
    }

    double calculatePowerConsumption() {
        return 500 * hoursUsed;
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Appliance[] appliances = {
            new Fan("Ceiling Fan", 5),
            new AirConditioner("LG AC", 4),
            new WashingMachine("Samsung", 2)
        };

        for (Appliance a : appliances) {
            System.out.println("Appliance : " + a.applianceName);
            System.out.println("Power Consumed : " + a.calculatePowerConsumption() + " Watts");
        }
    }
}
