package p482xh;

/* JADX INFO: renamed from: xh.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6870o<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<java.lang.Float, java.lang.Float> f84066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.lang.Float> f84067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.InterfaceC1249l<java.lang.Float> f84068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<T, java.lang.Boolean> f84069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K.Q0 f84070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p482xh.C6870o.c f84071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f84072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.M f84073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f84074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C7012z0 f84075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C7012z0 f84076k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p506z0.C0 f84077m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p482xh.C6870o.a f84078n;

    /* JADX INFO: renamed from: xh.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p482xh.InterfaceC6857b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<T> f84079a;

        public a(p482xh.C6870o<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f84079a = r1
                return
        }

        @Override // p482xh.InterfaceC6857b
        public final void a(float r2, float r3) {
                r1 = this;
                xh.o<T> r1 = r1.f84079a
                z0.z0 r0 = r1.f84075j
                r0.o(r2)
                z0.z0 r1 = r1.f84076k
                r1.o(r3)
                return
        }
    }

    /* JADX INFO: renamed from: xh.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<T> f84080a;

        public b(p482xh.C6870o<T> r1) {
                r0 = this;
                r0.f84080a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final T invoke() {
                r4 = this;
                xh.o<T> r4 = r4.f84080a
                z0.C0 r0 = r4.l
                java.lang.Object r0 = r0.getValue()
                if (r0 != 0) goto L47
                z0.z0 r0 = r4.f84075j
                float r0 = r0.a()
                boolean r1 = java.lang.Float.isNaN(r0)
                z0.C0 r2 = r4.f84072g
                if (r1 != 0) goto L42
                java.lang.Object r1 = r2.getValue()
                xh.Y r4 = r4.e()
                float r2 = r4.c(r1)
                int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r3 != 0) goto L29
                goto L40
            L29:
                boolean r3 = java.lang.Float.isNaN(r2)
                if (r3 == 0) goto L30
                goto L40
            L30:
                float r2 = r0 - r2
                r3 = 0
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 <= 0) goto L39
                r2 = 1
                goto L3a
            L39:
                r2 = 0
            L3a:
                java.lang.Object r4 = r4.a(r0, r2)
                if (r4 != 0) goto L41
            L40:
                return r1
            L41:
                return r4
            L42:
                java.lang.Object r4 = r2.getValue()
                return r4
            L47:
                return r0
        }
    }

    /* JADX INFO: renamed from: xh.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements O.InterfaceC1747e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p482xh.C6870o.c.a f84081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<T> f84082b;

        /* JADX INFO: renamed from: xh.o$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements O.X {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p482xh.C6870o<T> f84083a;

            public a(p482xh.C6870o<T> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f84083a = r1
                    return
            }

            @Override // O.X
            public final void a(float r2) {
                    r1 = this;
                    xh.o<T> r1 = r1.f84083a
                    xh.o$a r0 = r1.f84078n
                    float r1 = r1.f(r2)
                    r2 = 0
                    r0.a(r1, r2)
                    return
            }
        }

        public c(p482xh.C6870o<T> r2) {
                r1 = this;
                r1.<init>()
                r1.f84082b = r2
                xh.o$c$a r0 = new xh.o$c$a
                r0.<init>(r2)
                r1.f84081a = r0
                return
        }

        @Override // O.InterfaceC1747e0
        public final java.lang.Object a(K.O0 r3, O.C1743c0 r4, O.T.b r5) {
                r2 = this;
                xh.p r0 = new xh.p
                r1 = 0
                r0.<init>(r2, r4, r1)
                xh.o<T> r2 = r2.f84082b
                java.lang.Object r2 = r2.a(r3, r0, r5)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L11
                return r2
            L11:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: renamed from: xh.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<T> f84084a;

        public d(p482xh.C6870o<T> r1) {
                r0 = this;
                r0.f84084a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Float invoke() {
                r5 = this;
                xh.o<T> r5 = r5.f84084a
                xh.Y r0 = r5.e()
                z0.C0 r1 = r5.f84072g
                java.lang.Object r1 = r1.getValue()
                float r0 = r0.c(r1)
                xh.Y r1 = r5.e()
                z0.M r2 = r5.f84074i
                java.lang.Object r2 = r2.getValue()
                float r1 = r1.c(r2)
                float r1 = r1 - r0
                float r2 = java.lang.Math.abs(r1)
                boolean r3 = java.lang.Float.isNaN(r2)
                r4 = 1065353216(0x3f800000, float:1.0)
                if (r3 != 0) goto L47
                r3 = 897988541(0x358637bd, float:1.0E-6)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 <= 0) goto L47
                float r5 = r5.g()
                float r5 = r5 - r0
                float r5 = r5 / r1
                int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r0 >= 0) goto L3e
                r4 = 0
                goto L47
            L3e:
                r0 = 1065353199(0x3f7fffef, float:0.999999)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 <= 0) goto L46
                goto L47
            L46:
                r4 = r5
            L47:
                java.lang.Float r5 = java.lang.Float.valueOf(r4)
                return r5
        }
    }

    /* JADX INFO: renamed from: xh.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<T> f84085a;

        public e(p482xh.C6870o<T> r1) {
                r0 = this;
                r0.f84085a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final T invoke() {
                r3 = this;
                xh.o<T> r3 = r3.f84085a
                z0.C0 r0 = r3.l
                java.lang.Object r0 = r0.getValue()
                if (r0 != 0) goto L27
                z0.z0 r0 = r3.f84075j
                float r0 = r0.a()
                boolean r1 = java.lang.Float.isNaN(r0)
                z0.C0 r2 = r3.f84072g
                if (r1 != 0) goto L22
                java.lang.Object r1 = r2.getValue()
                r2 = 0
                java.lang.Object r3 = r3.c(r0, r2, r1)
                return r3
            L22:
                java.lang.Object r3 = r2.getValue()
                return r3
            L27:
                return r0
        }
    }

    public C6870o(T r1, p308oi.l<? super java.lang.Float, java.lang.Float> r2, p308oi.a<java.lang.Float> r3, I.InterfaceC1249l<java.lang.Float> r4, p308oi.l<? super T, java.lang.Boolean> r5) {
            r0 = this;
            r0.<init>()
            r0.f84066a = r2
            r0.f84067b = r3
            r0.f84068c = r4
            r0.f84069d = r5
            K.Q0 r2 = new K.Q0
            r2.<init>()
            r0.f84070e = r2
            xh.o$c r2 = new xh.o$c
            r2.<init>(r0)
            r0.f84071f = r2
            z0.C0 r1 = C4.f.h(r1)
            r0.f84072g = r1
            xh.o$e r1 = new xh.o$e
            r1.<init>(r0)
            z0.M r1 = C4.f.f(r1)
            r0.f84073h = r1
            xh.o$b r1 = new xh.o$b
            r1.<init>(r0)
            z0.M r1 = C4.f.f(r1)
            r0.f84074i = r1
            z0.z0 r1 = new z0.z0
            r2 = 2143289344(0x7fc00000, float:NaN)
            r1.<init>(r2)
            r0.f84075j = r1
            z0.G1 r1 = p506z0.G1.f85886a
            xh.o$d r2 = new xh.o$d
            r2.<init>(r0)
            C4.f.g(r2, r1)
            z0.z0 r1 = new z0.z0
            r2 = 0
            r1.<init>(r2)
            r0.f84076k = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.l = r1
            xh.a0 r1 = new xh.a0
            bi.y r2 = p042bi.y.f36259a
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f84077m = r1
            xh.o$a r1 = new xh.o$a
            r1.<init>(r0)
            r0.f84078n = r1
            return
    }

    public final java.lang.Object a(K.O0 r7, p482xh.C6871p r8, p150gi.c r9) {
            r6 = this;
            boolean r0 = r9 instanceof p482xh.C6866k
            if (r0 == 0) goto L13
            r0 = r9
            xh.k r0 = (p482xh.C6866k) r0
            int r1 = r0.f84044d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84044d = r1
            goto L18
        L13:
            xh.k r0 = new xh.k
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f84042b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f84044d
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            xh.o r6 = r0.f84041a
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2b
            goto L53
        L2b:
            r7 = move-exception
            goto L8c
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p020ai.r.b(r9)
            K.Q0 r9 = r6.f84070e     // Catch: java.lang.Throwable -> L2b
            xh.l r2 = new xh.l     // Catch: java.lang.Throwable -> L2b
            r5 = 0
            r2.<init>(r5, r8, r6)     // Catch: java.lang.Throwable -> L2b
            r0.f84041a = r6     // Catch: java.lang.Throwable -> L2b
            r0.f84044d = r4     // Catch: java.lang.Throwable -> L2b
            r9.getClass()     // Catch: java.lang.Throwable -> L2b
            K.R0 r8 = new K.R0     // Catch: java.lang.Throwable -> L2b
            r8.<init>(r7, r9, r2, r5)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r7 = Nj.H.e(r8, r0)     // Catch: java.lang.Throwable -> L2b
            if (r7 != r1) goto L53
            return r1
        L53:
            xh.Y r7 = r6.e()
            z0.z0 r8 = r6.f84075j
            float r9 = r8.a()
            java.lang.Object r7 = r7.b(r9)
            if (r7 == 0) goto L89
            float r8 = r8.a()
            xh.Y r9 = r6.e()
            float r9 = r9.c(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 > 0) goto L89
            oi.l<T, java.lang.Boolean> r8 = r6.f84069d
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L89
            r6.h(r7)
        L89:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L8c:
            xh.Y r8 = r6.e()
            z0.z0 r9 = r6.f84075j
            float r0 = r9.a()
            java.lang.Object r8 = r8.b(r0)
            if (r8 == 0) goto Lc2
            float r9 = r9.a()
            xh.Y r0 = r6.e()
            float r0 = r0.c(r8)
            float r9 = r9 - r0
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Lc2
            oi.l<T, java.lang.Boolean> r9 = r6.f84069d
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lc2
            r6.h(r8)
        Lc2:
            throw r7
    }

    public final java.lang.Object b(java.lang.Object r7, K.O0 r8, p482xh.C6861f r9, p150gi.c r10) {
            r6 = this;
            boolean r0 = r10 instanceof p482xh.C6868m
            if (r0 == 0) goto L13
            r0 = r10
            xh.m r0 = (p482xh.C6868m) r0
            int r1 = r0.f84056d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84056d = r1
            goto L18
        L13:
            xh.m r0 = new xh.m
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f84054b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f84056d
            r3 = 0
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            xh.o r6 = r0.f84053a
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L2c
            goto L5d
        L2c:
            r7 = move-exception
            goto L99
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            p020ai.r.b(r10)
            xh.Y r10 = r6.e()
            boolean r10 = r10.f(r7)
            if (r10 == 0) goto Ld5
            K.Q0 r10 = r6.f84070e     // Catch: java.lang.Throwable -> L2c
            xh.n r2 = new xh.n     // Catch: java.lang.Throwable -> L2c
            r2.<init>(r6, r7, r9, r3)     // Catch: java.lang.Throwable -> L2c
            r0.f84053a = r6     // Catch: java.lang.Throwable -> L2c
            r0.f84056d = r5     // Catch: java.lang.Throwable -> L2c
            r10.getClass()     // Catch: java.lang.Throwable -> L2c
            K.R0 r7 = new K.R0     // Catch: java.lang.Throwable -> L2c
            r7.<init>(r8, r10, r2, r3)     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = Nj.H.e(r7, r0)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L5d
            return r1
        L5d:
            z0.C0 r7 = r6.l
            r7.setValue(r3)
            xh.Y r7 = r6.e()
            z0.z0 r8 = r6.f84075j
            float r9 = r8.a()
            java.lang.Object r7 = r7.b(r9)
            if (r7 == 0) goto Ld8
            float r8 = r8.a()
            xh.Y r9 = r6.e()
            float r9 = r9.c(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 > 0) goto Ld8
            oi.l<T, java.lang.Boolean> r8 = r6.f84069d
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Ld8
            r6.h(r7)
            goto Ld8
        L99:
            z0.C0 r8 = r6.l
            r8.setValue(r3)
            xh.Y r8 = r6.e()
            z0.z0 r9 = r6.f84075j
            float r10 = r9.a()
            java.lang.Object r8 = r8.b(r10)
            if (r8 == 0) goto Ld4
            float r9 = r9.a()
            xh.Y r10 = r6.e()
            float r10 = r10.c(r8)
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 > 0) goto Ld4
            oi.l<T, java.lang.Boolean> r9 = r6.f84069d
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Ld4
            r6.h(r8)
        Ld4:
            throw r7
        Ld5:
            r6.h(r7)
        Ld8:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object c(float r6, float r7, java.lang.Object r8) {
            r5 = this;
            xh.Y r0 = r5.e()
            float r1 = r0.c(r8)
            oi.a<java.lang.Float> r2 = r5.f84067b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L19
            return r8
        L19:
            boolean r3 = java.lang.Float.isNaN(r1)
            if (r3 == 0) goto L20
            goto L73
        L20:
            float r7 = java.lang.Math.abs(r7)
            float r2 = java.lang.Math.abs(r2)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r2 = 0
            r3 = 1
            r4 = 0
            if (r7 < 0) goto L3e
            float r5 = r6 - r1
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 <= 0) goto L36
            r2 = r3
        L36:
            java.lang.Object r5 = r0.a(r6, r2)
            kotlin.jvm.internal.l.d(r5)
            return r5
        L3e:
            float r7 = r6 - r1
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 <= 0) goto L45
            r2 = r3
        L45:
            java.lang.Object r7 = r0.a(r6, r2)
            kotlin.jvm.internal.l.d(r7)
            float r0 = r0.c(r7)
            float r0 = r1 - r0
            float r0 = java.lang.Math.abs(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            oi.l<java.lang.Float, java.lang.Float> r5 = r5.f84066a
            java.lang.Object r5 = r5.invoke(r0)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = java.lang.Math.abs(r5)
            float r1 = r1 - r6
            float r6 = java.lang.Math.abs(r1)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 > 0) goto L74
        L73:
            return r8
        L74:
            return r7
    }

    public final float d(float r2) {
            r1 = this;
            float r2 = r1.f(r2)
            z0.z0 r1 = r1.f84075j
            float r0 = r1.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L12
            r0 = 0
            goto L16
        L12:
            float r0 = r1.a()
        L16:
            r1.o(r2)
            float r2 = r2 - r0
            return r2
    }

    public final p482xh.Y<T> e() {
            r0 = this;
            z0.C0 r0 = r0.f84077m
            java.lang.Object r0 = r0.getValue()
            xh.Y r0 = (p482xh.Y) r0
            return r0
    }

    public final float f(float r3) {
            r2 = this;
            z0.z0 r0 = r2.f84075j
            float r1 = r0.a()
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto Le
            r0 = 0
            goto L12
        Le:
            float r0 = r0.a()
        L12:
            float r0 = r0 + r3
            xh.Y r3 = r2.e()
            float r3 = r3.d()
            xh.Y r2 = r2.e()
            float r2 = r2.e()
            float r2 = p425ui.j.g(r0, r3, r2)
            return r2
    }

    public final float g() {
            r1 = this;
            z0.z0 r1 = r1.f84075j
            float r0 = r1.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L11
            float r1 = r1.a()
            return r1
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"
            r1.<init>(r0)
            throw r1
    }

    public final void h(T r1) {
            r0 = this;
            z0.C0 r0 = r0.f84072g
            r0.setValue(r1)
            return
    }

    public final java.lang.Object i(float r4, p150gi.i r5) {
            r3 = this;
            z0.C0 r0 = r3.f84072g
            java.lang.Object r0 = r0.getValue()
            float r1 = r3.g()
            java.lang.Object r1 = r3.c(r1, r4, r0)
            oi.l<T, java.lang.Boolean> r2 = r3.f84069d
            java.lang.Object r2 = r2.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L28
            java.lang.Object r3 = com.google.android.gms.internal.measurement.C4609h0.c(r3, r1, r4, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L25
            return r3
        L25:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L28:
            java.lang.Object r3 = com.google.android.gms.internal.measurement.C4609h0.c(r3, r0, r4, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L31
            return r3
        L31:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public final void j(p482xh.Y<T> r7, T r8) {
            r6 = this;
            java.lang.String r0 = "newAnchors"
            kotlin.jvm.internal.l.g(r7, r0)
            xh.Y r0 = r6.e()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r7)
            if (r0 != 0) goto L4b
            z0.C0 r0 = r6.f84077m
            r0.setValue(r7)
            K.Q0 r7 = r6.f84070e
            Zj.c r0 = r7.f9521b
            Zj.c r7 = r7.f9521b
            boolean r0 = r0.f()
            z0.C0 r1 = r6.l
            if (r0 == 0) goto L46
            r2 = 0
            xh.o$a r3 = r6.f84078n     // Catch: java.lang.Throwable -> L41
            xh.Y r4 = r6.e()     // Catch: java.lang.Throwable -> L41
            float r4 = r4.c(r8)     // Catch: java.lang.Throwable -> L41
            boolean r5 = java.lang.Float.isNaN(r4)     // Catch: java.lang.Throwable -> L41
            if (r5 != 0) goto L3a
            r5 = 0
            r3.a(r4, r5)     // Catch: java.lang.Throwable -> L41
            r1.setValue(r2)     // Catch: java.lang.Throwable -> L41
        L3a:
            r6.h(r8)     // Catch: java.lang.Throwable -> L41
            r7.b(r2)
            goto L46
        L41:
            r6 = move-exception
            r7.b(r2)
            throw r6
        L46:
            if (r0 != 0) goto L4b
            r1.setValue(r8)
        L4b:
            return
    }
}
