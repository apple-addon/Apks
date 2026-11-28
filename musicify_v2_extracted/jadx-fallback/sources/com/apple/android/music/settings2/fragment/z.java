package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49585c;

    public /* synthetic */ z(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f49583a = r2
            r0.f49584b = r1
            r0.f49585c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = r5.f49585c
            java.lang.Object r1 = r5.f49584b
            int r5 = r5.f49583a
            switch(r5) {
                case 0: goto L26;
                case 1: goto L1b;
                default: goto L9;
            }
        L9:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            w0.n4 r1 = (p446w0.C6461n4) r1
            boolean r5 = r1.d()
            if (r5 != 0) goto L18
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
        L18:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L1b:
            z0.S r6 = (p506z0.S) r6
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r1
            android.content.Context r0 = (android.content.Context) r0
            z0.Q r5 = com.apple.mediaservices.amsuikit.pageview.PageViewKt.a(r1, r0, r6)
            return r5
        L26:
            java.lang.String r6 = (java.lang.String) r6
            int r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            java.lang.String r5 = "value"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r1
            r1.getClass()
            int[] r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.e.f49415a
            Sa.H r0 = (Sa.H) r0
            int r0 = r0.ordinal()
            r5 = r5[r0]
            r0 = 1
            r2 = 2
            if (r5 == r0) goto L56
            if (r5 != r2) goto L50
            ja.B r5 = p202ja.B.f60375a
            ja.E0 r5 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60386m
            r5.h(r0, r6)
            goto La8
        L50:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L56:
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            r5.getClass()
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r5 = r5.e()
            Gj.A.Q(r6)
            r6 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "itfe="
            r0.<init>(r3)
            r0.append(r6)
            java.lang.String r6 = ";path=/;domain=.apple.com"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r3 = -1
            r5.setCookieFromHeaderValue(r6, r3)
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r5 = r5.d()
            r5.reset()
            Nj.L0 r5 = Gj.p.c()
            Xj.c r6 = Nj.Y.f13596a
            Xj.b r6 = Xj.b.f26480b
            ei.e r5 = ei.e.a.C0675a.c(r5, r6)
            Uj.d r5 = Nj.H.a(r5)
            com.apple.android.music.utils.l r6 = new com.apple.android.music.utils.l
            r0 = 0
            r6.<init>(r2, r0)
            r2 = 3
            Nj.C1699g.a(r5, r0, r0, r6, r2)
        La8:
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r5 = r1.v1()
            r5.dismissTextInputDialog()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
