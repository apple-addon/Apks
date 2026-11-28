.class public Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "PushNotificationsHandler"

.field public static final TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST:Ljava/lang/String; = "inapp_notification_periodic_sync"

.field public static final TAG_RESTORE_WORK:Ljava/lang/String; = "single_restore_work"

.field public static final TAG_SINGLE_SYNC_WORK:Ljava/lang/String; = "single_sync_work"

.field private static final notificationChannelIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->notificationChannelIds:Ljava/util/Set;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->lambda$sendNotificationAllowExplicitRequest$2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->lambda$checkNotificationsSettingsInSync$4(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->lambda$sendRegistrationToServer$0(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static checkNotificationsSettingsInSync()V
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->isOnBoarded()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-static {}, LA/b;->g()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 27
    .line 28
    const-string v2, "dd-MM-yyyy"

    .line 29
    .line 30
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 31
    .line 32
    invoke-direct {v1, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 33
    .line 34
    .line 35
    sget-object v2, Lja/t0;->a:Lja/t0;

    .line 36
    .line 37
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Lja/t0;->f:LO2/e$a;

    .line 42
    .line 43
    sget-object v4, Lja/t0;->g:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v2, v3, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v1, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_0

    .line 72
    .line 73
    :try_start_0
    invoke-virtual {v1, v2}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v1, v5}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 82
    .line 83
    .line 84
    move-result-wide v6

    .line 85
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 86
    .line 87
    .line 88
    move-result-wide v1

    .line 89
    sub-long/2addr v6, v1

    .line 90
    const-wide/32 v1, 0x5265c00

    .line 91
    .line 92
    .line 93
    div-long/2addr v6, v1
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    long-to-int v1, v6

    .line 95
    goto :goto_0

    .line 96
    :catch_0
    :cond_0
    const/4 v1, 0x0

    .line 97
    :goto_0
    if-nez v3, :cond_1

    .line 98
    .line 99
    if-lez v1, :cond_2

    .line 100
    .line 101
    :cond_1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_2

    .line 113
    .line 114
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getNotificationsSettingsRequest()Lzh/m;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    new-instance v2, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;

    .line 119
    .line 120
    invoke-direct {v2, v5}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v2}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    new-instance v2, LJ3/i;

    .line 136
    .line 137
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 138
    .line 139
    .line 140
    new-instance v3, Lcom/apple/android/music/common/D0;

    .line 141
    .line 142
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v1, v2, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 150
    .line 151
    .line 152
    :cond_2
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getAllowExplicitNeedSync()Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_3

    .line 157
    .line 158
    invoke-static {}, Lja/L0;->d()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    invoke-static {v0, v1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendNotificationAllowExplicitRequest(Landroid/content/Context;Z)V

    .line 163
    .line 164
    .line 165
    :cond_3
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 166
    .line 167
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v1, Lk2/q;

    .line 172
    .line 173
    invoke-direct {v1, v0}, Lk2/q;-><init>(Landroid/content/Context;)V

    .line 174
    .line 175
    .line 176
    iget-object v0, v1, Lk2/q;->a:Landroid/app/NotificationManager;

    .line 177
    .line 178
    invoke-virtual {v0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    invoke-static {v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getMusicEnabledNeedSync(Z)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-eqz v1, :cond_4

    .line 187
    .line 188
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-static {v1, v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendNotificationEnableMusicRequest(Landroid/content/Context;Z)V

    .line 193
    .line 194
    .line 195
    :cond_4
    return-void
.end method

.method public static createNotificationChannel(Ljava/lang/String;II)V
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "notification"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroid/app/NotificationManager;

    .line 14
    .line 15
    new-instance v2, Landroid/app/NotificationChannel;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {v2, p0, p1, p2}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {v2, p1}, Landroid/app/NotificationChannel;->enableVibration(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p1}, Landroid/app/NotificationChannel;->enableLights(Z)V

    .line 29
    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->notificationChannelIds:Ljava/util/Set;

    .line 37
    .line 38
    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public static createNotificationMonogram(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x1050005

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    float-to-int v0, v0

    .line 13
    new-instance v1, Landroid/widget/FrameLayout;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f080750

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, Landroid/view/ViewGroup$LayoutParams;

    .line 33
    .line 34
    invoke-direct {v2, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const v2, 0x7f0d0796

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    invoke-virtual {p0, v2, v1, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const v1, 0x7f0a07a6

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroid/widget/TextView;

    .line 60
    .line 61
    sget v2, Lcom/apple/android/music/common/views/Monogram;->f:I

    .line 62
    .line 63
    invoke-static {p1}, Lcom/apple/android/music/utils/i;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    const/4 v3, 0x2

    .line 72
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    const/4 v3, 0x0

    .line 77
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    const/high16 p1, 0x41c00000    # 24.0f

    .line 85
    .line 86
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-virtual {p0, p1, v1}, Landroid/view/View;->measure(II)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v3, v3, v0, v0}, Landroid/view/View;->layout(IIII)V

    .line 101
    .line 102
    .line 103
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 104
    .line 105
    invoke-static {v0, v0, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance v0, Landroid/graphics/Canvas;

    .line 110
    .line 111
    invoke-direct {v0, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v0}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 115
    .line 116
    .line 117
    return-object p1
.end method

.method private static createRequestOperation(Ljava/lang/String;Lcom/apple/android/music/storeapi/bplist/a;)Ltb/c;
    .locals 2

    .line 1
    new-instance v0, Ltb/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ltb/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p0, "Content-Type"

    .line 15
    .line 16
    const-string v1, "application/x-apple-plist"

    .line 17
    .line 18
    invoke-virtual {v0, p0, v1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Ltb/c$a;->b([B)V

    .line 32
    .line 33
    .line 34
    iget-object p0, v0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ltb/c$a;->a()Ltb/b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method private static createSettingsListRequestBody(Ljava/lang/String;Z)Lcom/apple/android/music/model/AccountNotificationsStateResponse;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/apple/android/music/model/PushNotificationSetting;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/PushNotificationSetting;->setName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/PushNotificationSetting;->setIsEnabled(Ljava/lang/Boolean;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    new-instance p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->setPushNotificationSettings(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public static synthetic d(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->lambda$sendNotificationEnableMusicRequest$3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static deleteAllNotificationChannels()V
    .locals 5
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "notification"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/app/NotificationManager;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/app/NotificationChannel;

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->notificationChannelIds:Ljava/util/Set;

    .line 42
    .line 43
    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v3, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    return-void
.end method

.method public static deleteAllSocialNotificationChannels()V
    .locals 8
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "notification"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/app/NotificationManager;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->values()[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    array-length v2, v1

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v2, :cond_1

    .line 24
    .line 25
    aget-object v4, v1, v3

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getNotificationType()Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v5}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    sget-object v6, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->notificationChannelIds:Ljava/util/Set;

    .line 36
    .line 37
    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_0

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getNotificationType()Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v0, v4}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v6, v5}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const-string v1, "SOCIAL"

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method public static deleteNotificationChannelById(Ljava/lang/String;)V
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->notificationChannelIds:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "notification"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroid/app/NotificationManager;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1, p0}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public static synthetic e(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->lambda$sendRegistrationToServer$1(ZLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static enqueueRestoreInappNotificationsJob()V
    .locals 5

    .line 1
    invoke-static {}, LN5/Z;->e()LN5/Z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v1, LM5/u$a;

    .line 8
    .line 9
    const-class v2, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;

    .line 10
    .line 11
    invoke-direct {v1, v2}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v1, LM5/E$a;->c:Ljava/util/Set;

    .line 15
    .line 16
    const-string v3, "single_restore_work"

    .line 17
    .line 18
    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, LM5/E$a;->a()LM5/E;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    new-instance v2, LN5/C;

    .line 36
    .line 37
    sget-object v3, LM5/j;->KEEP:LM5/j;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct {v2, v0, v4, v3, v1}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LN5/C;->h1()LM5/v;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string v1, "enqueue needs at least one WorkRequest."

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0
.end method

.method public static forceInappNotificationsSyncJob()V
    .locals 5

    .line 1
    invoke-static {}, LN5/Z;->e()LN5/Z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v1, LM5/u$a;

    .line 8
    .line 9
    const-class v2, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationSyncWorker;

    .line 10
    .line 11
    invoke-direct {v1, v2}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v1, LM5/E$a;->c:Ljava/util/Set;

    .line 15
    .line 16
    const-string v3, "single_sync_work"

    .line 17
    .line 18
    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, LM5/E$a;->a()LM5/E;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    new-instance v2, LN5/C;

    .line 36
    .line 37
    sget-object v3, LM5/j;->KEEP:LM5/j;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct {v2, v0, v4, v3, v1}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LN5/C;->h1()LM5/v;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string v1, "enqueue needs at least one WorkRequest."

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0
.end method

.method private static getAllowExplicitBPlist(Ljava/lang/String;Z)Lcom/apple/android/music/storeapi/bplist/a;
    .locals 1

    .line 1
    const-string v0, "guid"

    .line 2
    .line 3
    invoke-static {v0, p0}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const-string p1, "true"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string p1, "false"

    .line 13
    .line 14
    :goto_0
    const-string v0, "enabled"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    const-string p1, "notification-type"

    .line 20
    .line 21
    const-string v0, "purchase"

    .line 22
    .line 23
    invoke-virtual {p0, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 27
    .line 28
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method private static getAllowExplicitNeedSync()Z
    .locals 3

    .line 1
    sget-object v0, Lja/t0;->a:Lja/t0;

    .line 2
    .line 3
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    sget-object v2, Lja/t0;->e:LO2/e$a;

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method private static getMusicEnabledBPlist(Ljava/lang/String;Z)Lcom/apple/android/music/storeapi/bplist/a;
    .locals 1

    .line 1
    const-string v0, "guid"

    .line 2
    .line 3
    invoke-static {v0, p0}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const-string p1, "1"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string p1, "0"

    .line 13
    .line 14
    :goto_0
    const-string v0, "enableSocial"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    new-instance p1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 20
    .line 21
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method private static getMusicEnabledNeedSync(Z)Z
    .locals 3

    .line 1
    sget-object v0, Lja/t0;->a:Lja/t0;

    .line 2
    .line 3
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    sget-object v2, Lja/t0;->h:LO2/e$a;

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eq v0, p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    :goto_0
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Lja/t0;->i:LO2/e$a;

    .line 33
    .line 34
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return p0
.end method

.method public static getNotificationSettingsFromServer()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getNotificationsSettingsRequest()Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$2;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$2;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public static getNotificationsSettingsRequest()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lkb/q;->a:Lcom/google/gson/Gson;

    .line 2
    .line 3
    new-instance v0, Lkb/m;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v1, LMh/a;

    .line 9
    .line 10
    invoke-direct {v1, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method private static getRegistrationBPlist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/bplist/a;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, LCk/b0;->J0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "device-name"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    const-string v1, "environment"

    .line 24
    .line 25
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const-string p0, "guid"

    .line 29
    .line 30
    invoke-virtual {v0, p0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    const-string p0, "token"

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    new-instance p0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-object p0
.end method

.method public static getSetNotificationsSettingsRequest(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/music/model/BaseResponse;",
            ">;"
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 5
    const-string v0, "response"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lgk/z;

    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 7
    new-instance v1, LCk/W;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, LCk/W;-><init>(Ljava/lang/Object;I)V

    const-string p0, "pushNotificationSettings"

    .line 8
    new-instance v2, Lgk/e;

    invoke-direct {v2}, Lgk/e;-><init>()V

    .line 9
    invoke-interface {v1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {v2}, Lgk/e;->b()Lgk/d;

    move-result-object v1

    .line 11
    invoke-virtual {v0, v1, p0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 12
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    move-result-object p0

    .line 14
    sget-object v0, Lkb/q;->a:Lcom/google/gson/Gson;

    .line 15
    const-string v0, "jsonBody"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Lkb/o;

    invoke-direct {v0, p0}, Lkb/o;-><init>(Ljava/lang/String;)V

    .line 17
    new-instance p0, LMh/a;

    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 18
    invoke-static {}, Lyh/a;->a()Lzh/l;

    move-result-object v0

    invoke-virtual {p0, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    move-result-object p0

    return-object p0
.end method

.method public static getSetNotificationsSettingsRequest(Ljava/util/List;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PushNotificationSetting;",
            ">;)",
            "Lzh/m<",
            "Lcom/apple/android/music/model/BaseResponse;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    invoke-direct {v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;-><init>()V

    .line 2
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->setPushNotificationSettings(Ljava/util/List;)V

    .line 3
    invoke-static {v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getSetNotificationsSettingsRequest(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method private static isOnBoarded()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method private static lambda$checkNotificationsSettingsInSync$4(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    sget-object v0, Lja/t0;->a:Lja/t0;

    .line 2
    .line 3
    const-string v0, "value"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lja/t0;->a:Lja/t0;

    .line 9
    .line 10
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lja/t0;->f:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v0, v1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static lambda$sendNotificationAllowExplicitRequest$2(Z)V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getPushAllowExplicitUrl()Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :try_start_0
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1, p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getAllowExplicitBPlist(Ljava/lang/String;Z)Lcom/apple/android/music/storeapi/bplist/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0, p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->createRequestOperation(Ljava/lang/String;Lcom/apple/android/music/storeapi/bplist/a;)Ltb/c;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    sget-object v0, LNj/Y;->b:LNj/T0;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Ltb/c;->b(LNj/T0;)Ltb/f;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iget-object v0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getError()Lcom/apple/android/music/storeapi/modelprivate/Error;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 74
    .line 75
    sget-object v2, Lja/t0;->e:LO2/e$a;

    .line 76
    .line 77
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    :catch_0
    :goto_1
    return-void
.end method

.method private static lambda$sendNotificationEnableMusicRequest$3(Z)V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getPushMusicEnableUrl()Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :try_start_0
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1, p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getMusicEnabledBPlist(Ljava/lang/String;Z)Lcom/apple/android/music/storeapi/bplist/a;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0, v1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->createRequestOperation(Ljava/lang/String;Lcom/apple/android/music/storeapi/bplist/a;)Ltb/c;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sget-object v1, LNj/Y;->b:LNj/T0;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ltb/c;->b(LNj/T0;)Ltb/f;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v0, v0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getError()Lcom/apple/android/music/storeapi/modelprivate/Error;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 74
    .line 75
    sget-object v2, Lja/t0;->i:LO2/e$a;

    .line 76
    .line 77
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    sget-object v0, Lja/t0;->a:Lja/t0;

    .line 81
    .line 82
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    sget-object v1, Lja/t0;->h:LO2/e$a;

    .line 91
    .line 92
    invoke-virtual {v0, v1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    :catch_0
    :cond_2
    :goto_1
    return-void
.end method

.method private static synthetic lambda$sendRegistrationToServer$0(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static lambda$sendRegistrationToServer$1(ZLjava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lja/t0;->a:Lja/t0;

    .line 9
    .line 10
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lja/t0;->o:LO2/e$a;

    .line 15
    .line 16
    sget-object v2, Lja/t0;->p:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/String;

    .line 23
    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getPushRegisterUrl()Landroid/net/Uri;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_0
    if-nez v0, :cond_2

    .line 52
    .line 53
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string p1, ""

    .line 58
    .line 59
    invoke-virtual {p0, v1, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getPushEnvironment()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-static {p0, p1, v2}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getRegistrationBPlist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/bplist/a;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0, p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->createRequestOperation(Ljava/lang/String;Lcom/apple/android/music/storeapi/bplist/a;)Ltb/c;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    sget-object v0, LNj/Y;->b:LNj/T0;

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Ltb/c;->b(LNj/T0;)Ltb/f;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    iget-object v0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getError()Lcom/apple/android/music/storeapi/modelprivate/Error;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-nez v0, :cond_3

    .line 107
    .line 108
    const-string v0, "value"

    .line 109
    .line 110
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0, v1, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    .line 124
    .line 125
    :catch_0
    :goto_1
    return-void
.end method

.method public static postNotification(Lcom/apple/android/music/pushnotifications/ConcertPostNotificationEventData;)V
    .locals 2

    .line 1
    new-instance v0, LP9/d;

    .line 2
    .line 3
    const/16 v1, 0x57

    .line 4
    .line 5
    invoke-direct {v0, v1, p0}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final restoreInappNotifications(Landroid/content/Context;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/music/model/notifications/InAppSyncResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object v0, Lkb/q;->a:Lcom/google/gson/Gson;

    .line 24
    .line 25
    const-string v0, "guid"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lkb/n;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lkb/n;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance p0, LMh/a;

    .line 36
    .line 37
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_0
    new-instance p0, Ljava/lang/Throwable;

    .line 50
    .line 51
    const-string v0, "PushNotificationsHnalder restoreInappNotifications error no dsid"

    .line 52
    .line 53
    invoke-direct {p0, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static sendNotificationAllowExplicitRequest(Landroid/content/Context;Z)V
    .locals 3

    .line 1
    sget-object p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    sget-object v2, Lja/t0;->e:LO2/e$a;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/pushnotifications/d;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lcom/apple/android/music/pushnotifications/d;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/H;->b(Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static sendNotificationEnableMusicRequest(Landroid/content/Context;Z)V
    .locals 3

    .line 1
    sget-object p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    sget-object v2, Lja/t0;->i:LO2/e$a;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/pushnotifications/b;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lcom/apple/android/music/pushnotifications/b;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/H;->b(Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static sendRegistrationToServer(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->getInstance()Lcom/google/firebase/messaging/FirebaseMessaging;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->getToken()LVe/k;

    move-result-object v0

    new-instance v1, LJ4/K0;

    invoke-direct {v1, p0}, LJ4/K0;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LVe/k;->f(LVe/g;)LVe/F;

    return-void
.end method

.method public static sendRegistrationToServer(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void
.end method

.method public static sendRegistrationToServer(Landroid/content/Context;Ljava/lang/String;Z)V
    .locals 1

    .line 3
    sget-object p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->TAG:Ljava/lang/String;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 4
    invoke-static {}, LD1/v;->e()Llb/b;

    move-result-object v0

    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    move-result-object v0

    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    :goto_0
    return-void

    .line 5
    :cond_1
    new-instance v0, Lcom/apple/android/music/pushnotifications/c;

    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/pushnotifications/c;-><init>(ZLjava/lang/String;)V

    invoke-static {p0, v0}, Lcom/apple/android/music/utils/H;->b(Ljava/lang/String;Ljava/lang/Runnable;)V

    return-void
.end method

.method public static setNotificationChannel(Ljava/lang/String;Z)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getNotificationChannelType(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->getTitleResId()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/4 v0, 0x3

    .line 17
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->createNotificationChannel(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->deleteNotificationChannelById(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static setNotificationSettingsToServer(Ljava/lang/String;Z)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Lzh/m<",
            "Lcom/apple/android/music/model/BaseResponse;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {v0, v1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendNotificationEnableMusicRequest(Landroid/content/Context;Z)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->createSettingsListRequestBody(Ljava/lang/String;Z)Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getSetNotificationsSettingsRequest(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lzh/m;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;-><init>(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static showPendingDialogs()V
    .locals 9

    .line 1
    sget-object v0, Lja/c;->a:Lja/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lja/c;->E:LO2/e$a;

    .line 11
    .line 12
    const-string v3, ""

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/CharSequence;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x0

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    move-object v1, v4

    .line 28
    :cond_0
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v2, v4}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    if-eqz v1, :cond_5

    .line 41
    .line 42
    :try_start_0
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->h(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/PendingDialog;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPushType()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-lez v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPushType()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-static {v1}, Lcom/apple/android/music/model/notifications/PushType;->getPushType(I)Lcom/apple/android/music/model/notifications/PushType;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_5

    .line 63
    .line 64
    sget-object v2, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$4;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    aget v1, v2, v1

    .line 71
    .line 72
    const/4 v2, 0x1

    .line 73
    const-wide/32 v5, 0x927c0

    .line 74
    .line 75
    .line 76
    if-eq v1, v2, :cond_3

    .line 77
    .line 78
    const/4 v2, 0x2

    .line 79
    if-eq v1, v2, :cond_2

    .line 80
    .line 81
    const/4 v0, 0x3

    .line 82
    if-eq v1, v0, :cond_1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    new-instance v4, Lcom/apple/android/music/events/FuseCancelSubscriptionEvent;

    .line 86
    .line 87
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    new-instance v1, Ljava/util/Date;

    .line 92
    .line 93
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getTimestamp()J

    .line 101
    .line 102
    .line 103
    move-result-wide v7

    .line 104
    sub-long/2addr v1, v7

    .line 105
    cmp-long v1, v1, v5

    .line 106
    .line 107
    if-gez v1, :cond_4

    .line 108
    .line 109
    new-instance v4, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPayload()Lcom/apple/android/music/model/notifications/Payload;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-direct {v4, v0}, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;-><init>(Lcom/apple/android/music/model/notifications/Payload;)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_3
    new-instance v1, Ljava/util/Date;

    .line 120
    .line 121
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 125
    .line 126
    .line 127
    move-result-wide v1

    .line 128
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getTimestamp()J

    .line 129
    .line 130
    .line 131
    move-result-wide v7

    .line 132
    sub-long/2addr v1, v7

    .line 133
    cmp-long v0, v1, v5

    .line 134
    .line 135
    if-gez v0, :cond_4

    .line 136
    .line 137
    new-instance v4, Lcom/apple/android/music/events/FuseEvictionAlertEvent;

    .line 138
    .line 139
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 140
    .line 141
    .line 142
    :cond_4
    :goto_0
    if-eqz v4, :cond_5

    .line 143
    .line 144
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0, v4}, Llh/b;->f(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :catch_0
    move-exception v0

    .line 153
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    :cond_5
    return-void
.end method

.method public static showPendingPriceChangeDialog()V
    .locals 5

    .line 1
    :try_start_0
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lja/a1;->m:LO2/e$a;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->h(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/PendingDialog;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPushType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-lez v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPushType()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {v1}, Lcom/apple/android/music/model/notifications/PushType;->getPushType(I)Lcom/apple/android/music/model/notifications/PushType;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->PanamaPIC:Lcom/apple/android/music/model/notifications/PushType;

    .line 46
    .line 47
    if-ne v1, v2, :cond_1

    .line 48
    .line 49
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Lcom/apple/android/music/events/FusePUEvent;

    .line 54
    .line 55
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    iput-object v3, v2, Lcom/apple/android/music/events/FusePUEvent;->a:Lcom/apple/android/music/model/notifications/PUPayload;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPayload()Lcom/apple/android/music/model/notifications/Payload;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    instance-of v4, v4, Lcom/apple/android/music/model/notifications/PUPayload;

    .line 66
    .line 67
    if-eqz v4, :cond_0

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPayload()Lcom/apple/android/music/model/notifications/Payload;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/apple/android/music/model/notifications/PUPayload;

    .line 74
    .line 75
    iput-object v0, v2, Lcom/apple/android/music/events/FusePUEvent;->a:Lcom/apple/android/music/model/notifications/PUPayload;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iput-object v3, v2, Lcom/apple/android/music/events/FusePUEvent;->a:Lcom/apple/android/music/model/notifications/PUPayload;

    .line 79
    .line 80
    :goto_0
    invoke-virtual {v1, v2}, Llh/b;->f(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :catch_0
    move-exception v0

    .line 85
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void
.end method

.method public static final syncInappNotifications(Landroid/content/Context;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/music/model/notifications/InAppSyncResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lja/t0;->a:Lja/t0;

    .line 12
    .line 13
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lja/t0;->b:LO2/e$a;

    .line 22
    .line 23
    invoke-virtual {p0, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Ljava/lang/Number;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget-object v2, Lkb/q;->a:Lcom/google/gson/Gson;

    .line 46
    .line 47
    const-string v2, "guid"

    .line 48
    .line 49
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    new-instance v2, Lkb/p;

    .line 53
    .line 54
    invoke-direct {v2, v0, v1, p0}, Lkb/p;-><init>(JLjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance p0, LMh/a;

    .line 58
    .line 59
    invoke-direct {p0, v2}, LMh/a;-><init>(Lzh/p;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_0
    new-instance p0, Ljava/lang/Throwable;

    .line 72
    .line 73
    const-string v0, "PushNotificationsHnalder syncInappNotifications error no dsid"

    .line 74
    .line 75
    invoke-direct {p0, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method
