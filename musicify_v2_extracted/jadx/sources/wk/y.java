package wk;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f82453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f82454b;

    public y(OutputStream outputStream, J j10) {
        this.f82453a = outputStream;
        this.f82454b = j10;
    }

    @Override // wk.G
    public final void a0(C6716f source, long j10) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        E0.x.l(source.f82414b, 0L, j10);
        while (j10 > 0) {
            this.f82454b.f();
            D d10 = source.f82413a;
            kotlin.jvm.internal.l.d(d10);
            int iMin = (int) Math.min(j10, d10.f82382c - d10.f82381b);
            this.f82453a.write(d10.f82380a, d10.f82381b, iMin);
            int i10 = d10.f82381b + iMin;
            d10.f82381b = i10;
            long j11 = iMin;
            j10 -= j11;
            source.f82414b -= j11;
            if (i10 == d10.f82382c) {
                source.f82413a = d10.a();
                E.a(d10);
            }
        }
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f82453a.close();
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() throws IOException {
        this.f82453a.flush();
    }

    @Override // wk.G
    public final J q() {
        return this.f82454b;
    }

    public final String toString() {
        return "sink(" + this.f82453a + ')';
    }
}
