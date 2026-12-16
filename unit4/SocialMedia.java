import java.util.ArrayList;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileOperator.getStringData(filename);
    }
    
    public int postsWithLength(int minLength) {
        int count = 0;
        for (String post : posts) {
            if (post.length() >= minLength) {
                count++;
            }
        }
        return count;

    }

    public ArrayList<String> postsWithHashtag(String hashtag) {
        ArrayList<String> result = new ArrayList<String>();
        for (String post: posts) {
            if (post.contains("#" + hashtag)) {
                result.add(post);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        SocialMedia sample1 = new SocialMedia("sample1.txt");

        System.out.println("Posts with length greater than or equal to 50: " + sample1.postsWithLength(50));
        System.out.println("Posts with length greather than or equal to 70" + sample1.postsWithLength(70));
        
        System.out.println("\nPosts with Java");
        for (String post : sample1.postsWithHashtag("Java")) {
            System.out.println(post);
        }

        System.out.println("\n=== TESTING SAMPLE2.TXT ===");
        SocialMedia sample2 = new SocialMedia("sample2.txt");

        System.out.println("\n Posts with #EngdgameHype: ");
        for (String post: sample2.postsWithHashtag("EndgameHype")) {
            System.out.println(post);
        }
    }


}

