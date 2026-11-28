package Y5;

import V0.C2559z;
import kotlin.Unit;
import p042bi.y;
import p252m1.I0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5453k;
import p252m1.InterfaceC5472u;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.H;
import p291o1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends O0.i.c implements p291o1.r, B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public b f26763L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public O0.c f26764M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public InterfaceC5453k f26765Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f26766T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C2559z f26767U;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f26768a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0 y0Var) {
            super(1);
            this.f26768a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a.k(aVar, this.f26768a, 0, 0);
            return Unit.f62964a;
        }
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.B
    public final int h(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (this.f26763L.h() == 9205357640488583168L) {
            return interfaceC5472u.v(i10);
        }
        int iV = interfaceC5472u.v(O1.a.g(s2(O1.b.b(0, i10, 7))));
        return Math.max(p347qi.a.b(U0.f.d(r2(J2.a.b(iV, i10)))), iV);
    }

    @Override // p291o1.r
    public final void i(H h3) {
        X0.a aVar = h3.f66522a;
        long jR2 = r2(aVar.c());
        O0.c cVar = this.f26764M;
        p198j6.d dVar = w.f26788b;
        long jB = (((long) p347qi.a.b(U0.f.d(jR2))) << 32) | (((long) p347qi.a.b(U0.f.b(jR2))) & 4294967295L);
        long jC = aVar.c();
        long jA = cVar.a(jB, (((long) p347qi.a.b(U0.f.d(jC))) << 32) | (((long) p347qi.a.b(U0.f.b(jC))) & 4294967295L), h3.getLayoutDirection());
        float f10 = (int) (jA >> 32);
        float f11 = (int) (jA & 4294967295L);
        aVar.f25367b.f25374a.a(f10, f11);
        this.f26763L.g(h3, jR2, this.f26766T, this.f26767U);
        aVar.f25367b.f25374a.a(-f10, -f11);
        h3.Z1();
    }

    @Override // p291o1.B
    public final int k(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (this.f26763L.h() == 9205357640488583168L) {
            return interfaceC5472u.o(i10);
        }
        int iO = interfaceC5472u.o(O1.a.h(s2(O1.b.b(i10, 0, 13))));
        return Math.max(p347qi.a.b(U0.f.b(r2(J2.a.b(i10, iO)))), iO);
    }

    @Override // p291o1.B
    public final int n(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (this.f26763L.h() == 9205357640488583168L) {
            return interfaceC5472u.f(i10);
        }
        int iF = interfaceC5472u.f(O1.a.h(s2(O1.b.b(i10, 0, 13))));
        return Math.max(p347qi.a.b(U0.f.b(r2(J2.a.b(i10, iF)))), iF);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        y0 y0VarZ = z10.z(s2(j10));
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, y.f36259a, new a(y0VarZ));
    }

    public final long r2(long j10) {
        if (U0.f.e(j10)) {
            return 0L;
        }
        long jH = this.f26763L.h();
        if (jH != 9205357640488583168L) {
            float fD = U0.f.d(jH);
            if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                fD = U0.f.d(j10);
            }
            float fB = U0.f.b(jH);
            if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                fB = U0.f.b(j10);
            }
            long jB = J2.a.b(fD, fB);
            long jA = this.f26765Q.a(jB, j10);
            int i10 = I0.f64836a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jA >> 32));
            if (!Float.isInfinite(fIntBitsToFloat) && !Float.isNaN(fIntBitsToFloat)) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & jA));
                if (!Float.isInfinite(fIntBitsToFloat2) && !Float.isNaN(fIntBitsToFloat2)) {
                    return F2.a.o(jB, jA);
                }
            }
        }
        return j10;
    }

    @Override // p291o1.B
    public final int s(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (this.f26763L.h() == 9205357640488583168L) {
            return interfaceC5472u.x(i10);
        }
        int iX = interfaceC5472u.x(O1.a.g(s2(O1.b.b(0, i10, 7))));
        return Math.max(p347qi.a.b(U0.f.d(r2(J2.a.b(iX, i10)))), iX);
    }

    public final long s2(long j10) {
        float fJ;
        int i10;
        float fG;
        boolean zF = O1.a.f(j10);
        boolean zE = O1.a.e(j10);
        if (!zF || !zE) {
            boolean z10 = O1.a.d(j10) && O1.a.c(j10);
            long jH = this.f26763L.h();
            if (jH != 9205357640488583168L) {
                if (!z10 || (!zF && !zE)) {
                    float fD = U0.f.d(jH);
                    float fB = U0.f.b(jH);
                    if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                        fJ = O1.a.j(j10);
                    } else {
                        p198j6.d dVar = w.f26788b;
                        fJ = p425ui.j.g(fD, O1.a.j(j10), O1.a.h(j10));
                    }
                    if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                        i10 = O1.a.i(j10);
                    } else {
                        p198j6.d dVar2 = w.f26788b;
                        fG = p425ui.j.g(fB, O1.a.i(j10), O1.a.g(j10));
                    }
                    long jR2 = r2(J2.a.b(fJ, fG));
                    return O1.a.a(j10, O1.b.g(p347qi.a.b(U0.f.d(jR2)), j10), 0, O1.b.f(p347qi.a.b(U0.f.b(jR2)), j10), 0, 10);
                }
                fJ = O1.a.h(j10);
                i10 = O1.a.g(j10);
                fG = i10;
                long jR3 = r2(J2.a.b(fJ, fG));
                return O1.a.a(j10, O1.b.g(p347qi.a.b(U0.f.d(jR3)), j10), 0, O1.b.f(p347qi.a.b(U0.f.b(jR3)), j10), 0, 10);
            }
            if (z10) {
                return O1.a.a(j10, O1.a.h(j10), 0, O1.a.g(j10), 0, 10);
            }
        }
        return j10;
    }
}
