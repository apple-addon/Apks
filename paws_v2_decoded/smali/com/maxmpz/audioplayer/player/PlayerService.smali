.class public final Lcom/maxmpz/audioplayer/player/PlayerService;
.super Landroid/app/Service;
.source "_"


# instance fields
.field public B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    const/4 v1, 0x1

    .line 9
    :try_start_0
    iput-boolean v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->s:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 13
    .line 14
    const/16 v1, 0x11

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->D:Lׅ/g01;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    new-instance v0, Lׅ/g01;

    .line 24
    .line 25
    invoke-direct {v0}, Landroid/os/Binder;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, v0, Lׅ/g01;->A:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 29
    .line 30
    iput-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->D:Lׅ/g01;

    .line 31
    .line 32
    :cond_0
    return-object v0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0

    .line 35
    throw p1

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    return-object p1
.end method

.method public final onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception v0

    .line 13
    const-string v1, "PlayerService"

    .line 14
    .line 15
    const-string v2, "FAILED"

    .line 16
    .line 17
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onDestroy()V
    .locals 7

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    if-eqz v1, :cond_b

    .line 5
    .line 6
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_b

    .line 11
    .line 12
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_6

    .line 17
    .line 18
    :cond_0
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const v2, 0x7f0d0091

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->p:Lcom/maxmpz/widget/MsgBus;

    .line 35
    .line 36
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 37
    .line 38
    .line 39
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b:Lׅ/d01;

    .line 40
    .line 41
    invoke-virtual {v0, v6}, Lׅ/d01;->В(Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 45
    .line 46
    const/16 v2, 0x1a

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 52
    .line 53
    const/16 v2, 0xe

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 56
    .line 57
    .line 58
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 61
    .line 62
    .line 63
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 66
    .line 67
    .line 68
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О:Landroid/os/HandlerThread;

    .line 69
    .line 70
    if-eqz v0, :cond_1

    .line 71
    .line 72
    const-wide/16 v2, 0xdac

    .line 73
    .line 74
    :try_start_0
    invoke-virtual {v0, v2, v3}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catch_0
    move-exception v0

    .line 79
    const-string v2, "PlayerServiceCore"

    .line 80
    .line 81
    const-string v3, ""

    .line 82
    .line 83
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    :cond_1
    :goto_0
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 87
    .line 88
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 v3, 0x21

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    if-lt v2, v3, :cond_2

    .line 94
    .line 95
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    sget-boolean v2, Lׅ/c01;->H:Z

    .line 101
    .line 102
    if-eqz v2, :cond_2

    .line 103
    .line 104
    const/4 v2, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    const/4 v2, 0x0

    .line 107
    :goto_1
    iget-object v0, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 108
    .line 109
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H:Lcom/maxmpz/widget/StateBus;

    .line 110
    .line 111
    const v3, 0x7f0d0315

    .line 112
    .line 113
    .line 114
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    check-cast v0, Lׅ/qs0;

    .line 122
    .line 123
    if-eqz v2, :cond_3

    .line 124
    .line 125
    iget-object v2, v0, Lׅ/qs0;->В:Lׅ/ls0;

    .line 126
    .line 127
    if-eqz v2, :cond_4

    .line 128
    .line 129
    new-instance v3, Lׅ/ps0;

    .line 130
    .line 131
    invoke-direct {v3, v0}, Lׅ/ps0;-><init>(Lׅ/qs0;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v3, v6}, Lׅ/ls0;->R(Lׅ/es0;Landroid/os/Handler;)V

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_3
    iget-object v2, v0, Lׅ/qs0;->В:Lׅ/ls0;

    .line 139
    .line 140
    if-eqz v2, :cond_4

    .line 141
    .line 142
    invoke-virtual {v2}, Lׅ/ls0;->J()V

    .line 143
    .line 144
    .line 145
    iput-object v6, v0, Lׅ/qs0;->В:Lׅ/ls0;

    .line 146
    .line 147
    :cond_4
    :goto_2
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 148
    .line 149
    iget-object v2, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К:Lׅ/cy0;

    .line 150
    .line 151
    monitor-enter v2

    .line 152
    :try_start_1
    iget-object v3, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К:Lׅ/cy0;

    .line 153
    .line 154
    invoke-virtual {v3}, Lׅ/cy0;->X()Lׅ/by0;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    :cond_5
    :goto_3
    invoke-virtual {v3}, Lׅ/by0;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    invoke-virtual {v3}, Lׅ/by0;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Lׅ/jg0;

    .line 169
    .line 170
    if-eqz v5, :cond_5

    .line 171
    .line 172
    monitor-enter v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 173
    :try_start_2
    invoke-virtual {v5}, Lׅ/jg0;->y()V

    .line 174
    .line 175
    .line 176
    monitor-exit v5

    .line 177
    goto :goto_3

    .line 178
    :catchall_0
    move-exception v0

    .line 179
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 180
    :try_start_3
    throw v0

    .line 181
    :catchall_1
    move-exception v0

    .line 182
    goto :goto_5

    .line 183
    :cond_6
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К:Lׅ/cy0;

    .line 184
    .line 185
    invoke-virtual {v0}, Lׅ/cy0;->B()V

    .line 186
    .line 187
    .line 188
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 189
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 190
    .line 191
    invoke-virtual {v0}, Lׅ/z01;->В()V

    .line 192
    .line 193
    .line 194
    sget-object v0, Lׅ/p20;->r0:Lׅ/mt1;

    .line 195
    .line 196
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 197
    .line 198
    if-nez v0, :cond_7

    .line 199
    .line 200
    sget-object v0, Lׅ/p20;->s0:Lׅ/mt1;

    .line 201
    .line 202
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 203
    .line 204
    if-eqz v0, :cond_9

    .line 205
    .line 206
    :cond_7
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 207
    .line 208
    :try_start_4
    new-instance v2, Landroid/content/Intent;

    .line 209
    .line 210
    const-class v3, Lcom/maxmpz/audioplayer/player/HeadsetMicroService;

    .line 211
    .line 212
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 216
    .line 217
    .line 218
    goto :goto_4

    .line 219
    :catchall_2
    move-exception v0

    .line 220
    const-string v2, "HeadsetMicroService"

    .line 221
    .line 222
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    if-nez v0, :cond_8

    .line 227
    .line 228
    const-string v0, ""

    .line 229
    .line 230
    :cond_8
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 231
    .line 232
    .line 233
    :cond_9
    :goto_4
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->D:Lׅ/g01;

    .line 234
    .line 235
    if-eqz v0, :cond_a

    .line 236
    .line 237
    iput-object v6, v0, Lׅ/g01;->A:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 238
    .line 239
    :cond_a
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 240
    .line 241
    invoke-static {v0, v4}, Lׅ/s21;->R(Landroid/content/Context;Z)V

    .line 242
    .line 243
    .line 244
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 245
    .line 246
    const-string v1, "__prefs"

    .line 247
    .line 248
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    const-string v1, "null cannot be cast to non-null type com.maxmpz.preference.fastprefs.AggregatingSharedPreferences"

    .line 253
    .line 254
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    check-cast v0, Lׅ/l3;

    .line 258
    .line 259
    invoke-virtual {v0}, Lׅ/l3;->В()V

    .line 260
    .line 261
    .line 262
    const-string v0, "PlayerServiceCore"

    .line 263
    .line 264
    const-string v1, "Poweramp Player Service leaves the scene"

    .line 265
    .line 266
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 267
    .line 268
    .line 269
    goto :goto_6

    .line 270
    :goto_5
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 271
    throw v0

    .line 272
    :cond_b
    :goto_6
    iput-object v6, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 273
    .line 274
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 275
    .line 276
    .line 277
    return-void
.end method

.method public final onRebind(Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    const/4 v1, 0x1

    .line 9
    :try_start_0
    iput-boolean v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->s:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 13
    .line 14
    const/16 v0, 0x11

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit v0

    .line 22
    throw p1

    .line 23
    :cond_0
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 4

    .line 1
    iget-object p2, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    if-eqz p2, :cond_8

    .line 5
    .line 6
    sget-object v0, Lׅ/yn1;->y:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget v1, Lׅ/yn1;->x:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    const/16 v0, 0x1a

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    if-nez v1, :cond_6

    .line 23
    .line 24
    iget-object v1, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iget-object v1, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 38
    .line 39
    invoke-virtual {v1, p3, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 44
    .line 45
    .line 46
    :cond_2
    const-string v1, "start_for_ui_or_inner_apis"

    .line 47
    .line 48
    invoke-virtual {p1, v1, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    :cond_3
    iget-object p1, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 53
    .line 54
    iget-object p2, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->о:Lׅ/e01;

    .line 55
    .line 56
    if-nez v3, :cond_4

    .line 57
    .line 58
    iget-boolean p1, p1, Lׅ/c01;->Н:Z

    .line 59
    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 63
    .line 64
    if-lt p1, v0, :cond_8

    .line 65
    .line 66
    if-eqz p2, :cond_8

    .line 67
    .line 68
    const/16 p1, 0x1f4

    .line 69
    .line 70
    int-to-long v0, p1

    .line 71
    invoke-virtual {p2, v2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 72
    .line 73
    .line 74
    return p3

    .line 75
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    :cond_5
    if-eqz p2, :cond_8

    .line 79
    .line 80
    invoke-virtual {p2, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 81
    .line 82
    .line 83
    return p3

    .line 84
    :cond_6
    :goto_1
    iget-object p1, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 85
    .line 86
    iget-object p2, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->о:Lׅ/e01;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 92
    .line 93
    if-lt p1, v0, :cond_7

    .line 94
    .line 95
    if-eqz p2, :cond_7

    .line 96
    .line 97
    int-to-long v0, v3

    .line 98
    invoke-virtual {p2, v2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 99
    .line 100
    .line 101
    :cond_7
    return v3

    .line 102
    :catchall_0
    move-exception p1

    .line 103
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    throw p1

    .line 105
    :cond_8
    return p3
.end method

.method public final onUnbind(Landroid/content/Intent;)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerService;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    iput-boolean v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->s:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v1

    .line 12
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 13
    .line 14
    const/16 v0, 0x10

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit v1

    .line 23
    throw p1

    .line 24
    :cond_0
    return v0
.end method
