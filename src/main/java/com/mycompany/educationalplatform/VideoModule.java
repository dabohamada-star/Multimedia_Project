package com.mycompany.educationalplatform;

import java.util.ArrayList;
import java.util.Scanner;

public class VideoModule {

    static class Video {
        int id;
        String title;
        String instructor;
        int duration;

        Video(int id, String title, String instructor, int duration) {
            this.id = id;
            this.title = title;
            this.instructor = instructor;
            this.duration = duration;
        }
    }

    static ArrayList<Video> videos = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Video Module =====");
            System.out.println("1. Add Video");
            System.out.println("2. View Videos");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    addVideo();
                    break;
                case 2:
                    viewVideos();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    static void addVideo() {

        System.out.print("Enter ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Title: ");
        String title = input.nextLine();

        System.out.print("Enter Instructor: ");
        String instructor = input.nextLine();

        System.out.print("Enter Duration (minutes): ");
        int duration = input.nextInt();

        videos.add(new Video(id, title, instructor, duration));
        System.out.println("Video added successfully!");
    }

    static void viewVideos() {

        if (videos.isEmpty()) {
            System.out.println("No videos available.");
        } else {
            System.out.println("\n--- Video List ---");
            for (Video v : videos) {
                System.out.println("ID: " + v.id +
                        " | Title: " + v.title +
                        " | Instructor: " + v.instructor +
                        " | Duration: " + v.duration + " min");
            }
        }
    }
}