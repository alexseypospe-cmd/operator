public class Main {
    public static void main(String[] args) {
        // задание 1
        int age = 10;
        if (age >= 18) {
            System.out.println("Ты совершеннолетний!");
        } else {
            System.out.println("Ты не достиг совершеннолетия!");
        }
        // задание 2
        int temperature = 9;
        if (temperature <= 5) {
            System.out.println("На улице " + temperature + " °С холодно, нужно надеть шапку.");
        } else {
            System.out.println("На улице " + temperature + " °C тепло, можно идти без шапки.");
        }
        // задание 3
        int speed = 59;
        if (speed >= 60) {
            System.out.println("Если скорость " + speed + " км/ч то придется заплатить штраф!");
        } else {
            System.out.println("Если скорость " + speed + " км/ч то можно ездить спокойно.");
        }
        // задание 4
        int agePeople = 26;
        if (agePeople >= 2 && agePeople <= 6) {
            System.out.println("Если возраст человека равен " + agePeople + " то ему нужно ходить в детский сад.");
        }
        else if (agePeople >= 7 && agePeople <= 17) {
            System.out.println("Если возраст человека равен " + agePeople + " то ему нужно ходить в школу.");
        }
        else if (agePeople >= 18 && agePeople <= 24) {
            System.out.println("Если возраст человека равен " + agePeople + " то ему нужно ходить в университет.");
        }
        else {
            System.out.println("Eсли возраст человека равен " + agePeople + " то ему пора ходить на работу.");
        }
        // задание 5
        int childAge = 14;
        if (childAge < 5){
            System.out.println("Если возраст ребенка равен "+childAge+" то ему нельзя кататься на атракционе");
        }
        if (childAge >= 5 && childAge < 14){
            System.out.println("Если возраст ребенка равен "+childAge+" то ему можно кататься только в сопровождении взрослого.");

        }
        else {
            System.out.println("Если возраст ребенка равен "+childAge+" то ему можно кататься без сопровождения взрослого.");
        }
        //  задание 6
        int placeVan =40;
        if (placeVan < 60){
            System.out.println("В вагоне есть сидячие  места");
        }
        else if (placeVan >= 60 && placeVan < 102){
            System.out.println("В вагоне есть только стоячие места");
        }
        else {
            System.out.println("Все места в вагоне заняты");
        }
        // задание 7
        int a = 2;
        int b = 35;
        int c = 100;
        if (a == b && b == c){
            System.out.println("Все числа равны");
        }
        else if (a > b && a > c) {
            System.out.println("Число " + a + " наибольшее");
        }
        else if (b >a && b > c){
            System.out.println("Число "+b+" наибольшее");
        }
        else {
            System.out.println("Число "+c+" наибольшее");
        }

    }
    }
