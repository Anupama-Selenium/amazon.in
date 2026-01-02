package utils;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.search.FlagTerm;

public class ReadEmail implements Constants {
	
	public static EmailDetailsPojo readLatestMail() throws Exception {
		Properties props = new Properties();
		props.put("mail.store.protocol", "imaps");
		props.put("mail.imaps.host", Constants.host);
		props.put("mail.imaps.port", "993");
		props.put("mail.imaps.ssl.enable", "true");

		Session session = Session.getInstance(props);
		Store store = session.getStore("imaps");
		store.connect(Constants.host, Constants.username, Constants.appPassword);

		Folder inbox = store.getFolder("INBOX");
		inbox.open(Folder.READ_ONLY);

		// Read only unread email (optional)
		int messageCount = inbox.getMessageCount();
		
		if(messageCount==0)
		{
			throw new RuntimeException("No unread emails found");
		}
		System.out.println("Total Unread Emails: " + messageCount);

		// Read latest email 
		Message message = inbox.getMessage(messageCount);
		// Body Content
		String body = getTextFromMessage(message);
		// Subject
		String subject = message.getSubject();
		// From Address
		Address[] fromAddresses = message.getFrom();
		String from = ((InternetAddress) fromAddresses[0]).getAddress();
		
		EmailDetailsPojo email = new EmailDetailsPojo();
		email.setBody(body);
		email.setFrom(from);
		email.setSubject(subject);
		email.setPasscode(body.replaceAll("(?s).*?(\\d{6}).*", "$1"));
		
		inbox.close(false);
		store.close();
		return email;
	}

	private static String getTextFromMessage(Message message) throws Exception {
		if (message.isMimeType("text/plain")) {
			return message.getContent().toString();
		}

		if (message.isMimeType("multipart/*")) {
			Multipart multipart = (Multipart) message.getContent();
			for (int i = 0; i < multipart.getCount(); i++) {
				BodyPart bodyPart = multipart.getBodyPart(i);
				if (bodyPart.isMimeType("text/plain")) {
					return bodyPart.getContent().toString();
				}
			}
		}
		return "";
	}
}
