package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum NotificationChannelType extends java.lang.Enum<com.apple.android.music.pushnotifications.NotificationChannelType> {
    private static final /* synthetic */ com.apple.android.music.pushnotifications.NotificationChannelType[] $VALUES = null;
    public static final com.apple.android.music.pushnotifications.NotificationChannelType ARTIST_AND_SHOWS = null;
    public static final com.apple.android.music.pushnotifications.NotificationChannelType CONCERTS = null;
    public static final com.apple.android.music.pushnotifications.NotificationChannelType FRIENDS = null;
    private com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType notificationType;
    private final int titleRes;

    private static /* synthetic */ com.apple.android.music.pushnotifications.NotificationChannelType[] $values() {
            com.apple.android.music.pushnotifications.NotificationChannelType r0 = com.apple.android.music.pushnotifications.NotificationChannelType.FRIENDS
            com.apple.android.music.pushnotifications.NotificationChannelType r1 = com.apple.android.music.pushnotifications.NotificationChannelType.ARTIST_AND_SHOWS
            com.apple.android.music.pushnotifications.NotificationChannelType r2 = com.apple.android.music.pushnotifications.NotificationChannelType.CONCERTS
            com.apple.android.music.pushnotifications.NotificationChannelType[] r0 = new com.apple.android.music.pushnotifications.NotificationChannelType[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.pushnotifications.NotificationChannelType r0 = new com.apple.android.music.pushnotifications.NotificationChannelType
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
            r2 = 2132017450(0x7f14012a, float:1.9673179E38)
            java.lang.String r3 = "FRIENDS"
            r4 = 0
            r0.<init>(r3, r4, r1, r2)
            com.apple.android.music.pushnotifications.NotificationChannelType.FRIENDS = r0
            com.apple.android.music.pushnotifications.NotificationChannelType r0 = new com.apple.android.music.pushnotifications.NotificationChannelType
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            r2 = 2132017448(0x7f140128, float:1.9673175E38)
            java.lang.String r3 = "ARTIST_AND_SHOWS"
            r4 = 1
            r0.<init>(r3, r4, r1, r2)
            com.apple.android.music.pushnotifications.NotificationChannelType.ARTIST_AND_SHOWS = r0
            com.apple.android.music.pushnotifications.NotificationChannelType r0 = new com.apple.android.music.pushnotifications.NotificationChannelType
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
            r2 = 2132018032(0x7f140370, float:1.967436E38)
            java.lang.String r3 = "CONCERTS"
            r4 = 2
            r0.<init>(r3, r4, r1, r2)
            com.apple.android.music.pushnotifications.NotificationChannelType.CONCERTS = r0
            com.apple.android.music.pushnotifications.NotificationChannelType[] r0 = $values()
            com.apple.android.music.pushnotifications.NotificationChannelType.$VALUES = r0
            return
    }

    private NotificationChannelType(java.lang.String r1, int r2, com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.notificationType = r3
            r0.titleRes = r4
            return
    }

    public static com.apple.android.music.pushnotifications.NotificationChannelType getNotificationChannelType(com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType r5) {
            com.apple.android.music.pushnotifications.NotificationChannelType[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r4 = r3.notificationType
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L13
            return r3
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            r5 = 0
            return r5
    }

    public static com.apple.android.music.pushnotifications.NotificationChannelType getNotificationChannelType(java.lang.String r5) {
            com.apple.android.music.pushnotifications.NotificationChannelType[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L1a
            r3 = r0[r2]
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r4 = r3.notificationType
            java.lang.String r4 = r4.getValue()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L17
            return r3
        L17:
            int r2 = r2 + 1
            goto L6
        L1a:
            r5 = 0
            return r5
    }

    public static com.apple.android.music.pushnotifications.NotificationChannelType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.pushnotifications.NotificationChannelType> r0 = com.apple.android.music.pushnotifications.NotificationChannelType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.pushnotifications.NotificationChannelType r1 = (com.apple.android.music.pushnotifications.NotificationChannelType) r1
            return r1
    }

    public static com.apple.android.music.pushnotifications.NotificationChannelType[] values() {
            com.apple.android.music.pushnotifications.NotificationChannelType[] r0 = com.apple.android.music.pushnotifications.NotificationChannelType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.pushnotifications.NotificationChannelType[] r0 = (com.apple.android.music.pushnotifications.NotificationChannelType[]) r0
            return r0
    }

    public com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType getNotificationType() {
            r0 = this;
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = r0.notificationType
            return r0
    }

    public int getTitleResId() {
            r0 = this;
            int r0 = r0.titleRes
            return r0
    }
}
