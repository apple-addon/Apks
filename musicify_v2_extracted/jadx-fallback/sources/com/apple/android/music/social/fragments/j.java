package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$2$1", f = "SocialPrivacyConsentFragment.kt", l = {}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50123c;

    public j(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50121a = r1
            r0.f50122b = r2
            r0.f50123c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.social.fragments.j r3 = new com.apple.android.music.social.fragments.j
            z0.t0 r0 = r2.f50121a
            z0.t0<java.lang.String> r1 = r2.f50122b
            z0.t0<java.lang.String> r2 = r2.f50123c
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.j r0 = (com.apple.android.music.social.fragments.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            z0.t0 r4 = r3.f50121a
            java.lang.Object r0 = r4.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L13
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto L14
        L13:
            r0 = r1
        L14:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
            if (r0 != r2) goto L3e
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.common.T0 r4 = (com.apple.android.music.common.T0) r4
            if (r4 == 0) goto L3e
            T r4 = r4.f40704c
            com.apple.android.music.storeapi.model.UserProfile r4 = (com.apple.android.music.storeapi.model.UserProfile) r4
            if (r4 == 0) goto L3e
            java.lang.String r0 = r4.getName()
            z0.t0<java.lang.String> r2 = r3.f50122b
            r2.setValue(r0)
            com.apple.android.music.storeapi.model.UserProfileImage r4 = r4.getProfileImage()
            if (r4 == 0) goto L39
            java.lang.String r1 = r4.getUrl()
        L39:
            z0.t0<java.lang.String> r3 = r3.f50123c
            r3.setValue(r1)
        L3e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
