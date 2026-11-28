package p808p1;

import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p214K1.EnumC3075g;
import p419U0.C6544d;
import p921w1.C24284y;
import p985z1.C25659Q;
import p985z1.C25688s;

/* JADX INFO: renamed from: p1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21437d extends AbstractC0144C {

    /* JADX INFO: renamed from: e */
    public static C21437d f69578e;

    /* JADX INFO: renamed from: f */
    public static final EnumC3075g f69579f = EnumC3075g.Rtl;

    /* JADX INFO: renamed from: g */
    public static final EnumC3075g f69580g = EnumC3075g.Ltr;

    /* JADX INFO: renamed from: c */
    public C25659Q f69581c;

    /* JADX INFO: renamed from: d */
    public C24284y f69582d;

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: e */
    public final int[] mo324e(int i10) {
        int iM32040e;
        if (m326g().length() <= 0 || i10 >= m326g().length()) {
            return null;
        }
        try {
            C24284y c24284y = this.f69582d;
            if (c24284y == null) {
                C19981l.m26531m("node");
                throw null;
            }
            C6544d c6544dM30501g = c24284y.m30501g();
            int iRound = Math.round(c6544dM30501g.f22024d - c6544dM30501g.f22022b);
            if (i10 <= 0) {
                i10 = 0;
            }
            C25659Q c25659q = this.f69581c;
            if (c25659q == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            int iM32039d = c25659q.f88232b.m32039d(i10);
            C25659Q c25659q2 = this.f69581c;
            if (c25659q2 == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            float fM32041f = c25659q2.f88232b.m32041f(iM32039d) + iRound;
            C25659Q c25659q3 = this.f69581c;
            if (c25659q3 == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            if (c25659q3 == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            C25688s c25688s = c25659q3.f88232b;
            if (fM32041f < c25688s.m32041f(c25688s.f88320f - 1)) {
                C25659Q c25659q4 = this.f69581c;
                if (c25659q4 == null) {
                    C19981l.m26531m("layoutResult");
                    throw null;
                }
                iM32040e = c25659q4.f88232b.m32040e(fM32041f);
            } else {
                C25659Q c25659q5 = this.f69581c;
                if (c25659q5 == null) {
                    C19981l.m26531m("layoutResult");
                    throw null;
                }
                iM32040e = c25659q5.f88232b.f88320f;
            }
            return m325f(i10, m28182j(iM32040e - 1, f69580g) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: h */
    public final int[] mo327h(int i10) {
        int iM32040e;
        if (m326g().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            C24284y c24284y = this.f69582d;
            if (c24284y == null) {
                C19981l.m26531m("node");
                throw null;
            }
            C6544d c6544dM30501g = c24284y.m30501g();
            int iRound = Math.round(c6544dM30501g.f22024d - c6544dM30501g.f22022b);
            int length = m326g().length();
            if (length <= i10) {
                i10 = length;
            }
            C25659Q c25659q = this.f69581c;
            if (c25659q == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            int iM32039d = c25659q.f88232b.m32039d(i10);
            C25659Q c25659q2 = this.f69581c;
            if (c25659q2 == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            float fM32041f = c25659q2.f88232b.m32041f(iM32039d) - iRound;
            if (fM32041f > 0.0f) {
                C25659Q c25659q3 = this.f69581c;
                if (c25659q3 == null) {
                    C19981l.m26531m("layoutResult");
                    throw null;
                }
                iM32040e = c25659q3.f88232b.m32040e(fM32041f);
            } else {
                iM32040e = 0;
            }
            if (i10 == m326g().length() && iM32040e < iM32039d) {
                iM32040e++;
            }
            return m325f(m28182j(iM32040e, f69579f), i10);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m28182j(int i10, EnumC3075g enumC3075g) {
        C25659Q c25659q = this.f69581c;
        if (c25659q == null) {
            C19981l.m26531m("layoutResult");
            throw null;
        }
        int iM31977h = c25659q.m31977h(i10);
        C25659Q c25659q2 = this.f69581c;
        if (c25659q2 == null) {
            C19981l.m26531m("layoutResult");
            throw null;
        }
        if (enumC3075g != c25659q2.m31978i(iM31977h)) {
            C25659Q c25659q3 = this.f69581c;
            if (c25659q3 != null) {
                return c25659q3.m31977h(i10);
            }
            C19981l.m26531m("layoutResult");
            throw null;
        }
        C25659Q c25659q4 = this.f69581c;
        if (c25659q4 != null) {
            return c25659q4.f88232b.m32038c(i10, false) - 1;
        }
        C19981l.m26531m("layoutResult");
        throw null;
    }
}
