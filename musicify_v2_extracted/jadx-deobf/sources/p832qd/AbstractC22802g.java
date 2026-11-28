package p832qd;

import p035Bd.C0367p;
import p674hd.InterfaceC18939i;
import p798od.EnumC21196n;
import p832qd.AbstractC22802g;
import p832qd.InterfaceC22797b;
import p898ud.C23482C;
import p933wd.C24685h;

/* JADX INFO: renamed from: qd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC22802g<CFG extends InterfaceC22797b, T extends AbstractC22802g<CFG, T>> extends AbstractC22801f<T> {

    /* JADX INFO: renamed from: j */
    public static final AbstractC22798c.a f75996j = AbstractC22798c.a.f75987a;

    /* JADX INFO: renamed from: k */
    public static final int f75997k = AbstractC22801f.m29119a(EnumC21196n.class);

    /* JADX INFO: renamed from: l */
    public static final int f75998l = (((EnumC21196n.AUTO_DETECT_FIELDS.mo27938e() | EnumC21196n.AUTO_DETECT_GETTERS.mo27938e()) | EnumC21196n.AUTO_DETECT_IS_GETTERS.mo27938e()) | EnumC21196n.AUTO_DETECT_SETTERS.mo27938e()) | EnumC21196n.AUTO_DETECT_CREATORS.mo27938e();

    /* JADX INFO: renamed from: d */
    public final C23482C f75999d;

    /* JADX INFO: renamed from: e */
    public final C24685h f76000e;

    /* JADX INFO: renamed from: f */
    public final AbstractC22800e.a f76001f;

    /* JADX INFO: renamed from: g */
    public final C0367p f76002g;

    /* JADX INFO: renamed from: h */
    public final C22799d f76003h;

    public AbstractC22802g(C22796a c22796a, C24685h c24685h, C23482C c23482c, C0367p c0367p, C22799d c22799d) {
        super(c22796a, f75997k);
        this.f75999d = c23482c;
        this.f76000e = c24685h;
        this.f76002g = c0367p;
        this.f76001f = AbstractC22800e.a.f75989c;
        this.f76003h = c22799d;
    }

    @Override // p832qd.AbstractC22801f
    /* JADX INFO: renamed from: d */
    public final InterfaceC18939i.d mo29122d(Class<?> cls) {
        this.f76003h.getClass();
        return AbstractC22801f.f75993c;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC22798c m29126h(Class<?> cls) {
        this.f76003h.getClass();
        return f75996j;
    }

    public AbstractC22802g(AbstractC22802g<CFG, T> abstractC22802g, int i10) {
        super(abstractC22802g, i10);
        this.f75999d = abstractC22802g.f75999d;
        this.f76000e = abstractC22802g.f76000e;
        this.f76002g = abstractC22802g.f76002g;
        this.f76001f = abstractC22802g.f76001f;
        this.f76003h = abstractC22802g.f76003h;
    }
}
