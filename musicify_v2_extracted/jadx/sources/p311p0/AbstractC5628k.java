package p311p0;

import E1.B;
import Fi.i;
import K1.g;
import Nj.C1727u0;
import kotlin.jvm.internal.l;
import p287ni.a;
import p311p0.AbstractC5628k;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: p0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5628k<T extends AbstractC5628k<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f67627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q f67629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f67630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0 f67631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f67632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C7015c f67633g;

    public AbstractC5628k(C7015c c7015c, long j10, Q q2, B b10, z0 z0Var) {
        this.f67627a = c7015c;
        this.f67628b = j10;
        this.f67629c = q2;
        this.f67630d = b10;
        this.f67631e = z0Var;
        this.f67632f = j10;
        this.f67633g = c7015c;
    }

    public final Integer a() {
        Q q2 = this.f67629c;
        if (q2 == null) {
            return null;
        }
        int iF = W.f(this.f67632f);
        B b10 = this.f67630d;
        int iB = b10.b(iF);
        C7030s c7030s = q2.f86314b;
        return Integer.valueOf(b10.a(c7030s.c(c7030s.d(iB), true)));
    }

    public final Integer b() {
        Q q2 = this.f67629c;
        if (q2 == null) {
            return null;
        }
        int iG = W.g(this.f67632f);
        B b10 = this.f67630d;
        return Integer.valueOf(b10.a(q2.h(q2.f86314b.d(b10.b(iG)))));
    }

    public final Integer c() {
        int length;
        Q q2 = this.f67629c;
        if (q2 == null) {
            return null;
        }
        int iP = p();
        while (true) {
            C7015c c7015c = this.f67627a;
            if (iP < c7015c.f86347b.length()) {
                int length2 = this.f67633g.f86347b.length() - 1;
                if (iP <= length2) {
                    length2 = iP;
                }
                long jK = q2.k(length2);
                int i10 = W.f86328c;
                int i11 = (int) (jK & 4294967295L);
                if (i11 > iP) {
                    length = this.f67630d.a(i11);
                    break;
                }
                iP++;
            } else {
                length = c7015c.f86347b.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer d() {
        int iA;
        Q q2 = this.f67629c;
        if (q2 == null) {
            return null;
        }
        for (int iP = p(); iP > 0; iP--) {
            int length = this.f67633g.f86347b.length() - 1;
            if (iP <= length) {
                length = iP;
            }
            long jK = q2.k(length);
            int i10 = W.f86328c;
            int i11 = (int) (jK >> 32);
            if (i11 < iP) {
                iA = this.f67630d.a(i11);
                return Integer.valueOf(iA);
            }
        }
        iA = 0;
        return Integer.valueOf(iA);
    }

    public final boolean e() {
        Q q2 = this.f67629c;
        return (q2 != null ? q2.i(p()) : null) != g.Rtl;
    }

    public final int f(Q q2, int i10) {
        int iP = p();
        z0 z0Var = this.f67631e;
        if (z0Var.f67745a == null) {
            z0Var.f67745a = Float.valueOf(q2.c(iP).f21745a);
        }
        int iD = q2.f86314b.d(iP) + i10;
        if (iD < 0) {
            return 0;
        }
        C7030s c7030s = q2.f86314b;
        if (iD >= c7030s.f86402f) {
            return this.f67633g.f86347b.length();
        }
        float fB = c7030s.b(iD) - 1;
        Float f10 = z0Var.f67745a;
        l.d(f10);
        float fFloatValue = f10.floatValue();
        if ((e() && fFloatValue >= q2.g(iD)) || (!e() && fFloatValue <= q2.f(iD))) {
            return c7030s.c(iD, true);
        }
        return this.f67630d.a(c7030s.g((((long) Float.floatToRawIntBits(f10.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L)));
    }

    public final void g() {
        C7015c c7015c = this.f67633g;
        z0 z0Var = this.f67631e;
        z0Var.f67745a = null;
        if (c7015c.f86347b.length() > 0) {
            if (e()) {
                i();
                return;
            }
            z0Var.f67745a = null;
            if (c7015c.f86347b.length() > 0) {
                String str = c7015c.f86347b;
                long j10 = this.f67632f;
                int i10 = W.f86328c;
                int iG = i.g((int) (j10 & 4294967295L), str);
                if (iG != -1) {
                    o(iG, iG);
                }
            }
        }
    }

    public final void h() {
        this.f67631e.f67745a = null;
        C7015c c7015c = this.f67633g;
        if (c7015c.f86347b.length() > 0) {
            int iF = W.f(this.f67632f);
            String str = c7015c.f86347b;
            int iD = a.d(iF, str);
            if (iD == W.f(this.f67632f) && iD != str.length()) {
                iD = a.d(iD + 1, str);
            }
            o(iD, iD);
        }
    }

    public final void i() {
        this.f67631e.f67745a = null;
        C7015c c7015c = this.f67633g;
        if (c7015c.f86347b.length() > 0) {
            long j10 = this.f67632f;
            int i10 = W.f86328c;
            int iH = i.h((int) (j10 & 4294967295L), c7015c.f86347b);
            if (iH != -1) {
                o(iH, iH);
            }
        }
    }

    public final void j() {
        this.f67631e.f67745a = null;
        C7015c c7015c = this.f67633g;
        if (c7015c.f86347b.length() > 0) {
            int iG = W.g(this.f67632f);
            String str = c7015c.f86347b;
            int iE = a.e(iG, str);
            if (iE == W.g(this.f67632f) && iE != 0) {
                iE = a.e(iE - 1, str);
            }
            o(iE, iE);
        }
    }

    public final void k() {
        C7015c c7015c = this.f67633g;
        z0 z0Var = this.f67631e;
        z0Var.f67745a = null;
        if (c7015c.f86347b.length() > 0) {
            if (!e()) {
                i();
                return;
            }
            z0Var.f67745a = null;
            if (c7015c.f86347b.length() > 0) {
                String str = c7015c.f86347b;
                long j10 = this.f67632f;
                int i10 = W.f86328c;
                int iG = i.g((int) (j10 & 4294967295L), str);
                if (iG != -1) {
                    o(iG, iG);
                }
            }
        }
    }

    public final void l() {
        Integer numA;
        this.f67631e.f67745a = null;
        if (this.f67633g.f86347b.length() <= 0 || (numA = a()) == null) {
            return;
        }
        int iIntValue = numA.intValue();
        o(iIntValue, iIntValue);
    }

    public final void m() {
        Integer numB;
        this.f67631e.f67745a = null;
        if (this.f67633g.f86347b.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        o(iIntValue, iIntValue);
    }

    public final void n() {
        if (this.f67633g.f86347b.length() > 0) {
            int i10 = W.f86328c;
            this.f67632f = C1727u0.d((int) (this.f67628b >> 32), (int) (this.f67632f & 4294967295L));
        }
    }

    public final void o(int i10, int i11) {
        this.f67632f = C1727u0.d(i10, i11);
    }

    public final int p() {
        long j10 = this.f67632f;
        int i10 = W.f86328c;
        return this.f67630d.b((int) (j10 & 4294967295L));
    }
}
