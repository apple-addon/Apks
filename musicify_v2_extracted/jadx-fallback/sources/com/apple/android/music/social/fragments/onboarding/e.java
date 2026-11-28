package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$2$1", f = "FollowFriendsStepFragment.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment f50180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<com.apple.android.music.model.social.ContactsPageData> f50183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50185f;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50186a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.LOADING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.social.fragments.onboarding.e.a.f50186a = r0
                return
        }
    }

    public e(com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, p506z0.InterfaceC7000t0 r6, kotlin.coroutines.Continuation r7) {
            r0 = this;
            r0.f50180a = r1
            r0.f50181b = r2
            r0.f50182c = r3
            r0.f50183d = r4
            r0.f50184e = r5
            r0.f50185f = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            com.apple.android.music.social.fragments.onboarding.e r0 = new com.apple.android.music.social.fragments.onboarding.e
            z0.t0 r2 = r8.f50181b
            z0.t0<java.lang.Boolean> r3 = r8.f50182c
            z0.t0<com.apple.android.music.model.social.ContactsPageData> r4 = r8.f50183d
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r1 = r8.f50180a
            z0.t0<java.lang.Boolean> r5 = r8.f50184e
            z0.t0<java.lang.Boolean> r6 = r8.f50185f
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.e r0 = (com.apple.android.music.social.fragments.onboarding.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            z0.t0 r7 = r6.f50181b
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L13
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto L14
        L13:
            r0 = r1
        L14:
            r2 = -1
            if (r0 != 0) goto L19
            r0 = r2
            goto L21
        L19:
            int[] r3 = com.apple.android.music.social.fragments.onboarding.e.a.f50186a
            int r0 = r0.ordinal()
            r0 = r3[r0]
        L21:
            if (r0 == r2) goto L9b
            z0.t0<java.lang.Boolean> r2 = r6.f50182c
            r3 = 1
            if (r0 == r3) goto L98
            r4 = 2
            r5 = 0
            if (r0 == r4) goto L37
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r2, r5)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            z0.t0<java.lang.Boolean> r6 = r6.f50185f
            r6.setValue(r7)
            goto L9b
        L37:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r0 = r6.f50180a
            r0.e1()
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r2, r5)
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L4c
            T r0 = r0.f40704c
            com.apple.android.music.model.social.ContactsPageData r0 = (com.apple.android.music.model.social.ContactsPageData) r0
            goto L4d
        L4c:
            r0 = r1
        L4d:
            z0.t0<com.apple.android.music.model.social.ContactsPageData> r2 = r6.f50183d
            r2.setValue(r0)
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L65
            T r0 = r0.f40704c
            com.apple.android.music.model.social.ContactsPageData r0 = (com.apple.android.music.model.social.ContactsPageData) r0
            if (r0 == 0) goto L65
            java.util.List r0 = r0.getContactsToFollow()
            goto L66
        L65:
            r0 = r1
        L66:
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L70
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8d
        L70:
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            if (r7 == 0) goto L82
            T r7 = r7.f40704c
            com.apple.android.music.model.social.ContactsPageData r7 = (com.apple.android.music.model.social.ContactsPageData) r7
            if (r7 == 0) goto L82
            java.util.List r1 = r7.getContactsToInvite()
        L82:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L8e
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L8d
            goto L8e
        L8d:
            r3 = r5
        L8e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            z0.t0<java.lang.Boolean> r6 = r6.f50184e
            r6.setValue(r7)
            goto L9b
        L98:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r2, r3)
        L9b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
