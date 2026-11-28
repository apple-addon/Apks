package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.o7 f53234c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.b7 f53235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f53236b;

    static {
            com.google.android.gms.internal.cast.o7 r0 = new com.google.android.gms.internal.cast.o7
            r0.<init>()
            com.google.android.gms.internal.cast.o7.f53234c = r0
            return
    }

    public o7() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f53236b = r0
            com.google.android.gms.internal.cast.b7 r0 = new com.google.android.gms.internal.cast.b7
            r0.<init>()
            r1.f53235a = r0
            return
    }

    public final com.google.android.gms.internal.cast.r7 a(java.lang.Class r5) {
            r4 = this;
            java.nio.charset.Charset r0 = com.google.android.gms.internal.cast.Q6.f52973a
            if (r5 == 0) goto L64
            java.util.concurrent.ConcurrentHashMap r0 = r4.f53236b
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.cast.r7 r1 = (com.google.android.gms.internal.cast.r7) r1
            if (r1 != 0) goto L63
            com.google.android.gms.internal.cast.b7 r4 = r4.f53235a
            r4.getClass()
            com.google.android.gms.internal.cast.B1 r1 = com.google.android.gms.internal.cast.s7.f53288a
            java.lang.Class<com.google.android.gms.internal.cast.K6> r1 = com.google.android.gms.internal.cast.K6.class
            boolean r1 = r1.isAssignableFrom(r5)
            if (r1 != 0) goto L1f
            int r1 = com.google.android.gms.internal.cast.C4455m6.f53209a
        L1f:
            java.lang.Object r4 = r4.f53089a
            com.google.android.gms.internal.cast.a7 r4 = (com.google.android.gms.internal.cast.a7) r4
            com.google.android.gms.internal.cast.g7 r4 = r4.c(r5)
            boolean r1 = r4.a()
            if (r1 != 0) goto L49
            int r1 = com.google.android.gms.internal.cast.C4455m6.f53209a
            int r1 = com.google.android.gms.internal.cast.n7.f53219a
            int r1 = com.google.android.gms.internal.cast.Y6.f53036a
            com.google.android.gms.internal.cast.B1 r1 = com.google.android.gms.internal.cast.s7.f53288a
            int r2 = r4.c()
            int r2 = r2 + (-1)
            r3 = 1
            if (r2 == r3) goto L41
            com.google.android.gms.internal.cast.z6 r2 = com.google.android.gms.internal.cast.A6.f52867a
            goto L42
        L41:
            r2 = 0
        L42:
            int r3 = com.google.android.gms.internal.cast.f7.f53135a
            com.google.android.gms.internal.cast.l7 r4 = com.google.android.gms.internal.cast.l7.l(r4, r1, r2)
            goto L59
        L49:
            int r1 = com.google.android.gms.internal.cast.C4455m6.f53209a
            com.google.android.gms.internal.cast.B1 r1 = com.google.android.gms.internal.cast.s7.f53288a
            com.google.android.gms.internal.cast.z6 r2 = com.google.android.gms.internal.cast.A6.f52867a
            com.google.android.gms.internal.cast.i7 r4 = r4.b()
            com.google.android.gms.internal.cast.m7 r2 = new com.google.android.gms.internal.cast.m7
            r2.<init>(r1, r4)
            r4 = r2
        L59:
            java.lang.Object r5 = r0.putIfAbsent(r5, r4)
            com.google.android.gms.internal.cast.r7 r5 = (com.google.android.gms.internal.cast.r7) r5
            if (r5 == 0) goto L62
            return r5
        L62:
            return r4
        L63:
            return r1
        L64:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "messageType"
            r4.<init>(r5)
            throw r4
    }
}
