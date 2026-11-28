package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0017²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/SettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "isNetworkAvailable", "", "crossFadeSummary", "downloadLocationSummary", "isSpatialAudioAvailable", "isSpatialAudioEnabled", "isSpatialAudioDownloadEnabled", "isListeningHistoryEnabled", "isPinsDownloadEnabled", "isPinsDownloadRowEnabled", "isAddFavoritesToLibraryEnabled", "isAddPlaylistSongsToLibraryEnabled", "isMediaLibraryReady", "isSpatialAudioConfirmShown", "Lcom/apple/android/music/settings2/model/PinViewModel$a;", "pinState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f49489Y = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Aa.f f49490H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final G5.e f49491L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final L0.g f49492M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Ba.J f49493Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.settings2.fragment.E f49494T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Ba.M f49495U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Aa.n f49496V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final R4.n f49497W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Ba.P f49498X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O4.L f49502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vb.A0 f49503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F7.r f49504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O4.A f49505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O4.B f49506h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Aa.a f49507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final S.M0 f49508k;
    public final K.k1 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final K.l1 f49509x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Aa.e f49510y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
                r0.dismissSpatialAudioConfirm()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49511a;

        public b(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49511a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
                r14 = this;
                r6 = r15
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r15 = r16
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r15 = r15 & 3
                r0 = 2
                if (r15 != r0) goto L1b
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1b
            L17:
                r6.I()
                goto L61
            L1b:
                r15 = 2132019543(0x7f140957, float:1.9677424E38)
                java.lang.String r0 = O1.q.s(r6, r15)
                int r15 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
                com.apple.android.music.settings2.fragment.SettingsFragment r14 = r14.f49511a
                com.apple.android.music.settings2.model.SettingsViewModel r9 = r14.t1()
                r14 = -960508919(0xffffffffc6bfcc09, float:-24550.018)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                if (r14 != 0) goto L3e
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r15 != r14) goto L4f
            L3e:
                com.apple.android.music.settings2.fragment.F r7 = new com.apple.android.music.settings2.fragment.F
                java.lang.String r12 = "confirmSpatialAudioEnabled()V"
                r13 = 0
                r8 = 0
                java.lang.Class<com.apple.android.music.settings2.model.SettingsViewModel> r10 = com.apple.android.music.settings2.model.SettingsViewModel.class
                java.lang.String r11 = "confirmSpatialAudioEnabled"
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L4f:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                r1 = r15
                oi.a r1 = (p308oi.a) r1
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L61:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49512a;

        public c(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49512a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
                r14 = this;
                r6 = r15
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r15 = r16
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r15 = r15 & 3
                r0 = 2
                if (r15 != r0) goto L1b
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1b
            L17:
                r6.I()
                goto L61
            L1b:
                r15 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r0 = O1.q.s(r6, r15)
                int r15 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
                com.apple.android.music.settings2.fragment.SettingsFragment r14 = r14.f49512a
                com.apple.android.music.settings2.model.SettingsViewModel r9 = r14.t1()
                r14 = -960500887(0xffffffffc6bfeb69, float:-24565.705)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                if (r14 != 0) goto L3e
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r15 != r14) goto L4f
            L3e:
                com.apple.android.music.settings2.fragment.G r7 = new com.apple.android.music.settings2.fragment.G
                java.lang.String r12 = "dismissSpatialAudioConfirm()V"
                r13 = 0
                r8 = 0
                java.lang.Class<com.apple.android.music.settings2.model.SettingsViewModel> r10 = com.apple.android.music.settings2.model.SettingsViewModel.class
                java.lang.String r11 = "dismissSpatialAudioConfirm"
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L4f:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                r1 = r15
                oi.a r1 = (p308oi.a) r1
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L61:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.PinViewModel r0 = (com.apple.android.music.settings2.model.PinViewModel) r0
                r0.dismiss()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onCreate$1", f = "SettingsFragment.kt", l = {65}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49514b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onCreate$1$1", f = "SettingsFragment.kt", l = {66}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49515a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49516b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0577a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49517a;

                public C0577a(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f49517a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        r1.getClass()
                        com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49517a
                        Vb.A0 r0 = r0.f49503e
                        r0.invoke(r1)
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        return r0
                }
            }

            public a(com.apple.android.music.settings2.fragment.SettingsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.SettingsFragment.e.a> r2) {
                    r0 = this;
                    r0.f49516b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.fragment.SettingsFragment$e$a r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$e$a
                    com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49516b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.fragment.SettingsFragment$e$a r0 = (com.apple.android.music.settings2.fragment.SettingsFragment.e.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f49515a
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
                    int r5 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
                    com.apple.android.music.settings2.fragment.SettingsFragment r5 = r4.f49516b
                    com.apple.android.music.settings2.model.SettingsViewModel r1 = r5.t1()
                    Qj.g r1 = r1.getSignInFinished()
                    com.apple.android.music.settings2.fragment.SettingsFragment$e$a$a r3 = new com.apple.android.music.settings2.fragment.SettingsFragment$e$a$a
                    r3.<init>(r5)
                    r4.f49515a = r2
                    java.lang.Object r4 = r1.collect(r3, r4)
                    if (r4 != r0) goto L32
                    return r0
                L32:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public e(com.apple.android.music.settings2.fragment.SettingsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.SettingsFragment.e> r2) {
                r0 = this;
                r0.f49514b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment$e r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$e
                com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49514b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.fragment.SettingsFragment$e r0 = (com.apple.android.music.settings2.fragment.SettingsFragment.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49513a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2b
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.settings2.fragment.SettingsFragment$e$a r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$e$a
                com.apple.android.music.settings2.fragment.SettingsFragment r3 = r5.f49514b
                r4 = 0
                r1.<init>(r3, r4)
                r5.f49513a = r2
                java.lang.Object r5 = androidx.lifecycle.P.b(r3, r6, r1, r5)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onSignInFinished$1$1", f = "SettingsFragment.kt", l = {214}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49519b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onSignInFinished$1$1$1", f = "SettingsFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f49520a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.settings2.fragment.SettingsFragment$f$a r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$f$a
                    r0 = 2
                    r1.<init>(r0, r3)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    r1.f49520a = r2
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.fragment.SettingsFragment$f$a r0 = (com.apple.android.music.settings2.fragment.SettingsFragment.f.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    boolean r1 = r1.f49520a
                    int r2 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
                    r1 = r1 ^ 1
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    return r1
            }
        }

        public f(com.apple.android.music.settings2.fragment.SettingsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.SettingsFragment.f> r2) {
                r0 = this;
                r0.f49519b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment$f r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$f
                com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49519b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.fragment.SettingsFragment$f r0 = (com.apple.android.music.settings2.fragment.SettingsFragment.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49518a
                com.apple.android.music.settings2.fragment.SettingsFragment r2 = r6.f49519b
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L18
                if (r1 != r4) goto L10
                p020ai.r.b(r7)
                goto L36
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                androidx.lifecycle.d0 r7 = r2.f49499a
                java.lang.Object r7 = r7.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r7 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r7
                Qj.g r7 = r7.getPrivacyPageVisible()
                com.apple.android.music.settings2.fragment.SettingsFragment$f$a r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$f$a
                r5 = 2
                r1.<init>(r5, r3)
                r6.f49518a = r4
                java.lang.Object r6 = com.apple.android.music.library3.Q0.w(r7, r1, r6)
                if (r6 != r0) goto L36
                return r0
            L36:
                boolean r6 = r2.isAdded()
                if (r6 == 0) goto L46
                O4.w r6 = E1.M.g(r2)
                r7 = 2131361927(0x7f0a0087, float:1.834362E38)
                r6.e(r7, r3, r3, r3)
            L46:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49521a;

        public g(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.f49521a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49521a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49522a;

        public h(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.f49522a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49522a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49523a;

        public i(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.f49523a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment r1 = r1.f49523a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49525b;

        public j(com.apple.android.music.settings2.fragment.SettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49524a = r1
                r0.f49525b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49525b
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
                com.apple.android.music.settings2.fragment.SettingsFragment r2 = r2.f49524a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49526a;

        public k(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.f49526a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49526a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment.k f49527a;

        public l(com.apple.android.music.settings2.fragment.SettingsFragment.k r1) {
                r0 = this;
                r0.f49527a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment$k r0 = r0.f49527a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49528a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f49528a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49528a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49529a;

        public n(p020ai.k r1) {
                r0 = this;
                r0.f49529a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49529a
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
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49531b;

        public o(com.apple.android.music.settings2.fragment.SettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49530a = r1
                r0.f49531b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49531b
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
                com.apple.android.music.settings2.fragment.SettingsFragment r2 = r2.f49530a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment f49532a;

        public p(com.apple.android.music.settings2.fragment.SettingsFragment r1) {
                r0 = this;
                r0.f49532a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment r0 = r0.f49532a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SettingsFragment.p f49533a;

        public q(com.apple.android.music.settings2.fragment.SettingsFragment.p r1) {
                r0 = this;
                r0.f49533a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SettingsFragment$p r0 = r0.f49533a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49534a;

        public r(p020ai.k r1) {
                r0 = this;
                r0.f49534a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49534a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49535a;

        public s(p020ai.k r1) {
                r0 = this;
                r0.f49535a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49535a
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

    public SettingsFragment() {
            r11 = this;
            r11.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel> r1 = com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.settings2.fragment.SettingsFragment$g r2 = new com.apple.android.music.settings2.fragment.SettingsFragment$g
            r2.<init>(r11)
            com.apple.android.music.settings2.fragment.SettingsFragment$h r3 = new com.apple.android.music.settings2.fragment.SettingsFragment$h
            r3.<init>(r11)
            com.apple.android.music.settings2.fragment.SettingsFragment$i r4 = new com.apple.android.music.settings2.fragment.SettingsFragment$i
            r4.<init>(r11)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r11, r1, r2, r3, r4)
            r11.f49499a = r1
            com.apple.android.music.settings2.fragment.SettingsFragment$k r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$k
            r1.<init>(r11)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.SettingsFragment$l r3 = new com.apple.android.music.settings2.fragment.SettingsFragment$l
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            java.lang.Class<com.apple.android.music.settings2.model.SettingsViewModel> r3 = com.apple.android.music.settings2.model.SettingsViewModel.class
            vi.d r3 = r0.b(r3)
            com.apple.android.music.settings2.fragment.SettingsFragment$m r4 = new com.apple.android.music.settings2.fragment.SettingsFragment$m
            r4.<init>(r1)
            com.apple.android.music.settings2.fragment.SettingsFragment$n r5 = new com.apple.android.music.settings2.fragment.SettingsFragment$n
            r5.<init>(r1)
            com.apple.android.music.settings2.fragment.SettingsFragment$o r6 = new com.apple.android.music.settings2.fragment.SettingsFragment$o
            r6.<init>(r11, r1)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r11, r3, r4, r5, r6)
            r11.f49500b = r1
            com.apple.android.music.settings2.fragment.SettingsFragment$p r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$p
            r1.<init>(r11)
            com.apple.android.music.settings2.fragment.SettingsFragment$q r3 = new com.apple.android.music.settings2.fragment.SettingsFragment$q
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            java.lang.Class<com.apple.android.music.settings2.model.PinViewModel> r2 = com.apple.android.music.settings2.model.PinViewModel.class
            vi.d r0 = r0.b(r2)
            com.apple.android.music.settings2.fragment.SettingsFragment$r r2 = new com.apple.android.music.settings2.fragment.SettingsFragment$r
            r2.<init>(r1)
            com.apple.android.music.settings2.fragment.SettingsFragment$s r3 = new com.apple.android.music.settings2.fragment.SettingsFragment$s
            r3.<init>(r1)
            com.apple.android.music.settings2.fragment.SettingsFragment$j r4 = new com.apple.android.music.settings2.fragment.SettingsFragment$j
            r4.<init>(r11, r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r11, r0, r2, r3, r4)
            r11.f49501c = r0
            O4.L r1 = new O4.L
            r5 = 0
            r6 = 0
            r2 = 1
            r3 = 0
            r4 = -1
            r7 = r4
            r8 = r4
            r9 = r4
            r10 = r4
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f49502d = r1
            Vb.A0 r0 = new Vb.A0
            r1 = 5
            r0.<init>(r11, r1)
            r11.f49503e = r0
            F7.r r0 = new F7.r
            r1 = 11
            r0.<init>(r11, r1)
            r11.f49504f = r0
            O4.A r0 = new O4.A
            r1 = 5
            r0.<init>(r11, r1)
            r11.f49505g = r0
            O4.B r0 = new O4.B
            r1 = 9
            r0.<init>(r11, r1)
            r11.f49506h = r0
            Aa.a r0 = new Aa.a
            r1 = 10
            r0.<init>(r11, r1)
            r11.f49507j = r0
            S.M0 r0 = new S.M0
            r1 = 13
            r0.<init>(r11, r1)
            r11.f49508k = r0
            K.k1 r0 = new K.k1
            r1 = 4
            r0.<init>(r11, r1)
            r11.l = r0
            K.l1 r0 = new K.l1
            r1 = 3
            r0.<init>(r11, r1)
            r11.f49509x = r0
            Aa.e r0 = new Aa.e
            r1 = 8
            r0.<init>(r11, r1)
            r11.f49510y = r0
            Aa.f r0 = new Aa.f
            r0.<init>(r11, r1)
            r11.f49490H = r0
            G5.e r0 = new G5.e
            r1 = 6
            r0.<init>(r11, r1)
            r11.f49491L = r0
            L0.g r0 = new L0.g
            r1 = 7
            r0.<init>(r11, r1)
            r11.f49492M = r0
            Ba.J r0 = new Ba.J
            r0.<init>(r11, r1)
            r11.f49493Q = r0
            com.apple.android.music.settings2.fragment.E r0 = new com.apple.android.music.settings2.fragment.E
            r1 = 0
            r0.<init>(r11, r1)
            r11.f49494T = r0
            Ba.M r0 = new Ba.M
            r1 = 6
            r0.<init>(r11, r1)
            r11.f49495U = r0
            Aa.n r0 = new Aa.n
            r1 = 1
            r0.<init>(r11, r1)
            r11.f49496V = r0
            R4.n r0 = new R4.n
            r1 = 8
            r0.<init>(r11, r1)
            r11.f49497W = r0
            Ba.P r0 = new Ba.P
            r1 = 7
            r0.<init>(r11, r1)
            r11.f49498X = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r45, int r46) {
            r44 = this;
            r0 = r44
            r7 = r45
            r1 = 84428496(0x50846d0, float:6.4076955E-36)
            r7.P(r1)
            com.apple.android.music.settings2.model.SettingsViewModel r1 = r0.t1()
            Qj.x0 r1 = r1.getPreferencesStateFlow()
            z0.t0 r1 = p333q3.b.c(r1, r7)
            Oa.e r2 = Oa.e.f14891a
            r2.getClass()
            Qj.l0 r2 = Oa.e.f14894d
            z0.t0 r2 = p333q3.b.c(r2, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r3 = r0.t1()
            Qj.x0 r3 = r3.getCrossFadeSummary()
            z0.t0 r3 = p333q3.b.c(r3, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r4 = r0.t1()
            Qj.x0 r4 = r4.getDownloadLocationSummary()
            z0.t0 r4 = p333q3.b.c(r4, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r5 = r0.t1()
            Qj.x0 r5 = r5.isSpatialAudioAvailable()
            z0.t0 r5 = p333q3.b.c(r5, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r6 = r0.t1()
            Qj.x0 r6 = r6.isSpatialAudioEnabled()
            z0.t0 r6 = p333q3.b.c(r6, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r8 = r0.t1()
            Qj.x0 r8 = r8.isSpatialAudioDownloadEnabled()
            z0.t0 r8 = p333q3.b.c(r8, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r9 = r0.t1()
            Qj.x0 r9 = r9.isListeningHistoryEnabled()
            z0.t0 r9 = p333q3.b.c(r9, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r10 = r0.t1()
            Qj.x0 r10 = r10.isPinsDownloadEnabled()
            z0.t0 r10 = p333q3.b.c(r10, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r11 = r0.t1()
            Qj.x0 r11 = r11.isPinsDownloadRowEnabled()
            z0.t0 r11 = p333q3.b.c(r11, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r12 = r0.t1()
            Qj.x0 r12 = r12.isAddFavoritesToLibraryEnabled()
            z0.t0 r12 = p333q3.b.c(r12, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r13 = r0.t1()
            Qj.x0 r13 = r13.isAddPlaylistSongsToLibraryEnabled()
            z0.t0 r13 = p333q3.b.c(r13, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r14 = r0.t1()
            Qj.x0 r14 = r14.isMediaLibraryReady()
            z0.t0 r14 = p333q3.b.c(r14, r7)
            com.apple.android.music.settings2.model.SettingsViewModel r15 = r0.t1()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r16 = r2.booleanValue()
            java.lang.Object r2 = r3.getValue()
            r33 = r2
            java.lang.String r33 = (java.lang.String) r33
            java.lang.Object r2 = r4.getValue()
            r37 = r2
            java.lang.String r37 = (java.lang.String) r37
            java.lang.Object r2 = r5.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r34 = r2.booleanValue()
            java.lang.Object r2 = r6.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r35 = r2.booleanValue()
            java.lang.Object r2 = r8.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r36 = r2.booleanValue()
            java.lang.Object r2 = r9.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r38 = r2.booleanValue()
            java.lang.Object r2 = r10.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r39 = r2.booleanValue()
            java.lang.Object r2 = r11.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r40 = r2.booleanValue()
            java.lang.Object r2 = r12.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r41 = r2.booleanValue()
            java.lang.Object r2 = r13.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r42 = r2.booleanValue()
            java.lang.Object r2 = r14.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r43 = r2.booleanValue()
            O4.B r2 = r0.f49506h
            Ba.J r3 = r0.f49493Q
            Ba.M r4 = r0.f49495U
            K.k1 r5 = r0.l
            K.l1 r6 = r0.f49509x
            Aa.e r8 = r0.f49510y
            Aa.f r9 = r0.f49490H
            S.M0 r10 = r0.f49508k
            Aa.n r11 = r0.f49496V
            R4.n r12 = r0.f49497W
            Ba.P r13 = r0.f49498X
            F7.r r14 = r0.f49504f
            r46 = r1
            O4.A r1 = r0.f49505g
            r29 = r1
            G5.e r1 = r0.f49491L
            r30 = r1
            L0.g r1 = r0.f49492M
            r31 = r1
            Aa.a r1 = r0.f49507j
            r32 = r1
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r14
            java.util.List r1 = r15.getPreferenceItems(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            java.lang.Object r2 = r46.getValue()
            r4 = r2
            O2.e r4 = (O2.e) r4
            com.apple.android.music.settings2.model.SettingsViewModel r2 = r0.t1()
            ja.E0 r2 = r2.getSettingsManager()
            r3 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r5 = O1.q.s(r7, r3)
            r8 = 0
            r9 = 0
            r3 = 0
            r6 = 0
            r7 = 0
            r11 = 0
            r12 = 484(0x1e4, float:6.78E-43)
            r10 = r45
            Sb.C2253o2.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r7 = r10
            com.apple.android.music.settings2.model.SettingsViewModel r1 = r0.t1()
            Qj.x0 r1 = r1.isSpatialAudioConfirmShown()
            z0.t0 r1 = p333q3.b.c(r1, r7)
            r2 = -678142335(0xffffffffd7945e81, float:-3.2626722E14)
            r7.P(r2)
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            r11 = 1
            if (r1 == 0) goto L1fc
            com.apple.android.music.settings2.model.SettingsViewModel r14 = r0.t1()
            r1 = -678134038(0xffffffffd7947eea, float:-3.2654563E14)
            r7.P(r1)
            boolean r1 = r7.C(r14)
            java.lang.Object r2 = r7.A()
            if (r1 != 0) goto L1be
            if (r2 != r10) goto L1d0
        L1be:
            com.apple.android.music.settings2.fragment.SettingsFragment$a r12 = new com.apple.android.music.settings2.fragment.SettingsFragment$a
            java.lang.String r17 = "dismissSpatialAudioConfirm()V"
            r18 = 0
            r13 = 0
            java.lang.Class<com.apple.android.music.settings2.model.SettingsViewModel> r15 = com.apple.android.music.settings2.model.SettingsViewModel.class
            java.lang.String r16 = "dismissSpatialAudioConfirm"
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r7.t(r12)
            r2 = r12
        L1d0:
            vi.g r2 = (p445vi.g) r2
            r7.J()
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            com.apple.android.music.settings2.fragment.SettingsFragment$b r2 = new com.apple.android.music.settings2.fragment.SettingsFragment$b
            r2.<init>(r0)
            r3 = 139154749(0x84b553d, float:6.1188288E-34)
            H0.h r2 = H0.i.c(r3, r11, r2, r7)
            com.apple.android.music.settings2.fragment.SettingsFragment$c r3 = new com.apple.android.music.settings2.fragment.SettingsFragment$c
            r3.<init>(r0)
            r4 = -784012677(0xffffffffd144ea7b, float:-5.285922E10)
            H0.h r4 = H0.i.c(r4, r11, r3, r7)
            H0.h r5 = com.apple.android.music.settings2.fragment.v.f49579a
            H0.h r6 = com.apple.android.music.settings2.fragment.v.f49580b
            r9 = 4
            r3 = 0
            r8 = 224304(0x36c30, float:3.14317E-40)
            com.apple.android.music.ui.modal.C4116p.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L1fc:
            r7.J()
            androidx.lifecycle.d0 r1 = r0.f49501c
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.settings2.model.PinViewModel r2 = (com.apple.android.music.settings2.model.PinViewModel) r2
            Qj.x0 r2 = r2.getUiState()
            z0.t0 r2 = p333q3.b.c(r2, r7)
            java.lang.Object r3 = r2.getValue()
            com.apple.android.music.settings2.model.PinViewModel$a r3 = (com.apple.android.music.settings2.model.PinViewModel.a) r3
            boolean r3 = r3.f49813a
            if (r3 == 0) goto L2e7
            java.lang.Object r3 = r2.getValue()
            com.apple.android.music.settings2.model.PinViewModel$a r3 = (com.apple.android.music.settings2.model.PinViewModel.a) r3
            r3.getClass()
            int[] r4 = com.apple.android.music.settings2.model.PinViewModel.a.C0593a.f49817a
            com.apple.android.music.settings2.model.PinViewModel$b r3 = r3.f49814b
            int r3 = r3.ordinal()
            r3 = r4[r3]
            if (r3 == r11) goto L23f
            r4 = 2
            if (r3 == r4) goto L23b
            r4 = 3
            if (r3 != r4) goto L235
            goto L23b
        L235:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L23b:
            r3 = 2132018345(0x7f1404a9, float:1.9674994E38)
            goto L242
        L23f:
            r3 = 2132018089(0x7f1403a9, float:1.9674475E38)
        L242:
            java.lang.String r3 = O1.q.s(r7, r3)
            java.lang.Object r4 = r2.getValue()
            com.apple.android.music.settings2.model.PinViewModel$a r4 = (com.apple.android.music.settings2.model.PinViewModel.a) r4
            boolean r5 = r4.f49815c
            r6 = 0
            if (r5 == 0) goto L259
            r4 = 2132018087(0x7f1403a7, float:1.967447E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L268
        L259:
            com.apple.android.music.settings2.model.PinViewModel$b r4 = r4.f49814b
            com.apple.android.music.settings2.model.PinViewModel$b r5 = com.apple.android.music.settings2.model.PinViewModel.b.CREATE
            if (r4 != r5) goto L267
            r4 = 2132018088(0x7f1403a8, float:1.9674473E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L268
        L267:
            r4 = r6
        L268:
            r5 = -678099873(0xffffffffd795045f, float:-3.27692E14)
            r7.P(r5)
            if (r4 != 0) goto L272
        L270:
            r4 = r6
            goto L27b
        L272:
            int r4 = r4.intValue()
            java.lang.String r6 = O1.q.s(r7, r4)
            goto L270
        L27b:
            r7.J()
            java.lang.Object r5 = r2.getValue()
            com.apple.android.music.settings2.model.PinViewModel$a r5 = (com.apple.android.music.settings2.model.PinViewModel.a) r5
            boolean r5 = r5.f49815c
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.settings2.model.PinViewModel$a r2 = (com.apple.android.music.settings2.model.PinViewModel.a) r2
            int r6 = r2.f49816d
            java.lang.Object r1 = r1.getValue()
            r13 = r1
            com.apple.android.music.settings2.model.PinViewModel r13 = (com.apple.android.music.settings2.model.PinViewModel) r13
            r1 = -678083334(0xffffffffd79544fa, float:-3.2824697E14)
            r7.P(r1)
            boolean r1 = r7.C(r13)
            java.lang.Object r2 = r7.A()
            if (r1 != 0) goto L2a7
            if (r2 != r10) goto L2b9
        L2a7:
            com.apple.android.music.settings2.fragment.SettingsFragment$d r11 = new com.apple.android.music.settings2.fragment.SettingsFragment$d
            java.lang.String r16 = "dismiss()V"
            r17 = 0
            r12 = 0
            java.lang.Class<com.apple.android.music.settings2.model.PinViewModel> r14 = com.apple.android.music.settings2.model.PinViewModel.class
            java.lang.String r15 = "dismiss"
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r7.t(r11)
            r2 = r11
        L2b9:
            vi.g r2 = (p445vi.g) r2
            r7.J()
            r1 = -678094552(0xffffffffd7951928, float:-3.2787056E14)
            r7.P(r1)
            boolean r1 = r7.C(r0)
            java.lang.Object r8 = r7.A()
            if (r1 != 0) goto L2d0
            if (r8 != r10) goto L2d9
        L2d0:
            Sa.J r8 = new Sa.J
            r1 = 3
            r8.<init>(r0, r1)
            r7.t(r8)
        L2d9:
            r1 = r8
            oi.l r1 = (p308oi.l) r1
            r7.J()
            oi.a r2 = (p308oi.a) r2
            r8 = 0
            r0 = r3
            r3 = 0
            com.apple.android.music.ui.modal.X0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L2e7:
            r45.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            androidx.lifecycle.x r3 = E.a.g(r2)
            com.apple.android.music.settings2.fragment.SettingsFragment$e r0 = new com.apple.android.music.settings2.fragment.SettingsFragment$e
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            com.apple.android.music.settings2.model.SettingsViewModel r1 = r1.t1()
            r0 = 1
            r1.notifyLifecycleStarted(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            com.apple.android.music.settings2.model.SettingsViewModel r1 = r1.t1()
            r0 = 0
            r1.notifyLifecycleStarted(r0)
            return
    }

    public final void s1() {
            r4 = this;
            ua.c r0 = p419ua.c.f76507d
            ua.a r0 = r0.a()
            if (r0 != 0) goto L9
            goto L33
        L9:
            int r0 = r0.a()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL"
            r1.<init>(r2)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r3 = "android.media.extra.PACKAGE_NAME"
            r1.putExtra(r3, r2)
            java.lang.String r2 = "android.media.extra.AUDIO_SESSION"
            r1.putExtra(r2, r0)
            java.lang.String r0 = "android.media.extra.CONTENT_TYPE"
            r2 = 0
            r1.putExtra(r0, r2)
            r0 = 112(0x70, float:1.57E-43)
            r4.startActivityForResult(r1, r0)     // Catch: android.content.ActivityNotFoundException -> L33
        L33:
            return
    }

    public final com.apple.android.music.settings2.model.SettingsViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49500b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
            return r0
    }
}
