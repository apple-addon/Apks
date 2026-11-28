package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$checkSubscriptionRequest$1", f = "StorePageFragment.kt", l = {1038}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f40093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f40094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40095d;

    public N(boolean r1, java.lang.String r2, com.apple.android.music.commerce.fragments.StorePageFragment r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.N> r4) {
            r0 = this;
            r0.f40093b = r1
            r0.f40094c = r2
            r0.f40095d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.commerce.fragments.N r3 = new com.apple.android.music.commerce.fragments.N
            java.lang.String r0 = r2.f40094c
            com.apple.android.music.commerce.fragments.StorePageFragment r1 = r2.f40095d
            boolean r2 = r2.f40093b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.N r0 = (com.apple.android.music.commerce.fragments.N) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f40092a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L16
            if (r1 != r3) goto Le
            p020ai.r.b(r7)
            goto L26
        Le:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L16:
            p020ai.r.b(r7)
            Qb.a r7 = Qb.a.f15781a
            r6.f40092a = r3
            boolean r1 = r6.f40093b
            java.lang.Object r7 = Qb.a.d(r7, r1, r6, r2)
            if (r7 != r0) goto L26
            return r0
        L26:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r7 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r7
            com.apple.android.music.model.subscription.MusicStatus$Companion r0 = com.apple.android.music.model.subscription.MusicStatus.Companion
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = r7.getMusic()
            r3 = 0
            if (r1 == 0) goto L36
            java.lang.String r1 = r1.getStatus()
            goto L37
        L36:
            r1 = r3
        L37:
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.Companion.fromString$default(r0, r1, r3, r2, r3)
            java.lang.String r1 = r6.f40094c
            com.apple.android.music.commerce.fragments.StorePageFragment r6 = r6.f40095d
            if (r1 == 0) goto L52
            java.lang.String r2 = com.apple.android.music.commerce.jsinterface.ITunes.getSubscriptionResponseWrapped(r7)
            java.lang.String r3 = "javascript:"
            java.lang.String r4 = "( '"
            java.lang.String r5 = "');"
            java.lang.String r1 = J3.C1344j.e(r3, r1, r4, r2, r5)
            r6.M1(r1)
        L52:
            com.apple.android.music.commerce.WebViewModel r1 = r6.A1()
            com.apple.android.music.model.subscription.MusicStatus r1 = r1.getMusicStatus()
            r6.isVisible()
            com.apple.android.music.commerce.WebViewModel r2 = r6.A1()
            r2.getUrl()
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            if (r0 == r1) goto L7d
            r2 = 0
            r6.showLoader(r2)
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            r6.P1(r7)
            goto L94
        L7d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "onEvent: no change in subscription status.. status = "
            r7.<init>(r2)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            java.lang.String r1 = "StorePageFragment"
            int r7 = android.util.Log.d(r1, r7)
            Nj.K.c(r7)
        L94:
            com.apple.android.music.commerce.WebViewModel r6 = r6.A1()
            r6.setMusicStatus(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
