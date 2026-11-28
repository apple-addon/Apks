package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<R> implements p015ad.d, p037bd.h {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final boolean f29020B = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final java.lang.RuntimeException f29021A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.d.a f29022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f29023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p015ad.f f29024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f29025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.Context f29026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.e f29027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f29028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Class<R> f29029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p015ad.a<?> f29030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f29031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29032k;
    public final com.bumptech.glide.g l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p037bd.i<R> f29033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.ArrayList f29034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p059cd.a.C0452a f29035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.concurrent.Executor f29036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Kc.v<R> f29037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Kc.m.d f29038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile Kc.m f29039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ad.i.a f29040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29042v;
    public android.graphics.drawable.Drawable w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29043x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29044y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f29045z;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<ad.i.a> {
        private static final /* synthetic */ ad.i.a[] $VALUES = null;
        public static final ad.i.a CLEARED = null;
        public static final ad.i.a COMPLETE = null;
        public static final ad.i.a FAILED = null;
        public static final ad.i.a PENDING = null;
        public static final ad.i.a RUNNING = null;
        public static final ad.i.a WAITING_FOR_SIZE = null;

        static {
                ad.i$a r0 = new ad.i$a
                java.lang.String r1 = "PENDING"
                r2 = 0
                r0.<init>(r1, r2)
                ad.i.a.PENDING = r0
                ad.i$a r1 = new ad.i$a
                java.lang.String r2 = "RUNNING"
                r3 = 1
                r1.<init>(r2, r3)
                ad.i.a.RUNNING = r1
                ad.i$a r2 = new ad.i$a
                java.lang.String r3 = "WAITING_FOR_SIZE"
                r4 = 2
                r2.<init>(r3, r4)
                ad.i.a.WAITING_FOR_SIZE = r2
                ad.i$a r3 = new ad.i$a
                java.lang.String r4 = "COMPLETE"
                r5 = 3
                r3.<init>(r4, r5)
                ad.i.a.COMPLETE = r3
                ad.i$a r4 = new ad.i$a
                java.lang.String r5 = "FAILED"
                r6 = 4
                r4.<init>(r5, r6)
                ad.i.a.FAILED = r4
                ad.i$a r5 = new ad.i$a
                java.lang.String r6 = "CLEARED"
                r7 = 5
                r5.<init>(r6, r7)
                ad.i.a.CLEARED = r5
                ad.i$a[] r0 = new ad.i.a[]{r0, r1, r2, r3, r4, r5}
                ad.i.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static ad.i.a valueOf(java.lang.String r1) {
                java.lang.Class<ad.i$a> r0 = ad.i.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ad.i$a r1 = (ad.i.a) r1
                return r1
        }

        public static ad.i.a[] values() {
                ad.i$a[] r0 = ad.i.a.$VALUES
                java.lang.Object r0 = r0.clone()
                ad.i$a[] r0 = (ad.i.a[]) r0
                return r0
        }
    }

    static {
            java.lang.String r0 = "GlideRequest"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            p015ad.i.f29020B = r0
            return
    }

    public i(android.content.Context r3, com.bumptech.glide.e r4, java.lang.Object r5, java.lang.Object r6, java.lang.Class r7, p015ad.a r8, int r9, int r10, com.bumptech.glide.g r11, p037bd.i r12, p015ad.f r13, java.util.ArrayList r14, p015ad.e r15, Kc.m r16, java.util.concurrent.Executor r17) {
            r2 = this;
            cd.a$a r0 = p059cd.a.f37201a
            r2.<init>()
            boolean r1 = p015ad.i.f29020B
            if (r1 == 0) goto L10
            int r1 = r2.hashCode()
            java.lang.String.valueOf(r1)
        L10:
            fd.d$a r1 = new fd.d$a
            r1.<init>()
            r2.f29022a = r1
            r2.f29023b = r5
            r2.f29026e = r3
            r2.f29027f = r4
            r2.f29028g = r6
            r2.f29029h = r7
            r2.f29030i = r8
            r2.f29031j = r9
            r2.f29032k = r10
            r2.l = r11
            r2.f29033m = r12
            r2.f29024c = r13
            r2.f29034n = r14
            r2.f29025d = r15
            r3 = r16
            r2.f29039s = r3
            r2.f29035o = r0
            r3 = r17
            r2.f29036p = r3
            ad.i$a r3 = ad.i.a.PENDING
            r2.f29040t = r3
            java.lang.RuntimeException r3 = r2.f29021A
            if (r3 != 0) goto L58
            com.bumptech.glide.f r3 = r4.f52374h
            java.util.Map<java.lang.Class<?>, java.lang.Object> r3 = r3.f52377a
            java.lang.Class<com.bumptech.glide.d$c> r4 = com.bumptech.glide.d.c.class
            boolean r3 = r3.containsKey(r4)
            if (r3 == 0) goto L58
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "Glide request origin trace"
            r3.<init>(r4)
            r2.f29021A = r3
        L58:
            return
    }

    @Override // p015ad.d
    public final boolean a() {
            r2 = this;
            java.lang.Object r0 = r2.f29023b
            monitor-enter(r0)
            ad.i$a r2 = r2.f29040t     // Catch: java.lang.Throwable -> Le
            ad.i$a r1 = ad.i.a.COMPLETE     // Catch: java.lang.Throwable -> Le
            if (r2 != r1) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // p015ad.d
    public final boolean b() {
            r2 = this;
            java.lang.Object r0 = r2.f29023b
            monitor-enter(r0)
            ad.i$a r2 = r2.f29040t     // Catch: java.lang.Throwable -> Le
            ad.i$a r1 = ad.i.a.COMPLETE     // Catch: java.lang.Throwable -> Le
            if (r2 != r1) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // p037bd.h
    public final void c(int r24, int r25) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            fd.d$a r3 = r0.f29022a
            r3.a()
            java.lang.Object r3 = r0.f29023b
            monitor-enter(r3)
            boolean r21 = p015ad.i.f29020B     // Catch: java.lang.Throwable -> L23
            if (r21 == 0) goto L1b
            int r4 = p103ed.h.f57232a     // Catch: java.lang.Throwable -> L23
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L23
            goto L1b
        L18:
            r1 = r3
            goto Lb7
        L1b:
            ad.i$a r4 = r0.f29040t     // Catch: java.lang.Throwable -> L23
            ad.i$a r5 = ad.i.a.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> L23
            if (r4 == r5) goto L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            r0 = move-exception
            goto L18
        L25:
            ad.i$a r4 = ad.i.a.RUNNING     // Catch: java.lang.Throwable -> L23
            r0.f29040t = r4     // Catch: java.lang.Throwable -> L23
            ad.a<?> r5 = r0.f29030i     // Catch: java.lang.Throwable -> L23
            r5.getClass()     // Catch: java.lang.Throwable -> L23
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r6) goto L35
            goto L3b
        L35:
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L23
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)     // Catch: java.lang.Throwable -> L23
        L3b:
            r0.f29043x = r1     // Catch: java.lang.Throwable -> L23
            if (r2 != r6) goto L41
            r1 = r2
            goto L47
        L41:
            float r1 = (float) r2     // Catch: java.lang.Throwable -> L23
            float r5 = r5 * r1
            int r1 = java.lang.Math.round(r5)     // Catch: java.lang.Throwable -> L23
        L47:
            r0.f29044y = r1     // Catch: java.lang.Throwable -> L23
            if (r21 == 0) goto L50
            int r1 = p103ed.h.f57232a     // Catch: java.lang.Throwable -> L23
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L23
        L50:
            Kc.m r2 = r0.f29039s     // Catch: java.lang.Throwable -> L23
            r1 = r3
            com.bumptech.glide.e r3 = r0.f29027f     // Catch: java.lang.Throwable -> Lac
            r5 = r4
            java.lang.Object r4 = r0.f29028g     // Catch: java.lang.Throwable -> Lac
            ad.a<?> r6 = r0.f29030i     // Catch: java.lang.Throwable -> Lac
            r7 = r5
            Ic.f r5 = r6.f29003j     // Catch: java.lang.Throwable -> Lac
            int r8 = r0.f29043x     // Catch: java.lang.Throwable -> Lac
            r9 = r7
            int r7 = r0.f29044y     // Catch: java.lang.Throwable -> Lac
            r10 = r8
            java.lang.Class<?> r8 = r6.f28988H     // Catch: java.lang.Throwable -> Lac
            r11 = r9
            java.lang.Class<R> r9 = r0.f29029h     // Catch: java.lang.Throwable -> Lac
            r12 = r10
            com.bumptech.glide.g r10 = r0.l     // Catch: java.lang.Throwable -> Lac
            r13 = r11
            Kc.l r11 = r6.f28996b     // Catch: java.lang.Throwable -> Lac
            r14 = r12
            ed.b r12 = r6.f29006y     // Catch: java.lang.Throwable -> Lac
            r15 = r13
            boolean r13 = r6.f29004k     // Catch: java.lang.Throwable -> Lac
            r16 = r14
            boolean r14 = r6.f28993U     // Catch: java.lang.Throwable -> Lac
            r17 = r15
            Ic.i r15 = r6.f29005x     // Catch: java.lang.Throwable -> Lac
            r18 = r2
            boolean r2 = r6.f29000f     // Catch: java.lang.Throwable -> Lac
            r19 = r2
            boolean r2 = r6.f28994V     // Catch: java.lang.Throwable -> Lac
            boolean r6 = r6.f28992T     // Catch: java.lang.Throwable -> Lac
            r20 = r2
            java.util.concurrent.Executor r2 = r0.f29036p     // Catch: java.lang.Throwable -> Lac
            r22 = r19
            r19 = r0
            r0 = r17
            r17 = r20
            r20 = r2
            r2 = r18
            r18 = r6
            r6 = r16
            r16 = r22
            Kc.m$d r2 = r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> Lac
            r3 = r19
            r3.f29038r = r2     // Catch: java.lang.Throwable -> Lac
            ad.i$a r2 = r3.f29040t     // Catch: java.lang.Throwable -> Lac
            if (r2 == r0) goto Lae
            r0 = 0
            r3.f29038r = r0     // Catch: java.lang.Throwable -> Lac
            goto Lae
        Lac:
            r0 = move-exception
            goto Lb7
        Lae:
            if (r21 == 0) goto Lb5
            int r0 = p103ed.h.f57232a     // Catch: java.lang.Throwable -> Lac
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> Lac
        Lb5:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lac
            return
        Lb7:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lac
            throw r0
    }

    @Override // p015ad.d
    public final void clear() {
            r5 = this;
            java.lang.Object r0 = r5.f29023b
            monitor-enter(r0)
            boolean r1 = r5.f29045z     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L43
            fd.d$a r1 = r5.f29022a     // Catch: java.lang.Throwable -> L14
            r1.a()     // Catch: java.lang.Throwable -> L14
            ad.i$a r1 = r5.f29040t     // Catch: java.lang.Throwable -> L14
            ad.i$a r2 = ad.i.a.CLEARED     // Catch: java.lang.Throwable -> L14
            if (r1 != r2) goto L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            r5 = move-exception
            goto L4b
        L16:
            r5.d()     // Catch: java.lang.Throwable -> L14
            Kc.v<R> r1 = r5.f29037q     // Catch: java.lang.Throwable -> L14
            r3 = 0
            if (r1 == 0) goto L21
            r5.f29037q = r3     // Catch: java.lang.Throwable -> L14
            goto L22
        L21:
            r1 = r3
        L22:
            java.lang.Object r3 = r5.f29025d     // Catch: java.lang.Throwable -> L14
            if (r3 == 0) goto L2c
            boolean r3 = r3.c(r5)     // Catch: java.lang.Throwable -> L14
            if (r3 == 0) goto L35
        L2c:
            bd.i<R> r3 = r5.f29033m     // Catch: java.lang.Throwable -> L14
            android.graphics.drawable.Drawable r4 = r5.e()     // Catch: java.lang.Throwable -> L14
            r3.g(r4)     // Catch: java.lang.Throwable -> L14
        L35:
            r5.f29040t = r2     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L42
            Kc.m r5 = r5.f29039s
            r5.getClass()
            Kc.m.e(r1)
        L42:
            return
        L43:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r1 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L14
            throw r5     // Catch: java.lang.Throwable -> L14
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    public final void d() {
            r3 = this;
            boolean r0 = r3.f29045z
            if (r0 != 0) goto L25
            fd.d$a r0 = r3.f29022a
            r0.a()
            bd.i<R> r0 = r3.f29033m
            r0.e(r3)
            Kc.m$d r0 = r3.f29038r
            if (r0 == 0) goto L24
            Kc.m r1 = r0.f10873c
            monitor-enter(r1)
            Kc.n<?> r2 = r0.f10871a     // Catch: java.lang.Throwable -> L21
            ad.i r0 = r0.f10872b     // Catch: java.lang.Throwable -> L21
            r2.h(r0)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            r0 = 0
            r3.f29038r = r0
            return
        L21:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            throw r3
        L24:
            return
        L25:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r3.<init>(r0)
            throw r3
    }

    public final android.graphics.drawable.Drawable e() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f29042v
            if (r0 != 0) goto Lc
            ad.a<?> r0 = r1.f29030i
            r0.getClass()
            r0 = 0
            r1.f29042v = r0
        Lc:
            android.graphics.drawable.Drawable r1 = r1.f29042v
            return r1
    }

    @Override // p015ad.d
    public final boolean f() {
            r2 = this;
            java.lang.Object r0 = r2.f29023b
            monitor-enter(r0)
            ad.i$a r2 = r2.f29040t     // Catch: java.lang.Throwable -> Le
            ad.i$a r1 = ad.i.a.CLEARED     // Catch: java.lang.Throwable -> Le
            if (r2 != r1) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // p015ad.d
    public final boolean g(p015ad.d r15) {
            r14 = this;
            boolean r0 = r15 instanceof p015ad.i
            r1 = 0
            if (r0 != 0) goto L7
            goto L7b
        L7:
            java.lang.Object r0 = r14.f29023b
            monitor-enter(r0)
            int r2 = r14.f29031j     // Catch: java.lang.Throwable -> L1f
            int r3 = r14.f29032k     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r4 = r14.f29028g     // Catch: java.lang.Throwable -> L1f
            java.lang.Class<R> r5 = r14.f29029h     // Catch: java.lang.Throwable -> L1f
            ad.a<?> r6 = r14.f29030i     // Catch: java.lang.Throwable -> L1f
            com.bumptech.glide.g r7 = r14.l     // Catch: java.lang.Throwable -> L1f
            java.util.ArrayList r14 = r14.f29034n     // Catch: java.lang.Throwable -> L1f
            if (r14 == 0) goto L22
            int r14 = r14.size()     // Catch: java.lang.Throwable -> L1f
            goto L23
        L1f:
            r14 = move-exception
            goto L7e
        L22:
            r14 = r1
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            ad.i r15 = (p015ad.i) r15
            java.lang.Object r8 = r15.f29023b
            monitor-enter(r8)
            int r0 = r15.f29031j     // Catch: java.lang.Throwable -> L3e
            int r9 = r15.f29032k     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r10 = r15.f29028g     // Catch: java.lang.Throwable -> L3e
            java.lang.Class<R> r11 = r15.f29029h     // Catch: java.lang.Throwable -> L3e
            ad.a<?> r12 = r15.f29030i     // Catch: java.lang.Throwable -> L3e
            com.bumptech.glide.g r13 = r15.l     // Catch: java.lang.Throwable -> L3e
            java.util.ArrayList r15 = r15.f29034n     // Catch: java.lang.Throwable -> L3e
            if (r15 == 0) goto L40
            int r15 = r15.size()     // Catch: java.lang.Throwable -> L3e
            goto L41
        L3e:
            r14 = move-exception
            goto L7c
        L40:
            r15 = r1
        L41:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3e
            if (r2 != r0) goto L7b
            if (r3 != r9) goto L7b
            char[] r0 = p103ed.l.f57242a
            r0 = 1
            if (r4 != 0) goto L51
            if (r10 != 0) goto L4f
            r2 = r0
            goto L60
        L4f:
            r2 = r1
            goto L60
        L51:
            boolean r2 = r4 instanceof Oc.o
            if (r2 == 0) goto L5c
            Oc.o r4 = (Oc.o) r4
            boolean r2 = r4.a()
            goto L60
        L5c:
            boolean r2 = r4.equals(r10)
        L60:
            if (r2 == 0) goto L7b
            boolean r2 = r5.equals(r11)
            if (r2 == 0) goto L7b
            if (r6 != 0) goto L70
            if (r12 != 0) goto L6e
            r2 = r0
            goto L74
        L6e:
            r2 = r1
            goto L74
        L70:
            boolean r2 = r6.l(r12)
        L74:
            if (r2 == 0) goto L7b
            if (r7 != r13) goto L7b
            if (r14 != r15) goto L7b
            return r0
        L7b:
            return r1
        L7c:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3e
            throw r14
        L7e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r14
    }

    public final void h(Kc.q r9, int r10) {
            r8 = this;
            fd.d$a r0 = r8.f29022a
            r0.a()
            java.lang.Object r0 = r8.f29023b
            monitor-enter(r0)
            r9.getClass()     // Catch: java.lang.Throwable -> L33
            com.bumptech.glide.e r1 = r8.f29027f     // Catch: java.lang.Throwable -> L33
            int r1 = r1.f52375i     // Catch: java.lang.Throwable -> L33
            r2 = 0
            if (r1 > r10) goto L36
            java.lang.Object r10 = r8.f29028g     // Catch: java.lang.Throwable -> L33
            java.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> L33
            r10 = 4
            if (r1 > r10) goto L36
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L33
            r10.<init>()     // Catch: java.lang.Throwable -> L33
            Kc.q.a(r9, r10)     // Catch: java.lang.Throwable -> L33
            int r1 = r10.size()     // Catch: java.lang.Throwable -> L33
            r3 = r2
        L27:
            if (r3 >= r1) goto L36
            int r4 = r3 + 1
            java.lang.Object r3 = r10.get(r3)     // Catch: java.lang.Throwable -> L33
            java.lang.Throwable r3 = (java.lang.Throwable) r3     // Catch: java.lang.Throwable -> L33
            r3 = r4
            goto L27
        L33:
            r8 = move-exception
            goto Le0
        L36:
            r10 = 0
            r8.f29038r = r10     // Catch: java.lang.Throwable -> L33
            ad.i$a r1 = ad.i.a.FAILED     // Catch: java.lang.Throwable -> L33
            r8.f29040t = r1     // Catch: java.lang.Throwable -> L33
            java.lang.Object r1 = r8.f29025d     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L44
            r1.e(r8)     // Catch: java.lang.Throwable -> L33
        L44:
            r1 = 1
            r8.f29045z = r1     // Catch: java.lang.Throwable -> L33
            java.util.ArrayList r3 = r8.f29034n     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L72
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L6f
        L4f:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L6f
            if (r4 == 0) goto L72
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L6f
            ad.g r4 = (p015ad.g) r4     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r5 = r8.f29028g     // Catch: java.lang.Throwable -> L6f
            bd.i<R> r6 = r8.f29033m     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = r8.f29025d     // Catch: java.lang.Throwable -> L6f
            if (r7 == 0) goto L6b
            ad.e r7 = r7.getRoot()     // Catch: java.lang.Throwable -> L6f
            boolean r7 = r7.b()     // Catch: java.lang.Throwable -> L6f
        L6b:
            r4.j(r9, r5, r6)     // Catch: java.lang.Throwable -> L6f
            goto L4f
        L6f:
            r9 = move-exception
            goto Ldd
        L72:
            ad.f r3 = r8.f29024c     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L89
            java.lang.Object r4 = r8.f29028g     // Catch: java.lang.Throwable -> L6f
            bd.i<R> r5 = r8.f29033m     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r8.f29025d     // Catch: java.lang.Throwable -> L6f
            if (r6 == 0) goto L86
            ad.e r6 = r6.getRoot()     // Catch: java.lang.Throwable -> L6f
            boolean r6 = r6.b()     // Catch: java.lang.Throwable -> L6f
        L86:
            r3.j(r9, r4, r5)     // Catch: java.lang.Throwable -> L6f
        L89:
            java.lang.Object r9 = r8.f29025d     // Catch: java.lang.Throwable -> L6f
            if (r9 == 0) goto L95
            boolean r9 = r9.i(r8)     // Catch: java.lang.Throwable -> L6f
            if (r9 == 0) goto L94
            goto L95
        L94:
            r1 = r2
        L95:
            if (r1 != 0) goto L98
            goto Ld9
        L98:
            java.lang.Object r9 = r8.f29028g     // Catch: java.lang.Throwable -> L6f
            if (r9 != 0) goto La9
            android.graphics.drawable.Drawable r9 = r8.w     // Catch: java.lang.Throwable -> L6f
            if (r9 != 0) goto La7
            ad.a<?> r9 = r8.f29030i     // Catch: java.lang.Throwable -> L6f
            r9.getClass()     // Catch: java.lang.Throwable -> L6f
            r8.w = r10     // Catch: java.lang.Throwable -> L6f
        La7:
            android.graphics.drawable.Drawable r10 = r8.w     // Catch: java.lang.Throwable -> L6f
        La9:
            if (r10 != 0) goto Lce
            android.graphics.drawable.Drawable r9 = r8.f29041u     // Catch: java.lang.Throwable -> L6f
            if (r9 != 0) goto Lcc
            ad.a<?> r9 = r8.f29030i     // Catch: java.lang.Throwable -> L6f
            android.graphics.drawable.Drawable r10 = r9.f28998d     // Catch: java.lang.Throwable -> L6f
            r8.f29041u = r10     // Catch: java.lang.Throwable -> L6f
            if (r10 != 0) goto Lcc
            int r10 = r9.f28999e     // Catch: java.lang.Throwable -> L6f
            if (r10 <= 0) goto Lcc
            android.content.res.Resources$Theme r9 = r9.f28990M     // Catch: java.lang.Throwable -> L6f
            android.content.Context r1 = r8.f29026e     // Catch: java.lang.Throwable -> L6f
            if (r9 == 0) goto Lc2
            goto Lc6
        Lc2:
            android.content.res.Resources$Theme r9 = r1.getTheme()     // Catch: java.lang.Throwable -> L6f
        Lc6:
            android.graphics.drawable.Drawable r9 = Tc.b.a(r1, r1, r10, r9)     // Catch: java.lang.Throwable -> L6f
            r8.f29041u = r9     // Catch: java.lang.Throwable -> L6f
        Lcc:
            android.graphics.drawable.Drawable r10 = r8.f29041u     // Catch: java.lang.Throwable -> L6f
        Lce:
            if (r10 != 0) goto Ld4
            android.graphics.drawable.Drawable r10 = r8.e()     // Catch: java.lang.Throwable -> L6f
        Ld4:
            bd.i<R> r9 = r8.f29033m     // Catch: java.lang.Throwable -> L6f
            r9.i(r10)     // Catch: java.lang.Throwable -> L6f
        Ld9:
            r8.f29045z = r2     // Catch: java.lang.Throwable -> L33
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            return
        Ldd:
            r8.f29045z = r2     // Catch: java.lang.Throwable -> L33
            throw r9     // Catch: java.lang.Throwable -> L33
        Le0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            throw r8
    }

    public final void i(Kc.v<?> r8, Ic.a r9, boolean r10) {
            r7 = this;
            java.lang.String r0 = "Expected to receive an object of "
            java.lang.String r1 = "Expected to receive a Resource<R> with an object of "
            fd.d$a r2 = r7.f29022a
            r2.a()
            r2 = 0
            java.lang.Object r3 = r7.f29023b     // Catch: java.lang.Throwable -> Lb5
            monitor-enter(r3)     // Catch: java.lang.Throwable -> Lb5
            r7.f29038r = r2     // Catch: java.lang.Throwable -> L2f
            r4 = 5
            if (r8 != 0) goto L32
            Kc.q r8 = new Kc.q     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L2f
            java.lang.Class<R> r10 = r7.f29029h     // Catch: java.lang.Throwable -> L2f
            r9.append(r10)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r10 = " inside, but instead got null."
            r9.append(r10)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L2f
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L2f
            r7.h(r8, r4)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            return
        L2f:
            r8 = move-exception
            goto Lb3
        L32:
            java.lang.Object r1 = r8.get()     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L69
            java.lang.Class<R> r5 = r7.f29029h     // Catch: java.lang.Throwable -> L2f
            java.lang.Class r6 = r1.getClass()     // Catch: java.lang.Throwable -> L2f
            boolean r5 = r5.isAssignableFrom(r6)     // Catch: java.lang.Throwable -> L2f
            if (r5 != 0) goto L45
            goto L69
        L45:
            java.lang.Object r0 = r7.f29025d     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L64
            boolean r0 = r0.d(r7)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L50
            goto L64
        L50:
            r7.f29037q = r2     // Catch: java.lang.Throwable -> L60
            ad.i$a r9 = ad.i.a.COMPLETE     // Catch: java.lang.Throwable -> L60
            r7.f29040t = r9     // Catch: java.lang.Throwable -> L60
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L60
        L57:
            Kc.m r7 = r7.f29039s
            r7.getClass()
            Kc.m.e(r8)
            return
        L60:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto Lb3
        L64:
            r7.k(r8, r1, r9, r10)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            return
        L69:
            r7.f29037q = r2     // Catch: java.lang.Throwable -> L60
            Kc.q r9 = new Kc.q     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.Class<R> r0 = r7.f29029h     // Catch: java.lang.Throwable -> L60
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = " but instead got "
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L83
            java.lang.Class r0 = r1.getClass()     // Catch: java.lang.Throwable -> L60
            goto L85
        L83:
            java.lang.String r0 = ""
        L85:
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "{"
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            r10.append(r1)     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "} inside Resource{"
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            r10.append(r8)     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "}."
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto La2
            java.lang.String r0 = ""
            goto La4
        La2:
            java.lang.String r0 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        La4:
            r10.append(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L60
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L60
            r7.h(r9, r4)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L60
            goto L57
        Lb3:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            throw r8     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            r8 = move-exception
            if (r2 == 0) goto Lc0
            Kc.m r7 = r7.f29039s
            r7.getClass()
            Kc.m.e(r2)
        Lc0:
            throw r8
    }

    @Override // p015ad.d
    public final boolean isRunning() {
            r2 = this;
            java.lang.Object r0 = r2.f29023b
            monitor-enter(r0)
            ad.i$a r2 = r2.f29040t     // Catch: java.lang.Throwable -> L10
            ad.i$a r1 = ad.i.a.RUNNING     // Catch: java.lang.Throwable -> L10
            if (r2 == r1) goto L12
            ad.i$a r1 = ad.i.a.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> L10
            if (r2 != r1) goto Le
            goto L12
        Le:
            r2 = 0
            goto L13
        L10:
            r2 = move-exception
            goto L15
        L12:
            r2 = 1
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // p015ad.d
    public final void j() {
            r5 = this;
            java.lang.Object r0 = r5.f29023b
            monitor-enter(r0)
            boolean r1 = r5.f29045z     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto Lc7
            fd.d$a r1 = r5.f29022a     // Catch: java.lang.Throwable -> L28
            r1.a()     // Catch: java.lang.Throwable -> L28
            int r1 = p103ed.h.f57232a     // Catch: java.lang.Throwable -> L28
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r5.f29028g     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L4a
            int r1 = r5.f29031j     // Catch: java.lang.Throwable -> L28
            int r2 = r5.f29032k     // Catch: java.lang.Throwable -> L28
            boolean r1 = p103ed.l.i(r1, r2)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2b
            int r1 = r5.f29031j     // Catch: java.lang.Throwable -> L28
            r5.f29043x = r1     // Catch: java.lang.Throwable -> L28
            int r1 = r5.f29032k     // Catch: java.lang.Throwable -> L28
            r5.f29044y = r1     // Catch: java.lang.Throwable -> L28
            goto L2b
        L28:
            r5 = move-exception
            goto Lcf
        L2b:
            android.graphics.drawable.Drawable r1 = r5.w     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L37
            ad.a<?> r1 = r5.f29030i     // Catch: java.lang.Throwable -> L28
            r1.getClass()     // Catch: java.lang.Throwable -> L28
            r1 = 0
            r5.w = r1     // Catch: java.lang.Throwable -> L28
        L37:
            android.graphics.drawable.Drawable r1 = r5.w     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L3d
            r1 = 5
            goto L3e
        L3d:
            r1 = 3
        L3e:
            Kc.q r2 = new Kc.q     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = "Received null model"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L28
            r5.h(r2, r1)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return
        L4a:
            ad.i$a r1 = r5.f29040t     // Catch: java.lang.Throwable -> L28
            ad.i$a r2 = ad.i.a.RUNNING     // Catch: java.lang.Throwable -> L28
            if (r1 == r2) goto Lbf
            ad.i$a r2 = ad.i.a.COMPLETE     // Catch: java.lang.Throwable -> L28
            r3 = 0
            if (r1 != r2) goto L5e
            Kc.v<R> r1 = r5.f29037q     // Catch: java.lang.Throwable -> L28
            Ic.a r2 = Ic.a.MEMORY_CACHE     // Catch: java.lang.Throwable -> L28
            r5.i(r1, r2, r3)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return
        L5e:
            java.util.ArrayList r1 = r5.f29034n     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L63
            goto L7d
        L63:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L28
        L67:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L28
            ad.g r2 = (p015ad.g) r2     // Catch: java.lang.Throwable -> L28
            boolean r4 = r2 instanceof p015ad.c     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L67
            ad.c r2 = (p015ad.c) r2     // Catch: java.lang.Throwable -> L28
            r2.getClass()     // Catch: java.lang.Throwable -> L28
            goto L67
        L7d:
            ad.i$a r1 = ad.i.a.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> L28
            r5.f29040t = r1     // Catch: java.lang.Throwable -> L28
            int r2 = r5.f29031j     // Catch: java.lang.Throwable -> L28
            int r4 = r5.f29032k     // Catch: java.lang.Throwable -> L28
            boolean r2 = p103ed.l.i(r2, r4)     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L93
            int r2 = r5.f29031j     // Catch: java.lang.Throwable -> L28
            int r4 = r5.f29032k     // Catch: java.lang.Throwable -> L28
            r5.c(r2, r4)     // Catch: java.lang.Throwable -> L28
            goto L98
        L93:
            bd.i<R> r2 = r5.f29033m     // Catch: java.lang.Throwable -> L28
            r2.h(r5)     // Catch: java.lang.Throwable -> L28
        L98:
            ad.i$a r2 = r5.f29040t     // Catch: java.lang.Throwable -> L28
            ad.i$a r4 = ad.i.a.RUNNING     // Catch: java.lang.Throwable -> L28
            if (r2 == r4) goto La0
            if (r2 != r1) goto Lb6
        La0:
            java.lang.Object r1 = r5.f29025d     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto Laa
            boolean r1 = r1.i(r5)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto Lab
        Laa:
            r3 = 1
        Lab:
            if (r3 == 0) goto Lb6
            bd.i<R> r1 = r5.f29033m     // Catch: java.lang.Throwable -> L28
            android.graphics.drawable.Drawable r5 = r5.e()     // Catch: java.lang.Throwable -> L28
            r1.f(r5)     // Catch: java.lang.Throwable -> L28
        Lb6:
            boolean r5 = p015ad.i.f29020B     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto Lbd
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L28
        Lbd:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return
        Lbf:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "Cannot restart a running request"
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L28
            throw r5     // Catch: java.lang.Throwable -> L28
        Lc7:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L28
            throw r5     // Catch: java.lang.Throwable -> L28
        Lcf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r5
    }

    public final void k(Kc.v<R> r6, R r7, Ic.a r8, boolean r9) {
            r5 = this;
            java.lang.Object r9 = r5.f29025d
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L13
            ad.e r2 = r9.getRoot()
            boolean r2 = r2.b()
            if (r2 != 0) goto L11
            goto L13
        L11:
            r2 = r1
            goto L14
        L13:
            r2 = r0
        L14:
            ad.i$a r3 = ad.i.a.COMPLETE
            r5.f29040t = r3
            r5.f29037q = r6
            com.bumptech.glide.e r6 = r5.f29027f
            int r6 = r6.f52375i
            r3 = 3
            java.lang.Object r4 = r5.f29028g
            if (r6 > r3) goto L2e
            java.util.Objects.toString(r8)
            java.util.Objects.toString(r4)
            int r6 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
        L2e:
            if (r9 == 0) goto L33
            r9.h(r5)
        L33:
            r5.f29045z = r0
            java.util.ArrayList r6 = r5.f29034n     // Catch: java.lang.Throwable -> L59
            if (r6 == 0) goto L5b
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L59
            r9 = r1
        L3e:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> L59
            ad.g r0 = (p015ad.g) r0     // Catch: java.lang.Throwable -> L59
            r0.c(r7, r4, r8, r2)     // Catch: java.lang.Throwable -> L59
            boolean r3 = r0 instanceof p015ad.c     // Catch: java.lang.Throwable -> L59
            if (r3 == 0) goto L3e
            ad.c r0 = (p015ad.c) r0     // Catch: java.lang.Throwable -> L59
            boolean r0 = r0.a()     // Catch: java.lang.Throwable -> L59
            r9 = r9 | r0
            goto L3e
        L59:
            r6 = move-exception
            goto L72
        L5b:
            r9 = r1
        L5c:
            ad.f r6 = r5.f29024c     // Catch: java.lang.Throwable -> L59
            if (r6 == 0) goto L63
            r6.c(r7, r4, r8, r2)     // Catch: java.lang.Throwable -> L59
        L63:
            if (r9 != 0) goto L6f
            cd.a$a r6 = r5.f29035o     // Catch: java.lang.Throwable -> L59
            r6.getClass()     // Catch: java.lang.Throwable -> L59
            bd.i<R> r6 = r5.f29033m     // Catch: java.lang.Throwable -> L59
            r6.d(r7)     // Catch: java.lang.Throwable -> L59
        L6f:
            r5.f29045z = r1
            return
        L72:
            r5.f29045z = r1
            throw r6
    }

    @Override // p015ad.d
    public final void pause() {
            r2 = this;
            java.lang.Object r0 = r2.f29023b
            monitor-enter(r0)
            boolean r1 = r2.isRunning()     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto Lf
            r2.clear()     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L11
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.Object r0 = r3.f29023b
            monitor-enter(r0)
            java.lang.Object r1 = r3.f29028g     // Catch: java.lang.Throwable -> L2e
            java.lang.Class<R> r2 = r3.f29029h     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = super.toString()
            r0.append(r3)
            java.lang.String r3 = "[model="
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = ", transcodeClass="
            r0.append(r3)
            r0.append(r2)
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L2e:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r3
    }
}
