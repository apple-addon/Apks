package androidx.glance.appwidget.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f31265c = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f31267b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f31266a = new J();

    public final <T> g0<T> a(Class<T> cls) {
        AbstractC2894q<?> abstractC2894q;
        g0<T> g0VarB;
        Class<?> cls2;
        C2902z.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f31267b;
        g0<T> g0Var = (g0) concurrentHashMap.get(cls);
        if (g0Var != null) {
            return g0Var;
        }
        J j10 = this.f31266a;
        j10.getClass();
        Class<?> cls3 = h0.f31285a;
        if (!AbstractC2900x.class.isAssignableFrom(cls) && (cls2 = h0.f31285a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        P pA = j10.f31232a.a(cls);
        if (pA.a()) {
            if (AbstractC2900x.class.isAssignableFrom(cls)) {
                g0VarB = new W<>(h0.f31287c, C2895s.f31370a, pA.b());
            } else {
                m0<?, ?> m0Var = h0.f31286b;
                AbstractC2894q<?> abstractC2894q2 = C2895s.f31371b;
                if (abstractC2894q2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                g0VarB = new W<>(m0Var, abstractC2894q2, pA.b());
            }
        } else if (AbstractC2900x.class.isAssignableFrom(cls)) {
            Y y10 = Z.f31261b;
            G g10 = H.f31228b;
            o0 o0Var = h0.f31287c;
            r rVar = J.b.f31233a[pA.c().ordinal()] != 1 ? C2895s.f31370a : null;
            N n10 = O.f31238b;
            int[] iArr = V.f31240p;
            if (!(pA instanceof f0)) {
                throw null;
            }
            g0VarB = V.B((f0) pA, y10, g10, o0Var, rVar, n10);
        } else {
            X x10 = Z.f31260a;
            F f10 = H.f31227a;
            m0<?, ?> m0Var2 = h0.f31286b;
            if (J.b.f31233a[pA.c().ordinal()] != 1) {
                AbstractC2894q<?> abstractC2894q3 = C2895s.f31371b;
                if (abstractC2894q3 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                abstractC2894q = abstractC2894q3;
            } else {
                abstractC2894q = null;
            }
            M m10 = O.f31237a;
            int[] iArr2 = V.f31240p;
            if (!(pA instanceof f0)) {
                throw null;
            }
            g0VarB = V.B((f0) pA, x10, f10, m0Var2, abstractC2894q, m10);
        }
        g0<T> g0Var2 = (g0) concurrentHashMap.putIfAbsent(cls, g0VarB);
        return g0Var2 != null ? g0Var2 : g0VarB;
    }
}
