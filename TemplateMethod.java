import java.util.Scanner;

abstract class Beverage {
    final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    void boilWater() {
        System.out.println("Кипятим воду");
    }

    void pourInCup() {
        System.out.println("Наливаем в чашку");
    }

    abstract void brew();
    abstract void addCondiments();

    boolean customerWantsCondiments() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Хотите добавить ингредиенты? (y/n): ");
        String ans = sc.nextLine().toLowerCase();
        return ans.equals("y");
    }
}

class Tea extends Beverage {
    void brew() { System.out.println("Завариваем чай"); }
    void addCondiments() { System.out.println("Добавляем лимон"); }
}

class Coffee extends Beverage {
    void brew() { System.out.println("Завариваем кофе"); }
    void addCondiments() { System.out.println("Добавляем сахар и молоко"); }
}

class HotChocolate extends Beverage {
    void brew() { System.out.println("Растапливаем шоколад"); }
    void addCondiments() { System.out.println("Добавляем сливки и маршмеллоу"); }
}

public class TemplateMethod {
    public static void main(String[] args) {
        System.out.println("Приготовим чай ");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\n Приготовим кофе ");
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("\n Приготовим горячий шоколад ");
        Beverage choco = new HotChocolate();
        choco.prepareRecipe();
    }
}
