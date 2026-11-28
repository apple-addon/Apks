package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.p<com.apple.android.music.mediaapi.models.MediaEntity, java.lang.Boolean, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(com.apple.android.music.mediaapi.models.MediaEntity r13, java.lang.Boolean r14) {
            r12 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r12 = r12.receiver
            com.apple.android.music.radio3.RadioFragment r12 = (com.apple.android.music.radio3.RadioFragment) r12
            int r0 = com.apple.android.music.radio3.RadioFragment.f48273c
            android.content.Context r1 = r12.getContext()
            if (r1 != 0) goto L1a
            goto L5b
        L1a:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = r13.getUrl()
            java.lang.String r2 = "intent_key_path"
            r4.putString(r2, r0)
            java.lang.String r0 = "key_is_expanded_display_style"
            r4.putBoolean(r0, r14)
            O4.w r2 = E1.M.g(r12)
            r3 = 2131361892(0x7f0a0064, float:1.834355E38)
            r7 = 12
            r5 = 0
            r6 = 0
            M9.p.p(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r5 = r13.getUrl()
            com.apple.android.music.common.t0 r6 = r12.getViewController()
            java.lang.String r7 = r13.getId()
            r8 = 0
            java.lang.String r10 = "seeAll"
            java.lang.String r9 = "button"
            r11 = 0
            java.util.List r6 = r6.y0(r7, r8, r9, r10, r11)
            r7 = 0
            java.lang.String r4 = "seeAll"
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
        L5b:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
