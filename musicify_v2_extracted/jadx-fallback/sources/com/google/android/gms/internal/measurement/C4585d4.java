package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4585d4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4585d4 f53712c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.M3 f53713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f53714b;

    static {
            com.google.android.gms.internal.measurement.d4 r0 = new com.google.android.gms.internal.measurement.d4
            r0.<init>()
            com.google.android.gms.internal.measurement.C4585d4.f53712c = r0
            return
    }

    public C4585d4() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f53714b = r0
            com.google.android.gms.internal.measurement.M3 r0 = new com.google.android.gms.internal.measurement.M3
            r0.<init>()
            r1.f53713a = r0
            return
    }

    public final <T> com.google.android.gms.internal.measurement.InterfaceC4599f4<T> a(java.lang.Class<T> r5) {
            r4 = this;
            java.nio.charset.Charset r0 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            if (r5 == 0) goto L4f
            java.util.concurrent.ConcurrentHashMap r0 = r4.f53714b
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.f4 r1 = (com.google.android.gms.internal.measurement.InterfaceC4599f4) r1
            if (r1 != 0) goto L4e
            com.google.android.gms.internal.measurement.M3 r4 = r4.f53713a
            r4.getClass()
            java.lang.Class<com.google.android.gms.internal.measurement.t3> r1 = com.google.android.gms.internal.measurement.AbstractC4695t3.class
            r1.isAssignableFrom(r5)
            com.google.android.gms.internal.measurement.N3 r4 = r4.f53556a
            com.google.android.gms.internal.measurement.S3 r4 = r4.c(r5)
            boolean r1 = r4.c()
            com.google.android.gms.internal.measurement.k3 r2 = com.google.android.gms.internal.measurement.C4626j3.f53788a
            if (r1 == 0) goto L30
            com.google.android.gms.internal.measurement.T3 r4 = r4.a()
            com.google.android.gms.internal.measurement.X3 r1 = new com.google.android.gms.internal.measurement.X3
            r1.<init>(r4)
            goto L45
        L30:
            int[] r1 = com.google.android.gms.internal.measurement.O3.f53575a
            com.google.android.gms.internal.measurement.a4 r3 = r4.b()
            int r3 = r3.ordinal()
            r1 = r1[r3]
            r3 = 1
            if (r1 == r3) goto L40
            goto L41
        L40:
            r2 = 0
        L41:
            com.google.android.gms.internal.measurement.W3 r1 = com.google.android.gms.internal.measurement.W3.l(r4, r2)
        L45:
            java.lang.Object r4 = r0.putIfAbsent(r5, r1)
            com.google.android.gms.internal.measurement.f4 r4 = (com.google.android.gms.internal.measurement.InterfaceC4599f4) r4
            if (r4 == 0) goto L4e
            return r4
        L4e:
            return r1
        L4f:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "messageType"
            r4.<init>(r5)
            throw r4
    }
}
