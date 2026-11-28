package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.NotificationsSettingsFragment f49205T;

    public l(com.apple.android.music.settings.fragment.NotificationsSettingsFragment r1, android.content.Context r2) {
            r0 = this;
            r0.f49205T = r1
            r1 = 0
            r0.<init>(r2, r1)
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(android.widget.CompoundButton r2, boolean r3, com.apple.android.music.model.CollectionItemView r4, int r5) {
            r1 = this;
            com.apple.android.music.settings.fragment.NotificationsSettingsFragment r1 = r1.f49205T
            q8.V4 r4 = r1.f49162a
            r5 = 0
            if (r4 == 0) goto La
            com.apple.android.music.common.views.CustomSwitch r0 = r4.f71316i0
            goto Lb
        La:
            r0 = r5
        Lb:
            if (r2 != r0) goto L25
            com.apple.android.music.common.AppSettingsViewModel r2 = r1.f49164c
            if (r2 == 0) goto L24
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.apple.android.music.common.AppSettingsViewModel r1 = r1.f49164c
            if (r1 == 0) goto L21
            boolean r1 = r1.isInvoiceSeenByUser()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
        L21:
            r2.updateInvoiceSettings(r3, r5)
        L24:
            return
        L25:
            if (r4 == 0) goto L2a
            com.apple.android.music.common.views.CustomSwitch r0 = r4.f71319l0
            goto L2b
        L2a:
            r0 = r5
        L2b:
            if (r2 != r0) goto L34
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
            java.lang.String r2 = r2.getValue()
            goto L56
        L34:
            if (r4 == 0) goto L39
            com.apple.android.music.common.views.CustomSwitch r0 = r4.f71317j0
            goto L3a
        L39:
            r0 = r5
        L3a:
            if (r2 != r0) goto L43
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            java.lang.String r2 = r2.getValue()
            goto L56
        L43:
            if (r4 == 0) goto L47
            com.apple.android.music.common.views.CustomSwitch r5 = r4.f71318k0
        L47:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            if (r2 == 0) goto L54
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
            java.lang.String r2 = r2.getValue()
            goto L56
        L54:
            java.lang.String r2 = ""
        L56:
            zh.m r4 = com.apple.android.music.pushnotifications.PushNotificationsHandler.setNotificationSettingsToServer(r2, r3)
            com.apple.android.music.settings.fragment.k r5 = new com.apple.android.music.settings.fragment.k
            r5.<init>(r2, r3)
            G8.e r2 = new G8.e
            r3 = 4
            r2.<init>(r1, r3)
            r4.j(r5, r2)
            return
    }
}
