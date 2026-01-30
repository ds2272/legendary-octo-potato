package music;

public class SongNode {

    private Song song;
    private SongNode next;

    public SongNode(Song song, SongNode next) {
        this.song = song;
        this.next = next;
    }

    public Song getSong() {
        return song;
    }

    public void setSong(Song song) {
        this.song = song;
    }

    public SongNode getNext() {
        return next;
    }

    public void setNext(SongNode next) {
        this.next = next;
    }
}
