package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f55416c = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f55418b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f55417a = new H();

    public final <T> f0<T> a(Class<T> cls) {
        f0<T> f0VarZ;
        Class<?> cls2;
        C4873y.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f55418b;
        f0<T> f0Var = (f0) concurrentHashMap.get(cls);
        if (f0Var != null) {
            return f0Var;
        }
        H h3 = this.f55417a;
        h3.getClass();
        Class<?> cls3 = g0.f55438a;
        if (!AbstractC4871w.class.isAssignableFrom(cls) && (cls2 = g0.f55438a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        N nA = h3.f55387a.a(cls);
        if (nA.a()) {
            if (AbstractC4871w.class.isAssignableFrom(cls)) {
                f0VarZ = new U<>(g0.f55441d, r.f55519a, nA.b());
            } else {
                l0<?, ?> l0Var = g0.f55439b;
                AbstractC4865p<?> abstractC4865p = r.f55520b;
                if (abstractC4865p == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                f0VarZ = new U<>(l0Var, abstractC4865p, nA.b());
            }
        } else if (AbstractC4871w.class.isAssignableFrom(cls)) {
            f0VarZ = nA.c() == a0.PROTO2 ? T.z(nA, X.f55415b, F.f55382b, g0.f55441d, r.f55519a, M.f55392b) : T.z(nA, X.f55415b, F.f55382b, g0.f55441d, null, M.f55392b);
        } else if (nA.c() == a0.PROTO2) {
            V v9 = X.f55414a;
            F.a aVar = F.f55381a;
            l0<?, ?> l0Var2 = g0.f55439b;
            AbstractC4865p<?> abstractC4865p2 = r.f55520b;
            if (abstractC4865p2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            f0VarZ = T.z(nA, v9, aVar, l0Var2, abstractC4865p2, M.f55391a);
        } else {
            f0VarZ = T.z(nA, X.f55414a, F.f55381a, g0.f55440c, null, M.f55391a);
        }
        f0<T> f0Var2 = (f0) concurrentHashMap.putIfAbsent(cls, f0VarZ);
        return f0Var2 != null ? f0Var2 : f0VarZ;
    }
}
