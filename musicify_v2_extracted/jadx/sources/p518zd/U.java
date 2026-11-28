package p518zd;

import Ad.n;
import Bd.h;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import p164hd.InterfaceC5015i;
import p303od.a;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.v;
import p303od.w;
import p342qd.e;
import p422ud.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U<T> extends l<T> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f87387b = new Object();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<T> f87388a;

    public U(Class<T> cls) {
        this.f87388a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static l j(w wVar, c cVar, l lVar) throws i {
        Object obj;
        l m10;
        g gVarA;
        Object objD;
        l lVarB;
        Object obj2 = f87387b;
        HashMap map = wVar.f67410d.f74280b;
        if (map == null || (obj = map.get(obj2)) == null) {
            obj = Collections.EMPTY_MAP.get(obj2);
        } else if (obj == e.a.f74278d) {
            obj = null;
        }
        Map identityHashMap = (Map) obj;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            e.a aVar = wVar.f67410d;
            e.a aVar2 = e.a.f74277c;
            aVar.getClass();
            Map map2 = Collections.EMPTY_MAP;
            HashMap map3 = aVar.f74280b;
            if (map3 == null) {
                HashMap map4 = new HashMap();
                map4.put(obj2, identityHashMap);
                aVar = new e.a(map4);
            } else {
                map3.put(obj2, identityHashMap);
            }
            wVar.f67410d = aVar;
        } else if (identityHashMap.get(cVar) != null) {
            return lVar;
        }
        identityHashMap.put(cVar, Boolean.TRUE);
        try {
            a aVarC = wVar.f67407a.c();
            if (!(cVar != null) || (gVarA = cVar.a()) == null || (objD = aVarC.D(gVarA)) == null) {
                m10 = lVar;
            } else {
                cVar.a();
                h hVarB = wVar.b(objD);
                wVar.o();
                p303od.g gVarA2 = hVarB.a();
                if (lVar != null || gVarA2.y1()) {
                    lVarB = lVar;
                } else {
                    lVarB = wVar.f67414h.b(gVarA2);
                    if (lVarB == null && (lVarB = wVar.f67409c.b(gVarA2)) == null && (lVarB = wVar.e(gVarA2)) == null) {
                        lVarB = wVar.p(gVarA2.f67370b);
                    }
                }
                m10 = new M(hVarB, gVarA2, lVarB);
            }
            return m10 != null ? wVar.r(m10, cVar) : lVar;
        } finally {
            identityHashMap.remove(cVar);
        }
    }

    public static InterfaceC5015i.d k(w wVar, c cVar, Class cls) {
        return cVar != null ? cVar.b(wVar.f67407a, cls) : wVar.f67407a.d(cls);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public static void m(w wVar, Exception exc, Object obj, int i10) throws IOException {
        boolean z10;
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        Annotation[] annotationArr = Bd.g.f1245a;
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        if (wVar != null) {
            if (wVar.f67407a.j(v.WRAP_EXCEPTIONS)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        if (cause instanceof IOException) {
            if (!z10 || !(cause instanceof i)) {
                throw ((IOException) cause);
            }
        } else if (!z10) {
            Bd.g.q(cause);
        }
        int i11 = i.f67375d;
        i.a aVar = new i.a();
        aVar.f67378a = obj;
        aVar.f67380c = i10;
        throw i.e(cause, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public static void n(w wVar, Exception exc, Object obj, String str) throws IOException {
        boolean z10;
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        Annotation[] annotationArr = Bd.g.f1245a;
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        if (wVar != null) {
            if (wVar.f67407a.j(v.WRAP_EXCEPTIONS)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        if (cause instanceof IOException) {
            if (!z10 || !(cause instanceof i)) {
                throw ((IOException) cause);
            }
        } else if (!z10) {
            Bd.g.q(cause);
        }
        int i10 = i.f67375d;
        throw i.e(cause, new i.a(obj, str));
    }

    @Override // p303od.l
    public final Class<T> c() {
        return this.f87388a;
    }

    public final void l(Object obj, w wVar) throws i {
        wVar.f67407a.getClass();
        String str = "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured";
        Class<T> cls = this.f87388a;
        if (cls != null) {
            wVar.o().b(null, cls, n.f464d);
        }
        wVar.u(str);
        throw null;
    }

    public U(p303od.g gVar) {
        this.f87388a = (Class<T>) gVar.f67370b;
    }

    public U(int i10, Class cls) {
        this.f87388a = cls;
    }

    public U(U<?> u9) {
        this.f87388a = (Class<T>) u9.f87388a;
    }
}
