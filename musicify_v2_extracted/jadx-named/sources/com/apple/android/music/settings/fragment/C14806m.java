package com.apple.android.music.settings.fragment;

import com.apple.android.music.model.AccountNotificationsStateResponse;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14806m implements InterfaceC0873e<AccountNotificationsStateResponse> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NotificationsSettingsFragment f50574a;

    public C14806m(NotificationsSettingsFragment notificationsSettingsFragment) {
        this.f50574a = notificationsSettingsFragment;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(AccountNotificationsStateResponse accountNotificationsStateResponse) {
        AccountNotificationsStateResponse pushNotificationSettings = accountNotificationsStateResponse;
        C19981l.m26525g(pushNotificationSettings, "pushNotificationSettings");
        this.f50574a.m18965f1(true, pushNotificationSettings.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS), pushNotificationSettings.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS), pushNotificationSettings.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS));
    }
}
