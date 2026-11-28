.class public abstract Lׅ/kg;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static A(Ljava/lang/CharSequence;)Lj$/util/stream/IntStream;
    .locals 0

    .line 1
    invoke-static {p0}, Lׅ/kw0;->Х(Ljava/lang/CharSequence;)Lj$/util/stream/IntStream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static B(Ljava/lang/CharSequence;)Lj$/util/stream/IntStream;
    .locals 0

    .line 1
    invoke-static {p0}, Lׅ/kw0;->x(Ljava/lang/CharSequence;)Lj$/util/stream/IntStream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static H(Landroid/app/Service;Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    sget-object p1, Lׅ/p20;->A1:Lׅ/gh;

    .line 4
    .line 5
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-boolean p1, Lׅ/e12;->x:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p0}, Lׅ/kg;->К(Landroid/app/Service;)Landroid/content/ComponentName;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p1, p0}, Landroid/service/quicksettings/TileService;->requestListeningState(Landroid/content/Context;Landroid/content/ComponentName;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    const-string p1, "TileService"

    .line 29
    .line 30
    const-string v0, ""

    .line 31
    .line 32
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static K(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "com.maxmpz.audioplayer.huawei"

    .line 10
    .line 11
    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->checkSignatures(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    const-string p0, "com.maxmpz.audioplayer.huawei.migration"

    .line 19
    .line 20
    invoke-virtual {v0, p0, v2}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    iget-object p0, p0, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    :goto_0
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_1
    return v2
.end method

.method public static P(Landroid/app/Notification$Action$Builder;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/app/Notification$Action$Builder;->setAllowGeneratedReplies(Z)Landroid/app/Notification$Action$Builder;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static varargs X([Ljava/util/Locale;)Landroid/os/LocaleList;
    .locals 1

    .line 1
    new-instance v0, Landroid/os/LocaleList;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final p(Lcom/maxmpz/audioplayer/player/PlayerService;Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x2

    .line 6
    :goto_0
    invoke-virtual {p0, p1}, Landroid/app/Service;->stopForeground(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static x(Ljava/lang/String;)Landroid/text/Spanned;
    .locals 1

    .line 1
    const/16 v0, 0x3f

    .line 2
    .line 3
    invoke-static {p0, v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final y(Landroid/content/Context;)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 13
    .line 14
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v2, 0x17

    .line 17
    .line 18
    const-string v3, "ETHERNET"

    .line 19
    .line 20
    const-string v4, "NONE"

    .line 21
    .line 22
    const-string v5, "CELLULAR"

    .line 23
    .line 24
    const-string v6, "WIFI"

    .line 25
    .line 26
    const/4 v7, 0x1

    .line 27
    const-string v8, "UNKNOWN"

    .line 28
    .line 29
    if-lt v1, v2, :cond_a

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    return-object v4

    .line 38
    :cond_0
    invoke-virtual {v0, v2}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    return-object v8

    .line 45
    :cond_1
    invoke-virtual {v0, v7}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    return-object v6

    .line 52
    :cond_2
    const/4 v2, 0x3

    .line 53
    invoke-virtual {v0, v2}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    return-object v3

    .line 60
    :cond_3
    const/4 v2, 0x2

    .line 61
    invoke-virtual {v0, v2}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    const-string p0, "BLUETOOTH"

    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_4
    const/4 v3, 0x4

    .line 71
    invoke-virtual {v0, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_5

    .line 76
    .line 77
    const-string p0, "VPN"

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_5
    const/4 v3, 0x0

    .line 81
    invoke-virtual {v0, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_9

    .line 86
    .line 87
    const/16 v0, 0x1e

    .line 88
    .line 89
    if-ge v1, v0, :cond_6

    .line 90
    .line 91
    return-object v5

    .line 92
    :cond_6
    const-string v0, "android.permission.READ_PHONE_STATE"

    .line 93
    .line 94
    const-string v1, "android.permission.READ_BASIC_PHONE_STATE"

    .line 95
    .line 96
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    :goto_0
    if-ge v3, v2, :cond_8

    .line 101
    .line 102
    aget-object v1, v0, v3

    .line 103
    .line 104
    invoke-virtual {p0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_7

    .line 109
    .line 110
    const-string v0, "phone"

    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const-string v0, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 117
    .line 118
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    check-cast p0, Landroid/telephony/TelephonyManager;

    .line 122
    .line 123
    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getDataNetworkType()I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    packed-switch p0, :pswitch_data_0

    .line 128
    .line 129
    .line 130
    :pswitch_0
    goto :goto_1

    .line 131
    :pswitch_1
    const-string p0, "5G"

    .line 132
    .line 133
    return-object p0

    .line 134
    :pswitch_2
    return-object v6

    .line 135
    :pswitch_3
    const-string p0, "4G"

    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_4
    const-string p0, "3G"

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_5
    const-string p0, "2G"

    .line 142
    .line 143
    return-object p0

    .line 144
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_8
    :goto_1
    return-object v5

    .line 148
    :cond_9
    return-object v8

    .line 149
    :cond_a
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-eqz p0, :cond_b

    .line 154
    .line 155
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->getType()I

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    goto :goto_2

    .line 164
    :cond_b
    const/4 p0, 0x0

    .line 165
    :goto_2
    if-nez p0, :cond_c

    .line 166
    .line 167
    return-object v4

    .line 168
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-ne v0, v7, :cond_d

    .line 173
    .line 174
    return-object v6

    .line 175
    :cond_d
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_e

    .line 180
    .line 181
    return-object v5

    .line 182
    :cond_e
    const/16 v0, 0x9

    .line 183
    .line 184
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    if-ne p0, v0, :cond_f

    .line 189
    .line 190
    return-object v3

    .line 191
    :cond_f
    return-object v8

    .line 192
    nop

    .line 193
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_4
        :pswitch_4
        :pswitch_5
        :pswitch_4
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static А(Ljava/util/List;[Landroid/net/Uri;[I)V
    .locals 8

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_5

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    if-nez v3, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_2

    .line 20
    .line 21
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, Landroid/content/UriPermission;

    .line 26
    .line 27
    invoke-virtual {v5}, Landroid/content/UriPermission;->getUri()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/content/UriPermission;->isReadPermission()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v5}, Landroid/content/UriPermission;->isWritePermission()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_3

    .line 46
    .line 47
    or-int/lit8 v4, v4, 0x2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 v4, 0x0

    .line 51
    :cond_3
    :goto_1
    aget v5, p2, v2

    .line 52
    .line 53
    and-int v6, v4, v5

    .line 54
    .line 55
    if-eq v6, v5, :cond_4

    .line 56
    .line 57
    new-instance v6, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v7, "checkPersisted FAIL uri="

    .line 60
    .line 61
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v3, " mode="

    .line 68
    .line 69
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v3, " held="

    .line 76
    .line 77
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v4, "HuaweiMigrationFolders"

    .line 88
    .line 89
    invoke-static {v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    return-void
.end method

.method public static В(Landroid/app/NotificationManager;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static К(Landroid/app/Service;)Landroid/content/ComponentName;
    .locals 3

    .line 1
    sget-object v0, Lׅ/e12;->y:Landroid/content/ComponentName;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/ComponentName;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v2, ".TileService"

    .line 16
    .line 17
    invoke-static {p0, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-direct {v0, v1, p0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lׅ/e12;->y:Landroid/content/ComponentName;

    .line 25
    .line 26
    :cond_0
    return-object v0
.end method

.method public static Н(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-class v0, Landroid/os/UserManager;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/os/UserManager;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/os/UserManager;->isUserUnlocked()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final Р(Landroid/content/Context;)V
    .locals 5

    .line 1
    const-string v0, "HuaweiMigrationFolders"

    .line 2
    .line 3
    :try_start_0
    invoke-static {p0}, Lׅ/kg;->K(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const-string p0, "report no bridge"

    .line 10
    .line 11
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "content://com.maxmpz.audioplayer.huawei.migration"

    .line 22
    .line 23
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "folders"

    .line 28
    .line 29
    invoke-static {p0}, Lׅ/kg;->х(Landroid/content/Context;)Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v1, v2, v3, v4, p0}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :goto_0
    const-string v1, "report"

    .line 39
    .line 40
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static Х(Landroid/content/Context;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->createDeviceProtectedStorageContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static р(Landroid/app/Notification$Builder;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Notification$Builder;->setRemoteInputHistory([Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static у(Landroid/content/res/Configuration;)Landroid/os/LocaleList;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static х(Landroid/content/Context;)Landroid/os/Bundle;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lׅ/a20;->H:Lׅ/fi0;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    const/4 v7, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-array v2, v6, [C

    .line 19
    .line 20
    sget-char v3, Ljava/io/File;->pathSeparatorChar:C

    .line 21
    .line 22
    aput-char v3, v2, v7

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->g(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    move-object v4, v3

    .line 48
    check-cast v4, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-lez v4, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    :goto_1
    move-object v8, v2

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    :goto_2
    sget-object v2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :goto_3
    sget v1, Lׅ/fk1;->Х:I

    .line 66
    .line 67
    add-int/2addr v1, v6

    .line 68
    sput v1, Lׅ/fk1;->Х:I

    .line 69
    .line 70
    new-instance v3, Lׅ/gk1;

    .line 71
    .line 72
    invoke-direct {v3}, Lׅ/gk1;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {v0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-nez v9, :cond_4

    .line 80
    .line 81
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 82
    .line 83
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 88
    .line 89
    invoke-static {v1, v6}, Lׅ/s21;->i(Lcom/maxmpz/app/base/BaseApplication;Z)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    const/4 v10, 0x1

    .line 96
    goto :goto_4

    .line 97
    :cond_4
    const/4 v10, 0x0

    .line 98
    :goto_4
    new-instance v11, Ljava/util/HashMap;

    .line 99
    .line 100
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1, v11}, Lׅ/fk1;->Х(Ljava/util/List;Ljava/util/HashMap;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 115
    .line 116
    .line 117
    move-result v12

    .line 118
    new-array v13, v12, [Ljava/lang/String;

    .line 119
    .line 120
    const/4 v1, 0x0

    .line 121
    :goto_5
    if-ge v1, v12, :cond_5

    .line 122
    .line 123
    const-string v2, ""

    .line 124
    .line 125
    aput-object v2, v13, v1

    .line 126
    .line 127
    add-int/lit8 v1, v1, 0x1

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_5
    new-array v14, v12, [I

    .line 131
    .line 132
    new-array v15, v12, [I

    .line 133
    .line 134
    const/4 v1, 0x0

    .line 135
    :goto_6
    if-ge v1, v12, :cond_15

    .line 136
    .line 137
    invoke-interface {v8, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    check-cast v2, Ljava/lang/String;

    .line 142
    .line 143
    invoke-static {v2}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    const/16 v16, 0x2

    .line 148
    .line 149
    if-eqz v4, :cond_b

    .line 150
    .line 151
    aput v16, v14, v1

    .line 152
    .line 153
    invoke-virtual {v11}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    if-eqz v4, :cond_7

    .line 158
    .line 159
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_7

    .line 164
    .line 165
    :cond_6
    const/4 v4, 0x0

    .line 166
    goto :goto_7

    .line 167
    :cond_7
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    :cond_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_6

    .line 176
    .line 177
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    check-cast v5, Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v2, v5}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_8

    .line 188
    .line 189
    const/4 v4, 0x1

    .line 190
    :goto_7
    aput v4, v15, v1

    .line 191
    .line 192
    invoke-static {v2}, Lׅ/fk1;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    if-nez v4, :cond_9

    .line 197
    .line 198
    goto :goto_8

    .line 199
    :cond_9
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v2, v4, v7}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    if-nez v5, :cond_a

    .line 208
    .line 209
    move-object v2, v4

    .line 210
    goto :goto_8

    .line 211
    :cond_a
    iget-object v4, v5, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 212
    .line 213
    invoke-virtual {v4, v2}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    :goto_8
    aput-object v2, v13, v1

    .line 222
    .line 223
    move v7, v1

    .line 224
    const/16 v17, 0x1

    .line 225
    .line 226
    const/16 v18, 0x0

    .line 227
    .line 228
    goto/16 :goto_e

    .line 229
    .line 230
    :cond_b
    invoke-static {v2}, Lׅ/fk1;->с(Ljava/lang/String;)Z

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    if-eqz v4, :cond_11

    .line 235
    .line 236
    invoke-static {v2}, Lׅ/vp0;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    aput v6, v14, v1

    .line 241
    .line 242
    invoke-static {v0, v4}, Lׅ/fk1;->O(Landroid/content/Context;Ljava/lang/String;)Z

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    if-nez v5, :cond_c

    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_c
    invoke-virtual {v3, v0, v2}, Lׅ/gk1;->A(Landroid/content/Context;Ljava/lang/String;)Lׅ/e4;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    if-eqz v5, :cond_d

    .line 254
    .line 255
    const/16 v16, 0x1

    .line 256
    .line 257
    goto :goto_9

    .line 258
    :cond_d
    const/16 v16, 0x0

    .line 259
    .line 260
    :goto_9
    aput v16, v15, v1

    .line 261
    .line 262
    const-string v5, "primary"

    .line 263
    .line 264
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    if-eqz v5, :cond_e

    .line 269
    .line 270
    const v5, 0x7f080351

    .line 271
    .line 272
    .line 273
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    const/16 v17, 0x1

    .line 278
    .line 279
    const/16 v18, 0x0

    .line 280
    .line 281
    goto :goto_b

    .line 282
    :cond_e
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 283
    .line 284
    const/16 v17, 0x1

    .line 285
    .line 286
    const/16 v6, 0x18

    .line 287
    .line 288
    if-lt v5, v6, :cond_10

    .line 289
    .line 290
    const-class v5, Landroid/os/storage/StorageManager;

    .line 291
    .line 292
    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    check-cast v5, Landroid/os/storage/StorageManager;

    .line 297
    .line 298
    invoke-virtual {v5}, Landroid/os/storage/StorageManager;->getStorageVolumes()Ljava/util/List;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    :goto_a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 307
    .line 308
    .line 309
    move-result v6

    .line 310
    if-eqz v6, :cond_10

    .line 311
    .line 312
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    check-cast v6, Landroid/os/storage/StorageVolume;

    .line 317
    .line 318
    const/16 v18, 0x0

    .line 319
    .line 320
    invoke-virtual {v6}, Landroid/os/storage/StorageVolume;->getUuid()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v7

    .line 324
    invoke-static {v4, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result v7

    .line 328
    if-eqz v7, :cond_f

    .line 329
    .line 330
    invoke-virtual {v6, v0}, Landroid/os/storage/StorageVolume;->getDescription(Landroid/content/Context;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    goto :goto_b

    .line 335
    :cond_f
    const/4 v7, 0x0

    .line 336
    goto :goto_a

    .line 337
    :cond_10
    const/16 v18, 0x0

    .line 338
    .line 339
    move-object v5, v4

    .line 340
    :goto_b
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 341
    .line 342
    .line 343
    move-result v4

    .line 344
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-static {v2}, Lׅ/vp0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    invoke-static {v5, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    aput-object v2, v13, v1

    .line 357
    .line 358
    :goto_c
    move v7, v1

    .line 359
    goto :goto_e

    .line 360
    :cond_11
    const/16 v17, 0x1

    .line 361
    .line 362
    const/16 v18, 0x0

    .line 363
    .line 364
    if-eqz v9, :cond_12

    .line 365
    .line 366
    aput v17, v14, v1

    .line 367
    .line 368
    aput v18, v15, v1

    .line 369
    .line 370
    invoke-static {v2}, Lׅ/vp0;->с(Ljava/lang/String;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    aput-object v2, v13, v1

    .line 375
    .line 376
    goto :goto_c

    .line 377
    :cond_12
    aput v18, v14, v1

    .line 378
    .line 379
    if-nez v10, :cond_13

    .line 380
    .line 381
    move v7, v1

    .line 382
    move-object v1, v2

    .line 383
    const/16 v16, 0x0

    .line 384
    .line 385
    goto :goto_d

    .line 386
    :cond_13
    move v7, v1

    .line 387
    move-object v1, v2

    .line 388
    const/4 v2, 0x0

    .line 389
    const-wide/high16 v4, -0x8000000000000000L

    .line 390
    .line 391
    invoke-static/range {v0 .. v5}, Lׅ/pl2;->a(Landroid/content/Context;Ljava/lang/String;Ljava/util/concurrent/ConcurrentSkipListMap;Lׅ/gk1;J)Lׅ/j1;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    sget-object v0, Lׅ/j1;->A:Lׅ/j1;

    .line 396
    .line 397
    if-ne v2, v0, :cond_14

    .line 398
    .line 399
    goto :goto_d

    .line 400
    :cond_14
    const/16 v16, 0x1

    .line 401
    .line 402
    :goto_d
    aput v16, v15, v7

    .line 403
    .line 404
    invoke-static {v1}, Lׅ/vp0;->с(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    aput-object v0, v13, v7

    .line 409
    .line 410
    :goto_e
    add-int/lit8 v1, v7, 0x1

    .line 411
    .line 412
    move-object/from16 v0, p0

    .line 413
    .line 414
    const/4 v6, 0x1

    .line 415
    const/4 v7, 0x0

    .line 416
    goto/16 :goto_6

    .line 417
    .line 418
    :cond_15
    new-instance v0, Landroid/os/Bundle;

    .line 419
    .line 420
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 421
    .line 422
    .line 423
    const-string v1, "folder_labels"

    .line 424
    .line 425
    invoke-virtual {v0, v1, v13}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    const-string v1, "folder_kinds"

    .line 429
    .line 430
    invoke-virtual {v0, v1, v14}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 431
    .line 432
    .line 433
    const-string v1, "folder_access"

    .line 434
    .line 435
    invoke-virtual {v0, v1, v15}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 436
    .line 437
    .line 438
    return-object v0
.end method
