package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$addUpsellBanner$1", f = "AlbumFragment.kt", l = {752}, m = "invokeSuspend")
public final class C3297l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f39213b;

    public C3297l(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.C3297l> r2) {
            r0 = this;
            r0.f39213b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.fragment.l r1 = new com.apple.android.music.collection.mediaapi.fragment.l
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = r0.f39213b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.l r0 = (com.apple.android.music.collection.mediaapi.fragment.C3297l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f39212a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Q7.n$a r4 = Q7.n.f15730a
            r3.f39212a = r2
            java.lang.Object r4 = r4.b(r3)
            if (r4 != r0) goto L23
            return r0
        L23:
            java.lang.String r4 = (java.lang.String) r4
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r3 = r3.f39213b
            r0 = 0
            if (r4 == 0) goto L43
            android.view.View r1 = r3.getView()
            if (r1 == 0) goto L3a
            r2 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            android.view.View r1 = r1.findViewById(r2)
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            goto L3b
        L3a:
            r1 = r0
        L3b:
            if (r1 == 0) goto L43
            r2 = 2131231995(0x7f0804fb, float:1.8080087E38)
            r1.setNavigationIcon(r2)
        L43:
            int r1 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            r1.setUpsellBannerTitle(r4)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r3 = r3.f38637h
            if (r3 == 0) goto L56
            r3.setUpsellBannerTitle(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L56:
            java.lang.String r3 = "albumPageController"
            kotlin.jvm.internal.l.m(r3)
            throw r0
    }
}
