package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f6 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.K3 f53745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f53746d;

    public f6(com.google.android.gms.internal.measurement.K3 r2) {
            r1 = this;
            java.lang.String r0 = "require"
            r1.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f53746d = r0
            r1.f53745c = r2
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r3, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r4) {
            r2 = this;
            java.lang.String r0 = "require"
            r1 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r1, r0, r4)
            r0 = 0
            java.lang.Object r4 = r4.get(r0)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r0 = r3.f53817b
            com.google.android.gms.internal.measurement.q r3 = r0.a(r3, r4)
            java.lang.String r3 = r3.e()
            java.util.HashMap r4 = r2.f53746d
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L26
            java.lang.Object r2 = r4.get(r3)
            com.google.android.gms.internal.measurement.q r2 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r2
            return r2
        L26:
            com.google.android.gms.internal.measurement.K3 r2 = r2.f53745c
            java.util.HashMap r2 = r2.f53473a
            boolean r0 = r2.containsKey(r3)
            if (r0 == 0) goto L49
            java.lang.Object r2 = r2.get(r3)
            java.util.concurrent.Callable r2 = (java.util.concurrent.Callable) r2
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Exception -> L3d
            com.google.android.gms.internal.measurement.q r2 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r2     // Catch: java.lang.Exception -> L3d
            goto L4b
        L3d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r4 = "Failed to create API implementation: "
            java.lang.String r3 = A.b.e(r4, r3)
            r2.<init>(r3)
            throw r2
        L49:
            com.google.android.gms.internal.measurement.x r2 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
        L4b:
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r0 == 0) goto L55
            r0 = r2
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.AbstractC4643m) r0
            r4.put(r3, r0)
        L55:
            return r2
    }
}
