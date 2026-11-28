package kotlin.jvm.internal;

import J3.C1334e;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {
    public static Collection a(Object obj) {
        if ((obj instanceof p328pi.a) && !(obj instanceof p328pi.b)) {
            h(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            l.k(e10, J.class.getName());
            throw e10;
        }
    }

    public static Map b(Object obj) {
        if ((obj instanceof p328pi.a) && !(obj instanceof p328pi.d)) {
            h(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            l.k(e10, J.class.getName());
            throw e10;
        }
    }

    public static Set c(Object obj) {
        if ((obj instanceof p328pi.a) && !(obj instanceof p328pi.e)) {
            h(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            l.k(e10, J.class.getName());
            throw e10;
        }
    }

    public static void d(int i10, Object obj) {
        if (obj == null || e(i10, obj)) {
            return;
        }
        h(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    public static boolean e(int i10, Object obj) {
        int arity;
        if (obj instanceof InterfaceC2826f) {
            if (obj instanceof InterfaceC5265i) {
                arity = ((InterfaceC5265i) obj).getArity();
            } else if (obj instanceof p308oi.a) {
                arity = 0;
            } else if (obj instanceof p308oi.l) {
                arity = 1;
            } else if (obj instanceof p308oi.p) {
                arity = 2;
            } else if (obj instanceof p308oi.q) {
                arity = 3;
            } else if (obj instanceof p308oi.r) {
                arity = 4;
            } else if (obj instanceof p308oi.s) {
                arity = 5;
            } else if (obj instanceof p308oi.t) {
                arity = 6;
            } else if (obj instanceof p308oi.u) {
                arity = 7;
            } else if (obj instanceof p308oi.v) {
                arity = 8;
            } else if (obj instanceof p308oi.w) {
                arity = 9;
            } else if (obj instanceof p308oi.b) {
                arity = 10;
            } else if (obj instanceof p308oi.c) {
                arity = 11;
            } else if (obj instanceof p308oi.d) {
                arity = 12;
            } else if (obj instanceof p308oi.e) {
                arity = 13;
            } else if (obj instanceof p308oi.f) {
                arity = 14;
            } else if (obj instanceof p308oi.g) {
                arity = 15;
            } else if (obj instanceof p308oi.h) {
                arity = 16;
            } else if (obj instanceof p308oi.i) {
                arity = 17;
            } else if (obj instanceof p308oi.j) {
                arity = 18;
            } else if (obj instanceof p308oi.k) {
                arity = 19;
            } else if (obj instanceof p308oi.m) {
                arity = 20;
            } else if (obj instanceof p308oi.n) {
                arity = 21;
            } else {
                arity = obj instanceof p308oi.o ? 22 : -1;
            }
            if (arity == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof p328pi.a) || (obj instanceof p328pi.c);
        }
        return false;
    }

    public static boolean g(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof p328pi.a) || (obj instanceof p328pi.e);
        }
        return false;
    }

    public static void h(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(C1334e.a(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        l.k(classCastException, J.class.getName());
        throw classCastException;
    }
}
