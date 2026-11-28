package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4360b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p146ge.C4993b f53063v = null;
    public static final java.lang.String w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f53064x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.Z0 f53065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List f53066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List f53067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List f53068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Map f53069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4521v1 f53070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f53071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f53072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f53073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p060ce.C3205e f53074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f53075k;
    public java.lang.String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.gms.internal.cast.C4469o4 f53076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.lang.String f53077n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.lang.String f53078o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.lang.String f53079p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.lang.String f53080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.lang.String f53081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.lang.String f53082s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f53083t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f53084u;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "SessionFlowSummary"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.C4360b.f53063v = r0
            java.lang.String r0 = "22.2.0"
            com.google.android.gms.internal.cast.C4360b.w = r0
            long r0 = java.lang.System.currentTimeMillis()
            com.google.android.gms.internal.cast.C4360b.f53064x = r0
            return
    }

    public C4360b(com.google.android.gms.internal.cast.C4521v1 r3, java.lang.String r4) {
            r2 = this;
            r2.<init>()
            com.google.android.gms.internal.cast.Z0 r0 = new com.google.android.gms.internal.cast.Z0
            r0.<init>()
            r2.f53065a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = java.util.Collections.synchronizedList(r0)
            r2.f53066b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = java.util.Collections.synchronizedList(r0)
            r2.f53067c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = java.util.Collections.synchronizedList(r0)
            r2.f53068d = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Map r0 = java.util.Collections.synchronizedMap(r0)
            r2.f53069e = r0
            r0 = 0
            r2.f53083t = r0
            r2.f53070f = r3
            r2.f53071g = r4
            long r3 = java.lang.System.currentTimeMillis()
            r2.f53072h = r3
            long r3 = com.google.android.gms.internal.cast.C4360b.f53064x
            r0 = 1
            long r0 = r0 + r3
            com.google.android.gms.internal.cast.C4360b.f53064x = r0
            r2.f53073i = r3
            return
    }

    public final void a(p060ce.C3205e r4) {
            r3 = this;
            if (r4 != 0) goto L7
            r4 = 2
            r3.b(r4)
            return
        L7:
            com.google.android.gms.cast.CastDevice r0 = r4.j()
            if (r0 != 0) goto L12
            r4 = 3
            r3.b(r4)
            return
        L12:
            r3.f53074j = r4
            java.lang.String r1 = r3.l
            java.lang.String r2 = r0.f52759x
            if (r1 != 0) goto L44
            r3.l = r2
            java.lang.String r1 = r0.f52753e
            r3.f53077n = r1
            int r1 = r0.d0()
            r3.f53083t = r1
            ge.d r0 = r0.b0()
            if (r0 == 0) goto L40
            java.lang.String r1 = r0.f58777d
            r3.f53078o = r1
            java.lang.String r1 = r0.f58778e
            r3.f53079p = r1
            java.lang.String r1 = r0.f58779f
            r3.f53080q = r1
            java.lang.String r1 = r0.f58780g
            r3.f53081r = r1
            java.lang.String r0 = r0.f58781h
            r3.f53082s = r0
        L40:
            r4.i()
            return
        L44:
            boolean r4 = android.text.TextUtils.equals(r1, r2)
            if (r4 != 0) goto L4e
            r4 = 5
            r3.b(r4)
        L4e:
            return
    }

    public final void b(int r5) {
            r4 = this;
            int r0 = r5 + (-1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.Map r1 = r4.f53069e
            java.lang.Object r2 = r1.get(r0)
            com.google.android.gms.internal.cast.D r2 = (com.google.android.gms.internal.cast.D) r2
            if (r2 != 0) goto L22
            I.v1 r2 = new I.v1
            r2.<init>(r5)
            com.google.android.gms.internal.cast.D r5 = new com.google.android.gms.internal.cast.D
            r5.<init>(r2)
            long r2 = r4.f53072h
            r5.f52883c = r2
            r1.put(r0, r5)
            return
        L22:
            java.util.concurrent.atomic.AtomicInteger r4 = r2.f52884d
            r4.incrementAndGet()
            long r4 = java.lang.System.currentTimeMillis()
            r2.f52882b = r4
            return
    }
}
