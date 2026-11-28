package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.e1 f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f2413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ck.z0 f2414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Nj.J0 f2415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pj.c f2416e;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Ck.u0.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Ck.u0.a[] $VALUES = null;
        public static final Ck.u0.a BACKWARD = null;
        public static final Ck.u0.a FORWARD = null;

        /* JADX INFO: renamed from: Ck.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0023a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2417a = null;

            static {
                    Ck.u0$a[] r0 = Ck.u0.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ck.u0$a r1 = Ck.u0.a.BACKWARD     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ck.u0$a r1 = Ck.u0.a.FORWARD     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ck.u0.a.C0023a.f2417a = r0
                    return
            }
        }

        static {
                Ck.u0$a r0 = new Ck.u0$a
                java.lang.String r1 = "BACKWARD"
                r2 = 0
                r0.<init>(r1, r2)
                Ck.u0.a.BACKWARD = r0
                Ck.u0$a r1 = new Ck.u0$a
                java.lang.String r2 = "FORWARD"
                r3 = 1
                r1.<init>(r2, r3)
                Ck.u0.a.FORWARD = r1
                Ck.u0$a[] r0 = new Ck.u0.a[]{r0, r1}
                Ck.u0.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Ck.u0.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Ck.u0.a valueOf(java.lang.String r1) {
                java.lang.Class<Ck.u0$a> r0 = Ck.u0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ck.u0$a r1 = (Ck.u0.a) r1
                return r1
        }

        public static Ck.u0.a[] values() {
                Ck.u0$a[] r0 = Ck.u0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Ck.u0$a[] r0 = (Ck.u0.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ck.u0.b f2418e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ck.u0.a f2419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f2420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.a<java.lang.Float> f2421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p150gi.i f2422d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "sh.calvin.reorderable.Scroller$ScrollInfo$Companion$Null$2", f = "Scroller.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                    r1 = this;
                    Ck.u0$b$a r1 = new Ck.u0$b$a
                    r0 = 1
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.l
            public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    kotlin.coroutines.Continuation r0 = r0.create(r1)
                    Ck.u0$b$a r0 = (Ck.u0.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                    r0 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        static {
                Ck.u0$b r0 = new Ck.u0$b
                Ck.u0$a r1 = Ck.u0.a.FORWARD
                Ck.v0 r2 = new Ck.v0
                r3 = 0
                r2.<init>(r3)
                Ck.u0$b$a r3 = new Ck.u0$b$a
                r4 = 1
                r5 = 0
                r3.<init>(r4, r5)
                r4 = 0
                r0.<init>(r1, r4, r2, r3)
                Ck.u0.b.f2418e = r0
                return
        }

        public b(Ck.u0.a r2, float r3, p308oi.a<java.lang.Float> r4, p308oi.l<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5) {
                r1 = this;
                java.lang.String r0 = "direction"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f2419a = r2
                r1.f2420b = r3
                r1.f2421c = r4
                gi.i r5 = (p150gi.i) r5
                r1.f2422d = r5
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L33
            L3:
                boolean r0 = r3 instanceof Ck.u0.b
                if (r0 != 0) goto L8
                goto L31
            L8:
                Ck.u0$b r3 = (Ck.u0.b) r3
                Ck.u0$a r0 = r3.f2419a
                Ck.u0$a r1 = r2.f2419a
                if (r1 == r0) goto L11
                goto L31
            L11:
                float r0 = r2.f2420b
                float r1 = r3.f2420b
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L1c
                goto L31
            L1c:
                oi.a<java.lang.Float> r0 = r2.f2421c
                oi.a<java.lang.Float> r1 = r3.f2421c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L27
                goto L31
            L27:
                gi.i r2 = r2.f2422d
                gi.i r3 = r3.f2422d
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L33
            L31:
                r2 = 0
                return r2
            L33:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                Ck.u0$a r0 = r3.f2419a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f2420b
                int r0 = F9.g.b(r2, r0, r1)
                oi.a<java.lang.Float> r2 = r3.f2421c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                gi.i r3 = r3.f2422d
                int r3 = r3.hashCode()
                int r3 = r3 + r2
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ScrollInfo(direction="
                r0.<init>(r1)
                Ck.u0$a r1 = r2.f2419a
                r0.append(r1)
                java.lang.String r1 = ", speedMultiplier="
                r0.append(r1)
                float r1 = r2.f2420b
                r0.append(r1)
                java.lang.String r1 = ", maxScrollDistanceProvider="
                r0.append(r1)
                oi.a<java.lang.Float> r1 = r2.f2421c
                r0.append(r1)
                java.lang.String r1 = ", onScroll="
                r0.append(r1)
                gi.i r2 = r2.f2422d
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2423a = null;

        static {
                Ck.u0$a[] r0 = Ck.u0.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Ck.u0$a r1 = Ck.u0.a.BACKWARD     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Ck.u0$a r1 = Ck.u0.a.FORWARD     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ck.u0.c.f2423a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.Scroller$start$3", f = "Scroller.kt", l = {151}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ck.u0 f2425b;

        public d(Ck.u0 r1, kotlin.coroutines.Continuation<? super Ck.u0.d> r2) {
                r0 = this;
                r0.f2425b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Ck.u0$d r1 = new Ck.u0$d
                Ck.u0 r0 = r0.f2425b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ck.u0$d r0 = (Ck.u0.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2424a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f2424a = r2
                Ck.u0 r4 = r3.f2425b
                java.lang.Object r3 = Ck.u0.a(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public u0(O.e1 r2, Nj.G r3, Ck.z0 r4) {
            r1 = this;
            java.lang.String r0 = "scrollableState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f2412a = r2
            r1.f2413b = r3
            r1.f2414c = r4
            r2 = 6
            r3 = -1
            r4 = 0
            Pj.c r2 = Pj.k.a(r3, r2, r4)
            r1.f2416e = r2
            return
    }

    public static final java.lang.Object a(Ck.u0 r18, p150gi.c r19) {
            r0 = r19
            r18.getClass()
            boolean r1 = r0 instanceof Ck.w0
            if (r1 == 0) goto L1a
            r1 = r0
            Ck.w0 r1 = (Ck.w0) r1
            int r2 = r1.f2438h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1a
            int r2 = r2 - r3
            r1.f2438h = r2
            r2 = r18
            goto L21
        L1a:
            Ck.w0 r1 = new Ck.w0
            r2 = r18
            r1.<init>(r2, r0)
        L21:
            java.lang.Object r0 = r1.f2436f
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r1.f2438h
            r5 = 3
            r6 = 1
            r7 = 2
            r8 = 0
            if (r4 == 0) goto L55
            if (r4 == r6) goto L46
            if (r4 == r7) goto L3c
            if (r4 != r5) goto L34
            goto L3c
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            Ck.u0$b r2 = r1.f2432b
            Ck.u0 r4 = r1.f2431a
            p020ai.r.b(r0)
            r0 = r2
            r2 = r4
            goto L59
        L46:
            float r2 = r1.f2435e
            oi.a r4 = r1.f2434d
            Ck.u0$a r9 = r1.f2433c
            Ck.u0$b r10 = r1.f2432b
            Ck.u0 r11 = r1.f2431a
            p020ai.r.b(r0)
            r0 = r10
            goto La4
        L55:
            p020ai.r.b(r0)
            r0 = r8
        L59:
            Pj.c r4 = r2.f2416e
            java.lang.Object r4 = r4.B()
            java.lang.Object r4 = Pj.l.b(r4)
            Ck.u0$b r4 = (Ck.u0.b) r4
            if (r4 != 0) goto L68
            goto L69
        L68:
            r0 = r4
        L69:
            if (r0 == 0) goto L10b
            Ck.u0$b r4 = Ck.u0.b.f2418e
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L75
            goto L10b
        L75:
            Ck.z0 r4 = r2.f2414c
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r9 = r0.f2420b
            float r4 = r4 * r9
            r9 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 / r9
            r1.f2431a = r2
            r1.f2432b = r0
            Ck.u0$a r9 = r0.f2419a
            r1.f2433c = r9
            oi.a<java.lang.Float> r10 = r0.f2421c
            r1.f2434d = r10
            r1.f2435e = r4
            r1.f2438h = r6
            gi.i r11 = r0.f2422d
            java.lang.Object r11 = r11.invoke(r1)
            if (r11 != r3) goto La1
            goto L10a
        La1:
            r11 = r2
            r2 = r4
            r4 = r10
        La4:
            boolean r10 = r11.b(r9)
            if (r10 == 0) goto L10b
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r10 = 0
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 > 0) goto Lce
            r1.f2431a = r11
            r1.f2432b = r0
            r1.f2433c = r8
            r1.f2434d = r8
            r1.f2438h = r7
            r9 = 100
            java.lang.Object r2 = Nj.S.b(r9, r1)
            if (r2 != r3) goto Lcc
            goto L10a
        Lcc:
            r2 = r11
            goto L59
        Lce:
            float r2 = r4 / r2
            long r12 = (long) r2
            r14 = 1
            r16 = 100
            long r12 = p425ui.j.j(r12, r14, r16)
            float r10 = (float) r12
            float r10 = r10 / r2
            float r10 = r10 * r4
            int[] r2 = Ck.u0.c.f2423a
            int r4 = r9.ordinal()
            r2 = r2[r4]
            if (r2 == r6) goto Lef
            if (r2 != r7) goto Le9
            goto Lf0
        Le9:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lef:
            float r10 = -r10
        Lf0:
            int r2 = (int) r12
            I.C r4 = I.D.f6597d
            r9 = 0
            I.R0 r2 = I.C1251m.f(r2, r9, r4, r7)
            r1.f2431a = r11
            r1.f2432b = r0
            r1.f2433c = r8
            r1.f2434d = r8
            r1.f2438h = r5
            O.e1 r4 = r11.f2412a
            java.lang.Object r2 = D1.c.c(r4, r10, r2, r1)
            if (r2 != r3) goto Lcc
        L10a:
            return r3
        L10b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final boolean b(Ck.u0.a r2) {
            r1 = this;
            int[] r0 = Ck.u0.c.f2423a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            O.e1 r1 = r1.f2412a
            if (r2 == r0) goto L1b
            r0 = 2
            if (r2 != r0) goto L15
            boolean r1 = r1.d()
            return r1
        L15:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1b:
            boolean r1 = r1.c()
            return r1
    }

    public final boolean c(Ck.u0.a r5, float r6, p308oi.a<java.lang.Float> r7, p308oi.l<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8) {
            r4 = this;
            java.lang.String r0 = "direction"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r4.b(r5)
            if (r0 != 0) goto Ld
            r4 = 0
            return r4
        Ld:
            Nj.J0 r0 = r4.f2415d
            if (r0 != 0) goto L20
            Ck.u0$d r0 = new Ck.u0$d
            r1 = 0
            r0.<init>(r4, r1)
            r2 = 3
            Nj.G r3 = r4.f2413b
            Nj.J0 r0 = Nj.C1699g.c(r3, r1, r1, r0, r2)
            r4.f2415d = r0
        L20:
            Ck.u0$b r0 = new Ck.u0$b
            r0.<init>(r5, r6, r7, r8)
            Pj.c r4 = r4.f2416e
            r4.e(r0)
            r4 = 1
            return r4
    }

    public final java.lang.Object d(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof Ck.x0
            if (r0 == 0) goto L13
            r0 = r6
            Ck.x0 r0 = (Ck.x0) r0
            int r1 = r0.f2449d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2449d = r1
            goto L18
        L13:
            Ck.x0 r0 = new Ck.x0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f2447b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2449d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Ck.u0 r5 = r0.f2446a
            p020ai.r.b(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            Ck.u0 r5 = r0.f2446a
            p020ai.r.b(r6)
            goto L4c
        L3a:
            p020ai.r.b(r6)
            Pj.c r6 = r5.f2416e
            Ck.u0$b r2 = Ck.u0.b.f2418e
            r0.f2446a = r5
            r0.f2449d = r4
            java.lang.Object r6 = r6.I(r2, r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            Nj.J0 r6 = r5.f2415d
            if (r6 == 0) goto L5b
            r0.f2446a = r5
            r0.f2449d = r3
            java.lang.Object r6 = Nj.C1727u0.g(r6, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            r6 = 0
            r5.f2415d = r6
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
