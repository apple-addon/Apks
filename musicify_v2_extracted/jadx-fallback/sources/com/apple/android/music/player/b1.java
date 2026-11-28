package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements android.content.DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.e1 f46340b;

    public b1(com.apple.android.music.player.e1 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f46340b = r1
            r0.f46339a = r2
            return
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r11, int r12) {
            r10 = this;
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r12 = r11.getActionName()
            java.lang.String r0 = "actionType"
            r9.put(r0, r12)
            java.lang.String r12 = "targetId"
            java.lang.String r0 = "cancel"
            r9.put(r12, r0)
            com.apple.android.music.player.e1 r12 = r10.f46340b
            com.apple.android.music.common.activity.BaseActivity r12 = r12.K()
            java.lang.String r1 = "AudioQualitySettings"
            java.lang.String[] r5 = new java.lang.String[]{r1, r0}
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r7 = r0.getTargetName()
            java.lang.String r8 = r11.getActionName()
            java.lang.String r4 = r10.f46339a
            java.lang.String r6 = "cancel"
            java.lang.String r1 = "QualityDisclosureModal"
            java.lang.String r2 = "Audio Quality Disclosure"
            r3 = 0
            r0 = r12
            com.apple.android.music.metrics.b.y(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }
}
