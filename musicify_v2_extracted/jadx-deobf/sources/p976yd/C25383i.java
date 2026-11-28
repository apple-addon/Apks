package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.util.Map;
import md.C20652a;
import p035Bd.C0354c;
import p035Bd.C0356e;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21203u;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p954xd.InterfaceC25105h;
import p996zd.AbstractC25813U;

/* JADX INFO: renamed from: yd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25383i extends AbstractC25104g<Map.Entry<?, ?>> implements InterfaceC25105h {

    /* JADX INFO: renamed from: y */
    public static final InterfaceC18946p.a f87107y = InterfaceC18946p.a.NON_EMPTY;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21185c f87108c;

    /* JADX INFO: renamed from: d */
    public final boolean f87109d;

    /* JADX INFO: renamed from: e */
    public final AbstractC21189g f87110e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21189g f87111f;

    /* JADX INFO: renamed from: g */
    public final AbstractC21194l<Object> f87112g;

    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> f87113h;

    /* JADX INFO: renamed from: j */
    public final AbstractC23742d f87114j;

    /* JADX INFO: renamed from: k */
    public AbstractC25386l f87115k;

    /* JADX INFO: renamed from: l */
    public final Object f87116l;

    /* JADX INFO: renamed from: x */
    public final boolean f87117x;

    /* JADX INFO: renamed from: yd.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87118a;

        static {
            int[] iArr = new int[InterfaceC18946p.a.values().length];
            f87118a = iArr;
            try {
                iArr[InterfaceC18946p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87118a[InterfaceC18946p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87118a[InterfaceC18946p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87118a[InterfaceC18946p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87118a[InterfaceC18946p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87118a[InterfaceC18946p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C25383i(AbstractC21189g abstractC21189g, AbstractC21189g abstractC21189g2, AbstractC21189g abstractC21189g3, boolean z10, AbstractC23742d abstractC23742d, InterfaceC21185c interfaceC21185c) {
        super(abstractC21189g);
        this.f87110e = abstractC21189g2;
        this.f87111f = abstractC21189g3;
        this.f87109d = z10;
        this.f87114j = abstractC23742d;
        this.f87108c = interfaceC21185c;
        this.f87115k = AbstractC25386l.b.f87129a;
        this.f87116l = null;
        this.f87117x = false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194lMo27984x;
        AbstractC21194l<?> abstractC21194lMo27984x2;
        boolean zMo27980t;
        boolean z10;
        Object obj;
        InterfaceC18946p.b bVarMo27933c;
        C21203u c21203u = abstractC21205w.f69085a;
        AbstractC21183a abstractC21183aM29121c = c21203u.m29121c();
        Object objM572a = null;
        AbstractC23492g abstractC23492gMo27931a = interfaceC21185c == null ? null : interfaceC21185c.mo27931a();
        if (abstractC23492gMo27931a != null) {
            Object objMo27916l = abstractC21183aM29121c.mo27916l(abstractC23492gMo27931a);
            abstractC21194lMo27984x2 = objMo27916l != null ? abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27916l) : null;
            Object objMo27907c = abstractC21183aM29121c.mo27907c(abstractC23492gMo27931a);
            abstractC21194lMo27984x = objMo27907c != null ? abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27907c) : null;
        } else {
            abstractC21194lMo27984x = null;
            abstractC21194lMo27984x2 = null;
        }
        if (abstractC21194lMo27984x == null) {
            abstractC21194lMo27984x = this.f87113h;
        }
        AbstractC21194l<Object> abstractC21194lM32209j = AbstractC25813U.m32209j(abstractC21205w, interfaceC21185c, abstractC21194lMo27984x);
        AbstractC21189g abstractC21189g = this.f87111f;
        if (abstractC21194lM32209j == null && this.f87109d && !abstractC21189g.m27940y1()) {
            abstractC21194lM32209j = abstractC21205w.m27974n(abstractC21189g, interfaceC21185c);
        }
        AbstractC21194l<Object> abstractC21194l = abstractC21194lM32209j;
        if (abstractC21194lMo27984x2 == null) {
            abstractC21194lMo27984x2 = this.f87112g;
        }
        AbstractC21194l<?> abstractC21194lM27969i = abstractC21194lMo27984x2 == null ? abstractC21205w.m27969i(this.f87110e, interfaceC21185c) : abstractC21205w.m27978r(abstractC21194lMo27984x2, interfaceC21185c);
        if (interfaceC21185c == null || (bVarMo27933c = interfaceC21185c.mo27933c(c21203u, null)) == null) {
            objM572a = this.f87116l;
            zMo27980t = this.f87117x;
            z10 = zMo27980t;
            obj = objM572a;
        } else {
            InterfaceC18946p.a aVar = InterfaceC18946p.a.USE_DEFAULTS;
            InterfaceC18946p.a aVar2 = bVarMo27933c.f60778b;
            if (aVar2 != aVar) {
                int i10 = a.f87118a[aVar2.ordinal()];
                zMo27980t = true;
                if (i10 != 1) {
                    InterfaceC18946p.a aVar3 = f87107y;
                    if (i10 != 2) {
                        if (i10 == 3) {
                            z10 = true;
                            obj = aVar3;
                        } else if (i10 == 4) {
                            objM572a = abstractC21205w.mo27979s(bVarMo27933c.f60780d);
                            if (objM572a != null) {
                                zMo27980t = abstractC21205w.mo27980t(objM572a);
                            }
                        } else if (i10 != 5) {
                            zMo27980t = false;
                        }
                    } else if (abstractC21189g.mo279Y0()) {
                        objM572a = aVar3;
                    }
                } else {
                    objM572a = C0356e.m572a(abstractC21189g);
                    if (objM572a != null && objM572a.getClass().isArray()) {
                        objM572a = C0354c.m566j(objM572a);
                    }
                }
            } else {
                objM572a = this.f87116l;
                zMo27980t = this.f87117x;
            }
            z10 = zMo27980t;
            obj = objM572a;
        }
        return new C25383i(this, abstractC21194lM27969i, abstractC21194l, obj, z10);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        Object value = ((Map.Entry) obj).getValue();
        if (value == null) {
            return this.f87117x;
        }
        Object obj2 = this.f87116l;
        if (obj2 == null) {
            return false;
        }
        AbstractC21194l<Object> abstractC21194l = this.f87113h;
        if (abstractC21194l == null) {
            Class<?> cls = value.getClass();
            AbstractC21194l<Object> abstractC21194lMo31403c = this.f87115k.mo31403c(cls);
            if (abstractC21194lMo31403c == null) {
                try {
                    AbstractC25386l abstractC25386l = this.f87115k;
                    abstractC25386l.getClass();
                    AbstractC21194l<Object> abstractC21194lM27973m = abstractC21205w.m27973m(cls, this.f87108c);
                    AbstractC25386l abstractC25386lMo31402b = abstractC25386l.mo31402b(cls, abstractC21194lM27973m);
                    if (abstractC25386l != abstractC25386lMo31402b) {
                        this.f87115k = abstractC25386lMo31402b;
                    }
                    abstractC21194l = abstractC21194lM27973m;
                } catch (C21191i unused) {
                    return false;
                }
            } else {
                abstractC21194l = abstractC21194lMo31403c;
            }
        }
        return obj2 == f87107y ? abstractC21194l.mo27945d(value, abstractC21205w) : obj2.equals(value);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) obj;
        abstractC16302f.mo633l0(entry);
        m31399p(entry, abstractC16302f, abstractC21205w);
        abstractC16302f.mo634m();
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) obj;
        abstractC16302f.mo20139h(entry);
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(entry, EnumC16307k.START_OBJECT));
        m31399p(entry, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return new C25383i(this, this.f87112g, this.f87113h, this.f87116l, this.f87117x);
    }

    /* JADX INFO: renamed from: p */
    public final void m31399p(Map.Entry<?, ?> entry, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        AbstractC21194l<Object> abstractC21194l;
        Object key = entry.getKey();
        AbstractC21194l abstractC21194l2 = key == null ? abstractC21205w.f69091g : this.f87112g;
        Object value = entry.getValue();
        if (value != null) {
            abstractC21194l = this.f87113h;
            if (abstractC21194l == null) {
                Class<?> cls = value.getClass();
                AbstractC21194l<Object> abstractC21194lMo31403c = this.f87115k.mo31403c(cls);
                if (abstractC21194lMo31403c == null) {
                    AbstractC21189g abstractC21189g = this.f87111f;
                    boolean zMo253t1 = abstractC21189g.mo253t1();
                    InterfaceC21185c interfaceC21185c = this.f87108c;
                    if (zMo253t1) {
                        AbstractC25386l abstractC25386l = this.f87115k;
                        AbstractC25386l.d dVarM31401a = abstractC25386l.m31401a(abstractC21205w.m27934a(cls, abstractC21189g), abstractC21205w, interfaceC21185c);
                        AbstractC25386l abstractC25386l2 = dVarM31401a.f87132b;
                        if (abstractC25386l != abstractC25386l2) {
                            this.f87115k = abstractC25386l2;
                        }
                        abstractC21194l = dVarM31401a.f87131a;
                    } else {
                        AbstractC25386l abstractC25386l3 = this.f87115k;
                        abstractC25386l3.getClass();
                        AbstractC21194l<Object> abstractC21194lM27973m = abstractC21205w.m27973m(cls, interfaceC21185c);
                        AbstractC25386l abstractC25386lMo31402b = abstractC25386l3.mo31402b(cls, abstractC21194lM27973m);
                        if (abstractC25386l3 != abstractC25386lMo31402b) {
                            this.f87115k = abstractC25386lMo31402b;
                        }
                        abstractC21194l = abstractC21194lM27973m;
                    }
                } else {
                    abstractC21194l = abstractC21194lMo31403c;
                }
            }
            Object obj = this.f87116l;
            if (obj != null && ((obj == f87107y && abstractC21194l.mo27945d(value, abstractC21205w)) || obj.equals(value))) {
                return;
            }
        } else if (this.f87117x) {
            return;
        } else {
            abstractC21194l = abstractC21205w.f69090f;
        }
        abstractC21194l2.mo27947f(key, abstractC16302f, abstractC21205w);
        AbstractC23742d abstractC23742d = this.f87114j;
        try {
            if (abstractC23742d == null) {
                abstractC21194l.mo27947f(value, abstractC16302f, abstractC21205w);
            } else {
                abstractC21194l.mo27948g(value, abstractC16302f, abstractC21205w, abstractC23742d);
            }
        } catch (Exception e10) {
            AbstractC25813U.m32212n(abstractC21205w, e10, entry, "" + key);
            throw null;
        }
    }

    public C25383i(C25383i c25383i, AbstractC21194l abstractC21194l, AbstractC21194l abstractC21194l2, Object obj, boolean z10) {
        super(0, Map.class);
        c25383i.getClass();
        this.f87110e = c25383i.f87110e;
        this.f87111f = c25383i.f87111f;
        this.f87109d = c25383i.f87109d;
        this.f87114j = c25383i.f87114j;
        this.f87112g = abstractC21194l;
        this.f87113h = abstractC21194l2;
        this.f87115k = AbstractC25386l.b.f87129a;
        this.f87108c = c25383i.f87108c;
        this.f87116l = obj;
        this.f87117x = z10;
    }
}
