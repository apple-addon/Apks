package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;", "state", "", "shouldLeave", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilySetupFragment extends p033b9.Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43395e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43396d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$ScreenContent$1$1", f = "FamilySetupFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43397a;

        public a(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.FamilySetupFragment.a> r2) {
                r0 = this;
                r0.f43397a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$a r1 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$a
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r0 = r0.f43397a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$a r0 = (com.apple.android.music.icloud2.fragment.FamilySetupFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.f43395e
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r1 = r1.f43397a
                com.apple.android.music.icloud2.model.FamilySetupViewModel r2 = r1.x1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.t1()
                r2.checkEligibility(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$ScreenContent$2$1", f = "FamilySetupFragment.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43399b;

        public b(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f43398a = r1
                r0.f43399b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$b r2 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$b
                z0.t0 r0 = r1.f43399b
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r1 = r1.f43398a
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$b r0 = (com.apple.android.music.icloud2.fragment.FamilySetupFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                z0.t0 r2 = r1.f43399b
                int r0 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.f43395e
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L1a
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r1 = r1.f43398a
                r1.y1()
            L1a:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r4 = this;
                java.lang.Object r4 = r4.receiver
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r4 = (com.apple.android.music.icloud2.fragment.FamilySetupFragment) r4
                int r0 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.f43395e
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r4.t1()
                java.lang.String r0 = r0.getBAG_VALUE_FAMILY_SETUP_LEARN_MORE()
                android.content.Intent r1 = new android.content.Intent
                android.content.Context r2 = r4.requireContext()
                java.lang.Class<com.apple.android.music.common.activity.StaticHtmlActivity> r3 = com.apple.android.music.common.activity.StaticHtmlActivity.class
                r1.<init>(r2, r3)
                java.lang.String r2 = "settings_detail_page_type"
                r1.putExtra(r2, r0)
                java.lang.String r2 = "key_webview_url"
                r1.putExtra(r2, r0)
                r4.startActivity(r1)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$onViewCreated$1", f = "FamilySetupFragment.kt", l = {70}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43401b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$onViewCreated$1$1", f = "FamilySetupFragment.kt", l = {71}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f43402a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43403b;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0520a implements Qj.InterfaceC1833h, kotlin.jvm.internal.InterfaceC5264h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43404a;

                public C0520a(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f43404a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                        r7 = this;
                        com.apple.android.music.icloud2.model.FamilySetupViewModel$b r8 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.b) r8
                        int r9 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.f43395e
                        com.apple.android.music.icloud2.fragment.FamilySetupFragment r2 = r7.f43404a
                        r2.getClass()
                        com.apple.android.music.icloud2.model.FamilySetupViewModel$b$a r7 = com.apple.android.music.icloud2.model.FamilySetupViewModel.b.a.f43556a
                        boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
                        if (r7 == 0) goto L15
                        r2.y1()
                        goto L2f
                    L15:
                        boolean r7 = r8 instanceof com.apple.android.music.icloud2.model.FamilySetupViewModel.b.C0524b
                        if (r7 == 0) goto L34
                        com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b r8 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.b.C0524b) r8
                        java.lang.String r7 = r8.f43557a
                        b9.S r0 = new b9.S
                        java.lang.Class<com.apple.android.music.icloud2.fragment.FamilySetupFragment> r3 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.class
                        java.lang.String r4 = "finish"
                        r1 = 0
                        java.lang.String r5 = "finish()V"
                        r6 = 0
                        r0.<init>(r1, r2, r3, r4, r5, r6)
                        java.lang.String r8 = r8.f43558b
                        r2.w1(r7, r8, r0)
                    L2f:
                        kotlin.Unit r7 = kotlin.Unit.f62964a
                        fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
                        return r7
                    L34:
                        ai.n r7 = new ai.n
                        r7.<init>()
                        throw r7
                }

                public final boolean equals(java.lang.Object r3) {
                        r2 = this;
                        boolean r0 = r3 instanceof Qj.InterfaceC1833h
                        r1 = 0
                        if (r0 == 0) goto L18
                        boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
                        if (r0 == 0) goto L18
                        ai.f r2 = r2.getFunctionDelegate()
                        kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
                        ai.f r3 = r3.getFunctionDelegate()
                        boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                        return r2
                    L18:
                        return r1
                }

                @Override // kotlin.jvm.internal.InterfaceC5264h
                public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
                        r7 = this;
                        kotlin.jvm.internal.a r0 = new kotlin.jvm.internal.a
                        java.lang.String r5 = "onCreateOutcome(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$FamilySetupOutcome;)V"
                        r6 = 4
                        r1 = 2
                        com.apple.android.music.icloud2.fragment.FamilySetupFragment r2 = r7.f43404a
                        java.lang.Class<com.apple.android.music.icloud2.fragment.FamilySetupFragment> r3 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.class
                        java.lang.String r4 = "onCreateOutcome"
                        r0.<init>(r1, r2, r3, r4, r5, r6)
                        return r0
                }

                public final int hashCode() {
                        r0 = this;
                        ai.f r0 = r0.getFunctionDelegate()
                        int r0 = r0.hashCode()
                        return r0
                }
            }

            public a(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.FamilySetupFragment.d.a> r2) {
                    r0 = this;
                    r0.f43403b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a r1 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a
                    com.apple.android.music.icloud2.fragment.FamilySetupFragment r0 = r0.f43403b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a r0 = (com.apple.android.music.icloud2.fragment.FamilySetupFragment.d.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f43402a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L32
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    int r5 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.f43395e
                    com.apple.android.music.icloud2.fragment.FamilySetupFragment r5 = r4.f43403b
                    com.apple.android.music.icloud2.model.FamilySetupViewModel r1 = r5.x1()
                    Qj.g r1 = r1.getCreateOutcome()
                    com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a$a r3 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a$a
                    r3.<init>(r5)
                    r4.f43402a = r2
                    java.lang.Object r4 = r1.collect(r3, r4)
                    if (r4 != r0) goto L32
                    return r0
                L32:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public d(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.FamilySetupFragment.d> r2) {
                r0 = this;
                r0.f43401b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$d r1 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$d
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r0 = r0.f43401b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$d r0 = (com.apple.android.music.icloud2.fragment.FamilySetupFragment.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f43400a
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
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r7 = r6.f43401b
                androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a r4 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a
                r5 = 0
                r4.<init>(r7, r5)
                r6.f43400a = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43405a;

        public e(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1) {
                r0 = this;
                r0.f43405a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r0 = r0.f43405a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment.e f43406a;

        public f(com.apple.android.music.icloud2.fragment.FamilySetupFragment.e r1) {
                r0 = this;
                r0.f43406a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilySetupFragment$e r0 = r0.f43406a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43407a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f43407a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43407a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43408a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f43408a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43408a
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilySetupFragment f43409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43410b;

        public i(com.apple.android.music.icloud2.fragment.FamilySetupFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43409a = r1
                r0.f43410b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43410b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.icloud2.fragment.FamilySetupFragment r2 = r2.f43409a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public FamilySetupFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$e r0 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$e
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$f r2 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.icloud2.model.FamilySetupViewModel> r2 = com.apple.android.music.icloud2.model.FamilySetupViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$g r2 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$g
            r2.<init>(r0)
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$h r3 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$h
            r3.<init>(r0)
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$i r4 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$i
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f43396d = r0
            return
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            androidx.lifecycle.C r2 = r1.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            androidx.lifecycle.x r2 = E.a.g(r2)
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$d r3 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$d
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r29, int r30) {
            r28 = this;
            r2 = r28
            r7 = r29
            r0 = -1398018280(0xffffffffacabef18, float:-4.886657E-12)
            r7.P(r0)
            com.apple.android.music.icloud2.model.FamilySetupViewModel r0 = r2.x1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r0 = p333q3.b.c(r0, r7)
            com.apple.android.music.icloud2.model.FamilySetupViewModel r1 = r2.x1()
            Qj.x0 r1 = r1.getNavigateToFamilyInfo()
            z0.t0 r1 = p333q3.b.c(r1, r7)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r4 = -2060823254(0xffffffff852a552a, float:-8.009004E-36)
            r7.P(r4)
            boolean r4 = r7.C(r2)
            java.lang.Object r5 = r7.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            r14 = 0
            if (r4 != 0) goto L39
            if (r5 != r13) goto L41
        L39:
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$a r5 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$a
            r5.<init>(r2, r14)
            r7.t(r5)
        L41:
            oi.p r5 = (p308oi.p) r5
            r7.J()
            p506z0.V.g(r3, r5, r7)
            java.lang.Object r3 = r1.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.getClass()
            r4 = -2060817388(0xffffffff852a6c14, float:-8.0132124E-36)
            r7.P(r4)
            boolean r4 = r7.O(r1)
            boolean r5 = r7.C(r2)
            r4 = r4 | r5
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L69
            if (r5 != r13) goto L71
        L69:
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$b r5 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$b
            r5.<init>(r2, r1, r14)
            r7.t(r5)
        L71:
            oi.p r5 = (p308oi.p) r5
            r7.J()
            p506z0.V.g(r3, r5, r7)
            O0.i$a r1 = O0.i.a.f14365a
            r15 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r1, r15)
            O0.e r4 = O0.c.a.f14339a
            r5 = 0
            m1.a0 r4 = S.C2076l.d(r4, r5)
            long r8 = r7.m()
            int r6 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r7.q()
            O0.i r3 = O0.h.c(r3, r7)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r7.k()
            if (r10 == 0) goto L2da
            r7.G()
            boolean r10 = r7.g()
            if (r10 == 0) goto Lb2
            r7.H(r9)
            goto Lb5
        Lb2:
            r7.r()
        Lb5:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r10, r7)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r4, r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r6, r8)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r6)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r11, r7)
            mh.w r3 = Gj.f.m(r7)
            O0.i r12 = S.C2062f1.d(r1, r15)
            r14 = 0
            r5 = 6
            O0.i r12 = Gj.f.k(r12, r3, r14, r5)
            K.p1 r5 = K.i1.b(r7)
            r15 = 1
            O0.i r18 = K.i1.c(r12, r5, r15, r15)
            Sb.v r5 = Sb.C2298v.f20504a
            r5.getClass()
            r5 = 48
            S.T0 r12 = Sb.C2298v.d(r14, r7, r5, r15)
            r21 = 0
            float r12 = r12.f18673e
            r19 = 0
            r20 = 0
            r23 = 7
            r22 = r12
            O0.i r12 = S.O0.j(r18, r19, r20, r21, r22, r23)
            O0.e$a r15 = O0.c.a.f14351n
            S.e$l r14 = S.C2057e.f18733c
            S.z r5 = S.C2099x.a(r14, r15, r7, r5)
            long r14 = r7.m()
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r7.q()
            O0.i r12 = O0.h.c(r12, r7)
            z0.c r20 = r7.k()
            if (r20 == 0) goto L2d5
            r7.G()
            boolean r20 = r7.g()
            if (r20 == 0) goto L12f
            r7.H(r9)
            goto L132
        L12f:
            r7.r()
        L132:
            p506z0.H1.c(r5, r10, r7)
            p506z0.H1.c(r15, r4, r7)
            F9.k.e(r14, r7, r8, r7, r6)
            p506z0.H1.c(r12, r11, r7)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r1, r4)
            r4 = 1066192077(0x3f8ccccd, float:1.1)
            r6 = 0
            O0.i r5 = S.J0.a(r5, r4, r6)
            r4 = 2131231891(0x7f080493, float:1.8079876E38)
            r8 = 6
            Z0.c r4 = p411u1.c.a(r4, r7, r8)
            m1.k$a$a r7 = p252m1.InterfaceC5453k.a.f64979a
            r8 = 0
            r9 = 0
            r10 = r3
            r3 = r4
            r4 = 0
            r16 = r6
            r6 = 0
            r11 = 25016(0x61b8, float:3.5055E-41)
            r12 = 104(0x68, float:1.46E-43)
            r14 = r10
            r10 = r29
            K.A0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r7 = r10
            r3 = 2132018511(0x7f14054f, float:1.967533E38)
            java.lang.String r3 = O1.q.s(r7, r3)
            z0.E1 r10 = Rb.n.f17010e
            java.lang.Object r4 = r7.y(r10)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35701d
            r11 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r6 = E1.M.f(r7, r11)
            r8 = 0
            r9 = 4
            r5 = 0
            p033b9.U.a(r3, r4, r5, r6, r7, r8, r9)
            r3 = 2132018237(0x7f14043d, float:1.9674775E38)
            java.lang.String r3 = O1.q.s(r7, r3)
            java.lang.Object r4 = r7.y(r10)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.l
            r8 = 0
            r9 = 12
            r5 = 0
            r6 = 0
            p033b9.U.a(r3, r4, r5, r6, r7, r8, r9)
            r3 = 2132018545(0x7f140571, float:1.96754E38)
            java.lang.String r3 = O1.q.s(r7, r3)
            java.lang.Object r4 = r7.y(r10)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.l
            r8 = 0
            r9 = 12
            r5 = 0
            r6 = 0
            p033b9.U.a(r3, r4, r5, r6, r7, r8, r9)
            float r3 = E1.M.f(r7, r11)
            O0.i r3 = S.C2062f1.f(r1, r3)
            E1.M.c(r3, r7)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r1, r4)
            float r5 = E1.M.f(r7, r11)
            r6 = 2
            r8 = 0
            O0.i r5 = S.O0.h(r3, r5, r8, r6)
            r3 = 2132018073(0x7f140399, float:1.9674442E38)
            java.lang.String r3 = O1.q.s(r7, r3)
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r10 = r7.y(r9)
            bc.a r10 = (p036bc.a) r10
            r12 = r5
            long r4 = r10.f35623J
            java.lang.Object r10 = r7.y(r9)
            bc.a r10 = (p036bc.a) r10
            r15 = r9
            long r8 = r10.f35624K
            r10 = -1473451880(0xffffffffa82ce898, float:-9.598354E-15)
            r7.P(r10)
            boolean r10 = r7.O(r0)
            boolean r17 = r7.C(r2)
            r10 = r10 | r17
            java.lang.Object r6 = r7.A()
            if (r10 != 0) goto L203
            if (r6 != r13) goto L20b
        L203:
            b9.Q r6 = new b9.Q
            r6.<init>(r2, r0)
            r7.t(r6)
        L20b:
            oi.a r6 = (p308oi.a) r6
            r7.J()
            r10 = r11
            r11 = 0
            r7 = r8
            r26 = r4
            r4 = r10
            r9 = r26
            r5 = r12
            r12 = 0
            r20 = r4
            r4 = r6
            r6 = 0
            r21 = r14
            r14 = 12582912(0xc00000, float:1.7632415E-38)
            r22 = r15
            r15 = 72
            r23 = r0
            r16 = r13
            r24 = r21
            r25 = r22
            r0 = 1065353216(0x3f800000, float:1.0)
            r13 = r29
            Sb.C2293u1.a(r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15)
            r7 = r13
            r3 = 2131166477(0x7f07050d, float:1.79472E38)
            float r3 = E1.M.f(r7, r3)
            O0.i r3 = S.C2062f1.f(r1, r3)
            E1.M.c(r3, r7)
            O0.i r0 = S.C2062f1.e(r1, r0)
            r4 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r1 = E1.M.f(r7, r4)
            r3 = 2
            r8 = 0
            O0.i r8 = S.O0.h(r0, r1, r8, r3)
            r0 = 2132018638(0x7f1405ce, float:1.9675588E38)
            java.lang.String r9 = O1.q.s(r7, r0)
            r15 = r25
            java.lang.Object r0 = r7.y(r15)
            bc.a r0 = (p036bc.a) r0
            long r10 = r0.f35623J
            r0 = -1473424536(0xffffffffa82d5368, float:-9.621515E-15)
            r7.P(r0)
            boolean r0 = r7.C(r2)
            java.lang.Object r1 = r7.A()
            if (r0 != 0) goto L27a
            r0 = r16
            if (r1 != r0) goto L28b
        L27a:
            com.apple.android.music.icloud2.fragment.FamilySetupFragment$c r0 = new com.apple.android.music.icloud2.fragment.FamilySetupFragment$c
            java.lang.String r5 = "showLearnMore()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilySetupFragment> r3 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.class
            java.lang.String r4 = "showLearnMore"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.t(r0)
            r1 = r0
        L28b:
            vi.g r1 = (p445vi.g) r1
            r7.J()
            oi.a r1 = (p308oi.a) r1
            r2 = r8
            r8 = 0
            r0 = r9
            r9 = 0
            r3 = 0
            r6 = 0
            r4 = r10
            r11 = 0
            r12 = 232(0xe8, float:3.25E-43)
            r10 = r29
            Sb.C2293u1.a(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            r7 = r10
            r7.u()
            r0 = 2036682855(0x79655067, float:7.441667E34)
            r7.P(r0)
            java.lang.Object r0 = r23.getValue()
            com.apple.android.music.icloud2.model.FamilySetupViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel.c) r0
            boolean r0 = r0.f43560b
            if (r0 == 0) goto L2bc
            r0 = 0
            r1 = 1
            r6 = 0
            Sb.E1.a(r0, r7, r6, r1)
        L2bc:
            r7.J()
            z0.E1 r0 = Rb.n.f17007b
            r14 = r24
            z0.P0 r0 = r0.b(r14)
            H0.h r1 = p033b9.F.f35410a
            r2 = 56
            p506z0.F.a(r0, r1, r7, r2)
            r7.u()
            r7.J()
            return
        L2d5:
            r0 = 0
            Nj.K.g()
            throw r0
        L2da:
            r0 = r14
            Nj.K.g()
            throw r0
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r8) {
            r7 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.icloud2.model.FamilySetupViewModel r0 = r7.x1()
            r0.onRequestFailed()
            boolean r0 = r8 instanceof com.apple.android.music.common.viewmodel.a.b
            if (r0 == 0) goto L3e
            com.apple.android.music.ui.modal.V r1 = new com.apple.android.music.ui.modal.V
            com.apple.android.music.common.viewmodel.a$b r8 = (com.apple.android.music.common.viewmodel.a.b) r8
            com.apple.android.music.ui.modal.V$b r0 = new com.apple.android.music.ui.modal.V$b
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r7.getString(r2)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            Sa.o r3 = new Sa.o
            r4 = 3
            r3.<init>(r7, r4)
            r4 = 2
            r0.<init>(r2, r3, r4)
            java.util.List r4 = Bd.c.l(r0)
            java.lang.String r3 = r8.f42147b
            r5 = 0
            java.lang.String r2 = r8.f42146a
            r6 = 56
            r1.<init>(r2, r3, r4, r5, r6)
            r7.showAlertDialog(r1)
            return
        L3e:
            super.u1(r8)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r4) {
            r3 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.icloud2.model.FamilySetupViewModel r0 = r3.x1()
            r0.onRequestFailed()
            boolean r0 = r4 instanceof com.apple.android.music.common.viewmodel.a.h
            if (r0 == 0) goto L2c
            com.apple.android.music.common.viewmodel.a$h r4 = (com.apple.android.music.common.viewmodel.a.h) r4
            r0 = 0
            Y8.a r4 = r4.f42155a
            if (r4 == 0) goto L1c
            java.lang.String r1 = r4.c()
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r4 == 0) goto L23
            java.lang.String r0 = r4.b()
        L23:
            Ba.k0 r4 = new Ba.k0
            r2 = 1
            r4.<init>(r2)
            r3.w1(r1, r0, r4)
        L2c:
            return
    }

    public final com.apple.android.music.icloud2.model.FamilySetupViewModel x1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43396d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.icloud2.model.FamilySetupViewModel r0 = (com.apple.android.music.icloud2.model.FamilySetupViewModel) r0
            return r0
    }

    public final void y1() {
            r11 = this;
            O4.w r0 = E1.M.g(r11)
            O4.L r1 = new O4.L
            r2 = 1
            r3 = 0
            r4 = 2131362769(0x7f0a03d1, float:1.8345328E38)
            r5 = 1
            r6 = 0
            r7 = -1
            r8 = r7
            r9 = r7
            r10 = r7
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = 0
            r4 = 0
            r3 = r1
            r1 = 2131362764(0x7f0a03cc, float:1.8345318E38)
            r5 = 10
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }
}
