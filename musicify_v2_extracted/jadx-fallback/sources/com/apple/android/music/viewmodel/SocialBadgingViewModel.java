package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0010\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"RG\u0010(\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R4\u0010*\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+¨\u00060"}, d2 = {"Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "loadSocialBadgingMap", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialBadgingLiveResult", "()Landroidx/lifecycle/H;", "", "ids", "lookupSocialProfiles", "(Ljava/util/Collection;)V", "", "forceEvictCache", "reload", "(Z)V", "onCleared", "LNj/r0;", "socialJob", "LNj/r0;", "Lw9/a;", "mMediaApi$delegate", "Lai/k;", "getMMediaApi", "()Lw9/a;", "mMediaApi", "Landroidx/lifecycle/MutableLiveData;", "mSocialBadgingResult$delegate", "getMSocialBadgingResult", "()Landroidx/lifecycle/MutableLiveData;", "mSocialBadgingResult", "", "mSocialBadgingMergeMap", "Ljava/util/Map;", "", "mProfileIdToAdamIdsBackMap", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialBadgingViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.viewmodel.SocialBadgingViewModel.b Companion = null;
    public static final int SOCIAL_PROFILE_LOOKUP_LIMIT = 10;
    private static final java.lang.String TAG = "SocialBadgingViewModel";
    private final p020ai.k mMediaApi$delegate;
    private final java.util.Map<java.lang.String, java.util.List<java.lang.String>> mProfileIdToAdamIdsBackMap;
    private final java.util.Map<java.lang.String, java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> mSocialBadgingMergeMap;
    private final p020ai.k mSocialBadgingResult$delegate;
    private Nj.InterfaceC1721r0 socialJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1", f = "SocialBadgingViewModel.kt", l = {48}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel f51535b;

        /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1$2", f = "SocialBadgingViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0618a extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel f51536a;

            public C0618a(com.apple.android.music.viewmodel.SocialBadgingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.viewmodel.SocialBadgingViewModel.a.C0618a> r2) {
                    r0 = this;
                    r0.f51536a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a r1 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a
                    com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = r0.f51536a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel.a.C0618a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = r1.f51536a
                    r2 = 1
                    r1.reload(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.n0 f51537a;

            /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0619a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f51538a;

                /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "SocialBadgingViewModel.kt", l = {50}, m = "emit")
                public static final class C0620a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f51539a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f51540b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel.a.b.C0619a f51541c;

                    public C0620a(com.apple.android.music.viewmodel.SocialBadgingViewModel.a.b.C0619a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f51541c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f51539a = r2
                            int r2 = r1.f51540b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f51540b = r2
                            com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a r2 = r1.f51541c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0619a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f51538a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.viewmodel.SocialBadgingViewModel.a.b.C0619a.C0620a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a$a r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel.a.b.C0619a.C0620a) r0
                        int r1 = r0.f51540b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f51540b = r1
                        goto L18
                    L13:
                        com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a$a r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f51539a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f51540b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L46
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        P9.a r6 = (P9.a) r6
                        com.apple.android.music.viewmodel.e r6 = r6.f15327a
                        com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED
                        if (r6 != r2) goto L46
                        r0.f51540b = r3
                        Qj.h r4 = r4.f51538a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.n0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f51537a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super P9.a> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a
                    r0.<init>(r2)
                    Qj.n0 r1 = r1.f51537a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(com.apple.android.music.viewmodel.SocialBadgingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.viewmodel.SocialBadgingViewModel.a> r2) {
                r0 = this;
                r0.f51535b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.viewmodel.SocialBadgingViewModel$a r1 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a
                com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = r0.f51535b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.viewmodel.SocialBadgingViewModel$a r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f51534a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L35
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b r1 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b
                r1.<init>(r6)
                com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a r6 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a
                com.apple.android.music.viewmodel.SocialBadgingViewModel r3 = r5.f51535b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f51534a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel f51542a;

        public c(com.apple.android.music.viewmodel.SocialBadgingViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f51542a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getTAG$cp()
                com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r2.f51542a
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                bi.y r1 = p042bi.y.f36259a
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$loadSocialBadgingMap$1", f = "SocialBadgingViewModel.kt", l = {87, 93}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel f51545c;

        public d(com.apple.android.music.viewmodel.SocialBadgingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.viewmodel.SocialBadgingViewModel.d> r2) {
                r0 = this;
                r0.f51545c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.viewmodel.SocialBadgingViewModel$d r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$d
                com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = r1.f51545c
                r0.<init>(r1, r3)
                r0.f51544b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.viewmodel.SocialBadgingViewModel$d r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f51543a
                com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r12.f51545c
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r4) goto L16
                java.lang.Object r12 = r12.f51544b
                Nj.G r12 = (Nj.G) r12
                p020ai.r.b(r13)
                goto L62
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1e:
                java.lang.Object r1 = r12.f51544b
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r13)
                goto L39
            L26:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f51544b
                r1 = r13
                Nj.G r1 = (Nj.G) r1
                r12.f51544b = r1
                r12.f51543a = r3
                java.lang.Object r13 = p202ja.T0.g(r12)
                if (r13 != r0) goto L39
                goto L61
            L39:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 != 0) goto L44
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L44:
                com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getTAG$cp()
                lb.b r13 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r13 = r13.d()
                java.lang.String r13 = r13.storeFrontLanguageOrDefault()
                w9.a r3 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMMediaApi(r2)
                r12.f51544b = r1
                r12.f51543a = r4
                java.lang.Object r13 = r3.A(r13, r12)
                if (r13 != r0) goto L62
            L61:
                return r0
            L62:
                com.apple.android.music.mediaapi.repository.MediaApiSocialResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiSocialResponse) r13
                r12 = 0
                if (r13 == 0) goto L14e
                com.apple.android.music.mediaapi.models.internals.ResultsResponse r0 = r13.getResults()
                if (r0 == 0) goto L14e
                java.util.Map r0 = r0.getBadgingMap()
                if (r0 == 0) goto L14e
                java.util.Map r13 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingMergeMap$p(r2)
                java.util.Map r13 = p042bi.H.z(r13)
                java.util.Map r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingMergeMap$p(r2)
                r1.clear()
                java.util.Map r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMProfileIdToAdamIdsBackMap$p(r2)
                r1.clear()
                java.util.Set r0 = r0.entrySet()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Map r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingMergeMap$p(r2)
                java.util.Iterator r0 = r0.iterator()
            L97:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L13b
                java.lang.Object r3 = r0.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r4 = r3.getKey()
                java.lang.Object r4 = r13.get(r4)
                java.util.List r4 = (java.util.List) r4
                if (r4 == 0) goto Le1
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                r5 = 10
                int r5 = p042bi.p.A(r4, r5)
                int r5 = p042bi.G.n(r5)
                r6 = 16
                if (r5 >= r6) goto Lc0
                r5 = r6
            Lc0:
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>(r5)
                java.util.Iterator r4 = r4.iterator()
            Lc9:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto Le2
                java.lang.Object r5 = r4.next()
                com.apple.android.music.utils.t0 r5 = (com.apple.android.music.utils.C4175t0) r5
                F r7 = r5.f51435a
                java.lang.String r7 = (java.lang.String) r7
                java.io.Serializable r5 = r5.f51436b
                com.apple.android.music.mediaapi.models.SocialProfile r5 = (com.apple.android.music.mediaapi.models.SocialProfile) r5
                r6.put(r7, r5)
                goto Lc9
            Le1:
                r6 = r12
            Le2:
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.lang.Object r5 = r3.getValue()
                java.lang.Object[] r5 = (java.lang.Object[]) r5
                int r7 = r5.length
                r8 = 0
            Lef:
                if (r8 >= r7) goto L125
                r9 = r5[r8]
                java.lang.String r9 = (java.lang.String) r9
                com.apple.android.music.utils.t0 r10 = new com.apple.android.music.utils.t0
                if (r6 == 0) goto L100
                java.lang.Object r11 = r6.get(r9)
                com.apple.android.music.mediaapi.models.SocialProfile r11 = (com.apple.android.music.mediaapi.models.SocialProfile) r11
                goto L101
            L100:
                r11 = r12
            L101:
                r10.<init>(r11, r9)
                r4.add(r10)
                java.util.Map r10 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMProfileIdToAdamIdsBackMap$p(r2)
                java.lang.Object r11 = r10.get(r9)
                if (r11 != 0) goto L119
                java.util.ArrayList r11 = new java.util.ArrayList
                r11.<init>()
                r10.put(r9, r11)
            L119:
                java.util.List r11 = (java.util.List) r11
                java.lang.Object r9 = r3.getKey()
                r11.add(r9)
                int r8 = r8 + 1
                goto Lef
            L125:
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.Object r3 = r3.getKey()
                r5.<init>(r3, r4)
                java.lang.Object r3 = r5.getFirst()
                java.lang.Object r4 = r5.getSecond()
                r1.put(r3, r4)
                goto L97
            L13b:
                androidx.lifecycle.MutableLiveData r13 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingResult(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                java.util.Map r2 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingMergeMap$p(r2)
                r0.<init>(r1, r2, r12)
                r13.postValue(r0)
                goto L17d
            L14e:
                java.lang.Exception r0 = new java.lang.Exception
                if (r13 == 0) goto L156
                com.apple.android.music.mediaapi.models.internals.ResultsResponse r12 = r13.getResults()
            L156:
                java.lang.StringBuilder r13 = new java.lang.StringBuilder
                java.lang.String r1 = "Unable to find a badging map in the response: "
                r13.<init>(r1)
                r13.append(r12)
                java.lang.String r12 = r13.toString()
                r0.<init>(r12)
                com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getTAG$cp()
                r0.getMessage()
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingResult(r2)
                com.apple.android.music.common.T0 r13 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                bi.y r2 = p042bi.y.f36259a
                r13.<init>(r1, r2, r0)
                r12.postValue(r13)
            L17d:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel f51546a;

        public e(com.apple.android.music.viewmodel.SocialBadgingViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f51546a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getTAG$cp()
                com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r2.f51546a
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.NETWORK_FAIL
                bi.y r1 = p042bi.y.f36259a
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$lookupSocialProfiles$1", f = "SocialBadgingViewModel.kt", l = {145}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.SocialBadgingViewModel f51548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.Collection<java.lang.String> f51549c;

        public f(com.apple.android.music.viewmodel.SocialBadgingViewModel r1, java.util.Collection<java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.viewmodel.SocialBadgingViewModel.f> r3) {
                r0 = this;
                r0.f51548b = r1
                r0.f51549c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.viewmodel.SocialBadgingViewModel$f r2 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$f
                com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = r1.f51548b
                java.util.Collection<java.lang.String> r1 = r1.f51549c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.viewmodel.SocialBadgingViewModel$f r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f51547a
                com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r11.f51548b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r12)
                goto L3b
            Lf:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L17:
                p020ai.r.b(r12)
                lb.b r12 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r12 = r12.d()
                java.lang.String r12 = r12.storeFrontLanguageOrDefault()
                w9.a r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMMediaApi(r2)
                java.util.Collection<java.lang.String> r4 = r11.f51549c
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Set r4 = p042bi.v.R0(r4)
                r11.f51547a = r3
                java.lang.Object r12 = r1.i(r4, r12, r11)
                if (r12 != r0) goto L3b
                return r0
            L3b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
                kotlin.jvm.internal.B r11 = new kotlin.jvm.internal.B
                r11.<init>()
                r0 = 0
                if (r12 == 0) goto Lba
                com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getData()
                if (r12 == 0) goto Lba
                int r1 = r12.length
                r4 = 0
            L4d:
                if (r4 >= r1) goto Lba
                r5 = r12[r4]
                java.util.Map r6 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMProfileIdToAdamIdsBackMap$p(r2)
                java.lang.String r7 = r5.getId()
                java.lang.Object r6 = r6.get(r7)
                java.util.List r6 = (java.util.List) r6
                if (r6 == 0) goto Lb7
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L67:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto Lb7
                java.lang.Object r7 = r6.next()
                java.lang.String r7 = (java.lang.String) r7
                java.util.Map r8 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingMergeMap$p(r2)
                java.lang.Object r7 = r8.get(r7)
                java.util.List r7 = (java.util.List) r7
                if (r7 == 0) goto L67
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.Iterator r7 = r7.iterator()
            L85:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L67
                java.lang.Object r8 = r7.next()
                com.apple.android.music.utils.t0 r8 = (com.apple.android.music.utils.C4175t0) r8
                F r9 = r8.f51435a
                java.lang.String r9 = (java.lang.String) r9
                java.lang.String r10 = r5.getId()
                boolean r9 = r9.equals(r10)
                if (r9 == 0) goto L85
                boolean r9 = r5 instanceof com.apple.android.music.mediaapi.models.SocialProfile
                if (r9 == 0) goto La7
                r9 = r5
                com.apple.android.music.mediaapi.models.SocialProfile r9 = (com.apple.android.music.mediaapi.models.SocialProfile) r9
                goto La8
            La7:
                r9 = r0
            La8:
                if (r9 == 0) goto Lb3
                com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getTAG$cp()
                r9.getId()
                r11.f62965a = r3
                goto Lb4
            Lb3:
                r9 = r0
            Lb4:
                r8.f51436b = r9
                goto L85
            Lb7:
                int r4 = r4 + 1
                goto L4d
            Lba:
                boolean r11 = r11.f62965a
                if (r11 == 0) goto Ld0
                androidx.lifecycle.MutableLiveData r11 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingResult(r2)
                com.apple.android.music.common.T0 r12 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                java.util.Map r2 = com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getMSocialBadgingMergeMap$p(r2)
                r12.<init>(r1, r2, r0)
                r11.postValue(r12)
            Ld0:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.viewmodel.SocialBadgingViewModel.access$getTAG$cp()
                return
        }
    }

    static {
            com.apple.android.music.viewmodel.SocialBadgingViewModel$b r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$b
            r0.<init>()
            com.apple.android.music.viewmodel.SocialBadgingViewModel.Companion = r0
            return
    }

    public SocialBadgingViewModel(android.app.Application r5) {
            r4 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>(r5)
            Nj.D$a r5 = Nj.D.a.f13561a
            com.apple.android.music.viewmodel.SocialBadgingViewModel$g r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$g
            r0.<init>(r5)
            u3.a r5 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.viewmodel.SocialBadgingViewModel$a r1 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$a
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 2
            Nj.J0 r5 = Nj.C1699g.c(r5, r0, r2, r1, r3)
            r4.socialJob = r5
            N0.i r5 = new N0.i
            r0 = 3
            r5.<init>(r0)
            ai.t r5 = p020ai.l.b(r5)
            r4.mMediaApi$delegate = r5
            F7.f r5 = new F7.f
            r0 = 11
            r5.<init>(r4, r0)
            ai.t r5 = p020ai.l.b(r5)
            r4.mSocialBadgingResult$delegate = r5
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Map r5 = java.util.Collections.synchronizedMap(r5)
            java.lang.String r0 = "synchronizedMap(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r4.mSocialBadgingMergeMap = r5
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Map r5 = java.util.Collections.synchronizedMap(r5)
            kotlin.jvm.internal.l.f(r5, r0)
            r4.mProfileIdToAdamIdsBackMap = r5
            return
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData a(com.apple.android.music.viewmodel.SocialBadgingViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = mSocialBadgingResult_delegate$lambda$3(r0)
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMMediaApi(com.apple.android.music.viewmodel.SocialBadgingViewModel r0) {
            w9.a r0 = r0.getMMediaApi()
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getMProfileIdToAdamIdsBackMap$p(com.apple.android.music.viewmodel.SocialBadgingViewModel r0) {
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r0.mProfileIdToAdamIdsBackMap
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getMSocialBadgingMergeMap$p(com.apple.android.music.viewmodel.SocialBadgingViewModel r0) {
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.utils.t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r0 = r0.mSocialBadgingMergeMap
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMSocialBadgingResult(com.apple.android.music.viewmodel.SocialBadgingViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMSocialBadgingResult()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.viewmodel.SocialBadgingViewModel.TAG
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a b() {
            w9.a r0 = mMediaApi_delegate$lambda$1()
            return r0
    }

    private final p455w9.InterfaceC6589a getMMediaApi() {
            r0 = this;
            ai.k r0 = r0.mMediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.Map<java.lang.String, java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>>>> getMSocialBadgingResult() {
            r0 = this;
            ai.k r0 = r0.mSocialBadgingResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final void loadSocialBadgingMap() {
            r4 = this;
            com.apple.android.music.viewmodel.SocialBadgingViewModel$c r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$c
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.viewmodel.SocialBadgingViewModel$d r2 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$d
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    private static final p455w9.InterfaceC6589a mMediaApi_delegate$lambda$1() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mSocialBadgingResult_delegate$lambda$3(com.apple.android.music.viewmodel.SocialBadgingViewModel r1) {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.loadSocialBadgingMap()
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.Map<java.lang.String, java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>>>> getSocialBadgingLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMSocialBadgingResult()
            return r0
    }

    public final void lookupSocialProfiles(java.util.Collection<java.lang.String> r5) {
            r4 = this;
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.viewmodel.SocialBadgingViewModel$e r0 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$e
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.viewmodel.SocialBadgingViewModel$f r2 = new com.apple.android.music.viewmodel.SocialBadgingViewModel$f
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Nj.r0 r0 = r2.socialJob
            r1 = 0
            if (r0 == 0) goto Lb
            r0.a(r1)
        Lb:
            r2.socialJob = r1
            return
    }

    public final void reload(boolean r1) {
            r0 = this;
            r0.loadSocialBadgingMap()
            return
    }
}
