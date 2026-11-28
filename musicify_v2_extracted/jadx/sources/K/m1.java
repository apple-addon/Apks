package K;

import com.google.android.exoplayer2.util.Log;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p447w1.C6559n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends O0.i.c implements p291o1.B, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p1 f9745L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f9746M;

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        p447w1.H.r(l);
        C6559n c6559n = new C6559n(new k1(this, 0), new l1(this, 0));
        if (this.f9746M) {
            p447w1.K<C6559n> k10 = p447w1.D.f80086v;
            p445vi.l<Object> lVar = p447w1.H.f80111a[13];
            l.d(k10, c6559n);
        } else {
            p447w1.K<C6559n> k11 = p447w1.D.f80085u;
            p445vi.l<Object> lVar2 = p447w1.H.f80111a[12];
            l.d(k11, c6559n);
        }
    }

    @Override // p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (this.f9746M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC5472u.v(i10);
    }

    @Override // p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (!this.f9746M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC5472u.o(i10);
    }

    @Override // p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (!this.f9746M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC5472u.f(i10);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        p378s7.x.c(j10, this.f9746M ? O.D0.Vertical : O.D0.Horizontal);
        boolean z11 = this.f9746M;
        int iH = Log.LOG_LEVEL_OFF;
        int iG = z11 ? Integer.MAX_VALUE : O1.a.g(j10);
        if (this.f9746M) {
            iH = O1.a.h(j10);
        }
        p252m1.y0 y0VarZ = z10.z(O1.a.a(j10, 0, iH, 0, iG, 5));
        int i10 = y0VarZ.f65019a;
        int iH2 = O1.a.h(j10);
        if (i10 > iH2) {
            i10 = iH2;
        }
        int i11 = y0VarZ.f65020b;
        int iG2 = O1.a.g(j10);
        if (i11 > iG2) {
            i11 = iG2;
        }
        int i12 = y0VarZ.f65020b - i11;
        int i13 = y0VarZ.f65019a - i10;
        if (!this.f9746M) {
            i12 = i13;
        }
        this.f9745L.f(i12);
        this.f9745L.f9760b.f(this.f9746M ? i11 : i10);
        this.f9745L.f9761c.f(this.f9746M ? y0VarZ.f65020b : y0VarZ.f65019a);
        return interfaceC5440d0.G0(i10, i11, p042bi.y.f36259a, new j1(this, i12, y0VarZ));
    }

    @Override // p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (this.f9746M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC5472u.x(i10);
    }
}
