package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersFragment$onFamilySharingClicked$1", f = "OffersFragment.kt", l = {300}, m = "invokeSuspend")
public final class C3386u extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.OffersFragment f40284b;

    public C3386u(com.apple.android.music.commerce.fragments.OffersFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.C3386u> r2) {
            r0 = this;
            r0.f40284b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.fragments.u r1 = new com.apple.android.music.commerce.fragments.u
            com.apple.android.music.commerce.fragments.OffersFragment r0 = r0.f40284b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.u r0 = (com.apple.android.music.commerce.fragments.C3386u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f40283a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L21
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f40283a = r2
            java.io.Serializable r4 = com.apple.android.music.utils.I0.l(r3)
            if (r4 != r0) goto L21
            return r0
        L21:
            com.apple.android.music.utils.StoreLoc r4 = (com.apple.android.music.utils.StoreLoc) r4
            if (r4 == 0) goto L2c
            java.lang.String r0 = "FUSE.Subscription.FamilySharing.FamilySharingLink.Url"
            java.lang.String r4 = r4.getValueByKey(r0)
            goto L2d
        L2c:
            r4 = 0
        L2d:
            com.apple.android.music.commerce.fragments.OffersFragment r3 = r3.f40284b
            java.lang.String r0 = r3.f40102f
            if (r4 == 0) goto L48
            int r0 = r4.length()
            if (r0 != 0) goto L3a
            goto L48
        L3a:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            android.net.Uri r4 = android.net.Uri.parse(r4)
            r0.<init>(r1, r4)
            r3.startActivity(r0)
        L48:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
