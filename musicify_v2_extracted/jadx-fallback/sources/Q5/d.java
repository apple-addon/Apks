package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", l = {180}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Pj.t<? super Q5.b>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M5.C1645e f15665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q5.e f15666d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", f = "WorkConstraintsTracker.kt", l = {151}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q5.e f15668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.t<Q5.b> f15669c;

        public a(Q5.e r1, Pj.t<? super Q5.b> r2, kotlin.coroutines.Continuation<? super Q5.d.a> r3) {
                r0 = this;
                r0.f15668b = r1
                r0.f15669c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Q5.d$a r2 = new Q5.d$a
                Q5.e r0 = r1.f15668b
                Pj.t<Q5.b> r1 = r1.f15669c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Q5.d$a r0 = (Q5.d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f15667a
                Q5.e r2 = r5.f15668b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L28
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                r2.getClass()
                r5.f15667a = r3
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = Nj.S.b(r3, r5)
                if (r6 != r0) goto L28
                return r0
            L28:
                M5.r r6 = M5.r.a()
                int r0 = Q5.k.f15694a
                r2.getClass()
                r6.getClass()
                Q5.b$b r6 = new Q5.b$b
                r0 = 7
                r6.<init>(r0)
                Pj.t<Q5.b> r5 = r5.f15669c
                r5.e(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public d(M5.C1645e r1, Q5.e r2, kotlin.coroutines.Continuation<? super Q5.d> r3) {
            r0 = this;
            r0.f15665c = r1
            r0.f15666d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Q5.d r0 = new Q5.d
            M5.e r1 = r2.f15665c
            Q5.e r2 = r2.f15666d
            r0.<init>(r1, r2, r4)
            r0.f15664b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super Q5.b> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Q5.d r0 = (Q5.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            r1 = 1
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r10.f15663a
            if (r3 == 0) goto L17
            if (r3 != r1) goto Lf
            p020ai.r.b(r11)
            goto Lb4
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L17:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f15664b
            Pj.t r11 = (Pj.t) r11
            M5.e r3 = r10.f15665c
            androidx.work.impl.utils.h r3 = r3.f12256b
            android.net.NetworkRequest r3 = r3.f34100a
            r4 = 0
            if (r3 != 0) goto L31
            Pj.s r10 = r11.j()
            r10.H(r4)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L31:
            Q5.d$a r5 = new Q5.d$a
            Q5.e r6 = r10.f15666d
            r5.<init>(r6, r11, r4)
            r6 = 3
            Nj.J0 r4 = Nj.C1699g.c(r11, r4, r4, r5, r6)
            Q5.c r5 = new Q5.c
            r5.<init>(r4, r0, r11)
            Q5.h r4 = Q5.h.f15676a
            Q5.e r6 = r10.f15666d
            android.net.ConnectivityManager r6 = r6.f15670a
            r4.getClass()
            java.lang.Object r7 = Q5.h.f15677b
            monitor-enter(r7)
            java.util.LinkedHashMap r8 = Q5.h.f15678c     // Catch: java.lang.Throwable -> L66
            boolean r9 = r8.isEmpty()     // Catch: java.lang.Throwable -> L66
            r8.put(r5, r3)     // Catch: java.lang.Throwable -> L66
            if (r9 == 0) goto L68
            M5.r r8 = M5.r.a()     // Catch: java.lang.Throwable -> L66
            int r9 = Q5.k.f15694a     // Catch: java.lang.Throwable -> L66
            r8.getClass()     // Catch: java.lang.Throwable -> L66
            r6.registerDefaultNetworkCallback(r4)     // Catch: java.lang.Throwable -> L66
            goto L68
        L66:
            r10 = move-exception
            goto Lb7
        L68:
            M5.r r4 = M5.r.a()     // Catch: java.lang.Throwable -> L66
            int r8 = Q5.k.f15694a     // Catch: java.lang.Throwable -> L66
            r4.getClass()     // Catch: java.lang.Throwable -> L66
            boolean r4 = Q5.h.f15680e     // Catch: java.lang.Throwable -> L66
            if (r4 == 0) goto L78
            android.net.NetworkCapabilities r4 = Q5.h.f15679d     // Catch: java.lang.Throwable -> L66
            goto L84
        L78:
            android.net.Network r4 = r6.getActiveNetwork()     // Catch: java.lang.Throwable -> L66
            android.net.NetworkCapabilities r4 = r6.getNetworkCapabilities(r4)     // Catch: java.lang.Throwable -> L66
            Q5.h.f15679d = r4     // Catch: java.lang.Throwable -> L66
            Q5.h.f15680e = r1     // Catch: java.lang.Throwable -> L66
        L84:
            boolean r8 = Q5.h.f15681f     // Catch: java.lang.Throwable -> L66
            if (r8 != 0) goto L8f
            boolean r3 = r3.canBeSatisfiedBy(r4)     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L8f
            r0 = r1
        L8f:
            if (r0 == 0) goto L94
            Q5.b$a r0 = Q5.b.a.f15658a     // Catch: java.lang.Throwable -> L66
            goto L9a
        L94:
            Q5.b$b r0 = new Q5.b$b     // Catch: java.lang.Throwable -> L66
            r3 = 7
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L66
        L9a:
            r5.invoke(r0)     // Catch: java.lang.Throwable -> L66
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L66
            monitor-exit(r7)
            Ck.E r0 = new Ck.E
            r0.<init>(r5, r1, r6)
            Ck.C r3 = new Ck.C
            r4 = 2
            r3.<init>(r0, r4)
            r10.f15663a = r1
            java.lang.Object r10 = Pj.r.a(r11, r3, r10)
            if (r10 != r2) goto Lb4
            return r2
        Lb4:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lb7:
            monitor-exit(r7)
            throw r10
    }
}
