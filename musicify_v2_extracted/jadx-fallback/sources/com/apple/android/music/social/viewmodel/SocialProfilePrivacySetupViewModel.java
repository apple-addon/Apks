package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "isPrivate", "isDiscoverableByContact", "isContactsCheckAllowed", "", "commitPrivacyAndOnboard", "(ZZZ)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_updateResult", "Landroidx/lifecycle/MutableLiveData;", "LNj/r0;", "updateJob", "LNj/r0;", "LNj/D;", "updateErrorHandler", "LNj/D;", "Landroidx/lifecycle/H;", "getUpdateResult", "()Landroidx/lifecycle/H;", "updateResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfilePrivacySetupViewModel extends com.apple.android.music.social.viewmodel.SocialViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> _updateResult;
    private final Nj.D updateErrorHandler;
    private Nj.InterfaceC1721r0 updateJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$commitPrivacyAndOnboard$1", f = "SocialProfilePrivacySetupViewModel.kt", l = {69, 87, 105, 107}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel f50425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f50426d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50427e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f50428f;

        public a(com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel r1, boolean r2, boolean r3, boolean r4, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.a> r5) {
                r0 = this;
                r0.f50425c = r1
                r0.f50426d = r2
                r0.f50427e = r3
                r0.f50428f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$a
                boolean r3 = r6.f50427e
                boolean r4 = r6.f50428f
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel r1 = r6.f50425c
                boolean r2 = r6.f50426d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f50424b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$a r0 = (com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f50423a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel r2 = r12.f50425c
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                if (r1 == 0) goto L30
                if (r1 == r6) goto L2c
                if (r1 == r5) goto L27
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1a
                p020ai.r.b(r13)
                goto L10a
            L1a:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L22:
                p020ai.r.b(r13)
                goto Lfa
            L27:
                p020ai.r.b(r13)
                goto Lb4
            L2c:
                p020ai.r.b(r13)
                goto L88
            L30:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f50424b
                Nj.G r13 = (Nj.G) r13
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r13, r1)
                androidx.lifecycle.MutableLiveData r13 = com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.access$get_updateResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r8 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r8, r7, r7)
                r13.postValue(r1)
                Xa.q r13 = Xa.q.f26161a
                boolean r1 = r12.f50426d
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                kotlin.Pair r8 = new kotlin.Pair
                java.lang.String r9 = "isPrivate"
                r8.<init>(r9, r1)
                boolean r1 = r12.f50427e
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                kotlin.Pair r9 = new kotlin.Pair
                java.lang.String r10 = "isDiscoverableByContact"
                r9.<init>(r10, r1)
                boolean r1 = r12.f50428f
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                kotlin.Pair r10 = new kotlin.Pair
                java.lang.String r11 = "isContactCheckAllowed"
                r10.<init>(r11, r1)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r8, r9, r10}
                java.util.Map r1 = p042bi.H.s(r1)
                r12.f50423a = r6
                r13.getClass()
                java.lang.Object r13 = Xa.q.d(r1, r12)
                if (r13 != r0) goto L88
                goto L109
            L88:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 != 0) goto La8
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.access$get_updateResult$p(r2)
                com.apple.android.music.common.T0 r13 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "updateSocialProfile was rejected"
                r1.<init>(r2)
                r13.<init>(r0, r7, r1)
                r12.postValue(r13)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            La8:
                D1.v.e()
                r12.f50423a = r5
                java.lang.Object r13 = Mb.p.j(r12)
                if (r13 != r0) goto Lb4
                goto L109
            Lb4:
                com.apple.android.music.storeapi.model.responses.connect.BaseResponse r13 = (com.apple.android.music.storeapi.model.responses.connect.BaseResponse) r13
                java.lang.Object r1 = r13.getStatus()
                java.lang.String r5 = "success"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r5)
                if (r1 != 0) goto Le2
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.access$get_updateResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                java.lang.Exception r2 = new java.lang.Exception
                java.lang.Object r13 = r13.getStatus()
                java.lang.String r3 = "Social onboard failed with status: "
                java.lang.String r13 = G4.A.b(r13, r3)
                r2.<init>(r13)
                r0.<init>(r1, r7, r2)
                r12.postValue(r0)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            Le2:
                D1.v.e()
                lb.b r13 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r13 = r13.a()
                long r8 = r13.dsid()
                r12.f50423a = r4
                java.lang.Object r13 = p516zb.q.a(r8, r12)
                if (r13 != r0) goto Lfa
                goto L109
            Lfa:
                com.apple.android.music.storeapi.model.UserProfile r13 = (com.apple.android.music.storeapi.model.UserProfile) r13
                Xa.q.a(r13)
                Xa.q r13 = Xa.q.f26161a
                r12.f50423a = r3
                java.io.Serializable r12 = r13.b(r6, r12)
                if (r12 != r0) goto L10a
            L109:
                return r0
            L10a:
                androidx.lifecycle.MutableLiveData r12 = com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.access$get_updateResult$p(r2)
                com.apple.android.music.common.T0 r13 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r13.<init>(r0, r1, r7)
                r12.postValue(r13)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel f50429a;

        public b(com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50429a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$c r3 = com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.c.f50430a
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel r2 = r2.f50429a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.access$get_updateResult$p(r2)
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
    public static final class c implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.c f50430a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$c r0 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$c
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.c.f50430a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error updating privacy preferences: "
                return r0
        }
    }

    public SocialProfilePrivacySetupViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._updateResult = r2
            com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$b r2 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$b
            r2.<init>(r1)
            r1.updateErrorHandler = r2
            return
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_updateResult$p(com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r0._updateResult
            return r0
    }

    public final void commitPrivacyAndOnboard(boolean r9, boolean r10, boolean r11) {
            r8 = this;
            Nj.r0 r0 = r8.updateJob
            if (r0 == 0) goto Lc
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto Lc
            return
        Lc:
            u3.a r0 = androidx.lifecycle.c0.a(r8)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r8.updateErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$a r2 = new com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$a
            r7 = 0
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 2
            r9 = 0
            Nj.J0 r8 = Nj.C1699g.c(r0, r1, r9, r2, r8)
            r3.updateJob = r8
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<kotlin.Unit>> getUpdateResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r0._updateResult
            return r0
    }
}
