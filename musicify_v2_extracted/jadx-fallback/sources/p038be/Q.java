package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"UseSparseArrays"})
public final class Q extends p227ke.f {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p146ge.C4993b f35930H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final p227ke.a f35931I = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p038be.C3135y f35932A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final com.google.android.gms.cast.CastDevice f35933B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final java.util.HashMap f35934C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final java.util.HashMap f35935D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final p060ce.W f35936E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final java.util.List f35937F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f35938G;
    public final p038be.P l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.gms.internal.cast.HandlerC4496s0 f35939m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35940n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35941o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Ve.l f35942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Ve.l f35943q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f35944r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final java.lang.Object f35945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.lang.Object f35946t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p038be.C3115d f35947u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public java.lang.String f35948v;
    public double w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f35949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f35950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f35951z;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastClient"
            r0.<init>(r2, r1)
            p038be.Q.f35930H = r0
            be.B r0 = new be.B
            r0.<init>()
            ke.a r1 = new ke.a
            ke.a$g r2 = p146ge.n.f58791a
            java.lang.String r3 = "Cast.API_CXLESS"
            r1.<init>(r3, r0, r2)
            p038be.Q.f35931I = r1
            return
    }

    public Q(android.content.Context r7, p038be.C3116e.b r8) {
            r6 = this;
            ke.f$a r5 = ke.f.a.f62878c
            r2 = 0
            ke.a r3 = p038be.Q.f35931I
            r0 = r6
            r1 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            be.P r6 = new be.P
            r6.<init>(r0)
            r0.l = r6
            java.lang.Object r6 = new java.lang.Object
            r6.<init>()
            r0.f35945s = r6
            java.lang.Object r6 = new java.lang.Object
            r6.<init>()
            r0.f35946t = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r6 = java.util.Collections.synchronizedList(r6)
            r0.f35937F = r6
            ce.W r6 = r4.f35989b
            r0.f35936E = r6
            com.google.android.gms.cast.CastDevice r6 = r4.f35988a
            r0.f35933B = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r0.f35934C = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r0.f35935D = r6
            java.util.concurrent.atomic.AtomicLong r6 = new java.util.concurrent.atomic.AtomicLong
            r7 = 0
            r6.<init>(r7)
            r0.f35944r = r6
            r6 = 1
            r0.f35938G = r6
            r0.n()
            return
    }

    public final void e(int r5) {
            r4 = this;
            java.lang.Object r0 = r4.f35946t
            monitor-enter(r0)
            Ve.l r1 = r4.f35943q     // Catch: java.lang.Throwable -> L9
            if (r1 != 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r4 = move-exception
            goto L28
        Lb:
            r2 = 0
            if (r5 != 0) goto L18
            com.google.android.gms.common.api.Status r5 = new com.google.android.gms.common.api.Status     // Catch: java.lang.Throwable -> L9
            r3 = 0
            r5.<init>(r3, r2, r2, r2)     // Catch: java.lang.Throwable -> L9
            r1.b(r5)     // Catch: java.lang.Throwable -> L9
            goto L24
        L18:
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status     // Catch: java.lang.Throwable -> L9
            r3.<init>(r5, r2, r2, r2)     // Catch: java.lang.Throwable -> L9
            ke.b r5 = O2.j.g(r3)     // Catch: java.lang.Throwable -> L9
            r1.a(r5)     // Catch: java.lang.Throwable -> L9
        L24:
            r4.f35943q = r2     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r4
    }

    public final void f(int r1, long r2) {
            r0 = this;
            java.util.HashMap r0 = r0.f35934C
            monitor-enter(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L27
            java.lang.Object r3 = r0.get(r2)     // Catch: java.lang.Throwable -> L27
            Ve.l r3 = (Ve.l) r3     // Catch: java.lang.Throwable -> L27
            r0.remove(r2)     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L26
            r0 = 0
            if (r1 != 0) goto L1a
            r3.b(r0)
            return
        L1a:
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r2.<init>(r1, r0, r0, r0)
            ke.b r0 = O2.j.g(r2)
            r3.a(r0)
        L26:
            return
        L27:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r1
    }

    public final android.os.Handler g() {
            r2 = this;
            com.google.android.gms.internal.cast.s0 r0 = r2.f35939m
            if (r0 != 0) goto Ld
            com.google.android.gms.internal.cast.s0 r0 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r1 = r2.f62873g
            r0.<init>(r1)
            r2.f35939m = r0
        Ld:
            com.google.android.gms.internal.cast.s0 r2 = r2.f35939m
            return r2
    }

    public final void h() {
            r3 = this;
            ge.b r0 = p038be.Q.f35930H
            java.lang.String r1 = "removing all MessageReceivedCallbacks"
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.a(r1, r2)
            java.util.HashMap r3 = r3.f35935D
            monitor-enter(r3)
            r3.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    public final void i() {
            r1 = this;
            boolean r1 = r1.j()
            java.lang.String r0 = "Not connected to device"
            p283ne.C5538m.j(r0, r1)
            return
    }

    public final boolean j() {
            r1 = this;
            int r1 = r1.f35938G
            r0 = 3
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final void k(int r5) {
            r4 = this;
            java.lang.Object r0 = r4.f35945s
            monitor-enter(r0)
            Ve.l r1 = r4.f35942p     // Catch: java.lang.Throwable -> L15
            r2 = 0
            if (r1 == 0) goto L17
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status     // Catch: java.lang.Throwable -> L15
            r3.<init>(r5, r2, r2, r2)     // Catch: java.lang.Throwable -> L15
            ke.b r5 = O2.j.g(r3)     // Catch: java.lang.Throwable -> L15
            r1.a(r5)     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r4 = move-exception
            goto L1b
        L17:
            r4.f35942p = r2     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r4
    }

    public final Ve.F l(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            p146ge.C4992a.c(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L3c
            int r0 = r4.length()
            r1 = 524288(0x80000, float:7.34684E-40)
            if (r0 > r1) goto L2a
            le.p$a r0 = p245le.AbstractC5411p.a()
            be.C r1 = new be.C
            r1.<init>(r2, r3, r4)
            r0.f64446a = r1
            r3 = 8405(0x20d5, float:1.1778E-41)
            r0.f64449d = r3
            le.P r3 = r0.a()
            r4 = 1
            Ve.F r2 = r2.d(r4, r3)
            return r2
        L2a:
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            ge.b r3 = p038be.Q.f35930H
            java.lang.String r4 = "Message send failed. Message exceeds maximum size"
            r3.c(r4, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Message exceeds maximum size524288"
            r2.<init>(r3)
            throw r2
        L3c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The message payload cannot be null or empty"
            r2.<init>(r3)
            throw r2
    }

    public final Ve.F m(java.lang.String r3, p038be.C3116e.d r4) {
            r2 = this;
            p146ge.C4992a.c(r3)
            java.util.HashMap r0 = r2.f35935D
            monitor-enter(r0)
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            le.p$a r0 = p245le.AbstractC5411p.a()
            be.J r1 = new be.J
            r1.<init>(r2, r3, r4)
            r0.f64446a = r1
            r3 = 8413(0x20dd, float:1.1789E-41)
            r0.f64449d = r3
            le.P r3 = r0.a()
            r4 = 1
            Ve.F r2 = r2.d(r4, r3)
            return r2
        L23:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r2
    }

    public final void n() {
            r2 = this;
            com.google.android.gms.cast.CastDevice r2 = r2.f35933B
            ge.D r0 = r2.f52757j
            r1 = 2048(0x800, float:2.87E-42)
            boolean r0 = r0.a(r1)
            if (r0 == 0) goto Ld
            goto L24
        Ld:
            r0 = 4
            ge.D r1 = r2.f52757j
            boolean r0 = r1.a(r0)
            if (r0 == 0) goto L24
            r0 = 1
            boolean r0 = r1.a(r0)
            if (r0 != 0) goto L24
            java.lang.String r0 = "Chromecast Audio"
            java.lang.String r2 = r2.f52753e
            r0.equals(r2)
        L24:
            return
    }
}
