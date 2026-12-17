public class Codage {
	
	public static String decoder(String s) {
		String[] coupe = s.split("##");
		StringBuilder sb = new StringBuilder();
		
		for(String ss : coupe) {
			sb.append(ss + "\n");
		}
		
		return sb.toString();
	}
	
	public static String coder(String s) {
		return (s.replace("\n", "##"));
	}
}
