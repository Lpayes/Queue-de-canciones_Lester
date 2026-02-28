package queueHandler.handler;

import umg.edu.gt.data_structure.queue.manual.QueueLinked;

public class PlaylistManager {
    private QueueLinked<Song> highPriority = new QueueLinked<>();
    private QueueLinked<Song> normalPriority = new QueueLinked<>();
    private int totalSongsPlayed = 0;

    // Lógica para decidir a qué cola va cada canción (SRP)
    public void addSong(Song song) {
        if (song.getPriority() == 1) {
            highPriority.enqueue(song);
        } else {
            normalPriority.enqueue(song);
        }
    }

    public void startPlayback() {
        System.out.println("[LOG] Starting playlist...");
        
        while (!highPriority.isEmpty()) {
            play(highPriority.dequeue());
        }

        while (!normalPriority.isEmpty()) {
            play(normalPriority.dequeue());
        }

        System.out.println("[LOG] Playlist finished.");
        System.out.println("[EXTRA] Total de canciones reproducidas: " + totalSongsPlayed);
    }

    private void play(Song song) {
        System.out.println("[LOG] Now playing: " + song.getTitle() + " - " + song.getArtist() + " (" + song.getDuration() + "s)");
        
        for (int i = 1; i <= song.getDuration(); i++) {
            try {
                Thread.sleep(1000); 
                System.out.println("[LOG] Playing: " + song.getTitle() + " | " + drawBar(i, song.getDuration()) + " " + i + "s / " + song.getDuration() + "s");
            } catch (InterruptedException e) {
                System.out.println("[ERROR] Reproducción interrumpida.");
            }
        }
        totalSongsPlayed++;
        System.out.println("[LOG] Finished: " + song.getTitle() + "\n");
    }

    private String drawBar(int current, int total) {
        StringBuilder bar = new StringBuilder("[");
        int progress = (current * 10) / total;
        for (int i = 0; i < 10; i++) bar.append(i < progress ? "#" : "-");
        return bar.append("]").toString();
    }
}