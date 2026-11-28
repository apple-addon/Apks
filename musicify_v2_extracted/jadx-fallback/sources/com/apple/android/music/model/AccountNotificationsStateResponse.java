package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AccountNotificationsStateResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("pushNotificationSettings")
    @com.google.gson.annotations.Expose
    private java.util.List<com.apple.android.music.model.PushNotificationSetting> pushNotificationSettings;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PushNotificationType extends java.lang.Enum<com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType> {
        private static final /* synthetic */ com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType[] $VALUES = null;
        public static final com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType NOTIFICATION_SETTING_ARTISTS_SHOWS = null;
        public static final com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType NOTIFICATION_SETTING_CONCERTS = null;
        public static final com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType NOTIFICATION_SETTING_FRIENDS = null;
        private final java.lang.String identifier;

        private static /* synthetic */ com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType[] $values() {
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType[] r0 = new com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = new com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType
                r1 = 0
                java.lang.String r2 = "notifications.music.account.artistsAndShows"
                java.lang.String r3 = "NOTIFICATION_SETTING_ARTISTS_SHOWS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS = r0
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = new com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType
                r1 = 1
                java.lang.String r2 = "notifications.music.account.friends"
                java.lang.String r3 = "NOTIFICATION_SETTING_FRIENDS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS = r0
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = new com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType
                r1 = 2
                java.lang.String r2 = "notifications.music.account.concerts"
                java.lang.String r3 = "NOTIFICATION_SETTING_CONCERTS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS = r0
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType[] r0 = $values()
                com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.$VALUES = r0
                return
        }

        private PushNotificationType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.identifier = r3
                return
        }

        public static /* bridge */ /* synthetic */ java.lang.String a(com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType r0) {
                java.lang.String r0 = r0.identifier
                return r0
        }

        public static com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType> r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = (com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType) r1
                return r1
        }

        public static com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType[] values() {
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType[] r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType[] r0 = (com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType[]) r0
                return r0
        }

        public java.lang.String getValue() {
                r0 = this;
                java.lang.String r0 = r0.identifier
                return r0
        }
    }

    public AccountNotificationsStateResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.pushNotificationSettings = r0
            return
    }

    public java.util.List<com.apple.android.music.model.PushNotificationSetting> getPushNotificationSettings() {
            r0 = this;
            java.util.List<com.apple.android.music.model.PushNotificationSetting> r0 = r0.pushNotificationSettings
            return r0
    }

    public com.apple.android.music.model.PushNotificationSetting getSettingByType(com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType r4) {
            r3 = this;
            java.util.List<com.apple.android.music.model.PushNotificationSetting> r3 = r3.pushNotificationSettings
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.PushNotificationSetting r0 = (com.apple.android.music.model.PushNotificationSetting) r0
            java.lang.String r1 = r0.getName()
            if (r1 == 0) goto L6
            java.lang.String r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.a(r4)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L6
            return r0
        L23:
            r3 = 0
            return r3
    }

    public com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType getTypeBySetting(com.apple.android.music.model.PushNotificationSetting r6) {
            r5 = this;
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType[] r5 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.values()
            int r0 = r5.length
            r1 = 0
        L6:
            if (r1 >= r0) goto L1c
            r2 = r5[r1]
            java.lang.String r3 = r6.getName()
            java.lang.String r4 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.a(r2)
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto L19
            return r2
        L19:
            int r1 = r1 + 1
            goto L6
        L1c:
            r5 = 0
            return r5
    }

    public void setPushNotificationSettings(java.util.List<com.apple.android.music.model.PushNotificationSetting> r1) {
            r0 = this;
            r0.pushNotificationSettings = r1
            return
    }
}
