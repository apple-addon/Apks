package p410u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p410u0.i f76366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p410u0.j f76367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76368c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", f = "PullRefresh.kt", l = {98}, m = "onPreFling-QWom1Mo", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f76369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p410u0.k f76370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f76371c;

        public a(p410u0.k r1, p150gi.c r2) {
                r0 = this;
                r0.f76370b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f76369a = r3
                int r3 = r2.f76371c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f76371c = r3
                u0.k r3 = r2.f76370b
                r0 = 0
                java.lang.Object r2 = r3.F1(r0, r2)
                return r2
        }
    }

    public k(p410u0.i r1, p410u0.j r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f76366a = r1
            r0.f76367b = r2
            r0.f76368c = r3
            return
    }

    @Override // p154h1.a
    public final java.lang.Object F1(long r5, kotlin.coroutines.Continuation<? super O1.s> r7) {
            r4 = this;
            boolean r0 = r7 instanceof u0.k.a
            if (r0 == 0) goto L13
            r0 = r7
            u0.k$a r0 = (u0.k.a) r0
            int r1 = r0.f76371c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76371c = r1
            goto L1a
        L13:
            u0.k$a r0 = new u0.k$a
            gi.c r7 = (p150gi.c) r7
            r0.<init>(r4, r7)
        L1a:
            java.lang.Object r7 = r0.f76369a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f76371c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p020ai.r.b(r7)
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            float r5 = O1.s.c(r5)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            r0.f76371c = r3
            u0.j r4 = r4.f76367b
            java.lang.Object r7 = r4.invoke(r6, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            java.lang.Number r7 = (java.lang.Number) r7
            float r4 = r7.floatValue()
            r5 = 0
            long r4 = Ji.e.b(r5, r4)
            O1.s r6 = new O1.s
            r6.<init>(r4)
            return r6
    }

    @Override // p154h1.a
    public final long V(int r5, long r6) {
            r4 = this;
            boolean r0 = r4.f76368c
            if (r0 != 0) goto L5
            goto L3f
        L5:
            r0 = 1
            if (r5 != r0) goto L3f
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r6 & r0
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L3f
            float r5 = java.lang.Float.intBitsToFloat(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            u0.i r4 = r4.f76366a
            java.lang.Object r4 = r4.invoke(r5)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r5 = java.lang.Float.floatToRawIntBits(r7)
            long r5 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r2 = (long) r4
            r4 = 32
            long r4 = r5 << r4
            long r6 = r2 & r0
            long r4 = r4 | r6
            return r4
        L3f:
            r4 = 0
            return r4
    }

    @Override // p154h1.a
    public final long w0(int r3, long r4, long r6) {
            r2 = this;
            boolean r4 = r2.f76368c
            if (r4 != 0) goto L5
            goto L3e
        L5:
            r4 = 1
            if (r3 != r4) goto L3e
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r6 & r3
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L3e
            float r5 = java.lang.Float.intBitsToFloat(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            u0.i r2 = r2.f76366a
            java.lang.Object r2 = r2.invoke(r5)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r5 = java.lang.Float.floatToRawIntBits(r7)
            long r5 = (long) r5
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r2
            r2 = 32
            long r5 = r5 << r2
            long r2 = r0 & r3
            long r2 = r2 | r5
            return r2
        L3e:
            r2 = 0
            return r2
    }
}
