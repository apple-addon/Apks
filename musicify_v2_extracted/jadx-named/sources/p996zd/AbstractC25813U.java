package p996zd;

import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.InterfaceC0359h;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p832qd.AbstractC22800e;
import p898ud.AbstractC23492g;

/* JADX INFO: renamed from: zd.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25813U<T> extends AbstractC21194l<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final Object f89334b = new Object();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final Class<T> f89335a;

    public AbstractC25813U(Class<T> cls) {
        this.f89335a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static AbstractC21194l m32209j(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c, AbstractC21194l abstractC21194l) throws C21191i {
        Object obj;
        AbstractC21194l c25806m;
        AbstractC23492g abstractC23492gMo27931a;
        Object objMo27880D;
        AbstractC21194l abstractC21194lM31405b;
        Object obj2 = f89334b;
        HashMap map = abstractC21205w.f69088d.f75992b;
        if (map == null || (obj = map.get(obj2)) == null) {
            obj = Collections.EMPTY_MAP.get(obj2);
        } else if (obj == AbstractC22800e.a.f75990d) {
            obj = null;
        }
        Map identityHashMap = (Map) obj;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            AbstractC22800e.a aVar = abstractC21205w.f69088d;
            AbstractC22800e.a aVar2 = AbstractC22800e.a.f75989c;
            aVar.getClass();
            Map map2 = Collections.EMPTY_MAP;
            HashMap map3 = aVar.f75992b;
            if (map3 == null) {
                HashMap map4 = new HashMap();
                map4.put(obj2, identityHashMap);
                aVar = new AbstractC22800e.a(map4);
            } else {
                map3.put(obj2, identityHashMap);
            }
            abstractC21205w.f69088d = aVar;
        } else if (identityHashMap.get(interfaceC21185c) != null) {
            return abstractC21194l;
        }
        identityHashMap.put(interfaceC21185c, Boolean.TRUE);
        try {
            AbstractC21183a abstractC21183aM29121c = abstractC21205w.f69085a.m29121c();
            if (!(interfaceC21185c != null) || (abstractC23492gMo27931a = interfaceC21185c.mo27931a()) == null || (objMo27880D = abstractC21183aM29121c.mo27880D(abstractC23492gMo27931a)) == null) {
                c25806m = abstractC21194l;
            } else {
                interfaceC21185c.mo27931a();
                InterfaceC0359h interfaceC0359hM27935b = abstractC21205w.m27935b(objMo27880D);
                abstractC21205w.m27975o();
                AbstractC21189g abstractC21189gM596a = interfaceC0359hM27935b.m596a();
                if (abstractC21194l != null || abstractC21189gM596a.m27940y1()) {
                    abstractC21194lM31405b = abstractC21194l;
                } else {
                    abstractC21194lM31405b = abstractC21205w.f69092h.m31405b(abstractC21189gM596a);
                    if (abstractC21194lM31405b == null && (abstractC21194lM31405b = abstractC21205w.f69087c.m24839b(abstractC21189gM596a)) == null && (abstractC21194lM31405b = abstractC21205w.m27965e(abstractC21189gM596a)) == null) {
                        abstractC21194lM31405b = abstractC21205w.m27976p(abstractC21189gM596a.f69047b);
                    }
                }
                c25806m = new C25806M(interfaceC0359hM27935b, abstractC21189gM596a, abstractC21194lM31405b);
            }
            return c25806m != null ? abstractC21205w.m27978r(c25806m, interfaceC21185c) : abstractC21194l;
        } finally {
            identityHashMap.remove(interfaceC21185c);
        }
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC18939i.d m32210k(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c, Class cls) {
        return interfaceC21185c != null ? interfaceC21185c.mo27932b(abstractC21205w.f69085a, cls) : abstractC21205w.f69085a.mo29122d(cls);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX INFO: renamed from: m */
    public static void m32211m(AbstractC21205w abstractC21205w, Exception exc, Object obj, int i10) throws IOException {
        boolean z10;
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        Annotation[] annotationArr = C0358g.f1227a;
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        if (abstractC21205w != null) {
            if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRAP_EXCEPTIONS)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        if (cause instanceof IOException) {
            if (!z10 || !(cause instanceof C21191i)) {
                throw ((IOException) cause);
            }
        } else if (!z10) {
            C0358g.m593q(cause);
        }
        int i11 = C21191i.f69052d;
        C21191i.a aVar = new C21191i.a();
        aVar.f69055a = obj;
        aVar.f69057c = i10;
        throw C21191i.m27941e(cause, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX INFO: renamed from: n */
    public static void m32212n(AbstractC21205w abstractC21205w, Exception exc, Object obj, String str) throws IOException {
        boolean z10;
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        Annotation[] annotationArr = C0358g.f1227a;
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        if (abstractC21205w != null) {
            if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRAP_EXCEPTIONS)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        if (cause instanceof IOException) {
            if (!z10 || !(cause instanceof C21191i)) {
                throw ((IOException) cause);
            }
        } else if (!z10) {
            C0358g.m593q(cause);
        }
        int i10 = C21191i.f69052d;
        throw C21191i.m27941e(cause, new C21191i.a(obj, str));
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: c */
    public final Class<T> mo27944c() {
        return this.f89335a;
    }

    /* JADX INFO: renamed from: l */
    public final void m32213l(Object obj, AbstractC21205w abstractC21205w) throws C21191i {
        abstractC21205w.f69085a.getClass();
        String str = "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured";
        Class<T> cls = this.f89335a;
        if (cls != null) {
            abstractC21205w.m27975o().m302b(null, cls, C0128n.f434d);
        }
        abstractC21205w.m27981u(str);
        throw null;
    }

    public AbstractC25813U(AbstractC21189g abstractC21189g) {
        this.f89335a = (Class<T>) abstractC21189g.f69047b;
    }

    public AbstractC25813U(int i10, Class cls) {
        this.f89335a = cls;
    }

    public AbstractC25813U(AbstractC25813U<?> abstractC25813U) {
        this.f89335a = (Class<T>) abstractC25813U.f89335a;
    }
}
