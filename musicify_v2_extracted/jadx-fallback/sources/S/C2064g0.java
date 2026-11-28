package S;

/* JADX INFO: renamed from: S.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2064g0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18769b;

    public /* synthetic */ C2064g0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18768a = r2
            r0.f18769b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = r11.f18769b
            int r11 = r11.f18768a
            switch(r11) {
                case 0: goto L12c;
                case 1: goto L114;
                case 2: goto Lf4;
                case 3: goto Ld4;
                case 4: goto Lbd;
                case 5: goto Lb4;
                case 6: goto La3;
                case 7: goto L2a;
                default: goto L7;
            }
        L7:
            r1 = r12
            X0.e r1 = (X0.e) r1
            z0.D1 r0 = (p506z0.D1) r0
            java.lang.Object r11 = r0.getValue()
            V0.y r11 = (V0.C2558y) r11
            long r2 = r11.f23313a
            long r11 = V0.C2558y.f23311i
            boolean r11 = V0.C2558y.c(r2, r11)
            if (r11 != 0) goto L27
            r8 = 0
            r9 = 0
            r4 = 0
            r6 = 0
            r10 = 126(0x7e, float:1.77E-43)
            X0.e.u1(r1, r2, r4, r6, r8, r9, r10)
        L27:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L2a:
            z1.c r12 = (p507z1.C7015c) r12
            java.lang.String r2 = r12.f86347b
            o0.q r0 = (p290o0.q) r0
            o0.q$a r11 = r0.f66439b0
            if (r11 == 0) goto L6a
            java.lang.String r12 = r11.f66441b
            boolean r12 = kotlin.jvm.internal.l.c(r2, r12)
            if (r12 == 0) goto L3d
            goto L8f
        L3d:
            r11.f66441b = r2
            o0.f r11 = r11.f66443d
            if (r11 == 0) goto L8f
            z1.X r12 = r0.f66429M
            D1.f$a r1 = r0.f66430Q
            int r3 = r0.f66431T
            boolean r4 = r0.f66432U
            int r5 = r0.f66433V
            int r6 = r0.f66434W
            r11.f66339a = r2
            r11.f66340b = r12
            r11.f66341c = r1
            r11.f66342d = r3
            r11.f66343e = r4
            r11.f66344f = r5
            r11.f66345g = r6
            long r1 = r11.f66356s
            r12 = 2
            long r1 = r1 << r12
            r3 = 2
            long r1 = r1 | r3
            r11.f66356s = r1
            r11.c()
            goto L8f
        L6a:
            o0.q$a r11 = new o0.q$a
            java.lang.String r12 = r0.f66428L
            r11.<init>(r12, r2)
            o0.f r1 = new o0.f
            z1.X r3 = r0.f66429M
            D1.f$a r4 = r0.f66430Q
            int r5 = r0.f66431T
            boolean r6 = r0.f66432U
            int r7 = r0.f66433V
            int r8 = r0.f66434W
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            o0.f r12 = r0.r2()
            m1.v r12 = r12.f66347i
            r1.d(r12)
            r11.f66443d = r1
            r0.f66439b0 = r11
        L8f:
            o1.E r11 = p291o1.C5571k.g(r0)
            r11.Q()
            o1.E r11 = p291o1.C5571k.g(r0)
            r11.P()
            p291o1.C5583s.a(r0)
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            return r11
        La3:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.booleanValue()
            l0.b1 r0 = (p233l0.b1) r0
            m0.q r11 = r0.f63155U
            z0.C0 r11 = r11.l
            r11.setValue(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lb4:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action) r0
            gk.z r12 = (gk.z) r12
            kotlin.Unit r11 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.a(r0, r12)
            return r11
        Lbd:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.getClass()
            com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment r0 = (com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment) r0
            androidx.lifecycle.d0 r11 = r0.f49469b
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.ActivityViewModel r11 = (com.apple.android.music.common.ActivityViewModel) r11
            r0 = 45
            r11.setAndPostAttributeChange(r0, r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Ld4:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r0 = (com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity) r0
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r11 = r0.f49112S0
            r12 = 0
            if (r11 == 0) goto Le2
            android.content.Intent r11 = r11.getPageResultIntent()
            goto Le3
        Le2:
            r11 = r12
        Le3:
            if (r11 == 0) goto Lf1
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r11 = r0.f49112S0
            if (r11 == 0) goto Led
            android.content.Intent r12 = r11.getPageResultIntent()
        Led:
            r11 = -1
            r0.setResult(r11, r12)
        Lf1:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lf4:
            Q7.e r12 = (Q7.e) r12
            int r11 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            androidx.lifecycle.d0 r11 = r0.f40509g1
            if (r12 == 0) goto L108
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r11 = (com.apple.android.music.common.banner.ActionBannerViewModel) r11
            r11.postActionBanner(r12)
            goto L111
        L108:
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r11 = (com.apple.android.music.common.banner.ActionBannerViewModel) r11
            r11.dismissBanner()
        L111:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L114:
            z0.S r12 = (p506z0.S) r12
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.String r11 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r11 = r0.y1()
            r11.resetPreviewState()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$g r11 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$g
            r11.<init>()
            return r11
        L12c:
            o1.L0 r12 = (p291o1.L0) r12
            java.lang.String r11 = "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"
            kotlin.jvm.internal.l.e(r12, r11)
            S.h0 r12 = (S.AbstractC2067h0) r12
            S.t1 r11 = r12.f18778M
            S.h0 r0 = (S.AbstractC2067h0) r0
            r0.f18777L = r11
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
    }
}
