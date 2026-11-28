package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4646m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4646m2 f53816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C f53817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f53818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f53819d;

    public C4646m2(com.google.android.gms.internal.measurement.C4646m2 r2, com.google.android.gms.internal.measurement.C r3) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f53818c = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f53819d = r0
            r1.f53816a = r2
            r1.f53817b = r3
            return
    }

    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4601g r4) {
            r3 = this;
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            java.util.Iterator r1 = r4.H()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r0 = r1.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.google.android.gms.internal.measurement.q r0 = r4.u(r0)
            com.google.android.gms.internal.measurement.C r2 = r3.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r3, r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r2 == 0) goto L6
        L24:
            return r0
    }

    public final com.google.android.gms.internal.measurement.InterfaceC4671q b(com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r1 = this;
            com.google.android.gms.internal.measurement.C r0 = r1.f53817b
            com.google.android.gms.internal.measurement.q r1 = r0.a(r1, r2)
            return r1
    }

    public final com.google.android.gms.internal.measurement.InterfaceC4671q c(java.lang.String r2) {
            r1 = this;
        L0:
            java.util.HashMap r0 = r1.f53818c
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L11
            java.util.HashMap r1 = r1.f53818c
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            return r1
        L11:
            com.google.android.gms.internal.measurement.m2 r1 = r1.f53816a
            if (r1 == 0) goto L16
            goto L0
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = " is not defined"
            java.lang.String r2 = A.c.d(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    public final com.google.android.gms.internal.measurement.C4646m2 d() {
            r2 = this;
            com.google.android.gms.internal.measurement.m2 r0 = new com.google.android.gms.internal.measurement.m2
            com.google.android.gms.internal.measurement.C r1 = r2.f53817b
            r0.<init>(r2, r1)
            return r0
    }

    public final void e(java.lang.String r2, com.google.android.gms.internal.measurement.InterfaceC4671q r3) {
            r1 = this;
            java.util.HashMap r0 = r1.f53819d
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L13
            java.util.HashMap r1 = r1.f53818c
            if (r3 != 0) goto L10
            r1.remove(r2)
            return
        L10:
            r1.put(r2, r3)
        L13:
            return
    }

    public final boolean f(java.lang.String r2) {
            r1 = this;
        L0:
            java.util.HashMap r0 = r1.f53818c
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            com.google.android.gms.internal.measurement.m2 r1 = r1.f53816a
            if (r1 == 0) goto Lf
            goto L0
        Lf:
            r1 = 0
            return r1
    }

    public final void g(java.lang.String r3, com.google.android.gms.internal.measurement.InterfaceC4671q r4) {
            r2 = this;
        L0:
            java.util.HashMap r0 = r2.f53818c
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L14
            com.google.android.gms.internal.measurement.m2 r0 = r2.f53816a
            if (r0 == 0) goto L14
            boolean r1 = r0.f(r3)
            if (r1 == 0) goto L14
            r2 = r0
            goto L0
        L14:
            java.util.HashMap r0 = r2.f53819d
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L27
            java.util.HashMap r2 = r2.f53818c
            if (r4 != 0) goto L24
            r2.remove(r3)
            return
        L24:
            r2.put(r3, r4)
        L27:
            return
    }
}
