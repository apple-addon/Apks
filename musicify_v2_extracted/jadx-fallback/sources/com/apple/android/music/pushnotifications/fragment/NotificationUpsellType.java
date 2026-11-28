package com.apple.android.music.pushnotifications.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0002\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "NOTIFICATION_UPSELL_NONE", "NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST", "NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum NotificationUpsellType extends java.lang.Enum<com.apple.android.music.pushnotifications.fragment.NotificationUpsellType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] $VALUES = null;
    public static final com.apple.android.music.pushnotifications.fragment.NotificationUpsellType NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON = null;
    public static final com.apple.android.music.pushnotifications.fragment.NotificationUpsellType NOTIFICATION_UPSELL_NONE = null;
    public static final com.apple.android.music.pushnotifications.fragment.NotificationUpsellType NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST = null;
    private final int type;

    private static final /* synthetic */ com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] $values() {
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r0 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_NONE
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r2 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] r0 = new com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r0 = new com.apple.android.music.pushnotifications.fragment.NotificationUpsellType
            java.lang.String r1 = "NOTIFICATION_UPSELL_NONE"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_NONE = r0
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r0 = new com.apple.android.music.pushnotifications.fragment.NotificationUpsellType
            java.lang.String r1 = "NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST = r0
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r0 = new com.apple.android.music.pushnotifications.fragment.NotificationUpsellType
            java.lang.String r1 = "NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON = r0
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] r0 = $values()
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.$ENTRIES = r0
            return
    }

    private NotificationUpsellType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.type = r3
            return
    }

    public static p169hi.a<com.apple.android.music.pushnotifications.fragment.NotificationUpsellType> getEntries() {
            hi.a r0 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.pushnotifications.fragment.NotificationUpsellType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.pushnotifications.fragment.NotificationUpsellType> r0 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = (com.apple.android.music.pushnotifications.fragment.NotificationUpsellType) r1
            return r1
    }

    public static com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] values() {
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] r0 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] r0 = (com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[]) r0
            return r0
    }

    public final int getType() {
            r0 = this;
            int r0 = r0.type
            return r0
    }

    public final int type() {
            r0 = this;
            int r0 = r0.type
            return r0
    }
}
