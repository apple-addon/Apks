package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver$populateLibraryArtwork$urls$1", f = "CollectionArtworkResolver.kt", l = {380}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String[]>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f3216b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver$populateLibraryArtwork$urls$1$1", f = "CollectionArtworkResolver.kt", l = {381}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String[]>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f3218b;

        public a(androidx.lifecycle.MutableLiveData<java.lang.String[]> r1, kotlin.coroutines.Continuation<? super E7.e.a> r2) {
                r0 = this;
                r0.f3218b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                E7.e$a r1 = new E7.e$a
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r0.f3218b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String[]> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                E7.e$a r0 = (E7.e.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f3217a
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
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r4 = r3.f3218b
                Qj.g r4 = androidx.lifecycle.C2916n.a(r4)
                r3.f3217a = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    public e(androidx.lifecycle.MutableLiveData<java.lang.String[]> r1, kotlin.coroutines.Continuation<? super E7.e> r2) {
            r0 = this;
            r0.f3216b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            E7.e r1 = new E7.e
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r0.f3216b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String[]> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            E7.e r0 = (E7.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f3215a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            return r5
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            E7.e$a r5 = new E7.e$a
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r4.f3216b
            r3 = 0
            r5.<init>(r1, r3)
            r4.f3215a = r2
            r1 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r4 = Nj.S0.d(r1, r5, r4)
            if (r4 != r0) goto L2b
            return r0
        L2b:
            return r4
    }
}
