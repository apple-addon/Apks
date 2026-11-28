package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.Q1 f54018b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f54019a;

    static {
            com.google.android.gms.internal.play_billing.Q1 r0 = new com.google.android.gms.internal.play_billing.Q1
            r0.<init>()
            com.google.android.gms.internal.play_billing.Q1.f54018b = r0
            return
    }

    public Q1() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f54019a = r0
            int r1 = com.google.android.gms.internal.play_billing.C4782k1.f54119a
            return
    }

    public final com.google.android.gms.internal.play_billing.T1 a(java.lang.Class r6) {
            r5 = this;
            java.util.concurrent.ConcurrentHashMap r5 = r5.f54019a
            java.lang.Object r0 = r5.get(r6)
            if (r0 != 0) goto L7b
            Gj.r r0 = com.google.android.gms.internal.play_billing.U1.f54041a
            java.lang.Class<com.google.android.gms.internal.play_billing.p1> r0 = com.google.android.gms.internal.play_billing.AbstractC4802p1.class
            boolean r1 = r0.isAssignableFrom(r6)
            if (r1 != 0) goto L14
            int r1 = com.google.android.gms.internal.play_billing.M0.f53976a
        L14:
            int r1 = com.google.android.gms.internal.play_billing.M0.f53976a
            boolean r1 = r0.isAssignableFrom(r6)
            if (r1 == 0) goto L6b
            java.lang.Class r0 = r6.asSubclass(r0)     // Catch: java.lang.Exception -> L5a
            com.google.android.gms.internal.play_billing.p1 r0 = com.google.android.gms.internal.play_billing.AbstractC4802p1.n(r0)     // Catch: java.lang.Exception -> L5a
            r1 = 3
            java.lang.Object r0 = r0.i(r1)     // Catch: java.lang.Exception -> L5a
            com.google.android.gms.internal.play_billing.K1 r0 = (com.google.android.gms.internal.play_billing.K1) r0     // Catch: java.lang.Exception -> L5a
            boolean r1 = r0.b()
            com.google.android.gms.internal.play_billing.e1 r2 = com.google.android.gms.internal.play_billing.C4762f1.f54100a
            if (r1 == 0) goto L3f
            Gj.r r1 = com.google.android.gms.internal.play_billing.U1.f54041a
            com.google.android.gms.internal.play_billing.L1 r0 = r0.a()
            com.google.android.gms.internal.play_billing.P1 r2 = new com.google.android.gms.internal.play_billing.P1
            r2.<init>(r1, r0)
            goto L50
        L3f:
            Gj.r r1 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r0.c()
            int r3 = r3 + (-1)
            r4 = 1
            if (r3 == r4) goto L4b
            goto L4c
        L4b:
            r2 = 0
        L4c:
            com.google.android.gms.internal.play_billing.O1 r2 = com.google.android.gms.internal.play_billing.O1.w(r0, r1, r2)
        L50:
            java.lang.Object r5 = r5.putIfAbsent(r6, r2)
            com.google.android.gms.internal.play_billing.T1 r5 = (com.google.android.gms.internal.play_billing.T1) r5
            if (r5 == 0) goto L59
            return r5
        L59:
            return r2
        L5a:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r6 = r6.getName()
            java.lang.String r1 = "Unable to get message info for "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6, r5)
            throw r0
        L6b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.getName()
            java.lang.String r0 = "Unsupported message type: "
            java.lang.String r6 = r0.concat(r6)
            r5.<init>(r6)
            throw r5
        L7b:
            com.google.android.gms.internal.play_billing.T1 r0 = (com.google.android.gms.internal.play_billing.T1) r0
            return r0
    }
}
