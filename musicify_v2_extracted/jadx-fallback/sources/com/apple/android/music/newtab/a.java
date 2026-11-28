package com.apple.android.music.newtab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<com.apple.android.music.mediaapi.models.MediaEntity, java.lang.Boolean, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(com.apple.android.music.mediaapi.models.MediaEntity r18, java.lang.Boolean r19) {
            r17 = this;
            r0 = r18
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            r1 = r19
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.String r2 = "p0"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = r17
            java.lang.Object r2 = r2.receiver
            com.apple.android.music.newtab.NewTabFragment r2 = (com.apple.android.music.newtab.NewTabFragment) r2
            int r3 = com.apple.android.music.newtab.NewTabFragment.f45643c
            r2.getClass()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r3 = r0.getUrl()
            java.lang.String r4 = "intent_key_path"
            r6.putString(r4, r3)
            java.lang.String r3 = "key_is_expanded_display_style"
            r6.putBoolean(r3, r1)
            O4.w r4 = E1.M.g(r2)
            r5 = 2131361892(0x7f0a0064, float:1.834355E38)
            r9 = 12
            r7 = 0
            r8 = 0
            M9.p.p(r4, r5, r6, r7, r8, r9)
            android.content.Context r10 = r2.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r14 = r0.getUrl()
            com.apple.android.music.common.t0 r3 = r2.getViewController()
            java.lang.String r4 = r0.getId()
            r5 = 0
            java.lang.String r7 = "seeAll"
            java.lang.String r6 = "button"
            java.util.List r15 = r3.y0(r4, r5, r6, r7, r8)
            r16 = 0
            java.lang.String r13 = "seeAll"
            com.apple.android.music.metrics.b.t(r10, r11, r12, r13, r14, r15, r16)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
