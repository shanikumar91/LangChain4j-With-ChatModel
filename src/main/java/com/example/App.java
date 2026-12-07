package com.example;
import com.example.service.ChatHelper;
import java.util.Scanner;
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------Welcome to ChatBot--------");
        System.out.println("Start conversation with ChatBot.....");
        System.out.println("Press any time 'quit' to exit ");
        System.out.println();

        while (true){
            System.out.print("You: ");
            String input = sc.nextLine();
            if(input.trim().equalsIgnoreCase("quit")){
                System.out.println("Exiting ChatBot...");
                System.out.println("Thank you for using ChatBot");
                break;
            }
            String response = ChatHelper.getResponse(input);
            System.out.println("ChatBot: " + response);

        }
    }
}
