// Объявление публичного класса Main
public class Main {
    
    // Объявление главного метода main - точки входа в программу
    public static void main(String[] args) {
        
        // Создание объекта thread1 класса TextThread с передачей текста в конструктор
        TextThread thread1 = new TextThread("Быть или не быть, вот в чём вопрос.");
        
        TextThread thread2 = new TextThread("Я мыслю, следовательно, существую.");
      
        TextThread thread3 = new TextThread("Три вещи никогда не возвращаются обратно: время, слово, возможность.");
        
        TextThread thread4 = new TextThread("Знание — сила.");
        
        TextThread thread5 = new TextThread("Не ошибается тот, кто ничего не делает.");
        
        TextThread thread6 = new TextThread("Ваше время ограничено, не тратьте его, живя чужой жизнью.");
        
        TextThread thread7 = new TextThread("Сложнее всего начать действовать, все остальное зависит от упорства.");
        
        // Запуск первого потока (вызов метода start приводит к выполнению метода run в новом потоке)
        thread1.start();
        
        thread2.start();
        
        thread3.start();
        
        thread4.start();
        
        thread5.start();
        
        thread6.start();
        
        thread7.start();
    }
}

// Объявление класса TextThread, который наследуется от класса Thread (является потоком)
class TextThread extends Thread {
    
    // Объявление приватного строкового поля text для хранения текста, переданного в конструктор
    private String text;
    
    // Конструктор класса TextThread, принимающий строковый параметр text
    public TextThread(String text) {
        // Присваивание значения параметра text полю this.text текущего объекта
        this.text = text;
    }
    
    // Объявление синхронизированного метода printText (одновременно только один поток может его выполнять)
    private synchronized void printText() {
        // Вывод на консоль строки "Поток ID: " и идентификатора текущего потока (число)
        System.out.println("Поток ID: " + Thread.currentThread().getId());
        // Вывод на консоль значения поля text (текста, переданного в конструктор)
        System.out.println(text);
        // Вывод на консоль пустой строки для отделения вывода одного потока от другого
        System.out.println();
    }
    
    // Переопределение метода run из класса Thread (здесь описывается, что делает поток)
    @Override
    public void run() {
        // Вызов синхронизированного метода printText для вывода ID потока и текста
        printText();
    }
}
