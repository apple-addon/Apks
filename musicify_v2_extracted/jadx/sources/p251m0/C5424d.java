package p251m0;

import Fi.i;
import M0.g;
import Nj.C1727u0;
import U0.d;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p213k0.b;
import p233l0.G0;
import p233l0.m1;
import p233l0.p1;
import p287ni.a;
import p308oi.l;
import p507z1.C7030s;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: m0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5424d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f64684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f64685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f64686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C5430j f64688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f64689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G0 f64690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f64691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p1 f64692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f64693j;

    /* JADX WARN: Multi-variable type inference failed */
    public C5424d(m1 m1Var, Q q2, boolean z10, float f10, C5430j c5430j) {
        this.f64684a = m1Var;
        this.f64685b = q2;
        this.f64686c = z10;
        this.f64687d = f10;
        this.f64688e = c5430j;
        g gVarA = g.a.a();
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            b bVarD = m1Var.d();
            this.f64689f = bVarD;
            this.f64690g = (G0) m1Var.f63329e.getValue();
            Unit unit = Unit.f62964a;
            g.a.d(gVarA, gVarB, lVarE);
            this.f64691h = bVarD.f61739d;
            this.f64693j = bVarD.f61738c.toString();
        } catch (Throwable th2) {
            g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }

    public final void a() {
        if (this.f64693j.length() > 0) {
            b bVar = this.f64689f;
            boolean zD = W.d(bVar.f61739d);
            m1 m1Var = this.f64684a;
            if (zD) {
                m1.i(this.f64684a, "", C1727u0.d((int) (bVar.f61739d >> 32), (int) (this.f64691h & 4294967295L)), !this.f64686c, 4);
            } else {
                m1Var.c();
            }
            this.f64691h = m1Var.d().f61739d;
            this.f64692i = p1.Start;
        }
    }

    public final boolean b() {
        Q q2 = this.f64685b;
        if (q2 != null) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            K1.g gVarI = q2.i((int) (j10 & 4294967295L));
            return gVarI == null || gVarI == K1.g.Ltr;
        }
        return true;
    }

    public final int c(Q q2, int i10) {
        long j10 = this.f64691h;
        int i11 = W.f86328c;
        int i12 = (int) (j10 & 4294967295L);
        C5430j c5430j = this.f64688e;
        if (Float.isNaN(c5430j.f64717a)) {
            c5430j.f64717a = q2.c(i12).f21745a;
        }
        int iD = q2.f86314b.d(i12) + i10;
        if (iD < 0) {
            return Integer.MIN_VALUE;
        }
        C7030s c7030s = q2.f86314b;
        if (iD >= c7030s.f86402f) {
            return Log.LOG_LEVEL_OFF;
        }
        float fB = c7030s.b(iD) - 1;
        float f10 = c5430j.f64717a;
        if ((b() && f10 >= q2.g(iD)) || (!b() && f10 <= q2.f(iD))) {
            return c7030s.c(iD, true);
        }
        return c7030s.g((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
    }

    public final int d(int i10) {
        long j10 = this.f64689f.f61739d;
        int i11 = W.f86328c;
        int i12 = (int) (j10 & 4294967295L);
        Q q2 = this.f64685b;
        if (q2 != null) {
            float f10 = this.f64687d;
            if (!Float.isNaN(f10)) {
                d dVarJ = q2.c(i12).j(0.0f, f10 * i10);
                C7030s c7030s = q2.f86314b;
                float f11 = dVarJ.f21746b;
                float fB = c7030s.b(c7030s.e(f11));
                float fAbs = Math.abs(f11 - fB);
                float f12 = dVarJ.f21748d;
                if (fAbs > Math.abs(f12 - fB)) {
                    return c7030s.g(dVarJ.f());
                }
                return c7030s.g((((long) Float.floatToRawIntBits(dVarJ.f21745a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f12))));
            }
        }
        return i12;
    }

    public final void e() {
        Q q2 = this.f64685b;
        int iC = q2 != null ? c(q2, 1) : Integer.MAX_VALUE;
        if (iC == Integer.MAX_VALUE) {
            this.f64688e.f64717a = Float.NaN;
        }
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            int length = str.length();
            if (iC > length) {
                iC = length;
            }
            long jA = K.a(iC, i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void f() {
        if (this.f64693j.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            long jA = K.a(d(1), i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void g() {
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            long jA = K.a(i.g(i11, str), i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void h() {
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = (int) (4294967295L & j10);
            int iD = a.d(W.f(j10), str);
            if (iD == W.f(this.f64691h) && iD != str.length()) {
                iD = a.d(iD + 1, str);
            }
            long jA = K.a(iD, i10, this.f64684a);
            int i11 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i11 != i10 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i11, i11);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void i() {
        int length;
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            Q q2 = this.f64685b;
            if (q2 != null) {
                int i12 = i11;
                while (true) {
                    b bVar = this.f64689f;
                    if (i12 < bVar.f61738c.length()) {
                        int length2 = str.length() - 1;
                        if (i12 <= length2) {
                            length2 = i12;
                        }
                        long jK = q2.k(length2);
                        int i13 = W.f86328c;
                        int i14 = (int) (jK & 4294967295L);
                        if (i14 > i12) {
                            length = i14;
                            break;
                        }
                        i12++;
                    } else {
                        length = bVar.f61738c.length();
                        break;
                    }
                }
            } else {
                length = str.length();
            }
            long jA = K.a(length, i11, this.f64684a);
            int i15 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i15 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i15, i15);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void j() {
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            long jA = K.a(i.h(i11, str), i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void k() {
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = (int) (4294967295L & j10);
            int iE = a.e(W.g(j10), str);
            if (iE == W.g(this.f64691h) && iE != 0) {
                iE = a.e(iE - 1, str);
            }
            long jA = K.a(iE, i10, this.f64684a);
            int i11 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i11 != i10 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i11, i11);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void l() {
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            int i12 = 0;
            Q q2 = this.f64685b;
            if (q2 != null) {
                for (int i13 = i11; i13 > 0; i13--) {
                    int length = str.length() - 1;
                    if (i13 <= length) {
                        length = i13;
                    }
                    long jK = q2.k(length);
                    int i14 = W.f86328c;
                    int i15 = (int) (jK >> 32);
                    if (i15 < i13) {
                        i12 = i15;
                        break;
                    }
                }
            }
            long jA = K.a(i12, i11, this.f64684a);
            int i16 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i16 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i16, i16);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void m() {
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            long jA = K.a(str.length(), i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void n() {
        this.f64688e.f64717a = Float.NaN;
        if (this.f64693j.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            long jA = K.a(0, i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void o() {
        int length;
        this.f64688e.f64717a = Float.NaN;
        String str = this.f64693j;
        if (str.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (4294967295L & j10);
            Q q2 = this.f64685b;
            if (q2 != null) {
                int iF = W.f(j10);
                C7030s c7030s = q2.f86314b;
                length = c7030s.c(c7030s.d(iF), true);
            } else {
                length = str.length();
            }
            long jA = K.a(length, i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void p() {
        int iH;
        this.f64688e.f64717a = Float.NaN;
        if (this.f64693j.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (4294967295L & j10);
            Q q2 = this.f64685b;
            if (q2 != null) {
                iH = q2.h(q2.f86314b.d(W.g(j10)));
            } else {
                iH = 0;
            }
            long jA = K.a(iH, i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void q() {
        Q q2 = this.f64685b;
        int iC = q2 != null ? c(q2, -1) : Integer.MIN_VALUE;
        if (iC == Integer.MIN_VALUE) {
            this.f64688e.f64717a = Float.NaN;
        }
        if (this.f64693j.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            if (iC < 0) {
                iC = 0;
            }
            long jA = K.a(iC, i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void r() {
        if (this.f64693j.length() > 0) {
            long j10 = this.f64691h;
            int i10 = W.f86328c;
            int i11 = (int) (j10 & 4294967295L);
            long jA = K.a(d(-1), i11, this.f64684a);
            int i12 = (int) (jA >> 32);
            p1 p1VarA = C5422b.a(jA);
            if (i12 != i11 || !W.d(this.f64691h)) {
                this.f64691h = C1727u0.d(i12, i12);
            }
            if (p1VarA != null) {
                this.f64692i = p1VarA;
            }
        }
    }

    public final void s() {
        if (this.f64693j.length() > 0) {
            long j10 = this.f64689f.f61739d;
            int i10 = W.f86328c;
            this.f64691h = C1727u0.d((int) (j10 >> 32), (int) (this.f64691h & 4294967295L));
        }
    }
}
