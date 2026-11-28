package wk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f82435a;

    public m(G delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f82435a = delegate;
    }

    @Override // wk.G
    public void a0(C6716f source, long j10) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        this.f82435a.a0(source, j10);
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f82435a.close();
    }

    @Override // wk.G, java.io.Flushable
    public void flush() throws IOException {
        this.f82435a.flush();
    }

    @Override // wk.G
    public final J q() {
        return this.f82435a.q();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f82435a + ')';
    }
}
