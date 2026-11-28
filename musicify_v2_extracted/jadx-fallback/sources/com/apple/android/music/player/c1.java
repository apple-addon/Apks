package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements android.content.DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.e1 f46350b;

    public c1(com.apple.android.music.player.e1 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f46350b = r1
            r0.f46349a = r2
            return
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r12, int r13) {
            r11 = this;
            com.apple.android.music.player.e1 r12 = r11.f46350b
            com.apple.android.music.common.activity.BaseActivity r13 = r12.K()
            if (r13 == 0) goto L12
            com.apple.android.music.common.activity.BaseActivity r13 = r12.K()
            r0 = 2131364277(0x7f0a09b5, float:1.8348387E38)
            M9.p.a(r13, r0)
        L12:
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r0 = r13.getActionName()
            java.lang.String r1 = "actionType"
            r10.put(r1, r0)
            java.lang.String r0 = "targetId"
            java.lang.String r1 = "AudioQualitySettings"
            r10.put(r0, r1)
            com.apple.android.music.common.activity.BaseActivity r12 = r12.K()
            java.lang.String r0 = "cancel"
            java.lang.String[] r6 = new java.lang.String[]{r1, r0}
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r8 = r0.getTargetName()
            java.lang.String r9 = r13.getActionName()
            java.lang.String r5 = r11.f46349a
            java.lang.String r7 = "AudioQualitySettings"
            java.lang.String r2 = "QualityDisclosureModal"
            java.lang.String r3 = "Audio Quality Disclosure"
            r4 = 0
            r1 = r12
            com.apple.android.music.metrics.b.y(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }
}
