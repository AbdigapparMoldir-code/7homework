import java.util.*;


interface Command {
    void execute();
    void undo();
}


class Light {
    void turnOn() { System.out.println("Свет включен"); }
    void turnOff() { System.out.println("Свет выключен"); }
}

class Door {
    void open() { System.out.println("Дверь открыта"); }
    void close() { System.out.println("Дверь закрыта"); }
}

class Thermostat {
    void increaseTemp() { System.out.println("Температура увеличена"); }
    void decreaseTemp() { System.out.println("Температура уменьшена"); }
}

class TV {
    void turnOn() { System.out.println("Телевизор включен"); }
    void turnOff() { System.out.println("Телевизор выключен"); }
}


class LightOnCommand implements Command {
    private Light light;
    LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.turnOn(); }
    public void undo() { light.turnOff(); }
}

class LightOffCommand implements Command {
    private Light light;
    LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.turnOff(); }
    public void undo() { light.turnOn(); }
}

class DoorOpenCommand implements Command {
    private Door door;
    DoorOpenCommand(Door door) { this.door = door; }
    public void execute() { door.open(); }
    public void undo() { door.close(); }
}

class DoorCloseCommand implements Command {
    private Door door;
    DoorCloseCommand(Door door) { this.door = door; }
    public void execute() { door.close(); }
    public void undo() { door.open(); }
}

class TempIncreaseCommand implements Command {
    private Thermostat thermostat;
    TempIncreaseCommand(Thermostat t) { this.thermostat = t; }
    public void execute() { thermostat.increaseTemp(); }
    public void undo() { thermostat.decreaseTemp(); }
}

class TempDecreaseCommand implements Command {
    private Thermostat thermostat;
    TempDecreaseCommand(Thermostat t) { this.thermostat = t; }
    public void execute() { thermostat.decreaseTemp(); }
    public void undo() { thermostat.increaseTemp(); }
}

class TVOnCommand implements Command {
    private TV tv;
    TVOnCommand(TV tv) { this.tv = tv; }
    public void execute() { tv.turnOn(); }
    public void undo() { tv.turnOff(); }
}

class TVOffCommand implements Command {
    private TV tv;
    TVOffCommand(TV tv) { this.tv = tv; }
    public void execute() { tv.turnOff(); }
    public void undo() { tv.turnOn(); }
}


class RemoteControl {
    private Stack<Command> history = new Stack<>();

    void executeCommand(Command command) {
        command.execute();
        history.push(command);
    }

    void undoLast() {
        if (history.isEmpty()) {
            System.out.println("Нет команд для отмены");
            return;
        }
        Command last = history.pop();
        last.undo();
    }
}


public class CommandPattern {
    public static void main(String[] args) {
        Light light = new Light();
        Door door = new Door();
        Thermostat t = new Thermostat();
        TV tv = new TV();

        RemoteControl remote = new RemoteControl();

        remote.executeCommand(new LightOnCommand(light));
        remote.executeCommand(new DoorOpenCommand(door));
        remote.executeCommand(new TempIncreaseCommand(t));
        remote.executeCommand(new TVOnCommand(tv));

        System.out.println("\n Отмена ");
        remote.undoLast();
        remote.undoLast();
        remote.undoLast();
        remote.undoLast();
        remote.undoLast();
    }
}
