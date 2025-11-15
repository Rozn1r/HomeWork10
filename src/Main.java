//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    public static void main(String[] args) {

        // Задача 1: Ф.И.О. сотрудника
        System.out.println("=== Задача 1: Ф.И.О. сотрудника ===");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;

        System.out.println("Ф. И. О. сотрудника — " + fullName);
        System.out.println();

        // Задача 2: Ф.И.О. заглавными буквами
        System.out.println("=== Задача 2: Ф.И.О. заглавными буквами ===");
        String fullNameUpperCase = fullName.toUpperCase();

        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpperCase);
        System.out.println();

        // Задача 3: Замена символа "ё" на "е"
        System.out.println("=== Задача 3: Замена символа 'ё' на 'е' ===");
        String fullNameWithYo = "Иванов Семён Семёнович";
        String fullNameCorrected = fullNameWithYo.replace('ё', 'е');

        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameCorrected);
    }
}