public class Main {
    public static void main(String[] args) {
        // задание 1
        int age = 20;
        if (age >= 18) {
            System.out.println("Если возраст человека равен "+age+" , то он совершеннолетний!");
        } else {
            System.out.println("Если возраст человека равен "+age+" , то он не достиг совершеннолетия, нужно немного подождать!");
        }
        // задание 2
        int temperature = 9;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов , нужно надеть шапку.");
        } else {
            System.out.println("На улице " + temperature + " градусов , можно идти без шапки.");
        }
        // задание 3
        int speed = 59;
        if (speed >= 60) {
            System.out.println("Если скорость " + speed + " км/ч , то придется заплатить штраф!");
        } else {
            System.out.println("Если скорость " + speed + " км/ч , то можно ездить спокойно.");
        }
        // задание 4
        int agePeople = 26;
        if (agePeople >= 2 && agePeople <= 6) {
            System.out.println("Если возраст человека равен " + agePeople + "  то ему нужно ходить в детский сад.");
        }
        else if (agePeople >= 7 && agePeople <= 17) {
            System.out.println("Если возраст человека равен " + agePeople + " то ему нужно ходить в школу.");
        }
        else if (agePeople >= 18 && agePeople <= 24) {
            System.out.println("Если возраст человека равен " + agePeople + " то ему нужно ходить в университет.");
        }
        else {
            System.out.println("Eсли возраст человека равен " + agePeople + " то ему нужно ходить на работу.");
        }
        // задание 5
        int childAge = 14;
        if (childAge < 5){
            System.out.println("Если возраст ребенка равен "+childAge+" то ему нельзя кататься на атракционе");
        }
        if (childAge >= 5 && childAge < 14){
            System.out.println("Если возраст ребенка равен "+childAge+" то ему можно кататься в сопровождении взрослого.");

        }
        else {
            System.out.println("Если возраст ребенка равен "+childAge+" то ему можно кататься без сопровождения взрослого.");
        }
        // задание 6
        int placeVan = 70;
        if (placeVan < 102){
            System.out.println("В вагоне есть места!");
        }
        if (placeVan < 60){
            System.out.println("В вагоне есть сидячие  места.");
        }
        else if (placeVan >= 60 && placeVan < 102){
            System.out.println("В вагоне есть только стоячие места.");
        }
        else {
            System.out.println("Все места в вагоне заняты!");
        }
        // задание 7
        int one = 400;
        int two = 330;
        int three = 500;
        if ( one == two && two == three){
            System.out.println("Все числа равны.");
        }
        else if ( one > two &&  one > three) {
            System.out.println("Число one = "+one+" большее.");
        }
        else if (two > one && two > three){
            System.out.println("Число two = "+two+ " большее.");
        }
        else {
            System.out.println("Число three = "+three+" большее.");
        }

    }
    }
