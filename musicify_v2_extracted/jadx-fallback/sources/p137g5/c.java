package p137g5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.room.G, p116f5.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p137g5.a f58611a;

    /* JADX INFO: compiled from: MusicApp */
    public final class a<T> implements androidx.room.F<T>, p116f5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p137g5.c f58612a;

        public a(p137g5.c r1) {
                r0 = this;
                r0.<init>()
                r0.f58612a = r1
                return
        }

        @Override // androidx.room.InterfaceC2984s
        public final java.lang.Object c(java.lang.String r1, p308oi.l r2, p150gi.c r3) {
                r0 = this;
                g5.c r0 = r0.f58612a
                java.lang.Object r0 = r0.c(r1, r2, r3)
                return r0
        }

        @Override // p116f5.n
        public final p295o5.a d() {
                r0 = this;
                g5.c r0 = r0.f58612a
                g5.a r0 = r0.f58611a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58613a = null;

        static {
                androidx.room.G$a[] r0 = androidx.room.G.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.room.G$a r1 = androidx.room.G.a.DEFERRED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.room.G$a r1 = androidx.room.G.a.IMMEDIATE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.room.G$a r1 = androidx.room.G.a.EXCLUSIVE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                g5.c.b.f58613a = r0
                return
        }
    }

    public c(p137g5.a r1) {
            r0 = this;
            r0.<init>()
            r0.f58611a = r1
            return
    }

    @Override // androidx.room.G
    public final java.lang.Object a(androidx.room.G.a r1, p308oi.p r2, p150gi.i r3) {
            r0 = this;
            java.lang.Object r0 = r0.e(r1, r2, r3)
            return r0
    }

    @Override // androidx.room.G
    public final java.lang.Object b(p150gi.i r1) {
            r0 = this;
            g5.a r0 = r0.f58611a
            p5.b r0 = r0.f58609a
            boolean r0 = r0.C0()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // androidx.room.InterfaceC2984s
    public final java.lang.Object c(java.lang.String r1, p308oi.l r2, p150gi.c r3) {
            r0 = this;
            g5.a r0 = r0.f58611a
            g5.e r0 = r0.a(r1)
            java.lang.Object r1 = r2.invoke(r0)     // Catch: java.lang.Throwable -> Le
            r0.close()
            return r1
        Le:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L10
        L10:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
    }

    @Override // p116f5.n
    public final p295o5.a d() {
            r0 = this;
            g5.a r0 = r0.f58611a
            return r0
    }

    public final java.lang.Object e(androidx.room.G.a r6, p308oi.p r7, p150gi.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof p137g5.d
            if (r0 == 0) goto L13
            r0 = r8
            g5.d r0 = (p137g5.d) r0
            int r1 = r0.f58618e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f58618e = r1
            goto L18
        L13:
            g5.d r0 = new g5.d
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f58616c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f58618e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            p5.b r5 = r0.f58615b
            g5.c r6 = r0.f58614a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2b
            goto L76
        L2b:
            r7 = move-exception
            goto L89
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r8)
            g5.a r8 = r5.f58611a
            p5.b r8 = r8.f58609a
            r8.C0()
            int[] r2 = g5.c.b.f58613a
            int r6 = r6.ordinal()
            r6 = r2[r6]
            if (r6 == r3) goto L5d
            r2 = 2
            if (r6 == r2) goto L59
            r2 = 3
            if (r6 != r2) goto L53
            r8.D()
            goto L60
        L53:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L59:
            r8.M()
            goto L60
        L5d:
            r8.j0()
        L60:
            g5.c$a r6 = new g5.c$a     // Catch: java.lang.Throwable -> L86
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L86
            r0.f58614a = r5     // Catch: java.lang.Throwable -> L86
            r0.f58615b = r8     // Catch: java.lang.Throwable -> L86
            r0.f58618e = r3     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = r7.invoke(r6, r0)     // Catch: java.lang.Throwable -> L86
            if (r6 != r1) goto L72
            return r1
        L72:
            r4 = r6
            r6 = r5
            r5 = r8
            r8 = r4
        L76:
            r5.K()     // Catch: java.lang.Throwable -> L2b
            r5.Q()
            boolean r5 = r5.C0()
            if (r5 != 0) goto L85
            r6.getClass()
        L85:
            return r8
        L86:
            r7 = move-exception
            r6 = r5
            r5 = r8
        L89:
            r5.Q()
            boolean r5 = r5.C0()
            if (r5 != 0) goto L95
            r6.getClass()
        L95:
            throw r7
    }
}
