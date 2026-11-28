package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.r0.b f21060a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.util.concurrent.CancellationException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.r0 f21061a;

        public a(T4.r0 r2) {
                r1 = this;
                java.lang.String r0 = "runner"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "Cancelled isolated runner"
                r1.<init>(r0)
                r1.f21061a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.r0 f21062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Zj.c f21064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Nj.InterfaceC1721r0 f21065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21066e;

        public b(T4.r0 r2, boolean r3) {
                r1 = this;
                java.lang.String r0 = "singleRunner"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f21062a = r2
                r1.f21063b = r3
                Zj.c r2 = Zj.d.a()
                r1.f21064c = r2
                return
        }

        public final java.lang.Object a(Nj.InterfaceC1721r0 r5, p150gi.c r6) {
                r4 = this;
                boolean r0 = r6 instanceof T4.s0
                if (r0 == 0) goto L13
                r0 = r6
                T4.s0 r0 = (T4.s0) r0
                int r1 = r0.f21077f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21077f = r1
                goto L18
            L13:
                T4.s0 r0 = new T4.s0
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f21075d
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21077f
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                Zj.c r4 = r0.f21074c
                Nj.r0 r5 = r0.f21073b
                T4.r0$b r0 = r0.f21072a
                p020ai.r.b(r6)
                r6 = r4
                r4 = r0
                goto L4b
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                p020ai.r.b(r6)
                r0.f21072a = r4
                r0.f21073b = r5
                Zj.c r6 = r4.f21064c
                r0.f21074c = r6
                r0.f21077f = r3
                java.lang.Object r0 = r6.a(r0)
                if (r0 != r1) goto L4b
                return r1
            L4b:
                r0 = 0
                Nj.r0 r1 = r4.f21065d     // Catch: java.lang.Throwable -> L53
                if (r5 != r1) goto L55
                r4.f21065d = r0     // Catch: java.lang.Throwable -> L53
                goto L55
            L53:
                r4 = move-exception
                goto L5d
            L55:
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L53
                r6.b(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L5d:
                r6.b(r0)
                throw r4
        }

        public final java.lang.Object b(int r9, Nj.InterfaceC1721r0 r10, p150gi.c r11) {
                r8 = this;
                boolean r0 = r11 instanceof T4.t0
                if (r0 == 0) goto L13
                r0 = r11
                T4.t0 r0 = (T4.t0) r0
                int r1 = r0.f21090g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21090g = r1
                goto L18
            L13:
                T4.t0 r0 = new T4.t0
                r0.<init>(r8, r11)
            L18:
                java.lang.Object r11 = r0.f21088e
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21090g
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L4d
                if (r2 == r4) goto L3f
                if (r2 != r3) goto L37
                int r8 = r0.f21087d
                Zj.a r9 = r0.f21086c
                Nj.r0 r10 = r0.f21085b
                T4.r0$b r0 = r0.f21084a
                p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L34
                goto La0
            L34:
                r8 = move-exception
                goto Lb0
            L37:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3f:
                int r9 = r0.f21087d
                Zj.a r8 = r0.f21086c
                Nj.r0 r10 = r0.f21085b
                T4.r0$b r2 = r0.f21084a
                p020ai.r.b(r11)
                r11 = r8
                r8 = r2
                goto L63
            L4d:
                p020ai.r.b(r11)
                r0.f21084a = r8
                r0.f21085b = r10
                Zj.c r11 = r8.f21064c
                r0.f21086c = r11
                r0.f21087d = r9
                r0.f21090g = r4
                java.lang.Object r2 = r11.a(r0)
                if (r2 != r1) goto L63
                goto L9c
            L63:
                Nj.r0 r2 = r8.f21065d     // Catch: java.lang.Throwable -> L78
                if (r2 == 0) goto L7e
                boolean r6 = r2.isActive()     // Catch: java.lang.Throwable -> L78
                if (r6 == 0) goto L7e
                int r6 = r8.f21066e     // Catch: java.lang.Throwable -> L78
                if (r6 < r9) goto L7e
                if (r6 != r9) goto L7b
                boolean r6 = r8.f21063b     // Catch: java.lang.Throwable -> L78
                if (r6 == 0) goto L7b
                goto L7e
            L78:
                r8 = move-exception
                r9 = r11
                goto Lb0
            L7b:
                r4 = 0
            L7c:
                r9 = r11
                goto La8
            L7e:
                if (r2 == 0) goto L8a
                T4.r0$a r6 = new T4.r0$a     // Catch: java.lang.Throwable -> L78
                T4.r0 r7 = r8.f21062a     // Catch: java.lang.Throwable -> L78
                r6.<init>(r7)     // Catch: java.lang.Throwable -> L78
                r2.a(r6)     // Catch: java.lang.Throwable -> L78
            L8a:
                if (r2 == 0) goto La3
                r0.f21084a = r8     // Catch: java.lang.Throwable -> L78
                r0.f21085b = r10     // Catch: java.lang.Throwable -> L78
                r0.f21086c = r11     // Catch: java.lang.Throwable -> L78
                r0.f21087d = r9     // Catch: java.lang.Throwable -> L78
                r0.f21090g = r3     // Catch: java.lang.Throwable -> L78
                java.lang.Object r0 = r2.L(r0)     // Catch: java.lang.Throwable -> L78
                if (r0 != r1) goto L9d
            L9c:
                return r1
            L9d:
                r0 = r8
                r8 = r9
                r9 = r11
            La0:
                r11 = r9
                r9 = r8
                r8 = r0
            La3:
                r8.f21065d = r10     // Catch: java.lang.Throwable -> L78
                r8.f21066e = r9     // Catch: java.lang.Throwable -> L78
                goto L7c
            La8:
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L34
                r9.b(r5)
                return r8
            Lb0:
                r9.b(r5)
                throw r8
        }
    }

    public r0(int r2) {
            r1 = this;
            r1.<init>()
            T4.r0$b r2 = new T4.r0$b
            r0 = 1
            r2.<init>(r1, r0)
            r1.f21060a = r2
            return
    }

    public final java.lang.Object a(int r5, p308oi.l r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof T4.u0
            if (r0 == 0) goto L13
            r0 = r7
            T4.u0 r0 = (T4.u0) r0
            int r1 = r0.f21106d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21106d = r1
            goto L18
        L13:
            T4.u0 r0 = new T4.u0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f21104b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21106d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            T4.r0 r4 = r0.f21103a
            p020ai.r.b(r7)     // Catch: T4.r0.a -> L29
            goto L4b
        L29:
            r5 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r7)
            T4.v0 r7 = new T4.v0     // Catch: T4.r0.a -> L29
            r2 = 0
            r7.<init>(r4, r5, r6, r2)     // Catch: T4.r0.a -> L29
            r0.f21103a = r4     // Catch: T4.r0.a -> L29
            r0.f21106d = r3     // Catch: T4.r0.a -> L29
            java.lang.Object r4 = Nj.H.e(r7, r0)     // Catch: T4.r0.a -> L29
            if (r4 != r1) goto L4b
            return r1
        L47:
            T4.r0 r6 = r5.f21061a
            if (r6 != r4) goto L4e
        L4b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4e:
            throw r5
    }
}
