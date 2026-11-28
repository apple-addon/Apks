package wk;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: renamed from: wk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6714d implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f82411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f82412b;

    public C6714d(H h3, r rVar) {
        this.f82411a = h3;
        this.f82412b = rVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        r rVar = this.f82412b;
        H h3 = this.f82411a;
        h3.h();
        try {
            try {
                rVar.close();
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

    @Override // wk.I
    public final long m0(C6716f sink, long j10) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        r rVar = this.f82412b;
        H h3 = this.f82411a;
        h3.h();
        try {
            try {
                long jM0 = rVar.m0(sink, j10);
                if (h3.i()) {
                    throw h3.k(null);
                }
                return jM0;
            } catch (IOException e10) {
                if (h3.i()) {
                    throw h3.k(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            h3.i();
            throw th2;
        }
    }

    @Override // wk.I
    public final J q() {
        return this.f82411a;
    }

    public final String toString() {
        return "AsyncTimeout.source(" + this.f82412b + ')';
    }
}
