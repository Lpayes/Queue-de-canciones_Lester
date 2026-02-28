package queueHandler.handler;

public class App {
    public static void main(String[] args) {
        PlaylistManager manager = new PlaylistManager();

        // Agrego mi musica
        manager.addSong(new Song("La Bondad de Dios", "Job Gonzalez", 7, 2));
        manager.addSong(new Song("Danzando", "Gateway Worship", 5, 1));
        manager.addSong(new Song("Alaba", "Elevation Worship", 10, 2));
        manager.addSong(new Song("Tumbas a Jardines", "Elevation Worship", 8, 1));

        // Aca Inicia la simulación
        manager.startPlayback();
    }
}