package p832qd;

import java.io.Serializable;
import p013Ad.C0128n;
import p035Bd.C0361j;
import p674hd.InterfaceC18939i;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.EnumC21196n;
import p832qd.AbstractC22801f;
import p898ud.AbstractC23506u;
import p898ud.C23499n;
import p898ud.C23500o;

/* JADX INFO: renamed from: qd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC22801f<T extends AbstractC22801f<T>> implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18939i.d f75993c;
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a */
    public final int f75994a;

    /* JADX INFO: renamed from: b */
    public final C22796a f75995b;

    static {
        InterfaceC18946p.b bVar = InterfaceC18946p.b.f60776e;
        f75993c = InterfaceC18939i.d.f60762h;
    }

    public AbstractC22801f(C22796a c22796a, int i10) {
        this.f75995b = c22796a;
        this.f75994a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static <F extends Enum<F> & InterfaceC22797b> int m29119a(Class<F> cls) {
        int iMo27938e = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            InterfaceC22797b interfaceC22797b = (InterfaceC22797b) obj;
            if (interfaceC22797b.mo27937a()) {
                iMo27938e |= interfaceC22797b.mo27938e();
            }
        }
        return iMo27938e;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC21189g m29120b(Class<?> cls) {
        return this.f75995b.f75983c.m302b(null, cls, C0128n.f434d);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC21183a m29121c() {
        return m29125g(EnumC21196n.USE_ANNOTATIONS) ? this.f75995b.f75982b : AbstractC23506u.f78579a;
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC18939i.d mo29122d(Class<?> cls);

    /* JADX INFO: renamed from: e */
    public final void m29123e() {
        this.f75995b.getClass();
    }

    /* JADX INFO: renamed from: f */
    public final C23499n m29124f(AbstractC21189g abstractC21189g) {
        C23500o c23500o = this.f75995b.f75981a;
        c23500o.getClass();
        C23499n c23499nM29784h1 = C23500o.m29784h1(abstractC21189g);
        if (c23499nM29784h1 == null) {
            C0361j<AbstractC21189g, C23499n> c0361j = c23500o.f78563b;
            c23499nM29784h1 = c0361j.f1239b.get(abstractC21189g);
            if (c23499nM29784h1 == null) {
                C23499n c23499nM29780d = C23499n.m29780d(this, abstractC21189g, C23500o.m29785i1(this, abstractC21189g, this));
                c0361j.m599a(abstractC21189g, c23499nM29780d);
                return c23499nM29780d;
            }
        }
        return c23499nM29784h1;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m29125g(EnumC21196n enumC21196n) {
        return (this.f75994a & enumC21196n.mo27938e()) != 0;
    }

    public AbstractC22801f(AbstractC22802g abstractC22802g, int i10) {
        this.f75995b = abstractC22802g.f75995b;
        this.f75994a = i10;
    }
}
