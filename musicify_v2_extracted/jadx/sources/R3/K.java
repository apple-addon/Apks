package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface K {

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends K> {
        void c(T t9);
    }

    boolean a(androidx.media3.exoplayer.f fVar);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j10);
}
