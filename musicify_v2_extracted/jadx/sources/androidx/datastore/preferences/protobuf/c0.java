package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0 f30647c = new c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f30649b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f30648a = new I();

    public final <T> f0<T> a(Class<T> cls) {
        AbstractC2843p<?> abstractC2843p;
        f0<T> f0VarY;
        Class<?> cls2;
        C2851y.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f30649b;
        f0<T> f0Var = (f0) concurrentHashMap.get(cls);
        if (f0Var != null) {
            return f0Var;
        }
        I i10 = this.f30648a;
        i10.getClass();
        Class<?> cls3 = g0.f30664a;
        if (!AbstractC2849w.class.isAssignableFrom(cls) && (cls2 = g0.f30664a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        O oA = i10.f30612a.a(cls);
        if (oA.a()) {
            if (AbstractC2849w.class.isAssignableFrom(cls)) {
                f0VarY = new V<>(g0.f30666c, r.f30750a, oA.b());
            } else {
                l0<?, ?> l0Var = g0.f30665b;
                AbstractC2843p<?> abstractC2843p2 = r.f30751b;
                if (abstractC2843p2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                f0VarY = new V<>(l0Var, abstractC2843p2, oA.b());
            }
        } else if (AbstractC2849w.class.isAssignableFrom(cls)) {
            X x10 = Y.f30645b;
            F f10 = G.f30608b;
            n0 n0Var = g0.f30666c;
            C2844q c2844q = I.b.f30613a[oA.c().ordinal()] != 1 ? r.f30750a : null;
            M m10 = N.f30622b;
            int[] iArr = U.f30624p;
            if (!(oA instanceof e0)) {
                throw null;
            }
            f0VarY = U.y((e0) oA, x10, f10, n0Var, c2844q, m10);
        } else {
            W w = Y.f30644a;
            E e10 = G.f30607a;
            l0<?, ?> l0Var2 = g0.f30665b;
            if (I.b.f30613a[oA.c().ordinal()] != 1) {
                AbstractC2843p<?> abstractC2843p3 = r.f30751b;
                if (abstractC2843p3 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                abstractC2843p = abstractC2843p3;
            } else {
                abstractC2843p = null;
            }
            L l = N.f30621a;
            int[] iArr2 = U.f30624p;
            if (!(oA instanceof e0)) {
                throw null;
            }
            f0VarY = U.y((e0) oA, w, e10, l0Var2, abstractC2843p, l);
        }
        f0<T> f0Var2 = (f0) concurrentHashMap.putIfAbsent(cls, f0VarY);
        return f0Var2 != null ? f0Var2 : f0VarY;
    }
}
