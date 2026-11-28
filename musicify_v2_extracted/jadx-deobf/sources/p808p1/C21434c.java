package p808p1;

import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p214K1.EnumC3075g;
import p985z1.C25659Q;

/* JADX INFO: renamed from: p1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21434c extends AbstractC0144C {

    /* JADX INFO: renamed from: d */
    public static C21434c f69572d;

    /* JADX INFO: renamed from: e */
    public static final EnumC3075g f69573e = EnumC3075g.Rtl;

    /* JADX INFO: renamed from: f */
    public static final EnumC3075g f69574f = EnumC3075g.Ltr;

    /* JADX INFO: renamed from: c */
    public C25659Q f69575c;

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: e */
    public final int[] mo324e(int i10) {
        int iM32039d;
        if (m326g().length() <= 0 || i10 >= m326g().length()) {
            return null;
        }
        EnumC3075g enumC3075g = f69573e;
        if (i10 < 0) {
            C25659Q c25659q = this.f69575c;
            if (c25659q == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            iM32039d = c25659q.f88232b.m32039d(0);
        } else {
            C25659Q c25659q2 = this.f69575c;
            if (c25659q2 == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            int iM32039d2 = c25659q2.f88232b.m32039d(i10);
            iM32039d = m28179j(iM32039d2, enumC3075g) == i10 ? iM32039d2 : iM32039d2 + 1;
        }
        C25659Q c25659q3 = this.f69575c;
        if (c25659q3 == null) {
            C19981l.m26531m("layoutResult");
            throw null;
        }
        if (iM32039d >= c25659q3.f88232b.f88320f) {
            return null;
        }
        return m325f(m28179j(iM32039d, enumC3075g), m28179j(iM32039d, f69574f) + 1);
    }

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: h */
    public final int[] mo327h(int i10) {
        int iM32039d;
        if (m326g().length() <= 0 || i10 <= 0) {
            return null;
        }
        int length = m326g().length();
        EnumC3075g enumC3075g = f69574f;
        if (i10 > length) {
            C25659Q c25659q = this.f69575c;
            if (c25659q == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            iM32039d = c25659q.f88232b.m32039d(m326g().length());
        } else {
            C25659Q c25659q2 = this.f69575c;
            if (c25659q2 == null) {
                C19981l.m26531m("layoutResult");
                throw null;
            }
            int iM32039d2 = c25659q2.f88232b.m32039d(i10);
            iM32039d = m28179j(iM32039d2, enumC3075g) + 1 == i10 ? iM32039d2 : iM32039d2 - 1;
        }
        if (iM32039d < 0) {
            return null;
        }
        return m325f(m28179j(iM32039d, f69573e), m28179j(iM32039d, enumC3075g) + 1);
    }

    /* JADX INFO: renamed from: j */
    public final int m28179j(int i10, EnumC3075g enumC3075g) {
        C25659Q c25659q = this.f69575c;
        if (c25659q == null) {
            C19981l.m26531m("layoutResult");
            throw null;
        }
        int iM31977h = c25659q.m31977h(i10);
        C25659Q c25659q2 = this.f69575c;
        if (c25659q2 == null) {
            C19981l.m26531m("layoutResult");
            throw null;
        }
        if (enumC3075g != c25659q2.m31978i(iM31977h)) {
            C25659Q c25659q3 = this.f69575c;
            if (c25659q3 != null) {
                return c25659q3.m31977h(i10);
            }
            C19981l.m26531m("layoutResult");
            throw null;
        }
        C25659Q c25659q4 = this.f69575c;
        if (c25659q4 != null) {
            return c25659q4.f88232b.m32038c(i10, false) - 1;
        }
        C19981l.m26531m("layoutResult");
        throw null;
    }
}
