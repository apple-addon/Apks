package C9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2", f = "MediaLibraryUtils.kt", l = {258}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2006b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$1", f = "MediaLibraryUtils.kt", l = {253}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2008b;

        public a(p522zh.m<com.apple.android.medialibrary.results.l> r1, kotlin.coroutines.Continuation<? super C9.j.a> r2) {
                r0 = this;
                r0.f2008b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                C9.j$a r1 = new C9.j$a
                zh.m<com.apple.android.medialibrary.results.l> r0 = r0.f2008b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                C9.j$a r0 = (C9.j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2007a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f2007a = r2
                zh.m<com.apple.android.medialibrary.results.l> r4 = r3.f2008b
                java.lang.Object r4 = p515z9.j.b(r4, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.String r3 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r4, r3)
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
                z9.e r3 = p515z9.e.ALBUMS
                com.apple.android.music.mediaapi.models.Recommendation r3 = C9.C1012e.a(r4, r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$2", f = "MediaLibraryUtils.kt", l = {254}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2010b;

        public b(p522zh.m<com.apple.android.medialibrary.results.l> r1, kotlin.coroutines.Continuation<? super C9.j.b> r2) {
                r0 = this;
                r0.f2010b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                C9.j$b r1 = new C9.j$b
                zh.m<com.apple.android.medialibrary.results.l> r0 = r0.f2010b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                C9.j$b r0 = (C9.j.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2009a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f2009a = r2
                zh.m<com.apple.android.medialibrary.results.l> r4 = r3.f2010b
                java.lang.Object r4 = p515z9.j.b(r4, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.String r3 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r4, r3)
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
                z9.e r3 = p515z9.e.PLAYLISTS
                com.apple.android.music.mediaapi.models.Recommendation r3 = C9.C1012e.a(r4, r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$3", f = "MediaLibraryUtils.kt", l = {255}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2012b;

        public c(p522zh.m<com.apple.android.medialibrary.results.l> r1, kotlin.coroutines.Continuation<? super C9.j.c> r2) {
                r0 = this;
                r0.f2012b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                C9.j$c r1 = new C9.j$c
                zh.m<com.apple.android.medialibrary.results.l> r0 = r0.f2012b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                C9.j$c r0 = (C9.j.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2011a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f2011a = r2
                zh.m<com.apple.android.medialibrary.results.l> r4 = r3.f2012b
                java.lang.Object r4 = p515z9.j.b(r4, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.String r3 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r4, r3)
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
                z9.e r3 = p515z9.e.HIGH_QUALITY_ALBUMS
                com.apple.android.music.mediaapi.models.Recommendation r3 = C9.C1012e.a(r4, r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$4", f = "MediaLibraryUtils.kt", l = {256}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2014b;

        public d(p522zh.m<com.apple.android.medialibrary.results.l> r1, kotlin.coroutines.Continuation<? super C9.j.d> r2) {
                r0 = this;
                r0.f2014b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                C9.j$d r1 = new C9.j$d
                zh.m<com.apple.android.medialibrary.results.l> r0 = r0.f2014b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                C9.j$d r0 = (C9.j.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2013a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f2013a = r2
                zh.m<com.apple.android.medialibrary.results.l> r4 = r3.f2014b
                java.lang.Object r4 = p515z9.j.b(r4, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.String r3 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r4, r3)
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
                z9.e r3 = p515z9.e.DOLBY_ATMOS_ALBUMS
                com.apple.android.music.mediaapi.models.Recommendation r3 = C9.C1012e.a(r4, r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$5", f = "MediaLibraryUtils.kt", l = {257}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2016b;

        public e(p522zh.m<com.apple.android.medialibrary.results.l> r1, kotlin.coroutines.Continuation<? super C9.j.e> r2) {
                r0 = this;
                r0.f2016b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                C9.j$e r1 = new C9.j$e
                zh.m<com.apple.android.medialibrary.results.l> r0 = r0.f2016b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.Recommendation> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                C9.j$e r0 = (C9.j.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2015a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f2015a = r2
                zh.m<com.apple.android.medialibrary.results.l> r4 = r3.f2016b
                java.lang.Object r4 = p515z9.j.b(r4, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.String r3 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r4, r3)
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
                z9.e r3 = p515z9.e.SONGS
                com.apple.android.music.mediaapi.models.Recommendation r3 = C9.C1012e.a(r4, r3)
                return r3
        }
    }

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            C9.j r1 = new C9.j
            r0 = 2
            r1.<init>(r0, r3)
            r1.f2006b = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            C9.j r0 = (C9.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            r0 = 0
            r1 = 3
            r2 = 1
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r14.f2005a
            r5 = 0
            if (r4 == 0) goto L20
            if (r4 != r2) goto L18
            java.lang.Object r14 = r14.f2006b
            Nj.G r14 = (Nj.G) r14
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L15
            goto Lef
        L15:
            r15 = move-exception
            goto L10a
        L18:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L20:
            p020ai.r.b(r15)
            java.lang.Object r15 = r14.f2006b
            Nj.G r15 = (Nj.G) r15
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L116
            if (r4 == 0) goto L11d
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4     // Catch: java.lang.Exception -> L116
            boolean r6 = r4.r()     // Catch: java.lang.Exception -> L116
            if (r6 != r2) goto L11d
            N6.f r6 = C9.C1012e.b()     // Catch: java.lang.Exception -> L116
            zh.m r6 = r4.g(r6)     // Catch: java.lang.Exception -> L116
            N6.f r7 = C9.C1012e.c()     // Catch: java.lang.Exception -> L116
            r4.g(r7)     // Catch: java.lang.Exception -> L116
            com.apple.android.music.model.AudioCapability r7 = com.apple.android.music.model.AudioCapability.Undefined     // Catch: java.lang.Exception -> L116
            int r7 = r7.getValue()     // Catch: java.lang.Exception -> L116
            N6.a r7 = C9.C1012e.e(r7)     // Catch: java.lang.Exception -> L116
            zh.m r7 = r4.v(r7)     // Catch: java.lang.Exception -> L116
            com.apple.android.music.model.AudioCapability r8 = com.apple.android.music.model.AudioCapability.Lossless     // Catch: java.lang.Exception -> L116
            int r8 = r8.getValue()     // Catch: java.lang.Exception -> L116
            com.apple.android.music.model.AudioCapability r9 = com.apple.android.music.model.AudioCapability.HiResLossless     // Catch: java.lang.Exception -> L116
            int r9 = r9.getValue()     // Catch: java.lang.Exception -> L116
            r8 = r8 | r9
            N6.a r8 = C9.C1012e.e(r8)     // Catch: java.lang.Exception -> L116
            zh.m r8 = r4.v(r8)     // Catch: java.lang.Exception -> L116
            com.apple.android.music.model.AudioCapability r9 = com.apple.android.music.model.AudioCapability.DolbyAtmos     // Catch: java.lang.Exception -> L116
            int r9 = r9.getValue()     // Catch: java.lang.Exception -> L116
            N6.a r9 = C9.C1012e.e(r9)     // Catch: java.lang.Exception -> L116
            zh.m r9 = r4.v(r9)     // Catch: java.lang.Exception -> L116
            N6.i$a r10 = new N6.i$a     // Catch: java.lang.Exception -> L116
            r10.<init>()     // Catch: java.lang.Exception -> L116
            N6.g$a r11 = N6.g.a.Downloaded     // Catch: java.lang.Exception -> L116
            r10.f13178c = r11     // Catch: java.lang.Exception -> L116
            r10.f13181f = r2     // Catch: java.lang.Exception -> L116
            N6.g r10 = r10.a()     // Catch: java.lang.Exception -> L116
            zh.m r10 = r4.R(r10)     // Catch: java.lang.Exception -> L116
            N6.i$a r11 = new N6.i$a     // Catch: java.lang.Exception -> L116
            r11.<init>()     // Catch: java.lang.Exception -> L116
            N6.i$b r12 = N6.i.b.PERSONALIZED_PLAYLISTS     // Catch: java.lang.Exception -> L116
            r11.b(r12)     // Catch: java.lang.Exception -> L116
            N6.g$a r12 = N6.g.a.None     // Catch: java.lang.Exception -> L116
            r11.f13178c = r12     // Catch: java.lang.Exception -> L116
            r11.f13181f = r2     // Catch: java.lang.Exception -> L116
            N6.g r11 = r11.a()     // Catch: java.lang.Exception -> L116
            r4.R(r11)     // Catch: java.lang.Exception -> L116
            C9.j$a r4 = new C9.j$a     // Catch: java.lang.Throwable -> L108
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L108
            Nj.O r4 = Nj.C1699g.a(r15, r5, r5, r4, r1)     // Catch: java.lang.Throwable -> L108
            C9.j$b r7 = new C9.j$b     // Catch: java.lang.Throwable -> L108
            r7.<init>(r10, r5)     // Catch: java.lang.Throwable -> L108
            Nj.O r7 = Nj.C1699g.a(r15, r5, r5, r7, r1)     // Catch: java.lang.Throwable -> L108
            C9.j$c r10 = new C9.j$c     // Catch: java.lang.Throwable -> L108
            r10.<init>(r8, r5)     // Catch: java.lang.Throwable -> L108
            Nj.O r8 = Nj.C1699g.a(r15, r5, r5, r10, r1)     // Catch: java.lang.Throwable -> L108
            C9.j$d r10 = new C9.j$d     // Catch: java.lang.Throwable -> L108
            r10.<init>(r9, r5)     // Catch: java.lang.Throwable -> L108
            Nj.O r9 = Nj.C1699g.a(r15, r5, r5, r10, r1)     // Catch: java.lang.Throwable -> L108
            C9.j$e r10 = new C9.j$e     // Catch: java.lang.Throwable -> L108
            r10.<init>(r6, r5)     // Catch: java.lang.Throwable -> L108
            Nj.O r6 = Nj.C1699g.a(r15, r5, r5, r10, r1)     // Catch: java.lang.Throwable -> L108
            r10 = 5
            Nj.N[] r10 = new Nj.N[r10]     // Catch: java.lang.Throwable -> L108
            r10[r0] = r4     // Catch: java.lang.Throwable -> L108
            r10[r2] = r7     // Catch: java.lang.Throwable -> L108
            r4 = 2
            r10[r4] = r8     // Catch: java.lang.Throwable -> L108
            r10[r1] = r9     // Catch: java.lang.Throwable -> L108
            r1 = 4
            r10[r1] = r6     // Catch: java.lang.Throwable -> L108
            java.util.List r1 = p042bi.o.t(r10)     // Catch: java.lang.Throwable -> L108
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L108
            r14.f2006b = r15     // Catch: java.lang.Throwable -> L108
            r14.f2005a = r2     // Catch: java.lang.Throwable -> L108
            java.lang.Object r14 = G.b.d(r1, r14)     // Catch: java.lang.Throwable -> L108
            if (r14 != r3) goto Lec
            return r3
        Lec:
            r13 = r15
            r15 = r14
            r14 = r13
        Lef:
            java.util.List r15 = (java.util.List) r15     // Catch: java.lang.Throwable -> L15
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            java.util.Collection r15 = (java.util.Collection) r15     // Catch: java.lang.Throwable -> L15
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r0]     // Catch: java.lang.Throwable -> L15
            java.lang.Object[] r15 = r15.toArray(r0)     // Catch: java.lang.Throwable -> L15
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r15     // Catch: java.lang.Throwable -> L15
            r1.setData(r15)     // Catch: java.lang.Throwable -> L15
            return r1
        L104:
            r13 = r15
            r15 = r14
            r14 = r13
            goto L10a
        L108:
            r14 = move-exception
            goto L104
        L10a:
            ei.e r0 = r14.getCoroutineContext()     // Catch: java.lang.Exception -> L115
            Nj.C1727u0.i(r0)     // Catch: java.lang.Exception -> L115
            r15.toString()     // Catch: java.lang.Exception -> L115
            goto L11d
        L115:
            r15 = r14
        L116:
            ei.e r14 = r15.getCoroutineContext()
            Nj.C1727u0.i(r14)
        L11d:
            return r5
    }
}
