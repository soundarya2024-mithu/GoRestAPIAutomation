package api.EndPoints;

import java.util.ResourceBundle;

public class BaseClass {
	
	public static ResourceBundle getUrl() {
		ResourceBundle resource=ResourceBundle.getBundle("routes");
		return resource;		
	}
	
	static String Key=getUrl().getString("Key");
	static String Value=getUrl().getString("Value");
	static String post_url=getUrl().getString("post_url");
	static String put_url=getUrl().getString("put_url");
	static String get_url=getUrl().getString("get_url");
	static String delete_url=getUrl().getString("delete_url");

}
