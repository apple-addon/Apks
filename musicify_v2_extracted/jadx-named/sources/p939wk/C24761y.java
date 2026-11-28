package p939wk;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;

/* JADX INFO: renamed from: wk.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24761y implements InterfaceC24732G {

    /* JADX INFO: renamed from: a */
    public final OutputStream f84298a;

    /* JADX INFO: renamed from: b */
    public final C24735J f84299b;

    public C24761y(OutputStream outputStream, C24735J c24735j) {
        this.f84298a = outputStream;
        this.f84299b = c24735j;
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public final void mo10959a0(C24742f source, long j10) throws IOException {
        C19981l.m26525g(source, "source");
        C0938x.m1638l(source.f84259b, 0L, j10);
        while (j10 > 0) {
            this.f84299b.mo30776f();
            C24729D c24729d = source.f84258a;
            C19981l.m26522d(c24729d);
            int iMin = (int) Math.min(j10, c24729d.f84226c - c24729d.f84225b);
            this.f84298a.write(c24729d.f84224a, c24729d.f84225b, iMin);
            int i10 = c24729d.f84225b + iMin;
            c24729d.f84225b = i10;
            long j11 = iMin;
            j10 -= j11;
            source.f84259b -= j11;
            if (i10 == c24729d.f84226c) {
                source.f84258a = c24729d.m30749a();
                C24730E.m30753a(c24729d);
            }
        }
    }

    @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f84298a.close();
    }

    @Override // p939wk.InterfaceC24732G, java.io.Flushable
    public final void flush() throws IOException {
        this.f84298a.flush();
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: q */
    public final C24735J mo28326q() {
        return this.f84299b;
    }

    public final String toString() {
        return "sink(" + this.f84298a + ')';
    }
}
