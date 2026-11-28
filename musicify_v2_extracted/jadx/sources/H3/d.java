package H3;

import H3.e;
import p450w4.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface d<I, O, E extends e> {
    void a(long j10);

    void b(l lVar) throws e;

    I dequeueInputBuffer() throws e;

    O dequeueOutputBuffer() throws e;

    void flush();

    void release();
}
