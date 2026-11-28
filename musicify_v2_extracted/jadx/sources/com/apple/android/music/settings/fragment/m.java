package com.apple.android.music.settings.fragment;

import com.apple.android.music.model.AccountNotificationsStateResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements Dh.e<AccountNotificationsStateResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationsSettingsFragment f49206a;

    public m(NotificationsSettingsFragment notificationsSettingsFragment) {
        this.f49206a = notificationsSettingsFragment;
    }

    @Override // Dh.e
    public final void accept(AccountNotificationsStateResponse accountNotificationsStateResponse) {
        AccountNotificationsStateResponse pushNotificationSettings = accountNotificationsStateResponse;
        kotlin.jvm.internal.l.g(pushNotificationSettings, "pushNotificationSettings");
        this.f49206a.f1(true, pushNotificationSettings.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS), pushNotificationSettings.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS), pushNotificationSettings.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS));
    }
}
