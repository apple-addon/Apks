package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface K {

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends R3.K> {
        void c(T r1);
    }

    boolean a(androidx.media3.exoplayer.f r1);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long r1);
}
