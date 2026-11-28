package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2", f = "PlaylistSortFragment.kt", l = {124, 128}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M6.d f40830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N6.l.b f40832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.M f40833e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2$1", f = "PlaylistSortFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.M f40835b;

        public a(com.apple.android.music.common.actionsheet.M r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.O.a> r2) {
                r0 = this;
                r0.f40835b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.actionsheet.O$a r0 = new com.apple.android.music.common.actionsheet.O$a
                com.apple.android.music.common.actionsheet.M r1 = r1.f40835b
                r0.<init>(r1, r3)
                r0.f40834a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.O$a r0 = (com.apple.android.music.common.actionsheet.O.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f40834a
                Nj.G r2 = (Nj.G) r2
                com.apple.android.music.common.actionsheet.M r1 = r1.f40835b
                androidx.fragment.app.t r1 = r1.getActivity()
                boolean r2 = r1 instanceof com.apple.android.music.common.activity.TopNavigationActivity
                if (r2 == 0) goto L16
                com.apple.android.music.common.activity.TopNavigationActivity r1 = (com.apple.android.music.common.activity.TopNavigationActivity) r1
                goto L17
            L16:
                r1 = 0
            L17:
                if (r1 == 0) goto L4e
                com.apple.android.music.common.BaseActivityFragment r1 = r1.Y0()
                if (r1 == 0) goto L4e
                boolean r2 = r1 instanceof com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment
                if (r2 == 0) goto L29
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r1
                r1.L1()
                goto L4e
            L29:
                java.lang.Class r1 = r1.getClass()
                kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
                vi.d r1 = r2.b(r1)
                java.lang.String r1 = r1.i()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r0 = "changeSortDescriptor(): ERROR: Fragment mismatch "
                r2.<init>(r0)
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                java.lang.String r2 = "M"
                int r1 = android.util.Log.e(r2, r1)
                Nj.K.c(r1)
            L4e:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public O(M6.d r1, int r2, N6.l.b r3, com.apple.android.music.common.actionsheet.M r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.O> r5) {
            r0 = this;
            r0.f40830b = r1
            r0.f40831c = r2
            r0.f40832d = r3
            r0.f40833e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.common.actionsheet.O r0 = new com.apple.android.music.common.actionsheet.O
            N6.l$b r3 = r6.f40832d
            com.apple.android.music.common.actionsheet.M r4 = r6.f40833e
            M6.d r1 = r6.f40830b
            int r2 = r6.f40831c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.actionsheet.O r0 = (com.apple.android.music.common.actionsheet.O) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f40829a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r12)
            goto Lcf
        L11:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L19:
            p020ai.r.b(r12)
            goto Lab
        L1e:
            p020ai.r.b(r12)
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
            if (r12 != 0) goto L2a
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L2a:
            M6.d r6 = r11.f40830b
            r9 = r12
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            boolean r12 = r9.isReady()
            if (r12 == 0) goto L89
            int r12 = I6.C1315k.f7319j
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r9.f37778g
            java.lang.String r12 = "library"
            kotlin.jvm.internal.l.g(r5, r12)
            java.lang.String r12 = "sortOrdering"
            N6.l$b r8 = r11.f40832d
            kotlin.jvm.internal.l.g(r8, r12)
            java.lang.String r12 = "idGenerator"
            E5.b r1 = r9.f37776e
            kotlin.jvm.internal.l.g(r1, r12)
            I6.k r4 = new I6.k
            java.lang.Object r12 = r1.f3194a
            java.util.concurrent.atomic.AtomicInteger r12 = (java.util.concurrent.atomic.AtomicInteger) r12
            int r10 = r12.getAndIncrement()
            int r7 = r11.f40831c
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.util.concurrent.ExecutorService r12 = I6.V.f7270e
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r12)
            Mh.o r12 = r4.l(r1)
            G6.i r1 = new G6.i
            E6.a r5 = r9.f37775d
            r1.<init>(r4, r5)
            Mh.f r6 = new Mh.f
            r6.<init>(r12, r1)
            G6.h r12 = new G6.h
            r12.<init>(r4, r5)
            Mh.d r1 = new Mh.d
            r1.<init>(r6, r12)
            G6.j r12 = new G6.j
            r12.<init>(r4, r5)
            Mh.g r4 = new Mh.g
            r4.<init>(r1, r12)
            goto La2
        L89:
            A6.b r12 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "changePlaylistSortDescriptor error, state = "
            r1.<init>(r4)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r9.f37779h
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r12.<init>(r1)
            Mh.h r4 = p522zh.m.e(r12)
        La2:
            r11.f40829a = r3
            java.lang.Object r12 = com.apple.android.music.utils.P0.a(r4, r11)
            if (r12 != r0) goto Lab
            goto Lce
        Lab:
            java.lang.String r1 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r12, r1)
            com.apple.android.medialibrary.results.SVMediaError r12 = (com.apple.android.medialibrary.results.SVMediaError) r12
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r12.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r12 != r1) goto Lcf
            Xj.c r12 = Nj.Y.f13596a
            Oj.e r12 = Uj.q.f22955a
            com.apple.android.music.common.actionsheet.O$a r1 = new com.apple.android.music.common.actionsheet.O$a
            com.apple.android.music.common.actionsheet.M r3 = r11.f40833e
            r4 = 0
            r1.<init>(r3, r4)
            r11.f40829a = r2
            java.lang.Object r11 = Nj.C1699g.f(r12, r1, r11)
            if (r11 != r0) goto Lcf
        Lce:
            return r0
        Lcf:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
