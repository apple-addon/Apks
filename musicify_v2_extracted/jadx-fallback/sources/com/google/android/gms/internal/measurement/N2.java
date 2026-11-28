package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N2 implements com.google.android.gms.internal.measurement.InterfaceC4715w2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F.C1093a f53559b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.util.Map<java.lang.String, ?> f53560a;

    static {
            F.a r0 = new F.a
            r0.<init>()
            com.google.android.gms.internal.measurement.N2.f53559b = r0
            return
    }

    public static synchronized void a() {
            java.lang.Class<com.google.android.gms.internal.measurement.N2> r0 = com.google.android.gms.internal.measurement.N2.class
            monitor-enter(r0)
            F.a r1 = com.google.android.gms.internal.measurement.N2.f53559b     // Catch: java.lang.Throwable -> L1c
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L1c
            F.a$e r1 = (F.C1093a.e) r1     // Catch: java.lang.Throwable -> L1c
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1c
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1c
            if (r2 != 0) goto L1e
            F.a r1 = com.google.android.gms.internal.measurement.N2.f53559b     // Catch: java.lang.Throwable -> L1c
            r1.clear()     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return
        L1c:
            r1 = move-exception
            goto L29
        L1e:
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L1c
            com.google.android.gms.internal.measurement.N2 r1 = (com.google.android.gms.internal.measurement.N2) r1     // Catch: java.lang.Throwable -> L1c
            r1.getClass()     // Catch: java.lang.Throwable -> L1c
            r1 = 0
            throw r1     // Catch: java.lang.Throwable -> L1c
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4715w2
    public final java.lang.Object n(java.lang.String r1) {
            r0 = this;
            java.util.Map<java.lang.String, ?> r0 = r0.f53560a
            r0.getClass()
            java.lang.Object r0 = r0.get(r1)
            return r0
    }
}
