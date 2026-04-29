public class Main {
    public static void main(String[] args) {
        Secret secret = new Secret();
        char[] set = "0123456789".toCharArray();
        char[] password = "0000000000000000".toCharArray();

        char[] test = password;
        // assuming password length is 16
        for (int i = 0; i < 16; i++) { 
            long maxTime = 0;
            char guess = ' ';

            for(int j = 0; j < set.length; j++) {
                test[i] = set[j];
                long startTime = System.currentTimeMillis();
                secret.verifyPassword(new String(test));

                long timeTaken = System.currentTimeMillis() - startTime;
                if(timeTaken > maxTime) {
                   maxTime = timeTaken;
                   guess = set[j];
                }
            }
            password[i] = guess;
        }
        System.out.println("Password: " + new String(password) + "\n" 
			+ "Secret: " + secret.getSecret());
    }
}