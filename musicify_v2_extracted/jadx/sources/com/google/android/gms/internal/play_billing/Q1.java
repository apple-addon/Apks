package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q1 f54018b = new Q1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f54019a = new ConcurrentHashMap();

    public Q1() {
        int i10 = C4782k1.f54119a;
    }

    public final T1 a(Class cls) {
        T1 t1W;
        ConcurrentHashMap concurrentHashMap = this.f54019a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (T1) obj;
        }
        Gj.r rVar = U1.f54041a;
        if (!AbstractC4802p1.class.isAssignableFrom(cls)) {
            int i10 = M0.f53976a;
        }
        int i11 = M0.f53976a;
        if (!AbstractC4802p1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            K1 k10 = (K1) AbstractC4802p1.n(cls.asSubclass(AbstractC4802p1.class)).i(3);
            boolean zB = k10.b();
            C4758e1 c4758e1 = C4762f1.f54100a;
            if (zB) {
                t1W = new P1(U1.f54041a, k10.a());
            } else {
                Gj.r rVar2 = U1.f54041a;
                if (k10.c() - 1 == 1) {
                    c4758e1 = null;
                }
                t1W = O1.w(k10, rVar2, c4758e1);
            }
            T1 t9 = (T1) concurrentHashMap.putIfAbsent(cls, t1W);
            return t9 != null ? t9 : t1W;
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
