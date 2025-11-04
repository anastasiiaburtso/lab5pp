package persistence;

// Потім знадобиться список приладів
// import model.Appliance;
// import java.util.List;

//"Кістяк" (skeleton) для класу, що відповідає за збереження та завантаження даних.

public class FileManager {

    private String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
        System.out.println("[FileManager] Створено екземпляр. Файл: " + filePath);
    }

    // Заглушка для методу збереження
    public void saveData(/* List<Appliance> appliances */) {
        System.out.println("...[FileManager Логіка] Збереження списку приладів у файл " + filePath + "...");
        // Згодом тут буде реальна логіка
    }

    // Заглушка для методу завантаження
    public Object loadData() { // Повертатиме List<Appliance> в Завданні 3
        System.out.println("...[FileManager Логіка] Завантаження списку приладів з файлу " + filePath + "...");
        // Згодом тут буде реалізування
        return null; // Повертаємо null як заглушку
    }
}