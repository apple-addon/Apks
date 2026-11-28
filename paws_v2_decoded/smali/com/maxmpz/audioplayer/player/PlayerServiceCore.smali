.class public final Lcom/maxmpz/audioplayer/player/PlayerServiceCore;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/d51;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "UnclosedTrace"
    }
.end annotation


# static fields
.field public static final J:Lׅ/ta0;

.field public static L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Lcom/maxmpz/audioplayer/player/PlayerService;

.field public final C:Lׅ/z01;

.field public D:Lׅ/g01;

.field public E:Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

.field public F:Lׅ/gk1;

.field public G:Lׅ/g41;

.field public final H:Lcom/maxmpz/widget/StateBus;

.field public I:Lׅ/g41;

.field public final K:Lׅ/i;

.field public final O:Lׅ/h11;

.field public final P:Lcom/maxmpz/widget/MsgBus;

.field public final X:Landroid/content/Context;

.field public a:Lׅ/da0;

.field public final b:Lׅ/d01;

.field public final c:Lׅ/s01;

.field public final d:Lׅ/t01;

.field public final e:Lׅ/o11;

.field public final f:Lׅ/c01;

.field public final g:Lׅ/n11;

.field public final h:Lׅ/m01;

.field public final i:Lׅ/h01;

.field public final j:Lׅ/zz0;

.field public k:Lׅ/u10;

.field public l:Lׅ/w01;

.field public m:Lׅ/q01;

.field public n:Lׅ/f01;

.field public final o:Lׅ/uz0;

.field public final p:Lcom/maxmpz/widget/MsgBus;

.field public final q:Ljava/lang/StringBuilder;

.field public r:Z

.field public s:Z

.field public t:I

.field public u:J

.field public v:J

.field public w:J

.field public final x:Landroid/media/AudioManager;

.field public final y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

.field public z:J

.field public final О:Landroid/os/HandlerThread;

.field public final Р:Lcom/maxmpz/widget/StateBus;

.field public final С:Lׅ/ju;

.field public final о:Lׅ/e01;

.field public final р:Lcom/maxmpz/widget/MsgBus;

