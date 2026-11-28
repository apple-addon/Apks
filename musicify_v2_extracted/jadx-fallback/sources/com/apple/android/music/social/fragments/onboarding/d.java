package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$1$1", f = "FollowFriendsStepFragment.kt", l = {}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f50175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment f50176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p110f.j<java.lang.String, java.lang.Boolean> f50177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50179e;

    public d(android.content.Context r1, com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r2, p110f.j<java.lang.String, java.lang.Boolean> r3, p506z0.InterfaceC7000t0<java.lang.Boolean> r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.social.fragments.onboarding.d> r6) {
            r0 = this;
            r0.f50175a = r1
            r0.f50176b = r2
            r0.f50177c = r3
            r0.f50178d = r4
            r0.f50179e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.social.fragments.onboarding.d r0 = new com.apple.android.music.social.fragments.onboarding.d
            z0.t0<java.lang.Boolean> r4 = r7.f50178d
            z0.t0<java.lang.Boolean> r5 = r7.f50179e
            android.content.Context r1 = r7.f50175a
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r2 = r7.f50176b
            f.j<java.lang.String, java.lang.Boolean> r3 = r7.f50177c
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.d r0 = (com.apple.android.music.social.fragments.onboarding.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            android.content.Context r7 = r6.f50175a
            java.lang.String r0 = "android.permission.READ_CONTACTS"
            int r1 = r7.checkSelfPermission(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L13
            r1 = r3
            goto L14
        L13:
            r1 = r2
        L14:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            z0.t0<java.lang.Boolean> r5 = r6.f50178d
            r5.setValue(r4)
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r4 = r6.f50176b
            if (r1 == 0) goto L42
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r4.h1()
            gc.d r1 = p144gc.d.d()
            r1.getClass()
            boolean r7 = p144gc.d.f(r7)
            if (r7 != 0) goto L38
            z0.t0<java.lang.Boolean> r6 = r6.f50179e
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r6, r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L48
        L38:
            com.apple.android.music.model.social.ContactsPageData r6 = r0.getContactsPageData()
            if (r6 != 0) goto L48
            r0.loadListOfContacts(r3)
            goto L48
        L42:
            r7 = 0
            f.j<java.lang.String, java.lang.Boolean> r6 = r6.f50177c
            r6.a(r0, r7)
        L48:
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r6 = r4.h1()
            r6.loadProfileShareUrl()
            ai.t r6 = r4.f26926c
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.figarometrics.events.PageRenderEvent r6 = (com.apple.android.music.figarometrics.events.PageRenderEvent) r6
            long r0 = java.lang.System.currentTimeMillis()
            r6.setPrimaryDataRequestStartTime(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
