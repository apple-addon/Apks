package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3891e0 implements J4.A1.b.InterfaceC0072b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f46373d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.C3946m0 f46374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f46375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uj.C2505d f46376c;

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onGetChildren$1$1", f = "MediaSessionCallbacks.kt", l = {169}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super J4.C1468u<Uf.E<p509z3.C7059w>>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.BrowserMediaProvider f46378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f46379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ J4.A1.a f46380d;

        public a(com.apple.android.music.playback.BrowserMediaProvider r1, java.lang.String r2, J4.A1.a r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3891e0.a> r4) {
                r0 = this;
                r0.f46378b = r1
                r0.f46379c = r2
                r0.f46380d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.e0$a r3 = new com.apple.android.music.player.e0$a
                java.lang.String r0 = r2.f46379c
                J4.A1$a r1 = r2.f46380d
                com.apple.android.music.playback.BrowserMediaProvider r2 = r2.f46378b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super J4.C1468u<Uf.E<p509z3.C7059w>>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.e0$a r0 = (com.apple.android.music.player.C3891e0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f46377a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f46377a = r2
                com.apple.android.music.playback.BrowserMediaProvider r4 = r3.f46378b
                java.lang.String r1 = r3.f46379c
                java.lang.Object r4 = r4.provideMediaForParentId(r1, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                java.util.List r4 = (java.util.List) r4
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.List r4 = p042bi.v.M0(r4)
                J4.A1$a r3 = r3.f46380d
                J4.u r3 = J4.C1468u.d(r4, r3)
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onSearch$1", f = "MediaSessionCallbacks.kt", l = {283}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super J4.C1468u<java.lang.Void>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f46382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J4.A1.a f46383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ J4.A1.b f46384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ J4.C1452q2.e f46385e;

        public b(java.lang.String r1, J4.A1.a r2, J4.A1.b r3, J4.C1452q2.e r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3891e0.b> r5) {
                r0 = this;
                r0.f46382b = r1
                r0.f46383c = r2
                r0.f46384d = r3
                r0.f46385e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.e0$b r0 = new com.apple.android.music.player.e0$b
                J4.A1$b r3 = r6.f46384d
                J4.q2$e r4 = r6.f46385e
                java.lang.String r1 = r6.f46382b
                J4.A1$a r2 = r6.f46383c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super J4.C1468u<java.lang.Void>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.e0$b r0 = (com.apple.android.music.player.C3891e0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f46381a
                r2 = 1
                J4.A1$a r3 = r13.f46383c
                java.lang.String r4 = r13.f46382b
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                p020ai.r.b(r14)
                goto L4b
            L11:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L19:
                p020ai.r.b(r14)
                r14 = 0
                if (r3 == 0) goto L22
                android.os.Bundle r1 = r3.f7985a
                goto L23
            L22:
                r1 = r14
            L23:
                r13.f46381a = r2
                Ea.b r5 = Ea.b.f3295a
                r5.getClass()
                if (r1 == 0) goto L40
                Ea.b.l(r1)
                Ea.b$c$a r14 = Ea.b.c.Companion
                java.lang.String r6 = Ea.b.j(r1)
                if (r6 != 0) goto L39
                java.lang.String r6 = ""
            L39:
                r14.getClass()
                java.lang.String r14 = Ea.b.c.a.a(r6)
            L40:
                java.lang.String r1 = Ea.b.g(r4, r14, r1)
                java.lang.Object r14 = r5.m(r1, r14, r2, r13)
                if (r14 != r0) goto L4b
                return r0
            L4b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
                r0 = 0
                if (r14 == 0) goto L58
                com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r14.getData()
                if (r14 == 0) goto L58
                int r14 = r14.length
                goto L59
            L58:
                r14 = r0
            L59:
                J4.A1$b r1 = r13.f46384d
                J4.G2 r5 = r1.f8937a
                java.lang.String r5 = r5.f8085i
                boolean r5 = android.text.TextUtils.isEmpty(r4)
                r5 = r5 ^ r2
                F3.m.n(r5)
                if (r14 < 0) goto L6a
                goto L6b
            L6a:
                r2 = r0
            L6b:
                F3.m.n(r2)
                J4.G2 r0 = r1.f8937a
                J4.b2 r0 = (J4.C1377b2) r0
                J4.q2$e r13 = r13.f46385e
                r13.getClass()
                boolean r1 = r0.f8073A
                if (r1 == 0) goto L88
                boolean r1 = r0.o(r13)
                if (r1 == 0) goto L88
                J4.q2$e r13 = r0.k()
                if (r13 != 0) goto L88
                goto L90
            L88:
                J4.T1 r1 = new J4.T1
                r1.<init>(r4, r14, r3)
                r0.f(r13, r1)
            L90:
                J4.u r5 = new J4.u
                long r7 = android.os.SystemClock.elapsedRealtime()
                r9 = 0
                r10 = 0
                r6 = 0
                r11 = 0
                r12 = 1
                r5.<init>(r6, r7, r9, r10, r11, r12)
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1", f = "MediaSessionCallbacks.kt", l = {465, 472}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary f46387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M6.d f46388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.BaseContentItem f46389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.C3891e0 f46390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ J4.C1452q2 f46391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f46392g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.f f46393h;

        /* JADX INFO: renamed from: com.apple.android.music.player.e0$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1$1", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.player.C3891e0 f46394a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ J4.C1452q2 f46395b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.Integer f46396c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.f f46397d;

            public a(com.apple.android.music.player.C3891e0 r1, J4.C1452q2 r2, java.lang.Integer r3, com.apple.android.medialibrary.library.MediaLibrary.f r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3891e0.d.a> r5) {
                    r0 = this;
                    r0.f46394a = r1
                    r0.f46395b = r2
                    r0.f46396c = r3
                    r0.f46397d = r4
                    r1 = 2
                    r0.<init>(r1, r5)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                    r6 = this;
                    com.apple.android.music.player.e0$d$a r0 = new com.apple.android.music.player.e0$d$a
                    java.lang.Integer r3 = r6.f46396c
                    com.apple.android.medialibrary.library.MediaLibrary$f r4 = r6.f46397d
                    com.apple.android.music.player.e0 r1 = r6.f46394a
                    J4.q2 r2 = r6.f46395b
                    r5 = r8
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.player.e0$d$a r0 = (com.apple.android.music.player.C3891e0.d.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r4)
                    com.apple.android.music.collection.mediaapi.fragment.m0 r4 = new com.apple.android.music.collection.mediaapi.fragment.m0
                    com.apple.android.medialibrary.library.MediaLibrary$f r0 = r3.f46397d
                    r1 = 2
                    r4.<init>(r0, r1)
                    com.apple.android.music.player.e0 r1 = r3.f46394a
                    J4.q2 r2 = r3.f46395b
                    r1.t(r2, r4)
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    java.lang.String r1 = "toggleCurrentItemFavoriteState() Success: old="
                    r4.<init>(r1)
                    java.lang.Integer r3 = r3.f46396c
                    r4.append(r3)
                    java.lang.String r3 = " new="
                    r4.append(r3)
                    r4.append(r0)
                    java.lang.String r3 = r4.toString()
                    java.lang.String r4 = "e0"
                    int r3 = android.util.Log.d(r4, r3)
                    java.lang.Integer r4 = new java.lang.Integer
                    r4.<init>(r3)
                    return r4
            }
        }

        public d(com.apple.android.medialibrary.library.MediaLibrary r1, M6.d r2, com.apple.android.music.model.PlaybackItem r3, com.apple.android.music.player.C3891e0 r4, J4.C1452q2 r5, java.lang.Integer r6, com.apple.android.medialibrary.library.MediaLibrary.f r7, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3891e0.d> r8) {
                r0 = this;
                r0.f46387b = r1
                r0.f46388c = r2
                com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
                r0.f46389d = r3
                r0.f46390e = r4
                r0.f46391f = r5
                r0.f46392g = r6
                r0.f46393h = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.android.music.player.e0$d r0 = new com.apple.android.music.player.e0$d
                com.apple.android.medialibrary.library.MediaLibrary$f r7 = r9.f46393h
                com.apple.android.medialibrary.library.MediaLibrary r1 = r9.f46387b
                M6.d r2 = r9.f46388c
                com.apple.android.music.model.BaseContentItem r3 = r9.f46389d
                com.apple.android.music.player.e0 r4 = r9.f46390e
                J4.q2 r5 = r9.f46391f
                java.lang.Integer r6 = r9.f46392g
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.e0$d r0 = (com.apple.android.music.player.C3891e0.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f46386a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L5b
                goto L55
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L5b
                goto L3a
            L1c:
                p020ai.r.b(r10)
                com.apple.android.medialibrary.library.MediaLibrary r10 = r9.f46387b     // Catch: java.lang.Exception -> L5b
                M6.d r1 = r9.f46388c     // Catch: java.lang.Exception -> L5b
                java.util.List r1 = java.util.Collections.singletonList(r1)     // Catch: java.lang.Exception -> L5b
                com.apple.android.music.model.BaseContentItem r4 = r9.f46389d     // Catch: java.lang.Exception -> L5b
                java.util.List r4 = Bd.c.l(r4)     // Catch: java.lang.Exception -> L5b
                zh.m r10 = r10.b(r1, r4)     // Catch: java.lang.Exception -> L5b
                r9.f46386a = r3     // Catch: java.lang.Exception -> L5b
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)     // Catch: java.lang.Exception -> L5b
                if (r10 != r0) goto L3a
                goto L54
            L3a:
                com.apple.android.music.player.e0 r4 = r9.f46390e     // Catch: java.lang.Exception -> L5b
                com.apple.android.music.player.m0 r10 = r4.f46374a     // Catch: java.lang.Exception -> L5b
                Oj.d r10 = r10.f47007y     // Catch: java.lang.Exception -> L5b
                com.apple.android.music.player.e0$d$a r3 = new com.apple.android.music.player.e0$d$a     // Catch: java.lang.Exception -> L5b
                J4.q2 r5 = r9.f46391f     // Catch: java.lang.Exception -> L5b
                java.lang.Integer r6 = r9.f46392g     // Catch: java.lang.Exception -> L5b
                com.apple.android.medialibrary.library.MediaLibrary$f r7 = r9.f46393h     // Catch: java.lang.Exception -> L5b
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L5b
                r9.f46386a = r2     // Catch: java.lang.Exception -> L5b
                java.lang.Object r10 = Nj.C1699g.f(r10, r3, r9)     // Catch: java.lang.Exception -> L5b
                if (r10 != r0) goto L55
            L54:
                return r0
            L55:
                java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Exception -> L5b
                r10.intValue()     // Catch: java.lang.Exception -> L5b
                goto L60
            L5b:
                r0 = move-exception
                r9 = r0
                r9.getMessage()
            L60:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public C3891e0(com.apple.android.music.player.C3946m0 r4) {
            r3 = this;
            java.lang.String r0 = "sessionManager"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f46374a = r4
            Sa.h r4 = new Sa.h
            r0 = 3
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.f46375b = r4
            Nj.L0 r4 = Gj.p.c()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            r0.getClass()
            Xj.j r0 = Xj.j.f26494b
            java.lang.String r1 = "MediaSessionCallback"
            r2 = 1
            Nj.C r0 = r0.v0(r2, r1)
            ei.e r4 = ei.e.a.C0675a.c(r4, r0)
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.player.e0$c r1 = new com.apple.android.music.player.e0$c
            r1.<init>(r0)
            ei.e r4 = r4.plus(r1)
            Uj.d r4 = Nj.H.a(r4)
            r3.f46376c = r4
            return
    }

    @Override // J4.C1452q2.b
    public final Zf.o a(J4.C1452q2 r23, J4.C1452q2.e r24, J4.r4 r25, android.os.Bundle r26) {
            r22 = this;
            r5 = r22
            r1 = r23
            r0 = r26
            java.lang.String r2 = "session"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "controller"
            r3 = r24
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "args"
            kotlin.jvm.internal.l.g(r0, r2)
            J4.G2 r2 = r1.f8937a
            java.lang.String r2 = r2.f8085i
            r2 = r25
            java.lang.String r4 = r2.f8990b
            int r6 = r4.hashCode()
            r7 = 3
            r8 = 0
            java.lang.String r9 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID"
            Uj.d r10 = r5.f46376c
            java.lang.String r11 = "getItem(...)"
            r12 = 2
            r13 = 1
            r14 = 0
            com.apple.android.music.player.m0 r15 = r5.f46374a
            switch(r6) {
                case -1877272885: goto L379;
                case -1595476124: goto L363;
                case -1387471149: goto L34d;
                case -1344481529: goto L32d;
                case -1276639986: goto L2c5;
                case -1148627285: goto L2ae;
                case -1127877654: goto L297;
                case -727696958: goto L274;
                case -575279702: goto L247;
                case -372810689: goto L230;
                case 26032451: goto L201;
                case 155660911: goto L1ec;
                case 251411855: goto L1d5;
                case 600701395: goto L165;
                case 725069091: goto L11b;
                case 819747723: goto Lfc;
                case 854939235: goto Lda;
                case 1230623903: goto L88;
                case 1534614058: goto L77;
                case 1666218807: goto L57;
                case 2124650345: goto L35;
                default: goto L33;
            }
        L33:
            goto L39b
        L35:
            java.lang.String r6 = "com.apple.android.music.playback.action.REPEAT"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L3f
            goto L39b
        L3f:
            z3.F r4 = r1.c()
            z3.F r6 = r1.c()
            int r6 = r6.getRepeatMode()
            if (r6 == 0) goto L51
            if (r6 == r13) goto L52
            r12 = r14
            goto L52
        L51:
            r12 = r13
        L52:
            r4.setRepeatMode(r12)
            goto L39b
        L57:
            java.lang.String r6 = "com.apple.android.music.playback.command.COMMAND_LYRICS_DISPLAYED"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L61
            goto L39b
        L61:
            java.lang.String r4 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_LYRICS_DISPLAYED"
            boolean r4 = r0.getBoolean(r4, r14)
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r15.f46992h
            boolean r7 = r6 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r7 == 0) goto L70
            r8 = r6
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r8 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r8
        L70:
            if (r8 == 0) goto L39b
            r8.setLyricsDisplayed(r4)
            goto L39b
        L77:
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_CLEAR_QUEUE_SECTION"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L81
            goto L39b
        L81:
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r15.f46992h
            r4.clearQueueSection()
            goto L39b
        L88:
            java.lang.String r6 = "com.apple.android.music.playback.action.CREATE_STATION"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L92
            goto L39b
        L92:
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r15.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r4 = r4.getCurrentItem()
            if (r4 != 0) goto L9c
            goto L39b
        L9c:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.getItem()
            kotlin.jvm.internal.l.f(r4, r11)
            java.lang.String r4 = r4.getSubscriptionStoreId()
            if (r4 != 0) goto Lab
            goto L39b
        Lab:
            z3.F r4 = r1.c()
            z3.y r4 = r4.i0()
            java.lang.String r6 = "getMediaMetadata(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            com.apple.android.music.model.PlaybackItem r4 = com.apple.android.music.player.P.b(r4)
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r6 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
            r6.<init>()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r4 = r6.sourceItem(r4)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r4 = r4.continuePlayback(r13)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r4 = r4.build()
            java.lang.String r6 = "build(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r15.f46992h
            r7 = 7
            r6.prepare(r4, r7, r13)
            goto L39b
        Lda:
            java.lang.String r6 = "com.apple.android.music.playback.command.SET_TEXT_TRACK"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto Le4
            goto L39b
        Le4:
            java.lang.Class<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r4 = com.apple.android.music.playback.model.MediaPlayerTrackInfo.class
            java.lang.ClassLoader r4 = r4.getClassLoader()
            r0.setClassLoader(r4)
            java.lang.String r4 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_SET_TEXT_TRACK"
            android.os.Parcelable r4 = r0.getParcelable(r4)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r4 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r4
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r15.f46992h
            r6.setTimedTextTrackSelection(r4)
            goto L39b
        Lfc:
            java.lang.String r6 = "com.apple.android.music.playback.command.COMMAND_SET_RADIO_LIKE_STATE"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L106
            goto L39b
        L106:
            java.lang.String r4 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_RADIO_LIKE_STATE"
            int r4 = r0.getInt(r4, r14)
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r15.f46992h
            r6.setRadioLikeState(r4)
            com.apple.android.music.player.Z r6 = new com.apple.android.music.player.Z
            r6.<init>(r4)
            r5.t(r1, r6)
            goto L39b
        L11b:
            java.lang.String r6 = "com.apple.android.music.playback.action.ADD_TO_LIBRARY"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L125
            goto L39b
        L125:
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r15.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getCurrentItem()
            if (r0 != 0) goto L12e
            goto L160
        L12e:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            kotlin.jvm.internal.l.f(r4, r11)
            java.lang.String r0 = r4.getSubscriptionStoreId()
            if (r0 != 0) goto L13c
            goto L160
        L13c:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L143
            goto L160
        L143:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r2 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
            java.lang.String r6 = r4.getSubscriptionStoreId()
            if (r6 == 0) goto L160
            long r11 = java.lang.Long.parseLong(r6)
            M6.d r6 = new M6.d
            r6.<init>(r0, r2, r11)
            com.apple.android.music.player.a0 r0 = new com.apple.android.music.player.a0
            r2 = r6
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Nj.C1699g.c(r10, r8, r8, r0, r7)
        L160:
            Zf.o r0 = F9.i.e(r14)
            return r0
        L165:
            java.lang.String r1 = "com.apple.android.music.playback.action.REMOVE_FROM_LIBRARY"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L171
            r5 = r22
            goto L39b
        L171:
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r15.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getCurrentItem()
            if (r0 != 0) goto L17a
            goto L1d0
        L17a:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            kotlin.jvm.internal.l.f(r4, r11)
            long r0 = r4.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18e
            r4.getSubscriptionStoreId()
        L18e:
            r0 = r2
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L196
            goto L1d0
        L196:
            long r5 = r4.getPersistentId()
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L1a1
            M6.d$b r0 = M6.d.b.ID_TYPE_PID
            goto L1a3
        L1a1:
            M6.d$b r0 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
        L1a3:
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            if (r0 != r1) goto L1ac
            long r1 = r4.getPersistentId()
            goto L1bb
        L1ac:
            java.lang.String r1 = r4.getSubscriptionStoreId()
            if (r1 == 0) goto L1b7
            long r1 = java.lang.Long.parseLong(r1)
            goto L1bb
        L1b7:
            long r1 = r4.getPersistentId()
        L1bb:
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d r6 = new M6.d
            r6.<init>(r5, r0, r1)
            com.apple.android.music.player.h0 r0 = new com.apple.android.music.player.h0
            r2 = r6
            r6 = 0
            r5 = r22
            r1 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Nj.C1699g.c(r10, r8, r8, r0, r7)
        L1d0:
            Zf.o r0 = F9.i.e(r14)
            return r0
        L1d5:
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L1df
            goto L39b
        L1df:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r15.f46992h
            java.lang.String r4 = "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED"
            int r4 = r0.getInt(r4)
            r1.setCrossFadeDuration(r4)
            goto L39b
        L1ec:
            java.lang.String r1 = "com.apple.android.music.playback.command.REMOVE_QUEUE_ITEM"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L1f6
            goto L39b
        L1f6:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r15.f46992h
            long r6 = r0.getLong(r9)
            r1.removeQueueItemWithId(r6)
            goto L39b
        L201:
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L20b
            goto L39b
        L20b:
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE"
            boolean r1 = r0.getBoolean(r1, r14)
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r15.f46992h
            boolean r6 = r4 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r6 == 0) goto L21a
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r4
            goto L21b
        L21a:
            r4 = r8
        L21b:
            if (r4 == 0) goto L39b
            if (r1 == 0) goto L224
            r4.restoreState(r14, r14)
            goto L39b
        L224:
            com.apple.android.music.player.n0 r1 = new com.apple.android.music.player.n0
            r1.<init>(r15, r14, r8)
            Uj.d r4 = r15.f47006x
            Nj.C1699g.c(r4, r8, r8, r1, r7)
            goto L39b
        L230:
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L23a
            goto L39b
        L23a:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r15.f46992h
            java.lang.String r4 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE"
            int r4 = r0.getInt(r4)
            r1.setVocalAttenuationMode(r4)
            goto L39b
        L247:
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L251
            goto L39b
        L251:
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED"
            boolean r1 = r0.getBoolean(r1, r14)
            if (r1 == 0) goto L25b
            r1 = r12
            goto L25c
        L25b:
            r1 = r13
        L25c:
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r15.f46992h
            if (r1 != r12) goto L261
            goto L262
        L261:
            r13 = r14
        L262:
            r4.setContinuousPlaybackState(r13)
            r15.g()
            com.apple.android.music.player.d0 r4 = new com.apple.android.music.player.d0
            r4.<init>(r1, r5, r8)
            Uj.d r1 = r15.f47008z
            Nj.C1699g.c(r1, r8, r8, r4, r7)
            goto L39b
        L274:
            java.lang.String r1 = "com.apple.android.music.playback.command.MOVE_QUEUE_ITEM"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L27e
            goto L39b
        L27e:
            long r17 = r0.getLong(r9)
            java.lang.String r1 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID_TARGET"
            long r19 = r0.getLong(r1)
            java.lang.String r1 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE"
            int r21 = r0.getInt(r1)
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r15.f46992h
            r16 = r1
            r16.moveQueueItemWithId(r17, r19, r21)
            goto L39b
        L297:
            java.lang.String r1 = "com.apple.android.music.playback.action.FAVORITE"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L2a1
            goto L39b
        L2a1:
            r22.s(r23)
            J4.v4 r0 = new J4.v4
            r0.<init>(r14)
            Zf.o r0 = Zf.m.j1(r0)
            return r0
        L2ae:
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L2b8
            goto L39b
        L2b8:
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON_ARGUMENT1"
            int r1 = r0.getInt(r1, r14)
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r15.f46992h
            r4.setPauseReason(r1)
            goto L39b
        L2c5:
            java.lang.String r1 = "com.apple.android.music.playback.action.PLAY_PROVIDER"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L2cf
            goto L39b
        L2cf:
            java.lang.String r1 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            android.os.Parcelable r1 = r0.getParcelable(r1)
            r18 = r1
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r18 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r18
            java.lang.String r1 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            int r20 = r0.getInt(r1, r13)
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ARGUMENT_START_PLAYBACK_POSITION"
            r4 = -1
            int r19 = r0.getInt(r1, r4)
            java.lang.String r1 = "com.apple.android.music.playback.action.ARGUMENT_FORCE_PLAY_LOCALLY"
            boolean r1 = r0.getBoolean(r1, r14)
            if (r18 == 0) goto L2f1
            r18.getId()
        L2f1:
            if (r1 == 0) goto L314
            r15.getClass()
            com.apple.android.music.player.n0 r1 = new com.apple.android.music.player.n0
            r1.<init>(r15, r13, r8)
            Uj.d r4 = r15.f47006x
            Nj.C1699g.c(r4, r8, r8, r1, r7)
            r17 = r15
            com.apple.android.music.player.t0 r15 = new com.apple.android.music.player.t0
            r21 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            r1 = r17
            Uj.d r1 = r1.f47008z
            Nj.C1699g.c(r1, r8, r8, r15, r7)
            goto L39b
        L314:
            r1 = r15
            r6 = r18
            r8 = r19
            r7 = r20
            if (r6 == 0) goto L39b
            if (r8 == r4) goto L326
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            r1.prepare(r6, r7, r13, r8)
            goto L39b
        L326:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            r1.prepare(r6, r7, r13)
            goto L39b
        L32d:
            r1 = r15
            java.lang.String r6 = "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L337
            goto L39b
        L337:
            java.lang.String r4 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            android.os.Parcelable r4 = r0.getParcelable(r4)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r4
            java.lang.String r6 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            int r6 = r0.getInt(r6)
            if (r4 == 0) goto L39b
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            r1.addQueueItems(r4, r6)
            goto L39b
        L34d:
            r1 = r15
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L357
            goto L39b
        L357:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            java.lang.String r4 = "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE_ARG"
            int r4 = r0.getInt(r4, r14)
            r1.setCrossFadeState(r4)
            goto L39b
        L363:
            r1 = r15
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L36d
            goto L39b
        L36d:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            java.lang.String r4 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL"
            float r4 = r0.getFloat(r4)
            r1.setVocalAttenuationLevel(r4)
            goto L39b
        L379:
            java.lang.String r1 = "com.apple.android.music.playback.action.SHUFFLE"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L382
            goto L39b
        L382:
            z3.F r1 = r23.c()
            boolean r1 = r1.getShuffleModeEnabled()
            if (r1 != 0) goto L394
            z3.F r1 = r23.c()
            r1.setShuffleModeEnabled(r13)
            goto L39b
        L394:
            z3.F r1 = r23.c()
            r1.setShuffleModeEnabled(r14)
        L39b:
            Zf.o r0 = super.a(r23, r24, r25, r26)
            return r0
    }

    @Override // J4.C1452q2.b
    public final Zf.o.a b(J4.C1452q2 r2, J4.C1452q2.e r3) {
            r1 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r3, r0)
            J4.G2 r0 = r2.f8937a
            java.lang.String r0 = r0.f8085i
            Zf.o$a r1 = super.b(r2, r3)
            return r1
    }

    @Override // J4.C1452q2.b
    public final Zf.q c(J4.C1452q2 r4, J4.C1452q2.e r5, Uf.l0 r6) {
            r3 = this;
            java.lang.String r0 = "mediaSession"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r6, r0)
            J4.G2 r0 = r4.f8937a
            java.lang.String r0 = r0.f8085i
            java.lang.Object r0 = p042bi.v.d0(r6)
            z3.w r0 = (p509z3.C7059w) r0
            if (r0 == 0) goto L5b
            z3.w$h r0 = r0.f86994f
            if (r0 != 0) goto L20
            goto L5b
        L20:
            android.net.Uri r1 = r0.f87094a
            if (r1 == 0) goto L2f
            r1.toString()
            com.apple.android.music.player.b0 r2 = new com.apple.android.music.player.b0
            r2.<init>(r3, r1)
            Ea.b.i(r1, r2)
        L2f:
            java.lang.String r0 = r0.f87095b
            if (r0 == 0) goto L56
            boolean r1 = Gj.A.Q(r0)
            if (r1 == 0) goto L3a
            goto L56
        L3a:
            java.lang.Object r4 = p042bi.v.b0(r6)
            z3.w r4 = (p509z3.C7059w) r4
            z3.w$h r4 = r4.f86994f
            android.os.Bundle r4 = r4.f87096c
            com.apple.android.music.player.c0 r5 = new com.apple.android.music.player.c0
            r6 = 0
            r5.<init>(r0, r4, r3, r6)
            r4 = 3
            Uj.d r3 = r3.f46376c
            Nj.O r3 = Nj.C1699g.a(r3, r6, r6, r5, r4)
            Tj.b r3 = p378s7.x.b(r3)
            return r3
        L56:
            Zf.q r3 = super.c(r4, r5, r6)
            return r3
        L5b:
            Zf.q r3 = super.c(r4, r5, r6)
            return r3
    }

    @Override // J4.C1452q2.b
    public final Zf.o d(J4.C1452q2 r2, J4.C1452q2.e r3, java.lang.String r4, p509z3.G r5) {
            r1 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mediaId"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "rating"
            kotlin.jvm.internal.l.g(r5, r0)
            J4.G2 r0 = r2.f8937a
            java.lang.String r0 = r0.f8085i
            z3.F r0 = r2.c()
            z3.w r0 = r0.c()
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.f86989a
            goto L26
        L25:
            r0 = 0
        L26:
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 == 0) goto L2f
            r1.s(r2)
        L2f:
            Zf.o r1 = super.d(r2, r3, r4, r5)
            return r1
    }

    @Override // J4.C1452q2.b
    public final Zf.o e(J4.C1452q2 r2, J4.C1452q2.e r3, p509z3.G r4) {
            r1 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "rating"
            kotlin.jvm.internal.l.g(r4, r0)
            J4.G2 r0 = r2.f8937a
            java.lang.String r0 = r0.f8085i
            r1.s(r2)
            Zf.o r1 = super.e(r2, r3, r4)
            return r1
    }

    @Override // J4.C1452q2.b
    public final J4.C1452q2.c f(J4.C1452q2 r6, J4.C1452q2.e r7) {
            r5 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r7, r0)
            J4.G2 r0 = r6.f8937a
            r0.getClass()
            K4.B$b r1 = r7.f8957a
            K4.B$c r1 = r1.f10503a
            java.lang.String r1 = r1.f10504a
            java.lang.String r2 = "com.google.android.projection.gearhead"
            boolean r1 = r1.equals(r2)
            boolean r7 = r0.o(r7)
            com.apple.android.music.player.m0 r5 = r5.f46374a
            z3.F$a r0 = r5.d()
            java.util.ArrayList r2 = r5.c()
            r3 = 0
            J4.s4 r4 = r5.f47005v
            if (r1 == 0) goto L3f
            J4.s4 r5 = J4.C1452q2.c.f8950e
            boolean r5 = r6 instanceof J4.A1.b
            r4.getClass()
            Uf.E r5 = Uf.E.y(r2)
            J4.q2$c r6 = new J4.q2$c
            r6.<init>(r4, r0, r3, r5)
            return r6
        L3f:
            if (r7 == 0) goto L63
            z3.F$a r7 = J4.C1452q2.c.f8952g
            boolean r6 = r6 instanceof J4.A1.b
            if (r6 == 0) goto L4a
            J4.s4 r6 = J4.C1452q2.c.f8951f
            goto L4c
        L4a:
            J4.s4 r6 = J4.C1452q2.c.f8950e
        L4c:
            boolean r5 = r5.f()
            if (r5 != 0) goto L5a
            r4.getClass()
            Uf.E r5 = Uf.E.y(r2)
            goto L5d
        L5a:
            r4 = r6
            r0 = r7
            r5 = r3
        L5d:
            J4.q2$c r6 = new J4.q2$c
            r6.<init>(r4, r0, r3, r5)
            return r6
        L63:
            J4.s4 r7 = J4.C1452q2.c.f8950e
            boolean r6 = r6 instanceof J4.A1.b
            J4.s4 r5 = r5.w
            r5.getClass()
            J4.q2$c r6 = new J4.q2$c
            r6.<init>(r5, r0, r3, r3)
            return r6
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.v g(J4.A1.a r2, J4.A1.b r3, J4.C1452q2.e r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "parentId"
            kotlin.jvm.internal.l.g(r5, r0)
            J4.G2 r0 = r3.f8937a
            java.lang.String r0 = r0.f8085i
            Zf.v r1 = super.g(r2, r3, r4, r5)
            return r1
    }

    @Override // J4.C1452q2.b
    public final Zf.q h(J4.C1452q2 r10, J4.C1452q2.e r11, Uf.l0 r12, int r13, long r14) {
            r9 = this;
            java.lang.String r0 = "mediaSession"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r12, r0)
            J4.G2 r0 = r10.f8937a
            java.lang.String r0 = r0.f8085i
            java.lang.Object r0 = p042bi.v.d0(r12)
            r3 = r0
            z3.w r3 = (p509z3.C7059w) r3
            if (r3 == 0) goto L4d
            java.lang.String r0 = r3.f86989a
            java.lang.String r1 = "mediaId"
            kotlin.jvm.internal.l.f(r0, r1)
            int r0 = r0.length()
            if (r0 <= 0) goto L4d
            z3.y r10 = r3.f86992d
            android.os.Bundle r10 = r10.f87167J
            r11 = 1
            if (r10 == 0) goto L36
            java.lang.String r12 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            int r11 = r10.getInt(r12, r11)
        L36:
            r4 = r11
            com.apple.android.music.player.g0 r1 = new com.apple.android.music.player.g0
            r8 = 0
            r2 = r9
            r5 = r13
            r6 = r14
            r1.<init>(r2, r3, r4, r5, r6, r8)
            r10 = 3
            Uj.d r9 = r9.f46376c
            r11 = 0
            Nj.O r9 = Nj.C1699g.a(r9, r11, r11, r1, r10)
            Tj.b r9 = p378s7.x.b(r9)
            return r9
        L4d:
            Zf.q r9 = super.h(r10, r11, r12, r13, r14)
            return r9
    }

    @Override // J4.C1452q2.b
    public final void i(J4.C1452q2 r1, J4.C1452q2.e r2, android.content.Intent r3) {
            r0 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r3, r0)
            J4.G2 r0 = r1.f8937a
            java.lang.String r0 = r0.f8085i
            r3.toString()
            return
    }

    @Override // J4.C1452q2.b
    public final void j(J4.C1452q2 r1, J4.C1452q2.e r2) {
            r0 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            J4.G2 r0 = r1.f8937a
            java.lang.String r0 = r0.f8085i
            return
    }

    @Override // J4.C1452q2.b
    public final void k(J4.C1452q2 r1, J4.C1452q2.e r2, z3.F.a r3) {
            r0 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "controllerInfo"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerCommands"
            kotlin.jvm.internal.l.g(r3, r0)
            J4.G2 r0 = r1.f8937a
            java.lang.String r0 = r0.f8085i
            return
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.q l(J4.A1.b r7, J4.C1452q2.e r8, java.lang.String r9, int r10, J4.A1.a r11) {
            r6 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r8 = "query"
            kotlin.jvm.internal.l.g(r9, r8)
            J4.G2 r8 = r7.f8937a
            java.lang.String r8 = r8.f8085i
            com.apple.android.music.player.f0 r0 = new com.apple.android.music.player.f0
            r5 = 0
            r3 = r7
            r1 = r9
            r4 = r10
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r7 = 3
            Uj.d r6 = r6.f46376c
            r8 = 0
            Nj.O r6 = Nj.C1699g.a(r6, r8, r8, r0, r7)
            Tj.b r6 = p378s7.x.b(r6)
            return r6
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.o m(J4.A1.b r17, J4.C1452q2.e r18, J4.A1.a r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.String r4 = "session"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "browser"
            kotlin.jvm.internal.l.g(r2, r4)
            J4.G2 r1 = r1.f8937a
            java.lang.String r4 = r1.f8085i
            K4.B$b r4 = r2.f8957a
            K4.B$c r5 = r4.f10503a
            java.lang.String r6 = r5.f10504a
            int r5 = r5.f10506c
            android.os.Bundle r5 = new android.os.Bundle
            android.os.Bundle r2 = r2.f8961e
            r5.<init>(r2)
            r5.toString()
            java.util.Objects.toString(r3)
            com.apple.android.music.player.m0 r2 = r0.f46374a
            com.apple.android.music.utils.u0 r5 = r2.f46987c
            K4.B$c r6 = r4.f10503a
            java.lang.String r6 = r6.f10504a
            java.lang.String r7 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            K4.B$c r8 = r4.f10503a
            int r8 = r8.f10506c
            r5.getClass()
            java.util.LinkedHashMap r9 = r5.f51443d
            java.lang.Object r10 = r9.get(r6)
            kotlin.Pair r10 = (kotlin.Pair) r10
            r11 = 0
            if (r10 != 0) goto L55
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r10.<init>(r12, r13)
        L55:
            java.lang.Object r12 = r10.component1()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.Object r10 = r10.component2()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r12 != r8) goto L6d
            goto Lec
        L6d:
            com.apple.android.music.utils.u0$a r10 = r5.a(r6)
            if (r10 == 0) goto L1f9
            int r12 = r10.f51446c
            if (r12 != r8) goto L1f1
            java.util.LinkedHashMap r12 = r5.f51441b
            java.lang.Object r12 = r12.get(r6)
            com.apple.android.music.utils.u0$b r12 = (com.apple.android.music.utils.C4177u0.b) r12
            java.lang.String r14 = r10.f51447d
            if (r12 == 0) goto La8
            java.util.Set<com.apple.android.music.utils.u0$c> r12 = r12.f51451c
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L8b:
            boolean r15 = r12.hasNext()
            if (r15 == 0) goto La0
            java.lang.Object r15 = r12.next()
            com.apple.android.music.utils.u0$c r15 = (com.apple.android.music.utils.C4177u0.c) r15
            java.lang.String r13 = r15.f51452a
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto L8b
            goto La9
        La0:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Collection contains no element matching the predicate."
            r0.<init>(r1)
            throw r0
        La8:
            r15 = 0
        La9:
            if (r15 == 0) goto Lad
            r12 = 1
            goto Lae
        Lad:
            r12 = r11
        Lae:
            int r13 = android.os.Process.myUid()
            if (r8 != r13) goto Lb6
        Lb4:
            r10 = 1
            goto Ldc
        Lb6:
            if (r12 == 0) goto Lb9
            goto Lb4
        Lb9:
            r12 = 1000(0x3e8, float:1.401E-42)
            if (r8 != r12) goto Lbe
            goto Lb4
        Lbe:
            java.lang.String r5 = r5.f51442c
            boolean r5 = kotlin.jvm.internal.l.c(r14, r5)
            if (r5 == 0) goto Lc7
            goto Lb4
        Lc7:
            java.util.Set<java.lang.String> r5 = r10.f51448e
            java.lang.String r10 = "android.permission.MEDIA_CONTENT_CONTROL"
            boolean r10 = r5.contains(r10)
            if (r10 == 0) goto Ld2
            goto Lb4
        Ld2:
            java.lang.String r10 = "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"
            boolean r5 = r5.contains(r10)
            if (r5 == 0) goto Ldb
            goto Lb4
        Ldb:
            r10 = r11
        Ldc:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r10)
            r5.<init>(r8, r12)
            r9.put(r6, r5)
        Lec:
            if (r10 != 0) goto Lfc
            K4.B$c r0 = r4.f10503a
            java.lang.String r0 = r0.f10504a
            r0 = -4
            J4.u r0 = J4.C1468u.b(r0)
            Zf.o r0 = Zf.m.j1(r0)
            return r0
        Lfc:
            r1.getClass()
            K4.B$c r1 = r4.f10503a
            java.lang.String r1 = r1.f10504a
            java.lang.String r5 = "com.google.android.projection.gearhead"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L172
            K4.B$c r0 = r4.f10503a
            java.lang.String r0 = r0.f10504a
            z3.y$a r0 = new z3.y$a
            r0.<init>()
            if (r3 != 0) goto L11e
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            J4.A1$a r2 = new J4.A1$a
            r2.<init>(r1, r11, r11, r11)
            goto L11f
        L11e:
            r2 = r3
        L11f:
            android.os.Bundle r1 = r2.f7985a
            java.lang.String r3 = "android.media.browse.SEARCH_SUPPORTED"
            r1.putBoolean(r3, r11)
            java.lang.String r3 = "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"
            r4 = 2
            r1.putInt(r3, r4)
            java.lang.String r3 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r4 = 1
            r1.putInt(r3, r4)
            r0.f87201I = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.f87220s = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.f87219r = r1
            z3.w$c$a r1 = new z3.w$c$a
            r1.<init>()
            Uf.m0 r3 = Uf.m0.f22823g
            Uf.E$b r3 = Uf.E.f22670b
            Uf.l0 r3 = Uf.l0.f22820e
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            Uf.l0 r3 = Uf.l0.f22820e
            z3.w$f$a r3 = new z3.w$f$a
            r3.<init>()
            z3.w$h r10 = p509z3.C7059w.h.f87090d
            z3.y r9 = new z3.y
            r9.<init>(r0)
            z3.w r4 = new z3.w
            z3.w$d r6 = new z3.w$d
            r6.<init>(r1)
            z3.w$f r8 = new z3.w$f
            r8.<init>(r3)
            java.lang.String r5 = "__AUTO_ROOT__"
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            J4.u r0 = J4.C1468u.c(r4, r2)
            Zf.o r0 = Zf.m.j1(r0)
            return r0
        L172:
            K4.B$c r1 = r4.f10503a
            java.lang.String r1 = r1.f10504a
            kotlin.jvm.internal.l.f(r1, r7)
            K4.B$c r4 = r4.f10503a
            int r4 = r4.f10506c
            com.apple.android.music.utils.u0 r2 = r2.f46987c
            boolean r1 = r2.d(r4, r1)
            if (r1 == 0) goto L1e0
            if (r3 == 0) goto L18e
            boolean r1 = r3.f7986b
            r4 = 1
            if (r1 != r4) goto L18f
            r11 = r4
            goto L18f
        L18e:
            r4 = 1
        L18f:
            if (r11 == 0) goto L1e0
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "android.service.media.extra.RECENT"
            r0.putBoolean(r1, r4)
            z3.w$c$a r1 = new z3.w$c$a
            r1.<init>()
            Uf.m0 r2 = Uf.m0.f22823g
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            Uf.l0 r2 = Uf.l0.f22820e
            z3.w$f$a r2 = new z3.w$f$a
            r2.<init>()
            z3.w$h r10 = p509z3.C7059w.h.f87090d
            z3.y$a r4 = new z3.y$a
            r4.<init>()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.f87220s = r5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.f87219r = r5
            r4.f87201I = r0
            z3.y r9 = new z3.y
            r9.<init>(r4)
            z3.w r4 = new z3.w
            z3.w$d r6 = new z3.w$d
            r6.<init>(r1)
            z3.w$f r8 = new z3.w$f
            r8.<init>(r2)
            java.lang.String r5 = "__RECENTS_ROOT__"
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            J4.u r0 = J4.C1468u.c(r4, r3)
            Zf.o r0 = Zf.m.j1(r0)
            return r0
        L1e0:
            ai.t r0 = r0.f46375b
            java.lang.Object r0 = r0.getValue()
            z3.w r0 = (p509z3.C7059w) r0
            J4.u r0 = J4.C1468u.c(r0, r3)
            Zf.o r0 = Zf.m.j1(r0)
            return r0
        L1f1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Caller's package UID doesn't match caller's actual UID?"
            r0.<init>(r1)
            throw r0
        L1f9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Caller wasn't found in the system?"
            r0.<init>(r1)
            throw r0
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.q<J4.C1468u<Uf.E<p509z3.C7059w>>> n(J4.A1.b r10, J4.C1452q2.e r11, java.lang.String r12, int r13, int r14, J4.A1.a r15) {
            r9 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "parentId"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.player.m0 r0 = r9.f46374a
            com.apple.android.music.playback.BrowserMediaProvider[] r1 = r0.l
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L16:
            if (r4 >= r2) goto L5f
            r5 = r1[r4]
            boolean r6 = r5.canProvideMediaForParentId(r12)
            if (r6 == 0) goto L5c
            J4.G2 r6 = r10.f8937a
            java.lang.String r6 = r6.f8085i
            java.util.Objects.toString(r15)
            boolean r6 = r5 instanceof p031b7.C3064b
            if (r6 == 0) goto L2d
            r6 = 1
            goto L48
        L2d:
            boolean r6 = r5 instanceof com.apple.android.music.playback.RecentlyPlayedMediaProvider
            if (r6 == 0) goto L47
            K4.B$b r6 = r11.f8957a
            K4.B$c r7 = r6.f10503a
            java.lang.String r7 = r7.f10504a
            java.lang.String r8 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            K4.B$c r6 = r6.f10503a
            int r6 = r6.f10506c
            com.apple.android.music.utils.u0 r8 = r0.f46987c
            boolean r6 = r8.d(r6, r7)
            goto L48
        L47:
            r6 = r3
        L48:
            if (r6 == 0) goto L5c
            com.apple.android.music.player.e0$a r10 = new com.apple.android.music.player.e0$a
            r11 = 0
            r10.<init>(r5, r12, r15, r11)
            r12 = 3
            Uj.d r9 = r9.f46376c
            Nj.O r9 = Nj.C1699g.a(r9, r11, r11, r10, r12)
            Tj.b r9 = p378s7.x.b(r9)
            return r9
        L5c:
            int r4 = r4 + 1
            goto L16
        L5f:
            Zf.q r9 = super.n(r10, r11, r12, r13, r14, r15)
            return r9
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.o o(J4.A1.b r2, J4.C1452q2.e r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mediaId"
            kotlin.jvm.internal.l.g(r4, r0)
            J4.G2 r0 = r2.f8937a
            java.lang.String r0 = r0.f8085i
            Zf.o r1 = super.o(r2, r3, r4)
            return r1
    }

    @Override // J4.C1452q2.b
    public final void p(J4.C1452q2 r1, J4.C1452q2.e r2) {
            r0 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r1, r0)
            J4.G2 r0 = r1.f8937a
            java.lang.String r0 = r0.f8085i
            return
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.o q(J4.A1.b r2, J4.C1452q2.e r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "parentId"
            kotlin.jvm.internal.l.g(r4, r0)
            J4.G2 r0 = r2.f8937a
            java.lang.String r0 = r0.f8085i
            Zf.o r1 = super.q(r2, r3, r4)
            return r1
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.q r(J4.A1.a r9, J4.A1.b r10, J4.C1452q2.e r11, java.lang.String r12) {
            r8 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r12, r0)
            J4.G2 r0 = r10.f8937a
            java.lang.String r0 = r0.f8085i
            r0 = 0
            if (r9 == 0) goto L19
            android.os.Bundle r1 = r9.f7985a
            goto L1a
        L19:
            r1 = r0
        L1a:
            java.util.Objects.toString(r1)
            com.apple.android.music.player.e0$b r2 = new com.apple.android.music.player.e0$b
            r7 = 0
            r4 = r9
            r5 = r10
            r6 = r11
            r3 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r9 = 3
            Uj.d r8 = r8.f46376c
            Nj.O r8 = Nj.C1699g.a(r8, r0, r0, r2, r9)
            Tj.b r8 = p378s7.x.b(r8)
            return r8
    }

    public final void s(J4.C1452q2 r14) {
            r13 = this;
            com.apple.android.music.player.m0 r0 = r13.f46374a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r0.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getCurrentItem()
            if (r1 != 0) goto Lc
            goto Lec
        Lc:
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.getItem()
            java.lang.String r2 = "getItem(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = r1.getSubscriptionStoreId()
            if (r2 != 0) goto L1d
            goto Lec
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L25
            goto Lec
        L25:
            r1.getTitle()
            r1.getSubscriptionStoreId()
            r1.getType()
            int r2 = r1.getType()
            r3 = 1
            if (r2 == r3) goto L40
            int r2 = r1.getType()
            r5 = 2
            if (r2 == r5) goto L40
            r1.getType()
            return
        L40:
            java.lang.String r2 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            java.lang.Integer r9 = r0.e(r2)
            com.apple.android.medialibrary.library.MediaLibrary$f r5 = com.apple.android.medialibrary.library.MediaLibrary.f.Liked
            int r6 = r5.e()
            if (r9 != 0) goto L4f
            goto L59
        L4f:
            int r7 = r9.intValue()
            if (r7 != r6) goto L59
            com.apple.android.medialibrary.library.MediaLibrary$f r6 = com.apple.android.medialibrary.library.MediaLibrary.f.None
            r10 = r6
            goto L5a
        L59:
            r10 = r5
        L5a:
            java.util.Objects.toString(r10)
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r7 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
            java.lang.String r8 = r1.getSubscriptionStoreId()
            if (r8 == 0) goto Lec
            long r11 = java.lang.Long.parseLong(r8)
            r8 = r5
            M6.d r5 = new M6.d
            r5.<init>(r6, r7, r11)
            int r6 = r10.e()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r7 = r5.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r7 = r7.get()
            r7.setLikeState(r6)
            com.apple.android.music.player.P r6 = com.apple.android.music.player.P.f46089a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r6.getClass()
            r1.getTitle()
            r1.getAlbumTitle()
            r1.getAlbumArtistName()
            android.os.Bundle r0 = com.apple.android.music.player.P.c(r1, r0)
            r6 = 0
            int r2 = r0.getInt(r2, r6)
            int r7 = r8.e()
            if (r2 != r7) goto L9e
            r6 = r3
        L9e:
            z3.y$a r2 = new z3.y$a
            r2.<init>()
            java.lang.String r7 = r1.getTitle()
            r2.f87203a = r7
            r2.f87201I = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.f87200H = r0
            java.lang.String r0 = r1.getAlbumTitle()
            r2.f87205c = r0
            java.lang.String r0 = r1.getArtworkUrl()
            if (r0 == 0) goto Lc3
            android.net.Uri r0 = android.net.Uri.parse(r0)
            if (r0 != 0) goto Lc5
        Lc3:
            android.net.Uri r0 = android.net.Uri.EMPTY
        Lc5:
            r2.f87215n = r0
            java.lang.String r0 = r1.getAlbumArtistName()
            r2.f87206d = r0
            z3.t r0 = new z3.t
            r0.<init>(r6)
            r2.f87211i = r0
            z3.y r0 = new z3.y
            r0.<init>(r2)
            com.apple.android.music.model.PlaybackItem r6 = com.apple.android.music.player.P.b(r0)
            com.apple.android.music.player.e0$d r3 = new com.apple.android.music.player.e0$d
            r11 = 0
            r7 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r13 = 3
            Uj.d r14 = r7.f46376c
            r0 = 0
            Nj.C1699g.c(r14, r0, r0, r3, r13)
        Lec:
            return
    }

    public final void t(J4.C1452q2 r6, p308oi.l<? super android.os.Bundle, kotlin.Unit> r7) {
            r5 = this;
            z3.F r0 = r6.c()
            z3.w r0 = r0.c()
            if (r0 == 0) goto L74
            z3.y r1 = r0.f86992d
            android.os.Bundle r2 = r1.f87167J
            if (r2 != 0) goto L15
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
        L15:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>(r2)
            r7.invoke(r3)
            java.lang.String r7 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            r2 = -999(0xfffffffffffffc19, float:NaN)
            r3.getInt(r7, r2)
            java.lang.String r4 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
            r3.getInt(r4, r2)
            java.lang.CharSequence r2 = r1.f87169a
            java.util.Objects.toString(r2)
            com.apple.android.music.player.m0 r5 = r5.f46374a
            java.lang.Integer r7 = r5.e(r7)
            com.apple.android.medialibrary.library.MediaLibrary$f r2 = com.apple.android.medialibrary.library.MediaLibrary.f.Liked
            int r2 = r2.e()
            if (r7 != 0) goto L3d
            goto L45
        L3d:
            int r7 = r7.intValue()
            if (r7 != r2) goto L45
            r7 = 1
            goto L46
        L45:
            r7 = 0
        L46:
            z3.y$a r1 = r1.a()
            r1.f87201I = r3
            z3.t r2 = new z3.t
            r2.<init>(r7)
            r1.f87211i = r2
            z3.y r7 = new z3.y
            r7.<init>(r1)
            z3.w$b r0 = r0.a()
            r0.f87011k = r7
            z3.w r7 = r0.a()
            z3.F r0 = r6.c()
            z3.F r6 = r6.c()
            int r6 = r6.Z()
            r0.P(r7, r6)
            r5.g()
        L74:
            return
    }
}
