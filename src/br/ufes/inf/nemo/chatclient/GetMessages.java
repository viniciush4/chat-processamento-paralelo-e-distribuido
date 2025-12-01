package br.ufes.inf.nemo.chatclient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import br.ufes.inf.nemo.chat.ChatRoom;
import br.ufes.inf.nemo.chat.Message;

public class GetMessages {

	public static void main(String[] args) {
		String host = (args.length < 1) ? "localhost" : args[0];
		
		try {
		    Registry registry = LocateRegistry.getRegistry(host);
		    ChatRoom room = (ChatRoom) registry.lookup("ChatRoom");
		    		    
		    for (Message m : room.getMessages(0))
		    		System.out.println(m.getSender() + ": " + m.getContent());
		    
		} catch (Exception e) {
		    System.err.println("Client exception: " + e.toString());
		    e.printStackTrace();
		}

	}

}
