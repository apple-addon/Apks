package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectPlaylistFragment extends com.apple.android.music.common.BaseActivityFragment implements com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.String> f38999x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f39000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController f39001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p338q8.AbstractC6108s5 f39002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomSearchView f39003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hh.i f39004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f39005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.b2 f39006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.c2 f39007h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.d2 f39008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.medialibrary.results.l f39009k;
    public final com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.c l;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2", f = "SelectPlaylistFragment.kt", l = {220}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39013d;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2$success$1", f = "SelectPlaylistFragment.kt", l = {221}, m = "invokeSuspend")
        public static final class C0464a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39016c;

            public C0464a(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.a.C0464a> r3) {
                    r0 = this;
                    r0.f39015b = r1
                    r0.f39016c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a r2 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = r1.f39015b
                    com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f39016c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a r0 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.a.C0464a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f39014a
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
                    java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r4 = r3.f39015b
                    com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r4 = r4.s1()
                    r3.f39014a = r2
                    com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f39016c
                    java.lang.Object r3 = r4.addSelectedItemToPlaylist(r1, r3)
                    if (r3 != r0) goto L2b
                    return r0
                L2b:
                    return r3
            }
        }

        public a(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.a> r3) {
                r0 = this;
                r0.f39012c = r1
                r0.f39013d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a r0 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1 = r2.f39012c
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f39013d
                r0.<init>(r1, r2, r4)
                r0.f39011b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a r0 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39010a
                r2 = 1
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r3 = r7.f39012c
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r7 = r7.f39011b
                Nj.G r7 = (Nj.G) r7
                p020ai.r.b(r8)
                goto L39
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f39011b
                Nj.G r8 = (Nj.G) r8
                Xj.c r1 = Nj.Y.f13596a
                Xj.b r1 = Xj.b.f26480b
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a r4 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r7.f39013d
                r6 = 0
                r4.<init>(r3, r5, r6)
                r7.f39011b = r8
                r7.f39010a = r2
                java.lang.Object r8 = Nj.C1699g.f(r1, r4, r7)
                if (r8 != r0) goto L39
                return r0
            L39:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r7 = r8.booleanValue()
                if (r7 == 0) goto L62
                boolean r7 = r3.isAdded()
                if (r7 != 0) goto L48
                goto L62
            L48:
                android.os.Bundle r7 = r3.getArguments()
                if (r7 == 0) goto L5d
                java.lang.String r8 = "intent_key_fragments_to_pop"
                r0 = 0
                int r7 = r7.getInt(r8, r0)
                android.content.Context r8 = r3.getContext()
                r3.popFragmentsInAddToPlaylist(r8, r7)
                goto L5f
            L5d:
                java.util.HashMap<java.lang.String, java.lang.String> r7 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            L5f:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L62:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$onViewCreated$5", f = "SelectPlaylistFragment.kt", l = {186}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39018b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$onViewCreated$5$1", f = "SelectPlaylistFragment.kt", l = {187}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39019a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39020b;

            /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0465a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39021a;

                public C0465a(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f39021a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1 = (com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent) r1
                        com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = r0.f39021a
                        boolean r2 = r0.isAdded()
                        if (r2 == 0) goto Ld
                        r0.onSVPlaylistSessionEvent(r1)
                    Ld:
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        return r0
                }
            }

            public a(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.b.a> r2) {
                    r0 = this;
                    r0.f39020b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a r1 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = r0.f39020b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a r0 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f39019a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 == r2) goto L11
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L11:
                    p020ai.r.b(r5)
                    goto L32
                L15:
                    p020ai.r.b(r5)
                    java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r5 = r4.f39020b
                    com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r5.s1()
                    Qj.n0 r1 = r1.getDuplicatesDialogEvents()
                    com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a$a r3 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a$a
                    r3.<init>(r5)
                    r4.f39019a = r2
                    java.lang.Object r4 = r1.collect(r3, r4)
                    if (r4 != r0) goto L32
                    return r0
                L32:
                    ai.h r4 = new ai.h
                    r4.<init>()
                    throw r4
            }
        }

        public b(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.b> r2) {
                r0 = this;
                r0.f39018b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b r1 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = r0.f39018b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b r0 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39017a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r7 = r6.f39018b
                androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a r4 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a
                r5 = 0
                r4.<init>(r7, r5)
                r6.f39017a = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements androidx.recyclerview.widget.RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39022a;

        public c(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f39022a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(androidx.recyclerview.widget.RecyclerView r2, android.view.MotionEvent r3) {
                r1 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "e"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1 = r1.f39022a
                r1.dismissKeyboard()
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39023a;

        public d(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1) {
                r0 = this;
                r0.f39023a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = r0.f39023a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.d f39024a;

        public e(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.d r1) {
                r0 = this;
                r0.f39024a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$d r0 = r0.f39024a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39025a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f39025a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f39025a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39026a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f39026a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f39026a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    static {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "pageType"
            java.lang.String r2 = "Picker"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "pageDisplayType"
            java.lang.String r3 = "cardView"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "pageId"
            java.lang.String r4 = "PlaylistPicker"
            r2.<init>(r3, r4)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2}
            java.util.HashMap r0 = p042bi.H.r(r0)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x = r0
            return
    }

    public SelectPlaylistFragment() {
            r5 = this;
            r5.<init>()
            Ba.M r0 = new Ba.M
            r1 = 3
            r0.<init>(r5, r1)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$d r1 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$d
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$e r3 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$e
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel> r3 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$f r3 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$f
            r3.<init>(r1)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$g r4 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$g
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f39000a = r0
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$c r0 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$c
            r0.<init>(r5)
            r5.l = r0
            return
    }

    public static p184ic.a r1(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r2) {
            ic.a r0 = new ic.a
            androidx.fragment.app.t r1 = r2.getActivity()
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.metricsPageRenderEvent
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
            r2 = this;
            r2.isAdded()
            androidx.fragment.app.t r0 = r2.getActivity()
            r1 = 0
            if (r0 == 0) goto Lf
            android.view.View r0 = r0.getCurrentFocus()
            goto L10
        Lf:
            r0 = r1
        L10:
            java.util.Objects.toString(r0)
            super.dismissKeyboard()
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L34
            androidx.fragment.app.t r2 = r2.getActivity()
            if (r2 == 0) goto L27
            android.view.View r2 = r2.getCurrentFocus()
            goto L28
        L27:
            r2 = r1
        L28:
            boolean r0 = r2 instanceof androidx.appcompat.widget.SearchView.SearchAutoComplete
            if (r0 == 0) goto L2f
            r1 = r2
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = (androidx.appcompat.widget.SearchView.SearchAutoComplete) r1
        L2f:
            if (r1 == 0) goto L34
            r1.clearFocus()
        L34:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r2.s1()
            android.os.Bundle r0 = r2.getArguments()
            android.content.Context r1 = r2.getContext()
            boolean r1 = M9.p.k(r1)
            r3.setArgs(r0, r1)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L28
            java.lang.String r0 = "intent_key_is_adding_multiple_items_to_playlist"
            r1 = 0
            boolean r3 = r3.getBoolean(r0, r1)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L29
        L28:
            r3 = 0
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L3c
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L3c
            java.lang.String r0 = "intent_key_add_item_to_playlist"
            r3.remove(r0)
        L3c:
            com.apple.android.music.collection.mediaapi.fragment.b2 r3 = new com.apple.android.music.collection.mediaapi.fragment.b2
            r0 = 0
            r3.<init>(r2, r0)
            r2.f39006g = r3
            com.apple.android.music.collection.mediaapi.fragment.c2 r3 = new com.apple.android.music.collection.mediaapi.fragment.c2
            r3.<init>(r2, r0)
            r2.f39007h = r3
            com.apple.android.music.collection.mediaapi.fragment.d2 r3 = new com.apple.android.music.collection.mediaapi.fragment.d2
            r3.<init>(r2, r0)
            r2.f39008j = r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131559003(0x7f0d025b, float:1.8743338E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.s5 r3 = (p338q8.AbstractC6108s5) r3
            r2.f39002c = r3
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r3 = new com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController
            androidx.fragment.app.t r4 = r2.requireActivity()
            java.lang.String r5 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r5 = r2.s1()
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3.<init>(r4, r5, r0, r2)
            q8.s5 r4 = r2.f39002c
            r5 = 0
            java.lang.String r0 = "mBinding"
            if (r4 == 0) goto L69
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r4 = r4.f73422X
            r4.setController(r3)
            r2.f39001b = r3
            q8.s5 r3 = r2.f39002c
            if (r3 == 0) goto L65
            q8.u8 r4 = r3.f73423Y
            com.apple.android.music.common.views.CustomSearchView r4 = r4.f73629Y
            r2.f39003d = r4
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$c r4 = r2.l
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r3 = r3.f73422X
            r3.i(r4)
            java.util.HashMap<java.lang.String, java.lang.String> r3 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            com.apple.android.music.metrics.c.i(r2, r3)
            q8.s5 r2 = r2.f39002c
            if (r2 == 0) goto L61
            android.view.View r2 = r2.f30564d
            java.lang.String r3 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L61:
            kotlin.jvm.internal.l.m(r0)
            throw r5
        L65:
            kotlin.jvm.internal.l.m(r0)
            throw r5
        L69:
            kotlin.jvm.internal.l.m(r0)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            Hh.i r0 = r2.f39004e
            r1 = 0
            if (r0 == 0) goto L17
            boolean r0 = r0.e()
            if (r0 != 0) goto L17
            Hh.i r0 = r2.f39004e
            if (r0 == 0) goto L15
            Eh.b.a(r0)
        L15:
            r2.f39004e = r1
        L17:
            com.apple.android.medialibrary.results.l r0 = r2.f39009k
            if (r0 == 0) goto L1e
            r0.release()
        L1e:
            r2.f39009k = r1
            r2.f39005f = r1
            r2.f39003d = r1
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            com.apple.android.music.collection.mediaapi.fragment.b2 r4 = r3.f39006g
            r5 = 0
            if (r4 == 0) goto L24
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r3.s1()
            r1 = 1
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(r0, r5, r1, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r3.s1()
            androidx.lifecycle.MutableLiveData r0 = r0.getSuggestedPlaylistResultLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            r0.observe(r1, r4)
        L24:
            com.apple.android.music.collection.mediaapi.fragment.c2 r4 = r3.f39007h
            if (r4 == 0) goto L37
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r3.s1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryUserPlaylistResultLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            r0.observe(r1, r4)
        L37:
            com.apple.android.music.collection.mediaapi.fragment.d2 r4 = r3.f39008j
            if (r4 == 0) goto L4a
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r3.s1()
            androidx.lifecycle.H r0 = r0.getLibraryUserPlaylistWithAddToPlaylistItem()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            r0.observe(r1, r4)
        L4a:
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r4 = r3.s1()
            androidx.lifecycle.MutableLiveData r4 = r4.getSearchResultsLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            Ba.W r1 = new Ba.W
            r2 = 5
            r1.<init>(r3, r2)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r4.observe(r0, r2)
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b r0 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b
            r0.<init>(r3, r5)
            r1 = 3
            Nj.C1699g.c(r4, r5, r5, r0, r1)
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f39003d
            r0 = 2132017540(0x7f140184, float:1.9673361E38)
            if (r4 == 0) goto L88
            java.lang.String r1 = r3.getString(r0)
            r4.setContentDescription(r1)
        L88:
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f39003d
            if (r4 == 0) goto L93
            java.lang.String r0 = r3.getString(r0)
            r4.setQueryHint(r0)
        L93:
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f39003d
            if (r4 == 0) goto La1
            r0 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r4 = r4.findViewById(r0)
            android.widget.EditText r4 = (android.widget.EditText) r4
            goto La2
        La1:
            r4 = r5
        La2:
            r0 = 2
            if (r4 == 0) goto La8
            r4.setTextDirection(r0)
        La8:
            if (r4 == 0) goto Lad
            r4.setTextAlignment(r0)
        Lad:
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f39003d
            if (r4 == 0) goto Lb9
            com.apple.android.music.collection.mediaapi.fragment.e2 r0 = new com.apple.android.music.collection.mediaapi.fragment.e2
            r0.<init>(r3)
            r4.setOnQueryTextFocusChangeListener(r0)
        Lb9:
            Hh.i r4 = r3.f39004e
            if (r4 == 0) goto Lca
            boolean r4 = r4.e()
            if (r4 != 0) goto Lca
            Hh.i r4 = r3.f39004e
            if (r4 == 0) goto Lca
            Eh.b.a(r4)
        Lca:
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f39003d
            Xh.b r4 = com.apple.android.music.search.f.a(r4)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            Kh.r r4 = r4.n()
            zh.l r1 = p502yh.a.a()
            Kh.p r4 = r4.i(r1)
            r1 = 250(0xfa, double:1.235E-321)
            Kh.c r4 = r4.e(r1, r0)
            com.apple.android.music.collection.mediaapi.fragment.f2 r0 = new com.apple.android.music.collection.mediaapi.fragment.f2
            r0.<init>(r3)
            zh.i r4 = r4.m(r0)
            com.apple.android.music.collection.mediaapi.fragment.g2<T, R> r0 = com.apple.android.music.collection.mediaapi.fragment.g2.f39146a
            r4.getClass()
            Kh.q r1 = new Kh.q
            r1.<init>(r4, r0)
            Fh.a$e r4 = Fh.a.f4431d
            Fh.a$j r0 = Fh.a.f4432e
            Hh.i r4 = r1.j(r4, r0)
            r3.f39004e = r4
            androidx.fragment.app.o r3 = r3.getParentFragment()
            boolean r4 = r3 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r4 == 0) goto L10c
            r5 = r3
            com.apple.android.music.collection.fragment.DialogHostFragment r5 = (com.apple.android.music.collection.fragment.DialogHostFragment) r5
        L10c:
            if (r5 == 0) goto L118
            com.apple.android.music.collection.DialogHostViewModel r3 = r5.d1()
            if (r3 == 0) goto L118
            r4 = 0
            r3.notifyPositiveOptionEnabled(r4)
        L118:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b
    public final void s(com.apple.android.music.mediaapi.models.MediaEntity r13) {
            r12 = this;
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.models.Playlist
            r1 = 0
            if (r0 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r13.getLibraryAttributes()
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"
            kotlin.jvm.internal.l.e(r0, r2)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
            boolean r0 = r0.isFolder()
            if (r0 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.Playlist r13 = (com.apple.android.music.mediaapi.models.Playlist) r13
            com.apple.android.music.model.CollectionItemView r13 = r13.toCollectionItemView(r1)
            if (r13 == 0) goto Lbc
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r12.s1()
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemToAddToPlaylist()
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r12.s1()
            boolean r1 = r1.isAddingMultipleItems()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r2 = "intent_destination_id"
            r3 = 2131361931(0x7f0a008b, float:1.8343628E38)
            r4.putInt(r2, r3)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r12, r4)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            int r2 = r2.getPosition()
            java.lang.String r3 = "intent_key_library_detail_pagetype_position"
            r4.putInt(r3, r2)
            java.lang.String r2 = "intent_key_add_item_to_playlist"
            r4.putSerializable(r2, r0)
            java.lang.String r0 = "intent_key_is_adding_multiple_items_to_playlist"
            r4.putBoolean(r0, r1)
            java.lang.String r0 = "startEnterTransition"
            r1 = 2130771988(0x7f010014, float:1.7147082E38)
            r4.putInt(r0, r1)
            java.lang.String r0 = "startExitTransition"
            r1 = 2130771982(0x7f01000e, float:1.714707E38)
            r4.putInt(r0, r1)
            java.lang.String r0 = "finishEnterTransition"
            r4.putInt(r0, r1)
            java.lang.String r0 = "finishExitTransition"
            r1 = 2130771983(0x7f01000f, float:1.7147072E38)
            r4.putInt(r0, r1)
            java.lang.String r0 = "intent_key_add_item_to_playlist_in_mode"
            r1 = 1
            r4.putBoolean(r0, r1)
            java.lang.String r0 = "intent_key_is_playlist_folder"
            r4.putBoolean(r0, r1)
            long r2 = r13.getPersistentId()
            java.lang.String r0 = "medialibrary_pid"
            r4.putLong(r0, r2)
            android.os.Bundle r0 = r12.getArguments()
            r2 = 0
            java.lang.String r3 = "intent_key_fragments_to_pop"
            if (r0 == 0) goto L91
            int r2 = r0.getInt(r3, r2)
        L91:
            int r2 = r2 + r1
            r4.putInt(r3, r2)
            android.content.Context r5 = r12.requireContext()
            java.lang.String r8 = r13.getId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST
            java.util.HashMap r11 = r13.getActionDetail()
            com.apple.android.music.metrics.b r13 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            O4.w r2 = E1.M.g(r12)
            r3 = 2131361931(0x7f0a008b, float:1.8343628E38)
            r7 = 12
            r5 = 0
            r6 = 0
            M9.p.p(r2, r3, r4, r5, r6, r7)
        Lbc:
            return
        Lbd:
            androidx.lifecycle.C r0 = r12.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a r2 = new com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a
            r2.<init>(r12, r13, r1)
            r12 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r12)
            return
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f39000a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b
    public final void v() {
            r9 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r9.s1()
            long r0 = r0.getParentPidForNewPlaylists()
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2 = r9.s1()
            F9.a r2 = r2.getFilterByEntity()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            com.apple.android.music.utils.w0 r3 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS
            com.apple.android.music.utils.ExtensionsKt.k(r5, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r9.s1()
            com.apple.android.music.model.CollectionItemView r3 = r3.getItemToAddToPlaylist()
            java.lang.String r4 = "intent_key_add_item_to_playlist"
            r5.putSerializable(r4, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r9.s1()
            boolean r3 = r3.isAddingMultipleItems()
            java.lang.String r4 = "intent_key_is_adding_multiple_items_to_playlist"
            r5.putBoolean(r4, r3)
            java.lang.String r3 = "intent_key_new_playlist_parent_pid"
            r5.putLong(r3, r0)
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r1 = r9.isDownloadedMusicMode()
            r5.putBoolean(r0, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = r9.s1()
            boolean r0 = r0.isLibraryContext()
            java.lang.String r1 = "intent_key_add_item_to_playlist_in_mode"
            r5.putBoolean(r1, r0)
            java.lang.String r0 = "launchMode"
            r1 = 2
            r5.putInt(r0, r1)
            if (r2 == 0) goto L5c
            java.lang.String r0 = "intent_key_filter_by_entity"
            r5.putParcelable(r0, r2)
        L5c:
            java.lang.String r0 = "intent_destination_id"
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r4 = r5.getInt(r0, r1)
            O4.w r3 = E1.M.g(r9)
            r7 = 0
            r8 = 12
            r6 = 0
            M9.p.p(r3, r4, r5, r6, r7, r8)
            return
    }
}
