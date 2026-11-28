package p920w0;

import java.time.LocalDate;
import java.util.Locale;
import p048C4.C0558f;
import p902ui.C23535f;
import p941x0.C24785L;
import p941x0.C24787N;
import p941x0.C24789P;
import p984z0.C25512C0;

/* JADX INFO: renamed from: w0.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24167p1 {

    /* JADX INFO: renamed from: a */
    public final C23535f f81392a;

    /* JADX INFO: renamed from: b */
    public final Locale f81393b;

    /* JADX INFO: renamed from: c */
    public final C24787N f81394c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f81395d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f81396e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f81397f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f81398g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f81399h;

    public C24167p1(Long l, Long l10, Long l11, C23535f c23535f, int i10, InterfaceC24042Z3 interfaceC24042Z3, Locale locale) {
        C24789P c24789pM30873k;
        this.f81392a = c23535f;
        this.f81393b = locale;
        C24787N c24787n = new C24787N(locale);
        this.f81394c = c24787n;
        this.f81395d = C0558f.m1093h(interfaceC24042Z3);
        if (l11 != null) {
            c24789pM30873k = c24787n.mo30868f(l11.longValue());
            if (!c23535f.m29857g(c24789pM30873k.f84397a)) {
                C24785L c24785lMo30869g = c24787n.mo30869g();
                c24789pM30873k = c24787n.m30873k(LocalDate.of(c24785lMo30869g.f84387a, c24785lMo30869g.f84388b, 1));
            }
        } else {
            C24785L c24785lMo30869g2 = c24787n.mo30869g();
            c24789pM30873k = c24787n.m30873k(LocalDate.of(c24785lMo30869g2.f84387a, c24785lMo30869g2.f84388b, 1));
        }
        this.f81396e = C0558f.m1093h(c24789pM30873k);
        this.f81397f = C0558f.m1093h(null);
        this.f81398g = C0558f.m1093h(null);
        m30419f(l, l10);
        this.f81399h = C0558f.m1093h(new C24230y1(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final int m30414a() {
        return ((C24230y1) this.f81399h.getValue()).f81813a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final long m30415b() {
        return ((C24789P) this.f81396e.getValue()).f84401e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final Long m30416c() {
        C24785L c24785l = (C24785L) this.f81398g.getValue();
        if (c24785l != null) {
            return Long.valueOf(c24785l.f84390d);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final Long m30417d() {
        C24785L c24785l = (C24785L) this.f81397f.getValue();
        if (c24785l != null) {
            return Long.valueOf(c24785l.f84390d);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m30418e(long j10) {
        C24789P c24789pMo30868f = this.f81394c.mo30868f(j10);
        if (this.f81392a.m29857g(c24789pMo30868f.f84397a)) {
            this.f81396e.setValue(c24789pMo30868f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: f */
    public final void m30419f(Long l, Long l10) {
        C24785L c24785lMo30864b;
        C24785L c24785lMo30864b2;
        C23535f c23535f = this.f81392a;
        C24787N c24787n = this.f81394c;
        if (l != null) {
            c24785lMo30864b = c24787n.mo30864b(l.longValue());
            if (!c23535f.m29857g(c24785lMo30864b.f84387a)) {
                c24785lMo30864b = null;
            }
        } else {
            c24785lMo30864b = null;
        }
        if (l10 != null) {
            c24785lMo30864b2 = c24787n.mo30864b(l10.longValue());
            if (!c23535f.m29857g(c24785lMo30864b2.f84387a)) {
                c24785lMo30864b2 = null;
            }
        } else {
            c24785lMo30864b2 = null;
        }
        C25512C0 c25512c0 = this.f81398g;
        C25512C0 c25512c1 = this.f81397f;
        if (c24785lMo30864b == null || (c24785lMo30864b2 != null && c24785lMo30864b.f84390d > c24785lMo30864b2.f84390d)) {
            c25512c1.setValue(null);
            c25512c0.setValue(null);
        } else {
            c25512c1.setValue(c24785lMo30864b);
            c25512c0.setValue(c24785lMo30864b2);
        }
    }
}
