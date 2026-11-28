package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$downloadStateEvents$1", f = "CollectionLibraryStateMachine.kt", l = {159}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.p<Pj.t<? super kotlin.Pair<? extends p398t8.b, ? extends p398t8.d>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f3952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.x f3953c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Pj.t<kotlin.Pair<? extends p398t8.b, ? extends p398t8.d>> f3954a;

        public a(Pj.t<? super kotlin.Pair<? extends p398t8.b, ? extends p398t8.d>> r1) {
                r0 = this;
                r0.<init>()
                r0.f3954a = r1
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r1) {
                r0 = this;
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r2, p398t8.d r3) {
                r1 = this;
                java.lang.String r0 = "newState"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Objects.toString(r2)
                r3.toString()
                kotlin.Pair r0 = new kotlin.Pair
                r0.<init>(r2, r3)
                Pj.t<kotlin.Pair<? extends t8.b, ? extends t8.d>> r1 = r1.f3954a
                r1.e(r0)
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    public A(F7.x r1, kotlin.coroutines.Continuation<? super F7.A> r2) {
            r0 = this;
            r0.f3953c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            F7.A r0 = new F7.A
            F7.x r1 = r1.f3953c
            r0.<init>(r1, r3)
            r0.f3952b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super kotlin.Pair<? extends p398t8.b, ? extends p398t8.d>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.A r0 = (F7.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f3951a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L3a
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f3952b
            Pj.t r7 = (Pj.t) r7
            F7.A$a r1 = new F7.A$a
            r1.<init>(r7)
            com.apple.android.music.download.controller.a.q(r1)
            F7.x r3 = r6.f3953c
            java.util.concurrent.ConcurrentHashMap$KeySetView<t8.c, java.lang.Boolean> r4 = r3.f4036k
            r4.add(r1)
            F7.z r4 = new F7.z
            r5 = 0
            r4.<init>(r3, r5, r1)
            r6.f3951a = r2
            java.lang.Object r6 = Pj.r.a(r7, r4, r6)
            if (r6 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
