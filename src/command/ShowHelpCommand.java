package command;

import service.DeviceManager;

public class ShowHelpCommand implements Command {
    private final DeviceManager deviceManager;

    public ShowHelpCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Довідка'");
        deviceManager.showHelp();
    }
}