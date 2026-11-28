package p954xd;

import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.C21191i;
import p798od.C21203u;
import p818pd.InterfaceC21629e;
import p898ud.AbstractC23492g;
import p898ud.C23499n;

/* JADX INFO: renamed from: xd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25107j {

    /* JADX INFO: renamed from: a */
    public final C21203u f85671a;

    /* JADX INFO: renamed from: b */
    public final C23499n f85672b;

    /* JADX INFO: renamed from: c */
    public final AbstractC21183a f85673c;

    /* JADX INFO: renamed from: d */
    public Object f85674d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18946p.b f85675e;

    /* JADX INFO: renamed from: f */
    public final boolean f85676f;

    /* JADX INFO: renamed from: xd.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f85677a;

        static {
            int[] iArr = new int[InterfaceC18946p.a.values().length];
            f85677a = iArr;
            try {
                iArr[InterfaceC18946p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85677a[InterfaceC18946p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85677a[InterfaceC18946p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85677a[InterfaceC18946p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85677a[InterfaceC18946p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85677a[InterfaceC18946p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C25107j(C21203u c21203u, C23499n c23499n) {
        InterfaceC18946p.b bVarMo27929y;
        this.f85671a = c21203u;
        this.f85672b = c23499n;
        InterfaceC18946p.b bVarM25145a = InterfaceC18946p.b.f60776e;
        AbstractC21183a abstractC21183a = c23499n.f78553d;
        if (abstractC21183a == null || (bVarMo27929y = abstractC21183a.mo27929y(c23499n.f78554e)) == null) {
            bVarMo27929y = bVarM25145a;
        } else if (bVarM25145a != null) {
            bVarMo27929y = bVarM25145a.m25145a(bVarMo27929y);
        }
        c21203u.m29126h(c23499n.f69042a.f69047b).getClass();
        bVarM25145a = bVarMo27929y != null ? bVarMo27929y.m25145a(bVarM25145a) : bVarM25145a;
        InterfaceC18946p.b bVar = c21203u.f76003h.f75988a;
        this.f85675e = bVar == null ? bVarM25145a : bVar.m25145a(bVarM25145a);
        this.f85676f = bVarM25145a.f60777a == InterfaceC18946p.a.NON_DEFAULT;
        this.f85673c = c21203u.m29121c();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC21189g m31218a(AbstractC23492g abstractC23492g, boolean z10, AbstractC21189g abstractC21189g) throws C21191i {
        AbstractC21183a abstractC21183a = this.f85673c;
        AbstractC21189g abstractC21189gMo27904a0 = abstractC21183a.mo27904a0(this.f85671a, abstractC23492g, abstractC21189g);
        if (abstractC21189gMo27904a0 != abstractC21189g) {
            Class<?> cls = abstractC21189gMo27904a0.f69047b;
            Class<?> cls2 = abstractC21189g.f69047b;
            if (!cls.isAssignableFrom(cls2) && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + abstractC23492g.getName() + "': class " + cls.getName() + " not a super-type of (declared) class " + cls2.getName());
            }
            abstractC21189g = abstractC21189gMo27904a0;
            z10 = true;
        }
        InterfaceC21629e.b bVarMo27884H = abstractC21183a.mo27884H(abstractC23492g);
        if (bVarMo27884H != null && bVarMo27884H != InterfaceC21629e.b.DEFAULT_TYPING) {
            z10 = bVarMo27884H == InterfaceC21629e.b.STATIC;
        }
        if (z10) {
            return abstractC21189g.mo274K1();
        }
        return null;
    }
}
