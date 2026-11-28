package Sb;

/* JADX INFO: renamed from: Sb.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2216j0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20252b;

    public /* synthetic */ C2216j0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20251a = r2
            r0.f20252b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.String r0 = "$this$graphicsLayer"
            r1 = 1
            java.lang.Object r2 = r3.f20252b
            int r3 = r3.f20251a
            switch(r3) {
                case 0: goto Lc0;
                case 1: goto La6;
                case 2: goto L97;
                case 3: goto L6f;
                case 4: goto L62;
                case 5: goto L42;
                case 6: goto L39;
                case 7: goto L2a;
                default: goto La;
            }
        La:
            java.lang.String r2 = (java.lang.String) r2
            o5.a r4 = (p295o5.a) r4
            java.lang.String r3 = "_connection"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "DELETE FROM cached_recommendation WHERE id = ?"
            o5.c r3 = r4.J0(r3)
            r3.J(r1, r2)     // Catch: java.lang.Throwable -> L25
            r3.H0()     // Catch: java.lang.Throwable -> L25
            r3.close()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L25:
            r4 = move-exception
            r3.close()
            throw r4
        L2a:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.String r3 = "currentEntity"
            kotlin.jvm.internal.l.g(r4, r3)
            R4.i r2 = (R4.i) r2
            r2.invoke(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L39:
            com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties r2 = (com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties) r2
            com.apple.mediaservices.amskit.bindings.MediaToken r4 = (com.apple.mediaservices.amskit.bindings.MediaToken) r4
            com.apple.mediaservices.amskit.mediaapi.MediaToken r3 = com.apple.mediaservices.amskit.mediaapi.MediaTokenService.a(r2, r4)
            return r3
        L42:
            java.lang.Integer r4 = (java.lang.Integer) r4
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            if (r3 == 0) goto L5a
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r4 = r4.intValue()
            r3.bottomMargin = r4
            r2.setLayoutParams(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5a:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r3.<init>(r4)
            throw r3
        L62:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r2.get(r3)
            return r3
        L6f:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.String r3 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L94
            androidx.appcompat.app.d$a r3 = new androidx.appcompat.app.d$a
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e r2 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e) r2
            com.apple.android.music.common.activity.BaseActivity r4 = r2.K()
            r3.<init>(r4)
            r4 = 2132019629(0x7f1409ad, float:1.9677598E38)
            r3.a(r4)
            r4 = 2132019111(0x7f1407a7, float:1.9676548E38)
            r0 = 0
            androidx.appcompat.app.d$a r3 = r3.setPositiveButton(r4, r0)
            r3.d()
        L94:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L97:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            b0.U0 r2 = (p024b0.U0) r2
            z0.C0 r3 = r2.f34405q
            r3.setValue(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        La6:
            V0.M r4 = (V0.M) r4
            kotlin.jvm.internal.l.g(r4, r0)
            oi.a r2 = (p308oi.a) r2
            java.lang.Object r3 = r2.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4.r(r3)
            r4.P(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Lc0:
            V0.M r4 = (V0.M) r4
            kotlin.jvm.internal.l.g(r4, r0)
            Sb.S0 r2 = (Sb.S0) r2
            float r3 = r2.c()
            r4.F(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
