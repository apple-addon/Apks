.class public final Lcom/apple/android/music/settings/fragment/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/m;->a:Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    .line 2
    .line 3
    const-string v0, "pushNotificationSettings"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_FRIENDS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/m;->a:Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-virtual {p0, v2, v0, v1, p1}, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->f1(ZLcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
