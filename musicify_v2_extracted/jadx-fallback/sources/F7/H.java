package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$trackProgressFlow$1", f = "CollectionLibraryStateMachine.kt", l = {181}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Pj.t<? super java.lang.Float>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f3978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.x f3979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3980d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f3981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Pj.t<java.lang.Float> f3982b;

        public a(long r1, Pj.t<? super java.lang.Float> r3) {
                r0 = this;
                r0.<init>()
                r0.f3981a = r1
                r0.f3982b = r3
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r2 = this;
                long r0 = r2.f3981a
                java.lang.String r2 = java.lang.String.valueOf(r0)
                return r2
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r1) {
                r0 = this;
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                Pj.t<java.lang.Float> r0 = r0.f3982b
                r0.e(r1)
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r1, p398t8.d r2) {
                r0 = this;
                java.lang.String r0 = "newState"
                kotlin.jvm.internal.l.g(r2, r0)
                java.util.Objects.toString(r1)
                r2.toString()
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    public H(F7.x r1, long r2, kotlin.coroutines.Continuation<? super F7.H> r4) {
            r0 = this;
            r0.f3979c = r1
            r0.f3980d = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            F7.H r0 = new F7.H
            F7.x r1 = r4.f3979c
            long r2 = r4.f3980d
            r0.<init>(r1, r2, r6)
            r0.f3978b = r5
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super java.lang.Float> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.H r0 = (F7.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f3977a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L3c
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f3978b
            Pj.t r7 = (Pj.t) r7
            F7.H$a r1 = new F7.H$a
            long r3 = r6.f3980d
            r1.<init>(r3, r7)
            com.apple.android.music.download.controller.a.q(r1)
            F7.x r3 = r6.f3979c
            java.util.concurrent.ConcurrentHashMap$KeySetView<t8.c, java.lang.Boolean> r4 = r3.f4036k
            r4.add(r1)
            F7.G r4 = new F7.G
            r5 = 0
            r4.<init>(r3, r5, r1)
            r6.f3977a = r2
            java.lang.Object r6 = Pj.r.a(r7, r4, r6)
            if (r6 != r0) goto L3c
            return r0
        L3c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
