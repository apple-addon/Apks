package H3;

import H3.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface d<I, O, E extends H3.e> {
    void a(long r1);

    void b(p450w4.l r1) throws H3.e;

    I dequeueInputBuffer() throws H3.e;

    O dequeueOutputBuffer() throws H3.e;

    void flush();

    void release();
}
