package p807p0;

import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p089E1.InterfaceC0942B;
import p127Fi.C1443i;
import p214K1.EnumC3075g;
import p292Nj.C4130u0;
import p807p0.AbstractC21342k;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25672c;
import p985z1.C25688s;

/* JADX INFO: renamed from: p0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21342k<T extends AbstractC21342k<T>> {

    /* JADX INFO: renamed from: a */
    public final C25672c f69307a;

    /* JADX INFO: renamed from: b */
    public final long f69308b;

    /* JADX INFO: renamed from: c */
    public final C25659Q f69309c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0942B f69310d;

    /* JADX INFO: renamed from: e */
    public final C21373z0 f69311e;

    /* JADX INFO: renamed from: f */
    public long f69312f;

    /* JADX INFO: renamed from: g */
    public final C25672c f69313g;

    public AbstractC21342k(C25672c c25672c, long j10, C25659Q c25659q, InterfaceC0942B interfaceC0942B, C21373z0 c21373z0) {
        this.f69307a = c25672c;
        this.f69308b = j10;
        this.f69309c = c25659q;
        this.f69310d = interfaceC0942B;
        this.f69311e = c21373z0;
        this.f69312f = j10;
        this.f69313g = c25672c;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m28092a() {
        C25659Q c25659q = this.f69309c;
        if (c25659q == null) {
            return null;
        }
        int iM31990f = C25664W.m31990f(this.f69312f);
        InterfaceC0942B interfaceC0942B = this.f69310d;
        int iMo1645b = interfaceC0942B.mo1645b(iM31990f);
        C25688s c25688s = c25659q.f88232b;
        return Integer.valueOf(interfaceC0942B.mo1644a(c25688s.m32038c(c25688s.m32039d(iMo1645b), true)));
    }

    /* JADX INFO: renamed from: b */
    public final Integer m28093b() {
        C25659Q c25659q = this.f69309c;
        if (c25659q == null) {
            return null;
        }
        int iM31991g = C25664W.m31991g(this.f69312f);
        InterfaceC0942B interfaceC0942B = this.f69310d;
        return Integer.valueOf(interfaceC0942B.mo1644a(c25659q.m31977h(c25659q.f88232b.m32039d(interfaceC0942B.mo1645b(iM31991g)))));
    }

    /* JADX INFO: renamed from: c */
    public final Integer m28094c() {
        int length;
        C25659Q c25659q = this.f69309c;
        if (c25659q == null) {
            return null;
        }
        int iM28107p = m28107p();
        while (true) {
            C25672c c25672c = this.f69307a;
            if (iM28107p < c25672c.f88265b.length()) {
                int length2 = this.f69313g.f88265b.length() - 1;
                if (iM28107p <= length2) {
                    length2 = iM28107p;
                }
                long jM31980k = c25659q.m31980k(length2);
                int i10 = C25664W.f88246c;
                int i11 = (int) (jM31980k & 4294967295L);
                if (i11 > iM28107p) {
                    length = this.f69310d.mo1644a(i11);
                    break;
                }
                iM28107p++;
            } else {
                length = c25672c.f88265b.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    /* JADX INFO: renamed from: d */
    public final Integer m28095d() {
        int iMo1644a;
        C25659Q c25659q = this.f69309c;
        if (c25659q == null) {
            return null;
        }
        for (int iM28107p = m28107p(); iM28107p > 0; iM28107p--) {
            int length = this.f69313g.f88265b.length() - 1;
            if (iM28107p <= length) {
                length = iM28107p;
            }
            long jM31980k = c25659q.m31980k(length);
            int i10 = C25664W.f88246c;
            int i11 = (int) (jM31980k >> 32);
            if (i11 < iM28107p) {
                iMo1644a = this.f69310d.mo1644a(i11);
                return Integer.valueOf(iMo1644a);
            }
        }
        iMo1644a = 0;
        return Integer.valueOf(iMo1644a);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m28096e() {
        C25659Q c25659q = this.f69309c;
        return (c25659q != null ? c25659q.m31978i(m28107p()) : null) != EnumC3075g.Rtl;
    }

    /* JADX INFO: renamed from: f */
    public final int m28097f(C25659Q c25659q, int i10) {
        int iM28107p = m28107p();
        C21373z0 c21373z0 = this.f69311e;
        if (c21373z0.f69428a == null) {
            c21373z0.f69428a = Float.valueOf(c25659q.m31972c(iM28107p).f22021a);
        }
        int iM32039d = c25659q.f88232b.m32039d(iM28107p) + i10;
        if (iM32039d < 0) {
            return 0;
        }
        C25688s c25688s = c25659q.f88232b;
        if (iM32039d >= c25688s.f88320f) {
            return this.f69313g.f88265b.length();
        }
        float fM32037b = c25688s.m32037b(iM32039d) - 1;
        Float f10 = c21373z0.f69428a;
        C19981l.m26522d(f10);
        float fFloatValue = f10.floatValue();
        if ((m28096e() && fFloatValue >= c25659q.m31976g(iM32039d)) || (!m28096e() && fFloatValue <= c25659q.m31975f(iM32039d))) {
            return c25688s.m32038c(iM32039d, true);
        }
        return this.f69310d.mo1644a(c25688s.m32042g((((long) Float.floatToRawIntBits(f10.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fM32037b)) & 4294967295L)));
    }

    /* JADX INFO: renamed from: g */
    public final void m28098g() {
        C25672c c25672c = this.f69313g;
        C21373z0 c21373z0 = this.f69311e;
        c21373z0.f69428a = null;
        if (c25672c.f88265b.length() > 0) {
            if (m28096e()) {
                m28100i();
                return;
            }
            c21373z0.f69428a = null;
            if (c25672c.f88265b.length() > 0) {
                String str = c25672c.f88265b;
                long j10 = this.f69312f;
                int i10 = C25664W.f88246c;
                int iM2487g = C1443i.m2487g((int) (j10 & 4294967295L), str);
                if (iM2487g != -1) {
                    m28106o(iM2487g, iM2487g);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m28099h() {
        this.f69311e.f69428a = null;
        C25672c c25672c = this.f69313g;
        if (c25672c.f88265b.length() > 0) {
            int iM31990f = C25664W.m31990f(this.f69312f);
            String str = c25672c.f88265b;
            int iM27447d = C20883a.m27447d(iM31990f, str);
            if (iM27447d == C25664W.m31990f(this.f69312f) && iM27447d != str.length()) {
                iM27447d = C20883a.m27447d(iM27447d + 1, str);
            }
            m28106o(iM27447d, iM27447d);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m28100i() {
        this.f69311e.f69428a = null;
        C25672c c25672c = this.f69313g;
        if (c25672c.f88265b.length() > 0) {
            long j10 = this.f69312f;
            int i10 = C25664W.f88246c;
            int iM2488h = C1443i.m2488h((int) (j10 & 4294967295L), c25672c.f88265b);
            if (iM2488h != -1) {
                m28106o(iM2488h, iM2488h);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m28101j() {
        this.f69311e.f69428a = null;
        C25672c c25672c = this.f69313g;
        if (c25672c.f88265b.length() > 0) {
            int iM31991g = C25664W.m31991g(this.f69312f);
            String str = c25672c.f88265b;
            int iM27448e = C20883a.m27448e(iM31991g, str);
            if (iM27448e == C25664W.m31991g(this.f69312f) && iM27448e != 0) {
                iM27448e = C20883a.m27448e(iM27448e - 1, str);
            }
            m28106o(iM27448e, iM27448e);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m28102k() {
        C25672c c25672c = this.f69313g;
        C21373z0 c21373z0 = this.f69311e;
        c21373z0.f69428a = null;
        if (c25672c.f88265b.length() > 0) {
            if (!m28096e()) {
                m28100i();
                return;
            }
            c21373z0.f69428a = null;
            if (c25672c.f88265b.length() > 0) {
                String str = c25672c.f88265b;
                long j10 = this.f69312f;
                int i10 = C25664W.f88246c;
                int iM2487g = C1443i.m2487g((int) (j10 & 4294967295L), str);
                if (iM2487g != -1) {
                    m28106o(iM2487g, iM2487g);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m28103l() {
        Integer numM28092a;
        this.f69311e.f69428a = null;
        if (this.f69313g.f88265b.length() <= 0 || (numM28092a = m28092a()) == null) {
            return;
        }
        int iIntValue = numM28092a.intValue();
        m28106o(iIntValue, iIntValue);
    }

    /* JADX INFO: renamed from: m */
    public final void m28104m() {
        Integer numM28093b;
        this.f69311e.f69428a = null;
        if (this.f69313g.f88265b.length() <= 0 || (numM28093b = m28093b()) == null) {
            return;
        }
        int iIntValue = numM28093b.intValue();
        m28106o(iIntValue, iIntValue);
    }

    /* JADX INFO: renamed from: n */
    public final void m28105n() {
        if (this.f69313g.f88265b.length() > 0) {
            int i10 = C25664W.f88246c;
            this.f69312f = C4130u0.m6260d((int) (this.f69308b >> 32), (int) (this.f69312f & 4294967295L));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m28106o(int i10, int i11) {
        this.f69312f = C4130u0.m6260d(i10, i11);
    }

    /* JADX INFO: renamed from: p */
    public final int m28107p() {
        long j10 = this.f69312f;
        int i10 = C25664W.f88246c;
        return this.f69310d.mo1645b((int) (j10 & 4294967295L));
    }
}
