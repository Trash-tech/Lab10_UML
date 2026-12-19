package uis;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Номер курса: ");
            int id = Integer.parseInt(input.nextLine().trim());
            System.out.print("Название курса: ");
            String name = input.nextLine().trim();
            System.out.print("Часов в неделю: ");
            double hours = Double.parseDouble(input.nextLine().trim().replace(',', '.'));
            if (name.isEmpty() || !Double.isFinite(hours) || hours <= 0) {
                System.out.println("Укажите название курса и положительное число часов.");
                return;
            }
            Course course = new Course(id, name, hours);
            System.out.println("Курс №" + course.id + " «" + course.name
                    + "», часов в неделю: " + course.weeklyDuration);
        } catch (NumberFormatException e) {
            System.out.println("Введите целый номер курса и числовое количество часов.");
        }
    }
}
