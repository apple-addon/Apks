package p798od;

import com.fasterxml.jackson.core.AbstractC16302f;
import de.AbstractC18125f;
import ge.C18720A;
import java.io.IOException;
import java.text.DateFormat;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p006A6.C0087m;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.C0360i;
import p035Bd.C0372u;
import p118F9.C1364j;
import p196J4.C2802w1;
import p674hd.AbstractC18925G;
import p832qd.AbstractC22800e;
import p832qd.AbstractC22801f;
import p898ud.AbstractC23492g;
import p898ud.AbstractC23501p;
import p898ud.C23499n;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25106i;
import p954xd.C25103f;
import p954xd.InterfaceC25105h;
import p954xd.InterfaceC25109l;
import p976yd.C25377c;
import p976yd.C25387m;
import p976yd.C25390p;
import p976yd.C25391q;
import p976yd.C25394t;
import p996zd.AbstractC25811S;
import p996zd.AbstractC25813U;
import p996zd.C25837s;
import p996zd.C25839u;
import sd.C23186a;

/* JADX INFO: renamed from: od.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21205w extends AbstractC21186d {

    /* JADX INFO: renamed from: l */
    public static final C25377c f69083l = new C25377c();

    /* JADX INFO: renamed from: x */
    public static final C25391q f69084x = new C25391q(Object.class);

    /* JADX INFO: renamed from: a */
    public final C21203u f69085a;

    /* JADX INFO: renamed from: b */
    public final C25103f f69086b;

    /* JADX INFO: renamed from: c */
    public final C18720A f69087c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC22800e.a f69088d;

    /* JADX INFO: renamed from: e */
    public final C25391q f69089e;

    /* JADX INFO: renamed from: f */
    public final C25839u f69090f;

    /* JADX INFO: renamed from: g */
    public final C25377c f69091g;

    /* JADX INFO: renamed from: h */
    public final C25387m f69092h;

    /* JADX INFO: renamed from: j */
    public DateFormat f69093j;

    /* JADX INFO: renamed from: k */
    public final boolean f69094k;

    public AbstractC21205w() {
        this.f69089e = f69084x;
        this.f69090f = C25839u.f89389c;
        this.f69091g = f69083l;
        this.f69085a = null;
        this.f69086b = null;
        this.f69087c = new C18720A();
        this.f69092h = null;
        this.f69088d = null;
        this.f69094k = true;
    }

    @Override // p798od.AbstractC21186d
    /* JADX INFO: renamed from: c */
    public final AbstractC22801f mo27936c() {
        return this.f69085a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final AbstractC21194l<Object> m27964d(Class<?> cls) throws C21191i {
        AbstractC21189g abstractC21189gM29120b = this.f69085a.m29120b(cls);
        try {
            AbstractC21194l<Object> abstractC21194lM27966f = m27966f(abstractC21189gM29120b);
            if (abstractC21194lM27966f == 0) {
                return abstractC21194lM27966f;
            }
            C18720A c18720a = this.f69087c;
            synchronized (c18720a) {
                try {
                    Object objPut = ((HashMap) c18720a.f60280a).put(new C0372u(cls, false), abstractC21194lM27966f);
                    Object objPut2 = ((HashMap) c18720a.f60280a).put(new C0372u(abstractC21189gM29120b), abstractC21194lM27966f);
                    if (objPut == null || objPut2 == null) {
                        ((AtomicReference) c18720a.f60281b).set(null);
                    }
                    if (abstractC21194lM27966f instanceof InterfaceC25109l) {
                        ((InterfaceC25109l) abstractC21194lM27966f).mo31219b(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return abstractC21194lM27966f;
        } catch (IllegalArgumentException e10) {
            throw new C21191i(((AbstractC25106i) this).f85669L, C0358g.m582f(e10), e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final AbstractC21194l<Object> m27965e(AbstractC21189g abstractC21189g) throws C21191i {
        try {
            AbstractC21194l<Object> abstractC21194lM27966f = m27966f(abstractC21189g);
            if (abstractC21194lM27966f == 0) {
                return abstractC21194lM27966f;
            }
            C18720A c18720a = this.f69087c;
            synchronized (c18720a) {
                try {
                    if (((HashMap) c18720a.f60280a).put(new C0372u(abstractC21189g), abstractC21194lM27966f) == null) {
                        ((AtomicReference) c18720a.f60281b).set(null);
                    }
                    if (abstractC21194lM27966f instanceof InterfaceC25109l) {
                        ((InterfaceC25109l) abstractC21194lM27966f).mo31219b(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return abstractC21194lM27966f;
        } catch (IllegalArgumentException e10) {
            throw new C21191i(((AbstractC25106i) this).f85669L, C0358g.m582f(e10), e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC21194l<Object> m27966f(AbstractC21189g abstractC21189g) throws C21191i {
        AbstractC21194l<Object> abstractC21194lM31212k;
        synchronized (this.f69087c) {
            abstractC21194lM31212k = this.f69086b.m31212k(this, abstractC21189g);
        }
        return abstractC21194lM31212k;
    }

    /* JADX INFO: renamed from: g */
    public final DateFormat m27967g() {
        DateFormat dateFormat = this.f69093j;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f69085a.f75995b.f75984d.clone();
        this.f69093j = dateFormat2;
        return dateFormat2;
    }

    /* JADX INFO: renamed from: h */
    public final void m27968h(AbstractC16302f abstractC16302f) throws IOException {
        if (this.f69094k) {
            abstractC16302f.mo638p();
        } else {
            this.f69090f.mo27947f(null, abstractC16302f, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX INFO: renamed from: i */
    public final AbstractC21194l<Object> m27969i(AbstractC21189g abstractC21189g, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<?> aVar;
        this.f69086b.getClass();
        Class<?> cls = abstractC21189g.f69047b;
        C21203u c21203u = this.f69085a;
        c21203u.m29124f(c21203u.m29120b(cls));
        Class<?> cls2 = abstractC21189g.f69047b;
        AbstractC21194l<?> abstractC21194lM32208a = AbstractC25811S.m32208a(cls2, false);
        if (abstractC21194lM32208a == null) {
            AbstractC23492g abstractC23492gM29783c = c21203u.m27961i(abstractC21189g).m29783c();
            if (abstractC23492gM29783c != null) {
                AbstractC25813U abstractC25813UM32208a = AbstractC25811S.m32208a(abstractC23492gM29783c.mo24114T0(), true);
                if (c21203u.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                    C0358g.m579c(abstractC23492gM29783c.mo29752j1(), c21203u.m29125g(EnumC21196n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                }
                abstractC21194lM32208a = new C25837s(abstractC23492gM29783c, abstractC25813UM32208a);
            } else if (cls2 == null) {
                aVar = new AbstractC25811S.a(8, cls2);
                abstractC21194lM32208a = aVar;
            } else if (cls2 == Enum.class) {
                aVar = new AbstractC25811S.b();
                abstractC21194lM32208a = aVar;
            } else if (cls2.isEnum()) {
                abstractC21194lM32208a = new AbstractC25811S.c(cls2, C0360i.m598a(c21203u, cls2));
            } else {
                aVar = new AbstractC25811S.a(8, cls2);
                abstractC21194lM32208a = aVar;
            }
        }
        if (abstractC21194lM32208a instanceof InterfaceC25109l) {
            ((InterfaceC25109l) abstractC21194lM32208a).mo31219b(this);
        }
        return m27978r(abstractC21194lM32208a, interfaceC21185c);
    }

    /* JADX INFO: renamed from: j */
    public abstract C25394t mo27970j(Object obj, AbstractC18925G<?> abstractC18925G);

    /* JADX INFO: renamed from: k */
    public final AbstractC21194l<Object> m27971k(AbstractC21189g abstractC21189g, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l abstractC21194lM31405b = this.f69092h.m31405b(abstractC21189g);
        return (abstractC21194lM31405b == null && (abstractC21194lM31405b = this.f69087c.m24839b(abstractC21189g)) == null && (abstractC21194lM31405b = m27965e(abstractC21189g)) == null) ? m27976p(abstractC21189g.f69047b) : m27977q(abstractC21194lM31405b, interfaceC21185c);
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC21194l m27972l(Class cls, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194l;
        AbstractC21194l abstractC21194l2;
        C25387m c25387m = this.f69092h;
        c25387m.getClass();
        C25387m.a aVar = c25387m.f87137a[(cls.getName().hashCode() + 1) & c25387m.f87138b];
        if (aVar == null) {
            abstractC21194l = null;
            break;
        }
        if (aVar.f87141c != cls || !aVar.f87143e) {
            while (true) {
                aVar = aVar.f87140b;
                if (aVar == null) {
                    abstractC21194l = null;
                    break;
                }
                if (aVar.f87141c == cls && aVar.f87143e) {
                    abstractC21194l = aVar.f87139a;
                    break;
                }
            }
        } else {
            abstractC21194l = aVar.f87139a;
        }
        if (abstractC21194l != null) {
            return abstractC21194l;
        }
        C18720A c18720a = this.f69087c;
        synchronized (c18720a) {
            abstractC21194l2 = (AbstractC21194l) ((HashMap) c18720a.f60280a).get(new C0372u(cls, true));
        }
        if (abstractC21194l2 != null) {
            return abstractC21194l2;
        }
        AbstractC21194l<Object> abstractC21194lM27973m = m27973m(cls, interfaceC21185c);
        C25103f c25103f = this.f69086b;
        C21203u c21203u = this.f69085a;
        AbstractC23742d abstractC23742dM31196e = c25103f.m31196e(c21203u, c21203u.m29120b(cls));
        if (abstractC23742dM31196e != null) {
            abstractC21194lM27973m = new C25390p(abstractC23742dM31196e.mo30091a(interfaceC21185c), abstractC21194lM27973m);
        }
        C18720A c18720a2 = this.f69087c;
        synchronized (c18720a2) {
            try {
                if (((HashMap) c18720a2.f60280a).put(new C0372u(cls, true), abstractC21194lM27973m) == null) {
                    ((AtomicReference) c18720a2.f60281b).set(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC21194lM27973m;
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC21194l<Object> m27973m(Class<?> cls, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l abstractC21194lM31404a = this.f69092h.m31404a(cls);
        if (abstractC21194lM31404a == null) {
            C18720A c18720a = this.f69087c;
            AbstractC21194l abstractC21194lM24838a = c18720a.m24838a(cls);
            if (abstractC21194lM24838a == null) {
                abstractC21194lM31404a = c18720a.m24839b(this.f69085a.m29120b(cls));
                if (abstractC21194lM31404a == null && (abstractC21194lM31404a = m27964d(cls)) == null) {
                    return m27976p(cls);
                }
            } else {
                abstractC21194lM31404a = abstractC21194lM24838a;
            }
        }
        return m27978r(abstractC21194lM31404a, interfaceC21185c);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC21194l<Object> m27974n(AbstractC21189g abstractC21189g, InterfaceC21185c interfaceC21185c) throws C21191i {
        if (abstractC21189g == null) {
            throw new C21191i(((AbstractC25106i) this).f85669L, "Null passed for `valueType` of `findValueSerializer()`", null);
        }
        AbstractC21194l abstractC21194lM31405b = this.f69092h.m31405b(abstractC21189g);
        return (abstractC21194lM31405b == null && (abstractC21194lM31405b = this.f69087c.m24839b(abstractC21189g)) == null && (abstractC21194lM31405b = m27965e(abstractC21189g)) == null) ? m27976p(abstractC21189g.f69047b) : m27978r(abstractC21194lM31405b, interfaceC21185c);
    }

    /* JADX INFO: renamed from: o */
    public final C0128n m27975o() {
        return this.f69085a.f75995b.f75983c;
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC21194l<Object> m27976p(Class<?> cls) {
        return cls == Object.class ? this.f69089e : new C25391q(0, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final AbstractC21194l<?> m27977q(AbstractC21194l<?> abstractC21194l, InterfaceC21185c interfaceC21185c) throws C21191i {
        return (abstractC21194l == 0 || !(abstractC21194l instanceof InterfaceC25105h)) ? abstractC21194l : ((InterfaceC25105h) abstractC21194l).mo31215a(this, interfaceC21185c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final AbstractC21194l<?> m27978r(AbstractC21194l<?> abstractC21194l, InterfaceC21185c interfaceC21185c) throws C21191i {
        return (abstractC21194l == 0 || !(abstractC21194l instanceof InterfaceC25105h)) ? abstractC21194l : ((InterfaceC25105h) abstractC21194l).mo31215a(this, interfaceC21185c);
    }

    /* JADX INFO: renamed from: s */
    public abstract Object mo27979s(Class cls) throws C21191i;

    /* JADX INFO: renamed from: t */
    public abstract boolean mo27980t(Object obj) throws C21191i;

    /* JADX INFO: renamed from: u */
    public final Object m27981u(String str) throws C21191i {
        throw new C23186a(((AbstractC25106i) this).f85669L, str);
    }

    /* JADX INFO: renamed from: v */
    public final void m27982v(C23499n c23499n, AbstractC23501p abstractC23501p, String str, Object... objArr) throws C21191i {
        String strM2297c;
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        String strMo608t = abstractC23501p.mo608t();
        if (strMo608t != null) {
            if (strMo608t.length() > 500) {
                strMo608t = strMo608t.substring(0, 500) + "]...[" + strMo608t.substring(strMo608t.length() - 500);
            }
            strM2297c = C1364j.m2297c("\"", strMo608t, "\"");
        } else {
            strM2297c = "[N/A]";
        }
        StringBuilder sbM226b = C0087m.m226b("Invalid definition for property ", strM2297c, " (of type ", C0358g.m591o(c23499n.f69042a.f69047b), "): ");
        sbM226b.append(str);
        throw new C23186a(((AbstractC25106i) this).f85669L, sbM226b.toString());
    }

    /* JADX INFO: renamed from: w */
    public final void m27983w(C23499n c23499n, String str, Object... objArr) throws C21191i {
        String strM591o = C0358g.m591o(c23499n.f69042a.f69047b);
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new C23186a(((AbstractC25106i) this).f85669L, C2802w1.m4655d("Invalid type definition for type ", strM591o, ": ", str));
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC21194l<Object> mo27984x(AbstractC18125f abstractC18125f, Object obj) throws C21191i;

    public AbstractC21205w(AbstractC21205w abstractC21205w, C21203u c21203u, C25103f c25103f) {
        this.f69089e = f69084x;
        this.f69090f = C25839u.f89389c;
        C25377c c25377c = f69083l;
        this.f69091g = c25377c;
        this.f69086b = c25103f;
        this.f69085a = c21203u;
        C18720A c18720a = abstractC21205w.f69087c;
        this.f69087c = c18720a;
        this.f69089e = abstractC21205w.f69089e;
        C25839u c25839u = abstractC21205w.f69090f;
        this.f69090f = c25839u;
        this.f69091g = abstractC21205w.f69091g;
        this.f69094k = c25839u == c25377c;
        c21203u.getClass();
        this.f69088d = c21203u.f76001f;
        C25387m c25387m = (C25387m) ((AtomicReference) c18720a.f60281b).get();
        if (c25387m == null) {
            synchronized (c18720a) {
                c25387m = (C25387m) ((AtomicReference) c18720a.f60281b).get();
                if (c25387m == null) {
                    C25387m c25387m2 = new C25387m((HashMap) c18720a.f60280a);
                    ((AtomicReference) c18720a.f60281b).set(c25387m2);
                    c25387m = c25387m2;
                }
            }
        }
        this.f69092h = c25387m;
    }
}
