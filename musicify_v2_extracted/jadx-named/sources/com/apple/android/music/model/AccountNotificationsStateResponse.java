package com.apple.android.music.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AccountNotificationsStateResponse extends C8236c {

    @SerializedName("pushNotificationSettings")
    @Expose
    private List<PushNotificationSetting> pushNotificationSettings = Collections.EMPTY_LIST;

    /* JADX INFO: compiled from: MusicApp */
    public enum PushNotificationType {
        NOTIFICATION_SETTING_ARTISTS_SHOWS("notifications.music.account.artistsAndShows"),
        NOTIFICATION_SETTING_FRIENDS("notifications.music.account.friends"),
        NOTIFICATION_SETTING_CONCERTS("notifications.music.account.concerts");

        private final String identifier;

        PushNotificationType(String str) {
            this.identifier = str;
        }

        public String getValue() {
            return this.identifier;
        }
    }

    public List<PushNotificationSetting> getPushNotificationSettings() {
        return this.pushNotificationSettings;
    }

    public PushNotificationSetting getSettingByType(PushNotificationType pushNotificationType) {
        for (PushNotificationSetting pushNotificationSetting : this.pushNotificationSettings) {
            String name = pushNotificationSetting.getName();
            if (name != null && name.equals(pushNotificationType.identifier)) {
                return pushNotificationSetting;
            }
        }
        return null;
    }

    public PushNotificationType getTypeBySetting(PushNotificationSetting pushNotificationSetting) {
        for (PushNotificationType pushNotificationType : PushNotificationType.values()) {
            if (pushNotificationSetting.getName().equalsIgnoreCase(pushNotificationType.identifier)) {
                return pushNotificationType;
            }
        }
        return null;
    }

    public void setPushNotificationSettings(List<PushNotificationSetting> list) {
        this.pushNotificationSettings = list;
    }
}
