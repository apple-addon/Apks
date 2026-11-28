package com.apple.android.music.sdk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/sdk/SDKAuthViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "LNj/G;", "coroutineScope", "", "developerToken", "", "getMusicUserToken", "(LNj/G;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserStoreFront", "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/H;", "Lkotlin/Pair;", "getTokenAndStoreFront", "()Landroidx/lifecycle/H;", "fetchMusicUserTokenAndStoreFront", "(Ljava/lang/String;)V", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "result", "Landroidx/lifecycle/MutableLiveData;", "token", "userStoreFront", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKAuthViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, java.lang.String>> result;
    private java.lang.String token;
    private java.lang.String userStoreFront;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48722a;

        public a(com.apple.android.music.sdk.SDKAuthViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48722a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r2, java.lang.Throwable r3) {
                r1 = this;
                com.apple.android.music.sdk.SDKAuthViewModel r1 = r1.f48722a
                com.apple.android.music.sdk.SDKAuthViewModel.access$getTAG$p(r1)
                r3.getMessage()
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.sdk.SDKAuthViewModel.access$getResult$p(r1)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r0 = com.apple.android.music.sdk.SDKAuthViewModel.access$getToken$p(r1)
                java.lang.String r1 = com.apple.android.music.sdk.SDKAuthViewModel.access$getUserStoreFront$p(r1)
                r3.<init>(r0, r1)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1", f = "SDKAuthViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48725c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1", f = "SDKAuthViewModel.kt", l = {39}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48726a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f48727b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48728c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f48729d;

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1$jobs$1", f = "SDKAuthViewModel.kt", l = {36}, m = "invokeSuspend")
            public static final class C0567a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48730a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f48731b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48732c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ java.lang.String f48733d;

                public C0567a(com.apple.android.music.sdk.SDKAuthViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKAuthViewModel.b.a.C0567a> r3) {
                        r0 = this;
                        r0.f48732c = r1
                        r0.f48733d = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        com.apple.android.music.sdk.SDKAuthViewModel$b$a$a r0 = new com.apple.android.music.sdk.SDKAuthViewModel$b$a$a
                        com.apple.android.music.sdk.SDKAuthViewModel r1 = r2.f48732c
                        java.lang.String r2 = r2.f48733d
                        r0.<init>(r1, r2, r4)
                        r0.f48731b = r3
                        return r0
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        com.apple.android.music.sdk.SDKAuthViewModel$b$a$a r0 = (com.apple.android.music.sdk.SDKAuthViewModel.b.a.C0567a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                        r3 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r3.f48730a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        p020ai.r.b(r4)
                        goto L29
                    Ld:
                        java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                        java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                        r3.<init>(r4)
                        throw r3
                    L15:
                        p020ai.r.b(r4)
                        java.lang.Object r4 = r3.f48731b
                        Nj.G r4 = (Nj.G) r4
                        r3.f48730a = r2
                        com.apple.android.music.sdk.SDKAuthViewModel r1 = r3.f48732c
                        java.lang.String r2 = r3.f48733d
                        java.lang.Object r3 = com.apple.android.music.sdk.SDKAuthViewModel.access$getMusicUserToken(r1, r4, r2, r3)
                        if (r3 != r0) goto L29
                        return r0
                    L29:
                        kotlin.Unit r3 = kotlin.Unit.f62964a
                        return r3
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1$jobs$2", f = "SDKAuthViewModel.kt", l = {37}, m = "invokeSuspend")
            public static final class C0568b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48734a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f48735b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48736c;

                public C0568b(com.apple.android.music.sdk.SDKAuthViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKAuthViewModel.b.a.C0568b> r2) {
                        r0 = this;
                        r0.f48736c = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        com.apple.android.music.sdk.SDKAuthViewModel$b$a$b r0 = new com.apple.android.music.sdk.SDKAuthViewModel$b$a$b
                        com.apple.android.music.sdk.SDKAuthViewModel r1 = r1.f48736c
                        r0.<init>(r1, r3)
                        r0.f48735b = r2
                        return r0
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        com.apple.android.music.sdk.SDKAuthViewModel$b$a$b r0 = (com.apple.android.music.sdk.SDKAuthViewModel.b.a.C0568b) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                        r3 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r3.f48734a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        p020ai.r.b(r4)
                        goto L27
                    Ld:
                        java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                        java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                        r3.<init>(r4)
                        throw r3
                    L15:
                        p020ai.r.b(r4)
                        java.lang.Object r4 = r3.f48735b
                        Nj.G r4 = (Nj.G) r4
                        r3.f48734a = r2
                        com.apple.android.music.sdk.SDKAuthViewModel r1 = r3.f48736c
                        java.lang.Object r3 = com.apple.android.music.sdk.SDKAuthViewModel.access$getUserStoreFront(r1, r4, r3)
                        if (r3 != r0) goto L27
                        return r0
                    L27:
                        kotlin.Unit r3 = kotlin.Unit.f62964a
                        return r3
                }
            }

            public a(com.apple.android.music.sdk.SDKAuthViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKAuthViewModel.b.a> r3) {
                    r0 = this;
                    r0.f48728c = r1
                    r0.f48729d = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.sdk.SDKAuthViewModel$b$a r0 = new com.apple.android.music.sdk.SDKAuthViewModel$b$a
                    com.apple.android.music.sdk.SDKAuthViewModel r1 = r2.f48728c
                    java.lang.String r2 = r2.f48729d
                    r0.<init>(r1, r2, r4)
                    r0.f48727b = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.sdk.SDKAuthViewModel$b$a r0 = (com.apple.android.music.sdk.SDKAuthViewModel.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    r0 = 1
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r7.f48726a
                    com.apple.android.music.sdk.SDKAuthViewModel r3 = r7.f48728c
                    if (r2 == 0) goto L17
                    if (r2 != r0) goto Lf
                    p020ai.r.b(r8)
                    goto L4b
                Lf:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L17:
                    p020ai.r.b(r8)
                    java.lang.Object r8 = r7.f48727b
                    Nj.G r8 = (Nj.G) r8
                    com.apple.android.music.sdk.SDKAuthViewModel$b$a$a r2 = new com.apple.android.music.sdk.SDKAuthViewModel$b$a$a
                    java.lang.String r4 = r7.f48729d
                    r5 = 0
                    r2.<init>(r3, r4, r5)
                    r4 = 3
                    Nj.J0 r2 = Nj.C1699g.c(r8, r5, r5, r2, r4)
                    com.apple.android.music.sdk.SDKAuthViewModel$b$a$b r6 = new com.apple.android.music.sdk.SDKAuthViewModel$b$a$b
                    r6.<init>(r3, r5)
                    Nj.J0 r8 = Nj.C1699g.c(r8, r5, r5, r6, r4)
                    r4 = 2
                    Nj.r0[] r4 = new Nj.InterfaceC1721r0[r4]
                    r5 = 0
                    r4[r5] = r2
                    r4[r0] = r8
                    java.util.List r8 = p042bi.o.t(r4)
                    java.util.Collection r8 = (java.util.Collection) r8
                    r7.f48726a = r0
                    java.lang.Object r7 = G.b.l(r8, r7)
                    if (r7 != r1) goto L4b
                    return r1
                L4b:
                    androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.sdk.SDKAuthViewModel.access$getResult$p(r3)
                    kotlin.Pair r8 = new kotlin.Pair
                    java.lang.String r0 = com.apple.android.music.sdk.SDKAuthViewModel.access$getToken$p(r3)
                    java.lang.String r1 = com.apple.android.music.sdk.SDKAuthViewModel.access$getUserStoreFront$p(r3)
                    r8.<init>(r0, r1)
                    r7.postValue(r8)
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public b(com.apple.android.music.sdk.SDKAuthViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKAuthViewModel.b> r3) {
                r0 = this;
                r0.f48724b = r1
                r0.f48725c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.sdk.SDKAuthViewModel$b r0 = new com.apple.android.music.sdk.SDKAuthViewModel$b
                com.apple.android.music.sdk.SDKAuthViewModel r1 = r2.f48724b
                java.lang.String r2 = r2.f48725c
                r0.<init>(r1, r2, r4)
                r0.f48723a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.sdk.SDKAuthViewModel$b r0 = (com.apple.android.music.sdk.SDKAuthViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f48723a
                Nj.G r5 = (Nj.G) r5
                Xj.c r0 = Nj.Y.f13596a
                Xj.b r0 = Xj.b.f26480b
                com.apple.android.music.sdk.SDKAuthViewModel$b$a r1 = new com.apple.android.music.sdk.SDKAuthViewModel$b$a
                java.lang.String r2 = r4.f48725c
                com.apple.android.music.sdk.SDKAuthViewModel r4 = r4.f48724b
                r3 = 0
                r1.<init>(r4, r2, r3)
                r4 = 2
                Nj.C1699g.c(r5, r0, r3, r1, r4)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel", f = "SDKAuthViewModel.kt", l = {52}, m = "getMusicUserToken")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.sdk.SDKAuthViewModel f48737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48740d;

        public c(com.apple.android.music.sdk.SDKAuthViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKAuthViewModel.c> r2) {
                r0 = this;
                r0.f48739c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48738b = r2
                int r2 = r1.f48740d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48740d = r2
                com.apple.android.music.sdk.SDKAuthViewModel r2 = r1.f48739c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.sdk.SDKAuthViewModel.access$getMusicUserToken(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel", f = "SDKAuthViewModel.kt", l = {59}, m = "getUserStoreFront")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.sdk.SDKAuthViewModel f48741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKAuthViewModel f48743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48744d;

        public d(com.apple.android.music.sdk.SDKAuthViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKAuthViewModel.d> r2) {
                r0 = this;
                r0.f48743c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48742b = r2
                int r2 = r1.f48744d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48744d = r2
                com.apple.android.music.sdk.SDKAuthViewModel r2 = r1.f48743c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.sdk.SDKAuthViewModel.access$getUserStoreFront(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$getUserStoreFront$storeFrontDeferred$1", f = "SDKAuthViewModel.kt", l = {57}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48745a;

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.sdk.SDKAuthViewModel$e r0 = new com.apple.android.music.sdk.SDKAuthViewModel$e
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.sdk.SDKAuthViewModel$e r0 = (com.apple.android.music.sdk.SDKAuthViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48745a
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
                w9.a r4 = E.a.h()
                r3.f48745a = r2
                w9.Q r4 = (p455w9.Q) r4
                java.lang.Object r3 = r4.f0(r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    public SDKAuthViewModel() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "SDKAuthViewModel"
            r1.TAG = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.result = r0
            java.lang.String r0 = ""
            r1.token = r0
            r1.userStoreFront = r0
            return
    }

    public static final /* synthetic */ java.lang.Object access$getMusicUserToken(com.apple.android.music.sdk.SDKAuthViewModel r0, Nj.G r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.getMusicUserToken(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getResult$p(com.apple.android.music.sdk.SDKAuthViewModel r0) {
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r0.result
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.sdk.SDKAuthViewModel r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getToken$p(com.apple.android.music.sdk.SDKAuthViewModel r0) {
            java.lang.String r0 = r0.token
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getUserStoreFront(com.apple.android.music.sdk.SDKAuthViewModel r0, Nj.G r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getUserStoreFront(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getUserStoreFront$p(com.apple.android.music.sdk.SDKAuthViewModel r0) {
            java.lang.String r0 = r0.userStoreFront
            return r0
    }

    private final java.lang.Object getMusicUserToken(Nj.G r4, java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            boolean r4 = r6 instanceof com.apple.android.music.sdk.SDKAuthViewModel.c
            if (r4 == 0) goto L13
            r4 = r6
            com.apple.android.music.sdk.SDKAuthViewModel$c r4 = (com.apple.android.music.sdk.SDKAuthViewModel.c) r4
            int r0 = r4.f48740d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.f48740d = r0
            goto L18
        L13:
            com.apple.android.music.sdk.SDKAuthViewModel$c r4 = new com.apple.android.music.sdk.SDKAuthViewModel$c
            r4.<init>(r3, r6)
        L18:
            java.lang.Object r6 = r4.f48738b
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f48740d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.apple.android.music.sdk.SDKAuthViewModel r3 = r4.f48737a
            p020ai.r.b(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            p020ai.r.b(r6)
            D1.v.e()
            r4.f48737a = r3
            r4.f48740d = r2
            zb.r r6 = new zb.r
            r1 = 0
            r6.<init>(r5, r1)
            java.lang.Object r6 = Pb.e.b(r6, r4)
            if (r6 != r0) goto L48
            return r0
        L48:
            com.apple.android.music.storeapi.model.responses.UserToken r6 = (com.apple.android.music.storeapi.model.responses.UserToken) r6
            if (r6 == 0) goto L52
            java.lang.String r4 = r6.getMusic_token()
            if (r4 != 0) goto L54
        L52:
            java.lang.String r4 = ""
        L54:
            r3.token = r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private final java.lang.Object getUserStoreFront(Nj.G r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.sdk.SDKAuthViewModel.d
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.sdk.SDKAuthViewModel$d r0 = (com.apple.android.music.sdk.SDKAuthViewModel.d) r0
            int r1 = r0.f48744d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48744d = r1
            goto L18
        L13:
            com.apple.android.music.sdk.SDKAuthViewModel$d r0 = new com.apple.android.music.sdk.SDKAuthViewModel$d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f48742b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f48744d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.sdk.SDKAuthViewModel r6 = r0.f48741a
            p020ai.r.b(r8)
            goto L4e
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r8)
            Xj.c r8 = Nj.Y.f13596a
            Xj.b r8 = Xj.b.f26480b
            com.apple.android.music.sdk.SDKAuthViewModel$e r2 = new com.apple.android.music.sdk.SDKAuthViewModel$e
            r4 = 2
            r5 = 0
            r2.<init>(r4, r5)
            Nj.O r7 = Nj.C1699g.a(r7, r8, r5, r2, r4)
            r0.f48741a = r6
            r0.f48744d = r3
            java.lang.Object r8 = r7.O(r0)
            if (r8 != r1) goto L4e
            return r1
        L4e:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L54
            r6.userStoreFront = r8
        L54:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final void fetchMusicUserTokenAndStoreFront(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "developerToken"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.sdk.SDKAuthViewModel$a r0 = new com.apple.android.music.sdk.SDKAuthViewModel$a
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.sdk.SDKAuthViewModel$b r2 = new com.apple.android.music.sdk.SDKAuthViewModel$b
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final androidx.lifecycle.H<kotlin.Pair<java.lang.String, java.lang.String>> getTokenAndStoreFront() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r0.result
            return r0
    }
}
