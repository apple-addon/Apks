.class public Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;
.super Lcom/google/firebase/messaging/FirebaseMessagingService;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# static fields
.field private static final KEY_CONTENT_TYPE_GZIP:Ljava/lang/String; = "application/gzip"

.field private static final KEY_MESSAGE:Ljava/lang/String; = "message"

.field private static final MAX_VERSION_SUPPORTED:I = 0x6

.field public static final NOTIFICATIONS_CHANNEL_SOCIAL:Ljava/lang/String; = "SOCIAL"

.field public static final NOTIFICATIONS_GROUP:Ljava/lang/String; = "NOTIFICATIONS_GROUP"

.field public static final NOTIFICATIONS_GROUP_ID:I = 0x0

.field private static final TAG:Ljava/lang/String; = "PushNotificationsService"


# instance fields
.field private fuseEvictionAlertPayload:Lcom/apple/android/music/model/notifications/Payload;

.field private pushType:Lcom/apple/android/music/model/notifications/PushType;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private adjustDeepLink(Ljava/lang/String;)Landroid/net/Uri;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "ls"

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-virtual {p0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v0, "true"

    .line 23
    .line 24
    invoke-virtual {p0, p1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/medialibrary/results/j;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->lambda$updateSubscribedPlaylist$2(Lcom/apple/android/medialibrary/results/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->lambda$onMessageReceived$0(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/model/notifications/CloudPayload;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->lambda$onMessageReceived$1(Lcom/apple/android/music/model/notifications/CloudPayload;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getAps(Lcom/apple/android/music/model/notifications/Message;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Message;->getAps()Lgk/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v1, "application/gzip"

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Message;->getContentType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    :try_start_0
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/CompressionUtil;->decompressGzipBase64(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move-object v0, p0

    .line 36
    :goto_0
    return-object v0
.end method

.method private getButtonPendingIntent(Landroid/content/Context;Lcom/apple/android/music/model/notifications/Button;ILcom/apple/android/music/model/notifications/Payload;)Landroid/app/PendingIntent;
    .locals 8

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getClientActionDeepLink()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->adjustDeepLink(Ljava/lang/String;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v2, 0x1f

    .line 15
    .line 16
    const-string v3, "notificationUrl"

    .line 17
    .line 18
    const-string v4, "notificationText"

    .line 19
    .line 20
    const-string v5, "notificationTitle"

    .line 21
    .line 22
    const-string v6, "\"playlistCollaborationRequest\""

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    if-lt v1, v2, :cond_3

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getServerAction()Lcom/apple/android/music/model/notifications/ServerAction;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getServerAction()Lcom/apple/android/music/model/notifications/ServerAction;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    invoke-direct {p0, p2, p3, v7}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->getButtonPendingIntentWithBroadcast(Lcom/apple/android/music/model/notifications/Button;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_0
    const/high16 p0, 0xc000000

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    new-instance v1, Landroid/content/Intent;

    .line 53
    .line 54
    const-string v2, "android.intent.action.VIEW"

    .line 55
    .line 56
    invoke-direct {v1, v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    sget-object v7, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->TAP:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 64
    .line 65
    if-ne v2, v7, :cond_1

    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getMetrics()Lgk/l;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-eqz v2, :cond_1

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getMetrics()Lgk/l;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-eqz p2, :cond_1

    .line 86
    .line 87
    new-instance p2, Landroid/os/Bundle;

    .line 88
    .line 89
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p4}, Lcom/apple/android/music/model/notifications/Payload;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {p2, v5, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p4}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p4

    .line 103
    invoke-virtual {p2, v4, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p4

    .line 110
    invoke-virtual {p2, v3, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, p2}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 114
    .line 115
    .line 116
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    sget-object p2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 120
    .line 121
    invoke-static {p1, p3, v1, p0}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_2
    new-instance p2, Landroid/content/Intent;

    .line 127
    .line 128
    invoke-direct {p2}, Landroid/content/Intent;-><init>()V

    .line 129
    .line 130
    .line 131
    sget-object p4, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 132
    .line 133
    invoke-static {p1, p3, p2, p0}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :cond_3
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    sget-object v1, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->TAP:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 143
    .line 144
    if-ne p1, v1, :cond_5

    .line 145
    .line 146
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getMetrics()Lgk/l;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_5

    .line 151
    .line 152
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/Button;->getMetrics()Lgk/l;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p1, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_5

    .line 165
    .line 166
    new-instance v7, Landroid/os/Bundle;

    .line 167
    .line 168
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p4}, Lcom/apple/android/music/model/notifications/Payload;->getTitle()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {v7, v5, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p4}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {v7, v4, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    if-eqz v0, :cond_4

    .line 186
    .line 187
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    goto :goto_0

    .line 192
    :cond_4
    const-string p1, ""

    .line 193
    .line 194
    :goto_0
    invoke-virtual {v7, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_5
    invoke-direct {p0, p2, p3, v7}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->getButtonPendingIntentWithBroadcast(Lcom/apple/android/music/model/notifications/Button;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    return-object p0
.end method

.method private getButtonPendingIntentWithBroadcast(Lcom/apple/android/music/model/notifications/Button;ILandroid/os/Bundle;)Landroid/app/PendingIntent;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Button;->getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Landroid/content/Intent;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const-class v3, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;

    .line 33
    .line 34
    invoke-direct {v1, v0, v2, p0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;Landroid/content/Context;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->NOTIFICATIONS_BUTTON:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    sget-object p1, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->NOTIFICATION_ID:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    if-eqz p3, :cond_0

    .line 48
    .line 49
    invoke-virtual {v1, p3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    :cond_0
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 53
    .line 54
    const/high16 p1, 0xc000000

    .line 55
    .line 56
    invoke-static {p0, p2, v1, p1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method private static synthetic lambda$onMessageReceived$0(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static synthetic lambda$onMessageReceived$1(Lcom/apple/android/music/model/notifications/CloudPayload;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CloudPayload;->getRevisionId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    :goto_0
    cmp-long p0, v2, v0

    .line 42
    .line 43
    if-lez p0, :cond_2

    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, LG6/g;

    .line 56
    .line 57
    invoke-interface {p0}, LG6/g;->J()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->Push:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 68
    .line 69
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/library/a;->v0(Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    new-instance v0, LI3/d;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p0, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 85
    .line 86
    .line 87
    :cond_2
    :goto_1
    return-void
.end method

.method private static synthetic lambda$updateSubscribedPlaylist$2(Lcom/apple/android/medialibrary/results/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private parseNotification(Lcom/apple/android/music/model/notifications/Message;Z)Lcom/apple/android/music/model/notifications/Payload;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->getAps(Lcom/apple/android/music/model/notifications/Message;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    sget-object p1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 12
    .line 13
    sget-object p1, Lcom/apple/android/music/model/notifications/NotificationSerializer;->INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->parseSilentPayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/SilentPayload;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/SilentPayload;->getPayload()Lcom/apple/android/music/model/notifications/Payload;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object p1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 27
    .line 28
    sget-object p1, Lcom/apple/android/music/model/notifications/NotificationSerializer;->INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->parsePayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Payload;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_2
    :goto_0
    if-eqz v0, :cond_7

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/Payload;->getVersion()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/4 p1, 0x6

    .line 41
    if-le p0, p1, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/Payload;->getIsExplicit()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    invoke-static {}, Lja/L0;->d()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_4

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    sget-object p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType:[I

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/Payload;->getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    aget p0, p0, p1

    .line 68
    .line 69
    const/4 p1, 0x1

    .line 70
    if-eq p0, p1, :cond_6

    .line 71
    .line 72
    const/4 p1, 0x2

    .line 73
    if-eq p0, p1, :cond_5

    .line 74
    .line 75
    :goto_1
    return-object v0

    .line 76
    :cond_5
    sget-object p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-static {p0}, Lja/I0;->a(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_6
    sget-object p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_FRIENDS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {p0}, Lja/I0;->a(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    :cond_7
    :goto_2
    return-object v0
.end method

.method public static saveFuseDialogEvent(Lcom/apple/android/music/model/notifications/PushType;Lcom/apple/android/music/model/notifications/Payload;)V
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/pushnotifications/PendingDialog;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/PushType;->getIndex()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/pushnotifications/PendingDialog;-><init>(ILcom/apple/android/music/model/notifications/Payload;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->v(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    aget v0, v0, v1

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    if-eq v0, v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x1a

    .line 35
    .line 36
    if-eq v0, v1, :cond_0

    .line 37
    .line 38
    const/16 v1, 0x1b

    .line 39
    .line 40
    if-eq v0, v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    sget-object p0, Lja/a1;->a:Lja/a1;

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    sget-object v0, Lja/a1;->m:LO2/e$a;

    .line 56
    .line 57
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    sget-object p0, Lja/c;->a:Lja/c;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object v0, Lja/c;->E:LO2/e$a;

    .line 71
    .line 72
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private setupInboxSummaryBundleNotification()Lk2/m;
    .locals 2

    .line 1
    new-instance v0, Lk2/m;

    .line 2
    .line 3
    const-string v1, "SOCIAL"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, v0, Lk2/m;->w:Landroid/app/Notification;

    .line 9
    .line 10
    const v1, 0x7f08034a

    .line 11
    .line 12
    .line 13
    iput v1, p0, Landroid/app/Notification;->icon:I

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    iput-boolean p0, v0, Lk2/m;->o:Z

    .line 17
    .line 18
    const/16 v1, 0x10

    .line 19
    .line 20
    invoke-virtual {v0, v1, p0}, Lk2/m;->d(IZ)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x2

    .line 24
    iput p0, v0, Lk2/m;->j:I

    .line 25
    .line 26
    const-string p0, "NOTIFICATIONS_GROUP"

    .line 27
    .line 28
    iput-object p0, v0, Lk2/m;->n:Ljava/lang/String;

    .line 29
    .line 30
    return-object v0
.end method

.method private updateSubscribedPlaylist(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_3

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 48
    .line 49
    sget-object v3, LM6/d$b;->ID_TYPE_SAGA_ID:LM6/d$b;

    .line 50
    .line 51
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    new-instance v1, LM6/d;

    .line 56
    .line 57
    invoke-direct {v1, v2, v3, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-lez p1, :cond_3

    .line 69
    .line 70
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->SubscribedPlaylistManual:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 71
    .line 72
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/medialibrary/library/a;->w0(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance p1, LJ3/m;

    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    invoke-direct {p1, v0}, LJ3/m;-><init>(I)V

    .line 80
    .line 81
    .line 82
    new-instance v0, Lcom/apple/android/music/common/D0;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public onBrowserConnected(LJ4/x;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p1}, LJ4/B;->g()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "com.apple.android.music.IS_REMOTE_PLAYBACK"

    .line 9
    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    :cond_0
    invoke-virtual {p1}, LJ4/B;->isPlaying()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v1, :cond_4

    .line 22
    .line 23
    if-eqz v0, :cond_4

    .line 24
    .line 25
    invoke-virtual {p1}, LJ4/B;->stop()V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->pushType:Lcom/apple/android/music/model/notifications/PushType;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    aget p1, p1, v0

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    if-eq p1, v0, :cond_2

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    const/4 v1, 0x0

    .line 43
    if-eq p1, v0, :cond_1

    .line 44
    .line 45
    move-object p1, v1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p1, Lcom/apple/android/music/events/FuseEvictionAlertEvent;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    :goto_0
    move-object v3, v1

    .line 53
    move-object v1, p1

    .line 54
    move-object p1, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->fuseEvictionAlertPayload:Lcom/apple/android/music/model/notifications/Payload;

    .line 57
    .line 58
    new-instance p1, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;

    .line 59
    .line 60
    invoke-direct {p1, v1}, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;-><init>(Lcom/apple/android/music/model/notifications/Payload;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :goto_1
    if-eqz v1, :cond_4

    .line 65
    .line 66
    sget-boolean v0, Lcom/apple/android/music/AMApplicationObserver;->h:Z

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->pushType:Lcom/apple/android/music/model/notifications/PushType;

    .line 71
    .line 72
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->saveFuseDialogEvent(Lcom/apple/android/music/model/notifications/PushType;Lcom/apple/android/music/model/notifications/Payload;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0, v1}, Llh/b;->f(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    :catch_0
    :cond_4
    return-void
.end method

.method public bridge synthetic onConnectionFailed()V
    .locals 0

    .line 1
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/firebase/messaging/EnhancedIntentService;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onMessageReceived(Lcom/google/firebase/messaging/RemoteMessage;)V
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_b

    .line 14
    .line 15
    :cond_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p1}, Lcom/google/firebase/messaging/RemoteMessage;->getFrom()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    goto/16 :goto_b

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, Lcom/google/firebase/messaging/RemoteMessage;->getFrom()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    sget-object v1, Lja/t0;->a:Lja/t0;

    .line 38
    .line 39
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    sget-object v3, Lja/t0;->d:LO2/e$a;

    .line 46
    .line 47
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    goto/16 :goto_b

    .line 60
    .line 61
    :cond_2
    invoke-virtual {p1}, Lcom/google/firebase/messaging/RemoteMessage;->getNotification()Lcom/google/firebase/messaging/RemoteMessage$Notification;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/google/firebase/messaging/RemoteMessage;->getNotification()Lcom/google/firebase/messaging/RemoteMessage$Notification;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/google/firebase/messaging/RemoteMessage$Notification;->getBody()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    :cond_3
    invoke-virtual {p1}, Lcom/google/firebase/messaging/RemoteMessage;->getData()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_4

    .line 83
    .line 84
    new-instance p0, Ljava/lang/Exception;

    .line 85
    .line 86
    const-string p1, "onMessageReceived() Empty message, returning early"

    .line 87
    .line 88
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_4
    const-string v2, "message"

    .line 96
    .line 97
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/google/firebase/messaging/RemoteMessage;->getData()Ljava/util/Map;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    if-nez v1, :cond_5

    .line 111
    .line 112
    goto/16 :goto_b

    .line 113
    .line 114
    :cond_5
    sget-object p1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 115
    .line 116
    sget-object p1, Lcom/apple/android/music/model/notifications/NotificationSerializer;->INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 117
    .line 118
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->parseMessage(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Message;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    if-nez v2, :cond_6

    .line 126
    .line 127
    new-instance p0, Ljava/lang/Exception;

    .line 128
    .line 129
    const-string p1, "onMessageReceived() Failed to parse message from messageString: "

    .line 130
    .line 131
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Message;->getAps()Lgk/l;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Message;->getPushType()Lcom/apple/android/music/model/notifications/PushType;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    const/4 v5, 0x0

    .line 151
    if-eqz v3, :cond_7

    .line 152
    .line 153
    :try_start_0
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    goto :goto_0

    .line 158
    :cond_7
    move-object v6, v5

    .line 159
    :goto_0
    invoke-virtual {p1, v6}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->parseApsPayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    if-eqz p1, :cond_8

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/ApsPayload;->getPushType()Lcom/apple/android/music/model/notifications/PushType;

    .line 166
    .line 167
    .line 168
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 169
    goto :goto_1

    .line 170
    :catch_0
    move-object p1, v5

    .line 171
    :cond_8
    :goto_1
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    iput-object v4, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->pushType:Lcom/apple/android/music/model/notifications/PushType;

    .line 175
    .line 176
    sget-object v6, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 177
    .line 178
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    aget v4, v6, v4

    .line 183
    .line 184
    const/4 v6, 0x0

    .line 185
    const/4 v7, 0x1

    .line 186
    if-eq v4, v7, :cond_24

    .line 187
    .line 188
    const/4 v8, 0x2

    .line 189
    if-eq v4, v8, :cond_21

    .line 190
    .line 191
    const/4 v9, 0x3

    .line 192
    if-eq v4, v9, :cond_23

    .line 193
    .line 194
    if-eq v4, v0, :cond_1c

    .line 195
    .line 196
    packed-switch v4, :pswitch_data_0

    .line 197
    .line 198
    .line 199
    packed-switch v4, :pswitch_data_1

    .line 200
    .line 201
    .line 202
    goto/16 :goto_a

    .line 203
    .line 204
    :pswitch_0
    if-nez p1, :cond_9

    .line 205
    .line 206
    const-string v5, "MusicConcertsUpdate: apsPayload is null, skipping"

    .line 207
    .line 208
    goto/16 :goto_a

    .line 209
    .line 210
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/ApsPayload;->getAps()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    sget-object p1, Lja/r;->a:Lja/r;

    .line 215
    .line 216
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 217
    .line 218
    sget-object p1, LXj/b;->b:LXj/b;

    .line 219
    .line 220
    new-instance v0, Lja/u;

    .line 221
    .line 222
    invoke-direct {v0, v8, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 223
    .line 224
    .line 225
    invoke-static {p1, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    check-cast p1, Lj8/B;

    .line 230
    .line 231
    if-eqz p1, :cond_29

    .line 232
    .line 233
    invoke-static {p1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    if-eqz p0, :cond_29

    .line 250
    .line 251
    if-eqz p1, :cond_29

    .line 252
    .line 253
    if-eqz v0, :cond_29

    .line 254
    .line 255
    new-instance v2, Lcom/apple/android/music/pushnotifications/ConcertPostNotificationEventData;

    .line 256
    .line 257
    invoke-direct {v2, p0, p1, v0}, Lcom/apple/android/music/pushnotifications/ConcertPostNotificationEventData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v2}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->postNotification(Lcom/apple/android/music/pushnotifications/ConcertPostNotificationEventData;)V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_a

    .line 264
    .line 265
    :pswitch_1
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Message;->getAccountFlags()Lcom/apple/android/music/model/notifications/AccountFlags;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    invoke-direct {p0, v2}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->getAps(Lcom/apple/android/music/model/notifications/Message;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    sget-object p1, Lcom/apple/android/music/model/notifications/NotificationSerializer;->INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 277
    .line 278
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->parseAccountFlags(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/AccountFlags;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    if-nez p0, :cond_a

    .line 283
    .line 284
    const-string v5, "UpdateExplicitVerificationPreference: accountFlags is null, skipping"

    .line 285
    .line 286
    goto/16 :goto_a

    .line 287
    .line 288
    :cond_a
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    new-instance v0, Lcom/apple/android/music/commerce/events/ExplicitTimeStampUpdatedEvent;

    .line 293
    .line 294
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/AccountFlags;->getVerifiedExpirationDate()J

    .line 295
    .line 296
    .line 297
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    goto/16 :goto_a

    .line 304
    .line 305
    :pswitch_2
    invoke-direct {p0, v2}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->getAps(Lcom/apple/android/music/model/notifications/Message;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->o(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayloadAps;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    if-nez p0, :cond_b

    .line 314
    .line 315
    const-string v5, "InappMessage: inappPayloadAps is null, skipping"

    .line 316
    .line 317
    goto/16 :goto_a

    .line 318
    .line 319
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayloadAps;->getPayload()Lcom/apple/android/music/model/notifications/InappPayload;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    if-nez p0, :cond_c

    .line 324
    .line 325
    const-string v5, "InappMessage: null InappMessage payload!"

    .line 326
    .line 327
    goto/16 :goto_a

    .line 328
    .line 329
    :cond_c
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 330
    .line 331
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->handleInappNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getSerialNumber()J

    .line 343
    .line 344
    .line 345
    move-result-wide p0

    .line 346
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 351
    .line 352
    .line 353
    move-result-object p0

    .line 354
    sget-object p1, Lja/t0;->b:LO2/e$a;

    .line 355
    .line 356
    invoke-virtual {v0, p1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    goto/16 :goto_a

    .line 360
    .line 361
    :pswitch_3
    sget-boolean p1, Lcom/apple/android/music/AMApplicationObserver;->h:Z

    .line 362
    .line 363
    if-eqz p1, :cond_d

    .line 364
    .line 365
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->pushType:Lcom/apple/android/music/model/notifications/PushType;

    .line 366
    .line 367
    invoke-static {p0, v5}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->saveFuseDialogEvent(Lcom/apple/android/music/model/notifications/PushType;Lcom/apple/android/music/model/notifications/Payload;)V

    .line 368
    .line 369
    .line 370
    goto/16 :goto_a

    .line 371
    .line 372
    :cond_d
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    new-instance p1, Lcom/apple/android/music/events/FuseCancelSubscriptionEvent;

    .line 377
    .line 378
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 379
    .line 380
    .line 381
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    goto/16 :goto_a

    .line 385
    .line 386
    :pswitch_4
    if-nez v3, :cond_e

    .line 387
    .line 388
    const-string v5, "PanamaPIC: messageAps is null, skipping"

    .line 389
    .line 390
    goto/16 :goto_a

    .line 391
    .line 392
    :cond_e
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    const-string v0, "input"

    .line 397
    .line 398
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    sget-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 402
    .line 403
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 404
    .line 405
    .line 406
    sget-object v2, Lcom/apple/android/music/model/notifications/PUPayload;->Companion:Lcom/apple/android/music/model/notifications/PUPayload$Companion;

    .line 407
    .line 408
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/PUPayload$Companion;->serializer()Lbk/c;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    invoke-virtual {v0, v2, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    check-cast p1, Lcom/apple/android/music/model/notifications/PUPayload;

    .line 417
    .line 418
    if-eqz p1, :cond_f

    .line 419
    .line 420
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/PUPayload;->shouldInvokePriceChangeFlow()Z

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    goto :goto_2

    .line 429
    :cond_f
    const-string v0, "null"

    .line 430
    .line 431
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    if-nez p1, :cond_10

    .line 435
    .line 436
    const-string v5, "PanamaPIC: priceUpdatePayload is null, skipping"

    .line 437
    .line 438
    goto/16 :goto_a

    .line 439
    .line 440
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/PUPayload;->shouldInvokePriceChangeFlow()Z

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    if-eqz v0, :cond_11

    .line 445
    .line 446
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->pushType:Lcom/apple/android/music/model/notifications/PushType;

    .line 447
    .line 448
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->saveFuseDialogEvent(Lcom/apple/android/music/model/notifications/PushType;Lcom/apple/android/music/model/notifications/Payload;)V

    .line 449
    .line 450
    .line 451
    goto/16 :goto_a

    .line 452
    .line 453
    :cond_11
    sget-object p0, Lja/a1;->a:Lja/a1;

    .line 454
    .line 455
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 456
    .line 457
    .line 458
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 459
    .line 460
    .line 461
    move-result-object p0

    .line 462
    sget-object p1, Lja/a1;->m:LO2/e$a;

    .line 463
    .line 464
    invoke-virtual {p0, p1, v5}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    goto/16 :goto_a

    .line 468
    .line 469
    :pswitch_5
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 470
    .line 471
    .line 472
    move-result-object p0

    .line 473
    new-instance p1, Lcom/apple/android/music/events/RadioRecentlyPlayedUpdateEvent;

    .line 474
    .line 475
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 476
    .line 477
    .line 478
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 479
    .line 480
    .line 481
    goto/16 :goto_a

    .line 482
    .line 483
    :pswitch_6
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 484
    .line 485
    .line 486
    move-result-object p0

    .line 487
    new-instance p1, Lcom/apple/android/music/events/RecentlyPlayedUpdateEvent;

    .line 488
    .line 489
    invoke-direct {p1}, Lcom/apple/android/music/events/RecentlyPlayedUpdateEvent;-><init>()V

    .line 490
    .line 491
    .line 492
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    goto/16 :goto_a

    .line 496
    .line 497
    :pswitch_7
    if-nez v3, :cond_12

    .line 498
    .line 499
    const-string v5, "BookkeeperUpdate: messageAps is null, skipping"

    .line 500
    .line 501
    goto/16 :goto_a

    .line 502
    .line 503
    :cond_12
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object p0

    .line 507
    const-string p1, "version"

    .line 508
    .line 509
    const-string v0, "domain"

    .line 510
    .line 511
    const-string v2, "dsid"

    .line 512
    .line 513
    if-eqz p0, :cond_19

    .line 514
    .line 515
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    if-nez v3, :cond_13

    .line 520
    .line 521
    goto/16 :goto_6

    .line 522
    .line 523
    :cond_13
    :try_start_1
    sget-object v3, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 524
    .line 525
    invoke-virtual {v3, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 526
    .line 527
    .line 528
    move-result-object p0

    .line 529
    instance-of v3, p0, Lgk/y;

    .line 530
    .line 531
    if-eqz v3, :cond_19

    .line 532
    .line 533
    const-class v3, Lcom/apple/android/music/model/notifications/BookkeeperPayload;

    .line 534
    .line 535
    new-array v4, v6, [Ljava/lang/Class;

    .line 536
    .line 537
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 538
    .line 539
    .line 540
    move-result-object v3

    .line 541
    invoke-virtual {v3, v7}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 542
    .line 543
    .line 544
    new-array v4, v6, [Ljava/lang/Object;

    .line 545
    .line 546
    invoke-virtual {v3, v4}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    check-cast v3, Lcom/apple/android/music/model/notifications/BookkeeperPayload;

    .line 551
    .line 552
    move-object v4, p0

    .line 553
    check-cast v4, Lgk/y;

    .line 554
    .line 555
    invoke-virtual {v4, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v4

    .line 559
    check-cast v4, Lgk/l;

    .line 560
    .line 561
    if-eqz v4, :cond_15

    .line 562
    .line 563
    invoke-static {v4}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 564
    .line 565
    .line 566
    move-result-object v4

    .line 567
    instance-of v6, v4, Lgk/w;

    .line 568
    .line 569
    if-eqz v6, :cond_14

    .line 570
    .line 571
    move-object v4, v5

    .line 572
    goto :goto_3

    .line 573
    :cond_14
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v4

    .line 577
    :goto_3
    if-eqz v4, :cond_15

    .line 578
    .line 579
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 580
    .line 581
    .line 582
    invoke-static {v3, v2, v4}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 583
    .line 584
    .line 585
    :cond_15
    move-object v2, p0

    .line 586
    check-cast v2, Lgk/y;

    .line 587
    .line 588
    invoke-virtual {v2, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v2

    .line 592
    check-cast v2, Lgk/l;

    .line 593
    .line 594
    if-eqz v2, :cond_17

    .line 595
    .line 596
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 597
    .line 598
    .line 599
    move-result-object v2

    .line 600
    instance-of v4, v2, Lgk/w;

    .line 601
    .line 602
    if-eqz v4, :cond_16

    .line 603
    .line 604
    move-object v2, v5

    .line 605
    goto :goto_4

    .line 606
    :cond_16
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    :goto_4
    if-eqz v2, :cond_17

    .line 611
    .line 612
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 613
    .line 614
    .line 615
    invoke-static {v3, v0, v2}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 616
    .line 617
    .line 618
    :cond_17
    check-cast p0, Lgk/y;

    .line 619
    .line 620
    invoke-virtual {p0, p1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object p0

    .line 624
    check-cast p0, Lgk/l;

    .line 625
    .line 626
    if-eqz p0, :cond_1a

    .line 627
    .line 628
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 629
    .line 630
    .line 631
    move-result-object p0

    .line 632
    instance-of v0, p0, Lgk/w;

    .line 633
    .line 634
    if-eqz v0, :cond_18

    .line 635
    .line 636
    move-object p0, v5

    .line 637
    goto :goto_5

    .line 638
    :cond_18
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object p0

    .line 642
    :goto_5
    if-eqz p0, :cond_1a

    .line 643
    .line 644
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    invoke-static {v3, p1, p0}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 648
    .line 649
    .line 650
    goto :goto_7

    .line 651
    :catch_1
    :cond_19
    :goto_6
    move-object v3, v5

    .line 652
    :cond_1a
    :goto_7
    if-eqz v3, :cond_1b

    .line 653
    .line 654
    invoke-virtual {v3}, Lcom/apple/android/music/model/notifications/BookkeeperPayload;->getVersion()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object p0

    .line 658
    invoke-static {p0}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 659
    .line 660
    .line 661
    move-result p0

    .line 662
    if-eqz p0, :cond_1b

    .line 663
    .line 664
    invoke-static {}, LU9/d;->b()V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v3}, Lcom/apple/android/music/model/notifications/BookkeeperPayload;->getVersion()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    goto/16 :goto_a

    .line 671
    .line 672
    :cond_1b
    const-string v5, "BookkeeperUpdate: bookkeeperPayload is null or invalid, ignoring sync"

    .line 673
    .line 674
    goto/16 :goto_a

    .line 675
    .line 676
    :pswitch_8
    sget-object p1, LQb/a;->a:LQb/a;

    .line 677
    .line 678
    new-instance v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$2;

    .line 679
    .line 680
    invoke-direct {v0, p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$2;-><init>(Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 684
    .line 685
    .line 686
    invoke-static {v7, v7, v0}, LQb/a;->c(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    goto/16 :goto_a

    .line 690
    .line 691
    :cond_1c
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 692
    .line 693
    .line 694
    move-result-object p1

    .line 695
    if-eqz p1, :cond_20

    .line 696
    .line 697
    if-nez v3, :cond_1d

    .line 698
    .line 699
    goto :goto_8

    .line 700
    :cond_1d
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object p1

    .line 704
    sget-object v2, Lcom/apple/android/music/model/notifications/NotificationSerializer;->INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 705
    .line 706
    invoke-virtual {v2, p1}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->parseCloudPayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CloudPayload;

    .line 707
    .line 708
    .line 709
    move-result-object p1

    .line 710
    if-nez p1, :cond_1e

    .line 711
    .line 712
    const-string v5, "SagaUpdate: cloudPayload is null!"

    .line 713
    .line 714
    goto/16 :goto_a

    .line 715
    .line 716
    :cond_1e
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/CloudPayload;->getCloudIds()Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v2

    .line 720
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 721
    .line 722
    .line 723
    move-result v3

    .line 724
    if-nez v3, :cond_1f

    .line 725
    .line 726
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 727
    .line 728
    .line 729
    move-result v3

    .line 730
    if-le v3, v8, :cond_1f

    .line 731
    .line 732
    new-instance p1, Ljava/util/ArrayList;

    .line 733
    .line 734
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 735
    .line 736
    .line 737
    move-result v0

    .line 738
    sub-int/2addr v0, v7

    .line 739
    invoke-virtual {v2, v7, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    const-string v2, ","

    .line 744
    .line 745
    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 746
    .line 747
    .line 748
    move-result-object v0

    .line 749
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 754
    .line 755
    .line 756
    invoke-direct {p0, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->updateSubscribedPlaylist(Ljava/util/List;)V

    .line 757
    .line 758
    .line 759
    goto :goto_a

    .line 760
    :cond_1f
    new-instance p0, Landroid/os/Handler;

    .line 761
    .line 762
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 763
    .line 764
    .line 765
    move-result-object v2

    .line 766
    invoke-direct {p0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 767
    .line 768
    .line 769
    new-instance v2, LR1/a;

    .line 770
    .line 771
    invoke-direct {v2, p1, v0}, LR1/a;-><init>(Ljava/lang/Object;I)V

    .line 772
    .line 773
    .line 774
    invoke-virtual {p0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 775
    .line 776
    .line 777
    goto :goto_a

    .line 778
    :cond_20
    :goto_8
    const-string v5, "SagaUpdate: library not ready or messageAps is null, skipping"

    .line 779
    .line 780
    goto :goto_a

    .line 781
    :cond_21
    if-eqz v3, :cond_22

    .line 782
    .line 783
    invoke-direct {p0, v2, v7}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->parseNotification(Lcom/apple/android/music/model/notifications/Message;Z)Lcom/apple/android/music/model/notifications/Payload;

    .line 784
    .line 785
    .line 786
    move-result-object p1

    .line 787
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->fuseEvictionAlertPayload:Lcom/apple/android/music/model/notifications/Payload;

    .line 788
    .line 789
    goto :goto_9

    .line 790
    :cond_22
    const-string v5, "FuseSlotEvictionAlertCustomMessage: messageAps is null, skipping"

    .line 791
    .line 792
    :cond_23
    :goto_9
    new-instance p1, Landroid/os/Handler;

    .line 793
    .line 794
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 799
    .line 800
    .line 801
    new-instance v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$1;

    .line 802
    .line 803
    invoke-direct {v0, p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$1;-><init>(Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 807
    .line 808
    .line 809
    goto :goto_a

    .line 810
    :cond_24
    if-nez v3, :cond_25

    .line 811
    .line 812
    const-string v5, "LoudNotification: messageAps is null, skipping"

    .line 813
    .line 814
    goto :goto_a

    .line 815
    :cond_25
    invoke-direct {p0, v2, v6}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->parseNotification(Lcom/apple/android/music/model/notifications/Message;Z)Lcom/apple/android/music/model/notifications/Payload;

    .line 816
    .line 817
    .line 818
    move-result-object p1

    .line 819
    if-nez p1, :cond_26

    .line 820
    .line 821
    const-string v5, "LoudNotification: loudPayload is null, skipping"

    .line 822
    .line 823
    goto :goto_a

    .line 824
    :cond_26
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getPayloadType()Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 829
    .line 830
    .line 831
    if-eqz v0, :cond_28

    .line 832
    .line 833
    sget-object p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType:[I

    .line 834
    .line 835
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 836
    .line 837
    .line 838
    move-result p1

    .line 839
    aget p0, p0, p1

    .line 840
    .line 841
    if-eq p0, v7, :cond_27

    .line 842
    .line 843
    goto :goto_a

    .line 844
    :cond_27
    sget-object p0, LXa/h;->a:LXa/h$a;

    .line 845
    .line 846
    invoke-static {}, LXa/h$a;->c()V

    .line 847
    .line 848
    .line 849
    goto :goto_a

    .line 850
    :cond_28
    invoke-virtual {p0, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->showNotification(Lcom/apple/android/music/model/notifications/Payload;)V

    .line 851
    .line 852
    .line 853
    :cond_29
    :goto_a
    if-eqz v5, :cond_2a

    .line 854
    .line 855
    new-instance p0, Ljava/lang/Exception;

    .line 856
    .line 857
    const-string p1, "PushNotificationsService::onMessageReceived() "

    .line 858
    .line 859
    const-string v0, ", message: "

    .line 860
    .line 861
    invoke-static {p1, v5, v0, v1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 862
    .line 863
    .line 864
    move-result-object p1

    .line 865
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 866
    .line 867
    .line 868
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 869
    .line 870
    .line 871
    :cond_2a
    :goto_b
    return-void

    .line 872
    nop

    .line 873
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch

    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    :pswitch_data_1
    .packed-switch 0x1a
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onNewToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/firebase/messaging/FirebaseMessagingService;->onNewToken(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->f()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, LA/b;->g()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public showNotification(Lcom/apple/android/music/model/notifications/Payload;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lk2/q;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lk2/q;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, v1, Lk2/q;->a:Landroid/app/NotificationManager;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getNotAfter()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    invoke-static {v0}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    cmp-long v0, v2, v0

    .line 40
    .line 41
    if-lez v0, :cond_0

    .line 42
    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    goto/16 :goto_3

    .line 66
    .line 67
    :cond_1
    sget-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->ARTIST_AND_SHOWS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getNotificationType()Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v3, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->SOCIAL:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 82
    .line 83
    if-ne v2, v3, :cond_2

    .line 84
    .line 85
    sget-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->FRIENDS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getNotificationType()Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    goto :goto_0

    .line 96
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    sget-object v3, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->CONTENT:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 101
    .line 102
    if-ne v2, v3, :cond_3

    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getNotificationType()Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    const/4 v0, 0x1

    .line 128
    invoke-static {v1, v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationChannel(Ljava/lang/String;Z)V

    .line 129
    .line 130
    .line 131
    sget-object v2, Lja/c;->a:Lja/c;

    .line 132
    .line 133
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 134
    .line 135
    sget-object v2, LXj/b;->b:LXj/b;

    .line 136
    .line 137
    new-instance v3, Lja/j;

    .line 138
    .line 139
    const/4 v4, 0x2

    .line 140
    const/4 v5, 0x0

    .line 141
    invoke-direct {v3, v4, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v2, v3}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    check-cast v2, Ljava/lang/Number;

    .line 149
    .line 150
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    new-instance v3, Lk2/m;

    .line 155
    .line 156
    invoke-direct {v3, p0, v1}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-object v1, v3, Lk2/m;->w:Landroid/app/Notification;

    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getTitle()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-static {v5}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    iput-object v5, v3, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 170
    .line 171
    iput v4, v3, Lk2/m;->j:I

    .line 172
    .line 173
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-static {v5}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    iput-object v5, v3, Lk2/m;->f:Ljava/lang/CharSequence;

    .line 182
    .line 183
    const v5, 0x7f08034a

    .line 184
    .line 185
    .line 186
    iput v5, v1, Landroid/app/Notification;->icon:I

    .line 187
    .line 188
    const/16 v5, 0x10

    .line 189
    .line 190
    invoke-virtual {v3, v5, v0}, Lk2/m;->d(IZ)V

    .line 191
    .line 192
    .line 193
    const-string v5, "NOTIFICATIONS_GROUP"

    .line 194
    .line 195
    iput-object v5, v3, Lk2/m;->n:Ljava/lang/String;

    .line 196
    .line 197
    new-instance v5, Lk2/l;

    .line 198
    .line 199
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    invoke-static {v6}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    iput-object v6, v5, Lk2/l;->b:Ljava/lang/CharSequence;

    .line 211
    .line 212
    invoke-virtual {v3, v5}, Lk2/m;->f(Lk2/o;)V

    .line 213
    .line 214
    .line 215
    sget-object v5, Landroid/provider/Settings$System;->DEFAULT_NOTIFICATION_URI:Landroid/net/Uri;

    .line 216
    .line 217
    iput-object v5, v1, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 218
    .line 219
    const/4 v5, -0x1

    .line 220
    iput v5, v1, Landroid/app/Notification;->audioStreamType:I

    .line 221
    .line 222
    invoke-static {}, Lk2/m$a;->b()Landroid/media/AudioAttributes$Builder;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    const/4 v6, 0x4

    .line 227
    invoke-static {v5, v6}, Lk2/m$a;->c(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    const/4 v6, 0x5

    .line 232
    invoke-static {v5, v6}, Lk2/m$a;->d(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    invoke-static {v5}, Lk2/m$a;->a(Landroid/media/AudioAttributes$Builder;)Landroid/media/AudioAttributes;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    iput-object v5, v1, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 241
    .line 242
    iput v0, v3, Lk2/m;->s:I

    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getAdditionalProperties()Ljava/util/HashMap;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getButtons()Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    const/4 v6, 0x0

    .line 253
    if-eqz v5, :cond_7

    .line 254
    .line 255
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getButtons()Ljava/util/List;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 264
    .line 265
    .line 266
    move-result v7

    .line 267
    if-eqz v7, :cond_7

    .line 268
    .line 269
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    check-cast v7, Lcom/apple/android/music/model/notifications/Button;

    .line 274
    .line 275
    if-nez v7, :cond_4

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :cond_4
    invoke-virtual {v7}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v7}, Lcom/apple/android/music/model/notifications/Button;->getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 282
    .line 283
    .line 284
    move-result-object v8

    .line 285
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v7}, Lcom/apple/android/music/model/notifications/Button;->getTargetId()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    invoke-direct {p0, p0, v7, v2, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->getButtonPendingIntent(Landroid/content/Context;Lcom/apple/android/music/model/notifications/Button;ILcom/apple/android/music/model/notifications/Payload;)Landroid/app/PendingIntent;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    sget-object v9, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes:[I

    .line 296
    .line 297
    invoke-virtual {v7}, Lcom/apple/android/music/model/notifications/Button;->getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 298
    .line 299
    .line 300
    move-result-object v10

    .line 301
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 302
    .line 303
    .line 304
    move-result v10

    .line 305
    aget v9, v9, v10

    .line 306
    .line 307
    if-eq v9, v0, :cond_6

    .line 308
    .line 309
    if-eq v9, v4, :cond_5

    .line 310
    .line 311
    const/4 v10, 0x3

    .line 312
    if-eq v9, v10, :cond_5

    .line 313
    .line 314
    goto :goto_1

    .line 315
    :cond_5
    invoke-virtual {v7}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    iget-object v9, v3, Lk2/m;->b:Ljava/util/ArrayList;

    .line 320
    .line 321
    new-instance v10, Lk2/j;

    .line 322
    .line 323
    invoke-direct {v10, v6, v8, v7}, Lk2/j;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    goto :goto_1

    .line 330
    :cond_6
    iput-object v8, v3, Lk2/m;->g:Landroid/app/PendingIntent;

    .line 331
    .line 332
    goto :goto_1

    .line 333
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getNotificationMetrics()Lgk/l;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    if-eqz v0, :cond_8

    .line 338
    .line 339
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getNotificationMetrics()Lgk/l;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    sget-object v4, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 348
    .line 349
    new-instance v4, Lcom/apple/android/music/figarometrics/events/NotificationsEvent;

    .line 350
    .line 351
    sget-object v5, Lcom/apple/android/music/figarometrics/events/Event$EventType;->notificationRequest:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 352
    .line 353
    sget-object v7, Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;->notification:Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;

    .line 354
    .line 355
    invoke-direct {v4, v5, v7, v0}, Lcom/apple/android/music/figarometrics/events/NotificationsEvent;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-virtual {v0, v4}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 363
    .line 364
    .line 365
    :cond_8
    const-string v0, "notification"

    .line 366
    .line 367
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Landroid/app/NotificationManager;

    .line 372
    .line 373
    invoke-direct {p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->setupInboxSummaryBundleNotification()Lk2/m;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    if-eqz v4, :cond_9

    .line 378
    .line 379
    if-eqz v0, :cond_9

    .line 380
    .line 381
    invoke-virtual {v4}, Lk2/m;->a()Landroid/app/Notification;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-virtual {v0, v6, v4}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 386
    .line 387
    .line 388
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getArtworkUrl()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 393
    .line 394
    .line 395
    move-result v5

    .line 396
    if-nez v5, :cond_a

    .line 397
    .line 398
    const-string v5, "isq08"

    .line 399
    .line 400
    const-string v6, "is3"

    .line 401
    .line 402
    invoke-virtual {v4, v5, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    :cond_a
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 407
    .line 408
    .line 409
    move-result-object v5

    .line 410
    invoke-static {v5}, Lcom/bumptech/glide/c;->d(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    invoke-virtual {v5, v4}, Lcom/bumptech/glide/l;->p(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    new-instance v6, Lad/f;

    .line 419
    .line 420
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 421
    .line 422
    .line 423
    sget-object v7, Led/e;->b:Led/e$b;

    .line 424
    .line 425
    invoke-virtual {v5, v6, v6, v5, v7}, Lcom/bumptech/glide/k;->P(Lbd/i;Lad/f;Lad/a;Ljava/util/concurrent/Executor;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v6}, Lad/f;->get()Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v5

    .line 432
    check-cast v5, Ljava/io/File;

    .line 433
    .line 434
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    invoke-static {v5}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    invoke-virtual {v3, v5}, Lk2/m;->e(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 443
    .line 444
    .line 445
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    if-eqz v4, :cond_b

    .line 450
    .line 451
    goto :goto_2

    .line 452
    :catch_0
    move-exception v4

    .line 453
    invoke-virtual {v4}, Ljava/lang/Throwable;->printStackTrace()V

    .line 454
    .line 455
    .line 456
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 457
    .line 458
    .line 459
    move-result-object p1

    .line 460
    sget-object v4, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->SOCIAL:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 461
    .line 462
    if-ne p1, v4, :cond_b

    .line 463
    .line 464
    if-eqz v1, :cond_b

    .line 465
    .line 466
    const-string p1, "followerName"

    .line 467
    .line 468
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object p1

    .line 472
    check-cast p1, Ljava/lang/String;

    .line 473
    .line 474
    if-eqz p1, :cond_b

    .line 475
    .line 476
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 477
    .line 478
    .line 479
    move-result-object p0

    .line 480
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->createNotificationMonogram(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 481
    .line 482
    .line 483
    move-result-object p0

    .line 484
    if-eqz p0, :cond_b

    .line 485
    .line 486
    invoke-virtual {v3, p0}, Lk2/m;->e(Landroid/graphics/Bitmap;)V

    .line 487
    .line 488
    .line 489
    :cond_b
    if-eqz v0, :cond_c

    .line 490
    .line 491
    invoke-virtual {v3}, Lk2/m;->a()Landroid/app/Notification;

    .line 492
    .line 493
    .line 494
    move-result-object p0

    .line 495
    invoke-virtual {v0, v2, p0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 496
    .line 497
    .line 498
    :cond_c
    :goto_3
    return-void
.end method
