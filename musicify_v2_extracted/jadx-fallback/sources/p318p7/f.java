package p318p7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f68153f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f68154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p413u3.a f68155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Nj.J0 f68156e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistSearchPositionalPagingDataSource$loadInitial$1", f = "PlaylistSearchPositionalPagingDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p318p7.f f68157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.a<com.apple.android.music.mediaapi.models.MediaEntity> f68158b;

        public a(p318p7.f r1, androidx.paging.e0.a<com.apple.android.music.mediaapi.models.MediaEntity> r2, kotlin.coroutines.Continuation<? super p7.f.a> r3) {
                r0 = this;
                r0.f68157a = r1
                r0.f68158b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                p7.f$a r2 = new p7.f$a
                p7.f r0 = r1.f68157a
                androidx.paging.e0$a<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f68158b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p7.f$a r0 = (p7.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                p7.f r2 = r1.f68157a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f68154c
                r0.size()
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f68154c
                java.util.Collection r2 = (java.util.Collection) r2
                java.util.ArrayList r2 = p042bi.v.O0(r2)
                int r0 = r2.size()
                androidx.paging.e0$a<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f68158b
                r1.a(r0, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public f(java.util.List r2, p413u3.a r3) {
            r1 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f68154c = r2
            r1.f68155d = r3
            return
    }

    @Override // androidx.paging.e0
    public final void g(androidx.paging.e0.b r3, androidx.paging.e0.a<com.apple.android.music.mediaapi.models.MediaEntity> r4) {
            r2 = this;
            Nj.J0 r3 = r2.f68156e
            r0 = 0
            if (r3 == 0) goto L13
            boolean r3 = r3.isActive()
            r1 = 1
            if (r3 != r1) goto L13
            Nj.J0 r3 = r2.f68156e
            if (r3 == 0) goto L13
            r3.a(r0)
        L13:
            p7.f$a r3 = new p7.f$a
            r3.<init>(r2, r4, r0)
            r4 = 3
            u3.a r1 = r2.f68155d
            Nj.J0 r3 = Nj.C1699g.c(r1, r0, r0, r3, r4)
            r2.f68156e = r3
            return
    }

    @Override // androidx.paging.e0
    public final void h(androidx.paging.e0.d r1, androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r0 = this;
            return
    }
}