.field public final с:Lׅ/jm;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ta0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->J:Lׅ/ta0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;)V
    .locals 15

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 7
    .line 8
    new-instance v6, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v6, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 20
    .line 21
    const-string v2, "audio"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "null cannot be cast to non-null type android.media.AudioManager"

    .line 28
    .line 29
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v2, Landroid/media/AudioManager;

    .line 33
    .line 34
    iput-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 35
    .line 36
    const-string v3, "__NativePluginManager"

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const-string v4, "null cannot be cast to non-null type com.maxmpz.audioplayer.plugin.NativePluginManager"

    .line 43
    .line 44
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 48
    .line 49
    iput-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 50
    .line 51
    const-string v4, "__AAProvider"

    .line 52
    .line 53
    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const-string v5, "null cannot be cast to non-null type com.maxmpz.widget.bitmaps.AAProvider"

    .line 58
    .line 59
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v4, Lׅ/i;

    .line 63
    .line 64
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 65
    .line 66
    new-instance v4, Lׅ/t01;

    .line 67
    .line 68
    invoke-direct {v4, p0}, Lׅ/t01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 69
    .line 70
    .line 71
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 72
    .line 73
    new-instance v4, Lׅ/zz0;

    .line 74
    .line 75
    invoke-direct {v4, p0, v6}, Lׅ/zz0;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 79
    .line 80
    new-instance v4, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->q:Ljava/lang/StringBuilder;

    .line 86
    .line 87
    new-instance v4, Lׅ/g41;

    .line 88
    .line 89
    const/4 v5, 0x1

    .line 90
    invoke-direct {v4, p0, v5}, Lׅ/g41;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V

    .line 91
    .line 92
    .line 93
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->G:Lׅ/g41;

    .line 94
    .line 95
    new-instance v4, Lׅ/g41;

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-direct {v4, p0, v7}, Lׅ/g41;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V

    .line 99
    .line 100
    .line 101
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->I:Lׅ/g41;

    .line 102
    .line 103
    const-class v4, Lcom/maxmpz/app/base/BaseApplication;

    .line 104
    .line 105
    invoke-static {v0, v4}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 110
    .line 111
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_3

    .line 116
    .line 117
    if-nez v0, :cond_0

    .line 118
    .line 119
    goto/16 :goto_3

    .line 120
    .line 121
    :cond_0
    iget-object v4, v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 122
    .line 123
    new-instance v8, Landroid/os/HandlerThread;

    .line 124
    .line 125
    const-string v9, "player service thread"

    .line 126
    .line 127
    invoke-direct {v8, v9, v7}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    .line 131
    .line 132
    .line 133
    iput-object v8, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О:Landroid/os/HandlerThread;

    .line 134
    .line 135
    sget v9, Lׅ/b01;->В:I

    .line 136
    .line 137
    new-instance v9, Ljava/lang/ref/WeakReference;

    .line 138
    .line 139
    invoke-direct {v9, v8}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v8}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    new-instance v9, Lׅ/h11;

    .line 147
    .line 148
    invoke-direct {v9, v8, p0}, Lׅ/bt;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 149
    .line 150
    .line 151
    iput-object v9, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 152
    .line 153
    new-instance v10, Lׅ/uz0;

    .line 154
    .line 155
    invoke-direct {v10, v8, p0}, Lׅ/bt;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 156
    .line 157
    .line 158
    iput-boolean v5, v10, Lׅ/uz0;->x:Z

    .line 159
    .line 160
    iput-object v10, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 161
    .line 162
    new-instance v8, Lׅ/e01;

    .line 163
    .line 164
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-direct {v8, v5, v0, p0}, Lׅ/e01;-><init>(Landroid/os/Looper;Lcom/maxmpz/app/base/BaseApplication;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 169
    .line 170
    .line 171
    iput-object v8, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->о:Lׅ/e01;

    .line 172
    .line 173
    const-string v5, "DataCmdExecutor"

    .line 174
    .line 175
    invoke-virtual {v0, v5}, Lcom/maxmpz/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    new-instance v5, Lׅ/d01;

    .line 179
    .line 180
    invoke-direct {v5, v9}, Lׅ/d01;-><init>(Lׅ/h11;)V

    .line 181
    .line 182
    .line 183
    iput-object v5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b:Lׅ/d01;

    .line 184
    .line 185
    const v5, 0x7f0d0033

    .line 186
    .line 187
    .line 188
    invoke-virtual {v4, v5}, Lׅ/ex1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    iput-object v11, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H:Lcom/maxmpz/widget/StateBus;

    .line 193
    .line 194
    invoke-interface {v11}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    iput-object v12, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 199
    .line 200
    const v5, 0x7f0d0034

    .line 201
    .line 202
    .line 203
    iget-object v0, v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->B:Lׅ/xu0;

    .line 204
    .line 205
    invoke-virtual {v0, v5}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р:Lcom/maxmpz/widget/MsgBus;

    .line 210
    .line 211
    const v0, 0x7f0d015b

    .line 212
    .line 213
    .line 214
    invoke-virtual {v4, v0}, Lׅ/ex1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 215
    .line 216
    .line 217
    move-result-object v13

    .line 218
    iput-object v13, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р:Lcom/maxmpz/widget/StateBus;

    .line 219
    .line 220
    invoke-interface {v13}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->p:Lcom/maxmpz/widget/MsgBus;

    .line 225
    .line 226
    new-instance v0, Lׅ/jm;

    .line 227
    .line 228
    invoke-direct {v0, p0, v9, v11}, Lׅ/jm;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/h11;Lcom/maxmpz/widget/StateBus;)V

    .line 229
    .line 230
    .line 231
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 232
    .line 233
    new-instance v0, Lׅ/h01;

    .line 234
    .line 235
    new-instance v4, Lׅ/О;

    .line 236
    .line 237
    const/16 v5, 0x14

    .line 238
    .line 239
    invoke-direct {v4, v5, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    invoke-direct {v0, v1, v10, v4}, Lׅ/h01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Lׅ/uz0;Lׅ/О;)V

    .line 243
    .line 244
    .line 245
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->i:Lׅ/h01;

    .line 246
    .line 247
    new-instance v0, Lׅ/z01;

    .line 248
    .line 249
    invoke-virtual {v9}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    move-object v5, v2

    .line 254
    move-object v2, p0

    .line 255
    invoke-direct/range {v0 .. v5}, Lׅ/z01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Landroid/os/Looper;Landroid/media/AudioManager;)V

    .line 256
    .line 257
    .line 258
    move-object v14, v5

    .line 259
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 260
    .line 261
    new-instance v0, Lׅ/s01;

    .line 262
    .line 263
    invoke-direct {v0, p0, v6, v10, v14}, Lׅ/s01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/uz0;Landroid/media/AudioManager;)V

    .line 264
    .line 265
    .line 266
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 267
    .line 268
    new-instance v3, Lׅ/o11;

    .line 269
    .line 270
    invoke-direct {v3, p0, v0, v9, v12}, Lׅ/o11;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/s01;Lׅ/h11;Lcom/maxmpz/widget/MsgBus;)V

    .line 271
    .line 272
    .line 273
    iput-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 274
    .line 275
    new-instance v4, Lׅ/m01;

    .line 276
    .line 277
    invoke-direct {v4, p0, v8, v10, v9}, Lׅ/m01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/e01;Lׅ/uz0;Lׅ/h11;)V

    .line 278
    .line 279
    .line 280
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 281
    .line 282
    new-instance v0, Lׅ/c01;

    .line 283
    .line 284
    move-object v1, p0

    .line 285
    move-object v2, v6

    .line 286
    move-object v5, v13

    .line 287
    invoke-direct/range {v0 .. v5}, Lׅ/c01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/o11;Lׅ/m01;Lcom/maxmpz/widget/StateBus;)V

    .line 288
    .line 289
    .line 290
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 291
    .line 292
    new-instance v0, Lׅ/n11;

    .line 293
    .line 294
    invoke-direct {v0, v14, v9}, Lׅ/n11;-><init>(Landroid/media/AudioManager;Lׅ/h11;)V

    .line 295
    .line 296
    .line 297
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 298
    .line 299
    new-instance v0, Lׅ/ju;

    .line 300
    .line 301
    move-object/from16 v1, p1

    .line 302
    .line 303
    move-object v5, v9

    .line 304
    move-object v3, v11

    .line 305
    move-object v2, v14

    .line 306
    invoke-direct/range {v0 .. v5}, Lׅ/ju;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/media/AudioManager;Lcom/maxmpz/widget/StateBus;Lׅ/m01;Lׅ/h11;)V

    .line 307
    .line 308
    .line 309
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 310
    .line 311
    const v0, 0x7f0d0315

    .line 312
    .line 313
    .line 314
    :try_start_0
    invoke-interface {v3, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    check-cast v0, Lׅ/qs0;

    .line 322
    .line 323
    invoke-virtual {v0}, Lׅ/qs0;->В()Lׅ/ls0;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    iput-object v0, v4, Lׅ/m01;->X:Lׅ/ls0;

    .line 328
    .line 329
    iget-object v1, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v1, Lׅ/fs0;

    .line 332
    .line 333
    iget-object v1, v1, Lׅ/fs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 334
    .line 335
    if-eqz v1, :cond_1

    .line 336
    .line 337
    iget-object v1, v1, Landroid/support/v4/media/session/MediaSessionCompat$Token;->A:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v1, Landroid/media/session/MediaSession$Token;

    .line 340
    .line 341
    iput-object v1, v4, Lׅ/m01;->Н:Landroid/media/session/MediaSession$Token;

    .line 342
    .line 343
    goto :goto_0

    .line 344
    :catch_0
    move-exception v0

    .line 345
    goto :goto_1

    .line 346
    :cond_1
    :goto_0
    iget-object v0, v0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast v0, Lׅ/ul0;

    .line 349
    .line 350
    if-eqz v0, :cond_2

    .line 351
    .line 352
    iget-object v0, v0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast v0, Landroid/support/v4/media/session/B;

    .line 355
    .line 356
    iget-object v0, v0, Landroid/support/v4/media/session/B;->В:Landroid/media/session/MediaController;

    .line 357
    .line 358
    iput-object v0, v4, Lׅ/m01;->x:Landroid/media/session/MediaController;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 359
    .line 360
    goto :goto_2

    .line 361
    :goto_1
    const-string v1, "PSMediaSessionHelper"

    .line 362
    .line 363
    const-string v2, ""

    .line 364
    .line 365
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 366
    .line 367
    .line 368
    :cond_2
    :goto_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 369
    .line 370
    const/16 v1, 0xb

    .line 371
    .line 372
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 377
    .line 378
    .line 379
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р:Lcom/maxmpz/widget/MsgBus;

    .line 380
    .line 381
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 382
    .line 383
    .line 384
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->p:Lcom/maxmpz/widget/MsgBus;

    .line 385
    .line 386
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 387
    .line 388
    .line 389
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 390
    .line 391
    const v1, 0x7f0d0090

    .line 392
    .line 393
    .line 394
    const/4 v2, 0x0

    .line 395
    invoke-interface {v0, v1, v7, v7, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    return-void

    .line 399
    :cond_3
    :goto_3
    const-string v1, "PlayerServiceCore"

    .line 400
    .line 401
    const-string v2, "Failed to load, not starting service"

    .line 402
    .line 403
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 404
    .line 405
    .line 406
    sget-object v1, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 407
    .line 408
    invoke-static {p0}, Lׅ/fb0;->у(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 409
    .line 410
    .line 411
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 412
    .line 413
    const/16 v2, 0x1a

    .line 414
    .line 415
    if-ge v1, v2, :cond_4

    .line 416
    .line 417
    invoke-virtual/range {p1 .. p1}, Landroid/app/Service;->stopSelf()V

    .line 418
    .line 419
    .line 420
    :cond_4
    iput-boolean v5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 421
    .line 422
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 423
    .line 424
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    new-instance v3, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    const-string v4, "isLibLoaded="

    .line 431
    .line 432
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    const-string v2, " app="

    .line 439
    .line 440
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    throw v1
.end method

.method public static o(Lׅ/mu;I)Z
    .locals 5

    .line 1
    iget v0, p0, Lׅ/mu;->А:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x2

    .line 6
    if-ne v0, v3, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-boolean v4, p0, Lׅ/mu;->х:Z

    .line 12
    .line 13
    if-nez v4, :cond_3

    .line 14
    .line 15
    iget-boolean p0, p0, Lׅ/mu;->A:Z

    .line 16
    .line 17
    if-nez p0, :cond_3

    .line 18
    .line 19
    const/16 p0, 0xff

    .line 20
    .line 21
    if-eq p1, p0, :cond_3

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    if-ne p1, v3, :cond_2

    .line 26
    .line 27
    :cond_1
    if-nez v0, :cond_3

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    if-eq p1, p0, :cond_3

    .line 33
    .line 34
    :cond_2
    return v2

    .line 35
    :cond_3
    return v1
.end method


# virtual methods
.method public final A(II)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, v0, Lׅ/m22;->e:I

    .line 18
    .line 19
    invoke-static {v0}, Lׅ/ww0;->k(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 30
    .line 31
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final B(Ljava/nio/ByteBuffer;)Z
    .locals 5

    .line 1
    const-string v0, "queueMessage pluginID="

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    const-string v2, "PlayerServiceCore"

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p1, " when PlayerServices destroyed"

    .line 26
    .line 27
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit v1

    .line 38
    return v3

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 42
    .line 43
    iget-object v2, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    invoke-virtual {v2, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, v0, Lׅ/s01;->y:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    :goto_0
    monitor-exit v1

    .line 59
    return p1

    .line 60
    :goto_1
    monitor-exit v1

    .line 61
    throw p1
.end method

.method public final C(Ljava/lang/String;Z)V
    .locals 10

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    iget-object v1, v2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 10
    .line 11
    iget v3, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    invoke-virtual/range {v2 .. v9}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->В(IIIIIII)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    xor-int/lit8 v4, p2, 0x1

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v1, 0x5

    .line 26
    move-object v0, p0

    .line 27
    move-object v3, p1

    .line 28
    move v2, p2

    .line 29
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final H()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v1

    .line 12
    :try_start_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, v0, Lׅ/t11;->e:Ljava/util/Locale;

    .line 17
    .line 18
    if-eq v3, v2, :cond_1

    .line 19
    .line 20
    iput-object v2, v0, Lׅ/t11;->e:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/iq;->К()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    new-instance v2, Ljava/util/Formatter;

    .line 31
    .line 32
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-direct {v2, v3}, Ljava/util/Formatter;-><init>(Ljava/util/Locale;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 40
    .line 41
    array-length v3, v0

    .line 42
    const/4 v4, 0x0

    .line 43
    :goto_0
    if-ge v4, v3, :cond_1

    .line 44
    .line 45
    aget-object v5, v0, v4

    .line 46
    .line 47
    iget-boolean v6, v5, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 48
    .line 49
    if-nez v6, :cond_0

    .line 50
    .line 51
    iget-boolean v6, v5, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 52
    .line 53
    if-eqz v6, :cond_0

    .line 54
    .line 55
    invoke-virtual {v5}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-static {v6, v2}, Lׅ/za0;->А(ILjava/util/Formatter;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    iput-object v6, v5, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    monitor-exit v1

    .line 71
    return-void

    .line 72
    :goto_1
    monitor-exit v1

    .line 73
    throw v0

    .line 74
    :cond_2
    return-void
.end method

.method public final K()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s01;->B:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-boolean v2, v0, Lׅ/s01;->A:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    monitor-exit v1

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 20
    .line 21
    return v0

    .line 22
    :cond_1
    iget v0, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 23
    .line 24
    return v0

    .line 25
    :goto_1
    monitor-exit v1

    .line 26
    throw v0
.end method

.method public final O(IZZ)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/16 v0, 0x32

    .line 13
    .line 14
    if-gt p1, v0, :cond_1

    .line 15
    .line 16
    mul-int/lit16 p1, p1, 0x1388

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz p2, :cond_5

    .line 27
    .line 28
    add-int/2addr v0, p1

    .line 29
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/o11;->К:Lׅ/m22;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/m22;->Н()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 p1, 0x0

    .line 41
    :goto_0
    if-lt v0, p1, :cond_4

    .line 42
    .line 43
    if-eqz p3, :cond_3

    .line 44
    .line 45
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 46
    .line 47
    const/16 p2, 0x4400

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Lׅ/o11;->P(I)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_1
    return-void

    .line 53
    :cond_4
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Lׅ/s01;->P(IZ)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_5
    sub-int/2addr v0, p1

    .line 60
    if-ltz v0, :cond_6

    .line 61
    .line 62
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lׅ/s01;->P(IZ)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_6
    if-eqz p3, :cond_7

    .line 69
    .line 70
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 71
    .line 72
    const/16 p2, 0x4500

    .line 73
    .line 74
    const/4 p3, -0x1

    .line 75
    invoke-virtual {p1, p3, p2, v2}, Lׅ/o11;->р(IIZ)Z

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_7
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 80
    .line 81
    invoke-virtual {p1, v1, v1}, Lׅ/s01;->P(IZ)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final P(ILjava/lang/Object;)V
    .locals 71

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-boolean v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_d

    .line 10
    .line 11
    :cond_0
    instance-of v2, v0, Lׅ/be1;

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    if-nez v2, :cond_21

    .line 15
    .line 16
    instance-of v4, v0, Lׅ/vh1;

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    goto/16 :goto_b

    .line 21
    .line 22
    :cond_1
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 23
    .line 24
    iget-object v4, v2, Lׅ/o11;->х:Lׅ/bf1;

    .line 25
    .line 26
    iget-object v5, v2, Lׅ/o11;->X:Lׅ/eh1;

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    goto/16 :goto_d

    .line 31
    .line 32
    :cond_2
    instance-of v6, v0, Lׅ/yg1;

    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    if-eqz v6, :cond_3

    .line 37
    .line 38
    invoke-virtual {v5}, Lׅ/eh1;->reloadCurrentTrack()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v7, v8}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    instance-of v6, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 46
    .line 47
    if-eqz v6, :cond_18

    .line 48
    .line 49
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 50
    .line 51
    iget-object v6, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 52
    .line 53
    array-length v9, v6

    .line 54
    if-ne v9, v3, :cond_17

    .line 55
    .line 56
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->В(Lׅ/bf1;)Lׅ/ae1;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    instance-of v9, v9, Lׅ/ie1;

    .line 61
    .line 62
    if-eqz v9, :cond_17

    .line 63
    .line 64
    iget-object v5, v2, Lׅ/o11;->X:Lׅ/eh1;

    .line 65
    .line 66
    if-nez v5, :cond_4

    .line 67
    .line 68
    goto/16 :goto_d

    .line 69
    .line 70
    :cond_4
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->В(Lׅ/bf1;)Lׅ/ae1;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    instance-of v4, v4, Lׅ/ie1;

    .line 75
    .line 76
    if-nez v4, :cond_5

    .line 77
    .line 78
    goto/16 :goto_d

    .line 79
    .line 80
    :cond_5
    iget-object v4, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 81
    .line 82
    if-eqz v4, :cond_24

    .line 83
    .line 84
    invoke-virtual {v4}, Landroid/content/ContentValues;->size()I

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-nez v9, :cond_6

    .line 89
    .line 90
    goto/16 :goto_d

    .line 91
    .line 92
    :cond_6
    array-length v9, v6

    .line 93
    if-eq v9, v3, :cond_7

    .line 94
    .line 95
    goto/16 :goto_d

    .line 96
    .line 97
    :cond_7
    aget-wide v9, v6, v7

    .line 98
    .line 99
    iget-object v3, v2, Lׅ/o11;->y:Lׅ/q11;

    .line 100
    .line 101
    iget-object v6, v2, Lׅ/o11;->у:Lׅ/q11;

    .line 102
    .line 103
    if-eqz v3, :cond_8

    .line 104
    .line 105
    iget-object v3, v3, Lׅ/q11;->В:Lׅ/m22;

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_8
    if-eqz v6, :cond_9

    .line 109
    .line 110
    iget-object v3, v6, Lׅ/q11;->В:Lׅ/m22;

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_9
    move-object v3, v8

    .line 114
    :goto_0
    if-nez v3, :cond_a

    .line 115
    .line 116
    goto/16 :goto_d

    .line 117
    .line 118
    :cond_a
    iget-wide v11, v3, Lׅ/m22;->В:J

    .line 119
    .line 120
    cmp-long v6, v11, v9

    .line 121
    .line 122
    if-eqz v6, :cond_b

    .line 123
    .line 124
    goto/16 :goto_d

    .line 125
    .line 126
    :cond_b
    const-string v6, "title_tag"

    .line 127
    .line 128
    invoke-virtual {v4, v6}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    const-string v9, "album_tag"

    .line 133
    .line 134
    invoke-virtual {v4, v9}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    const-string v10, "artist_tag"

    .line 139
    .line 140
    invoke-virtual {v4, v10}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    if-nez v6, :cond_c

    .line 145
    .line 146
    if-nez v9, :cond_c

    .line 147
    .line 148
    if-nez v4, :cond_c

    .line 149
    .line 150
    goto/16 :goto_d

    .line 151
    .line 152
    :cond_c
    new-instance v10, Lׅ/m22;

    .line 153
    .line 154
    iget-wide v11, v3, Lׅ/m22;->В:J

    .line 155
    .line 156
    iget-wide v13, v3, Lׅ/m22;->B:J

    .line 157
    .line 158
    move-object/from16 p1, v9

    .line 159
    .line 160
    iget-wide v8, v3, Lׅ/m22;->А:J

    .line 161
    .line 162
    const-wide/16 v15, 0x0

    .line 163
    .line 164
    move-wide/from16 v17, v8

    .line 165
    .line 166
    if-eqz v4, :cond_d

    .line 167
    .line 168
    move-wide v7, v15

    .line 169
    goto :goto_1

    .line 170
    :cond_d
    iget-wide v7, v3, Lׅ/m22;->A:J

    .line 171
    .line 172
    :goto_1
    move-object/from16 p2, v6

    .line 173
    .line 174
    move-wide/from16 v19, v7

    .line 175
    .line 176
    if-eqz v4, :cond_e

    .line 177
    .line 178
    move-wide v6, v15

    .line 179
    goto :goto_2

    .line 180
    :cond_e
    iget-wide v6, v3, Lׅ/m22;->х:J

    .line 181
    .line 182
    :goto_2
    if-eqz p1, :cond_f

    .line 183
    .line 184
    move-wide/from16 v21, v15

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_f
    iget-wide v8, v3, Lׅ/m22;->Х:J

    .line 188
    .line 189
    move-wide/from16 v21, v8

    .line 190
    .line 191
    :goto_3
    iget v8, v3, Lׅ/m22;->X:I

    .line 192
    .line 193
    iget v9, v3, Lׅ/m22;->x:I

    .line 194
    .line 195
    iget v15, v3, Lׅ/m22;->y:I

    .line 196
    .line 197
    move-object/from16 v16, v4

    .line 198
    .line 199
    iget-object v4, v3, Lׅ/m22;->у:Ljava/lang/String;

    .line 200
    .line 201
    move-wide/from16 v23, v6

    .line 202
    .line 203
    iget-wide v6, v3, Lׅ/m22;->К:J

    .line 204
    .line 205
    move-object/from16 v26, v4

    .line 206
    .line 207
    iget-object v4, v3, Lׅ/m22;->n:Ljava/lang/String;

    .line 208
    .line 209
    move-object/from16 v29, v4

    .line 210
    .line 211
    iget v4, v3, Lׅ/m22;->K:I

    .line 212
    .line 213
    move/from16 v30, v4

    .line 214
    .line 215
    iget-object v4, v3, Lׅ/m22;->Н:Ljava/lang/String;

    .line 216
    .line 217
    move-object/from16 v31, v4

    .line 218
    .line 219
    iget v4, v3, Lׅ/m22;->H:I

    .line 220
    .line 221
    move/from16 v32, v4

    .line 222
    .line 223
    iget v4, v3, Lׅ/m22;->Р:I

    .line 224
    .line 225
    move/from16 v33, v4

    .line 226
    .line 227
    if-nez p2, :cond_10

    .line 228
    .line 229
    iget-object v4, v3, Lׅ/m22;->P:Ljava/lang/String;

    .line 230
    .line 231
    move-object/from16 v34, v4

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_10
    move-object/from16 v34, p2

    .line 235
    .line 236
    :goto_4
    if-nez p1, :cond_11

    .line 237
    .line 238
    iget-object v4, v3, Lׅ/m22;->р:Ljava/lang/String;

    .line 239
    .line 240
    move-object/from16 v35, v4

    .line 241
    .line 242
    goto :goto_5

    .line 243
    :cond_11
    move-object/from16 v35, p1

    .line 244
    .line 245
    :goto_5
    if-nez v16, :cond_12

    .line 246
    .line 247
    iget-object v4, v3, Lׅ/m22;->p:Ljava/lang/String;

    .line 248
    .line 249
    move-object/from16 v36, v4

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_12
    move-object/from16 v36, v16

    .line 253
    .line 254
    :goto_6
    iget v4, v3, Lׅ/m22;->e:I

    .line 255
    .line 256
    invoke-static {v4}, Lׅ/ww0;->k(I)Z

    .line 257
    .line 258
    .line 259
    move-result v4

    .line 260
    if-eqz v4, :cond_13

    .line 261
    .line 262
    if-eqz p1, :cond_13

    .line 263
    .line 264
    move-object/from16 v37, p1

    .line 265
    .line 266
    goto :goto_7

    .line 267
    :cond_13
    iget-object v4, v3, Lׅ/m22;->О:Ljava/lang/String;

    .line 268
    .line 269
    move-object/from16 v37, v4

    .line 270
    .line 271
    :goto_7
    iget-object v4, v3, Lׅ/m22;->O:Ljava/lang/String;

    .line 272
    .line 273
    move-object/from16 v38, v4

    .line 274
    .line 275
    iget v4, v3, Lׅ/m22;->о:I

    .line 276
    .line 277
    move/from16 v39, v4

    .line 278
    .line 279
    iget v4, v3, Lׅ/m22;->o:I

    .line 280
    .line 281
    move/from16 v40, v4

    .line 282
    .line 283
    iget v4, v3, Lׅ/m22;->C:I

    .line 284
    .line 285
    move/from16 v41, v4

    .line 286
    .line 287
    iget v4, v3, Lׅ/m22;->С:I

    .line 288
    .line 289
    move/from16 v42, v4

    .line 290
    .line 291
    iget v4, v3, Lׅ/m22;->c:I

    .line 292
    .line 293
    move/from16 v43, v4

    .line 294
    .line 295
    iget-object v4, v3, Lׅ/m22;->с:Ljava/lang/String;

    .line 296
    .line 297
    move-object/from16 v44, v4

    .line 298
    .line 299
    iget-object v4, v3, Lׅ/m22;->a:Ljava/lang/String;

    .line 300
    .line 301
    move-object/from16 v45, v4

    .line 302
    .line 303
    iget-object v4, v3, Lׅ/m22;->b:Ljava/lang/String;

    .line 304
    .line 305
    move-object/from16 v46, v4

    .line 306
    .line 307
    iget-boolean v4, v3, Lׅ/m22;->d:Z

    .line 308
    .line 309
    move/from16 v47, v4

    .line 310
    .line 311
    iget-object v4, v3, Lׅ/m22;->s:[F

    .line 312
    .line 313
    move-object/from16 v48, v4

    .line 314
    .line 315
    iget v4, v3, Lׅ/m22;->e:I

    .line 316
    .line 317
    move/from16 v49, v4

    .line 318
    .line 319
    iget-boolean v4, v3, Lׅ/m22;->f:Z

    .line 320
    .line 321
    move/from16 v50, v4

    .line 322
    .line 323
    iget v4, v3, Lׅ/m22;->g:I

    .line 324
    .line 325
    move-wide/from16 v27, v6

    .line 326
    .line 327
    iget-wide v6, v3, Lׅ/m22;->h:J

    .line 328
    .line 329
    move/from16 v51, v4

    .line 330
    .line 331
    iget-object v4, v3, Lׅ/m22;->i:Landroid/net/Uri;

    .line 332
    .line 333
    move-object/from16 v54, v4

    .line 334
    .line 335
    iget-object v4, v3, Lׅ/m22;->j:Landroid/net/Uri;

    .line 336
    .line 337
    move-object/from16 v55, v4

    .line 338
    .line 339
    iget v4, v3, Lׅ/m22;->N:I

    .line 340
    .line 341
    move-wide/from16 v52, v6

    .line 342
    .line 343
    iget v6, v3, Lׅ/m22;->S:F

    .line 344
    .line 345
    iget v7, v3, Lׅ/m22;->T:F

    .line 346
    .line 347
    move/from16 v16, v8

    .line 348
    .line 349
    iget v8, v3, Lׅ/m22;->Q:F

    .line 350
    .line 351
    move/from16 v25, v9

    .line 352
    .line 353
    iget v9, v3, Lׅ/m22;->R:F

    .line 354
    .line 355
    move-object/from16 p1, v10

    .line 356
    .line 357
    const-string v10, ","

    .line 358
    .line 359
    if-eqz v4, :cond_14

    .line 360
    .line 361
    move-wide/from16 v56, v11

    .line 362
    .line 363
    new-instance v11, Ljava/lang/StringBuilder;

    .line 364
    .line 365
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v4

    .line 399
    move-wide/from16 v11, v56

    .line 400
    .line 401
    move-object/from16 v56, v4

    .line 402
    .line 403
    goto :goto_8

    .line 404
    :cond_14
    const/16 v56, 0x0

    .line 405
    .line 406
    :goto_8
    iget-boolean v4, v3, Lׅ/m22;->k:Z

    .line 407
    .line 408
    iget v6, v3, Lׅ/m22;->l:I

    .line 409
    .line 410
    iget-boolean v7, v3, Lׅ/m22;->m:Z

    .line 411
    .line 412
    iget-object v8, v3, Lׅ/m22;->Y:Lׅ/rg1;

    .line 413
    .line 414
    iget-object v9, v3, Lׅ/m22;->Z:Lׅ/ie1;

    .line 415
    .line 416
    move/from16 v58, v6

    .line 417
    .line 418
    move/from16 v59, v7

    .line 419
    .line 420
    iget-wide v6, v3, Lׅ/m22;->a0:J

    .line 421
    .line 422
    iget-object v10, v3, Lׅ/m22;->b0:Landroid/net/Uri;

    .line 423
    .line 424
    move/from16 v57, v4

    .line 425
    .line 426
    iget-object v4, v3, Lׅ/m22;->c0:Lׅ/rg1;

    .line 427
    .line 428
    move-object/from16 v65, v4

    .line 429
    .line 430
    iget-object v4, v3, Lׅ/m22;->q:Lׅ/cy0;

    .line 431
    .line 432
    iget-object v3, v3, Lׅ/m22;->r:[B

    .line 433
    .line 434
    move-object/from16 v67, v3

    .line 435
    .line 436
    move-object/from16 v66, v4

    .line 437
    .line 438
    move-wide/from16 v62, v6

    .line 439
    .line 440
    move-object/from16 v60, v8

    .line 441
    .line 442
    move-object/from16 v61, v9

    .line 443
    .line 444
    move-object/from16 v64, v10

    .line 445
    .line 446
    move-object/from16 v10, p1

    .line 447
    .line 448
    move/from16 v68, v25

    .line 449
    .line 450
    move/from16 v25, v15

    .line 451
    .line 452
    move-wide/from16 v69, v23

    .line 453
    .line 454
    move/from16 v23, v16

    .line 455
    .line 456
    move-wide/from16 v15, v17

    .line 457
    .line 458
    move-wide/from16 v17, v19

    .line 459
    .line 460
    move-wide/from16 v19, v69

    .line 461
    .line 462
    move/from16 v24, v68

    .line 463
    .line 464
    invoke-direct/range {v10 .. v67}, Lׅ/m22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/rg1;Lׅ/ie1;JLandroid/net/Uri;Lׅ/rg1;Lׅ/cy0;[B)V

    .line 465
    .line 466
    .line 467
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 468
    .line 469
    iget-object v3, v10, Lׅ/m22;->q:Lׅ/cy0;

    .line 470
    .line 471
    if-nez v3, :cond_15

    .line 472
    .line 473
    new-instance v3, Lׅ/cy0;

    .line 474
    .line 475
    const/16 v4, 0x8

    .line 476
    .line 477
    const/4 v6, 0x0

    .line 478
    invoke-direct {v3, v4, v6}, Lׅ/cy0;-><init>(II)V

    .line 479
    .line 480
    .line 481
    iput-object v3, v10, Lׅ/m22;->q:Lׅ/cy0;

    .line 482
    .line 483
    :cond_15
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 484
    .line 485
    .line 486
    move-result-object v4

    .line 487
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 492
    .line 493
    .line 494
    move-result v6

    .line 495
    if-eqz v6, :cond_16

    .line 496
    .line 497
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    check-cast v6, Ljava/lang/String;

    .line 502
    .line 503
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v7

    .line 507
    invoke-virtual {v3, v6, v7}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    goto :goto_9

    .line 511
    :cond_16
    invoke-virtual {v5, v10}, Lׅ/eh1;->setCurrentTrack(Lׅ/m22;)V

    .line 512
    .line 513
    .line 514
    const/4 v0, 0x0

    .line 515
    const/4 v6, 0x0

    .line 516
    invoke-virtual {v2, v6, v0}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 517
    .line 518
    .line 519
    return-void

    .line 520
    :cond_17
    array-length v6, v6

    .line 521
    if-nez v6, :cond_24

    .line 522
    .line 523
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->В(Lׅ/bf1;)Lׅ/ae1;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    :cond_18
    instance-of v4, v0, Lׅ/lh1;

    .line 528
    .line 529
    if-eqz v4, :cond_1a

    .line 530
    .line 531
    invoke-virtual {v2}, Lׅ/o11;->Х()Lׅ/m22;

    .line 532
    .line 533
    .line 534
    move-result-object v4

    .line 535
    if-eqz v4, :cond_24

    .line 536
    .line 537
    iget-object v6, v4, Lׅ/m22;->Z:Lׅ/ie1;

    .line 538
    .line 539
    iget v4, v4, Lׅ/m22;->Р:I

    .line 540
    .line 541
    invoke-static {v4}, Lׅ/mr;->X(I)Z

    .line 542
    .line 543
    .line 544
    move-result v4

    .line 545
    if-nez v4, :cond_19

    .line 546
    .line 547
    invoke-virtual {v6}, Lׅ/je1;->o1()Z

    .line 548
    .line 549
    .line 550
    move-result v4

    .line 551
    if-nez v4, :cond_1a

    .line 552
    .line 553
    :cond_19
    instance-of v4, v6, Lׅ/lh1;

    .line 554
    .line 555
    if-eqz v4, :cond_24

    .line 556
    .line 557
    and-int/lit8 v4, p1, 0x8

    .line 558
    .line 559
    if-eqz v4, :cond_24

    .line 560
    .line 561
    :cond_1a
    instance-of v4, v0, Lׅ/jh1;

    .line 562
    .line 563
    if-nez v4, :cond_24

    .line 564
    .line 565
    instance-of v4, v0, Lׅ/bf1;

    .line 566
    .line 567
    if-eqz v4, :cond_1b

    .line 568
    .line 569
    goto/16 :goto_d

    .line 570
    .line 571
    :cond_1b
    const-string v4, "RestLibraryListMemorizable"

    .line 572
    .line 573
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v4

    .line 577
    if-eqz v4, :cond_1c

    .line 578
    .line 579
    invoke-virtual {v5}, Lׅ/eh1;->reloadListMeta()V

    .line 580
    .line 581
    .line 582
    return-void

    .line 583
    :cond_1c
    if-eqz v0, :cond_1e

    .line 584
    .line 585
    const-string v4, "settings"

    .line 586
    .line 587
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v4

    .line 591
    if-eqz v4, :cond_1d

    .line 592
    .line 593
    goto :goto_a

    .line 594
    :cond_1d
    instance-of v4, v0, Lׅ/rg1;

    .line 595
    .line 596
    if-eqz v4, :cond_24

    .line 597
    .line 598
    and-int/lit8 v4, p1, 0x1

    .line 599
    .line 600
    if-eqz v4, :cond_1e

    .line 601
    .line 602
    move-object v4, v0

    .line 603
    check-cast v4, Lׅ/rg1;

    .line 604
    .line 605
    invoke-virtual {v5, v4}, Lׅ/eh1;->hasEntityLoaded(Lׅ/rg1;)Z

    .line 606
    .line 607
    .line 608
    move-result v4

    .line 609
    if-nez v4, :cond_1e

    .line 610
    .line 611
    goto :goto_d

    .line 612
    :cond_1e
    :goto_a
    instance-of v4, v0, Lׅ/hh1;

    .line 613
    .line 614
    if-eqz v4, :cond_1f

    .line 615
    .line 616
    check-cast v0, Lׅ/rg1;

    .line 617
    .line 618
    invoke-virtual {v5, v0}, Lׅ/eh1;->hasEntityLoaded(Lׅ/rg1;)Z

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    if-nez v0, :cond_1f

    .line 623
    .line 624
    invoke-virtual {v5}, Lׅ/eh1;->reloadCurrentTrack()V

    .line 625
    .line 626
    .line 627
    const/4 v0, 0x0

    .line 628
    const/4 v6, 0x0

    .line 629
    invoke-virtual {v2, v6, v0}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 630
    .line 631
    .line 632
    move-result v0

    .line 633
    if-eqz v0, :cond_20

    .line 634
    .line 635
    goto :goto_d

    .line 636
    :cond_1f
    const/4 v6, 0x0

    .line 637
    :cond_20
    const-string v0, "msg_app_data_changed"

    .line 638
    .line 639
    invoke-virtual {v2, v3, v6, v3, v0}, Lׅ/o11;->O(ZZZLjava/lang/String;)V

    .line 640
    .line 641
    .line 642
    return-void

    .line 643
    :cond_21
    :goto_b
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 644
    .line 645
    invoke-virtual {v4}, Lׅ/s01;->Х()Lׅ/t11;

    .line 646
    .line 647
    .line 648
    move-result-object v6

    .line 649
    if-eqz v6, :cond_24

    .line 650
    .line 651
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H:Lcom/maxmpz/widget/StateBus;

    .line 652
    .line 653
    const v5, 0x7f0d00bd

    .line 654
    .line 655
    .line 656
    invoke-interface {v4, v5}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v4

    .line 660
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 661
    .line 662
    invoke-virtual {v5}, Lׅ/o11;->Х()Lׅ/m22;

    .line 663
    .line 664
    .line 665
    move-result-object v5

    .line 666
    iget-object v7, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 667
    .line 668
    iget v7, v7, Lׅ/z01;->р:I

    .line 669
    .line 670
    if-eqz v2, :cond_22

    .line 671
    .line 672
    invoke-virtual {v6, v5, v7, v4, v3}, Lׅ/t11;->k(Lׅ/m22;ILjava/lang/String;Z)V

    .line 673
    .line 674
    .line 675
    return-void

    .line 676
    :cond_22
    instance-of v0, v0, Lׅ/vh1;

    .line 677
    .line 678
    if-eqz v0, :cond_24

    .line 679
    .line 680
    iget-object v2, v6, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 681
    .line 682
    iget-object v0, v6, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 683
    .line 684
    monitor-enter v2

    .line 685
    :try_start_0
    iget-object v3, v2, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 686
    .line 687
    if-eqz v3, :cond_23

    .line 688
    .line 689
    iget-wide v4, v3, Lׅ/yi1;->B:J

    .line 690
    .line 691
    iget-boolean v3, v3, Lׅ/yi1;->А:Z

    .line 692
    .line 693
    invoke-virtual {v2, v0, v4, v5, v3}, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->О(Lׅ/d51;JZ)V

    .line 694
    .line 695
    .line 696
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 697
    iget-object v5, v6, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 698
    .line 699
    const/4 v8, 0x0

    .line 700
    const/4 v9, 0x0

    .line 701
    const v7, 0x7f0d00f5

    .line 702
    .line 703
    .line 704
    move-object v10, v6

    .line 705
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 706
    .line 707
    .line 708
    return-void

    .line 709
    :catchall_0
    move-exception v0

    .line 710
    goto :goto_c

    .line 711
    :cond_23
    :try_start_1
    monitor-exit v2

    .line 712
    return-void

    .line 713
    :goto_c
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 714
    throw v0

    .line 715
    :cond_24
    :goto_d
    return-void
.end method

.method public final X()Z
    .locals 7

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->v:J

    .line 6
    .line 7
    const-wide/16 v4, 0x0

    .line 8
    .line 9
    cmp-long v6, v2, v4

    .line 10
    .line 11
    if-eqz v6, :cond_0

    .line 12
    .line 13
    sub-long v2, v0, v2

    .line 14
    .line 15
    const-wide/16 v4, 0xc8

    .line 16
    .line 17
    cmp-long v6, v2, v4

    .line 18
    .line 19
    if-gez v6, :cond_0

    .line 20
    .line 21
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->v:J

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->v:J

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public final a(Ljava/lang/String;Z)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/s01;->A:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v2

    .line 12
    :goto_0
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const-string p1, "PlayerServiceCore"

    .line 16
    .line 17
    const-string p2, "!mPipeline"

    .line 18
    .line 19
    invoke-static {p1, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 24
    .line 25
    iget-object v4, v3, Lׅ/o11;->у:Lׅ/q11;

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    iget-object v3, v3, Lׅ/o11;->y:Lׅ/q11;

    .line 31
    .line 32
    if-eqz v3, :cond_b

    .line 33
    .line 34
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 35
    .line 36
    .line 37
    const-string v3, "PlayerServiceCore"

    .line 38
    .line 39
    new-instance v4, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v5, "resumeCore source="

    .line 42
    .line 43
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v3, p1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    sget-object v3, Lׅ/p20;->f:Lׅ/pt1;

    .line 62
    .line 63
    iget v3, v3, Lׅ/zf0;->А:I

    .line 64
    .line 65
    const/4 v4, 0x1

    .line 66
    if-lez v3, :cond_3

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    const/4 v3, 0x0

    .line 71
    :goto_2
    if-eqz v3, :cond_4

    .line 72
    .line 73
    iget-object v5, p1, Lׅ/ju;->О:Lׅ/m31;

    .line 74
    .line 75
    iget-object v5, v5, Lׅ/m31;->Р:Lׅ/w82;

    .line 76
    .line 77
    iget-boolean v5, v5, Lׅ/w82;->y:Z

    .line 78
    .line 79
    if-nez v5, :cond_7

    .line 80
    .line 81
    sget-boolean v5, Lׅ/ku;->В:Z

    .line 82
    .line 83
    if-eqz v5, :cond_7

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    iget-object v5, p1, Lׅ/ju;->О:Lׅ/m31;

    .line 87
    .line 88
    iget-object v5, v5, Lׅ/m31;->Р:Lׅ/w82;

    .line 89
    .line 90
    sget-object v6, Lׅ/w82;->p:Lׅ/w82;

    .line 91
    .line 92
    if-ne v5, v6, :cond_7

    .line 93
    .line 94
    :goto_3
    iget-object v5, p1, Lׅ/ju;->х:Ljava/lang/Object;

    .line 95
    .line 96
    monitor-enter v5

    .line 97
    :try_start_0
    iget v6, p1, Lׅ/ju;->X:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    .line 99
    monitor-exit v5

    .line 100
    if-ltz v6, :cond_7

    .line 101
    .line 102
    invoke-virtual {p1}, Lׅ/ju;->х()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-gtz v5, :cond_5

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    iget-object v5, p1, Lׅ/ju;->С:Lׅ/u82;

    .line 110
    .line 111
    invoke-interface {v5}, Lׅ/u82;->Х()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    invoke-virtual {p1, v6}, Lׅ/ju;->Н(I)I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    sub-int v6, v5, v6

    .line 120
    .line 121
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-gt v6, v3, :cond_6

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    invoke-virtual {p1, v5}, Lׅ/ju;->K(I)I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    const/16 v5, 0xe1

    .line 133
    .line 134
    invoke-virtual {p1, v3, v5, v2}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :catchall_0
    move-exception p1

    .line 139
    monitor-exit v5

    .line 140
    throw p1

    .line 141
    :cond_7
    :goto_4
    if-eqz p2, :cond_8

    .line 142
    .line 143
    const/4 p1, 0x6

    .line 144
    goto :goto_5

    .line 145
    :cond_8
    const/4 p1, 0x1

    .line 146
    :goto_5
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h(I)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 150
    .line 151
    invoke-virtual {p1}, Lׅ/zz0;->A()V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 155
    .line 156
    iget-object p1, p1, Lׅ/s01;->А:Lׅ/yx;

    .line 157
    .line 158
    iget-object p1, p1, Lׅ/yx;->A:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p1, Lׅ/j11;

    .line 161
    .line 162
    invoke-virtual {p1}, Lׅ/j11;->X()Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-eqz p2, :cond_9

    .line 167
    .line 168
    const/4 p2, 0x2

    .line 169
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 170
    .line 171
    .line 172
    :cond_9
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 173
    .line 174
    if-eqz p1, :cond_a

    .line 175
    .line 176
    invoke-virtual {p1}, Lׅ/q01;->x()V

    .line 177
    .line 178
    .line 179
    :cond_a
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 180
    .line 181
    iput v1, p1, Lׅ/c01;->K:I

    .line 182
    .line 183
    invoke-virtual {p1}, Lׅ/c01;->X()V

    .line 184
    .line 185
    .line 186
    return v4

    .line 187
    :cond_b
    return v1
.end method

.method public final b(ZZLjava/lang/String;)Z
    .locals 10

    .line 1
    sget-boolean v0, Lׅ/s8;->А:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_c

    .line 5
    .line 6
    sget-boolean v0, Lׅ/s8;->A:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 17
    .line 18
    iput-boolean v1, v2, Lׅ/o11;->Р:Z

    .line 19
    .line 20
    const/4 v9, 0x1

    .line 21
    iput v9, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 22
    .line 23
    const/4 v3, 0x3

    .line 24
    if-ne v0, v3, :cond_1

    .line 25
    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :cond_1
    if-nez p2, :cond_2

    .line 29
    .line 30
    if-ne v0, v9, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    invoke-virtual {p0, p3, p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->a(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-nez p2, :cond_3

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    iget-object p2, v2, Lׅ/o11;->B:Lׅ/s01;

    .line 41
    .line 42
    invoke-virtual {p2}, Lׅ/s01;->y()Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    if-nez p3, :cond_4

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_4
    iget-object p3, v2, Lׅ/o11;->X:Lׅ/eh1;

    .line 50
    .line 51
    if-nez p3, :cond_5

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_5
    iget-object v3, v2, Lׅ/o11;->y:Lׅ/q11;

    .line 55
    .line 56
    iget-object v4, v2, Lׅ/o11;->у:Lׅ/q11;

    .line 57
    .line 58
    if-nez v3, :cond_b

    .line 59
    .line 60
    iget-object p2, p2, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 61
    .line 62
    if-eqz p2, :cond_7

    .line 63
    .line 64
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O()Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-ne p2, v9, :cond_7

    .line 69
    .line 70
    if-eqz v4, :cond_6

    .line 71
    .line 72
    iget-object p2, v4, Lׅ/q11;->В:Lׅ/m22;

    .line 73
    .line 74
    iget-boolean p2, p2, Lׅ/m22;->W:Z

    .line 75
    .line 76
    if-nez p2, :cond_b

    .line 77
    .line 78
    :cond_6
    if-nez v0, :cond_b

    .line 79
    .line 80
    :cond_7
    if-eqz v4, :cond_8

    .line 81
    .line 82
    invoke-virtual {v4}, Lׅ/q11;->В()V

    .line 83
    .line 84
    .line 85
    const/4 p2, 0x0

    .line 86
    iput-object p2, v2, Lׅ/o11;->у:Lׅ/q11;

    .line 87
    .line 88
    :cond_8
    invoke-virtual {p3}, Lׅ/eh1;->hasSomething()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-nez p2, :cond_a

    .line 93
    .line 94
    invoke-virtual {v2, v9}, Lׅ/o11;->A(Z)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_9

    .line 99
    .line 100
    iget-object p2, v2, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 101
    .line 102
    const-string p3, "ensurePipelineLoadedResumed"

    .line 103
    .line 104
    invoke-virtual {p2, p3, p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->a(Ljava/lang/String;Z)Z

    .line 105
    .line 106
    .line 107
    return v9

    .line 108
    :cond_9
    const-string p1, "PSTrackManager"

    .line 109
    .line 110
    const-string p2, "ensurePipelineLoadedResumed can\'t resume - nothing to play"

    .line 111
    .line 112
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    :goto_0
    const/4 p1, 0x7

    .line 116
    invoke-static {v2, v1, v1, p1}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 117
    .line 118
    .line 119
    return v1

    .line 120
    :cond_a
    const/4 v7, 0x0

    .line 121
    const-string v8, "ensurePipelineLoadedResumed"

    .line 122
    .line 123
    const/4 v3, 0x1

    .line 124
    const/4 v4, 0x1

    .line 125
    const/4 v5, 0x0

    .line 126
    const/4 v6, 0x0

    .line 127
    invoke-virtual/range {v2 .. v8}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 128
    .line 129
    .line 130
    :cond_b
    :goto_1
    return v9

    .line 131
    :cond_c
    :goto_2
    return v1
.end method

.method public final c(Ljava/lang/String;Landroid/content/Intent;)V
    .locals 9

    .line 1
    const-string v0, "API: invalid command="

    .line 2
    .line 3
    const-string v1, "ACTION_API_COMMAND cmd="

    .line 4
    .line 5
    const-string v2, "PlayerServiceCore"

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    :cond_0
    move-object v8, p2

    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_1
    :try_start_0
    const-string v3, "com.maxmpz.audioplayer.API_COMMAND"

    .line 19
    .line 20
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    invoke-static {p2}, Lׅ/s21;->M(Landroid/content/Intent;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const-string v0, "pak"

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, "  intent="

    .line 51
    .line 52
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception v0

    .line 67
    move-object p1, v0

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    :goto_0
    const-string v0, "ACTION_API_COMMAND "

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    invoke-virtual {p0, p1, p2, v1, v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    const-string v1, "android.media.action.MEDIA_PLAY_FROM_SEARCH"

    .line 77
    .line 78
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 85
    .line 86
    const v0, 0x7f0d0037

    .line 87
    .line 88
    .line 89
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const/4 v6, 0x0

    .line 94
    const/4 v7, 0x0

    .line 95
    const v5, 0x7f0d0083

    .line 96
    .line 97
    .line 98
    move-object v4, p0

    .line 99
    move-object v8, p2

    .line 100
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_4
    move-object v8, p2

    .line 105
    invoke-virtual {v8}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance p2, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v0, " "

    .line 122
    .line 123
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :goto_1
    const-string p2, "failed to process command"

    .line 138
    .line 139
    invoke-static {v2, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :goto_2
    invoke-static {v8}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const-string p2, "processIntentCommandImpl FAIL !action intent="

    .line 148
    .line 149
    invoke-static {p2, p1, v2}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final d()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 2
    .line 3
    const-string v1, "com.maxmpz.audioplayer/plugin.milk"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const v2, 0x7f0d015f

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    const/4 v6, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    :goto_0
    monitor-enter v1

    .line 31
    :try_start_0
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->x:Z

    .line 32
    .line 33
    if-eq v6, v0, :cond_1

    .line 34
    .line 35
    iput-boolean v6, v1, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->x:Z

    .line 36
    .line 37
    iget v3, v1, Lׅ/jg0;->A:I

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v4, 0x2

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    move-object v2, p0

    .line 45
    invoke-interface/range {v2 .. v9}, Lׅ/d51;->В(IIIIIII)Z

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    :goto_1
    monitor-exit v1

    .line 52
    return-void

    .line 53
    :goto_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v0

    .line 55
    :cond_2
    return-void
.end method

.method public final e(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/n11;->А()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 20
    .line 21
    iput-boolean v0, v1, Lׅ/o11;->Р:Z

    .line 22
    .line 23
    iget-object v2, v1, Lׅ/o11;->B:Lׅ/s01;

    .line 24
    .line 25
    iget-boolean v3, v2, Lׅ/s01;->A:Z

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    iget-object v2, v2, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v2, 0x0

    .line 33
    :goto_0
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v2, 0x1

    .line 37
    const/4 v3, 0x6

    .line 38
    invoke-static {v1, v2, v0, v3}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 39
    .line 40
    .line 41
    :goto_1
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/c01;->Х()V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final f()J
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->z:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-wide v2

    .line 10
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    sub-long/2addr v4, v0

    .line 15
    const v0, 0xafc8

    .line 16
    .line 17
    .line 18
    int-to-long v0, v0

    .line 19
    sub-long/2addr v0, v4

    .line 20
    cmp-long v4, v0, v2

    .line 21
    .line 22
    if-lez v4, :cond_1

    .line 23
    .line 24
    return-wide v0

    .line 25
    :cond_1
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->z:J

    .line 26
    .line 27
    return-wide v2
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 10

    .line 1
    const v0, 0x7f0d0307

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-ne p2, v0, :cond_8

    .line 8
    .line 9
    if-ne p3, v3, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    sget-boolean p2, Lׅ/p31;->B:Z

    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    sget-object p2, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 27
    .line 28
    invoke-virtual {p2}, Lׅ/s01;->X()Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    const/4 p3, 0x3

    .line 35
    invoke-virtual {p2, v2, p3, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С(III)Z

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iget-object p3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter p3

    .line 45
    :try_start_0
    iget-object p4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 46
    .line 47
    monitor-exit p3

    .line 48
    if-eqz p4, :cond_2

    .line 49
    .line 50
    iput-boolean p1, p4, Lׅ/u10;->s:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    const/4 p3, 0x6

    .line 55
    invoke-virtual {p4, p3}, Landroid/os/Handler;->removeMessages(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p4, p3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-virtual {p4, p3}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 63
    .line 64
    .line 65
    :cond_2
    if-nez p1, :cond_3

    .line 66
    .line 67
    sget-object p3, Lׅ/p20;->b2:Lׅ/mt1;

    .line 68
    .line 69
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 70
    .line 71
    if-eqz p3, :cond_3

    .line 72
    .line 73
    const-string p3, "pause_on_screen_off"

    .line 74
    .line 75
    const-string p4, "PAUSE"

    .line 76
    .line 77
    invoke-static {v3, p3, p4, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р:Lcom/maxmpz/widget/MsgBus;

    .line 81
    .line 82
    const/4 v8, 0x0

    .line 83
    const-string v9, "pause_on_screen_off"

    .line 84
    .line 85
    const/4 v5, 0x0

    .line 86
    const v6, 0x7f0d00cc

    .line 87
    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    if-ne p2, v3, :cond_7

    .line 94
    .line 95
    sget-object p2, Lׅ/p20;->k0:Lׅ/mt1;

    .line 96
    .line 97
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 98
    .line 99
    if-eqz p2, :cond_7

    .line 100
    .line 101
    iget-object p2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 102
    .line 103
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 104
    .line 105
    const/16 p4, 0x1f

    .line 106
    .line 107
    if-lt p3, p4, :cond_4

    .line 108
    .line 109
    sget p5, Lׅ/da0;->х:I

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 113
    .line 114
    .line 115
    move-result-wide v0

    .line 116
    sget-wide v4, Lׅ/da0;->A:J

    .line 117
    .line 118
    sub-long/2addr v0, v4

    .line 119
    const-wide/16 v4, 0x2710

    .line 120
    .line 121
    cmp-long p5, v0, v4

    .line 122
    .line 123
    if-gez p5, :cond_5

    .line 124
    .line 125
    return-void

    .line 126
    :cond_5
    :goto_1
    new-instance p5, Landroid/content/Intent;

    .line 127
    .line 128
    const-class v0, Lcom/maxmpz/audioplayer/MainActivity;

    .line 129
    .line 130
    invoke-direct {p5, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 131
    .line 132
    .line 133
    const/high16 v0, 0x34000000

    .line 134
    .line 135
    invoke-virtual {p5, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 136
    .line 137
    .line 138
    const-string v0, "ls"

    .line 139
    .line 140
    invoke-virtual {p5, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 141
    .line 142
    .line 143
    const-string v0, "screen_on"

    .line 144
    .line 145
    invoke-virtual {p5, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 146
    .line 147
    .line 148
    if-lt p3, p4, :cond_6

    .line 149
    .line 150
    const/high16 v2, 0x2000000

    .line 151
    .line 152
    :cond_6
    const/high16 p1, 0x8000000

    .line 153
    .line 154
    or-int/2addr p1, v2

    .line 155
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    const/16 p4, 0x2710

    .line 160
    .line 161
    invoke-static {p2, p4, p5, p1, p3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    :try_start_1
    invoke-virtual {p1}, Landroid/app/PendingIntent;->send()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    move-object p1, v0

    .line 171
    const-string p2, "LockScreenHelper"

    .line 172
    .line 173
    const-string p3, ""

    .line 174
    .line 175
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_7
    :goto_2
    move-object p3, p0

    .line 180
    goto/16 :goto_6

    .line 181
    .line 182
    :catchall_1
    move-exception v0

    .line 183
    move-object p1, v0

    .line 184
    monitor-exit p3

    .line 185
    throw p1

    .line 186
    :cond_8
    const v0, 0x7f0d00e3

    .line 187
    .line 188
    .line 189
    if-ne p2, v0, :cond_9

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_9
    const v0, 0x7f0d00e1

    .line 193
    .line 194
    .line 195
    if-ne p2, v0, :cond_b

    .line 196
    .line 197
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 198
    .line 199
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 200
    .line 201
    .line 202
    move-result p2

    .line 203
    instance-of p3, p5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 204
    .line 205
    if-eqz p3, :cond_a

    .line 206
    .line 207
    move-object v1, p5

    .line 208
    check-cast v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 209
    .line 210
    :cond_a
    iget-object p3, p1, Lׅ/ju;->C:Lׅ/h11;

    .line 211
    .line 212
    new-instance p5, Lׅ/fu;

    .line 213
    .line 214
    invoke-direct {p5, p1, p2, p4, v1}, Lׅ/fu;-><init>(Lׅ/ju;FILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p3, p5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_b
    const v0, 0x7f0d00e2

    .line 222
    .line 223
    .line 224
    if-ne p2, v0, :cond_d

    .line 225
    .line 226
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 227
    .line 228
    if-ne p3, v3, :cond_c

    .line 229
    .line 230
    const/4 v2, 0x1

    .line 231
    :cond_c
    iget-object p2, p1, Lׅ/ju;->C:Lׅ/h11;

    .line 232
    .line 233
    new-instance p3, Lׅ/pa;

    .line 234
    .line 235
    invoke-direct {p3, p1, v2, p4}, Lׅ/pa;-><init>(Lׅ/ju;ZI)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :cond_d
    const v0, 0x7f0d0305

    .line 243
    .line 244
    .line 245
    if-ne p2, v0, :cond_e

    .line 246
    .line 247
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 248
    .line 249
    invoke-virtual {p1}, Lׅ/ju;->А()V

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :cond_e
    const v0, 0x7f0d0048

    .line 254
    .line 255
    .line 256
    const v1, 0x7f0d0046

    .line 257
    .line 258
    .line 259
    if-eq p2, v1, :cond_f

    .line 260
    .line 261
    if-ne p2, v0, :cond_10

    .line 262
    .line 263
    :cond_f
    move v4, p3

    .line 264
    move v5, p4

    .line 265
    move-object p3, p0

    .line 266
    goto/16 :goto_3

    .line 267
    .line 268
    :cond_10
    const v0, 0x7f0d03d8

    .line 269
    .line 270
    .line 271
    if-ne p2, v0, :cond_11

    .line 272
    .line 273
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 274
    .line 275
    const v3, 0x7f0d02c8

    .line 276
    .line 277
    .line 278
    move-object v2, p0

    .line 279
    move v4, p3

    .line 280
    move v5, p4

    .line 281
    move-object v6, p5

    .line 282
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    move-object p3, v2

    .line 286
    iget-object p1, p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 287
    .line 288
    invoke-virtual {p1, p2, v4, v5, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :cond_11
    move v4, p3

    .line 297
    move v5, p4

    .line 298
    move-object v6, p5

    .line 299
    move-object p3, p0

    .line 300
    const p4, 0x7f0d054f

    .line 301
    .line 302
    .line 303
    if-ne p2, p4, :cond_12

    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_12
    iget-object p4, p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р:Lcom/maxmpz/widget/MsgBus;

    .line 307
    .line 308
    if-eq p1, p4, :cond_13

    .line 309
    .line 310
    const p1, 0x7f0d04e5

    .line 311
    .line 312
    .line 313
    if-eq p2, p1, :cond_13

    .line 314
    .line 315
    const p1, 0x7f0d03c4

    .line 316
    .line 317
    .line 318
    if-eq p2, p1, :cond_13

    .line 319
    .line 320
    const p1, 0x7f0d0049

    .line 321
    .line 322
    .line 323
    if-eq p2, p1, :cond_13

    .line 324
    .line 325
    const p1, 0x7f0d0044

    .line 326
    .line 327
    .line 328
    if-eq p2, p1, :cond_13

    .line 329
    .line 330
    const p1, 0x7f0d0043

    .line 331
    .line 332
    .line 333
    if-eq p2, p1, :cond_13

    .line 334
    .line 335
    const p1, 0x7f0d004a

    .line 336
    .line 337
    .line 338
    if-eq p2, p1, :cond_13

    .line 339
    .line 340
    const p1, 0x7f0d0227

    .line 341
    .line 342
    .line 343
    if-eq p2, p1, :cond_13

    .line 344
    .line 345
    const p1, 0x7f0d022f

    .line 346
    .line 347
    .line 348
    if-eq p2, p1, :cond_13

    .line 349
    .line 350
    const p1, 0x7f0d0310

    .line 351
    .line 352
    .line 353
    if-eq p2, p1, :cond_13

    .line 354
    .line 355
    const p1, 0x7f0d03c5

    .line 356
    .line 357
    .line 358
    if-ne p2, p1, :cond_17

    .line 359
    .line 360
    :cond_13
    iget-object p1, p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 361
    .line 362
    invoke-virtual {p1, p2, v4, v5, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 367
    .line 368
    .line 369
    return-void

    .line 370
    :goto_3
    iget-object p1, p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 371
    .line 372
    iget-boolean p4, p1, Lׅ/o11;->р:Z

    .line 373
    .line 374
    if-eqz p4, :cond_14

    .line 375
    .line 376
    goto :goto_6

    .line 377
    :cond_14
    iget-boolean p4, p1, Lׅ/o11;->P:Z

    .line 378
    .line 379
    xor-int/lit8 p5, p4, 0x1

    .line 380
    .line 381
    if-ne v4, v3, :cond_15

    .line 382
    .line 383
    const/4 v4, 0x1

    .line 384
    goto :goto_4

    .line 385
    :cond_15
    const/4 v4, 0x0

    .line 386
    :goto_4
    const/high16 v6, 0x20000

    .line 387
    .line 388
    and-int/2addr v5, v6

    .line 389
    if-eqz v5, :cond_16

    .line 390
    .line 391
    const/4 v5, 0x1

    .line 392
    goto :goto_5

    .line 393
    :cond_16
    const/4 v5, 0x0

    .line 394
    :goto_5
    if-ne p2, v1, :cond_18

    .line 395
    .line 396
    if-nez p4, :cond_1a

    .line 397
    .line 398
    :cond_17
    :goto_6
    return-void

    .line 399
    :cond_18
    if-ne p2, v0, :cond_1a

    .line 400
    .line 401
    if-nez v4, :cond_19

    .line 402
    .line 403
    if-eqz v5, :cond_1a

    .line 404
    .line 405
    :cond_19
    const/4 v2, 0x1

    .line 406
    :cond_1a
    iget-object p4, p1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 407
    .line 408
    iget-object p4, p4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 409
    .line 410
    invoke-static {p4, p2}, Lׅ/h0;->O(Landroid/content/Context;I)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object p2

    .line 414
    invoke-virtual {p1, v2, p5, v2, p2}, Lׅ/o11;->O(ZZZLjava/lang/String;)V

    .line 415
    .line 416
    .line 417
    return-void
.end method

.method public final p(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/s01;->B:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    invoke-virtual {v0, p1}, Lׅ/s01;->H(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    iput-boolean v2, v0, Lׅ/s01;->A:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    monitor-exit v1

    .line 18
    const/4 v1, 0x0

    .line 19
    iput-boolean v1, v0, Lׅ/s01;->K:Z

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lׅ/s01;->K(Lׅ/m31;)Lׅ/n31;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/s01;->В(Z)V

    .line 33
    .line 34
    .line 35
    sget-object v3, Lׅ/p20;->t:Lׅ/pt1;

    .line 36
    .line 37
    iget v3, v3, Lׅ/zf0;->А:I

    .line 38
    .line 39
    sget-object v4, Lׅ/p20;->u:Lׅ/pt1;

    .line 40
    .line 41
    iget v4, v4, Lׅ/zf0;->А:I

    .line 42
    .line 43
    sget-object v5, Lׅ/p20;->r:Lׅ/pt1;

    .line 44
    .line 45
    iget v5, v5, Lׅ/zf0;->А:I

    .line 46
    .line 47
    sget-object v6, Lׅ/p20;->s:Lׅ/pt1;

    .line 48
    .line 49
    iget v6, v6, Lׅ/zf0;->А:I

    .line 50
    .line 51
    iget-object v7, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 52
    .line 53
    if-eqz v7, :cond_1

    .line 54
    .line 55
    invoke-virtual {v7, v3, v4, v5, v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->v(IIII)V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v0, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 61
    .line 62
    const v3, 0x7f0d0092

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v3, v1, v1, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d()V

    .line 69
    .line 70
    .line 71
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 72
    .line 73
    iget p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    if-ne p1, v2, :cond_2

    .line 79
    .line 80
    const/4 p1, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    const/4 p1, 0x0

    .line 83
    :goto_1
    iget-object v0, v4, Lׅ/o11;->y:Lׅ/q11;

    .line 84
    .line 85
    const/4 v3, 0x2

    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    iget-object v5, v0, Lׅ/q11;->В:Lׅ/m22;

    .line 89
    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    const/4 v6, 0x1

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    const/4 v6, 0x2

    .line 95
    :goto_2
    iget v7, v0, Lׅ/q11;->А:I

    .line 96
    .line 97
    const/4 v10, 0x1

    .line 98
    const-string v11, "handleOnPipelineCreated"

    .line 99
    .line 100
    const/4 v8, 0x0

    .line 101
    const/4 v9, 0x0

    .line 102
    invoke-virtual/range {v4 .. v11}, Lׅ/o11;->p(Lׅ/m22;IIIIZLjava/lang/String;)I

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_4
    iget-object v0, v4, Lׅ/o11;->у:Lׅ/q11;

    .line 107
    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    iget-object v5, v0, Lׅ/q11;->В:Lׅ/m22;

    .line 111
    .line 112
    if-eqz p1, :cond_5

    .line 113
    .line 114
    const/4 v6, 0x1

    .line 115
    goto :goto_3

    .line 116
    :cond_5
    const/4 v6, 0x2

    .line 117
    :goto_3
    iget v7, v0, Lׅ/q11;->А:I

    .line 118
    .line 119
    const/4 v10, 0x1

    .line 120
    const-string v11, "handleOnPipelineCreated"

    .line 121
    .line 122
    const/4 v8, 0x0

    .line 123
    const/4 v9, 0x0

    .line 124
    invoke-virtual/range {v4 .. v11}, Lׅ/o11;->p(Lׅ/m22;IIIIZLjava/lang/String;)I

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    invoke-virtual {v4, v1}, Lׅ/o11;->A(Z)Z

    .line 129
    .line 130
    .line 131
    :goto_4
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 132
    .line 133
    iget-object v0, p1, Lׅ/s01;->x:Lׅ/r01;

    .line 134
    .line 135
    if-eqz v0, :cond_a

    .line 136
    .line 137
    const/4 v2, 0x0

    .line 138
    iput-object v2, p1, Lׅ/s01;->x:Lׅ/r01;

    .line 139
    .line 140
    iget-object p1, p1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 141
    .line 142
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р:Lcom/maxmpz/widget/MsgBus;

    .line 143
    .line 144
    iget-boolean v2, v0, Lׅ/r01;->А:Z

    .line 145
    .line 146
    iget-boolean v3, v0, Lׅ/r01;->A:Z

    .line 147
    .line 148
    if-eqz v3, :cond_7

    .line 149
    .line 150
    const/16 v3, 0x1000

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_7
    const/4 v3, 0x0

    .line 154
    :goto_5
    or-int/2addr v2, v3

    .line 155
    iget-boolean v3, v0, Lׅ/r01;->х:Z

    .line 156
    .line 157
    if-eqz v3, :cond_8

    .line 158
    .line 159
    const/16 v3, 0x2000

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_8
    const/4 v3, 0x0

    .line 163
    :goto_6
    or-int/2addr v2, v3

    .line 164
    iget-object v3, v0, Lׅ/r01;->B:Lׅ/lz0;

    .line 165
    .line 166
    if-nez v3, :cond_9

    .line 167
    .line 168
    iget-object v3, v0, Lׅ/r01;->В:Ljava/lang/String;

    .line 169
    .line 170
    :cond_9
    const v0, 0x7f0d00d2

    .line 171
    .line 172
    .line 173
    invoke-interface {p1, v0, v2, v1, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_a
    return-void

    .line 177
    :catchall_0
    move-exception v0

    .line 178
    move-object p1, v0

    .line 179
    monitor-exit v1

    .line 180
    throw p1
.end method

.method public final x()Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->z:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->z:J

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0
.end method

.method public final y(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/o11;->Н:Z

    .line 4
    .line 5
    if-nez v0, :cond_8

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p1, v0, :cond_8

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 11
    .line 12
    iget-boolean p1, p1, Lׅ/t01;->Х:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    sget-object p1, Lׅ/u01;->e:Lׅ/gh;

    .line 19
    .line 20
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 28
    .line 29
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 30
    .line 31
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {p1}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eq v1, v2, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const-string v1, "ErrorReporter"

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lcom/maxmpz/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lׅ/l00;

    .line 55
    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const-wide/16 v2, 0x0

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {p1}, Lׅ/l00;->B()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    new-instance v4, Ljava/io/File;

    .line 68
    .line 69
    const-string v5, "registered.stacktrace"

    .line 70
    .line 71
    invoke-direct {v4, p1, v5}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/io/File;->lastModified()J

    .line 75
    .line 76
    .line 77
    move-result-wide v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    const-string v4, ""

    .line 81
    .line 82
    invoke-static {v1, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 83
    .line 84
    .line 85
    :cond_4
    move-wide v4, v2

    .line 86
    :goto_0
    cmp-long p1, v4, v2

    .line 87
    .line 88
    if-eqz p1, :cond_5

    .line 89
    .line 90
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 91
    .line 92
    .line 93
    move-result-wide v1

    .line 94
    sub-long/2addr v1, v4

    .line 95
    const-wide/32 v3, 0xdbba0

    .line 96
    .line 97
    .line 98
    cmp-long p1, v1, v3

    .line 99
    .line 100
    if-lez p1, :cond_7

    .line 101
    .line 102
    :cond_5
    const-string p1, "PSKillerDetector"

    .line 103
    .line 104
    const-string v1, "detectPossibleTaskKilling playingState=STATE_PLAYING on first load, killed previously?"

    .line 105
    .line 106
    invoke-static {p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    new-instance p1, Lׅ/f01;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р:Lcom/maxmpz/widget/StateBus;

    .line 112
    .line 113
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->о:Lׅ/e01;

    .line 114
    .line 115
    invoke-direct {p1, v1, v2}, Lׅ/f01;-><init>(Lcom/maxmpz/widget/StateBus;Landroid/os/Handler;)V

    .line 116
    .line 117
    .line 118
    const v3, 0x7f0d015f

    .line 119
    .line 120
    .line 121
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-lez v1, :cond_6

    .line 126
    .line 127
    const-wide/16 v3, 0x1f4

    .line 128
    .line 129
    invoke-virtual {v2, p1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_6
    move-object v0, p1

    .line 134
    :cond_7
    :goto_1
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->n:Lׅ/f01;

    .line 135
    .line 136
    :cond_8
    :goto_2
    return-void
.end method

.method public final А(Landroid/content/Intent;IZ)V
    .locals 1

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-string p3, "beep"

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, p3, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    :goto_0
    sget-object p1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p1, p2}, Lׅ/i01;->B(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final В(IIIIIII)Z
    .locals 10

    .line 1
    const-string v0, "queueMessage pluginID="

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    const-string p3, "PlayerServiceCore"

    .line 11
    .line 12
    new-instance p4, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, " msgID="

    .line 21
    .line 22
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, " when PlayerServices destroyed"

    .line 29
    .line 30
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    monitor-exit v1

    .line 41
    const/4 p1, 0x0

    .line 42
    return p1

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    move-object p1, v0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 47
    .line 48
    iget-object v2, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    move v3, p1

    .line 53
    move v4, p2

    .line 54
    move v5, p3

    .line 55
    move v6, p4

    .line 56
    move v7, p5

    .line 57
    move/from16 v8, p6

    .line 58
    .line 59
    move/from16 v9, p7

    .line 60
    .line 61
    invoke-virtual/range {v2 .. v9}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->В(IIIIIII)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/4 v2, 0x4

    .line 67
    invoke-static {p1, p2, p3, v2}, Lׅ/ww0;->Х(IIII)[I

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/16 p2, 0x8

    .line 72
    .line 73
    aput p4, p1, p2

    .line 74
    .line 75
    const/16 p2, 0x9

    .line 76
    .line 77
    aput p5, p1, p2

    .line 78
    .line 79
    const/16 p2, 0xa

    .line 80
    .line 81
    aput p6, p1, p2

    .line 82
    .line 83
    const/16 p2, 0xb

    .line 84
    .line 85
    aput p7, p1, p2

    .line 86
    .line 87
    iget-object p2, v0, Lׅ/s01;->y:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    :goto_0
    monitor-exit v1

    .line 94
    return p1

    .line 95
    :goto_1
    monitor-exit v1

    .line 96
    throw p1
.end method

.method public final К()I
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/o11;->Н:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0x32

    .line 15
    .line 16
    return v0

    .line 17
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р:Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    const v1, 0x7f0d015f

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-lez v0, :cond_2

    .line 27
    .line 28
    const/16 v0, 0x1c2

    .line 29
    .line 30
    return v0

    .line 31
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public final Н()Lׅ/gk1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->F:Lׅ/gk1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/gk1;

    .line 6
    .line 7
    invoke-direct {v0}, Lׅ/gk1;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->F:Lׅ/gk1;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public final О(ILandroid/content/Intent;ZLjava/lang/String;)V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move/from16 v8, p3

    .line 8
    .line 9
    move-object/from16 v9, p4

    .line 10
    .line 11
    iget-object v10, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->q:Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const/4 v11, 0x0

    .line 14
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 15
    .line 16
    .line 17
    const-string v2, "handlePowerampAPICommand "

    .line 18
    .line 19
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const-string v4, "ts"

    .line 27
    .line 28
    invoke-virtual {v0, v4, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    :goto_0
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const-string v12, "pak"

    .line 40
    .line 41
    invoke-virtual {v0, v12}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v12

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v12, 0x0

    .line 47
    :goto_1
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const-string v13, "src"

    .line 50
    .line 51
    invoke-virtual {v0, v13}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v13

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/4 v13, 0x0

    .line 57
    :goto_2
    const/16 v14, 0x20

    .line 58
    .line 59
    if-nez v12, :cond_3

    .line 60
    .line 61
    if-eqz v13, :cond_6

    .line 62
    .line 63
    :cond_3
    const-string v15, "from "

    .line 64
    .line 65
    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    if-eqz v12, :cond_4

    .line 69
    .line 70
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    :cond_4
    if-eqz v13, :cond_5

    .line 77
    .line 78
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    :cond_5
    cmp-long v12, v4, v2

    .line 85
    .line 86
    if-eqz v12, :cond_6

    .line 87
    .line 88
    const-string v12, " ts="

    .line 89
    .line 90
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v10, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    :cond_6
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    const/16 v15, -0x3e8

    .line 104
    .line 105
    move-wide/from16 v16, v4

    .line 106
    .line 107
    const/4 v4, 0x1

    .line 108
    if-eq v7, v15, :cond_c

    .line 109
    .line 110
    const/16 v15, 0x64

    .line 111
    .line 112
    if-eq v7, v15, :cond_5d

    .line 113
    .line 114
    const/16 v15, 0xc8

    .line 115
    .line 116
    const/4 v14, 0x5

    .line 117
    const/4 v5, -0x1

    .line 118
    if-eq v7, v15, :cond_48

    .line 119
    .line 120
    const v6, 0x7f0d0022

    .line 121
    .line 122
    .line 123
    const v15, 0x7f0d0037

    .line 124
    .line 125
    .line 126
    packed-switch v7, :pswitch_data_0

    .line 127
    .line 128
    .line 129
    const/16 v6, 0xfa

    .line 130
    .line 131
    packed-switch v7, :pswitch_data_1

    .line 132
    .line 133
    .line 134
    sget-boolean v0, Lׅ/p31;->С:Z

    .line 135
    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    const/16 v0, 0x61a8

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_7
    const v0, 0x88b8

    .line 142
    .line 143
    .line 144
    :goto_3
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Х(I)V

    .line 145
    .line 146
    .line 147
    new-instance v0, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    const-string v2, "API: bad cmd="

    .line 150
    .line 151
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    const-string v0, "PlayerServiceCore"

    .line 162
    .line 163
    invoke-static {v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    :goto_4
    move-object/from16 v25, v10

    .line 167
    .line 168
    const/4 v2, 0x0

    .line 169
    :goto_5
    const/16 v16, 0x0

    .line 170
    .line 171
    goto/16 :goto_40

    .line 172
    .line 173
    :pswitch_0
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 174
    .line 175
    invoke-virtual {v2}, Lׅ/s01;->Х()Lׅ/t11;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    if-eqz v2, :cond_c

    .line 180
    .line 181
    if-eqz v0, :cond_c

    .line 182
    .line 183
    const-string v3, "equ"

    .line 184
    .line 185
    invoke-virtual {v0, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-eqz v3, :cond_8

    .line 190
    .line 191
    const-string v3, "equ"

    .line 192
    .line 193
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    invoke-virtual {v2, v3}, Lׅ/t11;->V(Z)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v11, v11}, Lׅ/t11;->F(ZZ)V

    .line 201
    .line 202
    .line 203
    const/4 v3, 0x1

    .line 204
    goto :goto_6

    .line 205
    :cond_8
    const/4 v3, 0x0

    .line 206
    :goto_6
    const-string v5, "tone"

    .line 207
    .line 208
    invoke-virtual {v0, v5}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-eqz v5, :cond_9

    .line 213
    .line 214
    const-string v3, "tone"

    .line 215
    .line 216
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    invoke-virtual {v2, v0}, Lׅ/t11;->i0(Z)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2, v11, v11}, Lׅ/t11;->F(ZZ)V

    .line 224
    .line 225
    .line 226
    const/4 v3, 0x1

    .line 227
    :cond_9
    if-nez v3, :cond_a

    .line 228
    .line 229
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 230
    .line 231
    if-eqz v0, :cond_a

    .line 232
    .line 233
    invoke-virtual {v0, v14}, Landroid/os/Handler;->removeMessages(I)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v14}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    int-to-long v5, v11

    .line 241
    invoke-virtual {v0, v2, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 242
    .line 243
    .line 244
    :cond_a
    move v4, v3

    .line 245
    :cond_b
    :goto_7
    move-object/from16 v25, v10

    .line 246
    .line 247
    const/4 v2, 0x0

    .line 248
    :goto_8
    const/4 v6, 0x0

    .line 249
    goto :goto_5

    .line 250
    :cond_c
    :goto_9
    move-object/from16 v25, v10

    .line 251
    .line 252
    const/16 v16, 0x0

    .line 253
    .line 254
    goto/16 :goto_3f

    .line 255
    .line 256
    :pswitch_1
    if-eqz v0, :cond_c

    .line 257
    .line 258
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 259
    .line 260
    invoke-virtual {v2}, Lׅ/s01;->Х()Lׅ/t11;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    const-string v3, "name"

    .line 265
    .line 266
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    const-string v6, "value"

    .line 271
    .line 272
    const/high16 v8, 0x7fc00000    # Float.NaN

    .line 273
    .line 274
    invoke-virtual {v0, v6, v8}, Landroid/content/Intent;->getFloatExtra(Ljava/lang/String;F)F

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v3, :cond_14

    .line 279
    .line 280
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    if-nez v6, :cond_d

    .line 285
    .line 286
    goto :goto_10

    .line 287
    :cond_d
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 288
    .line 289
    .line 290
    move-result v6

    .line 291
    if-nez v6, :cond_14

    .line 292
    .line 293
    if-eqz v2, :cond_14

    .line 294
    .line 295
    const-string v6, "preamp"

    .line 296
    .line 297
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v6

    .line 301
    if-eqz v6, :cond_e

    .line 302
    .line 303
    invoke-virtual {v2, v0}, Lׅ/t11;->c0(F)Z

    .line 304
    .line 305
    .line 306
    goto :goto_d

    .line 307
    :cond_e
    iget-object v6, v2, Lׅ/t11;->x:Ljava/lang/Object;

    .line 308
    .line 309
    monitor-enter v6

    .line 310
    :try_start_0
    iget-object v8, v2, Lׅ/t11;->P:Lׅ/hq;

    .line 311
    .line 312
    iget-object v8, v8, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 313
    .line 314
    array-length v12, v8

    .line 315
    const/4 v13, 0x0

    .line 316
    :goto_a
    if-ge v13, v12, :cond_10

    .line 317
    .line 318
    aget-object v15, v8, v13

    .line 319
    .line 320
    iget-object v15, v15, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

    .line 321
    .line 322
    invoke-virtual {v3, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v15

    .line 326
    if-eqz v15, :cond_f

    .line 327
    .line 328
    goto :goto_b

    .line 329
    :cond_f
    add-int/lit8 v13, v13, 0x1

    .line 330
    .line 331
    goto :goto_a

    .line 332
    :cond_10
    const/4 v13, -0x1

    .line 333
    :goto_b
    if-eq v13, v5, :cond_11

    .line 334
    .line 335
    invoke-virtual {v2, v13, v0}, Lׅ/t11;->Q(IF)Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-eqz v0, :cond_12

    .line 340
    .line 341
    invoke-virtual {v2, v11, v11}, Lׅ/t11;->F(ZZ)V

    .line 342
    .line 343
    .line 344
    goto :goto_c

    .line 345
    :catchall_0
    move-exception v0

    .line 346
    goto :goto_f

    .line 347
    :cond_11
    const-string v0, "PaDSPIController"

    .line 348
    .line 349
    new-instance v2, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 352
    .line 353
    .line 354
    const-string v5, "bad band name="

    .line 355
    .line 356
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 367
    .line 368
    .line 369
    :cond_12
    :goto_c
    monitor-exit v6

    .line 370
    :goto_d
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 371
    .line 372
    if-eqz v0, :cond_13

    .line 373
    .line 374
    invoke-virtual {v0, v14}, Landroid/os/Handler;->removeMessages(I)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v0, v14}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    const/16 v3, 0x1f4

    .line 382
    .line 383
    int-to-long v5, v3

    .line 384
    invoke-virtual {v0, v2, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 385
    .line 386
    .line 387
    :cond_13
    :goto_e
    const/4 v0, 0x1

    .line 388
    goto :goto_11

    .line 389
    :goto_f
    monitor-exit v6

    .line 390
    throw v0

    .line 391
    :cond_14
    :goto_10
    const/4 v0, 0x0

    .line 392
    :goto_11
    move v4, v0

    .line 393
    goto/16 :goto_7

    .line 394
    .line 395
    :pswitch_2
    if-eqz v0, :cond_15

    .line 396
    .line 397
    const-string v2, "value"

    .line 398
    .line 399
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    goto :goto_12

    .line 404
    :cond_15
    const/4 v0, 0x0

    .line 405
    :goto_12
    if-eqz v0, :cond_c

    .line 406
    .line 407
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    if-nez v0, :cond_16

    .line 412
    .line 413
    goto/16 :goto_9

    .line 414
    .line 415
    :cond_16
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 416
    .line 417
    invoke-virtual {v0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    if-eqz v0, :cond_c

    .line 422
    .line 423
    iget-object v0, v0, Lׅ/t11;->Р:Lׅ/s;

    .line 424
    .line 425
    const-wide/16 v26, 0x0

    .line 426
    .line 427
    const/16 v28, 0x0

    .line 428
    .line 429
    const/16 v21, 0x0

    .line 430
    .line 431
    const-wide/16 v22, 0x0

    .line 432
    .line 433
    const/16 v24, 0xff

    .line 434
    .line 435
    const/16 v25, 0x0

    .line 436
    .line 437
    move-object/from16 v20, v0

    .line 438
    .line 439
    invoke-static/range {v20 .. v28}, Lׅ/s;->C(Lׅ/s;ZJILjava/lang/String;JZ)V

    .line 440
    .line 441
    .line 442
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 443
    .line 444
    if-eqz v0, :cond_b

    .line 445
    .line 446
    invoke-virtual {v0, v14}, Landroid/os/Handler;->removeMessages(I)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0, v14}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    int-to-long v5, v6

    .line 454
    invoke-virtual {v0, v2, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 455
    .line 456
    .line 457
    goto/16 :goto_7

    .line 458
    .line 459
    :pswitch_3
    if-eqz v0, :cond_c

    .line 460
    .line 461
    const-string v5, "id"

    .line 462
    .line 463
    invoke-virtual {v0, v5, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 464
    .line 465
    .line 466
    move-result-wide v12

    .line 467
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 468
    .line 469
    invoke-virtual {v0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    if-eqz v0, :cond_14

    .line 474
    .line 475
    cmp-long v5, v12, v2

    .line 476
    .line 477
    if-eqz v5, :cond_14

    .line 478
    .line 479
    invoke-virtual {v0, v12, v13}, Lׅ/t11;->l(J)V

    .line 480
    .line 481
    .line 482
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 483
    .line 484
    if-eqz v0, :cond_13

    .line 485
    .line 486
    invoke-virtual {v0, v14}, Landroid/os/Handler;->removeMessages(I)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v0, v14}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    int-to-long v5, v6

    .line 494
    invoke-virtual {v0, v2, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 495
    .line 496
    .line 497
    goto :goto_e

    .line 498
    :pswitch_4
    if-eqz v0, :cond_c

    .line 499
    .line 500
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 501
    .line 502
    invoke-virtual {v2}, Lׅ/o11;->Х()Lׅ/m22;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    if-nez v3, :cond_17

    .line 507
    .line 508
    goto/16 :goto_7

    .line 509
    .line 510
    :cond_17
    const-string v8, "rating"

    .line 511
    .line 512
    invoke-virtual {v0, v8, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-ltz v0, :cond_b

    .line 517
    .line 518
    invoke-static {v0, v14}, Ljava/lang/Math;->min(II)I

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    iget-object v2, v2, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 523
    .line 524
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 525
    .line 526
    invoke-static {v2, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    iget-wide v12, v3, Lׅ/m22;->В:J

    .line 531
    .line 532
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    invoke-interface {v2, v6, v0, v11, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    goto/16 :goto_7

    .line 540
    .line 541
    :pswitch_5
    const/16 v0, 0x2710

    .line 542
    .line 543
    invoke-virtual {v1, v0, v11, v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O(IZZ)V

    .line 544
    .line 545
    .line 546
    goto/16 :goto_7

    .line 547
    .line 548
    :pswitch_6
    const/16 v0, 0x2710

    .line 549
    .line 550
    invoke-virtual {v1, v0, v4, v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O(IZZ)V

    .line 551
    .line 552
    .line 553
    goto/16 :goto_7

    .line 554
    .line 555
    :pswitch_7
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 556
    .line 557
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    if-nez v2, :cond_18

    .line 562
    .line 563
    goto/16 :goto_7

    .line 564
    .line 565
    :cond_18
    invoke-virtual {v2}, Lׅ/m22;->р()Z

    .line 566
    .line 567
    .line 568
    move-result v3

    .line 569
    if-eqz v3, :cond_19

    .line 570
    .line 571
    const/4 v14, 0x1

    .line 572
    goto :goto_13

    .line 573
    :cond_19
    invoke-virtual {v2}, Lׅ/m22;->о()Z

    .line 574
    .line 575
    .line 576
    move-result v3

    .line 577
    if-eqz v3, :cond_1a

    .line 578
    .line 579
    const/4 v14, 0x0

    .line 580
    :cond_1a
    :goto_13
    iget-object v0, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 581
    .line 582
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 583
    .line 584
    invoke-static {v0, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    iget-wide v2, v2, Lׅ/m22;->В:J

    .line 589
    .line 590
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-interface {v0, v6, v14, v11, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 595
    .line 596
    .line 597
    goto/16 :goto_7

    .line 598
    .line 599
    :pswitch_8
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X()Z

    .line 600
    .line 601
    .line 602
    move-result v2

    .line 603
    if-nez v2, :cond_c

    .line 604
    .line 605
    if-eqz v0, :cond_c

    .line 606
    .line 607
    const-string v2, "shf"

    .line 608
    .line 609
    const-string v3, "PlayerServiceCore"

    .line 610
    .line 611
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 612
    .line 613
    .line 614
    move-result-object v5

    .line 615
    if-nez v5, :cond_1b

    .line 616
    .line 617
    const-string v2, "null uri"

    .line 618
    .line 619
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 620
    .line 621
    .line 622
    const/4 v2, 0x0

    .line 623
    goto :goto_16

    .line 624
    :cond_1b
    const-string v6, "pos"

    .line 625
    .line 626
    invoke-virtual {v0, v6, v11}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 627
    .line 628
    .line 629
    move-result v6

    .line 630
    mul-int/lit16 v6, v6, 0x3e8

    .line 631
    .line 632
    const-string v8, "paused"

    .line 633
    .line 634
    invoke-virtual {v0, v8, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 635
    .line 636
    .line 637
    move-result v8

    .line 638
    if-eqz v8, :cond_1c

    .line 639
    .line 640
    const/16 v23, 0x2

    .line 641
    .line 642
    goto :goto_14

    .line 643
    :cond_1c
    const/16 v23, 0x1

    .line 644
    .line 645
    :goto_14
    invoke-virtual {v5, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v8

    .line 649
    invoke-virtual {v5}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 650
    .line 651
    .line 652
    move-result-object v5

    .line 653
    const/4 v12, 0x0

    .line 654
    invoke-virtual {v5, v12}, Landroid/net/Uri$Builder;->encodedQuery(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 655
    .line 656
    .line 657
    if-eqz v8, :cond_1e

    .line 658
    .line 659
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 660
    .line 661
    .line 662
    move-result v12

    .line 663
    if-nez v12, :cond_1d

    .line 664
    .line 665
    goto :goto_15

    .line 666
    :cond_1d
    invoke-static {v8}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 667
    .line 668
    .line 669
    move-result v12

    .line 670
    if-eqz v12, :cond_1e

    .line 671
    .line 672
    invoke-virtual {v5, v2, v8}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 673
    .line 674
    .line 675
    :cond_1e
    :goto_15
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 676
    .line 677
    .line 678
    move-result-object v21

    .line 679
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 680
    .line 681
    sget-object v5, Lׅ/p20;->W:Lׅ/mt1;

    .line 682
    .line 683
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 684
    .line 685
    xor-int/lit8 v22, v5, 0x1

    .line 686
    .line 687
    const/16 v26, 0x0

    .line 688
    .line 689
    const-string v27, "handleOpenToPlay"

    .line 690
    .line 691
    const/16 v25, 0x0

    .line 692
    .line 693
    move-object/from16 v20, v2

    .line 694
    .line 695
    move/from16 v24, v6

    .line 696
    .line 697
    invoke-virtual/range {v20 .. v27}, Lׅ/o11;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    move-object/from16 v5, v21

    .line 702
    .line 703
    if-nez v2, :cond_1f

    .line 704
    .line 705
    new-instance v6, Ljava/lang/StringBuilder;

    .line 706
    .line 707
    const-string v8, "failed to play uri="

    .line 708
    .line 709
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 713
    .line 714
    .line 715
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v5

    .line 719
    invoke-static {v3, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 720
    .line 721
    .line 722
    :cond_1f
    :goto_16
    if-eqz v2, :cond_20

    .line 723
    .line 724
    const/4 v2, 0x1

    .line 725
    goto :goto_17

    .line 726
    :cond_20
    const/4 v2, 0x0

    .line 727
    :goto_17
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    if-eqz v0, :cond_21

    .line 732
    .line 733
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v6

    .line 737
    move v4, v2

    .line 738
    goto/16 :goto_4

    .line 739
    .line 740
    :cond_21
    move v4, v2

    .line 741
    goto/16 :goto_7

    .line 742
    .line 743
    :pswitch_9
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 744
    .line 745
    invoke-virtual {v0}, Lׅ/o11;->у()V

    .line 746
    .line 747
    .line 748
    goto/16 :goto_7

    .line 749
    .line 750
    :pswitch_a
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 751
    .line 752
    invoke-virtual {v0}, Lׅ/o11;->y()V

    .line 753
    .line 754
    .line 755
    goto/16 :goto_7

    .line 756
    .line 757
    :pswitch_b
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 758
    .line 759
    if-eqz v0, :cond_22

    .line 760
    .line 761
    const-string v3, "seconds"

    .line 762
    .line 763
    invoke-virtual {v0, v3, v11}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 764
    .line 765
    .line 766
    move-result v3

    .line 767
    goto :goto_18

    .line 768
    :cond_22
    const/4 v3, 0x0

    .line 769
    :goto_18
    if-eqz v0, :cond_23

    .line 770
    .line 771
    const-string v5, "play_to_end"

    .line 772
    .line 773
    invoke-virtual {v0, v5, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 774
    .line 775
    .line 776
    move-result v0

    .line 777
    if-eqz v0, :cond_23

    .line 778
    .line 779
    const/4 v0, 0x1

    .line 780
    goto :goto_19

    .line 781
    :cond_23
    const/4 v0, 0x0

    .line 782
    :goto_19
    invoke-virtual {v2, v3, v0}, Lׅ/jm;->B(IZ)V

    .line 783
    .line 784
    .line 785
    goto/16 :goto_7

    .line 786
    .line 787
    :pswitch_c
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 788
    .line 789
    if-eqz v0, :cond_b

    .line 790
    .line 791
    invoke-static {v1, v5}, Lׅ/u10;->К(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V

    .line 792
    .line 793
    .line 794
    goto/16 :goto_7

    .line 795
    .line 796
    :pswitch_d
    if-eqz v0, :cond_c

    .line 797
    .line 798
    const-string v2, "rel_pos"

    .line 799
    .line 800
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 801
    .line 802
    .line 803
    move-result v2

    .line 804
    if-eqz v2, :cond_25

    .line 805
    .line 806
    const-string v3, "lock"

    .line 807
    .line 808
    invoke-virtual {v0, v3, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    if-lez v2, :cond_24

    .line 813
    .line 814
    const/4 v3, 0x1

    .line 815
    goto :goto_1a

    .line 816
    :cond_24
    const/4 v3, 0x0

    .line 817
    :goto_1a
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 818
    .line 819
    .line 820
    move-result v2

    .line 821
    mul-int/lit16 v2, v2, 0x3e8

    .line 822
    .line 823
    xor-int/2addr v0, v4

    .line 824
    invoke-virtual {v1, v2, v3, v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O(IZZ)V

    .line 825
    .line 826
    .line 827
    goto/16 :goto_9

    .line 828
    .line 829
    :cond_25
    const-string v2, "pos"

    .line 830
    .line 831
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 832
    .line 833
    .line 834
    move-result v0

    .line 835
    if-eq v0, v5, :cond_c

    .line 836
    .line 837
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 838
    .line 839
    mul-int/lit16 v0, v0, 0x3e8

    .line 840
    .line 841
    invoke-virtual {v2, v0, v4}, Lׅ/s01;->P(IZ)V

    .line 842
    .line 843
    .line 844
    goto/16 :goto_7

    .line 845
    .line 846
    :pswitch_e
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 847
    .line 848
    .line 849
    invoke-virtual {v1, v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e(Z)V

    .line 850
    .line 851
    .line 852
    goto/16 :goto_7

    .line 853
    .line 854
    :pswitch_f
    invoke-virtual {v1, v11, v11}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A(II)V

    .line 855
    .line 856
    .line 857
    goto/16 :goto_7

    .line 858
    .line 859
    :pswitch_10
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 860
    .line 861
    const/4 v5, 0x3

    .line 862
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 863
    .line 864
    .line 865
    iput-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 866
    .line 867
    goto/16 :goto_7

    .line 868
    .line 869
    :pswitch_11
    invoke-virtual {v1, v4, v11}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A(II)V

    .line 870
    .line 871
    .line 872
    goto/16 :goto_7

    .line 873
    .line 874
    :pswitch_12
    if-eqz v0, :cond_26

    .line 875
    .line 876
    const-string v2, "shuffle"

    .line 877
    .line 878
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 879
    .line 880
    .line 881
    move-result v0

    .line 882
    goto :goto_1b

    .line 883
    :cond_26
    const/4 v0, -0x1

    .line 884
    :goto_1b
    if-ne v0, v5, :cond_29

    .line 885
    .line 886
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 887
    .line 888
    iget-object v2, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 889
    .line 890
    if-nez v2, :cond_27

    .line 891
    .line 892
    goto/16 :goto_7

    .line 893
    .line 894
    :cond_27
    invoke-virtual {v2}, Lׅ/eh1;->getShuffleMode()I

    .line 895
    .line 896
    .line 897
    move-result v2

    .line 898
    add-int/2addr v2, v4

    .line 899
    const/4 v3, 0x4

    .line 900
    if-le v2, v3, :cond_28

    .line 901
    .line 902
    const/4 v2, 0x0

    .line 903
    :cond_28
    invoke-virtual {v0, v2}, Lׅ/o11;->a(I)V

    .line 904
    .line 905
    .line 906
    goto/16 :goto_7

    .line 907
    .line 908
    :cond_29
    if-ltz v0, :cond_2a

    .line 909
    .line 910
    if-ge v0, v14, :cond_2a

    .line 911
    .line 912
    const/4 v2, 0x1

    .line 913
    goto :goto_1c

    .line 914
    :cond_2a
    const/4 v2, 0x0

    .line 915
    :goto_1c
    if-eqz v2, :cond_2b

    .line 916
    .line 917
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 918
    .line 919
    invoke-virtual {v2, v0}, Lׅ/o11;->a(I)V

    .line 920
    .line 921
    .line 922
    goto/16 :goto_7

    .line 923
    .line 924
    :cond_2b
    const-string v2, "PlayerServiceCore"

    .line 925
    .line 926
    new-instance v3, Ljava/lang/StringBuilder;

    .line 927
    .line 928
    const-string v5, "SHUFFLE invalid mode="

    .line 929
    .line 930
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 931
    .line 932
    .line 933
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 934
    .line 935
    .line 936
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v0

    .line 940
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 941
    .line 942
    .line 943
    goto/16 :goto_9

    .line 944
    .line 945
    :pswitch_13
    if-eqz v0, :cond_2c

    .line 946
    .line 947
    const-string v2, "repeat"

    .line 948
    .line 949
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 950
    .line 951
    .line 952
    move-result v0

    .line 953
    goto :goto_1d

    .line 954
    :cond_2c
    const/4 v0, -0x1

    .line 955
    :goto_1d
    if-ne v0, v5, :cond_34

    .line 956
    .line 957
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 958
    .line 959
    iget-object v2, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 960
    .line 961
    if-nez v2, :cond_2d

    .line 962
    .line 963
    goto/16 :goto_7

    .line 964
    .line 965
    :cond_2d
    invoke-virtual {v2}, Lׅ/eh1;->getRepeatMode()I

    .line 966
    .line 967
    .line 968
    move-result v2

    .line 969
    if-eqz v2, :cond_33

    .line 970
    .line 971
    if-eq v2, v4, :cond_32

    .line 972
    .line 973
    const/4 v3, 0x2

    .line 974
    if-eq v2, v3, :cond_31

    .line 975
    .line 976
    const/4 v5, 0x3

    .line 977
    if-eq v2, v5, :cond_30

    .line 978
    .line 979
    const/4 v3, 0x4

    .line 980
    if-eq v2, v3, :cond_2e

    .line 981
    .line 982
    if-eq v2, v14, :cond_2f

    .line 983
    .line 984
    :cond_2e
    const/4 v14, 0x0

    .line 985
    goto :goto_1e

    .line 986
    :cond_2f
    const/4 v14, 0x3

    .line 987
    goto :goto_1e

    .line 988
    :cond_30
    const/4 v14, 0x1

    .line 989
    goto :goto_1e

    .line 990
    :cond_31
    const/4 v14, 0x4

    .line 991
    goto :goto_1e

    .line 992
    :cond_32
    const/4 v14, 0x2

    .line 993
    :cond_33
    :goto_1e
    invoke-virtual {v0, v14}, Lׅ/o11;->с(I)V

    .line 994
    .line 995
    .line 996
    goto/16 :goto_7

    .line 997
    .line 998
    :cond_34
    if-ltz v0, :cond_35

    .line 999
    .line 1000
    const/4 v2, 0x6

    .line 1001
    if-ge v0, v2, :cond_35

    .line 1002
    .line 1003
    const/4 v2, 0x1

    .line 1004
    goto :goto_1f

    .line 1005
    :cond_35
    const/4 v2, 0x0

    .line 1006
    :goto_1f
    if-eqz v2, :cond_36

    .line 1007
    .line 1008
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1009
    .line 1010
    invoke-virtual {v2, v0}, Lׅ/o11;->с(I)V

    .line 1011
    .line 1012
    .line 1013
    goto/16 :goto_7

    .line 1014
    .line 1015
    :cond_36
    const-string v2, "PlayerServiceCore"

    .line 1016
    .line 1017
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1018
    .line 1019
    const-string v5, "REPEAT invalid mode="

    .line 1020
    .line 1021
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1022
    .line 1023
    .line 1024
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1032
    .line 1033
    .line 1034
    goto/16 :goto_9

    .line 1035
    .line 1036
    :pswitch_14
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1037
    .line 1038
    .line 1039
    move-result v2

    .line 1040
    if-nez v2, :cond_c

    .line 1041
    .line 1042
    invoke-static {v0}, Lׅ/ta0;->В(Landroid/content/Intent;)I

    .line 1043
    .line 1044
    .line 1045
    move-result v2

    .line 1046
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1047
    .line 1048
    iget-object v5, v3, Lׅ/o11;->X:Lׅ/eh1;

    .line 1049
    .line 1050
    if-nez v5, :cond_37

    .line 1051
    .line 1052
    goto :goto_20

    .line 1053
    :cond_37
    invoke-virtual {v5}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 1054
    .line 1055
    .line 1056
    move-result v6

    .line 1057
    if-eqz v6, :cond_38

    .line 1058
    .line 1059
    invoke-virtual {v5}, Lׅ/eh1;->prevCategory()I

    .line 1060
    .line 1061
    .line 1062
    move-result v21

    .line 1063
    or-int/lit8 v24, v2, 0x4

    .line 1064
    .line 1065
    const/16 v25, 0x0

    .line 1066
    .line 1067
    const-string v26, "playPrevCategory"

    .line 1068
    .line 1069
    const/16 v22, -0x1

    .line 1070
    .line 1071
    const/16 v23, 0x0

    .line 1072
    .line 1073
    move-object/from16 v20, v3

    .line 1074
    .line 1075
    invoke-virtual/range {v20 .. v26}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 1076
    .line 1077
    .line 1078
    :cond_38
    :goto_20
    const/4 v5, 0x3

    .line 1079
    invoke-virtual {v1, v0, v5, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1080
    .line 1081
    .line 1082
    :goto_21
    move-object/from16 v25, v10

    .line 1083
    .line 1084
    goto/16 :goto_8

    .line 1085
    .line 1086
    :pswitch_15
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1087
    .line 1088
    .line 1089
    move-result v2

    .line 1090
    if-nez v2, :cond_c

    .line 1091
    .line 1092
    invoke-static {v0}, Lׅ/ta0;->В(Landroid/content/Intent;)I

    .line 1093
    .line 1094
    .line 1095
    move-result v2

    .line 1096
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1097
    .line 1098
    invoke-virtual {v3, v2}, Lׅ/o11;->Р(I)V

    .line 1099
    .line 1100
    .line 1101
    const/4 v3, 0x2

    .line 1102
    invoke-virtual {v1, v0, v3, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1103
    .line 1104
    .line 1105
    goto :goto_21

    .line 1106
    :pswitch_16
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1107
    .line 1108
    .line 1109
    move-result v2

    .line 1110
    if-nez v2, :cond_c

    .line 1111
    .line 1112
    invoke-static {v0}, Lׅ/ta0;->В(Landroid/content/Intent;)I

    .line 1113
    .line 1114
    .line 1115
    move-result v2

    .line 1116
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1117
    .line 1118
    invoke-virtual {v3, v5, v2, v11}, Lׅ/o11;->р(IIZ)Z

    .line 1119
    .line 1120
    .line 1121
    const/4 v6, 0x3

    .line 1122
    invoke-virtual {v1, v0, v6, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1123
    .line 1124
    .line 1125
    goto :goto_21

    .line 1126
    :pswitch_17
    const/4 v6, 0x3

    .line 1127
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1128
    .line 1129
    .line 1130
    move-result v2

    .line 1131
    if-nez v2, :cond_c

    .line 1132
    .line 1133
    invoke-static {v0}, Lׅ/ta0;->В(Landroid/content/Intent;)I

    .line 1134
    .line 1135
    .line 1136
    move-result v2

    .line 1137
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1138
    .line 1139
    invoke-virtual {v3, v2}, Lׅ/o11;->P(I)V

    .line 1140
    .line 1141
    .line 1142
    const/4 v15, 0x2

    .line 1143
    invoke-virtual {v1, v0, v15, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1144
    .line 1145
    .line 1146
    goto :goto_21

    .line 1147
    :pswitch_18
    const/4 v6, 0x3

    .line 1148
    const/4 v15, 0x2

    .line 1149
    cmp-long v13, v16, v2

    .line 1150
    .line 1151
    if-eqz v13, :cond_39

    .line 1152
    .line 1153
    iget-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->w:J

    .line 1154
    .line 1155
    cmp-long v13, v16, v2

    .line 1156
    .line 1157
    if-gez v13, :cond_39

    .line 1158
    .line 1159
    const-string v0, "PlayerServiceCore"

    .line 1160
    .line 1161
    const-string v2, "RESUME"

    .line 1162
    .line 1163
    const-string v3, "IGNORED prior disconnection"

    .line 1164
    .line 1165
    invoke-static {v4, v0, v2, v3}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1166
    .line 1167
    .line 1168
    goto/16 :goto_9

    .line 1169
    .line 1170
    :cond_39
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 1171
    .line 1172
    invoke-virtual {v2}, Lׅ/zz0;->А()Z

    .line 1173
    .line 1174
    .line 1175
    move-result v2

    .line 1176
    if-eqz v2, :cond_3a

    .line 1177
    .line 1178
    const-string v0, "in phone"

    .line 1179
    .line 1180
    :goto_22
    move-object v6, v0

    .line 1181
    :goto_23
    move-object/from16 v25, v10

    .line 1182
    .line 1183
    const/4 v2, 0x0

    .line 1184
    const/4 v4, 0x0

    .line 1185
    goto/16 :goto_5

    .line 1186
    .line 1187
    :cond_3a
    if-eqz v0, :cond_3b

    .line 1188
    .line 1189
    const-string v2, "shuffle"

    .line 1190
    .line 1191
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1192
    .line 1193
    .line 1194
    move-result v2

    .line 1195
    goto :goto_24

    .line 1196
    :cond_3b
    const/4 v2, -0x1

    .line 1197
    :goto_24
    if-ltz v2, :cond_3c

    .line 1198
    .line 1199
    if-ge v2, v14, :cond_3c

    .line 1200
    .line 1201
    const/4 v3, 0x1

    .line 1202
    goto :goto_25

    .line 1203
    :cond_3c
    const/4 v3, 0x0

    .line 1204
    :goto_25
    if-eqz v3, :cond_3d

    .line 1205
    .line 1206
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1207
    .line 1208
    invoke-virtual {v3, v2}, Lׅ/o11;->a(I)V

    .line 1209
    .line 1210
    .line 1211
    goto :goto_26

    .line 1212
    :cond_3d
    if-eq v2, v5, :cond_3e

    .line 1213
    .line 1214
    const-string v3, "PlayerServiceCore"

    .line 1215
    .line 1216
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1217
    .line 1218
    const-string v13, "RESUME invalid shuffle="

    .line 1219
    .line 1220
    invoke-direct {v5, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1221
    .line 1222
    .line 1223
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v2

    .line 1230
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1231
    .line 1232
    .line 1233
    :cond_3e
    :goto_26
    sget-object v2, Lׅ/p20;->v0:Lׅ/mt1;

    .line 1234
    .line 1235
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 1236
    .line 1237
    if-eqz v2, :cond_3f

    .line 1238
    .line 1239
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1240
    .line 1241
    .line 1242
    move-result v2

    .line 1243
    if-eq v2, v4, :cond_3f

    .line 1244
    .line 1245
    if-eqz v0, :cond_3f

    .line 1246
    .line 1247
    const-string v2, "wait_for_storage"

    .line 1248
    .line 1249
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1250
    .line 1251
    .line 1252
    move-result v2

    .line 1253
    if-eqz v2, :cond_3f

    .line 1254
    .line 1255
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1256
    .line 1257
    .line 1258
    move-result-wide v2

    .line 1259
    iput-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->z:J

    .line 1260
    .line 1261
    :cond_3f
    if-eqz v0, :cond_40

    .line 1262
    .line 1263
    const-string v2, "ips"

    .line 1264
    .line 1265
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1266
    .line 1267
    .line 1268
    move-result v2

    .line 1269
    if-eqz v2, :cond_40

    .line 1270
    .line 1271
    const/4 v2, 0x1

    .line 1272
    goto :goto_27

    .line 1273
    :cond_40
    const/4 v2, 0x0

    .line 1274
    :goto_27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1275
    .line 1276
    const-string v5, "handlePowerampAPICommand cmd="

    .line 1277
    .line 1278
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1279
    .line 1280
    .line 1281
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1282
    .line 1283
    .line 1284
    const-string v5, " cause="

    .line 1285
    .line 1286
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1287
    .line 1288
    .line 1289
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1290
    .line 1291
    .line 1292
    const-string v5, " source="

    .line 1293
    .line 1294
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1295
    .line 1296
    .line 1297
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1298
    .line 1299
    .line 1300
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v3

    .line 1304
    invoke-virtual {v1, v11, v2, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z

    .line 1305
    .line 1306
    .line 1307
    invoke-virtual {v1, v0, v4, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1308
    .line 1309
    .line 1310
    const-string v0, "resumePlaying"

    .line 1311
    .line 1312
    move-object v6, v0

    .line 1313
    goto/16 :goto_4

    .line 1314
    .line 1315
    :pswitch_19
    const/4 v6, 0x3

    .line 1316
    const/4 v15, 0x2

    .line 1317
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1318
    .line 1319
    .line 1320
    move-result v5

    .line 1321
    cmp-long v12, v16, v2

    .line 1322
    .line 1323
    if-eqz v12, :cond_41

    .line 1324
    .line 1325
    iget-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->w:J

    .line 1326
    .line 1327
    cmp-long v12, v16, v2

    .line 1328
    .line 1329
    if-gez v12, :cond_41

    .line 1330
    .line 1331
    if-ne v5, v4, :cond_c

    .line 1332
    .line 1333
    const-string v0, "prior disconnection"

    .line 1334
    .line 1335
    goto/16 :goto_22

    .line 1336
    .line 1337
    :cond_41
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 1338
    .line 1339
    .line 1340
    move-result v2

    .line 1341
    if-eqz v2, :cond_42

    .line 1342
    .line 1343
    const-string v2, "storage wait cleared"

    .line 1344
    .line 1345
    const/4 v3, 0x1

    .line 1346
    goto :goto_28

    .line 1347
    :cond_42
    const/4 v2, 0x0

    .line 1348
    const/4 v3, 0x0

    .line 1349
    :goto_28
    if-ne v5, v4, :cond_44

    .line 1350
    .line 1351
    if-eqz v0, :cond_43

    .line 1352
    .line 1353
    const-string v2, "keepService"

    .line 1354
    .line 1355
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1356
    .line 1357
    .line 1358
    move-result v2

    .line 1359
    if-eqz v2, :cond_43

    .line 1360
    .line 1361
    const/4 v3, 0x1

    .line 1362
    goto :goto_29

    .line 1363
    :cond_43
    const/4 v3, 0x0

    .line 1364
    :goto_29
    const-string v2, "PAUSE  "

    .line 1365
    .line 1366
    const-string v5, " "

    .line 1367
    .line 1368
    invoke-static {v2, v13, v5, v9}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v2

    .line 1372
    move-object v4, v2

    .line 1373
    const/4 v5, 0x1

    .line 1374
    const/4 v2, 0x2

    .line 1375
    const/4 v12, 0x1

    .line 1376
    const/4 v5, 0x1

    .line 1377
    const/16 v19, 0x3

    .line 1378
    .line 1379
    const/4 v6, 0x0

    .line 1380
    const/4 v15, 0x1

    .line 1381
    const/16 v18, 0x2

    .line 1382
    .line 1383
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 1384
    .line 1385
    .line 1386
    invoke-virtual {v1, v0, v15, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1387
    .line 1388
    .line 1389
    const-string v6, "pausePlaying"

    .line 1390
    .line 1391
    :goto_2a
    move-object/from16 v25, v10

    .line 1392
    .line 1393
    const/4 v2, 0x0

    .line 1394
    const/4 v4, 0x1

    .line 1395
    goto/16 :goto_5

    .line 1396
    .line 1397
    :cond_44
    const/16 v18, 0x2

    .line 1398
    .line 1399
    move-object v6, v2

    .line 1400
    move v4, v3

    .line 1401
    goto/16 :goto_4

    .line 1402
    .line 1403
    :pswitch_1a
    const/4 v15, 0x1

    .line 1404
    const/16 v18, 0x2

    .line 1405
    .line 1406
    const/16 v19, 0x3

    .line 1407
    .line 1408
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1409
    .line 1410
    .line 1411
    move-result v4

    .line 1412
    cmp-long v5, v16, v2

    .line 1413
    .line 1414
    if-eqz v5, :cond_45

    .line 1415
    .line 1416
    iget-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->w:J

    .line 1417
    .line 1418
    cmp-long v5, v16, v2

    .line 1419
    .line 1420
    if-gez v5, :cond_45

    .line 1421
    .line 1422
    const-string v6, "prior disconnection"

    .line 1423
    .line 1424
    goto/16 :goto_23

    .line 1425
    .line 1426
    :cond_45
    if-ne v4, v15, :cond_47

    .line 1427
    .line 1428
    if-eqz v0, :cond_46

    .line 1429
    .line 1430
    const-string v2, "keepService"

    .line 1431
    .line 1432
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1433
    .line 1434
    .line 1435
    move-result v2

    .line 1436
    if-eqz v2, :cond_46

    .line 1437
    .line 1438
    const/4 v3, 0x1

    .line 1439
    goto :goto_2b

    .line 1440
    :cond_46
    const/4 v3, 0x0

    .line 1441
    :goto_2b
    const-string v2, "TOGGLE_PLAY_PAUSE "

    .line 1442
    .line 1443
    invoke-static {v2, v13}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v4

    .line 1447
    const/4 v2, 0x2

    .line 1448
    const/4 v5, 0x1

    .line 1449
    const/4 v6, 0x0

    .line 1450
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 1451
    .line 1452
    .line 1453
    invoke-virtual {v1, v0, v15, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1454
    .line 1455
    .line 1456
    iget-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->w:J

    .line 1457
    .line 1458
    const-string v0, "pausePlaying lastCD="

    .line 1459
    .line 1460
    invoke-static {v0, v2, v3}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v6

    .line 1464
    goto :goto_2a

    .line 1465
    :cond_47
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 1466
    .line 1467
    invoke-virtual {v2}, Lׅ/zz0;->А()Z

    .line 1468
    .line 1469
    .line 1470
    move-result v2

    .line 1471
    if-nez v2, :cond_c

    .line 1472
    .line 1473
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1474
    .line 1475
    const-string v3, "handlePowerampAPICommand cmd="

    .line 1476
    .line 1477
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1478
    .line 1479
    .line 1480
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1481
    .line 1482
    .line 1483
    const-string v3, " cause="

    .line 1484
    .line 1485
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1486
    .line 1487
    .line 1488
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1489
    .line 1490
    .line 1491
    const-string v3, " source="

    .line 1492
    .line 1493
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1497
    .line 1498
    .line 1499
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v2

    .line 1503
    invoke-virtual {v1, v11, v11, v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z

    .line 1504
    .line 1505
    .line 1506
    invoke-virtual {v1, v0, v15, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1507
    .line 1508
    .line 1509
    iget-wide v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->w:J

    .line 1510
    .line 1511
    const-string v0, "resumePlaying lastCD="

    .line 1512
    .line 1513
    invoke-static {v0, v2, v3}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v6

    .line 1517
    goto :goto_2a

    .line 1518
    :cond_48
    const/4 v4, 0x2

    .line 1519
    const/4 v6, 0x3

    .line 1520
    const/4 v15, 0x1

    .line 1521
    if-eqz v0, :cond_c

    .line 1522
    .line 1523
    iget-object v8, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 1524
    .line 1525
    if-eqz v8, :cond_5c

    .line 1526
    .line 1527
    iget-object v12, v8, Lׅ/q01;->B:Lׅ/gu0;

    .line 1528
    .line 1529
    const-string v13, ".milk"

    .line 1530
    .line 1531
    const/16 v16, 0x0

    .line 1532
    .line 1533
    const-string v11, "PSMilkHelper"

    .line 1534
    .line 1535
    const-string v14, "id"

    .line 1536
    .line 1537
    invoke-virtual {v0, v14, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 1538
    .line 1539
    .line 1540
    move-result-wide v6

    .line 1541
    cmp-long v14, v6, v2

    .line 1542
    .line 1543
    if-eqz v14, :cond_49

    .line 1544
    .line 1545
    invoke-virtual {v8, v5, v6, v7}, Lׅ/q01;->х(IJ)V

    .line 1546
    .line 1547
    .line 1548
    move-object/from16 v25, v10

    .line 1549
    .line 1550
    goto/16 :goto_3d

    .line 1551
    .line 1552
    :cond_49
    const-string v6, "name"

    .line 1553
    .line 1554
    invoke-virtual {v0, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1555
    .line 1556
    .line 1557
    move-result-object v6

    .line 1558
    if-eqz v6, :cond_4a

    .line 1559
    .line 1560
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1561
    .line 1562
    .line 1563
    move-result v7

    .line 1564
    if-nez v7, :cond_4b

    .line 1565
    .line 1566
    :cond_4a
    move-object/from16 v25, v10

    .line 1567
    .line 1568
    goto/16 :goto_3c

    .line 1569
    .line 1570
    :cond_4b
    invoke-static {v6, v13}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1571
    .line 1572
    .line 1573
    move-result v7

    .line 1574
    if-nez v7, :cond_4c

    .line 1575
    .line 1576
    const-string v7, ".milk"

    .line 1577
    .line 1578
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v6

    .line 1582
    :cond_4c
    const-string v7, "data"

    .line 1583
    .line 1584
    invoke-virtual {v0, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v7

    .line 1588
    if-eqz v7, :cond_4d

    .line 1589
    .line 1590
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1591
    .line 1592
    .line 1593
    move-result v0

    .line 1594
    if-nez v0, :cond_4e

    .line 1595
    .line 1596
    :cond_4d
    move-object/from16 v25, v10

    .line 1597
    .line 1598
    goto/16 :goto_3a

    .line 1599
    .line 1600
    :cond_4e
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1601
    .line 1602
    .line 1603
    const-string v13, " tempFile="

    .line 1604
    .line 1605
    const-string v14, ""

    .line 1606
    .line 1607
    move-wide/from16 v20, v2

    .line 1608
    .line 1609
    const-string v2, "MilkRestNowPlaying"

    .line 1610
    .line 1611
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1612
    .line 1613
    .line 1614
    move-result v0

    .line 1615
    if-eqz v0, :cond_4f

    .line 1616
    .line 1617
    :goto_2c
    move-object/from16 v25, v10

    .line 1618
    .line 1619
    const/4 v4, -0x1

    .line 1620
    goto/16 :goto_39

    .line 1621
    .line 1622
    :cond_4f
    iget-object v0, v12, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 1623
    .line 1624
    if-nez v0, :cond_50

    .line 1625
    .line 1626
    goto :goto_2c

    .line 1627
    :cond_50
    iget-object v0, v12, Lׅ/gu0;->В:Landroid/content/Context;

    .line 1628
    .line 1629
    invoke-static {v0}, Lׅ/ul0;->Р(Landroid/content/Context;)Ljava/io/File;

    .line 1630
    .line 1631
    .line 1632
    move-result-object v3

    .line 1633
    invoke-virtual {v12, v6}, Lׅ/gu0;->B(Ljava/lang/String;)J

    .line 1634
    .line 1635
    .line 1636
    move-result-wide v22

    .line 1637
    cmp-long v0, v22, v20

    .line 1638
    .line 1639
    if-nez v0, :cond_53

    .line 1640
    .line 1641
    iget-object v0, v12, Lׅ/gu0;->H:Ljava/lang/String;

    .line 1642
    .line 1643
    if-nez v0, :cond_51

    .line 1644
    .line 1645
    new-instance v0, Landroid/net/Uri$Builder;

    .line 1646
    .line 1647
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 1648
    .line 1649
    .line 1650
    const-string v5, "dir"

    .line 1651
    .line 1652
    invoke-virtual {v0, v5}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1653
    .line 1654
    .line 1655
    invoke-virtual {v0, v14}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1656
    .line 1657
    .line 1658
    invoke-virtual {v3}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 1659
    .line 1660
    .line 1661
    move-result-object v5

    .line 1662
    invoke-virtual {v0, v5}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1663
    .line 1664
    .line 1665
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1666
    .line 1667
    .line 1668
    move-result-object v0

    .line 1669
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1670
    .line 1671
    .line 1672
    move-result-object v0

    .line 1673
    iput-object v0, v12, Lׅ/gu0;->H:Ljava/lang/String;

    .line 1674
    .line 1675
    :cond_51
    new-array v0, v4, [Ljava/lang/String;

    .line 1676
    .line 1677
    invoke-static {v6, v0}, Lׅ/ul0;->Н(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1678
    .line 1679
    .line 1680
    aget-object v5, v0, v16

    .line 1681
    .line 1682
    aget-object v0, v0, v15

    .line 1683
    .line 1684
    :try_start_1
    iget-object v4, v12, Lׅ/gu0;->H:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 1685
    .line 1686
    move-object/from16 v25, v10

    .line 1687
    .line 1688
    :try_start_2
    invoke-virtual {v12, v4}, Lׅ/gu0;->В(Ljava/lang/String;)J

    .line 1689
    .line 1690
    .line 1691
    move-result-wide v9

    .line 1692
    cmp-long v4, v9, v20

    .line 1693
    .line 1694
    if-eqz v4, :cond_54

    .line 1695
    .line 1696
    iget-object v4, v12, Lׅ/gu0;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 1697
    .line 1698
    if-nez v4, :cond_52

    .line 1699
    .line 1700
    iget-object v4, v12, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 1701
    .line 1702
    iget-object v4, v4, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 1703
    .line 1704
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 1705
    .line 1706
    .line 1707
    move-result-object v4

    .line 1708
    const-string v15, "INSERT INTO milk_presets (parent_id, fragment, author, name, updated_at) VALUES(?, ?, ?, ?, ?)"

    .line 1709
    .line 1710
    invoke-virtual {v4, v15}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v4

    .line 1714
    iput-object v4, v12, Lׅ/gu0;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 1715
    .line 1716
    const/4 v15, 0x1

    .line 1717
    goto :goto_2d

    .line 1718
    :catchall_1
    move-exception v0

    .line 1719
    goto :goto_2f

    .line 1720
    :cond_52
    :goto_2d
    invoke-virtual {v4, v15, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1721
    .line 1722
    .line 1723
    const/4 v15, 0x2

    .line 1724
    invoke-virtual {v4, v15, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1725
    .line 1726
    .line 1727
    const/4 v9, 0x3

    .line 1728
    invoke-virtual {v4, v9, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1729
    .line 1730
    .line 1731
    const/4 v9, 0x4

    .line 1732
    invoke-virtual {v4, v9, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1733
    .line 1734
    .line 1735
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1736
    .line 1737
    .line 1738
    move-result-wide v9

    .line 1739
    const-wide/16 v27, 0x3e8

    .line 1740
    .line 1741
    div-long v9, v9, v27

    .line 1742
    .line 1743
    const/4 v0, 0x5

    .line 1744
    invoke-virtual {v4, v0, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1745
    .line 1746
    .line 1747
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 1748
    .line 1749
    .line 1750
    move-result-wide v22
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 1751
    const/4 v4, 0x1

    .line 1752
    :goto_2e
    move-wide/from16 v9, v22

    .line 1753
    .line 1754
    goto :goto_31

    .line 1755
    :catchall_2
    move-exception v0

    .line 1756
    move-object/from16 v25, v10

    .line 1757
    .line 1758
    :goto_2f
    invoke-static {v2, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1759
    .line 1760
    .line 1761
    goto :goto_30

    .line 1762
    :cond_53
    move-object/from16 v25, v10

    .line 1763
    .line 1764
    :cond_54
    :goto_30
    const/4 v4, 0x0

    .line 1765
    goto :goto_2e

    .line 1766
    :goto_31
    cmp-long v0, v9, v20

    .line 1767
    .line 1768
    if-eqz v0, :cond_58

    .line 1769
    .line 1770
    new-instance v5, Ljava/io/File;

    .line 1771
    .line 1772
    invoke-direct {v5, v3, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1773
    .line 1774
    .line 1775
    new-instance v3, Ljava/io/File;

    .line 1776
    .line 1777
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1778
    .line 1779
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1780
    .line 1781
    .line 1782
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1783
    .line 1784
    .line 1785
    const-string v15, ".temp"

    .line 1786
    .line 1787
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1788
    .line 1789
    .line 1790
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1791
    .line 1792
    .line 1793
    move-result-object v0

    .line 1794
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1795
    .line 1796
    .line 1797
    :try_start_3
    new-instance v15, Ljava/io/FileOutputStream;

    .line 1798
    .line 1799
    invoke-direct {v15, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_c

    .line 1800
    .line 1801
    .line 1802
    move/from16 p2, v4

    .line 1803
    .line 1804
    :try_start_4
    new-instance v4, Ljava/io/OutputStreamWriter;

    .line 1805
    .line 1806
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1807
    .line 1808
    invoke-direct {v4, v15, v0}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_9

    .line 1809
    .line 1810
    .line 1811
    :try_start_5
    invoke-virtual {v4, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 1812
    .line 1813
    .line 1814
    invoke-virtual {v4}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    .line 1815
    .line 1816
    .line 1817
    :try_start_6
    invoke-virtual {v4}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 1818
    .line 1819
    .line 1820
    :try_start_7
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v0

    .line 1824
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 1825
    .line 1826
    .line 1827
    const/4 v7, 0x0

    .line 1828
    goto :goto_32

    .line 1829
    :catchall_3
    move-exception v0

    .line 1830
    :try_start_8
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1831
    .line 1832
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1833
    .line 1834
    .line 1835
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1836
    .line 1837
    .line 1838
    move-result-object v0

    .line 1839
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1840
    .line 1841
    .line 1842
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1843
    .line 1844
    .line 1845
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1846
    .line 1847
    .line 1848
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1852
    const/4 v7, 0x0

    .line 1853
    :try_start_9
    invoke-static {v2, v0, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1854
    .line 1855
    .line 1856
    :goto_32
    :try_start_a
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 1857
    .line 1858
    .line 1859
    const/4 v4, 0x1

    .line 1860
    goto :goto_38

    .line 1861
    :catchall_4
    move-exception v0

    .line 1862
    const/4 v4, 0x1

    .line 1863
    goto :goto_37

    .line 1864
    :catchall_5
    move-exception v0

    .line 1865
    :goto_33
    move-object v4, v0

    .line 1866
    const/4 v7, 0x1

    .line 1867
    goto :goto_35

    .line 1868
    :catchall_6
    move-exception v0

    .line 1869
    const/4 v7, 0x0

    .line 1870
    goto :goto_33

    .line 1871
    :catchall_7
    move-exception v0

    .line 1872
    const/4 v7, 0x0

    .line 1873
    move-object v7, v0

    .line 1874
    :try_start_b
    invoke-virtual {v4}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 1875
    .line 1876
    .line 1877
    goto :goto_34

    .line 1878
    :catchall_8
    move-exception v0

    .line 1879
    :try_start_c
    invoke-virtual {v7, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1880
    .line 1881
    .line 1882
    :goto_34
    throw v7
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 1883
    :catchall_9
    move-exception v0

    .line 1884
    move-object v4, v0

    .line 1885
    const/4 v7, 0x0

    .line 1886
    :goto_35
    :try_start_d
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 1887
    .line 1888
    .line 1889
    goto :goto_36

    .line 1890
    :catchall_a
    move-exception v0

    .line 1891
    :try_start_e
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1892
    .line 1893
    .line 1894
    :goto_36
    throw v4
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    .line 1895
    :catchall_b
    move-exception v0

    .line 1896
    move v4, v7

    .line 1897
    goto :goto_37

    .line 1898
    :catchall_c
    move-exception v0

    .line 1899
    move/from16 p2, v4

    .line 1900
    .line 1901
    const/4 v4, 0x0

    .line 1902
    :goto_37
    invoke-static {v2, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1903
    .line 1904
    .line 1905
    :goto_38
    if-eqz v4, :cond_58

    .line 1906
    .line 1907
    invoke-virtual {v3, v5}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 1908
    .line 1909
    .line 1910
    move-result v0

    .line 1911
    if-eqz v0, :cond_56

    .line 1912
    .line 1913
    sget-object v0, Lׅ/gu0;->О:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1914
    .line 1915
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1916
    .line 1917
    .line 1918
    move-result v0

    .line 1919
    iput v0, v12, Lׅ/gu0;->К:I

    .line 1920
    .line 1921
    if-eqz p2, :cond_55

    .line 1922
    .line 1923
    iget-object v0, v12, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 1924
    .line 1925
    if-eqz v0, :cond_57

    .line 1926
    .line 1927
    const-string v2, "mflt"

    .line 1928
    .line 1929
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1930
    .line 1931
    .line 1932
    move-result-object v2

    .line 1933
    invoke-static {v0, v9, v10, v2}, Lׅ/bh1;->В(Landroid/net/Uri;JLjava/lang/String;)Landroid/net/Uri;

    .line 1934
    .line 1935
    .line 1936
    move-result-object v0

    .line 1937
    const/4 v15, 0x1

    .line 1938
    invoke-virtual {v12, v15, v0}, Lׅ/gu0;->x(ZLandroid/net/Uri;)I

    .line 1939
    .line 1940
    .line 1941
    move-result v4

    .line 1942
    invoke-virtual {v12, v4}, Lׅ/gu0;->y(I)V

    .line 1943
    .line 1944
    .line 1945
    goto :goto_39

    .line 1946
    :cond_55
    invoke-virtual {v12, v6}, Lׅ/gu0;->B(Ljava/lang/String;)J

    .line 1947
    .line 1948
    .line 1949
    move-result-wide v2

    .line 1950
    const/4 v4, -0x1

    .line 1951
    invoke-virtual {v12, v4, v2, v3}, Lׅ/gu0;->X(IJ)I

    .line 1952
    .line 1953
    .line 1954
    move-result v4

    .line 1955
    goto :goto_39

    .line 1956
    :cond_56
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1957
    .line 1958
    const-string v4, "importPresetAndToIt FAIL to rename presetFile="

    .line 1959
    .line 1960
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1961
    .line 1962
    .line 1963
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1964
    .line 1965
    .line 1966
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1967
    .line 1968
    .line 1969
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1970
    .line 1971
    .line 1972
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1973
    .line 1974
    .line 1975
    move-result-object v0

    .line 1976
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1977
    .line 1978
    .line 1979
    :cond_57
    const/4 v4, 0x1

    .line 1980
    goto :goto_39

    .line 1981
    :cond_58
    const/4 v4, -0x6

    .line 1982
    :goto_39
    if-lez v4, :cond_59

    .line 1983
    .line 1984
    const/4 v15, 0x1

    .line 1985
    invoke-virtual {v8, v15}, Lׅ/q01;->A(Z)Z

    .line 1986
    .line 1987
    .line 1988
    goto :goto_3d

    .line 1989
    :cond_59
    const-string v0, "handleSetVisPreset FAIL to import name="

    .line 1990
    .line 1991
    invoke-static {v0, v6, v11}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1992
    .line 1993
    .line 1994
    goto :goto_3d

    .line 1995
    :goto_3a
    iget-object v0, v12, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 1996
    .line 1997
    if-nez v0, :cond_5a

    .line 1998
    .line 1999
    const/4 v5, -0x1

    .line 2000
    goto :goto_3b

    .line 2001
    :cond_5a
    invoke-virtual {v12, v6}, Lׅ/gu0;->B(Ljava/lang/String;)J

    .line 2002
    .line 2003
    .line 2004
    move-result-wide v2

    .line 2005
    const/4 v4, -0x1

    .line 2006
    invoke-virtual {v12, v4, v2, v3}, Lׅ/gu0;->X(IJ)I

    .line 2007
    .line 2008
    .line 2009
    move-result v5

    .line 2010
    :goto_3b
    if-lez v5, :cond_5b

    .line 2011
    .line 2012
    const/4 v15, 0x1

    .line 2013
    invoke-virtual {v8, v15}, Lׅ/q01;->A(Z)Z

    .line 2014
    .line 2015
    .line 2016
    goto :goto_3d

    .line 2017
    :cond_5b
    const-string v0, "handleSetVisPreset FAIL not found name="

    .line 2018
    .line 2019
    invoke-static {v0, v6, v11}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2020
    .line 2021
    .line 2022
    goto :goto_3d

    .line 2023
    :goto_3c
    const-string v0, "handleSetVisPreset FAIL bad name="

    .line 2024
    .line 2025
    invoke-static {v0, v6, v11}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2026
    .line 2027
    .line 2028
    goto :goto_3d

    .line 2029
    :cond_5c
    move-object/from16 v25, v10

    .line 2030
    .line 2031
    const/16 v16, 0x0

    .line 2032
    .line 2033
    :goto_3d
    const/4 v2, 0x0

    .line 2034
    const/4 v4, 0x1

    .line 2035
    :goto_3e
    const/4 v6, 0x0

    .line 2036
    goto :goto_40

    .line 2037
    :cond_5d
    move-object/from16 v25, v10

    .line 2038
    .line 2039
    const/16 v16, 0x0

    .line 2040
    .line 2041
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 2042
    .line 2043
    .line 2044
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 2045
    .line 2046
    invoke-virtual {v0}, Lׅ/c01;->Х()V

    .line 2047
    .line 2048
    .line 2049
    goto :goto_3d

    .line 2050
    :goto_3f
    const/4 v2, 0x0

    .line 2051
    const/4 v4, 0x0

    .line 2052
    goto :goto_3e

    .line 2053
    :goto_40
    if-eqz v2, :cond_6c

    .line 2054
    .line 2055
    const-string v0, "0x"

    .line 2056
    .line 2057
    move-object/from16 v3, v25

    .line 2058
    .line 2059
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2060
    .line 2061
    .line 2062
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 2063
    .line 2064
    .line 2065
    move-result-object v0

    .line 2066
    invoke-static {v2, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 2067
    .line 2068
    .line 2069
    move-result-object v0

    .line 2070
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2071
    .line 2072
    .line 2073
    const/16 v5, 0x20

    .line 2074
    .line 2075
    if-eqz v2, :cond_68

    .line 2076
    .line 2077
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2078
    .line 2079
    .line 2080
    and-int/lit8 v0, v2, 0x7

    .line 2081
    .line 2082
    if-eqz v0, :cond_62

    .line 2083
    .line 2084
    const/4 v15, 0x1

    .line 2085
    if-eq v0, v15, :cond_61

    .line 2086
    .line 2087
    const/4 v15, 0x2

    .line 2088
    if-eq v0, v15, :cond_60

    .line 2089
    .line 2090
    const/4 v5, 0x3

    .line 2091
    if-eq v0, v5, :cond_5f

    .line 2092
    .line 2093
    const/4 v9, 0x4

    .line 2094
    if-eq v0, v9, :cond_5e

    .line 2095
    .line 2096
    const-string v5, "unknown advance="

    .line 2097
    .line 2098
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2099
    .line 2100
    .line 2101
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2102
    .line 2103
    .line 2104
    :goto_41
    const/16 v5, 0x20

    .line 2105
    .line 2106
    goto :goto_42

    .line 2107
    :cond_5e
    const-string v0, "FLAG_ADVANCE_BACKWARD_CAT"

    .line 2108
    .line 2109
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2110
    .line 2111
    .line 2112
    goto :goto_41

    .line 2113
    :cond_5f
    const-string v0, "FLAG_ADVANCE_FORWARD_CAT"

    .line 2114
    .line 2115
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2116
    .line 2117
    .line 2118
    goto :goto_41

    .line 2119
    :cond_60
    const-string v0, "FLAG_ADVANCE_BACKWARD"

    .line 2120
    .line 2121
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2122
    .line 2123
    .line 2124
    goto :goto_41

    .line 2125
    :cond_61
    const-string v0, "FLAG_ADVANCE_FORWARD"

    .line 2126
    .line 2127
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2128
    .line 2129
    .line 2130
    goto :goto_41

    .line 2131
    :cond_62
    const-string v0, "FLAG_ADVANCE_NONE"

    .line 2132
    .line 2133
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2134
    .line 2135
    .line 2136
    goto :goto_41

    .line 2137
    :goto_42
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2138
    .line 2139
    .line 2140
    and-int/lit8 v0, v2, 0x20

    .line 2141
    .line 2142
    if-eqz v0, :cond_63

    .line 2143
    .line 2144
    const-string v0, "FLAG_NOTIFICATION_UI"

    .line 2145
    .line 2146
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2147
    .line 2148
    .line 2149
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2150
    .line 2151
    .line 2152
    :cond_63
    and-int/lit16 v0, v2, 0x100

    .line 2153
    .line 2154
    if-eqz v0, :cond_64

    .line 2155
    .line 2156
    const-string v0, "FLAG_OPEN_REVERSE"

    .line 2157
    .line 2158
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2159
    .line 2160
    .line 2161
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2162
    .line 2163
    .line 2164
    :cond_64
    and-int/lit16 v0, v2, 0x400

    .line 2165
    .line 2166
    if-eqz v0, :cond_65

    .line 2167
    .line 2168
    const-string v0, "FLAG_OPEN_NO_CROSSFADE"

    .line 2169
    .line 2170
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2171
    .line 2172
    .line 2173
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2174
    .line 2175
    .line 2176
    :cond_65
    and-int/lit16 v0, v2, 0x800

    .line 2177
    .line 2178
    if-eqz v0, :cond_66

    .line 2179
    .line 2180
    const-string v0, "FLAG_OPEN_FORCE_GAPLESS"

    .line 2181
    .line 2182
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2183
    .line 2184
    .line 2185
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2186
    .line 2187
    .line 2188
    :cond_66
    and-int/lit16 v0, v2, 0x1000

    .line 2189
    .line 2190
    if-eqz v0, :cond_67

    .line 2191
    .line 2192
    const-string v0, "FLAG_OPEN_AUTO_ADVANCED"

    .line 2193
    .line 2194
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2195
    .line 2196
    .line 2197
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2198
    .line 2199
    .line 2200
    :cond_67
    and-int/lit16 v0, v2, 0x2000

    .line 2201
    .line 2202
    if-eqz v0, :cond_68

    .line 2203
    .line 2204
    const-string v0, "FLAG_OPEN_NO_TOAST"

    .line 2205
    .line 2206
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2207
    .line 2208
    .line 2209
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2210
    .line 2211
    .line 2212
    :cond_68
    const/high16 v0, 0x20000000

    .line 2213
    .line 2214
    and-int/2addr v0, v2

    .line 2215
    if-eqz v0, :cond_69

    .line 2216
    .line 2217
    const-string v0, "FLAG_CMD_BEEP"

    .line 2218
    .line 2219
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2220
    .line 2221
    .line 2222
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2223
    .line 2224
    .line 2225
    :cond_69
    const/high16 v0, 0x10000

    .line 2226
    .line 2227
    and-int/2addr v0, v2

    .line 2228
    if-eqz v0, :cond_6a

    .line 2229
    .line 2230
    const-string v0, "FLAG_OPEN_IS_CUE"

    .line 2231
    .line 2232
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2233
    .line 2234
    .line 2235
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2236
    .line 2237
    .line 2238
    :cond_6a
    const/high16 v0, 0x20000

    .line 2239
    .line 2240
    and-int/2addr v0, v2

    .line 2241
    if-eqz v0, :cond_6b

    .line 2242
    .line 2243
    const-string v0, "FLAG_OPEN_IS_STREAM"

    .line 2244
    .line 2245
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2246
    .line 2247
    .line 2248
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2249
    .line 2250
    .line 2251
    :cond_6b
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2252
    .line 2253
    .line 2254
    move-result-object v6

    .line 2255
    goto :goto_43

    .line 2256
    :cond_6c
    move-object/from16 v3, v25

    .line 2257
    .line 2258
    const/16 v5, 0x20

    .line 2259
    .line 2260
    :goto_43
    if-eqz v6, :cond_6d

    .line 2261
    .line 2262
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2263
    .line 2264
    .line 2265
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2266
    .line 2267
    .line 2268
    :cond_6d
    move-object/from16 v9, p4

    .line 2269
    .line 2270
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2271
    .line 2272
    .line 2273
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2274
    .line 2275
    .line 2276
    if-nez v4, :cond_6e

    .line 2277
    .line 2278
    const-string v0, "IGNORED"

    .line 2279
    .line 2280
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2281
    .line 2282
    .line 2283
    :cond_6e
    const-string v0, "PlayerServiceCore"

    .line 2284
    .line 2285
    invoke-static/range {p1 .. p1}, Lcom/maxmpz/poweramp/player/PowerampAPI$Commands;->cmdToString(I)Ljava/lang/String;

    .line 2286
    .line 2287
    .line 2288
    move-result-object v2

    .line 2289
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2290
    .line 2291
    .line 2292
    move-result-object v3

    .line 2293
    const/4 v4, 0x0

    .line 2294
    invoke-static {v4, v0, v2, v3}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2295
    .line 2296
    .line 2297
    return-void

    .line 2298
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_10
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x32
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Р(Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 6
    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    instance-of v0, p1, Lׅ/hg0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    :try_start_0
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    :try_start_1
    move-object v0, p1

    .line 19
    check-cast v0, Lׅ/hg0;

    .line 20
    .line 21
    invoke-interface {v0, p0}, Lׅ/hg0;->В(Lׅ/d51;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 22
    .line 23
    .line 24
    :try_start_2
    monitor-exit p1

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :catchall_1
    move-exception v0

    .line 29
    monitor-exit p1

    .line 30
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    :goto_0
    const-string v0, "PlayerServiceCore"

    .line 32
    .line 33
    const-string v1, ""

    .line 34
    .line 35
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final С(IILjava/lang/String;ZZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v3, "pausePlaying source="

    .line 8
    .line 9
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const-string v2, "PlayerServiceCore"

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {v2, p3, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object p3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    invoke-virtual {p3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 29
    .line 30
    .line 31
    const-wide/16 v5, 0x0

    .line 32
    .line 33
    iput-wide v5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 34
    .line 35
    iget-object p3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 36
    .line 37
    iget-boolean v5, p3, Lׅ/jm;->A:Z

    .line 38
    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    invoke-virtual {p3}, Lׅ/jm;->В()V

    .line 42
    .line 43
    .line 44
    :cond_0
    const/4 p3, 0x0

    .line 45
    iput-boolean p3, v0, Lׅ/o11;->Р:Z

    .line 46
    .line 47
    iget v5, v0, Lׅ/o11;->H:I

    .line 48
    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    iput p3, v0, Lׅ/o11;->H:I

    .line 52
    .line 53
    iget-object v5, v0, Lׅ/o11;->А:Lׅ/h11;

    .line 54
    .line 55
    const/16 v6, 0x16

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 61
    .line 62
    if-nez p5, :cond_2

    .line 63
    .line 64
    iput-boolean p3, v5, Lׅ/zz0;->y:Z

    .line 65
    .line 66
    iput-boolean p3, v5, Lׅ/zz0;->X:Z

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 73
    .line 74
    .line 75
    move-result p5

    .line 76
    if-ne p5, v4, :cond_3

    .line 77
    .line 78
    const-string p1, "pausePlaying STATE_EXITING"

    .line 79
    .line 80
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, p2, v3}, Lׅ/c01;->А(ILׅ/m22;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    goto :goto_5

    .line 89
    :cond_3
    const/4 p5, 0x2

    .line 90
    :try_start_1
    iput p5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 91
    .line 92
    iget-object v5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 93
    .line 94
    iget-boolean v6, v5, Lׅ/s01;->A:Z

    .line 95
    .line 96
    if-eqz v6, :cond_4

    .line 97
    .line 98
    iget-object v5, v5, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    move-object v5, v3

    .line 102
    :goto_1
    if-nez v5, :cond_5

    .line 103
    .line 104
    const-string p1, "!mPipeline"

    .line 105
    .line 106
    new-instance p3, Ljava/lang/Exception;

    .line 107
    .line 108
    invoke-direct {p3}, Ljava/lang/Exception;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-static {v2, p1, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, p2, v3}, Lׅ/c01;->А(ILׅ/m22;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_5
    :try_start_2
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 119
    .line 120
    .line 121
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 122
    if-eqz v0, :cond_6

    .line 123
    .line 124
    :try_start_3
    iget v2, v0, Lׅ/m22;->e:I

    .line 125
    .line 126
    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    .line 127
    .line 128
    .line 129
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 130
    if-eqz v2, :cond_6

    .line 131
    .line 132
    if-eqz p4, :cond_6

    .line 133
    .line 134
    const/4 p1, 0x3

    .line 135
    goto :goto_3

    .line 136
    :goto_2
    move-object v3, v0

    .line 137
    goto :goto_5

    .line 138
    :cond_6
    :goto_3
    iget-object p4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 139
    .line 140
    if-ne p1, v4, :cond_7

    .line 141
    .line 142
    :try_start_4
    invoke-virtual {p4}, Lׅ/n11;->А()V

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :catchall_1
    move-exception p1

    .line 147
    goto :goto_2

    .line 148
    :cond_7
    iget-boolean v2, p4, Lׅ/n11;->К:Z

    .line 149
    .line 150
    if-eqz v2, :cond_8

    .line 151
    .line 152
    invoke-virtual {p4}, Lׅ/n11;->А()V

    .line 153
    .line 154
    .line 155
    :cond_8
    :goto_4
    invoke-virtual {v5, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h(I)V

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 159
    .line 160
    invoke-virtual {p1, p5, v3, p3, p3}, Lׅ/m01;->Х(ILׅ/m22;ZZ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, p2, v0}, Lׅ/c01;->А(ILׅ/m22;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :goto_5
    invoke-virtual {v1, p2, v3}, Lׅ/c01;->А(ILׅ/m22;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method

.method public final Х(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->s:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    monitor-exit v0

    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/c01;->х()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 21
    .line 22
    const/16 v1, 0xf

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 28
    .line 29
    int-to-long v2, p1

    .line 30
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    monitor-exit v0

    .line 36
    throw p1
.end method

.method public final о()V
    .locals 15

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_9

    .line 6
    .line 7
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-ge v0, v1, :cond_1

    .line 14
    .line 15
    new-instance v1, Lׅ/da0;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lׅ/da0;-><init>(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move-object v1, v3

    .line 22
    :goto_0
    iput-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->a:Lׅ/da0;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 25
    .line 26
    sget-object v4, Lׅ/t01;->К:Lׅ/qa0;

    .line 27
    .line 28
    iget-object v1, v1, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 29
    .line 30
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 31
    .line 32
    const-string v5, "FAIL ensureCrashTransFD crashTransFileName="

    .line 33
    .line 34
    monitor-enter v4

    .line 35
    :try_start_0
    sget v6, Lׅ/t01;->K:I

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    if-gtz v6, :cond_3

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget-object v6, Ljava/io/File;->separator:Ljava/lang/String;

    .line 49
    .line 50
    new-instance v8, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v1, "PSPipelineThread.trans"

    .line 62
    .line 63
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget v6, Landroid/system/OsConstants;->S_IWUSR:I

    .line 71
    .line 72
    sget v8, Landroid/system/OsConstants;->S_IRUSR:I

    .line 73
    .line 74
    or-int/2addr v6, v8

    .line 75
    const v8, 0x80042

    .line 76
    .line 77
    .line 78
    invoke-static {v1, v8, v6, v7}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_open_fd_str(Ljava/lang/String;IIZ)I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-gtz v6, :cond_2

    .line 83
    .line 84
    const-string v6, "PSPipelineThread"

    .line 85
    .line 86
    new-instance v8, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v8, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {v6, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :catchall_0
    move-exception v0

    .line 103
    goto/16 :goto_a

    .line 104
    .line 105
    :cond_2
    sput v6, Lׅ/t01;->K:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    .line 107
    :cond_3
    :goto_1
    monitor-exit v4

    .line 108
    const/16 v1, 0x1d

    .line 109
    .line 110
    if-lt v0, v1, :cond_4

    .line 111
    .line 112
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->setAllowedCapturePolicy(I)V

    .line 115
    .line 116
    .line 117
    :cond_4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 118
    .line 119
    const-class v1, Lcom/maxmpz/audioplayer/Application;

    .line 120
    .line 121
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    move-object v9, v0

    .line 126
    check-cast v9, Lcom/maxmpz/audioplayer/Application;

    .line 127
    .line 128
    invoke-static {}, Lׅ/ty1;->А()V

    .line 129
    .line 130
    .line 131
    new-instance v1, Lׅ/u10;

    .line 132
    .line 133
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 134
    .line 135
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р:Lcom/maxmpz/widget/StateBus;

    .line 136
    .line 137
    invoke-direct {v1, p0, v0, v4}, Lׅ/u10;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;Lcom/maxmpz/widget/StateBus;)V

    .line 138
    .line 139
    .line 140
    iput-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 148
    .line 149
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 150
    .line 151
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    iput-object v4, v0, Lׅ/c01;->X:Lׅ/i;

    .line 156
    .line 157
    iput-object v5, v0, Lׅ/c01;->Х:Landroid/os/Looper;

    .line 158
    .line 159
    invoke-virtual {v0}, Lׅ/c01;->В()V

    .line 160
    .line 161
    .line 162
    new-instance v0, Landroid/os/HandlerThread;

    .line 163
    .line 164
    const-string v4, "scan decode"

    .line 165
    .line 166
    invoke-direct {v0, v4, v7}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 170
    .line 171
    .line 172
    new-instance v4, Lׅ/w01;

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-object v5, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 179
    .line 180
    invoke-direct {v4, v9, v0, v5}, Lׅ/w01;-><init>(Lcom/maxmpz/audioplayer/Application;Landroid/os/Looper;Lcom/maxmpz/widget/MsgBus;)V

    .line 181
    .line 182
    .line 183
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->l:Lׅ/w01;

    .line 184
    .line 185
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 186
    .line 187
    new-instance v4, Lׅ/p01;

    .line 188
    .line 189
    iget-object v5, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 190
    .line 191
    iget-object v6, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 192
    .line 193
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-direct {v4, v6}, Lׅ/p01;-><init>(Landroid/content/res/Resources;)V

    .line 198
    .line 199
    .line 200
    iput-object v4, v0, Lׅ/o11;->Х:Lׅ/p01;

    .line 201
    .line 202
    const-string v4, "__RestProvider"

    .line 203
    .line 204
    invoke-virtual {v9, v4}, Lcom/maxmpz/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    const-string v6, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 209
    .line 210
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    move-object v11, v4

    .line 214
    check-cast v11, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 215
    .line 216
    new-instance v8, Lׅ/eh1;

    .line 217
    .line 218
    iget-object v10, v0, Lׅ/o11;->х:Lׅ/bf1;

    .line 219
    .line 220
    iget-object v4, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H:Lcom/maxmpz/widget/StateBus;

    .line 221
    .line 222
    const v6, 0x7f0d00a2

    .line 223
    .line 224
    .line 225
    invoke-interface {v4, v6}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    instance-of v6, v4, Lׅ/m22;

    .line 230
    .line 231
    if-eqz v6, :cond_5

    .line 232
    .line 233
    check-cast v4, Lׅ/m22;

    .line 234
    .line 235
    invoke-virtual {v4}, Lׅ/m22;->p()Z

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    if-nez v6, :cond_5

    .line 240
    .line 241
    move-object v12, v4

    .line 242
    goto :goto_2

    .line 243
    :cond_5
    move-object v12, v3

    .line 244
    :goto_2
    iget-object v13, v0, Lׅ/o11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 245
    .line 246
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 247
    .line 248
    .line 249
    move-result-object v14

    .line 250
    invoke-direct/range {v8 .. v14}, Lׅ/eh1;-><init>(Landroid/content/Context;Lׅ/bf1;Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/m22;Lcom/maxmpz/widget/MsgBus;Lׅ/gk1;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v8}, Lׅ/eh1;->postCreate()V

    .line 254
    .line 255
    .line 256
    iput-object v8, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 257
    .line 258
    new-instance v3, Lׅ/w01;

    .line 259
    .line 260
    iget-object v4, v0, Lׅ/o11;->х:Lׅ/bf1;

    .line 261
    .line 262
    invoke-direct {v3, v9, v4, v11}, Lׅ/w01;-><init>(Lcom/maxmpz/audioplayer/Application;Lׅ/bf1;Lcom/maxmpz/audioplayer/rest/RestProvider;)V

    .line 263
    .line 264
    .line 265
    iput-object v3, v0, Lׅ/o11;->x:Lׅ/w01;

    .line 266
    .line 267
    const-string v0, "power"

    .line 268
    .line 269
    invoke-virtual {v9, v0}, Lcom/maxmpz/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Landroid/os/PowerManager;

    .line 274
    .line 275
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 276
    .line 277
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    if-eqz v0, :cond_7

    .line 281
    .line 282
    const-string v4, "PSForegroundHelper:playing"

    .line 283
    .line 284
    invoke-virtual {v0, v2, v4}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    iput-object v4, v3, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 289
    .line 290
    if-eqz v4, :cond_6

    .line 291
    .line 292
    invoke-virtual {v4, v7}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 293
    .line 294
    .line 295
    :cond_6
    :try_start_1
    const-string v4, "PSForegroundHelper:temp"

    .line 296
    .line 297
    invoke-virtual {v0, v2, v4}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    iput-object v0, v3, Lׅ/c01;->у:Landroid/os/PowerManager$WakeLock;

    .line 302
    .line 303
    if-eqz v0, :cond_7

    .line 304
    .line 305
    invoke-virtual {v0, v7}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 306
    .line 307
    .line 308
    goto :goto_3

    .line 309
    :catchall_1
    move-exception v0

    .line 310
    const-string v3, "PSForegroundHelper"

    .line 311
    .line 312
    const-string v4, ""

    .line 313
    .line 314
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 315
    .line 316
    .line 317
    :cond_7
    :goto_3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 318
    .line 319
    invoke-virtual {v0}, Lׅ/i;->А()V

    .line 320
    .line 321
    .line 322
    new-instance v0, Lׅ/q01;

    .line 323
    .line 324
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 325
    .line 326
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H:Lcom/maxmpz/widget/StateBus;

    .line 331
    .line 332
    invoke-direct {v0, v9, v3, v4}, Lׅ/q01;-><init>(Lcom/maxmpz/audioplayer/Application;Landroid/os/Looper;Lcom/maxmpz/widget/StateBus;)V

    .line 333
    .line 334
    .line 335
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 336
    .line 337
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 338
    .line 339
    invoke-virtual {v0}, Lׅ/zz0;->Х()V

    .line 340
    .line 341
    .line 342
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->E:Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

    .line 343
    .line 344
    if-nez v0, :cond_8

    .line 345
    .line 346
    new-instance v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

    .line 347
    .line 348
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;-><init>()V

    .line 349
    .line 350
    .line 351
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->E:Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

    .line 352
    .line 353
    :cond_8
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 354
    .line 355
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 356
    .line 357
    const/16 v5, 0x1a

    .line 358
    .line 359
    const/4 v6, 0x2

    .line 360
    if-lt v4, v5, :cond_b

    .line 361
    .line 362
    new-instance v4, Landroid/content/IntentFilter;

    .line 363
    .line 364
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 365
    .line 366
    .line 367
    const-string v8, "android.bluetooth.a2dp.profile.action.CODEC_CONFIG_CHANGED"

    .line 368
    .line 369
    invoke-virtual {v4, v8}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    const-string v8, "android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED"

    .line 373
    .line 374
    invoke-virtual {v4, v8}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    const/16 v8, 0x3e8

    .line 378
    .line 379
    invoke-virtual {v4, v8}, Landroid/content/IntentFilter;->setPriority(I)V

    .line 380
    .line 381
    .line 382
    invoke-static {v3, v0, v4}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 383
    .line 384
    .line 385
    new-instance v0, Lׅ/g7;

    .line 386
    .line 387
    invoke-direct {v0, v3}, Lׅ/g7;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;)V

    .line 388
    .line 389
    .line 390
    iget-object v3, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v3, Landroid/content/Context;

    .line 393
    .line 394
    if-nez v3, :cond_9

    .line 395
    .line 396
    goto :goto_4

    .line 397
    :cond_9
    :try_start_2
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    if-eqz v4, :cond_b

    .line 402
    .line 403
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 404
    .line 405
    .line 406
    move-result v8

    .line 407
    if-nez v8, :cond_a

    .line 408
    .line 409
    goto :goto_4

    .line 410
    :cond_a
    iget-object v0, v0, Lׅ/g7;->X:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v0, Lׅ/pb;

    .line 413
    .line 414
    invoke-virtual {v4, v3, v0, v6}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 415
    .line 416
    .line 417
    goto :goto_4

    .line 418
    :catchall_2
    move-exception v0

    .line 419
    const-string v3, "BTAnalyzeHelper"

    .line 420
    .line 421
    const-string v4, ""

    .line 422
    .line 423
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 424
    .line 425
    .line 426
    :cond_b
    :goto_4
    new-instance v0, Landroid/content/IntentFilter;

    .line 427
    .line 428
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 429
    .line 430
    .line 431
    const-string v3, "android.intent.action.MEDIA_UNMOUNTED"

    .line 432
    .line 433
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    const-string v3, "android.intent.action.MEDIA_EJECT"

    .line 437
    .line 438
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    const-string v3, "android.intent.action.UMS_CONNECTED"

    .line 442
    .line 443
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    const-string v3, "file"

    .line 447
    .line 448
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 452
    .line 453
    iget-object v8, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->G:Lׅ/g41;

    .line 454
    .line 455
    iget-object v9, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 456
    .line 457
    invoke-static {v4, v8, v0, v9, v6}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 458
    .line 459
    .line 460
    new-instance v0, Landroid/content/IntentFilter;

    .line 461
    .line 462
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 463
    .line 464
    .line 465
    const-string v4, "android.intent.action.MEDIA_MOUNTED"

    .line 466
    .line 467
    invoke-virtual {v0, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 474
    .line 475
    iget-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->I:Lׅ/g41;

    .line 476
    .line 477
    iget-object v8, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 478
    .line 479
    invoke-static {v3, v4, v0, v8, v6}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 480
    .line 481
    .line 482
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->a:Lׅ/da0;

    .line 483
    .line 484
    if-eqz v0, :cond_c

    .line 485
    .line 486
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 487
    .line 488
    new-instance v4, Landroid/content/IntentFilter;

    .line 489
    .line 490
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 491
    .line 492
    .line 493
    const-string v6, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    .line 494
    .line 495
    invoke-virtual {v4, v6}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    invoke-static {v3, v0, v4}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 499
    .line 500
    .line 501
    :cond_c
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b:Lׅ/d01;

    .line 502
    .line 503
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 504
    .line 505
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 506
    .line 507
    .line 508
    new-instance v4, Landroid/content/IntentFilter;

    .line 509
    .line 510
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 511
    .line 512
    .line 513
    const-string v6, "com.maxmpz.audioplayer.ACTION_FOREGROUND_PROTECTOR"

    .line 514
    .line 515
    invoke-virtual {v4, v6}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    :try_start_3
    iget-object v6, v0, Lׅ/d01;->B:Ljava/lang/Object;

    .line 519
    .line 520
    check-cast v6, Lׅ/h11;

    .line 521
    .line 522
    const/4 v8, 0x4

    .line 523
    invoke-static {v3, v0, v4, v6, v8}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 524
    .line 525
    .line 526
    goto :goto_5

    .line 527
    :catchall_3
    move-exception v0

    .line 528
    const-string v3, "PSForegroundProtectorReceiver"

    .line 529
    .line 530
    const-string v4, ""

    .line 531
    .line 532
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 533
    .line 534
    .line 535
    :goto_5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 536
    .line 537
    invoke-virtual {v0}, Lׅ/z01;->Х()V

    .line 538
    .line 539
    .line 540
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 541
    .line 542
    iget-object v3, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 543
    .line 544
    if-nez v3, :cond_d

    .line 545
    .line 546
    goto :goto_6

    .line 547
    :cond_d
    sget-object v4, Lׅ/p20;->o1:Lׅ/mt1;

    .line 548
    .line 549
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 550
    .line 551
    if-eqz v4, :cond_e

    .line 552
    .line 553
    new-instance v4, Lׅ/n01;

    .line 554
    .line 555
    iget-object v6, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 556
    .line 557
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 558
    .line 559
    .line 560
    move-result-object v1

    .line 561
    invoke-direct {v4, v6, v1, v3}, Lׅ/n01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/os/Looper;Lׅ/ls0;)V

    .line 562
    .line 563
    .line 564
    iput-object v4, v0, Lׅ/m01;->K:Lׅ/n01;

    .line 565
    .line 566
    :cond_e
    iget-object v1, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 567
    .line 568
    if-eqz v1, :cond_f

    .line 569
    .line 570
    invoke-virtual {v1, v2}, Lׅ/ls0;->N(Z)V

    .line 571
    .line 572
    .line 573
    :cond_f
    new-instance v1, Lׅ/l01;

    .line 574
    .line 575
    invoke-direct {v1, v0, v3}, Lׅ/l01;-><init>(Lׅ/m01;Lׅ/ls0;)V

    .line 576
    .line 577
    .line 578
    iget-object v2, v0, Lׅ/m01;->B:Lׅ/e01;

    .line 579
    .line 580
    new-instance v4, Lׅ/m;

    .line 581
    .line 582
    const/16 v6, 0xc

    .line 583
    .line 584
    invoke-direct {v4, v3, v1, v0, v6}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 588
    .line 589
    .line 590
    :goto_6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->i:Lׅ/h01;

    .line 591
    .line 592
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 593
    .line 594
    .line 595
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 596
    .line 597
    if-ge v1, v5, :cond_10

    .line 598
    .line 599
    goto :goto_7

    .line 600
    :cond_10
    sget-object v1, Lׅ/p20;->F0:Lׅ/mt1;

    .line 601
    .line 602
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 603
    .line 604
    if-eqz v1, :cond_11

    .line 605
    .line 606
    invoke-virtual {v0}, Lׅ/in0;->В()V

    .line 607
    .line 608
    .line 609
    :cond_11
    :goto_7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 610
    .line 611
    invoke-virtual {v0}, Lׅ/s01;->B()V

    .line 612
    .line 613
    .line 614
    sget v0, Lcom/maxmpz/audioplayer/player/HeadsetMicroService;->B:I

    .line 615
    .line 616
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 617
    .line 618
    :try_start_4
    new-instance v1, Landroid/content/Intent;

    .line 619
    .line 620
    const-class v2, Lcom/maxmpz/audioplayer/player/HeadsetMicroService;

    .line 621
    .line 622
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v0, v1}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 626
    .line 627
    .line 628
    goto :goto_8

    .line 629
    :catchall_4
    move-exception v0

    .line 630
    const-string v1, "HeadsetMicroService"

    .line 631
    .line 632
    const-string v2, ""

    .line 633
    .line 634
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 635
    .line 636
    .line 637
    :goto_8
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 638
    .line 639
    iget-object v1, v0, Lׅ/jm;->X:Ljava/lang/Object;

    .line 640
    .line 641
    check-cast v1, Lcom/maxmpz/widget/StateBus;

    .line 642
    .line 643
    const v2, 0x7f0d00c3

    .line 644
    .line 645
    .line 646
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 647
    .line 648
    .line 649
    move-result v2

    .line 650
    if-lez v2, :cond_12

    .line 651
    .line 652
    const v3, 0x7f0d04dd

    .line 653
    .line 654
    .line 655
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 656
    .line 657
    .line 658
    move-result v1

    .line 659
    invoke-virtual {v0, v2, v1}, Lׅ/jm;->B(IZ)V

    .line 660
    .line 661
    .line 662
    :cond_12
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 663
    .line 664
    iget-boolean v1, v0, Lׅ/uz0;->x:Z

    .line 665
    .line 666
    if-eqz v1, :cond_13

    .line 667
    .line 668
    iput-boolean v7, v0, Lׅ/uz0;->x:Z

    .line 669
    .line 670
    const/4 v1, -0x1

    .line 671
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 672
    .line 673
    .line 674
    :cond_13
    :goto_9
    return-void

    .line 675
    :goto_a
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 676
    throw v0
.end method

.method public final р()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/jm;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    const v1, 0x7f0d00c3

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const-wide/16 v6, 0x0

    .line 17
    .line 18
    cmp-long v8, v2, v6

    .line 19
    .line 20
    if-lez v8, :cond_0

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v2, 0x7f0d009c

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v2, v1, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->i:Lׅ/h01;

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/in0;->B()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 42
    .line 43
    iget-object v1, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 44
    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    sget-boolean v2, Lׅ/gx0;->f:Z

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    sget-object v2, Lׅ/p20;->N:Lׅ/mt1;

    .line 52
    .line 53
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 54
    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    :cond_1
    invoke-virtual {v1, v5}, Lׅ/ls0;->N(Z)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v1, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lׅ/fs0;

    .line 63
    .line 64
    iget-object v1, v1, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    new-instance v2, Landroid/media/AudioAttributes$Builder;

    .line 69
    .line 70
    invoke-direct {v2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v3, 0x3

    .line 74
    invoke-virtual {v2, v3}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    iput-object v4, v0, Lׅ/m01;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 86
    .line 87
    :cond_4
    iget-object v0, v0, Lׅ/m01;->K:Lׅ/n01;

    .line 88
    .line 89
    const/4 v1, 0x1

    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 93
    .line 94
    .line 95
    :cond_5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->E:Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

    .line 96
    .line 97
    if-nez v0, :cond_6

    .line 98
    .line 99
    new-instance v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

    .line 100
    .line 101
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->E:Lcom/maxmpz/audioplayer/player/bt/BTReceiver;

    .line 105
    .line 106
    :cond_6
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 107
    .line 108
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    const/16 v8, 0x1a

    .line 111
    .line 112
    if-lt v3, v8, :cond_7

    .line 113
    .line 114
    :try_start_0
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    const-string v2, "BTReceiver"

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {v2, v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 126
    .line 127
    .line 128
    :cond_7
    :goto_0
    :try_start_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->G:Lׅ/g41;

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 133
    .line 134
    .line 135
    :catch_0
    :try_start_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 136
    .line 137
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->I:Lׅ/g41;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catch_1
    nop

    .line 144
    :goto_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->a:Lׅ/da0;

    .line 145
    .line 146
    if-eqz v0, :cond_8

    .line 147
    .line 148
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 149
    .line 150
    :try_start_3
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 151
    .line 152
    .line 153
    :catch_2
    :cond_8
    :try_start_4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 154
    .line 155
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b:Lׅ/d01;

    .line 156
    .line 157
    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :catch_3
    nop

    .line 162
    :goto_2
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->G:Lׅ/g41;

    .line 163
    .line 164
    iput-object v4, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->I:Lׅ/g41;

    .line 165
    .line 166
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 167
    .line 168
    if-eqz v0, :cond_9

    .line 169
    .line 170
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 171
    .line 172
    iget-object v2, v2, Lׅ/o11;->К:Lׅ/m22;

    .line 173
    .line 174
    const/4 v3, 0x7

    .line 175
    invoke-virtual {v0, v3, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 180
    .line 181
    .line 182
    :cond_9
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 183
    .line 184
    if-eqz v0, :cond_a

    .line 185
    .line 186
    invoke-virtual {v0}, Lׅ/u10;->B()V

    .line 187
    .line 188
    .line 189
    :cond_a
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 190
    .line 191
    invoke-virtual {v0}, Lׅ/zz0;->В()V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 195
    .line 196
    monitor-enter v0

    .line 197
    :try_start_5
    sget-object v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->J:Lׅ/ta0;

    .line 198
    .line 199
    monitor-enter v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 200
    :try_start_6
    sget-object v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 201
    .line 202
    invoke-static {v3, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-eqz v3, :cond_b

    .line 207
    .line 208
    sput-object v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :catchall_1
    move-exception v1

    .line 212
    goto/16 :goto_9

    .line 213
    .line 214
    :cond_b
    :goto_3
    :try_start_7
    monitor-exit v2

    .line 215
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 216
    .line 217
    const-string v3, ""

    .line 218
    .line 219
    const-string v8, "PSForegroundHelper"

    .line 220
    .line 221
    iget-boolean v9, v2, Lׅ/c01;->Н:Z

    .line 222
    .line 223
    if-eqz v9, :cond_c

    .line 224
    .line 225
    const-string v9, "isForegroundVolatile"

    .line 226
    .line 227
    invoke-static {v8, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2, v1}, Lׅ/c01;->B(Z)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 231
    .line 232
    .line 233
    :cond_c
    :try_start_8
    iget-object v9, v2, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 234
    .line 235
    if-eqz v9, :cond_d

    .line 236
    .line 237
    invoke-virtual {v9}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 238
    .line 239
    .line 240
    goto :goto_4

    .line 241
    :catchall_2
    move-exception v9

    .line 242
    :try_start_9
    invoke-static {v8, v3, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 243
    .line 244
    .line 245
    :cond_d
    :goto_4
    :try_start_a
    iget-object v2, v2, Lׅ/c01;->у:Landroid/os/PowerManager$WakeLock;

    .line 246
    .line 247
    if-eqz v2, :cond_e

    .line 248
    .line 249
    invoke-virtual {v2}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 250
    .line 251
    .line 252
    goto :goto_5

    .line 253
    :catchall_3
    move-exception v2

    .line 254
    :try_start_b
    invoke-static {v8, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 255
    .line 256
    .line 257
    :cond_e
    :goto_5
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 258
    .line 259
    invoke-virtual {v2, v5, v5}, Lׅ/m01;->А(IZ)V

    .line 260
    .line 261
    .line 262
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 263
    .line 264
    invoke-virtual {v2, v5, v1}, Lׅ/o11;->o(IZ)V

    .line 265
    .line 266
    .line 267
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 268
    .line 269
    invoke-virtual {v2}, Lׅ/o11;->А()V

    .line 270
    .line 271
    .line 272
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 273
    .line 274
    iget-object v2, v2, Lׅ/o11;->К:Lׅ/m22;

    .line 275
    .line 276
    iget-object v3, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 277
    .line 278
    if-eqz v3, :cond_11

    .line 279
    .line 280
    if-eqz v2, :cond_10

    .line 281
    .line 282
    invoke-virtual {v2}, Lׅ/m22;->p()Z

    .line 283
    .line 284
    .line 285
    move-result v6

    .line 286
    if-eqz v6, :cond_f

    .line 287
    .line 288
    const/4 v6, 0x2

    .line 289
    goto :goto_6

    .line 290
    :cond_f
    const/4 v6, 0x1

    .line 291
    :goto_6
    iget-wide v7, v2, Lׅ/m22;->В:J

    .line 292
    .line 293
    invoke-virtual {v3, v6, v7, v8}, Lׅ/i;->C(IJ)V

    .line 294
    .line 295
    .line 296
    goto :goto_7

    .line 297
    :catchall_4
    move-exception v1

    .line 298
    goto/16 :goto_a

    .line 299
    .line 300
    :cond_10
    invoke-virtual {v3, v5, v6, v7}, Lׅ/i;->C(IJ)V

    .line 301
    .line 302
    .line 303
    :goto_7
    invoke-virtual {v3}, Lׅ/i;->К()V

    .line 304
    .line 305
    .line 306
    :cond_11
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 307
    .line 308
    invoke-virtual {v2}, Lׅ/n11;->А()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2}, Lׅ/n11;->В()V

    .line 312
    .line 313
    .line 314
    iput-boolean v5, v2, Lׅ/n11;->К:Z

    .line 315
    .line 316
    iput-boolean v5, v2, Lׅ/n11;->K:Z

    .line 317
    .line 318
    iput-boolean v1, v2, Lׅ/n11;->Н:Z

    .line 319
    .line 320
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 321
    .line 322
    iput-boolean v1, v2, Lׅ/bt;->A:Z

    .line 323
    .line 324
    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 328
    .line 329
    iput-boolean v1, v2, Lׅ/bt;->A:Z

    .line 330
    .line 331
    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->l:Lׅ/w01;

    .line 335
    .line 336
    if-eqz v2, :cond_12

    .line 337
    .line 338
    iget-object v3, v2, Lׅ/w01;->A:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v3, Lׅ/v8;

    .line 341
    .line 342
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    const/4 v5, -0x1

    .line 346
    invoke-virtual {v3, v5}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 347
    .line 348
    .line 349
    iget-object v2, v2, Lׅ/w01;->А:Ljava/lang/Object;

    .line 350
    .line 351
    check-cast v2, Landroid/os/HandlerThread;

    .line 352
    .line 353
    invoke-virtual {v2}, Landroid/os/HandlerThread;->quitSafely()Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 354
    .line 355
    .line 356
    const-wide/16 v5, 0x3e8

    .line 357
    .line 358
    :try_start_c
    invoke-virtual {v2, v5, v6}, Ljava/lang/Thread;->join(J)V
    :try_end_c
    .catch Ljava/lang/InterruptedException; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 359
    .line 360
    .line 361
    goto :goto_8

    .line 362
    :catch_4
    move-exception v2

    .line 363
    :try_start_d
    const-string v3, "ScanDecodeAPI"

    .line 364
    .line 365
    const-string v5, ""

    .line 366
    .line 367
    invoke-static {v3, v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 368
    .line 369
    .line 370
    :cond_12
    :goto_8
    iget-object v2, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 371
    .line 372
    invoke-virtual {v2}, Lׅ/z01;->х()V

    .line 373
    .line 374
    .line 375
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 376
    .line 377
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 378
    .line 379
    invoke-virtual {v1}, Lׅ/s01;->А()V

    .line 380
    .line 381
    .line 382
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 383
    .line 384
    invoke-virtual {v1}, Lׅ/o11;->В()V

    .line 385
    .line 386
    .line 387
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-virtual {v1}, Lׅ/gk1;->close()V

    .line 392
    .line 393
    .line 394
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 395
    .line 396
    if-eqz v1, :cond_13

    .line 397
    .line 398
    invoke-virtual {v1}, Lׅ/q01;->В()V

    .line 399
    .line 400
    .line 401
    :cond_13
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 402
    .line 403
    iget-object v2, v1, Lׅ/m01;->y:Lׅ/o01;

    .line 404
    .line 405
    if-eqz v2, :cond_14

    .line 406
    .line 407
    iput-object v4, v2, Lׅ/o01;->B:Ljava/lang/Object;

    .line 408
    .line 409
    :cond_14
    iput-object v4, v1, Lׅ/m01;->y:Lׅ/o01;

    .line 410
    .line 411
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О:Landroid/os/HandlerThread;

    .line 412
    .line 413
    invoke-virtual {v1}, Landroid/os/HandlerThread;->quit()Z
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 414
    .line 415
    .line 416
    monitor-exit v0

    .line 417
    return-void

    .line 418
    :goto_9
    :try_start_e
    monitor-exit v2

    .line 419
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 420
    :goto_a
    monitor-exit v0

    .line 421
    throw v1
.end method

.method public final с()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    invoke-static {v1, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/q01;->Х()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    sget-object v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->J:Lׅ/ta0;

    .line 23
    .line 24
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :try_start_1
    sput-object p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :catchall_1
    move-exception v2

    .line 31
    :try_start_3
    monitor-exit v1

    .line 32
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 33
    :goto_1
    monitor-exit v0

    .line 34
    throw v1
.end method

.method public final у(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    const-string p1, "PSPipelineManager"

    .line 16
    .line 17
    const-string v0, "duckPlaying !mPipeline"

    .line 18
    .line 19
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    if-nez p1, :cond_2

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 28
    .line 29
    const/16 v2, 0x16

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->с(Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/zz0;->X:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Lׅ/p20;->x0:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-boolean v0, v0, Lׅ/zz0;->y:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    sget-object v0, Lׅ/p20;->i0:Lׅ/mt1;

    .line 18
    .line 19
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    :cond_1
    const v0, 0x1b7740

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    const/16 v0, 0x1388

    .line 28
    .line 29
    :goto_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Х(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
