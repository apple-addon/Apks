package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0015²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006,\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r \u000e*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;", "LYb/e;", "<init>", "()V", "", "isLoading", "isButtonVisible", "showNoContacts", "showError", "Lcom/apple/android/music/model/social/ContactsPageData;", "contactsPageData", "", "", "Lcom/apple/android/music/model/SocialProfileStatus;", "kotlin.jvm.PlatformType", "statusOverrides", "Lcom/apple/android/music/common/T0;", "contactsResult", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfileResult", "profileShareUrl", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FollowFriendsStepFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50134e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment f50135a;

        public a(com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r1) {
                r0 = this;
                r0.f50135a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r0 = r0.f50135a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.a f50136a;

        public b(com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.a r1) {
                r0 = this;
                r0.f50136a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$a r0 = r0.f50136a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50137a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f50137a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50137a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50138a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f50138a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50138a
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
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment f50139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50140b;

        public e(com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f50139a = r1
                r0.f50140b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f50140b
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
                com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r2 = r2.f50139a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public FollowFriendsStepFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$a r0 = new com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$a
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$b r2 = new com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$b
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.social.viewmodel.SocialImportContactsViewModel> r2 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$c r2 = new com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$c
            r2.<init>(r0)
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$d r3 = new com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$d
            r3.<init>(r0)
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$e r4 = new com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$e
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f50134e = r0
            return
    }

    public static final void g1(p506z0.InterfaceC7000t0<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    @Override // Yb.e
    public final void d1(p506z0.InterfaceC6988n r35) {
            r34 = this;
            r1 = r34
            r10 = r35
            r0 = 1890090384(0x70a87d90, float:4.1716222E29)
            r10.P(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r10.y(r0)
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            r0 = -370584838(0xffffffffe9e952fa, float:-3.5258945E25)
            r10.P(r0)
            java.lang.Object r0 = r10.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto L2a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r10.t(r0)
        L2a:
            r5 = r0
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r0 = -370582726(0xffffffffe9e95b3a, float:-3.5263815E25)
            java.lang.Object r0 = A.b.c(r10, r0)
            if (r0 != r8) goto L3f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r10.t(r0)
        L3f:
            r4 = r0
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r0 = -370580646(0xffffffffe9e9635a, float:-3.5268611E25)
            java.lang.Object r0 = A.b.c(r10, r0)
            if (r0 != r8) goto L54
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r10.t(r0)
        L54:
            r7 = r0
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            r0 = -370578726(0xffffffffe9e96ada, float:-3.5273039E25)
            java.lang.Object r0 = A.b.c(r10, r0)
            if (r0 != r8) goto L69
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r10.t(r0)
        L69:
            r9 = r0
            z0.t0 r9 = (p506z0.InterfaceC7000t0) r9
            r0 = -370576564(0xffffffffe9e9734c, float:-3.5278024E25)
            java.lang.Object r0 = A.b.c(r10, r0)
            r11 = 0
            if (r0 != r8) goto L7d
            z0.C0 r0 = C4.f.h(r11)
            r10.t(r0)
        L7d:
            r12 = r0
            z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
            r10.J()
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r1.h1()
            androidx.lifecycle.MutableLiveData r0 = r0.getStatusOverrides()
            bi.y r3 = p042bi.y.f36259a
            r6 = 48
            z0.t0 r13 = com.apple.android.music.library3.librarypin.j.f(r0, r3, r10, r6)
            r0 = -370571121(0xffffffffe9e9888f, float:-3.5290574E25)
            r10.P(r0)
            boolean r0 = r10.C(r1)
            java.lang.Object r3 = r10.A()
            if (r0 != 0) goto La5
            if (r3 != r8) goto Lae
        La5:
            Ba.O r3 = new Ba.O
            r0 = 5
            r3.<init>(r1, r0)
            r10.t(r3)
        Lae:
            r14 = r3
            oi.a r14 = (p308oi.a) r14
            r10.J()
            i.e r0 = new i.e
            r0.<init>()
            r3 = -370561912(0xffffffffe9e9ac88, float:-3.531181E25)
            r10.P(r3)
            boolean r3 = r10.C(r1)
            boolean r6 = r10.C(r2)
            r3 = r3 | r6
            java.lang.Object r6 = r10.A()
            if (r3 != 0) goto Ld0
            if (r6 != r8) goto Ld8
        Ld0:
            com.apple.android.music.social.fragments.onboarding.a r6 = new com.apple.android.music.social.fragments.onboarding.a
            r6.<init>(r2, r1, r5, r4)
            r10.t(r6)
        Ld8:
            oi.l r6 = (p308oi.l) r6
            r10.J()
            f.j r3 = W.K.g(r0, r6, r10)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r1.h1()
            androidx.lifecycle.H r0 = r0.getContactsListLiveData()
            z0.t0 r15 = com.apple.android.music.library3.librarypin.j.g(r0, r10)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r1.h1()
            androidx.lifecycle.H r0 = r0.getUserProfileLiveData()
            z0.t0 r0 = com.apple.android.music.library3.librarypin.j.g(r0, r10)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r6 = r1.h1()
            androidx.lifecycle.H r6 = r6.getProfileShareUrlLiveData()
            z0.t0 r6 = com.apple.android.music.library3.librarypin.j.g(r6, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            r17 = r0
            r0 = -370547257(0xffffffffe9e9e5c7, float:-3.53456E25)
            r10.P(r0)
            boolean r0 = r10.C(r2)
            boolean r18 = r10.C(r1)
            r0 = r0 | r18
            boolean r18 = r10.C(r3)
            r0 = r0 | r18
            r18 = r0
            java.lang.Object r0 = r10.A()
            if (r18 != 0) goto L131
            if (r0 != r8) goto L12a
            goto L131
        L12a:
            r20 = r6
            r19 = r17
            r17 = r4
            goto L14c
        L131:
            com.apple.android.music.social.fragments.onboarding.d r0 = new com.apple.android.music.social.fragments.onboarding.d
            r18 = r6
            r6 = 0
            r19 = r2
            r2 = r1
            r1 = r19
            r19 = r17
            r20 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r17 = r2
            r2 = r1
            r1 = r17
            r17 = r4
            r10.t(r0)
        L14c:
            oi.p r0 = (p308oi.p) r0
            r10.J()
            p506z0.V.g(r11, r0, r10)
            java.lang.Object r0 = r15.getValue()
            r11 = r0
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            r0 = -370529995(0xffffffffe9ea2935, float:-3.5385405E25)
            r10.P(r0)
            boolean r0 = r10.O(r15)
            boolean r3 = r10.C(r1)
            r0 = r0 | r3
            java.lang.Object r3 = r10.A()
            if (r0 != 0) goto L17a
            if (r3 != r8) goto L173
            goto L17a
        L173:
            r15 = r7
            r6 = r9
            r18 = r12
            r12 = r1
            r9 = r2
            goto L18f
        L17a:
            com.apple.android.music.social.fragments.onboarding.e r0 = new com.apple.android.music.social.fragments.onboarding.e
            r3 = r5
            r5 = r7
            r7 = 0
            r6 = r9
            r4 = r12
            r9 = r2
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r12 = r1
            r18 = r4
            r15 = r5
            r5 = r3
            r10.t(r0)
            r3 = r0
        L18f:
            oi.p r3 = (p308oi.p) r3
            r10.J()
            p506z0.V.g(r11, r3, r10)
            java.lang.Object r0 = r19.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = -370509128(0xffffffffe9ea7ab8, float:-3.543352E25)
            r10.P(r1)
            r4 = r19
            boolean r1 = r10.O(r4)
            boolean r2 = r10.C(r9)
            r1 = r1 | r2
            boolean r2 = r10.O(r14)
            r1 = r1 | r2
            java.lang.Object r2 = r10.A()
            if (r1 != 0) goto L1c0
            if (r2 != r8) goto L1bc
            goto L1c0
        L1bc:
            r1 = r2
            r2 = r9
            r3 = r14
            goto L1cb
        L1c0:
            com.apple.android.music.social.fragments.onboarding.f r1 = new com.apple.android.music.social.fragments.onboarding.f
            r7 = 0
            r2 = r9
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r10.t(r1)
        L1cb:
            oi.p r1 = (p308oi.p) r1
            r10.J()
            p506z0.V.g(r0, r1, r10)
            r0 = 2132017557(0x7f140195, float:1.9673396E38)
            java.lang.String r0 = O1.q.s(r10, r0)
            r1 = 2132017556(0x7f140194, float:1.9673394E38)
            java.lang.String r1 = O1.q.s(r10, r1)
            java.lang.Object r4 = r18.getValue()
            com.apple.android.music.model.social.ContactsPageData r4 = (com.apple.android.music.model.social.ContactsPageData) r4
            java.lang.Object r7 = r13.getValue()
            java.util.Map r7 = (java.util.Map) r7
            r9 = -370480968(0xffffffffe9eae8b8, float:-3.5498453E25)
            r10.P(r9)
            boolean r4 = r10.O(r4)
            boolean r7 = r10.O(r7)
            r4 = r4 | r7
            java.lang.Object r7 = r10.A()
            if (r4 != 0) goto L209
            if (r7 != r8) goto L205
            goto L209
        L205:
            r23 = r15
            goto L38f
        L209:
            java.lang.Object r4 = r18.getValue()
            com.apple.android.music.model.social.ContactsPageData r4 = (com.apple.android.music.model.social.ContactsPageData) r4
            java.lang.Object r7 = r13.getValue()
            java.util.Map r7 = (java.util.Map) r7
            java.lang.String r9 = "SheetContent$lambda$15(...)"
            kotlin.jvm.internal.l.f(r7, r9)
            if (r4 != 0) goto L223
            bi.x r0 = p042bi.x.f36258a
            r7 = r0
            r23 = r15
            goto L38c
        L223:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r11 = r4.getContactsToFollow()
            java.lang.String r18 = ""
            java.lang.String r14 = "@"
            if (r11 == 0) goto L2dc
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L238:
            boolean r21 = r11.hasNext()
            if (r21 == 0) goto L2dc
            java.lang.Object r21 = r11.next()
            r22 = r4
            r4 = r21
            com.apple.android.music.model.SocialProfile r4 = (com.apple.android.music.model.SocialProfile) r4
            if (r4 != 0) goto L250
        L24a:
            r21 = r11
        L24c:
            r23 = r15
            goto L2d4
        L250:
            java.lang.String r21 = r4.getId()
            if (r21 == 0) goto L24a
            boolean r23 = Gj.A.Q(r21)
            if (r23 != 0) goto L263
            r33 = r21
            r21 = r11
            r11 = r33
            goto L266
        L263:
            r21 = r11
            r11 = 0
        L266:
            if (r11 != 0) goto L269
            goto L24c
        L269:
            r23 = r15
            java.lang.String r15 = "_follow"
            java.lang.String r25 = r11.concat(r15)
            java.lang.String r15 = r4.getTitle()
            if (r15 != 0) goto L27a
            r27 = r18
            goto L27c
        L27a:
            r27 = r15
        L27c:
            com.apple.android.music.model.ContactRequestBodyModel r15 = r4.getContactDetails()
            if (r15 == 0) goto L291
            java.util.List r15 = r15.getEmails()
            if (r15 == 0) goto L291
            java.lang.Object r15 = p042bi.v.d0(r15)
            java.lang.String r15 = (java.lang.String) r15
            r28 = r15
            goto L293
        L291:
            r28 = 0
        L293:
            java.lang.String r15 = r4.getHandle()
            r26 = r11
            if (r15 == 0) goto L2aa
            r11 = 0
            boolean r24 = Gj.w.E(r15, r14, r11)
            if (r24 == 0) goto L2a3
            goto L2a7
        L2a3:
            java.lang.String r15 = r14.concat(r15)
        L2a7:
            r29 = r15
            goto L2ac
        L2aa:
            r29 = 0
        L2ac:
            java.lang.String r30 = r4.getImageUrl()
            java.lang.String r11 = r4.getId()
            java.lang.Object r11 = r7.get(r11)
            com.apple.android.music.model.SocialProfileStatus r11 = (com.apple.android.music.model.SocialProfileStatus) r11
            if (r11 != 0) goto L2c4
            com.apple.android.music.model.SocialProfileStatus r11 = r4.getSocialProfileFollowStatus()
            if (r11 != 0) goto L2c4
            com.apple.android.music.model.SocialProfileStatus r11 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
        L2c4:
            r31 = r11
            boolean r4 = r4.isPrivate
            ab.a$a r24 = new ab.a$a
            r32 = r4
            r24.<init>(r25, r26, r27, r28, r29, r30, r31, r32)
            r4 = r24
            r9.add(r4)
        L2d4:
            r11 = r21
            r4 = r22
            r15 = r23
            goto L238
        L2dc:
            r22 = r4
            r23 = r15
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r7 = r22.getContactsToInvite()
            if (r7 == 0) goto L365
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L2f1:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L365
            java.lang.Object r11 = r7.next()
            com.apple.android.music.model.SocialProfile r11 = (com.apple.android.music.model.SocialProfile) r11
            if (r11 != 0) goto L303
            r21 = r7
            r11 = 0
            goto L362
        L303:
            java.lang.String r15 = r11.getId()
            if (r15 != 0) goto L30b
            r15 = r18
        L30b:
            r21 = r7
            java.lang.String r7 = "_invite"
            java.lang.String r25 = r15.concat(r7)
            java.lang.String r7 = r11.getTitle()
            if (r7 != 0) goto L31c
            r27 = r18
            goto L31e
        L31c:
            r27 = r7
        L31e:
            com.apple.android.music.model.ContactRequestBodyModel r7 = r11.getContactDetails()
            if (r7 == 0) goto L333
            java.util.List r7 = r7.getEmails()
            if (r7 == 0) goto L333
            java.lang.Object r7 = p042bi.v.d0(r7)
            java.lang.String r7 = (java.lang.String) r7
            r28 = r7
            goto L335
        L333:
            r28 = 0
        L335:
            java.lang.String r7 = r11.getHandle()
            r22 = r11
            r11 = 0
            if (r7 == 0) goto L34c
            boolean r19 = Gj.w.E(r7, r14, r11)
            if (r19 == 0) goto L345
            goto L349
        L345:
            java.lang.String r7 = r14.concat(r7)
        L349:
            r29 = r7
            goto L34e
        L34c:
            r29 = 0
        L34e:
            java.lang.String r30 = r22.getImageUrl()
            com.apple.android.music.model.SocialProfileStatus r31 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            ab.a$a r24 = new ab.a$a
            r32 = 0
            r26 = r15
            r24.<init>(r25, r26, r27, r28, r29, r30, r31, r32)
            r7 = r24
            r4.add(r7)
        L362:
            r7 = r21
            goto L2f1
        L365:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r11 = r9.isEmpty()
            if (r11 != 0) goto L37b
            ab.a$b r11 = new ab.a$b
            r11.<init>(r0)
            r7.add(r11)
            r7.addAll(r9)
        L37b:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L38c
            ab.a$b r0 = new ab.a$b
            r0.<init>(r1)
            r7.add(r0)
            r7.addAll(r4)
        L38c:
            r10.t(r7)
        L38f:
            java.util.List r7 = (java.util.List) r7
            r10.J()
            boolean r0 = r12.i1()
            r0 = r0 ^ 1
            java.lang.Object r1 = r5.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r4 = r17.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.Object r9 = r23.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            java.lang.Object r11 = r6.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r14 = -370466308(0xffffffffe9eb21fc, float:-3.5532257E25)
            r10.P(r14)
            boolean r14 = r10.C(r12)
            java.lang.Object r15 = r10.A()
            if (r14 != 0) goto L3d4
            if (r15 != r8) goto L3dd
        L3d4:
            Ck.C r15 = new Ck.C
            r14 = 6
            r15.<init>(r12, r14)
            r10.t(r15)
        L3dd:
            oi.a r15 = (p308oi.a) r15
            r10.J()
            r14 = -370463930(0xffffffffe9eb2b46, float:-3.553774E25)
            r10.P(r14)
            boolean r14 = r10.C(r12)
            boolean r16 = r10.C(r2)
            r14 = r14 | r16
            boolean r16 = r10.O(r3)
            r14 = r14 | r16
            r16 = r0
            java.lang.Object r0 = r10.A()
            if (r14 != 0) goto L402
            if (r0 != r8) goto L40a
        L402:
            com.apple.android.music.library3.librarypin.b r0 = new com.apple.android.music.library3.librarypin.b
            r0.<init>(r12, r2, r3, r5)
            r10.t(r0)
        L40a:
            oi.a r0 = (p308oi.a) r0
            r10.J()
            r3 = -370451533(0xffffffffe9eb5bb3, float:-3.5566326E25)
            r10.P(r3)
            boolean r3 = r10.C(r2)
            boolean r14 = r10.C(r12)
            r3 = r3 | r14
            java.lang.Object r14 = r10.A()
            if (r3 != 0) goto L426
            if (r14 != r8) goto L42e
        L426:
            com.apple.android.music.social.fragments.onboarding.b r14 = new com.apple.android.music.social.fragments.onboarding.b
            r14.<init>(r2, r12, r6, r5)
            r10.t(r14)
        L42e:
            oi.a r14 = (p308oi.a) r14
            r10.J()
            r3 = -370441217(0xffffffffe9eb83ff, float:-3.5590113E25)
            r10.P(r3)
            r3 = r20
            boolean r5 = r10.O(r3)
            boolean r6 = r10.C(r2)
            r5 = r5 | r6
            boolean r6 = r10.C(r12)
            r5 = r5 | r6
            boolean r6 = r10.O(r13)
            r5 = r5 | r6
            java.lang.Object r6 = r10.A()
            if (r5 != 0) goto L456
            if (r6 != r8) goto L45e
        L456:
            com.apple.android.music.social.fragments.onboarding.c r6 = new com.apple.android.music.social.fragments.onboarding.c
            r6.<init>(r2, r12, r3, r13)
            r10.t(r6)
        L45e:
            oi.l r6 = (p308oi.l) r6
            r10.J()
            r2 = r4
            r4 = r11
            r11 = 0
            r5 = r7
            r3 = r9
            r8 = r14
            r7 = r0
            r9 = r6
            r6 = r15
            r0 = r16
            p057cb.L.e(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r35.J()
            return
    }

    @Override // Yb.e, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "socialOnboardingFollowFriends"
            return r0
    }

    @Override // Yb.e, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Picker"
            return r0
    }

    public final com.apple.android.music.social.viewmodel.SocialImportContactsViewModel h1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50134e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel) r0
            return r0
    }

    public final boolean i1() {
            r2 = this;
            android.os.Bundle r2 = r2.getArguments()
            r0 = 0
            if (r2 == 0) goto L11
            java.lang.String r1 = "is.fragment.standalone"
            boolean r2 = r2.getBoolean(r1, r0)
            r1 = 1
            if (r2 != r1) goto L11
            return r1
        L11:
            return r0
    }

    @Override // Yb.e, com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            android.app.Dialog r2 = super.onCreateDialog(r2)
            boolean r1 = r1.i1()
            if (r1 != 0) goto L16
            android.view.Window r1 = r2.getWindow()
            if (r1 == 0) goto L16
            r0 = 2132083160(0x7f1501d8, float:1.9806454E38)
            r1.setWindowAnimations(r0)
        L16:
            return r2
    }
}
