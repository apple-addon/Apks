.class public final Lׅ/z01;
.super Landroid/os/Handler;
.source "_"


# static fields
.field public static final x:I

.field public static final y:I


# instance fields
.field public final A:Lׅ/v11;

.field public final B:Lׅ/dh;

.field public X:Z

.field public volatile А:I

.field public В:Z

.field public final Х:Lׅ/i7;

.field public х:I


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
    const/16 v0, 0xdac

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x1388

    .line 11
    .line 12
    :goto_0
    sput v0, Lׅ/z01;->x:I

    .line 13
    .line 14
    div-int/lit16 v0, v0, 0x1f4

    .line 15
    .line 16
    sput v0, Lׅ/z01;->y:I

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerService;Landroid/os/Looper;Landroid/media/AudioManager;Lׅ/v11;Z)V
    .locals 1

    .line 1
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, -0x1

    .line 5
    iput p2, p0, Lׅ/z01;->А:I

    .line 6
    .line 7
    iput-object p4, p0, Lׅ/z01;->A:Lׅ/v11;

    .line 8
    .line 9
    iput-boolean p5, p0, Lׅ/z01;->X:Z

    .line 10
    .line 11
    new-instance p2, Lׅ/r0;

    .line 12
    .line 13
    const/4 p4, 0x1

    .line 14
    invoke-direct {p2, p4, p0}, Lׅ/r0;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v0, 0x22

    .line 24
    .line 25
    if-lt p5, v0, :cond_0

    .line 26
    .line 27
    new-instance p5, Lׅ/t41;

    .line 28
    .line 29
    invoke-direct {p5, p4, p2}, Lׅ/t41;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p5, Lׅ/fh;

    .line 34
    .line 35
    invoke-direct {p5, p4, p2}, Lׅ/fh;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iput-object p5, p0, Lׅ/z01;->B:Lׅ/dh;

    .line 39
    .line 40
    new-instance p2, Lׅ/i7;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p2, p1, p3, p5}, Lׅ/i7;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Lׅ/dh;)V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, Lׅ/z01;->Х:Lׅ/i7;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/z01;->Х:Lׅ/i7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/i7;->A()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/z01;->В:Z

    .line 8
    .line 9
    iput v0, p0, Lׅ/z01;->х:I

    .line 10
    .line 11
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 11

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v1, :cond_15

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq p1, v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_7

    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lׅ/z01;->B:Lׅ/dh;

    .line 12
    .line 13
    invoke-interface {p1}, Lׅ/dh;->B()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    :try_start_0
    iget-object p1, p0, Lׅ/z01;->Х:Lׅ/i7;

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/i7;->Х()I

    .line 22
    .line 23
    .line 24
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    const-string v0, "PSAbsVolWatcher"

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-static {v0, p1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 p1, -0x1

    .line 39
    :goto_0
    iget v0, p0, Lׅ/z01;->А:I

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, -0x3

    .line 43
    if-eq p1, v0, :cond_d

    .line 44
    .line 45
    iput p1, p0, Lׅ/z01;->А:I

    .line 46
    .line 47
    iget-object v5, p0, Lׅ/z01;->A:Lׅ/v11;

    .line 48
    .line 49
    if-eqz v5, :cond_d

    .line 50
    .line 51
    iget-object v0, v5, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 52
    .line 53
    if-nez v0, :cond_2

    .line 54
    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :cond_2
    iget-boolean v6, v5, Lׅ/v11;->A:Z

    .line 58
    .line 59
    if-nez v6, :cond_3

    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :cond_3
    invoke-virtual {v0}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    iget-wide v6, v6, Lׅ/p41;->В:J

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/auris/audioplayer/processing/Pipeline2;->p()Lׅ/t01;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget v8, v0, Lׅ/t01;->B:I

    .line 74
    .line 75
    if-eq v8, v2, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    iget-object v9, v0, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 79
    .line 80
    iget-object v9, v9, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v8}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    iget-object v10, v0, Lׅ/t01;->А:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v9, v8, v10}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    iget-object v9, v8, Lׅ/j30;->a:Lׅ/ti0;

    .line 93
    .line 94
    iget v10, v9, Lׅ/qg0;->А:I

    .line 95
    .line 96
    if-eq p1, v10, :cond_5

    .line 97
    .line 98
    invoke-virtual {v9, p1}, Lׅ/qg0;->у(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8, v3}, Lׅ/y40;->С(Z)V

    .line 102
    .line 103
    .line 104
    :cond_5
    :goto_1
    iget-object v8, v5, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 105
    .line 106
    iget-object v8, v8, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 107
    .line 108
    iget v8, v8, Lׅ/c21;->р:I

    .line 109
    .line 110
    if-eq v8, v2, :cond_6

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_6
    sget-object v2, Lׅ/b40;->Н:Lׅ/xu1;

    .line 114
    .line 115
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 116
    .line 117
    if-nez v2, :cond_7

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_7
    sget-object v2, Lׅ/b40;->H:Lׅ/xu1;

    .line 121
    .line 122
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 123
    .line 124
    if-nez v2, :cond_8

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_8
    const-wide/16 v8, 0x90

    .line 128
    .line 129
    and-long/2addr v6, v8

    .line 130
    const-wide/16 v8, 0x0

    .line 131
    .line 132
    cmp-long v2, v6, v8

    .line 133
    .line 134
    if-eqz v2, :cond_9

    .line 135
    .line 136
    const/4 v2, 0x1

    .line 137
    goto :goto_2

    .line 138
    :cond_9
    const/4 v2, 0x0

    .line 139
    :goto_2
    if-nez v2, :cond_a

    .line 140
    .line 141
    iget v0, v0, Lׅ/t01;->y:I

    .line 142
    .line 143
    and-int/2addr v0, v1

    .line 144
    if-eqz v0, :cond_a

    .line 145
    .line 146
    const/4 v0, 0x1

    .line 147
    goto :goto_3

    .line 148
    :cond_a
    const/4 v0, 0x0

    .line 149
    :goto_3
    if-eq p1, v1, :cond_b

    .line 150
    .line 151
    if-ne p1, v4, :cond_c

    .line 152
    .line 153
    :cond_b
    if-eqz v2, :cond_c

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_c
    if-nez p1, :cond_d

    .line 157
    .line 158
    if-eqz v0, :cond_d

    .line 159
    .line 160
    :goto_4
    const/4 v7, 0x0

    .line 161
    const-string v6, "handleAbsVolChanged"

    .line 162
    .line 163
    const/4 v8, 0x1

    .line 164
    const/4 v9, 0x1

    .line 165
    const/4 v10, 0x1

    .line 166
    invoke-virtual/range {v5 .. v10}, Lׅ/v11;->H(Ljava/lang/String;Lׅ/p01;ZZZ)V

    .line 167
    .line 168
    .line 169
    :cond_d
    :goto_5
    iget v0, p0, Lׅ/z01;->х:I

    .line 170
    .line 171
    if-lez v0, :cond_14

    .line 172
    .line 173
    if-ne p1, v4, :cond_e

    .line 174
    .line 175
    const/4 v3, 0x1

    .line 176
    :cond_e
    if-eq p1, v1, :cond_12

    .line 177
    .line 178
    if-eqz v3, :cond_f

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_f
    if-nez p1, :cond_11

    .line 182
    .line 183
    iget-boolean p1, p0, Lׅ/z01;->В:Z

    .line 184
    .line 185
    if-eqz p1, :cond_10

    .line 186
    .line 187
    invoke-virtual {p0}, Lׅ/z01;->B()V

    .line 188
    .line 189
    .line 190
    goto :goto_7

    .line 191
    :cond_10
    invoke-virtual {p0}, Lׅ/z01;->В()V

    .line 192
    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_11
    invoke-virtual {p0}, Lׅ/z01;->В()V

    .line 196
    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_12
    :goto_6
    iput-boolean v1, p0, Lׅ/z01;->В:Z

    .line 200
    .line 201
    if-nez v3, :cond_13

    .line 202
    .line 203
    invoke-virtual {p0}, Lׅ/z01;->В()V

    .line 204
    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_13
    invoke-virtual {p0}, Lׅ/z01;->B()V

    .line 208
    .line 209
    .line 210
    goto :goto_7

    .line 211
    :cond_14
    invoke-virtual {p0}, Lׅ/z01;->B()V

    .line 212
    .line 213
    .line 214
    :goto_7
    return-void

    .line 215
    :cond_15
    invoke-virtual {p0}, Lׅ/z01;->А()V

    .line 216
    .line 217
    .line 218
    return-void
