package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements Dh.e<com.apple.android.music.model.AccountNotificationsStateResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.NotificationsSettingsFragment f49206a;

    public m(com.apple.android.music.settings.fragment.NotificationsSettingsFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f49206a = r1
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.music.model.AccountNotificationsStateResponse r4) {
            r3 = this;
            com.apple.android.music.model.AccountNotificationsStateResponse r4 = (com.apple.android.music.model.AccountNotificationsStateResponse) r4
            java.lang.String r0 = "pushNotificationSettings"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
            com.apple.android.music.model.PushNotificationSetting r0 = r4.getSettingByType(r0)
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            com.apple.android.music.model.PushNotificationSetting r1 = r4.getSettingByType(r1)
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
            com.apple.android.music.model.PushNotificationSetting r4 = r4.getSettingByType(r2)
            com.apple.android.music.settings.fragment.NotificationsSettingsFragment r3 = r3.f49206a
            r2 = 1
            r3.f1(r2, r0, r1, r4)
            return
    }
}
