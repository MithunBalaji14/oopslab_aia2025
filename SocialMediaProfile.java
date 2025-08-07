// SocialMediaProfile.java
public class SocialMediaProfile {
    // Member variables
    private String username;
    private String bio;
    private int followers;

    // Set profile details
    public void setDetails(String username, String bio, int followers) {
        this.username = username;
        this.bio = bio;
        this.followers = followers;
    }

    // Display profile
    public void displayProfile() {
        System.out.println("Username: @" + username);
        System.out.println("Bio: " + bio);
        System.out.println("Followers: " + followers);
    }

    // Simulate gaining a follower
    public void gainFollower() {
        followers++;
        System.out.println("@" + username + " gained a follower! Total: " + followers);
    }

    public static void main(String[] args) {
        // Create two profiles
        SocialMediaProfile user1 = new SocialMediaProfile();
        SocialMediaProfile user2 = new SocialMediaProfile();

        // Set details
        user1.setDetails("alice_dev", "Java Programmer", 150);
        user2.setDetails("bob_coder", "Python Enthusiast", 200);

        // Display profiles
        System.out.println("=== User 1 ===");
        user1.displayProfile();

        System.out.println("\n=== User 2 ===");
        user2.displayProfile();

        // Simulate gaining followers
        user1.gainFollower();
        user2.gainFollower();
    }
}