package com.apple.android.music.newtab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r9 = this;
            java.lang.Object r9 = r9.receiver
            com.apple.android.music.newtab.NewTabFragment r9 = (com.apple.android.music.newtab.NewTabFragment) r9
            int r0 = com.apple.android.music.newtab.NewTabFragment.f45643c
            r9.getClass()
            boolean r0 = p202ja.C5107c.e()
            int r1 = p202ja.a1.b()
            if (r1 <= 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            if (r0 != 0) goto L2e
            if (r1 == 0) goto L1b
            goto L2e
        L1b:
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r1 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r2 = "subscribe"
            java.lang.String r3 = ""
            java.lang.String r4 = "banner"
            r1.<init>(r2, r3, r4)
            r0.f(r1)
            goto L3a
        L2e:
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.commerce.events.ShowStorePageEvent r1 = new com.apple.android.music.commerce.events.ShowStorePageEvent
            r1.<init>()
            r0.f(r1)
        L3a:
            android.content.Context r2 = r9.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.headerItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r7 = 0
            r8 = 0
            java.lang.String r5 = "FUSE.UpsellBanner.Subscribe"
            r6 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
