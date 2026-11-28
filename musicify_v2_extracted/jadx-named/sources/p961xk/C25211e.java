package p961xk;

import java.io.IOException;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p939wk.AbstractC24750n;
import p939wk.C24742f;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: xk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25211e extends AbstractC24750n {

    /* JADX INFO: renamed from: b */
    public final long f86010b;

    /* JADX INFO: renamed from: c */
    public final boolean f86011c;

    /* JADX INFO: renamed from: d */
    public long f86012d;

    public C25211e(InterfaceC24734I interfaceC24734I, long j10, boolean z10) {
        super(interfaceC24734I);
        this.f86010b = j10;
        this.f86011c = z10;
    }

    @Override // p939wk.AbstractC24750n, p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) throws IOException {
        C19981l.m26525g(sink, "sink");
        long j11 = this.f86012d;
        long j12 = this.f86010b;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f86011c) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long jMo395m0 = super.mo395m0(sink, j10);
        if (jMo395m0 != -1) {
            this.f86012d += jMo395m0;
        }
        long j14 = this.f86012d;
        if ((j14 >= j12 || jMo395m0 != -1) && j14 <= j12) {
            return jMo395m0;
        }
        if (jMo395m0 > 0 && j14 > j12) {
            long j15 = sink.f84259b - (j14 - j12);
            C24742f c24742f = new C24742f();
            c24742f.m30795f0(sink);
            sink.mo10959a0(c24742f, j15);
            c24742f.m30790a();
        }
        StringBuilder sbM3021g = C1787a.m3021g(j12, "expected ", " bytes but got ");
        sbM3021g.append(this.f86012d);
        throw new IOException(sbM3021g.toString());
    }
}
