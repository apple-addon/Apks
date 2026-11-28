.class public final Lׅ/o0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n0;


# instance fields
.field public A:I

.field public final B:Landroid/media/AudioManager;

.field public X:Landroid/media/AudioTrack;

.field public x:[F

.field public final y:Landroid/media/AudioTimestamp;


# direct methods
.method public constructor <init>(Landroid/media/AudioManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 5
    .line 6
    new-instance p1, Landroid/media/AudioTimestamp;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/media/AudioTimestamp;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/o0;->y:Landroid/media/AudioTimestamp;

    .line 12
    .line 13
    return-void
.end method

.method public static A(F)Z
    .locals 1

    .line 1
    const v0, 0x3f7d70a4    # 0.99f

    .line 2
    .line 3
    .line 4
    cmpl-float v0, p0, v0

    .line 5
    .line 6
    if-gez v0, :cond_2

    .line 7
    .line 8
    sget-boolean v0, Lׅ/p31;->К:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const v0, 0x3f2549a3

    .line 13
    .line 14
    .line 15
    cmpg-float v0, p0, v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-boolean v0, Lׅ/p31;->Х:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const v0, 0x3e809be6

    .line 25
    .line 26
    .line 27
    sub-float/2addr p0, v0

    .line 28
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    const v0, 0x3727c5ac    # 1.0E-5f

    .line 33
    .line 34
    .line 35
    cmpg-float p0, p0, v0

    .line 36
    .line 37
    if-gtz p0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return p0

    .line 42
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 43
    return p0
.end method

.method public static B()F
    .locals 10

    .line 1
    sget v0, Lׅ/y9;->В:I

    .line 2
    .line 3
    const-string v0, "AudioPolicy"

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x3

    .line 15
    const/4 v5, -0x1

    .line 16
    :try_start_0
    invoke-static {}, Lׅ/y9;->В()Landroid/os/IBinder;

    .line 17
    .line 18
    .line 19
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-nez v6, :cond_1

    .line 21
    .line 22
    :cond_0
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 26
    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    :try_start_1
    invoke-interface {v6}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v1, v7}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 37
    .line 38
    .line 39
    sget v7, Lׅ/y9;->В:I

    .line 40
    .line 41
    invoke-interface {v6, v7, v1, v2, v3}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_2

    .line 46
    .line 47
    const-string v6, "getFormatForOutput"

    .line 48
    .line 49
    invoke-static {v2, v6}, Lׅ/tg;->В(Landroid/os/Parcel;Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_0

    .line 54
    .line 55
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v6

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const-string v6, "getOutput call failed"

    .line 63
    .line 64
    invoke-static {v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :goto_1
    :try_start_2
    const-string v7, ""

    .line 69
    .line 70
    invoke-static {v0, v7, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :goto_2
    if-eqz v5, :cond_6

    .line 75
    .line 76
    sget-object v0, Lׅ/w9;->В:Ljava/lang/Class;

    .line 77
    .line 78
    const-string v0, "AudioFlinger"

    .line 79
    .line 80
    const-string v1, "streamVolume:"

    .line 81
    .line 82
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    const/4 v7, 0x0

    .line 91
    :try_start_3
    invoke-static {}, Lׅ/w9;->А()Landroid/os/IBinder;

    .line 92
    .line 93
    .line 94
    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    if-nez v8, :cond_3

    .line 96
    .line 97
    :goto_3
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 101
    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_3
    :try_start_4
    invoke-interface {v8}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-virtual {v2, v9}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 115
    .line 116
    .line 117
    const/16 v4, 0xf

    .line 118
    .line 119
    invoke-interface {v8, v4, v2, v6, v3}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz v3, :cond_5

    .line 124
    .line 125
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 126
    .line 127
    const/16 v4, 0x1f

    .line 128
    .line 129
    if-lt v3, v4, :cond_4

    .line 130
    .line 131
    invoke-virtual {v6}, Landroid/os/Parcel;->readException()V

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :catchall_1
    move-exception v3

    .line 136
    goto :goto_5

    .line 137
    :cond_4
    :goto_4
    invoke-virtual {v6}, Landroid/os/Parcel;->readFloat()F

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    goto :goto_3

    .line 142
    :cond_5
    const-string v3, "streamVolume FAIL"

    .line 143
    .line 144
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 145
    .line 146
    .line 147
    goto :goto_3

    .line 148
    :goto_5
    :try_start_5
    new-instance v4, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    const/4 v3, 0x0

    .line 165
    invoke-static {v0, v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :catchall_2
    move-exception v0

    .line 170
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 174
    .line 175
    .line 176
    throw v0

    .line 177
    :cond_6
    const/high16 v7, -0x40800000    # -1.0f

    .line 178
    .line 179
    :goto_6
    return v7

    .line 180
    :catchall_3
    move-exception v0

    .line 181
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 185
    .line 186
    .line 187
    throw v0
.end method


# virtual methods
.method public final А()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/o0;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lׅ/o0;->A:I

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lׅ/o0;->X:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    const-string v1, "AbsVolDetectorAF"

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lׅ/o0;->X:Landroid/media/AudioTrack;

    .line 22
    .line 23
    return-void
.end method

.method public final х()I
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/o0;->A:I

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
    const/16 v4, 0x1a

    .line 11
    .line 12
    const/16 v5, 0x8

    .line 13
    .line 14
    const/4 v6, 0x3

    .line 15
    const/4 v8, 0x1

    .line 16
    const/4 v9, 0x0

    .line 17
    if-nez v0, :cond_5

    .line 18
    .line 19
    iput v8, v1, Lׅ/o0;->A:I

    .line 20
    .line 21
    :try_start_0
    invoke-static {v6}, Landroid/media/AudioTrack;->getNativeOutputSampleRate(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const v10, 0xbb80

    .line 26
    .line 27
    .line 28
    if-le v0, v10, :cond_1

    .line 29
    .line 30
    const v13, 0xbb80

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v13, v0

    .line 35
    :goto_0
    mul-int/lit8 v0, v13, 0x4

    .line 36
    .line 37
    int-to-float v0, v0

    .line 38
    const v10, 0x3e4ccccd    # 0.2f

    .line 39
    .line 40
    .line 41
    mul-float v0, v0, v10

    .line 42
    .line 43
    int-to-float v10, v3

    .line 44
    mul-float v0, v0, v10

    .line 45
    .line 46
    float-to-double v10, v0

    .line 47
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 48
    .line 49
    .line 50
    move-result-wide v10

    .line 51
    double-to-float v0, v10

    .line 52
    float-to-int v0, v0

    .line 53
    const/16 v14, 0xc

    .line 54
    .line 55
    const/4 v15, 0x4

    .line 56
    invoke-static {v13, v14, v15}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    invoke-static {v0, v10}, Ljava/lang/Math;->max(II)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    div-int/lit8 v10, v0, 0x4

    .line 65
    .line 66
    add-int/2addr v10, v5

    .line 67
    new-array v11, v10, [F

    .line 68
    .line 69
    iput-object v11, v1, Lׅ/o0;->x:[F

    .line 70
    .line 71
    const v12, 0x39d1b717    # 4.0E-4f

    .line 72
    .line 73
    .line 74
    invoke-static {v11, v9, v10, v12}, Ljava/util/Arrays;->fill([FIIF)V

    .line 75
    .line 76
    .line 77
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 78
    .line 79
    const/16 v2, 0x17

    .line 80
    .line 81
    if-lt v12, v2, :cond_3

    .line 82
    .line 83
    new-instance v2, Landroid/media/AudioTrack$Builder;

    .line 84
    .line 85
    new-instance v2, Landroid/media/AudioTrack$Builder;

    .line 86
    .line 87
    invoke-direct {v2}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 88
    .line 89
    .line 90
    new-instance v7, Landroid/media/AudioFormat$Builder;

    .line 91
    .line 92
    invoke-direct {v7}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7, v15}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-virtual {v7, v13}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    invoke-virtual {v7, v14}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-virtual {v7}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-virtual {v2, v7}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    new-instance v7, Landroid/media/AudioAttributes$Builder;

    .line 116
    .line 117
    invoke-direct {v7}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v7, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    invoke-virtual {v7, v8}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    invoke-virtual {v7}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-virtual {v2, v7}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v2, v0}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v0, v8}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-lt v12, v4, :cond_2

    .line 145
    .line 146
    invoke-virtual {v0, v3}, Landroid/media/AudioTrack$Builder;->setPerformanceMode(I)Landroid/media/AudioTrack$Builder;

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    const/4 v11, 0x0

    .line 152
    goto :goto_3

    .line 153
    :cond_2
    :goto_1
    invoke-virtual {v0}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    move-object v2, v11

    .line 158
    move-object v11, v0

    .line 159
    goto :goto_2

    .line 160
    :cond_3
    move-object v2, v11

    .line 161
    new-instance v11, Landroid/media/AudioTrack;

    .line 162
    .line 163
    const/4 v12, 0x3

    .line 164
    const/16 v17, 0x1

    .line 165
    .line 166
    move/from16 v16, v0

    .line 167
    .line 168
    invoke-direct/range {v11 .. v17}, Landroid/media/AudioTrack;-><init>(IIIIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    .line 170
    .line 171
    :goto_2
    :try_start_1
    invoke-virtual {v11}, Landroid/media/AudioTrack;->getAudioSessionId()I

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11, v2, v9, v10, v9}, Landroid/media/AudioTrack;->write([FIII)I

    .line 175
    .line 176
    .line 177
    invoke-virtual {v11}, Landroid/media/AudioTrack;->play()V

    .line 178
    .line 179
    .line 180
    iput-object v11, v1, Lׅ/o0;->X:Landroid/media/AudioTrack;

    .line 181
    .line 182
    iput v8, v1, Lׅ/o0;->A:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :catchall_1
    move-exception v0

    .line 186
    :goto_3
    :try_start_2
    iput v3, v1, Lׅ/o0;->A:I

    .line 187
    .line 188
    const-string v2, "AbsVolDetectorAF"

    .line 189
    .line 190
    const-string v7, ""

    .line 191
    .line 192
    invoke-static {v2, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 193
    .line 194
    .line 195
    iget v0, v1, Lׅ/o0;->A:I

    .line 196
    .line 197
    if-ne v0, v3, :cond_5

    .line 198
    .line 199
    if-eqz v11, :cond_5

    .line 200
    .line 201
    invoke-virtual {v11}, Landroid/media/AudioTrack;->release()V

    .line 202
    .line 203
    .line 204
    goto :goto_4

    .line 205
    :catchall_2
    move-exception v0

    .line 206
    iget v2, v1, Lׅ/o0;->A:I

    .line 207
    .line 208
    if-ne v2, v3, :cond_4

    .line 209
    .line 210
    if-eqz v11, :cond_4

    .line 211
    .line 212
    invoke-virtual {v11}, Landroid/media/AudioTrack;->release()V

    .line 213
    .line 214
    .line 215
    :cond_4
    throw v0

    .line 216
    :cond_5
    :goto_4
    const-string v0, "probeDetectAbsVolImpl FAIL vol="

    .line 217
    .line 218
    iget v2, v1, Lׅ/o0;->A:I

    .line 219
    .line 220
    if-eq v2, v8, :cond_7

    .line 221
    .line 222
    :cond_6
    :goto_5
    const/4 v2, -0x2

    .line 223
    goto/16 :goto_f

    .line 224
    .line 225
    :cond_7
    const/4 v2, -0x1

    .line 226
    :try_start_3
    iget-object v3, v1, Lׅ/o0;->X:Landroid/media/AudioTrack;

    .line 227
    .line 228
    iget-object v7, v1, Lׅ/o0;->x:[F

    .line 229
    .line 230
    if-eqz v3, :cond_6

    .line 231
    .line 232
    if-nez v7, :cond_8

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_8
    iget-object v10, v1, Lׅ/o0;->y:Landroid/media/AudioTimestamp;

    .line 236
    .line 237
    invoke-virtual {v3, v10}, Landroid/media/AudioTrack;->getTimestamp(Landroid/media/AudioTimestamp;)Z

    .line 238
    .line 239
    .line 240
    move-result v10

    .line 241
    if-nez v10, :cond_9

    .line 242
    .line 243
    goto/16 :goto_f

    .line 244
    .line 245
    :cond_9
    array-length v10, v7

    .line 246
    invoke-virtual {v3, v7, v9, v10, v9}, Landroid/media/AudioTrack;->write([FIII)I

    .line 247
    .line 248
    .line 249
    invoke-virtual {v3}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    const/16 v7, 0x10

    .line 254
    .line 255
    if-ge v3, v7, :cond_a

    .line 256
    .line 257
    goto/16 :goto_f

    .line 258
    .line 259
    :cond_a
    iget-object v3, v1, Lׅ/o0;->X:Landroid/media/AudioTrack;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 260
    .line 261
    if-nez v3, :cond_b

    .line 262
    .line 263
    goto/16 :goto_f

    .line 264
    .line 265
    :cond_b
    :try_start_4
    invoke-virtual {v3}, Landroid/media/AudioTrack;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    if-eqz v3, :cond_19

    .line 270
    .line 271
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 272
    .line 273
    .line 274
    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 275
    const/16 v7, 0x1e

    .line 276
    .line 277
    if-eq v3, v5, :cond_c

    .line 278
    .line 279
    const/4 v5, 0x7

    .line 280
    if-eq v3, v5, :cond_c

    .line 281
    .line 282
    if-eq v3, v4, :cond_c

    .line 283
    .line 284
    const/16 v4, 0x1b

    .line 285
    .line 286
    if-eq v3, v4, :cond_c

    .line 287
    .line 288
    if-ne v3, v7, :cond_19

    .line 289
    .line 290
    :cond_c
    :try_start_5
    iget-object v3, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 291
    .line 292
    invoke-virtual {v3, v6}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 293
    .line 294
    .line 295
    move-result v3

    .line 296
    iget-object v4, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 297
    .line 298
    invoke-virtual {v4, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    const/4 v5, 0x0

    .line 303
    if-lez v4, :cond_f

    .line 304
    .line 305
    if-ge v4, v3, :cond_f

    .line 306
    .line 307
    const-class v10, Lׅ/ju;

    .line 308
    .line 309
    monitor-enter v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 310
    :try_start_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 311
    .line 312
    .line 313
    move-result-wide v11

    .line 314
    sput-wide v11, Lׅ/ju;->e:J
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 315
    .line 316
    :try_start_7
    monitor-exit v10

    .line 317
    iget-object v10, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 318
    .line 319
    invoke-virtual {v10, v6, v4, v9}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 320
    .line 321
    .line 322
    const-wide/16 v10, 0x32

    .line 323
    .line 324
    invoke-static {v10, v11}, Landroid/os/SystemClock;->sleep(J)V

    .line 325
    .line 326
    .line 327
    iget-object v10, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 328
    .line 329
    invoke-virtual {v10, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 330
    .line 331
    .line 332
    move-result v10

    .line 333
    invoke-static {}, Lׅ/o0;->B()F

    .line 334
    .line 335
    .line 336
    move-result v11

    .line 337
    cmpg-float v12, v11, v5

    .line 338
    .line 339
    if-gtz v12, :cond_d

    .line 340
    .line 341
    const/4 v12, 0x1

    .line 342
    goto :goto_6

    .line 343
    :cond_d
    const/4 v12, 0x0

    .line 344
    :goto_6
    if-nez v12, :cond_f

    .line 345
    .line 346
    if-ne v10, v4, :cond_f

    .line 347
    .line 348
    invoke-static {v11}, Lׅ/o0;->A(F)Z

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_e

    .line 353
    .line 354
    const/4 v2, 0x1

    .line 355
    goto/16 :goto_f

    .line 356
    .line 357
    :cond_e
    const/4 v2, 0x0

    .line 358
    goto/16 :goto_f

    .line 359
    .line 360
    :catchall_3
    move-exception v0

    .line 361
    goto/16 :goto_e

    .line 362
    .line 363
    :catchall_4
    move-exception v0

    .line 364
    monitor-exit v10

    .line 365
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 366
    :cond_f
    const/4 v10, 0x4

    .line 367
    if-ge v4, v10, :cond_10

    .line 368
    .line 369
    const/4 v11, 0x4

    .line 370
    goto :goto_7

    .line 371
    :cond_10
    if-ne v4, v3, :cond_11

    .line 372
    .line 373
    add-int/lit8 v11, v3, -0x2

    .line 374
    .line 375
    goto :goto_7

    .line 376
    :cond_11
    move v11, v4

    .line 377
    :goto_7
    :try_start_8
    invoke-static {}, Lׅ/s21;->a0()V

    .line 378
    .line 379
    .line 380
    iget-object v12, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 381
    .line 382
    invoke-virtual {v12, v6, v11, v9}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 383
    .line 384
    .line 385
    if-eq v11, v4, :cond_12

    .line 386
    .line 387
    int-to-long v12, v7

    .line 388
    invoke-static {v12, v13}, Landroid/os/SystemClock;->sleep(J)V

    .line 389
    .line 390
    .line 391
    goto :goto_8

    .line 392
    :catchall_5
    move-exception v0

    .line 393
    goto/16 :goto_d

    .line 394
    .line 395
    :cond_12
    :goto_8
    invoke-static {}, Lׅ/o0;->B()F

    .line 396
    .line 397
    .line 398
    move-result v12

    .line 399
    cmpg-float v13, v12, v5

    .line 400
    .line 401
    if-gtz v13, :cond_13

    .line 402
    .line 403
    const/4 v13, 0x1

    .line 404
    goto :goto_9

    .line 405
    :cond_13
    const/4 v13, 0x0

    .line 406
    :goto_9
    if-eqz v13, :cond_14

    .line 407
    .line 408
    const-string v3, "AbsVolDetectorAF"

    .line 409
    .line 410
    new-instance v5, Ljava/lang/StringBuilder;

    .line 411
    .line 412
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    const/4 v5, 0x0

    .line 423
    invoke-static {v3, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 424
    .line 425
    .line 426
    :try_start_9
    invoke-static {}, Lׅ/s21;->a0()V

    .line 427
    .line 428
    .line 429
    goto :goto_c

    .line 430
    :goto_a
    invoke-virtual {v0, v6, v4, v9}, Landroid/media/AudioManager;->setStreamVolume(III)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 431
    .line 432
    .line 433
    goto :goto_f

    .line 434
    :cond_14
    :try_start_a
    iget-object v0, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 435
    .line 436
    invoke-virtual {v0, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    add-int/2addr v11, v8

    .line 441
    invoke-static {}, Lׅ/s21;->a0()V

    .line 442
    .line 443
    .line 444
    iget-object v12, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 445
    .line 446
    invoke-virtual {v12, v6, v11, v9}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 447
    .line 448
    .line 449
    if-eq v11, v0, :cond_15

    .line 450
    .line 451
    int-to-long v11, v7

    .line 452
    invoke-static {v11, v12}, Landroid/os/SystemClock;->sleep(J)V

    .line 453
    .line 454
    .line 455
    :cond_15
    invoke-static {}, Lׅ/o0;->B()F

    .line 456
    .line 457
    .line 458
    move-result v7

    .line 459
    cmpg-float v5, v7, v5

    .line 460
    .line 461
    if-gtz v5, :cond_16

    .line 462
    .line 463
    const/4 v5, 0x1

    .line 464
    goto :goto_b

    .line 465
    :cond_16
    const/4 v5, 0x0

    .line 466
    :goto_b
    if-eqz v5, :cond_17

    .line 467
    .line 468
    const-string v0, "AbsVolDetectorAF"

    .line 469
    .line 470
    const-string v3, "detectAbsVol FAIL"

    .line 471
    .line 472
    const/4 v5, 0x0

    .line 473
    invoke-static {v0, v3, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 474
    .line 475
    .line 476
    :try_start_b
    invoke-static {}, Lׅ/s21;->a0()V

    .line 477
    .line 478
    .line 479
    :goto_c
    iget-object v0, v1, Lׅ/o0;->B:Landroid/media/AudioManager;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 480
    .line 481
    goto :goto_a

    .line 482
    :cond_17
    :try_start_c
    iget-object v5, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 483
    .line 484
    invoke-virtual {v5, v6}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 485
    .line 486
    .line 487
    move-result v5

    .line 488
    if-lt v0, v10, :cond_18

    .line 489
    .line 490
    if-ge v0, v3, :cond_18

    .line 491
    .line 492
    add-int/2addr v0, v8

    .line 493
    if-ne v0, v5, :cond_18

    .line 494
    .line 495
    invoke-static {v7}, Lׅ/o0;->A(F)Z

    .line 496
    .line 497
    .line 498
    move-result v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 499
    :try_start_d
    invoke-static {}, Lׅ/s21;->a0()V

    .line 500
    .line 501
    .line 502
    iget-object v3, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 503
    .line 504
    invoke-virtual {v3, v6, v4, v9}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 505
    .line 506
    .line 507
    move v2, v0

    .line 508
    goto :goto_f

    .line 509
    :cond_18
    invoke-static {}, Lׅ/s21;->a0()V

    .line 510
    .line 511
    .line 512
    goto :goto_c

    .line 513
    :goto_d
    invoke-static {}, Lׅ/s21;->a0()V

    .line 514
    .line 515
    .line 516
    iget-object v3, v1, Lׅ/o0;->B:Landroid/media/AudioManager;

    .line 517
    .line 518
    invoke-virtual {v3, v6, v4, v9}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 519
    .line 520
    .line 521
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 522
    :goto_e
    const-string v3, "AbsVolDetectorAF"

    .line 523
    .line 524
    const-string v4, ""

    .line 525
    .line 526
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 527
    .line 528
    .line 529
    :catchall_6
    :cond_19
    :goto_f
    return v2
.end method
