class BatteryBank extends HardwareDevice implements CloudConnectable {
    public BatteryBank(String id, double voltage, double temperature) {
        super(id, voltage, temperature);
    }

    @Override
    public void monitorEnergy() {
        System.out.println("Battery " + id + " đang xả điện ở mức: " + voltage + "V");
    }

    @Override
    public void connectToCloud() {
        System.out.println("Battery " + id + " đang gửi dữ liệu qua sóng Wifi...");
    }
}

class CloudBillingService implements CloudConnectable {
    @Override
    public void connectToCloud() {
        System.out.println("Billing Service đang kết nối API bảo mật tới Cloud...");
    }
}

public class MainGrid {
    public static void main(String[] args) {
        CloudConnectable[] cloudNodes = { new BatteryBank("BB01", 30, 100), new CloudBillingService() };

        for (CloudConnectable cloudNode : cloudNodes) {
            cloudNode.connectToCloud();
        }
    }
}