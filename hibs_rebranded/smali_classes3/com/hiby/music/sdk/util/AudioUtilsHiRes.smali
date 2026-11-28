.class public Lcom/hiby/music/sdk/util/AudioUtilsHiRes;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;,
        Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyHandler;
    }
.end annotation


# static fields
.field private static final CHECK_TIMEOUT_MILLIS:I = 0xbb8

.field private static final CHECK_TIMEOUT_MILLIS_DSD:I = 0x2710

.field private static final FORMAT_DSD1024:I = 0x9

.field private static final FORMAT_DSD128:I = 0x6

.field private static final FORMAT_DSD2048:I = 0xa

.field private static final FORMAT_DSD256:I = 0x7

.field private static final FORMAT_DSD512:I = 0x8

.field private static final FORMAT_DSD64:I = 0x5

.field private static final FORMAT_PCM_16:I = 0x1

.field private static final FORMAT_PCM_24:I = 0x2

.field private static final FORMAT_PCM_32:I = 0x3

.field private static final FORMAT_PCM_64:I = 0x4

.field private static final MSG_INIT_AUDIOTRACK_CHECK:I = 0x1

.field private static final MSG_WRITE_CHECK:I = 0x2

.field private static final SAE_FORMAT:I = -0x9

.field private static final SAE_RANGE:I = -0xb

.field private static final TAG:Ljava/lang/String; = "AudioUtilsHiRes"

.field private static final WRITE_CHECK_INTERVAL_MASK:I = 0x1f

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

.field private static final mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;

.field private static sBufferSize:I

.field private static volatile sDsdHint:Z

.field private static sEncoding:I

.field private static sLatency:I

.field private static sWriteCheckCounter:I

