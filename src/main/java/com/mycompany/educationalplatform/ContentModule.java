package com.mycompany.educationalplatform;

import java.util.ArrayList;
import java.util.Scanner;

public class ContentModule {

    enum ContentType {
        VIDEO, IMAGE, FILE
    }

    static class Content {
        int id;
        String title;
        ContentType type;
        String lessonName;
        String uploader;
        String resourceLink;

        Content(int id, String title, ContentType type, String lessonName, String uploader, String resourceLink) {
            this.id = id;
            this.title = title;
            this.type = type;
            this.lessonName = lessonName;
            this.uploader = uploader;
            this.resourceLink = resourceLink;
        }
    }

    static ArrayList<Content> contents = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n===== Content Management Module =====");
            System.out.println("1. Add Content");
            System.out.println("2. View Contents");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addContent();
                    break;
                case 2:
                    viewContents();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);
    }

    static void addContent() {
        System.out.print("Enter Content ID: ");
        while (!input.hasNextInt()) {
            System.out.print("Invalid input. Enter numeric ID: ");
            input.nextLine();
        }
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Content Title: ");
        String title = input.nextLine();

        System.out.print("Enter Lesson Name: ");
        String lessonName = input.nextLine();

        System.out.print("Enter Uploader (Teacher Name): ");
        String uploader = input.nextLine();

        System.out.println("Select Content Type:");
        System.out.println("1) VIDEO");
        System.out.println("2) IMAGE");
        System.out.println("3) FILE");
        System.out.print("Your choice: ");

        int typeChoice;
        while (!input.hasNextInt()) {
            System.out.print("Invalid input. Choose 1, 2, or 3: ");
            input.nextLine();
        }
        typeChoice = input.nextInt();
        input.nextLine();

        ContentType type;
        if (typeChoice == 1) type = ContentType.VIDEO;
        else if (typeChoice == 2) type = ContentType.IMAGE;
        else type = ContentType.FILE;

        System.out.print("Enter Resource Link/Path: ");
        String resourceLink = input.nextLine();

        contents.add(new Content(id, title, type, lessonName, uploader, resourceLink));
        System.out.println("Content added successfully!");
    }

    static void viewContents() {
        if (contents.isEmpty()) {
            System.out.println("No content available.");
            return;
        }

        System.out.println("\n--- Available Contents ---");
        for (Content c : contents) {
            System.out.println(
                "ID: " + c.id +
                " | Title: " + c.title +
                " | Type: " + c.type +
                " | Lesson: " + c.lessonName +
                " | Uploader: " + c.uploader +
                " | Link: " + c.resourceLink
            );
        }
    }
}

