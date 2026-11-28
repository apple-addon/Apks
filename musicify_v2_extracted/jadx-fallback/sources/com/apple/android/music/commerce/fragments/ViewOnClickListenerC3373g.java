package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3373g implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40244c;

    public /* synthetic */ ViewOnClickListenerC3373g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f40242a = r2
            r0.f40243b = r1
            r0.f40244c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r12) {
            r11 = this;
            java.lang.Object r0 = r11.f40244c
            java.lang.Object r1 = r11.f40243b
            int r11 = r11.f40242a
            switch(r11) {
                case 0: goto L36;
                default: goto L9;
            }
        L9:
            int r11 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            android.content.Context r2 = r12.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            Q7.e r1 = (Q7.e) r1
            java.lang.String r10 = r1.f15707j
            r8 = 0
            java.lang.String r9 = "mli_start"
            java.lang.String r5 = "GetStarted"
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            oi.a<kotlin.Unit> r11 = r1.f15704g
            if (r11 == 0) goto L28
            r11.invoke()
        L28:
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r0
            androidx.lifecycle.d0 r11 = r0.f44155k
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r11 = (com.apple.android.music.common.banner.ActionBannerViewModel) r11
            r11.dismissBanner()
            return
        L36:
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1 = (com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment) r1
            java.lang.String r11 = r1.f40071M
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r11 = r1.n1()
            r11.getPageType()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r11 = r1.n1()
            java.lang.String r11 = r11.getPageType()
            java.lang.String r2 = "studentreverification"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r2)
            if (r11 == 0) goto L71
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r11 = r1.n1()
            r2 = 1
            r11.setNoLongerStudentFlow(r2)
            android.content.Context r3 = r12.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r8 = 0
            r9 = 0
            java.lang.String r6 = "NoLongerStudent"
            r7 = 0
            com.apple.android.music.metrics.b.t(r3, r4, r5, r6, r7, r8, r9)
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r0
            kotlin.jvm.internal.l.d(r0)
            r1.s1(r0)
        L71:
            return
    }
}
