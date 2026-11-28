.class public final synthetic Lׅ/z8;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/auris/audioplayer/Application;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/Application;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/z8;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/z8;->A:Lcom/auris/audioplayer/Application;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/z8;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/z8;->A:Lcom/auris/audioplayer/Application;

    .line 8
    .line 9
    sget-object v2, Lׅ/my0;->e:Ljava/lang/Object;

    .line 10
    .line 11
    const-string v2, "notification"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v2, Landroid/app/NotificationManager;

    .line 23
    .line 24
    :try_start_0
    sget-object v3, Lׅ/my0;->e:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    :try_start_1
    invoke-virtual {v2, v1}, Landroid/app/NotificationManager;->cancel(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    :try_start_2
    monitor-exit v3

    .line 31
    goto :goto_1

    .line 32
    :catch_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    monitor-exit v3

    .line 36
    throw v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 37
    :goto_0
    const-string v2, "NotificationHelperBase"

    .line 38
    .line 39
    const-string v3, ""

    .line 40
    .line 41
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 42
    .line 43
    .line 44
    :goto_1
    new-instance v1, Landroid/content/IntentFilter;

    .line 45
    .line 46
    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v2, "android.intent.action.SCREEN_ON"

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v2, "android.intent.action.SCREEN_OFF"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "android.intent.action.ACTION_SHUTDOWN"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "android.intent.action.QUICKBOOT_POWEROFF"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v2, "com.microntek.bootcheck"

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v2, "com.glsx.boot.ACCOFF"

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v2, v0, Lcom/auris/app/base/BaseApplication;->n:Lׅ/sc;

    .line 80
    .line 81
    invoke-static {v0, v2, v1}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 82
    .line 83
    .line 84
    sget-object v1, Lׅ/b40;->K1:Lׅ/dv1;

    .line 85
    .line 86
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_0

    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    const/4 v4, 0x4

    .line 95
    if-le v3, v4, :cond_0

    .line 96
    .line 97
    new-instance v3, Landroid/content/IntentFilter;

    .line 98
    .line 99
    invoke-direct {v3}, Landroid/content/IntentFilter;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :try_start_3
    invoke-static {v0, v2, v3}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :catchall_1
    move-exception v1

    .line 110
    const-string v2, "audioplayer.Application"

    .line 111
    .line 112
    const-string v3, ""

    .line 113
    .line 114
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 115
    .line 116
    .line 117
    :cond_0
    :goto_2
    :try_start_4
    sget-object v1, Lׅ/b40;->q0:Lׅ/xu1;

    .line 118
    .line 119
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 120
    .line 121
    if-nez v1, :cond_1

    .line 122
    .line 123
    sget-object v1, Lׅ/b40;->r0:Lׅ/xu1;

    .line 124
    .line 125
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 126
    .line 127
    if-nez v1, :cond_1

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :catchall_2
    move-exception v0

    .line 131
    goto :goto_3

    .line 132
    :cond_1
    sget v1, Lcom/auris/audioplayer/player/HeadsetMicroService;->B:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 133
    .line 134
    :try_start_5
    new-instance v1, Landroid/content/Intent;

    .line 135
    .line 136
    const-class v2, Lcom/auris/audioplayer/player/HeadsetMicroService;

    .line 137
    .line 138
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :catchall_3
    move-exception v0

    .line 146
    :try_start_6
    const-string v1, "HeadsetMicroService"

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-nez v0, :cond_2

    .line 153
    .line 154
    const-string v0, ""

    .line 155
    .line 156
    :cond_2
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :goto_3
    const-string v1, "BaseApplication"

    .line 161
    .line 162
    const-string v2, ""

    .line 163
    .line 164
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 165
    .line 166
    .line 167
    :goto_4
    return-void

    .line 168
    :pswitch_0
    iget-object v0, p0, Lׅ/z8;->A:Lcom/auris/audioplayer/Application;

    .line 169
    .line 170
    new-instance v2, Landroid/content/IntentFilter;

    .line 171
    .line 172
    const-string v3, "com.auris.audioplayer.ACTION_ASK_FOR_DATA_PERMISSION"

    .line 173
    .line 174
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    const-string v3, "com.auris.audioplayer.ACTION_RELOAD_DATA"

    .line 178
    .line 179
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    iget-object v3, v0, Lcom/auris/app/base/BaseApplication;->q:Lׅ/sc;

    .line 183
    .line 184
    invoke-static {v0, v3, v2}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 185
    .line 186
    .line 187
    sget v2, Lׅ/nb0;->х:I

    .line 188
    .line 189
    new-instance v2, Landroid/content/IntentFilter;

    .line 190
    .line 191
    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    .line 192
    .line 193
    .line 194
    const-string v3, "android.intent.action.HEADSET_PLUG"

    .line 195
    .line 196
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    const-string v3, "android.media.AUDIO_BECOMING_NOISY"

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    new-instance v3, Lׅ/nb0;

    .line 205
    .line 206
    const/4 v4, 0x0

    .line 207
    invoke-direct {v3, v4}, Lׅ/nb0;-><init>(I)V

    .line 208
    .line 209
    .line 210
    const/4 v5, 0x2

    .line 211
    const/4 v6, 0x0

    .line 212
    invoke-static {v0, v3, v2, v6, v5}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    if-eqz v2, :cond_3

    .line 217
    .line 218
    const-string v3, "state"

    .line 219
    .line 220
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    sput v2, Lׅ/nb0;->B:I

    .line 225
    .line 226
    :cond_3
    sput-boolean v1, Lcom/auris/audioplayer/player/ManifestHeadsetPlugReceiver;->В:Z

    .line 227
    .line 228
    iget-object v0, v0, Lcom/auris/audioplayer/Application;->v:Lׅ/y8;

    .line 229
    .line 230
    if-eqz v0, :cond_4

    .line 231
    .line 232
    iget-object v2, v0, Lׅ/y8;->В:Lcom/auris/audioplayer/Application;

    .line 233
    .line 234
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    :try_start_7
    sget-object v4, Landroid/provider/MediaStore$Audio$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 239
    .line 240
    iget-object v5, v0, Lׅ/y8;->y:Lׅ/w8;

    .line 241
    .line 242
    invoke-virtual {v3, v4, v1, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 243
    .line 244
    .line 245
    goto :goto_5

    .line 246
    :catchall_4
    move-exception v1

    .line 247
    const-string v3, "AppScannerSupport"

    .line 248
    .line 249
    const-string v4, ""

    .line 250
    .line 251
    invoke-static {v3, v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 252
    .line 253
    .line 254
    :goto_5
    new-instance v1, Landroid/content/IntentFilter;

    .line 255
    .line 256
    const-string v3, "android.intent.action.MEDIA_SCANNER_FINISHED"

    .line 257
    .line 258
    invoke-direct {v1, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    const-string v3, "file"

    .line 262
    .line 263
    invoke-virtual {v1, v3}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    iget-object v0, v0, Lׅ/y8;->у:Lׅ/t6;

    .line 267
    .line 268
    invoke-static {v2, v0, v1}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 269
    .line 270
    .line 271
    :cond_4
    return-void

    .line 272
    :pswitch_1
    iget-object v0, p0, Lׅ/z8;->A:Lcom/auris/audioplayer/Application;

    .line 273
    .line 274
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 275
    .line 276
    const/16 v2, 0x21

    .line 277
    .line 278
    if-lt v1, v2, :cond_5

    .line 279
    .line 280
    const-string v1, "notification"

    .line 281
    .line 282
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    check-cast v1, Landroid/app/NotificationManager;

    .line 287
    .line 288
    sget-object v2, Lׅ/my0;->e:Ljava/lang/Object;

    .line 289
    .line 290
    invoke-static {v0, v1}, Lׅ/rs2;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 291
    .line 292
    .line 293
    :cond_5
    return-void

    .line 294
    nop

    .line 295
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
