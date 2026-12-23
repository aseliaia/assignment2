public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    public static void main(String[] args) {
        Artist a1 = new Artist("Kairat", "pop", 2005);
        check("Artist normal name", a1.getName().equals("Kairat"));
        check("Artist active in 2020", a1.isActiveIn(2020));

        Song s1 = new Song("Track 1", a1, 185);
        s1.play();
        check("Song duration 185 -> 3:05", s1.duration().equals("3:05"));
        check("Song like works after play", s1.like() && s1.getLikes() == 1);

        Artist aBoundary1 = new Artist("Old", "rock", 1900);
        Artist aBoundary2 = new Artist("New", "pop", 2026);
        check("Artist debutYear 1900 valid", aBoundary1.getDebutYear() == 1900);
        check("Artist debutYear 2026 valid", aBoundary2.getDebutYear() == 2026);
        check("Artist active exact debut year", aBoundary1.isActiveIn(1900));

        Playlist pBoundary = new Playlist("Cap", 0);
        check("Playlist capacity < 1 becomes 1", pBoundary.getCapacity() == 1);

        Artist aInvalid = new Artist("  ", null, 1899);
        check("Invalid artist name -> Unknown artist", aInvalid.getName().equals("Unknown artist"));
        check("Invalid artist year -> 0", aInvalid.getDebutYear() == 0);

        Song sInvalid = new Song(null, null, 4000);
        check("Invalid song title -> Untitled", sInvalid.getTitle().equals("Untitled"));
        check("Invalid song seconds -> 0", sInvalid.getSeconds() == 0);
        check("Song like without play -> false", !sInvalid.like());

        Playlist pTest = new Playlist("Test", 5);
        pTest.add(s1);
        check("Duplicate song add -> false", !pTest.add(s1));
        check("Remove out of bounds -> null", pTest.remove(5) == null);

        Song[] arr = pTest.getSongs();
        arr[0] = null;
        check("getSongs() returns a copy", pTest.get(0) == s1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
