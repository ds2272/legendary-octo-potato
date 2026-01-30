package music;
import java.util.*;

/** 
 * 
 * Darsh Srivastava
 * This class represents a library of song playlists.
 * 
 * @author Jeremy Hui
 * @author Vian Miranda
 * @author kmascola (updated Jan 2024)
 */
public class PlaylistLibrary {

    private ArrayList<Playlist> playlistLibrary;

    public PlaylistLibrary() {
        this(null);
    }

    public PlaylistLibrary(ArrayList<Playlist> playlistLibrary) {
        this.playlistLibrary = playlistLibrary;
    }

    /** METHOD 4 */
    private Playlist createPlaylist(String filename) {
        StdIn.setFile(filename);
        Playlist playlist = new Playlist();

        while (StdIn.hasNextLine()) {
            String line = StdIn.readLine();
            String[] data = line.split(",");

            String name = data[0];
            String artist = data[1];
            int year = Integer.parseInt(data[2]);
            int popularity = Integer.parseInt(data[3]);
            String link = data[4];

            Song song = new Song(name, artist, year, popularity, link);
            playlist.add(song);
        }
        return playlist;
    }

    /** METHOD 5 */
    public void addAllPlaylists(String[] filenames) {
        if (playlistLibrary == null) {
            playlistLibrary = new ArrayList<>();
        }

        for (String file : filenames) {
            playlistLibrary.add(createPlaylist(file));
        }
    }

    /** METHOD 6 */
    public void reversePlaylist(int playlistIndex) {
        if (playlistLibrary == null ||
            playlistIndex < 0 || playlistIndex >= playlistLibrary.size())
            return;

        Playlist playlist = playlistLibrary.get(playlistIndex);
        SongNode last = playlist.getLast();
        if (last == null || playlist.getSize() <= 1) return;

        SongNode prev = last;
        SongNode curr = last.next();
        SongNode start = curr;

        do {
            SongNode next = curr.next();
            curr.setNext(prev);
            prev = curr;
            curr = next;
        } while (curr != start);

        playlist.setLast(start);
    }

    /** METHOD 7 */
    public void mergePlaylists(int playlistIndex1, int playlistIndex2) {
        if (playlistLibrary == null ||
            playlistIndex1 < 0 || playlistIndex2 < 0 ||
            playlistIndex1 >= playlistLibrary.size() ||
            playlistIndex2 >= playlistLibrary.size())
            return;

        Playlist p1 = playlistLibrary.get(playlistIndex1);
        Playlist p2 = playlistLibrary.get(playlistIndex2);
        Playlist merged = new Playlist();

        for (Playlist p : new Playlist[]{p1, p2}) {
            if (p.getLast() == null) continue;
            SongNode curr = p.getLast().next();
            do {
                merged.add(curr.song());
                curr = curr.next();
            } while (curr != p.getLast().next());
        }

        playlistLibrary.add(merged);
        sortPlaylist(playlistLibrary.size() - 1);
    }

    /** METHOD 8 */
    public void shufflePlaylist(int playlistIndex) {
        if (playlistLibrary == null ||
            playlistIndex < 0 || playlistIndex >= playlistLibrary.size())
            return;

        Playlist original = playlistLibrary.get(playlistIndex);
        Playlist shuffled = new Playlist();

        while (original.getSize() > 0) {
            int pos = (int)(Math.random() * original.getSize()) + 1;
            SongNode curr = original.getLast().next();
            for (int i = 1; i < pos; i++) curr = curr.next();

            Song song = curr.song();
            original.remove(song);
            shuffled.add(song);
        }

        playlistLibrary.set(playlistIndex, shuffled);
    }

    // ===== DO NOT EDIT BELOW =====

    public void addPlaylist(int playlistIndex, String filename) {
        if (playlistLibrary == null) {
            playlistLibrary = new ArrayList<>();
        }
        if (playlistIndex >= 0 && playlistIndex <= playlistLibrary.size()) {
            playlistLibrary.add(playlistIndex, createPlaylist(filename));
        } else {
            playlistLibrary.add(createPlaylist(filename));
        }
    }

    public boolean removePlaylist(int playlistIndex) {
        if (playlistLibrary == null || playlistIndex >= playlistLibrary.size()) {
            StdOut.printf("Index %d is invalid. No Playlist removed.\n", playlistIndex);
            return false;
        }
        playlistLibrary.remove(playlistIndex);
        return true;
    }

    public boolean insertSong(int playlistIndex, int position, Song song) {
        if (playlistIndex < 0 || playlistIndex >= playlistLibrary.size()) {
            StdOut.printf("Index %d is invalid. %s was not added.\n", playlistIndex, song);
            return false;
        }
        return playlistLibrary.get(playlistIndex).add(position, song);
    }

    public boolean removeSong(int playlistIndex, Song song) {
        if (playlistIndex < 0 || playlistIndex >= playlistLibrary.size()) {
            StdOut.printf("Index %d is invalid. %s was not removed.\n", playlistIndex, song);
            return false;
        }
        return playlistLibrary.get(playlistIndex).remove(song);
    }

    public void sortPlaylist(int playlistIndex) {
        if (playlistIndex < 0 || playlistIndex >= playlistLibrary.size()) {
            StdOut.printf("Index %d is invalid. No Playlist has been sorted.\n", playlistIndex);
            return;
        }
        Playlist playlist = playlistLibrary.get(playlistIndex);
        if (playlist.getSize() <= 1) return;

        SongNode tail = playlist.getLast();
        SongNode head = tail.next();
        tail.setNext(null);
        head = mergeSort(head);

        tail = head;
        while (tail.next() != null) tail = tail.next();
        tail.setNext(head);
        playlist.setLast(tail);
    }

    private static SongNode mergeSort(SongNode head) {
        if (head == null || head.next() == null) return head;
        SongNode mid = getMid(head);
        SongNode midNext = mid.next();
        mid.setNext(null);
        return sort(mergeSort(head), mergeSort(midNext));
    }

    private static SongNode getMid(SongNode head) {
        SongNode slow = head, fast = head;
        while (fast.next() != null && fast.next().next() != null) {
            slow = slow.next();
            fast = fast.next().next();
        }
        return slow;
    }

    private static SongNode sort(SongNode left, SongNode right) {
        if (left == null) return right;
        if (right == null) return left;
        if (left.song().compareTo(right.song()) >= 0) {
            left.setNext(sort(left.next(), right));
            return left;
        } else {
            right.setNext(sort(left, right.next()));
            return right;
        }
    }

    public ArrayList<Playlist> getPlaylists() { return playlistLibrary; }
    public void setPlaylists(ArrayList<Playlist> p) { playlistLibrary = p; }
}
