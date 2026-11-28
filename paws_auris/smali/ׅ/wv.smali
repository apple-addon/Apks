.class public final Lׅ/wv;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static С:J


# instance fields
.field public A:Lׅ/u21;

.field public final B:Lcom/auris/widget/StateBus;

.field public final C:Lׅ/vv;

.field public H:I

.field public K:I

.field public final O:Lׅ/k21;

.field public P:Lׅ/p41;

.field public X:I

.field public final o:Z

.field public final p:Lׅ/j92;

.field public x:F

.field public y:I

.field public final А:Landroid/content/Context;

.field public final В:Landroid/media/AudioManager;

.field public К:Lׅ/uv;

.field public Н:I

.field public final О:Lׅ/p11;

.field public Р:I

.field public Х:Z

.field public о:Lׅ/e92;

.field public р:Z

.field public у:I

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerService;Landroid/media/AudioManager;Lcom/auris/widget/StateBus;Lׅ/p11;Lׅ/k21;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/wv;->В:Landroid/media/AudioManager;

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/wv;->B:Lcom/auris/widget/StateBus;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lׅ/wv;->А:Landroid/content/Context;

    .line 13
    .line 14
    new-instance p2, Ljava/lang/Object;

    .line 15
    .line 16
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 20
    .line 21
    const/4 p2, -0x1

    .line 22
    iput p2, p0, Lׅ/wv;->X:I

    .line 23
    .line 24
    const/16 v0, 0xff

    .line 25
    .line 26
    iput v0, p0, Lׅ/wv;->y:I

    .line 27
    .line 28
    iput p2, p0, Lׅ/wv;->у:I

    .line 29
    .line 30
    iput v0, p0, Lׅ/wv;->Н:I

    .line 31
    .line 32
    sget-object p2, Lׅ/p41;->О:Lׅ/p41;

    .line 33
    .line 34
    iput-object p2, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 35
    .line 36
    sget-object p2, Lׅ/u31;->P:Lׅ/ec0;

    .line 37
    .line 38
    iput-object p2, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 39
    .line 40
    new-instance p2, Lׅ/vv;

    .line 41
    .line 42
    invoke-direct {p2, p0}, Lׅ/vv;-><init>(Lׅ/wv;)V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, Lׅ/wv;->C:Lׅ/vv;

    .line 46
    .line 47
    iput-object p3, p0, Lׅ/wv;->B:Lcom/auris/widget/StateBus;

    .line 48
    .line 49
    iput-object p4, p0, Lׅ/wv;->О:Lׅ/p11;

    .line 50
    .line 51
    iput-object p5, p0, Lׅ/wv;->O:Lׅ/k21;

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    iput-boolean p2, p0, Lׅ/wv;->o:Z

    .line 55
    .line 56
    new-instance p2, Lׅ/j92;

    .line 57
    .line 58
    invoke-direct {p2, p1}, Lׅ/j92;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    iput-object p2, p0, Lׅ/wv;->p:Lׅ/j92;

    .line 62
    .line 63
    return-void
.end method

.method public static Х()Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-class v2, Lׅ/wv;

    .line 6
    .line 7
    monitor-enter v2

    .line 8
    :try_start_0
    sget-wide v3, Lׅ/wv;->С:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v2

    .line 11
    sub-long/2addr v0, v3

    .line 12
    const-wide/16 v2, 0x96

    .line 13
    .line 14
    cmp-long v4, v0, v2

    .line 15
    .line 16
    if-gtz v4, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    monitor-exit v2

    .line 24
    throw v0
.end method


# virtual methods
.method public final A()F
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/wv;->x:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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

    .line 10
    throw v1
.end method

