package kotlin.jvm.internal;

import ai.InterfaceC8529f;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p195J3.C2495e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21223b;
import p803oi.InterfaceC21224c;
import p803oi.InterfaceC21225d;
import p803oi.InterfaceC21226e;
import p803oi.InterfaceC21227f;
import p803oi.InterfaceC21228g;
import p803oi.InterfaceC21229h;
import p803oi.InterfaceC21230i;
import p803oi.InterfaceC21231j;
import p803oi.InterfaceC21232k;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21234m;
import p803oi.InterfaceC21235n;
import p803oi.InterfaceC21236o;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p803oi.InterfaceC21240s;
import p803oi.InterfaceC21241t;
import p803oi.InterfaceC21242u;
import p803oi.InterfaceC21243v;
import p803oi.InterfaceC21244w;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21666b;
import p819pi.InterfaceC21667c;
import p819pi.InterfaceC21668d;
import p819pi.InterfaceC21669e;

/* JADX INFO: renamed from: kotlin.jvm.internal.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19968J {
    /* JADX INFO: renamed from: a */
    public static Collection m26503a(Object obj) {
        if ((obj instanceof InterfaceC21665a) && !(obj instanceof InterfaceC21666b)) {
            m26510h(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            C19981l.m26529k(e10, C19968J.class.getName());
            throw e10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map m26504b(Object obj) {
        if ((obj instanceof InterfaceC21665a) && !(obj instanceof InterfaceC21668d)) {
            m26510h(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            C19981l.m26529k(e10, C19968J.class.getName());
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Set m26505c(Object obj) {
        if ((obj instanceof InterfaceC21665a) && !(obj instanceof InterfaceC21669e)) {
            m26510h(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            C19981l.m26529k(e10, C19968J.class.getName());
            throw e10;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m26506d(int i10, Object obj) {
        if (obj == null || m26507e(i10, obj)) {
            return;
        }
        m26510h(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m26507e(int i10, Object obj) {
        int arity;
        if (obj instanceof InterfaceC8529f) {
            if (obj instanceof InterfaceC19978i) {
                arity = ((InterfaceC19978i) obj).getArity();
            } else if (obj instanceof InterfaceC21222a) {
                arity = 0;
            } else if (obj instanceof InterfaceC21233l) {
                arity = 1;
            } else if (obj instanceof InterfaceC21237p) {
                arity = 2;
            } else if (obj instanceof InterfaceC21238q) {
                arity = 3;
            } else if (obj instanceof InterfaceC21239r) {
                arity = 4;
            } else if (obj instanceof InterfaceC21240s) {
                arity = 5;
            } else if (obj instanceof InterfaceC21241t) {
                arity = 6;
            } else if (obj instanceof InterfaceC21242u) {
                arity = 7;
            } else if (obj instanceof InterfaceC21243v) {
                arity = 8;
            } else if (obj instanceof InterfaceC21244w) {
                arity = 9;
            } else if (obj instanceof InterfaceC21223b) {
                arity = 10;
            } else if (obj instanceof InterfaceC21224c) {
                arity = 11;
            } else if (obj instanceof InterfaceC21225d) {
                arity = 12;
            } else if (obj instanceof InterfaceC21226e) {
                arity = 13;
            } else if (obj instanceof InterfaceC21227f) {
                arity = 14;
            } else if (obj instanceof InterfaceC21228g) {
                arity = 15;
            } else if (obj instanceof InterfaceC21229h) {
                arity = 16;
            } else if (obj instanceof InterfaceC21230i) {
                arity = 17;
            } else if (obj instanceof InterfaceC21231j) {
                arity = 18;
            } else if (obj instanceof InterfaceC21232k) {
                arity = 19;
            } else if (obj instanceof InterfaceC21234m) {
                arity = 20;
            } else if (obj instanceof InterfaceC21235n) {
                arity = 21;
            } else {
                arity = obj instanceof InterfaceC21236o ? 22 : -1;
            }
            if (arity == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m26508f(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof InterfaceC21665a) || (obj instanceof InterfaceC21667c);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m26509g(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof InterfaceC21665a) || (obj instanceof InterfaceC21669e);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static void m26510h(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(C2495e.m3980a(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        C19981l.m26529k(classCastException, C19968J.class.getName());
        throw classCastException;
    }
}
