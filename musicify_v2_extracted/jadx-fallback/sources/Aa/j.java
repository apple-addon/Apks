package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f397b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f396a = r2
            r0.f397b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r26, java.lang.Object r27, java.lang.Object r28) {
            r25 = this;
            r0 = r25
            java.lang.String r1 = "KEY_ITEM_TARGET_TYPE_ORDINAL"
            java.lang.String r2 = "targetType"
            java.lang.String r3 = "entities"
            java.lang.Object r4 = r0.f397b
            int r0 = r0.f396a
            switch(r0) {
                case 0: goto L8a;
                case 1: goto L5c;
                default: goto Lf;
            }
        Lf:
            r0 = r26
            S.b1 r0 = (S.InterfaceC2050b1) r0
            r0 = r27
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r28
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r1 & 17
            r3 = 16
            r5 = 1
            if (r2 == r3) goto L28
            r2 = r5
            goto L29
        L28:
            r2 = 0
        L29:
            r1 = r1 & r5
            boolean r1 = r0.s(r1, r2)
            if (r1 == 0) goto L54
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            r20 = 0
            r22 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r23 = 0
            r24 = 131070(0x1fffe, float:1.83668E-40)
            r21 = r0
            p331q0.g1.b(r5, r6, r7, r9, r11, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L59
        L54:
            r21 = r0
            r21.I()
        L59:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L5c:
            r0 = r26
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5 = r27
            java.util.List r5 = (java.util.List) r5
            r6 = r28
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r6
            kotlin.jvm.internal.l.g(r5, r3)
            kotlin.jvm.internal.l.g(r6, r2)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            int r3 = r6.ordinal()
            r2.putInt(r1, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            int r1 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r4 = (com.apple.android.music.social.fragments.SocialProfileRoomFragment) r4
            r4.onLockupClicked(r0, r5, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L8a:
            r0 = r26
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5 = r27
            java.util.List r5 = (java.util.List) r5
            r6 = r28
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r6
            kotlin.jvm.internal.l.g(r5, r3)
            kotlin.jvm.internal.l.g(r6, r2)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            int r3 = r6.ordinal()
            r2.putInt(r1, r3)
            com.apple.android.music.room2.PathRoomFragment r4 = (com.apple.android.music.room2.PathRoomFragment) r4
            com.apple.android.music.room2.PathRoomFragment.access$onLockupClicked(r4, r0, r5, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
