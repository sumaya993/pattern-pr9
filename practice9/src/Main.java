class RoomBookingSystem {
    public void bookRoom(String name) {
        System.out.println("Номер забронирован для " + name);
    }

    public void cancelRoom(String name) {
        System.out.println("Бронирование номера для " + name + " отменено");
    }
}

class RestaurantSystem {
    public void bookTable(String name) {
        System.out.println("Столик забронирован для " + name);
    }

    public void orderFood(String name) {
        System.out.println(name + " заказал блюда из ресторана");
    }

    public void callTaxi(String name) {
        System.out.println("Такси заказано для " + name);
    }
}

class EventManagementSystem {
    public void bookHall(String name) {
        System.out.println("Конференц-зал забронирован для мероприятия " + name);
    }

    public void orderEquipment(String name) {
        System.out.println("Оборудование заказано для мероприятия " + name);
    }
}

class CleaningService {
    public void scheduleCleaning(String name) {
        System.out.println("Уборка запланирована для номера " + name);
    }

    public void cleanNow(String name) {
        System.out.println("Срочная уборка выполнена в номере " + name);
    }
}

class HotelFacade {
    private RoomBookingSystem room;
    private RestaurantSystem rest;
    private EventManagementSystem event;
    private CleaningService clean;

    public HotelFacade() {
        room = new RoomBookingSystem();
        rest = new RestaurantSystem();
        event = new EventManagementSystem();
        clean = new CleaningService();
    }

    public void bookRoomWithService(String name) {
        System.out.println("\n--- Бронирование номера с услугами ---");
        room.bookRoom(name);
        rest.orderFood(name);
        clean.scheduleCleaning(name);
        System.out.println("Комплексное бронирование завершено для " + name);
    }

    public void organizeEvent(String name) {
        System.out.println("\n--- Организация мероприятия ---");
        event.bookHall(name);
        event.orderEquipment(name);
        room.bookRoom(name);
        System.out.println("Мероприятие \"" + name + "\" успешно организовано");
    }

    public void dinnerWithTaxi(String name) {
        System.out.println("\n--- Ужин с заказом такси ---");
        rest.bookTable(name);
        rest.callTaxi(name);
        System.out.println(name + " завершил визит в ресторан");
    }

    public void cancelAll(String name) {
        System.out.println("\n--- Отмена всех бронирований ---");
        room.cancelRoom(name);
        System.out.println("Все заказы для " + name + " отменены");
    }

    public void urgentCleaning(String name) {
        System.out.println("\n--- Срочная уборка ---");
        clean.cleanNow(name);
    }
}

public class Main {
    public static void main(String[] args) {
        HotelFacade hotel = new HotelFacade();

        hotel.bookRoomWithService("Дильназ");
        hotel.organizeEvent("Мадияр Конференция");
        hotel.dinnerWithTaxi("Сумая");
        hotel.urgentCleaning("Жеңіс");
        hotel.cancelAll("Дильназ");
    }
}