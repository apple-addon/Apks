package wk;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f82447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f82448b;

    public r(InputStream input, J timeout) {
        kotlin.jvm.internal.l.g(input, "input");
        kotlin.jvm.internal.l.g(timeout, "timeout");
        this.f82447a = input;
        this.f82448b = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f82447a.close();
    }

    @Override // wk.I
    public final long m0(C6716f sink, long j10) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
        }
        try {
            this.f82448b.f();
            D dS = sink.S(1);
            int i10 = this.f82447a.read(dS.f82380a, dS.f82382c, (int) Math.min(j10, 8192 - dS.f82382c));
            if (i10 != -1) {
                dS.f82382c += i10;
                long j11 = i10;
                sink.f82414b += j11;
                return j11;
            }
            if (dS.f82381b != dS.f82382c) {
                return -1L;
            }
            sink.f82413a = dS.a();
            E.a(dS);
            return -1L;
        } catch (AssertionError e10) {
            if (v.c(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // wk.I
    public final J q() {
        return this.f82448b;
    }

    public final String toString() {
        return "source(" + this.f82447a + ')';
    }
}
