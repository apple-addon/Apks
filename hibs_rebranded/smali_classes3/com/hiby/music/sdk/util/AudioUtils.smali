.class public Lcom/hiby/music/sdk/util/AudioUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/util/AudioUtils$MyThread;,
        Lcom/hiby/music/sdk/util/AudioUtils$MyHandler;
    }
.end annotation


# static fields
.field private static final CHECK_TIMEOUT_MILLIS:I = 0xbb8

.field private static final MSG_INIT_AUDIOTRACK_CHECK:I = 0x1

.field private static final MSG_WRITE_CHECK:I = 0x2

.field private static final SAE_FORMAT:I = -0x9

.field private static final SAE_RANGE:I = -0xb

.field private static final TAG:Ljava/lang/String; = "AudioUtils"

.field private static isPlay:Z

.field private static logger:Lorg/apache/log4j/Logger;

.field private static mAudioTrack:Landroid/media/AudioTrack;

.field private static mBits:I

.field private static mByteBuffer:Ljava/nio/ByteBuffer;

.field private static mFloatArray:[F

.field private static mHandler:Landroid/os/Handler;

.field private static final mLock:Ljava/lang/Object;

.field private static mMaxPcm16bitSupportSampleRate:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static mMaxPcmFloatSupportSampleRate:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtils$MyThread;

.field private static sBufferSize:I

.field private static sLatency:I

.field private static final validSampleRates:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/music/sdk/util/AudioUtils;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const/16 v0, 0x10

    .line 14
    .line 15
    sput v0, Lcom/hiby/music/sdk/util/AudioUtils;->mBits:I

    .line 16
    .line 17
    const v0, 0x8000

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    const/16 v0, 0x2000

    .line 27
    .line 28
    new-array v0, v0, [F

    .line 29
    .line 30
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mFloatArray:[F

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    sput-boolean v0, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z

    .line 34
    .line 35
    new-instance v0, Lcom/hiby/music/sdk/util/AudioUtils$MyThread;

    .line 36
    .line 37
    invoke-direct {v0}, Lcom/hiby/music/sdk/util/AudioUtils$MyThread;-><init>()V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtils$MyThread;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/Object;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 48
    .line 49
    const/16 v0, 0x11

    .line 50
    .line 51
    new-array v0, v0, [I

    .line 52
    .line 53
    fill-array-data v0, :array_0

    .line 54
    .line 55
    .line 56
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->validSampleRates:[I

    .line 57
    .line 58
    return-void

    .line 59
    :array_0
    .array-data 4
        0x562200
        0x2b1100
        0x5dc00
        0x56220
        0x2ee00
        0x2b110
        0x17700
        0x15888
        0xfa00
        0xbb80
        0xac44
        0x7d00
        0x5dc0
        0x5622
        0x3e80
        0x2b11
        0x1f40
    .end array-data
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

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$102(Landroid/os/Handler;)Landroid/os/Handler;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static createAudioTrack(III)Z
    .locals 13

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/media/AudioTrack;->stop()V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V

    .line 12
    .line 13
    .line 14
    sput-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    const/4 v2, 0x2

    .line 18
    if-eq p2, v2, :cond_1

    .line 19
    .line 20
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    new-instance p1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v1, "createAudioTrack wrong channel : "

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p2, ", only accept 2"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return v0

    .line 48
    :cond_1
    const/16 v3, 0x20

    .line 49
    .line 50
    const/16 v4, 0x10

    .line 51
    .line 52
    if-eq p1, v4, :cond_2

    .line 53
    .line 54
    if-eq p1, v3, :cond_2

    .line 55
    .line 56
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 57
    .line 58
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v1, "createAudioTrack wrong bits : "

    .line 64
    .line 65
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p1, ", only accept 16"

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :cond_2
    sget-object v5, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 85
    .line 86
    new-instance v6, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v7, "createAudioTrack sampleRate="

    .line 92
    .line 93
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v7, " sampleSize="

    .line 100
    .line 101
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v7, " channels="

    .line 108
    .line 109
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {v5, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    div-int/lit8 v5, p1, 0x8

    .line 123
    .line 124
    mul-int v5, v5, p2

    .line 125
    .line 126
    if-ne p1, v4, :cond_4

    .line 127
    .line 128
    :cond_3
    const/4 v10, 0x2

    .line 129
    goto :goto_0

    .line 130
    :cond_4
    if-ne p1, v3, :cond_3

    .line 131
    .line 132
    const/4 v3, 0x4

    .line 133
    const/4 v10, 0x4

    .line 134
    :goto_0
    sput p1, Lcom/hiby/music/sdk/util/AudioUtils;->mBits:I

    .line 135
    .line 136
    sget-object p1, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 137
    .line 138
    monitor-enter p1

    .line 139
    const/16 v3, 0xc

    .line 140
    .line 141
    :try_start_0
    invoke-static {p0, v3, v10}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    mul-int v4, p2, v5

    .line 146
    .line 147
    mul-int/lit8 v4, v4, 0x2

    .line 148
    .line 149
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    sput v2, Lcom/hiby/music/sdk/util/AudioUtils;->sBufferSize:I

    .line 154
    .line 155
    new-instance v2, Landroid/media/AudioTrack;

    .line 156
    .line 157
    sget v11, Lcom/hiby/music/sdk/util/AudioUtils;->sBufferSize:I

    .line 158
    .line 159
    const/4 v12, 0x1

    .line 160
    const/4 v7, 0x3

    .line 161
    const/16 v9, 0xc

    .line 162
    .line 163
    move-object v6, v2

    .line 164
    move v8, p0

    .line 165
    invoke-direct/range {v6 .. v12}, Landroid/media/AudioTrack;-><init>(IIIIII)V

    .line 166
    .line 167
    .line 168
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 169
    .line 170
    const/4 v4, 0x1

    .line 171
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2}, Landroid/media/AudioTrack;->getState()I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-eq v3, v4, :cond_5

    .line 179
    .line 180
    sput-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 181
    .line 182
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 183
    .line 184
    new-instance v3, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    const-string v4, "createAudioTrack failed, sampleRate="

    .line 190
    .line 191
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    const-string p0, " sampleSize="

    .line 198
    .line 199
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string p0, " channels="

    .line 206
    .line 207
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const-string p0, ", state="

    .line 214
    .line 215
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2}, Landroid/media/AudioTrack;->getState()I

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-virtual {v1, p0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    monitor-exit p1

    .line 233
    return v0

    .line 234
    :catchall_0
    move-exception p0

    .line 235
    goto :goto_1

    .line 236
    :cond_5
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 237
    .line 238
    new-instance v1, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    const-string v3, "createAudioTrack success, sampleRate="

    .line 244
    .line 245
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    const-string p0, " sampleSize="

    .line 252
    .line 253
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const-string p0, " channels="

    .line 260
    .line 261
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    const-string p0, " sBufferSize="

    .line 268
    .line 269
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    sget p0, Lcom/hiby/music/sdk/util/AudioUtils;->sBufferSize:I

    .line 273
    .line 274
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-virtual {v0, p0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 285
    .line 286
    const p2, 0x8000

    .line 287
    .line 288
    .line 289
    invoke-static {p0, p2}, Lcom/hiby/music/sdk/util/AudioUtils;->nativeSetDirectBuffer(Ljava/lang/Object;I)V

    .line 290
    .line 291
    .line 292
    sput-object v2, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 293
    .line 294
    const-string p0, "AudioUtils"

    .line 295
    .line 296
    new-instance p2, Ljava/lang/StringBuilder;

    .line 297
    .line 298
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 299
    .line 300
    .line 301
    const-string v0, "createAudioTrack: "

    .line 302
    .line 303
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 307
    .line 308
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    invoke-static {p0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 316
    .line 317
    .line 318
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 319
    .line 320
    invoke-virtual {p0}, Landroid/media/AudioTrack;->play()V

    .line 321
    .line 322
    .line 323
    sput-boolean v4, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z

    .line 324
    .line 325
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->getLatency()I

    .line 326
    .line 327
    .line 328
    move-result p0

    .line 329
    sput p0, Lcom/hiby/music/sdk/util/AudioUtils;->sLatency:I

    .line 330
    .line 331
    monitor-exit p1

    .line 332
    return v4

    .line 333
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 334
    throw p0
.end method

.method private static ensureAudioTrackDestroied()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/media/AudioTrack;->release()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    sput-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public static flush()V
    .locals 0

    return-void
.end method

.method public static getAudioTrack()Landroid/media/AudioTrack;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getLatency()I
    .locals 7

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    :try_start_1
    const-class v1, Landroid/media/AudioTrack;

    .line 10
    .line 11
    const-string v3, "getLatency"

    .line 12
    .line 13
    new-array v4, v2, [Ljava/lang/Class;

    .line 14
    .line 15
    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 22
    .line 23
    const-string v3, "AudioTrack no getLatency method"

    .line 24
    .line 25
    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    .line 28
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    return v2

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    goto :goto_5

    .line 32
    :catch_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :catch_1
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :catch_2
    move-exception v1

    .line 37
    goto :goto_2

    .line 38
    :catch_3
    move-exception v1

    .line 39
    goto :goto_3

    .line 40
    :cond_0
    :try_start_3
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 41
    .line 42
    new-array v4, v2, [Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v1, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    int-to-float v3, v3

    .line 55
    const v4, 0x43b06666    # 352.8f

    .line 56
    .line 57
    .line 58
    mul-float v3, v3, v4

    .line 59
    .line 60
    float-to-int v3, v3

    .line 61
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 62
    .line 63
    new-instance v5, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v6, "AudioTrack latency, mills = "

    .line 69
    .line 70
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, ", bytes "

    .line 77
    .line 78
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v4, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/NoSuchMethodException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 89
    .line 90
    .line 91
    :try_start_4
    monitor-exit v0

    .line 92
    return v3

    .line 93
    :goto_0
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    goto :goto_4

    .line 97
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    goto :goto_4

    .line 101
    :goto_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    goto :goto_4

    .line 105
    :goto_3
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    :cond_1
    :goto_4
    monitor-exit v0

    .line 109
    return v2

    .line 110
    :goto_5
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 111
    throw v1
.end method

.method private static getPcm16SupportSampleRate()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMaxPcm16bitSupportSampleRate:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/util/AudioUtils;->getSupportSampleRate(I)Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMaxPcm16bitSupportSampleRate:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMaxPcm16bitSupportSampleRate:Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method private static getPcmFloatSupportSampleRate()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMaxPcmFloatSupportSampleRate:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/util/AudioUtils;->getSupportSampleRate(I)Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMaxPcmFloatSupportSampleRate:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMaxPcmFloatSupportSampleRate:Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method private static getSupportSampleRate(I)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    sget-object v2, Lcom/hiby/music/sdk/util/AudioUtils;->validSampleRates:[I

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    if-ge v1, v3, :cond_0

    .line 11
    .line 12
    aget v3, v2, v1

    .line 13
    .line 14
    const/16 v4, 0xc

    .line 15
    .line 16
    invoke-static {v3, v4, p0}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget v2, v2, v1

    .line 21
    .line 22
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object v0
.end method

.method public static init()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtils$MyThread;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 4
    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :goto_0
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtils$MyThread;

    .line 8
    .line 9
    iget-boolean v2, v1, Lcom/hiby/music/sdk/util/AudioUtils$MyThread;->mRunning:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :catch_0
    move-exception v1

    .line 20
    :try_start_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    throw v1
.end method

.method public static isAudioFormatSupported(III)I
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->getAndroidFloatPCMEnable()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x10

    .line 10
    .line 11
    const/16 v2, -0x9

    .line 12
    .line 13
    const/16 v3, -0xb

    .line 14
    .line 15
    const/16 v4, 0xc

    .line 16
    .line 17
    if-ne p1, v1, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->getPcm16SupportSampleRate()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-static {p0, v4, p1}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_0
    check-cast v0, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-gtz p0, :cond_3

    .line 48
    .line 49
    return v3

    .line 50
    :cond_1
    const/16 v1, 0x20

    .line 51
    .line 52
    if-ne p1, v1, :cond_5

    .line 53
    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->getPcmFloatSupportSampleRate()Ljava/util/Map;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-nez p1, :cond_2

    .line 69
    .line 70
    const/4 p1, 0x4

    .line 71
    invoke-static {p0, v4, p1}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    :cond_2
    check-cast p1, Ljava/lang/Integer;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-gtz p0, :cond_3

    .line 86
    .line 87
    return v3

    .line 88
    :cond_3
    const/4 p0, 0x2

    .line 89
    if-eq p2, p0, :cond_4

    .line 90
    .line 91
    return v2

    .line 92
    :cond_4
    const/4 p0, 0x0

    .line 93
    return p0

    .line 94
    :cond_5
    return v2
.end method

.method public static latency()I
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Lcom/hiby/music/sdk/util/AudioUtils;->sLatency:I

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public static native nativeSetDirectBuffer(Ljava/lang/Object;I)V
.end method

.method public static pause()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/media/AudioTrack;->pause()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    sput-boolean v1, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public static resume()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    :try_start_1
    invoke-virtual {v1}, Landroid/media/AudioTrack;->play()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    sput-boolean v1, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    :try_start_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_1
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const-string v1, "AudioUtils"

    .line 23
    .line 24
    const-string v2, "resume: mAudioTrack==null"

    .line 25
    .line 26
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :goto_0
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 32
    throw v1
.end method

.method public static start()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    sput-boolean v2, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/media/AudioTrack;->play()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public static stop()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/media/AudioTrack;->stop()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    sput-boolean v1, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public static write(I)I
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    sget-boolean v0, Lcom/hiby/music/sdk/util/AudioUtils;->isPlay:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->resume()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 9
    .line 10
    const-wide/16 v1, 0xbb8

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->logger:Lorg/apache/log4j/Logger;

    .line 25
    .line 26
    const-string v4, "Warning! AudioTrack NOT Init yet.."

    .line 27
    .line 28
    invoke-virtual {v1, v4}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    mul-int/lit16 p0, p0, 0x3e8

    .line 32
    .line 33
    :try_start_1
    div-int/lit8 p0, p0, 0x4

    .line 34
    .line 35
    const v1, 0xac44

    .line 36
    .line 37
    .line 38
    div-int/2addr p0, v1

    .line 39
    int-to-long v4, p0

    .line 40
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :catch_0
    move-exception p0

    .line 48
    :try_start_2
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 52
    .line 53
    invoke-virtual {p0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 54
    .line 55
    .line 56
    monitor-exit v0

    .line 57
    return v2

    .line 58
    :cond_1
    sget v1, Lcom/hiby/music/sdk/util/AudioUtils;->mBits:I

    .line 59
    .line 60
    const/16 v4, 0x10

    .line 61
    .line 62
    if-ne v1, v4, :cond_2

    .line 63
    .line 64
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget-object v2, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 71
    .line 72
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    invoke-virtual {v2, v1, v4, p0}, Landroid/media/AudioTrack;->write([BII)I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    const/16 v5, 0x20

    .line 84
    .line 85
    if-ne v1, v5, :cond_4

    .line 86
    .line 87
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    sget-object v5, Lcom/hiby/music/sdk/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    div-int/lit8 p0, p0, 0x4

    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    :goto_1
    if-ge v6, p0, :cond_3

    .line 103
    .line 104
    add-int/lit8 v7, v5, 0x3

    .line 105
    .line 106
    aget-byte v7, v1, v7

    .line 107
    .line 108
    and-int/lit16 v7, v7, 0xff

    .line 109
    .line 110
    shl-int/lit8 v7, v7, 0x18

    .line 111
    .line 112
    add-int/lit8 v8, v5, 0x2

    .line 113
    .line 114
    aget-byte v8, v1, v8

    .line 115
    .line 116
    and-int/lit16 v8, v8, 0xff

    .line 117
    .line 118
    shl-int/2addr v8, v4

    .line 119
    or-int/2addr v7, v8

    .line 120
    add-int/lit8 v8, v5, 0x1

    .line 121
    .line 122
    aget-byte v8, v1, v8

    .line 123
    .line 124
    and-int/lit16 v8, v8, 0xff

    .line 125
    .line 126
    shl-int/lit8 v8, v8, 0x8

    .line 127
    .line 128
    or-int/2addr v7, v8

    .line 129
    aget-byte v8, v1, v5

    .line 130
    .line 131
    and-int/lit16 v8, v8, 0xff

    .line 132
    .line 133
    or-int/2addr v7, v8

    .line 134
    sget-object v8, Lcom/hiby/music/sdk/util/AudioUtils;->mFloatArray:[F

    .line 135
    .line 136
    int-to-float v7, v7

    .line 137
    const/high16 v9, 0x4f000000

    .line 138
    .line 139
    div-float/2addr v7, v9

    .line 140
    aput v7, v8, v6

    .line 141
    .line 142
    add-int/lit8 v5, v5, 0x4

    .line 143
    .line 144
    add-int/lit8 v6, v6, 0x1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_3
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 148
    .line 149
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtils;->mFloatArray:[F

    .line 150
    .line 151
    invoke-virtual {v1, v4, v2, p0, v2}, Landroid/media/AudioTrack;->write([FIII)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-lez v2, :cond_4

    .line 156
    .line 157
    mul-int/lit8 v2, v2, 0x4

    .line 158
    .line 159
    :cond_4
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 160
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 161
    .line 162
    invoke-virtual {p0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 163
    .line 164
    .line 165
    return v2

    .line 166
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 167
    throw p0
.end method
