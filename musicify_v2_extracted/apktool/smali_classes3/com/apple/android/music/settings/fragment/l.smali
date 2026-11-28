.class public final Lcom/apple/android/music/settings/fragment/l;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# instance fields
.field public final synthetic T:Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/l;->T:Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/l;->T:Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 2
    .line 3
    iget-object p3, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    iget-object v0, p3, Lq8/V4;->i0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, p4

    .line 12
    :goto_0
    if-ne p1, v0, :cond_3

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->c:Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->c:Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/common/AppSettingsViewModel;->isInvoiceSeenByUser()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p4

    .line 34
    :cond_1
    invoke-virtual {p1, p2, p4}, Lcom/apple/android/music/common/AppSettingsViewModel;->updateInvoiceSettings(Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void

    .line 38
    :cond_3
    if-eqz p3, :cond_4

    .line 39
    .line 40
    iget-object v0, p3, Lq8/V4;->l0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_4
    move-object v0, p4

    .line 44
    :goto_1
    if-ne p1, v0, :cond_5

    .line 45
    .line 46
    sget-object p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_FRIENDS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_3

    .line 53
    :cond_5
    if-eqz p3, :cond_6

    .line 54
    .line 55
    iget-object v0, p3, Lq8/V4;->j0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_6
    move-object v0, p4

    .line 59
    :goto_2
    if-ne p1, v0, :cond_7

    .line 60
    .line 61
    sget-object p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_3

    .line 68
    :cond_7
    if-eqz p3, :cond_8

    .line 69
    .line 70
    iget-object p4, p3, Lq8/V4;->k0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 71
    .line 72
    :cond_8
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_9

    .line 77
    .line 78
    sget-object p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    goto :goto_3

    .line 85
    :cond_9
    const-string p1, ""

    .line 86
    .line 87
    :goto_3
    invoke-static {p1, p2}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationSettingsToServer(Ljava/lang/String;Z)Lzh/m;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    new-instance p4, Lcom/apple/android/music/settings/fragment/k;

    .line 92
    .line 93
    invoke-direct {p4, p1, p2}, Lcom/apple/android/music/settings/fragment/k;-><init>(Ljava/lang/String;Z)V

    .line 94
    .line 95
    .line 96
    new-instance p1, LG8/e;

    .line 97
    .line 98
    const/4 p2, 0x4

    .line 99
    invoke-direct {p1, p0, p2}, LG8/e;-><init>(Ljava/lang/Object;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p3, p4, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 103
    .line 104
    .line 105
    return-void
.end method
