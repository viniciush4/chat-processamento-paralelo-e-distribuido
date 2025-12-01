package br.ufes.inf.nemo.chat;

public interface ChatRoom extends java.rmi.Remote	 {

	/**
	 * Retorna o número atribuído à última mensagem recebida. 
	 * 
	 * @return número atribuído à última mensagem recebida
	 * @throws java.rmi.RemoteException
	 */
	int lastMessageNumber() 
			throws java.rmi.RemoteException;

	/**
	 * Retorna a lista de mensagens desde a mensagem especificada.
	 * 
	 * O cliente deve chamar esta operação periodicamente.
	 * 
	 * @param fromMessage número da primeira mensagem a ser retornada
	 * @return lista de mensagens desde a mensagem de número fromMessage (pode ser vazia)
	 * @throws java.rmi.RemoteException
	 */
	java.util.List<Message> getMessages(int fromMessage)
			throws java.rmi.RemoteException;
	
	/**
	 * Posta uma mensagem no chat.
	 * 
	 * @param message
	 * @return
	 * @throws java.rmi.RemoteException
	 */
	void postMessage(Message msg)
			throws java.rmi.RemoteException;
	
}

