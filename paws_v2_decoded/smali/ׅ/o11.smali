.class public final Lׅ/o11;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static О:Z


# instance fields
.field public final A:Lcom/maxmpz/widget/MsgBus;

.field public final B:Lׅ/s01;

.field public H:I

.field public K:I

.field public P:Z

.field public X:Lׅ/eh1;

.field public p:Z

.field public x:Lׅ/w01;

.field public y:Lׅ/q11;

.field public final А:Lׅ/h11;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public volatile К:Lׅ/m22;

.field public Н:Z

.field public Р:Z

.field public Х:Lׅ/p01;

.field public р:Z

.field public у:Lׅ/q11;

.field public final х:Lׅ/bf1;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/s01;Lׅ/h11;Lcom/maxmpz/widget/MsgBus;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/o11;->А:Lׅ/h11;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/o11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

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
    check-cast p1, Lׅ/bf1;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iput-object p1, p0, Lׅ/o11;->х:Lׅ/bf1;

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    iput-boolean p1, p0, Lׅ/o11;->P:Z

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

.method public static X(Lׅ/o11;ZZI)V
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
    iget-object v3, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 28
    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_3
    iget-object v11, p0, Lׅ/o11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    iget-object v4, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 36
    .line 37
    iget-object v12, v4, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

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
    invoke-virtual {v3}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_7

    .line 52
    .line 53
    invoke-interface {v11, v13, v7, v7, v14}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget v3, v12, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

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
    invoke-virtual/range {v0 .. v6}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 70
    .line 71
    .line 72
    iput-boolean v7, p0, Lׅ/o11;->Р:Z

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v3, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 76
    .line 77
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 78
    .line 79
    iget-boolean v4, v3, Lׅ/n11;->К:Z

    .line 80
    .line 81
    if-eqz v4, :cond_5

    .line 82
    .line 83
    invoke-virtual {v3}, Lׅ/n11;->А()V

    .line 84
    .line 85
    .line 86
    :cond_5
    iget-boolean v1, v1, Lׅ/m22;->f:Z

    .line 87
    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    const/4 v2, 0x5

    .line 91
    :cond_6
    invoke-virtual {v12, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h(I)V

    .line 92
    .line 93
    .line 94
    iput-boolean v9, p0, Lׅ/o11;->Р:Z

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
    invoke-interface {v11, v13, v7, v7, v14}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_8
    if-eqz v8, :cond_9

    .line 107
    .line 108
    invoke-virtual {p0, v9, v7}, Lׅ/o11;->o(IZ)V

    .line 109
    .line 110
    .line 111
    :cond_9
    iget v1, p0, Lׅ/o11;->H:I

    .line 112
    .line 113
    if-eqz v1, :cond_a

    .line 114
    .line 115
    iput v7, p0, Lׅ/o11;->H:I

    .line 116
    .line 117
    iget-object v1, p0, Lׅ/o11;->А:Lׅ/h11;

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
    iget-object v1, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 131
    .line 132
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 133
    .line 134
    invoke-virtual {v1}, Lׅ/n11;->А()V

    .line 135
    .line 136
    .line 137
    const/4 v1, 0x3

    .line 138
    invoke-virtual {v12, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h(I)V

    .line 139
    .line 140
    .line 141
    :cond_b
    iget-object v1, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 142
    .line 143
    invoke-virtual {p0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    if-nez v2, :cond_c

    .line 148
    .line 149
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 150
    .line 151
    const v3, 0x7f0d0097

    .line 152
    .line 153
    .line 154
    invoke-interface {v2, v3, v7, v7, v14}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 158
    .line 159
    if-eqz v2, :cond_c

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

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
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 179
    .line 180
    invoke-virtual {v0, v7}, Lׅ/c01;->B(Z)V

    .line 181
    .line 182
    .line 183
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 184
    .line 185
    iget-boolean v1, v0, Lׅ/jm;->A:Z

    .line 186
    .line 187
    if-eqz v1, :cond_d

    .line 188
    .line 189
    invoke-virtual {v0}, Lׅ/jm;->В()V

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
    iget-object v0, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-boolean v2, v1, Lׅ/o11;->P:Z

    .line 8
    .line 9
    const/4 v10, 0x0

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    sget-object v2, Lׅ/ei1;->x:Lׅ/jp;

    .line 13
    .line 14
    iget-object v3, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 15
    .line 16
    monitor-enter v2

    .line 17
    :try_start_0
    sget-object v4, Lׅ/ei1;->H:[Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {v3}, Lׅ/jp;->Х(Landroid/content/Context;)[Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    sput-object v4, Lׅ/ei1;->H:[Ljava/lang/String;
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
    const/16 v21, 0x0

    .line 34
    .line 35
    goto/16 :goto_17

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
    iget-object v2, v1, Lׅ/o11;->B:Lׅ/s01;

    .line 41
    .line 42
    invoke-virtual {v2}, Lׅ/s01;->y()Z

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
    invoke-virtual {v1}, Lׅ/o11;->Х()Lׅ/m22;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_4

    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_4
    if-eqz p1, :cond_5

    .line 67
    .line 68
    invoke-virtual {v1, v10, v12}, Lׅ/o11;->o(IZ)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v1, Lׅ/o11;->X:Lׅ/eh1;

    .line 72
    .line 73
    if-eqz v2, :cond_5

    .line 74
    .line 75
    invoke-virtual {v2}, Lׅ/eh1;->close()V

    .line 76
    .line 77
    .line 78
    :cond_5
    iget-object v13, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 79
    .line 80
    const-string v2, "PSTrackManager"

    .line 81
    .line 82
    const-string v3, "loadState() bad uri="

    .line 83
    .line 84
    iget-object v14, v1, Lׅ/o11;->X:Lׅ/eh1;

    .line 85
    .line 86
    if-nez v14, :cond_6

    .line 87
    .line 88
    goto/16 :goto_12

    .line 89
    .line 90
    :cond_6
    iget-object v4, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 91
    .line 92
    iget-object v5, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 93
    .line 94
    if-eqz v4, :cond_7

    .line 95
    .line 96
    iget-object v4, v4, Lׅ/q11;->В:Lׅ/m22;

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_7
    if-eqz v5, :cond_8

    .line 100
    .line 101
    iget-object v4, v5, Lׅ/q11;->В:Lׅ/m22;

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_8
    move-object v4, v11

    .line 105
    :goto_2
    if-eqz v4, :cond_e

    .line 106
    .line 107
    iget-boolean v5, v1, Lׅ/o11;->Н:Z

    .line 108
    .line 109
    if-eqz v5, :cond_e

    .line 110
    .line 111
    invoke-virtual {v4}, Lׅ/m22;->p()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_e

    .line 116
    .line 117
    iget-object v15, v4, Lׅ/m22;->b0:Landroid/net/Uri;

    .line 118
    .line 119
    const/16 v18, 0x0

    .line 120
    .line 121
    const/16 v19, 0x0

    .line 122
    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    const/16 v17, -0x1

    .line 126
    .line 127
    invoke-virtual/range {v14 .. v19}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-gtz v5, :cond_9

    .line 132
    .line 133
    goto/16 :goto_5

    .line 134
    .line 135
    :cond_9
    invoke-virtual {v14}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    if-eqz v5, :cond_a

    .line 140
    .line 141
    invoke-virtual {v5}, Lׅ/m22;->p()Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-nez v6, :cond_a

    .line 146
    .line 147
    iget-object v5, v5, Lׅ/m22;->у:Ljava/lang/String;

    .line 148
    .line 149
    iget-object v6, v4, Lׅ/m22;->у:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-nez v5, :cond_a

    .line 156
    .line 157
    iget-object v4, v4, Lׅ/m22;->b0:Landroid/net/Uri;

    .line 158
    .line 159
    invoke-virtual {v14, v4}, Lׅ/eh1;->getLibraryPathForExternalStorageUri(Landroid/net/Uri;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    goto :goto_3

    .line 164
    :cond_a
    move-object v4, v11

    .line 165
    :goto_3
    invoke-virtual {v1, v10, v4}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-nez v4, :cond_b

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_b
    iget-object v0, v1, Lׅ/o11;->X:Lׅ/eh1;

    .line 173
    .line 174
    if-eqz v0, :cond_c

    .line 175
    .line 176
    invoke-virtual {v0}, Lׅ/eh1;->getRepeatMode()I

    .line 177
    .line 178
    .line 179
    move-result v10

    .line 180
    :cond_c
    iget-object v0, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 181
    .line 182
    if-eqz v0, :cond_d

    .line 183
    .line 184
    invoke-virtual {v1, v0, v10}, Lׅ/o11;->о(Lׅ/q11;I)V

    .line 185
    .line 186
    .line 187
    :cond_d
    iget-object v0, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 188
    .line 189
    if-eqz v0, :cond_10

    .line 190
    .line 191
    invoke-virtual {v1, v0, v10}, Lׅ/o11;->о(Lׅ/q11;I)V

    .line 192
    .line 193
    .line 194
    return v12

    .line 195
    :cond_e
    if-eqz v4, :cond_12

    .line 196
    .line 197
    iget-boolean v5, v1, Lׅ/o11;->Н:Z

    .line 198
    .line 199
    if-eqz v5, :cond_12

    .line 200
    .line 201
    invoke-virtual {v4, v12}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 206
    .line 207
    .line 208
    move-result-object v15

    .line 209
    if-eqz v15, :cond_12

    .line 210
    .line 211
    const/16 v18, 0x0

    .line 212
    .line 213
    const/16 v19, 0x0

    .line 214
    .line 215
    const/16 v16, 0x0

    .line 216
    .line 217
    const/16 v17, -0x1

    .line 218
    .line 219
    invoke-virtual/range {v14 .. v19}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    if-lez v5, :cond_12

    .line 224
    .line 225
    invoke-virtual {v14}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    if-eqz v5, :cond_11

    .line 230
    .line 231
    if-ne v5, v4, :cond_f

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_f
    invoke-virtual {v1, v10, v11}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    if-eqz v4, :cond_12

    .line 239
    .line 240
    :cond_10
    :goto_4
    return v12

    .line 241
    :cond_11
    const-string v4, "npd track is null"

    .line 242
    .line 243
    invoke-static {v2, v4}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :cond_12
    :goto_5
    :try_start_2
    sget-object v4, Lׅ/u01;->H:Lׅ/fn0;

    .line 247
    .line 248
    iget-wide v4, v4, Lׅ/gn0;->B:J

    .line 249
    .line 250
    const-wide/16 v6, -0x2

    .line 251
    .line 252
    cmp-long v8, v4, v6

    .line 253
    .line 254
    if-nez v8, :cond_13

    .line 255
    .line 256
    const/4 v6, 0x1

    .line 257
    goto :goto_6

    .line 258
    :cond_13
    const/4 v6, 0x0

    .line 259
    :goto_6
    sget-object v7, Lׅ/u01;->O:Lׅ/yx1;

    .line 260
    .line 261
    iget-object v7, v7, Lׅ/zx1;->А:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 262
    .line 263
    if-nez v7, :cond_14

    .line 264
    .line 265
    :goto_7
    iput-boolean v12, v1, Lׅ/o11;->Н:Z

    .line 266
    .line 267
    goto/16 :goto_12

    .line 268
    .line 269
    :cond_14
    const-wide/16 v15, 0x0

    .line 270
    .line 271
    cmp-long v8, v4, v15

    .line 272
    .line 273
    if-nez v8, :cond_15

    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_15
    :try_start_3
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    if-eqz v7, :cond_26

    .line 281
    .line 282
    if-nez v6, :cond_16

    .line 283
    .line 284
    iget-object v8, v1, Lׅ/o11;->х:Lׅ/bf1;

    .line 285
    .line 286
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v7}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 290
    .line 291
    .line 292
    move-result-object v15

    .line 293
    invoke-static {v8, v15}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    invoke-static {v8}, Lׅ/pl2;->I(Lׅ/ph1;)Lׅ/ae1;

    .line 298
    .line 299
    .line 300
    move-result-object v8

    .line 301
    if-nez v8, :cond_16

    .line 302
    .line 303
    goto/16 :goto_11

    .line 304
    .line 305
    :goto_8
    const/4 v4, 0x1

    .line 306
    goto/16 :goto_18

    .line 307
    .line 308
    :catchall_1
    move-exception v0

    .line 309
    goto :goto_8

    .line 310
    :cond_16
    sget-object v8, Lׅ/u01;->р:Lׅ/yf0;

    .line 311
    .line 312
    iget v8, v8, Lׅ/zf0;->А:I

    .line 313
    .line 314
    sget-object v15, Lׅ/u01;->О:Lׅ/yf0;

    .line 315
    .line 316
    iget v11, v15, Lׅ/zf0;->А:I

    .line 317
    .line 318
    if-ltz v11, :cond_17

    .line 319
    .line 320
    const/4 v12, 0x5

    .line 321
    if-ge v11, v12, :cond_17

    .line 322
    .line 323
    goto :goto_9

    .line 324
    :cond_17
    new-instance v12, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    const-string v10, "loadState invalid shuffle="

    .line 327
    .line 328
    invoke-direct {v12, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v10

    .line 338
    invoke-static {v2, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 339
    .line 340
    .line 341
    const/4 v10, 0x0

    .line 342
    invoke-virtual {v15, v10}, Lׅ/zf0;->у(I)V

    .line 343
    .line 344
    .line 345
    sget-object v11, Lׅ/u01;->Н:Lׅ/u01;

    .line 346
    .line 347
    invoke-virtual {v11, v10}, Lׅ/m30;->c(Z)V

    .line 348
    .line 349
    .line 350
    const/4 v11, 0x0

    .line 351
    :goto_9
    sget-object v10, Lׅ/u01;->Р:Lׅ/yf0;

    .line 352
    .line 353
    iget v10, v10, Lׅ/zf0;->А:I

    .line 354
    .line 355
    sget-object v12, Lׅ/u01;->P:Lׅ/yf0;

    .line 356
    .line 357
    iget v12, v12, Lׅ/zf0;->А:I

    .line 358
    .line 359
    sget-object v15, Lׅ/u01;->p:Lׅ/yf0;

    .line 360
    .line 361
    move-wide/from16 v16, v4

    .line 362
    .line 363
    iget v4, v15, Lׅ/zf0;->А:I

    .line 364
    .line 365
    if-ltz v4, :cond_18

    .line 366
    .line 367
    const/4 v5, 0x6

    .line 368
    if-ge v4, v5, :cond_18

    .line 369
    .line 370
    move/from16 v18, v10

    .line 371
    .line 372
    goto :goto_a

    .line 373
    :cond_18
    new-instance v5, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    move/from16 v18, v10

    .line 376
    .line 377
    const-string v10, "loadState invalid repeat="

    .line 378
    .line 379
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v4

    .line 389
    invoke-static {v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 390
    .line 391
    .line 392
    const/4 v10, 0x0

    .line 393
    invoke-virtual {v15, v10}, Lׅ/zf0;->у(I)V

    .line 394
    .line 395
    .line 396
    sget-object v4, Lׅ/u01;->Н:Lׅ/u01;

    .line 397
    .line 398
    invoke-virtual {v4, v10}, Lׅ/m30;->c(Z)V

    .line 399
    .line 400
    .line 401
    const/4 v4, 0x0

    .line 402
    :goto_a
    invoke-virtual {v13, v12}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y(I)V

    .line 403
    .line 404
    .line 405
    const/4 v5, 0x2

    .line 406
    if-eq v12, v5, :cond_19

    .line 407
    .line 408
    const/4 v12, 0x2

    .line 409
    :cond_19
    invoke-virtual {v14}, Lׅ/eh1;->getRepeatMode()I

    .line 410
    .line 411
    .line 412
    move-result v10

    .line 413
    invoke-virtual {v14}, Lׅ/eh1;->getShuffleMode()I

    .line 414
    .line 415
    .line 416
    move-result v15

    .line 417
    invoke-virtual {v14, v4}, Lׅ/eh1;->setRepeatMode(I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v14, v11}, Lׅ/eh1;->setShuffleMode(I)Z

    .line 421
    .line 422
    .line 423
    if-ne v10, v4, :cond_1a

    .line 424
    .line 425
    if-ne v15, v11, :cond_1a

    .line 426
    .line 427
    sget-boolean v4, Lׅ/o11;->О:Z

    .line 428
    .line 429
    if-nez v4, :cond_1b

    .line 430
    .line 431
    :cond_1a
    const/4 v4, 0x1

    .line 432
    invoke-virtual {v1, v4, v4}, Lׅ/o11;->c(ZZ)V

    .line 433
    .line 434
    .line 435
    :cond_1b
    if-nez v6, :cond_1d

    .line 436
    .line 437
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    invoke-static/range {v16 .. v17}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v10

    .line 445
    invoke-virtual {v4, v10}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    const/4 v10, -0x1

    .line 450
    if-eq v8, v10, :cond_1c

    .line 451
    .line 452
    const-string v10, "pos"

    .line 453
    .line 454
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v8

    .line 458
    invoke-virtual {v4, v10, v8}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 459
    .line 460
    .line 461
    :cond_1c
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    move-object v15, v4

    .line 466
    goto :goto_b

    .line 467
    :cond_1d
    move-object v15, v7

    .line 468
    :goto_b
    if-nez v15, :cond_1f

    .line 469
    .line 470
    new-instance v4, Ljava/lang/StringBuilder;

    .line 471
    .line 472
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    const-string v3, " isRaw="

    .line 479
    .line 480
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v3

    .line 490
    new-instance v4, Ljava/lang/Exception;

    .line 491
    .line 492
    invoke-direct {v4}, Ljava/lang/Exception;-><init>()V

    .line 493
    .line 494
    .line 495
    invoke-static {v2, v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 496
    .line 497
    .line 498
    const/4 v4, 0x1

    .line 499
    :cond_1e
    :goto_c
    iput-boolean v4, v1, Lׅ/o11;->Н:Z

    .line 500
    .line 501
    goto/16 :goto_12

    .line 502
    .line 503
    :cond_1f
    if-eqz v12, :cond_20

    .line 504
    .line 505
    const/4 v4, 0x1

    .line 506
    if-eq v12, v4, :cond_21

    .line 507
    .line 508
    if-eq v12, v5, :cond_20

    .line 509
    .line 510
    const/16 v18, 0x0

    .line 511
    .line 512
    const/16 v19, 0x0

    .line 513
    .line 514
    const/16 v16, 0x0

    .line 515
    .line 516
    const/16 v17, -0x1

    .line 517
    .line 518
    :try_start_4
    invoke-virtual/range {v14 .. v19}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 519
    .line 520
    .line 521
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 522
    if-lez v2, :cond_1e

    .line 523
    .line 524
    iput-boolean v4, v1, Lׅ/o11;->Н:Z

    .line 525
    .line 526
    return v4

    .line 527
    :cond_20
    move v4, v12

    .line 528
    move-object v2, v15

    .line 529
    move/from16 v5, v18

    .line 530
    .line 531
    goto :goto_e

    .line 532
    :cond_21
    move-object v2, v15

    .line 533
    :try_start_5
    const-string v8, "loadState"

    .line 534
    .line 535
    const/4 v3, 0x0

    .line 536
    const/4 v6, 0x0

    .line 537
    const/4 v7, 0x0

    .line 538
    move v4, v12

    .line 539
    move/from16 v5, v18

    .line 540
    .line 541
    invoke-virtual/range {v1 .. v8}, Lׅ/o11;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 542
    .line 543
    .line 544
    move-result v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 545
    if-eqz v2, :cond_22

    .line 546
    .line 547
    const/4 v1, 0x1

    .line 548
    goto :goto_d

    .line 549
    :cond_22
    const/4 v1, 0x0

    .line 550
    :goto_d
    move v2, v1

    .line 551
    move-object/from16 v1, p0

    .line 552
    .line 553
    goto :goto_f

    .line 554
    :catchall_2
    move-exception v0

    .line 555
    const/4 v4, 0x1

    .line 556
    move-object/from16 v1, p0

    .line 557
    .line 558
    goto/16 :goto_18

    .line 559
    .line 560
    :goto_e
    :try_start_6
    const-string v8, "loadState"
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 561
    .line 562
    const/4 v3, 0x0

    .line 563
    const/4 v6, 0x0

    .line 564
    const/4 v7, 0x0

    .line 565
    move-object/from16 v1, p0

    .line 566
    .line 567
    :try_start_7
    invoke-virtual/range {v1 .. v8}, Lׅ/o11;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 568
    .line 569
    .line 570
    move-result v2

    .line 571
    if-eqz v2, :cond_23

    .line 572
    .line 573
    const/4 v2, 0x1

    .line 574
    goto :goto_f

    .line 575
    :cond_23
    const/4 v2, 0x0

    .line 576
    :goto_f
    iget-object v3, v13, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 577
    .line 578
    invoke-virtual {v3}, Lׅ/o11;->Х()Lׅ/m22;

    .line 579
    .line 580
    .line 581
    move-result-object v3

    .line 582
    iget-object v4, v13, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 583
    .line 584
    invoke-virtual {v4}, Lׅ/s01;->y()Z

    .line 585
    .line 586
    .line 587
    move-result v5

    .line 588
    if-eqz v5, :cond_25

    .line 589
    .line 590
    if-eqz v3, :cond_25

    .line 591
    .line 592
    invoke-virtual {v4}, Lׅ/s01;->Х()Lׅ/t11;

    .line 593
    .line 594
    .line 595
    move-result-object v4

    .line 596
    if-nez v4, :cond_24

    .line 597
    .line 598
    goto :goto_10

    .line 599
    :cond_24
    iget-object v5, v13, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 600
    .line 601
    iget v6, v5, Lׅ/z01;->р:I

    .line 602
    .line 603
    iget-object v5, v5, Lׅ/z01;->О:Ljava/lang/String;

    .line 604
    .line 605
    const/4 v7, 0x1

    .line 606
    invoke-virtual {v4, v3, v6, v5, v7}, Lׅ/t11;->k(Lׅ/m22;ILjava/lang/String;Z)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 607
    .line 608
    .line 609
    :cond_25
    :goto_10
    if-nez v2, :cond_27

    .line 610
    .line 611
    :cond_26
    :goto_11
    const/4 v4, 0x1

    .line 612
    goto :goto_c

    .line 613
    :cond_27
    const/4 v4, 0x1

    .line 614
    iput-boolean v4, v1, Lׅ/o11;->Н:Z

    .line 615
    .line 616
    return v4

    .line 617
    :catchall_3
    move-exception v0

    .line 618
    move-object/from16 v1, p0

    .line 619
    .line 620
    goto/16 :goto_8

    .line 621
    .line 622
    :goto_12
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 623
    .line 624
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    iget-object v0, v1, Lׅ/o11;->х:Lׅ/bf1;

    .line 629
    .line 630
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 631
    .line 632
    .line 633
    move-result-object v3

    .line 634
    invoke-virtual {v3}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    const-string v4, "folder_files._id"

    .line 639
    .line 640
    const-string v5, "folder_files.name"

    .line 641
    .line 642
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v4

    .line 646
    const/4 v6, 0x0

    .line 647
    const-string v7, "folder_files._id LIMIT 1"

    .line 648
    .line 649
    const/4 v5, 0x0

    .line 650
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    if-eqz v2, :cond_29

    .line 655
    .line 656
    :try_start_8
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 657
    .line 658
    .line 659
    move-result v3

    .line 660
    if-eqz v3, :cond_28

    .line 661
    .line 662
    const/4 v10, 0x0

    .line 663
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 664
    .line 665
    .line 666
    move-result-wide v3

    .line 667
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v3

    .line 683
    invoke-virtual {v0, v3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 688
    .line 689
    .line 690
    move-result-object v11
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 691
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 692
    .line 693
    .line 694
    move-object v2, v11

    .line 695
    goto :goto_16

    .line 696
    :catchall_4
    move-exception v0

    .line 697
    goto :goto_14

    .line 698
    :cond_28
    :goto_13
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 699
    .line 700
    .line 701
    goto :goto_15

    .line 702
    :goto_14
    :try_start_9
    const-string v3, ""

    .line 703
    .line 704
    invoke-static {v9, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 705
    .line 706
    .line 707
    goto :goto_13

    .line 708
    :catchall_5
    move-exception v0

    .line 709
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 710
    .line 711
    .line 712
    throw v0

    .line 713
    :cond_29
    :goto_15
    const/4 v2, 0x0

    .line 714
    :goto_16
    if-eqz v2, :cond_1

    .line 715
    .line 716
    const/4 v7, 0x0

    .line 717
    const-string v8, "doSmartStateReload"

    .line 718
    .line 719
    const/4 v3, 0x0

    .line 720
    const/4 v4, 0x2

    .line 721
    const/4 v5, 0x0

    .line 722
    const/4 v6, 0x0

    .line 723
    invoke-virtual/range {v1 .. v8}, Lׅ/o11;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 724
    .line 725
    .line 726
    const/16 v20, 0x1

    .line 727
    .line 728
    return v20

    .line 729
    :goto_17
    return v21

    .line 730
    :goto_18
    iput-boolean v4, v1, Lׅ/o11;->Н:Z

    .line 731
    .line 732
    throw v0
.end method

.method public final B(Lׅ/q11;II)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_15

    .line 10
    .line 11
    :cond_0
    iget-object v3, v0, Lׅ/o11;->у:Lׅ/q11;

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
    iget-object v3, v0, Lׅ/o11;->y:Lׅ/q11;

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
    iget-object v3, v0, Lׅ/o11;->y:Lׅ/q11;

    .line 28
    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    goto/16 :goto_15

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
    iget-object v1, v1, Lׅ/q11;->В:Lׅ/m22;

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
    iget-object v8, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 52
    .line 53
    iget-object v6, v8, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 54
    .line 55
    iget-boolean v6, v6, Lׅ/jm;->A:Z

    .line 56
    .line 57
    const/high16 v7, 0x10000

    .line 58
    .line 59
    const/4 v14, 0x0

    .line 60
    const/4 v15, 0x1

    .line 61
    if-eq v3, v7, :cond_7

    .line 62
    .line 63
    const/high16 v7, 0x40000

    .line 64
    .line 65
    if-eq v3, v7, :cond_7

    .line 66
    .line 67
    iput v14, v0, Lׅ/o11;->K:I

    .line 68
    .line 69
    if-eqz v1, :cond_5

    .line 70
    .line 71
    invoke-virtual {v1}, Lׅ/m22;->p()Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-eqz v4, :cond_5

    .line 76
    .line 77
    const/16 p1, 0x7

    .line 78
    .line 79
    const/4 v9, 0x2

    .line 80
    const/4 v12, 0x6

    .line 81
    :goto_2
    const/16 v22, 0x1

    .line 82
    .line 83
    goto/16 :goto_e

    .line 84
    .line 85
    :cond_5
    const/high16 v4, 0x20000

    .line 86
    .line 87
    if-ne v3, v4, :cond_6

    .line 88
    .line 89
    if-nez v6, :cond_6

    .line 90
    .line 91
    const/16 p1, 0x7

    .line 92
    .line 93
    const/4 v9, 0x2

    .line 94
    const/4 v12, 0x1

    .line 95
    goto :goto_2

    .line 96
    :cond_6
    const/16 p1, 0x7

    .line 97
    .line 98
    const/4 v9, 0x2

    .line 99
    const/4 v12, 0x0

    .line 100
    goto :goto_2

    .line 101
    :cond_7
    iget-object v3, v8, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 102
    .line 103
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    iget-object v4, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 110
    .line 111
    :cond_8
    move-object/from16 v17, v4

    .line 112
    .line 113
    const v4, 0x7f080405

    .line 114
    .line 115
    .line 116
    const/16 p1, 0x7

    .line 117
    .line 118
    if-eqz v1, :cond_9

    .line 119
    .line 120
    iget-object v9, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v9}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    goto :goto_3

    .line 127
    :cond_9
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    :goto_3
    if-eqz v1, :cond_a

    .line 132
    .line 133
    iget-object v4, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 134
    .line 135
    invoke-static {v4}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    goto :goto_4

    .line 140
    :cond_a
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    :goto_4
    const-wide/16 v18, 0x12c

    .line 145
    .line 146
    invoke-static/range {v18 .. v19}, Landroid/os/SystemClock;->sleep(J)V

    .line 147
    .line 148
    .line 149
    iget v12, v0, Lׅ/o11;->K:I

    .line 150
    .line 151
    add-int/2addr v12, v15

    .line 152
    iput v12, v0, Lׅ/o11;->K:I

    .line 153
    .line 154
    if-eqz v1, :cond_b

    .line 155
    .line 156
    const/16 v12, 0x80

    .line 157
    .line 158
    invoke-virtual {v1, v12, v14}, Lׅ/m22;->o(II)I

    .line 159
    .line 160
    .line 161
    :cond_b
    const/16 v22, 0x1

    .line 162
    .line 163
    if-eqz v1, :cond_d

    .line 164
    .line 165
    iget v11, v1, Lׅ/m22;->e:I

    .line 166
    .line 167
    invoke-static {v11}, Lׅ/ww0;->k(I)Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-nez v11, :cond_c

    .line 172
    .line 173
    iget-boolean v11, v1, Lׅ/m22;->W:Z

    .line 174
    .line 175
    if-nez v11, :cond_c

    .line 176
    .line 177
    invoke-virtual {v1}, Lׅ/m22;->О()Z

    .line 178
    .line 179
    .line 180
    move-result v11

    .line 181
    if-eqz v11, :cond_d

    .line 182
    .line 183
    :cond_c
    const/4 v11, 0x0

    .line 184
    const v12, 0x7f080275

    .line 185
    .line 186
    .line 187
    goto/16 :goto_a

    .line 188
    .line 189
    :cond_d
    if-eqz v17, :cond_15

    .line 190
    .line 191
    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    if-nez v11, :cond_e

    .line 196
    .line 197
    goto/16 :goto_8

    .line 198
    .line 199
    :cond_e
    sget-object v11, Lׅ/p20;->v0:Lׅ/mt1;

    .line 200
    .line 201
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 202
    .line 203
    if-eqz v11, :cond_f

    .line 204
    .line 205
    sget-object v11, Lׅ/p20;->t0:Lׅ/mt1;

    .line 206
    .line 207
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 208
    .line 209
    if-eqz v11, :cond_f

    .line 210
    .line 211
    const/4 v11, 0x1

    .line 212
    goto :goto_5

    .line 213
    :cond_f
    const/4 v11, 0x0

    .line 214
    :goto_5
    iget-object v13, v8, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 215
    .line 216
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 217
    .line 218
    .line 219
    move-result-object v19

    .line 220
    const-wide/high16 v20, -0x8000000000000000L

    .line 221
    .line 222
    const/16 v18, 0x0

    .line 223
    .line 224
    move-object/from16 v16, v13

    .line 225
    .line 226
    invoke-static/range {v16 .. v21}, Lׅ/pl2;->a(Landroid/content/Context;Ljava/lang/String;Ljava/util/concurrent/ConcurrentSkipListMap;Lׅ/gk1;J)Lׅ/j1;

    .line 227
    .line 228
    .line 229
    move-result-object v13

    .line 230
    const/16 v16, 0x0

    .line 231
    .line 232
    sget-object v14, Lׅ/j1;->A:Lׅ/j1;

    .line 233
    .line 234
    sget-object v10, Lׅ/j1;->X:Lׅ/j1;

    .line 235
    .line 236
    if-ne v13, v10, :cond_11

    .line 237
    .line 238
    if-eqz v11, :cond_11

    .line 239
    .line 240
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f()J

    .line 241
    .line 242
    .line 243
    move-result-wide v19

    .line 244
    const-wide/16 v23, 0x0

    .line 245
    .line 246
    cmp-long v21, v19, v23

    .line 247
    .line 248
    if-lez v21, :cond_11

    .line 249
    .line 250
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 251
    .line 252
    const/16 v15, 0x18

    .line 253
    .line 254
    if-lt v12, v15, :cond_11

    .line 255
    .line 256
    invoke-static/range {v17 .. v17}, Lׅ/fk1;->с(Ljava/lang/String;)Z

    .line 257
    .line 258
    .line 259
    move-result v12

    .line 260
    if-nez v12, :cond_10

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_10
    invoke-static/range {v17 .. v17}, Lׅ/vp0;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v12

    .line 267
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 268
    .line 269
    .line 270
    move-result v15

    .line 271
    if-lez v15, :cond_11

    .line 272
    .line 273
    const-string v15, "primary"

    .line 274
    .line 275
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v15

    .line 279
    if-nez v15, :cond_11

    .line 280
    .line 281
    invoke-static {v3, v12}, Lׅ/fk1;->O(Landroid/content/Context;Ljava/lang/String;)Z

    .line 282
    .line 283
    .line 284
    move-result v12

    .line 285
    if-nez v12, :cond_11

    .line 286
    .line 287
    move-object v13, v14

    .line 288
    :cond_11
    :goto_6
    if-ne v13, v14, :cond_13

    .line 289
    .line 290
    if-eqz v11, :cond_12

    .line 291
    .line 292
    goto :goto_7

    .line 293
    :cond_12
    const v4, 0x7f0d015d

    .line 294
    .line 295
    .line 296
    invoke-static {v3, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    const v4, 0x7f080275

    .line 301
    .line 302
    .line 303
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    const v9, 0x7f0809e5

    .line 308
    .line 309
    .line 310
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    const/4 v9, 0x2

    .line 315
    new-array v10, v9, [Ljava/lang/CharSequence;

    .line 316
    .line 317
    aput-object v4, v10, v16

    .line 318
    .line 319
    aput-object v7, v10, v22

    .line 320
    .line 321
    const/4 v4, 0x0

    .line 322
    const v7, 0x7f0d0056

    .line 323
    .line 324
    .line 325
    invoke-interface {v3, v7, v4, v4, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    :goto_7
    const/4 v4, 0x0

    .line 329
    const/4 v9, 0x2

    .line 330
    goto/16 :goto_d

    .line 331
    .line 332
    :cond_13
    if-ne v13, v10, :cond_14

    .line 333
    .line 334
    const v12, 0x7f080476

    .line 335
    .line 336
    .line 337
    move-object/from16 v17, v9

    .line 338
    .line 339
    const/4 v11, 0x0

    .line 340
    goto :goto_a

    .line 341
    :cond_14
    invoke-static {v4}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 342
    .line 343
    .line 344
    move-result v10

    .line 345
    if-eqz v10, :cond_16

    .line 346
    .line 347
    invoke-static {v4}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_file_exists(Ljava/lang/String;)Z

    .line 348
    .line 349
    .line 350
    move-result v10

    .line 351
    if-nez v10, :cond_15

    .line 352
    .line 353
    const v10, 0x7f0d015d

    .line 354
    .line 355
    .line 356
    invoke-static {v3, v10}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    const v9, 0x7f080270

    .line 361
    .line 362
    .line 363
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v7

    .line 367
    const/4 v9, 0x2

    .line 368
    new-array v10, v9, [Ljava/lang/CharSequence;

    .line 369
    .line 370
    const/4 v11, 0x0

    .line 371
    aput-object v7, v10, v11

    .line 372
    .line 373
    aput-object v4, v10, v22

    .line 374
    .line 375
    const v7, 0x7f0d0056

    .line 376
    .line 377
    .line 378
    invoke-interface {v3, v7, v11, v11, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    goto :goto_7

    .line 382
    :cond_15
    :goto_8
    const/4 v11, 0x0

    .line 383
    goto :goto_9

    .line 384
    :cond_16
    const/4 v11, 0x0

    .line 385
    invoke-static/range {v17 .. v17}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 386
    .line 387
    .line 388
    :goto_9
    const v12, 0x7f080276

    .line 389
    .line 390
    .line 391
    move-object/from16 v17, v9

    .line 392
    .line 393
    :goto_a
    iget v4, v0, Lׅ/o11;->K:I

    .line 394
    .line 395
    const/4 v9, 0x5

    .line 396
    if-le v4, v9, :cond_17

    .line 397
    .line 398
    iput v11, v0, Lׅ/o11;->K:I

    .line 399
    .line 400
    const v4, 0x7f080a3b

    .line 401
    .line 402
    .line 403
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v17

    .line 407
    const/4 v4, 0x3

    .line 408
    :goto_b
    const v10, 0x7f0d015d

    .line 409
    .line 410
    .line 411
    goto :goto_c

    .line 412
    :cond_17
    if-eqz v1, :cond_18

    .line 413
    .line 414
    iget-object v4, v1, Lׅ/m22;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 415
    .line 416
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 417
    .line 418
    .line 419
    move-result v4

    .line 420
    and-int/lit8 v4, v4, 0x7

    .line 421
    .line 422
    const/4 v9, 0x2

    .line 423
    if-ne v4, v9, :cond_18

    .line 424
    .line 425
    const/4 v4, 0x5

    .line 426
    goto :goto_b

    .line 427
    :cond_18
    const/4 v4, 0x1

    .line 428
    goto :goto_b

    .line 429
    :goto_c
    invoke-static {v3, v10}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 430
    .line 431
    .line 432
    move-result-object v3

    .line 433
    if-nez v17, :cond_19

    .line 434
    .line 435
    const-string v17, ""

    .line 436
    .line 437
    :cond_19
    invoke-virtual {v7, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v7

    .line 441
    const/4 v9, 0x2

    .line 442
    new-array v10, v9, [Ljava/lang/CharSequence;

    .line 443
    .line 444
    const/4 v11, 0x0

    .line 445
    aput-object v17, v10, v11

    .line 446
    .line 447
    aput-object v7, v10, v22

    .line 448
    .line 449
    const/16 v7, 0x1388

    .line 450
    .line 451
    const v12, 0x7f0d0056

    .line 452
    .line 453
    .line 454
    invoke-interface {v3, v12, v11, v7, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    :goto_d
    or-int/lit16 v5, v5, 0x2000

    .line 458
    .line 459
    move v12, v4

    .line 460
    const/4 v14, 0x1

    .line 461
    :goto_e
    const v3, 0x22000

    .line 462
    .line 463
    .line 464
    and-int v4, p2, v3

    .line 465
    .line 466
    if-ne v4, v3, :cond_1a

    .line 467
    .line 468
    const/4 v10, 0x1

    .line 469
    goto :goto_f

    .line 470
    :cond_1a
    const/4 v10, 0x0

    .line 471
    :goto_f
    if-eqz v10, :cond_1b

    .line 472
    .line 473
    or-int/lit16 v5, v5, 0x2000

    .line 474
    .line 475
    :cond_1b
    iget v3, v8, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 476
    .line 477
    const/4 v11, 0x1

    .line 478
    if-ne v3, v11, :cond_1c

    .line 479
    .line 480
    const/4 v9, 0x1

    .line 481
    :cond_1c
    invoke-virtual {v2}, Lׅ/eh1;->getRepeatMode()I

    .line 482
    .line 483
    .line 484
    move-result v3

    .line 485
    const/4 v4, 0x4

    .line 486
    if-ne v3, v4, :cond_1d

    .line 487
    .line 488
    const/4 v4, 0x0

    .line 489
    const/4 v12, 0x1

    .line 490
    goto :goto_10

    .line 491
    :cond_1d
    move v4, v12

    .line 492
    move v12, v6

    .line 493
    :goto_10
    if-ne v4, v11, :cond_1f

    .line 494
    .line 495
    const/4 v6, 0x0

    .line 496
    invoke-virtual {v2, v11, v6}, Lׅ/eh1;->next(ZZ)I

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    or-int/lit8 v4, v5, 0x1

    .line 501
    .line 502
    const/4 v5, 0x0

    .line 503
    const-string v6, "doAutoAdvance"

    .line 504
    .line 505
    const/4 v3, 0x0

    .line 506
    move v2, v9

    .line 507
    invoke-virtual/range {v0 .. v6}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 508
    .line 509
    .line 510
    move-result v1

    .line 511
    if-eqz v1, :cond_1e

    .line 512
    .line 513
    :goto_11
    const/4 v15, 0x1

    .line 514
    goto :goto_12

    .line 515
    :cond_1e
    const/4 v15, 0x0

    .line 516
    :goto_12
    move v4, v15

    .line 517
    goto :goto_14

    .line 518
    :cond_1f
    move v2, v9

    .line 519
    const/4 v9, 0x5

    .line 520
    if-ne v4, v9, :cond_20

    .line 521
    .line 522
    invoke-virtual {v0, v2, v5, v11}, Lׅ/o11;->р(IIZ)Z

    .line 523
    .line 524
    .line 525
    move-result v1

    .line 526
    move v4, v1

    .line 527
    goto :goto_14

    .line 528
    :cond_20
    const/4 v2, 0x3

    .line 529
    if-ne v4, v2, :cond_21

    .line 530
    .line 531
    const/4 v6, 0x0

    .line 532
    invoke-virtual {v8, v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e(Z)V

    .line 533
    .line 534
    .line 535
    goto :goto_13

    .line 536
    :cond_21
    const/4 v5, 0x6

    .line 537
    if-ne v4, v5, :cond_22

    .line 538
    .line 539
    iget-object v4, v0, Lׅ/o11;->y:Lׅ/q11;

    .line 540
    .line 541
    if-nez v4, :cond_22

    .line 542
    .line 543
    if-ne v3, v2, :cond_22

    .line 544
    .line 545
    if-eqz v1, :cond_22

    .line 546
    .line 547
    new-instance v2, Ljava/io/File;

    .line 548
    .line 549
    iget-object v1, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 550
    .line 551
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    invoke-static {v2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    const/4 v6, 0x0

    .line 559
    const-string v7, "doAutoAdvance"

    .line 560
    .line 561
    const/4 v2, 0x0

    .line 562
    const/4 v3, 0x1

    .line 563
    const/4 v4, 0x0

    .line 564
    const/4 v5, 0x0

    .line 565
    invoke-virtual/range {v0 .. v7}, Lׅ/o11;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 566
    .line 567
    .line 568
    move-result v1

    .line 569
    if-eqz v1, :cond_1e

    .line 570
    .line 571
    goto :goto_11

    .line 572
    :cond_22
    :goto_13
    const/4 v4, 0x0

    .line 573
    :goto_14
    if-eqz v4, :cond_23

    .line 574
    .line 575
    if-eqz v12, :cond_27

    .line 576
    .line 577
    const/4 v11, 0x0

    .line 578
    const-string v9, "doAutoAdvance"

    .line 579
    .line 580
    const/4 v7, 0x4

    .line 581
    move-object v6, v8

    .line 582
    const/4 v8, 0x0

    .line 583
    const/4 v10, 0x1

    .line 584
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 585
    .line 586
    .line 587
    return-void

    .line 588
    :cond_23
    iget-object v1, v0, Lׅ/o11;->y:Lׅ/q11;

    .line 589
    .line 590
    if-nez v1, :cond_27

    .line 591
    .line 592
    if-eqz v14, :cond_24

    .line 593
    .line 594
    const/4 v1, 0x7

    .line 595
    const/4 v6, 0x0

    .line 596
    invoke-static {v0, v6, v6, v1}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 597
    .line 598
    .line 599
    return-void

    .line 600
    :cond_24
    const/4 v6, 0x0

    .line 601
    if-eqz v10, :cond_25

    .line 602
    .line 603
    const/4 v9, 0x5

    .line 604
    invoke-static {v0, v6, v6, v9}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 605
    .line 606
    .line 607
    return-void

    .line 608
    :cond_25
    const/4 v9, 0x5

    .line 609
    iget-object v1, v0, Lׅ/o11;->у:Lׅ/q11;

    .line 610
    .line 611
    if-eqz v1, :cond_26

    .line 612
    .line 613
    invoke-virtual {v0}, Lׅ/o11;->А()V

    .line 614
    .line 615
    .line 616
    :cond_26
    invoke-static {v0, v6, v6, v9}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 617
    .line 618
    .line 619
    :cond_27
    :goto_15
    return-void
.end method

.method public final C(I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/o11;->А:Lׅ/h11;

    .line 6
    .line 7
    const/16 v3, 0x19

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 13
    .line 14
    iget-object v3, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    iget v4, v4, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 21
    .line 22
    const/4 v5, 0x2

    .line 23
    and-int/2addr v4, v5

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    const-string v4, "PSTrackManager"

    .line 27
    .line 28
    const-string v6, ":("

    .line 29
    .line 30
    invoke-static {v4, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v4}, Landroid/os/Process;->killProcess(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v4, v0, Lׅ/o11;->у:Lׅ/q11;

    .line 41
    .line 42
    if-nez v4, :cond_1

    .line 43
    .line 44
    iget-object v4, v0, Lׅ/o11;->y:Lׅ/q11;

    .line 45
    .line 46
    :cond_1
    const/4 v6, -0x1

    .line 47
    const/4 v7, 0x0

    .line 48
    if-eqz v4, :cond_8

    .line 49
    .line 50
    iget-object v4, v4, Lׅ/q11;->В:Lׅ/m22;

    .line 51
    .line 52
    invoke-virtual {v4}, Lׅ/m22;->X()J

    .line 53
    .line 54
    .line 55
    move-result-wide v9

    .line 56
    iget v11, v4, Lׅ/m22;->y:I

    .line 57
    .line 58
    iget-object v12, v4, Lׅ/m22;->b0:Landroid/net/Uri;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 61
    .line 62
    .line 63
    move-result v13

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    if-eq v1, v5, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const/4 v13, 0x2

    .line 70
    goto :goto_0

    .line 71
    :cond_3
    if-eq v13, v6, :cond_2

    .line 72
    .line 73
    if-eqz v13, :cond_2

    .line 74
    .line 75
    :goto_0
    iget-object v6, v0, Lׅ/o11;->B:Lׅ/s01;

    .line 76
    .line 77
    invoke-virtual {v6, v7}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-gez v6, :cond_4

    .line 82
    .line 83
    const/4 v6, 0x0

    .line 84
    :cond_4
    iget-object v7, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 85
    .line 86
    if-eqz v7, :cond_5

    .line 87
    .line 88
    invoke-virtual {v7}, Lׅ/eh1;->getRepeatMode()I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    goto :goto_1

    .line 93
    :cond_5
    const/4 v7, 0x0

    .line 94
    :goto_1
    iget-object v14, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 95
    .line 96
    if-eqz v14, :cond_6

    .line 97
    .line 98
    invoke-virtual {v14}, Lׅ/eh1;->getShuffleMode()I

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    const/4 v14, 0x0

    .line 104
    :goto_2
    iget-object v15, v4, Lׅ/m22;->P:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v8, v4, Lׅ/m22;->р:Ljava/lang/String;

    .line 107
    .line 108
    sget-object v5, Lׅ/a20;->о:Lׅ/mt1;

    .line 109
    .line 110
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 111
    .line 112
    move/from16 v16, v6

    .line 113
    .line 114
    if-eqz v5, :cond_7

    .line 115
    .line 116
    iget-wide v5, v4, Lׅ/m22;->х:J

    .line 117
    .line 118
    const-wide/16 v17, 0x3e8

    .line 119
    .line 120
    cmp-long v19, v5, v17

    .line 121
    .line 122
    if-eqz v19, :cond_7

    .line 123
    .line 124
    iget-object v5, v4, Lׅ/m22;->О:Ljava/lang/String;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_7
    iget-object v5, v4, Lׅ/m22;->p:Ljava/lang/String;

    .line 128
    .line 129
    :goto_3
    iget v6, v4, Lׅ/m22;->x:I

    .line 130
    .line 131
    iget-boolean v0, v4, Lׅ/m22;->d:Z

    .line 132
    .line 133
    move-object/from16 v17, v5

    .line 134
    .line 135
    iget-wide v4, v4, Lׅ/m22;->В:J

    .line 136
    .line 137
    move-object/from16 v20, v17

    .line 138
    .line 139
    move-object/from16 v17, v3

    .line 140
    .line 141
    move v3, v13

    .line 142
    move-object/from16 v21, v8

    .line 143
    .line 144
    move v8, v6

    .line 145
    move/from16 v6, v16

    .line 146
    .line 147
    move-object/from16 v16, v12

    .line 148
    .line 149
    move-wide v12, v9

    .line 150
    move-object/from16 v10, v20

    .line 151
    .line 152
    move-object/from16 v9, v21

    .line 153
    .line 154
    :goto_4
    move-object/from16 v18, v2

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_8
    const-wide/16 v9, 0x0

    .line 158
    .line 159
    move-object/from16 v17, v3

    .line 160
    .line 161
    move-object v15, v7

    .line 162
    move-object/from16 v16, v15

    .line 163
    .line 164
    move-wide v4, v9

    .line 165
    move-wide v12, v4

    .line 166
    const/4 v0, 0x0

    .line 167
    const/4 v3, 0x0

    .line 168
    const/4 v6, 0x0

    .line 169
    const/4 v8, 0x0

    .line 170
    const/4 v11, -0x1

    .line 171
    const/4 v14, -0x1

    .line 172
    move-object/from16 v9, v16

    .line 173
    .line 174
    move-object v10, v9

    .line 175
    const/4 v7, -0x1

    .line 176
    goto :goto_4

    .line 177
    :goto_5
    sget-object v2, Lׅ/u01;->Н:Lׅ/u01;

    .line 178
    .line 179
    iget-object v1, v2, Lׅ/m30;->A:Lׅ/y10;

    .line 180
    .line 181
    iget v1, v1, Lׅ/y10;->B:I

    .line 182
    .line 183
    if-eqz v16, :cond_9

    .line 184
    .line 185
    move/from16 v19, v1

    .line 186
    .line 187
    sget-object v1, Lׅ/u01;->H:Lׅ/fn0;

    .line 188
    .line 189
    invoke-virtual {v1, v12, v13}, Lׅ/gn0;->у(J)V

    .line 190
    .line 191
    .line 192
    sget-object v1, Lׅ/u01;->Р:Lׅ/yf0;

    .line 193
    .line 194
    invoke-virtual {v1, v6}, Lׅ/zf0;->у(I)V

    .line 195
    .line 196
    .line 197
    sget-object v1, Lׅ/u01;->P:Lׅ/yf0;

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Lׅ/zf0;->у(I)V

    .line 200
    .line 201
    .line 202
    sget-object v1, Lׅ/u01;->р:Lׅ/yf0;

    .line 203
    .line 204
    invoke-virtual {v1, v11}, Lׅ/zf0;->у(I)V

    .line 205
    .line 206
    .line 207
    sget-object v1, Lׅ/u01;->p:Lׅ/yf0;

    .line 208
    .line 209
    invoke-virtual {v1, v7}, Lׅ/zf0;->у(I)V

    .line 210
    .line 211
    .line 212
    sget-object v1, Lׅ/u01;->О:Lׅ/yf0;

    .line 213
    .line 214
    invoke-virtual {v1, v14}, Lׅ/zf0;->у(I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual/range {v16 .. v16}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    sget-object v3, Lׅ/u01;->O:Lׅ/yx1;

    .line 222
    .line 223
    invoke-virtual {v3, v1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    sget-object v1, Lׅ/u01;->о:Lׅ/yx1;

    .line 227
    .line 228
    invoke-virtual {v1, v15}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    sget-object v1, Lׅ/u01;->o:Lׅ/yx1;

    .line 232
    .line 233
    invoke-virtual {v1, v9}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    sget-object v1, Lׅ/u01;->C:Lׅ/yx1;

    .line 237
    .line 238
    invoke-virtual {v1, v10}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    sget-object v1, Lׅ/u01;->С:Lׅ/yf0;

    .line 242
    .line 243
    invoke-virtual {v1, v8}, Lׅ/zf0;->у(I)V

    .line 244
    .line 245
    .line 246
    sget-object v1, Lׅ/u01;->c:Lׅ/gh;

    .line 247
    .line 248
    invoke-virtual {v1, v0}, Lׅ/hh;->у(Z)V

    .line 249
    .line 250
    .line 251
    sget-object v0, Lׅ/u01;->с:Lׅ/fn0;

    .line 252
    .line 253
    invoke-virtual {v0, v4, v5}, Lׅ/gn0;->у(J)V

    .line 254
    .line 255
    .line 256
    :goto_6
    move/from16 v1, p1

    .line 257
    .line 258
    const/4 v0, 0x2

    .line 259
    goto :goto_7

    .line 260
    :cond_9
    move/from16 v19, v1

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :goto_7
    if-ne v1, v0, :cond_a

    .line 264
    .line 265
    const/4 v0, 0x1

    .line 266
    :goto_8
    move-object/from16 v1, v18

    .line 267
    .line 268
    goto :goto_9

    .line 269
    :cond_a
    const/4 v0, 0x0

    .line 270
    goto :goto_8

    .line 271
    :goto_9
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 272
    .line 273
    const/4 v3, 0x0

    .line 274
    if-eqz v1, :cond_b

    .line 275
    .line 276
    invoke-virtual {v1, v3}, Lׅ/q01;->X(Z)V

    .line 277
    .line 278
    .line 279
    :cond_b
    move-object/from16 v1, v17

    .line 280
    .line 281
    invoke-static {v1, v0}, Lׅ/oz1;->х(Landroid/content/Context;Z)V

    .line 282
    .line 283
    .line 284
    iget-object v0, v2, Lׅ/m30;->A:Lׅ/y10;

    .line 285
    .line 286
    iget v0, v0, Lׅ/y10;->B:I

    .line 287
    .line 288
    move/from16 v1, v19

    .line 289
    .line 290
    if-eq v0, v1, :cond_c

    .line 291
    .line 292
    invoke-virtual {v2, v3}, Lׅ/m30;->c(Z)V

    .line 293
    .line 294
    .line 295
    :cond_c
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
    iput v7, p0, Lׅ/o11;->K:I

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/s01;->y()Z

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
    invoke-static {v1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v7

    .line 22
    :cond_0
    iget-object v8, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 23
    .line 24
    if-eqz v8, :cond_3

    .line 25
    .line 26
    invoke-virtual {v8}, Lׅ/eh1;->getShuffleMode()I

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
    invoke-virtual/range {v8 .. v13}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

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
    invoke-virtual/range {v0 .. v6}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v8}, Lׅ/eh1;->getShuffleMode()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eq v2, v14, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0, v7, v9}, Lׅ/o11;->c(ZZ)V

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
    invoke-static {v1, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return v7
.end method

.method public final K(ILjava/lang/String;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/o11;->X:Lׅ/eh1;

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
    iget-object v2, p0, Lׅ/o11;->y:Lׅ/q11;

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/o11;->у:Lׅ/q11;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v4, v2, Lׅ/q11;->В:Lׅ/m22;

    .line 14
    .line 15
    if-nez v4, :cond_3

    .line 16
    .line 17
    :cond_1
    if-eqz v3, :cond_2

    .line 18
    .line 19
    iget-object v4, v3, Lׅ/q11;->В:Lׅ/m22;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    const/4 v4, 0x0

    .line 23
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v4, :cond_c

    .line 28
    .line 29
    if-eqz v0, :cond_c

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
    iget-object p2, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 37
    .line 38
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eq p2, v5, :cond_4

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    :cond_4
    invoke-virtual {p0, p1, v0, v5, v1}, Lׅ/o11;->С(ILׅ/m22;ZZ)V

    .line 46
    .line 47
    .line 48
    :cond_5
    return v5

    .line 49
    :cond_6
    iget-object v6, v0, Lׅ/m22;->у:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v7, v4, Lׅ/m22;->у:Ljava/lang/String;

    .line 52
    .line 53
    iget-boolean v8, v4, Lׅ/m22;->f:Z

    .line 54
    .line 55
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_8

    .line 60
    .line 61
    iget-boolean v6, v0, Lׅ/m22;->f:Z

    .line 62
    .line 63
    if-nez v6, :cond_7

    .line 64
    .line 65
    if-eqz v8, :cond_9

    .line 66
    .line 67
    :cond_7
    if-eqz v6, :cond_8

    .line 68
    .line 69
    if-eqz v8, :cond_8

    .line 70
    .line 71
    iget v6, v0, Lׅ/m22;->g:I

    .line 72
    .line 73
    iget v7, v4, Lׅ/m22;->g:I

    .line 74
    .line 75
    if-ne v6, v7, :cond_8

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_8
    if-eqz p2, :cond_c

    .line 79
    .line 80
    iget-boolean v6, v0, Lׅ/m22;->f:Z

    .line 81
    .line 82
    if-nez v6, :cond_c

    .line 83
    .line 84
    iget-object v6, v0, Lׅ/m22;->у:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v6, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_c

    .line 91
    .line 92
    :cond_9
    :goto_1
    if-nez v2, :cond_b

    .line 93
    .line 94
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v3, v4, v0}, Lׅ/o11;->d(Lׅ/q11;Lׅ/m22;Lׅ/m22;)V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lׅ/o11;->К:Lׅ/m22;

    .line 101
    .line 102
    iget-object p2, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 103
    .line 104
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eq p2, v5, :cond_a

    .line 109
    .line 110
    const/4 v1, 0x1

    .line 111
    :cond_a
    invoke-virtual {p0, p1, v0, v5, v1}, Lׅ/o11;->С(ILׅ/m22;ZZ)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_b
    invoke-virtual {p0, v2, v4, v0}, Lׅ/o11;->d(Lׅ/q11;Lׅ/m22;Lׅ/m22;)V

    .line 116
    .line 117
    .line 118
    :goto_2
    return v5

    .line 119
    :cond_c
    return v1
.end method

.method public final O(ZZZLjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o11;->А:Lׅ/h11;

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
    iget-object v0, p0, Lׅ/o11;->X:Lׅ/eh1;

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
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    invoke-static {v1, v2}, Lׅ/i01;->B(Landroid/content/Context;I)V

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
    invoke-virtual {v0, v1, v1}, Lׅ/eh1;->next(ZZ)I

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
    invoke-virtual/range {v2 .. v8}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final a(I)V
    .locals 10

    .line 1
    if-ltz p1, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    if-ge p1, v0, :cond_4

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/eh1;->getRepeatMode()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, p1}, Lׅ/eh1;->setShuffleMode(I)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, v2, p1}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    const/4 v8, 0x0

    .line 45
    const-string v9, "setShuffleMode"

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v7, 0x0

    .line 50
    move-object v3, p0

    .line 51
    invoke-virtual/range {v3 .. v9}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    move-object v3, p0

    .line 56
    :goto_0
    invoke-virtual {v0}, Lׅ/eh1;->getRepeatMode()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    const/4 v0, 0x1

    .line 61
    if-eq p1, v1, :cond_2

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    :cond_2
    iget-object p1, v3, Lׅ/o11;->B:Lׅ/s01;

    .line 65
    .line 66
    iget-object p1, p1, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->a()V

    .line 71
    .line 72
    .line 73
    :cond_3
    invoke-virtual {p0, v2, v0}, Lׅ/o11;->c(ZZ)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_4
    move-object v3, p0

    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v1, "setShuffleMode invalid shuffle="

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-string v0, "PSTrackManager"

    .line 93
    .line 94
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final b(Lׅ/m22;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/o11;->Х:Lׅ/p01;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, v0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, v0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    iget v4, p1, Lׅ/m22;->t:I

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
    invoke-virtual {p1}, Lׅ/m22;->K()I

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
    iget v6, p1, Lׅ/m22;->v:I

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
    iget v1, p1, Lׅ/m22;->t:I

    .line 60
    .line 61
    const/16 v6, 0x38

    .line 62
    .line 63
    invoke-static {v2, v1, v6}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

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
    iget-object v0, p1, Lׅ/m22;->G:Ljava/lang/String;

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
    iget-object v0, p1, Lׅ/m22;->G:Ljava/lang/String;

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
    iput-object v0, p1, Lׅ/m22;->J:Ljava/lang/String;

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
    iget-object v0, v1, Lׅ/o11;->X:Lׅ/eh1;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lׅ/eh1;->getRepeatMode()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v0}, Lׅ/eh1;->getShuffleMode()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    iget-object v4, v1, Lׅ/o11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/eh1;->getMetaTrackInfo()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const v6, 0x7f0d009a

    .line 26
    .line 27
    .line 28
    invoke-interface {v4, v6, v2, v5, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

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
    invoke-interface {v4, v0, v3, v5, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v4, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 41
    .line 42
    iget-object v0, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 43
    .line 44
    iget-object v7, v0, Lׅ/m01;->X:Lׅ/ls0;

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
    iget-object v13, v7, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v13, Lׅ/fs0;

    .line 75
    .line 76
    iget v14, v13, Lׅ/fs0;->у:I

    .line 77
    .line 78
    if-eq v14, v12, :cond_8

    .line 79
    .line 80
    iput v12, v13, Lׅ/fs0;->у:I

    .line 81
    .line 82
    iget-object v14, v13, Lׅ/fs0;->A:Ljava/lang/Object;

    .line 83
    .line 84
    monitor-enter v14

    .line 85
    :try_start_0
    iget-object v15, v13, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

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
    iget-object v5, v13, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 95
    .line 96
    invoke-virtual {v5, v15}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Lׅ/qd0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    :try_start_1
    invoke-interface {v5, v12}, Lׅ/qd0;->Р(I)V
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
    iget-object v5, v13, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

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
    invoke-virtual {v7, v10}, Lׅ/ls0;->U(I)V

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
    iget-object v5, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 148
    .line 149
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    iget-object v7, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 154
    .line 155
    iget-object v7, v7, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 156
    .line 157
    invoke-virtual {v7}, Lׅ/o11;->Х()Lׅ/m22;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    invoke-virtual {v0, v5, v7, v8, v8}, Lׅ/m01;->Х(ILׅ/m22;ZZ)V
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
    iget-object v0, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 174
    .line 175
    if-eqz v0, :cond_f

    .line 176
    .line 177
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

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
    invoke-virtual {v1, v2, v2}, Lׅ/o11;->o(IZ)V

    .line 194
    .line 195
    .line 196
    sput-boolean v8, Lׅ/o11;->О:Z

    .line 197
    .line 198
    return-void
.end method

.method public final d(Lׅ/q11;Lׅ/m22;Lׅ/m22;)V
    .locals 20

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/m22;->J:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v2, v1, Lׅ/m22;->J:Ljava/lang/String;

    .line 8
    .line 9
    iget v2, v0, Lׅ/m22;->t:I

    .line 10
    .line 11
    iget v3, v0, Lׅ/m22;->u:I

    .line 12
    .line 13
    iget v4, v0, Lׅ/m22;->v:I

    .line 14
    .line 15
    iget v5, v0, Lׅ/m22;->w:I

    .line 16
    .line 17
    iget v6, v0, Lׅ/m22;->z:I

    .line 18
    .line 19
    iget v7, v0, Lׅ/m22;->D:I

    .line 20
    .line 21
    iget v8, v0, Lׅ/m22;->U:I

    .line 22
    .line 23
    iget-object v9, v0, Lׅ/m22;->E:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v10, v0, Lׅ/m22;->F:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v11, v0, Lׅ/m22;->G:Ljava/lang/String;

    .line 28
    .line 29
    iget v12, v0, Lׅ/m22;->I:I

    .line 30
    .line 31
    iget-boolean v13, v0, Lׅ/m22;->L:Z

    .line 32
    .line 33
    iget v14, v0, Lׅ/m22;->N:I

    .line 34
    .line 35
    iget v15, v0, Lׅ/m22;->Q:F

    .line 36
    .line 37
    iget v1, v0, Lׅ/m22;->R:F

    .line 38
    .line 39
    move/from16 v16, v1

    .line 40
    .line 41
    iget v1, v0, Lׅ/m22;->S:F

    .line 42
    .line 43
    move/from16 v17, v1

    .line 44
    .line 45
    iget v1, v0, Lׅ/m22;->T:F

    .line 46
    .line 47
    move/from16 v18, v1

    .line 48
    .line 49
    iget v1, v0, Lׅ/m22;->M:I

    .line 50
    .line 51
    move/from16 v19, v1

    .line 52
    .line 53
    move-object/from16 v1, p3

    .line 54
    .line 55
    invoke-virtual/range {v1 .. v19}, Lׅ/m22;->A(IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIFFFFI)V

    .line 56
    .line 57
    .line 58
    iget-object v2, v0, Lׅ/m22;->s:[F

    .line 59
    .line 60
    iput-object v2, v1, Lׅ/m22;->s:[F

    .line 61
    .line 62
    iget-object v2, v0, Lׅ/m22;->q:Lׅ/cy0;

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    iget-object v3, v1, Lׅ/m22;->q:Lׅ/cy0;

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    if-nez v3, :cond_0

    .line 70
    .line 71
    new-instance v3, Lׅ/cy0;

    .line 72
    .line 73
    const/16 v5, 0x8

    .line 74
    .line 75
    invoke-direct {v3, v5, v4}, Lׅ/cy0;-><init>(II)V

    .line 76
    .line 77
    .line 78
    iput-object v3, v1, Lׅ/m22;->q:Lׅ/cy0;

    .line 79
    .line 80
    :cond_0
    iget v5, v2, Lׅ/cy0;->B:I

    .line 81
    .line 82
    iget v6, v3, Lׅ/cy0;->B:I

    .line 83
    .line 84
    add-int/2addr v6, v5

    .line 85
    const v5, 0x3f4ccccd    # 0.8f

    .line 86
    .line 87
    .line 88
    invoke-static {v6, v5}, Lׅ/dy0;->B(IF)I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    iget-object v6, v3, Lׅ/cy0;->A:[Ljava/lang/Object;

    .line 93
    .line 94
    array-length v6, v6

    .line 95
    if-ge v6, v5, :cond_1

    .line 96
    .line 97
    invoke-virtual {v3, v5}, Lׅ/cy0;->Х(I)V

    .line 98
    .line 99
    .line 100
    :cond_1
    iget-object v5, v2, Lׅ/cy0;->A:[Ljava/lang/Object;

    .line 101
    .line 102
    iget-object v2, v2, Lׅ/cy0;->X:[Ljava/lang/Object;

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
    invoke-virtual {v3, v7, v8}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v0, v0, Lׅ/m22;->d0:I

    .line 120
    .line 121
    iput v0, v1, Lׅ/m22;->d0:I

    .line 122
    .line 123
    iget-object v0, v1, Lׅ/m22;->J:Ljava/lang/String;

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
    invoke-virtual {v0, v1}, Lׅ/o11;->b(Lׅ/m22;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :goto_3
    iput-object v1, v2, Lׅ/q11;->В:Lׅ/m22;

    .line 146
    .line 147
    return-void
.end method

.method public final o(IZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o11;->А:Lׅ/h11;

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
    invoke-virtual {p0, p1}, Lׅ/o11;->C(I)V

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

.method public final p(Lׅ/m22;IIIIZLjava/lang/String;)I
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
    iget-object v5, v0, Lׅ/o11;->X:Lׅ/eh1;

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
    iput-boolean v6, v0, Lׅ/o11;->Р:Z

    .line 18
    .line 19
    iget-object v7, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 20
    .line 21
    iput v2, v7, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 22
    .line 23
    iget-object v8, v0, Lׅ/o11;->B:Lׅ/s01;

    .line 24
    .line 25
    iget-object v9, v8, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 26
    .line 27
    if-nez v9, :cond_1

    .line 28
    .line 29
    :goto_0
    return v6

    .line 30
    :cond_1
    iget v8, v1, Lׅ/m22;->C:I

    .line 31
    .line 32
    iget-object v10, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 33
    .line 34
    iget-boolean v11, v1, Lׅ/m22;->W:Z

    .line 35
    .line 36
    iget v12, v1, Lׅ/m22;->e:I

    .line 37
    .line 38
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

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
    sget-object v14, Lׅ/p20;->P:Lׅ/pt1;

    .line 51
    .line 52
    iget v14, v14, Lׅ/zf0;->А:I

    .line 53
    .line 54
    if-eqz v14, :cond_2

    .line 55
    .line 56
    invoke-virtual {v1}, Lׅ/m22;->Н()I

    .line 57
    .line 58
    .line 59
    move-result v14

    .line 60
    sget-object v15, Lׅ/p20;->р:Lׅ/pt1;

    .line 61
    .line 62
    iget v15, v15, Lׅ/zf0;->А:I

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
    invoke-virtual {v5, v1}, Lׅ/eh1;->shouldRestorePerTrackPos(Lׅ/m22;)Z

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
    invoke-virtual {v1, v14, v15}, Lׅ/m22;->o(II)I

    .line 87
    .line 88
    .line 89
    iget-boolean v14, v1, Lׅ/m22;->f:Z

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
    invoke-static {v12}, Lׅ/ww0;->k(I)Z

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
    invoke-virtual {v1}, Lׅ/m22;->О()Z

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
    invoke-virtual {v5}, Lׅ/eh1;->getRepeatMode()I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    invoke-virtual {v0, v5, v1}, Lׅ/o11;->К(ILׅ/m22;)Z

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
    invoke-virtual {v0}, Lׅ/o11;->Н()V

    .line 133
    .line 134
    .line 135
    iget v5, v0, Lׅ/o11;->H:I

    .line 136
    .line 137
    if-eqz v5, :cond_a

    .line 138
    .line 139
    iput v6, v0, Lׅ/o11;->H:I

    .line 140
    .line 141
    iget-object v14, v0, Lׅ/o11;->у:Lׅ/q11;

    .line 142
    .line 143
    if-eqz v14, :cond_a

    .line 144
    .line 145
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v14, v5, v6}, Lׅ/o11;->B(Lׅ/q11;II)V

    .line 149
    .line 150
    .line 151
    :cond_a
    new-instance v5, Lׅ/q11;

    .line 152
    .line 153
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    iput-object v1, v5, Lׅ/q11;->В:Lׅ/m22;

    .line 157
    .line 158
    const/4 v14, 0x1

    .line 159
    iput v14, v5, Lׅ/q11;->A:I

    .line 160
    .line 161
    iput v8, v5, Lׅ/q11;->А:I

    .line 162
    .line 163
    move/from16 v15, p5

    .line 164
    .line 165
    iput v15, v5, Lׅ/q11;->х:I

    .line 166
    .line 167
    iput v3, v5, Lׅ/q11;->Х:I

    .line 168
    .line 169
    iget v15, v1, Lׅ/m22;->N:I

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
    iget-boolean v14, v0, Lׅ/o11;->P:Z

    .line 190
    .line 191
    iput-object v5, v0, Lׅ/o11;->y:Lׅ/q11;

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
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    invoke-virtual {v0, v5, v6, v1}, Lׅ/o11;->х(Lׅ/q11;ZI)Z

    .line 219
    .line 220
    .line 221
    const/16 v1, 0x400

    .line 222
    .line 223
    iget-object v3, v0, Lׅ/o11;->А:Lׅ/h11;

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
    invoke-static {v12}, Lׅ/ww0;->k(I)Z

    .line 243
    .line 244
    .line 245
    move-result v16

    .line 246
    if-nez v16, :cond_e

    .line 247
    .line 248
    invoke-virtual {v1}, Lׅ/m22;->О()Z

    .line 249
    .line 250
    .line 251
    move-result v16

    .line 252
    if-eqz v16, :cond_f

    .line 253
    .line 254
    :cond_e
    invoke-static {v12}, Lׅ/ww0;->k(I)Z

    .line 255
    .line 256
    .line 257
    move-result v16

    .line 258
    if-eqz v16, :cond_12

    .line 259
    .line 260
    invoke-static {v10}, Lׅ/ww0;->g(Ljava/lang/String;)Z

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
    iput-object v15, v5, Lׅ/q11;->X:Landroid/os/CancellationSignal;

    .line 274
    .line 275
    :cond_10
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 276
    .line 277
    .line 278
    move-result-object v15

    .line 279
    iget-object v6, v7, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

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
    iget-object v7, v5, Lׅ/q11;->X:Landroid/os/CancellationSignal;

    .line 288
    .line 289
    invoke-virtual {v15, v6, v10, v3, v7}, Lׅ/gk1;->р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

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
    invoke-static {v6}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_fd_st_mode(I)I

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
    invoke-virtual {v5, v3, v6}, Lׅ/q11;->B(Landroid/os/ParcelFileDescriptor;I)V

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
    iput-boolean v3, v0, Lׅ/o11;->P:Z

    .line 317
    .line 318
    iput v8, v1, Lׅ/m22;->e0:I

    .line 319
    .line 320
    move v3, v11

    .line 321
    iget-object v11, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 322
    .line 323
    move v6, v14

    .line 324
    invoke-virtual {v1}, Lׅ/m22;->Н()I

    .line 325
    .line 326
    .line 327
    move-result v14

    .line 328
    move v7, v12

    .line 329
    move-object v12, v15

    .line 330
    iget v15, v1, Lׅ/m22;->g:I

    .line 331
    .line 332
    iget v10, v1, Lׅ/m22;->С:I

    .line 333
    .line 334
    move/from16 p4, v3

    .line 335
    .line 336
    iget v3, v1, Lׅ/m22;->Р:I

    .line 337
    .line 338
    invoke-static {v3}, Lׅ/mr;->X(I)Z

    .line 339
    .line 340
    .line 341
    move-result v18

    .line 342
    iget-object v3, v1, Lׅ/m22;->r:[B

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
    invoke-virtual/range {v9 .. v20}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->e(Lׅ/q11;Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIIIIZ[BLׅ/m22;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v7}, Lׅ/ww0;->k(I)Z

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
    invoke-virtual {v1}, Lׅ/m22;->О()Z

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    if-eqz v1, :cond_14

    .line 375
    .line 376
    :cond_13
    invoke-virtual/range {v21 .. v21}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-virtual {v0, v10, v8, v1}, Lׅ/o11;->х(Lׅ/q11;ZI)Z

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
    invoke-static {v1, v4}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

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
    invoke-virtual/range {v7 .. v12}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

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
    invoke-static {v1, v4}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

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
    invoke-virtual/range {v7 .. v12}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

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
    invoke-virtual {v7, v1, v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->a(Ljava/lang/String;Z)Z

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
    iget-object v0, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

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
    iget-object v1, p0, Lׅ/o11;->А:Lׅ/h11;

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
    invoke-virtual {p0, p1}, Lׅ/o11;->A(Z)Z

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final y()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/o11;->Х()Lׅ/m22;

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
    invoke-virtual {v0}, Lׅ/m22;->р()Z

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
    iget-object v3, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 19
    .line 20
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 21
    .line 22
    const v4, 0x7f0d0037

    .line 23
    .line 24
    .line 25
    invoke-static {v3, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-wide v4, v0, Lׅ/m22;->В:J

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
    invoke-interface {v3, v4, v1, v2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/o11;->у:Lׅ/q11;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, v0, Lׅ/q11;->A:I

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
    iget v1, p0, Lׅ/o11;->H:I

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iput v2, p0, Lׅ/o11;->H:I

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/o11;->А:Lׅ/h11;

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
    iput v1, v0, Lׅ/q11;->A:I

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1, v2}, Lׅ/q11;->B(Landroid/os/ParcelFileDescriptor;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/eh1;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/o11;->x:Lׅ/w01;

    .line 9
    .line 10
    if-eqz v0, :cond_6

    .line 11
    .line 12
    iget-object v1, v0, Lׅ/w01;->Х:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, Lׅ/w01;->x:Ljava/lang/Object;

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
    iget-object v1, v0, Lׅ/w01;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lׅ/w01;->y:Ljava/lang/Object;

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
    iget-object v1, v0, Lׅ/w01;->у:Ljava/lang/Object;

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
    iget-object v0, v0, Lׅ/w01;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lׅ/ul0;

    .line 56
    .line 57
    iget-object v0, v0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lׅ/cy0;

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/cy0;->X()Lׅ/by0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_4
    :goto_0
    iget-boolean v2, v1, Lׅ/ay0;->B:Z

    .line 66
    .line 67
    if-eqz v2, :cond_5

    .line 68
    .line 69
    invoke-virtual {v1}, Lׅ/by0;->next()Ljava/lang/Object;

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
    invoke-virtual {v0}, Lׅ/cy0;->B()V

    .line 82
    .line 83
    .line 84
    :cond_6
    const/4 v0, 0x1

    .line 85
    iput-boolean v0, p0, Lׅ/o11;->р:Z

    .line 86
    .line 87
    return-void
.end method

.method public final К(ILׅ/m22;)Z
    .locals 3

    .line 1
    iget v0, p2, Lׅ/m22;->y:I

    .line 2
    .line 3
    iget v1, p2, Lׅ/m22;->x:I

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
    iget-object p1, p2, Lׅ/m22;->Z:Lׅ/ie1;

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/o11;->х:Lׅ/bf1;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-ne p1, v0, :cond_2

    .line 23
    .line 24
    sget-object p1, Lׅ/p20;->S:Lׅ/pt1;

    .line 25
    .line 26
    iget p1, p1, Lׅ/zf0;->А:I

    .line 27
    .line 28
    if-eq p1, v2, :cond_3

    .line 29
    .line 30
    iget-boolean p1, p2, Lׅ/m22;->f:Z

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
    iget-object v0, p0, Lׅ/o11;->у:Lׅ/q11;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/q11;->В:Lׅ/m22;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ltz v1, :cond_0

    .line 14
    .line 15
    iput v1, v0, Lׅ/m22;->e0:I

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final О(IIIIILjava/lang/String;)I
    .locals 14

    .line 1
    move/from16 v2, p2

    .line 2
    .line 3
    move/from16 v3, p4

    .line 4
    .line 5
    move-object/from16 v4, p6

    .line 6
    .line 7
    iget-object v5, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 8
    .line 9
    iget-object v6, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 10
    .line 11
    sget-boolean v7, Lׅ/s8;->А:Z

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    if-nez v7, :cond_16

    .line 15
    .line 16
    sget-boolean v7, Lׅ/s8;->A:Z

    .line 17
    .line 18
    if-eqz v7, :cond_0

    .line 19
    .line 20
    goto/16 :goto_9

    .line 21
    .line 22
    :cond_0
    iget-object v7, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 23
    .line 24
    if-nez v7, :cond_1

    .line 25
    .line 26
    goto/16 :goto_9

    .line 27
    .line 28
    :cond_1
    iget-object v9, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 29
    .line 30
    invoke-virtual {v9}, Lׅ/s01;->y()Z

    .line 31
    .line 32
    .line 33
    move-result v9

    .line 34
    const/4 v10, 0x0

    .line 35
    if-nez v9, :cond_2

    .line 36
    .line 37
    const-string v1, "PSTrackManager"

    .line 38
    .line 39
    const-string v2, "playWhatInNp no pipeline"

    .line 40
    .line 41
    invoke-static {v1, v2, v10}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 42
    .line 43
    .line 44
    return v8

    .line 45
    :cond_2
    const/4 v9, -0x1

    .line 46
    const/4 v11, 0x2

    .line 47
    const/4 v12, 0x1

    .line 48
    if-lez p1, :cond_11

    .line 49
    .line 50
    invoke-virtual {v7}, Lׅ/eh1;->getTrack()Lׅ/m22;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    if-nez v6, :cond_3

    .line 55
    .line 56
    goto/16 :goto_9

    .line 57
    .line 58
    :cond_3
    const/4 v7, 0x3

    .line 59
    if-eq p1, v11, :cond_5

    .line 60
    .line 61
    if-eq p1, v7, :cond_4

    .line 62
    .line 63
    move v1, v3

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    or-int/lit16 v1, v3, 0x4000

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_5
    and-int/lit8 v1, v3, 0x7

    .line 69
    .line 70
    and-int/lit8 v3, v3, -0x8

    .line 71
    .line 72
    if-eq v1, v12, :cond_7

    .line 73
    .line 74
    const/4 v13, 0x4

    .line 75
    if-eq v1, v11, :cond_6

    .line 76
    .line 77
    if-eq v1, v7, :cond_7

    .line 78
    .line 79
    if-eq v1, v13, :cond_6

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_6
    const/4 v7, 0x4

    .line 83
    :cond_7
    :goto_0
    or-int v1, v3, v7

    .line 84
    .line 85
    :goto_1
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/high16 v7, 0x40000000    # 2.0f

    .line 90
    .line 91
    and-int/2addr v7, v1

    .line 92
    if-eqz v7, :cond_8

    .line 93
    .line 94
    const/4 v2, 0x1

    .line 95
    goto :goto_2

    .line 96
    :cond_8
    if-ne v2, v9, :cond_9

    .line 97
    .line 98
    move v2, v3

    .line 99
    :cond_9
    :goto_2
    sget-object v7, Lׅ/p20;->b0:Lׅ/mt1;

    .line 100
    .line 101
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 102
    .line 103
    const-string v9, "playWhatInNp "

    .line 104
    .line 105
    if-nez v7, :cond_10

    .line 106
    .line 107
    and-int/lit8 v7, v1, 0x7

    .line 108
    .line 109
    const/4 v13, 0x5

    .line 110
    if-ne v7, v13, :cond_10

    .line 111
    .line 112
    move/from16 v7, p5

    .line 113
    .line 114
    invoke-virtual {p0, v7, v10}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    if-eqz v10, :cond_f

    .line 119
    .line 120
    if-ne v3, v12, :cond_a

    .line 121
    .line 122
    const/4 v1, 0x1

    .line 123
    goto :goto_3

    .line 124
    :cond_a
    const/4 v1, 0x0

    .line 125
    :goto_3
    if-ne v2, v12, :cond_b

    .line 126
    .line 127
    const/4 v2, 0x1

    .line 128
    goto :goto_4

    .line 129
    :cond_b
    const/4 v2, 0x0

    .line 130
    :goto_4
    if-eq v1, v2, :cond_d

    .line 131
    .line 132
    if-eqz v2, :cond_c

    .line 133
    .line 134
    new-instance v1, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v5, v8, v8, v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_e

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_c
    const/4 v1, 0x0

    .line 154
    invoke-static {v9, v4}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const/4 v3, 0x2

    .line 159
    const/4 v4, 0x0

    .line 160
    const/4 v6, 0x1

    .line 161
    move-object/from16 p4, v2

    .line 162
    .line 163
    move-object p1, v5

    .line 164
    const/16 p2, 0x2

    .line 165
    .line 166
    const/16 p3, 0x0

    .line 167
    .line 168
    const/16 p5, 0x1

    .line 169
    .line 170
    const/16 p6, 0x0

    .line 171
    .line 172
    invoke-virtual/range {p1 .. p6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 173
    .line 174
    .line 175
    return v11

    .line 176
    :cond_d
    if-eqz v1, :cond_e

    .line 177
    .line 178
    :goto_5
    return v12

    .line 179
    :cond_e
    return v11

    .line 180
    :cond_f
    :goto_6
    move v3, v1

    .line 181
    move-object v1, v6

    .line 182
    goto :goto_7

    .line 183
    :cond_10
    move/from16 v7, p5

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :goto_7
    const/4 v6, 0x0

    .line 187
    invoke-static {v9, v4}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    move-object v0, p0

    .line 192
    move v5, v7

    .line 193
    move-object v7, v4

    .line 194
    move v4, v3

    .line 195
    move/from16 v3, p3

    .line 196
    .line 197
    invoke-virtual/range {v0 .. v7}, Lׅ/o11;->p(Lׅ/m22;IIIIZLjava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    return v1

    .line 202
    :cond_11
    and-int/lit16 v0, v3, 0x2000

    .line 203
    .line 204
    if-nez v0, :cond_16

    .line 205
    .line 206
    const/4 v0, -0x4

    .line 207
    const v3, 0x7f0d0056

    .line 208
    .line 209
    .line 210
    const v4, 0x7f0d015d

    .line 211
    .line 212
    .line 213
    if-eq p1, v0, :cond_14

    .line 214
    .line 215
    const/4 v0, -0x3

    .line 216
    if-eq p1, v0, :cond_13

    .line 217
    .line 218
    if-eq p1, v9, :cond_12

    .line 219
    .line 220
    goto :goto_9

    .line 221
    :cond_12
    if-eq v2, v11, :cond_16

    .line 222
    .line 223
    invoke-static {v6, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    const v1, 0x7f080a3b

    .line 228
    .line 229
    .line 230
    invoke-virtual {v6, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    const v2, 0x7f08047e

    .line 235
    .line 236
    .line 237
    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    new-array v4, v11, [Ljava/lang/CharSequence;

    .line 242
    .line 243
    aput-object v1, v4, v8

    .line 244
    .line 245
    aput-object v2, v4, v12

    .line 246
    .line 247
    invoke-interface {v0, v3, v8, v8, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    return v8

    .line 251
    :cond_13
    invoke-static {v6, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    const v1, 0x7f080249

    .line 256
    .line 257
    .line 258
    invoke-virtual {v6, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-interface {v0, v3, v8, v8, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    return v8

    .line 266
    :cond_14
    invoke-virtual {v7}, Lׅ/eh1;->getShuffleMode()I

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-eqz v0, :cond_15

    .line 271
    .line 272
    const v0, 0x7f080989

    .line 273
    .line 274
    .line 275
    goto :goto_8

    .line 276
    :cond_15
    const v0, 0x7f0809dc

    .line 277
    .line 278
    .line 279
    :goto_8
    invoke-static {v6, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {v6, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-interface {v1, v3, v8, v8, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    :cond_16
    :goto_9
    return v8
.end method

.method public final Р(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/eh1;->supportsCategoryNavigation()Z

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
    invoke-virtual {v0, v1}, Lׅ/eh1;->nextCategory(Z)I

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
    invoke-virtual/range {v2 .. v8}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final С(ILׅ/m22;ZZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/o11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    const v1, 0x7f0d0096

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1, p3, p1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/m01;->K:Lׅ/n01;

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
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 29
    .line 30
    invoke-virtual {v0, p2}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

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
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 55
    .line 56
    xor-int/lit8 p2, p3, 0x1

    .line 57
    .line 58
    iget-object p3, p1, Lׅ/c01;->А:Lׅ/o11;

    .line 59
    .line 60
    invoke-virtual {p3}, Lׅ/o11;->Х()Lׅ/m22;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    if-eqz p3, :cond_3

    .line 65
    .line 66
    iget-boolean v0, p1, Lׅ/c01;->Н:Z

    .line 67
    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    sget-boolean v0, Lׅ/c01;->H:Z

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    :cond_2
    iget-object p1, p1, Lׅ/c01;->x:Lׅ/ex0;

    .line 75
    .line 76
    invoke-interface {p1, p3, p4, p2}, Lׅ/ex0;->А(Lׅ/m22;ZZ)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public final Х()Lׅ/m22;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o11;->у:Lׅ/q11;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/q11;->В:Lׅ/m22;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final о(Lׅ/q11;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    iget-object v1, p1, Lׅ/q11;->В:Lׅ/m22;

    .line 6
    .line 7
    invoke-virtual {p0, p2, v1}, Lׅ/o11;->К(ILׅ/m22;)Z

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
    iget p2, p1, Lׅ/q11;->Х:I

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
    iget p2, v1, Lׅ/m22;->d0:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, p2, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->d(IZ)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget p2, p1, Lׅ/q11;->Х:I

    .line 29
    .line 30
    or-int/2addr p2, v2

    .line 31
    iput p2, p1, Lׅ/q11;->Х:I

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget p2, p1, Lׅ/q11;->Х:I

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
    iget p2, v1, Lׅ/m22;->d0:I

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, p2, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->d(IZ)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget p2, p1, Lׅ/q11;->Х:I

    .line 48
    .line 49
    const v0, -0x40001

    .line 50
    .line 51
    .line 52
    and-int/2addr p2, v0

    .line 53
    iput p2, p1, Lׅ/q11;->Х:I

    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public final р(IIZ)Z
    .locals 9

    .line 1
    iget-object v1, p0, Lׅ/o11;->X:Lׅ/eh1;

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
    iget-object v2, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Lׅ/o11;->Х()Lׅ/m22;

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
    iget-object v5, p0, Lׅ/o11;->B:Lׅ/s01;

    .line 27
    .line 28
    invoke-virtual {v5, v2}, Lׅ/s01;->х(Lׅ/m22;)I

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
    sget-object v2, Lׅ/p20;->e0:Lׅ/mt1;

    .line 37
    .line 38
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {v3}, Lׅ/m22;->O()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-ne v2, v8, :cond_2

    .line 49
    .line 50
    invoke-virtual {v5, v7, v8}, Lׅ/s01;->P(IZ)V

    .line 51
    .line 52
    .line 53
    return v8

    .line 54
    :cond_2
    invoke-virtual {v1}, Lׅ/eh1;->prev()I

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
    invoke-virtual/range {v0 .. v6}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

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
    .locals 2

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    if-ge p1, v0, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/o11;->X:Lׅ/eh1;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/eh1;->setRepeatMode(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/o11;->у:Lׅ/q11;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v0, p1}, Lׅ/o11;->о(Lׅ/q11;I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lׅ/o11;->y:Lׅ/q11;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lׅ/o11;->о(Lׅ/q11;I)V

    .line 26
    .line 27
    .line 28
    :cond_2
    const/4 p1, 0x1

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, p1, v0}, Lׅ/o11;->c(ZZ)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v1, "setRepeatMode invalid repeat="

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v0, "PSTrackManager"

    .line 49
    .line 50
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final у()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/o11;->Х()Lׅ/m22;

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
    invoke-virtual {v0}, Lׅ/m22;->о()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    xor-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    iget-object v2, p0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 15
    .line 16
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 17
    .line 18
    const v3, 0x7f0d0037

    .line 19
    .line 20
    .line 21
    invoke-static {v2, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-wide v3, v0, Lׅ/m22;->В:J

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
    invoke-interface {v2, v3, v1, v4, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final х(Lׅ/q11;ZI)Z
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/o11;->X:Lׅ/eh1;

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
    iget-object v4, v1, Lׅ/o11;->у:Lׅ/q11;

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
    invoke-virtual {v1}, Lׅ/o11;->А()V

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
    iget v5, v0, Lׅ/q11;->A:I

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
    iput v7, v0, Lׅ/q11;->A:I

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    iget-object v8, v4, Lׅ/q11;->В:Lׅ/m22;

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_4
    move-object v8, v7

    .line 50
    :goto_2
    iget-object v9, v0, Lׅ/q11;->В:Lׅ/m22;

    .line 51
    .line 52
    iput-object v0, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 53
    .line 54
    iput-object v9, v1, Lׅ/o11;->К:Lׅ/m22;

    .line 55
    .line 56
    iget-object v10, v1, Lׅ/o11;->y:Lׅ/q11;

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
    iput-object v7, v1, Lׅ/o11;->y:Lׅ/q11;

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
    invoke-virtual {v9}, Lׅ/m22;->p()Z

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    if-eqz v13, :cond_8

    .line 86
    .line 87
    iget-object v13, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 88
    .line 89
    iget-object v13, v13, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 90
    .line 91
    invoke-virtual {v13, v6, v3}, Lׅ/i;->y(IZ)V

    .line 92
    .line 93
    .line 94
    :cond_8
    iget v13, v0, Lׅ/q11;->х:I

    .line 95
    .line 96
    invoke-virtual {v1, v13, v9, v12, v11}, Lׅ/o11;->С(ILׅ/m22;ZZ)V

    .line 97
    .line 98
    .line 99
    iput v3, v0, Lׅ/q11;->х:I

    .line 100
    .line 101
    iget-object v0, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 102
    .line 103
    if-eqz p2, :cond_a

    .line 104
    .line 105
    iget-object v11, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 106
    .line 107
    invoke-virtual {v11}, Lׅ/s01;->Х()Lׅ/t11;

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
    iget-object v13, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 115
    .line 116
    iget v14, v13, Lׅ/z01;->р:I

    .line 117
    .line 118
    iget-object v13, v13, Lׅ/z01;->О:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v11, v9, v14, v13, v3}, Lׅ/t11;->k(Lׅ/m22;ILjava/lang/String;Z)V

    .line 121
    .line 122
    .line 123
    :cond_a
    :goto_5
    if-nez v12, :cond_b

    .line 124
    .line 125
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 126
    .line 127
    if-eqz v0, :cond_b

    .line 128
    .line 129
    iget-object v11, v0, Lׅ/q01;->B:Lׅ/gu0;

    .line 130
    .line 131
    iget v11, v11, Lׅ/gu0;->A:I

    .line 132
    .line 133
    if-ne v11, v10, :cond_b

    .line 134
    .line 135
    invoke-virtual {v0, v10}, Lׅ/q01;->А(Z)V

    .line 136
    .line 137
    .line 138
    :cond_b
    invoke-virtual {v1, v3, v3}, Lׅ/o11;->o(IZ)V

    .line 139
    .line 140
    .line 141
    if-eqz v8, :cond_1d

    .line 142
    .line 143
    iget-object v0, v1, Lׅ/o11;->x:Lׅ/w01;

    .line 144
    .line 145
    if-eqz v0, :cond_1d

    .line 146
    .line 147
    iget-object v9, v9, Lׅ/m22;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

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
    invoke-virtual {v2}, Lׅ/eh1;->getRepeatMode()I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    iget-object v11, v0, Lׅ/w01;->В:Lׅ/bf1;

    .line 165
    .line 166
    iget-object v13, v0, Lׅ/w01;->А:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v13, Landroid/database/sqlite/SQLiteDatabase;

    .line 169
    .line 170
    iget-object v14, v0, Lׅ/w01;->B:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v14, Lcom/maxmpz/audioplayer/Application;

    .line 173
    .line 174
    iget-wide v5, v8, Lׅ/m22;->В:J

    .line 175
    .line 176
    iget v7, v8, Lׅ/m22;->e:I

    .line 177
    .line 178
    iget-boolean v15, v8, Lׅ/m22;->f:Z

    .line 179
    .line 180
    invoke-virtual {v8}, Lׅ/m22;->p()Z

    .line 181
    .line 182
    .line 183
    move-result v17

    .line 184
    if-nez v17, :cond_1d

    .line 185
    .line 186
    :try_start_0
    iget v10, v8, Lׅ/m22;->t:I

    .line 187
    .line 188
    if-eqz v10, :cond_10

    .line 189
    .line 190
    if-nez v15, :cond_10

    .line 191
    .line 192
    invoke-virtual {v8}, Lׅ/m22;->P()Z

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    if-eqz v10, :cond_10

    .line 197
    .line 198
    invoke-virtual {v8}, Lׅ/m22;->Р()Z

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    if-eqz v10, :cond_10

    .line 203
    .line 204
    iget v10, v8, Lׅ/m22;->z:I

    .line 205
    .line 206
    iget v3, v8, Lׅ/m22;->о:I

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
    iget-object v3, v0, Lׅ/w01;->x:Ljava/lang/Object;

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
    iput-object v3, v0, Lׅ/w01;->x:Ljava/lang/Object;

    .line 234
    .line 235
    :cond_d
    iget-object v10, v0, Lׅ/w01;->х:Ljava/lang/Object;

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
    sget-object v1, Lׅ/z30;->Р:Lׅ/es2;

    .line 244
    .line 245
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    invoke-static {v7}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {v11}, Lׅ/bf1;->getFiles()Lׅ/he1;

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
    const v4, 0x7f080126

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
    const v4, 0x7f080361

    .line 266
    .line 267
    .line 268
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v20

    .line 272
    const v4, 0x7f0809e6

    .line 273
    .line 274
    .line 275
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v21

    .line 279
    iget v4, v8, Lׅ/m22;->e:I

    .line 280
    .line 281
    if-eqz v1, :cond_e

    .line 282
    .line 283
    iget-object v1, v1, Lׅ/z30;->B:Ljava/lang/String;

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
    invoke-virtual {v8}, Lׅ/m22;->Н()I

    .line 294
    .line 295
    .line 296
    move-result v24

    .line 297
    iget v1, v8, Lׅ/m22;->t:I

    .line 298
    .line 299
    move/from16 v25, v1

    .line 300
    .line 301
    iget v1, v8, Lׅ/m22;->v:I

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
    invoke-static/range {v18 .. v27}, Lׅ/je1;->b1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;)V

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
    invoke-virtual {v11}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    const v11, 0x7f0801e4

    .line 332
    .line 333
    .line 334
    invoke-virtual {v14, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    invoke-virtual {v8}, Lׅ/m22;->Н()I

    .line 339
    .line 340
    .line 341
    move-result v14

    .line 342
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    invoke-static {v10, v1, v11, v14}, Lׅ/je1;->a1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;I)V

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
    iget v4, v8, Lׅ/m22;->z:I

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
    iget v1, v8, Lׅ/m22;->e0:I

    .line 382
    .line 383
    if-ltz v1, :cond_12

    .line 384
    .line 385
    if-nez v9, :cond_12

    .line 386
    .line 387
    invoke-virtual {v8}, Lׅ/m22;->Н()I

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
    sget-object v4, Lׅ/p20;->n1:Lׅ/pt1;

    .line 400
    .line 401
    iget v4, v4, Lׅ/zf0;->А:I

    .line 402
    .line 403
    const/16 v9, 0x64

    .line 404
    .line 405
    const/4 v10, 0x0

    .line 406
    invoke-static {v4, v10, v9}, Lcom/maxmpz/utils/Utils;->у(III)I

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
    invoke-virtual {v8}, Lׅ/m22;->Н()I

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
    iget v9, v8, Lׅ/m22;->y:I

    .line 433
    .line 434
    iget v11, v8, Lׅ/m22;->x:I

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
    invoke-virtual {v8}, Lׅ/m22;->х()I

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
    iget-object v2, v8, Lׅ/m22;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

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
    iget-object v1, v8, Lׅ/m22;->Z:Lׅ/ie1;

    .line 489
    .line 490
    invoke-virtual {v1}, Lׅ/je1;->s1()Z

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
    iget-object v1, v0, Lׅ/w01;->y:Ljava/lang/Object;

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
    iput-object v1, v0, Lׅ/w01;->y:Ljava/lang/Object;

    .line 513
    .line 514
    goto :goto_e

    .line 515
    :cond_19
    iget-object v1, v0, Lׅ/w01;->у:Ljava/lang/Object;

    .line 516
    .line 517
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 518
    .line 519
    if-nez v1, :cond_1c

    .line 520
    .line 521
    iget-object v1, v0, Lׅ/w01;->А:Ljava/lang/Object;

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
    iput-object v1, v0, Lׅ/w01;->у:Ljava/lang/Object;

    .line 530
    .line 531
    goto :goto_e

    .line 532
    :cond_1a
    if-eqz v10, :cond_1b

    .line 533
    .line 534
    iget-object v1, v0, Lׅ/w01;->X:Ljava/lang/Object;

    .line 535
    .line 536
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 537
    .line 538
    goto :goto_e

    .line 539
    :cond_1b
    iget-object v1, v0, Lׅ/w01;->у:Ljava/lang/Object;

    .line 540
    .line 541
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 542
    .line 543
    if-nez v1, :cond_1c

    .line 544
    .line 545
    iget-object v1, v0, Lׅ/w01;->А:Ljava/lang/Object;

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
    iput-object v1, v0, Lׅ/w01;->у:Ljava/lang/Object;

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
    invoke-static {v7}, Lׅ/ww0;->k(I)Z

    .line 571
    .line 572
    .line 573
    move-result v1

    .line 574
    if-nez v1, :cond_1e

    .line 575
    .line 576
    iget-object v1, v8, Lׅ/m22;->c0:Lׅ/rg1;

    .line 577
    .line 578
    instance-of v2, v1, Lׅ/yf1;

    .line 579
    .line 580
    if-eqz v2, :cond_1e

    .line 581
    .line 582
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryListMemorizable"

    .line 583
    .line 584
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    move-object v9, v1

    .line 588
    check-cast v9, Lׅ/yf1;

    .line 589
    .line 590
    iget-object v1, v0, Lׅ/w01;->А:Ljava/lang/Object;

    .line 591
    .line 592
    move-object v10, v1

    .line 593
    check-cast v10, Landroid/database/sqlite/SQLiteDatabase;

    .line 594
    .line 595
    iget-object v11, v8, Lׅ/m22;->i:Landroid/net/Uri;

    .line 596
    .line 597
    iget-wide v12, v8, Lׅ/m22;->В:J

    .line 598
    .line 599
    iget-wide v14, v8, Lׅ/m22;->B:J

    .line 600
    .line 601
    iget-object v0, v0, Lׅ/w01;->A:Ljava/lang/Object;

    .line 602
    .line 603
    move-object/from16 v16, v0

    .line 604
    .line 605
    check-cast v16, Lׅ/ul0;

    .line 606
    .line 607
    invoke-interface/range {v9 .. v16}, Lׅ/yf1;->L0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JJLׅ/ul0;)V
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
    invoke-virtual/range {v28 .. v28}, Lׅ/q11;->В()V

    .line 624
    .line 625
    .line 626
    :cond_1f
    const/16 v17, 0x1

    .line 627
    .line 628
    return v17
.end method
