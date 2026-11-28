.class public final Lׅ/q0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n0;


# static fields
.field public static p:Ljava/util/UUID;

.field public static О:Ljava/util/UUID;

.field public static final р:Z


# instance fields
.field public final A:[S

.field public B:I

.field public H:[B

.field public K:Landroid/media/audiofx/AudioEffect;

.field public P:I

.field public final X:Landroid/media/AudioManager;

.field public x:Ljava/lang/reflect/Constructor;

.field public y:Landroid/media/AudioTrack;

.field public final Р:Landroid/media/AudioTimestamp;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-boolean v0, Lׅ/p31;->Х:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    sput-boolean v0, Lׅ/q0;->р:Z

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/media/AudioManager;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [S

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/q0;->A:[S

    .line 8
    .line 9
    new-instance v0, Landroid/media/AudioTimestamp;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/media/AudioTimestamp;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/q0;->Р:Landroid/media/AudioTimestamp;

    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    iput v0, p0, Lׅ/q0;->P:I

    .line 18
    .line 19
    iput-object p1, p0, Lׅ/q0;->X:Landroid/media/AudioManager;

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    sget-boolean v0, Lׅ/q0;->р:Z

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iput p1, p0, Lׅ/q0;->P:I

    .line 31
    .line 32
    :cond_0
    return-void
.end method


# virtual methods
.method public final B(I)Landroid/media/audiofx/AudioEffect;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lׅ/q0;->p:Ljava/util/UUID;

    .line 7
    .line 8
    sget-object v3, Lׅ/q0;->О:Ljava/util/UUID;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    :cond_0
    const-string v2, "119341a0-8469-11df-81f9-0002a5d5c51b"

    .line 15
    .line 16
    invoke-static {v2}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sput-object v2, Lׅ/q0;->p:Ljava/util/UUID;

    .line 21
    .line 22
    const-string v3, "09e8ede0-ddde-11db-b4f6-0002a5d5c51b"

    .line 23
    .line 24
    invoke-static {v3}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    sput-object v3, Lׅ/q0;->О:Ljava/util/UUID;

    .line 29
    .line 30
    :cond_1
    iget-object v4, p0, Lׅ/q0;->x:Ljava/lang/reflect/Constructor;

    .line 31
    .line 32
    const/4 v5, 0x3

    .line 33
    const/4 v6, 0x2

    .line 34
    const/4 v7, 0x1

    .line 35
    const/4 v8, 0x4

    .line 36
    if-nez v4, :cond_2

    .line 37
    .line 38
    :try_start_0
    const-class v9, Landroid/media/audiofx/AudioEffect;

    .line 39
    .line 40
    new-array v10, v8, [Ljava/lang/Class;

    .line 41
    .line 42
    const-class v11, Ljava/util/UUID;

    .line 43
    .line 44
    aput-object v11, v10, v0

    .line 45
    .line 46
    aput-object v11, v10, v7

    .line 47
    .line 48
    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 49
    .line 50
    aput-object v11, v10, v6

    .line 51
    .line 52
    aput-object v11, v10, v5

    .line 53
    .line 54
    invoke-virtual {v9, v10}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    iput-object v9, p0, Lׅ/q0;->x:Ljava/lang/reflect/Constructor;

    .line 59
    .line 60
    move-object v4, v9

    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v9

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    new-array v10, v8, [Ljava/lang/Object;

    .line 69
    .line 70
    aput-object v3, v10, v0

    .line 71
    .line 72
    aput-object v2, v10, v7

    .line 73
    .line 74
    aput-object v1, v10, v6

    .line 75
    .line 76
    aput-object v9, v10, v5

    .line 77
    .line 78
    invoke-virtual {v4, v10}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    check-cast v9, Landroid/media/audiofx/AudioEffect;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    return-object v9

    .line 85
    :goto_1
    const-string v10, "AbsVolDetectorViaVolume"

    .line 86
    .line 87
    const-string v11, ""

    .line 88
    .line 89
    invoke-static {v10, v11, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 90
    .line 91
    .line 92
    if-eqz v4, :cond_3

    .line 93
    .line 94
    :try_start_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    new-array v8, v8, [Ljava/lang/Object;

    .line 99
    .line 100
    aput-object v3, v8, v0

    .line 101
    .line 102
    aput-object v2, v8, v7

    .line 103
    .line 104
    aput-object v1, v8, v6

    .line 105
    .line 106
    aput-object p1, v8, v5

    .line 107
    .line 108
    invoke-virtual {v4, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Landroid/media/audiofx/AudioEffect;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 113
    .line 114
    return-object p1

    .line 115
    :catchall_1
    move-exception p1

    .line 116
    invoke-static {v10, v11, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 117
    .line 118
    .line 119
    :cond_3
    const/4 p1, 0x0

    .line 120
    return-object p1
.end method

.method public final А()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/q0;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/q0;->y:Landroid/media/AudioTrack;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    const-string v3, "AbsVolDetectorViaVolume"

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    .line 18
    :goto_0
    iput-object v1, p0, Lׅ/q0;->y:Landroid/media/AudioTrack;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lׅ/q0;->K:Landroid/media/audiofx/AudioEffect;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    :try_start_1
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :catchall_1
    move-exception v0

    .line 29
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 30
    .line 31
    .line 32
    :goto_1
    iput-object v1, p0, Lׅ/q0;->K:Landroid/media/audiofx/AudioEffect;

    .line 33
    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    iput v0, p0, Lׅ/q0;->B:I

    .line 36
    .line 37
    const/4 v0, -0x1

    .line 38
    iput v0, p0, Lׅ/q0;->P:I

    .line 39
    .line 40
    return-void
.end method

.method public final х()I
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/q0;->B:I

    .line 4
    .line 5
    const/4 v2, -0x2

    .line 6
    const/4 v3, 0x2

    .line 7
    if-ne v0, v3, :cond_0

    .line 8
    .line 9
    return v2

    .line 10
    :cond_0
    const-string v4, ""

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x3

    .line 14
    const/4 v8, 0x1

    .line 15
    const/4 v9, 0x4

    .line 16
    const-string v10, "AbsVolDetectorViaVolume"

    .line 17
    .line 18
    if-nez v0, :cond_9

    .line 19
    .line 20
    :try_start_0
    invoke-static {v6}, Landroid/media/AudioTrack;->getNativeOutputSampleRate(I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const v11, 0xbb80

    .line 25
    .line 26
    .line 27
    if-le v0, v11, :cond_1

    .line 28
    .line 29
    const v14, 0xbb80

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v14, v0

    .line 34
    :goto_0
    mul-int/lit8 v0, v14, 0x4

    .line 35
    .line 36
    int-to-float v0, v0

    .line 37
    const v11, 0x3dcccccd    # 0.1f

    .line 38
    .line 39
    .line 40
    mul-float v0, v0, v11

    .line 41
    .line 42
    float-to-double v11, v0

    .line 43
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 44
    .line 45
    .line 46
    move-result-wide v11

    .line 47
    double-to-int v0, v11

    .line 48
    invoke-static {v14, v9, v3}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    invoke-static {v0, v11}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    new-array v11, v0, [B

    .line 57
    .line 58
    iput-object v11, v1, Lׅ/q0;->H:[B

    .line 59
    .line 60
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    const/16 v13, 0x17

    .line 63
    .line 64
    if-lt v12, v13, :cond_3

    .line 65
    .line 66
    new-instance v13, Landroid/media/AudioTrack$Builder;

    .line 67
    .line 68
    invoke-direct {v13}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 69
    .line 70
    .line 71
    new-instance v15, Landroid/media/AudioFormat$Builder;

    .line 72
    .line 73
    invoke-direct {v15}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v15, v3}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object v15

    .line 80
    invoke-virtual {v15, v14}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v14

    .line 84
    invoke-virtual {v14, v9}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v14

    .line 88
    invoke-virtual {v14}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 89
    .line 90
    .line 91
    move-result-object v14

    .line 92
    invoke-virtual {v13, v14}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v13

    .line 96
    new-instance v14, Landroid/media/AudioAttributes$Builder;

    .line 97
    .line 98
    invoke-direct {v14}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v14, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v14

    .line 105
    invoke-virtual {v14, v8}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v14

    .line 109
    invoke-virtual {v14}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    invoke-virtual {v13, v14}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object v13

    .line 117
    invoke-virtual {v13, v0}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v13

    .line 121
    invoke-virtual {v13, v8}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    const/16 v14, 0x1a

    .line 126
    .line 127
    if-lt v12, v14, :cond_2

    .line 128
    .line 129
    invoke-virtual {v13, v3}, Landroid/media/AudioTrack$Builder;->setPerformanceMode(I)Landroid/media/AudioTrack$Builder;

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :catchall_0
    move-exception v0

    .line 134
    const/4 v12, 0x0

    .line 135
    :goto_1
    const/4 v13, 0x0

    .line 136
    goto :goto_4

    .line 137
    :cond_2
    :goto_2
    invoke-virtual {v13}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 138
    .line 139
    .line 140
    move-result-object v12

    .line 141
    goto :goto_3

    .line 142
    :cond_3
    new-instance v12, Landroid/media/AudioTrack;

    .line 143
    .line 144
    const/16 v16, 0x2

    .line 145
    .line 146
    const/16 v18, 0x1

    .line 147
    .line 148
    const/4 v13, 0x3

    .line 149
    const/4 v15, 0x4

    .line 150
    move/from16 v17, v0

    .line 151
    .line 152
    invoke-direct/range {v12 .. v18}, Landroid/media/AudioTrack;-><init>(IIIIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    .line 154
    .line 155
    :goto_3
    :try_start_1
    invoke-virtual {v12}, Landroid/media/AudioTrack;->getAudioSessionId()I

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    invoke-virtual {v1, v13}, Lׅ/q0;->B(I)Landroid/media/audiofx/AudioEffect;

    .line 160
    .line 161
    .line 162
    move-result-object v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 163
    if-nez v13, :cond_4

    .line 164
    .line 165
    :try_start_2
    const-string v0, "ensureInited !fx"

    .line 166
    .line 167
    new-instance v11, Ljava/lang/Exception;

    .line 168
    .line 169
    invoke-direct {v11}, Ljava/lang/Exception;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-static {v10, v0, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 173
    .line 174
    .line 175
    iput v3, v1, Lׅ/q0;->B:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 176
    .line 177
    if-eqz v13, :cond_6

    .line 178
    .line 179
    invoke-virtual {v13}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 180
    .line 181
    .line 182
    goto :goto_5

    .line 183
    :catchall_1
    move-exception v0

    .line 184
    goto :goto_4

    .line 185
    :cond_4
    :try_start_3
    invoke-virtual {v12, v11, v5, v0}, Landroid/media/AudioTrack;->write([BII)I

    .line 186
    .line 187
    .line 188
    invoke-virtual {v12}, Landroid/media/AudioTrack;->play()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v13, v8}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    .line 192
    .line 193
    .line 194
    iput-object v12, v1, Lׅ/q0;->y:Landroid/media/AudioTrack;

    .line 195
    .line 196
    iput-object v13, v1, Lׅ/q0;->K:Landroid/media/audiofx/AudioEffect;

    .line 197
    .line 198
    iput v8, v1, Lׅ/q0;->B:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :catchall_2
    move-exception v0

    .line 202
    goto :goto_1

    .line 203
    :goto_4
    :try_start_4
    iput v3, v1, Lׅ/q0;->B:I

    .line 204
    .line 205
    invoke-static {v10, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 206
    .line 207
    .line 208
    iget v0, v1, Lׅ/q0;->B:I

    .line 209
    .line 210
    if-ne v0, v3, :cond_9

    .line 211
    .line 212
    if-eqz v13, :cond_5

    .line 213
    .line 214
    invoke-virtual {v13}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 215
    .line 216
    .line 217
    :cond_5
    if-eqz v12, :cond_9

    .line 218
    .line 219
    :cond_6
    :goto_5
    invoke-virtual {v12}, Landroid/media/AudioTrack;->release()V

    .line 220
    .line 221
    .line 222
    goto :goto_6

    .line 223
    :catchall_3
    move-exception v0

    .line 224
    iget v2, v1, Lׅ/q0;->B:I

    .line 225
    .line 226
    if-ne v2, v3, :cond_8

    .line 227
    .line 228
    if-eqz v13, :cond_7

    .line 229
    .line 230
    invoke-virtual {v13}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 231
    .line 232
    .line 233
    :cond_7
    if-eqz v12, :cond_8

    .line 234
    .line 235
    invoke-virtual {v12}, Landroid/media/AudioTrack;->release()V

    .line 236
    .line 237
    .line 238
    :cond_8
    throw v0

    .line 239
    :cond_9
    :goto_6
    sget-boolean v3, Lׅ/q0;->р:Z

    .line 240
    .line 241
    iget-object v11, v1, Lׅ/q0;->X:Landroid/media/AudioManager;

    .line 242
    .line 243
    const-string v0, "detectAbsVol !res="

    .line 244
    .line 245
    iget v12, v1, Lׅ/q0;->B:I

    .line 246
    .line 247
    if-eq v12, v8, :cond_a

    .line 248
    .line 249
    goto/16 :goto_13

    .line 250
    .line 251
    :cond_a
    :try_start_5
    iget-object v13, v1, Lׅ/q0;->y:Landroid/media/AudioTrack;

    .line 252
    .line 253
    iget-object v14, v1, Lׅ/q0;->K:Landroid/media/audiofx/AudioEffect;

    .line 254
    .line 255
    iget-object v15, v1, Lׅ/q0;->H:[B

    .line 256
    .line 257
    if-eqz v13, :cond_2c

    .line 258
    .line 259
    if-eqz v14, :cond_2c

    .line 260
    .line 261
    if-eqz v15, :cond_2c

    .line 262
    .line 263
    iget-object v2, v1, Lׅ/q0;->Р:Landroid/media/AudioTimestamp;

    .line 264
    .line 265
    invoke-virtual {v13, v2}, Landroid/media/AudioTrack;->getTimestamp(Landroid/media/AudioTimestamp;)Z

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    if-nez v2, :cond_c

    .line 270
    .line 271
    :cond_b
    :goto_7
    const/4 v2, -0x1

    .line 272
    goto/16 :goto_13

    .line 273
    .line 274
    :cond_c
    array-length v2, v15

    .line 275
    invoke-virtual {v13, v15, v5, v2}, Landroid/media/AudioTrack;->write([BII)I

    .line 276
    .line 277
    .line 278
    invoke-virtual {v13}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    const/16 v13, 0x10

    .line 283
    .line 284
    if-ge v2, v13, :cond_d

    .line 285
    .line 286
    goto :goto_7

    .line 287
    :cond_d
    invoke-virtual {v11, v6}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    invoke-virtual {v11, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 292
    .line 293
    .line 294
    move-result v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 295
    iget-object v15, v1, Lׅ/q0;->A:[S

    .line 296
    .line 297
    if-lez v13, :cond_14

    .line 298
    .line 299
    if-ge v13, v2, :cond_14

    .line 300
    .line 301
    :try_start_6
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 302
    .line 303
    const/16 v7, 0x1c

    .line 304
    .line 305
    if-lt v12, v7, :cond_14

    .line 306
    .line 307
    invoke-static {}, Lׅ/s21;->a0()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v11, v6, v13, v5}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 311
    .line 312
    .line 313
    const/16 v9, 0x8

    .line 314
    .line 315
    invoke-virtual {v11, v6, v13, v9}, Landroid/media/AudioManager;->getStreamVolumeDb(III)F

    .line 316
    .line 317
    .line 318
    move-result v9

    .line 319
    const/16 v19, 0x0

    .line 320
    .line 321
    cmpl-float v20, v9, v19

    .line 322
    .line 323
    if-lez v20, :cond_f

    .line 324
    .line 325
    const v20, 0x358637bd    # 1.0E-6f

    .line 326
    .line 327
    .line 328
    cmpg-float v20, v9, v20

    .line 329
    .line 330
    if-gez v20, :cond_e

    .line 331
    .line 332
    const/high16 v9, -0x3d400000    # -96.0f

    .line 333
    .line 334
    goto :goto_8

    .line 335
    :cond_e
    float-to-double v8, v9

    .line 336
    invoke-static {v8, v9}, Ljava/lang/Math;->log10(D)D

    .line 337
    .line 338
    .line 339
    move-result-wide v8

    .line 340
    const-wide/high16 v21, 0x4034000000000000L    # 20.0

    .line 341
    .line 342
    mul-double v8, v8, v21

    .line 343
    .line 344
    double-to-float v8, v8

    .line 345
    move v9, v8

    .line 346
    goto :goto_8

    .line 347
    :catchall_4
    move-exception v0

    .line 348
    goto/16 :goto_12

    .line 349
    .line 350
    :cond_f
    :goto_8
    sget-boolean v8, Lׅ/p31;->у:Z

    .line 351
    .line 352
    if-eqz v8, :cond_10

    .line 353
    .line 354
    if-lt v12, v7, :cond_10

    .line 355
    .line 356
    const/4 v7, 0x1

    .line 357
    goto :goto_9

    .line 358
    :cond_10
    const/4 v7, 0x0

    .line 359
    :goto_9
    const-wide/16 v21, 0x32

    .line 360
    .line 361
    invoke-static/range {v21 .. v22}, Landroid/os/SystemClock;->sleep(J)V

    .line 362
    .line 363
    .line 364
    invoke-static {v14, v5, v15}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_AudioEffect_getParameter(Landroid/media/audiofx/AudioEffect;I[S)I

    .line 365
    .line 366
    .line 367
    move-result v8

    .line 368
    invoke-virtual {v11, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 369
    .line 370
    .line 371
    move-result v12

    .line 372
    const/4 v5, 0x1

    .line 373
    const/16 v21, 0x0

    .line 374
    .line 375
    if-ne v8, v5, :cond_13

    .line 376
    .line 377
    if-ne v12, v13, :cond_13

    .line 378
    .line 379
    aget-short v0, v15, v21
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 380
    .line 381
    int-to-float v0, v0

    .line 382
    const/high16 v2, 0x42c80000    # 100.0f

    .line 383
    .line 384
    div-float/2addr v0, v2

    .line 385
    if-eqz v7, :cond_12

    .line 386
    .line 387
    cmpl-float v0, v0, v19

    .line 388
    .line 389
    if-nez v0, :cond_11

    .line 390
    .line 391
    :goto_a
    const/4 v2, 0x1

    .line 392
    goto/16 :goto_13

    .line 393
    .line 394
    :cond_11
    const/4 v2, 0x0

    .line 395
    goto/16 :goto_13

    .line 396
    .line 397
    :cond_12
    const v2, 0x3f59999a    # 0.85f

    .line 398
    .line 399
    .line 400
    add-float/2addr v9, v2

    .line 401
    cmpl-float v0, v0, v9

    .line 402
    .line 403
    if-lez v0, :cond_11

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_13
    :goto_b
    const/4 v5, 0x4

    .line 407
    goto :goto_c

    .line 408
    :cond_14
    const/16 v21, 0x0

    .line 409
    .line 410
    goto :goto_b

    .line 411
    :goto_c
    if-ge v13, v5, :cond_15

    .line 412
    .line 413
    const/4 v5, 0x4

    .line 414
    goto :goto_d

    .line 415
    :cond_15
    if-ne v13, v2, :cond_16

    .line 416
    .line 417
    add-int/lit8 v5, v2, -0x2

    .line 418
    .line 419
    goto :goto_d

    .line 420
    :cond_16
    move v5, v13

    .line 421
    :goto_d
    :try_start_7
    invoke-static {}, Lׅ/s21;->a0()V

    .line 422
    .line 423
    .line 424
    const/4 v7, 0x0

    .line 425
    invoke-virtual {v11, v6, v5, v7}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 426
    .line 427
    .line 428
    const-wide/16 v8, 0x1e

    .line 429
    .line 430
    if-eq v5, v13, :cond_17

    .line 431
    .line 432
    invoke-static {v8, v9}, Landroid/os/SystemClock;->sleep(J)V

    .line 433
    .line 434
    .line 435
    goto :goto_e

    .line 436
    :catchall_5
    move-exception v0

    .line 437
    goto/16 :goto_11

    .line 438
    .line 439
    :cond_17
    :goto_e
    invoke-static {v14, v7, v15}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_AudioEffect_getParameter(Landroid/media/audiofx/AudioEffect;I[S)I

    .line 440
    .line 441
    .line 442
    move-result v12

    .line 443
    const/4 v7, 0x1

    .line 444
    if-eq v12, v7, :cond_1b

    .line 445
    .line 446
    new-instance v2, Ljava/lang/StringBuilder;

    .line 447
    .line 448
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    const/4 v2, 0x0

    .line 459
    invoke-static {v10, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 460
    .line 461
    .line 462
    :try_start_8
    invoke-static {}, Lׅ/s21;->a0()V

    .line 463
    .line 464
    .line 465
    if-nez v3, :cond_18

    .line 466
    .line 467
    if-ne v5, v13, :cond_19

    .line 468
    .line 469
    :cond_18
    if-eqz v3, :cond_b

    .line 470
    .line 471
    iget v0, v1, Lׅ/q0;->P:I

    .line 472
    .line 473
    if-ltz v0, :cond_b

    .line 474
    .line 475
    :cond_19
    if-eqz v3, :cond_1a

    .line 476
    .line 477
    iget v13, v1, Lׅ/q0;->P:I

    .line 478
    .line 479
    :cond_1a
    const/4 v7, 0x0

    .line 480
    :goto_f
    invoke-virtual {v11, v6, v13, v7}, Landroid/media/AudioManager;->setStreamVolume(III)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 481
    .line 482
    .line 483
    goto/16 :goto_7

    .line 484
    .line 485
    :cond_1b
    const/4 v7, 0x0

    .line 486
    :try_start_9
    aget-short v0, v15, v7

    .line 487
    .line 488
    invoke-virtual {v11, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 489
    .line 490
    .line 491
    move-result v12

    .line 492
    add-int/lit8 v5, v5, 0x1

    .line 493
    .line 494
    invoke-static {}, Lׅ/s21;->a0()V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v11, v6, v5, v7}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 498
    .line 499
    .line 500
    invoke-static {v8, v9}, Landroid/os/SystemClock;->sleep(J)V

    .line 501
    .line 502
    .line 503
    invoke-static {v14, v7, v15}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_AudioEffect_getParameter(Landroid/media/audiofx/AudioEffect;I[S)I

    .line 504
    .line 505
    .line 506
    move-result v8

    .line 507
    const/4 v7, 0x1

    .line 508
    if-eq v8, v7, :cond_1f

    .line 509
    .line 510
    const-string v0, "detectAbsVol !res"

    .line 511
    .line 512
    const/4 v2, 0x0

    .line 513
    invoke-static {v10, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 514
    .line 515
    .line 516
    :try_start_a
    invoke-static {}, Lׅ/s21;->a0()V

    .line 517
    .line 518
    .line 519
    if-nez v3, :cond_1c

    .line 520
    .line 521
    if-ne v5, v13, :cond_1d

    .line 522
    .line 523
    :cond_1c
    if-eqz v3, :cond_b

    .line 524
    .line 525
    iget v0, v1, Lׅ/q0;->P:I

    .line 526
    .line 527
    if-ltz v0, :cond_b

    .line 528
    .line 529
    :cond_1d
    if-eqz v3, :cond_1e

    .line 530
    .line 531
    iget v13, v1, Lׅ/q0;->P:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 532
    .line 533
    :cond_1e
    const/4 v7, 0x0

    .line 534
    goto :goto_f

    .line 535
    :cond_1f
    const/16 v21, 0x0

    .line 536
    .line 537
    :try_start_b
    aget-short v7, v15, v21

    .line 538
    .line 539
    invoke-virtual {v11, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 540
    .line 541
    .line 542
    move-result v7
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 543
    const/4 v8, 0x4

    .line 544
    if-lt v12, v8, :cond_24

    .line 545
    .line 546
    if-ge v12, v2, :cond_24

    .line 547
    .line 548
    const/16 v20, 0x1

    .line 549
    .line 550
    add-int/lit8 v12, v12, 0x1

    .line 551
    .line 552
    if-ne v12, v7, :cond_24

    .line 553
    .line 554
    const/16 v2, -0xc8

    .line 555
    .line 556
    if-lt v0, v2, :cond_20

    .line 557
    .line 558
    const/4 v2, 0x1

    .line 559
    goto :goto_10

    .line 560
    :cond_20
    const/4 v2, 0x0

    .line 561
    :goto_10
    :try_start_c
    invoke-static {}, Lׅ/s21;->a0()V

    .line 562
    .line 563
    .line 564
    if-nez v3, :cond_21

    .line 565
    .line 566
    if-ne v5, v13, :cond_22

    .line 567
    .line 568
    :cond_21
    if-eqz v3, :cond_2c

    .line 569
    .line 570
    iget v0, v1, Lׅ/q0;->P:I

    .line 571
    .line 572
    if-ltz v0, :cond_2c

    .line 573
    .line 574
    :cond_22
    if-eqz v3, :cond_23

    .line 575
    .line 576
    iget v13, v1, Lׅ/q0;->P:I

    .line 577
    .line 578
    :cond_23
    const/4 v7, 0x0

    .line 579
    invoke-virtual {v11, v6, v13, v7}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 580
    .line 581
    .line 582
    goto :goto_13

    .line 583
    :cond_24
    invoke-static {}, Lׅ/s21;->a0()V

    .line 584
    .line 585
    .line 586
    if-nez v3, :cond_25

    .line 587
    .line 588
    if-ne v5, v13, :cond_26

    .line 589
    .line 590
    :cond_25
    if-eqz v3, :cond_b

    .line 591
    .line 592
    iget v0, v1, Lׅ/q0;->P:I

    .line 593
    .line 594
    if-ltz v0, :cond_b

    .line 595
    .line 596
    :cond_26
    if-eqz v3, :cond_27

    .line 597
    .line 598
    iget v13, v1, Lׅ/q0;->P:I

    .line 599
    .line 600
    :cond_27
    const/4 v7, 0x0

    .line 601
    goto :goto_f

    .line 602
    :goto_11
    invoke-static {}, Lׅ/s21;->a0()V

    .line 603
    .line 604
    .line 605
    if-nez v3, :cond_28

    .line 606
    .line 607
    if-ne v5, v13, :cond_29

    .line 608
    .line 609
    :cond_28
    if-eqz v3, :cond_2b

    .line 610
    .line 611
    iget v2, v1, Lׅ/q0;->P:I

    .line 612
    .line 613
    if-ltz v2, :cond_2b

    .line 614
    .line 615
    :cond_29
    if-eqz v3, :cond_2a

    .line 616
    .line 617
    iget v13, v1, Lׅ/q0;->P:I

    .line 618
    .line 619
    :cond_2a
    const/4 v7, 0x0

    .line 620
    invoke-virtual {v11, v6, v13, v7}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 621
    .line 622
    .line 623
    :cond_2b
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 624
    :goto_12
    invoke-static {v10, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 625
    .line 626
    .line 627
    goto/16 :goto_7

    .line 628
    .line 629
    :cond_2c
    :goto_13
    return v2
.end method
