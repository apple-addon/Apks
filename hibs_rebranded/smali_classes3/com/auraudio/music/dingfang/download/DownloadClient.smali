.class public Lcom/auraudio/music/dingfang/download/DownloadClient;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;,
        Lcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;
    }
.end annotation


# static fields
.field public static final EXTRA_DOWNLOAD_STATUS:Ljava/lang/String; = "extra_download_status"

.field public static SONG_FINISH:Ljava/lang/String; = "DownloadTask_SONG_FINISH"

.field public static final TAG:Ljava/lang/String; = "DownloadClient"

.field static mContext:Landroid/content/Context;

.field static mDownloadClient:Lcom/auraudio/music/dingfang/download/DownloadClient;

.field public static mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

.field private static mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;


# instance fields
.field public final ACTION_DOWNLOAD_RETRY:Ljava/lang/String;

.field private mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

.field private onDownloadListener:Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

.field time:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "android.intent.action.DOWNLOAD_RETRY"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->ACTION_DOWNLOAD_RETRY:Ljava/lang/String;

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->time:J

    .line 11
    .line 12
    sput-object p1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 15
    .line 16
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;-><init>(Landroid/content/ContentResolver;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sput-object p1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/download/DownloadClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, Lcom/auraudio/music/dingfang/download/DownloadClient;->callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->onDownloadListener:Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    return-object p0
.end method

.method private callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V
    .locals 12

    .line 1
    const-wide/16 v0, -0x2

    .line 2
    .line 3
    cmp-long v2, p7, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v1, p1

    .line 12
    move-object v4, p3

    .line 13
    invoke-virtual {v0, p3, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->startDownloadForUrl(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    move-object v4, p3

    .line 18
    sget-object v2, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    move-object v3, p2

    .line 24
    move-object v4, p3

    .line 25
    move-object/from16 v5, p4

    .line 26
    .line 27
    move-object/from16 v6, p5

    .line 28
    .line 29
    move/from16 v7, p6

    .line 30
    .line 31
    move-wide/from16 v8, p7

    .line 32
    .line 33
    invoke-interface/range {v2 .. v10}, Lcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;->onStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :try_start_0
    sget-object v2, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    const/4 v10, 0x0

    .line 40
    move-object v3, p2

    .line 41
    move-object v4, p3

    .line 42
    move-object/from16 v5, p4

    .line 43
    .line 44
    move-object/from16 v6, p5

    .line 45
    .line 46
    move/from16 v7, p6

    .line 47
    .line 48
    move-wide/from16 v8, p7

    .line 49
    .line 50
    move/from16 v11, p9

    .line 51
    .line 52
    invoke-static/range {v2 .. v11}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->download(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZZ)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catch_0
    move-exception v0

    .line 57
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method public static getFailedReason(I)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v2, 0x7f130210

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ","

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x1

    .line 32
    if-eq p0, v1, :cond_9

    .line 33
    .line 34
    const/16 v1, 0xf

    .line 35
    .line 36
    if-eq p0, v1, :cond_8

    .line 37
    .line 38
    const/16 v1, 0x19

    .line 39
    .line 40
    if-eq p0, v1, :cond_7

    .line 41
    .line 42
    const/16 v1, 0x23

    .line 43
    .line 44
    const v2, 0x7f130217

    .line 45
    .line 46
    .line 47
    if-eq p0, v1, :cond_6

    .line 48
    .line 49
    const/16 v1, 0x28

    .line 50
    .line 51
    if-eq p0, v1, :cond_5

    .line 52
    .line 53
    const/16 v1, 0x63

    .line 54
    .line 55
    const v2, 0x7f130457

    .line 56
    .line 57
    .line 58
    if-eq p0, v1, :cond_4

    .line 59
    .line 60
    const/16 v1, 0x1e8

    .line 61
    .line 62
    if-eq p0, v1, :cond_3

    .line 63
    .line 64
    const/16 v1, 0x1f7

    .line 65
    .line 66
    if-eq p0, v1, :cond_2

    .line 67
    .line 68
    const/16 v1, 0xa

    .line 69
    .line 70
    if-eq p0, v1, :cond_1

    .line 71
    .line 72
    const/16 v1, 0xb

    .line 73
    .line 74
    if-eq p0, v1, :cond_0

    .line 75
    .line 76
    new-instance p0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const v1, 0x7f130738

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 115
    .line 116
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const v1, 0x7f130213

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    goto/16 :goto_0

    .line 135
    .line 136
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 145
    .line 146
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const v1, 0x7f130212

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 175
    .line 176
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    goto/16 :goto_0

    .line 192
    .line 193
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 202
    .line 203
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    const v1, 0x7f1302b8

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 232
    .line 233
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 259
    .line 260
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    goto :goto_0

    .line 276
    :cond_6
    new-instance p0, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 285
    .line 286
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    goto :goto_0

    .line 302
    :cond_7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 311
    .line 312
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    const v1, 0x7f130216

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    goto :goto_0

    .line 331
    :cond_8
    new-instance p0, Ljava/lang/StringBuilder;

    .line 332
    .line 333
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 334
    .line 335
    .line 336
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 340
    .line 341
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    const v1, 0x7f130214

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object p0

    .line 359
    goto :goto_0

    .line 360
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 363
    .line 364
    .line 365
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 369
    .line 370
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    const v1, 0x7f130211

    .line 375
    .line 376
    .line 377
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    :goto_0
    return-object p0
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 13
    .line 14
    return-object p0
.end method

.method private getIsoInfo(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method private trimDatabase()V
    .locals 5

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0xc1

    .line 7
    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "status"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->ALL_DOWNLOADS_CONTENT_URI:Landroid/net/Uri;

    .line 24
    .line 25
    const-string v3, "status = \'192\'"

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {v1, v2, v0, v3, v4}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception v0

    .line 33
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method


# virtual methods
.method public AddtoDb(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public SendBroadcast()V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->SONG_FINISH:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    const-string v1, "DOWN_FINISH"

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    :try_start_0
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, LH4/D;

    .line 36
    .line 37
    sget-object v2, LH4/D;->l:Ljava/lang/String;

    .line 38
    .line 39
    const/16 v3, 0x1d

    .line 40
    .line 41
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public addDownloadTask(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 7

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    const/4 v5, 0x0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p5

    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/dingfang/download/DownloadList;->addWaitDownloadInfoInList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    move-result-object p1

    return-object p1
.end method

.method public addDownloadTask(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    const/4 v5, 0x0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/dingfang/download/DownloadList;->addWaitDownloadInfoInList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public addDownloadTask(Lorg/json/JSONObject;IZLcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;)V
    .locals 0

    .line 1
    sput-object p4, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;

    .line 2
    iget-object p4, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    invoke-virtual {p4, p1, p2, p3}, Lcom/auraudio/music/dingfang/download/DownloadList;->addWaitDownloadInfoInList(Lorg/json/JSONObject;IZ)V

    return-void
.end method

.method public cancelDownloadForId(J)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 3
    .line 4
    invoke-static {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryPathForDownloadTask(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v1

    .line 18
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    const-string v1, ""

    .line 22
    .line 23
    :goto_0
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 24
    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v4, "tag-n debug 2-23 cancelDownloadForId file path : "

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 50
    .line 51
    invoke-direct {v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    .line 55
    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x1

    .line 64
    new-array v2, v2, [J

    .line 65
    .line 66
    aput-wide p1, v2, v0

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->remove([J)I

    .line 69
    .line 70
    .line 71
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForId(J)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public downloadFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->downloadCompletedForFailed(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownloadOverdueTime()J
    .locals 2

    const v0, 0x927c0

    int-to-long v0, v0

    return-wide v0
.end method

.method public pauseDownloadForId(J)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->pauseDownload(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public resetDownloadingTask(Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const-wide/16 v1, -0x1

    .line 3
    .line 4
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->Update(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public resumeDownloadForId(J)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->resumeDownload(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public resumeDownloadForIdImpl(J)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    new-array v2, v0, [J

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-wide p1, v2, v3

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->resumeDownload([J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v1

    .line 16
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    const/4 v1, 0x2

    .line 20
    invoke-static {v0, v1, p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->updateStatusForDownId(IIJ)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->queryAllDownloadingAndWaiting()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public setOnDownloadListener(Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->onDownloadListener:Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 2
    .line 3
    return-void
.end method

.method public startDownload(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->startDownload(Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public startDownloadClientService()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->init()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/dingfang/download/DownloadClient$1;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/download/DownloadClient$1;-><init>(Lcom/auraudio/music/dingfang/download/DownloadClient;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->setDownloadStartListener(Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    new-instance v2, Lcom/auraudio/music/dingfang/download/DownloadClient$2;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/download/DownloadClient$2;-><init>(Lcom/auraudio/music/dingfang/download/DownloadClient;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/dingfang/download/DownloadList;-><init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 33
    .line 34
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->trimDatabase()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public startDownloadForUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-object v5, p5

    .line 10
    move-object v6, p6

    .line 11
    move-object/from16 v7, p7

    .line 12
    .line 13
    move-object/from16 v8, p8

    .line 14
    .line 15
    invoke-virtual/range {v0 .. v8}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->startDownloadForUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public tryStartDownlaodForFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownlaodForFailed(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public tryStartDownload()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownload()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public tryStartDownloadForComeFrom()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadList;->tryStartDownloadForComeFrom()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateDownloadFailedResult(JI)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->UpdateForFailed(JII)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->tryStartDownload()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public updateDownloadingList()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadList:Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadList;->updateDownloadingList()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
