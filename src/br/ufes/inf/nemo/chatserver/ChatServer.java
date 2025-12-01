package br.ufes.inf.nemo.chatserver;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import br.ufes.inf.nemo.chat.*;

public class ChatServer {
	
	public static void main(String args[]) {
	
		try {
		    ChatRoom obj = new ChatRoomImpl();
		    ChatRoom objref = (ChatRoom) UnicastRemoteObject.exportObject(obj,2004);
		    // Bind the remote object in the registry
		    Registry registry = LocateRegistry.getRegistry("192.168.1.116"); // opcional: host
		    registry.bind("ChatRoom",  objref);
		    System.err.println("Server ready");
		} catch (Exception e) {
		    System.err.println("Server exception: " + e.toString());  e.printStackTrace();
		}      
	
	}

}
