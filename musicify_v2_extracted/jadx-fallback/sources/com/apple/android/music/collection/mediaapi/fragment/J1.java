package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38757c;

    public /* synthetic */ J1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f38755a = r2
            r0.f38756b = r1
            r0.f38757c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f38757c
            java.lang.Object r2 = r3.f38756b
            int r3 = r3.f38755a
            switch(r3) {
                case 0: goto L8d;
                case 1: goto L5d;
                case 2: goto L52;
                case 3: goto L35;
                default: goto La;
            }
        La:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            com.apple.android.music.replayinapp.b r2 = (com.apple.android.music.replayinapp.b) r2
            com.apple.android.music.replayinapp.b$d r2 = (com.apple.android.music.replayinapp.b.d) r2
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r2.f48502b
            java.lang.String r4 = r4.getId()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r3 = r1.get(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = "-"
            r0.append(r4)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L35:
            oi.a r4 = (p308oi.a) r4
            b9.m r3 = new b9.m
            r0 = 9
            r3.<init>(r4, r0)
            O.X0 r4 = new O.X0
            O1.c r2 = (O1.c) r2
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r0 = 4
            r4.<init>(r2, r0, r1)
            w1.K<oi.a<U0.c>> r0 = K.N0.f9509a
            K.e1 r0 = K.e1.f9657a
            K.J0 r1 = new K.J0
            r1.<init>(r3, r4, r0)
            return r1
        L52:
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r4 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r4
            java.lang.String r2 = (java.lang.String) r2
            kotlin.Unit r3 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1.c(r2, r1, r4)
            return r3
        L5d:
            java.lang.Integer r4 = (java.lang.Integer) r4
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r2
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r2.f49280b
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = (com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM) r1
            if (r1 != r3) goto L8a
            kotlin.jvm.internal.l.d(r4)
            int r3 = r4.intValue()
            r4 = 1
            if (r3 == r4) goto L80
            r4 = 6
            if (r3 == r4) goto L80
            r4 = 114(0x72, float:1.6E-43)
            if (r3 == r4) goto L80
            r4 = 115(0x73, float:1.61E-43)
            if (r3 == r4) goto L80
            switch(r3) {
                case 110: goto L80;
                case 111: goto L80;
                case 112: goto L80;
                default: goto L7f;
            }
        L7f:
            goto L87
        L80:
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r2.s1()
            r3.setLoading(r0)
        L87:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L8c
        L8a:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L8c:
            return r3
        L8d:
            z0.S r4 = (p506z0.S) r4
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.lang.String r3 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            boolean r3 = r2.O1()
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r4 = r1.getValue()
            com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
            if (r3 == 0) goto Lca
            boolean r3 = r2.O1()
            if (r3 != 0) goto Lad
            goto Lca
        Lad:
            android.view.View r3 = r2.f38932c
            r4 = 0
            java.lang.String r1 = "collaborationToolbarTooltipViewLayout"
            if (r3 == 0) goto Lc6
            int r3 = r3.getVisibility()
            if (r3 == 0) goto Lca
            android.view.View r3 = r2.f38932c
            if (r3 == 0) goto Lc2
            r3.setVisibility(r0)
            goto Lca
        Lc2:
            kotlin.jvm.internal.l.m(r1)
            throw r4
        Lc6:
            kotlin.jvm.internal.l.m(r1)
            throw r4
        Lca:
            com.apple.android.music.collection.mediaapi.fragment.U1 r3 = new com.apple.android.music.collection.mediaapi.fragment.U1
            r3.<init>()
            return r3
    }
}
