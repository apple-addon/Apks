package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h {
    public static /* synthetic */ android.text.BoringLayout a(java.lang.CharSequence r12, android.text.TextPaint r13, int r14, android.text.Layout.Alignment r15, android.text.BoringLayout.Metrics r16, boolean r17, android.text.TextUtils.TruncateAt r18, int r19) {
            android.text.BoringLayout r0 = new android.text.BoringLayout
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r11 = 1
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public static /* bridge */ /* synthetic */ java.io.Serializable b(android.os.Bundle r2) {
            java.lang.String r0 = "notificationUpsellDialogType"
            java.lang.Class<com.apple.android.music.pushnotifications.fragment.NotificationUpsellType> r1 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.class
            java.io.Serializable r2 = r2.getSerializable(r0, r1)
            return r2
    }
}
