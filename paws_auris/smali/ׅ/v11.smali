.class public final Lׅ/v11;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:Ljava/lang/Object;

.field public K:Z

.field public X:Lׅ/s01;

.field public x:Lׅ/u11;

.field public final y:Ljava/util/ArrayList;

.field public final А:Lׅ/yf0;

.field public final В:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public К:I

.field public Х:Ljava/lang/Thread;

.field public у:Lׅ/p41;

.field public х:Lcom/auris/audioplayer/processing/Pipeline2;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/y01;Landroid/media/AudioManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/v11;->B:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance p2, Lׅ/yf0;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 11
    .line 12
    invoke-virtual {p3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-direct {p2, p1, p3, p0, p4}, Lׅ/yf0;-><init>(Lcom/auris/audioplayer/player/PlayerService;Landroid/os/Looper;Lׅ/v11;Landroid/media/AudioManager;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lׅ/v11;->А:Lׅ/yf0;

    .line 20
    .line 21
    sget-object p1, Lׅ/s01;->А:Lׅ/s01;

    .line 22
    .line 23
    iput-object p1, p0, Lׅ/v11;->X:Lׅ/s01;

    .line 24
    .line 25
    new-instance p1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lׅ/v11;->y:Ljava/util/ArrayList;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/o21;->А()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/o21;->В()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lׅ/o21;->К:Z

    .line 13
    .line 14
    iput-boolean v1, v0, Lׅ/o21;->K:Z

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 19
    .line 20
    const/16 v2, 0x1d

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/wv;->B()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/processing/Pipeline2;->a(I)V

    .line 37
    .line 38
    .line 39
    :try_start_0
    iget-object v2, p0, Lׅ/v11;->Х:Ljava/lang/Thread;

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    const/16 p1, 0x1388

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/16 p1, 0xbb8

    .line 49
    .line 50
    :goto_0
    int-to-long v3, p1

    .line 51
    invoke-virtual {v2, v3, v4}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception p1

    .line 56
    const-string v2, "PSPipelineManager"

    .line 57
    .line 58
    const-string v3, ""

    .line 59
    .line 60
    invoke-static {v2, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_1
    iget-object p1, p0, Lׅ/v11;->B:Ljava/lang/Object;

    .line 64
    .line 65
    monitor-enter p1

    .line 66
    :try_start_1
    iput-boolean v1, p0, Lׅ/v11;->A:Z

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    iput-object v2, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    .line 71
    monitor-exit p1

    .line 72
    iput-boolean v1, p0, Lׅ/v11;->K:Z

    .line 73
    .line 74
    iput-object v2, p0, Lׅ/v11;->у:Lׅ/p41;

    .line 75
    .line 76
    iput v1, p0, Lׅ/v11;->К:I

    .line 77
    .line 78
    if-eqz v0, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 81
    .line 82
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 83
    .line 84
    const v0, 0x7f0d0093

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, v0, v1, v1, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    return-void

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    monitor-exit p1

    .line 93
    throw v0
.end method

.method public final B()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/v11;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lׅ/v11;->K:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lׅ/v11;->K:Z

    .line 14
    .line 15
    new-instance v0, Ljava/lang/Thread;

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->d:Lׅ/w11;

    .line 20
    .line 21
    const-string v2, "pipeline"

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lׅ/v11;->Х:Ljava/lang/Thread;

    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final H(Ljava/lang/String;Lׅ/p01;ZZZ)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    iget-object v4, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v4, v2

    .line 20
    :goto_0
    iget-object v7, v0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    if-eqz v3, :cond_10

    .line 23
    .line 24
    iget v8, v3, Lׅ/p01;->Х:I

    .line 25
    .line 26
    iget v9, v3, Lׅ/p01;->X:I

    .line 27
    .line 28
    iget-object v10, v3, Lׅ/p01;->B:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v10, :cond_3

    .line 31
    .line 32
    iget-object v11, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 33
    .line 34
    invoke-virtual {v11, v10}, Lcom/auris/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    if-nez v10, :cond_1

    .line 39
    .line 40
    goto/16 :goto_d

    .line 41
    .line 42
    :cond_1
    if-eqz v4, :cond_2

    .line 43
    .line 44
    iget-object v11, v4, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 45
    .line 46
    if-eqz v11, :cond_2

    .line 47
    .line 48
    iget v11, v11, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const/high16 v11, -0x80000000

    .line 52
    .line 53
    :goto_1
    if-ltz v11, :cond_3

    .line 54
    .line 55
    iget v10, v10, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 56
    .line 57
    if-eq v11, v10, :cond_3

    .line 58
    .line 59
    goto/16 :goto_d

    .line 60
    .line 61
    :cond_3
    iget v10, v3, Lׅ/p01;->А:I

    .line 62
    .line 63
    const/16 v11, 0xff

    .line 64
    .line 65
    if-eq v10, v11, :cond_4

    .line 66
    .line 67
    if-eqz v4, :cond_1e

    .line 68
    .line 69
    iget v11, v4, Lׅ/t01;->B:I

    .line 70
    .line 71
    if-ne v10, v11, :cond_1e

    .line 72
    .line 73
    :cond_4
    iget-boolean v10, v3, Lׅ/p01;->х:Z

    .line 74
    .line 75
    if-eqz v10, :cond_6

    .line 76
    .line 77
    if-eqz v4, :cond_5

    .line 78
    .line 79
    iget-object v4, v4, Lׅ/t01;->А:Ljava/lang/String;

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    move-object v4, v2

    .line 83
    :goto_2
    iget-object v10, v3, Lׅ/p01;->A:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_6

    .line 90
    .line 91
    goto/16 :goto_d

    .line 92
    .line 93
    :cond_6
    if-eqz v1, :cond_7

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    if-eqz v4, :cond_7

    .line 100
    .line 101
    iget-object v4, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_7
    move-object v4, v2

    .line 105
    :goto_3
    if-eqz v4, :cond_f

    .line 106
    .line 107
    if-nez v8, :cond_8

    .line 108
    .line 109
    if-eqz v9, :cond_f

    .line 110
    .line 111
    :cond_8
    const/4 v10, -0x3

    .line 112
    if-eqz v8, :cond_9

    .line 113
    .line 114
    iget v11, v4, Lׅ/t01;->у:I

    .line 115
    .line 116
    if-eq v11, v10, :cond_9

    .line 117
    .line 118
    goto/16 :goto_d

    .line 119
    .line 120
    :cond_9
    if-eqz v9, :cond_a

    .line 121
    .line 122
    iget v4, v4, Lׅ/t01;->К:I

    .line 123
    .line 124
    if-eq v4, v10, :cond_a

    .line 125
    .line 126
    goto/16 :goto_d

    .line 127
    .line 128
    :cond_a
    invoke-virtual {v1}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-eqz v8, :cond_c

    .line 133
    .line 134
    iget v10, v4, Lׅ/p41;->Х:I

    .line 135
    .line 136
    if-ne v8, v10, :cond_b

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_b
    const/4 v8, 0x0

    .line 140
    goto :goto_5

    .line 141
    :cond_c
    :goto_4
    const/4 v8, 0x1

    .line 142
    :goto_5
    if-eqz v9, :cond_e

    .line 143
    .line 144
    iget v4, v4, Lׅ/p41;->y:I

    .line 145
    .line 146
    invoke-static {v4}, Lׅ/cy0;->p(I)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-ne v9, v4, :cond_d

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_d
    const/4 v4, 0x0

    .line 154
    goto :goto_7

    .line 155
    :cond_e
    :goto_6
    const/4 v4, 0x1

    .line 156
    :goto_7
    if-eqz v8, :cond_f

    .line 157
    .line 158
    if-eqz v4, :cond_f

    .line 159
    .line 160
    goto/16 :goto_d

    .line 161
    .line 162
    :cond_f
    iget-object v4, v3, Lׅ/p01;->В:Ljava/lang/String;

    .line 163
    .line 164
    const-string v8, " "

    .line 165
    .line 166
    move-object/from16 v9, p1

    .line 167
    .line 168
    invoke-static {v9, v8, v4}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    goto :goto_8

    .line 173
    :cond_10
    move-object/from16 v9, p1

    .line 174
    .line 175
    move-object v4, v9

    .line 176
    :goto_8
    const-string v8, "PSPipelineManager"

    .line 177
    .line 178
    if-nez v1, :cond_11

    .line 179
    .line 180
    iget-boolean v9, v0, Lׅ/v11;->K:Z

    .line 181
    .line 182
    if-nez v9, :cond_12

    .line 183
    .line 184
    :cond_11
    if-eqz v1, :cond_15

    .line 185
    .line 186
    iget-boolean v9, v0, Lׅ/v11;->A:Z

    .line 187
    .line 188
    if-nez v9, :cond_15

    .line 189
    .line 190
    :cond_12
    if-nez v1, :cond_13

    .line 191
    .line 192
    const-string v1, "reloadPipeline !pipeline, requeue"

    .line 193
    .line 194
    invoke-static {v8, v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 195
    .line 196
    .line 197
    goto :goto_9

    .line 198
    :cond_13
    iget-boolean v1, v0, Lׅ/v11;->A:Z

    .line 199
    .line 200
    if-nez v1, :cond_14

    .line 201
    .line 202
    const-string v1, "reloadPipeline !_pipelineReadyForResume, requeue"

    .line 203
    .line 204
    invoke-static {v8, v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 205
    .line 206
    .line 207
    :cond_14
    :goto_9
    new-instance v1, Lׅ/u11;

    .line 208
    .line 209
    move/from16 v5, p4

    .line 210
    .line 211
    move/from16 v6, p5

    .line 212
    .line 213
    move-object v2, v4

    .line 214
    move/from16 v4, p3

    .line 215
    .line 216
    invoke-direct/range {v1 .. v6}, Lׅ/u11;-><init>(Ljava/lang/String;Lׅ/p01;ZZZ)V

    .line 217
    .line 218
    .line 219
    iput-object v1, v0, Lׅ/v11;->x:Lׅ/u11;

    .line 220
    .line 221
    return-void

    .line 222
    :cond_15
    move/from16 v9, p5

    .line 223
    .line 224
    move-object v10, v4

    .line 225
    move/from16 v4, p3

    .line 226
    .line 227
    if-nez v1, :cond_16

    .line 228
    .line 229
    const-string v11, "reloadPipeline !pipeline !creatingPipeline => force reload"

    .line 230
    .line 231
    invoke-static {v8, v11, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 232
    .line 233
    .line 234
    const/4 v2, 0x0

    .line 235
    goto :goto_a

    .line 236
    :cond_16
    move/from16 v2, p4

    .line 237
    .line 238
    :goto_a
    iget-object v11, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 239
    .line 240
    const v12, 0x7f0d00d2

    .line 241
    .line 242
    .line 243
    invoke-virtual {v11, v12}, Landroid/os/Handler;->removeMessages(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v7}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    iget v12, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 251
    .line 252
    if-eqz v4, :cond_17

    .line 253
    .line 254
    goto :goto_b

    .line 255
    :cond_17
    if-nez v12, :cond_18

    .line 256
    .line 257
    const/4 v12, 0x0

    .line 258
    goto :goto_b

    .line 259
    :cond_18
    const/4 v12, 0x2

    .line 260
    :goto_b
    if-eqz v3, :cond_19

    .line 261
    .line 262
    iget-object v13, v3, Lׅ/p01;->В:Ljava/lang/String;

    .line 263
    .line 264
    if-nez v13, :cond_1a

    .line 265
    .line 266
    :cond_19
    const-string v13, ""

    .line 267
    .line 268
    :cond_1a
    new-instance v14, Ljava/lang/StringBuilder;

    .line 269
    .line 270
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    const-string v13, " reconfigure="

    .line 277
    .line 278
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    const-string v15, " keepSafe="

    .line 285
    .line 286
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    const-string v5, " allowPlaying="

    .line 293
    .line 294
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    const-string v6, " desiredPlayState="

    .line 301
    .line 302
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    const-string v6, " cause="

    .line 309
    .line 310
    invoke-static {v14, v6, v10}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v6

    .line 314
    const-string v14, "reloadPipeline"

    .line 315
    .line 316
    move-object/from16 v16, v1

    .line 317
    .line 318
    const/4 v1, 0x1

    .line 319
    invoke-static {v1, v8, v14, v6}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    new-instance v1, Ljava/lang/StringBuilder;

    .line 323
    .line 324
    const-string v6, "reloadPipeline cause="

    .line 325
    .line 326
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    const-string v6, " desiredPlayState=>"

    .line 345
    .line 346
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    const-string v6, " state="

    .line 353
    .line 354
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    const-string v5, " outputDeviceMappingOpt="

    .line 367
    .line 368
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-static {v8, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 379
    .line 380
    .line 381
    iput v12, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 382
    .line 383
    iget-object v1, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 384
    .line 385
    iget-object v3, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 386
    .line 387
    if-eqz v3, :cond_1b

    .line 388
    .line 389
    iget-object v1, v1, Lׅ/p21;->B:Lׅ/v11;

    .line 390
    .line 391
    iget-object v5, v3, Lׅ/r21;->В:Lׅ/z22;

    .line 392
    .line 393
    invoke-virtual {v1, v5}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    iput v1, v3, Lׅ/r21;->А:I

    .line 398
    .line 399
    :cond_1b
    if-nez v9, :cond_1c

    .line 400
    .line 401
    iget-object v1, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->d:Lׅ/w11;

    .line 402
    .line 403
    const/4 v3, 0x0

    .line 404
    iput v3, v1, Lׅ/w11;->y:I

    .line 405
    .line 406
    goto :goto_c

    .line 407
    :cond_1c
    const/4 v3, 0x0

    .line 408
    :goto_c
    if-eqz v2, :cond_1f

    .line 409
    .line 410
    if-eqz v16, :cond_1f

    .line 411
    .line 412
    if-nez v4, :cond_1d

    .line 413
    .line 414
    const-string v1, "reloadPipeline !allowPlaying"

    .line 415
    .line 416
    invoke-virtual {v7, v1, v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->о(Ljava/lang/String;Z)V

    .line 417
    .line 418
    .line 419
    :cond_1d
    invoke-virtual/range {v16 .. v16}, Lcom/auris/audioplayer/processing/Pipeline2;->e()Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-eqz v1, :cond_1f

    .line 424
    .line 425
    :cond_1e
    :goto_d
    return-void

    .line 426
    :cond_1f
    iget-object v1, v7, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 427
    .line 428
    const/4 v2, 0x1

    .line 429
    :goto_e
    const/16 v3, 0x9

    .line 430
    .line 431
    if-ge v2, v3, :cond_20

    .line 432
    .line 433
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 434
    .line 435
    .line 436
    add-int/lit8 v2, v2, 0x1

    .line 437
    .line 438
    goto :goto_e

    .line 439
    :cond_20
    const/4 v2, 0x1

    .line 440
    invoke-virtual {v0, v2}, Lׅ/v11;->A(Z)V

    .line 441
    .line 442
    .line 443
    const/4 v6, 0x1

    .line 444
    :goto_f
    if-ge v6, v3, :cond_21

    .line 445
    .line 446
    invoke-virtual {v1, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 447
    .line 448
    .line 449
    add-int/lit8 v6, v6, 0x1

    .line 450
    .line 451
    goto :goto_f

    .line 452
    :cond_21
    invoke-virtual {v0}, Lׅ/v11;->B()V

    .line 453
    .line 454
    .line 455
    return-void
.end method

.method public final K(Lׅ/p41;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "PSPipelineManager"

    .line 6
    .line 7
    const-string v0, "onReconfigureDone !pipeline"

    .line 8
    .line 9
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/v11;->у:Lׅ/p41;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 20
    .line 21
    iget v3, v0, Lׅ/t01;->B:I

    .line 22
    .line 23
    iget-object v4, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 24
    .line 25
    iget v5, v4, Lׅ/t01;->B:I

    .line 26
    .line 27
    if-ne v3, v5, :cond_2

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/t01;->X:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, v4, Lׅ/t01;->X:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 43
    :goto_1
    invoke-virtual {p0, p1}, Lׅ/v11;->К(Lׅ/p41;)Lׅ/q41;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {p0}, Lׅ/v11;->Х()Lׅ/u21;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_9

    .line 52
    .line 53
    iget-boolean p1, p1, Lׅ/p41;->H:Z

    .line 54
    .line 55
    if-eqz p1, :cond_9

    .line 56
    .line 57
    iget-object p1, v4, Lׅ/u21;->A:Lcom/auris/widget/MsgBus;

    .line 58
    .line 59
    const v5, 0x7f0d00f1

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, v5, v2, v2, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sget-object p1, Lׅ/b40;->C1:Lׅ/xu1;

    .line 66
    .line 67
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 68
    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    sget-object p1, Lׅ/b40;->E1:Lׅ/av1;

    .line 72
    .line 73
    iget p1, p1, Lׅ/qg0;->А:I

    .line 74
    .line 75
    sget-object v5, Lׅ/b40;->F1:Lׅ/av1;

    .line 76
    .line 77
    iget v5, v5, Lׅ/qg0;->А:I

    .line 78
    .line 79
    sget-object v6, Lׅ/b40;->D1:Lׅ/av1;

    .line 80
    .line 81
    iget v6, v6, Lׅ/qg0;->А:I

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    sget-object p1, Lׅ/b40;->B1:Lׅ/av1;

    .line 85
    .line 86
    iget v6, p1, Lׅ/qg0;->А:I

    .line 87
    .line 88
    const/4 p1, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    :goto_2
    iget-object v7, v4, Lׅ/u21;->x:Ljava/lang/Object;

    .line 91
    .line 92
    monitor-enter v7

    .line 93
    :try_start_0
    iget-object v8, v4, Lׅ/u21;->P:Lׅ/or;

    .line 94
    .line 95
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    const/16 v9, 0x20

    .line 99
    .line 100
    const/4 v10, 0x5

    .line 101
    invoke-static {v6, v10, v9}, Lcom/auris/utils/Utils;->у(III)I

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-lez p1, :cond_4

    .line 106
    .line 107
    const/16 v11, 0x190

    .line 108
    .line 109
    invoke-static {p1, v10, v11}, Lcom/auris/utils/Utils;->у(III)I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    goto :goto_3

    .line 114
    :cond_4
    const/4 v10, 0x0

    .line 115
    :goto_3
    if-lez v5, :cond_5

    .line 116
    .line 117
    const/16 v11, 0x2710

    .line 118
    .line 119
    const/16 v12, 0x5dc0

    .line 120
    .line 121
    invoke-static {v5, v11, v12}, Lcom/auris/utils/Utils;->у(III)I

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    goto :goto_4

    .line 126
    :cond_5
    const/4 v11, 0x0

    .line 127
    :goto_4
    iget v12, v8, Lׅ/pr;->В:I

    .line 128
    .line 129
    if-ne v9, v12, :cond_7

    .line 130
    .line 131
    iget v9, v8, Lׅ/pr;->B:I

    .line 132
    .line 133
    if-ne v10, v9, :cond_7

    .line 134
    .line 135
    iget v8, v8, Lׅ/pr;->А:I

    .line 136
    .line 137
    if-eq v11, v8, :cond_6

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_6
    const/4 v8, 0x0

    .line 141
    goto :goto_6

    .line 142
    :cond_7
    :goto_5
    const/4 v8, 0x1

    .line 143
    :goto_6
    if-eqz v8, :cond_8

    .line 144
    .line 145
    iget-object v4, v4, Lׅ/u21;->с:Lׅ/x8;

    .line 146
    .line 147
    new-instance v8, Lׅ/zc;

    .line 148
    .line 149
    invoke-direct {v8, v6, p1, v5}, Lׅ/zc;-><init>(III)V

    .line 150
    .line 151
    .line 152
    const/4 p1, 0x7

    .line 153
    invoke-virtual {v4, p1, v2, v2, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 158
    .line 159
    .line 160
    goto :goto_7

    .line 161
    :catchall_0
    move-exception p1

    .line 162
    goto :goto_8

    .line 163
    :cond_8
    :goto_7
    monitor-exit v7

    .line 164
    goto :goto_9

    .line 165
    :goto_8
    monitor-exit v7

    .line 166
    throw p1

    .line 167
    :cond_9
    :goto_9
    if-eqz v0, :cond_b

    .line 168
    .line 169
    iget-object p1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 170
    .line 171
    iget-object v0, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 172
    .line 173
    invoke-virtual {v0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iget-object v4, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 178
    .line 179
    invoke-virtual {v4}, Lׅ/v11;->y()Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    if-eqz v5, :cond_b

    .line 184
    .line 185
    if-eqz v0, :cond_b

    .line 186
    .line 187
    invoke-virtual {v4}, Lׅ/v11;->Х()Lׅ/u21;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    if-nez v4, :cond_a

    .line 192
    .line 193
    goto :goto_a

    .line 194
    :cond_a
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 195
    .line 196
    iget v5, p1, Lׅ/c21;->р:I

    .line 197
    .line 198
    iget-object p1, p1, Lׅ/c21;->О:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v4, v0, v5, p1, v2}, Lׅ/u21;->k(Lׅ/z22;ILjava/lang/String;Z)V

    .line 201
    .line 202
    .line 203
    :cond_b
    :goto_a
    iget-object p1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 204
    .line 205
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 206
    .line 207
    const v0, 0x7f0d0092

    .line 208
    .line 209
    .line 210
    invoke-interface {p1, v0, v1, v2, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    return-void
.end method

.method public final X()Lcom/auris/audioplayer/processing/Pipeline2;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/v11;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public final x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, Lׅ/p41;->Н:Lׅ/t01;

    .line 11
    .line 12
    iget v1, v1, Lׅ/t01;->B:I

    .line 13
    .line 14
    if-eq p1, v1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object p1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 18
    .line 19
    iget-object v1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/auris/audioplayer/player/В;->В(Lcom/auris/audioplayer/processing/Pipeline2;Lׅ/c21;)Lׅ/s01;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lׅ/v11;->X:Lׅ/s01;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lׅ/s01;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    iput-object v1, p0, Lׅ/v11;->X:Lׅ/s01;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v0, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 42
    .line 43
    iget v0, v0, Lׅ/t01;->B:I

    .line 44
    .line 45
    const v2, 0x7f0d04f1

    .line 46
    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-interface {p1, v2, v0, v3, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lׅ/v11;->Х()Lׅ/u21;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    sget-object v0, Lׅ/c40;->С:Lׅ/ti0;

    .line 59
    .line 60
    iget v0, v0, Lׅ/qg0;->А:I

    .line 61
    .line 62
    const v1, 0x7f0d00bf

    .line 63
    .line 64
    .line 65
    if-ne v0, v1, :cond_2

    .line 66
    .line 67
    iget-object p1, p1, Lׅ/u21;->A:Lcom/auris/widget/MsgBus;

    .line 68
    .line 69
    const v0, 0x7f0d00f9

    .line 70
    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-interface {p1, v0, v3, v3, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    :goto_0
    return-void
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->d:Lׅ/w11;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/w11;->H:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    const/4 v3, 0x1

    .line 11
    :try_start_0
    iput-boolean v3, v0, Lׅ/w11;->Р:Z

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/w11;->P:Lcom/auris/audioplayer/processing/Pipeline2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit v2

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    new-instance v1, Ljava/lang/Thread;

    .line 21
    .line 22
    new-instance v2, Lׅ/u70;

    .line 23
    .line 24
    const/16 v3, 0x14

    .line 25
    .line 26
    invoke-direct {v2, v3, v0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "pipeline-exit-kick"

    .line 30
    .line 31
    invoke-direct {v1, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v0, p0, Lׅ/v11;->y:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lׅ/v11;->А:Lׅ/yf0;

    .line 43
    .line 44
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lׅ/z01;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v1, v0, Lׅ/z01;->B:Lׅ/dh;

    .line 53
    .line 54
    invoke-interface {v1}, Lׅ/dh;->destroy()V

    .line 55
    .line 56
    .line 57
    iget-object v0, v0, Lׅ/z01;->Х:Lׅ/i7;

    .line 58
    .line 59
    invoke-virtual {v0}, Lׅ/i7;->В()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lׅ/v11;->y()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    iget-object v0, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 69
    .line 70
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 71
    .line 72
    invoke-static {v0}, Lׅ/kz;->А(Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-virtual {p0, v0}, Lׅ/v11;->A(Z)V

    .line 77
    .line 78
    .line 79
    :cond_1
    return-void

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    monitor-exit v2

    .line 82
    throw v0
.end method

.method public final В(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lׅ/b40;->Р:Lׅ/av1;

    .line 8
    .line 9
    iget p1, p1, Lׅ/qg0;->А:I

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->l(I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lׅ/b40;->с:Lׅ/av1;

    .line 15
    .line 16
    iget p1, p1, Lׅ/qg0;->А:I

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->s(I)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lׅ/b40;->С:Lׅ/av1;

    .line 22
    .line 23
    iget p1, p1, Lׅ/qg0;->А:I

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->u(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    sget-object p1, Lׅ/b40;->р:Lׅ/av1;

    .line 29
    .line 30
    iget p1, p1, Lׅ/qg0;->А:I

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->q(I)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lׅ/b40;->p:Lׅ/av1;

    .line 36
    .line 37
    iget v1, p1, Lׅ/qg0;->А:I

    .line 38
    .line 39
    sget-object p1, Lׅ/b40;->О:Lׅ/av1;

    .line 40
    .line 41
    iget v2, p1, Lׅ/qg0;->А:I

    .line 42
    .line 43
    sget-object p1, Lׅ/b40;->O:Lׅ/av1;

    .line 44
    .line 45
    iget v3, p1, Lׅ/qg0;->А:I

    .line 46
    .line 47
    sget-object p1, Lׅ/b40;->P:Lׅ/av1;

    .line 48
    .line 49
    iget v4, p1, Lׅ/qg0;->А:I

    .line 50
    .line 51
    sget-object p1, Lׅ/b40;->о:Lׅ/av1;

    .line 52
    .line 53
    iget v5, p1, Lׅ/qg0;->А:I

    .line 54
    .line 55
    invoke-virtual/range {v0 .. v5}, Lcom/auris/audioplayer/processing/Pipeline2;->n(IIIII)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lׅ/b40;->o:Lׅ/xu1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 61
    .line 62
    sget-object v1, Lׅ/b40;->C:Lׅ/xu1;

    .line 63
    .line 64
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 65
    .line 66
    invoke-virtual {v0, p1, v1}, Lcom/auris/audioplayer/processing/Pipeline2;->r(ZZ)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final К(Lׅ/p41;)Lׅ/q41;
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    return-object v3

    .line 11
    :cond_0
    iget-object v4, v1, Lׅ/v11;->у:Lׅ/p41;

    .line 12
    .line 13
    iput-object v0, v1, Lׅ/v11;->у:Lׅ/p41;

    .line 14
    .line 15
    iget v5, v1, Lׅ/v11;->К:I

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/auris/audioplayer/processing/Pipeline2;->K()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    iput v6, v1, Lׅ/v11;->К:I

    .line 22
    .line 23
    iget-wide v7, v0, Lׅ/p41;->В:J

    .line 24
    .line 25
    iget-boolean v9, v0, Lׅ/p41;->H:Z

    .line 26
    .line 27
    const/4 v11, 0x3

    .line 28
    const-wide/16 v16, 0x0

    .line 29
    .line 30
    if-eqz v9, :cond_c

    .line 31
    .line 32
    if-eqz v4, :cond_4

    .line 33
    .line 34
    iget-object v9, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 35
    .line 36
    iget v14, v9, Lׅ/t01;->B:I

    .line 37
    .line 38
    iget-object v15, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 39
    .line 40
    iget v3, v15, Lׅ/t01;->B:I

    .line 41
    .line 42
    if-ne v14, v3, :cond_4

    .line 43
    .line 44
    iget-object v3, v9, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 45
    .line 46
    iget-object v9, v15, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 47
    .line 48
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_4

    .line 53
    .line 54
    iget-object v3, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 55
    .line 56
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 57
    .line 58
    iget-object v9, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 59
    .line 60
    iget-object v9, v9, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 61
    .line 62
    iget-boolean v14, v3, Lׅ/c21;->P:Z

    .line 63
    .line 64
    if-nez v14, :cond_1

    .line 65
    .line 66
    goto/16 :goto_1

    .line 67
    .line 68
    :cond_1
    iget-object v14, v3, Lׅ/c21;->H:Lׅ/g21;

    .line 69
    .line 70
    iget-object v15, v9, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 71
    .line 72
    iget v12, v3, Lׅ/c21;->р:I

    .line 73
    .line 74
    iget-object v10, v3, Lׅ/c21;->О:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v13, v14, Lׅ/g21;->А:Lׅ/x8;

    .line 77
    .line 78
    move-wide/from16 v20, v7

    .line 79
    .line 80
    iget-boolean v7, v14, Lׅ/g21;->х:Z

    .line 81
    .line 82
    if-eqz v7, :cond_3

    .line 83
    .line 84
    if-ne v12, v11, :cond_3

    .line 85
    .line 86
    const-string v7, "com.auris.audioplayer/output.usbx"

    .line 87
    .line 88
    invoke-static {v15, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-nez v7, :cond_3

    .line 93
    .line 94
    iget-object v7, v14, Lׅ/g21;->A:Ljava/lang/String;

    .line 95
    .line 96
    if-nez v7, :cond_3

    .line 97
    .line 98
    iget-object v7, v14, Lׅ/g21;->B:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 99
    .line 100
    invoke-static {v7, v10}, Lׅ/u12;->B(Lcom/auris/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_2

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    const-string v7, "PSRouterUsbExclusiveLock"

    .line 108
    .line 109
    new-instance v8, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v10, "onOutputPluginChanged USB no longer exclusive uniqName="

    .line 112
    .line 113
    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v10, " - re-evaluating route"

    .line 120
    .line 121
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    invoke-static {v7, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    const/4 v7, 0x1

    .line 132
    invoke-virtual {v13, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v13, v7}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 136
    .line 137
    .line 138
    :cond_3
    :goto_0
    iget v7, v9, Lcom/auris/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 139
    .line 140
    const/high16 v8, 0x10000000

    .line 141
    .line 142
    and-int/2addr v7, v8

    .line 143
    if-nez v7, :cond_5

    .line 144
    .line 145
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 146
    .line 147
    const/16 v8, 0x17

    .line 148
    .line 149
    if-lt v7, v8, :cond_5

    .line 150
    .line 151
    iget v7, v3, Lׅ/c21;->р:I

    .line 152
    .line 153
    if-ne v7, v11, :cond_5

    .line 154
    .line 155
    iget-object v3, v3, Lׅ/c21;->Р:Lׅ/vb1;

    .line 156
    .line 157
    iget-object v7, v3, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v7, Lׅ/q01;

    .line 160
    .line 161
    if-eqz v7, :cond_5

    .line 162
    .line 163
    iget-object v7, v3, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v7, Lcom/auris/audioplayer/player/PlayerService;

    .line 166
    .line 167
    const v8, 0x7f0d0034

    .line 168
    .line 169
    .line 170
    invoke-static {v7, v8}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 171
    .line 172
    .line 173
    move-result-object v22

    .line 174
    iget-object v7, v3, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 175
    .line 176
    move-object/from16 v27, v7

    .line 177
    .line 178
    check-cast v27, Lׅ/q01;

    .line 179
    .line 180
    const v24, 0x7f0d03d8

    .line 181
    .line 182
    .line 183
    const/16 v25, 0x3

    .line 184
    .line 185
    const/16 v26, 0x0

    .line 186
    .line 187
    move-object/from16 v23, v3

    .line 188
    .line 189
    invoke-interface/range {v22 .. v27}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_4
    :goto_1
    move-wide/from16 v20, v7

    .line 194
    .line 195
    :cond_5
    :goto_2
    iget-object v3, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 196
    .line 197
    iget v7, v3, Lׅ/t01;->B:I

    .line 198
    .line 199
    const/4 v8, 0x2

    .line 200
    if-ne v7, v8, :cond_7

    .line 201
    .line 202
    iget-wide v7, v3, Lׅ/t01;->K:J

    .line 203
    .line 204
    const-wide/16 v9, 0x90

    .line 205
    .line 206
    and-long/2addr v7, v9

    .line 207
    cmp-long v9, v7, v16

    .line 208
    .line 209
    if-nez v9, :cond_6

    .line 210
    .line 211
    iget v3, v3, Lׅ/t01;->y:I

    .line 212
    .line 213
    const/16 v19, 0x1

    .line 214
    .line 215
    and-int/lit8 v3, v3, 0x1

    .line 216
    .line 217
    if-eqz v3, :cond_7

    .line 218
    .line 219
    :cond_6
    const/4 v3, 0x1

    .line 220
    goto :goto_3

    .line 221
    :cond_7
    const/4 v3, 0x0

    .line 222
    :goto_3
    iget-object v7, v1, Lׅ/v11;->А:Lׅ/yf0;

    .line 223
    .line 224
    if-eqz v3, :cond_8

    .line 225
    .line 226
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    .line 228
    .line 229
    sget-object v3, Lׅ/b40;->H:Lׅ/xu1;

    .line 230
    .line 231
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 232
    .line 233
    if-eqz v3, :cond_8

    .line 234
    .line 235
    sget-object v3, Lׅ/b40;->Н:Lׅ/xu1;

    .line 236
    .line 237
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 238
    .line 239
    if-eqz v3, :cond_8

    .line 240
    .line 241
    const/4 v3, 0x1

    .line 242
    goto :goto_4

    .line 243
    :cond_8
    const/4 v3, 0x0

    .line 244
    :goto_4
    iget-object v7, v7, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v7, Lׅ/z01;

    .line 247
    .line 248
    iput-boolean v3, v7, Lׅ/z01;->X:Z

    .line 249
    .line 250
    if-nez v3, :cond_9

    .line 251
    .line 252
    invoke-virtual {v7}, Lׅ/z01;->А()V

    .line 253
    .line 254
    .line 255
    goto :goto_6

    .line 256
    :cond_9
    iget-object v3, v7, Lׅ/z01;->B:Lׅ/dh;

    .line 257
    .line 258
    invoke-interface {v3}, Lׅ/dh;->B()Z

    .line 259
    .line 260
    .line 261
    move-result v8

    .line 262
    if-nez v8, :cond_b

    .line 263
    .line 264
    invoke-interface {v3}, Lׅ/dh;->В()Z

    .line 265
    .line 266
    .line 267
    move-result v8

    .line 268
    if-eqz v8, :cond_a

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_a
    invoke-interface {v3}, Lׅ/dh;->A()Z

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    if-nez v7, :cond_d

    .line 276
    .line 277
    invoke-interface {v3}, Lׅ/dh;->х()Z

    .line 278
    .line 279
    .line 280
    goto :goto_6

    .line 281
    :cond_b
    :goto_5
    invoke-virtual {v7}, Lׅ/z01;->А()V

    .line 282
    .line 283
    .line 284
    goto :goto_6

    .line 285
    :cond_c
    move-wide/from16 v20, v7

    .line 286
    .line 287
    :cond_d
    :goto_6
    const-wide/16 v7, 0x1

    .line 288
    .line 289
    if-ne v5, v6, :cond_10

    .line 290
    .line 291
    iget-wide v9, v0, Lׅ/p41;->В:J

    .line 292
    .line 293
    and-long/2addr v9, v7

    .line 294
    cmp-long v3, v9, v16

    .line 295
    .line 296
    if-eqz v3, :cond_e

    .line 297
    .line 298
    if-eqz v4, :cond_10

    .line 299
    .line 300
    iget-wide v9, v4, Lׅ/p41;->В:J

    .line 301
    .line 302
    cmp-long v3, v20, v9

    .line 303
    .line 304
    if-nez v3, :cond_10

    .line 305
    .line 306
    iget-object v3, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 307
    .line 308
    iget-object v3, v3, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 309
    .line 310
    iget-object v9, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 311
    .line 312
    iget-object v9, v9, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 313
    .line 314
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v3

    .line 318
    if-eqz v3, :cond_10

    .line 319
    .line 320
    iget-object v3, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 321
    .line 322
    iget v9, v3, Lׅ/t01;->B:I

    .line 323
    .line 324
    iget-object v10, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 325
    .line 326
    iget v12, v10, Lׅ/t01;->B:I

    .line 327
    .line 328
    if-ne v9, v12, :cond_10

    .line 329
    .line 330
    iget-object v3, v3, Lׅ/t01;->А:Ljava/lang/String;

    .line 331
    .line 332
    iget-object v9, v10, Lׅ/t01;->А:Ljava/lang/String;

    .line 333
    .line 334
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    if-eqz v3, :cond_10

    .line 339
    .line 340
    iget-object v3, v0, Lׅ/p41;->Р:Lׅ/g92;

    .line 341
    .line 342
    iget-object v9, v4, Lׅ/p41;->Р:Lׅ/g92;

    .line 343
    .line 344
    if-ne v3, v9, :cond_10

    .line 345
    .line 346
    iget-boolean v3, v3, Lׅ/g92;->y:Z

    .line 347
    .line 348
    if-eqz v3, :cond_e

    .line 349
    .line 350
    iget v3, v0, Lׅ/p41;->P:I

    .line 351
    .line 352
    iget v9, v4, Lׅ/p41;->P:I

    .line 353
    .line 354
    if-eq v3, v9, :cond_e

    .line 355
    .line 356
    goto :goto_9

    .line 357
    :cond_e
    iget-boolean v3, v0, Lׅ/p41;->H:Z

    .line 358
    .line 359
    if-eqz v3, :cond_24

    .line 360
    .line 361
    iget-object v3, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 362
    .line 363
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 364
    .line 365
    iget-object v5, v3, Lׅ/wv;->х:Ljava/lang/Object;

    .line 366
    .line 367
    monitor-enter v5

    .line 368
    :try_start_0
    iget-object v6, v3, Lׅ/wv;->о:Lׅ/e92;

    .line 369
    .line 370
    invoke-interface {v6}, Lׅ/e92;->B()Z

    .line 371
    .line 372
    .line 373
    move-result v6

    .line 374
    if-eqz v6, :cond_f

    .line 375
    .line 376
    invoke-virtual {v3}, Lׅ/wv;->у()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 377
    .line 378
    .line 379
    goto :goto_7

    .line 380
    :catchall_0
    move-exception v0

    .line 381
    goto :goto_8

    .line 382
    :cond_f
    :goto_7
    monitor-exit v5

    .line 383
    goto/16 :goto_16

    .line 384
    .line 385
    :goto_8
    monitor-exit v5

    .line 386
    throw v0

    .line 387
    :cond_10
    :goto_9
    const-wide/16 v9, 0x4000

    .line 388
    .line 389
    and-long v9, v20, v9

    .line 390
    .line 391
    cmp-long v3, v9, v16

    .line 392
    .line 393
    if-eqz v3, :cond_11

    .line 394
    .line 395
    const/4 v3, 0x1

    .line 396
    goto :goto_a

    .line 397
    :cond_11
    const/4 v3, 0x0

    .line 398
    :goto_a
    iget-object v9, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 399
    .line 400
    iget-object v9, v9, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 401
    .line 402
    invoke-virtual {v9, v6, v3}, Lׅ/p11;->А(IZ)V

    .line 403
    .line 404
    .line 405
    const-wide/16 v9, 0x800

    .line 406
    .line 407
    and-long v9, v20, v9

    .line 408
    .line 409
    cmp-long v3, v9, v16

    .line 410
    .line 411
    if-eqz v3, :cond_12

    .line 412
    .line 413
    const/4 v3, 0x1

    .line 414
    goto :goto_b

    .line 415
    :cond_12
    const/4 v3, 0x0

    .line 416
    :goto_b
    sget-object v9, Lׅ/b40;->e:Lׅ/av1;

    .line 417
    .line 418
    iget v9, v9, Lׅ/qg0;->А:I

    .line 419
    .line 420
    if-eqz v9, :cond_13

    .line 421
    .line 422
    const/4 v9, 0x1

    .line 423
    goto :goto_c

    .line 424
    :cond_13
    const/4 v9, 0x0

    .line 425
    :goto_c
    iget-wide v12, v0, Lׅ/p41;->р:J

    .line 426
    .line 427
    const-wide/high16 v14, 0x2000000000000000L

    .line 428
    .line 429
    and-long/2addr v12, v14

    .line 430
    cmp-long v10, v12, v16

    .line 431
    .line 432
    if-eqz v10, :cond_15

    .line 433
    .line 434
    const-wide/16 v12, 0x8

    .line 435
    .line 436
    and-long v12, v20, v12

    .line 437
    .line 438
    cmp-long v10, v12, v16

    .line 439
    .line 440
    if-eqz v10, :cond_14

    .line 441
    .line 442
    goto :goto_d

    .line 443
    :cond_14
    const/4 v10, 0x0

    .line 444
    goto :goto_e

    .line 445
    :cond_15
    :goto_d
    const/4 v10, 0x1

    .line 446
    :goto_e
    iget-object v12, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 447
    .line 448
    iget-object v12, v12, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 449
    .line 450
    iget-boolean v13, v12, Lׅ/f11;->К:Z

    .line 451
    .line 452
    if-eq v13, v10, :cond_16

    .line 453
    .line 454
    iput-boolean v10, v12, Lׅ/f11;->К:Z

    .line 455
    .line 456
    iget-object v10, v12, Lׅ/f11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 457
    .line 458
    invoke-virtual {v10}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 459
    .line 460
    .line 461
    move-result v10

    .line 462
    const/4 v13, 0x1

    .line 463
    if-ne v10, v13, :cond_16

    .line 464
    .line 465
    invoke-virtual {v12}, Lׅ/f11;->X()V

    .line 466
    .line 467
    .line 468
    :cond_16
    iget-object v10, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 469
    .line 470
    iget-object v10, v10, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 471
    .line 472
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    .line 474
    .line 475
    const-wide/32 v12, 0x100000

    .line 476
    .line 477
    .line 478
    and-long v12, v20, v12

    .line 479
    .line 480
    cmp-long v14, v12, v16

    .line 481
    .line 482
    if-eqz v14, :cond_17

    .line 483
    .line 484
    const/4 v12, 0x1

    .line 485
    goto :goto_f

    .line 486
    :cond_17
    const/4 v12, 0x0

    .line 487
    :goto_f
    iput-boolean v12, v10, Lׅ/c11;->х:Z

    .line 488
    .line 489
    const-wide/16 v12, 0x2000

    .line 490
    .line 491
    and-long v12, v20, v12

    .line 492
    .line 493
    cmp-long v14, v12, v16

    .line 494
    .line 495
    if-eqz v14, :cond_18

    .line 496
    .line 497
    const/4 v12, 0x1

    .line 498
    goto :goto_10

    .line 499
    :cond_18
    const/4 v12, 0x0

    .line 500
    :goto_10
    iput-boolean v12, v10, Lׅ/c11;->Х:Z

    .line 501
    .line 502
    if-nez v3, :cond_1a

    .line 503
    .line 504
    iget-object v3, v0, Lׅ/p41;->Р:Lׅ/g92;

    .line 505
    .line 506
    iget-boolean v3, v3, Lׅ/g92;->Р:Z

    .line 507
    .line 508
    if-nez v3, :cond_1a

    .line 509
    .line 510
    if-eqz v9, :cond_19

    .line 511
    .line 512
    goto :goto_11

    .line 513
    :cond_19
    const/4 v3, 0x0

    .line 514
    goto :goto_12

    .line 515
    :cond_1a
    :goto_11
    const/4 v3, 0x1

    .line 516
    :goto_12
    iget-object v9, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 517
    .line 518
    iget-object v9, v9, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 519
    .line 520
    iget-object v10, v2, Lcom/auris/audioplayer/processing/Pipeline2;->x:Lׅ/u21;

    .line 521
    .line 522
    invoke-virtual {v9, v10, v0, v3, v6}, Lׅ/wv;->В(Lׅ/u21;Lׅ/p41;ZI)V

    .line 523
    .line 524
    .line 525
    iget-object v9, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 526
    .line 527
    iget-object v9, v9, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 528
    .line 529
    iget-object v10, v0, Lׅ/p41;->Р:Lׅ/g92;

    .line 530
    .line 531
    sget-object v12, Lׅ/g92;->о:Lׅ/g92;

    .line 532
    .line 533
    if-ne v10, v12, :cond_1b

    .line 534
    .line 535
    const/4 v10, 0x1

    .line 536
    goto :goto_13

    .line 537
    :cond_1b
    const/4 v10, 0x0

    .line 538
    :goto_13
    iget-object v12, v9, Lׅ/p11;->X:Lׅ/ft0;

    .line 539
    .line 540
    if-nez v12, :cond_1c

    .line 541
    .line 542
    goto :goto_15

    .line 543
    :cond_1c
    iget-object v13, v12, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 544
    .line 545
    check-cast v13, Lׅ/zs0;

    .line 546
    .line 547
    iget-object v14, v13, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

    .line 548
    .line 549
    iget-object v15, v9, Lׅ/p11;->y:Lׅ/r11;

    .line 550
    .line 551
    if-eqz v3, :cond_1f

    .line 552
    .line 553
    if-eqz v15, :cond_1d

    .line 554
    .line 555
    const/4 v3, 0x0

    .line 556
    iput-object v3, v15, Lׅ/r11;->B:Ljava/lang/Object;

    .line 557
    .line 558
    if-eqz v14, :cond_1d

    .line 559
    .line 560
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 561
    .line 562
    .line 563
    new-instance v3, Landroid/media/AudioAttributes$Builder;

    .line 564
    .line 565
    invoke-direct {v3}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v3, v11}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 569
    .line 570
    .line 571
    iget-object v11, v13, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

    .line 572
    .line 573
    invoke-virtual {v3}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 574
    .line 575
    .line 576
    move-result-object v3

    .line 577
    invoke-virtual {v11, v3}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 578
    .line 579
    .line 580
    const/4 v3, 0x0

    .line 581
    invoke-virtual {v12, v3}, Lׅ/ft0;->z(Z)V

    .line 582
    .line 583
    .line 584
    const/4 v13, 0x1

    .line 585
    invoke-virtual {v12, v13}, Lׅ/ft0;->z(Z)V

    .line 586
    .line 587
    .line 588
    :cond_1d
    iget-object v3, v9, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 589
    .line 590
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 591
    .line 592
    invoke-virtual {v3}, Lׅ/wv;->х()I

    .line 593
    .line 594
    .line 595
    move-result v11

    .line 596
    invoke-virtual {v3}, Lׅ/wv;->A()F

    .line 597
    .line 598
    .line 599
    move-result v12

    .line 600
    int-to-float v13, v11

    .line 601
    mul-float v12, v12, v13

    .line 602
    .line 603
    const/high16 v13, 0x3f000000    # 0.5f

    .line 604
    .line 605
    add-float/2addr v12, v13

    .line 606
    float-to-int v12, v12

    .line 607
    new-instance v13, Lׅ/r11;

    .line 608
    .line 609
    if-eqz v10, :cond_1e

    .line 610
    .line 611
    const/4 v10, 0x0

    .line 612
    goto :goto_14

    .line 613
    :cond_1e
    const/4 v10, 0x2

    .line 614
    :goto_14
    invoke-direct {v13, v10, v11, v12}, Lׅ/r11;-><init>(III)V

    .line 615
    .line 616
    .line 617
    iput-object v3, v13, Lׅ/r11;->B:Ljava/lang/Object;

    .line 618
    .line 619
    iput-object v13, v9, Lׅ/p11;->y:Lׅ/r11;

    .line 620
    .line 621
    if-eqz v14, :cond_22

    .line 622
    .line 623
    invoke-virtual {v14, v13}, Landroid/media/session/MediaSession;->setPlaybackToRemote(Landroid/media/VolumeProvider;)V

    .line 624
    .line 625
    .line 626
    goto :goto_15

    .line 627
    :cond_1f
    if-eqz v14, :cond_20

    .line 628
    .line 629
    new-instance v3, Landroid/media/AudioAttributes$Builder;

    .line 630
    .line 631
    invoke-direct {v3}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v3, v11}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    invoke-virtual {v3}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 639
    .line 640
    .line 641
    move-result-object v3

    .line 642
    invoke-virtual {v14, v3}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 643
    .line 644
    .line 645
    :cond_20
    iget-object v3, v9, Lׅ/p11;->y:Lׅ/r11;

    .line 646
    .line 647
    const/4 v10, 0x0

    .line 648
    if-eqz v3, :cond_21

    .line 649
    .line 650
    iput-object v10, v3, Lׅ/r11;->B:Ljava/lang/Object;

    .line 651
    .line 652
    :cond_21
    iput-object v10, v9, Lׅ/p11;->y:Lׅ/r11;

    .line 653
    .line 654
    :cond_22
    :goto_15
    if-eq v5, v6, :cond_23

    .line 655
    .line 656
    iget-object v3, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 657
    .line 658
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 659
    .line 660
    invoke-static {v3}, Lׅ/kz;->А(Landroid/content/Context;)V

    .line 661
    .line 662
    .line 663
    if-lez v6, :cond_23

    .line 664
    .line 665
    iget-object v3, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 666
    .line 667
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 668
    .line 669
    invoke-static {v3, v6}, Lׅ/kz;->В(Landroid/content/Context;I)V

    .line 670
    .line 671
    .line 672
    :cond_23
    const/4 v13, 0x1

    .line 673
    invoke-virtual {v1, v13}, Lׅ/v11;->В(Z)V

    .line 674
    .line 675
    .line 676
    sget-object v3, Lׅ/b40;->c:Lׅ/av1;

    .line 677
    .line 678
    iget v3, v3, Lׅ/qg0;->А:I

    .line 679
    .line 680
    iget-object v5, v1, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 681
    .line 682
    if-eqz v5, :cond_24

    .line 683
    .line 684
    const/16 v6, 0x9

    .line 685
    .line 686
    invoke-virtual {v5, v6, v3}, Lcom/auris/audioplayer/processing/Pipeline2;->v(II)V

    .line 687
    .line 688
    .line 689
    :cond_24
    :goto_16
    iget-object v3, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 690
    .line 691
    iget-object v5, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 692
    .line 693
    invoke-virtual {v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 694
    .line 695
    .line 696
    move-result v3

    .line 697
    const/4 v13, 0x1

    .line 698
    if-ne v3, v13, :cond_25

    .line 699
    .line 700
    const/4 v3, 0x1

    .line 701
    goto :goto_17

    .line 702
    :cond_25
    const/4 v3, 0x0

    .line 703
    :goto_17
    iget-boolean v6, v5, Lׅ/o21;->Н:Z

    .line 704
    .line 705
    if-nez v6, :cond_26

    .line 706
    .line 707
    iget v6, v0, Lׅ/p41;->B:I

    .line 708
    .line 709
    const/16 v18, 0x2

    .line 710
    .line 711
    and-int/lit8 v6, v6, 0x2

    .line 712
    .line 713
    if-eqz v6, :cond_27

    .line 714
    .line 715
    :cond_26
    :goto_18
    move-wide/from16 v20, v7

    .line 716
    .line 717
    goto/16 :goto_1b

    .line 718
    .line 719
    :cond_27
    iget-wide v9, v0, Lׅ/p41;->р:J

    .line 720
    .line 721
    const-wide/high16 v11, 0x200000000000000L

    .line 722
    .line 723
    and-long/2addr v9, v11

    .line 724
    cmp-long v6, v9, v16

    .line 725
    .line 726
    if-eqz v6, :cond_33

    .line 727
    .line 728
    iget-object v6, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 729
    .line 730
    invoke-virtual {v6}, Lׅ/t01;->В()Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v9

    .line 734
    iget-object v10, v6, Lׅ/t01;->x:Ljava/lang/String;

    .line 735
    .line 736
    iget-object v11, v6, Lׅ/t01;->X:Ljava/lang/String;

    .line 737
    .line 738
    iget-object v12, v6, Lׅ/t01;->А:Ljava/lang/String;

    .line 739
    .line 740
    iget v13, v6, Lׅ/t01;->B:I

    .line 741
    .line 742
    iget-object v14, v6, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 743
    .line 744
    invoke-static {v9}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 745
    .line 746
    .line 747
    move-result-object v9

    .line 748
    iget-object v9, v9, Lׅ/j30;->l:Lׅ/qi0;

    .line 749
    .line 750
    iget-boolean v9, v9, Lׅ/ih;->А:Z

    .line 751
    .line 752
    if-nez v9, :cond_28

    .line 753
    .line 754
    iget-boolean v3, v5, Lׅ/o21;->A:Z

    .line 755
    .line 756
    if-eqz v3, :cond_26

    .line 757
    .line 758
    invoke-virtual {v5}, Lׅ/o21;->А()V

    .line 759
    .line 760
    .line 761
    invoke-virtual {v5}, Lׅ/o21;->В()V

    .line 762
    .line 763
    .line 764
    const/4 v3, 0x0

    .line 765
    iput-boolean v3, v5, Lׅ/o21;->К:Z

    .line 766
    .line 767
    iput-boolean v3, v5, Lׅ/o21;->K:Z

    .line 768
    .line 769
    goto :goto_18

    .line 770
    :cond_28
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 771
    .line 772
    const/16 v15, 0x17

    .line 773
    .line 774
    move-wide/from16 v20, v7

    .line 775
    .line 776
    if-lt v9, v15, :cond_29

    .line 777
    .line 778
    iget-wide v7, v0, Lׅ/p41;->В:J

    .line 779
    .line 780
    and-long v7, v7, v20

    .line 781
    .line 782
    cmp-long v15, v7, v16

    .line 783
    .line 784
    if-eqz v15, :cond_29

    .line 785
    .line 786
    iget-boolean v7, v6, Lׅ/t01;->х:Z

    .line 787
    .line 788
    if-nez v7, :cond_29

    .line 789
    .line 790
    const/4 v7, 0x1

    .line 791
    goto :goto_19

    .line 792
    :cond_29
    const/4 v7, 0x0

    .line 793
    :goto_19
    iget-boolean v8, v5, Lׅ/o21;->A:Z

    .line 794
    .line 795
    if-eqz v8, :cond_2a

    .line 796
    .line 797
    iget-object v8, v5, Lׅ/o21;->х:Ljava/lang/String;

    .line 798
    .line 799
    iget-object v15, v14, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 800
    .line 801
    invoke-static {v8, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 802
    .line 803
    .line 804
    move-result v8

    .line 805
    if-eqz v8, :cond_2a

    .line 806
    .line 807
    iget v8, v5, Lׅ/o21;->Х:I

    .line 808
    .line 809
    if-ne v8, v13, :cond_2a

    .line 810
    .line 811
    iget-object v8, v5, Lׅ/o21;->X:Ljava/lang/String;

    .line 812
    .line 813
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 814
    .line 815
    .line 816
    move-result v8

    .line 817
    if-eqz v8, :cond_2a

    .line 818
    .line 819
    iget-object v8, v5, Lׅ/o21;->x:Ljava/lang/String;

    .line 820
    .line 821
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 822
    .line 823
    .line 824
    move-result v8

    .line 825
    if-eqz v8, :cond_2a

    .line 826
    .line 827
    iget-object v8, v5, Lׅ/o21;->y:Ljava/lang/String;

    .line 828
    .line 829
    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 830
    .line 831
    .line 832
    move-result v8

    .line 833
    if-eqz v8, :cond_2a

    .line 834
    .line 835
    iget-boolean v8, v5, Lׅ/o21;->у:Z

    .line 836
    .line 837
    if-eq v8, v7, :cond_2b

    .line 838
    .line 839
    :cond_2a
    invoke-virtual {v5}, Lׅ/o21;->А()V

    .line 840
    .line 841
    .line 842
    const/4 v8, 0x1

    .line 843
    iput-boolean v8, v5, Lׅ/o21;->A:Z

    .line 844
    .line 845
    iget-object v8, v14, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 846
    .line 847
    iput-object v8, v5, Lׅ/o21;->х:Ljava/lang/String;

    .line 848
    .line 849
    iput v13, v5, Lׅ/o21;->Х:I

    .line 850
    .line 851
    iput-object v12, v5, Lׅ/o21;->X:Ljava/lang/String;

    .line 852
    .line 853
    iput-object v11, v5, Lׅ/o21;->x:Ljava/lang/String;

    .line 854
    .line 855
    iput-object v10, v5, Lׅ/o21;->y:Ljava/lang/String;

    .line 856
    .line 857
    const/4 v8, 0x0

    .line 858
    iput-boolean v8, v5, Lׅ/o21;->K:Z

    .line 859
    .line 860
    :cond_2b
    iget-wide v10, v6, Lׅ/t01;->K:J

    .line 861
    .line 862
    const-wide v12, 0x100000000L

    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    and-long/2addr v10, v12

    .line 868
    cmp-long v6, v10, v16

    .line 869
    .line 870
    if-eqz v6, :cond_2c

    .line 871
    .line 872
    const/4 v6, 0x1

    .line 873
    goto :goto_1a

    .line 874
    :cond_2c
    const/4 v6, 0x0

    .line 875
    :goto_1a
    iput-boolean v6, v5, Lׅ/o21;->К:Z

    .line 876
    .line 877
    iput-boolean v7, v5, Lׅ/o21;->у:Z

    .line 878
    .line 879
    if-nez v7, :cond_2d

    .line 880
    .line 881
    invoke-virtual {v5}, Lׅ/o21;->А()V

    .line 882
    .line 883
    .line 884
    goto :goto_1b

    .line 885
    :cond_2d
    iget-boolean v6, v5, Lׅ/o21;->K:Z

    .line 886
    .line 887
    if-eqz v6, :cond_2e

    .line 888
    .line 889
    goto :goto_1b

    .line 890
    :cond_2e
    const/16 v15, 0x17

    .line 891
    .line 892
    if-ge v9, v15, :cond_2f

    .line 893
    .line 894
    goto :goto_1b

    .line 895
    :cond_2f
    invoke-virtual {v5}, Lׅ/o21;->B()Lׅ/n21;

    .line 896
    .line 897
    .line 898
    move-result-object v5

    .line 899
    if-nez v5, :cond_30

    .line 900
    .line 901
    goto :goto_1b

    .line 902
    :cond_30
    if-eqz v3, :cond_32

    .line 903
    .line 904
    iget-boolean v3, v5, Lׅ/n21;->х:Z

    .line 905
    .line 906
    if-eqz v3, :cond_31

    .line 907
    .line 908
    goto :goto_1b

    .line 909
    :cond_31
    const/4 v13, 0x1

    .line 910
    iput-boolean v13, v5, Lׅ/n21;->х:Z

    .line 911
    .line 912
    invoke-virtual {v5}, Lׅ/n21;->B()V

    .line 913
    .line 914
    .line 915
    goto :goto_1b

    .line 916
    :cond_32
    invoke-virtual {v5}, Lׅ/n21;->Х()V

    .line 917
    .line 918
    .line 919
    goto :goto_1b

    .line 920
    :cond_33
    move-wide/from16 v20, v7

    .line 921
    .line 922
    iget-boolean v3, v5, Lׅ/o21;->A:Z

    .line 923
    .line 924
    if-eqz v3, :cond_34

    .line 925
    .line 926
    invoke-virtual {v5}, Lׅ/o21;->А()V

    .line 927
    .line 928
    .line 929
    invoke-virtual {v5}, Lׅ/o21;->В()V

    .line 930
    .line 931
    .line 932
    const/4 v3, 0x0

    .line 933
    iput-boolean v3, v5, Lׅ/o21;->К:Z

    .line 934
    .line 935
    iput-boolean v3, v5, Lׅ/o21;->K:Z

    .line 936
    .line 937
    :cond_34
    :goto_1b
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 938
    .line 939
    const/16 v5, 0x1c

    .line 940
    .line 941
    if-lt v3, v5, :cond_41

    .line 942
    .line 943
    iget-wide v6, v0, Lׅ/p41;->В:J

    .line 944
    .line 945
    and-long v8, v6, v20

    .line 946
    .line 947
    cmp-long v10, v8, v16

    .line 948
    .line 949
    if-eqz v10, :cond_41

    .line 950
    .line 951
    iget-object v8, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 952
    .line 953
    iget v9, v8, Lׅ/t01;->B:I

    .line 954
    .line 955
    const/4 v10, 0x2

    .line 956
    if-ne v9, v10, :cond_41

    .line 957
    .line 958
    const-wide/32 v11, 0x1000000

    .line 959
    .line 960
    .line 961
    and-long/2addr v6, v11

    .line 962
    cmp-long v13, v6, v16

    .line 963
    .line 964
    if-eqz v13, :cond_41

    .line 965
    .line 966
    iget v6, v0, Lׅ/p41;->B:I

    .line 967
    .line 968
    and-int/2addr v6, v10

    .line 969
    if-eqz v6, :cond_35

    .line 970
    .line 971
    goto/16 :goto_20

    .line 972
    .line 973
    :cond_35
    if-eqz v4, :cond_38

    .line 974
    .line 975
    iget-object v6, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 976
    .line 977
    iget v7, v6, Lׅ/t01;->B:I

    .line 978
    .line 979
    if-ne v7, v9, :cond_38

    .line 980
    .line 981
    iget-object v6, v6, Lׅ/t01;->X:Ljava/lang/String;

    .line 982
    .line 983
    iget-object v7, v8, Lׅ/t01;->X:Ljava/lang/String;

    .line 984
    .line 985
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 986
    .line 987
    .line 988
    move-result v6

    .line 989
    if-nez v6, :cond_36

    .line 990
    .line 991
    goto :goto_1c

    .line 992
    :cond_36
    iget v6, v4, Lׅ/p41;->B:I

    .line 993
    .line 994
    const/16 v18, 0x2

    .line 995
    .line 996
    and-int/lit8 v6, v6, 0x2

    .line 997
    .line 998
    if-eqz v6, :cond_37

    .line 999
    .line 1000
    goto :goto_1c

    .line 1001
    :cond_37
    iget v6, v4, Lׅ/p41;->x:I

    .line 1002
    .line 1003
    iget v7, v0, Lׅ/p41;->x:I

    .line 1004
    .line 1005
    if-ne v6, v7, :cond_38

    .line 1006
    .line 1007
    iget v6, v4, Lׅ/p41;->y:I

    .line 1008
    .line 1009
    iget v7, v0, Lׅ/p41;->y:I

    .line 1010
    .line 1011
    if-ne v6, v7, :cond_38

    .line 1012
    .line 1013
    iget-object v6, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 1014
    .line 1015
    iget-object v6, v6, Lׅ/t01;->А:Ljava/lang/String;

    .line 1016
    .line 1017
    iget-object v7, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 1018
    .line 1019
    iget-object v7, v7, Lׅ/t01;->А:Ljava/lang/String;

    .line 1020
    .line 1021
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v6

    .line 1025
    if-eqz v6, :cond_38

    .line 1026
    .line 1027
    iget-wide v6, v4, Lׅ/p41;->В:J

    .line 1028
    .line 1029
    and-long/2addr v6, v11

    .line 1030
    cmp-long v4, v6, v16

    .line 1031
    .line 1032
    if-eqz v4, :cond_38

    .line 1033
    .line 1034
    goto/16 :goto_20

    .line 1035
    .line 1036
    :cond_38
    :goto_1c
    sget-object v4, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 1037
    .line 1038
    iget-object v4, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 1039
    .line 1040
    iget-object v4, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 1041
    .line 1042
    const-string v6, "BTCodecParameters"

    .line 1043
    .line 1044
    if-ge v3, v5, :cond_39

    .line 1045
    .line 1046
    goto :goto_1f

    .line 1047
    :cond_39
    iget-object v3, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 1048
    .line 1049
    invoke-virtual {v3}, Lׅ/t01;->В()Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v3

    .line 1053
    invoke-static {v3}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v3

    .line 1057
    iget-object v5, v3, Lׅ/j30;->w:Lׅ/qi0;

    .line 1058
    .line 1059
    iget-boolean v5, v5, Lׅ/ih;->А:Z

    .line 1060
    .line 1061
    if-nez v5, :cond_3a

    .line 1062
    .line 1063
    goto :goto_1f

    .line 1064
    :cond_3a
    iget v5, v0, Lׅ/p41;->x:I

    .line 1065
    .line 1066
    if-gtz v5, :cond_3b

    .line 1067
    .line 1068
    goto :goto_1f

    .line 1069
    :cond_3b
    const/4 v15, 0x0

    .line 1070
    :goto_1d
    const/4 v7, 0x6

    .line 1071
    if-ge v15, v7, :cond_3d

    .line 1072
    .line 1073
    invoke-static {v15}, Lׅ/lp1;->P(I)I

    .line 1074
    .line 1075
    .line 1076
    move-result v7

    .line 1077
    if-ne v7, v5, :cond_3c

    .line 1078
    .line 1079
    goto :goto_1e

    .line 1080
    :cond_3c
    add-int/lit8 v15, v15, 0x1

    .line 1081
    .line 1082
    goto :goto_1d

    .line 1083
    :cond_3d
    const/4 v15, -0x1

    .line 1084
    :goto_1e
    if-ltz v15, :cond_3e

    .line 1085
    .line 1086
    sget-object v5, Lׅ/lp1;->А:[I

    .line 1087
    .line 1088
    const/16 v18, 0x2

    .line 1089
    .line 1090
    mul-int/lit8 v15, v15, 0x2

    .line 1091
    .line 1092
    const/16 v19, 0x1

    .line 1093
    .line 1094
    add-int/lit8 v15, v15, 0x1

    .line 1095
    .line 1096
    aget v5, v5, v15

    .line 1097
    .line 1098
    :cond_3e
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v5

    .line 1102
    if-nez v5, :cond_3f

    .line 1103
    .line 1104
    goto :goto_1f

    .line 1105
    :cond_3f
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v4

    .line 1109
    new-instance v7, Lׅ/vb;

    .line 1110
    .line 1111
    invoke-direct {v7, v4, v0, v3, v5}, Lׅ/vb;-><init>(Landroid/content/Context;Lׅ/p41;Lׅ/j30;Landroid/bluetooth/BluetoothAdapter;)V

    .line 1112
    .line 1113
    .line 1114
    const/4 v8, 0x2

    .line 1115
    :try_start_1
    invoke-virtual {v5, v4, v7, v8}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 1116
    .line 1117
    .line 1118
    goto :goto_1f

    .line 1119
    :catchall_1
    move-exception v0

    .line 1120
    const-string v3, "Failed to request A2DP profile proxy"

    .line 1121
    .line 1122
    invoke-static {v6, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1123
    .line 1124
    .line 1125
    goto :goto_1f

    .line 1126
    :catch_0
    move-exception v0

    .line 1127
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v0

    .line 1131
    if-nez v0, :cond_40

    .line 1132
    .line 1133
    const-string v0, "A2DP profile proxy denied"

    .line 1134
    .line 1135
    :cond_40
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1136
    .line 1137
    .line 1138
    :goto_1f
    const/16 v0, 0x3e8

    .line 1139
    .line 1140
    invoke-virtual {v1, v2, v0}, Lׅ/v11;->у(Lcom/auris/audioplayer/processing/Pipeline2;I)Z

    .line 1141
    .line 1142
    .line 1143
    goto :goto_21

    .line 1144
    :cond_41
    :goto_20
    iget-object v0, v1, Lׅ/v11;->X:Lׅ/s01;

    .line 1145
    .line 1146
    sget-object v3, Lׅ/s01;->А:Lׅ/s01;

    .line 1147
    .line 1148
    if-eq v0, v3, :cond_42

    .line 1149
    .line 1150
    const/4 v3, 0x0

    .line 1151
    invoke-virtual {v1, v2, v3}, Lׅ/v11;->у(Lcom/auris/audioplayer/processing/Pipeline2;I)Z

    .line 1152
    .line 1153
    .line 1154
    move-result v0

    .line 1155
    if-nez v0, :cond_43

    .line 1156
    .line 1157
    :cond_42
    iget-object v0, v1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 1158
    .line 1159
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 1160
    .line 1161
    invoke-static {v2, v0}, Lcom/auris/audioplayer/player/В;->В(Lcom/auris/audioplayer/processing/Pipeline2;Lׅ/c21;)Lׅ/s01;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v0

    .line 1165
    iput-object v0, v1, Lׅ/v11;->X:Lׅ/s01;

    .line 1166
    .line 1167
    :cond_43
    :goto_21
    new-instance v0, Lׅ/q41;

    .line 1168
    .line 1169
    iget-object v3, v2, Lcom/auris/audioplayer/processing/Pipeline2;->d:Ljava/nio/ByteBuffer;

    .line 1170
    .line 1171
    invoke-virtual {v2}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v2

    .line 1175
    iget-object v4, v1, Lׅ/v11;->X:Lׅ/s01;

    .line 1176
    .line 1177
    invoke-direct {v0, v3, v2, v4}, Lׅ/q41;-><init>(Ljava/nio/ByteBuffer;Lׅ/p41;Lׅ/s01;)V

    .line 1178
    .line 1179
    .line 1180
    return-object v0
.end method

.method public final Н(Lcom/auris/audioplayer/processing/Pipeline2;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/v11;->y:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    instance-of v4, v3, [I

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    check-cast v3, [I

    .line 21
    .line 22
    invoke-virtual {p1, v3}, Lcom/auris/audioplayer/processing/Pipeline2;->С([I)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    instance-of v4, v3, Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    invoke-virtual {p1, v3}, Lcom/auris/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance v4, Ljava/lang/RuntimeException;

    .line 37
    .line 38
    new-instance v5, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v6, "Bad pending msg="

    .line 41
    .line 42
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-direct {v4, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v3, "PSPipelineManager"

    .line 56
    .line 57
    const-string v5, ""

    .line 58
    .line 59
    invoke-static {v3, v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final Р(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auris/audioplayer/processing/Pipeline2;->f(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final Х()Lׅ/u21;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auris/audioplayer/processing/Pipeline2;->x:Lׅ/u21;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final у(Lcom/auris/audioplayer/processing/Pipeline2;I)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, Lׅ/p41;->В:J

    .line 6
    .line 7
    const-wide/32 v2, 0x400000

    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    cmp-long v6, v0, v2

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-nez p2, :cond_2

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    return v5

    .line 28
    :cond_2
    :goto_1
    iget-object v0, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 29
    .line 30
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 37
    .line 38
    iget p1, p1, Lׅ/t01;->B:I

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    const/16 v2, 0x1d

    .line 42
    .line 43
    invoke-virtual {v0, v2, p1, v5, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 48
    .line 49
    .line 50
    if-nez p2, :cond_3

    .line 51
    .line 52
    const-wide/16 v1, 0xc8

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    int-to-long v1, p2

    .line 56
    :goto_2
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 57
    .line 58
    .line 59
    return v4
.end method

.method public final х(Lׅ/z22;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget p1, p1, Lׅ/z22;->c0:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, -0x1

    .line 12
    :goto_0
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->Н(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const/4 p1, -0x1

    .line 18
    :goto_1
    if-ne p1, v1, :cond_3

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/p21;->у:Lׅ/r21;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget p1, p1, Lׅ/r21;->А:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_2
    return v1

    .line 32
    :cond_3
    return p1
.end method
