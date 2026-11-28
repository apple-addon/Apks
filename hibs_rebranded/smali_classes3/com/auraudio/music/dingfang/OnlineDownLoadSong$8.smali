.class Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->download(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$albumName:Ljava/lang/String;

.field final synthetic val$audioId:J

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$musicName:Ljava/lang/String;

.field final synthetic val$musicname:Ljava/lang/String;

.field final synthetic val$showHint:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JLandroid/content/Context;ZLjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$albumName:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$musicName:Ljava/lang/String;

    .line 4
    .line 5
    iput-wide p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 6
    .line 7
    iput-object p5, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 8
    .line 9
    iput-boolean p6, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$showHint:Z

    .line 10
    .line 11
    iput-object p7, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$musicname:Ljava/lang/String;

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
    const/4 v0, 0x6

    .line 2
    const-wide/16 v1, -0x1

    .line 3
    .line 4
    const v3, 0x7f130210

    .line 5
    .line 6
    .line 7
    const/16 v4, 0xa

    .line 8
    .line 9
    const/16 v5, 0x63

    .line 10
    .line 11
    const-string v6, "OnlineDownlaodSong"

    .line 12
    .line 13
    if-eq p1, v0, :cond_4

    .line 14
    .line 15
    const/4 v0, 0x7

    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    if-eq p1, v4, :cond_3

    .line 19
    .line 20
    const-string p1, "download  onError   default "

    .line 21
    .line 22
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    :try_start_0
    check-cast p2, Lorg/json/JSONObject;

    .line 51
    .line 52
    const-string p1, "resultCode"

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const/16 p2, -0xd0

    .line 59
    .line 60
    if-eq p1, p2, :cond_1

    .line 61
    .line 62
    const/16 p2, 0xd0

    .line 63
    .line 64
    if-eq p1, p2, :cond_1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    iget-wide p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 68
    .line 69
    cmp-long v0, p1, v1

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForAudioId(J)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catch_0
    move-exception p1

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    const v0, 0x7f130215

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    :goto_2
    const-string p1, "download  onError   DOWNLOADSONG_ERROR_TYPE "

    .line 100
    .line 101
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 105
    .line 106
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 111
    .line 112
    invoke-virtual {p1, v0, v1, v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 113
    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_4
    const-string p1, "download  onError   DOWNLOADSONG_BUY_TYPE "

    .line 117
    .line 118
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    :try_start_1
    check-cast p2, Lorg/json/JSONObject;

    .line 122
    .line 123
    const-string p1, "resultcode"

    .line 124
    .line 125
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    iget-wide v7, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 130
    .line 131
    cmp-long p2, v7, v1

    .line 132
    .line 133
    if-eqz p2, :cond_5

    .line 134
    .line 135
    invoke-static {v7, v8}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForAudioId(J)V

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :catch_1
    move-exception p1

    .line 140
    goto/16 :goto_5

    .line 141
    .line 142
    :cond_5
    :goto_3
    const/4 p2, 0x1

    .line 143
    if-eq p1, p2, :cond_d

    .line 144
    .line 145
    const/16 p2, 0xf

    .line 146
    .line 147
    if-eq p1, p2, :cond_c

    .line 148
    .line 149
    const/16 p2, 0x19

    .line 150
    .line 151
    if-eq p1, p2, :cond_b

    .line 152
    .line 153
    const/16 p2, 0x23

    .line 154
    .line 155
    if-eq p1, p2, :cond_a

    .line 156
    .line 157
    const/16 p2, 0x28

    .line 158
    .line 159
    if-eq p1, p2, :cond_9

    .line 160
    .line 161
    const/16 p2, 0x32

    .line 162
    .line 163
    if-eq p1, p2, :cond_8

    .line 164
    .line 165
    if-eq p1, v4, :cond_7

    .line 166
    .line 167
    const/16 p2, 0xb

    .line 168
    .line 169
    if-eq p1, p2, :cond_6

    .line 170
    .line 171
    :goto_4
    return-void

    .line 172
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 173
    .line 174
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    const v0, 0x7f130213

    .line 179
    .line 180
    .line 181
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 190
    .line 191
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    const v0, 0x7f130212

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 207
    .line 208
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    const v0, 0x7f130219

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 224
    .line 225
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    const v0, 0x7f130218

    .line 230
    .line 231
    .line 232
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 241
    .line 242
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    const v0, 0x7f130217

    .line 247
    .line 248
    .line 249
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 258
    .line 259
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    const v0, 0x7f130216

    .line 264
    .line 265
    .line 266
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    return-void

    .line 274
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 275
    .line 276
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    const v0, 0x7f130214

    .line 281
    .line 282
    .line 283
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object p2

    .line 287
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 292
    .line 293
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    const v0, 0x7f130211

    .line 298
    .line 299
    .line 300
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :goto_5
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 309
    .line 310
    .line 311
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 312
    .line 313
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object p2

    .line 321
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    const-string p1, "download  onError   download_error 1 "

    .line 325
    .line 326
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 327
    .line 328
    .line 329
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 330
    .line 331
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 336
    .line 337
    invoke-virtual {p1, v0, v1, v5}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 338
    .line 339
    .line 340
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 10

    .line 1
    const-string p2, "HIBY_EXTENSION"

    .line 2
    .line 3
    const-string p3, "."

    .line 4
    .line 5
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 6
    .line 7
    const-string v0, "url"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v0, "\\?"

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    aget-object v0, v0, v1

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$albumName:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$musicName:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v3, v4}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForDF(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    new-instance v4, Ljava/io/File;

    .line 59
    .line 60
    invoke-direct {v4, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v5, v3}, Lh5/i;->b(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    const v6, 0x7f1302b8

    .line 72
    .line 73
    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-eqz v4, :cond_3

    .line 81
    .line 82
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 83
    .line 84
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForAudioId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-eqz v4, :cond_1

    .line 89
    .line 90
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 91
    .line 92
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForAudioId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    iget v4, v4, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 97
    .line 98
    const/4 v5, -0x1

    .line 99
    if-eq v4, v5, :cond_1

    .line 100
    .line 101
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 102
    .line 103
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForAudioId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    iget-wide v4, v4, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 108
    .line 109
    const-wide/16 v7, -0x1

    .line 110
    .line 111
    cmp-long v9, v4, v7

    .line 112
    .line 113
    if-eqz v9, :cond_1

    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->tryStartDownload()V

    .line 122
    .line 123
    .line 124
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$showHint:Z

    .line 125
    .line 126
    if-eqz p1, :cond_0

    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 129
    .line 130
    invoke-static {p1, v6}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :catch_0
    move-exception p1

    .line 135
    goto/16 :goto_2

    .line 136
    .line 137
    :cond_0
    :goto_0
    return-void

    .line 138
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 143
    .line 144
    invoke-direct {v5, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4, v5, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_2
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    new-instance v4, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v5}, Lh5/i;->g()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    sget-object v5, Ljava/io/File;->separator:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    new-instance v4, Ljava/io/File;

    .line 184
    .line 185
    invoke-direct {v4, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    if-eqz v4, :cond_3

    .line 193
    .line 194
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 199
    .line 200
    invoke-direct {v5, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v4, v5, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    .line 204
    .line 205
    .line 206
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$albumName:Ljava/lang/String;

    .line 207
    .line 208
    new-instance v3, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 211
    .line 212
    .line 213
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$musicName:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-static {v1, v3}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForDF(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    new-instance v3, Ljava/io/File;

    .line 233
    .line 234
    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    if-eqz v3, :cond_5

    .line 242
    .line 243
    iget-wide p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 244
    .line 245
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->deletedForAudioId(J)V

    .line 246
    .line 247
    .line 248
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 249
    .line 250
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->tryStartDownload()V

    .line 255
    .line 256
    .line 257
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$showHint:Z

    .line 258
    .line 259
    if-eqz p1, :cond_4

    .line 260
    .line 261
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 262
    .line 263
    invoke-static {p1, v6}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 264
    .line 265
    .line 266
    :cond_4
    return-void

    .line 267
    :cond_5
    const-string v3, "OnlineDownloadSong"

    .line 268
    .line 269
    new-instance v4, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 272
    .line 273
    .line 274
    const-string v5, "tag-n debug 1-19 downloadFileName : "

    .line 275
    .line 276
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 287
    .line 288
    .line 289
    const-string v1, "date"

    .line 290
    .line 291
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    const-string v1, "x-oss-security-token"

    .line 296
    .line 297
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    const-string v1, "Authorization"

    .line 302
    .line 303
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    const-string v1, "validatecode"

    .line 308
    .line 309
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v8

    .line 313
    new-instance p1, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 316
    .line 317
    .line 318
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$musicname:Ljava/lang/String;

    .line 319
    .line 320
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 340
    .line 341
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$albumName:Ljava/lang/String;

    .line 346
    .line 347
    const/4 v9, 0x0

    .line 348
    invoke-virtual/range {v1 .. v9}, Lcom/auraudio/music/dingfang/download/DownloadClient;->startDownloadForUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$showHint:Z

    .line 352
    .line 353
    if-eqz p1, :cond_6

    .line 354
    .line 355
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 356
    .line 357
    const p2, 0x7f13062c

    .line 358
    .line 359
    .line 360
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 365
    .line 366
    .line 367
    goto :goto_3

    .line 368
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 369
    .line 370
    .line 371
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 372
    .line 373
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    iget-wide p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$audioId:J

    .line 378
    .line 379
    const/16 v0, 0x63

    .line 380
    .line 381
    invoke-virtual {p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->updateDownloadFailedResult(JI)V

    .line 382
    .line 383
    .line 384
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$showHint:Z

    .line 385
    .line 386
    if-eqz p1, :cond_6

    .line 387
    .line 388
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$8;->val$mContext:Landroid/content/Context;

    .line 389
    .line 390
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 391
    .line 392
    .line 393
    move-result-object p2

    .line 394
    const p3, 0x7f130210

    .line 395
    .line 396
    .line 397
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object p2

    .line 401
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    :cond_6
    :goto_3
    return-void
.end method
