package wk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f82436a;

    public n(I delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f82436a = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f82436a.close();
    }

    @Override // wk.I
    public long m0(C6716f sink, long j10) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        return this.f82436a.m0(sink, j10);
    }

    @Override // wk.I
    public final J q() {
        return this.f82436a.q();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f82436a + ')';
    }
}
