package Challenge6;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int option = 0;

        LinkedList<Ninja> NinjaList = new LinkedList<>();
        Ninja Naruto = new Ninja("Naruto", "Konoha", 32);
        Ninja Sasuke = new Ninja("Sasuke", "Konoha", 33);
        Ninja Gaara = new Ninja("Gaara", "Areira", 34);
        Ninja Nagato = new Ninja("Nagato", "Chuva", 40);
        Ninja Deidara = new Ninja("Deidara", "Areia", 35);
        Ninja Orochimaru = new Ninja("Orochimaru", "Som", 70);
        Ninja Kaguya = new Ninja("Kaguya", "Unknown", 1000);

        NinjaList.add(Naruto);
        NinjaList.add(Sasuke);
        NinjaList.add(Gaara);
        NinjaList.add(Nagato);
        NinjaList.add(Deidara);
        NinjaList.add(Orochimaru);
        NinjaList.add(Kaguya);

        do{
            System.out.println("-----------------------------------");
            System.out.println("1 - Adicionar Ninjas");
            System.out.println("2 - Listar Ninjas");
            System.out.println("3-  Remover Ninjas");
            System.out.println("4 - sair");
            System.out.println("-----------------------------------");
            Scanner scanner = new Scanner(System.in);
            option = scanner.nextInt();
            switch(option){
                case 1:
                    System.out.println("-----------------------------------");
                    System.out.println("Qual é o Nome do Novo Ninja?");
                    String Name = scanner.nextLine();
                    System.out.println("Qual é a vila do "+ Name+"?");
                    String Village = scanner.nextLine();
                    System.out.println("Qual é a idade do "+ Name+" de "+Village+"?");
                    int Age = scanner.nextInt();
                    Ninja ninja = new Ninja(Name, Village, Age);
                    NinjaList.addFirst( ninja);
                    System.out.println(NinjaList);
                    System.out.println("-----------------------------------");
                    break;
                case 2:
                    System.out.println("-----------------------------------");
                    System.out.println(NinjaList);
                    System.out.println("-----------------------------------");
                    break;
                case 3:
                    System.out.println("-----------------------------------");
                    System.out.println("Tem certeza que quer remover "+ NinjaList.peek()+"? 1 ou 2");
                    if(scanner.nextInt() == 1)
                        NinjaList.removeFirst();
                    else
                        System.out.println(NinjaList.peek() + " Não foi removido");
                    System.out.println(NinjaList);
                    System.out.println("-----------------------------------");
                    break;
                case 4:
                    System.out.println("Volte sempre");
                    break;
                default:
                    System.out.println("Error");
                    break;
            }
        }while(option!= 4);
    }
}
