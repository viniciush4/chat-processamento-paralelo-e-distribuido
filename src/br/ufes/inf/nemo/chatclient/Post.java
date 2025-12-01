package br.ufes.inf.nemo.chatclient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

import br.ufes.inf.nemo.chat.ChatRoom;
import br.ufes.inf.nemo.chat.Message;

public class Post {

	public static void main(String[] args) {

		String host = (args.length < 1) ? null : args[0];
		
		try {
		    Registry registry = LocateRegistry.getRegistry(host);
		    ChatRoom room = (ChatRoom) registry.lookup("ChatRoom");
		    
		    @SuppressWarnings("resource")
			Scanner s = new Scanner(System.in);
		    System.out.println("Sender: ");
		    String sender = s.nextLine();
		    System.out.println("Message: ");		    
		    String content = s.nextLine();		    
		    
		    room.postMessage(new Message(content, sender));
		    	
		} catch (Exception e) {
		    System.err.println("Client exception: " + e.toString());
		    e.printStackTrace();
		}
	}

}
