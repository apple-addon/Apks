package p450w4;

import C3.C1005x;
import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import F3.m;
import J3.C1365w;
import Z3.M;
import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import p509z3.A;
import p509z3.InterfaceC7050m;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f80244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.a f80245b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f80250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f80251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f80252i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80247d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80248e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f80249f = d0.f1725f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f80246c = new K();

    public q(M m10, n.a aVar) {
        this.f80244a = m10;
        this.f80245b = aVar;
    }

    @Override // Z3.M
    public final int c(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
        if (this.f80250g == null) {
            return this.f80244a.c(interfaceC7050m, i10, z10);
        }
        h(i10);
        int i11 = interfaceC7050m.read(this.f80249f, this.f80248e, i10);
        if (i11 != -1) {
            this.f80248e += i11;
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // Z3.M
    public final void d(K k10, int i10, int i11) {
        if (this.f80250g == null) {
            this.f80244a.d(k10, i10, i11);
            return;
        }
        h(i10);
        k10.k(this.f80249f, this.f80248e, i10);
        this.f80248e += i10;
    }

    @Override // Z3.M
    public final void e(final long j10, final int i10, int i11, int i12, M.a aVar) {
        int i13;
        if (this.f80250g == null) {
            this.f80244a.e(j10, i10, i11, i12, aVar);
            return;
        }
        m.m("DRM on subtitles is not supported", aVar == null);
        int i14 = (this.f80248e - i12) - i11;
        try {
            i13 = i14;
            try {
                this.f80250g.b(this.f80249f, i13, i11, n.b.f80234c, new InterfaceC0997o() { // from class: w4.p
                    @Override // C3.InterfaceC0997o
                    public final void accept(Object obj) {
                        c cVar = (c) obj;
                        q qVar = this.f80241a;
                        qVar.f80251h.getClass();
                        byte[] bArrA = b.a(cVar.f80210a, cVar.f80212c);
                        K k10 = qVar.f80246c;
                        k10.getClass();
                        k10.L(bArrA, bArrA.length);
                        qVar.f80244a.b(bArrA.length, k10);
                        long j11 = cVar.f80211b;
                        long j12 = j10;
                        if (j11 == C.TIME_UNSET) {
                            m.y(qVar.f80251h.f86920t == Long.MAX_VALUE);
                        } else {
                            long j13 = qVar.f80251h.f86920t;
                            j12 = j13 == Long.MAX_VALUE ? j12 + j11 : j11 + j13;
                        }
                        qVar.f80244a.e(j12, i10 | 1, bArrA.length, 0, null);
                    }
                });
            } catch (RuntimeException e10) {
                e = e10;
                RuntimeException runtimeException = e;
                if (!this.f80252i) {
                    throw runtimeException;
                }
                C1005x.h("Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e11) {
            e = e11;
            i13 = i14;
        }
        int i15 = i13 + i11;
        this.f80247d = i15;
        if (i15 == this.f80248e) {
            this.f80247d = 0;
            this.f80248e = 0;
        }
    }

    @Override // Z3.M
    public final void f(r rVar) {
        rVar.f86915o.getClass();
        String str = rVar.f86915o;
        m.n(A.h(str) == 3);
        boolean zEquals = rVar.equals(this.f80251h);
        n.a aVar = this.f80245b;
        if (!zEquals) {
            this.f80251h = rVar;
            this.f80250g = aVar.a(rVar) ? aVar.c(rVar) : null;
        }
        n nVar = this.f80250g;
        M m10 = this.f80244a;
        if (nVar == null) {
            m10.f(rVar);
            return;
        }
        r.a aVarA = rVar.a();
        aVarA.f86959n = A.n("application/x-media3-cues");
        aVarA.f86956j = str;
        aVarA.f86964s = Long.MAX_VALUE;
        aVarA.f86937L = aVar.b(rVar);
        C1365w.a(aVarA, m10);
    }

    public final void h(int i10) {
        int length = this.f80249f.length;
        int i11 = this.f80248e;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f80247d;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f80249f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f80247d, bArr2, 0, i12);
        this.f80247d = 0;
        this.f80248e = i12;
        this.f80249f = bArr2;
    }
}
