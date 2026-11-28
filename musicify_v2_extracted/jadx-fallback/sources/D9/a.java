package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$addToLibrary$1", f = "AddToLibraryMLAction.kt", l = {123}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.medialibrary.actions.AddToLibraryMLAction f2792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D9.d f2793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f2794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.medialibrary.actions.AddToLibraryMLAction f2796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D9.d f2797f;

    /* JADX INFO: renamed from: D9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0029a<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final D9.a.C0029a<T, R> f2798a = null;

        static {
                D9.a$a r0 = new D9.a$a
                r0.<init>()
                D9.a.C0029a.f2798a = r0
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r1) {
                r0 = this;
                com.apple.android.medialibrary.results.c r1 = (com.apple.android.medialibrary.results.c) r1
                java.lang.String r0 = "svChangeRequestResult"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.medialibrary.results.SVMediaError r0 = r1.f37816a
                return r0
        }
    }

    public a(com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r1, D9.d r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f2796e = r1
            r0.f2797f = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            D9.a r2 = new D9.a
            D9.d r0 = r1.f2797f
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r1 = r1.f2796e
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            D9.a r0 = (D9.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f2795d
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            com.apple.android.music.model.BaseContentItem r0 = r7.f2794c
            D9.d r1 = r7.f2793b
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r7 = r7.f2792a
            p020ai.r.b(r8)
            goto L51
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            p020ai.r.b(r8)
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r8 = r7.f2796e
            com.apple.android.music.model.BaseContentItem r1 = r8.f45393g
            if (r1 == 0) goto Lfc
            int r4 = r1.getContentType()
            D9.d r5 = r7.f2797f
            r6 = 30
            if (r4 == r6) goto L37
            int r4 = r1.getContentType()
            r6 = 27
            if (r4 != r6) goto L74
        L37:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            r7.f2792a = r8
            r7.f2793b = r5
            r7.f2794c = r1
            r7.f2795d = r2
            java.lang.Object r7 = com.apple.android.music.utils.C4153i.b(r1, r4, r3, r3, r7)
            if (r7 != r0) goto L4c
            return r0
        L4c:
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r1
            r1 = r5
        L51:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L72
            lh.b r8 = p248lh.b.b()
            com.apple.android.music.shows.ShowDownloadShowsMoviesRatingDialog r0 = new com.apple.android.music.shows.ShowDownloadShowsMoviesRatingDialog
            r0.<init>()
            r8.f(r0)
            r7.f2833e = r3
            com.apple.android.medialibrary.results.SVMediaError r7 = new com.apple.android.medialibrary.results.SVMediaError     // Catch: java.lang.Throwable -> L6f
            r7.<init>()     // Catch: java.lang.Throwable -> L6f
            r1.accept(r7)     // Catch: java.lang.Throwable -> L6f
        L6f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L72:
            r5 = r1
            r1 = r0
        L74:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r7.add(r1)
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 == 0) goto Lfc
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            boolean r0 = r8.isReady()
            if (r0 == 0) goto Ld1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r8.f37778g
            I6.e r1 = new I6.e
            E5.b r3 = r8.f37776e
            java.lang.Object r3 = r3.f3194a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r3 = r3.getAndIncrement()
            java.lang.String r4 = "e"
            r1.<init>(r3, r4, r8)
            r1.f7288f = r0
            r1.f7289g = r7
            r1.f7290h = r2
            java.util.concurrent.ExecutorService r7 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r7)
            Mh.o r7 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r8 = r8.f37775d
            r0.<init>(r1, r8)
            Mh.f r2 = new Mh.f
            r2.<init>(r7, r0)
            G6.h r7 = new G6.h
            r7.<init>(r1, r8)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r7)
            G6.j r7 = new G6.j
            r7.<init>(r1, r8)
            Mh.g r8 = new Mh.g
            r8.<init>(r0, r7)
            goto Lea
        Ld1:
            A6.b r7 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "addToLibrary error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r8 = r8.f37779h
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            Mh.h r8 = p522zh.m.e(r7)
        Lea:
            D9.a$a<T, R> r7 = D9.a.C0029a.f2798a
            Mh.l r7 = r8.h(r7)
            com.apple.android.music.common.D0 r8 = new com.apple.android.music.common.D0
            r8.<init>()
            com.apple.android.music.common.D0$a r8 = r8.a()
            r7.j(r5, r8)
        Lfc:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
