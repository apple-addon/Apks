package Sb;

/* JADX INFO: renamed from: Sb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2305w implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20519b;

    public /* synthetic */ C2305w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20518a = r2
            r0.f20519b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            java.lang.Object r0 = r4.f20519b
            int r4 = r4.f20518a
            switch(r4) {
                case 0: goto L89;
                case 1: goto L7d;
                case 2: goto L70;
                case 3: goto L37;
                case 4: goto L25;
                case 5: goto L1a;
                default: goto L7;
            }
        L7:
            boolean r4 = r5 instanceof M0.x
            if (r4 == 0) goto L12
            r4 = r5
            M0.x r4 = (M0.x) r4
            r1 = 4
            r4.j(r1)
        L12:
            F.L r0 = (F.L) r0
            r0.d(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1a:
            m1.y0$a r5 = (m1.y0.a) r5
            m1.y0 r0 = (p252m1.y0) r0
            r4 = 0
            m1.y0.a.i(r5, r0, r4, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L25:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            mc.s r0 = (p263mc.AbstractC5499s) r0
            com.apple.android.music.widget.WidgetConfigViewModel r5 = r0.i1()
            r5.setUseDeviceTheme(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L37:
            java.lang.String r5 = (java.lang.String) r5
            int r4 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            java.lang.String r4 = "offerId"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r0 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r0
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r0.f49280b
            if (r4 != 0) goto L47
            goto L6d
        L47:
            boolean r1 = r4.isReady()
            if (r1 == 0) goto L5a
            androidx.fragment.app.t r0 = r0.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r4.onOfferClicked(r0, r5)
            goto L6d
        L5a:
            androidx.lifecycle.H r1 = r4.getIsReadyLiveData()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onOfferClicked$1$1 r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onOfferClicked$1$1
            r3.<init>(r1, r4, r0, r5)
            r1.observe(r2, r3)
            r4.restartService()
        L6d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L70:
            com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r0
            android.view.MenuItem r5 = (android.view.MenuItem) r5
            boolean r4 = com.apple.android.music.library2.LibraryRecyclerContentFragment.v1(r0, r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L7d:
            android.view.View r5 = (android.view.View) r5
            com.apple.android.music.common.views.CustomTextView$c r4 = com.apple.android.music.common.views.CustomTextView.f42238T
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.i()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L89:
            O1.l r5 = (O1.l) r5
            long r4 = r5.f14406a
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
