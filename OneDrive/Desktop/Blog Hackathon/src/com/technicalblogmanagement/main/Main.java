package com.technicalblogmanagement.main;

import java.util.Scanner;

public class Main {

    public static void menu(Scanner sc){

        int choice;

        do{

            System.out.println("=============================================================");
            System.out.println("                 TECHENICAL BLOG & lIST MANAGER              ")
            System.out.println("=============================================================");

            System.out.println("1. Blog Management");
            System.out.println("2. Custom List Management");
            System.out.println("3. Blog List Operations");
            System.out.println("4. Exit");
            System.out.println();

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice){

                case 1:

                    System.out.println("=============================================================");
                    System.out.println("                         BLOG MANAGEMENT                     ")
                    System.out.println("=============================================================");

                    do {
                        System.out.println("1. Add Blog");
                        System.out.println("2. Display All Blogs");
                        System.out.println("3. View Blog Details");
                        System.out.println("4. Edit Blog ");
                        System.out.println("5. Delete Blog");
                        System.out.println("6. Search Blog");
                        System.out.println("7. Back");


                        System.out.println("Enter choice: ");
                        int choice2 = sc.nextInt();

                        switch (choice){

                            case 1:
                        }
                    }
                    while(choice != 7);



            }
        }while(choice != 4);



    }

    public static void addBlog(Scanner sc){

        System.out.print("Enter ID: ");
        int blod_id = sc.nextInt();

        System.out.print("Enter title")
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



    }
}
