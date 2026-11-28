package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.concurrent.atomic.AtomicReference;
import p013Ad.C0123i;
import p035Bd.AbstractC0365n;
import p035Bd.C0354c;
import p035Bd.C0356e;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21202t;
import p798od.EnumC21196n;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21629e;
import p832qd.AbstractC22801f;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.InterfaceC25105h;
import p976yd.AbstractC25386l;

/* JADX INFO: renamed from: zd.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25800G<T> extends AbstractC25813U<T> implements InterfaceC25105h {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC18946p.a f89314l = InterfaceC18946p.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    public final AbstractC21189g f89315c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21185c f89316d;

    /* JADX INFO: renamed from: e */
    public final AbstractC23742d f89317e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21194l<Object> f89318f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0365n f89319g;

    /* JADX INFO: renamed from: h */
    public transient AbstractC25386l f89320h;

    /* JADX INFO: renamed from: j */
    public final Object f89321j;

    /* JADX INFO: renamed from: k */
    public final boolean f89322k;

    /* JADX INFO: renamed from: zd.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89323a;

        static {
            int[] iArr = new int[InterfaceC18946p.a.values().length];
            f89323a = iArr;
            try {
                iArr[InterfaceC18946p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89323a[InterfaceC18946p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f89323a[InterfaceC18946p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f89323a[InterfaceC18946p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f89323a[InterfaceC18946p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f89323a[InterfaceC18946p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public AbstractC25800G(C0123i c0123i, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l) {
        super(c0123i);
        this.f89315c = c0123i.f400l;
        this.f89316d = null;
        this.f89317e = abstractC23742d;
        this.f89318f = abstractC21194l;
        this.f89319g = null;
        this.f89321j = null;
        this.f89322k = false;
        this.f89320h = AbstractC25386l.b.f87129a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<?> abstractC21194lM27977q;
        AbstractC25800G<T> c25821c;
        InterfaceC18946p.b bVarMo27933c;
        Object obj;
        boolean z10;
        boolean zM29125g;
        Object objMo27907c;
        AbstractC23742d abstractC23742d = this.f89317e;
        AbstractC23742d abstractC23742dMo30091a = abstractC23742d != null ? abstractC23742d.mo30091a(interfaceC21185c) : abstractC23742d;
        AbstractC22801f<?> abstractC22801f = abstractC21205w.f69085a;
        Object objM572a = null;
        if (interfaceC21185c != null) {
            AbstractC23492g abstractC23492gMo27931a = interfaceC21185c.mo27931a();
            AbstractC21183a abstractC21183aM29121c = abstractC22801f.m29121c();
            if (abstractC23492gMo27931a == null || (objMo27907c = abstractC21183aM29121c.mo27907c(abstractC23492gMo27931a)) == null) {
                abstractC21194lM27977q = null;
            } else {
                abstractC21194lM27977q = abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27907c);
            }
        } else {
            abstractC21194lM27977q = null;
        }
        boolean zMo27980t = false;
        AbstractC21194l<?> abstractC21194l = this.f89318f;
        AbstractC21189g abstractC21189g = this.f89315c;
        if (abstractC21194lM27977q == null) {
            if (abstractC21194l == null) {
                if (abstractC21189g.m27940y1()) {
                    zM29125g = false;
                } else if (Modifier.isFinal(abstractC21189g.f69047b.getModifiers()) || abstractC21189g.f69051f) {
                    zM29125g = true;
                } else {
                    AbstractC21183a abstractC21183aM29121c2 = abstractC22801f.m29121c();
                    if (interfaceC21185c != null && interfaceC21185c.mo27931a() != null) {
                        InterfaceC21629e.b bVarMo27884H = abstractC21183aM29121c2.mo27884H(interfaceC21185c.mo27931a());
                        if (bVarMo27884H == InterfaceC21629e.b.STATIC) {
                            zM29125g = true;
                        } else if (bVarMo27884H == InterfaceC21629e.b.DYNAMIC) {
                            zM29125g = false;
                        }
                    }
                    zM29125g = abstractC22801f.m29125g(EnumC21196n.USE_STATIC_TYPING);
                }
                abstractC21194lM27977q = zM29125g ? abstractC21205w.m27974n(abstractC21189g, interfaceC21185c) : abstractC21194l;
            } else {
                abstractC21194lM27977q = abstractC21205w.m27977q(abstractC21194l, interfaceC21185c);
            }
        }
        if (this.f89316d == interfaceC21185c && abstractC23742d == abstractC23742dMo30091a && abstractC21194l == abstractC21194lM27977q) {
            c25821c = this;
        } else {
            AbstractC21194l<?> abstractC21194l2 = abstractC21194lM27977q;
            C25821c c25821c2 = (C25821c) this;
            c25821c = new C25821c(c25821c2, interfaceC21185c, abstractC23742dMo30091a, abstractC21194l2, this.f89319g, c25821c2.f89321j, c25821c2.f89322k);
        }
        if (interfaceC21185c != null && (bVarMo27933c = interfaceC21185c.mo27933c(abstractC22801f, this.f89335a)) != null) {
            InterfaceC18946p.a aVar = InterfaceC18946p.a.USE_DEFAULTS;
            InterfaceC18946p.a aVar2 = bVarMo27933c.f60778b;
            if (aVar2 != aVar) {
                int i10 = a.f89323a[aVar2.ordinal()];
                if (i10 != 1) {
                    InterfaceC18946p.a aVar3 = f89314l;
                    if (i10 != 2) {
                        if (i10 == 3) {
                            obj = aVar3;
                            z10 = true;
                        } else if (i10 == 4) {
                            objM572a = abstractC21205w.mo27979s(bVarMo27933c.f60780d);
                            if (objM572a != null) {
                                zMo27980t = abstractC21205w.mo27980t(objM572a);
                                obj = objM572a;
                                z10 = zMo27980t;
                            }
                        } else if (i10 != 5) {
                            obj = objM572a;
                            z10 = zMo27980t;
                        }
                        if (this.f89321j == obj || this.f89322k != z10) {
                            C25821c c25821c3 = (C25821c) c25821c;
                            return new C25821c(c25821c3, c25821c3.f89316d, c25821c3.f89317e, c25821c3.f89318f, c25821c3.f89319g, obj, z10);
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
                obj = objM572a;
                z10 = true;
                if (this.f89321j == obj) {
                }
                C25821c c25821c4 = (C25821c) c25821c;
                return new C25821c(c25821c4, c25821c4.f89316d, c25821c4.f89317e, c25821c4.f89318f, c25821c4.f89319g, obj, z10);
            }
        }
        return c25821c;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        AtomicReference atomicReference = (AtomicReference) obj;
        if (atomicReference.get() == null) {
            return true;
        }
        Object obj2 = atomicReference.get();
        if (obj2 == null) {
            return this.f89322k;
        }
        Object obj3 = this.f89321j;
        if (obj3 == null) {
            return false;
        }
        AbstractC21194l<Object> abstractC21194lM32205o = this.f89318f;
        if (abstractC21194lM32205o == null) {
            try {
                abstractC21194lM32205o = m32205o(abstractC21205w, obj2.getClass());
            } catch (C21191i e10) {
                throw new C21202t(e10);
            }
        }
        return obj3 == f89314l ? abstractC21194lM32205o.mo27945d(obj2, abstractC21205w) : obj3.equals(obj2);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: e */
    public final boolean mo27946e() {
        return this.f89319g != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Object obj = ((AtomicReference) t9).get();
        if (obj == null) {
            if (this.f89319g == null) {
                abstractC21205w.m27968h(abstractC16302f);
                return;
            }
            return;
        }
        AbstractC21194l<Object> abstractC21194lM32205o = this.f89318f;
        if (abstractC21194lM32205o == null) {
            abstractC21194lM32205o = m32205o(abstractC21205w, obj.getClass());
        }
        AbstractC23742d abstractC23742d = this.f89317e;
        if (abstractC23742d != null) {
            abstractC21194lM32205o.mo27948g(obj, abstractC16302f, abstractC21205w, abstractC23742d);
        } else {
            abstractC21194lM32205o.mo27947f(obj, abstractC16302f, abstractC21205w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Object obj = ((AtomicReference) t9).get();
        if (obj == null) {
            if (this.f89319g == null) {
                abstractC21205w.m27968h(abstractC16302f);
            }
        } else {
            AbstractC21194l<Object> abstractC21194lM32205o = this.f89318f;
            if (abstractC21194lM32205o == null) {
                abstractC21194lM32205o = m32205o(abstractC21205w, obj.getClass());
            }
            abstractC21194lM32205o.mo27948g(obj, abstractC16302f, abstractC21205w, abstractC23742d);
        }
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<T> mo27949h(AbstractC0365n abstractC0365n) {
        AbstractC21194l<Object> abstractC21194l = this.f89318f;
        AbstractC21194l<Object> abstractC21194lMo27949h = abstractC21194l != null ? abstractC21194l.mo27949h(abstractC0365n) : abstractC21194l;
        AbstractC0365n abstractC0365n2 = this.f89319g;
        AbstractC0365n aVar = abstractC0365n2 == null ? abstractC0365n : new AbstractC0365n.a(abstractC0365n, abstractC0365n2);
        if (abstractC21194l == abstractC21194lMo27949h && abstractC0365n2 == aVar) {
            return this;
        }
        C25821c c25821c = (C25821c) this;
        return new C25821c(c25821c, this.f89316d, this.f89317e, abstractC21194lMo27949h, aVar, c25821c.f89321j, c25821c.f89322k);
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC21194l<Object> m32205o(AbstractC21205w abstractC21205w, Class<?> cls) throws C21191i {
        AbstractC21194l<Object> abstractC21194lMo31403c = this.f89320h.mo31403c(cls);
        if (abstractC21194lMo31403c != null) {
            return abstractC21194lMo31403c;
        }
        AbstractC21189g abstractC21189g = this.f89315c;
        boolean zMo253t1 = abstractC21189g.mo253t1();
        InterfaceC21185c interfaceC21185c = this.f89316d;
        AbstractC21194l<Object> abstractC21194lM27974n = zMo253t1 ? abstractC21205w.m27974n(abstractC21205w.m27934a(cls, abstractC21189g), interfaceC21185c) : abstractC21205w.m27973m(cls, interfaceC21185c);
        AbstractC0365n abstractC0365n = this.f89319g;
        if (abstractC0365n != null) {
            abstractC21194lM27974n = abstractC21194lM27974n.mo27949h(abstractC0365n);
        }
        this.f89320h = this.f89320h.mo31402b(cls, abstractC21194lM27974n);
        return abstractC21194lM27974n;
    }

    public AbstractC25800G(C25821c c25821c, InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l, AbstractC0365n abstractC0365n, Object obj, boolean z10) {
        super(c25821c);
        this.f89315c = c25821c.f89315c;
        this.f89320h = AbstractC25386l.b.f87129a;
        this.f89316d = interfaceC21185c;
        this.f89317e = abstractC23742d;
        this.f89318f = abstractC21194l;
        this.f89319g = abstractC0365n;
        this.f89321j = obj;
        this.f89322k = z10;
    }
}
