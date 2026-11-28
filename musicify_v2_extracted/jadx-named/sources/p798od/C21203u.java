package p798od;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Map;
import p013Ad.C0115a;
import p035Bd.C0358g;
import p035Bd.C0367p;
import p780nd.C20801e;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;
import p832qd.C22796a;
import p832qd.C22799d;
import p898ud.C23482C;
import p898ud.C23499n;
import p898ud.C23500o;
import p898ud.C23508w;
import p933wd.C24685h;

/* JADX INFO: renamed from: od.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21203u extends AbstractC22802g<EnumC21204v, C21203u> {

    /* JADX INFO: renamed from: H */
    public static final C20801e f69080H = new C20801e();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x */
    public final C20801e f69081x;

    /* JADX INFO: renamed from: y */
    public final int f69082y;

    public C21203u(C22796a c22796a, C24685h c24685h, C23482C c23482c, C0367p c0367p, C22799d c22799d) {
        super(c22796a, c24685h, c23482c, c0367p, c22799d);
        this.f69082y = AbstractC22801f.m29119a(EnumC21204v.class);
        this.f69081x = f69080H;
    }

    /* JADX INFO: renamed from: i */
    public final C23499n m27961i(AbstractC21189g abstractC21189g) {
        C23500o c23500o = this.f75995b.f75981a;
        c23500o.getClass();
        C23499n c23499nM29784h1 = C23500o.m29784h1(abstractC21189g);
        if (c23499nM29784h1 != null) {
            return c23499nM29784h1;
        }
        C23499n c23499n = null;
        if (abstractC21189g.mo255x1() && !(abstractC21189g instanceof C0115a)) {
            Annotation[] annotationArr = C0358g.f1227a;
            Class<?> cls = abstractC21189g.f69047b;
            Package r10 = cls.getPackage();
            String name = r10 == null ? null : r10.getName();
            if (name != null && ((name.startsWith("java.lang") || name.startsWith("java.util")) && (Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)))) {
                c23499n = C23499n.m29780d(this, abstractC21189g, C23500o.m29785i1(this, abstractC21189g, this));
            }
        }
        if (c23499n == null) {
            c23499n = new C23499n(new C23508w(abstractC21189g, this, C23500o.m29785i1(this, abstractC21189g, this)));
        }
        c23500o.f78563b.m600b(abstractC21189g, c23499n);
        return c23499n;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m27962j(EnumC21204v enumC21204v) {
        return (this.f69082y & enumC21204v.mo27938e()) != 0;
    }

    public C21203u(C21203u c21203u, int i10, int i11) {
        super(c21203u, i10);
        this.f69082y = i11;
        this.f69081x = c21203u.f69081x;
    }
}
