package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface G extends java.io.Closeable, java.io.Flushable {
    void a0(wk.C6716f r1, long r2) throws java.io.IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws java.io.IOException;

    void flush() throws java.io.IOException;

    wk.J q();
}
