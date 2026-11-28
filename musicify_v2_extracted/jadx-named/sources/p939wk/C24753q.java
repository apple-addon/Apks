package p939wk;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;

/* JADX INFO: renamed from: wk.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24753q implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public final C24728C f84288a;

    /* JADX INFO: renamed from: b */
    public final Inflater f84289b;

    /* JADX INFO: renamed from: c */
    public int f84290c;

    /* JADX INFO: renamed from: d */
    public boolean f84291d;

    public C24753q(C24728C c24728c, Inflater inflater) {
        this.f84288a = c24728c;
        this.f84289b = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f84291d) {
            return;
        }
        this.f84289b.end();
        this.f84291d = true;
        this.f84288a.close();
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) throws IOException {
        long j11;
        C19981l.m26525g(sink, "sink");
        while (j10 >= 0) {
            if (this.f84291d) {
                throw new IllegalStateException("closed");
            }
            C24728C c24728c = this.f84288a;
            Inflater inflater = this.f84289b;
            if (j10 == 0) {
                j11 = 0;
            } else {
                try {
                    C24729D c24729dM30789S = sink.m30789S(1);
                    int iMin = (int) Math.min(j10, 8192 - c24729dM30789S.f84226c);
                    if (inflater.needsInput() && !c24728c.m30731a()) {
                        C24729D c24729d = c24728c.f84221b.f84258a;
                        C19981l.m26522d(c24729d);
                        int i10 = c24729d.f84226c;
                        int i11 = c24729d.f84225b;
                        int i12 = i10 - i11;
                        this.f84290c = i12;
                        inflater.setInput(c24729d.f84224a, i11, i12);
                    }
                    int iInflate = inflater.inflate(c24729dM30789S.f84224a, c24729dM30789S.f84226c, iMin);
                    int i13 = this.f84290c;
                    if (i13 != 0) {
                        int remaining = i13 - inflater.getRemaining();
                        this.f84290c -= remaining;
                        c24728c.m30745r(remaining);
                    }
                    if (iInflate > 0) {
                        c24729dM30789S.f84226c += iInflate;
                        j11 = iInflate;
                        sink.f84259b += j11;
                    } else {
                        if (c24729dM30789S.f84225b == c24729dM30789S.f84226c) {
                            sink.f84258a = c24729dM30789S.m30749a();
                            C24730E.m30753a(c24729dM30789S);
                        }
                        j11 = 0;
                    }
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            }
            if (j11 > 0) {
                return j11;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (c24728c.m30731a()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f84288a.f84220a.mo26910q();
    }
}
