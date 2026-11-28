package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u001e8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "loadUserProfile", "()V", "", "isDiscoverable", "isContactCheckAllowed", "updateUserPrivacyPreference", "(ZZ)V", "Lcom/apple/android/music/storeapi/model/UserProfile;", "cachedUserProfile", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_userProfileResult", "Landroidx/lifecycle/MutableLiveData;", "_updatePrivacyResult", "LNj/r0;", "loadProfileJob", "LNj/r0;", "updatePrivacyJob", "LNj/D;", "userProfileErrorHandler", "LNj/D;", "updatePrivacyErrorHandler", "Landroidx/lifecycle/H;", "getUserProfileResult", "()Landroidx/lifecycle/H;", "userProfileResult", "getUpdatePrivacyResult", "updatePrivacyResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfilePrivacyConfirmationViewModel extends com.apple.android.music.social.viewmodel.SocialViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> _updatePrivacyResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> _userProfileResult;
    private volatile com.apple.android.music.storeapi.model.UserProfile cachedUserProfile;
    private Nj.InterfaceC1721r0 loadProfileJob;
    private final Nj.D updatePrivacyErrorHandler;
    private Nj.InterfaceC1721r0 updatePrivacyJob;
    private final Nj.D userProfileErrorHandler;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$loadUserProfile$1", f = "SocialProfilePrivacyConfirmationViewModel.kt", l = {104}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel f50413c;

        public a(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.a> r2) {
                r0 = this;
                r0.f50413c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r1 = r1.f50413c
                r0.<init>(r1, r3)
                r0.f50412b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$a r0 = (com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f50411a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r2 = r11.f50413c
                java.lang.String r3 = "<this>"
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L1f
                if (r1 != r4) goto L17
                java.lang.Object r11 = r11.f50412b
                Nj.G r11 = (Nj.G) r11
                p020ai.r.b(r12)
                goto L9c
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f50412b
                Nj.G r12 = (Nj.G) r12
                kotlin.jvm.internal.l.g(r12, r3)
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r6 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r7 = com.apple.android.music.common.U0.LOADING
                r6.<init>(r7, r5, r5)
                r1.postValue(r6)
                lb.b r1 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
                if (r1 != 0) goto L63
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "AccountStore is null"
                r11.<init>(r0)
                F7.j r0 = new F7.j
                r1 = 9
                r0.<init>(r11, r1)
                C3.C0984b.i(r12, r0)
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r5, r11)
                r12.postValue(r0)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L63:
                long r6 = r1.dsid()
                r8 = 0
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 != 0) goto L8e
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "Invalid DSID"
                r11.<init>(r0)
                Ba.i r0 = new Ba.i
                r1 = 7
                r0.<init>(r11, r1)
                C3.C0984b.i(r12, r0)
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r5, r11)
                r12.postValue(r0)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L8e:
                r11.f50412b = r12
                r11.f50411a = r4
                java.lang.Object r11 = p516zb.q.a(r6, r11)
                if (r11 != r0) goto L99
                return r0
            L99:
                r10 = r12
                r12 = r11
                r11 = r10
            L9c:
                com.apple.android.music.storeapi.model.UserProfile r12 = (com.apple.android.music.storeapi.model.UserProfile) r12
                Xa.q.a(r12)
                if (r12 == 0) goto Lb5
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$setCachedUserProfile$p(r2, r12)
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r12, r5)
                r0.postValue(r1)
                goto Lca
            Lb5:
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r4 = "User profile is null"
                r2.<init>(r4)
                r0.<init>(r1, r5, r2)
                r12.postValue(r0)
            Lca:
                kotlin.jvm.internal.l.g(r11, r3)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel f50414a;

        public b(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50414a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$f r3 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.f.f50422a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r2 = r2.f50414a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel f50415a;

        public c(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50415a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$d r3 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.d.f50416a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r2 = r2.f50415a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_updatePrivacyResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.d f50416a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$d r0 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$d
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.d.f50416a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error updating privacy preference: "
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$updateUserPrivacyPreference$1", f = "SocialProfilePrivacyConfirmationViewModel.kt", l = {142}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel f50419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f50420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50421e;

        public e(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r1, boolean r2, boolean r3, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.e> r4) {
                r0 = this;
                r0.f50419c = r1
                r0.f50420d = r2
                r0.f50421e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$e r0 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$e
                boolean r1 = r3.f50420d
                boolean r2 = r3.f50421e
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r3 = r3.f50419c
                r0.<init>(r3, r1, r2, r5)
                r0.f50418b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$e r0 = (com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f50417a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r2 = r13.f50419c
                java.lang.String r3 = "<this>"
                boolean r4 = r13.f50421e
                boolean r5 = r13.f50420d
                r6 = 1
                r7 = 0
                if (r1 == 0) goto L22
                if (r1 != r6) goto L1a
                java.lang.Object r13 = r13.f50418b
                Nj.G r13 = (Nj.G) r13
                p020ai.r.b(r14)
                goto L6b
            L1a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L22:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f50418b
                Nj.G r14 = (Nj.G) r14
                kotlin.jvm.internal.l.g(r14, r3)
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_updatePrivacyResult$p(r2)
                com.apple.android.music.common.T0 r8 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r9 = com.apple.android.music.common.U0.LOADING
                r8.<init>(r9, r7, r7)
                r1.postValue(r8)
                Xa.q r1 = Xa.q.f26161a
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r5)
                kotlin.Pair r9 = new kotlin.Pair
                java.lang.String r10 = "isDiscoverableByContact"
                r9.<init>(r10, r8)
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
                kotlin.Pair r10 = new kotlin.Pair
                java.lang.String r11 = "isContactCheckAllowed"
                r10.<init>(r11, r8)
                kotlin.Pair[] r8 = new kotlin.Pair[]{r9, r10}
                java.util.Map r8 = p042bi.H.s(r8)
                r13.f50418b = r14
                r13.f50417a = r6
                r1.getClass()
                java.lang.Object r13 = Xa.q.d(r8, r13)
                if (r13 != r0) goto L68
                return r0
            L68:
                r12 = r14
                r14 = r13
                r13 = r12
            L6b:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                com.apple.android.music.storeapi.model.UserProfile r0 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$getCachedUserProfile$p(r2)
                if (r0 == 0) goto L80
                r0.setDiscoverableByContact(r5)
                r0.setContactsCheckAllowed(r4)
                Xa.q.a(r0)
            L80:
                if (r14 == 0) goto L93
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_updatePrivacyResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                kotlin.Unit r2 = kotlin.Unit.f62964a
                r0.<init>(r1, r2, r7)
                r14.postValue(r0)
                goto La8
            L93:
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.access$get_updatePrivacyResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r4 = "updateSocialProfile returned null"
                r2.<init>(r4)
                r0.<init>(r1, r7, r2)
                r14.postValue(r0)
            La8:
                kotlin.jvm.internal.l.g(r13, r3)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.f f50422a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$f r0 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$f
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel.f.f50422a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error fetching user profile: "
                return r0
        }
    }

    public SocialProfilePrivacyConfirmationViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._userProfileResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._updatePrivacyResult = r2
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$b r2 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$b
            r2.<init>(r1)
            r1.userProfileErrorHandler = r2
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$c r2 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$c
            r2.<init>(r1)
            r1.updatePrivacyErrorHandler = r2
            return
    }

    public static final /* synthetic */ com.apple.android.music.storeapi.model.UserProfile access$getCachedUserProfile$p(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r0) {
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.cachedUserProfile
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_updatePrivacyResult$p(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r0._updatePrivacyResult
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_userProfileResult$p(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> r0 = r0._userProfileResult
            return r0
    }

    public static final /* synthetic */ void access$setCachedUserProfile$p(com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r0, com.apple.android.music.storeapi.model.UserProfile r1) {
            r0.cachedUserProfile = r1
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<kotlin.Unit>> getUpdatePrivacyResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r0._updatePrivacyResult
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> getUserProfileResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> r0 = r0._userProfileResult
            return r0
    }

    public final void loadUserProfile() {
            r5 = this;
            Nj.r0 r0 = r5.loadProfileJob
            if (r0 == 0) goto Lc
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto Lc
            goto L10
        Lc:
            com.apple.android.music.storeapi.model.UserProfile r0 = r5.cachedUserProfile
            if (r0 == 0) goto L11
        L10:
            return
        L11:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r5.userProfileErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$a r2 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$a
            r3 = 0
            r2.<init>(r5, r3)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r3, r2, r4)
            r5.loadProfileJob = r0
            return
    }

    public final void updateUserPrivacyPreference(boolean r5, boolean r6) {
            r4 = this;
            Nj.r0 r0 = r4.updatePrivacyJob
            if (r0 == 0) goto Lc
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto Lc
            return
        Lc:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.updatePrivacyErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$e r2 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$e
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r1, r3, r2, r5)
            r4.updatePrivacyJob = r5
            return
    }
}
