package p699ij;

import dj.C18163b;
import dj.C18167f;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1167u;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1138e;
import p659gj.C18789h;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: ij.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19230j extends AbstractC19227g<Pair<? extends C18163b, ? extends C18167f>> {

    /* JADX INFO: renamed from: b */
    public final C18163b f61475b;

    /* JADX INFO: renamed from: c */
    public final C18167f f61476c;

    public C19230j(C18163b c18163b, C18167f c18167f) {
        super(new Pair(c18163b, c18167f));
        this.f61475b = c18163b;
        this.f61476c = c18167f;
    }

    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        AbstractC23547H abstractC23547HMo1865m;
        C19981l.m26525g(module, "module");
        C18163b c18163b = this.f61475b;
        InterfaceC1138e interfaceC1138eM1964a = C1167u.m1964a(module, c18163b);
        if (interfaceC1138eM1964a != null) {
            int i10 = C18789h.f60434a;
            if (!C18789h.m24938n(interfaceC1138eM1964a, EnumC1140f.ENUM_CLASS)) {
                interfaceC1138eM1964a = null;
            }
            if (interfaceC1138eM1964a != null && (abstractC23547HMo1865m = interfaceC1138eM1964a.mo1865m()) != null) {
                return abstractC23547HMo1865m;
            }
        }
        return C24724l.m30716c(EnumC24723k.ERROR_ENUM_TYPE, c18163b.toString(), this.f61476c.f58414a);
    }

    @Override // p699ij.AbstractC19227g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f61475b.m24164f());
        sb2.append('.');
        sb2.append(this.f61476c);
        return sb2.toString();
    }
}
