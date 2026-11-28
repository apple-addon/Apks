package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c4 implements Re.InterfaceC1997w1 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static volatile Re.c4 f17744m0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f17745H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f17746L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.util.ArrayList f17747M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final java.util.LinkedList f17748Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f17749T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f17750U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f17751V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f17752W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f17753X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public java.nio.channels.FileLock f17754Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.nio.channels.FileChannel f17755Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.G0 f17756a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public java.util.ArrayList f17757a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Re.C1962p0 f17758b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public java.util.ArrayList f17759b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Re.C1956o f17760c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f17761c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Re.C1991v0 f17762d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final java.util.HashMap f17763d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Re.Q3 f17764e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final java.util.HashMap f17765e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Re.s4 f17766f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final java.util.HashMap f17767f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.j4 f17768g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final java.util.HashMap f17769g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Re.A2 f17770h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Re.D2 f17771h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public java.lang.String f17772i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Re.C1984t3 f17773j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Re.e4 f17774j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Re.b4 f17775k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f17776k0;
    public Re.C0 l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final K2.K f17777l0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Re.R0 f17778x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f17779y;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f17780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f17781b;

        public a(Re.c4 r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f17780a = r2
                se.a r1 = r1.b()
                r1.getClass()
                long r1 = android.os.SystemClock.elapsedRealtime()
                r0.f17781b = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.gms.internal.measurement.O1 f17782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f17783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.ArrayList f17784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f17785d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Re.c4 f17786e;

        public b(Re.c4 r1) {
                r0 = this;
                r0.<init>()
                r0.f17786e = r1
                return
        }

        public final void a(com.google.android.gms.internal.measurement.O1 r1) {
                r0 = this;
                r0.f17782a = r1
                return
        }

        public final boolean b(long r11, com.google.android.gms.internal.measurement.J1 r13) {
                r10 = this;
                java.util.ArrayList r0 = r10.f17784c
                if (r0 != 0) goto Lb
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r10.f17784c = r0
            Lb:
                java.util.ArrayList r0 = r10.f17783b
                if (r0 != 0) goto L16
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r10.f17783b = r0
            L16:
                java.util.ArrayList r0 = r10.f17784c
                boolean r0 = r0.isEmpty()
                r1 = 0
                if (r0 != 0) goto L3e
                java.util.ArrayList r0 = r10.f17784c
                java.lang.Object r0 = r0.get(r1)
                com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0
                long r2 = r0.F()
                r4 = 1000(0x3e8, double:4.94E-321)
                long r2 = r2 / r4
                r6 = 60
                long r2 = r2 / r6
                long r2 = r2 / r6
                long r8 = r13.F()
                long r8 = r8 / r4
                long r8 = r8 / r6
                long r8 = r8 / r6
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L3e
                goto L8e
            L3e:
                long r2 = r10.f17785d
                r0 = 0
                int r4 = r13.d(r0)
                long r4 = (long) r4
                long r2 = r2 + r4
                Re.c4 r4 = r10.f17786e
                r4.Y()
                Re.S<java.lang.Integer> r5 = Re.I.f17375j
                java.lang.Object r5 = r5.a(r0)
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                int r5 = java.lang.Math.max(r1, r5)
                long r5 = (long) r5
                int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r5 < 0) goto L62
                goto L8e
            L62:
                r10.f17785d = r2
                java.util.ArrayList r2 = r10.f17784c
                r2.add(r13)
                java.util.ArrayList r13 = r10.f17783b
                java.lang.Long r11 = java.lang.Long.valueOf(r11)
                r13.add(r11)
                java.util.ArrayList r10 = r10.f17784c
                int r10 = r10.size()
                r4.Y()
                Re.S<java.lang.Integer> r11 = Re.I.f17378k
                java.lang.Object r11 = r11.a(r0)
                java.lang.Integer r11 = (java.lang.Integer) r11
                int r11 = r11.intValue()
                r12 = 1
                int r11 = java.lang.Math.max(r12, r11)
                if (r10 < r11) goto L8f
            L8e:
                return r1
            L8f:
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Re.c4 f17787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f17789c;

        public c(Re.c4 r3) {
                r2 = this;
                r2.<init>()
                r2.f17787a = r3
                r3 = 1
                r2.f17788b = r3
                long r0 = r2.a()
                r2.f17789c = r0
                return
        }

        public final long a() {
                r8 = this;
                Re.c4 r0 = r8.f17787a
                p283ne.C5538m.h(r0)
                Re.S<java.lang.Long> r1 = Re.I.f17404v
                r2 = 0
                java.lang.Object r1 = r1.a(r2)
                java.lang.Long r1 = (java.lang.Long) r1
                long r3 = r1.longValue()
                Re.S<java.lang.Long> r1 = Re.I.w
                java.lang.Object r1 = r1.a(r2)
                java.lang.Long r1 = (java.lang.Long) r1
                long r1 = r1.longValue()
                r5 = 1
                r6 = r5
            L20:
                int r7 = r8.f17788b
                if (r6 >= r7) goto L2c
                long r3 = r3 << r5
                int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r7 >= 0) goto L2c
                int r6 = r6 + 1
                goto L20
            L2c:
                se.a r8 = r0.b()
                r8.getClass()
                long r5 = java.lang.System.currentTimeMillis()
                long r0 = java.lang.Math.min(r3, r1)
                long r0 = r0 + r5
                return r0
        }
    }

    public c4(E5.b r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.f17779y = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r2.f17748Q = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f17769g0 = r0
            K2.K r0 = new K2.K
            r0.<init>(r2)
            r2.f17777l0 = r0
            java.lang.Object r0 = r3.f3194a
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            Re.R0 r0 = Re.R0.c(r0, r1, r1)
            r2.f17778x = r0
            r0 = -1
            r2.f17761c0 = r0
            Re.b4 r0 = new Re.b4
            r0.<init>(r2)
            r2.f17775k = r0
            Re.j4 r0 = new Re.j4
            r0.<init>(r2)
            r0.n()
            r2.f17768g = r0
            Re.p0 r0 = new Re.p0
            r0.<init>(r2)
            r0.n()
            r2.f17758b = r0
            Re.G0 r0 = new Re.G0
            r0.<init>(r2)
            r0.n()
            r2.f17756a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f17763d0 = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f17765e0 = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f17767f0 = r0
            Re.O0 r0 = r2.k()
            Re.d4 r1 = new Re.d4
            r1.<init>(r2, r3)
            r0.r(r1)
            return
    }

    public static java.lang.Boolean d0(Re.k4 r2) {
            java.lang.Boolean r0 = r2.f17934Q
            java.lang.String r2 = r2.f17955g0
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto L2f
            E8.c r2 = E8.c.a(r2)
            int[] r1 = Re.g4.f17848a
            java.lang.Object r2 = r2.f3263a
            Re.A1 r2 = (Re.A1) r2
            int r2 = r2.ordinal()
            r2 = r1[r2]
            r1 = 1
            if (r2 == r1) goto L2d
            r1 = 2
            if (r2 == r1) goto L2a
            r1 = 3
            if (r2 == r1) goto L27
            r1 = 4
            if (r2 == r1) goto L2d
            goto L2f
        L27:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L2a:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        L2d:
            r2 = 0
            return r2
        L2f:
            return r0
    }

    public static boolean f0(Re.k4 r1) {
            java.lang.String r0 = r1.f17944b
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L13
            java.lang.String r1 = r1.f17933M
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public static Re.c4 g(android.app.Service r2) {
            p283ne.C5538m.h(r2)
            android.content.Context r0 = r2.getApplicationContext()
            p283ne.C5538m.h(r0)
            Re.c4 r0 = Re.c4.f17744m0
            if (r0 != 0) goto L34
            java.lang.Class<Re.c4> r0 = Re.c4.class
            monitor-enter(r0)
            Re.c4 r1 = Re.c4.f17744m0     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L30
            E5.b r1 = new E5.b     // Catch: java.lang.Throwable -> L2e
            r1.<init>()     // Catch: java.lang.Throwable -> L2e
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L2e
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L2e
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L2e
            r1.f3194a = r2     // Catch: java.lang.Throwable -> L2e
            Re.c4 r2 = new Re.c4     // Catch: java.lang.Throwable -> L2e
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            Re.c4.f17744m0 = r2     // Catch: java.lang.Throwable -> L2e
            goto L30
        L2e:
            r2 = move-exception
            goto L32
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            goto L34
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r2
        L34:
            Re.c4 r2 = Re.c4.f17744m0
            return r2
    }

    public static java.lang.String n(java.lang.String r2, java.util.Map r3) {
            if (r3 != 0) goto L3
            goto L3e
        L3:
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r2.equalsIgnoreCase(r1)
            if (r1 == 0) goto Lb
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L30
            goto L3e
        L30:
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L3e:
            r2 = 0
            return r2
    }

    public static void t(Re.Y3 r2) {
            if (r2 == 0) goto L1b
            boolean r0 = r2.f17685c
            if (r0 == 0) goto L7
            return
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r1 = "Component not initialized: "
            java.lang.String r2 = r1.concat(r2)
            r0.<init>(r2)
            throw r0
        L1b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Upload Component not created"
            r2.<init>(r0)
            throw r2
    }

    public static void v(com.google.android.gms.internal.measurement.J1.a r4, int r5, java.lang.String r6) {
            java.util.List r0 = r4.s()
            r1 = 0
        L5:
            int r2 = r0.size()
            java.lang.String r3 = "_err"
            if (r1 >= r2) goto L21
            java.lang.Object r2 = r0.get(r1)
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2
            java.lang.String r2 = r2.J()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1e
            return
        L1e:
            int r1 = r1 + 1
            goto L5
        L21:
            com.google.android.gms.internal.measurement.L1$a r0 = com.google.android.gms.internal.measurement.L1.H()
            r0.n(r3)
            long r1 = (long) r5
            r0.m(r1)
            com.google.android.gms.internal.measurement.t3 r5 = r0.i()
            com.google.android.gms.internal.measurement.L1 r5 = (com.google.android.gms.internal.measurement.L1) r5
            com.google.android.gms.internal.measurement.L1$a r0 = com.google.android.gms.internal.measurement.L1.H()
            java.lang.String r1 = "_ev"
            r0.n(r1)
            r0.o(r6)
            com.google.android.gms.internal.measurement.t3 r6 = r0.i()
            com.google.android.gms.internal.measurement.L1 r6 = (com.google.android.gms.internal.measurement.L1) r6
            r4.n(r5)
            r4.n(r6)
            return
    }

    public static void w(com.google.android.gms.internal.measurement.J1.a r3, java.lang.String r4) {
            java.util.List r0 = r3.s()
            r1 = 0
        L5:
            int r2 = r0.size()
            if (r1 >= r2) goto L29
            java.lang.Object r2 = r0.get(r1)
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2
            java.lang.String r2 = r2.J()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L26
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r3.f53885b
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3
            com.google.android.gms.internal.measurement.J1.v(r1, r3)
            return
        L26:
            int r1 = r1 + 1
            goto L5
        L29:
            return
    }

    public final void A(java.lang.String r11, com.google.android.gms.internal.measurement.L1.a r12, android.os.Bundle r13, java.lang.String r14) {
            r10 = this;
            java.lang.String r0 = "_o"
            java.lang.String r1 = "_sn"
            java.lang.String r2 = "_sc"
            java.lang.String r3 = "_si"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r1 = (com.google.android.gms.internal.measurement.L1) r1
            java.lang.String r1 = r1.J()
            boolean r1 = Re.o4.m0(r1)
            r2 = 256(0x100, float:3.59E-43)
            r3 = 100
            r4 = 500(0x1f4, float:7.0E-43)
            if (r1 != 0) goto L46
            boolean r11 = Re.o4.m0(r11)
            if (r11 == 0) goto L2f
            goto L46
        L2f:
            Re.j r11 = r10.Y()
            r11.getClass()
            Re.S<java.lang.Integer> r1 = Re.I.f17364f0
            int r11 = r11.m(r14, r1)
            int r11 = java.lang.Math.min(r11, r4)
            int r11 = java.lang.Math.max(r11, r3)
        L44:
            long r5 = (long) r11
            goto L60
        L46:
            Re.j r11 = r10.Y()
            r11.getClass()
            Re.S<java.lang.Integer> r1 = Re.I.f17364f0
            int r11 = r11.m(r14, r1)
            int r11 = java.lang.Math.min(r11, r4)
            int r11 = java.lang.Math.max(r11, r3)
            int r11 = java.lang.Math.max(r11, r2)
            goto L44
        L60:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r11 = (com.google.android.gms.internal.measurement.L1) r11
            java.lang.String r11 = r11.K()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r1 = (com.google.android.gms.internal.measurement.L1) r1
            java.lang.String r1 = r1.K()
            int r1 = r1.length()
            r7 = 0
            int r11 = r11.codePointCount(r7, r1)
            long r7 = (long) r11
            r10.h0()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r11 = (com.google.android.gms.internal.measurement.L1) r11
            java.lang.String r11 = r11.J()
            r10.Y()
            r1 = 40
            r9 = 1
            java.lang.String r11 = Re.o4.x(r1, r11, r9)
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 <= 0) goto L116
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r1 = (com.google.android.gms.internal.measurement.L1) r1
            java.lang.String r1 = r1.J()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L116
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            java.lang.String r0 = r0.J()
            java.lang.String r1 = "_ev"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Ldd
            r10.h0()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r11 = (com.google.android.gms.internal.measurement.L1) r11
            java.lang.String r11 = r11.K()
            Re.j r10 = r10.Y()
            r10.getClass()
            Re.S<java.lang.Integer> r12 = Re.I.f17364f0
            int r10 = r10.m(r14, r12)
            int r10 = java.lang.Math.min(r10, r4)
            int r10 = java.lang.Math.max(r10, r3)
            int r10 = java.lang.Math.max(r10, r2)
            java.lang.String r10 = Re.o4.x(r10, r11, r9)
            r13.putString(r1, r10)
            return
        Ldd:
            Re.m0 r10 = r10.j()
            java.lang.Long r14 = java.lang.Long.valueOf(r7)
            Re.o0 r10 = r10.l
            java.lang.String r0 = "Param value is too long; discarded. Name, value length"
            r10.c(r0, r11, r14)
            java.lang.String r10 = "_err"
            long r2 = r13.getLong(r10)
            r4 = 0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 != 0) goto L10b
            r2 = 4
            r13.putLong(r10, r2)
            java.lang.String r10 = r13.getString(r1)
            if (r10 != 0) goto L10b
            r13.putString(r1, r11)
            java.lang.String r10 = "_el"
            r13.putLong(r10, r7)
        L10b:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r12.f53885b
            com.google.android.gms.internal.measurement.L1 r10 = (com.google.android.gms.internal.measurement.L1) r10
            java.lang.String r10 = r10.J()
            r13.remove(r10)
        L116:
            return
    }

    public final void B(java.lang.String r6, boolean r7, java.lang.Long r8, java.lang.Long r9) {
            r5 = this;
            Re.o r0 = r5.f17760c
            t(r0)
            Re.P r6 = r0.h0(r6)
            if (r6 == 0) goto L5f
            Re.R0 r0 = r6.f17527a
            Re.O0 r1 = r0.f17601k
            Re.R0.h(r1)
            r1.g()
            boolean r1 = r6.f17524R
            boolean r2 = r6.f17550z
            r3 = 0
            r4 = 1
            if (r2 == r7) goto L1f
            r2 = r4
            goto L20
        L1f:
            r2 = r3
        L20:
            r1 = r1 | r2
            r6.f17524R = r1
            r6.f17550z = r7
            Re.O0 r7 = r0.f17601k
            Re.R0.h(r7)
            r7.g()
            boolean r7 = r6.f17524R
            java.lang.Long r1 = r6.f17507A
            boolean r1 = java.util.Objects.equals(r1, r8)
            r1 = r1 ^ r4
            r7 = r7 | r1
            r6.f17524R = r7
            r6.f17507A = r8
            Re.O0 r7 = r0.f17601k
            Re.R0.h(r7)
            r7.g()
            boolean r7 = r6.f17524R
            java.lang.Long r8 = r6.f17508B
            boolean r8 = java.util.Objects.equals(r8, r9)
            r8 = r8 ^ r4
            r7 = r7 | r8
            r6.f17524R = r7
            r6.f17508B = r9
            boolean r7 = r6.m()
            if (r7 == 0) goto L5f
            Re.o r5 = r5.f17760c
            t(r5)
            r5.D(r6, r3)
        L5f:
            return
    }

    public final void C(boolean r18, int r19, java.io.IOException r20, byte[] r21, java.lang.String r22, java.util.List r23) {
            r17 = this;
            r1 = r17
            r0 = r19
            r2 = r20
            F9.k.f(r1)
            r9 = 0
            if (r21 != 0) goto L13
            byte[] r3 = new byte[r9]     // Catch: java.lang.Throwable -> Lf
            goto L15
        Lf:
            r0 = move-exception
            r2 = r9
            goto L2c1
        L13:
            r3 = r21
        L15:
            java.util.ArrayList r10 = r1.f17757a0     // Catch: java.lang.Throwable -> L269
            p283ne.C5538m.h(r10)     // Catch: java.lang.Throwable -> L269
            r11 = 0
            r1.f17757a0 = r11     // Catch: java.lang.Throwable -> L269
            if (r18 == 0) goto L88
            r4 = 200(0xc8, float:2.8E-43)
            if (r0 == r4) goto L27
            r4 = 204(0xcc, float:2.86E-43)
            if (r0 != r4) goto L2a
        L27:
            if (r2 != 0) goto L2a
            goto L88
        L2a:
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> Lf
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lf
            r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> Lf
            int r3 = r4.length()     // Catch: java.lang.Throwable -> Lf
            r5 = 32
            int r3 = java.lang.Math.min(r5, r3)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = r4.substring(r9, r3)     // Catch: java.lang.Throwable -> Lf
            Re.m0 r4 = r1.j()     // Catch: java.lang.Throwable -> Lf
            Re.o0 r4 = r4.l     // Catch: java.lang.Throwable -> Lf
            java.lang.String r5 = "Network upload failed. Will retry later. code, error"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lf
            r4.d(r5, r6, r2, r3)     // Catch: java.lang.Throwable -> Lf
            Re.t3 r2 = r1.f17773j     // Catch: java.lang.Throwable -> Lf
            Re.y0 r2 = r2.f18135j     // Catch: java.lang.Throwable -> Lf
            se.a r3 = r1.b()     // Catch: java.lang.Throwable -> Lf
            r3.getClass()     // Catch: java.lang.Throwable -> Lf
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf
            r2.b(r3)     // Catch: java.lang.Throwable -> Lf
            r2 = 503(0x1f7, float:7.05E-43)
            if (r0 == r2) goto L68
            r2 = 429(0x1ad, float:6.01E-43)
            if (r0 != r2) goto L7a
        L68:
            Re.t3 r0 = r1.f17773j     // Catch: java.lang.Throwable -> Lf
            Re.y0 r0 = r0.f18133g     // Catch: java.lang.Throwable -> Lf
            se.a r2 = r1.b()     // Catch: java.lang.Throwable -> Lf
            r2.getClass()     // Catch: java.lang.Throwable -> Lf
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf
            r0.b(r2)     // Catch: java.lang.Throwable -> Lf
        L7a:
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> Lf
            t(r0)     // Catch: java.lang.Throwable -> Lf
            r0.O(r10)     // Catch: java.lang.Throwable -> Lf
            r1.K()     // Catch: java.lang.Throwable -> Lf
            r2 = r9
            goto L2bb
        L88:
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L269
            Re.o0 r2 = r2.f17987H     // Catch: java.lang.Throwable -> L269
            java.lang.String r4 = "Network upload successful with code, uploadAttempted"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L269
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r18)     // Catch: java.lang.Throwable -> L269
            r2.c(r4, r5, r6)     // Catch: java.lang.Throwable -> L269
            if (r18 == 0) goto Lb3
            Re.t3 r2 = r1.f17773j     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            Re.y0 r2 = r2.f18134h     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            se.a r4 = r1.b()     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            r4.getClass()     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            r2.b(r4)     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            goto Lb3
        Lb0:
            r0 = move-exception
            goto L291
        Lb3:
            Re.t3 r2 = r1.f17773j     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            Re.y0 r2 = r2.f18135j     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r12 = 0
            r2.b(r12)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r1.K()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            if (r18 == 0) goto Ld6
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            Re.o0 r2 = r2.f17987H     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            java.lang.String r4 = "Successful upload. Got network response. code, size"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            int r3 = r3.length     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            r2.c(r4, r0, r3)     // Catch: java.lang.Throwable -> Lf android.database.sqlite.SQLiteException -> Lb0
            goto Le1
        Ld6:
            Re.m0 r0 = r1.j()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            Re.o0 r0 = r0.f17987H     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            java.lang.String r2 = "Purged empty bundles"
            r0.b(r2)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
        Le1:
            Re.o r0 = r1.f17760c     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            t(r0)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r0.v0()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            Re.j r0 = r1.Y()     // Catch: java.lang.Throwable -> L15f
            Re.S<java.lang.Boolean> r2 = Re.I.f17319L0     // Catch: java.lang.Throwable -> L15f
            boolean r0 = r0.r(r11, r2)     // Catch: java.lang.Throwable -> L15f
            r14 = -1
            if (r0 == 0) goto L1a4
            Re.j r0 = r1.Y()     // Catch: java.lang.Throwable -> L15f
            Re.S<java.lang.Boolean> r2 = Re.I.f17325O0     // Catch: java.lang.Throwable -> L15f
            boolean r0 = r0.r(r11, r2)     // Catch: java.lang.Throwable -> L15f
            if (r0 == 0) goto L1a7
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L15f
            r0.<init>()     // Catch: java.lang.Throwable -> L15f
            java.util.Iterator r16 = r23.iterator()     // Catch: java.lang.Throwable -> L15f
        L10c:
            boolean r2 = r16.hasNext()     // Catch: java.lang.Throwable -> L15f
            if (r2 == 0) goto L164
            java.lang.Object r2 = r16.next()     // Catch: java.lang.Throwable -> L15f
            android.util.Pair r2 = (android.util.Pair) r2     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r3 = r2.first     // Catch: java.lang.Throwable -> L15f
            r4 = r3
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r2 = r2.second     // Catch: java.lang.Throwable -> L15f
            Re.a4 r2 = (Re.a4) r2     // Catch: java.lang.Throwable -> L15f
            Re.B2 r3 = r2.f17705c     // Catch: java.lang.Throwable -> L15f
            Re.B2 r5 = Re.B2.zzd     // Catch: java.lang.Throwable -> L15f
            if (r3 == r5) goto L10c
            Re.o r3 = r1.f17760c     // Catch: java.lang.Throwable -> L15f
            t(r3)     // Catch: java.lang.Throwable -> L15f
            java.lang.String r5 = r2.f17703a     // Catch: java.lang.Throwable -> L15f
            java.util.Map<java.lang.String, java.lang.String> r6 = r2.f17704b     // Catch: java.lang.Throwable -> L15f
            if (r6 != 0) goto L134
            java.util.Map r6 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L15f
        L134:
            Re.B2 r7 = r2.f17705c     // Catch: java.lang.Throwable -> L15f
            r8 = 0
            r9 = r2
            r2 = r3
            r3 = r22
            long r5 = r2.u(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L15f
            Re.B2 r2 = r9.f17705c     // Catch: java.lang.Throwable -> L15f
            Re.B2 r3 = Re.B2.zze     // Catch: java.lang.Throwable -> L15f
            if (r2 != r3) goto L162
            int r2 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r2 == 0) goto L162
            java.lang.String r2 = r4.E()     // Catch: java.lang.Throwable -> L15f
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L15f
            if (r2 != 0) goto L162
            java.lang.String r2 = r4.E()     // Catch: java.lang.Throwable -> L15f
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L15f
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L15f
            goto L162
        L15f:
            r0 = move-exception
            goto L288
        L162:
            r9 = 0
            goto L10c
        L164:
            java.util.Iterator r9 = r23.iterator()     // Catch: java.lang.Throwable -> L15f
        L168:
            boolean r2 = r9.hasNext()     // Catch: java.lang.Throwable -> L15f
            if (r2 == 0) goto L1a4
            java.lang.Object r2 = r9.next()     // Catch: java.lang.Throwable -> L15f
            android.util.Pair r2 = (android.util.Pair) r2     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r3 = r2.first     // Catch: java.lang.Throwable -> L15f
            r4 = r3
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r2 = r2.second     // Catch: java.lang.Throwable -> L15f
            Re.a4 r2 = (Re.a4) r2     // Catch: java.lang.Throwable -> L15f
            Re.B2 r3 = r2.f17705c     // Catch: java.lang.Throwable -> L15f
            Re.B2 r5 = Re.B2.zzd     // Catch: java.lang.Throwable -> L15f
            if (r3 != r5) goto L168
            java.lang.String r3 = r4.E()     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L15f
            r8 = r3
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> L15f
            Re.o r3 = r1.f17760c     // Catch: java.lang.Throwable -> L15f
            t(r3)     // Catch: java.lang.Throwable -> L15f
            java.lang.String r5 = r2.f17703a     // Catch: java.lang.Throwable -> L15f
            java.util.Map<java.lang.String, java.lang.String> r6 = r2.f17704b     // Catch: java.lang.Throwable -> L15f
            if (r6 != 0) goto L19b
            java.util.Map r6 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L15f
        L19b:
            Re.B2 r7 = r2.f17705c     // Catch: java.lang.Throwable -> L15f
            r2 = r3
            r3 = r22
            r2.u(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L15f
            goto L168
        L1a4:
            r3 = r22
            goto L1d7
        L1a7:
            java.util.Iterator r0 = r23.iterator()     // Catch: java.lang.Throwable -> L15f
        L1ab:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L15f
            if (r2 == 0) goto L1a4
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L15f
            android.util.Pair r2 = (android.util.Pair) r2     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r3 = r2.first     // Catch: java.lang.Throwable -> L15f
            r4 = r3
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4     // Catch: java.lang.Throwable -> L15f
            java.lang.Object r2 = r2.second     // Catch: java.lang.Throwable -> L15f
            Re.a4 r2 = (Re.a4) r2     // Catch: java.lang.Throwable -> L15f
            Re.o r3 = r1.f17760c     // Catch: java.lang.Throwable -> L15f
            t(r3)     // Catch: java.lang.Throwable -> L15f
            java.lang.String r5 = r2.f17703a     // Catch: java.lang.Throwable -> L15f
            java.util.Map<java.lang.String, java.lang.String> r6 = r2.f17704b     // Catch: java.lang.Throwable -> L15f
            if (r6 != 0) goto L1cd
            java.util.Map r6 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L15f
        L1cd:
            Re.B2 r7 = r2.f17705c     // Catch: java.lang.Throwable -> L15f
            r8 = 0
            r2 = r3
            r3 = r22
            r2.u(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L15f
            goto L1ab
        L1d7:
            java.util.Iterator r2 = r10.iterator()     // Catch: java.lang.Throwable -> L15f
        L1db:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L15f
            if (r0 == 0) goto L231
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L15f
            r4 = r0
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Throwable -> L15f
            Re.o r5 = r1.f17760c     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            t(r5)     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            long r6 = r4.longValue()     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            r5.g()     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            r5.m()     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            android.database.sqlite.SQLiteDatabase r0 = r5.p()     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            java.lang.String r7 = "queue"
            java.lang.String r8 = "rowid=?"
            int r0 = r0.delete(r7, r8, r6)     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L217
            r6 = 1
            if (r0 != r6) goto L20f
            goto L1db
        L20f:
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L217
            java.lang.String r6 = "Deleted fewer rows from queue than expected"
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L217
            throw r0     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L217
        L217:
            r0 = move-exception
            Re.m0 r5 = r5.j()     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            java.lang.String r6 = "Failed to delete a bundle in a queue table"
            r5.a(r0, r6)     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
            throw r0     // Catch: java.lang.Throwable -> L15f android.database.sqlite.SQLiteException -> L224
        L224:
            r0 = move-exception
            java.util.ArrayList r5 = r1.f17759b0     // Catch: java.lang.Throwable -> L15f
            if (r5 == 0) goto L230
            boolean r4 = r5.contains(r4)     // Catch: java.lang.Throwable -> L15f
            if (r4 == 0) goto L230
            goto L1db
        L230:
            throw r0     // Catch: java.lang.Throwable -> L15f
        L231:
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> L15f
            t(r0)     // Catch: java.lang.Throwable -> L15f
            r0.z0()     // Catch: java.lang.Throwable -> L15f
            Re.o r0 = r1.f17760c     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            t(r0)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r0.x0()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r1.f17759b0 = r11     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            Re.j r0 = r1.Y()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            Re.S<java.lang.Boolean> r2 = Re.I.f17319L0     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            boolean r0 = r0.r(r11, r2)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            Re.p0 r2 = r1.f17758b
            if (r0 == 0) goto L26c
            t(r2)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            boolean r0 = r2.r()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            if (r0 == 0) goto L26c
            Re.o r0 = r1.f17760c     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            t(r0)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            boolean r0 = r0.w0(r3)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            if (r0 == 0) goto L26c
            r1.Z(r3)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            goto L284
        L269:
            r0 = move-exception
            r2 = 0
            goto L2c1
        L26c:
            t(r2)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            boolean r0 = r2.r()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            if (r0 == 0) goto L27f
            boolean r0 = r1.L()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            if (r0 == 0) goto L27f
            r1.k0()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            goto L284
        L27f:
            r1.f17761c0 = r14     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r1.K()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
        L284:
            r1.f17746L = r12     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
        L286:
            r2 = 0
            goto L2bb
        L288:
            Re.o r2 = r1.f17760c     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            t(r2)     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            r2.x0()     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
            throw r0     // Catch: android.database.sqlite.SQLiteException -> Lb0 java.lang.Throwable -> L269
        L291:
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L269
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L269
            java.lang.String r3 = "Database error while trying to delete uploaded bundles"
            r2.a(r0, r3)     // Catch: java.lang.Throwable -> L269
            se.a r0 = r1.b()     // Catch: java.lang.Throwable -> L269
            r0.getClass()     // Catch: java.lang.Throwable -> L269
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L269
            r1.f17746L = r2     // Catch: java.lang.Throwable -> L269
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L269
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> L269
            java.lang.String r2 = "Disable upload, time"
            long r3 = r1.f17746L     // Catch: java.lang.Throwable -> L269
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L269
            r0.a(r3, r2)     // Catch: java.lang.Throwable -> L269
            goto L286
        L2bb:
            r1.f17752W = r2
            r1.I()
            return
        L2c1:
            r1.f17752W = r2
            r1.I()
            throw r0
    }

    public final boolean D(com.google.android.gms.internal.measurement.J1.a r9, com.google.android.gms.internal.measurement.J1.a r10) {
            r8 = this;
            java.lang.String r0 = r9.r()
            java.lang.String r1 = "_e"
            boolean r0 = r1.equals(r0)
            p283ne.C5538m.b(r0)
            r8.g0()
            com.google.android.gms.internal.measurement.t3 r0 = r9.i()
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0
            java.lang.String r2 = "_sc"
            com.google.android.gms.internal.measurement.L1 r0 = Re.j4.x(r0, r2)
            r2 = 0
            if (r0 != 0) goto L21
            r0 = r2
            goto L25
        L21:
            java.lang.String r0 = r0.K()
        L25:
            r8.g0()
            com.google.android.gms.internal.measurement.t3 r3 = r10.i()
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3
            java.lang.String r4 = "_pc"
            com.google.android.gms.internal.measurement.L1 r3 = Re.j4.x(r3, r4)
            if (r3 != 0) goto L37
            goto L3b
        L37:
            java.lang.String r2 = r3.K()
        L3b:
            if (r2 == 0) goto Laa
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Laa
            java.lang.String r0 = r9.r()
            boolean r0 = r1.equals(r0)
            p283ne.C5538m.b(r0)
            r8.g0()
            com.google.android.gms.internal.measurement.t3 r0 = r9.i()
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0
            java.lang.String r1 = "_et"
            com.google.android.gms.internal.measurement.L1 r0 = Re.j4.x(r0, r1)
            if (r0 == 0) goto La8
            boolean r2 = r0.O()
            if (r2 == 0) goto La8
            long r2 = r0.F()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L70
            goto La8
        L70:
            long r2 = r0.F()
            r8.g0()
            com.google.android.gms.internal.measurement.t3 r0 = r10.i()
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0
            com.google.android.gms.internal.measurement.L1 r0 = Re.j4.x(r0, r1)
            if (r0 == 0) goto L90
            long r6 = r0.F()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L90
            long r4 = r0.F()
            long r2 = r2 + r4
        L90:
            r8.g0()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            Re.j4.I(r10, r1, r0)
            r8.g0()
            r0 = 1
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            java.lang.String r10 = "_fr"
            Re.j4.I(r9, r10, r8)
        La8:
            r8 = 1
            return r8
        Laa:
            r8 = 0
            return r8
    }

    public final void E(long r31, java.lang.String r33) {
            r30 = this;
            r1 = r30
            r2 = r31
            r6 = r33
            Re.j r0 = r1.Y()
            Re.S<java.lang.Integer> r4 = Re.I.f17369h
            int r0 = r0.m(r6, r4)
            Re.j r4 = r1.Y()
            Re.S<java.lang.Integer> r5 = Re.I.f17372i
            int r4 = r4.m(r6, r5)
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            Re.o r7 = r1.f17760c
            t(r7)
            r7.g()
            r7.m()
            r8 = 1
            if (r0 <= 0) goto L2f
            r9 = r8
            goto L30
        L2f:
            r9 = r5
        L30:
            p283ne.C5538m.b(r9)
            if (r4 <= 0) goto L37
            r9 = r8
            goto L38
        L37:
            r9 = r5
        L38:
            p283ne.C5538m.b(r9)
            p283ne.C5538m.e(r6)
            android.database.sqlite.SQLiteDatabase r11 = r7.p()     // Catch: java.lang.Throwable -> L1a2 android.database.sqlite.SQLiteException -> L1a6
            java.lang.String r12 = "queue"
            java.lang.String r13 = "rowid"
            java.lang.String r14 = "data"
            java.lang.String r15 = "retry_count"
            java.lang.String[] r13 = new java.lang.String[]{r13, r14, r15}     // Catch: java.lang.Throwable -> L1a2 android.database.sqlite.SQLiteException -> L1a6
            java.lang.String r14 = "app_id=?"
            java.lang.String[] r15 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L1a2 android.database.sqlite.SQLiteException -> L1a6
            java.lang.String r18 = "rowid"
            java.lang.String r19 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L1a2 android.database.sqlite.SQLiteException -> L1a6
            r16 = 0
            r17 = 0
            android.database.Cursor r11 = r11.query(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L1a2 android.database.sqlite.SQLiteException -> L1a6
            boolean r0 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r0 != 0) goto L76
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r11.close()
            goto L1be
        L6f:
            r0 = move-exception
            r10 = r11
            goto Lb48
        L73:
            r0 = move-exception
            goto L1a8
        L76:
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r12.<init>()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r13 = r5
        L7c:
            long r14 = r11.getLong(r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            byte[] r0 = r11.getBlob(r8)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73 java.io.IOException -> L180
            Re.j4 r8 = r7.h()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73 java.io.IOException -> L180
            byte[] r0 = r8.V(r0)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73 java.io.IOException -> L180
            boolean r8 = r12.isEmpty()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r8 != 0) goto L96
            int r8 = r0.length     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            int r8 = r8 + r13
            if (r8 > r4) goto L19d
        L96:
            com.google.android.gms.internal.measurement.O1$a r8 = com.google.android.gms.internal.measurement.O1.p2()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73 java.io.IOException -> L16f
            com.google.android.gms.internal.measurement.t3$b r8 = Re.j4.y(r8, r0)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73 java.io.IOException -> L16f
            com.google.android.gms.internal.measurement.O1$a r8 = (com.google.android.gms.internal.measurement.O1.a) r8     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73 java.io.IOException -> L16f
            boolean r17 = r12.isEmpty()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r17 != 0) goto L146
            java.lang.Object r17 = r12.get(r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r10 = r17
            android.util.Pair r10 = (android.util.Pair) r10     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.Object r10 = r10.first     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.O1 r10 = (com.google.android.gms.internal.measurement.O1) r10     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.t3 r17 = r8.i()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.O1 r17 = (com.google.android.gms.internal.measurement.O1) r17     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r5 = r10.O()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r9 = r17.O()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            boolean r5 = r5.equals(r9)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r5 == 0) goto L19d
            java.lang.String r5 = r10.N()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r9 = r17.N()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            boolean r5 = r5.equals(r9)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r5 == 0) goto L19d
            boolean r5 = r10.e0()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            boolean r9 = r17.e0()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r5 != r9) goto L19d
            java.lang.String r5 = r10.P()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r9 = r17.P()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            boolean r5 = r5.equals(r9)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r5 == 0) goto L19d
            com.google.android.gms.internal.measurement.C3 r5 = r10.c0()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
        Lf4:
            boolean r9 = r5.hasNext()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r10 = "_npa"
            r20 = -1
            if (r9 == 0) goto L118
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.T1 r9 = (com.google.android.gms.internal.measurement.T1) r9     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r22 = r5
            java.lang.String r5 = r9.H()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            boolean r5 = r10.equals(r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r5 == 0) goto L115
            long r22 = r9.C()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            goto L11a
        L115:
            r5 = r22
            goto Lf4
        L118:
            r22 = r20
        L11a:
            com.google.android.gms.internal.measurement.C3 r5 = r17.c0()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
        L122:
            boolean r9 = r5.hasNext()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r9 == 0) goto L142
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.T1 r9 = (com.google.android.gms.internal.measurement.T1) r9     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r17 = r5
            java.lang.String r5 = r9.H()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            boolean r5 = r10.equals(r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r5 == 0) goto L13f
            long r20 = r9.C()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            goto L142
        L13f:
            r5 = r17
            goto L122
        L142:
            int r5 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r5 != 0) goto L19d
        L146:
            r5 = 2
            boolean r9 = r11.isNull(r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r9 != 0) goto L15b
            int r9 = r11.getInt(r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r8.k()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r8.f53885b     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.O1 r5 = (com.google.android.gms.internal.measurement.O1) r5     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.O1.z1(r5, r9)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
        L15b:
            int r0 = r0.length     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            int r13 = r13 + r0
            com.google.android.gms.internal.measurement.t3 r0 = r8.i()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.Long r5 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            android.util.Pair r0 = android.util.Pair.create(r0, r5)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r12.add(r0)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            goto L190
        L16f:
            r0 = move-exception
            Re.m0 r5 = r7.j()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r8 = "Failed to merge queued bundle. appId"
            Re.n0 r9 = Re.C1947m0.m(r6)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r5.c(r8, r9, r0)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            goto L190
        L180:
            r0 = move-exception
            Re.m0 r5 = r7.j()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            java.lang.String r8 = "Failed to unzip queued bundle. appId"
            Re.n0 r9 = Re.C1947m0.m(r6)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            r5.c(r8, r9, r0)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
        L190:
            boolean r0 = r11.moveToNext()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteException -> L73
            if (r0 == 0) goto L19d
            if (r13 <= r4) goto L199
            goto L19d
        L199:
            r5 = 0
            r8 = 1
            goto L7c
        L19d:
            r11.close()
            r0 = r12
            goto L1be
        L1a2:
            r0 = move-exception
            r10 = 0
            goto Lb48
        L1a6:
            r0 = move-exception
            r11 = 0
        L1a8:
            Re.m0 r4 = r7.j()     // Catch: java.lang.Throwable -> L6f
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L6f
            java.lang.String r5 = "Error querying bundles. appId"
            Re.n0 r7 = Re.C1947m0.m(r6)     // Catch: java.lang.Throwable -> L6f
            r4.c(r5, r7, r0)     // Catch: java.lang.Throwable -> L6f
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L6f
            if (r11 == 0) goto L1be
            r11.close()
        L1be:
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto Lb47
            Re.y1 r4 = r1.M(r6)
            Re.y1$a r5 = Re.C2007y1.a.zza
            boolean r4 = r4.i(r5)
            if (r4 == 0) goto L224
            java.util.Iterator r4 = r0.iterator()
        L1d4:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L1f3
            java.lang.Object r5 = r4.next()
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.first
            com.google.android.gms.internal.measurement.O1 r5 = (com.google.android.gms.internal.measurement.O1) r5
            java.lang.String r7 = r5.X()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L1d4
            java.lang.String r4 = r5.X()
            goto L1f4
        L1f3:
            r4 = 0
        L1f4:
            if (r4 == 0) goto L224
            r5 = 0
        L1f7:
            int r7 = r0.size()
            if (r5 >= r7) goto L224
            java.lang.Object r7 = r0.get(r5)
            android.util.Pair r7 = (android.util.Pair) r7
            java.lang.Object r7 = r7.first
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7
            java.lang.String r8 = r7.X()
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L221
            java.lang.String r7 = r7.X()
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L221
            r7 = 0
            java.util.List r0 = r0.subList(r7, r5)
            goto L224
        L221:
            int r5 = r5 + 1
            goto L1f7
        L224:
            com.google.android.gms.internal.measurement.N1$a r4 = com.google.android.gms.internal.measurement.N1.C()
            int r5 = r0.size()
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r0.size()
            r7.<init>(r8)
            Re.j r8 = r1.Y()
            Re.l r8 = r8.f17898d
            java.lang.String r9 = "gaia_collection_enabled"
            java.lang.String r8 = r8.c(r6, r9)
            java.lang.String r9 = "1"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L257
            Re.y1 r8 = r1.M(r6)
            Re.y1$a r9 = Re.C2007y1.a.zza
            boolean r8 = r8.i(r9)
            if (r8 == 0) goto L257
            r8 = 1
            goto L258
        L257:
            r8 = 0
        L258:
            Re.y1 r9 = r1.M(r6)
            Re.y1$a r10 = Re.C2007y1.a.zza
            boolean r9 = r9.i(r10)
            Re.y1 r10 = r1.M(r6)
            Re.y1$a r11 = Re.C2007y1.a.zzb
            boolean r10 = r10.i(r11)
            com.google.android.gms.internal.measurement.F5 r11 = com.google.android.gms.internal.measurement.F5.f53437b
            r11.get()
            Re.j r11 = r1.Y()
            Re.S<java.lang.Boolean> r12 = Re.I.f17317K0
            boolean r11 = r11.r(r6, r12)
            Re.b4 r12 = r1.f17775k
            Re.R0 r13 = r12.f18141a
            Re.j r14 = r13.f17595g
            Re.S<java.lang.Boolean> r15 = Re.I.f17325O0
            r17 = r8
            r8 = 0
            boolean r14 = r14.r(r8, r15)
            java.lang.String r8 = "x-gtm-server-preview"
            if (r14 == 0) goto L44d
            Re.o r14 = r12.i()
            Re.P r14 = r14.h0(r6)
            if (r14 == 0) goto L29e
            boolean r20 = r14.n()
            if (r20 != 0) goto L2a8
        L29e:
            r25 = r4
            r20 = r9
            r21 = r10
            r22 = r11
            goto L440
        L2a8:
            r20 = r9
            com.google.android.gms.internal.measurement.S1$a r9 = com.google.android.gms.internal.measurement.S1.t()
            r21 = r10
            com.google.android.gms.internal.measurement.S1$d r10 = com.google.android.gms.internal.measurement.S1.d.zzb
            r9.k()
            r22 = r11
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r11 = (com.google.android.gms.internal.measurement.S1) r11
            com.google.android.gms.internal.measurement.S1.w(r11, r10)
            int r11 = r14.o()
            com.google.android.gms.internal.measurement.S1$b r11 = com.google.android.gms.internal.measurement.S1.b.e(r11)
            p283ne.C5538m.h(r11)
            r9.m(r11)
            java.lang.String r11 = r14.g()
            boolean r11 = r12.m(r6, r11)
            if (r11 != 0) goto L2f9
            com.google.android.gms.internal.measurement.S1$c r8 = com.google.android.gms.internal.measurement.S1.c.zzc
            r9.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r10 = (com.google.android.gms.internal.measurement.S1) r10
            com.google.android.gms.internal.measurement.S1.v(r10, r8)
            Re.a4 r8 = new Re.a4
            java.lang.String r10 = r12.n(r6)
            java.util.Map r11 = java.util.Collections.EMPTY_MAP
            Re.B2 r13 = Re.B2.zza
            com.google.android.gms.internal.measurement.t3 r9 = r9.i()
            com.google.android.gms.internal.measurement.S1 r9 = (com.google.android.gms.internal.measurement.S1) r9
            r8.<init>(r10, r11, r13, r9)
            r25 = r4
            goto L515
        L2f9:
            java.lang.String r11 = r14.f()
            r9.k()
            r23 = r14
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r14 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r14 = (com.google.android.gms.internal.measurement.S1) r14
            com.google.android.gms.internal.measurement.S1.w(r14, r10)
            Re.G0 r10 = r12.l()
            java.lang.String r14 = r23.f()
            com.google.android.gms.internal.measurement.t1 r10 = r10.z(r14)
            if (r10 == 0) goto L31d
            boolean r14 = r10.N()
            if (r14 != 0) goto L321
        L31d:
            r25 = r4
            goto L40e
        L321:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            java.lang.String r24 = r23.l()
            boolean r24 = android.text.TextUtils.isEmpty(r24)
            if (r24 != 0) goto L33a
            r24 = r10
            java.lang.String r10 = r23.l()
            r14.put(r8, r10)
            goto L33c
        L33a:
            r24 = r10
        L33c:
            com.google.android.gms.internal.measurement.y1 r8 = r24.E()
            java.lang.String r8 = r8.w()
            int r10 = r23.o()
            com.google.android.gms.internal.measurement.S1$b r10 = com.google.android.gms.internal.measurement.S1.b.e(r10)
            r25 = r4
            if (r10 == 0) goto L358
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzb
            if (r10 == r4) goto L358
            r9.m(r10)
            goto L382
        L358:
            Re.j r4 = r13.f17595g
            r10 = 0
            boolean r4 = r4.r(r10, r15)
            if (r4 != 0) goto L367
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzj
            r9.m(r4)
            goto L382
        L367:
            java.lang.String r4 = r23.f()
            boolean r4 = Re.b4.o(r4)
            if (r4 == 0) goto L377
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzk
            r9.m(r4)
            goto L382
        L377:
            boolean r4 = android.text.TextUtils.isEmpty(r8)
            if (r4 == 0) goto L3e4
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzl
            r9.m(r4)
        L382:
            com.google.android.gms.internal.measurement.y1 r4 = r24.E()
            r4.getClass()
            com.google.android.gms.internal.measurement.y1 r4 = r24.E()
            r4.getClass()
            boolean r4 = android.text.TextUtils.isEmpty(r8)
            if (r4 != 0) goto L3c7
            Re.m0 r4 = r12.j()
            java.lang.String r10 = "[sgtm] Eligible for local service direct upload. appId"
            Re.o0 r4 = r4.f17987H
            r4.a(r11, r10)
            com.google.android.gms.internal.measurement.S1$d r4 = com.google.android.gms.internal.measurement.S1.d.zzd
            r9.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r10 = (com.google.android.gms.internal.measurement.S1) r10
            com.google.android.gms.internal.measurement.S1.w(r10, r4)
            com.google.android.gms.internal.measurement.S1$c r4 = com.google.android.gms.internal.measurement.S1.c.zzb
            r9.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r10 = (com.google.android.gms.internal.measurement.S1) r10
            com.google.android.gms.internal.measurement.S1.v(r10, r4)
            Re.a4 r4 = new Re.a4
            Re.B2 r10 = Re.B2.zzc
            com.google.android.gms.internal.measurement.t3 r11 = r9.i()
            com.google.android.gms.internal.measurement.S1 r11 = (com.google.android.gms.internal.measurement.S1) r11
            r4.<init>(r8, r14, r10, r11)
            goto L426
        L3c7:
            com.google.android.gms.internal.measurement.S1$c r4 = com.google.android.gms.internal.measurement.S1.c.zze
            r9.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r8 = (com.google.android.gms.internal.measurement.S1) r8
            com.google.android.gms.internal.measurement.S1.v(r8, r4)
            Re.m0 r4 = r12.j()
            java.lang.String r8 = r23.f()
            Re.o0 r4 = r4.f17987H
            java.lang.String r10 = "[sgtm] Local service, missing sgtm_server_url"
            r4.a(r8, r10)
        L3e2:
            r4 = 0
            goto L426
        L3e4:
            Re.m0 r4 = r12.j()
            java.lang.String r10 = "[sgtm] Eligible for client side upload. appId"
            Re.o0 r4 = r4.f17987H
            r4.a(r11, r10)
            com.google.android.gms.internal.measurement.S1$d r4 = com.google.android.gms.internal.measurement.S1.d.zzc
            r9.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r10 = (com.google.android.gms.internal.measurement.S1) r10
            com.google.android.gms.internal.measurement.S1.w(r10, r4)
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzb
            r9.m(r4)
            Re.a4 r4 = new Re.a4
            Re.B2 r10 = Re.B2.zzd
            com.google.android.gms.internal.measurement.t3 r11 = r9.i()
            com.google.android.gms.internal.measurement.S1 r11 = (com.google.android.gms.internal.measurement.S1) r11
            r4.<init>(r8, r14, r10, r11)
            goto L426
        L40e:
            Re.m0 r4 = r12.j()
            java.lang.String r8 = "[sgtm] Missing sgtm_setting in remote config. appId"
            Re.o0 r4 = r4.f17987H
            r4.a(r11, r8)
            com.google.android.gms.internal.measurement.S1$c r4 = com.google.android.gms.internal.measurement.S1.c.zzd
            r9.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r9.f53885b
            com.google.android.gms.internal.measurement.S1 r8 = (com.google.android.gms.internal.measurement.S1) r8
            com.google.android.gms.internal.measurement.S1.v(r8, r4)
            goto L3e2
        L426:
            if (r4 == 0) goto L42b
        L428:
            r8 = r4
            goto L515
        L42b:
            Re.a4 r8 = new Re.a4
            java.lang.String r4 = r12.n(r6)
            java.util.Map r10 = java.util.Collections.EMPTY_MAP
            Re.B2 r11 = Re.B2.zza
            com.google.android.gms.internal.measurement.t3 r9 = r9.i()
            com.google.android.gms.internal.measurement.S1 r9 = (com.google.android.gms.internal.measurement.S1) r9
            r8.<init>(r4, r10, r11, r9)
            goto L515
        L440:
            Re.a4 r8 = new Re.a4
            java.lang.String r4 = r12.n(r6)
            Re.B2 r9 = Re.B2.zza
            r8.<init>(r4, r9)
            goto L515
        L44d:
            r25 = r4
            r20 = r9
            r21 = r10
            r22 = r11
            Re.o r4 = r12.i()
            Re.P r4 = r4.h0(r6)
            if (r4 != 0) goto L46c
            Re.a4 r8 = new Re.a4
            java.lang.String r4 = r12.n(r6)
            Re.B2 r9 = Re.B2.zza
            r8.<init>(r4, r9)
            goto L515
        L46c:
            java.lang.String r9 = r4.g()
            boolean r9 = r12.m(r6, r9)
            if (r9 != 0) goto L483
            Re.a4 r8 = new Re.a4
            java.lang.String r4 = r12.n(r6)
            Re.B2 r9 = Re.B2.zza
            r8.<init>(r4, r9)
            goto L515
        L483:
            boolean r9 = r4.n()
            if (r9 != 0) goto L48c
        L489:
            r4 = 0
            goto L506
        L48c:
            Re.m0 r9 = r12.j()
            java.lang.String r10 = "sgtm upload enabled in manifest."
            Re.o0 r9 = r9.f17987H
            r9.b(r10)
            Re.G0 r9 = r12.l()
            java.lang.String r10 = r4.f()
            com.google.android.gms.internal.measurement.t1 r9 = r9.z(r10)
            if (r9 == 0) goto L489
            boolean r10 = r9.N()
            if (r10 != 0) goto L4ac
            goto L489
        L4ac:
            com.google.android.gms.internal.measurement.y1 r10 = r9.E()
            java.lang.String r10 = r10.x()
            boolean r11 = android.text.TextUtils.isEmpty(r10)
            if (r11 == 0) goto L4bb
            goto L489
        L4bb:
            com.google.android.gms.internal.measurement.y1 r9 = r9.E()
            java.lang.String r9 = r9.v()
            Re.m0 r11 = r12.j()
            boolean r13 = android.text.TextUtils.isEmpty(r9)
            if (r13 == 0) goto L4d0
            java.lang.String r13 = "Y"
            goto L4d2
        L4d0:
            java.lang.String r13 = "N"
        L4d2:
            Re.o0 r11 = r11.f17987H
            java.lang.String r14 = "sgtm configured with upload_url, server_info"
            r11.c(r14, r10, r13)
            boolean r11 = android.text.TextUtils.isEmpty(r9)
            if (r11 == 0) goto L4e7
            Re.a4 r4 = new Re.a4
            Re.B2 r8 = Re.B2.zzc
            r4.<init>(r10, r8)
            goto L506
        L4e7:
            java.lang.String r11 = "x-sgtm-server-info"
            java.util.HashMap r9 = J3.B.b(r11, r9)
            java.lang.String r11 = r4.l()
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto L4fe
            java.lang.String r4 = r4.l()
            r9.put(r8, r4)
        L4fe:
            Re.a4 r4 = new Re.a4
            Re.B2 r8 = Re.B2.zzc
            r11 = 0
            r4.<init>(r10, r9, r8, r11)
        L506:
            if (r4 == 0) goto L50a
            goto L428
        L50a:
            Re.a4 r8 = new Re.a4
            java.lang.String r4 = r12.n(r6)
            Re.B2 r9 = Re.B2.zza
            r8.<init>(r4, r9)
        L515:
            r4 = 0
        L516:
            java.lang.String r9 = "."
            Re.j4 r10 = r1.f17768g
            if (r4 >= r5) goto L82a
            java.lang.Object r11 = r0.get(r4)
            android.util.Pair r11 = (android.util.Pair) r11
            java.lang.Object r11 = r11.first
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.t3$b r11 = r11.p()
            com.google.android.gms.internal.measurement.O1$a r11 = (com.google.android.gms.internal.measurement.O1.a) r11
            java.lang.Object r13 = r0.get(r4)
            android.util.Pair r13 = (android.util.Pair) r13
            java.lang.Object r13 = r13.second
            java.lang.Long r13 = (java.lang.Long) r13
            r7.add(r13)
            r1.Y()
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.W1(r13)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.R1(r13, r2)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.h1(r13)
            if (r17 != 0) goto L566
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.j1(r13)
        L566:
            if (r20 != 0) goto L57c
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.M1(r13)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.y1(r13)
        L57c:
            if (r21 != 0) goto L588
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.k0(r13)
        L588:
            Re.G0 r13 = r1.f17756a
            t(r13)
            r13.g()
            r13.G(r6)
            F.a r14 = r13.f17265e
            java.lang.Object r15 = r14.get(r6)
            java.util.Set r15 = (java.util.Set) r15
            if (r15 == 0) goto L5ac
            r11.k()
            r23 = r0
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.util.Set r15 = (java.util.Set) r15
            com.google.android.gms.internal.measurement.O1.g1(r0, r15)
            goto L5ae
        L5ac:
            r23 = r0
        L5ae:
            t(r13)
            r13.g()
            r13.G(r6)
            java.lang.Object r0 = r14.get(r6)
            if (r0 == 0) goto L5e3
            java.lang.Object r0 = r14.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r15 = "device_model"
            boolean r0 = r0.contains(r15)
            if (r0 != 0) goto L5d9
            java.lang.Object r0 = r14.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r15 = "device_info"
            boolean r0 = r0.contains(r15)
            if (r0 == 0) goto L5e3
        L5d9:
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.c1(r0)
        L5e3:
            t(r13)
            boolean r0 = r13.F(r6)
            r15 = -1
            if (r0 == 0) goto L611
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.lang.String r0 = r0.V()
            boolean r24 = android.text.TextUtils.isEmpty(r0)
            if (r24 != 0) goto L611
            int r9 = r0.indexOf(r9)
            if (r9 == r15) goto L611
            r15 = 0
            java.lang.String r0 = r0.substring(r15, r9)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9
            com.google.android.gms.internal.measurement.O1.d2(r9, r0)
            goto L612
        L611:
            r15 = 0
        L612:
            t(r13)
            r13.g()
            r13.G(r6)
            java.lang.Object r0 = r14.get(r6)
            if (r0 == 0) goto L642
            java.lang.Object r0 = r14.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r9 = "user_id"
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L642
            java.lang.String r0 = "_id"
            int r0 = Re.j4.p(r11, r0)
            r9 = -1
            if (r0 == r9) goto L642
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9
            com.google.android.gms.internal.measurement.O1.l0(r9, r0)
        L642:
            t(r13)
            r13.g()
            r13.G(r6)
            java.lang.Object r0 = r14.get(r6)
            if (r0 == 0) goto L669
            java.lang.Object r0 = r14.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r9 = "google_signals"
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L669
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.j1(r0)
        L669:
            t(r13)
            boolean r0 = r13.E(r6)
            if (r0 == 0) goto L6d3
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.k0(r0)
            Re.y1 r0 = r1.M(r6)
            Re.y1$a r9 = Re.C2007y1.a.zzb
            boolean r0 = r0.i(r9)
            if (r0 == 0) goto L6d3
            java.util.HashMap r0 = r1.f17767f0
            java.lang.Object r9 = r0.get(r6)
            Re.c4$a r9 = (Re.c4.a) r9
            if (r9 == 0) goto L6b3
            Re.j r15 = r1.Y()
            r24 = r4
            Re.S<java.lang.Long> r4 = Re.I.f17373i0
            long r26 = r15.n(r6, r4)
            r15 = r5
            long r4 = r9.f17781b
            long r26 = r26 + r4
            se.a r4 = r1.b()
            r4.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            int r4 = (r26 > r4 ? 1 : (r26 == r4 ? 0 : -1))
            if (r4 >= 0) goto L6c6
            goto L6b6
        L6b3:
            r24 = r4
            r15 = r5
        L6b6:
            Re.c4$a r9 = new Re.c4$a
            Re.o4 r4 = r1.h0()
            java.lang.String r4 = r4.t0()
            r9.<init>(r1, r4)
            r0.put(r6, r9)
        L6c6:
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.lang.String r4 = r9.f17780a
            com.google.android.gms.internal.measurement.O1.O1(r0, r4)
            goto L6d6
        L6d3:
            r24 = r4
            r15 = r5
        L6d6:
            t(r13)
            r13.g()
            r13.G(r6)
            java.lang.Object r0 = r14.get(r6)
            if (r0 == 0) goto L6fd
            java.lang.Object r0 = r14.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r4 = "enhanced_user_id"
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto L6fd
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.Q1(r0)
        L6fd:
            if (r22 != 0) goto L709
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.Q1(r0)
        L709:
            if (r21 != 0) goto L715
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.R0(r0)
        L715:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.lang.String r0 = r0.X()
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L72b
            java.lang.String r4 = "00000000-0000-0000-0000-000000000000"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L7c4
        L72b:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r4 = r11.v()
            r0.<init>(r4)
            java.util.Iterator r4 = r0.iterator()
            r5 = 0
            r9 = 0
            r13 = 0
            r14 = 0
        L73c:
            boolean r26 = r4.hasNext()
            if (r26 == 0) goto L7a0
            java.lang.Object r26 = r4.next()
            r27 = r4
            r4 = r26
            com.google.android.gms.internal.measurement.J1 r4 = (com.google.android.gms.internal.measurement.J1) r4
            r26 = r5
            java.lang.String r5 = r4.I()
            r28 = r9
            java.lang.String r9 = "_fx"
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L764
            r27.remove()
            r4 = r27
            r5 = 1
            r9 = 1
            goto L73c
        L764:
            java.lang.String r5 = "_f"
            java.lang.String r9 = r4.I()
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto L799
            r1.g0()
            java.lang.String r5 = "_pfo"
            com.google.android.gms.internal.measurement.L1 r5 = Re.j4.x(r4, r5)
            if (r5 == 0) goto L783
            long r28 = r5.F()
            java.lang.Long r13 = java.lang.Long.valueOf(r28)
        L783:
            r1.g0()
            java.lang.String r5 = "_uwa"
            com.google.android.gms.internal.measurement.L1 r4 = Re.j4.x(r4, r5)
            if (r4 == 0) goto L797
            long r4 = r4.F()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r14 = r4
        L797:
            r9 = 1
            goto L79b
        L799:
            r9 = r28
        L79b:
            r5 = r26
            r4 = r27
            goto L73c
        L7a0:
            r26 = r5
            r28 = r9
            if (r26 == 0) goto L7ba
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4
            com.google.android.gms.internal.measurement.O1.o1(r4)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4
            com.google.android.gms.internal.measurement.O1.o0(r4, r0)
        L7ba:
            if (r28 == 0) goto L7c4
            java.lang.String r0 = r11.f0()
            r4 = 1
            r1.B(r0, r4, r13, r14)
        L7c4:
            int r0 = r11.y()
            if (r0 == 0) goto L81f
            Re.j r0 = r1.Y()
            Re.S<java.lang.Boolean> r4 = Re.I.f17297A0
            boolean r0 = r0.r(r6, r4)
            if (r0 == 0) goto L7f1
            com.google.android.gms.internal.measurement.t3 r0 = r11.i()
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            byte[] r0 = r0.j()
            t(r10)
            long r4 = r10.q(r0)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.O1.m0(r0, r4)
        L7f1:
            Re.j r0 = r1.Y()
            Re.S<java.lang.Boolean> r4 = Re.I.f17325O0
            r10 = 0
            boolean r0 = r0.r(r10, r4)
            if (r0 == 0) goto L80c
            com.google.android.gms.internal.measurement.S1 r0 = r8.f17706d
            if (r0 == 0) goto L80c
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r11.f53885b
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4
            com.google.android.gms.internal.measurement.O1.D(r4, r0)
        L80c:
            r25.k()
            r0 = r25
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r0.f53885b
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4
            com.google.android.gms.internal.measurement.t3 r5 = r11.i()
            com.google.android.gms.internal.measurement.O1 r5 = (com.google.android.gms.internal.measurement.O1) r5
            com.google.android.gms.internal.measurement.N1.x(r4, r5)
            goto L821
        L81f:
            r0 = r25
        L821:
            int r4 = r24 + 1
            r25 = r0
            r5 = r15
            r0 = r23
            goto L516
        L82a:
            r0 = r25
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r0.f53885b
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4
            int r4 = r4.t()
            if (r4 != 0) goto L844
            r1.F(r7)
            java.util.List r7 = java.util.Collections.EMPTY_LIST
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r2 = 0
            r5 = 0
            r1.C(r2, r3, r4, r5, r6, r7)
            return
        L844:
            com.google.android.gms.internal.measurement.t3 r4 = r0.i()
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            Re.j r11 = r1.Y()
            Re.S<java.lang.Boolean> r13 = Re.I.f17325O0
            r14 = 0
            boolean r11 = r11.r(r14, r13)
            Re.B2 r13 = r8.f17705c
            if (r11 == 0) goto L864
            Re.B2 r11 = Re.B2.zzd
            if (r13 != r11) goto L864
            r11 = 1
            goto L865
        L864:
            r11 = 0
        L865:
            Re.B2 r14 = Re.B2.zzc
            if (r13 == r14) goto L870
            if (r11 == 0) goto L86c
            goto L870
        L86c:
            r0 = r4
        L86d:
            r4 = r5
            goto Laeb
        L870:
            com.google.android.gms.internal.measurement.t3 r4 = r0.i()
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4
            java.util.List r4 = r4.G()
            java.util.Iterator r4 = r4.iterator()
        L87e:
            boolean r13 = r4.hasNext()
            if (r13 == 0) goto L899
            java.lang.Object r13 = r4.next()
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            boolean r13 = r13.A0()
            if (r13 == 0) goto L87e
            java.util.UUID r4 = java.util.UUID.randomUUID()
            java.lang.String r4 = r4.toString()
            goto L89a
        L899:
            r4 = 0
        L89a:
            com.google.android.gms.internal.measurement.t3 r13 = r0.i()
            com.google.android.gms.internal.measurement.N1 r13 = (com.google.android.gms.internal.measurement.N1) r13
            Re.O0 r14 = r1.k()
            r14.g()
            r1.j0()
            com.google.android.gms.internal.measurement.N1$a r14 = com.google.android.gms.internal.measurement.N1.u(r13)
            boolean r15 = android.text.TextUtils.isEmpty(r4)
            if (r15 != 0) goto L8be
            r14.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r15 = r14.f53885b
            com.google.android.gms.internal.measurement.N1 r15 = (com.google.android.gms.internal.measurement.N1) r15
            com.google.android.gms.internal.measurement.N1.y(r15, r4)
        L8be:
            Re.G0 r15 = r1.f17756a
            t(r15)
            java.lang.String r15 = r15.D(r6)
            boolean r17 = android.text.TextUtils.isEmpty(r15)
            if (r17 != 0) goto L8da
            r14.k()
            r25 = r0
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r14.f53885b
            com.google.android.gms.internal.measurement.N1 r0 = (com.google.android.gms.internal.measurement.N1) r0
            com.google.android.gms.internal.measurement.N1.B(r0, r15)
            goto L8dc
        L8da:
            r25 = r0
        L8dc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r13 = r13.G()
            java.util.Iterator r13 = r13.iterator()
        L8e9:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L911
            java.lang.Object r15 = r13.next()
            com.google.android.gms.internal.measurement.O1 r15 = (com.google.android.gms.internal.measurement.O1) r15
            com.google.android.gms.internal.measurement.O1$a r15 = com.google.android.gms.internal.measurement.O1.v(r15)
            r15.k()
            r17 = r11
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r15.f53885b
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.O1.j1(r11)
            com.google.android.gms.internal.measurement.t3 r11 = r15.i()
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            r0.add(r11)
            r11 = r17
            goto L8e9
        L911:
            r17 = r11
            r14.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r14.f53885b
            com.google.android.gms.internal.measurement.N1 r11 = (com.google.android.gms.internal.measurement.N1) r11
            com.google.android.gms.internal.measurement.N1.A(r11)
            r14.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r14.f53885b
            com.google.android.gms.internal.measurement.N1 r11 = (com.google.android.gms.internal.measurement.N1) r11
            com.google.android.gms.internal.measurement.N1.z(r11, r0)
            Re.j r0 = r1.Y()
            Re.S<java.lang.Boolean> r11 = Re.I.f17321M0
            r13 = 0
            boolean r0 = r0.r(r13, r11)
            if (r0 == 0) goto L951
            Re.m0 r0 = r1.j()
            boolean r13 = android.text.TextUtils.isEmpty(r4)
            if (r13 == 0) goto L941
            java.lang.String r13 = "null"
            goto L949
        L941:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r14.f53885b
            com.google.android.gms.internal.measurement.N1 r13 = (com.google.android.gms.internal.measurement.N1) r13
            java.lang.String r13 = r13.E()
        L949:
            Re.o0 r0 = r0.f17987H
            java.lang.String r15 = "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: "
            r0.a(r13, r15)
            goto L95c
        L951:
            Re.m0 r0 = r1.j()
            java.lang.String r13 = "[sgtm] Processed MeasurementBatch for sGTM."
            Re.o0 r0 = r0.f17987H
            r0.b(r13)
        L95c:
            com.google.android.gms.internal.measurement.t3 r0 = r14.i()
            com.google.android.gms.internal.measurement.N1 r0 = (com.google.android.gms.internal.measurement.N1) r0
            boolean r13 = android.text.TextUtils.isEmpty(r4)
            if (r13 != 0) goto La54
            Re.j r13 = r1.Y()
            r14 = 0
            boolean r11 = r13.r(r14, r11)
            if (r11 == 0) goto La54
            com.google.android.gms.internal.measurement.t3 r11 = r25.i()
            com.google.android.gms.internal.measurement.N1 r11 = (com.google.android.gms.internal.measurement.N1) r11
            Re.O0 r13 = r1.k()
            r13.g()
            r1.j0()
            com.google.android.gms.internal.measurement.N1$a r13 = com.google.android.gms.internal.measurement.N1.C()
            Re.m0 r14 = r1.j()
            java.lang.String r15 = "[sgtm] Processing Google Signal, sgtmJoinId:"
            Re.o0 r14 = r14.f17987H
            r14.a(r4, r15)
            r13.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r14 = r13.f53885b
            com.google.android.gms.internal.measurement.N1 r14 = (com.google.android.gms.internal.measurement.N1) r14
            com.google.android.gms.internal.measurement.N1.y(r14, r4)
            java.util.List r4 = r11.G()
            java.util.Iterator r4 = r4.iterator()
        L9a4:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L9e5
            java.lang.Object r11 = r4.next()
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.O1$a r14 = com.google.android.gms.internal.measurement.O1.p2()
            java.lang.String r15 = r11.R()
            r14.k()
            r20 = r4
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r14.f53885b
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4
            com.google.android.gms.internal.measurement.O1.K1(r4, r15)
            int r4 = r11.b1()
            r14.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r14.f53885b
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.O1.p1(r11, r4)
            r13.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r13.f53885b
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4
            com.google.android.gms.internal.measurement.t3 r11 = r14.i()
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.N1.x(r4, r11)
            r4 = r20
            goto L9a4
        L9e5:
            com.google.android.gms.internal.measurement.t3 r4 = r13.i()
            com.google.android.gms.internal.measurement.N1 r4 = (com.google.android.gms.internal.measurement.N1) r4
            Re.G0 r11 = r12.l()
            java.lang.String r11 = r11.D(r6)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 != 0) goto La38
            Re.S<java.lang.String> r12 = Re.I.f17398s
            r14 = 0
            java.lang.Object r12 = r12.a(r14)
            java.lang.String r12 = (java.lang.String) r12
            android.net.Uri r12 = android.net.Uri.parse(r12)
            android.net.Uri$Builder r13 = r12.buildUpon()
            java.lang.String r12 = r12.getAuthority()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r11)
            r14.append(r9)
            r14.append(r12)
            java.lang.String r9 = r14.toString()
            r13.authority(r9)
            Re.a4 r9 = new Re.a4
            android.net.Uri r11 = r13.build()
            java.lang.String r11 = r11.toString()
            if (r17 == 0) goto La32
            Re.B2 r12 = Re.B2.zze
            goto La34
        La32:
            Re.B2 r12 = Re.B2.zzb
        La34:
            r9.<init>(r11, r12)
            goto La4d
        La38:
            Re.a4 r9 = new Re.a4
            Re.S<java.lang.String> r11 = Re.I.f17398s
            r14 = 0
            java.lang.Object r11 = r11.a(r14)
            java.lang.String r11 = (java.lang.String) r11
            if (r17 == 0) goto La48
            Re.B2 r12 = Re.B2.zze
            goto La4a
        La48:
            Re.B2 r12 = Re.B2.zzb
        La4a:
            r9.<init>(r11, r12)
        La4d:
            android.util.Pair r4 = android.util.Pair.create(r4, r9)
            r5.add(r4)
        La54:
            if (r17 == 0) goto L86d
            com.google.android.gms.internal.measurement.t3$b r4 = r0.p()
            com.google.android.gms.internal.measurement.N1$a r4 = (com.google.android.gms.internal.measurement.N1.a) r4
            r9 = 0
        La5d:
            int r10 = r0.t()
            if (r9 >= r10) goto La94
            com.google.android.gms.internal.measurement.O1 r10 = r0.v(r9)
            com.google.android.gms.internal.measurement.t3$b r10 = r10.p()
            com.google.android.gms.internal.measurement.O1$a r10 = (com.google.android.gms.internal.measurement.O1.a) r10
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r10.f53885b
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.O1.Y1(r11)
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r10.f53885b
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11
            com.google.android.gms.internal.measurement.O1.z(r11, r2)
            r4.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r4.f53885b
            com.google.android.gms.internal.measurement.N1 r11 = (com.google.android.gms.internal.measurement.N1) r11
            com.google.android.gms.internal.measurement.t3 r10 = r10.i()
            com.google.android.gms.internal.measurement.O1 r10 = (com.google.android.gms.internal.measurement.O1) r10
            com.google.android.gms.internal.measurement.N1.w(r11, r9, r10)
            int r9 = r9 + 1
            goto La5d
        La94:
            com.google.android.gms.internal.measurement.t3 r0 = r4.i()
            com.google.android.gms.internal.measurement.N1 r0 = (com.google.android.gms.internal.measurement.N1) r0
            android.util.Pair r0 = android.util.Pair.create(r0, r8)
            r5.add(r0)
            r1.F(r7)
            r2 = 0
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r7 = r5
            r5 = 0
            r1.C(r2, r3, r4, r5, r6, r7)
            java.lang.String r0 = r8.f17703a
            boolean r0 = r1.S(r6, r0)
            if (r0 == 0) goto Lb47
            Re.m0 r0 = r1.j()
            java.lang.String r2 = "[sgtm] Sending sgtm batches available notification to app"
            Re.o0 r0 = r0.f17987H
            r0.a(r6, r2)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r2 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            r0.setAction(r2)
            r0.setPackage(r6)
            Re.R0 r1 = r1.f17778x
            android.content.Context r1 = r1.f17583a
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 >= r3) goto Ladb
            r1.sendBroadcast(r0)
            goto Lb47
        Ladb:
            android.app.BroadcastOptions r2 = p104ee.l.a()
            android.app.BroadcastOptions r2 = p104ee.m.a(r2)
            android.os.Bundle r2 = p104ee.n.a(r2)
            p104ee.o.b(r1, r0, r2)
            goto Lb47
        Laeb:
            Re.j r5 = r1.Y()
            Re.S<java.lang.Boolean> r9 = Re.I.f17323N0
            r14 = 0
            boolean r5 = r5.r(r14, r9)
            Re.p0 r9 = r1.f17758b
            if (r5 == 0) goto Lb04
            t(r9)
            boolean r5 = r9.r()
            if (r5 != 0) goto Lb04
            goto Lb47
        Lb04:
            Re.m0 r5 = r1.j()
            r11 = 2
            boolean r5 = r5.q(r11)
            if (r5 == 0) goto Lb17
            t(r10)
            java.lang.String r10 = r10.z(r0)
            goto Lb18
        Lb17:
            r10 = r14
        Lb18:
            r1.g0()
            byte[] r5 = r0.j()
            r1.F(r7)
            Re.t3 r7 = r1.f17773j
            Re.y0 r7 = r7.f18135j
            r7.b(r2)
            Re.m0 r2 = r1.j()
            int r3 = r5.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            Re.o0 r2 = r2.f17987H
            java.lang.String r5 = "Uploading data. app, uncompressed size, data"
            r2.d(r5, r6, r3, r10)
            r2 = 1
            r1.f17752W = r2
            t(r9)
            P.c r2 = new P.c
            r2.<init>(r1, r6, r4)
            r9.p(r6, r8, r0, r2)
        Lb47:
            return
        Lb48:
            if (r10 == 0) goto Lb4d
            r10.close()
        Lb4d:
            throw r0
    }

    public final void F(java.util.ArrayList r2) {
            r1 = this;
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            p283ne.C5538m.b(r0)
            java.util.ArrayList r0 = r1.f17757a0
            if (r0 == 0) goto L19
            Re.m0 r1 = r1.j()
            java.lang.String r2 = "Set uploading progress before finishing the previous upload"
            Re.o0 r1 = r1.f17991f
            r1.b(r2)
            return
        L19:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.f17757a0 = r0
            return
    }

    public final boolean G(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            Re.o r2 = r2.f17760c
            t(r2)
            java.lang.String r0 = "events"
            Re.C r2 = r2.g0(r0, r3, r4)
            if (r2 == 0) goto L18
            long r2 = r2.f17197c
            r0 = 1
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L16
            goto L18
        L16:
            r2 = 0
            return r2
        L18:
            r2 = 1
            return r2
    }

    public final Re.C1991v0 H() {
            r1 = this;
            Re.v0 r1 = r1.f17762d
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Network broadcast receiver not created"
            r1.<init>(r0)
            throw r1
    }

    public final void I() {
            r4 = this;
            Re.O0 r0 = r4.k()
            r0.g()
            boolean r0 = r4.f17751V
            if (r0 != 0) goto L41
            boolean r0 = r4.f17752W
            if (r0 != 0) goto L41
            boolean r0 = r4.f17753X
            if (r0 == 0) goto L14
            goto L41
        L14:
            Re.m0 r0 = r4.j()
            java.lang.String r1 = "Stopping uploading service(s)"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            java.util.ArrayList r0 = r4.f17747M
            if (r0 != 0) goto L24
            return
        L24:
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r0.next()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
            goto L28
        L38:
            java.util.ArrayList r4 = r4.f17747M
            p283ne.C5538m.h(r4)
            r4.clear()
            return
        L41:
            Re.m0 r0 = r4.j()
            boolean r1 = r4.f17751V
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r2 = r4.f17752W
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r4 = r4.f17753X
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            Re.o0 r0 = r0.f17987H
            java.lang.String r3 = "Not stopping services. fetch, network, upload"
            r0.d(r3, r1, r2, r4)
            return
    }

    public final void J() {
            r6 = this;
            Re.O0 r0 = r6.k()
            r0.g()
            java.util.LinkedList r0 = r6.f17748Q
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
            Re.e4 r0 = r6.f17774j0
            if (r0 != 0) goto L1c
            Re.e4 r0 = new Re.e4
            Re.R0 r1 = r6.f17778x
            r0.<init>(r6, r1)
            r6.f17774j0 = r0
        L1c:
            Re.e4 r0 = r6.f17774j0
            long r0 = r0.f18155c
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L27
            return
        L27:
            se.a r0 = r6.b()
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6.f17776k0
            long r0 = r0 - r4
            Re.S<java.lang.Integer> r4 = Re.I.f17412z0
            r5 = 0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            long r4 = (long) r4
            long r4 = r4 - r0
            long r0 = java.lang.Math.max(r2, r4)
            Re.m0 r2 = r6.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            Re.o0 r2 = r2.f17987H
            java.lang.String r4 = "Scheduling notify next app runnable, delay in ms"
            r2.a(r3, r4)
            Re.e4 r2 = r6.f17774j0
            if (r2 != 0) goto L64
            Re.e4 r2 = new Re.e4
            Re.R0 r3 = r6.f17778x
            r2.<init>(r6, r3)
            r6.f17774j0 = r2
        L64:
            Re.e4 r6 = r6.f17774j0
            r6.b(r0)
        L69:
            return
    }

    public final void K() {
            r22 = this;
            r0 = r22
            F9.k.f(r0)
            long r2 = r0.f17746L
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L48
            se.a r2 = r0.b()
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r6 = r0.f17746L
            long r2 = r2 - r6
            long r2 = java.lang.Math.abs(r2)
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            long r6 = r6 - r2
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto L46
            Re.m0 r1 = r0.j()
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            Re.o0 r1 = r1.f17987H
            java.lang.String r3 = "Upload has been suspended. Will update scheduling later in approximately ms"
            r1.a(r2, r3)
            Re.v0 r1 = r0.H()
            r1.a()
            Re.Q3 r0 = r0.f17764e
            t(r0)
            r0.p()
            return
        L46:
            r0.f17746L = r4
        L48:
            Re.R0 r2 = r0.f17778x
            boolean r2 = r2.l()
            if (r2 == 0) goto L394
            boolean r2 = r0.L()
            if (r2 != 0) goto L58
            goto L394
        L58:
            se.a r2 = r0.b()
            r2.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r0.Y()
            Re.S<java.lang.Long> r6 = Re.I.f17322N
            r7 = 0
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r8 = r6.longValue()
            long r8 = java.lang.Math.max(r4, r8)
            Re.o r6 = r0.f17760c
            t(r6)
            java.lang.String r10 = "select count(1) > 0 from raw_events where realtime = 1"
            long r10 = r6.X(r10, r7)
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L87
            goto L96
        L87:
            Re.o r6 = r0.f17760c
            t(r6)
            java.lang.String r11 = "select count(1) > 0 from queue where has_realtime = 1"
            long r11 = r6.X(r11, r7)
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L98
        L96:
            r6 = 1
            goto L99
        L98:
            r6 = 0
        L99:
            if (r6 == 0) goto Ldb
            Re.j r11 = r0.Y()
            java.lang.String r12 = "debug.firebase.analytics.app"
            java.lang.String r11 = r11.i(r12)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 != 0) goto Lc7
            java.lang.String r12 = ".none."
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto Lc7
            r0.Y()
            Re.S<java.lang.Long> r11 = Re.I.f17312I
            java.lang.Object r11 = r11.a(r7)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r4, r11)
            goto Lee
        Lc7:
            r0.Y()
            Re.S<java.lang.Long> r11 = Re.I.f17310H
            java.lang.Object r11 = r11.a(r7)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r4, r11)
            goto Lee
        Ldb:
            r0.Y()
            Re.S<java.lang.Long> r11 = Re.I.f17308G
            java.lang.Object r11 = r11.a(r7)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r4, r11)
        Lee:
            Re.t3 r13 = r0.f17773j
            Re.y0 r13 = r13.f18134h
            long r13 = r13.a()
            Re.t3 r15 = r0.f17773j
            Re.y0 r15 = r15.f18135j
            long r15 = r15.a()
            r17 = 1
            Re.o r1 = r0.f17760c
            t(r1)
            java.lang.String r10 = "select max(bundle_end_timestamp) from queue"
            r18 = r2
            long r1 = r1.r(r4, r10, r7)
            Re.o r3 = r0.f17760c
            t(r3)
            java.lang.String r10 = "select max(timestamp) from raw_events"
            r20 = r8
            long r8 = r3.r(r4, r10, r7)
            long r1 = java.lang.Math.max(r1, r8)
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            Re.j4 r8 = r0.f17768g
            if (r3 != 0) goto L127
        L124:
            r1 = r4
            goto L1a1
        L127:
            long r1 = r1 - r18
            long r1 = java.lang.Math.abs(r1)
            long r2 = r18 - r1
            long r13 = r13 - r18
            long r9 = java.lang.Math.abs(r13)
            long r9 = r18 - r9
            long r15 = r15 - r18
            long r13 = java.lang.Math.abs(r15)
            long r13 = r18 - r13
            long r9 = java.lang.Math.max(r9, r13)
            long r15 = r2 + r20
            if (r6 == 0) goto L150
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 <= 0) goto L150
            long r15 = java.lang.Math.min(r2, r9)
            long r15 = r15 + r11
        L150:
            t(r8)
            boolean r1 = r8.P(r9, r11)
            if (r1 != 0) goto L15b
            long r15 = r9 + r11
        L15b:
            int r1 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r1 == 0) goto L19c
            int r1 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r1 < 0) goto L19c
            r1 = 0
        L164:
            r0.Y()
            Re.S<java.lang.Integer> r2 = Re.I.f17326P
            java.lang.Object r2 = r2.a(r7)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = 0
            int r2 = java.lang.Math.max(r3, r2)
            r3 = 20
            int r2 = java.lang.Math.min(r3, r2)
            if (r1 >= r2) goto L124
            r2 = 1
            long r2 = r2 << r1
            r0.Y()
            Re.S<java.lang.Long> r6 = Re.I.f17324O
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r9 = r6.longValue()
            long r9 = java.lang.Math.max(r4, r9)
            long r9 = r9 * r2
            long r15 = r15 + r9
            int r2 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r2 <= 0) goto L19e
        L19c:
            r1 = r15
            goto L1a1
        L19e:
            int r1 = r1 + 1
            goto L164
        L1a1:
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 != 0) goto L1c0
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Next upload time is 0"
            Re.o0 r1 = r1.f17987H
            r1.b(r2)
            Re.v0 r1 = r0.H()
            r1.a()
            Re.Q3 r0 = r0.f17764e
            t(r0)
            r0.p()
            return
        L1c0:
            Re.p0 r3 = r0.f17758b
            t(r3)
            boolean r3 = r3.r()
            if (r3 != 0) goto L222
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "No network"
            Re.o0 r1 = r1.f17987H
            r1.b(r2)
            Re.v0 r1 = r0.H()
            Re.c4 r2 = r1.f18156a
            r2.j0()
            Re.O0 r3 = r2.k()
            r3.g()
            boolean r3 = r1.f18157b
            if (r3 == 0) goto L1eb
            goto L219
        L1eb:
            Re.R0 r3 = r2.f17778x
            android.content.Context r3 = r3.f17583a
            android.content.IntentFilter r4 = new android.content.IntentFilter
            java.lang.String r5 = "android.net.conn.CONNECTIVITY_CHANGE"
            r4.<init>(r5)
            r3.registerReceiver(r1, r4)
            Re.p0 r3 = r2.f17758b
            t(r3)
            boolean r3 = r3.r()
            r1.f18158c = r3
            Re.m0 r2 = r2.j()
            boolean r3 = r1.f18158c
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            Re.o0 r2 = r2.f17987H
            java.lang.String r4 = "Registering connectivity change receiver. Network connected"
            r2.a(r3, r4)
            r2 = r17
            r1.f18157b = r2
        L219:
            Re.Q3 r0 = r0.f17764e
            t(r0)
            r0.p()
            return
        L222:
            Re.t3 r3 = r0.f17773j
            Re.y0 r3 = r3.f18133g
            long r9 = r3.a()
            r0.Y()
            Re.S<java.lang.Long> r3 = Re.I.f17306F
            java.lang.Object r3 = r3.a(r7)
            java.lang.Long r3 = (java.lang.Long) r3
            long r11 = r3.longValue()
            long r11 = java.lang.Math.max(r4, r11)
            t(r8)
            boolean r3 = r8.P(r9, r11)
            if (r3 != 0) goto L24b
            long r9 = r9 + r11
            long r1 = java.lang.Math.max(r1, r9)
        L24b:
            Re.v0 r3 = r0.H()
            r3.a()
            se.a r3 = r0.b()
            r3.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r8
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 > 0) goto L287
            r0.Y()
            Re.S<java.lang.Long> r1 = Re.I.f17314J
            java.lang.Object r1 = r1.a(r7)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            long r1 = java.lang.Math.max(r4, r1)
            Re.t3 r3 = r0.f17773j
            Re.y0 r3 = r3.f18134h
            se.a r6 = r0.b()
            r6.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            r3.b(r8)
        L287:
            Re.m0 r3 = r0.j()
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            Re.o0 r3 = r3.f17987H
            java.lang.String r8 = "Upload scheduled in approximately ms"
            r3.a(r6, r8)
            Re.Q3 r0 = r0.f17764e
            t(r0)
            r0.m()
            Re.R0 r3 = r0.f18141a
            android.content.Context r6 = r3.f17583a
            boolean r8 = Re.o4.R(r6)
            if (r8 != 0) goto L2b3
            Re.m0 r8 = r0.j()
            java.lang.String r9 = "Receiver not registered/enabled"
            Re.o0 r8 = r8.f17997y
            r8.b(r9)
        L2b3:
            boolean r6 = Re.o4.e0(r6)
            if (r6 != 0) goto L2c4
            Re.m0 r6 = r0.j()
            java.lang.String r8 = "Service not registered/enabled"
            Re.o0 r6 = r6.f17997y
            r6.b(r8)
        L2c4:
            r0.p()
            Re.m0 r6 = r0.j()
            java.lang.Long r8 = java.lang.Long.valueOf(r1)
            Re.o0 r6 = r6.f17987H
            java.lang.String r9 = "Scheduling upload, millis"
            r6.a(r8, r9)
            se.a r6 = r3.f17572H
            r6.getClass()
            android.os.SystemClock.elapsedRealtime()
            Re.S<java.lang.Long> r6 = Re.I.f17316K
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            long r6 = java.lang.Math.max(r4, r6)
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L304
            Re.v r6 = r0.r()
            long r6 = r6.f18155c
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto L2fd
            goto L304
        L2fd:
            Re.v r4 = r0.r()
            r4.b(r1)
        L304:
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.Context r3 = r3.f17583a
            java.lang.String r5 = "com.google.android.gms.measurement.AppMeasurementJobService"
            r4.<init>(r3, r5)
            int r0 = r0.q()
            android.os.PersistableBundle r5 = new android.os.PersistableBundle
            r5.<init>()
            java.lang.String r6 = "action"
            java.lang.String r7 = "com.google.android.gms.measurement.UPLOAD"
            r5.putString(r6, r7)
            android.app.job.JobInfo$Builder r6 = new android.app.job.JobInfo$Builder
            r6.<init>(r0, r4)
            android.app.job.JobInfo$Builder r0 = r6.setMinimumLatency(r1)
            r17 = 1
            long r1 = r1 << r17
            android.app.job.JobInfo$Builder r0 = r0.setOverrideDeadline(r1)
            android.app.job.JobInfo$Builder r0 = r0.setExtras(r5)
            android.app.job.JobInfo r0 = r0.build()
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r2 = "UploadAlarm"
            java.lang.reflect.Method r4 = com.google.android.gms.internal.measurement.C4595f0.f53734b
            java.lang.String r4 = "jobscheduler"
            java.lang.Object r4 = r3.getSystemService(r4)
            android.app.job.JobScheduler r4 = (android.app.job.JobScheduler) r4
            r4.getClass()
            java.lang.reflect.Method r5 = com.google.android.gms.internal.measurement.C4595f0.f53734b
            if (r5 == 0) goto L390
            java.lang.String r6 = "android.permission.UPDATE_DEVICE_STATS"
            int r3 = r3.checkSelfPermission(r6)
            if (r3 == 0) goto L354
            goto L390
        L354:
            com.google.android.gms.internal.measurement.f0 r3 = new com.google.android.gms.internal.measurement.f0
            r3.<init>(r4)
            java.lang.reflect.Method r4 = com.google.android.gms.internal.measurement.C4595f0.f53735c
            if (r4 == 0) goto L379
            java.lang.Class<android.os.UserHandle> r6 = android.os.UserHandle.class
            r7 = 0
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L372
            java.lang.Object r4 = r4.invoke(r6, r8)     // Catch: java.lang.Throwable -> L372
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L372
            if (r4 == 0) goto L36f
            int r10 = r4.intValue()     // Catch: java.lang.Throwable -> L372
            goto L37b
        L36f:
            r10 = r7
            goto L37b
        L371:
            r7 = 0
        L372:
            java.lang.String r4 = "JobSchedulerCompat"
            r6 = 6
            android.util.Log.isLoggable(r4, r6)
            goto L36f
        L379:
            r7 = 0
            goto L36f
        L37b:
            android.app.job.JobScheduler r3 = r3.f53736a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L38c
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1, r4, r2}     // Catch: java.lang.Throwable -> L38c
            java.lang.Object r1 = r5.invoke(r3, r1)     // Catch: java.lang.Throwable -> L38c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L38c
            goto L38f
        L38c:
            r3.schedule(r0)
        L38f:
            return
        L390:
            r4.schedule(r0)
            return
        L394:
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Nothing to upload or uploading impossible"
            Re.o0 r1 = r1.f17987H
            r1.b(r2)
            Re.v0 r1 = r0.H()
            r1.a()
            Re.Q3 r0 = r0.f17764e
            t(r0)
            r0.p()
            return
    }

    public final boolean L() {
            r4 = this;
            F9.k.f(r4)
            Re.o r0 = r4.f17760c
            t(r0)
            java.lang.String r1 = "select count(1) > 0 from raw_events"
            r2 = 0
            long r0 = r0.X(r1, r2)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            goto L25
        L16:
            Re.o r4 = r4.f17760c
            t(r4)
            java.lang.String r4 = r4.q()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L27
        L25:
            r4 = 1
            return r4
        L27:
            r4 = 0
            return r4
    }

    public final Re.C2007y1 M(java.lang.String r4) {
            r3 = this;
            F9.k.f(r3)
            java.util.HashMap r0 = r3.f17763d0
            java.lang.Object r1 = r0.get(r4)
            Re.y1 r1 = (Re.C2007y1) r1
            if (r1 != 0) goto L2f
            Re.o r1 = r3.f17760c
            t(r1)
            Re.y1 r1 = r1.n0(r4)
            if (r1 != 0) goto L1a
            Re.y1 r1 = Re.C2007y1.f18228c
        L1a:
            Re.O0 r2 = r3.k()
            r2.g()
            r3.j0()
            r0.put(r4, r1)
            Re.o r3 = r3.f17760c
            t(r3)
            r3.c0(r4, r1)
        L2f:
            return r1
    }

    public final void N(Re.C1926i r12, Re.k4 r13) {
            r11 = this;
            java.lang.String r0 = r12.f17866a
            p283ne.C5538m.e(r0)
            java.lang.String r0 = r12.f17867b
            p283ne.C5538m.h(r0)
            Re.i4 r0 = r12.f17868c
            p283ne.C5538m.h(r0)
            Re.i4 r0 = r12.f17868c
            java.lang.String r0 = r0.f17890b
            p283ne.C5538m.e(r0)
            Re.O0 r0 = r11.k()
            r0.g()
            r11.j0()
            boolean r0 = f0(r13)
            if (r0 != 0) goto L27
            return
        L27:
            boolean r0 = r13.f17956h
            if (r0 != 0) goto L2f
            r11.e(r13)
            return
        L2f:
            Re.i r0 = new Re.i
            r0.<init>(r12)
            r12 = 0
            r0.f17870e = r12
            Re.o r1 = r11.f17760c
            t(r1)
            r1.v0()
            Re.o r1 = r11.f17760c     // Catch: java.lang.Throwable -> L79
            t(r1)     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = r0.f17866a     // Catch: java.lang.Throwable -> L79
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L79
            Re.i4 r3 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = r3.f17890b     // Catch: java.lang.Throwable -> L79
            Re.i r1 = r1.f0(r2, r3)     // Catch: java.lang.Throwable -> L79
            Re.R0 r2 = r11.f17778x
            if (r1 == 0) goto L7d
            java.lang.String r3 = r1.f17867b     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r0.f17867b     // Catch: java.lang.Throwable -> L79
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L79
            if (r3 != 0) goto L7d
            Re.m0 r3 = r11.j()     // Catch: java.lang.Throwable -> L79
            Re.o0 r3 = r3.f17994j     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = "Updating a conditional user property with different origin. name, origin, origin (from DB)"
            Re.f0 r5 = r2.f17603y     // Catch: java.lang.Throwable -> L79
            Re.i4 r6 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = r6.f17890b     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = r5.g(r6)     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = r0.f17867b     // Catch: java.lang.Throwable -> L79
            java.lang.String r7 = r1.f17867b     // Catch: java.lang.Throwable -> L79
            r3.d(r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L79
            goto L7d
        L79:
            r0 = move-exception
            r12 = r0
            goto L193
        L7d:
            if (r1 == 0) goto Lb1
            boolean r3 = r1.f17870e     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto Lb1
            java.lang.String r4 = r1.f17867b     // Catch: java.lang.Throwable -> L79
            r0.f17867b = r4     // Catch: java.lang.Throwable -> L79
            long r4 = r1.f17869d     // Catch: java.lang.Throwable -> L79
            r0.f17869d = r4     // Catch: java.lang.Throwable -> L79
            long r4 = r1.f17873h     // Catch: java.lang.Throwable -> L79
            r0.f17873h = r4     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r1.f17871f     // Catch: java.lang.Throwable -> L79
            r0.f17871f = r4     // Catch: java.lang.Throwable -> L79
            Re.G r4 = r1.f17874j     // Catch: java.lang.Throwable -> L79
            r0.f17874j = r4     // Catch: java.lang.Throwable -> L79
            r0.f17870e = r3     // Catch: java.lang.Throwable -> L79
            Re.i4 r5 = new Re.i4     // Catch: java.lang.Throwable -> L79
            Re.i4 r3 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r9 = r3.f17890b     // Catch: java.lang.Throwable -> L79
            Re.i4 r4 = r1.f17868c     // Catch: java.lang.Throwable -> L79
            long r6 = r4.f17891c     // Catch: java.lang.Throwable -> L79
            java.lang.Object r8 = r3.a()     // Catch: java.lang.Throwable -> L79
            Re.i4 r1 = r1.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r10 = r1.f17894f     // Catch: java.lang.Throwable -> L79
            r5.<init>(r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L79
            r0.f17868c = r5     // Catch: java.lang.Throwable -> L79
            goto Ld1
        Lb1:
            java.lang.String r1 = r0.f17871f     // Catch: java.lang.Throwable -> L79
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto Ld1
            Re.i4 r3 = new Re.i4     // Catch: java.lang.Throwable -> L79
            Re.i4 r12 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r7 = r12.f17890b     // Catch: java.lang.Throwable -> L79
            long r4 = r0.f17869d     // Catch: java.lang.Throwable -> L79
            java.lang.Object r6 = r12.a()     // Catch: java.lang.Throwable -> L79
            Re.i4 r12 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r8 = r12.f17894f     // Catch: java.lang.Throwable -> L79
            r3.<init>(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L79
            r0.f17868c = r3     // Catch: java.lang.Throwable -> L79
            r12 = 1
            r0.f17870e = r12     // Catch: java.lang.Throwable -> L79
        Ld1:
            boolean r1 = r0.f17870e     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L138
            Re.i4 r1 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            Re.l4 r3 = new Re.l4     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r0.f17866a     // Catch: java.lang.Throwable -> L79
            p283ne.C5538m.h(r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = r0.f17867b     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = r1.f17890b     // Catch: java.lang.Throwable -> L79
            long r7 = r1.f17891c     // Catch: java.lang.Throwable -> L79
            java.lang.Object r9 = r1.a()     // Catch: java.lang.Throwable -> L79
            p283ne.C5538m.h(r9)     // Catch: java.lang.Throwable -> L79
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L79
            java.lang.Object r1 = r3.f17985e     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r3.f17983c     // Catch: java.lang.Throwable -> L79
            Re.o r5 = r11.f17760c     // Catch: java.lang.Throwable -> L79
            t(r5)     // Catch: java.lang.Throwable -> L79
            boolean r3 = r5.R(r3)     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L111
            Re.m0 r3 = r11.j()     // Catch: java.lang.Throwable -> L79
            Re.o0 r3 = r3.f17997y     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = "User property updated immediately"
            java.lang.String r6 = r0.f17866a     // Catch: java.lang.Throwable -> L79
            Re.f0 r7 = r2.f17603y     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r7.g(r4)     // Catch: java.lang.Throwable -> L79
            r3.d(r5, r6, r4, r1)     // Catch: java.lang.Throwable -> L79
            goto L128
        L111:
            Re.m0 r3 = r11.j()     // Catch: java.lang.Throwable -> L79
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = "(2)Too many active user properties, ignoring"
            java.lang.String r6 = r0.f17866a     // Catch: java.lang.Throwable -> L79
            Re.n0 r6 = Re.C1947m0.m(r6)     // Catch: java.lang.Throwable -> L79
            Re.f0 r7 = r2.f17603y     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r7.g(r4)     // Catch: java.lang.Throwable -> L79
            r3.d(r5, r6, r4, r1)     // Catch: java.lang.Throwable -> L79
        L128:
            if (r12 == 0) goto L138
            Re.G r12 = r0.f17874j     // Catch: java.lang.Throwable -> L79
            if (r12 == 0) goto L138
            Re.G r1 = new Re.G     // Catch: java.lang.Throwable -> L79
            long r3 = r0.f17869d     // Catch: java.lang.Throwable -> L79
            r1.<init>(r12, r3)     // Catch: java.lang.Throwable -> L79
            r11.V(r1, r13)     // Catch: java.lang.Throwable -> L79
        L138:
            Re.o r12 = r11.f17760c     // Catch: java.lang.Throwable -> L79
            t(r12)     // Catch: java.lang.Throwable -> L79
            boolean r12 = r12.P(r0)     // Catch: java.lang.Throwable -> L79
            if (r12 == 0) goto L161
            Re.m0 r12 = r11.j()     // Catch: java.lang.Throwable -> L79
            Re.o0 r12 = r12.f17997y     // Catch: java.lang.Throwable -> L79
            java.lang.String r13 = "Conditional property added"
            java.lang.String r1 = r0.f17866a     // Catch: java.lang.Throwable -> L79
            Re.f0 r2 = r2.f17603y     // Catch: java.lang.Throwable -> L79
            Re.i4 r3 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = r3.f17890b     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = r2.g(r3)     // Catch: java.lang.Throwable -> L79
            Re.i4 r0 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.a()     // Catch: java.lang.Throwable -> L79
            r12.d(r13, r1, r2, r0)     // Catch: java.lang.Throwable -> L79
            goto L182
        L161:
            Re.m0 r12 = r11.j()     // Catch: java.lang.Throwable -> L79
            Re.o0 r12 = r12.f17991f     // Catch: java.lang.Throwable -> L79
            java.lang.String r13 = "Too many conditional properties, ignoring"
            java.lang.String r1 = r0.f17866a     // Catch: java.lang.Throwable -> L79
            Re.n0 r1 = Re.C1947m0.m(r1)     // Catch: java.lang.Throwable -> L79
            Re.f0 r2 = r2.f17603y     // Catch: java.lang.Throwable -> L79
            Re.i4 r3 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = r3.f17890b     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = r2.g(r3)     // Catch: java.lang.Throwable -> L79
            Re.i4 r0 = r0.f17868c     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.a()     // Catch: java.lang.Throwable -> L79
            r12.d(r13, r1, r2, r0)     // Catch: java.lang.Throwable -> L79
        L182:
            Re.o r12 = r11.f17760c     // Catch: java.lang.Throwable -> L79
            t(r12)     // Catch: java.lang.Throwable -> L79
            r12.z0()     // Catch: java.lang.Throwable -> L79
            Re.o r11 = r11.f17760c
            t(r11)
            r11.x0()
            return
        L193:
            Re.o r11 = r11.f17760c
            t(r11)
            r11.x0()
            throw r12
    }

    public final void O(Re.G r10, Re.k4 r11) {
            r9 = this;
            java.lang.String r0 = r11.f17942a
            p283ne.C5538m.e(r0)
            Re.q0 r10 = Re.C1967q0.b(r10)
            Re.o4 r1 = r9.h0()
            Re.o r2 = r9.f17760c
            t(r2)
            java.lang.String r3 = r11.f17942a
            r2.g()
            r2.m()
            r4 = 0
            android.database.sqlite.SQLiteDatabase r0 = r2.p()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L81
            java.lang.String r5 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L81
            android.database.Cursor r5 = r0.rawQuery(r5, r6)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L81
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            if (r0 != 0) goto L45
            Re.m0 r0 = r2.j()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            java.lang.String r6 = "Default event parameters not found"
            r0.b(r6)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            r5.close()
            goto L93
        L3e:
            r0 = move-exception
            r9 = r0
            r4 = r5
            goto Lf8
        L43:
            r0 = move-exception
            goto L83
        L45:
            r0 = 0
            byte[] r0 = r5.getBlob(r0)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            com.google.android.gms.internal.measurement.J1$a r6 = com.google.android.gms.internal.measurement.J1.G()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43 java.io.IOException -> L69
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r6, r0)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43 java.io.IOException -> L69
            com.google.android.gms.internal.measurement.J1$a r0 = (com.google.android.gms.internal.measurement.J1.a) r0     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43 java.io.IOException -> L69
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43 java.io.IOException -> L69
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43 java.io.IOException -> L69
            r2.h()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            com.google.android.gms.internal.measurement.C3 r0 = r0.J()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            android.os.Bundle r4 = Re.j4.t(r0)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            r5.close()
            goto L93
        L69:
            r0 = move-exception
            Re.m0 r6 = r2.j()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            Re.o0 r6 = r6.f17991f     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            java.lang.String r7 = "Failed to retrieve default event parameters. appId"
            Re.n0 r8 = Re.C1947m0.m(r3)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            r6.c(r7, r8, r0)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L43
            r5.close()
            goto L93
        L7d:
            r0 = move-exception
            r9 = r0
            goto Lf8
        L81:
            r0 = move-exception
            r5 = r4
        L83:
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L3e
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L3e
            java.lang.String r6 = "Error selecting default event parameters"
            r2.a(r0, r6)     // Catch: java.lang.Throwable -> L3e
            if (r5 == 0) goto L93
            r5.close()
        L93:
            android.os.Bundle r0 = r10.f18067d
            r1.D(r0, r4)
            Re.o4 r0 = r9.h0()
            Re.j r1 = r9.Y()
            r1.getClass()
            Re.S<java.lang.Integer> r2 = Re.I.f17340W
            int r1 = r1.m(r3, r2)
            r2 = 100
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 25
            int r1 = java.lang.Math.max(r1, r2)
            r0.y(r10, r1)
            Re.G r10 = r10.a()
            java.lang.String r0 = "_cmp"
            java.lang.String r1 = r10.f17259a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf4
            Re.F r0 = r10.f17260b
            android.os.Bundle r1 = r0.f17241a
            java.lang.String r2 = "_cis"
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "referrer API v2"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto Lf4
            android.os.Bundle r0 = r0.f17241a
            java.lang.String r1 = "gclid"
            java.lang.String r5 = r0.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto Lf4
            Re.i4 r2 = new Re.i4
            java.lang.String r7 = "auto"
            java.lang.String r6 = "_lgclid"
            long r3 = r10.f17262d
            r2.<init>(r3, r5, r6, r7)
            r9.u(r2, r11)
        Lf4:
            r9.q(r10, r11)
            return
        Lf8:
            if (r4 == 0) goto Lfd
            r4.close()
        Lfd:
            throw r9
    }

    public final void P(Re.P r13) {
            r12 = this;
            Re.O0 r0 = r12.k()
            r0.g()
            java.lang.String r0 = r13.j()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L2c
            java.lang.String r0 = r13.d()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L2c
            java.lang.String r2 = r13.f()
            p283ne.C5538m.h(r2)
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r12
            r1.y(r2, r3, r4, r5, r6)
            return
        L2c:
            r1 = r12
            java.lang.String r12 = r13.f()
            p283ne.C5538m.h(r12)
            Re.m0 r0 = r1.j()
            java.lang.String r2 = "Fetching remote configuration"
            Re.o0 r0 = r0.f17987H
            r0.a(r12, r2)
            Re.G0 r0 = r1.f17756a
            t(r0)
            com.google.android.gms.internal.measurement.t1 r2 = r0.z(r12)
            t(r0)
            r0.g()
            F.a r3 = r0.f17272y
            java.lang.Object r3 = r3.get(r12)
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            if (r2 == 0) goto L8d
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L6a
            F.a r2 = new F.a
            r2.<init>()
            java.lang.String r5 = "If-Modified-Since"
            r2.put(r5, r3)
            goto L6b
        L6a:
            r2 = r4
        L6b:
            t(r0)
            r0.g()
            F.a r0 = r0.f17263H
            java.lang.Object r12 = r0.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto L8b
            if (r2 != 0) goto L86
            F.a r2 = new F.a
            r2.<init>()
        L86:
            java.lang.String r0 = "If-None-Match"
            r2.put(r0, r12)
        L8b:
            r10 = r2
            goto L8e
        L8d:
            r10 = r4
        L8e:
            r12 = 1
            r1.f17751V = r12
            Re.p0 r6 = r1.f17758b
            t(r6)
            E1.S r11 = new E1.S
            r11.<init>()
            r11.f3096a = r1
            r6.g()
            r6.m()
            android.net.Uri$Builder r12 = new android.net.Uri$Builder
            r12.<init>()
            java.lang.String r0 = r13.j()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto Lb6
            java.lang.String r0 = r13.d()
        Lb6:
            Re.S<java.lang.String> r1 = Re.I.f17363f
            java.lang.Object r1 = r1.a(r4)
            java.lang.String r1 = (java.lang.String) r1
            android.net.Uri$Builder r1 = r12.scheme(r1)
            Re.S<java.lang.String> r2 = Re.I.f17366g
            java.lang.Object r2 = r2.a(r4)
            java.lang.String r2 = (java.lang.String) r2
            android.net.Uri$Builder r1 = r1.encodedAuthority(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "config/app/"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.net.Uri$Builder r0 = r1.path(r0)
            java.lang.String r1 = "platform"
            java.lang.String r2 = "android"
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r2)
            java.lang.String r1 = "gmp_version"
            java.lang.String r2 = "118003"
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r2)
            java.lang.String r1 = "runtime_version"
            java.lang.String r2 = "0"
            r0.appendQueryParameter(r1, r2)
            android.net.Uri r12 = r12.build()
            java.lang.String r12 = r12.toString()
            java.net.URI r0 = new java.net.URI     // Catch: java.lang.Throwable -> L11a
            r0.<init>(r12)     // Catch: java.lang.Throwable -> L11a
            java.net.URL r8 = r0.toURL()     // Catch: java.lang.Throwable -> L11a
            Re.O0 r0 = r6.k()     // Catch: java.lang.Throwable -> L11a
            Re.t0 r5 = new Re.t0     // Catch: java.lang.Throwable -> L11a
            java.lang.String r7 = r13.f()     // Catch: java.lang.Throwable -> L11a
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L11a
            r0.p(r5)     // Catch: java.lang.Throwable -> L11a
            return
        L11a:
            Re.m0 r0 = r6.j()
            java.lang.String r13 = r13.f()
            Re.n0 r13 = Re.C1947m0.m(r13)
            Re.o0 r0 = r0.f17991f
            java.lang.String r1 = "Failed to parse config URL. Not fetching. appId"
            r0.c(r1, r13, r12)
            return
    }

    public final void Q(Re.P r12, com.google.android.gms.internal.measurement.O1.a r13) {
            r11 = this;
            Re.O0 r0 = r11.k()
            r0.g()
            r11.j0()
            com.google.android.gms.internal.measurement.E1$a r0 = com.google.android.gms.internal.measurement.E1.D()
            Re.R0 r1 = r12.f17527a
            Re.O0 r2 = r1.f17601k
            Re.R0.h(r2)
            r2.g()
            byte[] r2 = r12.f17515I
            if (r2 == 0) goto L37
            com.google.android.gms.internal.measurement.t3$b r2 = Re.j4.y(r0, r2)     // Catch: com.google.android.gms.internal.measurement.B3 -> L24
            com.google.android.gms.internal.measurement.E1$a r2 = (com.google.android.gms.internal.measurement.E1.a) r2     // Catch: com.google.android.gms.internal.measurement.B3 -> L24
            r0 = r2
            goto L37
        L24:
            Re.m0 r2 = r11.j()
            java.lang.String r3 = r12.f()
            Re.n0 r3 = Re.C1947m0.m(r3)
            Re.o0 r2 = r2.f17994j
            java.lang.String r4 = "Failed to parse locally stored ad campaign info. appId"
            r2.a(r3, r4)
        L37:
            java.util.List r2 = r13.v()
            java.util.Iterator r2 = r2.iterator()
        L3f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L185
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3
            java.lang.String r4 = r3.I()
            java.lang.String r5 = "_cmp"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L3f
            java.lang.String r4 = "gclid"
            java.io.Serializable r4 = Re.j4.R(r3, r4)
            java.lang.String r5 = ""
            if (r4 != 0) goto L62
            r4 = r5
        L62:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r6 = "gbraid"
            java.io.Serializable r6 = Re.j4.R(r3, r6)
            if (r6 != 0) goto L6d
            r6 = r5
        L6d:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = "gad_source"
            java.io.Serializable r7 = Re.j4.R(r3, r7)
            if (r7 != 0) goto L78
            goto L79
        L78:
            r5 = r7
        L79:
            java.lang.String r5 = (java.lang.String) r5
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto L87
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L3f
        L87:
            r7 = 0
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
            java.lang.String r10 = "click_timestamp"
            java.io.Serializable r10 = Re.j4.R(r3, r10)
            if (r10 != 0) goto L96
            goto L97
        L96:
            r9 = r10
        L97:
            java.lang.Long r9 = (java.lang.Long) r9
            long r9 = r9.longValue()
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 > 0) goto La5
            long r9 = r3.F()
        La5:
            java.lang.String r7 = "_cis"
            java.io.Serializable r3 = Re.j4.R(r3, r7)
            java.lang.String r7 = "referrer API v2"
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L11c
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            long r7 = r3.x()
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 <= 0) goto L3f
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto Ld0
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.L(r3)
            goto Lda
        Ld0:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.M(r3, r4)
        Lda:
            boolean r3 = r6.isEmpty()
            if (r3 == 0) goto Leb
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.I(r3)
            goto Lf5
        Leb:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.J(r3, r6)
        Lf5:
            boolean r3 = r5.isEmpty()
            if (r3 == 0) goto L106
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.F(r3)
            goto L110
        L106:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.G(r3, r5)
        L110:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.z(r3, r9)
            goto L3f
        L11c:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            long r7 = r3.t()
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 <= 0) goto L3f
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L139
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.B(r3)
            goto L143
        L139:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.C(r3, r4)
        L143:
            boolean r3 = r6.isEmpty()
            if (r3 == 0) goto L154
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.y(r3)
            goto L15e
        L154:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.A(r3, r6)
        L15e:
            boolean r3 = r5.isEmpty()
            if (r3 == 0) goto L16f
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.u(r3)
            goto L179
        L16f:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.w(r3, r5)
        L179:
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.E1 r3 = (com.google.android.gms.internal.measurement.E1) r3
            com.google.android.gms.internal.measurement.E1.v(r3, r9)
            goto L3f
        L185:
            com.google.android.gms.internal.measurement.t3 r2 = r0.i()
            com.google.android.gms.internal.measurement.E1 r2 = (com.google.android.gms.internal.measurement.E1) r2
            com.google.android.gms.internal.measurement.E1 r3 = com.google.android.gms.internal.measurement.E1.H()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1a5
            com.google.android.gms.internal.measurement.t3 r2 = r0.i()
            com.google.android.gms.internal.measurement.E1 r2 = (com.google.android.gms.internal.measurement.E1) r2
            r13.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r13.f53885b
            com.google.android.gms.internal.measurement.O1 r13 = (com.google.android.gms.internal.measurement.O1) r13
            com.google.android.gms.internal.measurement.O1.A(r13, r2)
        L1a5:
            com.google.android.gms.internal.measurement.t3 r13 = r0.i()
            com.google.android.gms.internal.measurement.E1 r13 = (com.google.android.gms.internal.measurement.E1) r13
            byte[] r13 = r13.j()
            Re.O0 r0 = r1.f17601k
            Re.R0.h(r0)
            r0.g()
            boolean r0 = r12.f17524R
            byte[] r1 = r12.f17515I
            r2 = 0
            if (r1 == r13) goto L1c0
            r1 = 1
            goto L1c1
        L1c0:
            r1 = r2
        L1c1:
            r0 = r0 | r1
            r12.f17524R = r0
            r12.f17515I = r13
            boolean r13 = r12.m()
            if (r13 == 0) goto L1d4
            Re.o r11 = r11.f17760c
            t(r11)
            r11.D(r12, r2)
        L1d4:
            return
    }

    public final boolean R(long r47, java.lang.String r49) {
            r46 = this;
            r1 = r46
            java.lang.String r2 = "1"
            java.lang.String r3 = "_ai"
            java.lang.String r4 = "purchase"
            java.lang.String r5 = "items"
            Re.o r0 = r1.a0()
            r0.v0()
            Re.c4$b r6 = new Re.c4$b     // Catch: java.lang.Throwable -> L81
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L81
            Re.o r7 = r1.a0()     // Catch: java.lang.Throwable -> L81
            long r8 = r1.f17761c0     // Catch: java.lang.Throwable -> L81
            r7.g()     // Catch: java.lang.Throwable -> L81
            r7.m()     // Catch: java.lang.Throwable -> L81
            r11 = 1
            r13 = -1
            r15 = 0
            android.database.sqlite.SQLiteDatabase r0 = r7.p()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L222
            boolean r16 = android.text.TextUtils.isEmpty(r49)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L222
            java.lang.String r17 = ""
            if (r16 == 0) goto L9b
            int r16 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r16 == 0) goto L4f
            r25 = r13
            java.lang.String r13 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            java.lang.String r14 = java.lang.String.valueOf(r47)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            java.lang.String[] r13 = new java.lang.String[]{r13, r14}     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            goto L59
        L45:
            r0 = move-exception
            r10 = 0
            goto L127a
        L49:
            r0 = move-exception
            r12 = r49
        L4c:
            r10 = 0
            goto L227
        L4f:
            r25 = r13
            java.lang.String r13 = java.lang.String.valueOf(r47)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            java.lang.String[] r13 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
        L59:
            if (r16 == 0) goto L5d
            java.lang.String r17 = "rowid <= ? and "
        L5d:
            r14 = r17
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            java.lang.String r12 = "select app_id, metadata_fingerprint from raw_events where "
            r10.<init>(r12)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            r10.append(r14)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            java.lang.String r12 = "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;"
            r10.append(r12)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            android.database.Cursor r10 = r0.rawQuery(r10, r13)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L49
            boolean r12 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L96
            if (r12 != 0) goto L84
            r10.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        L81:
            r0 = move-exception
            goto L1280
        L84:
            java.lang.String r12 = r10.getString(r15)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L96
            java.lang.String r13 = r10.getString(r11)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r10.close()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            goto Lea
        L90:
            r0 = move-exception
            goto L127a
        L93:
            r0 = move-exception
            goto L227
        L96:
            r0 = move-exception
            r12 = r49
            goto L227
        L9b:
            r25 = r13
            int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r10 == 0) goto Lb3
            java.lang.String r12 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Laf
            r13 = r49
            java.lang.String[] r12 = new java.lang.String[]{r13, r12}     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            goto Lb9
        Lac:
            r0 = move-exception
        Lad:
            r12 = r13
            goto L4c
        Laf:
            r0 = move-exception
        Lb0:
            r13 = r49
            goto Lad
        Lb3:
            r13 = r49
            java.lang.String[] r12 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
        Lb9:
            if (r10 == 0) goto Lbd
            java.lang.String r17 = " and rowid <= ?"
        Lbd:
            r10 = r17
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            java.lang.String r11 = "select metadata_fingerprint from raw_events where app_id = ?"
            r14.<init>(r11)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            r14.append(r10)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            java.lang.String r10 = " order by rowid limit 1;"
            r14.append(r10)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            java.lang.String r10 = r14.toString()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            android.database.Cursor r10 = r0.rawQuery(r10, r12)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> Lac
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L21f
            if (r11 != 0) goto Le1
            r10.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        Le1:
            java.lang.String r11 = r10.getString(r15)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L21f
            r10.close()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L21f
            r12 = r13
            r13 = r11
        Lea:
            java.lang.String r17 = "raw_events_metadata"
            java.lang.String r11 = "metadata"
            java.lang.String[] r18 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String r19 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String[] r20 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String r23 = "rowid"
            java.lang.String r24 = "2"
            r21 = 0
            r22 = 0
            r16 = r0
            android.database.Cursor r10 = r16.query(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            if (r0 != 0) goto L122
            Re.m0 r0 = r7.j()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            Re.o0 r0 = r0.s()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String r8 = "Raw event metadata record is missing. appId"
            Re.n0 r9 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r0.a(r9, r8)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r10.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        L122:
            byte[] r0 = r10.getBlob(r15)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            com.google.android.gms.internal.measurement.O1$a r11 = com.google.android.gms.internal.measurement.O1.p2()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93 java.io.IOException -> L209
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r11, r0)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93 java.io.IOException -> L209
            com.google.android.gms.internal.measurement.O1$a r0 = (com.google.android.gms.internal.measurement.O1.a) r0     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93 java.io.IOException -> L209
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93 java.io.IOException -> L209
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93 java.io.IOException -> L209
            boolean r11 = r10.moveToNext()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            if (r11 == 0) goto L14d
            Re.m0 r11 = r7.j()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            Re.o0 r11 = r11.u()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String r14 = "Get multiple raw event metadata records, expected one. appId"
            Re.n0 r15 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r11.a(r15, r14)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
        L14d:
            r10.close()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r6.a(r0)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            int r0 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r0 == 0) goto L166
            java.lang.String r0 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?"
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String[] r8 = new java.lang.String[]{r12, r13, r8}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
        L161:
            r19 = r0
            r20 = r8
            goto L16d
        L166:
            java.lang.String r0 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String[] r8 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            goto L161
        L16d:
            java.lang.String r17 = "raw_events"
            java.lang.String r0 = "rowid"
            java.lang.String r8 = "name"
            java.lang.String r9 = "timestamp"
            java.lang.String r11 = "data"
            java.lang.String[] r18 = new java.lang.String[]{r0, r8, r9, r11}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String r23 = "rowid"
            r21 = 0
            r22 = 0
            r24 = 0
            android.database.Cursor r8 = r16.query(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            boolean r0 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            if (r0 != 0) goto L1ab
            Re.m0 r0 = r7.j()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            Re.o0 r0 = r0.u()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            java.lang.String r9 = "Raw event data disappeared while in transaction. appId"
            Re.n0 r10 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r0.a(r10, r9)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r8.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        L1a3:
            r0 = move-exception
            r10 = r8
            goto L127a
        L1a7:
            r0 = move-exception
            r10 = r8
            goto L227
        L1ab:
            r9 = 0
            long r10 = r8.getLong(r9)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r9 = 3
            byte[] r0 = r8.getBlob(r9)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.J1$a r9 = com.google.android.gms.internal.measurement.J1.G()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7 java.io.IOException -> L1ed
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r9, r0)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7 java.io.IOException -> L1ed
            com.google.android.gms.internal.measurement.J1$a r0 = (com.google.android.gms.internal.measurement.J1.a) r0     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7 java.io.IOException -> L1ed
            r9 = 1
            java.lang.String r13 = r8.getString(r9)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r0.k()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r0.f53885b     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.J1 r9 = (com.google.android.gms.internal.measurement.J1) r9     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.J1.B(r9, r13)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r9 = 2
            long r13 = r8.getLong(r9)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r0.k()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r0.f53885b     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.J1 r9 = (com.google.android.gms.internal.measurement.J1) r9     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.J1.D(r13, r9)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            boolean r0 = r6.b(r10, r0)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            if (r0 != 0) goto L1ff
            r8.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        L1ed:
            r0 = move-exception
            Re.m0 r9 = r7.j()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            Re.o0 r9 = r9.s()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            java.lang.String r10 = "Data loss. Failed to merge raw event. appId"
            Re.n0 r11 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            r9.c(r10, r11, r0)     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
        L1ff:
            boolean r0 = r8.moveToNext()     // Catch: java.lang.Throwable -> L1a3 android.database.sqlite.SQLiteException -> L1a7
            if (r0 != 0) goto L1ab
            r8.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        L209:
            r0 = move-exception
            Re.m0 r8 = r7.j()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            Re.o0 r8 = r8.s()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            java.lang.String r9 = "Data loss. Failed to merge raw event metadata. appId"
            Re.n0 r11 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r8.c(r9, r11, r0)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L93
            r10.close()     // Catch: java.lang.Throwable -> L81
            goto L23d
        L21f:
            r0 = move-exception
            r12 = r13
            goto L227
        L222:
            r0 = move-exception
            r25 = r13
            goto Lb0
        L227:
            Re.m0 r7 = r7.j()     // Catch: java.lang.Throwable -> L90
            Re.o0 r7 = r7.s()     // Catch: java.lang.Throwable -> L90
            java.lang.String r8 = "Data loss. Error selecting raw event. appId"
            Re.n0 r9 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L90
            r7.c(r8, r9, r0)     // Catch: java.lang.Throwable -> L90
            if (r10 == 0) goto L23d
            r10.close()     // Catch: java.lang.Throwable -> L81
        L23d:
            java.util.ArrayList r0 = r6.f17784c     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L1269
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L249
            goto L1269
        L249:
            com.google.android.gms.internal.measurement.O1 r0 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r0 = r0.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1$a r0 = (com.google.android.gms.internal.measurement.O1.a) r0     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.o1(r7)     // Catch: java.lang.Throwable -> L81
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = -1
            r15 = -1
        L263:
            java.util.ArrayList r7 = r6.f17784c     // Catch: java.lang.Throwable -> L81
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L81
            r48 = r8
            java.lang.String r8 = "_et"
            r49 = r10
            java.lang.String r10 = "_fr"
            r16 = r11
            java.lang.String r11 = "_e"
            r17 = r13
            java.lang.String r13 = "_c"
            r19 = r8
            r18 = r9
            if (r12 >= r7) goto L8e7
            java.util.ArrayList r7 = r6.f17784c     // Catch: java.lang.Throwable -> L81
            java.lang.Object r7 = r7.get(r12)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r7 = (com.google.android.gms.internal.measurement.J1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r7 = r7.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1$a r7 = (com.google.android.gms.internal.measurement.J1.a) r7     // Catch: java.lang.Throwable -> L81
            Re.G0 r8 = r1.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = r9.J()     // Catch: java.lang.Throwable -> L81
            r22 = r12
            java.lang.String r12 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r8 = r8.C(r9, r12)     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = "_err"
            Re.R0 r12 = r1.f17778x
            if (r8 == 0) goto L330
            Re.m0 r8 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r8 = r8.u()     // Catch: java.lang.Throwable -> L81
            java.lang.String r10 = "Dropping blocked raw event. appId"
            com.google.android.gms.internal.measurement.O1 r11 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r11.J()     // Catch: java.lang.Throwable -> L81
            Re.n0 r11 = Re.C1947m0.m(r11)     // Catch: java.lang.Throwable -> L81
            Re.f0 r12 = r12.q()     // Catch: java.lang.Throwable -> L81
            java.lang.String r13 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r12.c(r13)     // Catch: java.lang.Throwable -> L81
            r8.c(r10, r11, r12)     // Catch: java.lang.Throwable -> L81
            Re.G0 r8 = r1.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r10 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r10 = r10.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = "measurement.upload.blacklist_internal"
            java.lang.String r8 = r8.c(r10, r11)     // Catch: java.lang.Throwable -> L81
            boolean r8 = r2.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 != 0) goto L31b
            Re.G0 r8 = r1.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r10 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r10 = r10.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = "measurement.upload.blacklist_public"
            java.lang.String r8 = r8.c(r10, r11)     // Catch: java.lang.Throwable -> L81
            boolean r8 = r2.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L2f7
            goto L31b
        L2f7:
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r8 = r9.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 != 0) goto L31b
            r1.h0()     // Catch: java.lang.Throwable -> L81
            K2.K r8 = r1.f17777l0     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r30 = r9.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r32 = "_ev"
            java.lang.String r33 = r7.r()     // Catch: java.lang.Throwable -> L81
            r34 = 0
            r31 = 11
            r29 = r8
            Re.o4.A(r29, r30, r31, r32, r33, r34)     // Catch: java.lang.Throwable -> L81
        L31b:
            r23 = r2
            r31 = r3
            r32 = r4
            r12 = r5
            r13 = r17
            r4 = r22
        L326:
            r8 = r48
            r10 = r49
            r11 = r16
            r9 = r18
            goto L8db
        L330:
            com.google.android.gms.internal.measurement.H4.a()     // Catch: java.lang.Throwable -> L81
            Re.j r8 = r1.Y()     // Catch: java.lang.Throwable -> L81
            r23 = r2
            Re.S<java.lang.Boolean> r2 = Re.I.f17365f1     // Catch: java.lang.Throwable -> L81
            r24 = r12
            r12 = 0
            boolean r2 = r8.r(r12, r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L361
            java.lang.String r2 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r8 = r2.equals(r4)     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = "ecommerce_purchase"
            r29 = r8
            java.lang.String r8 = "_iap"
            if (r29 != 0) goto L364
            boolean r29 = r2.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r29 != 0) goto L364
            boolean r2 = r2.equals(r12)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L361
            goto L364
        L361:
            r29 = r5
            goto L39c
        L364:
            com.google.android.gms.internal.measurement.L1$a r2 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r29 = r5
            java.lang.String r5 = "_cbs"
            r2.n(r5)     // Catch: java.lang.Throwable -> L81
            if (r16 != 0) goto L38c
            com.google.android.gms.internal.measurement.O1 r5 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.J()     // Catch: java.lang.Throwable -> L81
            boolean r16 = r1.G(r5, r4)     // Catch: java.lang.Throwable -> L81
            if (r16 == 0) goto L38c
            boolean r8 = r1.G(r5, r8)     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L38c
            boolean r5 = r1.G(r5, r12)     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L38c
            java.lang.String r5 = "new_buyer"
            goto L38e
        L38c:
            java.lang.String r5 = "returning_buyer"
        L38e:
            r2.o(r5)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r2 = r2.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2     // Catch: java.lang.Throwable -> L81
            r7.n(r2)     // Catch: java.lang.Throwable -> L81
            r16 = 1
        L39c:
            java.lang.String r2 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.String[] r5 = Re.D1.f17222d     // Catch: java.lang.Throwable -> L81
            java.lang.String[] r8 = Re.D1.f17220b     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = P0.o.q(r3, r5, r8)     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.equals(r5)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L417
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.B(r2, r3)     // Catch: java.lang.Throwable -> L81
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.t()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "Renaming ad_impression to _ai"
            r2.b(r5)     // Catch: java.lang.Throwable -> L81
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            r5 = 5
            boolean r2 = r2.q(r5)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L417
            r2 = 0
        L3d1:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r5 = (com.google.android.gms.internal.measurement.J1) r5     // Catch: java.lang.Throwable -> L81
            int r5 = r5.C()     // Catch: java.lang.Throwable -> L81
            if (r2 >= r5) goto L417
            java.lang.String r5 = "ad_platform"
            com.google.android.gms.internal.measurement.L1 r8 = r7.p(r2)     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L414
            com.google.android.gms.internal.measurement.L1 r5 = r7.p(r2)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.K()     // Catch: java.lang.Throwable -> L81
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r5 != 0) goto L414
            java.lang.String r5 = "admob"
            com.google.android.gms.internal.measurement.L1 r8 = r7.p(r2)     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.K()     // Catch: java.lang.Throwable -> L81
            boolean r5 = r5.equalsIgnoreCase(r8)     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L414
            Re.m0 r5 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r5 = r5.l     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = "AdMob ad impression logged from app. Potentially duplicative."
            r5.b(r8)     // Catch: java.lang.Throwable -> L81
        L414:
            int r2 = r2 + 1
            goto L3d1
        L417:
            Re.G0 r2 = r1.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r5 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.B(r5, r8)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L452
            r1.g0()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r7.r()     // Catch: java.lang.Throwable -> L81
            p283ne.C5538m.e(r5)     // Catch: java.lang.Throwable -> L81
            int r8 = r5.hashCode()     // Catch: java.lang.Throwable -> L81
            r12 = 95027(0x17333, float:1.33161E-40)
            if (r8 == r12) goto L43f
            goto L448
        L43f:
            java.lang.String r8 = "_ui"
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L448
            goto L452
        L448:
            r30 = r2
            r31 = r3
            r32 = r4
        L44e:
            r9 = r18
            goto L635
        L452:
            r30 = r2
            r5 = 0
            r8 = 0
            r12 = 0
        L457:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            int r2 = r2.C()     // Catch: java.lang.Throwable -> L81
            r31 = r3
            java.lang.String r3 = "_r"
            if (r12 >= r2) goto L4cd
            com.google.android.gms.internal.measurement.L1 r2 = r7.p(r12)     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.J()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r13.equals(r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L496
            com.google.android.gms.internal.measurement.L1 r2 = r7.p(r12)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r2 = r2.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r2 = (com.google.android.gms.internal.measurement.L1.a) r2     // Catch: java.lang.Throwable -> L81
            r32 = r4
            r3 = 1
            r2.m(r3)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r2 = r2.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2     // Catch: java.lang.Throwable -> L81
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.y(r3, r12, r2)     // Catch: java.lang.Throwable -> L81
            r5 = 1
            goto L4c6
        L496:
            r32 = r4
            com.google.android.gms.internal.measurement.L1 r2 = r7.p(r12)     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.J()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r3.equals(r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L4c6
            com.google.android.gms.internal.measurement.L1 r2 = r7.p(r12)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r2 = r2.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r2 = (com.google.android.gms.internal.measurement.L1.a) r2     // Catch: java.lang.Throwable -> L81
            r3 = 1
            r2.m(r3)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r2 = r2.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2     // Catch: java.lang.Throwable -> L81
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.y(r3, r12, r2)     // Catch: java.lang.Throwable -> L81
            r8 = 1
        L4c6:
            int r12 = r12 + 1
            r3 = r31
            r4 = r32
            goto L457
        L4cd:
            r32 = r4
            if (r5 != 0) goto L4fb
            if (r30 == 0) goto L4fb
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.t()     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = "Marking event as conversion"
            Re.f0 r5 = r24.q()     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.c(r12)     // Catch: java.lang.Throwable -> L81
            r2.a(r5, r4)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r2 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r2.n(r13)     // Catch: java.lang.Throwable -> L81
            r4 = 1
            r2.m(r4)     // Catch: java.lang.Throwable -> L81
            r7.m(r2)     // Catch: java.lang.Throwable -> L81
        L4fb:
            if (r8 != 0) goto L525
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.t()     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = "Marking event as real-time"
            Re.f0 r5 = r24.q()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.c(r8)     // Catch: java.lang.Throwable -> L81
            r2.a(r5, r4)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r2 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r2.n(r3)     // Catch: java.lang.Throwable -> L81
            r4 = 1
            r2.m(r4)     // Catch: java.lang.Throwable -> L81
            r7.m(r2)     // Catch: java.lang.Throwable -> L81
        L525:
            Re.o r33 = r1.a0()     // Catch: java.lang.Throwable -> L81
            long r34 = r1.l0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r36 = r2.J()     // Catch: java.lang.Throwable -> L81
            r37 = 0
            r38 = 1
            r39 = 0
            r40 = 0
            Re.s r2 = r33.w(r34, r36, r37, r38, r39, r40)     // Catch: java.lang.Throwable -> L81
            long r4 = r2.f18098e     // Catch: java.lang.Throwable -> L81
            Re.j r2 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            r2.getClass()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Integer> r12 = Re.I.f17392p     // Catch: java.lang.Throwable -> L81
            int r2 = r2.m(r8, r12)     // Catch: java.lang.Throwable -> L81
            r20 = r4
            long r4 = (long) r2     // Catch: java.lang.Throwable -> L81
            int r2 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r2 <= 0) goto L55f
            w(r7, r3)     // Catch: java.lang.Throwable -> L81
            goto L561
        L55f:
            r18 = 1
        L561:
            java.lang.String r2 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r2 = Re.o4.o0(r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L44e
            if (r30 == 0) goto L44e
            Re.o r33 = r1.a0()     // Catch: java.lang.Throwable -> L81
            long r34 = r1.l0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r36 = r2.J()     // Catch: java.lang.Throwable -> L81
            r37 = 1
            r38 = 0
            r39 = 0
            r40 = 0
            Re.s r2 = r33.w(r34, r36, r37, r38, r39, r40)     // Catch: java.lang.Throwable -> L81
            long r2 = r2.f18096c     // Catch: java.lang.Throwable -> L81
            Re.j r4 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r5 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.J()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Integer> r8 = Re.I.f17389o     // Catch: java.lang.Throwable -> L81
            int r4 = r4.m(r5, r8)     // Catch: java.lang.Throwable -> L81
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L81
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L44e
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.u()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Too many conversions. Not logging as conversion. appId"
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L81
            r2.a(r4, r3)     // Catch: java.lang.Throwable -> L81
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = 0
        L5b9:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r8 = (com.google.android.gms.internal.measurement.J1) r8     // Catch: java.lang.Throwable -> L81
            int r8 = r8.C()     // Catch: java.lang.Throwable -> L81
            if (r5 >= r8) goto L5e8
            com.google.android.gms.internal.measurement.L1 r8 = r7.p(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r8.J()     // Catch: java.lang.Throwable -> L81
            boolean r12 = r13.equals(r12)     // Catch: java.lang.Throwable -> L81
            if (r12 == 0) goto L5da
            com.google.android.gms.internal.measurement.t3$b r2 = r8.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r2 = (com.google.android.gms.internal.measurement.L1.a) r2     // Catch: java.lang.Throwable -> L81
            r3 = r2
            r2 = r5
            goto L5e5
        L5da:
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            boolean r8 = r9.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L5e5
            r4 = 1
        L5e5:
            int r5 = r5 + 1
            goto L5b9
        L5e8:
            if (r4 == 0) goto L5f8
            if (r3 == 0) goto L5f8
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.v(r2, r3)     // Catch: java.lang.Throwable -> L81
            goto L44e
        L5f8:
            if (r3 == 0) goto L61c
            java.lang.Object r3 = r3.clone()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r3 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r3     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r3 = (com.google.android.gms.internal.measurement.L1.a) r3     // Catch: java.lang.Throwable -> L81
            r3.n(r9)     // Catch: java.lang.Throwable -> L81
            r4 = 10
            r3.m(r4)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r3 = r3.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r4 = (com.google.android.gms.internal.measurement.J1) r4     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.y(r4, r2, r3)     // Catch: java.lang.Throwable -> L81
            goto L44e
        L61c:
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.s()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Did not find conversion parameter. appId"
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L81
            r2.a(r4, r3)     // Catch: java.lang.Throwable -> L81
            goto L44e
        L635:
            if (r30 == 0) goto L6fe
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L81
            java.util.List r3 = r7.s()     // Catch: java.lang.Throwable -> L81
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L81
            r3 = 0
            r4 = -1
            r5 = -1
        L643:
            int r8 = r2.size()     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = "currency"
            r18 = r9
            java.lang.String r9 = "value"
            if (r3 >= r8) goto L677
            java.lang.Object r8 = r2.get(r3)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r8 = (com.google.android.gms.internal.measurement.L1) r8     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            boolean r8 = r9.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L661
            r4 = r3
            goto L672
        L661:
            java.lang.Object r8 = r2.get(r3)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r8 = (com.google.android.gms.internal.measurement.L1) r8     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            boolean r8 = r12.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L672
            r5 = r3
        L672:
            int r3 = r3 + 1
            r9 = r18
            goto L643
        L677:
            r3 = -1
            if (r4 == r3) goto L6b0
            java.lang.Object r3 = r2.get(r4)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            boolean r3 = r3.O()     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L6b2
            java.lang.Object r3 = r2.get(r4)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            boolean r3 = r3.M()     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L6b2
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.l     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Value must be specified with a numeric type."
            r2.b(r3)     // Catch: java.lang.Throwable -> L81
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.v(r4, r2)     // Catch: java.lang.Throwable -> L81
            w(r7, r13)     // Catch: java.lang.Throwable -> L81
            r2 = 18
            v(r7, r2, r9)     // Catch: java.lang.Throwable -> L81
        L6af:
            r3 = -1
        L6b0:
            r9 = 3
            goto L701
        L6b2:
            r3 = -1
            if (r5 != r3) goto L6b7
            r9 = 3
            goto L6da
        L6b7:
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.K()     // Catch: java.lang.Throwable -> L81
            int r5 = r2.length()     // Catch: java.lang.Throwable -> L81
            r9 = 3
            if (r5 == r9) goto L6c9
            goto L6da
        L6c9:
            r5 = 0
        L6ca:
            int r8 = r2.length()     // Catch: java.lang.Throwable -> L81
            if (r5 >= r8) goto L701
            int r8 = r2.codePointAt(r5)     // Catch: java.lang.Throwable -> L81
            boolean r20 = java.lang.Character.isLetter(r8)     // Catch: java.lang.Throwable -> L81
            if (r20 != 0) goto L6f8
        L6da:
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.l     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter."
            r2.b(r5)     // Catch: java.lang.Throwable -> L81
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.v(r4, r2)     // Catch: java.lang.Throwable -> L81
            w(r7, r13)     // Catch: java.lang.Throwable -> L81
            r2 = 19
            v(r7, r2, r12)     // Catch: java.lang.Throwable -> L81
            goto L701
        L6f8:
            int r8 = java.lang.Character.charCount(r8)     // Catch: java.lang.Throwable -> L81
            int r5 = r5 + r8
            goto L6ca
        L6fe:
            r18 = r9
            goto L6af
        L701:
            java.lang.String r2 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r11.equals(r2)     // Catch: java.lang.Throwable -> L81
            r4 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L749
            r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r2 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r2 = Re.j4.x(r2, r10)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L791
            if (r49 == 0) goto L743
            long r10 = r49.q()     // Catch: java.lang.Throwable -> L81
            long r12 = r7.q()     // Catch: java.lang.Throwable -> L81
            long r10 = r10 - r12
            long r10 = java.lang.Math.abs(r10)     // Catch: java.lang.Throwable -> L81
            int r2 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r2 > 0) goto L743
            java.lang.Object r2 = r49.clone()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1$a r2 = (com.google.android.gms.internal.measurement.J1.a) r2     // Catch: java.lang.Throwable -> L81
            boolean r4 = r1.D(r7, r2)     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L743
            r0.m(r15, r2)     // Catch: java.lang.Throwable -> L81
        L740:
            r2 = 0
            r4 = 0
            goto L795
        L743:
            r4 = r49
            r2 = r7
            r14 = r17
            goto L795
        L749:
            java.lang.String r2 = "_vs"
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.equals(r8)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L791
            r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r2 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            r8 = r19
            com.google.android.gms.internal.measurement.L1 r2 = Re.j4.x(r2, r8)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L791
            if (r48 == 0) goto L78b
            long r10 = r48.q()     // Catch: java.lang.Throwable -> L81
            long r12 = r7.q()     // Catch: java.lang.Throwable -> L81
            long r10 = r10 - r12
            long r10 = java.lang.Math.abs(r10)     // Catch: java.lang.Throwable -> L81
            int r2 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r2 > 0) goto L78b
            java.lang.Object r2 = r48.clone()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1$a r2 = (com.google.android.gms.internal.measurement.J1.a) r2     // Catch: java.lang.Throwable -> L81
            boolean r4 = r1.D(r2, r7)     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L78b
            r0.m(r14, r2)     // Catch: java.lang.Throwable -> L81
            goto L740
        L78b:
            r2 = r48
            r4 = r7
            r15 = r17
            goto L795
        L791:
            r2 = r48
            r4 = r49
        L795:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r5 = (com.google.android.gms.internal.measurement.J1) r5     // Catch: java.lang.Throwable -> L81
            int r5 = r5.C()     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L8c1
            r1.g0()     // Catch: java.lang.Throwable -> L81
            java.util.List r5 = r7.s()     // Catch: java.lang.Throwable -> L81
            android.os.Bundle r5 = Re.j4.t(r5)     // Catch: java.lang.Throwable -> L81
            r8 = 0
        L7ab:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r10 = (com.google.android.gms.internal.measurement.J1) r10     // Catch: java.lang.Throwable -> L81
            int r10 = r10.C()     // Catch: java.lang.Throwable -> L81
            if (r8 >= r10) goto L867
            com.google.android.gms.internal.measurement.L1 r10 = r7.p(r8)     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r10.J()     // Catch: java.lang.Throwable -> L81
            r12 = r29
            boolean r11 = r11.equals(r12)     // Catch: java.lang.Throwable -> L81
            if (r11 == 0) goto L83a
            java.util.List r11 = r10.L()     // Catch: java.lang.Throwable -> L81
            boolean r11 = r11.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r11 != 0) goto L83a
            com.google.android.gms.internal.measurement.O1 r11 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r11.J()     // Catch: java.lang.Throwable -> L81
            java.util.List r10 = r10.L()     // Catch: java.lang.Throwable -> L81
            int r13 = r10.size()     // Catch: java.lang.Throwable -> L81
            android.os.Bundle[] r13 = new android.os.Bundle[r13]     // Catch: java.lang.Throwable -> L81
            r3 = 0
        L7e0:
            int r9 = r10.size()     // Catch: java.lang.Throwable -> L81
            if (r3 >= r9) goto L832
            java.lang.Object r9 = r10.get(r3)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r9 = (com.google.android.gms.internal.measurement.L1) r9     // Catch: java.lang.Throwable -> L81
            r1.g0()     // Catch: java.lang.Throwable -> L81
            java.util.List r19 = r9.L()     // Catch: java.lang.Throwable -> L81
            r48 = r2
            android.os.Bundle r2 = Re.j4.t(r19)     // Catch: java.lang.Throwable -> L81
            java.util.List r9 = r9.L()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L81
        L801:
            boolean r19 = r9.hasNext()     // Catch: java.lang.Throwable -> L81
            if (r19 == 0) goto L825
            java.lang.Object r19 = r9.next()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r19 = (com.google.android.gms.internal.measurement.L1) r19     // Catch: java.lang.Throwable -> L81
            r20 = r3
            java.lang.String r3 = r7.r()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r19 = r19.p()     // Catch: java.lang.Throwable -> L81
            r49 = r4
            r4 = r19
            com.google.android.gms.internal.measurement.L1$a r4 = (com.google.android.gms.internal.measurement.L1.a) r4     // Catch: java.lang.Throwable -> L81
            r1.A(r3, r4, r2, r11)     // Catch: java.lang.Throwable -> L81
            r4 = r49
            r3 = r20
            goto L801
        L825:
            r20 = r3
            r49 = r4
            r13[r20] = r2     // Catch: java.lang.Throwable -> L81
            int r3 = r20 + 1
            r2 = r48
            r4 = r49
            goto L7e0
        L832:
            r48 = r2
            r49 = r4
            r5.putParcelableArray(r12, r13)     // Catch: java.lang.Throwable -> L81
            goto L85b
        L83a:
            r48 = r2
            r49 = r4
            java.lang.String r2 = r10.J()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.equals(r12)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L85b
            java.lang.String r2 = r7.r()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r3 = r10.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r3 = (com.google.android.gms.internal.measurement.L1.a) r3     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            r1.A(r2, r3, r5, r4)     // Catch: java.lang.Throwable -> L81
        L85b:
            int r8 = r8 + 1
            r2 = r48
            r4 = r49
            r29 = r12
            r3 = -1
            r9 = 3
            goto L7ab
        L867:
            r48 = r2
            r49 = r4
            r12 = r29
            r7.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r7.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1.x(r2)     // Catch: java.lang.Throwable -> L81
            Re.j4 r2 = r1.g0()     // Catch: java.lang.Throwable -> L81
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L81
            r3.<init>()     // Catch: java.lang.Throwable -> L81
            java.util.Set r4 = r5.keySet()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L81
        L888:
            boolean r8 = r4.hasNext()     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L8ae
            java.lang.Object r8 = r4.next()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r9 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r9.n(r8)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r8 = r5.get(r8)     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto L888
            r2.J(r9, r8)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r8 = r9.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r8 = (com.google.android.gms.internal.measurement.L1) r8     // Catch: java.lang.Throwable -> L81
            r3.add(r8)     // Catch: java.lang.Throwable -> L81
            goto L888
        L8ae:
            int r2 = r3.size()     // Catch: java.lang.Throwable -> L81
            r4 = 0
        L8b3:
            if (r4 >= r2) goto L8c7
            java.lang.Object r5 = r3.get(r4)     // Catch: java.lang.Throwable -> L81
            int r4 = r4 + 1
            com.google.android.gms.internal.measurement.L1 r5 = (com.google.android.gms.internal.measurement.L1) r5     // Catch: java.lang.Throwable -> L81
            r7.n(r5)     // Catch: java.lang.Throwable -> L81
            goto L8b3
        L8c1:
            r48 = r2
            r49 = r4
            r12 = r29
        L8c7:
            java.util.ArrayList r2 = r6.f17784c     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r3 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3     // Catch: java.lang.Throwable -> L81
            r4 = r22
            r2.set(r4, r3)     // Catch: java.lang.Throwable -> L81
            int r13 = r17 + 1
            r0.p(r7)     // Catch: java.lang.Throwable -> L81
            goto L326
        L8db:
            int r2 = r4 + 1
            r5 = r12
            r3 = r31
            r4 = r32
            r12 = r2
            r2 = r23
            goto L263
        L8e7:
            r8 = r19
            r2 = 0
            r14 = r2
            r4 = r17
            r5 = 0
        L8ef:
            if (r5 >= r4) goto L943
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r7 = r7.u(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = r7.I()     // Catch: java.lang.Throwable -> L81
            boolean r9 = r11.equals(r9)     // Catch: java.lang.Throwable -> L81
            if (r9 == 0) goto L916
            r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r9 = Re.j4.x(r7, r10)     // Catch: java.lang.Throwable -> L81
            if (r9 == 0) goto L916
            r0.w(r5)     // Catch: java.lang.Throwable -> L81
            int r4 = r4 + (-1)
            int r5 = r5 + (-1)
        L913:
            r27 = 1
            goto L940
        L916:
            r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r7 = Re.j4.x(r7, r8)     // Catch: java.lang.Throwable -> L81
            if (r7 == 0) goto L913
            boolean r9 = r7.O()     // Catch: java.lang.Throwable -> L81
            if (r9 == 0) goto L92e
            long r16 = r7.F()     // Catch: java.lang.Throwable -> L81
            java.lang.Long r7 = java.lang.Long.valueOf(r16)     // Catch: java.lang.Throwable -> L81
            goto L92f
        L92e:
            r7 = 0
        L92f:
            if (r7 == 0) goto L913
            long r16 = r7.longValue()     // Catch: java.lang.Throwable -> L81
            int r9 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r9 <= 0) goto L913
            long r16 = r7.longValue()     // Catch: java.lang.Throwable -> L81
            long r14 = r14 + r16
            goto L913
        L940:
            int r5 = r5 + 1
            goto L8ef
        L943:
            r9 = 0
            r1.x(r0, r14, r9)     // Catch: java.lang.Throwable -> L81
            java.util.List r4 = r0.v()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L81
        L94f:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = "_se"
            if (r5 == 0) goto L974
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r5 = (com.google.android.gms.internal.measurement.J1) r5     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = "_s"
            java.lang.String r5 = r5.I()     // Catch: java.lang.Throwable -> L81
            boolean r5 = r8.equals(r5)     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L94f
            Re.o r4 = r1.a0()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r0.f0()     // Catch: java.lang.Throwable -> L81
            r4.o0(r5, r7)     // Catch: java.lang.Throwable -> L81
        L974:
            java.lang.String r4 = "_sid"
            int r4 = Re.j4.p(r0, r4)     // Catch: java.lang.Throwable -> L81
            if (r4 < 0) goto L981
            r9 = 1
            r1.x(r0, r14, r9)     // Catch: java.lang.Throwable -> L81
            goto L9a8
        L981:
            int r4 = Re.j4.p(r0, r7)     // Catch: java.lang.Throwable -> L81
            if (r4 < 0) goto L9a8
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r5 = (com.google.android.gms.internal.measurement.O1) r5     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.l0(r5, r4)     // Catch: java.lang.Throwable -> L81
            Re.m0 r4 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r4 = r4.s()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "Session engagement user property is in the bundle without session ID. appId"
            com.google.android.gms.internal.measurement.O1 r7 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.J()     // Catch: java.lang.Throwable -> L81
            Re.n0 r7 = Re.C1947m0.m(r7)     // Catch: java.lang.Throwable -> L81
            r4.a(r7, r5)     // Catch: java.lang.Throwable -> L81
        L9a8:
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.O0 r5 = r1.k()     // Catch: java.lang.Throwable -> L81
            r5.g()     // Catch: java.lang.Throwable -> L81
            r1.j0()     // Catch: java.lang.Throwable -> L81
            Re.o r5 = r1.a0()     // Catch: java.lang.Throwable -> L81
            Re.P r5 = r5.h0(r4)     // Catch: java.lang.Throwable -> L81
            if (r5 != 0) goto L9d4
            Re.m0 r5 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r5 = r5.s()     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = "Cannot fix consent fields without appInfo. appId"
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L81
            r5.a(r4, r7)     // Catch: java.lang.Throwable -> L81
            goto L9d7
        L9d4:
            r1.s(r5, r0)     // Catch: java.lang.Throwable -> L81
        L9d7:
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.O0 r5 = r1.k()     // Catch: java.lang.Throwable -> L81
            r5.g()     // Catch: java.lang.Throwable -> L81
            r1.j0()     // Catch: java.lang.Throwable -> L81
            Re.o r5 = r1.a0()     // Catch: java.lang.Throwable -> L81
            Re.P r5 = r5.h0(r4)     // Catch: java.lang.Throwable -> L81
            if (r5 != 0) goto La03
            Re.m0 r5 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r5 = r5.u()     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = "Cannot populate ad_campaign_info without appInfo. appId"
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L81
            r5.a(r4, r7)     // Catch: java.lang.Throwable -> L81
            goto La06
        La03:
            r1.Q(r5, r0)     // Catch: java.lang.Throwable -> L81
        La06:
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4     // Catch: java.lang.Throwable -> L81
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            com.google.android.gms.internal.measurement.O1.J1(r4, r7)     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4     // Catch: java.lang.Throwable -> L81
            r7 = -9223372036854775808
            com.google.android.gms.internal.measurement.O1.q1(r4, r7)     // Catch: java.lang.Throwable -> L81
            r4 = 0
        La22:
            int r5 = r0.y()     // Catch: java.lang.Throwable -> L81
            if (r4 >= r5) goto La6f
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r5 = (com.google.android.gms.internal.measurement.O1) r5     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r5 = r5.u(r4)     // Catch: java.lang.Throwable -> L81
            long r7 = r5.F()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9     // Catch: java.lang.Throwable -> L81
            long r9 = r9.g2()     // Catch: java.lang.Throwable -> L81
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto La4e
            long r7 = r5.F()     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.J1(r9, r7)     // Catch: java.lang.Throwable -> L81
        La4e:
            long r7 = r5.F()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9     // Catch: java.lang.Throwable -> L81
            long r9 = r9.X1()     // Catch: java.lang.Throwable -> L81
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto La6c
            long r7 = r5.F()     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r5 = (com.google.android.gms.internal.measurement.O1) r5     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.q1(r5, r7)     // Catch: java.lang.Throwable -> L81
        La6c:
            int r4 = r4 + 1
            goto La22
        La6f:
            r0.b0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.y1 r4 = r1.M(r4)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r5 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.O()     // Catch: java.lang.Throwable -> L81
            r7 = 100
            Re.y1 r5 = Re.C2007y1.c(r7, r5)     // Catch: java.lang.Throwable -> L81
            Re.y1 r4 = r4.d(r5)     // Catch: java.lang.Throwable -> L81
            Re.o r5 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.J()     // Catch: java.lang.Throwable -> L81
            Re.y1 r5 = r5.l0(r7)     // Catch: java.lang.Throwable -> L81
            Re.o r7 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            r7.J(r8, r4)     // Catch: java.lang.Throwable -> L81
            boolean r7 = r4.m()     // Catch: java.lang.Throwable -> L81
            if (r7 != 0) goto Lac1
            boolean r7 = r5.m()     // Catch: java.lang.Throwable -> L81
            if (r7 == 0) goto Lac1
            Re.o r5 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.J()     // Catch: java.lang.Throwable -> L81
            r5.t0(r7)     // Catch: java.lang.Throwable -> L81
            goto Lada
        Lac1:
            boolean r7 = r4.m()     // Catch: java.lang.Throwable -> L81
            if (r7 == 0) goto Lada
            boolean r5 = r5.m()     // Catch: java.lang.Throwable -> L81
            if (r5 != 0) goto Lada
            Re.o r5 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.J()     // Catch: java.lang.Throwable -> L81
            r5.u0(r7)     // Catch: java.lang.Throwable -> L81
        Lada:
            Re.y1$a r5 = Re.C2007y1.a.zza     // Catch: java.lang.Throwable -> L81
            boolean r7 = r4.i(r5)     // Catch: java.lang.Throwable -> L81
            if (r7 != 0) goto Lb00
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.M1(r7)     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.y1(r7)     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.j1(r7)     // Catch: java.lang.Throwable -> L81
        Lb00:
            boolean r7 = r4.m()     // Catch: java.lang.Throwable -> L81
            if (r7 != 0) goto Lb1a
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.k0(r7)     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.Q1(r7)     // Catch: java.lang.Throwable -> L81
        Lb1a:
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: java.lang.Throwable -> L81
            Re.j r7 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Boolean> r9 = Re.I.f17337U0     // Catch: java.lang.Throwable -> L81
            boolean r7 = r7.r(r8, r9)     // Catch: java.lang.Throwable -> L81
            if (r7 == 0) goto Ld22
            r1.h0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.J()     // Catch: java.lang.Throwable -> L81
            boolean r7 = Re.o4.j0(r7)     // Catch: java.lang.Throwable -> L81
            if (r7 == 0) goto Ld22
            com.google.android.gms.internal.measurement.O1 r7 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.J()     // Catch: java.lang.Throwable -> L81
            Re.y1 r7 = r1.M(r7)     // Catch: java.lang.Throwable -> L81
            boolean r5 = r7.i(r5)     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto Ld22
            com.google.android.gms.internal.measurement.O1 r5 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            boolean r5 = r5.d0()     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto Ld22
            r5 = 0
        Lb57:
            int r7 = r0.y()     // Catch: java.lang.Throwable -> L81
            if (r5 >= r7) goto Ld22
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r7 = r7.u(r5)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r7 = r7.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1$a r7 = (com.google.android.gms.internal.measurement.J1.a) r7     // Catch: java.lang.Throwable -> L81
            java.util.List r8 = r7.s()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L81
        Lb73:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L81
            if (r9 == 0) goto Ld1a
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r9 = (com.google.android.gms.internal.measurement.L1) r9     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = r9.J()     // Catch: java.lang.Throwable -> L81
            boolean r9 = r13.equals(r9)     // Catch: java.lang.Throwable -> L81
            if (r9 == 0) goto Lb73
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            int r8 = r8.t()     // Catch: java.lang.Throwable -> L81
            Re.j r9 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r10 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r10 = r10.J()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Integer> r11 = Re.I.f17376j0     // Catch: java.lang.Throwable -> L81
            int r9 = r9.m(r10, r11)     // Catch: java.lang.Throwable -> L81
            if (r8 < r9) goto Ld0e
            Re.j r8 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = r9.J()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Integer> r10 = Re.I.f17406w0     // Catch: java.lang.Throwable -> L81
            int r8 = r8.m(r9, r10)     // Catch: java.lang.Throwable -> L81
            java.util.LinkedList r9 = r1.f17748Q
            java.lang.String r10 = "Generated trigger URI. appId, uri"
            java.lang.String r11 = "_tr"
            java.lang.String r12 = "_tu"
            if (r8 <= 0) goto Lc82
            Re.o r29 = r1.a0()     // Catch: java.lang.Throwable -> L81
            long r30 = r1.l0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r14 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r32 = r14.J()     // Catch: java.lang.Throwable -> L81
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 1
            Re.s r14 = r29.w(r30, r32, r33, r34, r35, r36)     // Catch: java.lang.Throwable -> L81
            long r14 = r14.f18100g     // Catch: java.lang.Throwable -> L81
            r47 = r2
            long r2 = (long) r8     // Catch: java.lang.Throwable -> L81
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lbf7
            com.google.android.gms.internal.measurement.L1$a r2 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "_tnr"
            r2.n(r3)     // Catch: java.lang.Throwable -> L81
            r8 = 1
            r2.m(r8)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r2 = r2.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2     // Catch: java.lang.Throwable -> L81
            r7.n(r2)     // Catch: java.lang.Throwable -> L81
            goto Ld10
        Lbf7:
            Re.j r2 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r3 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = r3.J()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Boolean> r8 = Re.I.f17341W0     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.r(r3, r8)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto Lc25
            Re.o4 r2 = r1.h0()     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.t0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r3 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r3.n(r12)     // Catch: java.lang.Throwable -> L81
            r3.o(r2)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r3 = r3.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            r7.n(r3)     // Catch: java.lang.Throwable -> L81
            goto Lc26
        Lc25:
            r2 = 0
        Lc26:
            com.google.android.gms.internal.measurement.L1$a r3 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r3.n(r11)     // Catch: java.lang.Throwable -> L81
            r11 = 1
            r3.m(r11)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r3 = r3.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            r7.n(r3)     // Catch: java.lang.Throwable -> L81
            Re.j4 r3 = r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            Re.O3 r2 = r3.s(r8, r0, r7, r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto Ld10
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r3 = r3.t()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r2.f17504a     // Catch: java.lang.Throwable -> L81
            r3.c(r10, r8, r11)     // Catch: java.lang.Throwable -> L81
            Re.o r3 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            r3.K(r8, r2)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.J()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r9.contains(r2)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto Ld10
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.J()     // Catch: java.lang.Throwable -> L81
            r9.add(r2)     // Catch: java.lang.Throwable -> L81
            goto Ld10
        Lc82:
            r47 = r2
            Re.j r2 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r3 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = r3.J()     // Catch: java.lang.Throwable -> L81
            Re.S<java.lang.Boolean> r8 = Re.I.f17341W0     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.r(r3, r8)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto Lcb2
            Re.o4 r2 = r1.h0()     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.t0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1$a r3 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r3.n(r12)     // Catch: java.lang.Throwable -> L81
            r3.o(r2)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r3 = r3.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            r7.n(r3)     // Catch: java.lang.Throwable -> L81
            goto Lcb3
        Lcb2:
            r2 = 0
        Lcb3:
            com.google.android.gms.internal.measurement.L1$a r3 = com.google.android.gms.internal.measurement.L1.H()     // Catch: java.lang.Throwable -> L81
            r3.n(r11)     // Catch: java.lang.Throwable -> L81
            r11 = 1
            r3.m(r11)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r3 = r3.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3     // Catch: java.lang.Throwable -> L81
            r7.n(r3)     // Catch: java.lang.Throwable -> L81
            Re.j4 r3 = r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            Re.O3 r2 = r3.s(r8, r0, r7, r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto Ld10
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r3 = r3.t()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r2.f17504a     // Catch: java.lang.Throwable -> L81
            r3.c(r10, r8, r11)     // Catch: java.lang.Throwable -> L81
            Re.o r3 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r8 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r8.J()     // Catch: java.lang.Throwable -> L81
            r3.K(r8, r2)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.J()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r9.contains(r2)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto Ld10
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.J()     // Catch: java.lang.Throwable -> L81
            r9.add(r2)     // Catch: java.lang.Throwable -> L81
            goto Ld10
        Ld0e:
            r47 = r2
        Ld10:
            com.google.android.gms.internal.measurement.t3 r2 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2     // Catch: java.lang.Throwable -> L81
            r0.n(r5, r2)     // Catch: java.lang.Throwable -> L81
            goto Ld1c
        Ld1a:
            r47 = r2
        Ld1c:
            int r5 = r5 + 1
            r2 = r47
            goto Lb57
        Ld22:
            r47 = r2
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.R0(r2)     // Catch: java.lang.Throwable -> L81
            Re.s4 r7 = r1.U()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r0.f0()     // Catch: java.lang.Throwable -> L81
            java.util.List r9 = r0.v()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.C3 r2 = r2.c0()     // Catch: java.lang.Throwable -> L81
            java.util.List r10 = java.util.Collections.unmodifiableList(r2)     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L81
            long r2 = r2.g2()     // Catch: java.lang.Throwable -> L81
            java.lang.Long r11 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L81
            long r2 = r2.X1()     // Catch: java.lang.Throwable -> L81
            java.lang.Long r12 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L81
            boolean r2 = r4.m()     // Catch: java.lang.Throwable -> L81
            r27 = 1
            r13 = r2 ^ 1
            java.util.ArrayList r2 = r7.q(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L81
            r0.r(r2)     // Catch: java.lang.Throwable -> L81
            Re.j r2 = r1.Y()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r3 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = r3.J()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.s(r3)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L10a5
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L81
            r2.<init>()     // Catch: java.lang.Throwable -> L81
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L81
            r3.<init>()     // Catch: java.lang.Throwable -> L81
            Re.o4 r4 = r1.h0()     // Catch: java.lang.Throwable -> L81
            java.security.SecureRandom r4 = r4.v0()     // Catch: java.lang.Throwable -> L81
            r5 = 0
        Ld90:
            int r7 = r0.y()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = "events"
            if (r5 >= r7) goto L1065
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r7 = r7.u(r5)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3$b r7 = r7.p()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1$a r7 = (com.google.android.gms.internal.measurement.J1.a) r7     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.String r10 = "_ep"
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Throwable -> L81
            java.lang.String r10 = "_efs"
            java.lang.String r11 = "_sr"
            if (r9 == 0) goto Le27
            r1.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r9 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r9 = (com.google.android.gms.internal.measurement.J1) r9     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = "_en"
            java.io.Serializable r9 = Re.j4.R(r9, r12)     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L81
            java.lang.Object r12 = r2.get(r9)     // Catch: java.lang.Throwable -> L81
            Re.C r12 = (Re.C) r12     // Catch: java.lang.Throwable -> L81
            if (r12 != 0) goto Lde5
            Re.o r12 = r1.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r13 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r13 = r13.J()     // Catch: java.lang.Throwable -> L81
            p283ne.C5538m.h(r9)     // Catch: java.lang.Throwable -> L81
            Re.C r12 = r12.g0(r8, r13, r9)     // Catch: java.lang.Throwable -> L81
            if (r12 == 0) goto Lde5
            r2.put(r9, r12)     // Catch: java.lang.Throwable -> L81
        Lde5:
            if (r12 == 0) goto Le20
            java.lang.Long r8 = r12.f17203i     // Catch: java.lang.Throwable -> L81
            if (r8 != 0) goto Le20
            java.lang.Long r8 = r12.f17204j     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto Le01
            long r8 = r8.longValue()     // Catch: java.lang.Throwable -> L81
            r20 = 1
            int r8 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r8 <= 0) goto Le01
            r1.g0()     // Catch: java.lang.Throwable -> L81
            java.lang.Long r8 = r12.f17204j     // Catch: java.lang.Throwable -> L81
            Re.j4.I(r7, r11, r8)     // Catch: java.lang.Throwable -> L81
        Le01:
            java.lang.Boolean r8 = r12.f17205k     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto Le17
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto Le17
            r1.g0()     // Catch: java.lang.Throwable -> L81
            r20 = 1
            java.lang.Long r8 = java.lang.Long.valueOf(r20)     // Catch: java.lang.Throwable -> L81
            Re.j4.I(r7, r10, r8)     // Catch: java.lang.Throwable -> L81
        Le17:
            com.google.android.gms.internal.measurement.t3 r8 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r8 = (com.google.android.gms.internal.measurement.J1) r8     // Catch: java.lang.Throwable -> L81
            r3.add(r8)     // Catch: java.lang.Throwable -> L81
        Le20:
            r0.m(r5, r7)     // Catch: java.lang.Throwable -> L81
        Le23:
            r20 = 1
            goto L105f
        Le27:
            Re.G0 r9 = r1.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r12 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r12.J()     // Catch: java.lang.Throwable -> L81
            long r12 = r9.p(r12)     // Catch: java.lang.Throwable -> L81
            r1.h0()     // Catch: java.lang.Throwable -> L81
            long r14 = r7.q()     // Catch: java.lang.Throwable -> L81
            r16 = 60000(0xea60, double:2.9644E-319)
            long r12 = r12 * r16
            long r14 = r14 + r12
            r16 = 86400000(0x5265c00, double:4.2687272E-316)
            long r14 = r14 / r16
            com.google.android.gms.internal.measurement.t3 r9 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r9 = (com.google.android.gms.internal.measurement.J1) r9     // Catch: java.lang.Throwable -> L81
            java.lang.String r1 = "_dbg"
            r49 = r9
            r20 = 1
            java.lang.Long r9 = java.lang.Long.valueOf(r20)     // Catch: java.lang.Throwable -> L81
            boolean r19 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L81
            if (r19 != 0) goto Le91
            com.google.android.gms.internal.measurement.C3 r19 = r49.J()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r19 = r19.iterator()     // Catch: java.lang.Throwable -> L81
        Le65:
            boolean r22 = r19.hasNext()     // Catch: java.lang.Throwable -> L81
            if (r22 == 0) goto Le91
            java.lang.Object r22 = r19.next()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.L1 r22 = (com.google.android.gms.internal.measurement.L1) r22     // Catch: java.lang.Throwable -> L81
            r23 = r12
            java.lang.String r12 = r22.J()     // Catch: java.lang.Throwable -> L81
            boolean r12 = r1.equals(r12)     // Catch: java.lang.Throwable -> L81
            if (r12 == 0) goto Le8e
            long r12 = r22.F()     // Catch: java.lang.Throwable -> L81
            java.lang.Long r1 = java.lang.Long.valueOf(r12)     // Catch: java.lang.Throwable -> L81
            boolean r1 = r9.equals(r1)     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto Le8c
            goto Le93
        Le8c:
            r9 = 1
            goto Lea6
        Le8e:
            r12 = r23
            goto Le65
        Le91:
            r23 = r12
        Le93:
            Re.G0 r1 = r46.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r9 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r9 = r9.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r7.r()     // Catch: java.lang.Throwable -> L81
            int r1 = r1.x(r9, r12)     // Catch: java.lang.Throwable -> L81
            r9 = r1
        Lea6:
            if (r9 > 0) goto Lecb
            Re.m0 r1 = r46.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r1 = r1.u()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = "Sample rate must be positive. event, rate"
            java.lang.String r10 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L81
            r1.c(r8, r10, r9)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r1 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1     // Catch: java.lang.Throwable -> L81
            r3.add(r1)     // Catch: java.lang.Throwable -> L81
            r0.m(r5, r7)     // Catch: java.lang.Throwable -> L81
            goto Le23
        Lecb:
            java.lang.String r1 = r7.r()     // Catch: java.lang.Throwable -> L81
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L81
            Re.C r1 = (Re.C) r1     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto Lf27
            Re.o r1 = r46.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r12 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r12.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r13 = r7.r()     // Catch: java.lang.Throwable -> L81
            Re.C r1 = r1.g0(r8, r12, r13)     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto Lf27
            Re.m0 r1 = r46.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r1 = r1.u()     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = "Event being bundled has no eventAggregate. appId, eventName"
            com.google.android.gms.internal.measurement.O1 r12 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r12.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r13 = r7.r()     // Catch: java.lang.Throwable -> L81
            r1.c(r8, r12, r13)     // Catch: java.lang.Throwable -> L81
            Re.C r29 = new Re.C     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r1 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r30 = r1.J()     // Catch: java.lang.Throwable -> L81
            java.lang.String r31 = r7.r()     // Catch: java.lang.Throwable -> L81
            long r38 = r7.q()     // Catch: java.lang.Throwable -> L81
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r32 = 1
            r34 = 1
            r36 = 1
            r40 = 0
            r29.<init>(r30, r31, r32, r34, r36, r38, r40, r42, r43, r44, r45)     // Catch: java.lang.Throwable -> L81
            r1 = r29
        Lf27:
            r46.g0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r8 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r8 = (com.google.android.gms.internal.measurement.J1) r8     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = "_eid"
            java.io.Serializable r8 = Re.j4.R(r8, r12)     // Catch: java.lang.Throwable -> L81
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto Lf3d
            r12 = 1
        Lf3b:
            r13 = 1
            goto Lf3f
        Lf3d:
            r12 = 0
            goto Lf3b
        Lf3f:
            if (r9 != r13) goto Lf69
            com.google.android.gms.internal.measurement.t3 r8 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r8 = (com.google.android.gms.internal.measurement.J1) r8     // Catch: java.lang.Throwable -> L81
            r3.add(r8)     // Catch: java.lang.Throwable -> L81
            if (r12 == 0) goto Lf64
            java.lang.Long r8 = r1.f17203i     // Catch: java.lang.Throwable -> L81
            if (r8 != 0) goto Lf58
            java.lang.Long r8 = r1.f17204j     // Catch: java.lang.Throwable -> L81
            if (r8 != 0) goto Lf58
            java.lang.Boolean r8 = r1.f17205k     // Catch: java.lang.Throwable -> L81
            if (r8 == 0) goto Lf64
        Lf58:
            r12 = 0
            Re.C r1 = r1.b(r12, r12, r12)     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            r2.put(r8, r1)     // Catch: java.lang.Throwable -> L81
        Lf64:
            r0.m(r5, r7)     // Catch: java.lang.Throwable -> L81
            goto Le23
        Lf69:
            int r13 = r4.nextInt(r9)     // Catch: java.lang.Throwable -> L81
            if (r13 != 0) goto Lfcc
            r46.g0()     // Catch: java.lang.Throwable -> L81
            long r8 = (long) r9     // Catch: java.lang.Throwable -> L81
            java.lang.Long r10 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L81
            Re.j4.I(r7, r11, r10)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r10 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r10 = (com.google.android.gms.internal.measurement.J1) r10     // Catch: java.lang.Throwable -> L81
            r3.add(r10)     // Catch: java.lang.Throwable -> L81
            if (r12 == 0) goto Lf8e
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L81
            r12 = 0
            Re.C r1 = r1.b(r12, r8, r12)     // Catch: java.lang.Throwable -> L81
        Lf8e:
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            long r40 = r7.q()     // Catch: java.lang.Throwable -> L81
            Re.C r29 = new Re.C     // Catch: java.lang.Throwable -> L81
            java.lang.Long r42 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L81
            java.lang.Long r9 = r1.f17204j     // Catch: java.lang.Throwable -> L81
            java.lang.Boolean r10 = r1.f17205k     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r1.f17195a     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r1.f17196b     // Catch: java.lang.Throwable -> L81
            long r13 = r1.f17197c     // Catch: java.lang.Throwable -> L81
            r44 = r9
            r45 = r10
            long r9 = r1.f17198d     // Catch: java.lang.Throwable -> L81
            r34 = r9
            long r9 = r1.f17199e     // Catch: java.lang.Throwable -> L81
            r36 = r9
            long r9 = r1.f17200f     // Catch: java.lang.Throwable -> L81
            java.lang.Long r1 = r1.f17203i     // Catch: java.lang.Throwable -> L81
            r43 = r1
            r38 = r9
            r30 = r11
            r31 = r12
            r32 = r13
            r29.<init>(r30, r31, r32, r34, r36, r38, r40, r42, r43, r44, r45)     // Catch: java.lang.Throwable -> L81
            r1 = r29
            r2.put(r8, r1)     // Catch: java.lang.Throwable -> L81
            r20 = 1
            goto L105c
        Lfcc:
            java.lang.Long r13 = r1.f17202h     // Catch: java.lang.Throwable -> L81
            if (r13 == 0) goto Lfd5
            long r16 = r13.longValue()     // Catch: java.lang.Throwable -> L81
            goto Lfe0
        Lfd5:
            r46.h0()     // Catch: java.lang.Throwable -> L81
            long r29 = r7.o()     // Catch: java.lang.Throwable -> L81
            long r22 = r23 + r29
            long r16 = r22 / r16
        Lfe0:
            int r13 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r13 == 0) goto L104c
            r46.g0()     // Catch: java.lang.Throwable -> L81
            r20 = 1
            java.lang.Long r8 = java.lang.Long.valueOf(r20)     // Catch: java.lang.Throwable -> L81
            Re.j4.I(r7, r10, r8)     // Catch: java.lang.Throwable -> L81
            r46.g0()     // Catch: java.lang.Throwable -> L81
            long r8 = (long) r9     // Catch: java.lang.Throwable -> L81
            java.lang.Long r10 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L81
            Re.j4.I(r7, r11, r10)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r10 = r7.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.J1 r10 = (com.google.android.gms.internal.measurement.J1) r10     // Catch: java.lang.Throwable -> L81
            r3.add(r10)     // Catch: java.lang.Throwable -> L81
            if (r12 == 0) goto L1011
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L81
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L81
            r12 = 0
            Re.C r1 = r1.b(r12, r8, r9)     // Catch: java.lang.Throwable -> L81
        L1011:
            java.lang.String r8 = r7.r()     // Catch: java.lang.Throwable -> L81
            long r40 = r7.q()     // Catch: java.lang.Throwable -> L81
            Re.C r29 = new Re.C     // Catch: java.lang.Throwable -> L81
            java.lang.Long r42 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L81
            java.lang.Long r9 = r1.f17204j     // Catch: java.lang.Throwable -> L81
            java.lang.Boolean r10 = r1.f17205k     // Catch: java.lang.Throwable -> L81
            java.lang.String r11 = r1.f17195a     // Catch: java.lang.Throwable -> L81
            java.lang.String r12 = r1.f17196b     // Catch: java.lang.Throwable -> L81
            long r13 = r1.f17197c     // Catch: java.lang.Throwable -> L81
            r44 = r9
            r45 = r10
            long r9 = r1.f17198d     // Catch: java.lang.Throwable -> L81
            r34 = r9
            long r9 = r1.f17199e     // Catch: java.lang.Throwable -> L81
            r36 = r9
            long r9 = r1.f17200f     // Catch: java.lang.Throwable -> L81
            java.lang.Long r1 = r1.f17203i     // Catch: java.lang.Throwable -> L81
            r43 = r1
            r38 = r9
            r30 = r11
            r31 = r12
            r32 = r13
            r29.<init>(r30, r31, r32, r34, r36, r38, r40, r42, r43, r44, r45)     // Catch: java.lang.Throwable -> L81
            r1 = r29
            r2.put(r8, r1)     // Catch: java.lang.Throwable -> L81
            goto L105c
        L104c:
            r20 = 1
            if (r12 == 0) goto L105c
            java.lang.String r9 = r7.r()     // Catch: java.lang.Throwable -> L81
            r12 = 0
            Re.C r1 = r1.b(r8, r12, r12)     // Catch: java.lang.Throwable -> L81
            r2.put(r9, r1)     // Catch: java.lang.Throwable -> L81
        L105c:
            r0.m(r5, r7)     // Catch: java.lang.Throwable -> L81
        L105f:
            int r5 = r5 + 1
            r1 = r46
            goto Ld90
        L1065:
            int r1 = r3.size()     // Catch: java.lang.Throwable -> L81
            int r4 = r0.y()     // Catch: java.lang.Throwable -> L81
            if (r1 >= r4) goto L1083
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.o1(r1)     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.o0(r1, r3)     // Catch: java.lang.Throwable -> L81
        L1083:
            java.util.Set r1 = r2.entrySet()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L81
        L108b:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L10a5
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L81
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L81
            Re.o r3 = r46.a0()     // Catch: java.lang.Throwable -> L81
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L81
            Re.C r2 = (Re.C) r2     // Catch: java.lang.Throwable -> L81
            r3.I(r8, r2)     // Catch: java.lang.Throwable -> L81
            goto L108b
        L10a5:
            com.google.android.gms.internal.measurement.O1 r1 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r1 = r1.J()     // Catch: java.lang.Throwable -> L81
            Re.o r2 = r46.a0()     // Catch: java.lang.Throwable -> L81
            Re.P r2 = r2.h0(r1)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L10ce
            Re.m0 r2 = r46.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.s()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Bundling raw events w/o app info. appId"
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L81
            r2.a(r4, r3)     // Catch: java.lang.Throwable -> L81
            goto L1162
        L10ce:
            int r3 = r0.y()     // Catch: java.lang.Throwable -> L81
            if (r3 <= 0) goto L1162
            Re.R0 r3 = r2.f17527a     // Catch: java.lang.Throwable -> L81
            Re.O0 r3 = r3.f17601k     // Catch: java.lang.Throwable -> L81
            Re.R0.h(r3)     // Catch: java.lang.Throwable -> L81
            r3.g()     // Catch: java.lang.Throwable -> L81
            long r3 = r2.f17535i     // Catch: java.lang.Throwable -> L81
            int r5 = (r3 > r47 ? 1 : (r3 == r47 ? 0 : -1))
            if (r5 == 0) goto L10e8
            r0.M(r3)     // Catch: java.lang.Throwable -> L81
            goto L10eb
        L10e8:
            r0.X()     // Catch: java.lang.Throwable -> L81
        L10eb:
            Re.R0 r5 = r2.f17527a     // Catch: java.lang.Throwable -> L81
            Re.O0 r5 = r5.f17601k     // Catch: java.lang.Throwable -> L81
            Re.R0.h(r5)     // Catch: java.lang.Throwable -> L81
            r5.g()     // Catch: java.lang.Throwable -> L81
            long r7 = r2.f17534h     // Catch: java.lang.Throwable -> L81
            int r5 = (r7 > r47 ? 1 : (r7 == r47 ? 0 : -1))
            if (r5 != 0) goto L10fc
            goto L10fd
        L10fc:
            r3 = r7
        L10fd:
            int r5 = (r3 > r47 ? 1 : (r3 == r47 ? 0 : -1))
            if (r5 == 0) goto L1105
            r0.O(r3)     // Catch: java.lang.Throwable -> L81
            goto L1108
        L1105:
            r0.Y()     // Catch: java.lang.Throwable -> L81
        L1108:
            int r3 = r0.y()     // Catch: java.lang.Throwable -> L81
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L81
            r2.a(r3)     // Catch: java.lang.Throwable -> L81
            Re.R0 r3 = r2.f17527a     // Catch: java.lang.Throwable -> L81
            Re.O0 r3 = r3.f17601k     // Catch: java.lang.Throwable -> L81
            Re.R0.h(r3)     // Catch: java.lang.Throwable -> L81
            r3.g()     // Catch: java.lang.Throwable -> L81
            long r3 = r2.f17513G     // Catch: java.lang.Throwable -> L81
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.p1(r4, r3)     // Catch: java.lang.Throwable -> L81
            Re.R0 r3 = r2.f17527a     // Catch: java.lang.Throwable -> L81
            Re.O0 r3 = r3.f17601k     // Catch: java.lang.Throwable -> L81
            Re.R0.h(r3)     // Catch: java.lang.Throwable -> L81
            r3.g()     // Catch: java.lang.Throwable -> L81
            long r3 = r2.f17533g     // Catch: java.lang.Throwable -> L81
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L81
            r0.I(r3)     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r3 = (com.google.android.gms.internal.measurement.O1) r3     // Catch: java.lang.Throwable -> L81
            long r3 = r3.g2()     // Catch: java.lang.Throwable -> L81
            r2.R(r3)     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r3 = (com.google.android.gms.internal.measurement.O1) r3     // Catch: java.lang.Throwable -> L81
            long r3 = r3.X1()     // Catch: java.lang.Throwable -> L81
            r2.P(r3)     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = r2.e()     // Catch: java.lang.Throwable -> L81
            if (r3 == 0) goto L1157
            r0.W(r3)     // Catch: java.lang.Throwable -> L81
            goto L115a
        L1157:
            r0.T()     // Catch: java.lang.Throwable -> L81
        L115a:
            Re.o r3 = r46.a0()     // Catch: java.lang.Throwable -> L81
            r9 = 0
            r3.D(r2, r9)     // Catch: java.lang.Throwable -> L81
        L1162:
            int r2 = r0.y()     // Catch: java.lang.Throwable -> L81
            if (r2 <= 0) goto L11cd
            Re.G0 r2 = r46.e0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r3 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = r3.J()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t1 r2 = r2.z(r3)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L118e
            boolean r3 = r2.O()     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L117f
            goto L118e
        L117f:
            long r2 = r2.z()     // Catch: java.lang.Throwable -> L81
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r4 = (com.google.android.gms.internal.measurement.O1) r4     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1.T0(r4, r2)     // Catch: java.lang.Throwable -> L81
            goto L11be
        L118e:
            com.google.android.gms.internal.measurement.O1 r2 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = r2.T()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L11a7
            r0.k()     // Catch: java.lang.Throwable -> L81
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r0.f53885b     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L81
            r3 = r25
            com.google.android.gms.internal.measurement.O1.T0(r2, r3)     // Catch: java.lang.Throwable -> L81
            goto L11be
        L11a7:
            Re.m0 r2 = r46.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.u()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Did not find measurement config or missing version info. appId"
            com.google.android.gms.internal.measurement.O1 r4 = r6.f17782a     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.J()     // Catch: java.lang.Throwable -> L81
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L81
            r2.a(r4, r3)     // Catch: java.lang.Throwable -> L81
        L11be:
            Re.o r2 = r46.a0()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0     // Catch: java.lang.Throwable -> L81
            r9 = r18
            r2.G(r0, r9)     // Catch: java.lang.Throwable -> L81
        L11cd:
            Re.o r0 = r46.a0()     // Catch: java.lang.Throwable -> L81
            java.util.ArrayList r2 = r6.f17783b     // Catch: java.lang.Throwable -> L81
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L81
            r0.g()     // Catch: java.lang.Throwable -> L81
            r0.m()     // Catch: java.lang.Throwable -> L81
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = "rowid in ("
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L81
            r15 = 0
        L11e4:
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L81
            if (r15 >= r4) goto L1201
            if (r15 == 0) goto L11f1
            java.lang.String r4 = ","
            r3.append(r4)     // Catch: java.lang.Throwable -> L81
        L11f1:
            java.lang.Object r4 = r2.get(r15)     // Catch: java.lang.Throwable -> L81
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Throwable -> L81
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L81
            r3.append(r4)     // Catch: java.lang.Throwable -> L81
            int r15 = r15 + 1
            goto L11e4
        L1201:
            java.lang.String r4 = ")"
            r3.append(r4)     // Catch: java.lang.Throwable -> L81
            android.database.sqlite.SQLiteDatabase r4 = r0.p()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "raw_events"
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L81
            r12 = 0
            int r3 = r4.delete(r5, r3, r12)     // Catch: java.lang.Throwable -> L81
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L81
            if (r3 == r4) goto L1234
            Re.m0 r0 = r0.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r0 = r0.s()     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = "Deleted fewer rows from raw events table than expected"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L81
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L81
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L81
            r0.c(r4, r3, r2)     // Catch: java.lang.Throwable -> L81
        L1234:
            Re.o r2 = r46.a0()     // Catch: java.lang.Throwable -> L81
            android.database.sqlite.SQLiteDatabase r0 = r2.p()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)"
            java.lang.String[] r4 = new java.lang.String[]{r1, r1}     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L1246
            r0.execSQL(r3, r4)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L1246
            goto L1258
        L1246:
            r0 = move-exception
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L81
            Re.o0 r2 = r2.s()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Failed to remove unused event metadata. appId"
            Re.n0 r1 = Re.C1947m0.m(r1)     // Catch: java.lang.Throwable -> L81
            r2.c(r3, r1, r0)     // Catch: java.lang.Throwable -> L81
        L1258:
            Re.o r0 = r46.a0()     // Catch: java.lang.Throwable -> L81
            r0.z0()     // Catch: java.lang.Throwable -> L81
            Re.o r0 = r46.a0()
            r0.x0()
            r27 = 1
            return r27
        L1269:
            Re.o r0 = r46.a0()     // Catch: java.lang.Throwable -> L81
            r0.z0()     // Catch: java.lang.Throwable -> L81
            Re.o r0 = r46.a0()
            r0.x0()
            r28 = 0
            return r28
        L127a:
            if (r10 == 0) goto L127f
            r10.close()     // Catch: java.lang.Throwable -> L81
        L127f:
            throw r0     // Catch: java.lang.Throwable -> L81
        L1280:
            Re.o r1 = r46.a0()
            r1.x0()
            throw r0
    }

    public final boolean S(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            Re.o r0 = r3.f17760c
            t(r0)
            Re.P r0 = r0.h0(r4)
            java.util.HashMap r1 = r3.f17769g0
            r2 = 1
            if (r0 == 0) goto L20
            Re.o4 r3 = r3.h0()
            java.lang.String r0 = r0.l()
            boolean r3 = r3.k0(r4, r0)
            if (r3 == 0) goto L20
            r1.remove(r5)
            return r2
        L20:
            java.lang.Object r3 = r1.get(r5)
            Re.c4$c r3 = (Re.c4.c) r3
            if (r3 != 0) goto L29
            goto L3c
        L29:
            Re.c4 r4 = r3.f17787a
            se.a r4 = r4.b()
            r4.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = r3.f17789c
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 < 0) goto L3d
        L3c:
            return r2
        L3d:
            r3 = 0
            return r3
    }

    public final Re.k4 T(java.lang.String r42) {
            r41 = this;
            r0 = r41
            r1 = r42
            Re.o r2 = r0.f17760c
            t(r2)
            Re.P r2 = r2.h0(r1)
            r3 = 0
            if (r2 == 0) goto L112
            java.lang.String r4 = r2.h()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L1c
            goto L112
        L1c:
            java.lang.Boolean r4 = r0.l(r2)
            if (r4 == 0) goto L38
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L38
            Re.m0 r0 = r0.j()
            Re.n0 r1 = Re.C1947m0.m(r1)
            Re.o0 r0 = r0.f17991f
            java.lang.String r2 = "App version does not match; dropping. appId"
            r0.a(r1, r2)
            return r3
        L38:
            Re.k4 r0 = new Re.k4
            java.lang.String r3 = r2.j()
            r4 = r3
            java.lang.String r3 = r2.h()
            r6 = r4
            long r4 = r2.y()
            Re.R0 r7 = r2.f17527a
            Re.O0 r8 = r7.f17601k
            Re.R0.h(r8)
            r8.g()
            r8 = r6
            java.lang.String r6 = r2.l
            Re.O0 r9 = r7.f17601k
            Re.R0.h(r9)
            r9.g()
            long r9 = r2.f17538m
            Re.O0 r11 = r7.f17601k
            Re.R0.h(r11)
            r11.g()
            r11 = r9
            long r9 = r2.f17539n
            Re.O0 r13 = r7.f17601k
            Re.R0.h(r13)
            r13.g()
            r13 = r11
            boolean r12 = r2.f17540o
            r15 = r13
            java.lang.String r14 = r2.i()
            Re.O0 r11 = r7.f17601k
            Re.R0.h(r11)
            r11.g()
            boolean r11 = r2.f17541p
            java.lang.String r20 = r2.d()
            java.lang.Boolean r21 = r2.U()
            long r22 = r2.N()
            Re.O0 r13 = r7.f17601k
            Re.R0.h(r13)
            r13.g()
            java.util.ArrayList r13 = r2.f17545t
            Re.y1 r17 = r41.M(r42)
            java.lang.String r25 = r17.l()
            boolean r28 = r2.n()
            r17 = r0
            Re.O0 r0 = r7.f17601k
            Re.R0.h(r0)
            r0.g()
            long r0 = r2.w
            r29 = r0
            Re.y1 r0 = r41.M(r42)
            Re.y r1 = r41.W(r42)
            java.lang.String r1 = r1.f18219b
            r32 = r1
            Re.O0 r1 = r7.f17601k
            Re.R0.h(r1)
            r1.g()
            int r1 = r2.f17549y
            Re.O0 r7 = r7.f17601k
            Re.R0.h(r7)
            r7.g()
            r7 = r3
            r18 = r4
            long r3 = r2.f17509C
            java.lang.String r36 = r2.l()
            java.lang.String r37 = r2.k()
            int r40 = r2.o()
            java.lang.String r26 = ""
            r27 = 0
            r34 = r3
            r4 = r18
            r18 = r11
            r11 = 0
            r24 = r13
            r13 = 0
            r3 = r7
            r2 = r8
            r7 = r15
            r15 = 0
            r19 = r17
            r17 = 0
            r31 = r19
            r19 = 0
            int r0 = r0.f18230b
            r38 = 0
            r33 = r31
            r31 = r0
            r0 = r33
            r33 = r1
            r1 = r42
            r0.<init>(r1, r2, r3, r4, r6, r7, r9, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r36, r37, r38, r40)
            r31 = r0
            return r31
        L112:
            Re.m0 r0 = r41.j()
            java.lang.String r2 = "No app data available; dropping"
            Re.o0 r0 = r0.f17997y
            r0.a(r1, r2)
            return r3
    }

    public final Re.s4 U() {
            r0 = this;
            Re.s4 r0 = r0.f17766f
            t(r0)
            return r0
    }

    public final void V(Re.G r47, Re.k4 r48) {
            r46 = this;
            r1 = r46
            r0 = r47
            r2 = r48
            java.lang.String r3 = "events"
            java.lang.String r4 = "_sno"
            p283ne.C5538m.h(r2)
            java.lang.String r5 = r2.f17938W
            long r6 = r2.f17950e
            java.lang.String r8 = r2.f17940Y
            java.lang.String r9 = r2.f17946c
            java.lang.String r10 = r2.f17948d
            java.lang.String r11 = r2.f17942a
            p283ne.C5538m.e(r11)
            long r12 = java.lang.System.nanoTime()
            Re.O0 r14 = r1.k()
            r14.g()
            r1.j0()
            r1.g0()
            java.lang.String r14 = r2.f17944b
            boolean r15 = android.text.TextUtils.isEmpty(r14)
            r16 = r12
            java.lang.String r12 = r2.f17933M
            if (r15 == 0) goto L40
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 == 0) goto L40
            return
        L40:
            boolean r13 = r2.f17956h
            if (r13 != 0) goto L48
            r1.e(r2)
            return
        L48:
            Re.G0 r15 = r1.e0()
            r31 = r13
            java.lang.String r13 = r2.f17942a
            r32 = r12
            java.lang.String r12 = r0.f17259a
            boolean r15 = r15.C(r13, r12)
            r33 = 1
            r18 = r15
            java.lang.String r15 = "_err"
            r34 = r5
            K2.K r5 = r1.f17777l0
            r19 = r5
            Re.R0 r5 = r1.f17778x
            r35 = r14
            if (r18 == 0) goto L120
            Re.m0 r2 = r1.j()
            Re.o0 r2 = r2.u()
            Re.n0 r3 = Re.C1947m0.m(r13)
            Re.f0 r4 = r5.q()
            java.lang.String r4 = r4.c(r12)
            java.lang.String r5 = "Dropping blocked event. appId"
            r2.c(r5, r3, r4)
            Re.G0 r2 = r1.e0()
            java.lang.String r3 = "measurement.upload.blacklist_internal"
            java.lang.String r2 = r2.c(r13, r3)
            java.lang.String r3 = "1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto La8
            Re.G0 r2 = r1.e0()
            java.lang.String r4 = "measurement.upload.blacklist_public"
            java.lang.String r2 = r2.c(r13, r4)
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto La6
            goto La8
        La6:
            r33 = 0
        La8:
            if (r33 != 0) goto Lc7
            boolean r2 = r15.equals(r12)
            if (r2 != 0) goto Lc7
            r1.h0()
            r20 = 11
            java.lang.String r21 = "_ev"
            java.lang.String r0 = r0.f17259a
            r23 = 0
            r22 = r0
            r18 = r19
            r19 = r13
            Re.o4.A(r18, r19, r20, r21, r22, r23)
            r12 = r19
            goto Lc8
        Lc7:
            r12 = r13
        Lc8:
            if (r33 == 0) goto L11f
            Re.o r0 = r1.a0()
            Re.P r0 = r0.h0(r12)
            if (r0 == 0) goto L11f
            Re.R0 r2 = r0.f17527a
            Re.O0 r3 = r2.f17601k
            Re.R0.h(r3)
            r3.g()
            long r3 = r0.f17526T
            Re.O0 r2 = r2.f17601k
            Re.R0.h(r2)
            r2.g()
            long r5 = r0.f17525S
            long r2 = java.lang.Math.max(r3, r5)
            se.a r4 = r1.b()
            long r4 = r4.a()
            long r4 = r4 - r2
            long r2 = java.lang.Math.abs(r4)
            r1.Y()
            Re.S<java.lang.Long> r4 = Re.I.f17320M
            r5 = 0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L11f
            Re.m0 r2 = r1.j()
            Re.o0 r2 = r2.r()
            java.lang.String r3 = "Fetching config for blocked app"
            r2.b(r3)
            r1.P(r0)
        L11f:
            return
        L120:
            r12 = r13
            r13 = r19
            Re.q0 r0 = Re.C1967q0.b(r0)
            Re.o4 r14 = r1.h0()
            r25 = r13
            Re.j r13 = r1.Y()
            r13.getClass()
            r36 = r6
            Re.S<java.lang.Integer> r6 = Re.I.f17340W
            int r6 = r13.m(r12, r6)
            r7 = 100
            int r6 = java.lang.Math.min(r6, r7)
            r13 = 25
            int r6 = java.lang.Math.max(r6, r13)
            r14.y(r0, r6)
            Re.j r6 = r1.Y()
            Re.S<java.lang.Integer> r13 = Re.I.f17361e0
            int r6 = r6.m(r12, r13)
            r13 = 35
            int r6 = java.lang.Math.min(r6, r13)
            r13 = 10
            int r6 = java.lang.Math.max(r6, r13)
            java.util.TreeSet r13 = new java.util.TreeSet
            android.os.Bundle r14 = r0.f18067d
            java.util.Set r7 = r14.keySet()
            r13.<init>(r7)
            java.util.Iterator r7 = r13.iterator()
        L170:
            boolean r13 = r7.hasNext()
            if (r13 == 0) goto L194
            java.lang.Object r13 = r7.next()
            java.lang.String r13 = (java.lang.String) r13
            r18 = r7
            java.lang.String r7 = "items"
            boolean r7 = r7.equals(r13)
            if (r7 == 0) goto L191
            Re.o4 r7 = r1.h0()
            android.os.Parcelable[] r13 = r14.getParcelableArray(r13)
            r7.O(r13, r6)
        L191:
            r7 = r18
            goto L170
        L194:
            Re.G r6 = r0.a()
            java.lang.String r7 = r6.f17261c
            java.lang.String r13 = r6.f17259a
            Re.m0 r0 = r1.j()
            r14 = 2
            boolean r0 = r0.q(r14)
            if (r0 == 0) goto L1bf
            Re.m0 r0 = r1.j()
            Re.o0 r0 = r0.t()
            Re.f0 r14 = r5.q()
            java.lang.String r14 = r14.a(r6)
            r38 = r8
            java.lang.String r8 = "Logging event"
            r0.a(r14, r8)
            goto L1c1
        L1bf:
            r38 = r8
        L1c1:
            Re.o r0 = r1.a0()
            r0.v0()
            r1.e(r2)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r0 = "ecommerce_purchase"
            boolean r0 = r0.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r8 = "refund"
            if (r0 != 0) goto L1ea
            java.lang.String r0 = "purchase"
            boolean r0 = r0.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            if (r0 != 0) goto L1ea
            boolean r0 = r8.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            if (r0 == 0) goto L1e4
            goto L1ea
        L1e4:
            r0 = 0
            goto L1ec
        L1e6:
            r0 = move-exception
            r3 = r1
            goto Ladd
        L1ea:
            r0 = r33
        L1ec:
            java.lang.String r14 = "_iap"
            boolean r14 = r14.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            r18 = r14
            java.lang.String r14 = "value"
            r39 = r9
            Re.F r9 = r6.f17260b
            if (r18 != 0) goto L1fe
            if (r0 == 0) goto L201
        L1fe:
            r40 = r10
            goto L20f
        L201:
            r42 = r3
            r43 = r4
            r41 = r5
            r40 = r10
        L209:
            r19 = r12
        L20b:
            r3 = r25
            goto L36f
        L20f:
            java.lang.String r10 = r9.d0()     // Catch: java.lang.Throwable -> L1e6
            r41 = r5
            android.os.Bundle r5 = r9.f17241a
            if (r0 == 0) goto L27a
            java.lang.Double r0 = r9.a0()     // Catch: java.lang.Throwable -> L1e6
            double r18 = r0.doubleValue()     // Catch: java.lang.Throwable -> L1e6
            r20 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r18 = r18 * r20
            r22 = 0
            int r0 = (r18 > r22 ? 1 : (r18 == r22 ? 0 : -1))
            if (r0 != 0) goto L23a
            r42 = r3
            r43 = r4
            long r3 = r5.getLong(r14)     // Catch: java.lang.Throwable -> L1e6
            double r3 = (double) r3     // Catch: java.lang.Throwable -> L1e6
            double r18 = r3 * r20
            goto L23e
        L23a:
            r42 = r3
            r43 = r4
        L23e:
            r3 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
            if (r0 > 0) goto L256
            r3 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
            if (r0 < 0) goto L256
            long r3 = java.lang.Math.round(r18)     // Catch: java.lang.Throwable -> L1e6
            boolean r0 = r8.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            if (r0 == 0) goto L282
            long r3 = -r3
            goto L282
        L256:
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r0 = r0.u()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r2 = "Data lost. Currency value is too big. appId"
            Re.n0 r3 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1e6
            java.lang.Double r4 = java.lang.Double.valueOf(r18)     // Catch: java.lang.Throwable -> L1e6
            r0.c(r2, r3, r4)     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r0.z0()     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()
            r0.x0()
            return
        L27a:
            r42 = r3
            r43 = r4
            long r3 = r5.getLong(r14)     // Catch: java.lang.Throwable -> L1e6
        L282:
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L1e6
            if (r0 != 0) goto L209
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r0 = r10.toUpperCase(r0)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r5 = "[A-Z]{3}"
            boolean r5 = r0.matches(r5)     // Catch: java.lang.Throwable -> L1e6
            if (r5 == 0) goto L209
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r8 = "_ltv_"
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L1e6
            r5.append(r0)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            Re.l4 r0 = r0.j0(r12, r5)     // Catch: java.lang.Throwable -> L1e6
            if (r0 == 0) goto L2b4
            java.lang.Object r0 = r0.f17985e     // Catch: java.lang.Throwable -> L1e6
            boolean r8 = r0 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L1e6
            if (r8 != 0) goto L2b7
        L2b4:
            r21 = r5
            goto L2e1
        L2b7:
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L1e6
            long r18 = r0.longValue()     // Catch: java.lang.Throwable -> L1e6
            r19 = r18
            Re.l4 r18 = new Re.l4     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r0 = r6.f17261c     // Catch: java.lang.Throwable -> L1e6
            se.a r8 = r1.b()     // Catch: java.lang.Throwable -> L1e6
            long r22 = r8.a()     // Catch: java.lang.Throwable -> L1e6
            long r3 = r19 + r3
            java.lang.Long r24 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L1e6
            r20 = r0
            r21 = r5
            r19 = r12
            r18.<init>(r19, r20, r21, r22, r24)     // Catch: java.lang.Throwable -> L1e6
            r12 = r19
            r19 = r12
        L2de:
            r0 = r18
            goto L336
        L2e1:
            Re.o r5 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            Re.j r0 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Integer> r8 = Re.I.f17332S     // Catch: java.lang.Throwable -> L1e6
            int r0 = r0.m(r12, r8)     // Catch: java.lang.Throwable -> L1e6
            int r0 = r0 + (-1)
            p283ne.C5538m.e(r12)     // Catch: java.lang.Throwable -> L1e6
            r5.g()     // Catch: java.lang.Throwable -> L1e6
            r5.m()     // Catch: java.lang.Throwable -> L1e6
            android.database.sqlite.SQLiteDatabase r8 = r5.p()     // Catch: java.lang.Throwable -> L1e6 android.database.sqlite.SQLiteException -> L30c
            java.lang.String r10 = "delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L1e6 android.database.sqlite.SQLiteException -> L30c
            java.lang.String[] r0 = new java.lang.String[]{r12, r12, r0}     // Catch: java.lang.Throwable -> L1e6 android.database.sqlite.SQLiteException -> L30c
            r8.execSQL(r10, r0)     // Catch: java.lang.Throwable -> L1e6 android.database.sqlite.SQLiteException -> L30c
            goto L31e
        L30c:
            r0 = move-exception
            Re.m0 r5 = r5.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r5 = r5.s()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r8 = "Error pruning currencies. appId"
            Re.n0 r10 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1e6
            r5.c(r8, r10, r0)     // Catch: java.lang.Throwable -> L1e6
        L31e:
            Re.l4 r18 = new Re.l4     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r0 = r6.f17261c     // Catch: java.lang.Throwable -> L1e6
            se.a r5 = r1.b()     // Catch: java.lang.Throwable -> L1e6
            long r22 = r5.a()     // Catch: java.lang.Throwable -> L1e6
            java.lang.Long r24 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L1e6
            r20 = r0
            r19 = r12
            r18.<init>(r19, r20, r21, r22, r24)     // Catch: java.lang.Throwable -> L1e6
            goto L2de
        L336:
            Re.o r3 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            boolean r3 = r3.R(r0)     // Catch: java.lang.Throwable -> L1e6
            if (r3 != 0) goto L20b
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r3 = r3.s()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r4 = "Too many unique user properties are set. Ignoring user property. appId"
            Re.n0 r5 = Re.C1947m0.m(r19)     // Catch: java.lang.Throwable -> L1e6
            Re.f0 r8 = r41.q()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r10 = r0.f17983c     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r8 = r8.g(r10)     // Catch: java.lang.Throwable -> L1e6
            java.lang.Object r0 = r0.f17985e     // Catch: java.lang.Throwable -> L1e6
            r3.d(r4, r5, r8, r0)     // Catch: java.lang.Throwable -> L1e6
            r1.h0()     // Catch: java.lang.Throwable -> L1e6
            r20 = 9
            r21 = 0
            r22 = 0
            r23 = 0
            r18 = r25
            Re.o4.A(r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L1e6
            r3 = r18
        L36f:
            boolean r25 = Re.o4.o0(r13)     // Catch: java.lang.Throwable -> L1e6
            boolean r27 = r15.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            r1.h0()     // Catch: java.lang.Throwable -> L1e6
            long r4 = Re.o4.p(r9)     // Catch: java.lang.Throwable -> L1e6
            r8 = r3
            r20 = r4
            r3 = 1
            long r22 = r20 + r3
            Re.o r18 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r21 = r19
            long r19 = r1.l0()     // Catch: java.lang.Throwable -> L1e6
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r24 = 1
            Re.s r0 = r18.v(r19, r21, r22, r24, r25, r26, r27, r28, r29, r30)     // Catch: java.lang.Throwable -> L1e6
            r19 = r21
            r5 = r25
            r28 = r3
            long r3 = r0.f18095b     // Catch: java.lang.Throwable -> L1e6
            r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Integer> r10 = Re.I.l     // Catch: java.lang.Throwable -> L1e6
            r12 = 0
            java.lang.Object r10 = r10.a(r12)     // Catch: java.lang.Throwable -> L1e6
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch: java.lang.Throwable -> L1e6
            int r10 = r10.intValue()     // Catch: java.lang.Throwable -> L1e6
            r20 = r3
            long r3 = (long) r10     // Catch: java.lang.Throwable -> L1e6
            long r3 = r20 - r3
            r20 = r3
            r3 = 0
            int r10 = (r20 > r3 ? 1 : (r20 == r3 ? 0 : -1))
            r22 = 1000(0x3e8, double:4.94E-321)
            if (r10 <= 0) goto L3f0
            long r3 = r20 % r22
            int r2 = (r3 > r28 ? 1 : (r3 == r28 ? 0 : -1))
            if (r2 != 0) goto L3e1
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r2 = r2.s()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r3 = "Data loss. Too many events logged. appId, count"
            Re.n0 r4 = Re.C1947m0.m(r19)     // Catch: java.lang.Throwable -> L1e6
            long r5 = r0.f18095b     // Catch: java.lang.Throwable -> L1e6
            java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L1e6
            r2.c(r3, r4, r0)     // Catch: java.lang.Throwable -> L1e6
        L3e1:
            Re.o r0 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r0.z0()     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()
            r0.x0()
            return
        L3f0:
            if (r5 == 0) goto L451
            r44 = r3
            long r3 = r0.f18094a     // Catch: java.lang.Throwable -> L1e6
            r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Integer> r10 = Re.I.f17386n     // Catch: java.lang.Throwable -> L1e6
            r12 = 0
            java.lang.Object r10 = r10.a(r12)     // Catch: java.lang.Throwable -> L1e6
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch: java.lang.Throwable -> L1e6
            int r10 = r10.intValue()     // Catch: java.lang.Throwable -> L1e6
            r20 = r3
            long r3 = (long) r10     // Catch: java.lang.Throwable -> L1e6
            long r3 = r20 - r3
            int r10 = (r3 > r44 ? 1 : (r3 == r44 ? 0 : -1))
            if (r10 <= 0) goto L44d
            long r3 = r3 % r22
            int r2 = (r3 > r28 ? 1 : (r3 == r28 ? 0 : -1))
            if (r2 != 0) goto L42c
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r2 = r2.s()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r3 = "Data loss. Too many public events logged. appId, count"
            Re.n0 r4 = Re.C1947m0.m(r19)     // Catch: java.lang.Throwable -> L1e6
            long r9 = r0.f18094a     // Catch: java.lang.Throwable -> L1e6
            java.lang.Long r0 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L1e6
            r2.c(r3, r4, r0)     // Catch: java.lang.Throwable -> L1e6
        L42c:
            r1.h0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r21 = "_ev"
            java.lang.String r0 = r6.f17259a     // Catch: java.lang.Throwable -> L1e6
            r23 = 0
            r20 = 16
            r22 = r0
            r18 = r8
            Re.o4.A(r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r0.z0()     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()
            r0.x0()
            return
        L44d:
            r3 = r8
            r12 = r19
            goto L454
        L451:
            r44 = r3
            goto L44d
        L454:
            if (r27 == 0) goto L4a2
            r8 = r3
            long r3 = r0.f18097d     // Catch: java.lang.Throwable -> L1e6
            Re.j r10 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Integer> r15 = Re.I.f17383m     // Catch: java.lang.Throwable -> L1e6
            int r10 = r10.m(r11, r15)     // Catch: java.lang.Throwable -> L1e6
            r15 = 1000000(0xf4240, float:1.401298E-39)
            int r10 = java.lang.Math.min(r15, r10)     // Catch: java.lang.Throwable -> L1e6
            r15 = 0
            int r10 = java.lang.Math.max(r15, r10)     // Catch: java.lang.Throwable -> L1e6
            r18 = r3
            long r3 = (long) r10     // Catch: java.lang.Throwable -> L1e6
            long r3 = r18 - r3
            int r10 = (r3 > r44 ? 1 : (r3 == r44 ? 0 : -1))
            if (r10 <= 0) goto L4a3
            int r2 = (r3 > r28 ? 1 : (r3 == r28 ? 0 : -1))
            if (r2 != 0) goto L493
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r2 = r2.s()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r3 = "Too many error events logged. appId, count"
            Re.n0 r4 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1e6
            long r5 = r0.f18097d     // Catch: java.lang.Throwable -> L1e6
            java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L1e6
            r2.c(r3, r4, r0)     // Catch: java.lang.Throwable -> L1e6
        L493:
            Re.o r0 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r0.z0()     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()
            r0.x0()
            return
        L4a2:
            r8 = r3
        L4a3:
            android.os.Bundle r0 = r9.b0()     // Catch: java.lang.Throwable -> L1e6
            Re.o4 r3 = r1.h0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r4 = "_o"
            r3.E(r0, r4, r7)     // Catch: java.lang.Throwable -> L1e6
            Re.o4 r3 = r1.h0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r4 = r2.f17953f0     // Catch: java.lang.Throwable -> L1e6
            boolean r3 = r3.k0(r12, r4)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r4 = "_r"
            if (r3 == 0) goto L4d6
            Re.o4 r3 = r1.h0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r9 = "_dbg"
            java.lang.Long r10 = java.lang.Long.valueOf(r28)     // Catch: java.lang.Throwable -> L1e6
            r3.E(r0, r9, r10)     // Catch: java.lang.Throwable -> L1e6
            Re.o4 r3 = r1.h0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.Long r9 = java.lang.Long.valueOf(r28)     // Catch: java.lang.Throwable -> L1e6
            r3.E(r0, r4, r9)     // Catch: java.lang.Throwable -> L1e6
        L4d6:
            java.lang.String r3 = "_s"
            boolean r3 = r3.equals(r13)     // Catch: java.lang.Throwable -> L1e6
            if (r3 == 0) goto L4f9
            Re.o r3 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r9 = r43
            Re.l4 r3 = r3.j0(r11, r9)     // Catch: java.lang.Throwable -> L1e6
            if (r3 == 0) goto L4f9
            java.lang.Object r10 = r3.f17985e     // Catch: java.lang.Throwable -> L1e6
            boolean r10 = r10 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L1e6
            if (r10 == 0) goto L4f9
            Re.o4 r10 = r1.h0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.Object r3 = r3.f17985e     // Catch: java.lang.Throwable -> L1e6
            r10.E(r0, r9, r3)     // Catch: java.lang.Throwable -> L1e6
        L4f9:
            Re.j r3 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Boolean> r9 = Re.I.f17368g1     // Catch: java.lang.Throwable -> L1e6
            r10 = 0
            boolean r3 = r3.r(r10, r9)     // Catch: java.lang.Throwable -> L1e6
            if (r3 == 0) goto L52c
            java.lang.String r3 = "am"
            boolean r3 = java.util.Objects.equals(r7, r3)     // Catch: java.lang.Throwable -> L1e6
            if (r3 == 0) goto L52c
            java.lang.String r3 = "_ai"
            boolean r3 = r13.equals(r3)     // Catch: java.lang.Throwable -> L1e6
            if (r3 == 0) goto L52c
            java.lang.Object r3 = r0.get(r14)     // Catch: java.lang.Throwable -> L1e6
            if (r3 == 0) goto L52c
            boolean r7 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1e6
            if (r7 == 0) goto L52c
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L1e6 java.lang.NumberFormatException -> L52c
            double r9 = java.lang.Double.parseDouble(r3)     // Catch: java.lang.Throwable -> L1e6 java.lang.NumberFormatException -> L52c
            r0.remove(r14)     // Catch: java.lang.Throwable -> L1e6 java.lang.NumberFormatException -> L52c
            r0.putDouble(r14, r9)     // Catch: java.lang.Throwable -> L1e6 java.lang.NumberFormatException -> L52c
        L52c:
            Re.o r3 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            long r9 = r3.t(r12)     // Catch: java.lang.Throwable -> L1e6
            int r3 = (r9 > r44 ? 1 : (r9 == r44 ? 0 : -1))
            if (r3 <= 0) goto L54d
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r3 = r3.u()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r7 = "Data lost. Too many events stored on disk, deleted. appId"
            Re.n0 r13 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1e6
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L1e6
            r3.c(r7, r13, r9)     // Catch: java.lang.Throwable -> L1e6
        L54d:
            Re.D r18 = new Re.D     // Catch: java.lang.Throwable -> L1e6
            Re.R0 r3 = r1.f17778x     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r7 = r6.f17261c     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r9 = r6.f17259a     // Catch: java.lang.Throwable -> L1e6
            long r13 = r6.f17262d     // Catch: java.lang.Throwable -> L1e6
            r25 = 0
            r27 = r0
            r19 = r3
            r20 = r7
            r22 = r9
            r21 = r12
            r23 = r13
            r18.<init>(r19, r20, r21, r22, r23, r25, r27)     // Catch: java.lang.Throwable -> L1e6
            r0 = r18
            java.lang.String r3 = r0.f17213b     // Catch: java.lang.Throwable -> L1e6
            Re.o r6 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r7 = r42
            Re.C r6 = r6.g0(r7, r12, r3)     // Catch: java.lang.Throwable -> L1e6
            if (r6 != 0) goto L5f8
            Re.o r6 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            long r9 = r6.e0(r12)     // Catch: java.lang.Throwable -> L1e6
            Re.j r6 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            r6.getClass()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Integer> r13 = Re.I.f17338V     // Catch: java.lang.Throwable -> L1e6
            int r6 = r6.m(r12, r13)     // Catch: java.lang.Throwable -> L1e6
            r14 = 2000(0x7d0, float:2.803E-42)
            int r6 = java.lang.Math.min(r6, r14)     // Catch: java.lang.Throwable -> L1e6
            r15 = 500(0x1f4, float:7.0E-43)
            int r6 = java.lang.Math.max(r6, r15)     // Catch: java.lang.Throwable -> L1e6
            long r14 = (long) r6     // Catch: java.lang.Throwable -> L1e6
            int r6 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r6 < 0) goto L5ee
            if (r5 == 0) goto L5ee
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L1e6
            Re.o0 r0 = r0.s()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r2 = "Too many event names used, ignoring event. appId, name, supported count"
            Re.n0 r4 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L1e6
            Re.f0 r5 = r41.q()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r3 = r5.c(r3)     // Catch: java.lang.Throwable -> L1e6
            Re.j r5 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            r5.getClass()     // Catch: java.lang.Throwable -> L1e6
            int r5 = r5.m(r12, r13)     // Catch: java.lang.Throwable -> L1e6
            r6 = 2000(0x7d0, float:2.803E-42)
            int r5 = java.lang.Math.min(r5, r6)     // Catch: java.lang.Throwable -> L1e6
            r6 = 500(0x1f4, float:7.0E-43)
            int r5 = java.lang.Math.max(r5, r6)     // Catch: java.lang.Throwable -> L1e6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L1e6
            r0.d(r2, r4, r3, r5)     // Catch: java.lang.Throwable -> L1e6
            r1.h0()     // Catch: java.lang.Throwable -> L1e6
            r20 = 8
            r21 = 0
            r22 = 0
            r23 = 0
            r18 = r8
            r19 = r12
            Re.o4.A(r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L1e6
            Re.o r0 = r1.a0()
            r0.x0()
            return
        L5ee:
            Re.C r5 = new Re.C     // Catch: java.lang.Throwable -> L1e6
            long r9 = r0.f17215d     // Catch: java.lang.Throwable -> L1e6
            r5.<init>(r12, r3, r9)     // Catch: java.lang.Throwable -> L1e6
            r3 = r41
            goto L606
        L5f8:
            long r9 = r6.f17200f     // Catch: java.lang.Throwable -> L1e6
            r3 = r41
            Re.D r0 = r0.a(r3, r9)     // Catch: java.lang.Throwable -> L1e6
            long r9 = r0.f17215d     // Catch: java.lang.Throwable -> L1e6
            Re.C r5 = r6.a(r9)     // Catch: java.lang.Throwable -> L1e6
        L606:
            Re.o r6 = r1.a0()     // Catch: java.lang.Throwable -> L1e6
            r6.I(r7, r5)     // Catch: java.lang.Throwable -> L1e6
            Re.O0 r5 = r1.k()     // Catch: java.lang.Throwable -> L1e6
            r5.g()     // Catch: java.lang.Throwable -> L1e6
            r1.j0()     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r5 = r0.f17212a     // Catch: java.lang.Throwable -> L1e6
            p283ne.C5538m.e(r5)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r5 = r0.f17212a     // Catch: java.lang.Throwable -> L1e6
            boolean r5 = r5.equals(r11)     // Catch: java.lang.Throwable -> L1e6
            p283ne.C5538m.b(r5)     // Catch: java.lang.Throwable -> L1e6
            com.google.android.gms.internal.measurement.O1$a r5 = com.google.android.gms.internal.measurement.O1.p2()     // Catch: java.lang.Throwable -> L1e6
            r5.N()     // Catch: java.lang.Throwable -> L1e6
            r5.Z()     // Catch: java.lang.Throwable -> L1e6
            boolean r6 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Throwable -> L1e6
            if (r6 != 0) goto L638
            r5.x(r11)     // Catch: java.lang.Throwable -> L1e6
        L638:
            boolean r6 = android.text.TextUtils.isEmpty(r40)     // Catch: java.lang.Throwable -> L1e6
            if (r6 != 0) goto L644
            r6 = r40
            r5.E(r6)     // Catch: java.lang.Throwable -> L1e6
            goto L646
        L644:
            r6 = r40
        L646:
            boolean r7 = android.text.TextUtils.isEmpty(r39)     // Catch: java.lang.Throwable -> L1e6
            if (r7 != 0) goto L652
            r7 = r39
            r5.H(r7)     // Catch: java.lang.Throwable -> L1e6
            goto L654
        L652:
            r7 = r39
        L654:
            boolean r9 = android.text.TextUtils.isEmpty(r38)     // Catch: java.lang.Throwable -> L1e6
            if (r9 != 0) goto L660
            r9 = r38
            r5.c0(r9)     // Catch: java.lang.Throwable -> L1e6
            goto L662
        L660:
            r9 = r38
        L662:
            r12 = -2147483648(0xffffffff80000000, double:NaN)
            long r14 = r2.f17960k
            int r10 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r10 == 0) goto L66f
            int r10 = (int) r14
            r5.F(r10)     // Catch: java.lang.Throwable -> L1e6
        L66f:
            r12 = r36
            r5.J(r12)     // Catch: java.lang.Throwable -> L1e6
            boolean r10 = android.text.TextUtils.isEmpty(r35)     // Catch: java.lang.Throwable -> L1e6
            if (r10 != 0) goto L680
            r10 = r35
            r5.V(r10)     // Catch: java.lang.Throwable -> L1e6
            goto L682
        L680:
            r10 = r35
        L682:
            p283ne.C5538m.h(r11)     // Catch: java.lang.Throwable -> L1e6
            r38 = r9
            Re.y1 r9 = r1.M(r11)     // Catch: java.lang.Throwable -> L1e6
            r40 = r6
            r36 = r12
            r12 = r34
            r13 = 100
            Re.y1 r6 = Re.C2007y1.c(r13, r12)     // Catch: java.lang.Throwable -> L1e6
            Re.y1 r6 = r9.d(r6)     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r9 = r6.k()     // Catch: java.lang.Throwable -> L1e6
            r5.K(r9)     // Catch: java.lang.Throwable -> L1e6
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r5.f53885b     // Catch: java.lang.Throwable -> L1e6
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9     // Catch: java.lang.Throwable -> L1e6
            java.lang.String r9 = r9.T()     // Catch: java.lang.Throwable -> L1e6
            boolean r9 = r9.isEmpty()     // Catch: java.lang.Throwable -> L1e6
            if (r9 == 0) goto L6bb
            boolean r9 = android.text.TextUtils.isEmpty(r32)     // Catch: java.lang.Throwable -> L1e6
            if (r9 != 0) goto L6bb
            r9 = r32
            r5.t(r9)     // Catch: java.lang.Throwable -> L1e6
        L6bb:
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: java.lang.Throwable -> L1e6
            Re.j r9 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Boolean> r13 = Re.I.f17337U0     // Catch: java.lang.Throwable -> L1e6
            boolean r9 = r9.r(r11, r13)     // Catch: java.lang.Throwable -> L1e6
            if (r9 == 0) goto L772
            r1.h0()     // Catch: java.lang.Throwable -> L1e6
            boolean r9 = Re.o4.j0(r11)     // Catch: java.lang.Throwable -> L1e6
            if (r9 == 0) goto L772
            int r9 = r2.f17949d0     // Catch: java.lang.Throwable -> L1e6
            r5.C(r9)     // Catch: java.lang.Throwable -> L1e6
            r18 = r14
            long r13 = r2.f17951e0     // Catch: java.lang.Throwable -> L1e6
            Re.y1$a r9 = Re.C2007y1.a.zza     // Catch: java.lang.Throwable -> L1e6
            boolean r6 = r6.i(r9)     // Catch: java.lang.Throwable -> L1e6
            r20 = 32
            if (r6 != 0) goto L6f0
            int r6 = (r13 > r44 ? 1 : (r13 == r44 ? 0 : -1))
            if (r6 == 0) goto L6f0
            r22 = -2
            long r13 = r13 & r22
            long r13 = r13 | r20
        L6f0:
            int r6 = (r13 > r28 ? 1 : (r13 == r28 ? 0 : -1))
            if (r6 != 0) goto L6f7
            r6 = r33
            goto L6f8
        L6f7:
            r6 = 0
        L6f8:
            r5.s(r6)     // Catch: java.lang.Throwable -> L1e6
            int r6 = (r13 > r44 ? 1 : (r13 == r44 ? 0 : -1))
            if (r6 == 0) goto L774
            com.google.android.gms.internal.measurement.G1$a r6 = com.google.android.gms.internal.measurement.G1.t()     // Catch: java.lang.Throwable -> L1e6
            long r22 = r13 & r28
            int r9 = (r22 > r44 ? 1 : (r22 == r44 ? 0 : -1))
            if (r9 == 0) goto L70c
            r9 = r33
            goto L70d
        L70c:
            r9 = 0
        L70d:
            r6.o(r9)     // Catch: java.lang.Throwable -> L1e6
            r22 = 2
            long r22 = r13 & r22
            int r9 = (r22 > r44 ? 1 : (r22 == r44 ? 0 : -1))
            if (r9 == 0) goto L71b
            r9 = r33
            goto L71c
        L71b:
            r9 = 0
        L71c:
            r6.q(r9)     // Catch: java.lang.Throwable -> L1e6
            r22 = 4
            long r22 = r13 & r22
            int r9 = (r22 > r44 ? 1 : (r22 == r44 ? 0 : -1))
            if (r9 == 0) goto L72a
            r9 = r33
            goto L72b
        L72a:
            r9 = 0
        L72b:
            r6.r(r9)     // Catch: java.lang.Throwable -> L1e6
            r22 = 8
            long r22 = r13 & r22
            int r9 = (r22 > r44 ? 1 : (r22 == r44 ? 0 : -1))
            if (r9 == 0) goto L739
            r9 = r33
            goto L73a
        L739:
            r9 = 0
        L73a:
            r6.s(r9)     // Catch: java.lang.Throwable -> L1e6
            r22 = 16
            long r22 = r13 & r22
            int r9 = (r22 > r44 ? 1 : (r22 == r44 ? 0 : -1))
            if (r9 == 0) goto L748
            r9 = r33
            goto L749
        L748:
            r9 = 0
        L749:
            r6.n(r9)     // Catch: java.lang.Throwable -> L1e6
            long r20 = r13 & r20
            int r9 = (r20 > r44 ? 1 : (r20 == r44 ? 0 : -1))
            if (r9 == 0) goto L755
            r9 = r33
            goto L756
        L755:
            r9 = 0
        L756:
            r6.m(r9)     // Catch: java.lang.Throwable -> L1e6
            r20 = 64
            long r13 = r13 & r20
            int r9 = (r13 > r44 ? 1 : (r13 == r44 ? 0 : -1))
            if (r9 == 0) goto L764
            r9 = r33
            goto L765
        L764:
            r9 = 0
        L765:
            r6.p(r9)     // Catch: java.lang.Throwable -> L1e6
            com.google.android.gms.internal.measurement.t3 r6 = r6.i()     // Catch: java.lang.Throwable -> L1e6
            com.google.android.gms.internal.measurement.G1 r6 = (com.google.android.gms.internal.measurement.G1) r6     // Catch: java.lang.Throwable -> L1e6
            r5.o(r6)     // Catch: java.lang.Throwable -> L1e6
            goto L774
        L772:
            r18 = r14
        L774:
            long r13 = r2.f17952f     // Catch: java.lang.Throwable -> L1e6
            int r6 = (r13 > r44 ? 1 : (r13 == r44 ? 0 : -1))
            if (r6 == 0) goto L77d
            r5.D(r13)     // Catch: java.lang.Throwable -> L1e6
        L77d:
            long r13 = r2.f17935T     // Catch: java.lang.Throwable -> L1e6
            r5.G(r13)     // Catch: java.lang.Throwable -> L1e6
            Re.j4 r6 = r1.g0()     // Catch: java.lang.Throwable -> L1e6
            java.util.ArrayList r6 = r6.W()     // Catch: java.lang.Throwable -> L1e6
            if (r6 == 0) goto L78f
            r5.A(r6)     // Catch: java.lang.Throwable -> L1e6
        L78f:
            Re.j r6 = r1.Y()     // Catch: java.lang.Throwable -> L1e6
            Re.S<java.lang.Boolean> r9 = Re.I.f17382l1     // Catch: java.lang.Throwable -> L1e6
            r13 = 0
            boolean r6 = r6.r(r13, r9)     // Catch: java.lang.Throwable -> L1e6
            if (r6 == 0) goto L79f
            r5.S()     // Catch: java.lang.Throwable -> L1e6
        L79f:
            Re.y1 r6 = r1.M(r11)     // Catch: java.lang.Throwable -> L1e6
            r13 = 100
            Re.y1 r9 = Re.C2007y1.c(r13, r12)     // Catch: java.lang.Throwable -> L1e6
            Re.y1 r6 = r6.d(r9)     // Catch: java.lang.Throwable -> L1e6
            Re.y1$a r9 = Re.C2007y1.a.zza     // Catch: java.lang.Throwable -> L1e6
            boolean r12 = r6.i(r9)     // Catch: java.lang.Throwable -> L1e6
            boolean r13 = r2.f17931H
            if (r12 == 0) goto L877
            if (r13 == 0) goto L877
            Re.t3 r12 = r1.f17773j     // Catch: java.lang.Throwable -> L84e
            r12.getClass()     // Catch: java.lang.Throwable -> L84e
            boolean r14 = r6.i(r9)     // Catch: java.lang.Throwable -> L84e
            if (r14 == 0) goto L7c9
            android.util.Pair r12 = r12.q(r11)     // Catch: java.lang.Throwable -> L84e
            goto L7d2
        L7c9:
            android.util.Pair r12 = new android.util.Pair     // Catch: java.lang.Throwable -> L84e
            java.lang.Boolean r14 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L84e
            java.lang.String r15 = ""
            r12.<init>(r15, r14)     // Catch: java.lang.Throwable -> L84e
        L7d2:
            java.lang.Object r14 = r12.first     // Catch: java.lang.Throwable -> L84e
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14     // Catch: java.lang.Throwable -> L84e
            boolean r14 = android.text.TextUtils.isEmpty(r14)     // Catch: java.lang.Throwable -> L84e
            if (r14 != 0) goto L877
            if (r13 == 0) goto L877
            java.lang.Object r14 = r12.first     // Catch: java.lang.Throwable -> L84e
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Throwable -> L84e
            r5.a0(r14)     // Catch: java.lang.Throwable -> L84e
            java.lang.Object r14 = r12.second     // Catch: java.lang.Throwable -> L84e
            if (r14 == 0) goto L7f2
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L1e6
            boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L1e6
            r5.B(r14)     // Catch: java.lang.Throwable -> L1e6
        L7f2:
            java.lang.String r14 = r0.f17213b     // Catch: java.lang.Throwable -> L84e
            java.lang.String r15 = "_fx"
            boolean r14 = r14.equals(r15)     // Catch: java.lang.Throwable -> L84e
            if (r14 != 0) goto L877
            java.lang.Object r12 = r12.first     // Catch: java.lang.Throwable -> L84e
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> L84e
            java.lang.String r14 = "00000000-0000-0000-0000-000000000000"
            boolean r12 = r12.equals(r14)     // Catch: java.lang.Throwable -> L84e
            if (r12 != 0) goto L877
            Re.o r12 = r1.a0()     // Catch: java.lang.Throwable -> L84e
            Re.P r12 = r12.h0(r11)     // Catch: java.lang.Throwable -> L84e
            if (r12 == 0) goto L877
            Re.R0 r14 = r12.f17527a
            Re.O0 r15 = r14.f17601k     // Catch: java.lang.Throwable -> L84e
            Re.R0.h(r15)     // Catch: java.lang.Throwable -> L84e
            r15.g()     // Catch: java.lang.Throwable -> L84e
            boolean r15 = r12.f17550z     // Catch: java.lang.Throwable -> L84e
            if (r15 == 0) goto L877
            r39 = r7
            r7 = 0
            r15 = 0
            r1.B(r11, r7, r15, r15)     // Catch: java.lang.Throwable -> L84e
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> L84e
            r7.<init>()     // Catch: java.lang.Throwable -> L84e
            Re.O0 r15 = r14.f17601k     // Catch: java.lang.Throwable -> L84e
            Re.R0.h(r15)     // Catch: java.lang.Throwable -> L84e
            r15.g()     // Catch: java.lang.Throwable -> L84e
            java.lang.Long r15 = r12.f17507A     // Catch: java.lang.Throwable -> L84e
            if (r15 == 0) goto L853
            r20 = r15
            java.lang.String r15 = "_pfo"
            r47 = r9
            r35 = r10
            long r9 = r20.longValue()     // Catch: java.lang.Throwable -> L84e
            r1 = r44
            long r9 = java.lang.Math.max(r1, r9)     // Catch: java.lang.Throwable -> L84e
            r7.putLong(r15, r9)     // Catch: java.lang.Throwable -> L84e
            goto L857
        L84e:
            r0 = move-exception
            r3 = r46
            goto Ladd
        L853:
            r47 = r9
            r35 = r10
        L857:
            Re.O0 r1 = r14.f17601k     // Catch: java.lang.Throwable -> L84e
            Re.R0.h(r1)     // Catch: java.lang.Throwable -> L84e
            r1.g()     // Catch: java.lang.Throwable -> L84e
            java.lang.Long r1 = r12.f17508B     // Catch: java.lang.Throwable -> L84e
            if (r1 == 0) goto L86c
            java.lang.String r2 = "_uwa"
            long r9 = r1.longValue()     // Catch: java.lang.Throwable -> L84e
            r7.putLong(r2, r9)     // Catch: java.lang.Throwable -> L84e
        L86c:
            r1 = r28
            r7.putLong(r4, r1)     // Catch: java.lang.Throwable -> L84e
            java.lang.String r1 = "_fx"
            r8.p(r11, r1, r7)     // Catch: java.lang.Throwable -> L84e
            goto L87d
        L877:
            r39 = r7
            r47 = r9
            r35 = r10
        L87d:
            Re.A r1 = r3.n()     // Catch: java.lang.Throwable -> L84e
            r1.h()     // Catch: java.lang.Throwable -> L84e
            java.lang.String r1 = android.os.Build.MODEL     // Catch: java.lang.Throwable -> L84e
            r5.P()     // Catch: java.lang.Throwable -> L84e
            Re.A r1 = r3.n()     // Catch: java.lang.Throwable -> L84e
            r1.h()     // Catch: java.lang.Throwable -> L84e
            java.lang.String r1 = android.os.Build.VERSION.RELEASE     // Catch: java.lang.Throwable -> L84e
            r5.k()     // Catch: java.lang.Throwable -> L84e
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r5.f53885b     // Catch: java.lang.Throwable -> L84e
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L84e
            com.google.android.gms.internal.measurement.O1.d2(r2, r1)     // Catch: java.lang.Throwable -> L84e
            Re.A r1 = r3.n()     // Catch: java.lang.Throwable -> L84e
            long r1 = r1.m()     // Catch: java.lang.Throwable -> L84e
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L84e
            r5.Q(r1)     // Catch: java.lang.Throwable -> L84e
            Re.A r1 = r3.n()     // Catch: java.lang.Throwable -> L84e
            java.lang.String r1 = r1.n()     // Catch: java.lang.Throwable -> L84e
            r5.e0(r1)     // Catch: java.lang.Throwable -> L84e
            r2 = r48
            long r7 = r2.f17943a0     // Catch: java.lang.Throwable -> L84e
            r5.R(r7)     // Catch: java.lang.Throwable -> L84e
            boolean r1 = r3.i()     // Catch: java.lang.Throwable -> L84e
            if (r1 == 0) goto L8d6
            r5.f0()     // Catch: java.lang.Throwable -> L84e
            r12 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> L84e
            if (r1 == 0) goto L8cb
            goto L8d6
        L8cb:
            r5.k()     // Catch: java.lang.Throwable -> L84e
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r5.f53885b     // Catch: java.lang.Throwable -> L84e
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0     // Catch: java.lang.Throwable -> L84e
            com.google.android.gms.internal.measurement.O1.K1(r0, r12)     // Catch: java.lang.Throwable -> L84e
            throw r12     // Catch: java.lang.Throwable -> L84e
        L8d6:
            Re.o r1 = r46.a0()     // Catch: java.lang.Throwable -> L84e
            Re.P r1 = r1.h0(r11)     // Catch: java.lang.Throwable -> L84e
            if (r1 != 0) goto L944
            Re.P r1 = new Re.P     // Catch: java.lang.Throwable -> L84e
            r1.<init>(r3, r11)     // Catch: java.lang.Throwable -> L84e
            r3 = r46
            java.lang.String r7 = r3.m(r6)     // Catch: java.lang.Throwable -> L90c
            r1.q(r7)     // Catch: java.lang.Throwable -> L90c
            java.lang.String r7 = r2.l     // Catch: java.lang.Throwable -> L90c
            r1.A(r7)     // Catch: java.lang.Throwable -> L90c
            r10 = r35
            r1.C(r10)     // Catch: java.lang.Throwable -> L90c
            r7 = r47
            boolean r7 = r6.i(r7)     // Catch: java.lang.Throwable -> L90c
            if (r7 == 0) goto L909
            Re.t3 r7 = r3.f17773j     // Catch: java.lang.Throwable -> L90c
            java.lang.String r7 = r7.p(r11, r13)     // Catch: java.lang.Throwable -> L90c
            r1.G(r7)     // Catch: java.lang.Throwable -> L90c
        L909:
            r7 = 0
            goto L90f
        L90c:
            r0 = move-exception
            goto Ladd
        L90f:
            r1.Q(r7)     // Catch: java.lang.Throwable -> L90c
            r1.R(r7)     // Catch: java.lang.Throwable -> L90c
            r1.P(r7)     // Catch: java.lang.Throwable -> L90c
            r7 = r39
            r1.x(r7)     // Catch: java.lang.Throwable -> L90c
            r7 = r18
            r1.p(r7)     // Catch: java.lang.Throwable -> L90c
            r7 = r40
            r1.u(r7)     // Catch: java.lang.Throwable -> L90c
            r12 = r36
            r1.M(r12)     // Catch: java.lang.Throwable -> L90c
            long r7 = r2.f17952f     // Catch: java.lang.Throwable -> L90c
            r1.J(r7)     // Catch: java.lang.Throwable -> L90c
            r7 = r31
            r1.r(r7)     // Catch: java.lang.Throwable -> L90c
            long r7 = r2.f17935T     // Catch: java.lang.Throwable -> L90c
            r1.K(r7)     // Catch: java.lang.Throwable -> L90c
            Re.o r2 = r3.a0()     // Catch: java.lang.Throwable -> L90c
            r15 = 0
            r2.D(r1, r15)     // Catch: java.lang.Throwable -> L90c
            goto L947
        L944:
            r15 = 0
            r3 = r46
        L947:
            boolean r2 = r6.m()     // Catch: java.lang.Throwable -> L90c
            if (r2 == 0) goto L961
            java.lang.String r2 = r1.g()     // Catch: java.lang.Throwable -> L90c
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L90c
            if (r2 != 0) goto L961
            java.lang.String r2 = r1.g()     // Catch: java.lang.Throwable -> L90c
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L90c
            r5.z(r2)     // Catch: java.lang.Throwable -> L90c
        L961:
            java.lang.String r2 = r1.i()     // Catch: java.lang.Throwable -> L90c
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L90c
            if (r2 != 0) goto L975
            java.lang.String r2 = r1.i()     // Catch: java.lang.Throwable -> L90c
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L90c
            r5.U(r2)     // Catch: java.lang.Throwable -> L90c
        L975:
            Re.o r2 = r3.a0()     // Catch: java.lang.Throwable -> L90c
            java.util.List r2 = r2.s0(r11)     // Catch: java.lang.Throwable -> L90c
            r6 = r15
        L97e:
            int r7 = r2.size()     // Catch: java.lang.Throwable -> L90c
            if (r6 >= r7) goto La22
            com.google.android.gms.internal.measurement.T1$a r7 = com.google.android.gms.internal.measurement.T1.F()     // Catch: java.lang.Throwable -> L90c
            java.lang.Object r8 = r2.get(r6)     // Catch: java.lang.Throwable -> L90c
            Re.l4 r8 = (Re.l4) r8     // Catch: java.lang.Throwable -> L90c
            java.lang.String r8 = r8.f17983c     // Catch: java.lang.Throwable -> L90c
            r7.k()     // Catch: java.lang.Throwable -> L90c
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r7.f53885b     // Catch: java.lang.Throwable -> L90c
            com.google.android.gms.internal.measurement.T1 r9 = (com.google.android.gms.internal.measurement.T1) r9     // Catch: java.lang.Throwable -> L90c
            com.google.android.gms.internal.measurement.T1.w(r9, r8)     // Catch: java.lang.Throwable -> L90c
            java.lang.Object r8 = r2.get(r6)     // Catch: java.lang.Throwable -> L90c
            Re.l4 r8 = (Re.l4) r8     // Catch: java.lang.Throwable -> L90c
            long r8 = r8.f17984d     // Catch: java.lang.Throwable -> L90c
            r7.k()     // Catch: java.lang.Throwable -> L90c
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r7.f53885b     // Catch: java.lang.Throwable -> L90c
            com.google.android.gms.internal.measurement.T1 r10 = (com.google.android.gms.internal.measurement.T1) r10     // Catch: java.lang.Throwable -> L90c
            com.google.android.gms.internal.measurement.T1.A(r10, r8)     // Catch: java.lang.Throwable -> L90c
            Re.j4 r8 = r3.g0()     // Catch: java.lang.Throwable -> L90c
            java.lang.Object r9 = r2.get(r6)     // Catch: java.lang.Throwable -> L90c
            Re.l4 r9 = (Re.l4) r9     // Catch: java.lang.Throwable -> L90c
            java.lang.Object r9 = r9.f17985e     // Catch: java.lang.Throwable -> L90c
            r8.K(r7, r9)     // Catch: java.lang.Throwable -> L90c
            r5.q(r7)     // Catch: java.lang.Throwable -> L90c
            java.lang.String r7 = "_sid"
            java.lang.Object r8 = r2.get(r6)     // Catch: java.lang.Throwable -> L90c
            Re.l4 r8 = (Re.l4) r8     // Catch: java.lang.Throwable -> L90c
            java.lang.String r8 = r8.f17983c     // Catch: java.lang.Throwable -> L90c
            boolean r7 = r7.equals(r8)     // Catch: java.lang.Throwable -> L90c
            if (r7 == 0) goto La1a
            Re.R0 r7 = r1.f17527a     // Catch: java.lang.Throwable -> L90c
            Re.O0 r7 = r7.f17601k     // Catch: java.lang.Throwable -> L90c
            Re.R0.h(r7)     // Catch: java.lang.Throwable -> L90c
            r7.g()     // Catch: java.lang.Throwable -> L90c
            long r7 = r1.f17548x     // Catch: java.lang.Throwable -> L90c
            r44 = 0
            int r7 = (r7 > r44 ? 1 : (r7 == r44 ? 0 : -1))
            if (r7 == 0) goto La1a
            Re.j4 r7 = r3.g0()     // Catch: java.lang.Throwable -> L90c
            boolean r8 = android.text.TextUtils.isEmpty(r38)     // Catch: java.lang.Throwable -> L90c
            if (r8 == 0) goto L9ef
            r9 = r38
            r7 = 0
            goto L9ff
        L9ef:
            java.lang.String r8 = "UTF-8"
            java.nio.charset.Charset r8 = java.nio.charset.Charset.forName(r8)     // Catch: java.lang.Throwable -> L90c
            r9 = r38
            byte[] r8 = r9.getBytes(r8)     // Catch: java.lang.Throwable -> L90c
            long r7 = r7.q(r8)     // Catch: java.lang.Throwable -> L90c
        L9ff:
            Re.R0 r10 = r1.f17527a     // Catch: java.lang.Throwable -> L90c
            Re.O0 r10 = r10.f17601k     // Catch: java.lang.Throwable -> L90c
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> L90c
            r10.g()     // Catch: java.lang.Throwable -> L90c
            long r10 = r1.f17548x     // Catch: java.lang.Throwable -> L90c
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto La1c
            r5.k()     // Catch: java.lang.Throwable -> L90c
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r5.f53885b     // Catch: java.lang.Throwable -> L90c
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.lang.Throwable -> L90c
            com.google.android.gms.internal.measurement.O1.Q1(r7)     // Catch: java.lang.Throwable -> L90c
            goto La1c
        La1a:
            r9 = r38
        La1c:
            int r6 = r6 + 1
            r38 = r9
            goto L97e
        La22:
            Re.o r1 = r3.a0()     // Catch: java.lang.Throwable -> L90c java.io.IOException -> La96
            com.google.android.gms.internal.measurement.t3 r2 = r5.i()     // Catch: java.lang.Throwable -> L90c java.io.IOException -> La96
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2     // Catch: java.lang.Throwable -> L90c java.io.IOException -> La96
            long r1 = r1.s(r2)     // Catch: java.lang.Throwable -> L90c java.io.IOException -> La96
            Re.o r5 = r3.a0()     // Catch: java.lang.Throwable -> L90c
            Re.F r6 = r0.f17217f     // Catch: java.lang.Throwable -> L90c
            if (r6 == 0) goto La8b
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L90c
        La3c:
            r7 = r6
            Re.E r7 = (Re.E) r7     // Catch: java.lang.Throwable -> L90c
            boolean r8 = r7.hasNext()     // Catch: java.lang.Throwable -> L90c
            if (r8 == 0) goto La54
            java.lang.Object r7 = r7.next()     // Catch: java.lang.Throwable -> L90c
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L90c
            boolean r7 = r4.equals(r7)     // Catch: java.lang.Throwable -> L90c
            if (r7 == 0) goto La3c
        La51:
            r15 = r33
            goto La8b
        La54:
            Re.G0 r4 = r3.e0()     // Catch: java.lang.Throwable -> L90c
            java.lang.String r6 = r0.f17212a     // Catch: java.lang.Throwable -> L90c
            java.lang.String r7 = r0.f17213b     // Catch: java.lang.Throwable -> L90c
            boolean r4 = r4.B(r6, r7)     // Catch: java.lang.Throwable -> L90c
            Re.o r6 = r3.a0()     // Catch: java.lang.Throwable -> L90c
            long r7 = r3.l0()     // Catch: java.lang.Throwable -> L90c
            java.lang.String r9 = r0.f17212a     // Catch: java.lang.Throwable -> L90c
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            Re.s r6 = r6.w(r7, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L90c
            if (r4 == 0) goto La8b
            long r6 = r6.f18098e     // Catch: java.lang.Throwable -> L90c
            Re.j r4 = r3.Y()     // Catch: java.lang.Throwable -> L90c
            java.lang.String r8 = r0.f17212a     // Catch: java.lang.Throwable -> L90c
            r4.getClass()     // Catch: java.lang.Throwable -> L90c
            Re.S<java.lang.Integer> r9 = Re.I.f17392p     // Catch: java.lang.Throwable -> L90c
            int r4 = r4.m(r8, r9)     // Catch: java.lang.Throwable -> L90c
            long r8 = (long) r4     // Catch: java.lang.Throwable -> L90c
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 >= 0) goto La8b
            goto La51
        La8b:
            boolean r0 = r5.Q(r0, r1, r15)     // Catch: java.lang.Throwable -> L90c
            if (r0 == 0) goto Laac
            r1 = 0
            r3.f17746L = r1     // Catch: java.lang.Throwable -> L90c
            goto Laac
        La96:
            r0 = move-exception
            Re.m0 r1 = r3.j()     // Catch: java.lang.Throwable -> L90c
            Re.o0 r1 = r1.s()     // Catch: java.lang.Throwable -> L90c
            java.lang.String r2 = "Data loss. Failed to insert raw event metadata. appId"
            java.lang.String r4 = r5.f0()     // Catch: java.lang.Throwable -> L90c
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L90c
            r1.c(r2, r4, r0)     // Catch: java.lang.Throwable -> L90c
        Laac:
            Re.o r0 = r3.a0()     // Catch: java.lang.Throwable -> L90c
            r0.z0()     // Catch: java.lang.Throwable -> L90c
            Re.o r0 = r3.a0()
            r0.x0()
            r3.K()
            Re.m0 r0 = r3.j()
            Re.o0 r0 = r0.t()
            long r1 = java.lang.System.nanoTime()
            long r1 = r1 - r16
            r3 = 500000(0x7a120, double:2.47033E-318)
            long r1 = r1 + r3
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 / r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "Background event processing time, ms"
            r0.a(r1, r2)
            return
        Ladd:
            Re.o r1 = r3.a0()
            r1.x0()
            throw r0
    }

    public final Re.C2005y W(java.lang.String r4) {
            r3 = this;
            F9.k.f(r3)
            java.util.HashMap r0 = r3.f17765e0
            java.lang.Object r1 = r0.get(r4)
            Re.y r1 = (Re.C2005y) r1
            if (r1 != 0) goto L2d
            Re.o r3 = r3.f17760c
            t(r3)
            p283ne.C5538m.h(r4)
            r3.g()
            r3.m()
            java.lang.String[] r1 = new java.lang.String[]{r4}
            java.lang.String r2 = "select dma_consent_settings from consent_settings where app_id=? limit 1;"
            java.lang.String r3 = r3.z(r2, r1)
            Re.y r3 = Re.C2005y.b(r3)
            r0.put(r4, r3)
            return r3
        L2d:
            return r1
    }

    public final void X(Re.k4 r33) {
            r32 = this;
            r1 = r32
            r2 = r33
            java.lang.String r3 = "_sysu"
            java.lang.String r4 = "_sys"
            java.lang.String r5 = "_pfo"
            java.lang.String r6 = "com.android.vending"
            java.lang.String r0 = "_npa"
            java.lang.String r7 = "_uwa"
            java.lang.String r8 = "app_id=?"
            Re.O0 r9 = r1.k()
            r9.g()
            r1.j0()
            p283ne.C5538m.h(r2)
            java.lang.String r9 = r2.f17942a
            p283ne.C5538m.e(r9)
            boolean r10 = f0(r2)
            if (r10 != 0) goto L2b
            return
        L2b:
            Re.o r10 = r1.f17760c
            t(r10)
            Re.P r10 = r10.h0(r9)
            r11 = 0
            r12 = 0
            java.lang.String r14 = r2.f17944b
            if (r10 == 0) goto L63
            java.lang.String r15 = r10.j()
            boolean r15 = android.text.TextUtils.isEmpty(r15)
            if (r15 == 0) goto L63
            boolean r15 = android.text.TextUtils.isEmpty(r14)
            if (r15 != 0) goto L63
            r10.w(r12)
            Re.o r15 = r1.f17760c
            t(r15)
            r15.D(r10, r11)
            Re.G0 r10 = r1.f17756a
            t(r10)
            r10.g()
            F.a r10 = r10.f17268h
            r10.remove(r9)
        L63:
            boolean r10 = r2.f17956h
            if (r10 != 0) goto L6b
            r32.e(r33)
            return
        L6b:
            r15 = r12
            long r12 = r2.f17961x
            int r10 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r10 != 0) goto L7d
            se.a r10 = r1.b()
            r10.getClass()
            long r12 = java.lang.System.currentTimeMillis()
        L7d:
            r18 = r12
            Re.R0 r10 = r1.f17778x
            Re.A r12 = r10.n()
            android.content.Context r10 = r10.f17583a
            r12.g()
            r12 = 1
            int r13 = r2.f17962y
            if (r13 == 0) goto La5
            if (r13 == r12) goto La5
            Re.m0 r15 = r1.j()
            Re.n0 r11 = Re.C1947m0.m(r9)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            Re.o0 r15 = r15.f17994j
            java.lang.String r12 = "Incorrect app type, assuming installed app. appId, appType"
            r15.c(r12, r11, r13)
            r13 = 0
        La5:
            Re.o r11 = r1.f17760c
            t(r11)
            r11.v0()
            Re.o r11 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r11)     // Catch: java.lang.Throwable -> Lcd
            Re.l4 r11 = r11.j0(r9, r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.Boolean r12 = d0(r2)     // Catch: java.lang.Throwable -> Lcd
            r26 = r3
            r27 = r4
            if (r11 == 0) goto Ld0
            java.lang.String r15 = "auto"
            r28 = 1
            java.lang.String r3 = r11.f17982b     // Catch: java.lang.Throwable -> Lcd
            boolean r3 = r15.equals(r3)     // Catch: java.lang.Throwable -> Lcd
            if (r3 == 0) goto L103
            goto Ld2
        Lcd:
            r0 = move-exception
            goto L4f1
        Ld0:
            r28 = 1
        Ld2:
            if (r12 == 0) goto Lfe
            Re.i4 r17 = new Re.i4     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r21 = "_npa"
            boolean r0 = r12.booleanValue()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Le1
            r15 = r28
            goto Le3
        Le1:
            r15 = 0
        Le3:
            java.lang.Long r20 = java.lang.Long.valueOf(r15)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r22 = "auto"
            r17.<init>(r18, r20, r21, r22)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            if (r11 == 0) goto Lfa
            java.lang.Object r3 = r11.f17985e     // Catch: java.lang.Throwable -> Lcd
            java.lang.Long r4 = r0.f17892d     // Catch: java.lang.Throwable -> Lcd
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> Lcd
            if (r3 != 0) goto L103
        Lfa:
            r1.u(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            goto L103
        Lfe:
            if (r11 == 0) goto L103
            r1.z(r0, r2)     // Catch: java.lang.Throwable -> Lcd
        L103:
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r0)     // Catch: java.lang.Throwable -> Lcd
            p283ne.C5538m.h(r9)     // Catch: java.lang.Throwable -> Lcd
            Re.P r0 = r0.h0(r9)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r3 = "events"
            if (r0 == 0) goto L1c7
            r1.h0()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r11 = r0.j()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r12 = r2.f17933M     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r15 = r0.d()     // Catch: java.lang.Throwable -> Lcd
            boolean r11 = Re.o4.V(r14, r11, r12, r15)     // Catch: java.lang.Throwable -> Lcd
            if (r11 == 0) goto L1c7
            Re.m0 r11 = r1.j()     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r11 = r11.f17994j     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r12 = "New GMP App Id passed in. Removing cached database data. appId"
            java.lang.String r14 = r0.f()     // Catch: java.lang.Throwable -> Lcd
            Re.n0 r14 = Re.C1947m0.m(r14)     // Catch: java.lang.Throwable -> Lcd
            r11.a(r14, r12)     // Catch: java.lang.Throwable -> Lcd
            Re.o r11 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r11)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r12 = r0.f()     // Catch: java.lang.Throwable -> Lcd
            r11.m()     // Catch: java.lang.Throwable -> Lcd
            r11.g()     // Catch: java.lang.Throwable -> Lcd
            p283ne.C5538m.e(r12)     // Catch: java.lang.Throwable -> Lcd
            android.database.sqlite.SQLiteDatabase r0 = r11.p()     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            java.lang.String[] r14 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r0.delete(r3, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            java.lang.String r4 = "user_attributes"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "conditional_properties"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "apps"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "raw_events"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "raw_events_metadata"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "event_filters"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "property_filters"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "audience_filter_values"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "consent_settings"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "default_event_params"
            int r4 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r4
            java.lang.String r4 = "trigger_uris"
            int r0 = r0.delete(r4, r8, r14)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            int r15 = r15 + r0
            if (r15 <= 0) goto L1c6
            Re.m0 r0 = r11.j()     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            java.lang.String r4 = "Deleted application data. app, records"
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            r0.c(r4, r12, r8)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> L1b6
            goto L1c6
        L1b6:
            r0 = move-exception
            Re.m0 r4 = r11.j()     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r8 = "Error deleting application data. appId, error"
            Re.n0 r11 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> Lcd
            r4.c(r8, r11, r0)     // Catch: java.lang.Throwable -> Lcd
        L1c6:
            r0 = 0
        L1c7:
            if (r0 == 0) goto L224
            long r11 = r0.y()     // Catch: java.lang.Throwable -> Lcd
            r14 = -2147483648(0xffffffff80000000, double:NaN)
            int r4 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r4 == 0) goto L1e2
            long r11 = r0.y()     // Catch: java.lang.Throwable -> Lcd
            r16 = r14
            long r14 = r2.f17960k     // Catch: java.lang.Throwable -> Lcd
            int r4 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r4 == 0) goto L1e4
            r4 = 1
            goto L1e5
        L1e2:
            r16 = r14
        L1e4:
            r4 = 0
        L1e5:
            java.lang.String r8 = r0.h()     // Catch: java.lang.Throwable -> Lcd
            long r11 = r0.y()     // Catch: java.lang.Throwable -> Lcd
            int r0 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r0 != 0) goto L1fd
            if (r8 == 0) goto L1fd
            java.lang.String r0 = r2.f17946c     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r8.equals(r0)     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L1fd
            r0 = 1
            goto L1fe
        L1fd:
            r0 = 0
        L1fe:
            r0 = r0 | r4
            if (r0 == 0) goto L224
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lcd
            r0.<init>()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "_pv"
            r0.putString(r4, r8)     // Catch: java.lang.Throwable -> Lcd
            Re.G r17 = new Re.G     // Catch: java.lang.Throwable -> Lcd
            r21 = r18
            java.lang.String r18 = "_au"
            Re.F r4 = new Re.F     // Catch: java.lang.Throwable -> Lcd
            r4.<init>(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r20 = "auto"
            r19 = r4
            r17.<init>(r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r18 = r21
            r1.q(r0, r2)     // Catch: java.lang.Throwable -> Lcd
        L224:
            r32.e(r33)     // Catch: java.lang.Throwable -> Lcd
            if (r13 != 0) goto L235
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "_f"
            Re.C r0 = r0.g0(r3, r9, r4)     // Catch: java.lang.Throwable -> Lcd
            goto L245
        L235:
            r4 = 1
            if (r13 != r4) goto L244
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "_v"
            Re.C r0 = r0.g0(r3, r9, r4)     // Catch: java.lang.Throwable -> Lcd
            goto L245
        L244:
            r0 = 0
        L245:
            if (r0 != 0) goto L4c0
            r3 = 3600000(0x36ee80, double:1.7786363E-317)
            long r11 = r18 / r3
            long r11 = r11 + r28
            long r11 = r11 * r3
            java.lang.String r3 = "_dac"
            boolean r4 = r2.f17932L
            java.lang.String r8 = "_et"
            java.lang.String r14 = "_r"
            java.lang.String r15 = "_c"
            if (r13 != 0) goto L472
            Re.i4 r17 = new Re.i4     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r21 = "_fot"
            java.lang.Long r20 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r22 = "auto"
            r17.<init>(r18, r20, r21, r22)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r1.u(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            Re.O0 r0 = r1.k()     // Catch: java.lang.Throwable -> Lcd
            r0.g()     // Catch: java.lang.Throwable -> Lcd
            Re.C0 r0 = r1.l     // Catch: java.lang.Throwable -> Lcd
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> Lcd
            boolean r11 = r9.isEmpty()     // Catch: java.lang.Throwable -> Lcd
            Re.R0 r12 = r0.f17206a
            if (r11 == 0) goto L293
            Re.m0 r0 = r12.f17600j     // Catch: java.lang.Throwable -> Lcd
            Re.R0.h(r0)     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r0 = r0.f17995k     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r6 = "Install Referrer Reporter was called with invalid app package name"
            r0.b(r6)     // Catch: java.lang.Throwable -> Lcd
            r30 = r4
        L28f:
            r31 = r10
            goto L355
        L293:
            Re.O0 r11 = r12.f17601k     // Catch: java.lang.Throwable -> Lcd
            android.content.Context r13 = r12.f17583a
            Re.R0.h(r11)     // Catch: java.lang.Throwable -> Lcd
            r11.g()     // Catch: java.lang.Throwable -> Lcd
            boolean r11 = r0.a()     // Catch: java.lang.Throwable -> Lcd
            r30 = r4
            Re.m0 r4 = r12.f17600j
            if (r11 != 0) goto L2b2
            Re.R0.h(r4)     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r0 = r4.f17996x     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "Install Referrer Reporter is not available"
            r0.b(r4)     // Catch: java.lang.Throwable -> Lcd
            goto L28f
        L2b2:
            Re.D0 r11 = new Re.D0     // Catch: java.lang.Throwable -> Lcd
            r11.<init>(r0, r9)     // Catch: java.lang.Throwable -> Lcd
            Re.O0 r12 = r12.f17601k     // Catch: java.lang.Throwable -> Lcd
            Re.R0.h(r12)     // Catch: java.lang.Throwable -> Lcd
            r12.g()     // Catch: java.lang.Throwable -> Lcd
            android.content.Intent r12 = new android.content.Intent     // Catch: java.lang.Throwable -> Lcd
            r16 = r0
            java.lang.String r0 = "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE"
            r12.<init>(r0)     // Catch: java.lang.Throwable -> Lcd
            android.content.ComponentName r0 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Lcd
            r31 = r10
            java.lang.String r10 = "com.google.android.finsky.externalreferrer.GetInstallReferrerService"
            r0.<init>(r6, r10)     // Catch: java.lang.Throwable -> Lcd
            r12.setComponent(r0)     // Catch: java.lang.Throwable -> Lcd
            android.content.pm.PackageManager r0 = r13.getPackageManager()     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L2e6
            Re.R0.h(r4)     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r0 = r4.f17995k     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "Failed to obtain Package Manager to verify binding conditions for Install Referrer"
            r0.b(r4)     // Catch: java.lang.Throwable -> Lcd
            goto L355
        L2e6:
            r10 = 0
            java.util.List r0 = r0.queryIntentServices(r12, r10)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L34b
            boolean r17 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lcd
            if (r17 != 0) goto L34b
            java.lang.Object r0 = r0.get(r10)     // Catch: java.lang.Throwable -> Lcd
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0     // Catch: java.lang.Throwable -> Lcd
            android.content.pm.ServiceInfo r0 = r0.serviceInfo     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L355
            java.lang.String r10 = r0.packageName     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r0.name     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L340
            boolean r0 = r6.equals(r10)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L340
            boolean r0 = r16.a()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L340
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> Lcd
            r0.<init>(r12)     // Catch: java.lang.Throwable -> Lcd
            re.a r6 = p364re.a.b()     // Catch: java.lang.Throwable -> Lcd java.lang.RuntimeException -> L329
            r10 = 1
            boolean r0 = r6.a(r13, r0, r11, r10)     // Catch: java.lang.Throwable -> Lcd java.lang.RuntimeException -> L329
            Re.R0.h(r4)     // Catch: java.lang.Throwable -> Lcd java.lang.RuntimeException -> L329
            Re.o0 r6 = r4.f17987H     // Catch: java.lang.Throwable -> Lcd java.lang.RuntimeException -> L329
            java.lang.String r10 = "Install Referrer Service is"
            if (r0 == 0) goto L32b
            java.lang.String r0 = "available"
            goto L32d
        L329:
            r0 = move-exception
            goto L331
        L32b:
            java.lang.String r0 = "not available"
        L32d:
            r6.a(r0, r10)     // Catch: java.lang.Throwable -> Lcd java.lang.RuntimeException -> L329
            goto L355
        L331:
            Re.R0.h(r4)     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r6 = "Exception occurred while binding to Install Referrer Service"
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Lcd
            r4.a(r0, r6)     // Catch: java.lang.Throwable -> Lcd
            goto L355
        L340:
            Re.R0.h(r4)     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r0 = r4.f17994j     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "Play Store version 8.3.73 or higher required for Install Referrer"
            r0.b(r4)     // Catch: java.lang.Throwable -> Lcd
            goto L355
        L34b:
            Re.R0.h(r4)     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r0 = r4.f17996x     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r4 = "Play Service for fetching Install Referrer is unavailable on device"
            r0.b(r4)     // Catch: java.lang.Throwable -> Lcd
        L355:
            Re.O0 r0 = r1.k()     // Catch: java.lang.Throwable -> Lcd
            r0.g()     // Catch: java.lang.Throwable -> Lcd
            r1.j0()     // Catch: java.lang.Throwable -> Lcd
            android.os.Bundle r4 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lcd
            r4.<init>()     // Catch: java.lang.Throwable -> Lcd
            r10 = r28
            r4.putLong(r15, r10)     // Catch: java.lang.Throwable -> Lcd
            r4.putLong(r14, r10)     // Catch: java.lang.Throwable -> Lcd
            r12 = 0
            r4.putLong(r7, r12)     // Catch: java.lang.Throwable -> Lcd
            r4.putLong(r5, r12)     // Catch: java.lang.Throwable -> Lcd
            r6 = r27
            r4.putLong(r6, r12)     // Catch: java.lang.Throwable -> Lcd
            r14 = r26
            r4.putLong(r14, r12)     // Catch: java.lang.Throwable -> Lcd
            r4.putLong(r8, r10)     // Catch: java.lang.Throwable -> Lcd
            if (r30 == 0) goto L386
            r4.putLong(r3, r10)     // Catch: java.lang.Throwable -> Lcd
        L386:
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r0)     // Catch: java.lang.Throwable -> Lcd
            p283ne.C5538m.e(r9)     // Catch: java.lang.Throwable -> Lcd
            r0.g()     // Catch: java.lang.Throwable -> Lcd
            r0.m()     // Catch: java.lang.Throwable -> Lcd
            long r10 = r0.W(r9)     // Catch: java.lang.Throwable -> Lcd
            android.content.pm.PackageManager r0 = r31.getPackageManager()     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L3b1
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r3 = "PackageManager is null, first open report might be inaccurate. appId"
            Re.n0 r6 = Re.C1947m0.m(r9)     // Catch: java.lang.Throwable -> Lcd
            r0.a(r6, r3)     // Catch: java.lang.Throwable -> Lcd
        L3ad:
            r15 = 0
            goto L453
        L3b1:
            ue.b r0 = p423ue.c.a(r31)     // Catch: java.lang.Throwable -> Lcd android.content.pm.PackageManager.NameNotFoundException -> L3bb
            r3 = 0
            android.content.pm.PackageInfo r0 = r0.b(r3, r9)     // Catch: java.lang.Throwable -> Lcd android.content.pm.PackageManager.NameNotFoundException -> L3bb
            goto L3cc
        L3bb:
            r0 = move-exception
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r8 = "Package info is null, first open report might be inaccurate. appId"
            Re.n0 r12 = Re.C1947m0.m(r9)     // Catch: java.lang.Throwable -> Lcd
            r3.c(r8, r12, r0)     // Catch: java.lang.Throwable -> Lcd
            r0 = 0
        L3cc:
            if (r0 == 0) goto L41a
            long r12 = r0.firstInstallTime     // Catch: java.lang.Throwable -> Lcd
            r15 = 0
            int r3 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r3 == 0) goto L41a
            r20 = r12
            long r12 = r0.lastUpdateTime     // Catch: java.lang.Throwable -> Lcd
            int r0 = (r20 > r12 ? 1 : (r20 == r12 ? 0 : -1))
            if (r0 == 0) goto L3fe
            Re.j r0 = r1.Y()     // Catch: java.lang.Throwable -> Lcd
            Re.S<java.lang.Boolean> r3 = Re.I.f17309G0     // Catch: java.lang.Throwable -> Lcd
            r8 = 0
            boolean r0 = r0.r(r8, r3)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L3f7
            r15 = 0
            int r0 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r0 != 0) goto L3fc
            r12 = 1
            r4.putLong(r7, r12)     // Catch: java.lang.Throwable -> Lcd
            goto L3fc
        L3f7:
            r12 = 1
            r4.putLong(r7, r12)     // Catch: java.lang.Throwable -> Lcd
        L3fc:
            r0 = 0
            goto L400
        L3fe:
            r8 = 0
            r0 = 1
        L400:
            Re.i4 r17 = new Re.i4     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r21 = "_fi"
            if (r0 == 0) goto L409
            r23 = 1
            goto L40b
        L409:
            r23 = 0
        L40b:
            java.lang.Long r20 = java.lang.Long.valueOf(r23)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r22 = "auto"
            r17.<init>(r18, r20, r21, r22)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r1.u(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            goto L41b
        L41a:
            r8 = 0
        L41b:
            ue.b r0 = p423ue.c.a(r31)     // Catch: java.lang.Throwable -> Lcd android.content.pm.PackageManager.NameNotFoundException -> L425
            r3 = 0
            android.content.pm.ApplicationInfo r0 = r0.a(r3, r9)     // Catch: java.lang.Throwable -> Lcd android.content.pm.PackageManager.NameNotFoundException -> L425
            goto L436
        L425:
            r0 = move-exception
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> Lcd
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r7 = "Application info is null, first open report might be inaccurate. appId"
            Re.n0 r9 = Re.C1947m0.m(r9)     // Catch: java.lang.Throwable -> Lcd
            r3.c(r7, r9, r0)     // Catch: java.lang.Throwable -> Lcd
            r0 = r8
        L436:
            if (r0 == 0) goto L3ad
            int r3 = r0.flags     // Catch: java.lang.Throwable -> Lcd
            r25 = 1
            r3 = r3 & 1
            if (r3 == 0) goto L446
            r12 = 1
            r4.putLong(r6, r12)     // Catch: java.lang.Throwable -> Lcd
            goto L448
        L446:
            r12 = 1
        L448:
            int r0 = r0.flags     // Catch: java.lang.Throwable -> Lcd
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L3ad
            r4.putLong(r14, r12)     // Catch: java.lang.Throwable -> Lcd
            goto L3ad
        L453:
            int r0 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r0 < 0) goto L45a
            r4.putLong(r5, r10)     // Catch: java.lang.Throwable -> Lcd
        L45a:
            Re.G r17 = new Re.G     // Catch: java.lang.Throwable -> Lcd
            r21 = r18
            java.lang.String r18 = "_f"
            Re.F r0 = new Re.F     // Catch: java.lang.Throwable -> Lcd
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r20 = "auto"
            r19 = r0
            r17.<init>(r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r1.O(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            goto L4e0
        L472:
            r30 = r4
            r4 = 1
            if (r13 != r4) goto L4e0
            Re.i4 r17 = new Re.i4     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r21 = "_fvt"
            java.lang.Long r20 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r22 = "auto"
            r17.<init>(r18, r20, r21, r22)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r1.u(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            Re.O0 r0 = r1.k()     // Catch: java.lang.Throwable -> Lcd
            r0.g()     // Catch: java.lang.Throwable -> Lcd
            r1.j0()     // Catch: java.lang.Throwable -> Lcd
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lcd
            r0.<init>()     // Catch: java.lang.Throwable -> Lcd
            r12 = 1
            r0.putLong(r15, r12)     // Catch: java.lang.Throwable -> Lcd
            r0.putLong(r14, r12)     // Catch: java.lang.Throwable -> Lcd
            r0.putLong(r8, r12)     // Catch: java.lang.Throwable -> Lcd
            if (r30 == 0) goto L4a8
            r0.putLong(r3, r12)     // Catch: java.lang.Throwable -> Lcd
        L4a8:
            Re.G r17 = new Re.G     // Catch: java.lang.Throwable -> Lcd
            r21 = r18
            java.lang.String r18 = "_v"
            Re.F r3 = new Re.F     // Catch: java.lang.Throwable -> Lcd
            r3.<init>(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r20 = "auto"
            r19 = r3
            r17.<init>(r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r1.O(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            goto L4e0
        L4c0:
            boolean r0 = r2.f17959j     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L4e0
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lcd
            r0.<init>()     // Catch: java.lang.Throwable -> Lcd
            Re.G r17 = new Re.G     // Catch: java.lang.Throwable -> Lcd
            r21 = r18
            java.lang.String r18 = "_cd"
            Re.F r3 = new Re.F     // Catch: java.lang.Throwable -> Lcd
            r3.<init>(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r20 = "auto"
            r19 = r3
            r17.<init>(r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lcd
            r0 = r17
            r1.O(r0, r2)     // Catch: java.lang.Throwable -> Lcd
        L4e0:
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> Lcd
            t(r0)     // Catch: java.lang.Throwable -> Lcd
            r0.z0()     // Catch: java.lang.Throwable -> Lcd
            Re.o r0 = r1.f17760c
            t(r0)
            r0.x0()
            return
        L4f1:
            Re.o r1 = r1.f17760c
            t(r1)
            r1.x0()
            throw r0
    }

    public final Re.C1931j Y() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            p283ne.C5538m.h(r0)
            Re.j r0 = r0.f17595g
            return r0
    }

    public final void Z(java.lang.String r10) {
            r9 = this;
            F9.k.f(r9)
            r0 = 1
            r9.f17753X = r0
            r1 = 0
            Re.R0 r2 = r9.f17778x     // Catch: java.lang.Throwable -> L22
            Re.K2 r2 = r2.s()     // Catch: java.lang.Throwable -> L22
            java.lang.Boolean r2 = r2.f17448e     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L25
            Re.m0 r10 = r9.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r10 = r10.f17994j     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "Upload data called on the client side before use of service was decided"
            r10.b(r0)     // Catch: java.lang.Throwable -> L22
            r9.f17753X = r1
            r9.I()
            return
        L22:
            r10 = move-exception
            goto Lfb
        L25:
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L3c
            Re.m0 r10 = r9.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r10 = r10.f17991f     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "Upload called in the client side when service should be used"
            r10.b(r0)     // Catch: java.lang.Throwable -> L22
            r9.f17753X = r1
            r9.I()
            return
        L3c:
            long r2 = r9.f17746L     // Catch: java.lang.Throwable -> L22
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L4d
            r9.K()     // Catch: java.lang.Throwable -> L22
            r9.f17753X = r1
            r9.I()
            return
        L4d:
            Re.p0 r2 = r9.f17758b     // Catch: java.lang.Throwable -> L22
            t(r2)     // Catch: java.lang.Throwable -> L22
            boolean r2 = r2.r()     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L6c
            Re.m0 r10 = r9.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r10 = r10.f17987H     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "Network not connected, ignoring upload request"
            r10.b(r0)     // Catch: java.lang.Throwable -> L22
            r9.K()     // Catch: java.lang.Throwable -> L22
            r9.f17753X = r1
            r9.I()
            return
        L6c:
            Re.o r2 = r9.f17760c     // Catch: java.lang.Throwable -> L22
            t(r2)     // Catch: java.lang.Throwable -> L22
            boolean r2 = r2.w0(r10)     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L88
            Re.m0 r0 = r9.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "[sgtm] Upload queue has no batches for appId"
            r0.a(r10, r2)     // Catch: java.lang.Throwable -> L22
            r9.f17753X = r1
            r9.I()
            return
        L88:
            Re.o r2 = r9.f17760c     // Catch: java.lang.Throwable -> L22
            t(r2)     // Catch: java.lang.Throwable -> L22
            Re.h4 r2 = r2.p0(r10)     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L99
            r9.f17753X = r1
            r9.I()
            return
        L99:
            com.google.android.gms.internal.measurement.N1 r3 = r2.f17859b     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto La3
            r9.f17753X = r1
            r9.I()
            return
        La3:
            Re.m0 r4 = r9.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r4 = r4.f17987H     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = "[sgtm] Uploading data from upload queue. appId, type, url"
            Re.B2 r6 = r2.f17862e     // Catch: java.lang.Throwable -> L22
            java.lang.String r7 = r2.f17860c     // Catch: java.lang.Throwable -> L22
            r4.d(r5, r10, r6, r7)     // Catch: java.lang.Throwable -> L22
            byte[] r4 = r3.j()     // Catch: java.lang.Throwable -> L22
            Re.m0 r5 = r9.j()     // Catch: java.lang.Throwable -> L22
            r6 = 2
            boolean r5 = r5.q(r6)     // Catch: java.lang.Throwable -> L22
            if (r5 == 0) goto Lda
            Re.j4 r5 = r9.f17768g     // Catch: java.lang.Throwable -> L22
            t(r5)     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = r5.z(r3)     // Catch: java.lang.Throwable -> L22
            Re.m0 r6 = r9.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r6 = r6.f17987H     // Catch: java.lang.Throwable -> L22
            java.lang.String r7 = "[sgtm] Uploading data from upload queue. appId, uncompressed size, data"
            int r4 = r4.length     // Catch: java.lang.Throwable -> L22
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L22
            r6.d(r7, r10, r4, r5)     // Catch: java.lang.Throwable -> L22
        Lda:
            r9.f17752W = r0     // Catch: java.lang.Throwable -> L22
            Re.p0 r0 = r9.f17758b     // Catch: java.lang.Throwable -> L22
            t(r0)     // Catch: java.lang.Throwable -> L22
            Re.a4 r4 = new Re.a4     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = r2.f17860c     // Catch: java.lang.Throwable -> L22
            java.util.HashMap r6 = r2.f17861d     // Catch: java.lang.Throwable -> L22
            Re.B2 r7 = r2.f17862e     // Catch: java.lang.Throwable -> L22
            r8 = 0
            r4.<init>(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L22
            K9.c r5 = new K9.c     // Catch: java.lang.Throwable -> L22
            r5.<init>(r9, r10, r2)     // Catch: java.lang.Throwable -> L22
            r0.p(r10, r4, r3, r5)     // Catch: java.lang.Throwable -> L22
            r9.f17753X = r1
            r9.I()
            return
        Lfb:
            r9.f17753X = r1
            r9.I()
            throw r10
    }

    @Override // Re.InterfaceC1997w1
    public final android.content.Context a() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            android.content.Context r0 = r0.f17583a
            return r0
    }

    public final Re.C1956o a0() {
            r0 = this;
            Re.o r0 = r0.f17760c
            t(r0)
            return r0
    }

    @Override // Re.InterfaceC1997w1
    public final p384se.a b() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            p283ne.C5538m.h(r0)
            se.a r0 = r0.f17572H
            return r0
    }

    public final void b0(Re.k4 r12) {
            r11 = this;
            F9.k.f(r11)
            java.lang.String r0 = r12.f17942a
            p283ne.C5538m.e(r0)
            java.lang.String r0 = r12.f17947c0
            Re.y r0 = Re.C2005y.b(r0)
            Re.m0 r1 = r11.j()
            Re.o0 r1 = r1.f17987H
            java.lang.String r2 = "Setting DMA consent for package"
            java.lang.String r6 = r12.f17942a
            r1.c(r2, r6, r0)
            Re.O0 r12 = r11.k()
            r12.g()
            r11.j0()
            android.os.Bundle r12 = r11.i(r6)
            r1 = 100
            Re.y r12 = Re.C2005y.a(r1, r12)
            Re.A1 r12 = r12.d()
            java.util.HashMap r2 = r11.f17765e0
            r2.put(r6, r0)
            Re.o r2 = r11.f17760c
            t(r2)
            p283ne.C5538m.h(r6)
            p283ne.C5538m.h(r0)
            r2.g()
            r2.m()
            Re.y1 r3 = r2.n0(r6)
            Re.y1 r4 = Re.C2007y1.f18228c
            if (r3 != r4) goto L54
            r2.c0(r6, r4)
        L54:
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = "app_id"
            r3.put(r4, r6)
            java.lang.String r4 = "dma_consent_settings"
            java.lang.String r0 = r0.f18219b
            r3.put(r4, r0)
            r2.E(r3)
            android.os.Bundle r0 = r11.i(r6)
            Re.y r0 = Re.C2005y.a(r1, r0)
            Re.A1 r0 = r0.d()
            F9.k.f(r11)
            Re.A1 r1 = Re.A1.zzc
            r2 = 0
            r3 = 1
            if (r12 != r1) goto L83
            Re.A1 r4 = Re.A1.zzd
            if (r0 != r4) goto L83
            r4 = r3
            goto L84
        L83:
            r4 = r2
        L84:
            Re.A1 r5 = Re.A1.zzd
            if (r12 != r5) goto L8b
            if (r0 != r1) goto L8b
            r2 = r3
        L8b:
            if (r4 != 0) goto L91
            if (r2 == 0) goto L90
            goto L91
        L90:
            return
        L91:
            Re.m0 r12 = r11.j()
            java.lang.String r0 = "Generated _dcu event for"
            Re.o0 r12 = r12.f17987H
            r12.a(r6, r0)
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            Re.o r3 = r11.f17760c
            t(r3)
            long r4 = r11.l0()
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            Re.s r0 = r3.w(r4, r6, r7, r8, r9, r10)
            long r0 = r0.f18099f
            Re.j r2 = r11.Y()
            Re.S<java.lang.Integer> r3 = Re.I.f17379k0
            int r2 = r2.m(r6, r3)
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto Lec
            java.lang.String r0 = "_r"
            r1 = 1
            r12.putLong(r0, r1)
            Re.o r3 = r11.f17760c
            t(r3)
            long r4 = r11.l0()
            r7 = 0
            r8 = 0
            r9 = 1
            r10 = 0
            Re.s r0 = r3.w(r4, r6, r7, r8, r9, r10)
            Re.m0 r1 = r11.j()
            long r2 = r0.f18099f
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            Re.o0 r1 = r1.f17987H
            java.lang.String r2 = "_dcu realtime event count"
            r1.c(r2, r6, r0)
        Lec:
            K2.K r11 = r11.f17777l0
            java.lang.String r0 = "_dcu"
            r11.p(r6, r0, r12)
            return
    }

    public final int c(java.lang.String r5, Re.C1936k r6) {
            r4 = this;
            Re.G0 r0 = r4.f17756a
            com.google.android.gms.internal.measurement.q1 r1 = r0.y(r5)
            r2 = 1
            if (r1 != 0) goto L11
            Re.y1$a r4 = Re.C2007y1.a.zzd
            Re.n r5 = Re.EnumC1951n.zzi
            r6.b(r4, r5)
            return r2
        L11:
            Re.o r4 = r4.f17760c
            t(r4)
            Re.P r4 = r4.h0(r5)
            if (r4 == 0) goto L40
            java.lang.String r4 = r4.k()
            E8.c r4 = E8.c.a(r4)
            Re.A1 r1 = Re.A1.zzb
            java.lang.Object r4 = r4.f3263a
            Re.A1 r4 = (Re.A1) r4
            if (r4 != r1) goto L40
            Re.y1$a r4 = Re.C2007y1.a.zzd
            Re.A1 r1 = r0.s(r5, r4)
            Re.A1 r3 = Re.A1.zza
            if (r1 == r3) goto L40
            Re.n r5 = Re.EnumC1951n.zzh
            r6.b(r4, r5)
            Re.A1 r4 = Re.A1.zzd
            if (r1 != r4) goto L4f
            goto L4d
        L40:
            Re.y1$a r4 = Re.C2007y1.a.zzd
            Re.n r1 = Re.EnumC1951n.zzb
            r6.b(r4, r1)
            boolean r4 = r0.A(r5, r4)
            if (r4 == 0) goto L4f
        L4d:
            r4 = 0
            return r4
        L4f:
            return r2
    }

    public final void c0(Re.k4 r4) {
            r3 = this;
            F9.k.f(r3)
            java.lang.String r0 = r4.f17942a
            p283ne.C5538m.e(r0)
            int r0 = r4.f17945b0
            java.lang.String r1 = r4.f17938W
            Re.y1 r0 = Re.C2007y1.c(r0, r1)
            java.lang.String r4 = r4.f17942a
            r3.M(r4)
            Re.m0 r1 = r3.j()
            java.lang.String r2 = "Setting storage consent for package"
            Re.o0 r1 = r1.f17987H
            r1.c(r2, r4, r0)
            Re.O0 r1 = r3.k()
            r1.g()
            r3.j0()
            java.util.HashMap r1 = r3.f17763d0
            r1.put(r4, r0)
            Re.o r3 = r3.f17760c
            t(r3)
            r3.c0(r4, r0)
            return
    }

    public final Re.C2005y d(java.lang.String r9, Re.C2005y r10, Re.C2007y1 r11, Re.C1936k r12) {
            r8 = this;
            Re.G0 r8 = r8.f17756a
            t(r8)
            com.google.android.gms.internal.measurement.q1 r0 = r8.y(r9)
            java.lang.String r1 = "-"
            r2 = 90
            if (r0 != 0) goto L30
            Re.A1 r8 = r10.d()
            Re.A1 r9 = Re.A1.zzc
            if (r8 != r9) goto L1f
            Re.y1$a r8 = Re.C2007y1.a.zzc
            int r2 = r10.f18218a
            r12.a(r8, r2)
            goto L26
        L1f:
            Re.y1$a r8 = Re.C2007y1.a.zzc
            Re.n r9 = Re.EnumC1951n.zzi
            r12.b(r8, r9)
        L26:
            Re.y r8 = new Re.y
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r8.<init>(r9, r2, r10, r1)
            return r8
        L30:
            Re.A1 r0 = r10.d()
            Re.A1 r3 = Re.A1.zzd
            r4 = 1
            r5 = 0
            if (r0 == r3) goto Lc3
            Re.A1 r3 = Re.A1.zzc
            if (r0 != r3) goto L40
            goto Lc3
        L40:
            Re.A1 r10 = Re.A1.zzb
            if (r0 != r10) goto L55
            Re.y1$a r10 = Re.C2007y1.a.zzc
            Re.A1 r0 = r8.s(r9, r10)
            Re.A1 r3 = Re.A1.zza
            if (r0 == r3) goto L55
            Re.n r11 = Re.EnumC1951n.zzh
            r12.b(r10, r11)
            goto Lca
        L55:
            Re.y1$a r10 = Re.C2007y1.a.zzc
            r8.g()
            r8.G(r9)
            com.google.android.gms.internal.measurement.q1 r0 = r8.y(r9)
            r3 = 0
            if (r0 != 0) goto L65
            goto L8b
        L65:
            java.util.List r0 = r0.w()
            java.util.Iterator r0 = r0.iterator()
        L6d:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L8b
            java.lang.Object r6 = r0.next()
            com.google.android.gms.internal.measurement.q1$c r6 = (com.google.android.gms.internal.measurement.C4673q1.c) r6
            com.google.android.gms.internal.measurement.q1$e r7 = r6.u()
            Re.y1$a r7 = Re.G0.r(r7)
            if (r10 != r7) goto L6d
            com.google.android.gms.internal.measurement.q1$e r10 = r6.t()
            Re.y1$a r3 = Re.G0.r(r10)
        L8b:
            java.util.EnumMap<Re.y1$a, Re.A1> r10 = r11.f18229a
            Re.y1$a r11 = Re.C2007y1.a.zza
            java.lang.Object r10 = r10.get(r11)
            Re.A1 r10 = (Re.A1) r10
            if (r10 != 0) goto L99
            Re.A1 r10 = Re.A1.zza
        L99:
            Re.A1 r0 = Re.A1.zzd
            if (r10 == r0) goto La4
            Re.A1 r6 = Re.A1.zzc
            if (r10 != r6) goto La2
            goto La4
        La2:
            r6 = r5
            goto La5
        La4:
            r6 = r4
        La5:
            if (r3 != r11) goto Lb2
            if (r6 == 0) goto Lb2
            Re.y1$a r11 = Re.C2007y1.a.zzc
            Re.n r0 = Re.EnumC1951n.zzc
            r12.b(r11, r0)
        Lb0:
            r0 = r10
            goto Lca
        Lb2:
            Re.y1$a r10 = Re.C2007y1.a.zzc
            Re.n r11 = Re.EnumC1951n.zzb
            r12.b(r10, r11)
            boolean r10 = r8.A(r9, r10)
            if (r10 == 0) goto Lc0
            goto Lca
        Lc0:
            Re.A1 r10 = Re.A1.zzc
            goto Lb0
        Lc3:
            Re.y1$a r11 = Re.C2007y1.a.zzc
            int r2 = r10.f18218a
            r12.a(r11, r2)
        Lca:
            r8.g()
            r8.G(r9)
            com.google.android.gms.internal.measurement.q1 r10 = r8.y(r9)
            if (r10 != 0) goto Ld7
            goto Le5
        Ld7:
            boolean r11 = r10.z()
            if (r11 == 0) goto Le5
            boolean r10 = r10.y()
            if (r10 == 0) goto Le4
            goto Le5
        Le4:
            r4 = r5
        Le5:
            t(r8)
            r8.g()
            r8.G(r9)
            java.util.TreeSet r10 = new java.util.TreeSet
            r10.<init>()
            com.google.android.gms.internal.measurement.q1 r8 = r8.y(r9)
            if (r8 != 0) goto Lfa
            goto L116
        Lfa:
            com.google.android.gms.internal.measurement.C3 r8 = r8.u()
            java.util.Iterator r8 = r8.iterator()
        L102:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L116
            java.lang.Object r9 = r8.next()
            com.google.android.gms.internal.measurement.q1$f r9 = (com.google.android.gms.internal.measurement.C4673q1.f) r9
            java.lang.String r9 = r9.t()
            r10.add(r9)
            goto L102
        L116:
            Re.A1 r8 = Re.A1.zzc
            if (r0 == r8) goto L135
            boolean r8 = r10.isEmpty()
            if (r8 == 0) goto L121
            goto L135
        L121:
            Re.y r8 = new Re.y
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r4)
            java.lang.String r12 = ""
            if (r4 == 0) goto L131
            java.lang.String r12 = android.text.TextUtils.join(r12, r10)
        L131:
            r8.<init>(r9, r2, r11, r12)
            return r8
        L135:
            Re.y r8 = new Re.y
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r4)
            r8.<init>(r9, r2, r10, r1)
            return r8
    }

    public final Re.P e(Re.k4 r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            Re.O0 r2 = r0.k()
            r2.g()
            r0.j0()
            p283ne.C5538m.h(r1)
            java.lang.String r2 = r1.f17942a
            p283ne.C5538m.e(r2)
            java.lang.String r3 = r1.f17939X
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L28
            java.util.HashMap r4 = r0.f17767f0
            Re.c4$a r5 = new Re.c4$a
            r5.<init>(r0, r3)
            r4.put(r2, r5)
        L28:
            Re.o r3 = r0.f17760c
            t(r3)
            Re.P r3 = r3.h0(r2)
            Re.y1 r4 = r0.M(r2)
            r5 = 100
            java.lang.String r6 = r1.f17938W
            Re.y1 r5 = Re.C2007y1.c(r5, r6)
            Re.y1 r4 = r4.d(r5)
            Re.y1$a r5 = Re.C2007y1.a.zza
            boolean r6 = r4.i(r5)
            java.lang.String r7 = ""
            boolean r8 = r1.f17931H
            if (r6 == 0) goto L54
            Re.t3 r6 = r0.f17773j
            java.lang.String r6 = r6.p(r2, r8)
            goto L55
        L54:
            r6 = r7
        L55:
            r9 = 0
            r10 = 1
            if (r3 != 0) goto L7b
            Re.P r3 = new Re.P
            Re.R0 r7 = r0.f17778x
            r3.<init>(r7, r2)
            Re.y1$a r2 = Re.C2007y1.a.zzb
            boolean r2 = r4.i(r2)
            if (r2 == 0) goto L6f
            java.lang.String r2 = r0.m(r4)
            r3.q(r2)
        L6f:
            boolean r2 = r4.i(r5)
            if (r2 == 0) goto L78
            r3.G(r6)
        L78:
            r4 = r9
            goto L152
        L7b:
            boolean r11 = r4.i(r5)
            if (r11 == 0) goto L137
            if (r6 == 0) goto L137
            Re.R0 r11 = r3.f17527a
            Re.O0 r12 = r11.f17601k
            Re.R0.h(r12)
            r12.g()
            java.lang.String r12 = r3.f17531e
            boolean r12 = r6.equals(r12)
            if (r12 != 0) goto L137
            Re.O0 r11 = r11.f17601k
            Re.R0.h(r11)
            r11.g()
            java.lang.String r11 = r3.f17531e
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            r3.G(r6)
            if (r8 == 0) goto L11c
            Re.t3 r6 = r0.f17773j
            r6.getClass()
            boolean r5 = r4.i(r5)
            if (r5 == 0) goto Lb8
            android.util.Pair r5 = r6.q(r2)
            goto Lbf
        Lb8:
            android.util.Pair r5 = new android.util.Pair
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r7, r6)
        Lbf:
            java.lang.Object r5 = r5.first
            java.lang.String r6 = "00000000-0000-0000-0000-000000000000"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L11c
            if (r11 != 0) goto L11c
            Re.y1$a r5 = Re.C2007y1.a.zzb
            boolean r5 = r4.i(r5)
            if (r5 == 0) goto Ldc
            java.lang.String r4 = r0.m(r4)
            r3.q(r4)
            r4 = r9
            goto Ldd
        Ldc:
            r4 = r10
        Ldd:
            Re.o r5 = r0.f17760c
            t(r5)
            java.lang.String r6 = "_id"
            Re.l4 r5 = r5.j0(r2, r6)
            if (r5 == 0) goto L152
            Re.o r5 = r0.f17760c
            t(r5)
            java.lang.String r6 = "_lair"
            Re.l4 r2 = r5.j0(r2, r6)
            if (r2 != 0) goto L152
            se.a r2 = r0.b()
            r2.getClass()
            long r15 = java.lang.System.currentTimeMillis()
            Re.l4 r11 = new Re.l4
            r5 = 1
            java.lang.Long r17 = java.lang.Long.valueOf(r5)
            java.lang.String r13 = "auto"
            java.lang.String r14 = "_lair"
            java.lang.String r12 = r1.f17942a
            r11.<init>(r12, r13, r14, r15, r17)
            Re.o r2 = r0.f17760c
            t(r2)
            r2.R(r11)
            goto L152
        L11c:
            java.lang.String r2 = r3.g()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L78
            Re.y1$a r2 = Re.C2007y1.a.zzb
            boolean r2 = r4.i(r2)
            if (r2 == 0) goto L78
            java.lang.String r2 = r0.m(r4)
            r3.q(r2)
            goto L78
        L137:
            java.lang.String r2 = r3.g()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L78
            Re.y1$a r2 = Re.C2007y1.a.zzb
            boolean r2 = r4.i(r2)
            if (r2 == 0) goto L78
            java.lang.String r2 = r0.m(r4)
            r3.q(r2)
            goto L78
        L152:
            java.lang.String r2 = r1.f17944b
            r3.C(r2)
            java.lang.String r2 = r1.f17933M
            r3.b(r2)
            java.lang.String r2 = r1.l
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 != 0) goto L167
            r3.A(r2)
        L167:
            long r5 = r1.f17950e
            r11 = 0
            int r2 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r2 == 0) goto L172
            r3.M(r5)
        L172:
            java.lang.String r2 = r1.f17946c
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 != 0) goto L17d
            r3.x(r2)
        L17d:
            long r5 = r1.f17960k
            r3.p(r5)
            java.lang.String r2 = r1.f17948d
            if (r2 == 0) goto L189
            r3.u(r2)
        L189:
            long r5 = r1.f17952f
            r3.J(r5)
            boolean r2 = r1.f17956h
            r3.r(r2)
            java.lang.String r2 = r1.f17954g
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 != 0) goto L19e
            r3.E(r2)
        L19e:
            Re.R0 r2 = r3.f17527a
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            boolean r6 = r3.f17541p
            if (r6 == r8) goto L1b0
            r6 = r10
            goto L1b1
        L1b0:
            r6 = r9
        L1b1:
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17541p = r8
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            java.lang.Boolean r6 = r3.f17543r
            java.lang.Boolean r7 = r1.f17934Q
            boolean r6 = java.util.Objects.equals(r6, r7)
            r6 = r6 ^ r10
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17543r = r7
            long r5 = r1.f17935T
            r3.K(r5)
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            java.lang.String r6 = r3.f17546u
            java.lang.String r7 = r1.f17940Y
            boolean r6 = java.util.Objects.equals(r6, r7)
            r6 = r6 ^ r10
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17546u = r7
            com.google.android.gms.internal.measurement.U4 r5 = com.google.android.gms.internal.measurement.U4.f53616b
            r5.get()
            Re.j r5 = r0.Y()
            Re.S<java.lang.Boolean> r6 = Re.I.f17315J0
            r7 = 0
            boolean r5 = r5.r(r7, r6)
            if (r5 == 0) goto L203
            java.util.List<java.lang.String> r5 = r1.f17936U
            r3.c(r5)
            goto L217
        L203:
            com.google.android.gms.internal.measurement.U4 r5 = com.google.android.gms.internal.measurement.U4.f53616b
            r5.get()
            Re.j r5 = r0.Y()
            Re.S<java.lang.Boolean> r6 = Re.I.f17313I0
            boolean r5 = r5.r(r7, r6)
            if (r5 == 0) goto L217
            r3.c(r7)
        L217:
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            boolean r6 = r3.f17547v
            boolean r8 = r1.f17941Z
            if (r6 == r8) goto L229
            r6 = r10
            goto L22a
        L229:
            r6 = r9
        L22a:
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17547v = r8
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            java.lang.String r6 = r3.f17510D
            java.lang.String r8 = r1.f17953f0
            if (r6 == r8) goto L241
            r6 = r10
            goto L242
        L241:
            r6 = r9
        L242:
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17510D = r8
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.j r5 = r0.Y()
            Re.S<java.lang.Boolean> r6 = Re.I.f17337U0
            boolean r5 = r5.r(r7, r6)
            if (r5 == 0) goto L26e
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            int r6 = r3.f17549y
            int r8 = r1.f17949d0
            if (r6 == r8) goto L268
            r6 = r10
            goto L269
        L268:
            r6 = r9
        L269:
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17549y = r8
        L26e:
            long r5 = r1.f17943a0
            r3.T(r5)
            Re.O0 r5 = r2.f17601k
            Re.R0.h(r5)
            r5.g()
            boolean r5 = r3.f17524R
            java.lang.String r6 = r3.f17514H
            java.lang.String r8 = r1.f17955g0
            if (r6 == r8) goto L285
            r6 = r10
            goto L286
        L285:
            r6 = r9
        L286:
            r5 = r5 | r6
            r3.f17524R = r5
            r3.f17514H = r8
            Re.j r5 = r0.Y()
            Re.S<java.lang.Boolean> r6 = Re.I.f17325O0
            boolean r5 = r5.r(r7, r6)
            if (r5 == 0) goto L2ad
            Re.O0 r2 = r2.f17601k
            Re.R0.h(r2)
            r2.g()
            boolean r2 = r3.f17524R
            int r5 = r3.f17516J
            int r1 = r1.f17958i0
            if (r5 == r1) goto L2a8
            r9 = r10
        L2a8:
            r2 = r2 | r9
            r3.f17524R = r2
            r3.f17516J = r1
        L2ad:
            boolean r1 = r3.m()
            if (r1 != 0) goto L2b7
            if (r4 == 0) goto L2b6
            goto L2b7
        L2b6:
            return r3
        L2b7:
            Re.o r0 = r0.f17760c
            t(r0)
            r0.D(r3, r4)
            return r3
    }

    public final Re.G0 e0() {
            r0 = this;
            Re.G0 r0 = r0.f17756a
            t(r0)
            return r0
    }

    @Override // Re.InterfaceC1997w1
    public final Re.C1906e f() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            Re.e r0 = r0.f17593f
            return r0
    }

    public final Re.j4 g0() {
            r0 = this;
            Re.j4 r0 = r0.f17768g
            t(r0)
            return r0
    }

    public final android.os.Bundle h(Re.G r5, java.lang.String r6) {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            Re.F r5 = r5.f17260b
            android.os.Bundle r5 = r5.f17241a
            java.lang.String r1 = "_sid"
            long r2 = r5.getLong(r1)
            r0.putLong(r1, r2)
            Re.o r4 = r4.f17760c
            t(r4)
            java.lang.String r5 = "_sno"
            Re.l4 r4 = r4.j0(r6, r5)
            if (r4 == 0) goto L2e
            java.lang.Object r4 = r4.f17985e
            boolean r6 = r4 instanceof java.lang.Long
            if (r6 == 0) goto L2e
            java.lang.Long r4 = (java.lang.Long) r4
            long r1 = r4.longValue()
            r0.putLong(r5, r1)
        L2e:
            return r0
    }

    public final Re.o4 h0() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            p283ne.C5538m.h(r0)
            Re.o4 r0 = r0.f17602x
            Re.R0.g(r0)
            return r0
    }

    public final android.os.Bundle i(java.lang.String r12) {
            r11 = this;
            F9.k.f(r11)
            Re.G0 r0 = r11.f17756a
            t(r0)
            com.google.android.gms.internal.measurement.q1 r0 = r0.y(r12)
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            Re.y1 r2 = r11.M(r12)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.util.EnumMap<Re.y1$a, Re.A1> r4 = r2.f18229a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L28:
            boolean r5 = r4.hasNext()
            r6 = 3
            r7 = 2
            java.lang.String r8 = "denied"
            java.lang.String r9 = "granted"
            if (r5 == 0) goto L59
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r10 = r5.getValue()
            Re.A1 r10 = (Re.A1) r10
            int r10 = r10.ordinal()
            if (r10 == r7) goto L4b
            if (r10 == r6) goto L4a
            r8 = r1
            goto L4b
        L4a:
            r8 = r9
        L4b:
            if (r8 == 0) goto L28
            java.lang.Object r5 = r5.getKey()
            Re.y1$a r5 = (Re.C2007y1.a) r5
            java.lang.String r5 = r5.zze
            r3.putString(r5, r8)
            goto L28
        L59:
            r0.putAll(r3)
            Re.y r3 = r11.W(r12)
            Re.k r4 = new Re.k
            r4.<init>()
            Re.y r2 = r11.d(r12, r3, r2, r4)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.util.EnumMap<Re.y1$a, Re.A1> r4 = r2.f18222e
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L78:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto La5
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r10 = r5.getValue()
            Re.A1 r10 = (Re.A1) r10
            int r10 = r10.ordinal()
            if (r10 == r7) goto L96
            if (r10 == r6) goto L94
            r10 = r1
            goto L97
        L94:
            r10 = r9
            goto L97
        L96:
            r10 = r8
        L97:
            if (r10 == 0) goto L78
            java.lang.Object r5 = r5.getKey()
            Re.y1$a r5 = (Re.C2007y1.a) r5
            java.lang.String r5 = r5.zze
            r3.putString(r5, r10)
            goto L78
        La5:
            java.lang.Boolean r1 = r2.f18220c
            if (r1 == 0) goto Lb2
            java.lang.String r4 = "is_dma_region"
            java.lang.String r1 = r1.toString()
            r3.putString(r4, r1)
        Lb2:
            java.lang.String r1 = r2.f18221d
            if (r1 == 0) goto Lbb
            java.lang.String r2 = "cps_display_str"
            r3.putString(r2, r1)
        Lbb:
            r0.putAll(r3)
            Re.o r1 = r11.f17760c
            t(r1)
            java.lang.String r2 = "_npa"
            Re.l4 r1 = r1.j0(r12, r2)
            if (r1 == 0) goto Ld8
            r11 = 1
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            java.lang.Object r12 = r1.f17985e
            boolean r11 = r12.equals(r11)
            goto Le1
        Ld8:
            Re.k r1 = new Re.k
            r1.<init>()
            int r11 = r11.c(r12, r1)
        Le1:
            r12 = 1
            if (r11 != r12) goto Le5
            goto Le6
        Le5:
            r8 = r9
        Le6:
            java.lang.String r11 = "ad_personalization"
            r0.putString(r11, r8)
            return r0
    }

    public final void i0() {
            r10 = this;
            F9.k.f(r10)
            boolean r0 = r10.f17745H
            if (r0 != 0) goto L196
            r0 = 1
            r10.f17745H = r0
            Re.O0 r1 = r10.k()
            r1.g()
            java.nio.channels.FileLock r1 = r10.f17754Y
            Re.R0 r2 = r10.f17778x
            java.lang.String r3 = "Storage concurrent access okay"
            if (r1 == 0) goto L29
            boolean r1 = r1.isValid()
            if (r1 == 0) goto L29
            Re.m0 r1 = r10.j()
            Re.o0 r1 = r1.f17987H
            r1.b(r3)
            goto L5f
        L29:
            android.content.Context r1 = r2.f17583a
            java.io.File r1 = r1.getFilesDir()
            java.io.File r4 = new java.io.File
            int r5 = com.google.android.gms.internal.measurement.AbstractC4574c0.f53697a
            java.io.File r5 = new java.io.File
            java.lang.String r6 = "google_app_measurement.db"
            r5.<init>(r1, r6)
            java.lang.String r1 = r5.getPath()
            r4.<init>(r1)
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            java.lang.String r5 = "rw"
            r1.<init>(r4, r5)     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            java.nio.channels.FileChannel r1 = r1.getChannel()     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            r10.f17755Z = r1     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            java.nio.channels.FileLock r1 = r1.tryLock()     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            r10.f17754Y = r1     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            if (r1 == 0) goto L167
            Re.m0 r1 = r10.j()     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            Re.o0 r1 = r1.f17987H     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            r1.b(r3)     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
        L5f:
            java.nio.channels.FileChannel r1 = r10.f17755Z
            Re.O0 r3 = r10.k()
            r3.g()
            java.lang.String r3 = "Bad channel to read from"
            r4 = 0
            r6 = 4
            r7 = 0
            if (r1 == 0) goto Lad
            boolean r8 = r1.isOpen()
            if (r8 != 0) goto L77
            goto Lad
        L77:
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.allocate(r6)
            r1.position(r4)     // Catch: java.io.IOException -> L97
            int r1 = r1.read(r8)     // Catch: java.io.IOException -> L97
            if (r1 == r6) goto L99
            r8 = -1
            if (r1 == r8) goto Lb6
            Re.m0 r8 = r10.j()     // Catch: java.io.IOException -> L97
            Re.o0 r8 = r8.f17994j     // Catch: java.io.IOException -> L97
            java.lang.String r9 = "Unexpected data length. Bytes read"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.io.IOException -> L97
            r8.a(r1, r9)     // Catch: java.io.IOException -> L97
            goto Lb6
        L97:
            r1 = move-exception
            goto La1
        L99:
            r8.flip()     // Catch: java.io.IOException -> L97
            int r7 = r8.getInt()     // Catch: java.io.IOException -> L97
            goto Lb6
        La1:
            Re.m0 r8 = r10.j()
            java.lang.String r9 = "Failed to read from channel"
            Re.o0 r8 = r8.f17991f
            r8.a(r1, r9)
            goto Lb6
        Lad:
            Re.m0 r1 = r10.j()
            Re.o0 r1 = r1.f17991f
            r1.b(r3)
        Lb6:
            Re.b0 r1 = r2.o()
            r1.n()
            int r1 = r1.f17717e
            Re.O0 r2 = r10.k()
            r2.g()
            if (r7 <= r1) goto Ldd
            Re.m0 r10 = r10.j()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Re.o0 r10 = r10.f17991f
            java.lang.String r2 = "Panic: can't downgrade version. Previous, current version"
            r10.c(r2, r0, r1)
            goto L196
        Ldd:
            if (r7 >= r1) goto L196
            java.nio.channels.FileChannel r2 = r10.f17755Z
            Re.O0 r8 = r10.k()
            r8.g()
            if (r2 == 0) goto L144
            boolean r8 = r2.isOpen()
            if (r8 != 0) goto Lf1
            goto L144
        Lf1:
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r6)
            r3.putInt(r1)
            r3.flip()
            r2.truncate(r4)     // Catch: java.io.IOException -> L122
            r2.write(r3)     // Catch: java.io.IOException -> L122
            r2.force(r0)     // Catch: java.io.IOException -> L122
            long r3 = r2.size()     // Catch: java.io.IOException -> L122
            r5 = 4
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L124
            Re.m0 r0 = r10.j()     // Catch: java.io.IOException -> L122
            Re.o0 r0 = r0.f17991f     // Catch: java.io.IOException -> L122
            java.lang.String r3 = "Error writing to channel. Bytes written"
            long r4 = r2.size()     // Catch: java.io.IOException -> L122
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch: java.io.IOException -> L122
            r0.a(r2, r3)     // Catch: java.io.IOException -> L122
            goto L124
        L122:
            r0 = move-exception
            goto L138
        L124:
            Re.m0 r10 = r10.j()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Re.o0 r10 = r10.f17987H
            java.lang.String r2 = "Storage version upgraded. Previous, current version"
            r10.c(r2, r0, r1)
            goto L196
        L138:
            Re.m0 r2 = r10.j()
            java.lang.String r3 = "Failed to write to channel"
            Re.o0 r2 = r2.f17991f
            r2.a(r0, r3)
            goto L14d
        L144:
            Re.m0 r0 = r10.j()
            Re.o0 r0 = r0.f17991f
            r0.b(r3)
        L14d:
            Re.m0 r10 = r10.j()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Re.o0 r10 = r10.f17991f
            java.lang.String r2 = "Storage version upgrade failed. Previous, current version"
            r10.c(r2, r0, r1)
            goto L196
        L161:
            r0 = move-exception
            goto L173
        L163:
            r0 = move-exception
            goto L17f
        L165:
            r0 = move-exception
            goto L18b
        L167:
            Re.m0 r0 = r10.j()     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            Re.o0 r0 = r0.f17991f     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            java.lang.String r1 = "Storage concurrent data access panic"
            r0.b(r1)     // Catch: java.nio.channels.OverlappingFileLockException -> L161 java.io.IOException -> L163 java.io.FileNotFoundException -> L165
            goto L196
        L173:
            Re.m0 r10 = r10.j()
            java.lang.String r1 = "Storage lock already acquired"
            Re.o0 r10 = r10.f17994j
            r10.a(r0, r1)
            goto L196
        L17f:
            Re.m0 r10 = r10.j()
            java.lang.String r1 = "Failed to access storage lock file"
            Re.o0 r10 = r10.f17991f
            r10.a(r0, r1)
            goto L196
        L18b:
            Re.m0 r10 = r10.j()
            java.lang.String r1 = "Failed to acquire storage lock"
            Re.o0 r10 = r10.f17991f
            r10.a(r0, r1)
        L196:
            return
    }

    @Override // Re.InterfaceC1997w1
    public final Re.C1947m0 j() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            p283ne.C5538m.h(r0)
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            return r0
    }

    public final void j0() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f17779y
            boolean r1 = r1.get()
            if (r1 == 0) goto L9
            return
        L9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "UploadController is not initialized"
            r1.<init>(r0)
            throw r1
    }

    @Override // Re.InterfaceC1997w1
    public final Re.O0 k() {
            r0 = this;
            Re.R0 r0 = r0.f17778x
            p283ne.C5538m.h(r0)
            Re.O0 r0 = r0.f17601k
            Re.R0.h(r0)
            return r0
    }

    public final void k0() {
            r11 = this;
            F9.k.f(r11)
            r0 = 1
            r11.f17753X = r0
            r0 = 0
            Re.R0 r1 = r11.f17778x     // Catch: java.lang.Throwable -> L22
            Re.K2 r1 = r1.s()     // Catch: java.lang.Throwable -> L22
            java.lang.Boolean r1 = r1.f17448e     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L25
            Re.m0 r1 = r11.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r1 = r1.f17994j     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "Upload data called on the client side before use of service was decided"
            r1.b(r2)     // Catch: java.lang.Throwable -> L22
            r11.f17753X = r0
            r11.I()
            return
        L22:
            r1 = move-exception
            goto L176
        L25:
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L3c
            Re.m0 r1 = r11.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "Upload called in the client side when service should be used"
            r1.b(r2)     // Catch: java.lang.Throwable -> L22
            r11.f17753X = r0
            r11.I()
            return
        L3c:
            long r1 = r11.f17746L     // Catch: java.lang.Throwable -> L22
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L4d
            r11.K()     // Catch: java.lang.Throwable -> L22
            r11.f17753X = r0
            r11.I()
            return
        L4d:
            Re.O0 r1 = r11.k()     // Catch: java.lang.Throwable -> L22
            r1.g()     // Catch: java.lang.Throwable -> L22
            java.util.ArrayList r1 = r11.f17757a0     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L69
            Re.m0 r1 = r11.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r1 = r1.f17987H     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "Uploading requested multiple times"
            r1.b(r2)     // Catch: java.lang.Throwable -> L22
            r11.f17753X = r0
            r11.I()
            return
        L69:
            Re.p0 r1 = r11.f17758b     // Catch: java.lang.Throwable -> L22
            t(r1)     // Catch: java.lang.Throwable -> L22
            boolean r1 = r1.r()     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L88
            Re.m0 r1 = r11.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r1 = r1.f17987H     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "Network not connected, ignoring upload request"
            r1.b(r2)     // Catch: java.lang.Throwable -> L22
            r11.K()     // Catch: java.lang.Throwable -> L22
            r11.f17753X = r0
            r11.I()
            return
        L88:
            se.a r1 = r11.b()     // Catch: java.lang.Throwable -> L22
            r1.getClass()     // Catch: java.lang.Throwable -> L22
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L22
            Re.j r5 = r11.Y()     // Catch: java.lang.Throwable -> L22
            Re.S<java.lang.Integer> r6 = Re.I.f17367g0     // Catch: java.lang.Throwable -> L22
            r7 = 0
            int r5 = r5.m(r7, r6)     // Catch: java.lang.Throwable -> L22
            r11.Y()     // Catch: java.lang.Throwable -> L22
            Re.S<java.lang.Long> r6 = Re.I.f17360e     // Catch: java.lang.Throwable -> L22
            java.lang.Object r6 = r6.a(r7)     // Catch: java.lang.Throwable -> L22
            java.lang.Long r6 = (java.lang.Long) r6     // Catch: java.lang.Throwable -> L22
            long r8 = r6.longValue()     // Catch: java.lang.Throwable -> L22
            long r8 = r1 - r8
            r6 = r0
        Lb0:
            if (r6 >= r5) goto Lbb
            boolean r10 = r11.R(r8, r7)     // Catch: java.lang.Throwable -> L22
            if (r10 == 0) goto Lbb
            int r6 = r6 + 1
            goto Lb0
        Lbb:
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: java.lang.Throwable -> L22
            Re.O0 r5 = r11.k()     // Catch: java.lang.Throwable -> L22
            r5.g()     // Catch: java.lang.Throwable -> L22
            r11.J()     // Catch: java.lang.Throwable -> L22
            Re.t3 r5 = r11.f17773j     // Catch: java.lang.Throwable -> L22
            Re.y0 r5 = r5.f18134h     // Catch: java.lang.Throwable -> L22
            long r5 = r5.a()     // Catch: java.lang.Throwable -> L22
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto Le9
            Re.m0 r3 = r11.j()     // Catch: java.lang.Throwable -> L22
            Re.o0 r3 = r3.f17997y     // Catch: java.lang.Throwable -> L22
            java.lang.String r4 = "Uploading events. Elapsed time since last upload attempt (ms)"
            long r5 = r1 - r5
            long r5 = java.lang.Math.abs(r5)     // Catch: java.lang.Throwable -> L22
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L22
            r3.a(r5, r4)     // Catch: java.lang.Throwable -> L22
        Le9:
            Re.o r3 = r11.f17760c     // Catch: java.lang.Throwable -> L22
            t(r3)     // Catch: java.lang.Throwable -> L22
            java.lang.String r3 = r3.q()     // Catch: java.lang.Throwable -> L22
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L22
            r5 = -1
            if (r4 != 0) goto L141
            long r8 = r11.f17761c0     // Catch: java.lang.Throwable -> L22
            int r4 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r4 != 0) goto L13d
            Re.o r4 = r11.f17760c     // Catch: java.lang.Throwable -> L22
            t(r4)     // Catch: java.lang.Throwable -> L22
            android.database.sqlite.SQLiteDatabase r8 = r4.p()     // Catch: java.lang.Throwable -> L121 android.database.sqlite.SQLiteException -> L123
            java.lang.String r9 = "select rowid from raw_events order by rowid desc limit 1;"
            android.database.Cursor r7 = r8.rawQuery(r9, r7)     // Catch: java.lang.Throwable -> L121 android.database.sqlite.SQLiteException -> L123
            boolean r8 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L121 android.database.sqlite.SQLiteException -> L123
            if (r8 != 0) goto L119
            r7.close()     // Catch: java.lang.Throwable -> L22
            goto L134
        L119:
            long r5 = r7.getLong(r0)     // Catch: java.lang.Throwable -> L121 android.database.sqlite.SQLiteException -> L123
            r7.close()     // Catch: java.lang.Throwable -> L22
            goto L134
        L121:
            r1 = move-exception
            goto L137
        L123:
            r8 = move-exception
            Re.m0 r4 = r4.j()     // Catch: java.lang.Throwable -> L121
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L121
            java.lang.String r9 = "Error querying raw events"
            r4.a(r8, r9)     // Catch: java.lang.Throwable -> L121
            if (r7 == 0) goto L134
            r7.close()     // Catch: java.lang.Throwable -> L22
        L134:
            r11.f17761c0 = r5     // Catch: java.lang.Throwable -> L22
            goto L13d
        L137:
            if (r7 == 0) goto L13c
            r7.close()     // Catch: java.lang.Throwable -> L22
        L13c:
            throw r1     // Catch: java.lang.Throwable -> L22
        L13d:
            r11.E(r1, r3)     // Catch: java.lang.Throwable -> L22
            goto L170
        L141:
            r11.f17761c0 = r5     // Catch: java.lang.Throwable -> L22
            Re.o r3 = r11.f17760c     // Catch: java.lang.Throwable -> L22
            t(r3)     // Catch: java.lang.Throwable -> L22
            r11.Y()     // Catch: java.lang.Throwable -> L22
            Re.S<java.lang.Long> r4 = Re.I.f17360e     // Catch: java.lang.Throwable -> L22
            java.lang.Object r4 = r4.a(r7)     // Catch: java.lang.Throwable -> L22
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Throwable -> L22
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L22
            long r1 = r1 - r4
            java.lang.String r1 = r3.Y(r1)     // Catch: java.lang.Throwable -> L22
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L170
            Re.o r2 = r11.f17760c     // Catch: java.lang.Throwable -> L22
            t(r2)     // Catch: java.lang.Throwable -> L22
            Re.P r1 = r2.h0(r1)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L170
            r11.P(r1)     // Catch: java.lang.Throwable -> L22
        L170:
            r11.f17753X = r0
            r11.I()
            return
        L176:
            r11.f17753X = r0
            r11.I()
            throw r1
    }

    public final java.lang.Boolean l(Re.P r5) {
            r4 = this;
            long r0 = r5.y()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            r2 = -2147483648(0xffffffff80000000, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            Re.R0 r4 = r4.f17778x
            if (r0 == 0) goto L2a
            android.content.Context r4 = r4.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            ue.b r4 = p423ue.c.a(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            java.lang.String r0 = r5.f()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            android.content.pm.PackageInfo r4 = r4.b(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            int r4 = r4.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            long r0 = r5.y()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            long r4 = (long) r4     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L49
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            return r4
        L2a:
            android.content.Context r4 = r4.f17583a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            ue.b r4 = p423ue.c.a(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            java.lang.String r0 = r5.f()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            android.content.pm.PackageInfo r4 = r4.b(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            java.lang.String r4 = r4.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            java.lang.String r5 = r5.h()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            if (r5 == 0) goto L49
            boolean r4 = r5.equals(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            if (r4 == 0) goto L49
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
            return r4
        L49:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            r4 = 0
            return r4
    }

    public final long l0() {
            r7 = this;
            se.a r0 = r7.b()
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            Re.t3 r7 = r7.f17773j
            r7.m()
            r7.g()
            Re.y0 r2 = r7.f18136k
            long r3 = r2.a()
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L35
            Re.o4 r7 = r7.e()
            java.security.SecureRandom r7 = r7.v0()
            r3 = 86400000(0x5265c00, float:7.82218E-36)
            int r7 = r7.nextInt(r3)
            long r3 = (long) r7
            r5 = 1
            long r3 = r3 + r5
            r2.b(r3)
        L35:
            long r0 = r0 + r3
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            r2 = 60
            long r0 = r0 / r2
            long r0 = r0 / r2
            r2 = 24
            long r0 = r0 / r2
            return r0
    }

    public final java.lang.String m(Re.C2007y1 r3) {
            r2 = this;
            Re.y1$a r0 = Re.C2007y1.a.zzb
            boolean r3 = r3.i(r0)
            if (r3 == 0) goto L2a
            r3 = 16
            byte[] r3 = new byte[r3]
            Re.o4 r2 = r2.h0()
            java.security.SecureRandom r2 = r2.v0()
            r2.nextBytes(r3)
            java.util.Locale r2 = java.util.Locale.US
            java.math.BigInteger r0 = new java.math.BigInteger
            r1 = 1
            r0.<init>(r1, r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            java.lang.String r0 = "%032x"
            java.lang.String r2 = java.lang.String.format(r2, r0, r3)
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public final java.util.List<Re.O3> o(Re.k4 r13, android.os.Bundle r14) {
            r12 = this;
            Re.O0 r0 = r12.k()
            r0.g()
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.j r0 = r12.Y()
            java.lang.String r1 = r13.f17942a
            Re.S<java.lang.Boolean> r2 = Re.I.f17337U0
            boolean r0 = r0.r(r1, r2)
            if (r0 == 0) goto L12c
            java.lang.String r13 = r13.f17942a
            if (r13 != 0) goto L1e
            goto L12c
        L1e:
            r1 = 0
            if (r14 == 0) goto La7
            java.lang.String r0 = "uriSources"
            int[] r2 = r14.getIntArray(r0)
            java.lang.String r0 = "uriTimestamps"
            long[] r14 = r14.getLongArray(r0)
            if (r2 == 0) goto La7
            if (r14 == 0) goto L9c
            int r0 = r14.length
            int r3 = r2.length
            if (r0 == r3) goto L36
            goto L9c
        L36:
            r3 = r1
        L37:
            int r0 = r2.length
            if (r3 >= r0) goto La7
            Re.o r4 = r12.f17760c
            t(r4)
            r0 = r2[r3]
            r5 = r14[r3]
            p283ne.C5538m.e(r13)
            r4.g()
            r4.m()
            android.database.sqlite.SQLiteDatabase r7 = r4.p()     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.String r8 = "trigger_uris"
            java.lang.String r9 = "app_id=? and source=? and timestamp_millis<=?"
            java.lang.String r10 = java.lang.String.valueOf(r0)     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.String r11 = java.lang.String.valueOf(r5)     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.String[] r10 = new java.lang.String[]{r13, r10, r11}     // Catch: android.database.sqlite.SQLiteException -> L89
            int r7 = r7.delete(r8, r9, r10)     // Catch: android.database.sqlite.SQLiteException -> L89
            Re.m0 r8 = r4.j()     // Catch: android.database.sqlite.SQLiteException -> L89
            Re.o0 r8 = r8.f17987H     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.String r10 = "Pruned "
            r9.<init>(r10)     // Catch: android.database.sqlite.SQLiteException -> L89
            r9.append(r7)     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.String r7 = " trigger URIs. appId, source, timestamp"
            r9.append(r7)     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.String r7 = r9.toString()     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: android.database.sqlite.SQLiteException -> L89
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: android.database.sqlite.SQLiteException -> L89
            r8.d(r7, r13, r0, r5)     // Catch: android.database.sqlite.SQLiteException -> L89
            goto L99
        L89:
            r0 = move-exception
            Re.m0 r4 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r13)
            Re.o0 r4 = r4.f17991f
            java.lang.String r6 = "Error pruning trigger URIs. appId"
            r4.c(r6, r5, r0)
        L99:
            int r3 = r3 + 1
            goto L37
        L9c:
            Re.m0 r14 = r12.j()
            java.lang.String r0 = "Uri sources and timestamps do not match"
            Re.o0 r14 = r14.f17991f
            r14.b(r0)
        La7:
            Re.o r12 = r12.f17760c
            t(r12)
            p283ne.C5538m.e(r13)
            r12.g()
            r12.m()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r12.p()     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            java.lang.String r4 = "trigger_uris"
            java.lang.String r0 = "trigger_uri"
            java.lang.String r5 = "timestamp_millis"
            java.lang.String r6 = "source"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            java.lang.String r10 = "rowid"
            r9 = 0
            r11 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            if (r0 != 0) goto Le4
            r2.close()
            goto L125
        Le4:
            java.lang.String r0 = r2.getString(r1)     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            if (r0 != 0) goto Lf3
            java.lang.String r0 = ""
            goto Lf3
        Led:
            r0 = move-exception
            r12 = r0
            goto L126
        Lf0:
            r0 = move-exception
            r14 = r0
            goto L10f
        Lf3:
            r3 = 1
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            r5 = 2
            int r5 = r2.getInt(r5)     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            Re.O3 r6 = new Re.O3     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            r6.<init>(r5, r3, r0)     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            r14.add(r6)     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            boolean r0 = r2.moveToNext()     // Catch: java.lang.Throwable -> Led android.database.sqlite.SQLiteException -> Lf0
            if (r0 != 0) goto Le4
            r2.close()
            goto L125
        L10f:
            Re.m0 r12 = r12.j()     // Catch: java.lang.Throwable -> Led
            Re.o0 r12 = r12.f17991f     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "Error querying trigger uris. appId"
            Re.n0 r13 = Re.C1947m0.m(r13)     // Catch: java.lang.Throwable -> Led
            r12.c(r0, r13, r14)     // Catch: java.lang.Throwable -> Led
            java.util.List r14 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> Led
            if (r2 == 0) goto L125
            r2.close()
        L125:
            return r14
        L126:
            if (r2 == 0) goto L12b
            r2.close()
        L12b:
            throw r12
        L12c:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            return r12
    }

    public final void p(Re.C1926i r10, Re.k4 r11) {
            r9 = this;
            java.lang.String r0 = r10.f17866a
            p283ne.C5538m.e(r0)
            Re.i4 r0 = r10.f17868c
            p283ne.C5538m.h(r0)
            Re.i4 r0 = r10.f17868c
            java.lang.String r0 = r0.f17890b
            p283ne.C5538m.e(r0)
            Re.O0 r0 = r9.k()
            r0.g()
            r9.j0()
            boolean r0 = f0(r11)
            if (r0 != 0) goto L22
            return
        L22:
            boolean r0 = r11.f17956h
            if (r0 != 0) goto L2a
            r9.e(r11)
            return
        L2a:
            Re.o r0 = r9.f17760c
            t(r0)
            r0.v0()
            r9.e(r11)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = r10.f17866a     // Catch: java.lang.Throwable -> L7f
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> L7f
            Re.o r1 = r9.f17760c     // Catch: java.lang.Throwable -> L7f
            t(r1)     // Catch: java.lang.Throwable -> L7f
            Re.i4 r2 = r10.f17868c     // Catch: java.lang.Throwable -> L7f
            java.lang.String r2 = r2.f17890b     // Catch: java.lang.Throwable -> L7f
            Re.i r1 = r1.f0(r0, r2)     // Catch: java.lang.Throwable -> L7f
            Re.R0 r2 = r9.f17778x
            if (r1 == 0) goto La8
            Re.m0 r3 = r9.j()     // Catch: java.lang.Throwable -> L7f
            Re.o0 r3 = r3.f17997y     // Catch: java.lang.Throwable -> L7f
            java.lang.String r4 = "Removing conditional user property"
            java.lang.String r5 = r10.f17866a     // Catch: java.lang.Throwable -> L7f
            Re.f0 r2 = r2.f17603y     // Catch: java.lang.Throwable -> L7f
            Re.i4 r6 = r10.f17868c     // Catch: java.lang.Throwable -> L7f
            java.lang.String r6 = r6.f17890b     // Catch: java.lang.Throwable -> L7f
            java.lang.String r2 = r2.g(r6)     // Catch: java.lang.Throwable -> L7f
            r3.c(r4, r5, r2)     // Catch: java.lang.Throwable -> L7f
            Re.o r2 = r9.f17760c     // Catch: java.lang.Throwable -> L7f
            t(r2)     // Catch: java.lang.Throwable -> L7f
            Re.i4 r3 = r10.f17868c     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = r3.f17890b     // Catch: java.lang.Throwable -> L7f
            r2.N(r0, r3)     // Catch: java.lang.Throwable -> L7f
            boolean r2 = r1.f17870e     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L82
            Re.o r2 = r9.f17760c     // Catch: java.lang.Throwable -> L7f
            t(r2)     // Catch: java.lang.Throwable -> L7f
            Re.i4 r3 = r10.f17868c     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = r3.f17890b     // Catch: java.lang.Throwable -> L7f
            r2.o0(r0, r3)     // Catch: java.lang.Throwable -> L7f
            goto L82
        L7f:
            r0 = move-exception
            r10 = r0
            goto Ld4
        L82:
            Re.G r10 = r10.l
            if (r10 == 0) goto Lc3
            Re.F r0 = r10.f17260b     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L90
            android.os.Bundle r0 = r0.b0()     // Catch: java.lang.Throwable -> L7f
        L8e:
            r4 = r0
            goto L92
        L90:
            r0 = 0
            goto L8e
        L92:
            Re.o4 r2 = r9.h0()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = r10.f17259a     // Catch: java.lang.Throwable -> L7f
            java.lang.String r5 = r1.f17867b     // Catch: java.lang.Throwable -> L7f
            long r6 = r10.f17262d     // Catch: java.lang.Throwable -> L7f
            r8 = 1
            Re.G r10 = r2.r(r3, r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L7f
            p283ne.C5538m.h(r10)     // Catch: java.lang.Throwable -> L7f
            r9.V(r10, r11)     // Catch: java.lang.Throwable -> L7f
            goto Lc3
        La8:
            Re.m0 r11 = r9.j()     // Catch: java.lang.Throwable -> L7f
            Re.o0 r11 = r11.f17994j     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = "Conditional user property doesn't exist"
            java.lang.String r1 = r10.f17866a     // Catch: java.lang.Throwable -> L7f
            Re.n0 r1 = Re.C1947m0.m(r1)     // Catch: java.lang.Throwable -> L7f
            Re.f0 r2 = r2.f17603y     // Catch: java.lang.Throwable -> L7f
            Re.i4 r10 = r10.f17868c     // Catch: java.lang.Throwable -> L7f
            java.lang.String r10 = r10.f17890b     // Catch: java.lang.Throwable -> L7f
            java.lang.String r10 = r2.g(r10)     // Catch: java.lang.Throwable -> L7f
            r11.c(r0, r1, r10)     // Catch: java.lang.Throwable -> L7f
        Lc3:
            Re.o r10 = r9.f17760c     // Catch: java.lang.Throwable -> L7f
            t(r10)     // Catch: java.lang.Throwable -> L7f
            r10.z0()     // Catch: java.lang.Throwable -> L7f
            Re.o r9 = r9.f17760c
            t(r9)
            r9.x0()
            return
        Ld4:
            Re.o r9 = r9.f17760c
            t(r9)
            r9.x0()
            throw r10
    }

    public final void q(Re.G r20, Re.k4 r21) {
            r19 = this;
            r1 = r19
            r0 = r21
            java.lang.String r2 = "_s"
            java.lang.String r3 = "_sid"
            p283ne.C5538m.h(r0)
            java.lang.String r4 = r0.f17942a
            p283ne.C5538m.e(r4)
            Re.O0 r5 = r1.k()
            r5.g()
            r1.j0()
            Re.q0 r5 = Re.C1967q0.b(r20)
            Re.O0 r6 = r1.k()
            r6.g()
            Re.D2 r6 = r1.f17771h0
            r7 = 0
            if (r6 == 0) goto L38
            java.lang.String r6 = r1.f17772i0
            if (r6 == 0) goto L38
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L35
            goto L38
        L35:
            Re.D2 r6 = r1.f17771h0
            goto L39
        L38:
            r6 = r7
        L39:
            android.os.Bundle r8 = r5.f18067d
            r9 = 0
            Re.o4.z(r6, r8, r9)
            Re.G r5 = r5.a()
            r1.g0()
            java.lang.String r6 = r0.f17944b
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L57
            java.lang.String r6 = r0.f17933M
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L57
            return
        L57:
            boolean r6 = r0.f17956h
            if (r6 != 0) goto L5f
            r1.e(r0)
            return
        L5f:
            java.util.List<java.lang.String> r6 = r0.f17936U
            if (r6 == 0) goto L9a
            java.lang.String r8 = r5.f17259a
            boolean r6 = r6.contains(r8)
            if (r6 == 0) goto L8c
            Re.F r6 = r5.f17260b
            android.os.Bundle r6 = r6.b0()
            java.lang.String r8 = "ga_safelisted"
            r10 = 1
            r6.putLong(r8, r10)
            Re.G r12 = new Re.G
            Re.F r14 = new Re.F
            r14.<init>(r6)
            long r10 = r5.f17262d
            java.lang.String r13 = r5.f17259a
            java.lang.String r15 = r5.f17261c
            r16 = r10
            r12.<init>(r13, r14, r15, r16)
            r5 = r12
            goto L9a
        L8c:
            Re.m0 r0 = r1.j()
            java.lang.String r1 = r5.f17261c
            Re.o0 r0 = r0.f17997y
            java.lang.String r2 = "Dropping non-safelisted event. appId, event name, origin"
            r0.d(r2, r4, r8, r1)
            return
        L9a:
            Re.o r6 = r1.f17760c
            t(r6)
            r6.v0()
            com.google.android.gms.internal.measurement.E5 r6 = com.google.android.gms.internal.measurement.E5.f53430b     // Catch: java.lang.Throwable -> L10e
            r6.get()     // Catch: java.lang.Throwable -> L10e
            Re.j r6 = r1.Y()     // Catch: java.lang.Throwable -> L10e
            Re.S<java.lang.Boolean> r8 = Re.I.f17377j1     // Catch: java.lang.Throwable -> L10e
            boolean r6 = r6.r(r7, r8)     // Catch: java.lang.Throwable -> L10e
            r10 = 0
            java.lang.String r8 = r5.f17259a
            if (r6 == 0) goto L11d
            boolean r6 = r2.equals(r8)     // Catch: java.lang.Throwable -> L10e
            if (r6 == 0) goto L11d
            Re.o r6 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r6)     // Catch: java.lang.Throwable -> L10e
            boolean r2 = r6.q0(r4, r2)     // Catch: java.lang.Throwable -> L10e
            if (r2 != 0) goto L11d
            Re.F r2 = r5.f17260b     // Catch: java.lang.Throwable -> L10e
            android.os.Bundle r2 = r2.f17241a     // Catch: java.lang.Throwable -> L10e
            long r12 = r2.getLong(r3)     // Catch: java.lang.Throwable -> L10e
            int r2 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r2 == 0) goto L11d
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            java.lang.String r6 = "_f"
            boolean r2 = r2.q0(r4, r6)     // Catch: java.lang.Throwable -> L10e
            if (r2 != 0) goto L111
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            java.lang.String r6 = "_v"
            boolean r2 = r2.q0(r4, r6)     // Catch: java.lang.Throwable -> L10e
            if (r2 == 0) goto Lef
            goto L111
        Lef:
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            se.a r6 = r1.b()     // Catch: java.lang.Throwable -> L10e
            r6.getClass()     // Catch: java.lang.Throwable -> L10e
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L10e
            r12 = 15000(0x3a98, double:7.411E-320)
            long r6 = r6 - r12
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            android.os.Bundle r7 = r1.h(r5, r4)     // Catch: java.lang.Throwable -> L10e
            r2.M(r4, r6, r3, r7)     // Catch: java.lang.Throwable -> L10e
            goto L11d
        L10e:
            r0 = move-exception
            goto L33f
        L111:
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            android.os.Bundle r6 = r1.h(r5, r4)     // Catch: java.lang.Throwable -> L10e
            r2.M(r4, r7, r3, r6)     // Catch: java.lang.Throwable -> L10e
        L11d:
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            p283ne.C5538m.e(r4)     // Catch: java.lang.Throwable -> L10e
            r2.g()     // Catch: java.lang.Throwable -> L10e
            r2.m()     // Catch: java.lang.Throwable -> L10e
            r3 = r20
            long r6 = r3.f17262d
            int r3 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r3 >= 0) goto L149
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r2 = r2.f17994j     // Catch: java.lang.Throwable -> L10e
            java.lang.String r10 = "Invalid time querying timed out conditional properties"
            Re.n0 r11 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L10e
            java.lang.Long r12 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            r2.c(r10, r11, r12)     // Catch: java.lang.Throwable -> L10e
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L10e
            goto L157
        L149:
            java.lang.String r10 = "active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout"
            java.lang.String r11 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            java.lang.String[] r11 = new java.lang.String[]{r4, r11}     // Catch: java.lang.Throwable -> L10e
            java.util.List r2 = r2.C(r10, r11)     // Catch: java.lang.Throwable -> L10e
        L157:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L10e
        L15b:
            boolean r10 = r2.hasNext()     // Catch: java.lang.Throwable -> L10e
            Re.R0 r11 = r1.f17778x
            if (r10 == 0) goto L1a1
            java.lang.Object r10 = r2.next()     // Catch: java.lang.Throwable -> L10e
            Re.i r10 = (Re.C1926i) r10     // Catch: java.lang.Throwable -> L10e
            if (r10 == 0) goto L15b
            Re.m0 r12 = r1.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r12 = r12.f17987H     // Catch: java.lang.Throwable -> L10e
            java.lang.String r13 = "User property timed out"
            java.lang.String r14 = r10.f17866a     // Catch: java.lang.Throwable -> L10e
            Re.f0 r11 = r11.f17603y     // Catch: java.lang.Throwable -> L10e
            Re.i4 r15 = r10.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.String r15 = r15.f17890b     // Catch: java.lang.Throwable -> L10e
            java.lang.String r11 = r11.g(r15)     // Catch: java.lang.Throwable -> L10e
            Re.i4 r15 = r10.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.Object r15 = r15.a()     // Catch: java.lang.Throwable -> L10e
            r12.d(r13, r14, r11, r15)     // Catch: java.lang.Throwable -> L10e
            Re.G r11 = r10.f17872g     // Catch: java.lang.Throwable -> L10e
            if (r11 == 0) goto L194
            Re.G r12 = new Re.G     // Catch: java.lang.Throwable -> L10e
            r12.<init>(r11, r6)     // Catch: java.lang.Throwable -> L10e
            r1.V(r12, r0)     // Catch: java.lang.Throwable -> L10e
        L194:
            Re.o r11 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r11)     // Catch: java.lang.Throwable -> L10e
            Re.i4 r10 = r10.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.String r10 = r10.f17890b     // Catch: java.lang.Throwable -> L10e
            r11.N(r4, r10)     // Catch: java.lang.Throwable -> L10e
            goto L15b
        L1a1:
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            p283ne.C5538m.e(r4)     // Catch: java.lang.Throwable -> L10e
            r2.g()     // Catch: java.lang.Throwable -> L10e
            r2.m()     // Catch: java.lang.Throwable -> L10e
            if (r3 >= 0) goto L1c7
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r2 = r2.f17994j     // Catch: java.lang.Throwable -> L10e
            java.lang.String r10 = "Invalid time querying expired conditional properties"
            Re.n0 r12 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L10e
            java.lang.Long r13 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            r2.c(r10, r12, r13)     // Catch: java.lang.Throwable -> L10e
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L10e
            goto L1d5
        L1c7:
            java.lang.String r10 = "active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live"
            java.lang.String r12 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            java.lang.String[] r12 = new java.lang.String[]{r4, r12}     // Catch: java.lang.Throwable -> L10e
            java.util.List r2 = r2.C(r10, r12)     // Catch: java.lang.Throwable -> L10e
        L1d5:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L10e
            int r12 = r2.size()     // Catch: java.lang.Throwable -> L10e
            r10.<init>(r12)     // Catch: java.lang.Throwable -> L10e
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L10e
        L1e2:
            boolean r12 = r2.hasNext()     // Catch: java.lang.Throwable -> L10e
            if (r12 == 0) goto L232
            java.lang.Object r12 = r2.next()     // Catch: java.lang.Throwable -> L10e
            Re.i r12 = (Re.C1926i) r12     // Catch: java.lang.Throwable -> L10e
            if (r12 == 0) goto L1e2
            Re.m0 r13 = r1.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r13 = r13.f17987H     // Catch: java.lang.Throwable -> L10e
            java.lang.String r14 = "User property expired"
            java.lang.String r15 = r12.f17866a     // Catch: java.lang.Throwable -> L10e
            Re.f0 r9 = r11.f17603y     // Catch: java.lang.Throwable -> L10e
            r20 = r2
            Re.i4 r2 = r12.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.String r2 = r2.f17890b     // Catch: java.lang.Throwable -> L10e
            java.lang.String r2 = r9.g(r2)     // Catch: java.lang.Throwable -> L10e
            Re.i4 r9 = r12.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.Object r9 = r9.a()     // Catch: java.lang.Throwable -> L10e
            r13.d(r14, r15, r2, r9)     // Catch: java.lang.Throwable -> L10e
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            Re.i4 r9 = r12.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.String r9 = r9.f17890b     // Catch: java.lang.Throwable -> L10e
            r2.o0(r4, r9)     // Catch: java.lang.Throwable -> L10e
            Re.G r2 = r12.l     // Catch: java.lang.Throwable -> L10e
            if (r2 == 0) goto L222
            r10.add(r2)     // Catch: java.lang.Throwable -> L10e
        L222:
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            Re.i4 r9 = r12.f17868c     // Catch: java.lang.Throwable -> L10e
            java.lang.String r9 = r9.f17890b     // Catch: java.lang.Throwable -> L10e
            r2.N(r4, r9)     // Catch: java.lang.Throwable -> L10e
            r2 = r20
            r9 = 0
            goto L1e2
        L232:
            int r2 = r10.size()     // Catch: java.lang.Throwable -> L10e
            r9 = 0
        L237:
            if (r9 >= r2) goto L24a
            java.lang.Object r12 = r10.get(r9)     // Catch: java.lang.Throwable -> L10e
            int r9 = r9 + 1
            Re.G r12 = (Re.G) r12     // Catch: java.lang.Throwable -> L10e
            Re.G r13 = new Re.G     // Catch: java.lang.Throwable -> L10e
            r13.<init>(r12, r6)     // Catch: java.lang.Throwable -> L10e
            r1.V(r13, r0)     // Catch: java.lang.Throwable -> L10e
            goto L237
        L24a:
            Re.o r2 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r2)     // Catch: java.lang.Throwable -> L10e
            p283ne.C5538m.e(r4)     // Catch: java.lang.Throwable -> L10e
            p283ne.C5538m.e(r8)     // Catch: java.lang.Throwable -> L10e
            r2.g()     // Catch: java.lang.Throwable -> L10e
            r2.m()     // Catch: java.lang.Throwable -> L10e
            if (r3 >= 0) goto L27b
            Re.m0 r3 = r2.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r3 = r3.f17994j     // Catch: java.lang.Throwable -> L10e
            java.lang.String r9 = "Invalid time querying triggered conditional properties"
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L10e
            Re.R0 r2 = r2.f18141a     // Catch: java.lang.Throwable -> L10e
            Re.f0 r2 = r2.f17603y     // Catch: java.lang.Throwable -> L10e
            java.lang.String r2 = r2.c(r8)     // Catch: java.lang.Throwable -> L10e
            java.lang.Long r8 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            r3.d(r9, r4, r2, r8)     // Catch: java.lang.Throwable -> L10e
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L10e
            goto L289
        L27b:
            java.lang.String r3 = "active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout"
            java.lang.String r9 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L10e
            java.lang.String[] r4 = new java.lang.String[]{r4, r8, r9}     // Catch: java.lang.Throwable -> L10e
            java.util.List r2 = r2.C(r3, r4)     // Catch: java.lang.Throwable -> L10e
        L289:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L10e
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L10e
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L10e
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L10e
        L296:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Throwable -> L10e
            if (r4 == 0) goto L313
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L10e
            Re.i r4 = (Re.C1926i) r4     // Catch: java.lang.Throwable -> L10e
            if (r4 == 0) goto L296
            Re.i4 r8 = r4.f17868c     // Catch: java.lang.Throwable -> L10e
            Re.l4 r12 = new Re.l4     // Catch: java.lang.Throwable -> L10e
            java.lang.String r13 = r4.f17866a     // Catch: java.lang.Throwable -> L10e
            p283ne.C5538m.h(r13)     // Catch: java.lang.Throwable -> L10e
            java.lang.String r14 = r4.f17867b     // Catch: java.lang.Throwable -> L10e
            java.lang.String r15 = r8.f17890b     // Catch: java.lang.Throwable -> L10e
            java.lang.Object r18 = r8.a()     // Catch: java.lang.Throwable -> L10e
            p283ne.C5538m.h(r18)     // Catch: java.lang.Throwable -> L10e
            r16 = r6
            r12.<init>(r13, r14, r15, r16, r18)     // Catch: java.lang.Throwable -> L10e
            r6 = r16
            java.lang.Object r8 = r12.f17985e     // Catch: java.lang.Throwable -> L10e
            java.lang.String r9 = r12.f17983c     // Catch: java.lang.Throwable -> L10e
            Re.o r10 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r10)     // Catch: java.lang.Throwable -> L10e
            boolean r10 = r10.R(r12)     // Catch: java.lang.Throwable -> L10e
            if (r10 == 0) goto L2e2
            Re.m0 r10 = r1.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r10 = r10.f17987H     // Catch: java.lang.Throwable -> L10e
            java.lang.String r13 = "User property triggered"
            java.lang.String r14 = r4.f17866a     // Catch: java.lang.Throwable -> L10e
            Re.f0 r15 = r11.f17603y     // Catch: java.lang.Throwable -> L10e
            java.lang.String r9 = r15.g(r9)     // Catch: java.lang.Throwable -> L10e
            r10.d(r13, r14, r9, r8)     // Catch: java.lang.Throwable -> L10e
            goto L2f9
        L2e2:
            Re.m0 r10 = r1.j()     // Catch: java.lang.Throwable -> L10e
            Re.o0 r10 = r10.f17991f     // Catch: java.lang.Throwable -> L10e
            java.lang.String r13 = "Too many active user properties, ignoring"
            java.lang.String r14 = r4.f17866a     // Catch: java.lang.Throwable -> L10e
            Re.n0 r14 = Re.C1947m0.m(r14)     // Catch: java.lang.Throwable -> L10e
            Re.f0 r15 = r11.f17603y     // Catch: java.lang.Throwable -> L10e
            java.lang.String r9 = r15.g(r9)     // Catch: java.lang.Throwable -> L10e
            r10.d(r13, r14, r9, r8)     // Catch: java.lang.Throwable -> L10e
        L2f9:
            Re.G r8 = r4.f17874j     // Catch: java.lang.Throwable -> L10e
            if (r8 == 0) goto L300
            r3.add(r8)     // Catch: java.lang.Throwable -> L10e
        L300:
            Re.i4 r8 = new Re.i4     // Catch: java.lang.Throwable -> L10e
            r8.<init>(r12)     // Catch: java.lang.Throwable -> L10e
            r4.f17868c = r8     // Catch: java.lang.Throwable -> L10e
            r8 = 1
            r4.f17870e = r8     // Catch: java.lang.Throwable -> L10e
            Re.o r8 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r8)     // Catch: java.lang.Throwable -> L10e
            r8.P(r4)     // Catch: java.lang.Throwable -> L10e
            goto L296
        L313:
            r1.V(r5, r0)     // Catch: java.lang.Throwable -> L10e
            int r2 = r3.size()     // Catch: java.lang.Throwable -> L10e
            r9 = 0
        L31b:
            if (r9 >= r2) goto L32e
            java.lang.Object r4 = r3.get(r9)     // Catch: java.lang.Throwable -> L10e
            int r9 = r9 + 1
            Re.G r4 = (Re.G) r4     // Catch: java.lang.Throwable -> L10e
            Re.G r5 = new Re.G     // Catch: java.lang.Throwable -> L10e
            r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> L10e
            r1.V(r5, r0)     // Catch: java.lang.Throwable -> L10e
            goto L31b
        L32e:
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> L10e
            t(r0)     // Catch: java.lang.Throwable -> L10e
            r0.z0()     // Catch: java.lang.Throwable -> L10e
            Re.o r0 = r1.f17760c
            t(r0)
            r0.x0()
            return
        L33f:
            Re.o r1 = r1.f17760c
            t(r1)
            r1.x0()
            throw r0
    }

    public final void r(Re.G r44, java.lang.String r45) {
            r43 = this;
            r0 = r43
            r1 = r44
            r3 = r45
            Re.o r2 = r0.f17760c
            t(r2)
            Re.P r2 = r2.h0(r3)
            if (r2 == 0) goto L133
            java.lang.String r4 = r2.h()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L1d
            goto L133
        L1d:
            java.lang.Boolean r4 = r0.l(r2)
            if (r4 != 0) goto L3d
            java.lang.String r4 = "_ui"
            java.lang.String r5 = r1.f17259a
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L53
            Re.m0 r4 = r0.j()
            Re.n0 r5 = Re.C1947m0.m(r3)
            Re.o0 r4 = r4.f17994j
            java.lang.String r6 = "Could not find package. appId"
            r4.a(r5, r6)
            goto L53
        L3d:
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L53
            Re.m0 r0 = r0.j()
            Re.n0 r1 = Re.C1947m0.m(r3)
            Re.o0 r0 = r0.f17991f
            java.lang.String r2 = "App version does not match; dropping event. appId"
            r0.a(r1, r2)
            return
        L53:
            Re.k4 r4 = new Re.k4
            r5 = r4
            java.lang.String r4 = r2.j()
            r6 = r5
            java.lang.String r5 = r2.h()
            r8 = r6
            long r6 = r2.y()
            Re.R0 r9 = r2.f17527a
            Re.O0 r10 = r9.f17601k
            Re.R0.h(r10)
            r10.g()
            r10 = r8
            java.lang.String r8 = r2.l
            Re.O0 r11 = r9.f17601k
            Re.R0.h(r11)
            r11.g()
            long r11 = r2.f17538m
            Re.O0 r13 = r9.f17601k
            Re.R0.h(r13)
            r13.g()
            r13 = r11
            long r11 = r2.f17539n
            Re.O0 r15 = r9.f17601k
            Re.R0.h(r15)
            r15.g()
            r15 = r13
            boolean r14 = r2.f17540o
            r17 = r15
            java.lang.String r16 = r2.i()
            Re.O0 r13 = r9.f17601k
            Re.R0.h(r13)
            r13.g()
            boolean r13 = r2.f17541p
            java.lang.String r22 = r2.d()
            java.lang.Boolean r23 = r2.U()
            long r24 = r2.N()
            Re.O0 r15 = r9.f17601k
            Re.R0.h(r15)
            r15.g()
            java.util.ArrayList r15 = r2.f17545t
            Re.y1 r19 = r0.M(r3)
            java.lang.String r27 = r19.l()
            boolean r30 = r2.n()
            r19 = r4
            Re.O0 r4 = r9.f17601k
            Re.R0.h(r4)
            r4.g()
            r20 = r5
            long r4 = r2.w
            r31 = r4
            Re.y1 r4 = r0.M(r3)
            Re.y r5 = r0.W(r3)
            java.lang.String r5 = r5.f18219b
            Re.O0 r3 = r9.f17601k
            Re.R0.h(r3)
            r3.g()
            int r3 = r2.f17549y
            Re.O0 r9 = r9.f17601k
            Re.R0.h(r9)
            r9.g()
            r34 = r5
            r28 = r6
            long r5 = r2.f17509C
            java.lang.String r38 = r2.l()
            java.lang.String r39 = r2.k()
            int r42 = r2.o()
            r36 = r5
            r6 = r28
            java.lang.String r28 = ""
            r29 = 0
            r5 = r20
            r20 = r13
            r13 = 0
            r26 = r15
            r15 = 0
            r2 = r10
            r9 = r17
            r17 = 0
            r21 = r19
            r19 = 0
            r33 = r21
            r21 = 0
            int r4 = r4.f18230b
            r40 = 0
            r35 = r33
            r33 = r4
            r4 = r35
            r35 = r3
            r3 = r45
            r2.<init>(r3, r4, r5, r6, r8, r9, r11, r13, r14, r15, r16, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r38, r39, r40, r42)
            r0.O(r1, r2)
            return
        L133:
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "No app data available; dropping event"
            Re.o0 r0 = r0.f17997y
            r0.a(r3, r1)
            return
    }

    public final void s(Re.P r11, com.google.android.gms.internal.measurement.O1.a r12) {
            r10 = this;
            F9.k.f(r10)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r12.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.lang.String r0 = r0.N()
            java.util.EnumMap r1 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r2 = Re.C2007y1.a.class
            r1.<init>(r2)
            int r2 = r0.length()
            Re.y1$a[] r3 = Re.C2007y1.a.values()
            int r3 = r3.length
            r4 = 0
            r5 = 1
            if (r2 < r3) goto L4a
            char r2 = r0.charAt(r4)
            r3 = 49
            if (r2 == r3) goto L28
            goto L4a
        L28:
            Re.y1$a[] r2 = Re.C2007y1.a.values()
            int r3 = r2.length
            r6 = r4
            r7 = r5
        L2f:
            if (r6 >= r3) goto L44
            r8 = r2[r6]
            int r9 = r7 + 1
            char r7 = r0.charAt(r7)
            Re.n r7 = Re.EnumC1951n.e(r7)
            r1.put(r8, r7)
            int r6 = r6 + 1
            r7 = r9
            goto L2f
        L44:
            Re.k r0 = new Re.k
            r0.<init>(r1)
            goto L4f
        L4a:
            Re.k r0 = new Re.k
            r0.<init>()
        L4f:
            java.lang.String r1 = r11.f()
            Re.O0 r2 = r10.k()
            r2.g()
            r10.j0()
            Re.y1 r1 = r10.M(r1)
            int[] r2 = Re.g4.f17848a
            java.util.EnumMap<Re.y1$a, Re.A1> r3 = r1.f18229a
            Re.y1$a r6 = Re.C2007y1.a.zza
            java.lang.Object r7 = r3.get(r6)
            Re.A1 r7 = (Re.A1) r7
            if (r7 != 0) goto L71
            Re.A1 r7 = Re.A1.zza
        L71:
            int r7 = r7.ordinal()
            r7 = r2[r7]
            r8 = 3
            r9 = 2
            int r1 = r1.f18230b
            if (r7 == r5) goto L8b
            if (r7 == r9) goto L87
            if (r7 == r8) goto L87
            Re.n r7 = Re.EnumC1951n.zzi
            r0.b(r6, r7)
            goto L90
        L87:
            r0.a(r6, r1)
            goto L90
        L8b:
            Re.n r7 = Re.EnumC1951n.zzh
            r0.b(r6, r7)
        L90:
            Re.y1$a r6 = Re.C2007y1.a.zzb
            java.lang.Object r3 = r3.get(r6)
            Re.A1 r3 = (Re.A1) r3
            if (r3 != 0) goto L9c
            Re.A1 r3 = Re.A1.zza
        L9c:
            int r3 = r3.ordinal()
            r2 = r2[r3]
            if (r2 == r5) goto Lb2
            if (r2 == r9) goto Lae
            if (r2 == r8) goto Lae
            Re.n r1 = Re.EnumC1951n.zzi
            r0.b(r6, r1)
            goto Lb7
        Lae:
            r0.a(r6, r1)
            goto Lb7
        Lb2:
            Re.n r1 = Re.EnumC1951n.zzh
            r0.b(r6, r1)
        Lb7:
            java.lang.String r1 = r11.f()
            Re.O0 r2 = r10.k()
            r2.g()
            r10.j0()
            Re.y r2 = r10.W(r1)
            Re.y1 r3 = r10.M(r1)
            Re.y r1 = r10.d(r1, r2, r3, r0)
            java.lang.Boolean r2 = r1.f18220c
            p283ne.C5538m.h(r2)
            boolean r2 = r2.booleanValue()
            r12.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r12.f53885b
            com.google.android.gms.internal.measurement.O1 r3 = (com.google.android.gms.internal.measurement.O1) r3
            com.google.android.gms.internal.measurement.O1.p0(r3, r2)
            java.lang.String r1 = r1.f18221d
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto Lf6
            r12.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r12.f53885b
            com.google.android.gms.internal.measurement.O1 r2 = (com.google.android.gms.internal.measurement.O1) r2
            com.google.android.gms.internal.measurement.O1.B1(r2, r1)
        Lf6:
            F9.k.f(r10)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r12.f53885b
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1
            com.google.android.gms.internal.measurement.C3 r1 = r1.c0()
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            java.util.Iterator r1 = r1.iterator()
        L109:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = "_npa"
            if (r2 == 0) goto L122
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            java.lang.String r6 = r2.H()
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L109
            goto L123
        L122:
            r2 = 0
        L123:
            if (r2 == 0) goto L1a0
            Re.y1$a r1 = Re.C2007y1.a.zzd
            java.util.EnumMap<Re.y1$a, Re.n> r6 = r0.f17913a
            java.lang.Object r6 = r6.get(r1)
            Re.n r6 = (Re.EnumC1951n) r6
            if (r6 != 0) goto L133
            Re.n r6 = Re.EnumC1951n.zza
        L133:
            Re.n r7 = Re.EnumC1951n.zza
            if (r6 != r7) goto L1f7
            Re.o r6 = r10.f17760c
            t(r6)
            java.lang.String r7 = r11.f()
            Re.l4 r3 = r6.j0(r7, r3)
            if (r3 == 0) goto L16d
            java.lang.String r2 = "tcf"
            java.lang.String r3 = r3.f17982b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L157
            Re.n r2 = Re.EnumC1951n.zzg
            r0.b(r1, r2)
            goto L1f7
        L157:
            java.lang.String r2 = "app"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L166
            Re.n r2 = Re.EnumC1951n.zzf
            r0.b(r1, r2)
            goto L1f7
        L166:
            Re.n r2 = Re.EnumC1951n.zzd
            r0.b(r1, r2)
            goto L1f7
        L16d:
            java.lang.Boolean r3 = r11.U()
            if (r3 == 0) goto L19a
            boolean r6 = r3.booleanValue()
            if (r6 == 0) goto L183
            long r6 = r2.C()
            r8 = 1
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L19a
        L183:
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L194
            long r2 = r2.C()
            r6 = 0
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 == 0) goto L194
            goto L19a
        L194:
            Re.n r2 = Re.EnumC1951n.zzd
            r0.b(r1, r2)
            goto L1f7
        L19a:
            Re.n r2 = Re.EnumC1951n.zzf
            r0.b(r1, r2)
            goto L1f7
        L1a0:
            java.lang.String r1 = r11.f()
            int r1 = r10.c(r1, r0)
            com.google.android.gms.internal.measurement.T1$a r2 = com.google.android.gms.internal.measurement.T1.F()
            r2.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r6 = r2.f53885b
            com.google.android.gms.internal.measurement.T1 r6 = (com.google.android.gms.internal.measurement.T1) r6
            com.google.android.gms.internal.measurement.T1.w(r6, r3)
            se.a r3 = r10.b()
            r3.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            r2.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r2.f53885b
            com.google.android.gms.internal.measurement.T1 r3 = (com.google.android.gms.internal.measurement.T1) r3
            com.google.android.gms.internal.measurement.T1.A(r3, r6)
            long r6 = (long) r1
            r2.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r2.f53885b
            com.google.android.gms.internal.measurement.T1 r3 = (com.google.android.gms.internal.measurement.T1) r3
            com.google.android.gms.internal.measurement.T1.v(r3, r6)
            com.google.android.gms.internal.measurement.t3 r2 = r2.i()
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            r12.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r12.f53885b
            com.google.android.gms.internal.measurement.O1 r3 = (com.google.android.gms.internal.measurement.O1) r3
            com.google.android.gms.internal.measurement.O1.E(r3, r2)
            Re.m0 r2 = r10.j()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = "Setting user property"
            java.lang.String r6 = "non_personalized_ads(_npa)"
            Re.o0 r2 = r2.f17987H
            r2.c(r3, r6, r1)
        L1f7:
            java.lang.String r0 = r0.toString()
            r12.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r12.f53885b
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1
            com.google.android.gms.internal.measurement.O1.r1(r1, r0)
            Re.G0 r10 = r10.f17756a
            java.lang.String r11 = r11.f()
            r10.g()
            r10.G(r11)
            com.google.android.gms.internal.measurement.q1 r10 = r10.y(r11)
            if (r10 != 0) goto L218
            goto L227
        L218:
            boolean r11 = r10.z()
            if (r11 == 0) goto L227
            boolean r10 = r10.y()
            if (r10 == 0) goto L225
            goto L227
        L225:
            r10 = r4
            goto L228
        L227:
            r10 = r5
        L228:
            java.util.List r11 = r12.v()
            r0 = r4
        L22d:
            int r1 = r11.size()
            if (r0 >= r1) goto L2cc
            java.lang.Object r1 = r11.get(r0)
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1
            java.lang.String r1 = r1.I()
            java.lang.String r2 = "_tcf"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2c8
            java.lang.Object r11 = r11.get(r0)
            com.google.android.gms.internal.measurement.J1 r11 = (com.google.android.gms.internal.measurement.J1) r11
            com.google.android.gms.internal.measurement.t3$b r11 = r11.p()
            com.google.android.gms.internal.measurement.J1$a r11 = (com.google.android.gms.internal.measurement.J1.a) r11
            java.util.List r1 = r11.s()
            r2 = r4
        L256:
            int r3 = r1.size()
            if (r2 >= r3) goto L2c4
            java.lang.Object r3 = r1.get(r2)
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3
            java.lang.String r3 = r3.J()
            java.lang.String r6 = "_tcfd"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L2c1
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.L1 r1 = (com.google.android.gms.internal.measurement.L1) r1
            java.lang.String r1 = r1.K()
            if (r10 == 0) goto L2a6
            int r10 = r1.length()
            r3 = 4
            if (r10 > r3) goto L282
            goto L2a6
        L282:
            char[] r10 = r1.toCharArray()
            r1 = r5
        L287:
            r7 = 64
            java.lang.String r8 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_"
            if (r1 >= r7) goto L29a
            char r7 = r10[r3]
            char r9 = r8.charAt(r1)
            if (r7 != r9) goto L297
            r4 = r1
            goto L29a
        L297:
            int r1 = r1 + 1
            goto L287
        L29a:
            r1 = r4 | 1
            char r1 = r8.charAt(r1)
            r10[r3] = r1
            java.lang.String r1 = java.lang.String.valueOf(r10)
        L2a6:
            com.google.android.gms.internal.measurement.L1$a r10 = com.google.android.gms.internal.measurement.L1.H()
            r10.n(r6)
            r10.o(r1)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r11.f53885b
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1
            com.google.android.gms.internal.measurement.t3 r10 = r10.i()
            com.google.android.gms.internal.measurement.L1 r10 = (com.google.android.gms.internal.measurement.L1) r10
            com.google.android.gms.internal.measurement.J1.y(r1, r2, r10)
            goto L2c4
        L2c1:
            int r2 = r2 + 1
            goto L256
        L2c4:
            r12.m(r0, r11)
            return
        L2c8:
            int r0 = r0 + 1
            goto L22d
        L2cc:
            return
    }

    public final void u(Re.i4 r26, Re.k4 r27) {
            r25 = this;
            r1 = r25
            r0 = r26
            r2 = r27
            java.lang.String r3 = "_id"
            Re.O0 r4 = r1.k()
            r4.g()
            r1.j0()
            boolean r4 = f0(r2)
            if (r4 != 0) goto L1a
            goto L9b
        L1a:
            boolean r4 = r2.f17956h
            if (r4 != 0) goto L22
            r1.e(r2)
            return
        L22:
            Re.o4 r4 = r1.h0()
            java.lang.String r5 = r0.f17890b
            int r8 = r4.a0(r5)
            r4 = 1
            r5 = 24
            K2.K r9 = r1.f17777l0
            r6 = 0
            java.lang.String r7 = r0.f17890b
            if (r8 == 0) goto L53
            r1.h0()
            r1.Y()
            java.lang.String r10 = Re.o4.x(r5, r7, r4)
            if (r7 == 0) goto L46
            int r6 = r7.length()
        L46:
            r11 = r6
            r1.h0()
            java.lang.String r7 = r2.f17942a
            r6 = r9
            java.lang.String r9 = "_ev"
            Re.o4.A(r6, r7, r8, r9, r10, r11)
            return
        L53:
            Re.o4 r8 = r1.h0()
            java.lang.Object r10 = r0.a()
            int r11 = r8.m(r10, r7)
            if (r11 == 0) goto L8d
            r1.h0()
            r1.Y()
            java.lang.String r13 = Re.o4.x(r5, r7, r4)
            java.lang.Object r0 = r0.a()
            if (r0 == 0) goto L81
            boolean r3 = r0 instanceof java.lang.String
            if (r3 != 0) goto L79
            boolean r3 = r0 instanceof java.lang.CharSequence
            if (r3 == 0) goto L81
        L79:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r6 = r0.length()
        L81:
            r14 = r6
            r1.h0()
            java.lang.String r10 = r2.f17942a
            java.lang.String r12 = "_ev"
            Re.o4.A(r9, r10, r11, r12, r13, r14)
            return
        L8d:
            Re.o4 r4 = r1.h0()
            java.lang.Object r5 = r0.a()
            java.lang.Object r16 = r4.g0(r5, r7)
            if (r16 != 0) goto L9c
        L9b:
            return
        L9c:
            java.lang.String r4 = "_sid"
            boolean r5 = r4.equals(r7)
            r17 = 0
            java.lang.String r11 = r2.f17942a
            if (r5 == 0) goto L112
            p283ne.C5538m.h(r11)
            Re.o r5 = r1.f17760c
            t(r5)
            java.lang.String r8 = "_sno"
            Re.l4 r5 = r5.j0(r11, r8)
            if (r5 == 0) goto Lc5
            java.lang.Object r8 = r5.f17985e
            boolean r10 = r8 instanceof java.lang.Long
            if (r10 == 0) goto Lc5
            java.lang.Long r8 = (java.lang.Long) r8
            long r12 = r8.longValue()
            goto Lf7
        Lc5:
            if (r5 == 0) goto Ld4
            Re.m0 r8 = r1.j()
            java.lang.Object r5 = r5.f17985e
            Re.o0 r8 = r8.f17994j
            java.lang.String r10 = "Retrieved last session number from database does not contain a valid (long) value"
            r8.a(r5, r10)
        Ld4:
            Re.o r5 = r1.f17760c
            t(r5)
            java.lang.String r8 = "events"
            java.lang.String r10 = "_s"
            Re.C r5 = r5.g0(r8, r11, r10)
            if (r5 == 0) goto Lf5
            Re.m0 r8 = r1.j()
            long r12 = r5.f17197c
            java.lang.Long r5 = java.lang.Long.valueOf(r12)
            Re.o0 r8 = r8.f17987H
            java.lang.String r10 = "Backfill the session number. Last used session number"
            r8.a(r5, r10)
            goto Lf7
        Lf5:
            r12 = r17
        Lf7:
            r14 = 1
            long r12 = r12 + r14
            Re.i4 r19 = new Re.i4
            java.lang.Long r22 = java.lang.Long.valueOf(r12)
            long r12 = r0.f17891c
            java.lang.String r5 = r0.f17894f
            java.lang.String r23 = "_sno"
            r24 = r5
            r20 = r12
            r19.<init>(r20, r22, r23, r24)
            r5 = r19
            r1.u(r5, r2)
        L112:
            Re.l4 r10 = new Re.l4
            p283ne.C5538m.h(r11)
            java.lang.String r12 = r0.f17894f
            p283ne.C5538m.h(r12)
            java.lang.String r13 = r0.f17890b
            long r14 = r0.f17891c
            r10.<init>(r11, r12, r13, r14, r16)
            r0 = r16
            Re.m0 r5 = r1.j()
            Re.R0 r8 = r1.f17778x
            Re.f0 r12 = r8.f17603y
            java.lang.String r13 = r10.f17983c
            java.lang.String r12 = r12.g(r13)
            Re.o0 r5 = r5.f17987H
            java.lang.String r14 = "Setting user property"
            r5.c(r14, r12, r0)
            Re.o r0 = r1.f17760c
            t(r0)
            r0.v0()
            boolean r0 = r3.equals(r13)     // Catch: java.lang.Throwable -> L168
            java.lang.Object r5 = r10.f17985e
            if (r0 == 0) goto L16b
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> L168
            t(r0)     // Catch: java.lang.Throwable -> L168
            Re.l4 r0 = r0.j0(r11, r3)     // Catch: java.lang.Throwable -> L168
            if (r0 == 0) goto L16b
            java.lang.Object r0 = r0.f17985e     // Catch: java.lang.Throwable -> L168
            boolean r0 = r5.equals(r0)     // Catch: java.lang.Throwable -> L168
            if (r0 != 0) goto L16b
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> L168
            t(r0)     // Catch: java.lang.Throwable -> L168
            java.lang.String r3 = "_lair"
            r0.o0(r11, r3)     // Catch: java.lang.Throwable -> L168
            goto L16b
        L168:
            r0 = move-exception
            goto L1e9
        L16b:
            r1.e(r2)     // Catch: java.lang.Throwable -> L168
            Re.o r0 = r1.f17760c     // Catch: java.lang.Throwable -> L168
            t(r0)     // Catch: java.lang.Throwable -> L168
            boolean r0 = r0.R(r10)     // Catch: java.lang.Throwable -> L168
            boolean r3 = r4.equals(r7)     // Catch: java.lang.Throwable -> L168
            if (r3 == 0) goto L1b8
            Re.j4 r3 = r1.f17768g     // Catch: java.lang.Throwable -> L168
            t(r3)     // Catch: java.lang.Throwable -> L168
            java.lang.String r4 = r2.f17940Y     // Catch: java.lang.Throwable -> L168
            boolean r7 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L168
            if (r7 == 0) goto L18d
        L18a:
            r3 = r17
            goto L19c
        L18d:
            java.lang.String r7 = "UTF-8"
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)     // Catch: java.lang.Throwable -> L168
            byte[] r4 = r4.getBytes(r7)     // Catch: java.lang.Throwable -> L168
            long r17 = r3.q(r4)     // Catch: java.lang.Throwable -> L168
            goto L18a
        L19c:
            Re.o r7 = r1.f17760c     // Catch: java.lang.Throwable -> L168
            t(r7)     // Catch: java.lang.Throwable -> L168
            Re.P r7 = r7.h0(r11)     // Catch: java.lang.Throwable -> L168
            if (r7 == 0) goto L1b8
            r7.S(r3)     // Catch: java.lang.Throwable -> L168
            boolean r3 = r7.m()     // Catch: java.lang.Throwable -> L168
            if (r3 == 0) goto L1b8
            Re.o r3 = r1.f17760c     // Catch: java.lang.Throwable -> L168
            t(r3)     // Catch: java.lang.Throwable -> L168
            r3.D(r7, r6)     // Catch: java.lang.Throwable -> L168
        L1b8:
            Re.o r3 = r1.f17760c     // Catch: java.lang.Throwable -> L168
            t(r3)     // Catch: java.lang.Throwable -> L168
            r3.z0()     // Catch: java.lang.Throwable -> L168
            if (r0 != 0) goto L1e0
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L168
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L168
            java.lang.String r3 = "Too many unique user properties are set. Ignoring user property"
            Re.f0 r4 = r8.f17603y     // Catch: java.lang.Throwable -> L168
            java.lang.String r4 = r4.g(r13)     // Catch: java.lang.Throwable -> L168
            r0.c(r3, r4, r5)     // Catch: java.lang.Throwable -> L168
            r1.h0()     // Catch: java.lang.Throwable -> L168
            java.lang.String r10 = r2.f17942a     // Catch: java.lang.Throwable -> L168
            r11 = 9
            r12 = 0
            r13 = 0
            r14 = 0
            Re.o4.A(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L168
        L1e0:
            Re.o r0 = r1.f17760c
            t(r0)
            r0.x0()
            return
        L1e9:
            Re.o r1 = r1.f17760c
            t(r1)
            r1.x0()
            throw r0
    }

    public final void x(com.google.android.gms.internal.measurement.O1.a r10, long r11, boolean r13) {
            r9 = this;
            if (r13 == 0) goto L6
            java.lang.String r0 = "_se"
        L4:
            r4 = r0
            goto L9
        L6:
            java.lang.String r0 = "_lte"
            goto L4
        L9:
            Re.o r0 = r9.f17760c
            t(r0)
            java.lang.String r1 = r10.f0()
            Re.l4 r0 = r0.j0(r1, r4)
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r0.f17985e
            if (r0 != 0) goto L1d
            goto L3f
        L1d:
            Re.l4 r1 = new Re.l4
            java.lang.String r2 = r10.f0()
            se.a r3 = r9.b()
            r3.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = (java.lang.Long) r0
            long r7 = r0.longValue()
            long r7 = r7 + r11
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.String r3 = "auto"
            r1.<init>(r2, r3, r4, r5, r7)
            goto L59
        L3f:
            Re.l4 r1 = new Re.l4
            java.lang.String r2 = r10.f0()
            se.a r0 = r9.b()
            r0.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Long r7 = java.lang.Long.valueOf(r11)
            java.lang.String r3 = "auto"
            r1.<init>(r2, r3, r4, r5, r7)
        L59:
            com.google.android.gms.internal.measurement.T1$a r0 = com.google.android.gms.internal.measurement.T1.F()
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r0.f53885b
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            com.google.android.gms.internal.measurement.T1.w(r2, r4)
            se.a r2 = r9.b()
            r2.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r0.f53885b
            com.google.android.gms.internal.measurement.T1 r5 = (com.google.android.gms.internal.measurement.T1) r5
            com.google.android.gms.internal.measurement.T1.A(r5, r2)
            java.lang.Object r2 = r1.f17985e
            r3 = r2
            java.lang.Long r3 = (java.lang.Long) r3
            long r5 = r3.longValue()
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r0.f53885b
            com.google.android.gms.internal.measurement.T1 r3 = (com.google.android.gms.internal.measurement.T1) r3
            com.google.android.gms.internal.measurement.T1.v(r3, r5)
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()
            com.google.android.gms.internal.measurement.T1 r0 = (com.google.android.gms.internal.measurement.T1) r0
            int r3 = Re.j4.p(r10, r4)
            if (r3 < 0) goto La6
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r10.f53885b
            com.google.android.gms.internal.measurement.O1 r10 = (com.google.android.gms.internal.measurement.O1) r10
            com.google.android.gms.internal.measurement.O1.y(r10, r3, r0)
            goto Lb0
        La6:
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r10.f53885b
            com.google.android.gms.internal.measurement.O1 r10 = (com.google.android.gms.internal.measurement.O1) r10
            com.google.android.gms.internal.measurement.O1.E(r10, r0)
        Lb0:
            r3 = 0
            int r10 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r10 <= 0) goto Ld0
            Re.o r10 = r9.f17760c
            t(r10)
            r10.R(r1)
            if (r13 == 0) goto Lc3
            java.lang.String r10 = "session-scoped"
            goto Lc5
        Lc3:
            java.lang.String r10 = "lifetime"
        Lc5:
            Re.m0 r9 = r9.j()
            java.lang.String r11 = "Updated engagement user property. scope, value"
            Re.o0 r9 = r9.f17987H
            r9.c(r11, r10, r2)
        Ld0:
            return
    }

    public final void y(java.lang.String r9, int r10, java.io.IOException r11, byte[] r12, java.util.Map r13) {
            r8 = this;
            Re.p0 r0 = r8.f17758b
            Re.O0 r1 = r8.k()
            r1.g()
            r8.j0()
            p283ne.C5538m.e(r9)
            r1 = 0
            if (r12 != 0) goto L18
            byte[] r12 = new byte[r1]     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r9 = move-exception
            goto L18b
        L18:
            Re.m0 r2 = r8.j()     // Catch: java.lang.Throwable -> L15
            Re.o0 r2 = r2.f17987H     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = "onConfigFetched. Response size"
            int r4 = r12.length     // Catch: java.lang.Throwable -> L15
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L15
            r2.a(r4, r3)     // Catch: java.lang.Throwable -> L15
            Re.o r2 = r8.f17760c     // Catch: java.lang.Throwable -> L15
            t(r2)     // Catch: java.lang.Throwable -> L15
            r2.v0()     // Catch: java.lang.Throwable -> L15
            Re.o r2 = r8.f17760c     // Catch: java.lang.Throwable -> L5d
            t(r2)     // Catch: java.lang.Throwable -> L5d
            Re.P r2 = r2.h0(r9)     // Catch: java.lang.Throwable -> L5d
            r3 = 200(0xc8, float:2.8E-43)
            r4 = 304(0x130, float:4.26E-43)
            if (r10 == r3) goto L45
            r3 = 204(0xcc, float:2.86E-43)
            if (r10 == r3) goto L45
            if (r10 != r4) goto L49
        L45:
            if (r11 != 0) goto L49
            r3 = 1
            goto L4a
        L49:
            r3 = r1
        L4a:
            if (r2 != 0) goto L60
            Re.m0 r10 = r8.j()     // Catch: java.lang.Throwable -> L5d
            Re.o0 r10 = r10.f17994j     // Catch: java.lang.Throwable -> L5d
            java.lang.String r11 = "App does not exist in onConfigFetched. appId"
            Re.n0 r9 = Re.C1947m0.m(r9)     // Catch: java.lang.Throwable -> L5d
            r10.a(r9, r11)     // Catch: java.lang.Throwable -> L5d
            goto L16c
        L5d:
            r9 = move-exception
            goto L182
        L60:
            Re.G0 r5 = r8.f17756a
            r6 = 404(0x194, float:5.66E-43)
            r7 = 0
            if (r3 != 0) goto Lcb
            if (r10 != r6) goto L6a
            goto Lcb
        L6a:
            se.a r12 = r8.b()     // Catch: java.lang.Throwable -> L5d
            r12.getClass()     // Catch: java.lang.Throwable -> L5d
            long r12 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5d
            r2.L(r12)     // Catch: java.lang.Throwable -> L5d
            Re.o r12 = r8.f17760c     // Catch: java.lang.Throwable -> L5d
            t(r12)     // Catch: java.lang.Throwable -> L5d
            r12.D(r2, r1)     // Catch: java.lang.Throwable -> L5d
            Re.m0 r12 = r8.j()     // Catch: java.lang.Throwable -> L5d
            Re.o0 r12 = r12.f17987H     // Catch: java.lang.Throwable -> L5d
            java.lang.String r13 = "Fetching config failed. code, error"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L5d
            r12.c(r13, r0, r11)     // Catch: java.lang.Throwable -> L5d
            t(r5)     // Catch: java.lang.Throwable -> L5d
            r5.g()     // Catch: java.lang.Throwable -> L5d
            F.a r11 = r5.f17272y     // Catch: java.lang.Throwable -> L5d
            r11.put(r9, r7)     // Catch: java.lang.Throwable -> L5d
            Re.t3 r9 = r8.f17773j     // Catch: java.lang.Throwable -> L5d
            Re.y0 r9 = r9.f18135j     // Catch: java.lang.Throwable -> L5d
            se.a r11 = r8.b()     // Catch: java.lang.Throwable -> L5d
            r11.getClass()     // Catch: java.lang.Throwable -> L5d
            long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5d
            r9.b(r11)     // Catch: java.lang.Throwable -> L5d
            r9 = 503(0x1f7, float:7.05E-43)
            if (r10 == r9) goto Lb4
            r9 = 429(0x1ad, float:6.01E-43)
            if (r10 != r9) goto Lc6
        Lb4:
            Re.t3 r9 = r8.f17773j     // Catch: java.lang.Throwable -> L5d
            Re.y0 r9 = r9.f18133g     // Catch: java.lang.Throwable -> L5d
            se.a r10 = r8.b()     // Catch: java.lang.Throwable -> L5d
            r10.getClass()     // Catch: java.lang.Throwable -> L5d
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5d
            r9.b(r10)     // Catch: java.lang.Throwable -> L5d
        Lc6:
            r8.K()     // Catch: java.lang.Throwable -> L5d
            goto L16c
        Lcb:
            java.lang.String r11 = "Last-Modified"
            java.lang.String r11 = n(r11, r13)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r3 = "ETag"
            java.lang.String r13 = n(r3, r13)     // Catch: java.lang.Throwable -> L5d
            if (r10 == r6) goto Le3
            if (r10 != r4) goto Ldc
            goto Le3
        Ldc:
            t(r5)     // Catch: java.lang.Throwable -> L5d
            r5.w(r9, r11, r13, r12)     // Catch: java.lang.Throwable -> L5d
            goto Lf2
        Le3:
            t(r5)     // Catch: java.lang.Throwable -> L5d
            com.google.android.gms.internal.measurement.t1 r11 = r5.z(r9)     // Catch: java.lang.Throwable -> L5d
            if (r11 != 0) goto Lf2
            t(r5)     // Catch: java.lang.Throwable -> L5d
            r5.w(r9, r7, r7, r7)     // Catch: java.lang.Throwable -> L5d
        Lf2:
            se.a r11 = r8.b()     // Catch: java.lang.Throwable -> L5d
            r11.getClass()     // Catch: java.lang.Throwable -> L5d
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5d
            r2.w(r3)     // Catch: java.lang.Throwable -> L5d
            Re.o r11 = r8.f17760c     // Catch: java.lang.Throwable -> L5d
            t(r11)     // Catch: java.lang.Throwable -> L5d
            r11.D(r2, r1)     // Catch: java.lang.Throwable -> L5d
            if (r10 != r6) goto L116
            Re.m0 r10 = r8.j()     // Catch: java.lang.Throwable -> L5d
            Re.o0 r10 = r10.l     // Catch: java.lang.Throwable -> L5d
            java.lang.String r11 = "Config not found. Using empty config. appId"
            r10.a(r9, r11)     // Catch: java.lang.Throwable -> L5d
            goto L12a
        L116:
            Re.m0 r9 = r8.j()     // Catch: java.lang.Throwable -> L5d
            Re.o0 r9 = r9.f17987H     // Catch: java.lang.Throwable -> L5d
            java.lang.String r11 = "Successfully fetched config. Got network response. code, size"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L5d
            int r12 = r12.length     // Catch: java.lang.Throwable -> L5d
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L5d
            r9.c(r11, r10, r12)     // Catch: java.lang.Throwable -> L5d
        L12a:
            t(r0)     // Catch: java.lang.Throwable -> L5d
            boolean r9 = r0.r()     // Catch: java.lang.Throwable -> L5d
            if (r9 == 0) goto L13d
            boolean r9 = r8.L()     // Catch: java.lang.Throwable -> L5d
            if (r9 == 0) goto L13d
            r8.k0()     // Catch: java.lang.Throwable -> L5d
            goto L16c
        L13d:
            Re.j r9 = r8.Y()     // Catch: java.lang.Throwable -> L5d
            Re.S<java.lang.Boolean> r10 = Re.I.f17319L0     // Catch: java.lang.Throwable -> L5d
            boolean r9 = r9.r(r7, r10)     // Catch: java.lang.Throwable -> L5d
            if (r9 == 0) goto L169
            t(r0)     // Catch: java.lang.Throwable -> L5d
            boolean r9 = r0.r()     // Catch: java.lang.Throwable -> L5d
            if (r9 == 0) goto L169
            Re.o r9 = r8.f17760c     // Catch: java.lang.Throwable -> L5d
            t(r9)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r10 = r2.f()     // Catch: java.lang.Throwable -> L5d
            boolean r9 = r9.w0(r10)     // Catch: java.lang.Throwable -> L5d
            if (r9 == 0) goto L169
            java.lang.String r9 = r2.f()     // Catch: java.lang.Throwable -> L5d
            r8.Z(r9)     // Catch: java.lang.Throwable -> L5d
            goto L16c
        L169:
            r8.K()     // Catch: java.lang.Throwable -> L5d
        L16c:
            Re.o r9 = r8.f17760c     // Catch: java.lang.Throwable -> L5d
            t(r9)     // Catch: java.lang.Throwable -> L5d
            r9.z0()     // Catch: java.lang.Throwable -> L5d
            Re.o r9 = r8.f17760c     // Catch: java.lang.Throwable -> L15
            t(r9)     // Catch: java.lang.Throwable -> L15
            r9.x0()     // Catch: java.lang.Throwable -> L15
            r8.f17751V = r1
            r8.I()
            return
        L182:
            Re.o r10 = r8.f17760c     // Catch: java.lang.Throwable -> L15
            t(r10)     // Catch: java.lang.Throwable -> L15
            r10.x0()     // Catch: java.lang.Throwable -> L15
            throw r9     // Catch: java.lang.Throwable -> L15
        L18b:
            r8.f17751V = r1
            r8.I()
            throw r9
    }

    public final void z(java.lang.String r9, Re.k4 r10) {
            r8 = this;
            Re.O0 r0 = r8.k()
            r0.g()
            r8.j0()
            boolean r0 = f0(r10)
            if (r0 != 0) goto L11
            return
        L11:
            boolean r0 = r10.f17956h
            if (r0 != 0) goto L19
            r8.e(r10)
            return
        L19:
            java.lang.Boolean r0 = d0(r10)
            java.lang.String r1 = "_npa"
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L59
            if (r0 == 0) goto L59
            Re.m0 r9 = r8.j()
            java.lang.String r1 = "Falling back to manifest metadata value for ad personalization"
            Re.o0 r9 = r9.f17997y
            r9.b(r1)
            Re.i4 r2 = new Re.i4
            se.a r9 = r8.b()
            r9.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            boolean r9 = r0.booleanValue()
            if (r9 == 0) goto L48
            r0 = 1
            goto L4a
        L48:
            r0 = 0
        L4a:
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            java.lang.String r7 = "auto"
            java.lang.String r6 = "_npa"
            r2.<init>(r3, r5, r6, r7)
            r8.u(r2, r10)
            return
        L59:
            Re.m0 r0 = r8.j()
            Re.R0 r1 = r8.f17778x
            Re.f0 r2 = r1.f17603y
            java.lang.String r2 = r2.g(r9)
            Re.o0 r0 = r0.f17997y
            java.lang.String r3 = "Removing user property"
            r0.a(r2, r3)
            Re.o r0 = r8.f17760c
            t(r0)
            r0.v0()
            r8.e(r10)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = "_id"
            boolean r0 = r0.equals(r9)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r10 = r10.f17942a
            if (r0 == 0) goto L92
            Re.o r0 = r8.f17760c     // Catch: java.lang.Throwable -> L8f
            t(r0)     // Catch: java.lang.Throwable -> L8f
            p283ne.C5538m.h(r10)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r2 = "_lair"
            r0.o0(r10, r2)     // Catch: java.lang.Throwable -> L8f
            goto L92
        L8f:
            r0 = move-exception
            r9 = r0
            goto Lbf
        L92:
            Re.o r0 = r8.f17760c     // Catch: java.lang.Throwable -> L8f
            t(r0)     // Catch: java.lang.Throwable -> L8f
            p283ne.C5538m.h(r10)     // Catch: java.lang.Throwable -> L8f
            r0.o0(r10, r9)     // Catch: java.lang.Throwable -> L8f
            Re.o r10 = r8.f17760c     // Catch: java.lang.Throwable -> L8f
            t(r10)     // Catch: java.lang.Throwable -> L8f
            r10.z0()     // Catch: java.lang.Throwable -> L8f
            Re.m0 r10 = r8.j()     // Catch: java.lang.Throwable -> L8f
            Re.o0 r10 = r10.f17997y     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = "User property removed"
            Re.f0 r1 = r1.f17603y     // Catch: java.lang.Throwable -> L8f
            java.lang.String r9 = r1.g(r9)     // Catch: java.lang.Throwable -> L8f
            r10.a(r9, r0)     // Catch: java.lang.Throwable -> L8f
            Re.o r8 = r8.f17760c
            t(r8)
            r8.x0()
            return
        Lbf:
            Re.o r8 = r8.f17760c
            t(r8)
            r8.x0()
            throw r9
    }
}
