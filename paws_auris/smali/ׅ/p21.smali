.class public final Lׅ/p21;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static О:Z


# instance fields
.field public final A:Lcom/auris/widget/MsgBus;

.field public final B:Lׅ/v11;

.field public H:I

.field public K:I

.field public P:Z

.field public X:Lׅ/pi1;

.field public p:Z

.field public x:Lׅ/z11;

.field public y:Lׅ/r21;

.field public final А:Lׅ/k21;

.field public final В:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public volatile К:Lׅ/z22;

.field public Н:Z

.field public Р:Z

.field public Х:Lׅ/s11;

.field public р:Z

.field public у:Lׅ/r21;

.field public final х:Lׅ/mg1;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/v11;Lׅ/k21;Lcom/auris/widget/MsgBus;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/p21;->А:Lׅ/k21;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/p21;->A:Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 13
    .line 14
    instance-of p2, p1, Landroid/app/Application;

    .line 15
    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    const-string p2, "RestLibrary"

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lׅ/mg1;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iput-object p1, p0, Lׅ/p21;->х:Lׅ/mg1;

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    iput-boolean p1, p0, Lׅ/p21;->P:Z

    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public static X(Lׅ/p21;ZZI)V
    .locals 15

    .line 1
    and-int/lit8 v1, p3, 0x1

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    const/4 v8, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move/from16 v8, p1

    .line 9
    .line 10
    :goto_0
    and-int/lit8 v1, p3, 0x2

    .line 11
    .line 12
    const/4 v9, 0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const/4 v1, 0x1

    .line 18
    :goto_1
    const/4 v2, 0x4

    .line 19
    and-int/lit8 v3, p3, 0x4

    .line 20
    .line 21
    if-eqz v3, :cond_2

    .line 22
    .line 23
    const/4 v10, 0x0

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move/from16 v10, p2

    .line 26
    .line 27
    :goto_2
    iget-object v3, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 28
    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_3
    iget-object v11, p0, Lׅ/p21;->A:Lcom/auris/widget/MsgBus;

    .line 34
    .line 35
    iget-object v4, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 36
    .line 37
    iget-object v12, v4, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 38
    .line 39
    const v13, 0x7f0d0389

    .line 40
    .line 41
    .line 42
    const/4 v14, 0x0

    .line 43
    if-eqz v1, :cond_7

    .line 44
    .line 45
    if-eqz v12, :cond_7

    .line 46
    .line 47
    invoke-virtual {v3}, Lׅ/pi1;->getTrack()Lׅ/z22;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_7

    .line 52
    .line 53
    invoke-interface {v11, v13, v7, v7, v14}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget v3, v12, Lcom/auris/audioplayer/processing/Pipeline2;->y:I

    .line 57
    .line 58
    if-eq v3, v9, :cond_4

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    const-string v6, "onPausedResumed"

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    const/4 v2, 0x2

    .line 65
    const/4 v3, 0x0

    .line 66
    const/16 v4, 0x4800

    .line 67
    .line 68
    move-object v0, p0

    .line 69
    invoke-virtual/range {v0 .. v6}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 70
    .line 71
    .line 72
    iput-boolean v7, p0, Lׅ/p21;->Р:Z

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v3, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 76
    .line 77
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 78
    .line 79
    iget-boolean v4, v3, Lׅ/o21;->К:Z

    .line 80
    .line 81
    if-eqz v4, :cond_5

    .line 82
    .line 83
    invoke-virtual {v3}, Lׅ/o21;->А()V

    .line 84
    .line 85
    .line 86
    :cond_5
    iget-boolean v1, v1, Lׅ/z22;->e:Z

    .line 87
    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    const/4 v2, 0x5

    .line 91
    :cond_6
    invoke-virtual {v12, v2}, Lcom/auris/audioplayer/processing/Pipeline2;->g(I)V

    .line 92
    .line 93
    .line 94
    iput-boolean v9, p0, Lׅ/p21;->Р:Z

    .line 95
    .line 96
    :goto_3
    const/4 v1, 0x1

    .line 97
    const/4 v2, 0x1

    .line 98
    goto :goto_4

    .line 99
    :cond_7
    const/4 v1, 0x0

    .line 100
    const/4 v2, 0x0

    .line 101
    :goto_4
    if-nez v1, :cond_8

    .line 102
    .line 103
    invoke-interface {v11, v13, v7, v7, v14}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_8
    if-eqz v8, :cond_9

    .line 107
    .line 108
    invoke-virtual {p0, v9, v7}, Lׅ/p21;->o(IZ)V

    .line 109
    .line 110
    .line 111
    :cond_9
    iget v1, p0, Lׅ/p21;->H:I

    .line 112
    .line 113
    if-eqz v1, :cond_a

    .line 114
    .line 115
    iput v7, p0, Lׅ/p21;->H:I

    .line 116
    .line 117
    iget-object v1, p0, Lׅ/p21;->А:Lׅ/k21;

    .line 118
    .line 119
    const/16 v3, 0x16

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 122
    .line 123
    .line 124
    :cond_a
    if-eqz v12, :cond_b

    .line 125
    .line 126
    if-nez v2, :cond_b

    .line 127
    .line 128
    if-nez v10, :cond_b

    .line 129
    .line 130
    iget-object v1, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 131
    .line 132
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 133
    .line 134
    invoke-virtual {v1}, Lׅ/o21;->А()V

    .line 135
    .line 136
    .line 137
    const/4 v1, 0x3

    .line 138
    invoke-virtual {v12, v1}, Lcom/auris/audioplayer/processing/Pipeline2;->g(I)V

    .line 139
    .line 140
    .line 141
    :cond_b
    iget-object v1, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 142
    .line 143
    invoke-virtual {p0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    if-nez v2, :cond_c

    .line 148
    .line 149
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 150
    .line 151
    const v3, 0x7f0d0097

    .line 152
    .line 153
    .line 154
    invoke-interface {v2, v3, v7, v7, v14}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 158
    .line 159
    if-eqz v2, :cond_c

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->у()I

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    const/4 v4, 0x2

    .line 166
    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 167
    .line 168
    .line 169
    const/4 v5, -0x1

    .line 170
    invoke-virtual {v2, v4, v7, v5, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    int-to-long v3, v3

    .line 175
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 176
    .line 177
    .line 178
    :cond_c
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 179
    .line 180
    invoke-virtual {v0, v7}, Lׅ/f11;->B(Z)V

    .line 181
    .line 182
    .line 183
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 184
    .line 185
    iget-boolean v1, v0, Lׅ/an;->A:Z

    .line 186
    .line 187
    if-eqz v1, :cond_d

    .line 188
    .line 189
    invoke-virtual {v0}, Lׅ/an;->В()V

    .line 190
    .line 191
    .line 192
    :cond_d
    :goto_5
    return-void
.end method


# virtual methods
.method public final A(Z)Z
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v9, "PSTrackManager"

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-boolean v2, v1, Lׅ/p21;->P:Z

    .line 8
    .line 9
    const/4 v10, 0x0

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    sget-object v2, Lׅ/pj1;->A:Lׅ/qq;

    .line 13
    .line 14
    iget-object v3, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 15
    .line 16
    monitor-enter v2

    .line 17
    :try_start_0
    sget-object v4, Lׅ/pj1;->Х:[Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {v3}, Lׅ/qq;->X(Landroid/content/Context;)[Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    sput-object v4, Lׅ/pj1;->Х:[Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    :goto_0
    monitor-exit v2

    .line 29
    array-length v2, v4

    .line 30
    if-lez v2, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v20, 0x0

    .line 34
    .line 35
    goto/16 :goto_13

    .line 36
    .line 37
    :catchall_0
    move-exception v0

    .line 38
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v0

    .line 40
    :cond_2
    :goto_1
    iget-object v2, v1, Lׅ/p21;->B:Lׅ/v11;

    .line 41
    .line 42
    invoke-virtual {v2}, Lׅ/v11;->y()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const/4 v11, 0x0

    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    const-string v0, "playWhatInNp no pipeline"

    .line 50
    .line 51
    invoke-static {v9, v0, v11}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    return v10

    .line 55
    :cond_3
    const/4 v12, 0x1

    .line 56
    if-nez p1, :cond_4

    .line 57
    .line 58
    invoke-virtual {v1}, Lׅ/p21;->Х()Lׅ/z22;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_4

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    if-eqz p1, :cond_5

    .line 66
    .line 67
    invoke-virtual {v1, v10, v12}, Lׅ/p21;->o(IZ)V

    .line 68
    .line 69
    .line 70
    iget-object v2, v1, Lׅ/p21;->X:Lׅ/pi1;

    .line 71
    .line 72
    if-eqz v2, :cond_5

    .line 73
    .line 74
    invoke-virtual {v2}, Lׅ/pi1;->close()V

    .line 75
    .line 76
    .line 77
    :cond_5
    iget-object v13, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 78
    .line 79
    const-string v2, "PSTrackManager"

    .line 80
    .line 81
    const-string v3, "loadState() bad uri="

    .line 82
    .line 83
    iget-object v14, v1, Lׅ/p21;->X:Lׅ/pi1;

    .line 84
    .line 85
    if-nez v14, :cond_6

    .line 86
    .line 87
    goto/16 :goto_e

    .line 88
    .line 89
    :cond_6
    iget-object v4, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 90
    .line 91
    iget-object v5, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 92
    .line 93
    if-eqz v4, :cond_7

    .line 94
    .line 95
    iget-object v4, v4, Lׅ/r21;->В:Lׅ/z22;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_7
    if-eqz v5, :cond_8

    .line 99
    .line 100
    iget-object v4, v5, Lׅ/r21;->В:Lׅ/z22;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_8
    move-object v4, v11

    .line 104
    :goto_2
    if-eqz v4, :cond_b

    .line 105
    .line 106
    iget-boolean v5, v1, Lׅ/p21;->Н:Z

    .line 107
    .line 108
    if-eqz v5, :cond_b

    .line 109
    .line 110
    invoke-virtual {v4}, Lׅ/z22;->p()Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_b

    .line 115
    .line 116
    invoke-virtual {v4, v12}, Lׅ/z22;->В(Z)Landroid/net/Uri$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 121
    .line 122
    .line 123
    move-result-object v15

    .line 124
    if-eqz v15, :cond_b

    .line 125
    .line 126
    const/16 v18, 0x0

    .line 127
    .line 128
    const/16 v19, 0x0

    .line 129
    .line 130
    const/16 v16, 0x0

    .line 131
    .line 132
    const/16 v17, -0x1

    .line 133
    .line 134
    invoke-virtual/range {v14 .. v19}, Lׅ/pi1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-lez v5, :cond_b

    .line 139
    .line 140
    invoke-virtual {v14}, Lׅ/pi1;->getTrack()Lׅ/z22;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    if-eqz v5, :cond_a

    .line 145
    .line 146
    if-ne v5, v4, :cond_9

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_9
    invoke-virtual {v1, v10}, Lׅ/p21;->K(I)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_b

    .line 154
    .line 155
    :goto_3
    return v12

    .line 156
    :cond_a
    const-string v4, "npd track is null"

    .line 157
    .line 158
    invoke-static {v2, v4}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    :cond_b
    :try_start_2
    sget-object v4, Lׅ/x11;->Н:Lׅ/yn0;

    .line 162
    .line 163
    iget-wide v4, v4, Lׅ/zn0;->B:J

    .line 164
    .line 165
    const-wide/16 v6, -0x2

    .line 166
    .line 167
    cmp-long v8, v4, v6

    .line 168
    .line 169
    if-nez v8, :cond_c

    .line 170
    .line 171
    const/4 v6, 0x1

    .line 172
    goto :goto_4

    .line 173
    :cond_c
    const/4 v6, 0x0

    .line 174
    :goto_4
    sget-object v7, Lׅ/x11;->О:Lׅ/ey1;

    .line 175
    .line 176
    iget-object v7, v7, Lׅ/fy1;->А:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 177
    .line 178
    if-nez v7, :cond_d

    .line 179
    .line 180
    :goto_5
    iput-boolean v12, v1, Lׅ/p21;->Н:Z

    .line 181
    .line 182
    goto/16 :goto_e

    .line 183
    .line 184
    :cond_d
    const-wide/16 v15, 0x0

    .line 185
    .line 186
    cmp-long v8, v4, v15

    .line 187
    .line 188
    if-nez v8, :cond_e

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_e
    :try_start_3
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    if-eqz v7, :cond_1d

    .line 196
    .line 197
    if-nez v6, :cond_f

    .line 198
    .line 199
    iget-object v8, v1, Lׅ/p21;->х:Lׅ/mg1;

    .line 200
    .line 201
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v7}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v15

    .line 208
    invoke-static {v8, v15}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 209
    .line 210
    .line 211
    move-result-object v8

    .line 212
    invoke-static {v8}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    if-nez v8, :cond_f

    .line 217
    .line 218
    goto/16 :goto_d

    .line 219
    .line 220
    :goto_6
    const/4 v4, 0x1

    .line 221
    goto/16 :goto_14

    .line 222
    .line 223
    :catchall_1
    move-exception v0

    .line 224
    goto :goto_6

    .line 225
    :cond_f
    sget-object v8, Lׅ/x11;->P:Lׅ/pg0;

    .line 226
    .line 227
    iget v8, v8, Lׅ/qg0;->А:I

    .line 228
    .line 229
    sget-object v15, Lׅ/x11;->p:Lׅ/pg0;

    .line 230
    .line 231
    iget v15, v15, Lׅ/qg0;->А:I

    .line 232
    .line 233
    sget-object v11, Lׅ/x11;->H:Lׅ/pg0;

    .line 234
    .line 235
    iget v11, v11, Lׅ/qg0;->А:I

    .line 236
    .line 237
    sget-object v10, Lׅ/x11;->Р:Lׅ/pg0;

    .line 238
    .line 239
    iget v10, v10, Lׅ/qg0;->А:I

    .line 240
    .line 241
    sget-object v12, Lׅ/x11;->р:Lׅ/pg0;

    .line 242
    .line 243
    iget v12, v12, Lׅ/qg0;->А:I

    .line 244
    .line 245
    invoke-virtual {v13, v10}, Lcom/auris/audioplayer/player/PlayerServiceCore;->x(I)V

    .line 246
    .line 247
    .line 248
    move-wide/from16 v16, v4

    .line 249
    .line 250
    const/4 v4, 0x2

    .line 251
    if-eq v10, v4, :cond_10

    .line 252
    .line 253
    const/4 v10, 0x2

    .line 254
    :cond_10
    invoke-virtual {v14}, Lׅ/pi1;->getRepeatMode()I

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    invoke-virtual {v14}, Lׅ/pi1;->getShuffleMode()I

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    invoke-virtual {v14, v12}, Lׅ/pi1;->setRepeatMode(I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v14, v15}, Lׅ/pi1;->setShuffleMode(I)Z

    .line 266
    .line 267
    .line 268
    if-ne v5, v12, :cond_11

    .line 269
    .line 270
    if-ne v4, v15, :cond_11

    .line 271
    .line 272
    sget-boolean v4, Lׅ/p21;->О:Z

    .line 273
    .line 274
    if-nez v4, :cond_12

    .line 275
    .line 276
    :cond_11
    const/4 v4, 0x1

    .line 277
    invoke-virtual {v1, v4, v4}, Lׅ/p21;->c(ZZ)V

    .line 278
    .line 279
    .line 280
    :cond_12
    if-nez v6, :cond_14

    .line 281
    .line 282
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    invoke-static/range {v16 .. v17}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-virtual {v4, v5}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    const/4 v5, -0x1

    .line 295
    if-eq v8, v5, :cond_13

    .line 296
    .line 297
    const-string v5, "pos"

    .line 298
    .line 299
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    invoke-virtual {v4, v5, v8}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 304
    .line 305
    .line 306
    :cond_13
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    move-object v15, v4

    .line 311
    goto :goto_7

    .line 312
    :cond_14
    move-object v15, v7

    .line 313
    :goto_7
    if-nez v15, :cond_16

    .line 314
    .line 315
    new-instance v4, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    const-string v3, " isRaw="

    .line 324
    .line 325
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    new-instance v4, Ljava/lang/Exception;

    .line 336
    .line 337
    invoke-direct {v4}, Ljava/lang/Exception;-><init>()V

    .line 338
    .line 339
    .line 340
    invoke-static {v2, v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 341
    .line 342
    .line 343
    const/4 v4, 0x1

    .line 344
    :cond_15
    :goto_8
    iput-boolean v4, v1, Lׅ/p21;->Н:Z

    .line 345
    .line 346
    goto/16 :goto_e

    .line 347
    .line 348
    :cond_16
    if-eqz v10, :cond_17

    .line 349
    .line 350
    const/4 v4, 0x1

    .line 351
    if-eq v10, v4, :cond_18

    .line 352
    .line 353
    const/4 v2, 0x2

    .line 354
    if-eq v10, v2, :cond_17

    .line 355
    .line 356
    const/16 v18, 0x0

    .line 357
    .line 358
    const/16 v19, 0x0

    .line 359
    .line 360
    const/16 v16, 0x0

    .line 361
    .line 362
    const/16 v17, -0x1

    .line 363
    .line 364
    :try_start_4
    invoke-virtual/range {v14 .. v19}, Lׅ/pi1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 365
    .line 366
    .line 367
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 368
    if-lez v2, :cond_15

    .line 369
    .line 370
    iput-boolean v4, v1, Lׅ/p21;->Н:Z

    .line 371
    .line 372
    return v4

    .line 373
    :cond_17
    move v4, v10

    .line 374
    move v5, v11

    .line 375
    move-object v2, v15

    .line 376
    goto :goto_a

    .line 377
    :cond_18
    move-object v2, v15

    .line 378
    :try_start_5
    const-string v8, "loadState"

    .line 379
    .line 380
    const/4 v3, 0x0

    .line 381
    const/4 v6, 0x0

    .line 382
    const/4 v7, 0x0

    .line 383
    move v4, v10

    .line 384
    move v5, v11

    .line 385
    invoke-virtual/range {v1 .. v8}, Lׅ/p21;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 386
    .line 387
    .line 388
    move-result v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 389
    if-eqz v2, :cond_19

    .line 390
    .line 391
    const/4 v1, 0x1

    .line 392
    goto :goto_9

    .line 393
    :cond_19
    const/4 v1, 0x0

    .line 394
    :goto_9
    move v2, v1

    .line 395
    move-object/from16 v1, p0

    .line 396
    .line 397
    goto :goto_b

    .line 398
    :catchall_2
    move-exception v0

    .line 399
    const/4 v4, 0x1

    .line 400
    move-object/from16 v1, p0

    .line 401
    .line 402
    goto/16 :goto_14

    .line 403
    .line 404
    :goto_a
    :try_start_6
    const-string v8, "loadState"
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 405
    .line 406
    const/4 v3, 0x0

    .line 407
    const/4 v6, 0x0

    .line 408
    const/4 v7, 0x0

    .line 409
    move-object/from16 v1, p0

    .line 410
    .line 411
    :try_start_7
    invoke-virtual/range {v1 .. v8}, Lׅ/p21;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    if-eqz v2, :cond_1a

    .line 416
    .line 417
    const/4 v2, 0x1

    .line 418
    goto :goto_b

    .line 419
    :cond_1a
    const/4 v2, 0x0

    .line 420
    :goto_b
    iget-object v3, v13, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 421
    .line 422
    invoke-virtual {v3}, Lׅ/p21;->Х()Lׅ/z22;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    iget-object v4, v13, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 427
    .line 428
    invoke-virtual {v4}, Lׅ/v11;->y()Z

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    if-eqz v5, :cond_1c

    .line 433
    .line 434
    if-eqz v3, :cond_1c

    .line 435
    .line 436
    invoke-virtual {v4}, Lׅ/v11;->Х()Lׅ/u21;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    if-nez v4, :cond_1b

    .line 441
    .line 442
    goto :goto_c

    .line 443
    :cond_1b
    iget-object v5, v13, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 444
    .line 445
    iget v6, v5, Lׅ/c21;->р:I

    .line 446
    .line 447
    iget-object v5, v5, Lׅ/c21;->О:Ljava/lang/String;

    .line 448
    .line 449
    const/4 v7, 0x1

    .line 450
    invoke-virtual {v4, v3, v6, v5, v7}, Lׅ/u21;->k(Lׅ/z22;ILjava/lang/String;Z)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 451
    .line 452
    .line 453
    :cond_1c
    :goto_c
    if-nez v2, :cond_1e

    .line 454
    .line 455
    :cond_1d
    :goto_d
    const/4 v4, 0x1

    .line 456
    goto :goto_8

    .line 457
    :cond_1e
    const/4 v4, 0x1

    .line 458
    iput-boolean v4, v1, Lׅ/p21;->Н:Z

    .line 459
    .line 460
    return v4

    .line 461
    :catchall_3
    move-exception v0

    .line 462
    move-object/from16 v1, p0

    .line 463
    .line 464
    goto/16 :goto_6

    .line 465
    .line 466
    :goto_e
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 467
    .line 468
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    iget-object v0, v1, Lׅ/p21;->х:Lׅ/mg1;

    .line 473
    .line 474
    invoke-virtual {v0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    invoke-virtual {v3}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    const-string v4, "folder_files._id"

    .line 483
    .line 484
    const-string v5, "folder_files.name"

    .line 485
    .line 486
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    const/4 v6, 0x0

    .line 491
    const-string v7, "folder_files._id LIMIT 1"

    .line 492
    .line 493
    const/4 v5, 0x0

    .line 494
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    if-eqz v2, :cond_20

    .line 499
    .line 500
    :try_start_8
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    if-eqz v3, :cond_1f

    .line 505
    .line 506
    const/4 v3, 0x0

    .line 507
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 508
    .line 509
    .line 510
    move-result-wide v4

    .line 511
    invoke-virtual {v0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    invoke-virtual {v0, v3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 532
    .line 533
    .line 534
    move-result-object v11
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 535
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 536
    .line 537
    .line 538
    move-object v2, v11

    .line 539
    goto :goto_12

    .line 540
    :catchall_4
    move-exception v0

    .line 541
    goto :goto_10

    .line 542
    :cond_1f
    :goto_f
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 543
    .line 544
    .line 545
    goto :goto_11

    .line 546
    :goto_10
    :try_start_9
    const-string v3, ""

    .line 547
    .line 548
    invoke-static {v9, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 549
    .line 550
    .line 551
    goto :goto_f

    .line 552
    :catchall_5
    move-exception v0

    .line 553
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 554
    .line 555
    .line 556
    throw v0

    .line 557
    :cond_20
    :goto_11
    const/4 v2, 0x0

    .line 558
    :goto_12
    if-eqz v2, :cond_1

    .line 559
    .line 560
    const/4 v7, 0x0

    .line 561
    const-string v8, "doSmartStateReload"

    .line 562
    .line 563
    const/4 v3, 0x0

    .line 564
    const/4 v4, 0x2

    .line 565
    const/4 v5, 0x0

    .line 566
    const/4 v6, 0x0

    .line 567
    invoke-virtual/range {v1 .. v8}, Lׅ/p21;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 568
    .line 569
    .line 570
    const/16 v21, 0x1

    .line 571
    .line 572
    return v21

    .line 573
    :goto_13
    return v20

    .line 574
    :goto_14
    iput-boolean v4, v1, Lׅ/p21;->Н:Z

    .line 575
    .line 576
    throw v0
.end method

.method public final B(Lׅ/r21;II)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_11

    .line 10
    .line 11
    :cond_0
    iget-object v3, v0, Lׅ/p21;->у:Lׅ/r21;

    .line 12
    .line 13
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    iget-object v3, v0, Lׅ/p21;->y:Lׅ/r21;

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    :cond_1
    iget-object v3, v0, Lׅ/p21;->y:Lׅ/r21;

    .line 28
    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    goto/16 :goto_11

    .line 32
    .line 33
    :cond_2
    const/high16 v3, 0xf0000

    .line 34
    .line 35
    and-int v3, p2, v3

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    iget-object v1, v1, Lׅ/r21;->В:Lׅ/z22;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    move-object v1, v4

    .line 44
    :goto_0
    if-nez p3, :cond_4

    .line 45
    .line 46
    const/16 v5, 0x1000

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    move/from16 v5, p3

    .line 50
    .line 51
    :goto_1
    iget-object v8, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 52
    .line 53
    iget-object v6, v8, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 54
    .line 55
    iget-boolean v6, v6, Lׅ/an;->A:Z

    .line 56
    .line 57
    const/high16 v7, 0x10000

    .line 58
    .line 59
    const/4 v10, 0x2

    .line 60
    const/4 v14, 0x0

    .line 61
    const/4 v15, 0x1

    .line 62
    if-eq v3, v7, :cond_7

    .line 63
    .line 64
    const/high16 v7, 0x40000

    .line 65
    .line 66
    if-eq v3, v7, :cond_7

    .line 67
    .line 68
    iput v14, v0, Lׅ/p21;->K:I

    .line 69
    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    invoke-virtual {v1}, Lׅ/z22;->p()Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_5

    .line 77
    .line 78
    const/16 p1, 0x7

    .line 79
    .line 80
    const/4 v4, 0x6

    .line 81
    :goto_2
    const/4 v9, 0x0

    .line 82
    const/16 v22, 0x1

    .line 83
    .line 84
    goto/16 :goto_b

    .line 85
    .line 86
    :cond_5
    const/high16 v4, 0x20000

    .line 87
    .line 88
    if-ne v3, v4, :cond_6

    .line 89
    .line 90
    if-nez v6, :cond_6

    .line 91
    .line 92
    const/16 p1, 0x7

    .line 93
    .line 94
    const/4 v4, 0x1

    .line 95
    goto :goto_2

    .line 96
    :cond_6
    const/16 p1, 0x7

    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    goto :goto_2

    .line 100
    :cond_7
    iget-object v3, v8, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 101
    .line 102
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    if-eqz v1, :cond_8

    .line 107
    .line 108
    iget-object v4, v1, Lׅ/z22;->у:Ljava/lang/String;

    .line 109
    .line 110
    :cond_8
    move-object/from16 v17, v4

    .line 111
    .line 112
    const v4, 0x7f08037c

    .line 113
    .line 114
    .line 115
    const/16 p1, 0x7

    .line 116
    .line 117
    if-eqz v1, :cond_9

    .line 118
    .line 119
    iget-object v9, v1, Lׅ/z22;->у:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v9}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    goto :goto_3

    .line 126
    :cond_9
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    :goto_3
    if-eqz v1, :cond_a

    .line 131
    .line 132
    iget-object v4, v1, Lׅ/z22;->у:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v4}, Lׅ/uh;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    goto :goto_4

    .line 139
    :cond_a
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    :goto_4
    const-wide/16 v18, 0x12c

    .line 144
    .line 145
    invoke-static/range {v18 .. v19}, Landroid/os/SystemClock;->sleep(J)V

    .line 146
    .line 147
    .line 148
    iget v12, v0, Lׅ/p21;->K:I

    .line 149
    .line 150
    add-int/2addr v12, v15

    .line 151
    iput v12, v0, Lׅ/p21;->K:I

    .line 152
    .line 153
    if-eqz v1, :cond_b

    .line 154
    .line 155
    const/16 v12, 0x80

    .line 156
    .line 157
    invoke-virtual {v1, v12, v14}, Lׅ/z22;->o(II)I

    .line 158
    .line 159
    .line 160
    :cond_b
    const v12, 0x7f080208

    .line 161
    .line 162
    .line 163
    const/16 v22, 0x1

    .line 164
    .line 165
    const v15, 0x7f0d015d

    .line 166
    .line 167
    .line 168
    if-eqz v1, :cond_c

    .line 169
    .line 170
    iget v11, v1, Lׅ/z22;->d:I

    .line 171
    .line 172
    invoke-static {v11}, Lׅ/u31;->g(I)Z

    .line 173
    .line 174
    .line 175
    move-result v11

    .line 176
    if-nez v11, :cond_13

    .line 177
    .line 178
    iget-boolean v11, v1, Lׅ/z22;->V:Z

    .line 179
    .line 180
    if-nez v11, :cond_13

    .line 181
    .line 182
    invoke-virtual {v1}, Lׅ/z22;->О()Z

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    if-eqz v11, :cond_c

    .line 187
    .line 188
    goto/16 :goto_8

    .line 189
    .line 190
    :cond_c
    if-eqz v17, :cond_12

    .line 191
    .line 192
    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    if-nez v11, :cond_d

    .line 197
    .line 198
    goto/16 :goto_7

    .line 199
    .line 200
    :cond_d
    iget-object v11, v8, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 201
    .line 202
    invoke-virtual {v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->K()Lׅ/sl1;

    .line 203
    .line 204
    .line 205
    move-result-object v19

    .line 206
    const-wide/high16 v20, -0x8000000000000000L

    .line 207
    .line 208
    const/16 v18, 0x0

    .line 209
    .line 210
    move-object/from16 v16, v11

    .line 211
    .line 212
    invoke-static/range {v16 .. v21}, Lׅ/u31;->e(Landroid/content/Context;Ljava/lang/String;Ljava/util/concurrent/ConcurrentSkipListMap;Lׅ/sl1;J)Lׅ/f1;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    sget-object v13, Lׅ/f1;->A:Lׅ/f1;

    .line 217
    .line 218
    if-ne v11, v13, :cond_f

    .line 219
    .line 220
    sget-object v4, Lׅ/b40;->u0:Lׅ/xu1;

    .line 221
    .line 222
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 223
    .line 224
    if-eqz v4, :cond_e

    .line 225
    .line 226
    sget-object v4, Lׅ/b40;->s0:Lׅ/xu1;

    .line 227
    .line 228
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 229
    .line 230
    if-eqz v4, :cond_e

    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_e
    invoke-static {v3, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-virtual {v7, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    const v9, 0x7f080924

    .line 242
    .line 243
    .line 244
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v7

    .line 248
    new-array v9, v10, [Ljava/lang/CharSequence;

    .line 249
    .line 250
    aput-object v4, v9, v14

    .line 251
    .line 252
    aput-object v7, v9, v22

    .line 253
    .line 254
    const v4, 0x7f0d0056

    .line 255
    .line 256
    .line 257
    invoke-interface {v3, v4, v14, v14, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    :goto_5
    const/4 v4, 0x0

    .line 261
    goto/16 :goto_a

    .line 262
    .line 263
    :cond_f
    sget-object v12, Lׅ/f1;->X:Lׅ/f1;

    .line 264
    .line 265
    if-ne v11, v12, :cond_10

    .line 266
    .line 267
    const v12, 0x7f0803ed

    .line 268
    .line 269
    .line 270
    :goto_6
    move-object/from16 v17, v9

    .line 271
    .line 272
    goto :goto_8

    .line 273
    :cond_10
    invoke-static {v4}, Lׅ/rl1;->b(Ljava/lang/String;)Z

    .line 274
    .line 275
    .line 276
    move-result v11

    .line 277
    if-eqz v11, :cond_11

    .line 278
    .line 279
    invoke-static {v4}, Lcom/auris/audioplayer/jni/NativeUtils;->native_file_exists(Ljava/lang/String;)Z

    .line 280
    .line 281
    .line 282
    move-result v11

    .line 283
    if-nez v11, :cond_12

    .line 284
    .line 285
    invoke-static {v3, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    const v9, 0x7f080202

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    new-array v9, v10, [Ljava/lang/CharSequence;

    .line 297
    .line 298
    aput-object v7, v9, v14

    .line 299
    .line 300
    aput-object v4, v9, v22

    .line 301
    .line 302
    const v4, 0x7f0d0056

    .line 303
    .line 304
    .line 305
    invoke-interface {v3, v4, v14, v14, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_11
    invoke-static/range {v17 .. v17}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 310
    .line 311
    .line 312
    :cond_12
    :goto_7
    const v12, 0x7f080209

    .line 313
    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_13
    :goto_8
    iget v4, v0, Lׅ/p21;->K:I

    .line 317
    .line 318
    const/4 v9, 0x5

    .line 319
    if-le v4, v9, :cond_14

    .line 320
    .line 321
    iput v14, v0, Lׅ/p21;->K:I

    .line 322
    .line 323
    const v4, 0x7f080975

    .line 324
    .line 325
    .line 326
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v17

    .line 330
    const/4 v4, 0x3

    .line 331
    goto :goto_9

    .line 332
    :cond_14
    if-eqz v1, :cond_15

    .line 333
    .line 334
    iget-object v4, v1, Lׅ/z22;->e0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 335
    .line 336
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 337
    .line 338
    .line 339
    move-result v4

    .line 340
    and-int/lit8 v4, v4, 0x7

    .line 341
    .line 342
    if-ne v4, v10, :cond_15

    .line 343
    .line 344
    const/4 v4, 0x5

    .line 345
    goto :goto_9

    .line 346
    :cond_15
    const/4 v4, 0x1

    .line 347
    :goto_9
    invoke-static {v3, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    if-nez v17, :cond_16

    .line 352
    .line 353
    const-string v17, ""

    .line 354
    .line 355
    :cond_16
    invoke-virtual {v7, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    new-array v9, v10, [Ljava/lang/CharSequence;

    .line 360
    .line 361
    aput-object v17, v9, v14

    .line 362
    .line 363
    aput-object v7, v9, v22

    .line 364
    .line 365
    const/16 v7, 0x1388

    .line 366
    .line 367
    const v11, 0x7f0d0056

    .line 368
    .line 369
    .line 370
    invoke-interface {v3, v11, v14, v7, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    :goto_a
    or-int/lit16 v5, v5, 0x2000

    .line 374
    .line 375
    const/4 v9, 0x1

    .line 376
    :goto_b
    const v3, 0x22000

    .line 377
    .line 378
    .line 379
    and-int v7, p2, v3

    .line 380
    .line 381
    if-ne v7, v3, :cond_17

    .line 382
    .line 383
    const/4 v11, 0x1

    .line 384
    goto :goto_c

    .line 385
    :cond_17
    const/4 v11, 0x0

    .line 386
    :goto_c
    if-eqz v11, :cond_18

    .line 387
    .line 388
    or-int/lit16 v5, v5, 0x2000

    .line 389
    .line 390
    :cond_18
    iget v3, v8, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 391
    .line 392
    const/4 v12, 0x1

    .line 393
    if-ne v3, v12, :cond_19

    .line 394
    .line 395
    const/4 v10, 0x1

    .line 396
    :cond_19
    invoke-virtual {v2}, Lׅ/pi1;->getRepeatMode()I

    .line 397
    .line 398
    .line 399
    move-result v3

    .line 400
    const/4 v7, 0x4

    .line 401
    if-ne v3, v7, :cond_1a

    .line 402
    .line 403
    const/4 v4, 0x0

    .line 404
    const/4 v13, 0x1

    .line 405
    goto :goto_d

    .line 406
    :cond_1a
    move v13, v6

    .line 407
    :goto_d
    if-ne v4, v12, :cond_1b

    .line 408
    .line 409
    invoke-virtual {v2, v12, v14}, Lׅ/pi1;->next(ZZ)I

    .line 410
    .line 411
    .line 412
    move-result v1

    .line 413
    or-int/lit8 v4, v5, 0x1

    .line 414
    .line 415
    const/4 v5, 0x0

    .line 416
    const-string v6, "doAutoAdvance"

    .line 417
    .line 418
    const/4 v3, 0x0

    .line 419
    move v2, v10

    .line 420
    invoke-virtual/range {v0 .. v6}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 421
    .line 422
    .line 423
    move-result v1

    .line 424
    if-eqz v1, :cond_1e

    .line 425
    .line 426
    :goto_e
    const/4 v15, 0x1

    .line 427
    goto :goto_10

    .line 428
    :cond_1b
    move v2, v10

    .line 429
    const/4 v6, 0x5

    .line 430
    if-ne v4, v6, :cond_1c

    .line 431
    .line 432
    invoke-virtual {v0, v2, v5, v12}, Lׅ/p21;->р(IIZ)Z

    .line 433
    .line 434
    .line 435
    move-result v15

    .line 436
    goto :goto_10

    .line 437
    :cond_1c
    const/4 v2, 0x3

    .line 438
    if-ne v4, v2, :cond_1d

    .line 439
    .line 440
    invoke-virtual {v8, v14}, Lcom/auris/audioplayer/player/PlayerServiceCore;->b(Z)V

    .line 441
    .line 442
    .line 443
    goto :goto_f

    .line 444
    :cond_1d
    const/4 v5, 0x6

    .line 445
    if-ne v4, v5, :cond_1e

    .line 446
    .line 447
    iget-object v4, v0, Lׅ/p21;->y:Lׅ/r21;

    .line 448
    .line 449
    if-nez v4, :cond_1e

    .line 450
    .line 451
    if-ne v3, v2, :cond_1e

    .line 452
    .line 453
    if-eqz v1, :cond_1e

    .line 454
    .line 455
    new-instance v2, Ljava/io/File;

    .line 456
    .line 457
    iget-object v1, v1, Lׅ/z22;->у:Ljava/lang/String;

    .line 458
    .line 459
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-static {v2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    const/4 v6, 0x0

    .line 467
    const-string v7, "doAutoAdvance"

    .line 468
    .line 469
    const/4 v2, 0x0

    .line 470
    const/4 v3, 0x1

    .line 471
    const/4 v4, 0x0

    .line 472
    const/4 v5, 0x0

    .line 473
    invoke-virtual/range {v0 .. v7}, Lׅ/p21;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    if-eqz v1, :cond_1e

    .line 478
    .line 479
    goto :goto_e

    .line 480
    :cond_1e
    :goto_f
    const/4 v15, 0x0

    .line 481
    :goto_10
    if-eqz v15, :cond_1f

    .line 482
    .line 483
    if-eqz v13, :cond_23

    .line 484
    .line 485
    const/4 v11, 0x0

    .line 486
    const-string v9, "doAutoAdvance"

    .line 487
    .line 488
    const/4 v7, 0x4

    .line 489
    move-object v6, v8

    .line 490
    const/4 v8, 0x0

    .line 491
    const/4 v10, 0x1

    .line 492
    invoke-virtual/range {v6 .. v11}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 493
    .line 494
    .line 495
    return-void

    .line 496
    :cond_1f
    iget-object v1, v0, Lׅ/p21;->y:Lׅ/r21;

    .line 497
    .line 498
    if-nez v1, :cond_23

    .line 499
    .line 500
    if-eqz v9, :cond_20

    .line 501
    .line 502
    const/4 v1, 0x7

    .line 503
    invoke-static {v0, v14, v14, v1}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 504
    .line 505
    .line 506
    return-void

    .line 507
    :cond_20
    if-eqz v11, :cond_21

    .line 508
    .line 509
    const/4 v6, 0x5

    .line 510
    invoke-static {v0, v14, v14, v6}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 511
    .line 512
    .line 513
    return-void

    .line 514
    :cond_21
    const/4 v6, 0x5

    .line 515
    iget-object v1, v0, Lׅ/p21;->у:Lׅ/r21;

    .line 516
    .line 517
    if-eqz v1, :cond_22

    .line 518
    .line 519
    invoke-virtual {v0}, Lׅ/p21;->А()V

    .line 520
    .line 521
    .line 522
    :cond_22
    invoke-static {v0, v14, v14, v6}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 523
    .line 524
    .line 525
    :cond_23
    :goto_11
    return-void
.end method

.method public final C(I)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/p21;->А:Lׅ/k21;

    .line 6
    .line 7
    const/16 v3, 0x19

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 13
    .line 14
    iget-object v3, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget v3, v3, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 21
    .line 22
    const/4 v4, 0x2

    .line 23
    and-int/2addr v3, v4

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const-string v3, "PSTrackManager"

    .line 27
    .line 28
    const-string v5, ":("

    .line 29
    .line 30
    invoke-static {v3, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-static {v3}, Landroid/os/Process;->killProcess(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v3, v0, Lׅ/p21;->у:Lׅ/r21;

    .line 41
    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    iget-object v3, v0, Lׅ/p21;->y:Lׅ/r21;

    .line 45
    .line 46
    :cond_1
    const/4 v5, -0x1

    .line 47
    const/4 v6, 0x0

    .line 48
    if-eqz v3, :cond_8

    .line 49
    .line 50
    iget-object v3, v3, Lׅ/r21;->В:Lׅ/z22;

    .line 51
    .line 52
    invoke-virtual {v3}, Lׅ/z22;->X()J

    .line 53
    .line 54
    .line 55
    move-result-wide v8

    .line 56
    iget v10, v3, Lׅ/z22;->y:I

    .line 57
    .line 58
    iget-object v11, v3, Lׅ/z22;->a0:Landroid/net/Uri;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    if-eq v1, v4, :cond_3

    .line 67
    .line 68
    :goto_0
    move v4, v12

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    if-eq v12, v5, :cond_3

    .line 71
    .line 72
    if-eqz v12, :cond_3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    :goto_1
    iget-object v1, v0, Lׅ/p21;->B:Lׅ/v11;

    .line 76
    .line 77
    invoke-virtual {v1, v6}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-gez v1, :cond_4

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    :cond_4
    iget-object v5, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 85
    .line 86
    if-eqz v5, :cond_5

    .line 87
    .line 88
    invoke-virtual {v5}, Lׅ/pi1;->getRepeatMode()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    const/4 v5, 0x0

    .line 94
    :goto_2
    iget-object v6, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 95
    .line 96
    if-eqz v6, :cond_6

    .line 97
    .line 98
    invoke-virtual {v6}, Lׅ/pi1;->getShuffleMode()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    goto :goto_3

    .line 103
    :cond_6
    const/4 v6, 0x0

    .line 104
    :goto_3
    iget-object v12, v3, Lׅ/z22;->P:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v13, v3, Lׅ/z22;->р:Ljava/lang/String;

    .line 107
    .line 108
    sget-object v14, Lׅ/m30;->O:Lׅ/xu1;

    .line 109
    .line 110
    iget-boolean v14, v14, Lׅ/ih;->А:Z

    .line 111
    .line 112
    if-eqz v14, :cond_7

    .line 113
    .line 114
    iget-wide v14, v3, Lׅ/z22;->х:J

    .line 115
    .line 116
    const-wide/16 v16, 0x3e8

    .line 117
    .line 118
    cmp-long v18, v14, v16

    .line 119
    .line 120
    if-eqz v18, :cond_7

    .line 121
    .line 122
    iget-object v14, v3, Lׅ/z22;->О:Ljava/lang/String;

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_7
    iget-object v14, v3, Lׅ/z22;->p:Ljava/lang/String;

    .line 126
    .line 127
    :goto_4
    iget v15, v3, Lׅ/z22;->x:I

    .line 128
    .line 129
    iget-boolean v7, v3, Lׅ/z22;->b:Z

    .line 130
    .line 131
    move/from16 p1, v1

    .line 132
    .line 133
    iget-wide v0, v3, Lׅ/z22;->В:J

    .line 134
    .line 135
    move v3, v6

    .line 136
    move v6, v5

    .line 137
    move v5, v10

    .line 138
    move-wide v9, v8

    .line 139
    move v8, v7

    .line 140
    move v7, v3

    .line 141
    move/from16 v3, p1

    .line 142
    .line 143
    move-object/from16 p1, v11

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_8
    const-wide/16 v8, 0x0

    .line 147
    .line 148
    move-object/from16 p1, v6

    .line 149
    .line 150
    move-object/from16 v12, p1

    .line 151
    .line 152
    move-object v13, v12

    .line 153
    move-object v14, v13

    .line 154
    move-wide v0, v8

    .line 155
    move-wide v9, v0

    .line 156
    const/4 v3, 0x0

    .line 157
    const/4 v4, 0x0

    .line 158
    const/4 v6, -0x1

    .line 159
    const/4 v7, -0x1

    .line 160
    const/4 v8, 0x0

    .line 161
    const/4 v15, 0x0

    .line 162
    :goto_5
    sget-object v11, Lׅ/x11;->K:Lׅ/x11;

    .line 163
    .line 164
    move-object/from16 v17, v2

    .line 165
    .line 166
    iget-object v2, v11, Lׅ/y40;->А:Lׅ/k30;

    .line 167
    .line 168
    iget v2, v2, Lׅ/k30;->В:I

    .line 169
    .line 170
    if-eqz p1, :cond_9

    .line 171
    .line 172
    move/from16 v18, v2

    .line 173
    .line 174
    sget-object v2, Lׅ/x11;->Н:Lׅ/yn0;

    .line 175
    .line 176
    invoke-virtual {v2, v9, v10}, Lׅ/zn0;->у(J)V

    .line 177
    .line 178
    .line 179
    sget-object v2, Lׅ/x11;->H:Lׅ/pg0;

    .line 180
    .line 181
    invoke-virtual {v2, v3}, Lׅ/qg0;->у(I)V

    .line 182
    .line 183
    .line 184
    sget-object v2, Lׅ/x11;->Р:Lׅ/pg0;

    .line 185
    .line 186
    invoke-virtual {v2, v4}, Lׅ/qg0;->у(I)V

    .line 187
    .line 188
    .line 189
    sget-object v2, Lׅ/x11;->P:Lׅ/pg0;

    .line 190
    .line 191
    invoke-virtual {v2, v5}, Lׅ/qg0;->у(I)V

    .line 192
    .line 193
    .line 194
    sget-object v2, Lׅ/x11;->р:Lׅ/pg0;

    .line 195
    .line 196
    invoke-virtual {v2, v6}, Lׅ/qg0;->у(I)V

    .line 197
    .line 198
    .line 199
    sget-object v2, Lׅ/x11;->p:Lׅ/pg0;

    .line 200
    .line 201
    invoke-virtual {v2, v7}, Lׅ/qg0;->у(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    sget-object v3, Lׅ/x11;->О:Lׅ/ey1;

    .line 209
    .line 210
    invoke-virtual {v3, v2}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    sget-object v2, Lׅ/x11;->O:Lׅ/ey1;

    .line 214
    .line 215
    invoke-virtual {v2, v12}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    sget-object v2, Lׅ/x11;->о:Lׅ/ey1;

    .line 219
    .line 220
    invoke-virtual {v2, v13}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    sget-object v2, Lׅ/x11;->o:Lׅ/ey1;

    .line 224
    .line 225
    invoke-virtual {v2, v14}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    sget-object v2, Lׅ/x11;->C:Lׅ/pg0;

    .line 229
    .line 230
    invoke-virtual {v2, v15}, Lׅ/qg0;->у(I)V

    .line 231
    .line 232
    .line 233
    sget-object v2, Lׅ/x11;->С:Lׅ/hh;

    .line 234
    .line 235
    invoke-virtual {v2, v8}, Lׅ/ih;->у(Z)V

    .line 236
    .line 237
    .line 238
    sget-object v2, Lׅ/x11;->c:Lׅ/yn0;

    .line 239
    .line 240
    invoke-virtual {v2, v0, v1}, Lׅ/zn0;->у(J)V

    .line 241
    .line 242
    .line 243
    :goto_6
    move-object/from16 v0, v17

    .line 244
    .line 245
    goto :goto_7

    .line 246
    :cond_9
    move/from16 v18, v2

    .line 247
    .line 248
    goto :goto_6

    .line 249
    :goto_7
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 250
    .line 251
    if-eqz v0, :cond_a

    .line 252
    .line 253
    const/4 v1, 0x0

    .line 254
    invoke-virtual {v0, v1}, Lׅ/t11;->X(Z)V

    .line 255
    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_a
    const/4 v1, 0x0

    .line 259
    :goto_8
    iget-object v0, v11, Lׅ/y40;->А:Lׅ/k30;

    .line 260
    .line 261
    iget v0, v0, Lׅ/k30;->В:I

    .line 262
    .line 263
    move/from16 v2, v18

    .line 264
    .line 265
    if-eq v0, v2, :cond_b

    .line 266
    .line 267
    invoke-virtual {v11, v1}, Lׅ/y40;->С(Z)V

    .line 268
    .line 269
    .line 270
    :cond_b
    return-void
.end method

.method public final H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I
    .locals 15

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    iput v7, p0, Lׅ/p21;->K:I

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/v11;->y()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "PSTrackManager"

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const-string v0, "no pipeline"

    .line 17
    .line 18
    invoke-static {v1, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v7

    .line 22
    :cond_0
    iget-object v8, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 23
    .line 24
    if-eqz v8, :cond_3

    .line 25
    .line 26
    invoke-virtual {v8}, Lׅ/pi1;->getShuffleMode()I

    .line 27
    .line 28
    .line 29
    move-result v14

    .line 30
    const/4 v11, -0x1

    .line 31
    const/4 v12, 0x0

    .line 32
    move-object/from16 v9, p1

    .line 33
    .line 34
    move/from16 v10, p2

    .line 35
    .line 36
    move-object/from16 v13, p6

    .line 37
    .line 38
    invoke-virtual/range {v8 .. v13}, Lׅ/pi1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v9, 0x1

    .line 43
    if-eq v5, v9, :cond_1

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    if-eq v5, v0, :cond_1

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x5

    .line 51
    const/4 v4, 0x5

    .line 52
    :goto_0
    const-string v0, "play "

    .line 53
    .line 54
    move-object/from16 v2, p7

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    move-object v0, p0

    .line 61
    move/from16 v2, p3

    .line 62
    .line 63
    move/from16 v3, p4

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v6}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v8}, Lׅ/pi1;->getShuffleMode()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eq v2, v14, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0, v7, v9}, Lׅ/p21;->c(ZZ)V

    .line 76
    .line 77
    .line 78
    :cond_2
    return v1

    .line 79
    :cond_3
    const-string v2, "no RNP"

    .line 80
    .line 81
    invoke-static {v1, v2}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return v7
.end method

.method public final K(I)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v2, p0, Lׅ/p21;->y:Lׅ/r21;

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/p21;->у:Lׅ/r21;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v4, v2, Lׅ/r21;->В:Lׅ/z22;

    .line 14
    .line 15
    if-nez v4, :cond_3

    .line 16
    .line 17
    :cond_1
    if-eqz v3, :cond_2

    .line 18
    .line 19
    iget-object v4, v3, Lׅ/r21;->В:Lׅ/z22;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    const/4 v4, 0x0

    .line 23
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lׅ/pi1;->getTrack()Lׅ/z22;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v4, :cond_b

    .line 28
    .line 29
    if-eqz v0, :cond_b

    .line 30
    .line 31
    const/4 v5, 0x1

    .line 32
    if-ne v0, v4, :cond_6

    .line 33
    .line 34
    if-nez v2, :cond_5

    .line 35
    .line 36
    iget-object v2, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eq v2, v5, :cond_4

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    :cond_4
    invoke-virtual {p0, p1, v0, v5, v1}, Lׅ/p21;->С(ILׅ/z22;ZZ)V

    .line 46
    .line 47
    .line 48
    :cond_5
    return v5

    .line 49
    :cond_6
    iget-object v6, v0, Lׅ/z22;->у:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v7, v4, Lׅ/z22;->у:Ljava/lang/String;

    .line 52
    .line 53
    iget-boolean v8, v4, Lׅ/z22;->e:Z

    .line 54
    .line 55
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_b

    .line 60
    .line 61
    iget-boolean v6, v0, Lׅ/z22;->e:Z

    .line 62
    .line 63
    if-nez v6, :cond_7

    .line 64
    .line 65
    if-eqz v8, :cond_8

    .line 66
    .line 67
    :cond_7
    if-eqz v6, :cond_b

    .line 68
    .line 69
    if-eqz v8, :cond_b

    .line 70
    .line 71
    iget v6, v0, Lׅ/z22;->f:I

    .line 72
    .line 73
    iget v7, v4, Lׅ/z22;->f:I

    .line 74
    .line 75
    if-ne v6, v7, :cond_b

    .line 76
    .line 77
    :cond_8
    if-nez v2, :cond_a

    .line 78
    .line 79
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v3, v4, v0}, Lׅ/p21;->d(Lׅ/r21;Lׅ/z22;Lׅ/z22;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lׅ/p21;->К:Lׅ/z22;

    .line 86
    .line 87
    iget-object v2, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 88
    .line 89
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eq v2, v5, :cond_9

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    :cond_9
    invoke-virtual {p0, p1, v0, v5, v1}, Lׅ/p21;->С(ILׅ/z22;ZZ)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_a
    invoke-virtual {p0, v2, v4, v0}, Lׅ/p21;->d(Lׅ/r21;Lׅ/z22;Lׅ/z22;)V

    .line 101
    .line 102
    .line 103
    :goto_1
    return v5

    .line 104
    :cond_b
    return v1
.end method

.method public final O(ZZZLjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p21;->А:Lׅ/k21;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 6
    .line 7
    .line 8
    const/16 v2, 0xc

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    const/16 v1, 0xc

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-eqz p3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {v0, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    :goto_0
    invoke-virtual {v0, v1, p4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    const/16 p2, 0x3e8

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    const/16 p2, 0x10

    .line 41
    .line 42
    :goto_1
    int-to-long p2, p2

    .line 43
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final P(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/high16 v1, 0x20000000

    .line 7
    .line 8
    and-int/2addr v1, p1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    sget-object v1, Lcom/auris/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/l11;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    invoke-static {v1, v2}, Lׅ/l11;->B(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    const v1, -0x20000001

    .line 22
    .line 23
    .line 24
    and-int/2addr p1, v1

    .line 25
    :cond_1
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1, v1}, Lׅ/pi1;->next(ZZ)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    and-int/lit8 p1, p1, -0x8

    .line 31
    .line 32
    or-int/lit8 v6, p1, 0x1

    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    const-string v8, "playNextTrack"

    .line 36
    .line 37
    const/4 v4, -0x1

    .line 38
    const/4 v5, 0x0

    .line 39
    move-object v2, p0

    .line 40
    invoke-virtual/range {v2 .. v8}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final a(I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/pi1;->getTrack()Lׅ/z22;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/pi1;->getRepeatMode()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, p1}, Lׅ/pi1;->setShuffleMode(I)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/pi1;->getTrack()Lׅ/z22;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Lׅ/p21;->K(I)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const/4 v8, 0x0

    .line 39
    const-string v9, "setShuffleMode"

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    move-object v3, p0

    .line 45
    invoke-virtual/range {v3 .. v9}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move-object v3, p0

    .line 50
    :goto_0
    invoke-virtual {v0}, Lׅ/pi1;->getRepeatMode()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    const/4 v0, 0x1

    .line 55
    if-eq p1, v1, :cond_2

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    :cond_2
    iget-object p1, v3, Lׅ/p21;->B:Lׅ/v11;

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/auris/audioplayer/processing/Pipeline2;->с()V

    .line 65
    .line 66
    .line 67
    :cond_3
    invoke-virtual {p0, v2, v0}, Lׅ/p21;->c(ZZ)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final b(Lׅ/z22;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/p21;->Х:Lׅ/s11;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, v0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, v0, Lׅ/s11;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/s11;->y:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    iget v4, p1, Lׅ/z22;->s:I

    .line 23
    .line 24
    if-eqz v4, :cond_7

    .line 25
    .line 26
    new-instance v4, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lׅ/z22;->K()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    add-int/lit16 v5, v5, 0x1f4

    .line 36
    .line 37
    div-int/lit16 v5, v5, 0x3e8

    .line 38
    .line 39
    iget v6, p1, Lׅ/z22;->u:I

    .line 40
    .line 41
    const-string v7, "  "

    .line 42
    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    const/16 v8, 0x10

    .line 46
    .line 47
    if-ne v6, v8, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    iget v1, p1, Lׅ/z22;->s:I

    .line 60
    .line 61
    const/16 v6, 0x38

    .line 62
    .line 63
    invoke-static {v2, v1, v6}, Lׅ/u31;->p(Ljava/lang/String;II)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    if-lez v5, :cond_3

    .line 71
    .line 72
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    if-gez v5, :cond_4

    .line 83
    .line 84
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_1
    iget-object v0, p1, Lׅ/z22;->F:Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_5

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object v0, p1, Lׅ/z22;->F:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    :cond_6
    :goto_2
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    goto :goto_3

    .line 114
    :cond_7
    const/4 v0, 0x0

    .line 115
    :goto_3
    iput-object v0, p1, Lׅ/z22;->I:Ljava/lang/String;

    .line 116
    .line 117
    return-void
.end method

.method public final c(ZZ)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/p21;->X:Lׅ/pi1;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lׅ/pi1;->getRepeatMode()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v0}, Lׅ/pi1;->getShuffleMode()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    iget-object v4, v1, Lׅ/p21;->A:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/pi1;->getMetaTrackInfo()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const v6, 0x7f0d009a

    .line 26
    .line 27
    .line 28
    invoke-interface {v4, v6, v2, v5, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v6, 0x0

    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    const v0, 0x7f0d009b

    .line 35
    .line 36
    .line 37
    invoke-interface {v4, v0, v3, v5, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v4, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 41
    .line 42
    iget-object v0, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 43
    .line 44
    iget-object v7, v0, Lׅ/p11;->X:Lׅ/ft0;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x4

    .line 48
    if-eqz v7, :cond_e

    .line 49
    .line 50
    const/4 v10, 0x2

    .line 51
    const/4 v11, 0x3

    .line 52
    if-eqz p1, :cond_8

    .line 53
    .line 54
    if-eqz v2, :cond_6

    .line 55
    .line 56
    if-eq v2, v8, :cond_5

    .line 57
    .line 58
    if-eq v2, v10, :cond_4

    .line 59
    .line 60
    if-eq v2, v11, :cond_3

    .line 61
    .line 62
    if-eq v2, v9, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 v12, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_4
    const/4 v12, 0x2

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    const/4 v12, 0x3

    .line 70
    goto :goto_1

    .line 71
    :cond_6
    :goto_0
    const/4 v12, 0x0

    .line 72
    :goto_1
    iget-object v13, v7, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v13, Lׅ/zs0;

    .line 75
    .line 76
    iget v14, v13, Lׅ/zs0;->у:I

    .line 77
    .line 78
    if-eq v14, v12, :cond_8

    .line 79
    .line 80
    iput v12, v13, Lׅ/zs0;->у:I

    .line 81
    .line 82
    iget-object v14, v13, Lׅ/zs0;->A:Ljava/lang/Object;

    .line 83
    .line 84
    monitor-enter v14

    .line 85
    :try_start_0
    iget-object v15, v13, Lׅ/zs0;->х:Landroid/os/RemoteCallbackList;

    .line 86
    .line 87
    invoke-virtual {v15}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 88
    .line 89
    .line 90
    move-result v15

    .line 91
    sub-int/2addr v15, v8

    .line 92
    :goto_2
    if-ltz v15, :cond_7

    .line 93
    .line 94
    iget-object v5, v13, Lׅ/zs0;->х:Landroid/os/RemoteCallbackList;

    .line 95
    .line 96
    invoke-virtual {v5, v15}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Lׅ/me0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    :try_start_1
    invoke-interface {v5, v12}, Lׅ/me0;->Р(I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    goto :goto_4

    .line 108
    :catch_0
    :goto_3
    add-int/lit8 v15, v15, -0x1

    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    goto :goto_2

    .line 112
    :cond_7
    :try_start_2
    iget-object v5, v13, Lׅ/zs0;->х:Landroid/os/RemoteCallbackList;

    .line 113
    .line 114
    invoke-virtual {v5}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 115
    .line 116
    .line 117
    monitor-exit v14

    .line 118
    goto :goto_5

    .line 119
    :goto_4
    monitor-exit v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    throw v0

    .line 121
    :cond_8
    :goto_5
    if-eqz p2, :cond_c

    .line 122
    .line 123
    if-eqz v3, :cond_a

    .line 124
    .line 125
    if-eq v3, v8, :cond_9

    .line 126
    .line 127
    if-eq v3, v10, :cond_b

    .line 128
    .line 129
    if-eq v3, v11, :cond_b

    .line 130
    .line 131
    if-eq v3, v9, :cond_b

    .line 132
    .line 133
    const/4 v5, 0x5

    .line 134
    if-eq v3, v5, :cond_b

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_9
    const/4 v10, 0x1

    .line 138
    goto :goto_7

    .line 139
    :cond_a
    :goto_6
    const/4 v10, 0x0

    .line 140
    :cond_b
    :goto_7
    invoke-virtual {v7, v10}, Lׅ/ft0;->I(I)V

    .line 141
    .line 142
    .line 143
    :cond_c
    if-nez p1, :cond_d

    .line 144
    .line 145
    if-eqz p2, :cond_e

    .line 146
    .line 147
    :cond_d
    :try_start_3
    iget-object v5, v0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 148
    .line 149
    invoke-virtual {v5}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    iget-object v7, v0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 154
    .line 155
    iget-object v7, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 156
    .line 157
    invoke-virtual {v7}, Lׅ/p21;->Х()Lׅ/z22;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    invoke-virtual {v0, v5, v7, v8, v8}, Lׅ/p11;->Х(ILׅ/z22;ZZ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 162
    .line 163
    .line 164
    goto :goto_8

    .line 165
    :catchall_1
    move-exception v0

    .line 166
    const-string v5, "PSMediaSessionHelper"

    .line 167
    .line 168
    const-string v7, ""

    .line 169
    .line 170
    invoke-static {v5, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 171
    .line 172
    .line 173
    :cond_e
    :goto_8
    iget-object v0, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 174
    .line 175
    if-eqz v0, :cond_f

    .line 176
    .line 177
    invoke-virtual {v4}, Lcom/auris/audioplayer/player/PlayerServiceCore;->у()I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    invoke-virtual {v0, v9}, Landroid/os/Handler;->removeMessages(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v9, v2, v3, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    int-to-long v3, v4

    .line 189
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 190
    .line 191
    .line 192
    :cond_f
    const/4 v2, 0x0

    .line 193
    invoke-virtual {v1, v2, v2}, Lׅ/p21;->o(IZ)V

    .line 194
    .line 195
    .line 196
    sput-boolean v8, Lׅ/p21;->О:Z

    .line 197
    .line 198
    return-void
.end method

.method public final d(Lׅ/r21;Lׅ/z22;Lׅ/z22;)V
    .locals 20

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/z22;->I:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v2, v1, Lׅ/z22;->I:Ljava/lang/String;

    .line 8
    .line 9
    iget v2, v0, Lׅ/z22;->s:I

    .line 10
    .line 11
    iget v3, v0, Lׅ/z22;->t:I

    .line 12
    .line 13
    iget v4, v0, Lׅ/z22;->u:I

    .line 14
    .line 15
    iget v5, v0, Lׅ/z22;->v:I

    .line 16
    .line 17
    iget v6, v0, Lׅ/z22;->w:I

    .line 18
    .line 19
    iget v7, v0, Lׅ/z22;->z:I

    .line 20
    .line 21
    iget v8, v0, Lׅ/z22;->T:I

    .line 22
    .line 23
    iget-object v9, v0, Lׅ/z22;->D:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v10, v0, Lׅ/z22;->E:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v11, v0, Lׅ/z22;->F:Ljava/lang/String;

    .line 28
    .line 29
    iget v12, v0, Lׅ/z22;->G:I

    .line 30
    .line 31
    iget-boolean v13, v0, Lׅ/z22;->J:Z

    .line 32
    .line 33
    iget v14, v0, Lׅ/z22;->M:I

    .line 34
    .line 35
    iget v15, v0, Lׅ/z22;->N:F

    .line 36
    .line 37
    iget v1, v0, Lׅ/z22;->Q:F

    .line 38
    .line 39
    move/from16 v16, v1

    .line 40
    .line 41
    iget v1, v0, Lׅ/z22;->R:F

    .line 42
    .line 43
    move/from16 v17, v1

    .line 44
    .line 45
    iget v1, v0, Lׅ/z22;->S:F

    .line 46
    .line 47
    move/from16 v18, v1

    .line 48
    .line 49
    iget v1, v0, Lׅ/z22;->L:I

    .line 50
    .line 51
    move/from16 v19, v1

    .line 52
    .line 53
    move-object/from16 v1, p3

    .line 54
    .line 55
    invoke-virtual/range {v1 .. v19}, Lׅ/z22;->A(IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIFFFFI)V

    .line 56
    .line 57
    .line 58
    iget-object v2, v0, Lׅ/z22;->r:[F

    .line 59
    .line 60
    iput-object v2, v1, Lׅ/z22;->r:[F

    .line 61
    .line 62
    iget-object v2, v0, Lׅ/z22;->n:Lׅ/iz0;

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    iget-object v3, v1, Lׅ/z22;->n:Lׅ/iz0;

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    if-nez v3, :cond_0

    .line 70
    .line 71
    new-instance v3, Lׅ/iz0;

    .line 72
    .line 73
    const/16 v5, 0x8

    .line 74
    .line 75
    invoke-direct {v3, v5, v4}, Lׅ/iz0;-><init>(II)V

    .line 76
    .line 77
    .line 78
    iput-object v3, v1, Lׅ/z22;->n:Lׅ/iz0;

    .line 79
    .line 80
    :cond_0
    iget v5, v2, Lׅ/iz0;->B:I

    .line 81
    .line 82
    iget v6, v3, Lׅ/iz0;->B:I

    .line 83
    .line 84
    add-int/2addr v6, v5

    .line 85
    const v5, 0x3f4ccccd    # 0.8f

    .line 86
    .line 87
    .line 88
    invoke-static {v6, v5}, Lׅ/jz0;->B(IF)I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    iget-object v6, v3, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 93
    .line 94
    array-length v6, v6

    .line 95
    if-ge v6, v5, :cond_1

    .line 96
    .line 97
    invoke-virtual {v3, v5}, Lׅ/iz0;->Х(I)V

    .line 98
    .line 99
    .line 100
    :cond_1
    iget-object v5, v2, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 101
    .line 102
    iget-object v2, v2, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 103
    .line 104
    array-length v6, v5

    .line 105
    :goto_0
    if-ge v4, v6, :cond_3

    .line 106
    .line 107
    aget-object v7, v5, v4

    .line 108
    .line 109
    if-eqz v7, :cond_2

    .line 110
    .line 111
    aget-object v8, v2, v4

    .line 112
    .line 113
    invoke-virtual {v3, v7, v8}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_3
    iget v0, v0, Lׅ/z22;->c0:I

    .line 120
    .line 121
    iput v0, v1, Lׅ/z22;->c0:I

    .line 122
    .line 123
    iget-object v0, v1, Lׅ/z22;->I:Ljava/lang/String;

    .line 124
    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-nez v0, :cond_5

    .line 132
    .line 133
    :cond_4
    move-object/from16 v0, p0

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    move-object/from16 v0, p0

    .line 137
    .line 138
    :goto_1
    move-object/from16 v2, p1

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :goto_2
    invoke-virtual {v0, v1}, Lׅ/p21;->b(Lׅ/z22;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :goto_3
    iput-object v1, v2, Lׅ/r21;->В:Lׅ/z22;

    .line 146
    .line 147
    return-void
.end method

.method public final o(IZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p21;->А:Lׅ/k21;

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lׅ/p21;->C(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 p2, 0x0

    .line 15
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-wide/16 v1, 0x1f4

    .line 20
    .line 21
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final p(Lׅ/z22;IIIIZLjava/lang/String;)I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p7

    .line 10
    .line 11
    iget-object v5, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    if-nez v5, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iput-boolean v6, v0, Lׅ/p21;->Р:Z

    .line 18
    .line 19
    iget-object v7, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 20
    .line 21
    iput v2, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 22
    .line 23
    iget-object v8, v0, Lׅ/p21;->B:Lׅ/v11;

    .line 24
    .line 25
    iget-object v9, v8, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 26
    .line 27
    if-nez v9, :cond_1

    .line 28
    .line 29
    :goto_0
    return v6

    .line 30
    :cond_1
    iget v8, v1, Lׅ/z22;->o:I

    .line 31
    .line 32
    iget-object v10, v1, Lׅ/z22;->у:Ljava/lang/String;

    .line 33
    .line 34
    iget-boolean v11, v1, Lׅ/z22;->V:Z

    .line 35
    .line 36
    iget v12, v1, Lׅ/z22;->d:I

    .line 37
    .line 38
    invoke-virtual {v7}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 39
    .line 40
    .line 41
    move-result v13

    .line 42
    if-nez p3, :cond_3

    .line 43
    .line 44
    if-lez v8, :cond_3

    .line 45
    .line 46
    and-int/lit16 v14, v3, 0x4000

    .line 47
    .line 48
    if-nez v14, :cond_3

    .line 49
    .line 50
    sget-object v14, Lׅ/b40;->Р:Lׅ/av1;

    .line 51
    .line 52
    iget v14, v14, Lׅ/qg0;->А:I

    .line 53
    .line 54
    if-eqz v14, :cond_2

    .line 55
    .line 56
    invoke-virtual {v1}, Lׅ/z22;->Н()I

    .line 57
    .line 58
    .line 59
    move-result v14

    .line 60
    sget-object v15, Lׅ/b40;->P:Lׅ/av1;

    .line 61
    .line 62
    iget v15, v15, Lׅ/qg0;->А:I

    .line 63
    .line 64
    sub-int/2addr v14, v15

    .line 65
    add-int/lit16 v14, v14, -0x7d0

    .line 66
    .line 67
    if-ge v8, v14, :cond_3

    .line 68
    .line 69
    :cond_2
    invoke-virtual {v5, v1}, Lׅ/pi1;->shouldRestorePerTrackPos(Lׅ/z22;)Z

    .line 70
    .line 71
    .line 72
    move-result v14

    .line 73
    if-eqz v14, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    move/from16 v8, p3

    .line 77
    .line 78
    :goto_1
    if-gez v8, :cond_4

    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    :cond_4
    const v14, 0xffff

    .line 82
    .line 83
    .line 84
    and-int/2addr v14, v3

    .line 85
    const/4 v15, -0x1

    .line 86
    invoke-virtual {v1, v14, v15}, Lׅ/z22;->o(II)I

    .line 87
    .line 88
    .line 89
    iget-boolean v14, v1, Lׅ/z22;->e:Z

    .line 90
    .line 91
    if-eqz v14, :cond_5

    .line 92
    .line 93
    const/high16 v14, 0x10000

    .line 94
    .line 95
    or-int/2addr v3, v14

    .line 96
    :cond_5
    invoke-static {v12}, Lׅ/u31;->g(I)Z

    .line 97
    .line 98
    .line 99
    move-result v14

    .line 100
    if-eqz v14, :cond_6

    .line 101
    .line 102
    const/high16 v14, 0x20000

    .line 103
    .line 104
    or-int/2addr v3, v14

    .line 105
    :cond_6
    if-eqz v11, :cond_7

    .line 106
    .line 107
    const/high16 v14, 0x80000

    .line 108
    .line 109
    or-int/2addr v3, v14

    .line 110
    :cond_7
    invoke-virtual {v1}, Lׅ/z22;->О()Z

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    if-eqz v14, :cond_8

    .line 115
    .line 116
    const/high16 v14, 0x100000

    .line 117
    .line 118
    or-int/2addr v3, v14

    .line 119
    :cond_8
    invoke-virtual {v5}, Lׅ/pi1;->getRepeatMode()I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    invoke-virtual {v0, v5, v1}, Lׅ/p21;->К(ILׅ/z22;)Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-eqz v5, :cond_9

    .line 128
    .line 129
    const/high16 v5, 0x40000

    .line 130
    .line 131
    or-int/2addr v3, v5

    .line 132
    :cond_9
    invoke-virtual {v0}, Lׅ/p21;->Н()V

    .line 133
    .line 134
    .line 135
    iget v5, v0, Lׅ/p21;->H:I

    .line 136
    .line 137
    if-eqz v5, :cond_a

    .line 138
    .line 139
    iput v6, v0, Lׅ/p21;->H:I

    .line 140
    .line 141
    iget-object v14, v0, Lׅ/p21;->у:Lׅ/r21;

    .line 142
    .line 143
    if-eqz v14, :cond_a

    .line 144
    .line 145
    invoke-virtual {v7}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v14, v5, v6}, Lׅ/p21;->B(Lׅ/r21;II)V

    .line 149
    .line 150
    .line 151
    :cond_a
    new-instance v5, Lׅ/r21;

    .line 152
    .line 153
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    iput-object v1, v5, Lׅ/r21;->В:Lׅ/z22;

    .line 157
    .line 158
    const/4 v14, 0x1

    .line 159
    iput v14, v5, Lׅ/r21;->A:I

    .line 160
    .line 161
    iput v8, v5, Lׅ/r21;->А:I

    .line 162
    .line 163
    move/from16 v15, p5

    .line 164
    .line 165
    iput v15, v5, Lׅ/r21;->х:I

    .line 166
    .line 167
    iput v3, v5, Lׅ/r21;->Х:I

    .line 168
    .line 169
    iget v15, v1, Lׅ/z22;->M:I

    .line 170
    .line 171
    and-int/lit8 v15, v15, 0x4

    .line 172
    .line 173
    if-eqz v15, :cond_b

    .line 174
    .line 175
    move-object/from16 v20, v1

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_b
    const/16 v20, 0x0

    .line 179
    .line 180
    :goto_2
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 181
    .line 182
    .line 183
    move-result v15

    .line 184
    if-nez v15, :cond_c

    .line 185
    .line 186
    const/4 v15, 0x1

    .line 187
    goto :goto_3

    .line 188
    :cond_c
    const/4 v15, 0x0

    .line 189
    :goto_3
    iget-boolean v14, v0, Lׅ/p21;->P:Z

    .line 190
    .line 191
    iput-object v5, v0, Lׅ/p21;->y:Lׅ/r21;

    .line 192
    .line 193
    if-eqz v15, :cond_d

    .line 194
    .line 195
    new-instance v3, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    const-string v4, "playTrack path is empty track="

    .line 198
    .line 199
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    const-string v3, "PSTrackManager"

    .line 210
    .line 211
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    invoke-virtual {v7}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    invoke-virtual {v0, v5, v6, v1}, Lׅ/p21;->х(Lׅ/r21;ZI)Z

    .line 219
    .line 220
    .line 221
    const/16 v1, 0x400

    .line 222
    .line 223
    iget-object v3, v0, Lׅ/p21;->А:Lׅ/k21;

    .line 224
    .line 225
    const/16 v4, 0x1a

    .line 226
    .line 227
    const/4 v15, 0x0

    .line 228
    invoke-virtual {v3, v4, v2, v1, v15}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 233
    .line 234
    .line 235
    const-wide/16 v4, 0x1f4

    .line 236
    .line 237
    invoke-virtual {v3, v1, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 238
    .line 239
    .line 240
    return v6

    .line 241
    :cond_d
    const/4 v15, 0x0

    .line 242
    invoke-static {v12}, Lׅ/u31;->g(I)Z

    .line 243
    .line 244
    .line 245
    move-result v16

    .line 246
    if-nez v16, :cond_e

    .line 247
    .line 248
    invoke-virtual {v1}, Lׅ/z22;->О()Z

    .line 249
    .line 250
    .line 251
    move-result v16

    .line 252
    if-eqz v16, :cond_f

    .line 253
    .line 254
    :cond_e
    invoke-static {v12}, Lׅ/u31;->g(I)Z

    .line 255
    .line 256
    .line 257
    move-result v16

    .line 258
    if-eqz v16, :cond_12

    .line 259
    .line 260
    invoke-static {v10}, Lׅ/u31;->a(Ljava/lang/String;)Z

    .line 261
    .line 262
    .line 263
    move-result v16

    .line 264
    if-eqz v16, :cond_12

    .line 265
    .line 266
    :cond_f
    if-eqz v11, :cond_10

    .line 267
    .line 268
    new-instance v15, Landroid/os/CancellationSignal;

    .line 269
    .line 270
    invoke-direct {v15}, Landroid/os/CancellationSignal;-><init>()V

    .line 271
    .line 272
    .line 273
    iput-object v15, v5, Lׅ/r21;->X:Landroid/os/CancellationSignal;

    .line 274
    .line 275
    :cond_10
    invoke-virtual {v7}, Lcom/auris/audioplayer/player/PlayerServiceCore;->K()Lׅ/sl1;

    .line 276
    .line 277
    .line 278
    move-result-object v15

    .line 279
    iget-object v6, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 280
    .line 281
    move/from16 v16, v3

    .line 282
    .line 283
    const-string v3, "r"

    .line 284
    .line 285
    move-object/from16 v21, v7

    .line 286
    .line 287
    iget-object v7, v5, Lׅ/r21;->X:Landroid/os/CancellationSignal;

    .line 288
    .line 289
    invoke-virtual {v15, v6, v10, v3, v7}, Lׅ/sl1;->Р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    if-eqz v3, :cond_11

    .line 294
    .line 295
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    invoke-static {v6}, Lcom/auris/audioplayer/jni/NativeUtils;->native_fd_st_mode(I)I

    .line 300
    .line 301
    .line 302
    move-result v6

    .line 303
    goto :goto_4

    .line 304
    :cond_11
    const/4 v6, 0x0

    .line 305
    :goto_4
    invoke-virtual {v5, v3, v6}, Lׅ/r21;->B(Landroid/os/ParcelFileDescriptor;I)V

    .line 306
    .line 307
    .line 308
    move-object v15, v3

    .line 309
    :goto_5
    const/4 v3, 0x0

    .line 310
    goto :goto_6

    .line 311
    :cond_12
    move/from16 v16, v3

    .line 312
    .line 313
    move-object/from16 v21, v7

    .line 314
    .line 315
    goto :goto_5

    .line 316
    :goto_6
    iput-boolean v3, v0, Lׅ/p21;->P:Z

    .line 317
    .line 318
    iput v8, v1, Lׅ/z22;->d0:I

    .line 319
    .line 320
    move v3, v11

    .line 321
    iget-object v11, v1, Lׅ/z22;->у:Ljava/lang/String;

    .line 322
    .line 323
    move v6, v14

    .line 324
    invoke-virtual {v1}, Lׅ/z22;->Н()I

    .line 325
    .line 326
    .line 327
    move-result v14

    .line 328
    move v7, v12

    .line 329
    move-object v12, v15

    .line 330
    iget v15, v1, Lׅ/z22;->f:I

    .line 331
    .line 332
    iget v10, v1, Lׅ/z22;->C:I

    .line 333
    .line 334
    move/from16 p4, v3

    .line 335
    .line 336
    iget v3, v1, Lׅ/z22;->Р:I

    .line 337
    .line 338
    invoke-static {v3}, Lׅ/cm2;->A(I)Z

    .line 339
    .line 340
    .line 341
    move-result v18

    .line 342
    iget-object v3, v1, Lׅ/z22;->q:[B

    .line 343
    .line 344
    move/from16 v17, v10

    .line 345
    .line 346
    move-object v10, v5

    .line 347
    move v5, v13

    .line 348
    move/from16 v13, v16

    .line 349
    .line 350
    move/from16 v16, v17

    .line 351
    .line 352
    move-object/from16 v19, v3

    .line 353
    .line 354
    move/from16 v17, v8

    .line 355
    .line 356
    const/4 v8, 0x1

    .line 357
    move/from16 v3, p4

    .line 358
    .line 359
    invoke-virtual/range {v9 .. v20}, Lcom/auris/audioplayer/processing/Pipeline2;->d(Lׅ/r21;Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIIIIZ[BLׅ/z22;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v7}, Lׅ/u31;->g(I)Z

    .line 363
    .line 364
    .line 365
    move-result v7

    .line 366
    if-nez v7, :cond_13

    .line 367
    .line 368
    if-nez v3, :cond_13

    .line 369
    .line 370
    invoke-virtual {v1}, Lׅ/z22;->О()Z

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    if-eqz v1, :cond_14

    .line 375
    .line 376
    :cond_13
    invoke-virtual/range {v21 .. v21}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-virtual {v0, v10, v8, v1}, Lׅ/p21;->х(Lׅ/r21;ZI)Z

    .line 381
    .line 382
    .line 383
    :cond_14
    const-string v1, "playTrack "

    .line 384
    .line 385
    const/4 v3, 0x2

    .line 386
    if-eq v2, v8, :cond_18

    .line 387
    .line 388
    if-eq v2, v3, :cond_16

    .line 389
    .line 390
    if-eq v5, v3, :cond_19

    .line 391
    .line 392
    if-eqz v6, :cond_15

    .line 393
    .line 394
    const/4 v9, 0x2

    .line 395
    goto :goto_7

    .line 396
    :cond_15
    const/4 v9, 0x0

    .line 397
    :goto_7
    const/4 v11, 0x1

    .line 398
    invoke-static {v1, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v10

    .line 402
    const/4 v8, 0x2

    .line 403
    move/from16 v12, p6

    .line 404
    .line 405
    move-object/from16 v7, v21

    .line 406
    .line 407
    invoke-virtual/range {v7 .. v12}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 408
    .line 409
    .line 410
    return v3

    .line 411
    :cond_16
    move-object/from16 v7, v21

    .line 412
    .line 413
    if-eq v5, v3, :cond_19

    .line 414
    .line 415
    if-eqz v6, :cond_17

    .line 416
    .line 417
    const/4 v9, 0x2

    .line 418
    goto :goto_8

    .line 419
    :cond_17
    const/4 v9, 0x0

    .line 420
    :goto_8
    const/4 v11, 0x1

    .line 421
    invoke-static {v1, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v10

    .line 425
    const/4 v8, 0x2

    .line 426
    move/from16 v12, p6

    .line 427
    .line 428
    invoke-virtual/range {v7 .. v12}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 429
    .line 430
    .line 431
    return v3

    .line 432
    :cond_18
    move-object/from16 v7, v21

    .line 433
    .line 434
    if-eq v5, v8, :cond_1a

    .line 435
    .line 436
    new-instance v2, Ljava/lang/StringBuilder;

    .line 437
    .line 438
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    const/4 v2, 0x0

    .line 449
    invoke-virtual {v7, v1, v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->c(Ljava/lang/String;Z)Z

    .line 450
    .line 451
    .line 452
    move-result v1

    .line 453
    if-eqz v1, :cond_19

    .line 454
    .line 455
    goto :goto_9

    .line 456
    :cond_19
    return v3

    .line 457
    :cond_1a
    :goto_9
    return v8
.end method

.method public final x(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, 0x2

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v0, "PSTrackManager"

    .line 16
    .line 17
    const-string v1, ":("

    .line 18
    .line 19
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    const/16 v0, 0xc

    .line 30
    .line 31
    iget-object v1, p0, Lׅ/p21;->А:Lׅ/k21;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 34
    .line 35
    .line 36
    const/16 v0, 0xd

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lׅ/p21;->A(Z)Z

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final y()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lׅ/z22;->р()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v1, 0x5

    .line 18
    :goto_0
    iget-object v3, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 19
    .line 20
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 21
    .line 22
    const v4, 0x7f0d0037

    .line 23
    .line 24
    .line 25
    invoke-static {v3, v4}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-wide v4, v0, Lׅ/z22;->В:J

    .line 30
    .line 31
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const v4, 0x7f0d0022

    .line 36
    .line 37
    .line 38
    invoke-interface {v3, v4, v1, v2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/p21;->у:Lׅ/r21;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, v0, Lׅ/r21;->A:I

    .line 7
    .line 8
    and-int/lit8 v1, v1, 0x6

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget v1, p0, Lׅ/p21;->H:I

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iput v2, p0, Lׅ/p21;->H:I

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/p21;->А:Lׅ/k21;

    .line 20
    .line 21
    const/16 v3, 0x16

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    const/16 v1, 0x8

    .line 27
    .line 28
    iput v1, v0, Lׅ/r21;->A:I

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1, v2}, Lׅ/r21;->B(Landroid/os/ParcelFileDescriptor;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/pi1;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/p21;->x:Lׅ/z11;

    .line 9
    .line 10
    if-eqz v0, :cond_6

    .line 11
    .line 12
    iget-object v1, v0, Lׅ/z11;->Х:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, Lׅ/z11;->x:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v1, v0, Lׅ/z11;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lׅ/z11;->y:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object v1, v0, Lׅ/z11;->у:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object v0, v0, Lׅ/z11;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lׅ/yf0;

    .line 56
    .line 57
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lׅ/iz0;

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/iz0;->X()Lׅ/hz0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_4
    :goto_0
    iget-boolean v2, v1, Lׅ/gz0;->B:Z

    .line 66
    .line 67
    if-eqz v2, :cond_5

    .line 68
    .line 69
    invoke-virtual {v1}, Lׅ/hz0;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 74
    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_5
    invoke-virtual {v0}, Lׅ/iz0;->B()V

    .line 82
    .line 83
    .line 84
    :cond_6
    const/4 v0, 0x1

    .line 85
    iput-boolean v0, p0, Lׅ/p21;->р:Z

    .line 86
    .line 87
    return-void
.end method

.method public final К(ILׅ/z22;)Z
    .locals 3

    .line 1
    iget v0, p2, Lׅ/z22;->y:I

    .line 2
    .line 3
    iget v1, p2, Lׅ/z22;->x:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sub-int/2addr v1, v2

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x4

    .line 12
    if-ne p1, v0, :cond_3

    .line 13
    .line 14
    :cond_1
    iget-object p1, p2, Lׅ/z22;->Y:Lׅ/tf1;

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/p21;->х:Lׅ/mg1;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-ne p1, v0, :cond_2

    .line 23
    .line 24
    sget-object p1, Lׅ/b40;->R:Lׅ/av1;

    .line 25
    .line 26
    iget p1, p1, Lׅ/qg0;->А:I

    .line 27
    .line 28
    if-eq p1, v2, :cond_3

    .line 29
    .line 30
    iget-boolean p1, p2, Lׅ/z22;->e:Z

    .line 31
    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    :cond_2
    return v2

    .line 35
    :cond_3
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public final Н()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/p21;->у:Lׅ/r21;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/r21;->В:Lׅ/z22;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ltz v1, :cond_0

    .line 14
    .line 15
    iput v1, v0, Lׅ/z22;->d0:I

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final О(IIIIILjava/lang/String;)I
    .locals 13

    .line 1
    move/from16 v3, p4

    .line 2
    .line 3
    move-object/from16 v4, p6

    .line 4
    .line 5
    sget-boolean v5, Lׅ/u8;->А:Z

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    if-nez v5, :cond_17

    .line 9
    .line 10
    sget-boolean v5, Lׅ/u8;->A:Z

    .line 11
    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    goto/16 :goto_6

    .line 15
    .line 16
    :cond_0
    iget-object v5, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 17
    .line 18
    if-nez v5, :cond_1

    .line 19
    .line 20
    return v6

    .line 21
    :cond_1
    iget-object v7, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 22
    .line 23
    invoke-virtual {v7}, Lׅ/v11;->y()Z

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    if-nez v7, :cond_2

    .line 28
    .line 29
    const-string v1, "playWhatInNp no pipeline"

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const-string v3, "PSTrackManager"

    .line 33
    .line 34
    invoke-static {v3, v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    return v6

    .line 38
    :cond_2
    const/4 v7, -0x1

    .line 39
    const/4 v8, 0x2

    .line 40
    const/4 v9, 0x1

    .line 41
    iget-object v10, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 42
    .line 43
    if-lez p1, :cond_12

    .line 44
    .line 45
    invoke-virtual {v5}, Lׅ/pi1;->getTrack()Lׅ/z22;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-nez v5, :cond_3

    .line 50
    .line 51
    return v6

    .line 52
    :cond_3
    const/4 v11, 0x3

    .line 53
    if-eq p1, v8, :cond_5

    .line 54
    .line 55
    if-eq p1, v11, :cond_4

    .line 56
    .line 57
    move v1, v3

    .line 58
    goto :goto_1

    .line 59
    :cond_4
    or-int/lit16 v1, v3, 0x4000

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_5
    and-int/lit8 v1, v3, 0x7

    .line 63
    .line 64
    and-int/lit8 v3, v3, -0x8

    .line 65
    .line 66
    if-eq v1, v9, :cond_7

    .line 67
    .line 68
    const/4 v12, 0x4

    .line 69
    if-eq v1, v8, :cond_6

    .line 70
    .line 71
    if-eq v1, v11, :cond_7

    .line 72
    .line 73
    if-eq v1, v12, :cond_6

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_6
    const/4 v11, 0x4

    .line 77
    :cond_7
    :goto_0
    or-int v1, v3, v11

    .line 78
    .line 79
    :goto_1
    invoke-virtual {v10}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    const/high16 v11, 0x40000000    # 2.0f

    .line 84
    .line 85
    and-int/2addr v11, v1

    .line 86
    if-eqz v11, :cond_8

    .line 87
    .line 88
    const/4 v2, 0x1

    .line 89
    goto :goto_2

    .line 90
    :cond_8
    if-ne p2, v7, :cond_9

    .line 91
    .line 92
    move v2, v3

    .line 93
    goto :goto_2

    .line 94
    :cond_9
    move v2, p2

    .line 95
    :goto_2
    sget-object v7, Lׅ/b40;->a0:Lׅ/xu1;

    .line 96
    .line 97
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 98
    .line 99
    const-string v11, "playWhatInNp "

    .line 100
    .line 101
    if-nez v7, :cond_10

    .line 102
    .line 103
    and-int/lit8 v7, v1, 0x7

    .line 104
    .line 105
    const/4 v12, 0x5

    .line 106
    if-ne v7, v12, :cond_10

    .line 107
    .line 108
    move/from16 v7, p5

    .line 109
    .line 110
    invoke-virtual {p0, v7}, Lׅ/p21;->K(I)Z

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    if-eqz v12, :cond_11

    .line 115
    .line 116
    if-ne v3, v9, :cond_a

    .line 117
    .line 118
    const/4 v1, 0x1

    .line 119
    goto :goto_3

    .line 120
    :cond_a
    const/4 v1, 0x0

    .line 121
    :goto_3
    if-ne v2, v9, :cond_b

    .line 122
    .line 123
    const/4 v2, 0x1

    .line 124
    goto :goto_4

    .line 125
    :cond_b
    const/4 v2, 0x0

    .line 126
    :goto_4
    if-eq v1, v2, :cond_e

    .line 127
    .line 128
    if-eqz v2, :cond_d

    .line 129
    .line 130
    new-instance v1, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v10, v6, v6, v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->с(ZZLjava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_c

    .line 147
    .line 148
    return v9

    .line 149
    :cond_c
    return v8

    .line 150
    :cond_d
    const/4 v1, 0x0

    .line 151
    invoke-static {v11, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    iget-object v3, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 156
    .line 157
    const/4 v4, 0x2

    .line 158
    const/4 v5, 0x0

    .line 159
    const/4 v6, 0x1

    .line 160
    move-object/from16 p4, v2

    .line 161
    .line 162
    move-object p1, v3

    .line 163
    const/4 p2, 0x2

    .line 164
    const/16 p3, 0x0

    .line 165
    .line 166
    const/16 p5, 0x1

    .line 167
    .line 168
    const/16 p6, 0x0

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p6}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 171
    .line 172
    .line 173
    return v8

    .line 174
    :cond_e
    if-eqz v1, :cond_f

    .line 175
    .line 176
    return v9

    .line 177
    :cond_f
    return v8

    .line 178
    :cond_10
    move/from16 v7, p5

    .line 179
    .line 180
    :cond_11
    const/4 v6, 0x0

    .line 181
    invoke-static {v11, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    move-object v0, p0

    .line 186
    move v4, v1

    .line 187
    move-object v1, v5

    .line 188
    move v5, v7

    .line 189
    move-object v7, v3

    .line 190
    move/from16 v3, p3

    .line 191
    .line 192
    invoke-virtual/range {v0 .. v7}, Lׅ/p21;->p(Lׅ/z22;IIIIZLjava/lang/String;)I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    return v1

    .line 197
    :cond_12
    and-int/lit16 v0, v3, 0x2000

    .line 198
    .line 199
    if-nez v0, :cond_17

    .line 200
    .line 201
    const/4 v0, -0x4

    .line 202
    const v3, 0x7f0d0056

    .line 203
    .line 204
    .line 205
    const v4, 0x7f0d015d

    .line 206
    .line 207
    .line 208
    if-eq p1, v0, :cond_15

    .line 209
    .line 210
    const/4 v0, -0x3

    .line 211
    if-eq p1, v0, :cond_14

    .line 212
    .line 213
    if-eq p1, v7, :cond_13

    .line 214
    .line 215
    goto :goto_6

    .line 216
    :cond_13
    if-eq p2, v8, :cond_17

    .line 217
    .line 218
    iget-object v0, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 219
    .line 220
    invoke-static {v0, v4}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iget-object v1, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 225
    .line 226
    const v2, 0x7f080975

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    iget-object v2, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 234
    .line 235
    const v4, 0x7f0803f5

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    new-array v4, v8, [Ljava/lang/CharSequence;

    .line 243
    .line 244
    aput-object v1, v4, v6

    .line 245
    .line 246
    aput-object v2, v4, v9

    .line 247
    .line 248
    invoke-interface {v0, v3, v6, v6, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_14
    iget-object v0, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 253
    .line 254
    invoke-static {v0, v4}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v1, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 259
    .line 260
    const v2, 0x7f0801dd

    .line 261
    .line 262
    .line 263
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-interface {v0, v3, v6, v6, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    goto :goto_6

    .line 271
    :cond_15
    invoke-virtual {v5}, Lׅ/pi1;->getShuffleMode()I

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_16

    .line 276
    .line 277
    const v0, 0x7f0808d5

    .line 278
    .line 279
    .line 280
    goto :goto_5

    .line 281
    :cond_16
    const v0, 0x7f08091b

    .line 282
    .line 283
    .line 284
    :goto_5
    iget-object v1, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 285
    .line 286
    invoke-static {v1, v4}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    iget-object v2, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 291
    .line 292
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-interface {v1, v3, v6, v6, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :cond_17
    :goto_6
    return v6
.end method

.method public final Р(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/pi1;->supportsCategoryNavigation()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Lׅ/pi1;->nextCategory(Z)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    or-int/lit8 v6, p1, 0x3

    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    const-string v8, "playNextCategory"

    .line 21
    .line 22
    const/4 v4, -0x1

    .line 23
    const/4 v5, 0x0

    .line 24
    move-object v2, p0

    .line 25
    invoke-virtual/range {v2 .. v8}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final С(ILׅ/z22;ZZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/p21;->A:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    const v1, 0x7f0d0096

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1, p3, p1, p2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/p11;->K:Lׅ/q11;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 29
    .line 30
    invoke-virtual {v0, p2}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->у()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2, p4, v0, p2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    int-to-long v3, v3

    .line 51
    invoke-virtual {v1, p2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 55
    .line 56
    xor-int/lit8 p2, p3, 0x1

    .line 57
    .line 58
    iget-object p3, p1, Lׅ/f11;->А:Lׅ/p21;

    .line 59
    .line 60
    invoke-virtual {p3}, Lׅ/p21;->Х()Lׅ/z22;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    if-eqz p3, :cond_3

    .line 65
    .line 66
    iget-boolean v0, p1, Lׅ/f11;->Н:Z

    .line 67
    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    sget-boolean v0, Lׅ/f11;->H:Z

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    :cond_2
    iget-object p1, p1, Lׅ/f11;->x:Lׅ/ky0;

    .line 75
    .line 76
    invoke-interface {p1, p3, p4, p2}, Lׅ/ky0;->Х(Lׅ/z22;ZZ)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public final Х()Lׅ/z22;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p21;->у:Lׅ/r21;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/r21;->В:Lׅ/z22;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final о(Lׅ/r21;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    iget-object v1, p1, Lׅ/r21;->В:Lׅ/z22;

    .line 6
    .line 7
    invoke-virtual {p0, p2, v1}, Lׅ/p21;->К(ILׅ/z22;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/high16 v2, 0x40000

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    iget p2, p1, Lׅ/r21;->Х:I

    .line 16
    .line 17
    and-int/2addr p2, v2

    .line 18
    if-nez p2, :cond_3

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget p2, v1, Lׅ/z22;->c0:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, p2, v1}, Lcom/auris/audioplayer/processing/Pipeline2;->b(IZ)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget p2, p1, Lׅ/r21;->Х:I

    .line 29
    .line 30
    or-int/2addr p2, v2

    .line 31
    iput p2, p1, Lׅ/r21;->Х:I

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget p2, p1, Lׅ/r21;->Х:I

    .line 35
    .line 36
    and-int/2addr p2, v2

    .line 37
    if-eqz p2, :cond_3

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget p2, v1, Lׅ/z22;->c0:I

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, p2, v1}, Lcom/auris/audioplayer/processing/Pipeline2;->b(IZ)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget p2, p1, Lׅ/r21;->Х:I

    .line 48
    .line 49
    const v0, -0x40001

    .line 50
    .line 51
    .line 52
    and-int/2addr p2, v0

    .line 53
    iput p2, p1, Lׅ/r21;->Х:I

    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public final р(IIZ)Z
    .locals 9

    .line 1
    iget-object v1, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    return v7

    .line 7
    :cond_0
    iget-object v2, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v4, 0x2

    .line 18
    const/4 v8, 0x1

    .line 19
    if-nez p3, :cond_2

    .line 20
    .line 21
    if-eq v2, v8, :cond_1

    .line 22
    .line 23
    if-ne v2, v4, :cond_2

    .line 24
    .line 25
    :cond_1
    const/4 v2, 0x0

    .line 26
    iget-object v5, p0, Lׅ/p21;->B:Lׅ/v11;

    .line 27
    .line 28
    invoke-virtual {v5, v2}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/16 v6, 0x1388

    .line 33
    .line 34
    if-le v2, v6, :cond_2

    .line 35
    .line 36
    sget-object v2, Lׅ/b40;->d0:Lׅ/xu1;

    .line 37
    .line 38
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {v3}, Lׅ/z22;->O()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-ne v2, v8, :cond_2

    .line 49
    .line 50
    invoke-virtual {v5, v7, v8}, Lׅ/v11;->Р(IZ)V

    .line 51
    .line 52
    .line 53
    return v8

    .line 54
    :cond_2
    invoke-virtual {v1}, Lׅ/pi1;->prev()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    and-int/lit8 v2, p2, -0x8

    .line 59
    .line 60
    or-int/2addr v4, v2

    .line 61
    const/4 v5, 0x0

    .line 62
    const-string v6, "playWhatInNp"

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    move-object v0, p0

    .line 66
    move v2, p1

    .line 67
    invoke-virtual/range {v0 .. v6}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    return v8

    .line 74
    :cond_3
    return v7
.end method

.method public final с(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p21;->X:Lׅ/pi1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/pi1;->setRepeatMode(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/p21;->у:Lׅ/r21;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, Lׅ/p21;->о(Lׅ/r21;I)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lׅ/p21;->y:Lׅ/r21;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, Lׅ/p21;->о(Lׅ/r21;I)V

    .line 21
    .line 22
    .line 23
    :cond_2
    const/4 p1, 0x1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p0, p1, v0}, Lׅ/p21;->c(ZZ)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final у()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lׅ/z22;->о()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    xor-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    iget-object v2, p0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 15
    .line 16
    iget-object v2, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 17
    .line 18
    const v3, 0x7f0d0037

    .line 19
    .line 20
    .line 21
    invoke-static {v2, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-wide v3, v0, Lׅ/z22;->В:J

    .line 26
    .line 27
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v3, 0x7f0d0022

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-interface {v2, v3, v1, v4, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final х(Lׅ/r21;ZI)Z
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/p21;->X:Lׅ/pi1;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v4, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 12
    .line 13
    if-eqz v4, :cond_1

    .line 14
    .line 15
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1}, Lׅ/p21;->А()V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    const/4 v6, 0x2

    .line 29
    if-eqz v5, :cond_2

    .line 30
    .line 31
    iget v5, v0, Lׅ/r21;->A:I

    .line 32
    .line 33
    if-ne v5, v6, :cond_2

    .line 34
    .line 35
    :goto_0
    return v3

    .line 36
    :cond_2
    if-eqz p2, :cond_3

    .line 37
    .line 38
    const/4 v7, 0x2

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    const/4 v7, 0x4

    .line 41
    :goto_1
    iput v7, v0, Lׅ/r21;->A:I

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    iget-object v8, v4, Lׅ/r21;->В:Lׅ/z22;

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_4
    move-object v8, v7

    .line 50
    :goto_2
    iget-object v9, v0, Lׅ/r21;->В:Lׅ/z22;

    .line 51
    .line 52
    iput-object v0, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 53
    .line 54
    iput-object v9, v1, Lׅ/p21;->К:Lׅ/z22;

    .line 55
    .line 56
    iget-object v10, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 57
    .line 58
    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    if-eqz v10, :cond_5

    .line 63
    .line 64
    iput-object v7, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 65
    .line 66
    :cond_5
    const/4 v10, 0x1

    .line 67
    move/from16 v11, p3

    .line 68
    .line 69
    if-eq v11, v10, :cond_6

    .line 70
    .line 71
    const/4 v11, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/4 v11, 0x0

    .line 74
    :goto_3
    if-ne v9, v8, :cond_7

    .line 75
    .line 76
    const/4 v12, 0x1

    .line 77
    goto :goto_4

    .line 78
    :cond_7
    const/4 v12, 0x0

    .line 79
    :goto_4
    if-nez v12, :cond_8

    .line 80
    .line 81
    invoke-virtual {v9}, Lׅ/z22;->p()Z

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    if-eqz v13, :cond_8

    .line 86
    .line 87
    iget-object v13, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 88
    .line 89
    iget-object v13, v13, Lcom/auris/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 90
    .line 91
    invoke-virtual {v13, v6, v3}, Lׅ/i;->x(IZ)V

    .line 92
    .line 93
    .line 94
    :cond_8
    iget v13, v0, Lׅ/r21;->х:I

    .line 95
    .line 96
    invoke-virtual {v1, v13, v9, v12, v11}, Lׅ/p21;->С(ILׅ/z22;ZZ)V

    .line 97
    .line 98
    .line 99
    iput v3, v0, Lׅ/r21;->х:I

    .line 100
    .line 101
    iget-object v0, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 102
    .line 103
    if-eqz p2, :cond_a

    .line 104
    .line 105
    iget-object v11, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 106
    .line 107
    invoke-virtual {v11}, Lׅ/v11;->Х()Lׅ/u21;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    if-nez v11, :cond_9

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_9
    iget-object v13, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 115
    .line 116
    iget v14, v13, Lׅ/c21;->р:I

    .line 117
    .line 118
    iget-object v13, v13, Lׅ/c21;->О:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v11, v9, v14, v13, v3}, Lׅ/u21;->k(Lׅ/z22;ILjava/lang/String;Z)V

    .line 121
    .line 122
    .line 123
    :cond_a
    :goto_5
    if-nez v12, :cond_b

    .line 124
    .line 125
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 126
    .line 127
    if-eqz v0, :cond_b

    .line 128
    .line 129
    iget-object v11, v0, Lׅ/t11;->B:Lׅ/lv0;

    .line 130
    .line 131
    iget v11, v11, Lׅ/lv0;->A:I

    .line 132
    .line 133
    if-ne v11, v10, :cond_b

    .line 134
    .line 135
    invoke-virtual {v0, v10}, Lׅ/t11;->А(Z)V

    .line 136
    .line 137
    .line 138
    :cond_b
    invoke-virtual {v1, v3, v3}, Lׅ/p21;->o(IZ)V

    .line 139
    .line 140
    .line 141
    if-eqz v8, :cond_1d

    .line 142
    .line 143
    iget-object v0, v1, Lׅ/p21;->x:Lׅ/z11;

    .line 144
    .line 145
    if-eqz v0, :cond_1d

    .line 146
    .line 147
    iget-object v9, v9, Lׅ/z22;->e0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 148
    .line 149
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    and-int/lit16 v9, v9, 0x1000

    .line 154
    .line 155
    if-eqz v9, :cond_c

    .line 156
    .line 157
    const/4 v9, 0x1

    .line 158
    goto :goto_6

    .line 159
    :cond_c
    const/4 v9, 0x0

    .line 160
    :goto_6
    invoke-virtual {v2}, Lׅ/pi1;->getRepeatMode()I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    iget-object v11, v0, Lׅ/z11;->В:Lׅ/mg1;

    .line 165
    .line 166
    iget-object v13, v0, Lׅ/z11;->А:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v13, Landroid/database/sqlite/SQLiteDatabase;

    .line 169
    .line 170
    iget-object v14, v0, Lׅ/z11;->B:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v14, Lcom/auris/audioplayer/Application;

    .line 173
    .line 174
    iget-wide v5, v8, Lׅ/z22;->В:J

    .line 175
    .line 176
    iget v7, v8, Lׅ/z22;->d:I

    .line 177
    .line 178
    iget-boolean v15, v8, Lׅ/z22;->e:Z

    .line 179
    .line 180
    invoke-virtual {v8}, Lׅ/z22;->p()Z

    .line 181
    .line 182
    .line 183
    move-result v17

    .line 184
    if-nez v17, :cond_1d

    .line 185
    .line 186
    :try_start_0
    iget v10, v8, Lׅ/z22;->s:I

    .line 187
    .line 188
    if-eqz v10, :cond_10

    .line 189
    .line 190
    if-nez v15, :cond_10

    .line 191
    .line 192
    invoke-virtual {v8}, Lׅ/z22;->P()Z

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    if-eqz v10, :cond_10

    .line 197
    .line 198
    invoke-virtual {v8}, Lׅ/z22;->Р()Z

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    if-eqz v10, :cond_10

    .line 203
    .line 204
    iget v10, v8, Lׅ/z22;->w:I

    .line 205
    .line 206
    iget v3, v8, Lׅ/z22;->O:I

    .line 207
    .line 208
    if-lez v10, :cond_10

    .line 209
    .line 210
    if-eq v10, v3, :cond_10

    .line 211
    .line 212
    sub-int/2addr v10, v3

    .line 213
    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    const/16 v10, 0x1f4

    .line 218
    .line 219
    if-lt v3, v10, :cond_10

    .line 220
    .line 221
    iget-object v3, v0, Lׅ/z11;->x:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v3, Landroid/database/sqlite/SQLiteStatement;

    .line 224
    .line 225
    if-nez v3, :cond_d

    .line 226
    .line 227
    const-string v3, "UPDATE folder_files SET duration=?, meta=? WHERE _id=?"

    .line 228
    .line 229
    invoke-virtual {v13, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    iput-object v3, v0, Lׅ/z11;->x:Ljava/lang/Object;

    .line 234
    .line 235
    :cond_d
    iget-object v10, v0, Lׅ/z11;->х:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v10, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    const/4 v1, 0x0

    .line 240
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 241
    .line 242
    .line 243
    sget-object v1, Lׅ/l50;->Р:Lׅ/cc0;

    .line 244
    .line 245
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    invoke-static {v7}, Lׅ/cc0;->А(I)Lׅ/l50;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {v11}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 253
    .line 254
    .line 255
    move-result-object v18
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 256
    move-object/from16 v28, v4

    .line 257
    .line 258
    const v4, 0x7f0800b7

    .line 259
    .line 260
    .line 261
    :try_start_1
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v19

    .line 265
    const v4, 0x7f0802d1

    .line 266
    .line 267
    .line 268
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v20

    .line 272
    const v4, 0x7f080925

    .line 273
    .line 274
    .line 275
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v21

    .line 279
    iget v4, v8, Lׅ/z22;->d:I

    .line 280
    .line 281
    if-eqz v1, :cond_e

    .line 282
    .line 283
    iget-object v1, v1, Lׅ/l50;->B:Ljava/lang/String;

    .line 284
    .line 285
    move-object/from16 v23, v1

    .line 286
    .line 287
    goto :goto_7

    .line 288
    :catch_0
    move-exception v0

    .line 289
    goto/16 :goto_f

    .line 290
    .line 291
    :cond_e
    const/16 v23, 0x0

    .line 292
    .line 293
    :goto_7
    invoke-virtual {v8}, Lׅ/z22;->Н()I

    .line 294
    .line 295
    .line 296
    move-result v24

    .line 297
    iget v1, v8, Lׅ/z22;->s:I

    .line 298
    .line 299
    move/from16 v25, v1

    .line 300
    .line 301
    iget v1, v8, Lׅ/z22;->u:I

    .line 302
    .line 303
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    const/16 v27, 0x0

    .line 307
    .line 308
    move/from16 v26, v1

    .line 309
    .line 310
    move/from16 v22, v4

    .line 311
    .line 312
    move-object/from16 v18, v10

    .line 313
    .line 314
    invoke-static/range {v18 .. v27}, Lׅ/uf1;->b1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    if-eqz v15, :cond_f

    .line 322
    .line 323
    const/4 v4, 0x0

    .line 324
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v11}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    const v11, 0x7f08017e

    .line 332
    .line 333
    .line 334
    invoke-virtual {v14, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    invoke-virtual {v8}, Lׅ/z22;->Н()I

    .line 339
    .line 340
    .line 341
    move-result v14

    .line 342
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    invoke-static {v10, v1, v11, v14}, Lׅ/uf1;->a1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    :cond_f
    iget v4, v8, Lׅ/z22;->w:I

    .line 353
    .line 354
    int-to-long v10, v4

    .line 355
    const/4 v4, 0x1

    .line 356
    invoke-virtual {v3, v4, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 357
    .line 358
    .line 359
    const/4 v15, 0x2

    .line 360
    invoke-virtual {v3, v15, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 361
    .line 362
    .line 363
    const/4 v1, 0x3

    .line 364
    invoke-virtual {v3, v1, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 371
    .line 372
    .line 373
    goto :goto_8

    .line 374
    :catch_1
    move-exception v0

    .line 375
    move-object/from16 v28, v4

    .line 376
    .line 377
    goto/16 :goto_f

    .line 378
    .line 379
    :cond_10
    move-object/from16 v28, v4

    .line 380
    .line 381
    :goto_8
    iget v1, v8, Lׅ/z22;->d0:I

    .line 382
    .line 383
    if-ltz v1, :cond_12

    .line 384
    .line 385
    if-nez v9, :cond_12

    .line 386
    .line 387
    invoke-virtual {v8}, Lׅ/z22;->Н()I

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    add-int/lit16 v3, v3, -0x7d0

    .line 392
    .line 393
    if-lt v1, v3, :cond_11

    .line 394
    .line 395
    goto :goto_9

    .line 396
    :cond_11
    move v3, v1

    .line 397
    goto :goto_a

    .line 398
    :cond_12
    :goto_9
    const/4 v3, 0x0

    .line 399
    :goto_a
    sget-object v4, Lׅ/b40;->m1:Lׅ/av1;

    .line 400
    .line 401
    iget v4, v4, Lׅ/qg0;->А:I

    .line 402
    .line 403
    const/16 v9, 0x64

    .line 404
    .line 405
    const/4 v10, 0x0

    .line 406
    invoke-static {v4, v10, v9}, Lcom/auris/utils/Utils;->у(III)I

    .line 407
    .line 408
    .line 409
    move-result v4

    .line 410
    int-to-float v4, v4

    .line 411
    const/high16 v9, 0x42c80000    # 100.0f

    .line 412
    .line 413
    div-float/2addr v4, v9

    .line 414
    invoke-virtual {v8}, Lׅ/z22;->Н()I

    .line 415
    .line 416
    .line 417
    move-result v9

    .line 418
    int-to-float v9, v9

    .line 419
    mul-float v9, v9, v4

    .line 420
    .line 421
    invoke-static {v9}, Lkotlin/math/MathKt;->А(F)I

    .line 422
    .line 423
    .line 424
    move-result v4

    .line 425
    add-int/lit16 v4, v4, -0x3e8

    .line 426
    .line 427
    const/4 v10, 0x0

    .line 428
    invoke-static {v10, v4}, Ljava/lang/Math;->max(II)I

    .line 429
    .line 430
    .line 431
    move-result v4

    .line 432
    iget v9, v8, Lׅ/z22;->y:I

    .line 433
    .line 434
    iget v11, v8, Lׅ/z22;->x:I

    .line 435
    .line 436
    const/16 v17, 0x1

    .line 437
    .line 438
    add-int/lit8 v11, v11, -0x1

    .line 439
    .line 440
    if-ne v9, v11, :cond_13

    .line 441
    .line 442
    const/4 v9, 0x1

    .line 443
    goto :goto_b

    .line 444
    :cond_13
    const/4 v9, 0x0

    .line 445
    :goto_b
    invoke-virtual {v8}, Lׅ/z22;->х()I

    .line 446
    .line 447
    .line 448
    move-result v11

    .line 449
    if-nez v11, :cond_14

    .line 450
    .line 451
    const/4 v11, 0x4

    .line 452
    if-ne v2, v11, :cond_14

    .line 453
    .line 454
    const/4 v11, 0x1

    .line 455
    goto :goto_c

    .line 456
    :cond_14
    const/4 v11, 0x0

    .line 457
    :goto_c
    if-nez v9, :cond_15

    .line 458
    .line 459
    if-nez v11, :cond_15

    .line 460
    .line 461
    const/4 v9, 0x3

    .line 462
    if-ne v2, v9, :cond_16

    .line 463
    .line 464
    :cond_15
    iget-object v2, v8, Lׅ/z22;->e0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 465
    .line 466
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    and-int/lit16 v2, v2, 0x4000

    .line 471
    .line 472
    if-eqz v2, :cond_16

    .line 473
    .line 474
    const/4 v2, 0x1

    .line 475
    goto :goto_d

    .line 476
    :cond_16
    const/4 v2, 0x0

    .line 477
    :goto_d
    if-ge v1, v4, :cond_17

    .line 478
    .line 479
    if-eqz v12, :cond_18

    .line 480
    .line 481
    if-nez v1, :cond_18

    .line 482
    .line 483
    if-nez v2, :cond_17

    .line 484
    .line 485
    if-eqz v11, :cond_18

    .line 486
    .line 487
    :cond_17
    const/4 v10, 0x1

    .line 488
    :cond_18
    iget-object v1, v8, Lׅ/z22;->Y:Lׅ/tf1;

    .line 489
    .line 490
    invoke-virtual {v1}, Lׅ/uf1;->r1()Z

    .line 491
    .line 492
    .line 493
    move-result v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 494
    const-string v2, "UPDATE folder_files SET last_pos=? WHERE _id=?"

    .line 495
    .line 496
    if-eqz v1, :cond_1a

    .line 497
    .line 498
    if-eqz v10, :cond_19

    .line 499
    .line 500
    :try_start_2
    iget-object v1, v0, Lׅ/z11;->y:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 503
    .line 504
    if-nez v1, :cond_1c

    .line 505
    .line 506
    const-string v1, "UPDATE folder_files SET last_pos=?, played_fully_at=played_at, total_played_times=total_played_times+1 WHERE _id=?"

    .line 507
    .line 508
    invoke-virtual {v13, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    iput-object v1, v0, Lׅ/z11;->y:Ljava/lang/Object;

    .line 513
    .line 514
    goto :goto_e

    .line 515
    :cond_19
    iget-object v1, v0, Lׅ/z11;->у:Ljava/lang/Object;

    .line 516
    .line 517
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 518
    .line 519
    if-nez v1, :cond_1c

    .line 520
    .line 521
    iget-object v1, v0, Lׅ/z11;->А:Ljava/lang/Object;

    .line 522
    .line 523
    check-cast v1, Landroid/database/sqlite/SQLiteDatabase;

    .line 524
    .line 525
    invoke-virtual {v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    iput-object v1, v0, Lׅ/z11;->у:Ljava/lang/Object;

    .line 530
    .line 531
    goto :goto_e

    .line 532
    :cond_1a
    if-eqz v10, :cond_1b

    .line 533
    .line 534
    iget-object v1, v0, Lׅ/z11;->X:Ljava/lang/Object;

    .line 535
    .line 536
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 537
    .line 538
    goto :goto_e

    .line 539
    :cond_1b
    iget-object v1, v0, Lׅ/z11;->у:Ljava/lang/Object;

    .line 540
    .line 541
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 542
    .line 543
    if-nez v1, :cond_1c

    .line 544
    .line 545
    iget-object v1, v0, Lׅ/z11;->А:Ljava/lang/Object;

    .line 546
    .line 547
    check-cast v1, Landroid/database/sqlite/SQLiteDatabase;

    .line 548
    .line 549
    invoke-virtual {v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    iput-object v1, v0, Lׅ/z11;->у:Ljava/lang/Object;

    .line 554
    .line 555
    :cond_1c
    :goto_e
    int-to-long v2, v3

    .line 556
    const/4 v4, 0x1

    .line 557
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 558
    .line 559
    .line 560
    const/4 v15, 0x2

    .line 561
    invoke-virtual {v1, v15, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 568
    .line 569
    .line 570
    invoke-static {v7}, Lׅ/u31;->g(I)Z

    .line 571
    .line 572
    .line 573
    move-result v1

    .line 574
    if-nez v1, :cond_1e

    .line 575
    .line 576
    iget-object v1, v8, Lׅ/z22;->b0:Lׅ/ci1;

    .line 577
    .line 578
    instance-of v2, v1, Lׅ/jh1;

    .line 579
    .line 580
    if-eqz v2, :cond_1e

    .line 581
    .line 582
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryListMemorizable"

    .line 583
    .line 584
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    move-object v9, v1

    .line 588
    check-cast v9, Lׅ/jh1;

    .line 589
    .line 590
    iget-object v1, v0, Lׅ/z11;->А:Ljava/lang/Object;

    .line 591
    .line 592
    move-object v10, v1

    .line 593
    check-cast v10, Landroid/database/sqlite/SQLiteDatabase;

    .line 594
    .line 595
    iget-object v11, v8, Lׅ/z22;->h:Landroid/net/Uri;

    .line 596
    .line 597
    iget-wide v12, v8, Lׅ/z22;->В:J

    .line 598
    .line 599
    iget-wide v14, v8, Lׅ/z22;->B:J

    .line 600
    .line 601
    iget-object v0, v0, Lׅ/z11;->A:Ljava/lang/Object;

    .line 602
    .line 603
    move-object/from16 v16, v0

    .line 604
    .line 605
    check-cast v16, Lׅ/yf0;

    .line 606
    .line 607
    invoke-interface/range {v9 .. v16}, Lׅ/jh1;->о(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JJLׅ/yf0;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 608
    .line 609
    .line 610
    goto :goto_10

    .line 611
    :goto_f
    const-string v1, "RNPUpdater"

    .line 612
    .line 613
    const-string v2, ""

    .line 614
    .line 615
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 616
    .line 617
    .line 618
    goto :goto_10

    .line 619
    :cond_1d
    move-object/from16 v28, v4

    .line 620
    .line 621
    :cond_1e
    :goto_10
    if-eqz v28, :cond_1f

    .line 622
    .line 623
    invoke-virtual/range {v28 .. v28}, Lׅ/r21;->В()V

    .line 624
    .line 625
    .line 626
    :cond_1f
    const/16 v17, 0x1

    .line 627
    .line 628
    return v17
.end method