.field private static final validSampleRates:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;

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
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const/16 v0, 0x10

    .line 14
    .line 15
    sput v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mBits:I

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    sput v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sEncoding:I

    .line 19
    .line 20
    const/high16 v0, 0x40000

    .line 21
    .line 22
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    const/16 v0, 0x2000

    .line 29
    .line 30
    new-array v0, v0, [F

    .line 31
    .line 32
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mFloatArray:[F

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    sput-boolean v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

    .line 36
    .line 37
    new-instance v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;

    .line 38
    .line 39
    invoke-direct {v1}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;

    .line 43
    .line 44
    new-instance v1, Ljava/lang/Object;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 50
    .line 51
    sput-boolean v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sDsdHint:Z

    .line 52
    .line 53
    sput v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sWriteCheckCounter:I

    .line 54
    .line 55
    const/16 v0, 0x11

    .line 56
    .line 57
    new-array v0, v0, [I

    .line 58
    .line 59
    fill-array-data v0, :array_0

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->validSampleRates:[I

    .line 63
    .line 64
    return-void

    .line 65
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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$102(Landroid/os/Handler;)Landroid/os/Handler;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static createAudioTrack(III)Z
    .locals 17

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v3}, Landroid/media/AudioTrack;->stop()V

    .line 13
    .line 14
    .line 15
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 16
    .line 17
    invoke-virtual {v3}, Landroid/media/AudioTrack;->release()V

    .line 18
    .line 19
    .line 20
    sput-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 21
    .line 22
    :cond_0
    const/4 v3, 0x2

    .line 23
    const/4 v5, 0x0

    .line 24
    if-eq v2, v3, :cond_1

    .line 25
    .line 26
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v3, "createAudioTrackHires wrong channel : "

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v2, ", only accept 2"

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return v5

    .line 54
    :cond_1
    const/16 v6, 0x10

    .line 55
    .line 56
    const/16 v7, 0x18

    .line 57
    .line 58
    const/16 v8, 0x20

    .line 59
    .line 60
    const/4 v9, 0x1

    .line 61
    packed-switch v1, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    :pswitch_0
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 65
    .line 66
    new-instance v2, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v3, "createAudioTrackHires wrong format : "

    .line 72
    .line 73
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return v5

    .line 87
    :pswitch_1
    const/4 v10, 0x1

    .line 88
    goto :goto_1

    .line 89
    :goto_0
    :pswitch_2
    const/4 v10, 0x0

    .line 90
    goto :goto_1

    .line 91
    :pswitch_3
    const/16 v8, 0x18

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_4
    const/16 v8, 0x10

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :goto_1
    if-ne v8, v6, :cond_2

    .line 98
    .line 99
    const/4 v6, 0x2

    .line 100
    goto :goto_2

    .line 101
    :cond_2
    if-ne v8, v7, :cond_3

    .line 102
    .line 103
    sget-object v6, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 104
    .line 105
    const-string v7, "createAudioTrackHires fallback PCM24 -> PCM32 encoding"

    .line 106
    .line 107
    invoke-virtual {v6, v7}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_3
    const/16 v6, 0x16

    .line 111
    .line 112
    :goto_2
    sput-boolean v10, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sDsdHint:Z

    .line 113
    .line 114
    sget-object v7, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 115
    .line 116
    new-instance v11, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v12, "createAudioTrackHires sampleRate="

    .line 122
    .line 123
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v12, " sampleSize="

    .line 130
    .line 131
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v12, " channels="

    .line 138
    .line 139
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v12, " format="

    .line 146
    .line 147
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, " dsd="

    .line 154
    .line 155
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v7, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    div-int/lit8 v1, v8, 0x8

    .line 169
    .line 170
    mul-int v1, v1, v2

    .line 171
    .line 172
    sput v8, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mBits:I

    .line 173
    .line 174
    sget-object v7, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 175
    .line 176
    monitor-enter v7

    .line 177
    :try_start_0
    new-instance v10, Landroid/media/AudioAttributes$Builder;

    .line 178
    .line 179
    invoke-direct {v10}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v10, v9}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    invoke-virtual {v10, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 187
    .line 188
    .line 189
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 190
    :try_start_1
    const-class v11, Landroid/media/AudioAttributes$Builder;

    .line 191
    .line 192
    const-string v12, "addTag"

    .line 193
    .line 194
    new-array v13, v9, [Ljava/lang/Class;

    .line 195
    .line 196
    const-class v14, Ljava/lang/String;

    .line 197
    .line 198
    aput-object v14, v13, v5

    .line 199
    .line 200
    invoke-virtual {v11, v12, v13}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    new-array v12, v9, [Ljava/lang/Object;

    .line 205
    .line 206
    new-instance v13, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 209
    .line 210
    .line 211
    const-string v14, "hiby_sr="

    .line 212
    .line 213
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v13

    .line 223
    aput-object v13, v12, v5

    .line 224
    .line 225
    invoke-virtual {v11, v10, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    new-array v12, v9, [Ljava/lang/Object;

    .line 229
    .line 230
    new-instance v13, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 233
    .line 234
    .line 235
    const-string v14, "hiby_bits="

    .line 236
    .line 237
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v8

    .line 247
    aput-object v8, v12, v5

    .line 248
    .line 249
    invoke-virtual {v11, v10, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    sget-boolean v8, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sDsdHint:Z

    .line 253
    .line 254
    if-eqz v8, :cond_4

    .line 255
    .line 256
    new-array v8, v9, [Ljava/lang/Object;

    .line 257
    .line 258
    const-string v12, "hiby_dsd=1"

    .line 259
    .line 260
    aput-object v12, v8, v5

    .line 261
    .line 262
    invoke-virtual {v11, v10, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 263
    .line 264
    .line 265
    :cond_4
    const v8, 0x2ee00

    .line 266
    .line 267
    .line 268
    if-le v0, v8, :cond_5

    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_5
    move v8, v0

    .line 272
    :goto_3
    :try_start_2
    invoke-virtual {v10}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 273
    .line 274
    .line 275
    move-result-object v12

    .line 276
    new-instance v10, Landroid/media/AudioFormat$Builder;

    .line 277
    .line 278
    invoke-direct {v10}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v10, v6}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    invoke-virtual {v10, v8}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 286
    .line 287
    .line 288
    move-result-object v8

    .line 289
    const/16 v10, 0xc

    .line 290
    .line 291
    invoke-virtual {v8, v10}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    invoke-virtual {v8}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    sput v6, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sEncoding:I

    .line 300
    .line 301
    sget-boolean v8, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sDsdHint:Z

    .line 302
    .line 303
    if-eqz v8, :cond_6

    .line 304
    .line 305
    div-int/lit8 v8, v0, 0x20

    .line 306
    .line 307
    goto :goto_4

    .line 308
    :catchall_0
    move-exception v0

    .line 309
    goto/16 :goto_5

    .line 310
    .line 311
    :cond_6
    move v8, v0

    .line 312
    :goto_4
    invoke-static {v8, v10, v6}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 313
    .line 314
    .line 315
    move-result v8

    .line 316
    mul-int v10, v2, v1

    .line 317
    .line 318
    mul-int/lit8 v10, v10, 0x2

    .line 319
    .line 320
    invoke-static {v8, v10}, Ljava/lang/Math;->max(II)I

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    sput v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sBufferSize:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 325
    .line 326
    :try_start_3
    new-instance v3, Landroid/media/AudioTrack;

    .line 327
    .line 328
    sget v14, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sBufferSize:I

    .line 329
    .line 330
    const/4 v15, 0x1

    .line 331
    const/16 v16, 0x0

    .line 332
    .line 333
    move-object v11, v3

    .line 334
    invoke-direct/range {v11 .. v16}, Landroid/media/AudioTrack;-><init>(Landroid/media/AudioAttributes;Landroid/media/AudioFormat;III)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 335
    .line 336
    .line 337
    :try_start_4
    sget-object v6, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 338
    .line 339
    invoke-virtual {v6, v9}, Landroid/os/Handler;->removeMessages(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3}, Landroid/media/AudioTrack;->getState()I

    .line 343
    .line 344
    .line 345
    move-result v6

    .line 346
    if-eq v6, v9, :cond_7

    .line 347
    .line 348
    sput-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 349
    .line 350
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 351
    .line 352
    new-instance v6, Ljava/lang/StringBuilder;

    .line 353
    .line 354
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 355
    .line 356
    .line 357
    const-string v8, "createAudioTrackHires failed, sampleRate="

    .line 358
    .line 359
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    const-string v0, " sampleSize="

    .line 366
    .line 367
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    const-string v0, " channels="

    .line 374
    .line 375
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    const-string v0, ", state="

    .line 382
    .line 383
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v3}, Landroid/media/AudioTrack;->getState()I

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v4, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    monitor-exit v7

    .line 401
    return v5

    .line 402
    :cond_7
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 403
    .line 404
    new-instance v5, Ljava/lang/StringBuilder;

    .line 405
    .line 406
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 407
    .line 408
    .line 409
    const-string v6, "createAudioTrackHires success, sampleRate="

    .line 410
    .line 411
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    const-string v0, " sampleSize="

    .line 418
    .line 419
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    const-string v0, " channels="

    .line 426
    .line 427
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    const-string v0, " sBufferSize="

    .line 434
    .line 435
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    sget v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sBufferSize:I

    .line 439
    .line 440
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    invoke-virtual {v4, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 451
    .line 452
    const/high16 v1, 0x40000

    .line 453
    .line 454
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->nativeSetDirectBuffer(Ljava/lang/Object;I)V

    .line 455
    .line 456
    .line 457
    sput-object v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 458
    .line 459
    const-string v0, "AudioUtilsHiRes"

    .line 460
    .line 461
    new-instance v1, Ljava/lang/StringBuilder;

    .line 462
    .line 463
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 464
    .line 465
    .line 466
    const-string v2, "createAudioTrackHires: "

    .line 467
    .line 468
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    sget-object v2, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 472
    .line 473
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 481
    .line 482
    .line 483
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 484
    .line 485
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 486
    .line 487
    .line 488
    sput-boolean v9, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

    .line 489
    .line 490
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->getLatency()I

    .line 491
    .line 492
    .line 493
    move-result v0

    .line 494
    sput v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sLatency:I

    .line 495
    .line 496
    monitor-exit v7

    .line 497
    return v9

    .line 498
    :catchall_1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 499
    .line 500
    new-instance v1, Ljava/lang/StringBuilder;

    .line 501
    .line 502
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 503
    .line 504
    .line 505
    const-string v2, "AudioTrack create failed for encoding="

    .line 506
    .line 507
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 511
    .line 512
    .line 513
    const-string v2, ", no Java fallback"

    .line 514
    .line 515
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    monitor-exit v7

    .line 526
    return v5

    .line 527
    :catchall_2
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 528
    .line 529
    new-instance v2, Ljava/lang/StringBuilder;

    .line 530
    .line 531
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 532
    .line 533
    .line 534
    const-string v3, "AudioAttributes.Builder.addTag not available; cannot request tags; rate="

    .line 535
    .line 536
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    const-string v0, " dsd="

    .line 543
    .line 544
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    sget-boolean v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sDsdHint:Z

    .line 548
    .line 549
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v0

    .line 556
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 557
    .line 558
    .line 559
    monitor-exit v7

    .line 560
    return v5

    .line 561
    :goto_5
    monitor-exit v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 562
    throw v0

    .line 563
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method private static ensureAudioTrackDestroied()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/media/AudioTrack;->release()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    sput-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v1
.end method

.method public static flush()V
    .locals 0

    return-void
.end method

.method public static getAudioTrack()Landroid/media/AudioTrack;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getLatency()I
    .locals 7

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;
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
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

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
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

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
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMaxPcm16bitSupportSampleRate:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->getSupportSampleRate(I)Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMaxPcm16bitSupportSampleRate:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMaxPcm16bitSupportSampleRate:Ljava/util/Map;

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMaxPcmFloatSupportSampleRate:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->getSupportSampleRate(I)Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMaxPcmFloatSupportSampleRate:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMaxPcmFloatSupportSampleRate:Ljava/util/Map;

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
    sget-object v2, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->validSampleRates:[I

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;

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
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mMonitorThread:Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;

    .line 8
    .line 9
    iget-boolean v2, v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes$MyThread;->mRunning:Z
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
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->getPcm16SupportSampleRate()Ljava/util/Map;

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
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->getPcmFloatSupportSampleRate()Ljava/util/Map;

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sLatency:I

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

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
    sput-boolean v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;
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
    sput-boolean v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z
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
    const-string v1, "AudioUtilsHiRes"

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

.method public static setDsdHint(ZII)V
    .locals 0

    return-void
.end method

.method public static start()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    sput-boolean v2, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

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
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/media/AudioTrack;->stop()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    sput-boolean v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v1
.end method

.method public static write(I)I
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    sget-boolean v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->resume()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sWriteCheckCounter:I

    .line 9
    .line 10
    add-int/lit8 v1, v0, 0x1

    .line 11
    .line 12
    sput v1, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sWriteCheckCounter:I

    .line 13
    .line 14
    and-int/lit8 v0, v0, 0x1f

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    const/4 v2, 0x2

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    sget-boolean v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->isPlay:Z

    .line 26
    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 30
    .line 31
    sget-boolean v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->sDsdHint:Z

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    const-wide/16 v4, 0x2710

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const-wide/16 v4, 0xbb8

    .line 39
    .line 40
    :goto_1
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 41
    .line 42
    .line 43
    :cond_3
    sget-object v3, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mLock:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter v3

    .line 46
    :try_start_0
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 47
    .line 48
    if-nez v4, :cond_5

    .line 49
    .line 50
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->logger:Lorg/apache/log4j/Logger;

    .line 51
    .line 52
    const-string v5, "Warning! AudioTrack NOT Init yet.."

    .line 53
    .line 54
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    .line 57
    mul-int/lit16 p0, p0, 0x3e8

    .line 58
    .line 59
    :try_start_1
    div-int/lit8 p0, p0, 0x4

    .line 60
    .line 61
    const v4, 0xac44

    .line 62
    .line 63
    .line 64
    div-int/2addr p0, v4

    .line 65
    int-to-long v4, p0

    .line 66
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catchall_0
    move-exception p0

    .line 71
    goto :goto_3

    .line 72
    :catch_0
    move-exception p0

    .line 73
    :try_start_2
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    if-eqz v0, :cond_4

    .line 77
    .line 78
    sget-object p0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 79
    .line 80
    invoke-virtual {p0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 81
    .line 82
    .line 83
    :cond_4
    monitor-exit v3

    .line 84
    return v1

    .line 85
    :cond_5
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 86
    .line 87
    invoke-virtual {v4, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 88
    .line 89
    .line 90
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 91
    .line 92
    invoke-virtual {v4, p0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 93
    .line 94
    .line 95
    sget-object v4, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mAudioTrack:Landroid/media/AudioTrack;

    .line 96
    .line 97
    sget-object v5, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 98
    .line 99
    invoke-virtual {v4, v5, p0, v1}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    sget-object v0, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->mHandler:Landroid/os/Handler;

    .line 107
    .line 108
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 109
    .line 110
    .line 111
    :cond_6
    return p0

    .line 112
    :goto_3
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 113
    throw p0
.end method