.end method

.method public final А()V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 3
    .line 4
    .line 5
    iget-boolean v1, p0, Lׅ/z01;->X:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    sget-wide v1, Lcom/auris/audioplayer/player/bt/BTReceiver;->А:J

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    sget v5, Lׅ/z01;->x:I

    .line 14
    .line 15
    cmp-long v6, v1, v3

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    sget-wide v3, Lcom/auris/audioplayer/player/bt/BTReceiver;->А:J

    .line 24
    .line 25
    sub-long/2addr v1, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    int-to-long v1, v5

    .line 28
    :goto_0
    int-to-long v3, v5

    .line 29
    cmp-long v5, v1, v3

    .line 30
    .line 31
    if-gtz v5, :cond_1

    .line 32
    .line 33
    long-to-int v2, v1

    .line 34
    add-int/lit16 v2, v2, 0xfa

    .line 35
    .line 36
    div-int/lit16 v2, v2, 0x1f4

    .line 37
    .line 38
    sget v1, Lׅ/z01;->y:I

    .line 39
    .line 40
    invoke-static {v2, v0, v1}, Lcom/auris/utils/Utils;->у(III)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v1, 0x2

    .line 46
    :goto_1
    iput v1, p0, Lׅ/z01;->х:I

    .line 47
    .line 48
    add-int/lit8 v1, v1, -0x1

    .line 49
    .line 50
    const/4 v2, 0x7

    .line 51
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 52
    .line 53
    .line 54
    const-wide/16 v1, 0x1f4

    .line 55
    .line 56
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/z01;->х:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/z01;->х:I

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    const-wide/16 v1, 0x1f4

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lׅ/z01;->B()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
