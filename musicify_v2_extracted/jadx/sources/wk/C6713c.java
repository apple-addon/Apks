package wk;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: renamed from: wk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6713c implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f82409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f82410b;

    public C6713c(H h3, y yVar) {
        this.f82409a = h3;
        this.f82410b = yVar;
    }

    @Override // wk.G
    public final void a0(C6716f source, long j10) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        E0.x.l(source.f82414b, 0L, j10);
        while (true) {
            long j11 = 0;
            if (j10 <= 0) {
                return;
            }
            D d10 = source.f82413a;
            kotlin.jvm.internal.l.d(d10);
            while (j11 < 65536) {
                j11 += (long) (d10.f82382c - d10.f82381b);
                if (j11 >= j10) {
                    j11 = j10;
                    break;
                } else {
                    d10 = d10.f82385f;
                    kotlin.jvm.internal.l.d(d10);
                }
            }
            y yVar = this.f82410b;
            H h3 = this.f82409a;
            h3.h();
            try {
                try {
                    yVar.a0(source, j11);
                    Unit unit = Unit.f62964a;
                    if (h3.i()) {
                        throw h3.k(null);
                    }
                    j10 -= j11;
                } catch (IOException e10) {
                    if (!h3.i()) {
                        throw e10;
                    }
                    throw h3.k(e10);
                }
            } catch (Throwable th2) {
                h3.i();
                throw th2;
            }
        }
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        y yVar = this.f82410b;
        H h3 = this.f82409a;
        h3.h();
        try {
            try {
                yVar.close();
                Unit unit = Unit.f62964a;
                if (h3.i()) {
                    throw h3.k(null);
                }
            } catch (IOException e10) {
                if (!h3.i()) {
                    throw e10;
                }
                throw h3.k(e10);
            }
        } catch (Throwable th2) {
            h3.i();
            throw th2;
        }
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() throws IOException {
        y yVar = this.f82410b;
        H h3 = this.f82409a;
        h3.h();
        try {
            try {
                yVar.flush();
                Unit unit = Unit.f62964a;
                if (h3.i()) {
                    throw h3.k(null);
                }
            } catch (IOException e10) {
                if (!h3.i()) {
                    throw e10;
                }
                throw h3.k(e10);
            }
        } catch (Throwable th2) {
            h3.i();
            throw th2;
        }
    }

    @Override // wk.G
    public final J q() {
        return this.f82409a;
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.f82410b + ')';
    }
}
