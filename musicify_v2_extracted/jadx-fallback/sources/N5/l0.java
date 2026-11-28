package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", l = {98}, m = "invokeSuspend")
public final class l0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N5.j0 f13079b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", f = "WorkerWrapper.kt", l = {98}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super N5.j0.b>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N5.j0 f13081b;

        public a(N5.j0 r1, kotlin.coroutines.Continuation<? super N5.l0.a> r2) {
                r0 = this;
                r0.f13081b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                N5.l0$a r1 = new N5.l0$a
                N5.j0 r0 = r0.f13081b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super N5.j0.b> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                N5.l0$a r0 = (N5.l0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f13080a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f13080a = r2
                N5.j0 r4 = r3.f13081b
                java.lang.Object r3 = N5.j0.a(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    public l0(N5.j0 r1, kotlin.coroutines.Continuation<? super N5.l0> r2) {
            r0 = this;
            r0.f13079b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            N5.l0 r1 = new N5.l0
            N5.j0 r0 = r0.f13079b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N5.l0 r0 = (N5.l0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f13078a
            N5.j0 r2 = r6.f13079b
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1a
            if (r1 != r4) goto L12
            p020ai.r.b(r7)     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            goto L2e
        L10:
            r6 = move-exception
            goto L46
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            Nj.t0 r7 = r2.f13062m     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            N5.l0$a r1 = new N5.l0$a     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            r5 = 0
            r1.<init>(r2, r5)     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            r6.f13078a = r4     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            java.lang.Object r7 = Nj.C1699g.f(r7, r1, r6)     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            if (r7 != r0) goto L2e
            return r0
        L2e:
            N5.j0$b r7 = (N5.j0.b) r7     // Catch: N5.d0 -> L10 java.lang.Throwable -> L31 java.util.concurrent.CancellationException -> L40
            goto L4d
        L31:
            int r6 = N5.p0.f13110a
            M5.r r6 = M5.r.a()
            r6.getClass()
            N5.j0$b$a r7 = new N5.j0$b$a
            r7.<init>(r3)
            goto L4d
        L40:
            N5.j0$b$a r7 = new N5.j0$b$a
            r7.<init>(r3)
            goto L4d
        L46:
            N5.j0$b$c r7 = new N5.j0$b$c
            int r6 = r6.f13026a
            r7.<init>(r6)
        L4d:
            androidx.work.impl.WorkDatabase r6 = r2.f13059i
            N5.k0 r0 = new N5.k0
            r0.<init>(r7, r2)
            java.lang.Object r6 = r6.runInTransaction(r0)
            java.lang.String r7 = "runInTransaction(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }
}
