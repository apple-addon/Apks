.class public final Lׅ/su1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Landroid/os/Handler;

.field public В:Lׅ/i;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/su1;->B:Landroid/os/Handler;

    .line 14
    .line 15
    return-void
.end method

.method public static В(Lkotlin/jvm/functions/Function1;Lׅ/su1;Landroid/content/Context;ZLandroid/net/Uri;Ljava/lang/String;ILkotlin/jvm/internal/Ref$ObjectRef;ZZZ)V
    .locals 1

    .line 1
    iget-object p1, p7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Landroid/graphics/Bitmap;

    .line 4
    .line 5
    if-eqz p8, :cond_0

    .line 6
    .line 7
    if-eqz p9, :cond_0

    .line 8
    .line 9
    const-string p7, "com.maxmpz.audioplayer.ACTION_OPEN_LIST_AND_PLAY"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz p9, :cond_1

    .line 13
    .line 14
    const-string p7, "com.maxmpz.audioplayer.ACTION_OPEN_LIBRARY"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string p7, "android.intent.action.VIEW"

    .line 18
    .line 19
    :goto_0
    new-instance p9, Landroid/content/Intent;

    .line 20
    .line 21
    const-class v0, Lcom/maxmpz/audioplayer/MainActivity;

    .line 22
    .line 23
    invoke-direct {p9, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p9, p7}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    move-result-object p7

    .line 30
    invoke-virtual {p7, p4}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    move-result-object p7

    .line 34
    if-nez p8, :cond_2

    .line 35
    .line 36
    const-string p8, "paused"

    .line 37
    .line 38
    const/4 p9, 0x1

    .line 39
    invoke-virtual {p7, p8, p9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    :cond_2
    const-string p8, ""

    .line 43
    .line 44
    const-string p9, "ShortcutHelper"

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    if-eqz p3, :cond_7

    .line 48
    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    :try_start_0
    invoke-static {p1}, Landroid/graphics/drawable/Icon;->createWithAdaptiveBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Icon;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_1

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    move-object p1, v0

    .line 59
    :goto_1
    if-nez p1, :cond_5

    .line 60
    .line 61
    if-eqz p6, :cond_4

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    const p6, 0x7f0201ca

    .line 65
    .line 66
    .line 67
    :goto_2
    invoke-static {p2, p6}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :cond_5
    const-string p3, "shortcut"

    .line 72
    .line 73
    invoke-virtual {p2, p3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    const-string p6, "null cannot be cast to non-null type android.content.pm.ShortcutManager"

    .line 78
    .line 79
    invoke-static {p3, p6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    check-cast p3, Landroid/content/pm/ShortcutManager;

    .line 83
    .line 84
    new-instance p6, Landroid/content/pm/ShortcutInfo$Builder;

    .line 85
    .line 86
    invoke-virtual {p4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p4

    .line 90
    new-instance p6, Landroid/content/pm/ShortcutInfo$Builder;

    .line 91
    .line 92
    invoke-direct {p6, p2, p4}, Landroid/content/pm/ShortcutInfo$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p6, p7}, Landroid/content/pm/ShortcutInfo$Builder;->setIntent(Landroid/content/Intent;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p2, p5}, Landroid/content/pm/ShortcutInfo$Builder;->setShortLabel(Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p2, p1}, Landroid/content/pm/ShortcutInfo$Builder;->setIcon(Landroid/graphics/drawable/Icon;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Landroid/content/pm/ShortcutInfo$Builder;->build()Landroid/content/pm/ShortcutInfo;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p3, p1}, Landroid/content/pm/ShortcutManager;->createShortcutResultIntent(Landroid/content/pm/ShortcutInfo;)Landroid/content/Intent;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    if-eqz p10, :cond_6

    .line 116
    .line 117
    invoke-virtual {p3, p1, v0}, Landroid/content/pm/ShortcutManager;->requestPinShortcut(Landroid/content/pm/ShortcutInfo;Landroid/content/IntentSender;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 118
    .line 119
    .line 120
    :cond_6
    move-object v0, p2

    .line 121
    goto :goto_6

    .line 122
    :goto_3
    invoke-static {p9, p8, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 123
    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_7
    new-instance p3, Landroid/content/Intent;

    .line 127
    .line 128
    invoke-direct {p3}, Landroid/content/Intent;-><init>()V

    .line 129
    .line 130
    .line 131
    const-string p4, "android.intent.extra.shortcut.INTENT"

    .line 132
    .line 133
    invoke-virtual {p3, p4, p7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 134
    .line 135
    .line 136
    const-string p4, "android.intent.extra.shortcut.NAME"

    .line 137
    .line 138
    invoke-virtual {p3, p4, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 139
    .line 140
    .line 141
    if-nez p1, :cond_9

    .line 142
    .line 143
    if-eqz p6, :cond_8

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_8
    const p6, 0x7f0201e6

    .line 147
    .line 148
    .line 149
    :goto_4
    invoke-static {p2, p6}, Landroid/content/Intent$ShortcutIconResource;->fromContext(Landroid/content/Context;I)Landroid/content/Intent$ShortcutIconResource;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    const-string p4, "android.intent.extra.shortcut.ICON_RESOURCE"

    .line 154
    .line 155
    invoke-virtual {p3, p4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 156
    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_9
    const-string p4, "android.intent.extra.shortcut.ICON"

    .line 160
    .line 161
    invoke-virtual {p3, p4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    :goto_5
    if-eqz p10, :cond_a

    .line 165
    .line 166
    :try_start_1
    const-string p1, "com.android.launcher.action.INSTALL_SHORTCUT"

    .line 167
    .line 168
    invoke-virtual {p3, p1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p2, p3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 172
    .line 173
    .line 174
    :cond_a
    move-object v0, p3

    .line 175
    goto :goto_6

    .line 176
    :catchall_1
    move-exception p1

    .line 177
    invoke-static {p9, p8, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 178
    .line 179
    .line 180
    :goto_6
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function1;)V
    .locals 15

    .line 1
    move-object/from16 v3, p1

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-object v11, p0, Lׅ/su1;->В:Lׅ/i;

    .line 6
    .line 7
    if-nez v11, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v2, 0x1a

    .line 13
    .line 14
    if-lt v1, v2, :cond_3

    .line 15
    .line 16
    const-string v2, "shortcut"

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    sget-boolean v2, Lׅ/p31;->А:Z

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    const-string v2, "asus"

    .line 29
    .line 30
    sget-object v4, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v2, v4}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    :cond_1
    const/16 v2, 0x1c

    .line 39
    .line 40
    if-lt v1, v2, :cond_3

    .line 41
    .line 42
    :cond_2
    const/4 v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    const/4 v1, 0x0

    .line 45
    :goto_0
    instance-of v2, v3, Landroid/app/Application;

    .line 46
    .line 47
    if-nez v2, :cond_4

    .line 48
    .line 49
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    goto :goto_1

    .line 54
    :cond_4
    move-object v2, v3

    .line 55
    :goto_1
    const-string v4, "RestLibrary"

    .line 56
    .line 57
    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lׅ/bf1;

    .line 62
    .line 63
    if-eqz v2, :cond_8

    .line 64
    .line 65
    invoke-virtual {v2, v0}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    instance-of v4, v2, Lׅ/rg1;

    .line 70
    .line 71
    if-nez v4, :cond_5

    .line 72
    .line 73
    :goto_2
    return-void

    .line 74
    :cond_5
    instance-of v4, v2, Lׅ/ie1;

    .line 75
    .line 76
    if-eqz v4, :cond_6

    .line 77
    .line 78
    instance-of v4, v2, Lׅ/ig1;

    .line 79
    .line 80
    if-nez v4, :cond_6

    .line 81
    .line 82
    check-cast v2, Lׅ/ie1;

    .line 83
    .line 84
    invoke-interface {v2}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    goto :goto_3

    .line 89
    :cond_6
    check-cast v2, Lׅ/rg1;

    .line 90
    .line 91
    :goto_3
    invoke-interface {v2, v0}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 92
    .line 93
    .line 94
    move-result-wide v12

    .line 95
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v4, "shf"

    .line 100
    .line 101
    if-eqz p6, :cond_7

    .line 102
    .line 103
    const-string v5, "2"

    .line 104
    .line 105
    invoke-virtual {v0, v4, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_7
    const-string v5, "0"

    .line 110
    .line 111
    invoke-virtual {v0, v4, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 112
    .line 113
    .line 114
    :goto_4
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-interface {v2}, Lׅ/ae1;->r()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    invoke-interface {v2}, Lׅ/rg1;->Р()I

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    new-instance v7, Lׅ/qu1;

    .line 131
    .line 132
    move-object v4, p0

    .line 133
    move/from16 v8, p4

    .line 134
    .line 135
    move/from16 v9, p5

    .line 136
    .line 137
    move/from16 v10, p7

    .line 138
    .line 139
    move-object/from16 v5, p8

    .line 140
    .line 141
    move v2, v0

    .line 142
    move-object v0, v7

    .line 143
    move-object/from16 v7, p3

    .line 144
    .line 145
    invoke-direct/range {v0 .. v10}, Lׅ/qu1;-><init>(ZILandroid/content/Context;Lׅ/su1;Lkotlin/jvm/functions/Function1;Landroid/net/Uri;Ljava/lang/String;ZZZ)V

    .line 146
    .line 147
    .line 148
    move-object v7, v0

    .line 149
    const/4 v8, 0x0

    .line 150
    const/high16 v1, -0x80000000

    .line 151
    .line 152
    const/16 v2, 0x3c

    .line 153
    .line 154
    const/4 v6, 0x0

    .line 155
    move-object v0, v11

    .line 156
    move-wide v3, v12

    .line 157
    move v5, v14

    .line 158
    invoke-virtual/range {v0 .. v8}, Lׅ/i;->o(IIJIILׅ/t;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_8
    new-instance v0, Ljava/lang/AssertionError;

    .line 163
    .line 164
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 165
    .line 166
    .line 167
    throw v0
.end method
