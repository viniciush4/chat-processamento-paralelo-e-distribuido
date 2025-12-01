package br.ufes.inf.nemo.chatserver;

import java.util.ArrayList;
import java.util.List;

import br.ufes.inf.nemo.chat.*;

public class ChatRoomImpl implements ChatRoom {

	List<Message> listaMensagens = new ArrayList<Message>();
	
	
	/**
	 * Retorna o número atribuído à última mensagem recebida. 
	 * 
	 * @return número atribuído à última mensagem recebida
	 * @throws java.rmi.RemoteException
	 */
	public int lastMessageNumber() throws java.rmi.RemoteException{
		return this.listaMensagens.size();
		
	}

	/**
	 * Retorna a lista de mensagens desde a mensagem especificada.
	 * 
	 * O cliente deve chamar esta operação periodicamente.
	 * 
	 * @param fromMessage número da primeira mensagem a ser retornada
	 * @return lista de mensagens desde a mensagem de número fromMessage (pode ser vazia)
	 * @throws java.rmi.RemoteException
	 */
	public java.util.List<Message> getMessages(int fromMessage) throws java.rmi.RemoteException{
		return new ArrayList<>(this.listaMensagens.subList(fromMessage, this.listaMensagens.size()));
		
	}
	
	/**
	 * Posta uma mensagem no chat.
	 * 
	 * @param message
	 * @return
	 * @throws java.rmi.RemoteException
	 */
	public void postMessage(Message msg) throws java.rmi.RemoteException{
		this.listaMensagens.add(msg);
	}

}
