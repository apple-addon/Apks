.class public Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# static fields
.field public static final CANCEL_ALL_DOWNLOADS_ID:I = 0x64

.field public static NOTIFICATIONS_BUTTON:Ljava/lang/String; = "NOTIFICATIONS_BUTTON"

.field public static NOTIFICATION_ID:Ljava/lang/String; = "NOTIFICATION_ID"

.field private static final TAG:Ljava/lang/String; = "NotificationBroadcastReceiver"


# instance fields
.field handler:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->handler:Landroid/os/Handler;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->lambda$onReceive$0(Lcom/apple/android/music/model/BaseResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private adjustDeepLink(Ljava/lang/String;)Landroid/net/Uri;
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "ls"

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "true"

    .line 19
    .line 20
    invoke-virtual {p0, p1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static synthetic b()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->lambda$cancelAllDownloads$1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cancelAllDownloads()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/pushnotifications/a;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private checkActiveNotifications(Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string p0, "notification"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/app/NotificationManager;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p0, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/NotificationManager;->getActiveNotifications()[Landroid/service/notification/StatusBarNotification;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    array-length v2, p0

    .line 20
    move v3, v1

    .line 21
    move v4, v3

    .line 22
    :goto_0
    if-ge v3, v2, :cond_1

    .line 23
    .line 24
    aget-object v5, p0, v3

    .line 25
    .line 26
    invoke-virtual {v5}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    const-string v6, "NOTIFICATIONS_GROUP"

    .line 33
    .line 34
    invoke-virtual {v5}, Landroid/app/Notification;->getGroup()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 p0, 0x1

    .line 50
    if-gt v4, p0, :cond_2

    .line 51
    .line 52
    new-instance p0, Lk2/q;

    .line 53
    .line 54
    invoke-direct {p0, p1}, Lk2/q;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, Lk2/q;->a:Landroid/app/NotificationManager;

    .line 58
    .line 59
    invoke-virtual {p0, v0, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void

    .line 63
    :cond_3
    new-instance p0, Lk2/q;

    .line 64
    .line 65
    invoke-direct {p0, p1}, Lk2/q;-><init>(Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lk2/q;->a:Landroid/app/NotificationManager;

    .line 69
    .line 70
    invoke-virtual {p0, v0, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private static synthetic lambda$cancelAllDownloads$1()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$onReceive$0(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private openDeeplink(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 11
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->openDeeplink(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method private openDeeplink(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    if-nez p2, :cond_1

    goto :goto_0

    .line 2
    :cond_1
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v1, 0x10000000

    .line 3
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const/high16 v1, 0x20000

    .line 4
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    if-eqz p3, :cond_2

    .line 5
    invoke-virtual {v0, p3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 6
    :cond_2
    const-string p3, "musics://"

    invoke-virtual {p2, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 7
    const-string v1, "https://"

    invoke-virtual {p2, p3, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p2

    :cond_3
    if-eqz p2, :cond_4

    .line 8
    invoke-direct {p0, p2}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->adjustDeepLink(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :cond_4
    :goto_0
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p2, :cond_a

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->NOTIFICATIONS_BUTTON:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Lcom/apple/android/music/model/notifications/Button;

    .line 12
    .line 13
    sget-object v3, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->NOTIFICATION_ID:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p2, v3, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v2, :cond_a

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Button;->getMetrics()Lgk/l;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Button;->getServerAction()Lcom/apple/android/music/model/notifications/ServerAction;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    const/4 v5, 0x2

    .line 37
    const/4 v6, 0x1

    .line 38
    if-eqz v4, :cond_3

    .line 39
    .line 40
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/ServerAction;->getMethod()Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/ServerAction;->getBody()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/ServerAction;->getUrl()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/ServerAction;->getHeaders()Ljava/util/Map;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    if-eqz v7, :cond_2

    .line 57
    .line 58
    sget-object v11, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver$1;->$SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod:[I

    .line 59
    .line 60
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    aget v7, v11, v7

    .line 65
    .line 66
    if-eq v7, v6, :cond_1

    .line 67
    .line 68
    if-eq v7, v5, :cond_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    sget-object v7, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 72
    .line 73
    const-string v7, "url"

    .line 74
    .line 75
    invoke-static {v9, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v7, Lkb/e;

    .line 79
    .line 80
    invoke-direct {v7, v9, v8, v10}, Lkb/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 81
    .line 82
    .line 83
    new-instance v8, LMh/a;

    .line 84
    .line 85
    invoke-direct {v8, v7}, LMh/a;-><init>(Lzh/p;)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    invoke-virtual {v8, v7}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    move-object v9, v0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    const-class v7, Lcom/apple/android/music/model/BaseResponse;

    .line 99
    .line 100
    invoke-static {v9, v0, v10, v7}, Lkb/f;->a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    :goto_0
    move-object v7, v0

    .line 106
    move-object v9, v7

    .line 107
    :goto_1
    if-eqz v7, :cond_4

    .line 108
    .line 109
    sget-object v8, LWh/a;->c:LOh/f;

    .line 110
    .line 111
    invoke-virtual {v7, v8}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    new-instance v8, LJ3/e;

    .line 116
    .line 117
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 118
    .line 119
    .line 120
    new-instance v10, Lcom/apple/android/music/common/D0;

    .line 121
    .line 122
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v10}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    invoke-virtual {v7, v8, v10}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    move-object v9, v0

    .line 134
    :cond_4
    :goto_2
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Button;->getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    if-eqz v7, :cond_a

    .line 139
    .line 140
    sget-object v8, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver$1;->$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes:[I

    .line 141
    .line 142
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    aget v7, v8, v7

    .line 147
    .line 148
    if-eq v7, v6, :cond_8

    .line 149
    .line 150
    if-eq v7, v5, :cond_5

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_5
    if-nez v4, :cond_6

    .line 154
    .line 155
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Button;->getClientActionDeepLink()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v9

    .line 159
    :cond_6
    if-eqz v9, :cond_7

    .line 160
    .line 161
    invoke-direct {p0, p1, v9}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->openDeeplink(Landroid/content/Context;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    :cond_7
    if-eqz v3, :cond_a

    .line 165
    .line 166
    sget-object p2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 167
    .line 168
    new-instance p2, Lcom/apple/android/music/figarometrics/events/NotificationsEvent;

    .line 169
    .line 170
    sget-object v2, Lcom/apple/android/music/figarometrics/events/Event$EventType;->notificationAction:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 171
    .line 172
    sget-object v4, Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;->button:Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;

    .line 173
    .line 174
    invoke-direct {p2, v2, v4, v3}, Lcom/apple/android/music/figarometrics/events/NotificationsEvent;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-virtual {v2, p2}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_8
    if-eqz v3, :cond_9

    .line 186
    .line 187
    sget-object v4, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 188
    .line 189
    new-instance v4, Lcom/apple/android/music/figarometrics/events/NotificationsEvent;

    .line 190
    .line 191
    sget-object v5, Lcom/apple/android/music/figarometrics/events/Event$EventType;->notificationAction:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 192
    .line 193
    sget-object v6, Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;->notification:Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;

    .line 194
    .line 195
    invoke-direct {v4, v5, v6, v3}, Lcom/apple/android/music/figarometrics/events/NotificationsEvent;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;Lcom/apple/android/music/figarometrics/events/NotificationsEvent$TargetType;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v3, v4}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Button;->getClientActionDeepLink()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-direct {p0, p1, v2, p2}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->openDeeplink(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 214
    .line 215
    .line 216
    :cond_a
    :goto_3
    const/16 p2, 0x64

    .line 217
    .line 218
    if-eq v1, p2, :cond_b

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_b
    invoke-direct {p0}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->cancelAllDownloads()V

    .line 222
    .line 223
    .line 224
    :goto_4
    new-instance p2, Lk2/q;

    .line 225
    .line 226
    invoke-direct {p2, p1}, Lk2/q;-><init>(Landroid/content/Context;)V

    .line 227
    .line 228
    .line 229
    iget-object p2, p2, Lk2/q;->a:Landroid/app/NotificationManager;

    .line 230
    .line 231
    invoke-virtual {p2, v0, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 232
    .line 233
    .line 234
    invoke-direct {p0, p1}, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;->checkActiveNotifications(Landroid/content/Context;)V

    .line 235
    .line 236
    .line 237
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 238
    .line 239
    const/16 p2, 0x1e

    .line 240
    .line 241
    if-gt p0, p2, :cond_c

    .line 242
    .line 243
    new-instance p0, Landroid/content/Intent;

    .line 244
    .line 245
    const-string p2, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    .line 246
    .line 247
    invoke-direct {p0, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1, p0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 251
    .line 252
    .line 253
    :cond_c
    return-void
.end method
