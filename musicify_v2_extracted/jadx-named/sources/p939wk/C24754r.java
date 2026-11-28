package p939wk;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;

/* JADX INFO: renamed from: wk.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24754r implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public final InputStream f84292a;

    /* JADX INFO: renamed from: b */
    public final C24735J f84293b;

    public C24754r(InputStream input, C24735J timeout) {
        C19981l.m26525g(input, "input");
        C19981l.m26525g(timeout, "timeout");
        this.f84292a = input;
        this.f84293b = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f84292a.close();
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) throws IOException {
        C19981l.m26525g(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
        }
        try {
            this.f84293b.mo30776f();
            C24729D c24729dM30789S = sink.m30789S(1);
            int i10 = this.f84292a.read(c24729dM30789S.f84224a, c24729dM30789S.f84226c, (int) Math.min(j10, 8192 - c24729dM30789S.f84226c));
            if (i10 != -1) {
                c24729dM30789S.f84226c += i10;
                long j11 = i10;
                sink.f84259b += j11;
                return j11;
            }
            if (c24729dM30789S.f84225b != c24729dM30789S.f84226c) {
                return -1L;
            }
            sink.f84258a = c24729dM30789S.m30749a();
            C24730E.m30753a(c24729dM30789S);
            return -1L;
        } catch (AssertionError e10) {
            if (C24758v.m30836c(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f84293b;
    }

    public final String toString() {
        return "source(" + this.f84292a + ')';
    }
}
