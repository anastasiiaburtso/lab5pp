package command;

import service.DeviceManager;

public class ExitCommand implements Command {
    private final DeviceManager deviceManager;

    public ExitCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        deviceManager.exit();
    }
}