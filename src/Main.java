public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Artists & Songs ===");
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Darkhan Juzz", "indie", 2016);
        Artist invalidArtist = new Artist("", null, 1800);

        System.out.println("Valid artist 1: " + artist1);
        System.out.println("Valid artist 2: " + artist2);
        System.out.println("Invalid artist: " + invalidArtist);

        Song s1 = new Song("Assel", artist1, 185);
        Song s2 = new Song("Midnight Steppe", artist1, 210);
        Song s3 = new Song("Uide", artist2, 240);
        Song s4 = new Song("Almaty", artist2, 195);
        Song invalidSong = new Song("   ", null, -50);

        System.out.println("Invalid song: " + invalidSong);

        System.out.println("\n=== 2. Playlists & Shared Song ===");
        Playlist p1 = new Playlist("Morning Vibe", 5);
        Playlist p2 = new Playlist("Evening Chill", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();

        s1.like();
        s1.like();
        s2.like();

        p1.printReport();
        System.out.println();
        p2.printReport();

        System.out.println("\nProof shared song plays match: p1=" + p1.get(0).getPlays() + ", p2=" + p2.get(0).getPlays());

        System.out.println("\n=== 3. moveUp, remove, mostPlayed ===");
        p1.moveUp(2);
        System.out.println("After moveUp(2):");
        p1.printReport();

        Song removed = p1.remove(1);
        System.out.println("Removed: " + removed.getTitle());
        p1.printReport();

        System.out.println("Most played in p1: " + p1.mostPlayed());

        System.out.println("\n=== 4. Proof getSongs() returns a copy ===");
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("Modified copy[0] to null. Original p1.get(0) is still: " + p1.get(0).getTitle());
    }
}
