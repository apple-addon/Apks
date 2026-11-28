package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18705a;

    public /* synthetic */ Z(int r1) {
            r0 = this;
            r0.f18705a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            int r1 = r1.f18705a
            switch(r1) {
                case 0: goto L6c;
                case 1: goto L44;
                case 2: goto L3a;
                case 3: goto L33;
                case 4: goto L2c;
                case 5: goto L1f;
                case 6: goto L15;
                default: goto L6;
            }
        L6:
            z1.a0 r1 = new z1.a0
            if (r2 == 0) goto Ld
            java.lang.String r2 = (java.lang.String) r2
            goto Le
        Ld:
            r2 = 0
        Le:
            kotlin.jvm.internal.l.d(r2)
            r1.<init>(r2)
            return r1
        L15:
            U0.d r2 = (U0.d) r2
            if (r2 != 0) goto L1a
            r0 = 1
        L1a:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            return r1
        L1f:
            V0.M r2 = (V0.M) r2
            java.lang.String r1 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r2, r1)
            r2.v0(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L2c:
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r2 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl) r2
            com.apple.mediaservices.amskit.accounts.Cookie r1 = com.apple.mediaservices.amskit.bindings.accounts.CookieProvider.a(r2)
            return r1
        L33:
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r2
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L3a:
            ab.b r2 = (p013ab.b) r2
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = r2.f28939a
            return r1
        L44:
            Gj.j r2 = (Gj.j) r2
            java.lang.String r1 = "matchResult"
            kotlin.jvm.internal.l.g(r2, r1)
            Gj.n r1 = p456wa.M.f81948a
            java.lang.String r0 = r2.getValue()
            Gj.k r1 = r1.b(r0)
            if (r1 == 0) goto L67
            java.util.List r1 = r1.b()
            Gj.k$a r1 = (Gj.k.a) r1
            r0 = 2
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L67
            goto L6b
        L67:
            java.lang.String r1 = r2.getValue()
        L6b:
            return r1
        L6c:
            m1.y0$a r2 = (m1.y0.a) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
