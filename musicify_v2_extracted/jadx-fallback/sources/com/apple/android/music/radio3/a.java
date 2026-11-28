package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r8 = this;
            java.lang.Object r8 = r8.receiver
            com.apple.android.music.radio3.RadioFragment r8 = (com.apple.android.music.radio3.RadioFragment) r8
            int r0 = com.apple.android.music.radio3.RadioFragment.f48273c
            android.content.Context r1 = r8.getContext()
            if (r1 != 0) goto Ld
            goto L4a
        Ld:
            boolean r8 = p202ja.C5107c.e()
            int r0 = p202ja.a1.b()
            if (r0 <= 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r8 != 0) goto L32
            if (r0 == 0) goto L1f
            goto L32
        L1f:
            lh.b r8 = p248lh.b.b()
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r2 = "subscribe"
            java.lang.String r3 = ""
            java.lang.String r4 = "banner"
            r0.<init>(r2, r3, r4)
            r8.f(r0)
            goto L3e
        L32:
            lh.b r8 = p248lh.b.b()
            com.apple.android.music.commerce.events.ShowStorePageEvent r0 = new com.apple.android.music.commerce.events.ShowStorePageEvent
            r0.<init>()
            r8.f(r0)
        L3e:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.headerItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r6 = 0
            r7 = 0
            java.lang.String r4 = "FUSE.UpsellBanner.Subscribe"
            r5 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
        L4a:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
