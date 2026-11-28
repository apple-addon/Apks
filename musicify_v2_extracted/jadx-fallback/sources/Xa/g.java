package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2", f = "SocialHelperExt.kt", l = {93, 102, 108}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.UserProfile f26114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f26115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f26117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.ref.WeakReference<androidx.fragment.app.ActivityC2871t> f26118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.ref.WeakReference<com.apple.android.music.common.r> f26119f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2$2", f = "SocialHelperExt.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.ref.WeakReference<androidx.fragment.app.ActivityC2871t> f26120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.ref.WeakReference<com.apple.android.music.common.r> f26121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f26122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.UserProfile f26123d;

        public a(java.lang.ref.WeakReference<androidx.fragment.app.ActivityC2871t> r1, java.lang.ref.WeakReference<com.apple.android.music.common.r> r2, com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.storeapi.model.UserProfile r4, kotlin.coroutines.Continuation<? super Xa.g.a> r5) {
                r0 = this;
                r0.f26120a = r1
                r0.f26121b = r2
                r0.f26122c = r3
                r0.f26123d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Xa.g$a r0 = new Xa.g$a
                com.apple.android.music.model.CollectionItemView r3 = r6.f26122c
                com.apple.android.music.storeapi.model.UserProfile r4 = r6.f26123d
                java.lang.ref.WeakReference<androidx.fragment.app.t> r1 = r6.f26120a
                java.lang.ref.WeakReference<com.apple.android.music.common.r> r2 = r6.f26121b
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Xa.g$a r0 = (Xa.g.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                java.lang.ref.WeakReference<androidx.fragment.app.t> r4 = r3.f26120a
                java.lang.Object r4 = r4.get()
                androidx.fragment.app.t r4 = (androidx.fragment.app.ActivityC2871t) r4
                java.lang.ref.WeakReference<com.apple.android.music.common.r> r0 = r3.f26121b
                java.lang.Object r0 = r0.get()
                com.apple.android.music.common.r r0 = (com.apple.android.music.common.r) r0
                if (r4 == 0) goto L47
                if (r0 == 0) goto L47
                boolean r1 = r4.isFinishing()
                if (r1 != 0) goto L47
                boolean r1 = r4.isDestroyed()
                if (r1 != 0) goto L47
                com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a r1 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a
                com.apple.android.music.model.CollectionItemView r2 = r3.f26122c
                r1.<init>(r2)
                com.apple.android.music.storeapi.model.UserProfile r3 = r3.f26123d
                if (r3 == 0) goto L35
                boolean r3 = r3.isPrivate()
                goto L36
            L35:
                r3 = 0
            L36:
                r1.f40752d = r3
                com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r3 = com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.d1(r1)
                r3.f40740c = r0
                androidx.fragment.app.H r4 = r4.M()
                java.lang.String r0 = "actionsheet"
                r3.show(r4, r0)
            L47:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public g(com.apple.android.music.model.CollectionItemView r1, java.lang.ref.WeakReference<androidx.fragment.app.ActivityC2871t> r2, java.lang.ref.WeakReference<com.apple.android.music.common.r> r3, kotlin.coroutines.Continuation<? super Xa.g> r4) {
            r0 = this;
            r0.f26117d = r1
            r0.f26118e = r2
            r0.f26119f = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Xa.g r3 = new Xa.g
            java.lang.ref.WeakReference<androidx.fragment.app.t> r0 = r2.f26118e
            java.lang.ref.WeakReference<com.apple.android.music.common.r> r1 = r2.f26119f
            com.apple.android.music.model.CollectionItemView r2 = r2.f26117d
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Xa.g r0 = (Xa.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f26116c
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            p020ai.r.b(r14)
            goto L9a
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1d:
            com.apple.android.music.model.CollectionItemView r1 = r13.f26115b
            com.apple.android.music.storeapi.model.UserProfile r3 = r13.f26114a
            p020ai.r.b(r14)
            goto L71
        L25:
            p020ai.r.b(r14)
            goto L52
        L29:
            p020ai.r.b(r14)
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r14 = r14.a()
            long r6 = r14.dsid()
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r14 = r14.i()
            com.apple.android.music.storeapi.model.UserProfile r14 = r14.userProfile(r6)
            if (r14 != 0) goto L54
            D1.v.e()
            r13.f26116c = r4
            java.lang.Object r14 = p516zb.q.a(r6, r13)
            if (r14 != r0) goto L52
            goto L99
        L52:
            com.apple.android.music.storeapi.model.UserProfile r14 = (com.apple.android.music.storeapi.model.UserProfile) r14
        L54:
            Xa.q.a(r14)
            com.apple.android.music.model.CollectionItemView r1 = r13.f26117d
            java.lang.String r4 = r1.getId()
            if (r4 == 0) goto L7c
            Xa.p r6 = Xa.p.f26160a
            r13.f26114a = r14
            r13.f26115b = r1
            r13.f26116c = r3
            java.lang.Enum r3 = r6.a(r4, r13)
            if (r3 != r0) goto L6e
            goto L99
        L6e:
            r12 = r3
            r3 = r14
            r14 = r12
        L71:
            com.apple.android.music.model.SocialProfileStatus r14 = (com.apple.android.music.model.SocialProfileStatus) r14
            com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            if (r14 == r4) goto L7a
            r1.setSocialProfileFollowStatus(r14)
        L7a:
            r10 = r3
            goto L7d
        L7c:
            r10 = r14
        L7d:
            Xj.c r14 = Nj.Y.f13596a
            Oj.e r14 = Uj.q.f22955a
            Xa.g$a r6 = new Xa.g$a
            java.lang.ref.WeakReference<androidx.fragment.app.t> r7 = r13.f26118e
            java.lang.ref.WeakReference<com.apple.android.music.common.r> r8 = r13.f26119f
            com.apple.android.music.model.CollectionItemView r9 = r13.f26117d
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r13.f26114a = r5
            r13.f26115b = r5
            r13.f26116c = r2
            java.lang.Object r13 = Nj.C1699g.f(r14, r6, r13)
            if (r13 != r0) goto L9a
        L99:
            return r0
        L9a:
            Xa.h.f26127d = r5
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
