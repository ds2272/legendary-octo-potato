package music;

/** 
 * Darsh Srivastava 
 * 
 * @author Jeremy Hui
 * @author Vian Miranda
 * @author kmascola (updated January 2024)
 */
public class Playlist {
    private SongNode last; 	// reference to the last node in the Circular Linked List
    private int size; 		// the number of SongNodes (songs) in this Playlist

    public Playlist() {
        this(null, 0);
    }

    public Playlist(SongNode last, int size) {
        this.last = last;
        this.size = size;
    }

    public SongNode getLast() { return last; }
    public void setLast(SongNode last) { this.last = last; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    /** METHOD 1 */
    public void add(Song s) {
        SongNode newNode = new SongNode(s, null);

        if (last == null) {
            newNode.setNext(newNode);
            last = newNode;
        } else {
            newNode.setNext(last.next());
            last.setNext(newNode);
            last = newNode;
        }
        size++;
    }

    /** METHOD 2 */
    public boolean add(int position, Song s) {
        if (position < 1 || position > size + 1) return false;

        SongNode newNode = new SongNode(s, null);

        if (size == 0) {
            newNode.setNext(newNode);
            last = newNode;
        } else if (position == 1) {
            newNode.setNext(last.next());
            last.setNext(newNode);
        } else if (position == size + 1) {
            newNode.setNext(last.next());
            last.setNext(newNode);
            last = newNode;
        } else {
            SongNode curr = last.next();
            for (int i = 1; i < position - 1; i++) {
                curr = curr.next();
            }
            newNode.setNext(curr.next());
            curr.setNext(newNode);
        }

        size++;
        return true;
    }

    /** METHOD 3 */
    public boolean remove(Song s) {
        if (last == null) return false;

        boolean removed = false;
        SongNode curr = last.next();
        SongNode prev = last;
        int count = size;

        while (count > 0) {
            if (curr.song().equals(s)) {
                removed = true;
                size--;

                if (curr == last && curr == last.next()) {
                    last = null;
                    return true;
                }

                prev.setNext(curr.next());
                if (curr == last) last = prev;
                curr = prev.next();
            } else {
                prev = curr;
                curr = curr.next();
            }
            count--;
        }
        return removed;
    }
}