.method public final B()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/wv;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    :try_start_1
    iget-object v1, p0, Lׅ/wv;->А:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/wv;->C:Lׅ/vv;

    .line 12
    .line 13
    invoke-virtual {v1, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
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
    :try_start_2
    const-string v1, "DirectVolumeController"

    .line 20
    .line 21
    const-string v3, ""

    .line 22
    .line 23
    new-instance v4, Ljava/lang/Exception;

    .line 24
    .line 25
    invoke-direct {v4}, Ljava/lang/Exception;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {v1, v3, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    :goto_0
    iput-boolean v2, p0, Lׅ/wv;->Х:Z

    .line 32
    .line 33
    :cond_0
    iput v2, p0, Lׅ/wv;->H:I

    .line 34
    .line 35
    iget-object v1, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 36
    .line 37
    invoke-interface {v1}, Lׅ/e92;->x()V

    .line 38
    .line 39
    .line 40
    const/4 v1, -0x1

    .line 41
    iput v1, p0, Lׅ/wv;->у:I

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    iput-object v1, p0, Lׅ/wv;->К:Lׅ/uv;

    .line 45
    .line 46
    sget-object v2, Lׅ/p41;->О:Lׅ/p41;

    .line 47
    .line 48
    iput-object v2, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 49
    .line 50
    iput-object v1, p0, Lׅ/wv;->A:Lׅ/u21;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 51
    .line 52
    monitor-exit v0

    .line 53
    return-void

    .line 54
    :goto_1
    monitor-exit v0

    .line 55
    throw v1
.end method

.method public final K(I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/p41;->Р:Lׅ/g92;

    .line 4
    .line 5
    iget-boolean v1, v0, Lׅ/g92;->x:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_12

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/high16 p1, -0x80000000

    .line 13
    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_0
    iget-boolean v0, v0, Lׅ/g92;->K:Z

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 21
    .line 22
    invoke-interface {v0}, Lׅ/e92;->Х()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sget-object v1, Lׅ/b40;->e:Lׅ/av1;

    .line 27
    .line 28
    iget v1, v1, Lׅ/qg0;->А:I

    .line 29
    .line 30
    if-lez v1, :cond_1

    .line 31
    .line 32
    if-gtz v0, :cond_3

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0, v0}, Lׅ/wv;->y(I)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_2
    const/4 v0, -0x1

    .line 41
    :cond_3
    iget-object v1, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 42
    .line 43
    iget-object v3, v1, Lׅ/p41;->Р:Lׅ/g92;

    .line 44
    .line 45
    iget-boolean v4, v3, Lׅ/g92;->x:Z

    .line 46
    .line 47
    if-eqz v4, :cond_11

    .line 48
    .line 49
    iget-object v1, v1, Lׅ/p41;->Н:Lׅ/t01;

    .line 50
    .line 51
    iget v4, v1, Lׅ/t01;->B:I

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    if-eqz v4, :cond_9

    .line 55
    .line 56
    if-eq v4, v2, :cond_8

    .line 57
    .line 58
    const/4 v6, 0x2

    .line 59
    if-eq v4, v6, :cond_7

    .line 60
    .line 61
    const/4 v6, 0x3

    .line 62
    if-eq v4, v6, :cond_6

    .line 63
    .line 64
    const/4 v6, 0x4

    .line 65
    if-eq v4, v6, :cond_5

    .line 66
    .line 67
    const/4 v6, 0x5

    .line 68
    if-eq v4, v6, :cond_4

    .line 69
    .line 70
    sget-object v4, Lׅ/b40;->j:Lׅ/s50;

    .line 71
    .line 72
    iget v4, v4, Lׅ/t50;->А:F

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    const/4 v4, 0x0

    .line 76
    goto :goto_0

    .line 77
    :cond_5
    sget-object v4, Lׅ/b40;->j:Lׅ/s50;

    .line 78
    .line 79
    iget v4, v4, Lׅ/t50;->А:F

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_6
    sget-object v4, Lׅ/b40;->i:Lׅ/s50;

    .line 83
    .line 84
    iget v4, v4, Lׅ/t50;->А:F

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_7
    sget-object v4, Lׅ/b40;->h:Lׅ/s50;

    .line 88
    .line 89
    iget v4, v4, Lׅ/t50;->А:F

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_8
    sget-object v4, Lׅ/b40;->f:Lׅ/s50;

    .line 93
    .line 94
    iget v4, v4, Lׅ/t50;->А:F

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_9
    sget-object v4, Lׅ/b40;->g:Lׅ/s50;

    .line 98
    .line 99
    iget v4, v4, Lׅ/t50;->А:F

    .line 100
    .line 101
    :goto_0
    cmpg-float v6, v4, v5

    .line 102
    .line 103
    if-gez v6, :cond_a

    .line 104
    .line 105
    const/4 v6, 0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_a
    const/4 v6, 0x0

    .line 108
    :goto_1
    sget-object v7, Lׅ/g92;->О:Lׅ/g92;

    .line 109
    .line 110
    if-ne v3, v7, :cond_b

    .line 111
    .line 112
    invoke-virtual {v1}, Lׅ/t01;->В()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-object v1, v1, Lׅ/j30;->t:Lׅ/qi0;

    .line 121
    .line 122
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 123
    .line 124
    if-nez v1, :cond_b

    .line 125
    .line 126
    const/4 v6, 0x1

    .line 127
    :cond_b
    const/high16 v1, 0x3f800000    # 1.0f

    .line 128
    .line 129
    invoke-static {v4, v1}, Lkotlin/text/CharsKt;->B(FF)F

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    iget-object v4, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 134
    .line 135
    iget-object v4, v4, Lׅ/p41;->Р:Lׅ/g92;

    .line 136
    .line 137
    iget-boolean v4, v4, Lׅ/g92;->K:Z

    .line 138
    .line 139
    if-nez v4, :cond_d

    .line 140
    .line 141
    if-eqz v6, :cond_c

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_c
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    int-to-float p1, p1

    .line 149
    mul-float p1, p1, v3

    .line 150
    .line 151
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    goto :goto_3

    .line 156
    :cond_d
    if-nez v6, :cond_10

    .line 157
    .line 158
    cmpg-float p1, v3, v5

    .line 159
    .line 160
    if-nez p1, :cond_e

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_e
    iget p1, p0, Lׅ/wv;->H:I

    .line 164
    .line 165
    invoke-static {v3, v5, v1}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    int-to-float p1, p1

    .line 170
    mul-float v1, v1, p1

    .line 171
    .line 172
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    sub-int p1, v0, p1

    .line 177
    .line 178
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-gt p1, v2, :cond_f

    .line 183
    .line 184
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    int-to-float p1, p1

    .line 189
    mul-float p1, p1, v3

    .line 190
    .line 191
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    goto :goto_3

    .line 196
    :cond_f
    invoke-virtual {p0, v0}, Lׅ/wv;->y(I)I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    goto :goto_3

    .line 201
    :cond_10
    :goto_2
    invoke-virtual {p0, v0}, Lׅ/wv;->y(I)I

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    goto :goto_3

    .line 206
    :cond_11
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    :goto_3
    const/16 v0, 0xe1

    .line 211
    .line 212
    const/4 v1, 0x0

    .line 213
    invoke-virtual {p0, p1, v0, v1}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 214
    .line 215
    .line 216
    :cond_12
    return-void
.end method

.method public final X(Landroid/media/AudioManager;ZZZ)V
    .locals 10

    .line 1
    const/4 v0, 0x2

    .line 2
    const/16 v1, 0x23

    .line 3
    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz p3, :cond_8

    .line 7
    .line 8
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    if-lt p3, v1, :cond_8

    .line 11
    .line 12
    sget-object p3, Lׅ/yu0;->О:Ljava/lang/Boolean;

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    :try_start_0
    const-string p3, "119341a0-8469-11df-81f9-0002a5d5c51b"

    .line 22
    .line 23
    invoke-static {p3}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    const-string v4, "09e8ede0-ddde-11db-b4f6-0002a5d5c51b"

    .line 28
    .line 29
    invoke-static {v4}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-class v5, Landroid/media/audiofx/AudioEffect;

    .line 34
    .line 35
    const/4 v6, 0x4

    .line 36
    new-array v7, v6, [Ljava/lang/Class;

    .line 37
    .line 38
    const-class v8, Ljava/util/UUID;

    .line 39
    .line 40
    aput-object v8, v7, v3

    .line 41
    .line 42
    aput-object v8, v7, v2

    .line 43
    .line 44
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 45
    .line 46
    aput-object v8, v7, v0

    .line 47
    .line 48
    const/4 v9, 0x3

    .line 49
    aput-object v8, v7, v9

    .line 50
    .line 51
    invoke-virtual {v5, v7}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {p1}, Landroid/media/AudioManager;->generateAudioSessionId()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-array v6, v6, [Ljava/lang/Object;

    .line 68
    .line 69
    aput-object v4, v6, v3

    .line 70
    .line 71
    aput-object p3, v6, v2

    .line 72
    .line 73
    aput-object v7, v6, v0

    .line 74
    .line 75
    aput-object p1, v6, v9

    .line 76
    .line 77
    invoke-virtual {v5, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Landroid/media/audiofx/AudioEffect;

    .line 82
    .line 83
    new-array p3, v2, [S

    .line 84
    .line 85
    invoke-static {p1, v3, p3}, Lcom/auris/audioplayer/jni/NativeUtils;->native_AudioEffect_getParameter(Landroid/media/audiofx/AudioEffect;I[S)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-gez p1, :cond_1

    .line 90
    .line 91
    const/4 p1, 0x1

    .line 92
    goto :goto_0

    .line 93
    :cond_1
    const/4 p1, 0x0

    .line 94
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    sput-object p3, Lׅ/yu0;->О:Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :catchall_0
    move-exception p1

    .line 102
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    if-eqz p3, :cond_3

    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result p3

    .line 112
    if-nez p3, :cond_2

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    const/4 p3, 0x0

    .line 120
    const-string v4, "PSUtils"

    .line 121
    .line 122
    invoke-static {v4, p1, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 123
    .line 124
    .line 125
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 126
    :goto_2
    if-eqz p1, :cond_8

    .line 127
    .line 128
    if-eqz p2, :cond_4

    .line 129
    .line 130
    sget-object p1, Lׅ/b40;->t2:Lׅ/xu1;

    .line 131
    .line 132
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 133
    .line 134
    if-eqz p1, :cond_4

    .line 135
    .line 136
    iget-object p1, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 137
    .line 138
    iget-object p1, p1, Lׅ/p41;->Р:Lׅ/g92;

    .line 139
    .line 140
    iget-boolean p1, p1, Lׅ/g92;->y:Z

    .line 141
    .line 142
    if-nez p1, :cond_4

    .line 143
    .line 144
    const/4 p1, 0x1

    .line 145
    goto :goto_3

    .line 146
    :cond_4
    const/4 p1, 0x0

    .line 147
    :goto_3
    or-int p2, p4, p1

    .line 148
    .line 149
    if-eqz p2, :cond_5

    .line 150
    .line 151
    iget-object p2, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 152
    .line 153
    instance-of p2, p2, Lׅ/uw;

    .line 154
    .line 155
    if-eqz p2, :cond_6

    .line 156
    .line 157
    :cond_5
    if-nez p1, :cond_7

    .line 158
    .line 159
    iget-object p2, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 160
    .line 161
    instance-of p2, p2, Lׅ/uw;

    .line 162
    .line 163
    if-eqz p2, :cond_7

    .line 164
    .line 165
    :cond_6
    const/4 p4, 0x1

    .line 166
    goto :goto_4

    .line 167
    :cond_7
    const/4 p4, 0x0

    .line 168
    goto :goto_4

    .line 169
    :cond_8
    const/4 p1, 0x0

    .line 170
    :goto_4
    if-nez p4, :cond_a

    .line 171
    .line 172
    iget-object p2, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 173
    .line 174
    sget-object p3, Lׅ/u31;->P:Lׅ/ec0;

    .line 175
    .line 176
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    if-eqz p2, :cond_9

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_9
    return-void

    .line 184
    :cond_a
    :goto_5
    sget-boolean p2, Lׅ/s41;->B:Z

    .line 185
    .line 186
    if-eqz p2, :cond_b

    .line 187
    .line 188
    iget-object p2, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 189
    .line 190
    iget-object p2, p2, Lׅ/p41;->Р:Lׅ/g92;

    .line 191
    .line 192
    sget-object p3, Lׅ/g92;->O:Lׅ/g92;

    .line 193
    .line 194
    if-ne p2, p3, :cond_b

    .line 195
    .line 196
    sget-object p2, Lcom/auris/audioplayer/player/AudioPlatform;->B:Lcom/auris/audioplayer/player/AudioPlatform$Companion;

    .line 197
    .line 198
    invoke-virtual {p2}, Lcom/auris/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    if-eqz p2, :cond_b

    .line 203
    .line 204
    new-instance p1, Lׅ/iw1;

    .line 205
    .line 206
    invoke-direct {p1, p0}, Lׅ/iw1;-><init>(Lׅ/wv;)V

    .line 207
    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_b
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 211
    .line 212
    if-lt p2, v1, :cond_d

    .line 213
    .line 214
    if-eqz p1, :cond_d

    .line 215
    .line 216
    sget-boolean p1, Lׅ/s41;->В:Z

    .line 217
    .line 218
    if-eqz p1, :cond_c

    .line 219
    .line 220
    new-instance p1, Lׅ/vw;

    .line 221
    .line 222
    invoke-direct {p1, p0}, Lׅ/vw;-><init>(Lׅ/wv;)V

    .line 223
    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_c
    new-instance p1, Lׅ/ww;

    .line 227
    .line 228
    invoke-direct {p1, p0}, Lׅ/ww;-><init>(Lׅ/wv;)V

    .line 229
    .line 230
    .line 231
    goto :goto_6

    .line 232
    :cond_d
    const/16 p1, 0x1c

    .line 233
    .line 234
    if-lt p2, p1, :cond_e

    .line 235
    .line 236
    sget-boolean p1, Lׅ/s41;->В:Z

    .line 237
    .line 238
    if-eqz p1, :cond_e

    .line 239
    .line 240
    new-instance p1, Lׅ/hm1;

    .line 241
    .line 242
    invoke-direct {p1, p0, v0}, Lׅ/gu;-><init>(Lׅ/wv;I)V

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_e
    const/16 p1, 0x1a

    .line 247
    .line 248
    if-lt p2, p1, :cond_f

    .line 249
    .line 250
    sget-boolean p1, Lׅ/s41;->В:Z

    .line 251
    .line 252
    if-eqz p1, :cond_f

    .line 253
    .line 254
    new-instance p1, Lׅ/gu;

    .line 255
    .line 256
    invoke-direct {p1, p0, v0}, Lׅ/gu;-><init>(Lׅ/wv;I)V

    .line 257
    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_f
    sget-boolean p1, Lׅ/s41;->y:Z

    .line 261
    .line 262
    if-eqz p1, :cond_10

    .line 263
    .line 264
    const/16 p1, 0x21

    .line 265
    .line 266
    if-gt p2, p1, :cond_10

    .line 267
    .line 268
    new-instance p1, Lׅ/gu;

    .line 269
    .line 270
    invoke-direct {p1, p0, v2}, Lׅ/gu;-><init>(Lׅ/wv;I)V

    .line 271
    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_10
    new-instance p1, Lׅ/gu;

    .line 275
    .line 276
    invoke-direct {p1, p0, v3}, Lׅ/gu;-><init>(Lׅ/wv;I)V

    .line 277
    .line 278
    .line 279
    :goto_6
    iget-object p2, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 280
    .line 281
    invoke-interface {p2}, Lׅ/e92;->x()V

    .line 282
    .line 283
    .line 284
    iput-object p1, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 285
    .line 286
    return-void
.end method

.method public final x(ZZ)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/16 p1, 0x43

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/16 p1, 0x41

    .line 7
    .line 8
    :goto_0
    if-nez p2, :cond_1

    .line 9
    .line 10
    or-int/lit8 p1, p1, 0x20

    .line 11
    .line 12
    :cond_1
    const/high16 p2, -0x80000000

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, p2, p1, v0}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final y(I)I
    .locals 3

    .line 1
    iget v0, p0, Lׅ/wv;->H:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p1, v2, v0}, Lcom/auris/utils/Utils;->у(III)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-ne v1, v0, :cond_0

    .line 13
    .line 14
    return p1

    .line 15
    :cond_0
    int-to-float p1, p1

    .line 16
    int-to-float v0, v0

    .line 17
    div-float/2addr p1, v0

    .line 18
    int-to-float v0, v1

    .line 19
    mul-float p1, p1, v0

    .line 20
    .line 21
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public final А()V
    .locals 4

    .line 1
    sget-object v0, Lׅ/c40;->O:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x15

    .line 10
    .line 11
    if-ne v0, v1, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/wv;->О:Lׅ/p11;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/p11;->y:Lׅ/r11;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/wv;->p:Lׅ/j92;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iget-object v2, p0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 32
    .line 33
    monitor-enter v2

    .line 34
    :try_start_0
    iget v3, p0, Lׅ/wv;->X:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit v2

    .line 37
    iput v3, v0, Lׅ/j92;->H:I

    .line 38
    .line 39
    iget-object v0, v0, Lׅ/j92;->x:Lׅ/x8;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-virtual {v0, v2, v3, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    monitor-exit v2

    .line 52
    throw v0

    .line 53
    :cond_2
    return-void
.end method

.method public final В(Lׅ/u21;Lׅ/p41;ZI)V
    .locals 10

    .line 1
    iget-wide v0, p2, Lׅ/p41;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x10

    .line 4
    .line 5
    and-long/2addr v2, v0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    const-wide/16 v6, 0x0

    .line 9
    .line 10
    cmp-long v8, v2, v6

    .line 11
    .line 12
    if-eqz v8, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    const-wide/32 v8, 0x8000

    .line 18
    .line 19
    .line 20
    and-long/2addr v8, v0

    .line 21
    cmp-long v3, v8, v6

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v3, 0x0

    .line 28
    :goto_1
    iget-object v6, p0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v6

    .line 31
    :try_start_0
    iput-object p1, p0, Lׅ/wv;->A:Lׅ/u21;

    .line 32
    .line 33
    iget-object p1, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/p41;->Р:Lׅ/g92;

    .line 36
    .line 37
    iget-object v7, p2, Lׅ/p41;->Р:Lׅ/g92;

    .line 38
    .line 39
    if-eq p1, v7, :cond_2

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/4 p1, 0x0

    .line 44
    :goto_2
    iput-object p2, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 45
    .line 46
    iput-boolean v3, p0, Lׅ/wv;->р:Z

    .line 47
    .line 48
    iget-boolean v3, v7, Lׅ/g92;->y:Z

    .line 49
    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    iget v3, p2, Lׅ/p41;->P:I

    .line 53
    .line 54
    add-int/lit8 v4, v3, -0x1

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_3
    :goto_3
    iget-object p2, p2, Lׅ/p41;->Н:Lׅ/t01;

    .line 61
    .line 62
    iget-object v3, p2, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 63
    .line 64
    iget v3, v3, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 65
    .line 66
    iput v3, p0, Lׅ/wv;->у:I

    .line 67
    .line 68
    iput v4, p0, Lׅ/wv;->Р:I

    .line 69
    .line 70
    if-lez v4, :cond_4

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_4
    iget p2, p2, Lׅ/t01;->B:I

    .line 74
    .line 75
    iget v3, p0, Lׅ/wv;->K:I

    .line 76
    .line 77
    if-lez v3, :cond_5

    .line 78
    .line 79
    iget v4, p0, Lׅ/wv;->Н:I

    .line 80
    .line 81
    if-ne v4, p2, :cond_5

    .line 82
    .line 83
    :goto_4
    move v4, v3

    .line 84
    goto :goto_5

    .line 85
    :cond_5
    iget-object v3, p0, Lׅ/wv;->В:Landroid/media/AudioManager;

    .line 86
    .line 87
    const/4 v4, 0x3

    .line 88
    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    iput v3, p0, Lׅ/wv;->K:I

    .line 93
    .line 94
    iput p2, p0, Lׅ/wv;->Н:I

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :goto_5
    iput v4, p0, Lׅ/wv;->H:I

    .line 98
    .line 99
    iget-object p2, p0, Lׅ/wv;->В:Landroid/media/AudioManager;

    .line 100
    .line 101
    iget-boolean v3, p0, Lׅ/wv;->o:Z

    .line 102
    .line 103
    invoke-virtual {p0, p2, v2, v3, p1}, Lׅ/wv;->X(Landroid/media/AudioManager;ZZZ)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 107
    .line 108
    invoke-interface {p1, v0, v1, p3, p4}, Lׅ/e92;->А(JZI)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lׅ/wv;->о:Lׅ/e92;

    .line 112
    .line 113
    invoke-interface {p1}, Lׅ/e92;->B()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_6

    .line 118
    .line 119
    invoke-virtual {p0}, Lׅ/wv;->у()V

    .line 120
    .line 121
    .line 122
    :cond_6
    iget-object p1, p0, Lׅ/wv;->К:Lׅ/uv;

    .line 123
    .line 124
    if-eqz p1, :cond_8

    .line 125
    .line 126
    iget-object p2, p1, Lׅ/uv;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 127
    .line 128
    iget p3, p2, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 129
    .line 130
    iget-object p4, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 131
    .line 132
    iget-object v0, p4, Lׅ/p41;->Н:Lׅ/t01;

    .line 133
    .line 134
    iget-object v0, v0, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 135
    .line 136
    iget v0, v0, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 137
    .line 138
    if-ne p3, v0, :cond_8

    .line 139
    .line 140
    iget-object p3, p4, Lׅ/p41;->Р:Lׅ/g92;

    .line 141
    .line 142
    sget-object p4, Lׅ/g92;->О:Lׅ/g92;

    .line 143
    .line 144
    if-ne p3, p4, :cond_7

    .line 145
    .line 146
    iget p3, p1, Lׅ/uv;->B:I

    .line 147
    .line 148
    iget p1, p1, Lׅ/uv;->А:I

    .line 149
    .line 150
    or-int/lit16 p1, p1, 0x800

    .line 151
    .line 152
    invoke-virtual {p0, p3, p1, p2}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 153
    .line 154
    .line 155
    :cond_7
    const/4 p1, 0x0

    .line 156
    iput-object p1, p0, Lׅ/wv;->К:Lׅ/uv;

    .line 157
    .line 158
    :cond_8
    iget-boolean p1, p0, Lׅ/wv;->Х:Z

    .line 159
    .line 160
    if-nez p1, :cond_9

    .line 161
    .line 162
    new-instance p1, Landroid/content/IntentFilter;

    .line 163
    .line 164
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 165
    .line 166
    .line 167
    const-string p2, "android.media.VOLUME_CHANGED_ACTION"

    .line 168
    .line 169
    invoke-virtual {p1, p2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const/16 p2, 0x3e7

    .line 173
    .line 174
    invoke-virtual {p1, p2}, Landroid/content/IntentFilter;->setPriority(I)V

    .line 175
    .line 176
    .line 177
    iget-object p2, p0, Lׅ/wv;->А:Landroid/content/Context;

    .line 178
    .line 179
    iget-object p3, p0, Lׅ/wv;->C:Lׅ/vv;

    .line 180
    .line 181
    iget-object p4, p0, Lׅ/wv;->O:Lׅ/k21;

    .line 182
    .line 183
    const/4 v0, 0x2

    .line 184
    invoke-static {p2, p3, p1, p4, v0}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 185
    .line 186
    .line 187
    iput-boolean v5, p0, Lׅ/wv;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 188
    .line 189
    :cond_9
    monitor-exit v6

    .line 190
    return-void

    .line 191
    :goto_6
    monitor-exit v6

    .line 192
    throw p1
.end method

.method public final К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move/from16 v6, p2

    .line 6
    .line 7
    move-object/from16 v2, p3

    .line 8
    .line 9
    const-string v3, "IGNORE maxLevel="

    .line 10
    .line 11
    const-string v4, "setMasterVolumeIndex got prev pendingHardwareDeviceVolume="

    .line 12
    .line 13
    const-string v5, "setMasterVolumeIndex IGNORE !devicePlugin  FLAG_FIRST_DEVICE_UPDATE="

    .line 14
    .line 15
    and-int/lit16 v7, v6, 0xc00

    .line 16
    .line 17
    if-eqz v7, :cond_0

    .line 18
    .line 19
    const/4 v7, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v7, 0x0

    .line 22
    :goto_0
    and-int/lit8 v10, v6, 0x1

    .line 23
    .line 24
    if-eqz v10, :cond_1

    .line 25
    .line 26
    const/4 v10, 0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v10, 0x0

    .line 29
    :goto_1
    and-int/lit8 v11, v6, 0x4

    .line 30
    .line 31
    if-eqz v11, :cond_2

    .line 32
    .line 33
    const/4 v11, 0x1

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    const/4 v11, 0x0

    .line 36
    :goto_2
    and-int/lit8 v12, v6, 0x2

    .line 37
    .line 38
    if-eqz v12, :cond_3

    .line 39
    .line 40
    const/16 v17, 0x1

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    const/16 v17, 0x0

    .line 44
    .line 45
    :goto_3
    and-int/lit8 v12, v6, 0x8

    .line 46
    .line 47
    if-eqz v12, :cond_4

    .line 48
    .line 49
    const/16 v16, 0x1

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_4
    const/16 v16, 0x0

    .line 53
    .line 54
    :goto_4
    and-int/lit8 v12, v6, 0x10

    .line 55
    .line 56
    if-eqz v12, :cond_5

    .line 57
    .line 58
    const/4 v12, 0x1

    .line 59
    goto :goto_5

    .line 60
    :cond_5
    const/4 v12, 0x0

    .line 61
    :goto_5
    and-int/lit8 v13, v6, 0x20

    .line 62
    .line 63
    if-eqz v13, :cond_6

    .line 64
    .line 65
    const/16 v21, 0x1

    .line 66
    .line 67
    goto :goto_6

    .line 68
    :cond_6
    const/16 v21, 0x0

    .line 69
    .line 70
    :goto_6
    and-int/lit16 v13, v6, 0x80

    .line 71
    .line 72
    if-eqz v13, :cond_7

    .line 73
    .line 74
    const/16 v19, 0x1

    .line 75
    .line 76
    goto :goto_7

    .line 77
    :cond_7
    const/16 v19, 0x0

    .line 78
    .line 79
    :goto_7
    and-int/lit16 v13, v6, 0x100

    .line 80
    .line 81
    if-eqz v13, :cond_8

    .line 82
    .line 83
    const/16 v20, 0x1

    .line 84
    .line 85
    goto :goto_8

    .line 86
    :cond_8
    const/16 v20, 0x0

    .line 87
    .line 88
    :goto_8
    iget-object v13, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 89
    .line 90
    iget-object v13, v13, Lׅ/p41;->Н:Lׅ/t01;

    .line 91
    .line 92
    iget v13, v13, Lׅ/t01;->B:I

    .line 93
    .line 94
    invoke-virtual {v1}, Lׅ/wv;->х()I

    .line 95
    .line 96
    .line 97
    move-result v15

    .line 98
    iget-object v14, v1, Lׅ/wv;->х:Ljava/lang/Object;

    .line 99
    .line 100
    monitor-enter v14

    .line 101
    :try_start_0
    iget-object v9, v1, Lׅ/wv;->A:Lׅ/u21;

    .line 102
    .line 103
    const/4 v8, 0x0

    .line 104
    if-eqz v7, :cond_e

    .line 105
    .line 106
    if-nez v2, :cond_b

    .line 107
    .line 108
    const-string v0, "DirectVolumeController"

    .line 109
    .line 110
    and-int/lit16 v2, v6, 0x800

    .line 111
    .line 112
    if-eqz v2, :cond_9

    .line 113
    .line 114
    const/4 v2, 0x1

    .line 115
    goto :goto_9

    .line 116
    :cond_9
    const/4 v2, 0x0

    .line 117
    :goto_9
    and-int/lit16 v3, v6, 0x400

    .line 118
    .line 119
    if-eqz v3, :cond_a

    .line 120
    .line 121
    const/4 v3, 0x1

    .line 122
    goto :goto_a

    .line 123
    :cond_a
    const/4 v3, 0x0

    .line 124
    :goto_a
    new-instance v4, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v2, " FLAG_DEVICE_UPDATE=0x"

    .line 133
    .line 134
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-static {v0, v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    .line 146
    .line 147
    monitor-exit v14

    .line 148
    return-void

    .line 149
    :catchall_0
    move-exception v0

    .line 150
    goto/16 :goto_17

    .line 151
    .line 152
    :cond_b
    if-eqz v9, :cond_c

    .line 153
    .line 154
    :try_start_1
    iget v5, v1, Lׅ/wv;->у:I

    .line 155
    .line 156
    if-ltz v5, :cond_c

    .line 157
    .line 158
    iget v7, v2, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 159
    .line 160
    if-ne v7, v5, :cond_c

    .line 161
    .line 162
    iget-object v5, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 163
    .line 164
    iget-object v5, v5, Lׅ/p41;->Р:Lׅ/g92;

    .line 165
    .line 166
    sget-object v7, Lׅ/g92;->О:Lׅ/g92;

    .line 167
    .line 168
    if-eq v5, v7, :cond_e

    .line 169
    .line 170
    :cond_c
    iget-object v3, v1, Lׅ/wv;->К:Lׅ/uv;

    .line 171
    .line 172
    if-eqz v3, :cond_d

    .line 173
    .line 174
    const-string v5, "DirectVolumeController"

    .line 175
    .line 176
    new-instance v7, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-static {v5, v3, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 189
    .line 190
    .line 191
    :cond_d
    new-instance v3, Lׅ/uv;

    .line 192
    .line 193
    invoke-direct {v3, v0, v6, v2}, Lׅ/uv;-><init>(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 194
    .line 195
    .line 196
    iput-object v3, v1, Lׅ/wv;->К:Lׅ/uv;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 197
    .line 198
    monitor-exit v14

    .line 199
    return-void

    .line 200
    :cond_e
    if-eqz v17, :cond_f

    .line 201
    .line 202
    :try_start_2
    iget-object v2, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 203
    .line 204
    iget-object v2, v2, Lׅ/p41;->Р:Lׅ/g92;

    .line 205
    .line 206
    iget-boolean v2, v2, Lׅ/g92;->y:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 207
    .line 208
    if-eqz v2, :cond_f

    .line 209
    .line 210
    monitor-exit v14

    .line 211
    return-void

    .line 212
    :cond_f
    :try_start_3
    iget-object v2, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 213
    .line 214
    iget-object v2, v2, Lׅ/p41;->Р:Lׅ/g92;

    .line 215
    .line 216
    sget-object v4, Lׅ/g92;->о:Lׅ/g92;

    .line 217
    .line 218
    const/4 v7, 0x3

    .line 219
    if-ne v2, v4, :cond_10

    .line 220
    .line 221
    invoke-virtual {v1}, Lׅ/wv;->х()I

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    goto :goto_b

    .line 226
    :cond_10
    const/high16 v2, -0x80000000

    .line 227
    .line 228
    if-ne v0, v2, :cond_12

    .line 229
    .line 230
    iget v0, v1, Lׅ/wv;->X:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 231
    .line 232
    const/4 v2, -0x1

    .line 233
    if-ne v0, v2, :cond_11

    .line 234
    .line 235
    monitor-exit v14

    .line 236
    return-void

    .line 237
    :cond_11
    const/4 v12, 0x0

    .line 238
    goto :goto_b

    .line 239
    :cond_12
    const v2, -0x7fffffff

    .line 240
    .line 241
    .line 242
    if-ne v0, v2, :cond_13

    .line 243
    .line 244
    :try_start_4
    iget-object v0, v1, Lׅ/wv;->В:Landroid/media/AudioManager;

    .line 245
    .line 246
    invoke-virtual {v0, v7}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    const/4 v12, 0x1

    .line 251
    :cond_13
    :goto_b
    if-gtz v15, :cond_14

    .line 252
    .line 253
    const-string v0, "DirectVolumeController"

    .line 254
    .line 255
    new-instance v2, Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-static {v0, v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 268
    .line 269
    .line 270
    monitor-exit v14

    .line 271
    return-void

    .line 272
    :cond_14
    if-gez v0, :cond_15

    .line 273
    .line 274
    const/4 v0, 0x0

    .line 275
    goto :goto_c

    .line 276
    :cond_15
    if-le v0, v15, :cond_16

    .line 277
    .line 278
    move v0, v15

    .line 279
    :cond_16
    :goto_c
    and-int/lit16 v2, v6, 0x800

    .line 280
    .line 281
    if-eqz v2, :cond_17

    .line 282
    .line 283
    :try_start_5
    invoke-virtual {v1, v0}, Lׅ/wv;->K(I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 284
    .line 285
    .line 286
    monitor-exit v14

    .line 287
    return-void

    .line 288
    :cond_17
    if-eqz v12, :cond_18

    .line 289
    .line 290
    :try_start_6
    invoke-virtual {v1, v0}, Lׅ/wv;->y(I)I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    move v12, v2

    .line 295
    const/4 v8, 0x0

    .line 296
    goto :goto_e

    .line 297
    :cond_18
    iget v2, v1, Lׅ/wv;->H:I

    .line 298
    .line 299
    invoke-virtual {v1}, Lׅ/wv;->х()I

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    const/4 v8, 0x0

    .line 304
    invoke-static {v0, v8, v3}, Lcom/auris/utils/Utils;->у(III)I

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    if-ne v3, v2, :cond_19

    .line 309
    .line 310
    goto :goto_d

    .line 311
    :cond_19
    int-to-float v4, v4

    .line 312
    int-to-float v3, v3

    .line 313
    div-float/2addr v4, v3

    .line 314
    int-to-float v2, v2

    .line 315
    mul-float v4, v4, v2

    .line 316
    .line 317
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    :goto_d
    move v12, v0

    .line 322
    move v0, v4

    .line 323
    :goto_e
    iget-object v2, v1, Lׅ/wv;->А:Landroid/content/Context;

    .line 324
    .line 325
    sget-object v3, Lׅ/b40;->d:Lׅ/xu1;

    .line 326
    .line 327
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 328
    .line 329
    if-eqz v3, :cond_1a

    .line 330
    .line 331
    const v3, 0x7f0d0034

    .line 332
    .line 333
    .line 334
    if-nez v12, :cond_1b

    .line 335
    .line 336
    iget v4, v1, Lׅ/wv;->X:I

    .line 337
    .line 338
    if-lez v4, :cond_1a

    .line 339
    .line 340
    iget-object v4, v1, Lׅ/wv;->B:Lcom/auris/widget/StateBus;

    .line 341
    .line 342
    const v5, 0x7f0d00a7

    .line 343
    .line 344
    .line 345
    invoke-interface {v4, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 346
    .line 347
    .line 348
    move-result v4

    .line 349
    const/4 v5, 0x1

    .line 350
    if-ne v4, v5, :cond_1a

    .line 351
    .line 352
    move v4, v0

    .line 353
    invoke-static {v2, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    const-string v5, "DirectVolumeController pause_on_volume"

    .line 358
    .line 359
    const v2, 0x7f0d00cc

    .line 360
    .line 361
    .line 362
    const/4 v3, 0x0

    .line 363
    move/from16 v18, v4

    .line 364
    .line 365
    const/4 v4, 0x1

    .line 366
    move/from16 v8, v18

    .line 367
    .line 368
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    goto :goto_f

    .line 372
    :cond_1a
    move v8, v0

    .line 373
    goto :goto_f

    .line 374
    :cond_1b
    move v8, v0

    .line 375
    if-lez v12, :cond_1c

    .line 376
    .line 377
    iget v0, v1, Lׅ/wv;->X:I

    .line 378
    .line 379
    if-nez v0, :cond_1c

    .line 380
    .line 381
    invoke-static {v2, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    const-string v5, "handlePauseOnVolumeLocked"

    .line 386
    .line 387
    const v2, 0x7f0d00cd

    .line 388
    .line 389
    .line 390
    const/4 v3, 0x0

    .line 391
    const/4 v4, 0x0

    .line 392
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_1c
    :goto_f
    if-nez v10, :cond_1d

    .line 396
    .line 397
    iget v0, v1, Lׅ/wv;->X:I

    .line 398
    .line 399
    if-ne v12, v0, :cond_1d

    .line 400
    .line 401
    iget v0, v1, Lׅ/wv;->y:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 402
    .line 403
    if-ne v13, v0, :cond_1d

    .line 404
    .line 405
    monitor-exit v14

    .line 406
    return-void

    .line 407
    :cond_1d
    :try_start_7
    iget v0, v1, Lׅ/wv;->X:I

    .line 408
    .line 409
    iput v12, v1, Lׅ/wv;->X:I

    .line 410
    .line 411
    iput v13, v1, Lׅ/wv;->y:I

    .line 412
    .line 413
    int-to-float v2, v12

    .line 414
    int-to-float v3, v15

    .line 415
    div-float/2addr v2, v3

    .line 416
    iput v2, v1, Lׅ/wv;->x:F

    .line 417
    .line 418
    if-eqz v21, :cond_1e

    .line 419
    .line 420
    iget-object v2, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 421
    .line 422
    iget-object v2, v2, Lׅ/p41;->Р:Lׅ/g92;

    .line 423
    .line 424
    sget-object v3, Lׅ/g92;->p:Lׅ/g92;

    .line 425
    .line 426
    if-ne v2, v3, :cond_1f

    .line 427
    .line 428
    :cond_1e
    invoke-static {}, Lׅ/u31;->u()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 429
    .line 430
    .line 431
    :cond_1f
    monitor-exit v14

    .line 432
    and-int/lit8 v2, v6, 0x40

    .line 433
    .line 434
    if-eqz v2, :cond_20

    .line 435
    .line 436
    const/4 v5, 0x1

    .line 437
    goto :goto_10

    .line 438
    :cond_20
    const/4 v5, 0x0

    .line 439
    :goto_10
    const/4 v2, 0x2

    .line 440
    if-nez v17, :cond_26

    .line 441
    .line 442
    and-int/lit16 v3, v6, 0x400

    .line 443
    .line 444
    if-nez v3, :cond_26

    .line 445
    .line 446
    iget-object v3, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 447
    .line 448
    iget-object v3, v3, Lׅ/p41;->Р:Lׅ/g92;

    .line 449
    .line 450
    iget-boolean v3, v3, Lׅ/g92;->x:Z

    .line 451
    .line 452
    if-eqz v3, :cond_26

    .line 453
    .line 454
    if-eqz v13, :cond_25

    .line 455
    .line 456
    const/4 v3, 0x1

    .line 457
    if-eq v13, v3, :cond_24

    .line 458
    .line 459
    if-eq v13, v2, :cond_23

    .line 460
    .line 461
    if-eq v13, v7, :cond_22

    .line 462
    .line 463
    const/4 v4, 0x4

    .line 464
    if-eq v13, v4, :cond_21

    .line 465
    .line 466
    const/4 v4, 0x5

    .line 467
    if-eq v13, v4, :cond_27

    .line 468
    .line 469
    iget v4, v1, Lׅ/wv;->x:F

    .line 470
    .line 471
    sget-object v7, Lׅ/b40;->j:Lׅ/s50;

    .line 472
    .line 473
    invoke-virtual {v7, v4}, Lׅ/t50;->у(F)V

    .line 474
    .line 475
    .line 476
    goto :goto_11

    .line 477
    :cond_21
    iget v4, v1, Lׅ/wv;->x:F

    .line 478
    .line 479
    sget-object v7, Lׅ/b40;->j:Lׅ/s50;

    .line 480
    .line 481
    invoke-virtual {v7, v4}, Lׅ/t50;->у(F)V

    .line 482
    .line 483
    .line 484
    goto :goto_11

    .line 485
    :cond_22
    iget v4, v1, Lׅ/wv;->x:F

    .line 486
    .line 487
    sget-object v7, Lׅ/b40;->i:Lׅ/s50;

    .line 488
    .line 489
    invoke-virtual {v7, v4}, Lׅ/t50;->у(F)V

    .line 490
    .line 491
    .line 492
    goto :goto_11

    .line 493
    :cond_23
    iget v4, v1, Lׅ/wv;->x:F

    .line 494
    .line 495
    sget-object v7, Lׅ/b40;->h:Lׅ/s50;

    .line 496
    .line 497
    invoke-virtual {v7, v4}, Lׅ/t50;->у(F)V

    .line 498
    .line 499
    .line 500
    goto :goto_11

    .line 501
    :cond_24
    iget v4, v1, Lׅ/wv;->x:F

    .line 502
    .line 503
    sget-object v7, Lׅ/b40;->f:Lׅ/s50;

    .line 504
    .line 505
    invoke-virtual {v7, v4}, Lׅ/t50;->у(F)V

    .line 506
    .line 507
    .line 508
    goto :goto_11

    .line 509
    :cond_25
    const/4 v3, 0x1

    .line 510
    iget v4, v1, Lׅ/wv;->x:F

    .line 511
    .line 512
    sget-object v7, Lׅ/b40;->g:Lׅ/s50;

    .line 513
    .line 514
    invoke-virtual {v7, v4}, Lׅ/t50;->у(F)V

    .line 515
    .line 516
    .line 517
    goto :goto_11

    .line 518
    :cond_26
    const/4 v3, 0x1

    .line 519
    :cond_27
    :goto_11
    iget-object v4, v1, Lׅ/wv;->о:Lׅ/e92;

    .line 520
    .line 521
    invoke-interface {v4, v8}, Lׅ/e92;->у(I)V

    .line 522
    .line 523
    .line 524
    if-eqz v9, :cond_28

    .line 525
    .line 526
    move v14, v12

    .line 527
    move/from16 v18, v13

    .line 528
    .line 529
    move-object v13, v9

    .line 530
    invoke-virtual/range {v13 .. v21}, Lׅ/u21;->Z(IIZZIZZZ)V

    .line 531
    .line 532
    .line 533
    goto :goto_12

    .line 534
    :cond_28
    move v14, v12

    .line 535
    :goto_12
    if-nez v11, :cond_29

    .line 536
    .line 537
    iget-object v4, v1, Lׅ/wv;->О:Lׅ/p11;

    .line 538
    .line 539
    if-eqz v4, :cond_29

    .line 540
    .line 541
    iget-object v7, v4, Lׅ/p11;->y:Lׅ/r11;

    .line 542
    .line 543
    if-eqz v7, :cond_29

    .line 544
    .line 545
    iget-object v4, v4, Lׅ/p11;->x:Landroid/media/session/MediaController;

    .line 546
    .line 547
    if-eqz v4, :cond_29

    .line 548
    .line 549
    const/16 v7, 0x8

    .line 550
    .line 551
    invoke-virtual {v4, v14, v7}, Landroid/media/session/MediaController;->setVolumeTo(II)V

    .line 552
    .line 553
    .line 554
    :cond_29
    if-nez v5, :cond_2b

    .line 555
    .line 556
    sget-object v4, Lׅ/c40;->O:Lׅ/xu1;

    .line 557
    .line 558
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 559
    .line 560
    if-nez v4, :cond_2a

    .line 561
    .line 562
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 563
    .line 564
    const/16 v5, 0x15

    .line 565
    .line 566
    if-ne v4, v5, :cond_2b

    .line 567
    .line 568
    iget-object v4, v1, Lׅ/wv;->О:Lׅ/p11;

    .line 569
    .line 570
    if-eqz v4, :cond_2b

    .line 571
    .line 572
    iget-object v4, v4, Lׅ/p11;->y:Lׅ/r11;

    .line 573
    .line 574
    if-eqz v4, :cond_2b

    .line 575
    .line 576
    :cond_2a
    const/4 v5, 0x1

    .line 577
    goto :goto_13

    .line 578
    :cond_2b
    const/4 v5, 0x0

    .line 579
    :goto_13
    if-nez v21, :cond_2f

    .line 580
    .line 581
    iget-object v4, v1, Lׅ/wv;->P:Lׅ/p41;

    .line 582
    .line 583
    iget-object v4, v4, Lׅ/p41;->Р:Lׅ/g92;

    .line 584
    .line 585
    iget-boolean v4, v4, Lׅ/g92;->H:Z

    .line 586
    .line 587
    if-eqz v4, :cond_2f

    .line 588
    .line 589
    if-nez v17, :cond_2f

    .line 590
    .line 591
    and-int/lit16 v4, v6, 0x200

    .line 592
    .line 593
    if-eqz v4, :cond_2c

    .line 594
    .line 595
    const/4 v4, 0x1

    .line 596
    goto :goto_14

    .line 597
    :cond_2c
    const/4 v4, 0x0

    .line 598
    :goto_14
    iget-boolean v6, v1, Lׅ/wv;->р:Z

    .line 599
    .line 600
    if-nez v6, :cond_2d

    .line 601
    .line 602
    if-eqz v4, :cond_2e

    .line 603
    .line 604
    :cond_2d
    if-nez v5, :cond_2e

    .line 605
    .line 606
    goto :goto_15

    .line 607
    :cond_2e
    const/4 v3, 0x0

    .line 608
    :goto_15
    iget-object v4, v1, Lׅ/wv;->о:Lׅ/e92;

    .line 609
    .line 610
    invoke-interface {v4, v8, v3}, Lׅ/e92;->y(II)V

    .line 611
    .line 612
    .line 613
    :cond_2f
    if-eqz v5, :cond_31

    .line 614
    .line 615
    iget-object v3, v1, Lׅ/wv;->p:Lׅ/j92;

    .line 616
    .line 617
    if-eqz v3, :cond_31

    .line 618
    .line 619
    if-ltz v0, :cond_30

    .line 620
    .line 621
    move v12, v0

    .line 622
    goto :goto_16

    .line 623
    :cond_30
    move v12, v14

    .line 624
    :goto_16
    iput v12, v3, Lׅ/j92;->H:I

    .line 625
    .line 626
    iget-object v0, v3, Lׅ/j92;->x:Lׅ/x8;

    .line 627
    .line 628
    invoke-virtual {v0, v2, v14, v15}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 633
    .line 634
    .line 635
    :cond_31
    return-void

    .line 636
    :goto_17
    monitor-exit v14

    .line 637
    throw v0
.end method

.method public final у()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/wv;->P:Lׅ/p41;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/p41;->Р:Lׅ/g92;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance v0, Lׅ/qn;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :pswitch_0
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/16 v1, 0x1e1

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p0, v0, v1, v2}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 26
    .line 27
    .line 28
    :pswitch_1
    return-void

    .line 29
    :pswitch_2
    invoke-virtual {p0}, Lׅ/wv;->х()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Lׅ/wv;->K(I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final х()I
    .locals 2

    .line 1
    sget-object v0, Lׅ/b40;->e:Lׅ/av1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-gt v1, v0, :cond_0

    .line 7
    .line 8
    const/16 v1, 0x66

    .line 9
    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    iget v0, p0, Lׅ/wv;->Р:I

    .line 16
    .line 17
    if-lez v0, :cond_1

    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    iget v0, p0, Lׅ/wv;->H:I

    .line 21
    .line 22
    return v0
.end method
