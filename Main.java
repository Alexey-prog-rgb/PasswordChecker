package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        PasswordChecker pc = new PasswordChecker();
        while(true){
            try{
                System.out.print("Введите минимальную длину пароля: ");
                int min = scan.nextInt();
                pc.setMinLength(min);

                System.out.print("Введите максимальную длину пароля: ");
                int max = scan.nextInt();
                pc.setMaxLength(max);

                System.out.print("Введите рароль или end: ");
                String s = scan.next();
                    if(s.equals("end")){
                        break;
                    }
                    boolean result = pc.verify(s);
                    if(result){
                        System.out.println("Надёжный пароль!");
                    }else{
                        System.out.println("Слабый пароль!");
                    }
            }catch(IllegalArgumentException e){
                System.out.println("Ошибка в конфигурации PasswordChecker: " + e);
                System.exit(1);
            }catch(IllegalStateException e){
                System.out.println("Не установлены параметры проверки PasswordChecker: "+ e);
                System.exit(1);
            }catch(Exception e){
                System.out.println("Ошибка: " + e);
                System.exit(1);
            }

        }
    }
}