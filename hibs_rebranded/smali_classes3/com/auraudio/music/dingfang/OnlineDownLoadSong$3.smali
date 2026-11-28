.class Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->download2(Landroid/content/Context;Lorg/json/JSONObject;IJZZLcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$albumNameTemp:Ljava/lang/String;

.field final synthetic val$audioIdTemp:J

.field final synthetic val$downloadCallback:Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$musicName:Ljava/lang/String;

.field final synthetic val$showHint:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JLandroid/content/Context;ZLcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$albumNameTemp:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$musicName:Ljava/lang/String;

    .line 4
    .line 5
    iput-wide p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 6
    .line 7
    iput-object p5, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 8
    .line 9
    iput-boolean p6, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$showHint:Z

    .line 10
    .line 11
    iput-object p7, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$downloadCallback:Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$downloadCallback:Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;->onFailure()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x6

    .line 7
    const-wide/16 v1, -0x1

    .line 8
    .line 9
    const v3, 0x7f130210

    .line 10
    .line 11
    .line 12
    const/16 v4, 0xa

    .line 13
    .line 14
    const/16 v5, 0x63

    .line 15
    .line 16
    const-string v6, "OnlineDownlaodSong"

    .line 17
    .line 18
    if-eq p1, v0, :cond_4

    .line 19
    .line 20
    const/4 v0, 0x7

    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    if-eq p1, v4, :cond_3

    .line 24
    .line 25
    const-string p1, "download  onError   default "

    .line 26
    .line 27
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1, v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    :try_start_0
    check-cast p2, Lorg/json/JSONObject;

    .line 56
    .line 57
    const-string p1, "resultCode"

    .line 58
    .line 59
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    const/16 p2, -0xd0

    .line 64
    .line 65
    if-eq p1, p2, :cond_1

    .line 66
    .line 67
    const/16 p2, 0xd0

    .line 68
    .line 69
    if-eq p1, p2, :cond_1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    iget-wide p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 73
    .line 74
    cmp-long v0, p1, v1

    .line 75
    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForAudioId(J)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catch_0
    move-exception p1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    const v0, 0x7f130215

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    :goto_2
    const-string p1, "download  onError   DOWNLOADSONG_ERROR_TYPE "

    .line 105
    .line 106
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 110
    .line 111
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 116
    .line 117
    invoke-virtual {p1, v0, v1, v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_4
    const-string p1, "download  onError   DOWNLOADSONG_BUY_TYPE "

    .line 122
    .line 123
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    :try_start_1
    check-cast p2, Lorg/json/JSONObject;

    .line 127
    .line 128
    const-string p1, "resultcode"

    .line 129
    .line 130
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    iget-wide v7, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 135
    .line 136
    cmp-long p2, v7, v1

    .line 137
    .line 138
    if-eqz p2, :cond_5

    .line 139
    .line 140
    invoke-static {v7, v8}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForAudioId(J)V

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :catch_1
    move-exception p1

    .line 145
    goto/16 :goto_5

    .line 146
    .line 147
    :cond_5
    :goto_3
    const/4 p2, 0x1

    .line 148
    if-eq p1, p2, :cond_d

    .line 149
    .line 150
    const/16 p2, 0xf

    .line 151
    .line 152
    if-eq p1, p2, :cond_c

    .line 153
    .line 154
    const/16 p2, 0x19

    .line 155
    .line 156
    if-eq p1, p2, :cond_b

    .line 157
    .line 158
    const/16 p2, 0x23

    .line 159
    .line 160
    if-eq p1, p2, :cond_a

    .line 161
    .line 162
    const/16 p2, 0x28

    .line 163
    .line 164
    if-eq p1, p2, :cond_9

    .line 165
    .line 166
    const/16 p2, 0x32

    .line 167
    .line 168
    if-eq p1, p2, :cond_8

    .line 169
    .line 170
    if-eq p1, v4, :cond_7

    .line 171
    .line 172
    const/16 p2, 0xb

    .line 173
    .line 174
    if-eq p1, p2, :cond_6

    .line 175
    .line 176
    :goto_4
    return-void

    .line 177
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 178
    .line 179
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    const v0, 0x7f130213

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 195
    .line 196
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    const v0, 0x7f130212

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 212
    .line 213
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    const v0, 0x7f130219

    .line 218
    .line 219
    .line 220
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 229
    .line 230
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    const v0, 0x7f130218

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 246
    .line 247
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 248
    .line 249
    .line 250
    move-result-object p2

    .line 251
    const v0, 0x7f130217

    .line 252
    .line 253
    .line 254
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 263
    .line 264
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    const v0, 0x7f130216

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    return-void

    .line 279
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 280
    .line 281
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    const v0, 0x7f130214

    .line 286
    .line 287
    .line 288
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 297
    .line 298
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object p2

    .line 302
    const v0, 0x7f130211

    .line 303
    .line 304
    .line 305
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 310
    .line 311
    .line 312
    return-void

    .line 313
    :goto_5
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 314
    .line 315
    .line 316
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 317
    .line 318
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 319
    .line 320
    .line 321
    move-result-object p2

    .line 322
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    const-string p1, "download  onError   download_error 1 "

    .line 330
    .line 331
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 332
    .line 333
    .line 334
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 335
    .line 336
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 341
    .line 342
    invoke-virtual {p1, v0, v1, v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 343
    .line 344
    .line 345
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 10

    .line 1
    const-string p2, "validatecode"

    .line 2
    .line 3
    const-string p3, "Authorization"

    .line 4
    .line 5
    const-string v0, "x-oss-security-token"

    .line 6
    .line 7
    const-string v1, "date"

    .line 8
    .line 9
    const-string v2, "."

    .line 10
    .line 11
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 12
    .line 13
    const-string v3, "url"

    .line 14
    .line 15
    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const-string v4, "\\?"

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const/4 v5, 0x0

    .line 26
    aget-object v4, v4, v5

    .line 27
    .line 28
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget-object v6, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$albumNameTemp:Ljava/lang/String;

    .line 33
    .line 34
    new-instance v7, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object v8, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$musicName:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-static {v6, v7}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForDF(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    new-instance v7, Ljava/io/File;

    .line 59
    .line 60
    invoke-direct {v7, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v7}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    invoke-virtual {v6, v3, v8, v9}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_1

    .line 84
    .line 85
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$showHint:Z

    .line 86
    .line 87
    if-eqz p1, :cond_0

    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 90
    .line 91
    const p2, 0x7f130229

    .line 92
    .line 93
    .line 94
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :catch_0
    move-exception p1

    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$downloadCallback:Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;

    .line 102
    .line 103
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;->onFailure()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_1
    iget-object v6, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$albumNameTemp:Ljava/lang/String;

    .line 108
    .line 109
    new-instance v8, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    iget-object v9, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$musicName:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, "temp"

    .line 129
    .line 130
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v6, v2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForDF(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    new-instance v4, Ljava/io/File;

    .line 142
    .line 143
    invoke-direct {v4, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-eqz v4, :cond_2

    .line 151
    .line 152
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 157
    .line 158
    invoke-direct {v6, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4, v6, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    .line 162
    .line 163
    .line 164
    :cond_2
    invoke-virtual {v7}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    invoke-virtual {p1, p3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    invoke-virtual {v8, v3, v2, v7}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2, v1, v4}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {v1, v0, v5}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-virtual {v0, p3, v6}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    invoke-virtual {p3, p2, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    new-instance p2, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3$1;

    .line 221
    .line 222
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3$1;-><init>(Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 226
    .line 227
    .line 228
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$showHint:Z

    .line 229
    .line 230
    if-eqz p1, :cond_3

    .line 231
    .line 232
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 233
    .line 234
    const p2, 0x7f13062c

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$downloadCallback:Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;

    .line 245
    .line 246
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;->onSuccess()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 247
    .line 248
    .line 249
    goto :goto_2

    .line 250
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 251
    .line 252
    .line 253
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 254
    .line 255
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    iget-wide p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$audioIdTemp:J

    .line 260
    .line 261
    const/16 v0, 0x63

    .line 262
    .line 263
    invoke-virtual {p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 264
    .line 265
    .line 266
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$showHint:Z

    .line 267
    .line 268
    if-eqz p1, :cond_4

    .line 269
    .line 270
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$mContext:Landroid/content/Context;

    .line 271
    .line 272
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    const p3, 0x7f130210

    .line 277
    .line 278
    .line 279
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$3;->val$downloadCallback:Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;

    .line 287
    .line 288
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;->onFailure()V

    .line 289
    .line 290
    .line 291
    :goto_2
    return-void
.end method
