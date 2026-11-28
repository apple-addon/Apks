.class public Lcom/hiby/music/roon/util/AudioUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/roon/util/AudioUtils$MyThread;,
        Lcom/hiby/music/roon/util/AudioUtils$MyHandler;
    }
.end annotation


# static fields
.field private static final CHECK_TIMEOUT_MILLIS:I = 0xbb8

.field private static final MSG_INIT_AUDIOTRACK_CHECK:I = 0x1

.field private static final MSG_WRITE_CHECK:I = 0x2

.field private static final SAE_FORMAT:I = -0x9

.field private static final SAE_RANGE:I = -0xb

.field private static final TAG:Ljava/lang/String; = "AudioUtils"

.field private static mAudioTrack:Landroid/media/AudioTrack;

.field private static mByteBuffer:Ljava/nio/ByteBuffer;

.field private static mHandler:Landroid/os/Handler;

.field private static final mLock:Ljava/lang/Object;

.field private static mMaxSupportSampleRate:I

.field private static final mMonitorThread:Lcom/hiby/music/roon/util/AudioUtils$MyThread;

.field private static sBufferSize:I

.field private static sLatency:I

.field private static final validSampleRates:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x8000

    .line 2
    .line 3
    .line 4
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    new-instance v0, Lcom/hiby/music/roon/util/AudioUtils$MyThread;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/hiby/music/roon/util/AudioUtils$MyThread;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mMonitorThread:Lcom/hiby/music/roon/util/AudioUtils$MyThread;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/Object;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 23
    .line 24
    const/16 v0, 0x13

    .line 25
    .line 26
    new-array v0, v0, [I

    .line 27
    .line 28
    fill-array-data v0, :array_0

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/hiby/music/roon/util/AudioUtils;->validSampleRates:[I

    .line 32
    .line 33
    const/4 v0, -0x1

    .line 34
    sput v0, Lcom/hiby/music/roon/util/AudioUtils;->mMaxSupportSampleRate:I

    .line 35
    .line 36
    return-void

    .line 37
    :array_0
    .array-data 4
        0x562200
        0x2b1100
        0x56220
        0x2ee00
        0x2b110
        0x17700
        0x15888
        0xc4e0
        0xc350
        0xbb80
        0xb892
        0xac44
        0xac18
        0x93a8
        0x7d00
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

.method public static synthetic access$002(Landroid/os/Handler;)Landroid/os/Handler;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/roon/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static createAudioTrack(III)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p2, v1, :cond_0

    .line 4
    .line 5
    const-string p0, "AudioUtils"

    .line 6
    .line 7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "createAudioTrack wrong channel : "

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p2, ", only accept 2"

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :cond_0
    const/16 v2, 0x10

    .line 34
    .line 35
    if-eq p1, v2, :cond_1

    .line 36
    .line 37
    const-string p0, "AudioUtils"

    .line 38
    .line 39
    new-instance p2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "createAudioTrack wrong bits : "

    .line 45
    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p1, ", only accept 16"

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    return v0

    .line 65
    :cond_1
    const-string v2, "AudioUtils"

    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v4, "createAudioTrack sampleRate="

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v4, " sampleSize="

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v4, " channels="

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    div-int/lit8 p1, p1, 0x8

    .line 104
    .line 105
    mul-int p1, p1, p2

    .line 106
    .line 107
    sget-object v2, Lcom/hiby/music/roon/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 108
    .line 109
    monitor-enter v2

    .line 110
    const/16 v3, 0xc

    .line 111
    .line 112
    :try_start_0
    invoke-static {p0, v3, v1}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    mul-int v4, p2, p1

    .line 117
    .line 118
    mul-int/lit8 v4, v4, 0x2

    .line 119
    .line 120
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    sput v1, Lcom/hiby/music/roon/util/AudioUtils;->sBufferSize:I

    .line 125
    .line 126
    new-instance v1, Landroid/media/AudioTrack;

    .line 127
    .line 128
    sget v8, Lcom/hiby/music/roon/util/AudioUtils;->sBufferSize:I

    .line 129
    .line 130
    const/4 v9, 0x1

    .line 131
    const/4 v4, 0x3

    .line 132
    const/16 v6, 0xc

    .line 133
    .line 134
    const/4 v7, 0x2

    .line 135
    move-object v3, v1

    .line 136
    move v5, p0

    .line 137
    invoke-direct/range {v3 .. v9}, Landroid/media/AudioTrack;-><init>(IIIIII)V

    .line 138
    .line 139
    .line 140
    sget-object v3, Lcom/hiby/music/roon/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 141
    .line 142
    const/4 v4, 0x1

    .line 143
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getState()I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-eq v3, v4, :cond_2

    .line 151
    .line 152
    const/4 v3, 0x0

    .line 153
    sput-object v3, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 154
    .line 155
    const-string v3, "AudioUtils"

    .line 156
    .line 157
    new-instance v4, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v5, "createAudioTrack failed, sampleRate="

    .line 163
    .line 164
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string p0, " sampleSize="

    .line 171
    .line 172
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string p0, " channels="

    .line 179
    .line 180
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string p0, ", state="

    .line 187
    .line 188
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getState()I

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-static {v3, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    monitor-exit v2

    .line 206
    return v0

    .line 207
    :catchall_0
    move-exception p0

    .line 208
    goto :goto_0

    .line 209
    :cond_2
    const-string v0, "AudioUtils"

    .line 210
    .line 211
    new-instance v3, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    const-string v5, "createAudioTrack success, sampleRate="

    .line 217
    .line 218
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string p0, " sampleSize="

    .line 225
    .line 226
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string p0, " channels="

    .line 233
    .line 234
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    invoke-static {v0, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 245
    .line 246
    .line 247
    sget-object p0, Lcom/hiby/music/roon/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 248
    .line 249
    const p1, 0x8000

    .line 250
    .line 251
    .line 252
    invoke-static {p0, p1}, Lcom/hiby/music/roon/util/AudioUtils;->nativeSetDirectBuffer(Ljava/lang/Object;I)V

    .line 253
    .line 254
    .line 255
    sput-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 256
    .line 257
    invoke-virtual {v1}, Landroid/media/AudioTrack;->play()V

    .line 258
    .line 259
    .line 260
    invoke-static {}, Lcom/hiby/music/roon/util/AudioUtils;->getLatency()I

    .line 261
    .line 262
    .line 263
    move-result p0

    .line 264
    sput p0, Lcom/hiby/music/roon/util/AudioUtils;->sLatency:I

    .line 265
    .line 266
    monitor-exit v2

    .line 267
    return v4

    .line 268
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 269
    throw p0
.end method

.method private static ensureAudioTrackDestroied()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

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
    sput-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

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

.method private static getLatency()I
    .locals 7

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;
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
    const-string v1, "AudioUtils"

    .line 22
    .line 23
    const-string v3, "AudioTrack no getLatency method"

    .line 24
    .line 25
    invoke-static {v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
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
    sget-object v3, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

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
    const-string v4, "AudioUtils"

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
    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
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

.method private static getMaxSupportSampleRate()I
    .locals 6

    .line 1
    sget v0, Lcom/hiby/music/roon/util/AudioUtils;->mMaxSupportSampleRate:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    sget-object v2, Lcom/hiby/music/roon/util/AudioUtils;->validSampleRates:[I

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    if-ge v0, v3, :cond_1

    .line 11
    .line 12
    aget v3, v2, v0

    .line 13
    .line 14
    const/16 v4, 0xc

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-static {v3, v4, v5}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eq v3, v1, :cond_0

    .line 22
    .line 23
    const/4 v4, -0x2

    .line 24
    if-eq v3, v4, :cond_0

    .line 25
    .line 26
    if-lez v3, :cond_0

    .line 27
    .line 28
    aget v0, v2, v0

    .line 29
    .line 30
    sput v0, Lcom/hiby/music/roon/util/AudioUtils;->mMaxSupportSampleRate:I

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    sget v0, Lcom/hiby/music/roon/util/AudioUtils;->mMaxSupportSampleRate:I

    .line 37
    .line 38
    if-ne v0, v1, :cond_2

    .line 39
    .line 40
    const v0, 0xac44

    .line 41
    .line 42
    .line 43
    sput v0, Lcom/hiby/music/roon/util/AudioUtils;->mMaxSupportSampleRate:I

    .line 44
    .line 45
    :cond_2
    sget v0, Lcom/hiby/music/roon/util/AudioUtils;->mMaxSupportSampleRate:I

    .line 46
    .line 47
    return v0
.end method

.method public static init()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mMonitorThread:Lcom/hiby/music/roon/util/AudioUtils$MyThread;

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
    sget-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mMonitorThread:Lcom/hiby/music/roon/util/AudioUtils$MyThread;

    .line 8
    .line 9
    iget-boolean v2, v1, Lcom/hiby/music/roon/util/AudioUtils$MyThread;->mRunning:Z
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
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/AudioUtils;->getMaxSupportSampleRate()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-le p0, v0, :cond_0

    .line 6
    .line 7
    const/16 p0, -0xb

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    const/16 p0, 0x10

    .line 11
    .line 12
    if-ne p1, p0, :cond_2

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    if-eq p2, p0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_2
    :goto_0
    const/16 p0, -0x9

    .line 21
    .line 22
    return p0
.end method

.method public static latency()I
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Lcom/hiby/music/roon/util/AudioUtils;->sLatency:I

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
    .locals 0

    return-void
.end method

.method public static resume()V
    .locals 0

    return-void
.end method

.method public static start()V
    .locals 0

    return-void
.end method

.method public static stop()V
    .locals 0

    return-void
.end method

.method public static write(I)I
    .locals 5

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 8
    .line 9
    const-wide/16 v2, 0xbb8

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    invoke-virtual {v1, v4, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/hiby/music/roon/util/AudioUtils;->mLock:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    :try_start_0
    sget-object v2, Lcom/hiby/music/roon/util/AudioUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 19
    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    const-string v0, "AudioUtils"

    .line 23
    .line 24
    const-string v2, "Warning! AudioTrack NOT Init yet.."

    .line 25
    .line 26
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    mul-int/lit16 p0, p0, 0x3e8

    .line 30
    .line 31
    :try_start_1
    div-int/lit8 p0, p0, 0x4

    .line 32
    .line 33
    const v0, 0xac44

    .line 34
    .line 35
    .line 36
    div-int/2addr p0, v0

    .line 37
    int-to-long v2, p0

    .line 38
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception p0

    .line 45
    :try_start_2
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    sget-object p0, Lcom/hiby/music/roon/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 49
    .line 50
    invoke-virtual {p0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 51
    .line 52
    .line 53
    monitor-exit v1

    .line 54
    const/4 p0, 0x0

    .line 55
    return p0

    .line 56
    :cond_0
    sget-object v3, Lcom/hiby/music/roon/util/AudioUtils;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-virtual {v2, v0, v3, p0}, Landroid/media/AudioTrack;->write([BII)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 67
    sget-object v0, Lcom/hiby/music/roon/util/AudioUtils;->mHandler:Landroid/os/Handler;

    .line 68
    .line 69
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 70
    .line 71
    .line 72
    return p0

    .line 73
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    throw p0
.end method
