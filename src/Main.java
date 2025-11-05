// Человек убирает комнаты разными способами.

public class Main {
    public static void main(String[] args) {
        Flat flat = new Flat(new Room[]{
                new Room("Кухня", 70),
                new Room("Спальня", 40),
                new Room("Ванная", 80)
        });

        Person person = new Person("Алексей", new Broom("Веник"));

        // Выбираем стратегию уборки (см паттерн Strategy)
        CleaningStrategy broomCleaning = new BroomCleaning();
        CleaningStrategy washCleaning = new WashingMachineCleaning();

        System.out.println("=== Начало уборки ===");

        for (Room room : flat.rooms) {
            System.out.println("\nЗахожу в комнату: " + room.name);

            // выбрал стратегию в зависимости от типа комнаты
            if (room.name.equalsIgnoreCase("Ванная")) {
                person.clean(room, washCleaning);
            } else {
                person.clean(room, broomCleaning);
            }

            System.out.println("Текущее состояние: загрязнение " + room.pollutionLevel + "%");
        }

        System.out.println("\n=== Уборка завершена ===");
        // но уборка завершена не до конца! Задача для тренировка --- завершить уборку до конца.
    }
}

class Flat {
    Room[] rooms;

    public Flat(Room[] rooms) {
        this.rooms = rooms;
    }
}

class Room {
    String name;
    int pollutionLevel;

    public Room(String name, int pollutionLevel) {
        this.name = name;
        this.pollutionLevel = pollutionLevel;
    }

    public void reducePollution(int value) {
        pollutionLevel = Math.max(0, pollutionLevel - value);
    }
}

class Person {
    String name;
    Broom broom;

    public Person(String name, Broom broom) {
        this.name = name;
        this.broom = broom;
    }

    public void clean(Room room, CleaningStrategy strategy) {
        strategy.clean(this, room);
    }
}

class Broom {
    String name;

    public Broom(String name) {
        this.name = name;
    }
}


interface CleaningStrategy {
    void clean(Person person, Room room);
}

// стратегия №1 (см паттерн Strategy)
class BroomCleaning implements CleaningStrategy {
    public void clean(Person person, Room room) {
        System.out.println(person.name + " подметает комнату веником \"" + person.broom.name + "\"");
        room.reducePollution(30);
    }
}

// конкретная стратегия №2 (см. паттерн Strategy)
class WashingMachineCleaning implements CleaningStrategy {
    WashingMachine machine = new WashingMachine("Bosch 3000");

    public void clean(Person person, Room room) {
        System.out.println(person.name + " включает стиральную машину " + machine.name);
        // отличие в том, что больше reduce!
        room.reducePollution(50);
    }
}

class WashingMachine {
    String name;

    public WashingMachine(String name) {
        this.name = name;
    }
}
