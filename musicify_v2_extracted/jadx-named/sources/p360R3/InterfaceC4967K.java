package p360R3;

import androidx.media3.exoplayer.C9229f;

/* JADX INFO: renamed from: R3.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4967K {

    /* JADX INFO: renamed from: R3.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends InterfaceC4967K> {
        /* JADX INFO: renamed from: c */
        void mo5359c(T t9);
    }

    /* JADX INFO: renamed from: a */
    boolean mo5351a(C9229f c9229f);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j10);
}
