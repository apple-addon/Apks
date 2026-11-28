package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "application", "Landroid/app/Application;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "createProfile", "", "name", "", "handle", "originalName", "originalHandle", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileSetupViewModel extends com.apple.android.music.social.viewmodel.ProfileEditViewModel {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$createProfile$1", f = "SocialProfileSetupViewModel.kt", l = {34, 38}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.LinkedHashMap f50445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel f50448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50449e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50450f;

        public a(com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel.a> r4) {
                r0 = this;
                r0.f50448d = r1
                r0.f50449e = r2
                r0.f50450f = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$a
                java.lang.String r1 = r3.f50449e
                java.lang.String r2 = r3.f50450f
                com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r3 = r3.f50448d
                r0.<init>(r3, r1, r2, r5)
                r0.f50447c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$a r0 = (com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                r0 = 2
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r10.f50446b
                com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r3 = r10.f50448d
                r4 = 0
                r5 = 0
                r6 = 1
                if (r2 == 0) goto L31
                if (r2 == r6) goto L21
                if (r2 != r0) goto L19
                java.lang.Object r10 = r10.f50447c
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> Ld1
                goto La3
            L19:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L21:
                java.util.LinkedHashMap r2 = r10.f50445a
                java.lang.Object r6 = r10.f50447c
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L2e
                r9 = r6
                r6 = r11
                r11 = r9
                goto L70
            L2e:
                r10 = r6
                goto Ld1
            L31:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f50447c
                Nj.G r11 = (Nj.G) r11
                r3.postLoadingState()
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L60
                r2.<init>()     // Catch: java.lang.Exception -> L60
                java.lang.String r7 = "name"
                java.lang.String r8 = r10.f50449e     // Catch: java.lang.Exception -> L60
                r2.put(r7, r8)     // Catch: java.lang.Exception -> L60
                java.lang.String r7 = "handle"
                java.lang.String r8 = r10.f50450f     // Catch: java.lang.Exception -> L60
                r2.put(r7, r8)     // Catch: java.lang.Exception -> L60
                boolean r7 = r3.shouldUploadProfileImage()     // Catch: java.lang.Exception -> L60
                if (r7 == 0) goto L85
                byte[] r7 = r3.readImageData()     // Catch: java.lang.Exception -> L60
                if (r7 != 0) goto L63
                r3.setLoading(r5)     // Catch: java.lang.Exception -> L60
                kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L60
                return r10
            L60:
                r10 = r11
                goto Ld1
            L63:
                r10.f50447c = r11     // Catch: java.lang.Exception -> L60
                r10.f50445a = r2     // Catch: java.lang.Exception -> L60
                r10.f50446b = r6     // Catch: java.lang.Exception -> L60
                java.lang.Object r6 = r3.uploadImageToServer(r7, r10)     // Catch: java.lang.Exception -> L60
                if (r6 != r1) goto L70
                goto L9f
            L70:
                com.apple.android.music.storeapi.model.UserProfileImage r6 = (com.apple.android.music.storeapi.model.UserProfileImage) r6     // Catch: java.lang.Exception -> L60
                if (r6 != 0) goto L7a
                r3.setLoading(r5)     // Catch: java.lang.Exception -> L60
                kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L60
                return r10
            L7a:
                java.lang.String r6 = r6.getToken()     // Catch: java.lang.Exception -> L60
                if (r6 == 0) goto L85
                java.lang.String r7 = "artworkToken"
                r2.put(r7, r6)     // Catch: java.lang.Exception -> L60
            L85:
                Xa.q r6 = Xa.q.f26161a     // Catch: java.lang.Exception -> L60
                r10.f50447c = r11     // Catch: java.lang.Exception -> L60
                r10.f50445a = r4     // Catch: java.lang.Exception -> L60
                r10.f50446b = r0     // Catch: java.lang.Exception -> L60
                r6.getClass()     // Catch: java.lang.Exception -> L60
                Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L60
                Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Exception -> L60
                Xa.x r7 = new Xa.x     // Catch: java.lang.Exception -> L60
                r7.<init>(r2, r4)     // Catch: java.lang.Exception -> L60
                java.lang.Object r10 = Nj.C1699g.f(r6, r7, r10)     // Catch: java.lang.Exception -> L60
                if (r10 != r1) goto La0
            L9f:
                return r1
            La0:
                r9 = r11
                r11 = r10
                r10 = r9
            La3:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11     // Catch: java.lang.Exception -> Ld1
                if (r11 == 0) goto Lb4
                com.apple.android.music.mediaapi.models.Error[] r1 = r11.getErrors()     // Catch: java.lang.Exception -> Ld1
                if (r1 == 0) goto Lb4
                java.lang.Object r1 = p042bi.n.S(r1)     // Catch: java.lang.Exception -> Ld1
                com.apple.android.music.mediaapi.models.Error r1 = (com.apple.android.music.mediaapi.models.Error) r1     // Catch: java.lang.Exception -> Ld1
                goto Lb5
            Lb4:
                r1 = r4
            Lb5:
                if (r11 == 0) goto Lbe
                if (r1 == 0) goto Lba
                goto Lbe
            Lba:
                r3.postSuccessResult(r4)     // Catch: java.lang.Exception -> Ld1
                goto Ldc
            Lbe:
                O4.z r11 = new O4.z     // Catch: java.lang.Exception -> Ld1
                r2 = 6
                r11.<init>(r1, r2)     // Catch: java.lang.Exception -> Ld1
                C3.C0984b.i(r10, r11)     // Catch: java.lang.Exception -> Ld1
                db.f r11 = r3.profileWriteFailureFor(r1)     // Catch: java.lang.Exception -> Ld1
                r3.postUpdateFailure(r11)     // Catch: java.lang.Exception -> Ld1
                kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Ld1
                return r10
            Ld1:
                Sa.K r11 = new Sa.K
                r11.<init>(r0)
                C3.C0984b.i(r10, r11)
                r3.setLoading(r5)
            Ldc:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public SocialProfileSetupViewModel(android.app.Application r2, androidx.lifecycle.SavedStateHandle r3) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    public final void createProfile(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            java.lang.String r5 = "name"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r5 = "handle"
            kotlin.jvm.internal.l.g(r4, r5)
            u3.a r5 = androidx.lifecycle.c0.a(r2)
            Xj.c r6 = Nj.Y.f13596a
            Xj.b r6 = Xj.b.f26480b
            Nj.D r0 = r2.getUpdateUserProfileErrorHandler()
            ei.e r6 = r6.plus(r0)
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$a
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            r2 = 2
            Nj.C1699g.c(r5, r6, r1, r0, r2)
            return
    }
}
