.class public final Lׅ/p11;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static р:Ljava/lang/reflect/Field;


# instance fields
.field public final A:Lׅ/k21;

.field public final B:Lׅ/h11;

.field public H:Z

.field public K:Lׅ/q11;

.field public P:I

.field public X:Lׅ/ft0;

.field public x:Landroid/media/session/MediaController;

.field public y:Lׅ/r11;

.field public final А:Lׅ/y01;

.field public final В:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public К:Lcom/auris/audioplayer/plugin/tempo/TempoPluginService;

.field public Н:Landroid/media/session/MediaSession$Token;

.field public Р:Z

.field public Х:Landroid/support/v4/media/session/PlaybackStateCompat;

.field public у:I

.field public х:Landroid/support/v4/media/session/х;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/h11;Lׅ/y01;Lׅ/k21;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/p11;->B:Lׅ/h11;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/p11;->А:Lׅ/y01;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/p11;->A:Lׅ/k21;

    .line 11
    .line 12
    const/4 p1, -0x1

    .line 13
    iput p1, p0, Lׅ/p11;->у:I

    .line 14
    .line 15
    return-void
.end method

.method public static х(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 14
    return p0
.end method


# virtual methods
.method public final A()F
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/p11;->К:Lcom/auris/audioplayer/plugin/tempo/TempoPluginService;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 8
    .line 9
    const-string v1, "com.auris.audioplayer/plugin.tempo"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/ah0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auris/audioplayer/plugin/tempo/TempoPluginService;

    .line 16
    .line 17
    iput-object v0, p0, Lׅ/p11;->К:Lcom/auris/audioplayer/plugin/tempo/TempoPluginService;

    .line 18
    .line 19
    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-boolean v2, v0, Lcom/auris/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    aget v0, v0, v2

    .line 31
    .line 32
    const/high16 v2, 0x3f000000    # 0.5f

    .line 33
    .line 34
    cmpl-float v3, v0, v2

    .line 35
    .line 36
    if-ltz v3, :cond_1

    .line 37
    .line 38
    sub-float/2addr v0, v2

    .line 39
    const/high16 v2, 0x40000000    # 2.0f

    .line 40
    .line 41
    mul-float v0, v0, v2

    .line 42
    .line 43
    mul-float v0, v0, v2

    .line 44
    .line 45
    add-float/2addr v0, v1

    .line 46
    return v0

    .line 47
    :cond_1
    add-float/2addr v0, v2

    .line 48
    return v0

    .line 49
    :cond_2
    return v1
.end method

.method public final B(Lׅ/z22;Z)Landroid/support/v4/media/session/х;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/p11;->х:Landroid/support/v4/media/session/х;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    invoke-virtual {p1}, Lׅ/z22;->р()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iget-boolean v3, p0, Lׅ/p11;->H:Z

    .line 11
    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lׅ/z22;->о()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-boolean v3, p0, Lׅ/p11;->Р:Z

    .line 19
    .line 20
    if-eq v2, v3, :cond_2

    .line 21
    .line 22
    :cond_0
    sget-object v2, Lׅ/b40;->k2:Lׅ/av1;

    .line 23
    .line 24
    iget v2, v2, Lׅ/qg0;->А:I

    .line 25
    .line 26
    invoke-static {v2}, Lׅ/p11;->х(I)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    sget-object v2, Lׅ/b40;->j2:Lׅ/av1;

    .line 33
    .line 34
    iget v2, v2, Lׅ/qg0;->А:I

    .line 35
    .line 36
    invoke-static {v2}, Lׅ/p11;->х(I)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    sget-object v2, Lׅ/b40;->i2:Lׅ/av1;

    .line 43
    .line 44
    iget v2, v2, Lׅ/qg0;->А:I

    .line 45
    .line 46
    invoke-static {v2}, Lׅ/p11;->х(I)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_1

    .line 51
    .line 52
    sget-object v2, Lׅ/b40;->h2:Lׅ/av1;

    .line 53
    .line 54
    iget v2, v2, Lׅ/qg0;->А:I

    .line 55
    .line 56
    invoke-static {v2}, Lׅ/p11;->х(I)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    sget-object v2, Lׅ/b40;->g2:Lׅ/av1;

    .line 63
    .line 64
    iget v2, v2, Lׅ/qg0;->А:I

    .line 65
    .line 66
    invoke-static {v2}, Lׅ/p11;->х(I)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    sget-object v2, Lׅ/b40;->f2:Lׅ/av1;

    .line 73
    .line 74
    iget v2, v2, Lׅ/qg0;->А:I

    .line 75
    .line 76
    invoke-static {v2}, Lׅ/p11;->х(I)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    :cond_1
    const/4 v1, 0x1

    .line 83
    :cond_2
    if-nez p2, :cond_4

    .line 84
    .line 85
    if-nez v1, :cond_4

    .line 86
    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    return-object v0

    .line 91
    :cond_4
    :goto_0
    new-instance p2, Landroid/support/v4/media/session/х;

    .line 92
    .line 93
    invoke-direct {p2}, Landroid/support/v4/media/session/х;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object p2, p0, Lׅ/p11;->х:Landroid/support/v4/media/session/х;

    .line 97
    .line 98
    const-wide/32 v0, 0x27ffff

    .line 99
    .line 100
    .line 101
    iput-wide v0, p2, Landroid/support/v4/media/session/х;->х:J

    .line 102
    .line 103
    iget-object v0, p0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 104
    .line 105
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sget-object v1, Lׅ/b40;->f2:Lׅ/av1;

    .line 112
    .line 113
    iget v1, v1, Lׅ/qg0;->А:I

    .line 114
    .line 115
    invoke-virtual {p0, p2, v0, p1, v1}, Lׅ/p11;->В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V

    .line 116
    .line 117
    .line 118
    sget-object v1, Lׅ/b40;->g2:Lׅ/av1;

    .line 119
    .line 120
    iget v1, v1, Lׅ/qg0;->А:I

    .line 121
    .line 122
    invoke-virtual {p0, p2, v0, p1, v1}, Lׅ/p11;->В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V

    .line 123
    .line 124
    .line 125
    sget-object v1, Lׅ/b40;->h2:Lׅ/av1;

    .line 126
    .line 127
    iget v1, v1, Lׅ/qg0;->А:I

    .line 128
    .line 129
    invoke-virtual {p0, p2, v0, p1, v1}, Lׅ/p11;->В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V

    .line 130
    .line 131
    .line 132
    sget-object v1, Lׅ/b40;->i2:Lׅ/av1;

    .line 133
    .line 134
    iget v1, v1, Lׅ/qg0;->А:I

    .line 135
    .line 136
    invoke-virtual {p0, p2, v0, p1, v1}, Lׅ/p11;->В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V

    .line 137
    .line 138
    .line 139
    sget-object v1, Lׅ/b40;->j2:Lׅ/av1;

    .line 140
    .line 141
    iget v1, v1, Lׅ/qg0;->А:I

    .line 142
    .line 143
    invoke-virtual {p0, p2, v0, p1, v1}, Lׅ/p11;->В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V

    .line 144
    .line 145
    .line 146
    sget-object v1, Lׅ/b40;->k2:Lׅ/av1;

    .line 147
    .line 148
    iget v1, v1, Lׅ/qg0;->А:I

    .line 149
    .line 150
    invoke-virtual {p0, p2, v0, p1, v1}, Lׅ/p11;->В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lׅ/p11;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 154
    .line 155
    if-eqz p1, :cond_5

    .line 156
    .line 157
    iget-wide v0, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->р:J

    .line 158
    .line 159
    iput-wide v0, p2, Landroid/support/v4/media/session/х;->y:J

    .line 160
    .line 161
    iget v0, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->B:I

    .line 162
    .line 163
    iget-wide v1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->A:J

    .line 164
    .line 165
    iget v3, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->x:F

    .line 166
    .line 167
    invoke-virtual {p2, v0, v1, v2, v3}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 168
    .line 169
    .line 170
    iget v0, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->K:I

    .line 171
    .line 172
    iget-object p1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->H:Ljava/lang/CharSequence;

    .line 173
    .line 174
    iput v0, p2, Landroid/support/v4/media/session/х;->Х:I

    .line 175
    .line 176
    iput-object p1, p2, Landroid/support/v4/media/session/х;->X:Ljava/lang/CharSequence;

    .line 177
    .line 178
    :cond_5
    return-object p2
.end method

.method public final X()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/p11;->X:Lׅ/ft0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lׅ/ft0;->z(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/p11;->X:Lׅ/ft0;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lׅ/ft0;->z(Z)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object v3, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 24
    .line 25
    invoke-virtual {v3}, Lׅ/p21;->Х()Lׅ/z22;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p0, v2, v3, v1, v1}, Lׅ/p11;->Х(ILׅ/z22;ZZ)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method public final А(IZ)V
    .locals 10

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_c

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget v1, p0, Lׅ/p11;->P:I

    .line 11
    .line 12
    if-ne v1, p1, :cond_0

    .line 13
    .line 14
    iget v1, p0, Lׅ/p11;->у:I

    .line 15
    .line 16
    if-eq v1, v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_8

    .line 19
    .line 20
    :cond_0
    iget v1, p0, Lׅ/p11;->у:I

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const-string v3, ""

    .line 24
    .line 25
    const-string v4, "AudioSystem"

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    if-eq v1, v0, :cond_3

    .line 29
    .line 30
    sget-object v6, Lׅ/aa;->В:Landroid/os/IBinder;

    .line 31
    .line 32
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    :try_start_0
    invoke-static {}, Lׅ/aa;->В()Landroid/os/IBinder;

    .line 41
    .line 42
    .line 43
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    if-nez v8, :cond_1

    .line 45
    .line 46
    :goto_0
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    :try_start_1
    invoke-interface {v8}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    invoke-virtual {v6, v9}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 61
    .line 62
    .line 63
    sget v1, Lׅ/aa;->A:I

    .line 64
    .line 65
    invoke-interface {v8, v1, v6, v7, v5}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    const-string v1, "releasePlayer call failed"

    .line 73
    .line 74
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception v1

    .line 79
    :try_start_2
    invoke-static {v4, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :goto_1
    iput v0, p0, Lׅ/p11;->у:I

    .line 84
    .line 85
    iput v2, p0, Lׅ/p11;->P:I

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_1
    move-exception p1

    .line 89
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 93
    .line 94
    .line 95
    throw p1

    .line 96
    :cond_3
    :goto_2
    if-nez p2, :cond_4

    .line 97
    .line 98
    goto/16 :goto_8

    .line 99
    .line 100
    :cond_4
    iput p1, p0, Lׅ/p11;->P:I

    .line 101
    .line 102
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 103
    .line 104
    const/16 v1, 0x1c

    .line 105
    .line 106
    if-lt p2, v1, :cond_5

    .line 107
    .line 108
    if-nez p1, :cond_5

    .line 109
    .line 110
    const/16 v1, 0xf

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    if-lt p2, v1, :cond_6

    .line 114
    .line 115
    const/16 v1, 0xd

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_6
    const/16 v1, 0xb

    .line 119
    .line 120
    :goto_3
    sget-object v6, Lׅ/aa;->В:Landroid/os/IBinder;

    .line 121
    .line 122
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    :try_start_3
    invoke-static {}, Lׅ/aa;->В()Landroid/os/IBinder;

    .line 131
    .line 132
    .line 133
    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 134
    if-nez v8, :cond_7

    .line 135
    .line 136
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 140
    .line 141
    .line 142
    const/4 v0, 0x0

    .line 143
    goto :goto_7

    .line 144
    :cond_7
    :try_start_4
    invoke-interface {v8}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    invoke-virtual {v6, v9}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v6, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 158
    .line 159
    .line 160
    const/4 v1, 0x2

    .line 161
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v6, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v6, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v6, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v6, v3}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const/16 v1, -0x7b9

    .line 177
    .line 178
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 179
    .line 180
    .line 181
    const/4 v1, 0x0

    .line 182
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 183
    .line 184
    .line 185
    const/16 v1, 0x1f

    .line 186
    .line 187
    if-lt p2, v1, :cond_8

    .line 188
    .line 189
    invoke-virtual {v6, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :catchall_2
    move-exception p1

    .line 194
    goto :goto_6

    .line 195
    :cond_8
    :goto_4
    sget p1, Lׅ/aa;->B:I

    .line 196
    .line 197
    invoke-interface {v8, p1, v6, v7, v2}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    if-eqz p1, :cond_a

    .line 202
    .line 203
    invoke-virtual {v7}, Landroid/os/Parcel;->dataAvail()I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    const/4 p2, 0x4

    .line 208
    if-ne p1, p2, :cond_9

    .line 209
    .line 210
    invoke-virtual {v7}, Landroid/os/Parcel;->readInt()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    goto :goto_5

    .line 215
    :cond_9
    invoke-virtual {v7}, Landroid/os/Parcel;->dataAvail()I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    const/16 p2, 0x8

    .line 220
    .line 221
    if-lt p1, p2, :cond_b

    .line 222
    .line 223
    invoke-virtual {v7}, Landroid/os/Parcel;->readInt()I

    .line 224
    .line 225
    .line 226
    invoke-virtual {v7}, Landroid/os/Parcel;->readInt()I

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    goto :goto_5

    .line 231
    :cond_a
    const-string p1, "trackPlayer call failed"

    .line 232
    .line 233
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 234
    .line 235
    .line 236
    const/4 v0, 0x0

    .line 237
    :cond_b
    :goto_5
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 241
    .line 242
    .line 243
    goto :goto_7

    .line 244
    :goto_6
    :try_start_5
    invoke-static {v4, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 245
    .line 246
    .line 247
    goto :goto_5

    .line 248
    :goto_7
    iput v0, p0, Lׅ/p11;->у:I

    .line 249
    .line 250
    return-void

    .line 251
    :catchall_3
    move-exception p1

    .line 252
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 256
    .line 257
    .line 258
    throw p1

    .line 259
    :cond_c
    :goto_8
    return-void
.end method

.method public final В(Landroid/support/v4/media/session/х;Landroid/content/res/Resources;Lׅ/z22;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    packed-switch p4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    const p3, 0x7f08026d

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const p3, 0x7f02053a

    .line 21
    .line 22
    .line 23
    const-string p4, "PREV_CAT"

    .line 24
    .line 25
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_1
    const p3, 0x7f08026b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const p3, 0x7f020537

    .line 37
    .line 38
    .line 39
    const-string p4, "NEXT_CAT"

    .line 40
    .line 41
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_2
    const p3, 0x7f08037b

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const p3, 0x7f020517

    .line 53
    .line 54
    .line 55
    const-string p4, "SEEK_JUMP_BACKWARD"

    .line 56
    .line 57
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_3
    const p3, 0x7f08049e

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const p3, 0x7f020518

    .line 69
    .line 70
    .line 71
    const-string p4, "SEEK_JUMP_FORWARD"

    .line 72
    .line 73
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_4
    if-eqz p3, :cond_0

    .line 78
    .line 79
    invoke-virtual {p3}, Lׅ/z22;->р()Z

    .line 80
    .line 81
    .line 82
    move-result p4

    .line 83
    if-eqz p4, :cond_0

    .line 84
    .line 85
    const/4 p4, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    const/4 p4, 0x0

    .line 88
    :goto_0
    if-eqz p3, :cond_1

    .line 89
    .line 90
    invoke-virtual {p3}, Lׅ/z22;->о()Z

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    if-eqz p3, :cond_1

    .line 95
    .line 96
    const/4 v2, 0x1

    .line 97
    :cond_1
    iput-boolean p4, p0, Lׅ/p11;->H:Z

    .line 98
    .line 99
    iput-boolean v2, p0, Lׅ/p11;->Р:Z

    .line 100
    .line 101
    const p3, 0x7f0807c2

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    if-eqz p4, :cond_2

    .line 109
    .line 110
    const p3, 0x7f020514

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    if-eqz v2, :cond_3

    .line 115
    .line 116
    const p3, 0x7f020516

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_3
    const p3, 0x7f020515

    .line 121
    .line 122
    .line 123
    :goto_1
    const-string p4, "TOGGLE_RATING"

    .line 124
    .line 125
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_5
    if-eqz p3, :cond_4

    .line 130
    .line 131
    invoke-virtual {p3}, Lׅ/z22;->о()Z

    .line 132
    .line 133
    .line 134
    move-result p3

    .line 135
    if-eqz p3, :cond_4

    .line 136
    .line 137
    const/4 v2, 0x1

    .line 138
    :cond_4
    iput-boolean v2, p0, Lׅ/p11;->Р:Z

    .line 139
    .line 140
    const p3, 0x7f08098d

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    if-eqz v2, :cond_5

    .line 148
    .line 149
    const p3, 0x7f02051c

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_5
    const p3, 0x7f02051d

    .line 154
    .line 155
    .line 156
    :goto_2
    const-string p4, "UNLIKE"

    .line 157
    .line 158
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :pswitch_6
    if-eqz p3, :cond_6

    .line 163
    .line 164
    invoke-virtual {p3}, Lׅ/z22;->р()Z

    .line 165
    .line 166
    .line 167
    move-result p3

    .line 168
    if-eqz p3, :cond_6

    .line 169
    .line 170
    const/4 v2, 0x1

    .line 171
    :cond_6
    iput-boolean v2, p0, Lׅ/p11;->H:Z

    .line 172
    .line 173
    const p3, 0x7f0802f5

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    if-eqz v2, :cond_7

    .line 181
    .line 182
    const p3, 0x7f020519

    .line 183
    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_7
    const p3, 0x7f02051a

    .line 187
    .line 188
    .line 189
    :goto_3
    const-string p4, "LIKE"

    .line 190
    .line 191
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :pswitch_7
    const p3, 0x7f080205

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    const p3, 0x7f02051b

    .line 203
    .line 204
    .line 205
    const-string p4, "STOP_SERVICE"

    .line 206
    .line 207
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :pswitch_8
    const p3, 0x7f0f0088

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iget-object p3, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 219
    .line 220
    if-eqz p3, :cond_8

    .line 221
    .line 222
    invoke-virtual {p3}, Lׅ/pi1;->getShuffleMode()I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    :cond_8
    aget-object p2, p2, v2

    .line 227
    .line 228
    const p3, 0x7f0f0086

    .line 229
    .line 230
    .line 231
    invoke-static {v1, p3, v2}, Lcom/auris/utils/AUtils;->D(Landroid/content/Context;II)I

    .line 232
    .line 233
    .line 234
    move-result p3

    .line 235
    const-string p4, "SHUFFLE"

    .line 236
    .line 237
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :pswitch_9
    const p3, 0x7f0f0081

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    iget-object p3, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 249
    .line 250
    if-eqz p3, :cond_9

    .line 251
    .line 252
    invoke-virtual {p3}, Lׅ/pi1;->getRepeatMode()I

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    :cond_9
    aget-object p2, p2, v2

    .line 257
    .line 258
    const p3, 0x7f0f007f

    .line 259
    .line 260
    .line 261
    invoke-static {v1, p3, v2}, Lcom/auris/utils/AUtils;->D(Landroid/content/Context;II)I

    .line 262
    .line 263
    .line 264
    move-result p3

    .line 265
    const-string p4, "REPEAT"

    .line 266
    .line 267
    invoke-virtual {p1, p3, p4, p2}, Landroid/support/v4/media/session/х;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Х(ILׅ/z22;ZZ)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 10
    .line 11
    iget-object v4, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 12
    .line 13
    invoke-virtual {v4, v0}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/4 v6, 0x3

    .line 23
    const/4 v7, 0x1

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    if-eq v2, v7, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v9, 0x3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    const/4 v9, 0x2

    .line 32
    :goto_1
    iget-object v10, v1, Lׅ/p11;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 33
    .line 34
    if-eqz v10, :cond_2

    .line 35
    .line 36
    iget v11, v10, Landroid/support/v4/media/session/PlaybackStateCompat;->B:I

    .line 37
    .line 38
    if-ne v11, v9, :cond_2

    .line 39
    .line 40
    const/4 v11, 0x1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/4 v11, 0x0

    .line 43
    :goto_2
    if-nez p3, :cond_3

    .line 44
    .line 45
    if-eqz v11, :cond_3

    .line 46
    .line 47
    int-to-long v14, v4

    .line 48
    const v16, 0xffff

    .line 49
    .line 50
    .line 51
    const/16 v17, 0x10

    .line 52
    .line 53
    iget-wide v12, v10, Landroid/support/v4/media/session/PlaybackStateCompat;->A:J

    .line 54
    .line 55
    cmp-long v18, v14, v12

    .line 56
    .line 57
    if-nez v18, :cond_4

    .line 58
    .line 59
    if-eqz v0, :cond_c

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/z22;->X()J

    .line 62
    .line 63
    .line 64
    move-result-wide v12

    .line 65
    iget v14, v0, Lׅ/z22;->y:I

    .line 66
    .line 67
    shl-long v12, v12, v17

    .line 68
    .line 69
    add-int/2addr v14, v7

    .line 70
    and-int v14, v14, v16

    .line 71
    .line 72
    int-to-long v14, v14

    .line 73
    or-long/2addr v12, v14

    .line 74
    iget-wide v14, v10, Landroid/support/v4/media/session/PlaybackStateCompat;->р:J

    .line 75
    .line 76
    cmp-long v10, v12, v14

    .line 77
    .line 78
    if-nez v10, :cond_4

    .line 79
    .line 80
    goto/16 :goto_a

    .line 81
    .line 82
    :cond_3
    const v16, 0xffff

    .line 83
    .line 84
    .line 85
    const/16 v17, 0x10

    .line 86
    .line 87
    :cond_4
    :try_start_0
    iget-object v10, v1, Lׅ/p11;->X:Lׅ/ft0;

    .line 88
    .line 89
    if-eqz v10, :cond_6

    .line 90
    .line 91
    move/from16 v12, p4

    .line 92
    .line 93
    invoke-virtual {v1, v0, v12}, Lׅ/p11;->B(Lׅ/z22;Z)Landroid/support/v4/media/session/х;

    .line 94
    .line 95
    .line 96
    move-result-object v12

    .line 97
    int-to-long v13, v4

    .line 98
    invoke-virtual {v1}, Lׅ/p11;->A()F

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-virtual {v12, v9, v13, v14, v4}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 103
    .line 104
    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {v0}, Lׅ/z22;->X()J

    .line 108
    .line 109
    .line 110
    move-result-wide v13

    .line 111
    iget v0, v0, Lׅ/z22;->y:I

    .line 112
    .line 113
    shl-long v13, v13, v17

    .line 114
    .line 115
    add-int/2addr v0, v7

    .line 116
    and-int v0, v0, v16

    .line 117
    .line 118
    int-to-long v8, v0

    .line 119
    or-long/2addr v8, v13

    .line 120
    iput-wide v8, v12, Landroid/support/v4/media/session/х;->y:J

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :catchall_0
    move-exception v0

    .line 124
    goto :goto_4

    .line 125
    :cond_5
    :goto_3
    invoke-virtual {v12}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    iput-object v0, v1, Lׅ/p11;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 130
    .line 131
    invoke-virtual {v10, v0}, Lׅ/ft0;->G(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_5

    .line 135
    :goto_4
    const-string v8, "PSMediaSessionHelper"

    .line 136
    .line 137
    invoke-static {v8, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 138
    .line 139
    .line 140
    :cond_6
    :goto_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 141
    .line 142
    const/16 v8, 0x1a

    .line 143
    .line 144
    if-lt v0, v8, :cond_c

    .line 145
    .line 146
    if-nez v11, :cond_c

    .line 147
    .line 148
    iget v8, v1, Lׅ/p11;->у:I

    .line 149
    .line 150
    const/4 v9, -0x1

    .line 151
    if-eq v8, v9, :cond_c

    .line 152
    .line 153
    if-eqz v2, :cond_8

    .line 154
    .line 155
    if-eq v2, v7, :cond_7

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_7
    const/4 v6, 0x2

    .line 159
    :cond_8
    :goto_6
    sget-object v2, Lׅ/aa;->В:Landroid/os/IBinder;

    .line 160
    .line 161
    const-string v2, "AudioSystem"

    .line 162
    .line 163
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    :try_start_1
    invoke-static {}, Lׅ/aa;->В()Landroid/os/IBinder;

    .line 172
    .line 173
    .line 174
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 175
    if-nez v10, :cond_9

    .line 176
    .line 177
    :goto_7
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v9}, Landroid/os/Parcel;->recycle()V

    .line 181
    .line 182
    .line 183
    goto :goto_a

    .line 184
    :cond_9
    :try_start_2
    invoke-interface {v10}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v11

    .line 188
    invoke-virtual {v4, v11}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v4, v8}, Landroid/os/Parcel;->writeInt(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v4, v6}, Landroid/os/Parcel;->writeInt(I)V

    .line 195
    .line 196
    .line 197
    const/16 v6, 0x1f

    .line 198
    .line 199
    if-lt v0, v6, :cond_a

    .line 200
    .line 201
    invoke-virtual {v4, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 202
    .line 203
    .line 204
    goto :goto_8

    .line 205
    :catchall_1
    move-exception v0

    .line 206
    goto :goto_9

    .line 207
    :cond_a
    :goto_8
    sget v0, Lׅ/aa;->А:I

    .line 208
    .line 209
    invoke-interface {v10, v0, v4, v9, v7}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_b

    .line 214
    .line 215
    goto :goto_7

    .line 216
    :cond_b
    const-string v0, "playerEvent call failed"

    .line 217
    .line 218
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 219
    .line 220
    .line 221
    goto :goto_7

    .line 222
    :goto_9
    :try_start_3
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 223
    .line 224
    .line 225
    goto :goto_7

    .line 226
    :catchall_2
    move-exception v0

    .line 227
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v9}, Landroid/os/Parcel;->recycle()V

    .line 231
    .line 232
    .line 233
    throw v0

    .line 234
    :cond_c
    :goto_a
    return-void
.end method
