.class public final Lcom/auris/audioplayer/player/PlayerServiceCore;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/g61;
.implements Lcom/auris/widget/MsgBusSubscriber;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "UnclosedTrace"
    }
.end annotation


# static fields
.field public static final I:Lׅ/kc0;

.field public static J:Lcom/auris/audioplayer/player/PlayerServiceCore;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Lcom/auris/audioplayer/player/PlayerService;

.field public final C:Lׅ/c21;

.field public D:Lcom/auris/audioplayer/player/bt/BTReceiver;

.field public E:Lׅ/sl1;

.field public F:Lׅ/j51;

.field public G:Lׅ/j51;

.field public final H:Lcom/auris/widget/StateBus;

.field public final K:Lׅ/i;

.field public final O:Lׅ/k21;

.field public final P:Lcom/auris/widget/MsgBus;

.field public final X:Landroid/content/Context;

.field public a:Lׅ/nb0;

.field public final b:Lׅ/g11;

.field public final c:Lׅ/v11;

.field public final d:Lׅ/w11;

.field public final e:Lׅ/p21;

.field public final f:Lׅ/f11;

.field public final g:Lׅ/o21;

.field public final h:Lׅ/p11;

.field public final i:Lׅ/k11;

.field public final j:Lׅ/c11;

.field public k:Lׅ/g30;

.field public l:Lׅ/z11;

.field public m:Lׅ/t11;

.field public n:Lׅ/i11;

.field public final o:Lׅ/y01;

.field public final p:Lcom/auris/widget/MsgBus;

.field public final q:Ljava/lang/StringBuilder;

.field public r:Z

.field public s:Z

.field public t:I

.field public u:J

.field public v:J

.field public w:J

.field public final x:Landroid/media/AudioManager;

.field public final y:Lcom/auris/audioplayer/plugin/NativePluginManager;

.field public z:Lׅ/j11;

.field public final О:Landroid/os/HandlerThread;

.field public final Р:Lcom/auris/widget/StateBus;

.field public final С:Lׅ/wv;

.field public final о:Lׅ/h11;

.field public final р:Lcom/auris/widget/MsgBus;

.field public final с:Lׅ/an;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/kc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->I:Lׅ/kc0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerService;)V
    .locals 15

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 7
    .line 8
    new-instance v6, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v6, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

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
    iput-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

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
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.plugin.NativePluginManager"

    .line 43
    .line 44
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast v3, Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 48
    .line 49
    iput-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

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
    const-string v5, "null cannot be cast to non-null type com.auris.widget.bitmaps.AAProvider"

    .line 58
    .line 59
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v4, Lׅ/i;

    .line 63
    .line 64
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 65
    .line 66
    new-instance v4, Lׅ/w11;

    .line 67
    .line 68
    invoke-direct {v4, p0}, Lׅ/w11;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;)V

    .line 69
    .line 70
    .line 71
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->d:Lׅ/w11;

    .line 72
    .line 73
    new-instance v4, Lׅ/c11;

    .line 74
    .line 75
    invoke-direct {v4, p0, v6}, Lׅ/c11;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 79
    .line 80
    new-instance v4, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->q:Ljava/lang/StringBuilder;

    .line 86
    .line 87
    new-instance v4, Lׅ/j51;

    .line 88
    .line 89
    const/4 v5, 0x1

    .line 90
    invoke-direct {v4, p0, v5}, Lׅ/j51;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;I)V

    .line 91
    .line 92
    .line 93
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->F:Lׅ/j51;

    .line 94
    .line 95
    new-instance v4, Lׅ/j51;

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-direct {v4, p0, v7}, Lׅ/j51;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;I)V

    .line 99
    .line 100
    .line 101
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->G:Lׅ/j51;

    .line 102
    .line 103
    const-class v4, Lcom/auris/app/base/BaseApplication;

    .line 104
    .line 105
    invoke-static {v0, v4}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 110
    .line 111
    invoke-static {}, Lׅ/u31;->d()Z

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
    iget-object v4, v0, Lcom/auris/widget/app/BasePowerWidgetApplication;->A:Lׅ/lx1;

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
    iput-object v8, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->О:Landroid/os/HandlerThread;

    .line 134
    .line 135
    sget v9, Lׅ/e11;->В:I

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
    new-instance v9, Lׅ/k21;

    .line 147
    .line 148
    invoke-direct {v9, v8, p0}, Lׅ/ou;-><init>(Landroid/os/Looper;Lcom/auris/audioplayer/player/PlayerServiceCore;)V

    .line 149
    .line 150
    .line 151
    iput-object v9, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 152
    .line 153
    new-instance v10, Lׅ/y01;

    .line 154
    .line 155
    invoke-direct {v10, v8, p0}, Lׅ/ou;-><init>(Landroid/os/Looper;Lcom/auris/audioplayer/player/PlayerServiceCore;)V

    .line 156
    .line 157
    .line 158
    iput-boolean v5, v10, Lׅ/y01;->x:Z

    .line 159
    .line 160
    iput-object v10, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 161
    .line 162
    new-instance v8, Lׅ/h11;

    .line 163
    .line 164
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-direct {v8, v5, v0, p0}, Lׅ/h11;-><init>(Landroid/os/Looper;Lcom/auris/app/base/BaseApplication;Lcom/auris/audioplayer/player/PlayerServiceCore;)V

    .line 169
    .line 170
    .line 171
    iput-object v8, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->о:Lׅ/h11;

    .line 172
    .line 173
    const-string v5, "DataCmdExecutor"

    .line 174
    .line 175
    invoke-virtual {v0, v5}, Lcom/auris/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    new-instance v5, Lׅ/g11;

    .line 179
    .line 180
    invoke-direct {v5, v9}, Lׅ/g11;-><init>(Lׅ/k21;)V

    .line 181
    .line 182
    .line 183
    iput-object v5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->b:Lׅ/g11;

    .line 184
    .line 185
    const v5, 0x7f0d0033

    .line 186
    .line 187
    .line 188
    invoke-virtual {v4, v5}, Lׅ/lx1;->B(I)Lcom/auris/widget/StateBus;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    iput-object v11, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->H:Lcom/auris/widget/StateBus;

    .line 193
    .line 194
    invoke-interface {v11}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    iput-object v12, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 199
    .line 200
    const v5, 0x7f0d0034

    .line 201
    .line 202
    .line 203
    iget-object v0, v0, Lcom/auris/widget/app/BasePowerWidgetApplication;->B:Lׅ/ew0;

    .line 204
    .line 205
    invoke-virtual {v0, v5}, Lׅ/ew0;->getMsgBus(I)Lcom/auris/widget/MsgBus;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->р:Lcom/auris/widget/MsgBus;

    .line 210
    .line 211
    const v0, 0x7f0d015b

    .line 212
    .line 213
    .line 214
    invoke-virtual {v4, v0}, Lׅ/lx1;->B(I)Lcom/auris/widget/StateBus;

    .line 215
    .line 216
    .line 217
    move-result-object v13

    .line 218
    iput-object v13, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->Р:Lcom/auris/widget/StateBus;

    .line 219
    .line 220
    invoke-interface {v13}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->p:Lcom/auris/widget/MsgBus;

    .line 225
    .line 226
    new-instance v0, Lׅ/an;

    .line 227
    .line 228
    invoke-direct {v0, p0, v9, v11}, Lׅ/an;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/k21;Lcom/auris/widget/StateBus;)V

    .line 229
    .line 230
    .line 231
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 232
    .line 233
    new-instance v0, Lׅ/k11;

    .line 234
    .line 235
    new-instance v4, Lׅ/О;

    .line 236
    .line 237
    const/16 v5, 0x12

    .line 238
    .line 239
    invoke-direct {v4, v5, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    invoke-direct {v0, v1, v10, v4}, Lׅ/k11;-><init>(Lcom/auris/audioplayer/player/PlayerService;Lׅ/y01;Lׅ/О;)V

    .line 243
    .line 244
    .line 245
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->i:Lׅ/k11;

    .line 246
    .line 247
    new-instance v0, Lׅ/c21;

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
    invoke-direct/range {v0 .. v5}, Lׅ/c21;-><init>(Lcom/auris/audioplayer/player/PlayerService;Lcom/auris/audioplayer/player/PlayerServiceCore;Lcom/auris/audioplayer/plugin/NativePluginManager;Landroid/os/Looper;Landroid/media/AudioManager;)V

    .line 256
    .line 257
    .line 258
    move-object v14, v5

    .line 259
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 260
    .line 261
    new-instance v0, Lׅ/v11;

    .line 262
    .line 263
    invoke-direct {v0, p0, v6, v10, v14}, Lׅ/v11;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/y01;Landroid/media/AudioManager;)V

    .line 264
    .line 265
    .line 266
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 267
    .line 268
    new-instance v3, Lׅ/p21;

    .line 269
    .line 270
    invoke-direct {v3, p0, v0, v9, v12}, Lׅ/p21;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/v11;Lׅ/k21;Lcom/auris/widget/MsgBus;)V

    .line 271
    .line 272
    .line 273
    iput-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 274
    .line 275
    new-instance v4, Lׅ/p11;

    .line 276
    .line 277
    invoke-direct {v4, p0, v8, v10, v9}, Lׅ/p11;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/h11;Lׅ/y01;Lׅ/k21;)V

    .line 278
    .line 279
    .line 280
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 281
    .line 282
    new-instance v0, Lׅ/f11;

    .line 283
    .line 284
    move-object v1, p0

    .line 285
    move-object v2, v6

    .line 286
    move-object v5, v13

    .line 287
    invoke-direct/range {v0 .. v5}, Lׅ/f11;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/p21;Lׅ/p11;Lcom/auris/widget/StateBus;)V

    .line 288
    .line 289
    .line 290
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 291
    .line 292
    new-instance v0, Lׅ/o21;

    .line 293
    .line 294
    invoke-direct {v0, v14, v9}, Lׅ/o21;-><init>(Landroid/media/AudioManager;Lׅ/k21;)V

    .line 295
    .line 296
    .line 297
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 298
    .line 299
    new-instance v0, Lׅ/wv;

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
    invoke-direct/range {v0 .. v5}, Lׅ/wv;-><init>(Lcom/auris/audioplayer/player/PlayerService;Landroid/media/AudioManager;Lcom/auris/widget/StateBus;Lׅ/p11;Lׅ/k21;)V

    .line 307
    .line 308
    .line 309
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 310
    .line 311
    const v0, 0x7f0d0315

    .line 312
    .line 313
    .line 314
    :try_start_0
    invoke-interface {v3, v0}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    check-cast v0, Lׅ/kt0;

    .line 322
    .line 323
    invoke-virtual {v0}, Lׅ/kt0;->В()Lׅ/ft0;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    iput-object v0, v4, Lׅ/p11;->X:Lׅ/ft0;

    .line 328
    .line 329
    iget-object v1, v0, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v1, Lׅ/zs0;

    .line 332
    .line 333
    iget-object v1, v1, Lׅ/zs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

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
    iput-object v1, v4, Lׅ/p11;->Н:Landroid/media/session/MediaSession$Token;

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
    iget-object v0, v0, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast v0, Lׅ/yf0;

    .line 349
    .line 350
    if-eqz v0, :cond_2

    .line 351
    .line 352
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast v0, Landroid/support/v4/media/session/B;

    .line 355
    .line 356
    iget-object v0, v0, Landroid/support/v4/media/session/B;->В:Landroid/media/session/MediaController;

    .line 357
    .line 358
    iput-object v0, v4, Lׅ/p11;->x:Landroid/media/session/MediaController;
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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->р:Lcom/auris/widget/MsgBus;

    .line 380
    .line 381
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 382
    .line 383
    .line 384
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->p:Lcom/auris/widget/MsgBus;

    .line 385
    .line 386
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 387
    .line 388
    .line 389
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 390
    .line 391
    const v1, 0x7f0d0090

    .line 392
    .line 393
    .line 394
    const/4 v2, 0x0

    .line 395
    invoke-interface {v0, v1, v7, v7, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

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
    sget-object v1, Lׅ/my0;->e:Ljava/lang/Object;

    .line 407
    .line 408
    invoke-static {p0}, Lׅ/rs2;->K(Lcom/auris/audioplayer/player/PlayerServiceCore;)V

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
    iput-boolean v5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

    .line 421
    .line 422
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 423
    .line 424
    invoke-static {}, Lׅ/u31;->d()Z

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


# virtual methods
.method public final A(II)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->u:J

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, v0, Lׅ/z22;->d:I

    .line 18
    .line 19
    invoke-static {v0}, Lׅ/u31;->g(I)Z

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
    iput-wide v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->u:J

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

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
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-boolean v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 42
    .line 43
    iget-object v2, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    invoke-virtual {v2, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, v0, Lׅ/v11;->y:Ljava/util/ArrayList;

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

.method public final C(Ljava/lang/String;Landroid/content/Intent;)V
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
    const-string v3, "com.auris.audioplayer.API_COMMAND"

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
    invoke-static {p2}, Lׅ/yu0;->v(Landroid/content/Intent;)I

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
    invoke-static {p2}, Lcom/auris/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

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
    invoke-virtual {p0, p1, p2, v1, v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->p(ILandroid/content/Intent;ZLjava/lang/String;)V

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 85
    .line 86
    const v0, 0x7f0d0037

    .line 87
    .line 88
    .line 89
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    invoke-static {p1}, Lcom/auris/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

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
    invoke-static {v8}, Lcom/auris/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const-string p2, "processIntentCommandImpl FAIL !action intent="

    .line 148
    .line 149
    invoke-static {p2, p1, v2}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final H(Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 6
    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/ah0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    instance-of v0, p1, Lׅ/yg0;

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
    check-cast v0, Lׅ/yg0;

    .line 20
    .line 21
    invoke-interface {v0, p0}, Lׅ/yg0;->В(Lׅ/g61;)V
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

.method public final K()Lׅ/sl1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->E:Lׅ/sl1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/sl1;

    .line 6
    .line 7
    invoke-direct {v0}, Lׅ/sl1;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->E:Lׅ/sl1;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public final O()V
    .locals 15

    .line 1
    iget-boolean v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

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
    new-instance v1, Lׅ/nb0;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lׅ/nb0;-><init>(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move-object v1, v3

    .line 22
    :goto_0
    iput-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->a:Lׅ/nb0;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->d:Lׅ/w11;

    .line 25
    .line 26
    sget-object v4, Lׅ/w11;->р:Lׅ/dc0;

    .line 27
    .line 28
    iget-object v1, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 29
    .line 30
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 31
    .line 32
    const-string v5, "FAIL ensureCrashTransFD crashTransFileName="

    .line 33
    .line 34
    monitor-enter v4

    .line 35
    :try_start_0
    sget v6, Lׅ/w11;->p:I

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
    invoke-static {v1, v8, v6, v7}, Lcom/auris/audioplayer/jni/NativeUtils;->native_open_fd_str(Ljava/lang/String;IIZ)I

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
    sput v6, Lׅ/w11;->p:I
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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->setAllowedCapturePolicy(I)V

    .line 115
    .line 116
    .line 117
    :cond_4
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 118
    .line 119
    const-class v1, Lcom/auris/audioplayer/Application;

    .line 120
    .line 121
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    move-object v9, v0

    .line 126
    check-cast v9, Lcom/auris/audioplayer/Application;

    .line 127
    .line 128
    invoke-static {}, Lcom/auris/audioplayer/Sync;->А()V

    .line 129
    .line 130
    .line 131
    new-instance v1, Lׅ/g30;

    .line 132
    .line 133
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 134
    .line 135
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->Р:Lcom/auris/widget/StateBus;

    .line 136
    .line 137
    invoke-direct {v1, p0, v0, v4}, Lׅ/g30;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/i;Lcom/auris/widget/StateBus;)V

    .line 138
    .line 139
    .line 140
    iput-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 148
    .line 149
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 150
    .line 151
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    iput-object v4, v0, Lׅ/f11;->X:Lׅ/i;

    .line 156
    .line 157
    iput-object v5, v0, Lׅ/f11;->Х:Landroid/os/Looper;

    .line 158
    .line 159
    invoke-virtual {v0}, Lׅ/f11;->В()V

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
    new-instance v4, Lׅ/z11;

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-object v5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 179
    .line 180
    invoke-direct {v4, v9, v0, v5}, Lׅ/z11;-><init>(Lcom/auris/audioplayer/Application;Landroid/os/Looper;Lcom/auris/widget/MsgBus;)V

    .line 181
    .line 182
    .line 183
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->l:Lׅ/z11;

    .line 184
    .line 185
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 186
    .line 187
    new-instance v4, Lׅ/s11;

    .line 188
    .line 189
    iget-object v5, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 190
    .line 191
    iget-object v6, v5, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 192
    .line 193
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-direct {v4, v6}, Lׅ/s11;-><init>(Landroid/content/res/Resources;)V

    .line 198
    .line 199
    .line 200
    iput-object v4, v0, Lׅ/p21;->Х:Lׅ/s11;

    .line 201
    .line 202
    const-string v4, "__RestProvider"

    .line 203
    .line 204
    invoke-virtual {v9, v4}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    const-string v6, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 209
    .line 210
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    move-object v11, v4

    .line 214
    check-cast v11, Lcom/auris/audioplayer/rest/RestProvider;

    .line 215
    .line 216
    new-instance v8, Lׅ/pi1;

    .line 217
    .line 218
    iget-object v10, v0, Lׅ/p21;->х:Lׅ/mg1;

    .line 219
    .line 220
    iget-object v4, v5, Lcom/auris/audioplayer/player/PlayerServiceCore;->H:Lcom/auris/widget/StateBus;

    .line 221
    .line 222
    const v6, 0x7f0d00a2

    .line 223
    .line 224
    .line 225
    invoke-interface {v4, v6}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    instance-of v6, v4, Lׅ/z22;

    .line 230
    .line 231
    if-eqz v6, :cond_5

    .line 232
    .line 233
    check-cast v4, Lׅ/z22;

    .line 234
    .line 235
    invoke-virtual {v4}, Lׅ/z22;->p()Z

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
    iget-object v13, v0, Lׅ/p21;->A:Lcom/auris/widget/MsgBus;

    .line 245
    .line 246
    invoke-virtual {v5}, Lcom/auris/audioplayer/player/PlayerServiceCore;->K()Lׅ/sl1;

    .line 247
    .line 248
    .line 249
    move-result-object v14

    .line 250
    invoke-direct/range {v8 .. v14}, Lׅ/pi1;-><init>(Landroid/content/Context;Lׅ/mg1;Lcom/auris/audioplayer/rest/RestProvider;Lׅ/z22;Lcom/auris/widget/MsgBus;Lׅ/sl1;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v8}, Lׅ/pi1;->postCreate()V

    .line 254
    .line 255
    .line 256
    iput-object v8, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 257
    .line 258
    new-instance v3, Lׅ/z11;

    .line 259
    .line 260
    iget-object v4, v0, Lׅ/p21;->х:Lׅ/mg1;

    .line 261
    .line 262
    invoke-direct {v3, v9, v4, v11}, Lׅ/z11;-><init>(Lcom/auris/audioplayer/Application;Lׅ/mg1;Lcom/auris/audioplayer/rest/RestProvider;)V

    .line 263
    .line 264
    .line 265
    iput-object v3, v0, Lׅ/p21;->x:Lׅ/z11;

    .line 266
    .line 267
    const-string v0, "power"

    .line 268
    .line 269
    invoke-virtual {v9, v0}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Landroid/os/PowerManager;

    .line 274
    .line 275
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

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
    iput-object v4, v3, Lׅ/f11;->y:Landroid/os/PowerManager$WakeLock;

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
    iput-object v0, v3, Lׅ/f11;->у:Landroid/os/PowerManager$WakeLock;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 318
    .line 319
    invoke-virtual {v0}, Lׅ/i;->B()V

    .line 320
    .line 321
    .line 322
    new-instance v0, Lׅ/t11;

    .line 323
    .line 324
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 325
    .line 326
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->H:Lcom/auris/widget/StateBus;

    .line 331
    .line 332
    invoke-direct {v0, v9, v3, v4}, Lׅ/t11;-><init>(Lcom/auris/audioplayer/Application;Landroid/os/Looper;Lcom/auris/widget/StateBus;)V

    .line 333
    .line 334
    .line 335
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 336
    .line 337
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 338
    .line 339
    invoke-virtual {v0}, Lׅ/c11;->Х()V

    .line 340
    .line 341
    .line 342
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->D:Lcom/auris/audioplayer/player/bt/BTReceiver;

    .line 343
    .line 344
    if-nez v0, :cond_8

    .line 345
    .line 346
    new-instance v0, Lcom/auris/audioplayer/player/bt/BTReceiver;

    .line 347
    .line 348
    invoke-direct {v0}, Lcom/auris/audioplayer/player/bt/BTReceiver;-><init>()V

    .line 349
    .line 350
    .line 351
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->D:Lcom/auris/audioplayer/player/bt/BTReceiver;

    .line 352
    .line 353
    :cond_8
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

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
    if-lt v4, v5, :cond_9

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
    invoke-static {v3, v0, v4}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 383
    .line 384
    .line 385
    new-instance v0, Lׅ/i7;

    .line 386
    .line 387
    invoke-direct {v0, v3}, Lׅ/i7;-><init>(Lcom/auris/audioplayer/player/PlayerService;)V

    .line 388
    .line 389
    .line 390
    :try_start_2
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    if-eqz v4, :cond_9

    .line 395
    .line 396
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    iget-object v0, v0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 401
    .line 402
    check-cast v0, Lׅ/pb;

    .line 403
    .line 404
    invoke-virtual {v4, v3, v0, v6}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 405
    .line 406
    .line 407
    goto :goto_4

    .line 408
    :catchall_2
    move-exception v0

    .line 409
    const-string v3, "BTAnalyzeHelper"

    .line 410
    .line 411
    const-string v4, ""

    .line 412
    .line 413
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 414
    .line 415
    .line 416
    :cond_9
    :goto_4
    new-instance v0, Landroid/content/IntentFilter;

    .line 417
    .line 418
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 419
    .line 420
    .line 421
    const-string v3, "android.intent.action.MEDIA_UNMOUNTED"

    .line 422
    .line 423
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    const-string v3, "android.intent.action.MEDIA_EJECT"

    .line 427
    .line 428
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    const-string v3, "android.intent.action.UMS_CONNECTED"

    .line 432
    .line 433
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    const-string v3, "file"

    .line 437
    .line 438
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 442
    .line 443
    iget-object v8, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->F:Lׅ/j51;

    .line 444
    .line 445
    iget-object v9, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 446
    .line 447
    invoke-static {v4, v8, v0, v9, v6}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 448
    .line 449
    .line 450
    new-instance v0, Landroid/content/IntentFilter;

    .line 451
    .line 452
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 453
    .line 454
    .line 455
    const-string v4, "android.intent.action.MEDIA_MOUNTED"

    .line 456
    .line 457
    invoke-virtual {v0, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v0, v3}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 464
    .line 465
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->G:Lׅ/j51;

    .line 466
    .line 467
    iget-object v8, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 468
    .line 469
    invoke-static {v3, v4, v0, v8, v6}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 470
    .line 471
    .line 472
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->a:Lׅ/nb0;

    .line 473
    .line 474
    if-eqz v0, :cond_a

    .line 475
    .line 476
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 477
    .line 478
    new-instance v4, Landroid/content/IntentFilter;

    .line 479
    .line 480
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 481
    .line 482
    .line 483
    const-string v6, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    .line 484
    .line 485
    invoke-virtual {v4, v6}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    invoke-static {v3, v0, v4}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 489
    .line 490
    .line 491
    :cond_a
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->b:Lׅ/g11;

    .line 492
    .line 493
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 494
    .line 495
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 496
    .line 497
    .line 498
    new-instance v4, Landroid/content/IntentFilter;

    .line 499
    .line 500
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 501
    .line 502
    .line 503
    const-string v6, "com.auris.audioplayer.ACTION_FOREGROUND_PROTECTOR"

    .line 504
    .line 505
    invoke-virtual {v4, v6}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    :try_start_3
    iget-object v6, v0, Lׅ/g11;->B:Ljava/lang/Object;

    .line 509
    .line 510
    check-cast v6, Lׅ/k21;

    .line 511
    .line 512
    const/4 v8, 0x4

    .line 513
    invoke-static {v3, v0, v4, v6, v8}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 514
    .line 515
    .line 516
    goto :goto_5

    .line 517
    :catchall_3
    move-exception v0

    .line 518
    const-string v3, "PSForegroundProtectorReceiver"

    .line 519
    .line 520
    const-string v4, ""

    .line 521
    .line 522
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 523
    .line 524
    .line 525
    :goto_5
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 526
    .line 527
    invoke-virtual {v0}, Lׅ/c21;->Х()V

    .line 528
    .line 529
    .line 530
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 531
    .line 532
    iget-object v3, v0, Lׅ/p11;->X:Lׅ/ft0;

    .line 533
    .line 534
    if-nez v3, :cond_b

    .line 535
    .line 536
    goto :goto_6

    .line 537
    :cond_b
    sget-object v4, Lׅ/b40;->n1:Lׅ/xu1;

    .line 538
    .line 539
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 540
    .line 541
    if-eqz v4, :cond_c

    .line 542
    .line 543
    new-instance v4, Lׅ/q11;

    .line 544
    .line 545
    iget-object v6, v0, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 546
    .line 547
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    invoke-direct {v4, v6, v1, v3}, Lׅ/q11;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Landroid/os/Looper;Lׅ/ft0;)V

    .line 552
    .line 553
    .line 554
    iput-object v4, v0, Lׅ/p11;->K:Lׅ/q11;

    .line 555
    .line 556
    :cond_c
    iget-object v1, v0, Lׅ/p11;->X:Lׅ/ft0;

    .line 557
    .line 558
    if-eqz v1, :cond_d

    .line 559
    .line 560
    invoke-virtual {v1, v2}, Lׅ/ft0;->z(Z)V

    .line 561
    .line 562
    .line 563
    :cond_d
    new-instance v1, Lׅ/o11;

    .line 564
    .line 565
    invoke-direct {v1, v0, v3}, Lׅ/o11;-><init>(Lׅ/p11;Lׅ/ft0;)V

    .line 566
    .line 567
    .line 568
    iget-object v2, v0, Lׅ/p11;->B:Lׅ/h11;

    .line 569
    .line 570
    new-instance v4, Lׅ/m;

    .line 571
    .line 572
    const/16 v6, 0xa

    .line 573
    .line 574
    invoke-direct {v4, v3, v1, v0, v6}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 578
    .line 579
    .line 580
    :goto_6
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->i:Lׅ/k11;

    .line 581
    .line 582
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 583
    .line 584
    .line 585
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 586
    .line 587
    if-ge v1, v5, :cond_e

    .line 588
    .line 589
    goto :goto_7

    .line 590
    :cond_e
    sget-object v1, Lׅ/b40;->E0:Lׅ/xu1;

    .line 591
    .line 592
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 593
    .line 594
    if-eqz v1, :cond_f

    .line 595
    .line 596
    invoke-virtual {v0}, Lׅ/bo0;->В()V

    .line 597
    .line 598
    .line 599
    :cond_f
    :goto_7
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 600
    .line 601
    invoke-virtual {v0}, Lׅ/v11;->B()V

    .line 602
    .line 603
    .line 604
    sget v0, Lcom/auris/audioplayer/player/HeadsetMicroService;->B:I

    .line 605
    .line 606
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 607
    .line 608
    :try_start_4
    new-instance v1, Landroid/content/Intent;

    .line 609
    .line 610
    const-class v2, Lcom/auris/audioplayer/player/HeadsetMicroService;

    .line 611
    .line 612
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v0, v1}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 616
    .line 617
    .line 618
    goto :goto_8

    .line 619
    :catchall_4
    move-exception v0

    .line 620
    const-string v1, "HeadsetMicroService"

    .line 621
    .line 622
    const-string v2, ""

    .line 623
    .line 624
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 625
    .line 626
    .line 627
    :goto_8
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 628
    .line 629
    iget-object v1, v0, Lׅ/an;->X:Ljava/lang/Object;

    .line 630
    .line 631
    check-cast v1, Lcom/auris/widget/StateBus;

    .line 632
    .line 633
    const v2, 0x7f0d00c3

    .line 634
    .line 635
    .line 636
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 637
    .line 638
    .line 639
    move-result v2

    .line 640
    if-lez v2, :cond_10

    .line 641
    .line 642
    const v3, 0x7f0d04dd

    .line 643
    .line 644
    .line 645
    invoke-interface {v1, v3}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 646
    .line 647
    .line 648
    move-result v1

    .line 649
    invoke-virtual {v0, v2, v1}, Lׅ/an;->B(IZ)V

    .line 650
    .line 651
    .line 652
    :cond_10
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 653
    .line 654
    iget-boolean v1, v0, Lׅ/y01;->x:Z

    .line 655
    .line 656
    if-eqz v1, :cond_11

    .line 657
    .line 658
    iput-boolean v7, v0, Lׅ/y01;->x:Z

    .line 659
    .line 660
    const/4 v1, -0x1

    .line 661
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 662
    .line 663
    .line 664
    :cond_11
    :goto_9
    return-void

    .line 665
    :goto_a
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 666
    throw v0
.end method

.method public final P()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/an;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/auris/widget/StateBus;

    .line 6
    .line 7
    const v1, 0x7f0d00c3

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getLongState(I)J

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
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v2, 0x7f0d009c

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v2, v1, v5, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->i:Lׅ/k11;

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/bo0;->B()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 42
    .line 43
    iget-object v1, v0, Lׅ/p11;->X:Lׅ/ft0;

    .line 44
    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    sget-boolean v2, Lׅ/my0;->f:Z

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    sget-object v2, Lׅ/b40;->M:Lׅ/xu1;

    .line 52
    .line 53
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 54
    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    :cond_1
    invoke-virtual {v1, v5}, Lׅ/ft0;->z(Z)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v1, v1, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lׅ/zs0;

    .line 63
    .line 64
    iget-object v1, v1, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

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
    iput-object v4, v0, Lׅ/p11;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 86
    .line 87
    :cond_4
    iget-object v0, v0, Lׅ/p11;->K:Lׅ/q11;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->D:Lcom/auris/audioplayer/player/bt/BTReceiver;

    .line 96
    .line 97
    if-nez v0, :cond_6

    .line 98
    .line 99
    new-instance v0, Lcom/auris/audioplayer/player/bt/BTReceiver;

    .line 100
    .line 101
    invoke-direct {v0}, Lcom/auris/audioplayer/player/bt/BTReceiver;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->D:Lcom/auris/audioplayer/player/bt/BTReceiver;

    .line 105
    .line 106
    :cond_6
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->F:Lׅ/j51;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 136
    .line 137
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->G:Lׅ/j51;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->a:Lׅ/nb0;

    .line 145
    .line 146
    if-eqz v0, :cond_8

    .line 147
    .line 148
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 154
    .line 155
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->b:Lׅ/g11;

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
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->F:Lׅ/j51;

    .line 163
    .line 164
    iput-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->G:Lׅ/j51;

    .line 165
    .line 166
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 167
    .line 168
    if-eqz v0, :cond_9

    .line 169
    .line 170
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 171
    .line 172
    iget-object v2, v2, Lׅ/p21;->К:Lׅ/z22;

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 183
    .line 184
    if-eqz v0, :cond_a

    .line 185
    .line 186
    invoke-virtual {v0}, Lׅ/g30;->А()V

    .line 187
    .line 188
    .line 189
    :cond_a
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 190
    .line 191
    invoke-virtual {v0}, Lׅ/c11;->В()V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 195
    .line 196
    monitor-enter v0

    .line 197
    :try_start_5
    sget-object v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->I:Lׅ/kc0;

    .line 198
    .line 199
    monitor-enter v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 200
    :try_start_6
    sget-object v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->J:Lcom/auris/audioplayer/player/PlayerServiceCore;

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
    sput-object v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->J:Lcom/auris/audioplayer/player/PlayerServiceCore;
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
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 216
    .line 217
    const-string v3, ""

    .line 218
    .line 219
    const-string v8, "PSForegroundHelper"

    .line 220
    .line 221
    iget-boolean v9, v2, Lׅ/f11;->Н:Z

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
    invoke-virtual {v2, v1}, Lׅ/f11;->B(Z)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 231
    .line 232
    .line 233
    :cond_c
    :try_start_8
    iget-object v9, v2, Lׅ/f11;->y:Landroid/os/PowerManager$WakeLock;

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
    iget-object v2, v2, Lׅ/f11;->у:Landroid/os/PowerManager$WakeLock;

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
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 258
    .line 259
    invoke-virtual {v2, v5, v5}, Lׅ/p11;->А(IZ)V

    .line 260
    .line 261
    .line 262
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 263
    .line 264
    invoke-virtual {v2, v5, v1}, Lׅ/p21;->o(IZ)V

    .line 265
    .line 266
    .line 267
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 268
    .line 269
    invoke-virtual {v2}, Lׅ/p21;->А()V

    .line 270
    .line 271
    .line 272
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 273
    .line 274
    iget-object v2, v2, Lׅ/p21;->К:Lׅ/z22;

    .line 275
    .line 276
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->K:Lׅ/i;

    .line 277
    .line 278
    if-eqz v3, :cond_11

    .line 279
    .line 280
    if-eqz v2, :cond_10

    .line 281
    .line 282
    invoke-virtual {v2}, Lׅ/z22;->p()Z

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
    iget-wide v7, v2, Lׅ/z22;->В:J

    .line 292
    .line 293
    invoke-virtual {v3, v6, v7, v8}, Lׅ/i;->о(IJ)V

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
    invoke-virtual {v3, v5, v6, v7}, Lׅ/i;->о(IJ)V

    .line 301
    .line 302
    .line 303
    :goto_7
    invoke-virtual {v3}, Lׅ/i;->у()V

    .line 304
    .line 305
    .line 306
    :cond_11
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 307
    .line 308
    invoke-virtual {v2}, Lׅ/o21;->А()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2}, Lׅ/o21;->В()V

    .line 312
    .line 313
    .line 314
    iput-boolean v5, v2, Lׅ/o21;->К:Z

    .line 315
    .line 316
    iput-boolean v5, v2, Lׅ/o21;->K:Z

    .line 317
    .line 318
    iput-boolean v1, v2, Lׅ/o21;->Н:Z

    .line 319
    .line 320
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 321
    .line 322
    iput-boolean v1, v2, Lׅ/ou;->A:Z

    .line 323
    .line 324
    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 328
    .line 329
    iput-boolean v1, v2, Lׅ/ou;->A:Z

    .line 330
    .line 331
    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->l:Lׅ/z11;

    .line 335
    .line 336
    if-eqz v2, :cond_12

    .line 337
    .line 338
    iget-object v3, v2, Lׅ/z11;->A:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v3, Lׅ/x8;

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
    iget-object v2, v2, Lׅ/z11;->А:Ljava/lang/Object;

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
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 371
    .line 372
    invoke-virtual {v2}, Lׅ/c21;->х()V

    .line 373
    .line 374
    .line 375
    iput-boolean v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

    .line 376
    .line 377
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 378
    .line 379
    invoke-virtual {v1}, Lׅ/v11;->А()V

    .line 380
    .line 381
    .line 382
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 383
    .line 384
    invoke-virtual {v1}, Lׅ/p21;->В()V

    .line 385
    .line 386
    .line 387
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->K()Lׅ/sl1;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-virtual {v1}, Lׅ/sl1;->close()V

    .line 392
    .line 393
    .line 394
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 395
    .line 396
    if-eqz v1, :cond_13

    .line 397
    .line 398
    invoke-virtual {v1}, Lׅ/t11;->В()V

    .line 399
    .line 400
    .line 401
    :cond_13
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 402
    .line 403
    iget-object v2, v1, Lׅ/p11;->y:Lׅ/r11;

    .line 404
    .line 405
    if-eqz v2, :cond_14

    .line 406
    .line 407
    iput-object v4, v2, Lׅ/r11;->B:Ljava/lang/Object;

    .line 408
    .line 409
    :cond_14
    iput-object v4, v1, Lׅ/p11;->y:Lׅ/r11;

    .line 410
    .line 411
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->О:Landroid/os/HandlerThread;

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

.method public final X()Z
    .locals 7

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->v:J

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
    iput-wide v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->v:J

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    iput-wide v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->v:J

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public final a()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 2
    .line 3
    const-string v1, "com.auris.audioplayer/plugin.milk"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/ah0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lcom/auris/audioplayer/plugin/milk/MilkPluginService;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->Р:Lcom/auris/widget/StateBus;

    .line 15
    .line 16
    const v2, 0x7f0d015f

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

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
    iget-boolean v0, v1, Lcom/auris/audioplayer/plugin/milk/MilkPluginService;->x:Z

    .line 32
    .line 33
    if-eq v6, v0, :cond_1

    .line 34
    .line 35
    iput-boolean v6, v1, Lcom/auris/audioplayer/plugin/milk/MilkPluginService;->x:Z

    .line 36
    .line 37
    iget v3, v1, Lׅ/ah0;->A:I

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
    invoke-interface/range {v2 .. v9}, Lׅ/g61;->В(IIIIIII)Z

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

.method public final b(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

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
    iput-wide v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->u:J

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/o21;->А()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 20
    .line 21
    iput-boolean v0, v1, Lׅ/p21;->Р:Z

    .line 22
    .line 23
    iget-object v2, v1, Lׅ/p21;->B:Lׅ/v11;

    .line 24
    .line 25
    iget-boolean v3, v2, Lׅ/v11;->A:Z

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    iget-object v2, v2, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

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
    invoke-static {v1, v2, v0, v3}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 39
    .line 40
    .line 41
    :goto_1
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/f11;->Х()V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final c(Ljava/lang/String;Z)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/v11;->A:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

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
    invoke-static {p1, p2}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    iget-object v3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 24
    .line 25
    iget-object v4, v3, Lׅ/p21;->у:Lׅ/r21;

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    iget-object v3, v3, Lׅ/p21;->y:Lׅ/r21;

    .line 31
    .line 32
    if-eqz v3, :cond_8

    .line 33
    .line 34
    :goto_1
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 57
    .line 58
    iget-object v3, p1, Lׅ/wv;->P:Lׅ/p41;

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/p41;->Р:Lׅ/g92;

    .line 61
    .line 62
    iget-boolean v3, v3, Lׅ/g92;->y:Z

    .line 63
    .line 64
    if-nez v3, :cond_5

    .line 65
    .line 66
    sget-boolean v3, Lׅ/xv;->В:Z

    .line 67
    .line 68
    if-eqz v3, :cond_5

    .line 69
    .line 70
    sget-object v3, Lׅ/b40;->e:Lׅ/av1;

    .line 71
    .line 72
    iget v3, v3, Lׅ/qg0;->А:I

    .line 73
    .line 74
    if-lez v3, :cond_5

    .line 75
    .line 76
    iget-object v3, p1, Lׅ/wv;->о:Lׅ/e92;

    .line 77
    .line 78
    invoke-interface {v3}, Lׅ/e92;->Х()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    iget-object v4, p1, Lׅ/wv;->х:Ljava/lang/Object;

    .line 83
    .line 84
    monitor-enter v4

    .line 85
    :try_start_0
    iget v5, p1, Lׅ/wv;->X:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    monitor-exit v4

    .line 88
    iget v4, p1, Lׅ/wv;->H:I

    .line 89
    .line 90
    invoke-virtual {p1}, Lׅ/wv;->х()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-static {v5, v1, v6}, Lcom/auris/utils/Utils;->у(III)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-ne v6, v4, :cond_3

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    int-to-float v5, v5

    .line 102
    int-to-float v6, v6

    .line 103
    div-float/2addr v5, v6

    .line 104
    int-to-float v4, v4

    .line 105
    mul-float v5, v5, v4

    .line 106
    .line 107
    invoke-static {v5}, Lkotlin/math/MathKt;->А(F)I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    :goto_2
    sub-int v4, v3, v5

    .line 112
    .line 113
    int-to-double v4, v4

    .line 114
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 115
    .line 116
    .line 117
    move-result-wide v4

    .line 118
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 119
    .line 120
    cmpg-double v8, v4, v6

    .line 121
    .line 122
    if-gtz v8, :cond_4

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    invoke-virtual {p1, v3}, Lׅ/wv;->y(I)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    const/16 v4, 0xe1

    .line 130
    .line 131
    invoke-virtual {p1, v3, v4, v2}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :catchall_0
    move-exception p1

    .line 136
    monitor-exit v4

    .line 137
    throw p1

    .line 138
    :cond_5
    :goto_3
    const/4 p1, 0x1

    .line 139
    if-eqz p2, :cond_6

    .line 140
    .line 141
    const/4 p2, 0x6

    .line 142
    goto :goto_4

    .line 143
    :cond_6
    const/4 p2, 0x1

    .line 144
    :goto_4
    invoke-virtual {v0, p2}, Lcom/auris/audioplayer/processing/Pipeline2;->g(I)V

    .line 145
    .line 146
    .line 147
    iget-object p2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 148
    .line 149
    invoke-virtual {p2}, Lׅ/c11;->A()V

    .line 150
    .line 151
    .line 152
    iget-object p2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 153
    .line 154
    if-eqz p2, :cond_7

    .line 155
    .line 156
    invoke-virtual {p2}, Lׅ/t11;->x()V

    .line 157
    .line 158
    .line 159
    :cond_7
    iget-object p2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 160
    .line 161
    iput v1, p2, Lׅ/f11;->K:I

    .line 162
    .line 163
    invoke-virtual {p2}, Lׅ/f11;->X()V

    .line 164
    .line 165
    .line 166
    return p1

    .line 167
    :cond_8
    return v1
.end method

.method public final o(IILjava/lang/String;ZZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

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
    iget-object p3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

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
    iput-wide v5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->u:J

    .line 34
    .line 35
    iget-object p3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 36
    .line 37
    iget-boolean v5, p3, Lׅ/an;->A:Z

    .line 38
    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    invoke-virtual {p3}, Lׅ/an;->В()V

    .line 42
    .line 43
    .line 44
    :cond_0
    const/4 p3, 0x0

    .line 45
    iput-boolean p3, v0, Lׅ/p21;->Р:Z

    .line 46
    .line 47
    iget v5, v0, Lׅ/p21;->H:I

    .line 48
    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    iput p3, v0, Lׅ/p21;->H:I

    .line 52
    .line 53
    iget-object v5, v0, Lׅ/p21;->А:Lׅ/k21;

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
    iget-object v5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 61
    .line 62
    if-nez p5, :cond_2

    .line 63
    .line 64
    iput-boolean p3, v5, Lׅ/c11;->y:Z

    .line 65
    .line 66
    iput-boolean p3, v5, Lׅ/c11;->X:Z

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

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
    invoke-virtual {v1, p2, v3}, Lׅ/f11;->А(ILׅ/z22;)V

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
    iput p5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 91
    .line 92
    iget-object v5, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 93
    .line 94
    iget-boolean v6, v5, Lׅ/v11;->A:Z

    .line 95
    .line 96
    if-eqz v6, :cond_4

    .line 97
    .line 98
    iget-object v5, v5, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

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
    invoke-virtual {v1, p2, v3}, Lׅ/f11;->А(ILׅ/z22;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_5
    :try_start_2
    invoke-virtual {v0}, Lׅ/p21;->Х()Lׅ/z22;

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
    iget v2, v0, Lׅ/z22;->d:I

    .line 125
    .line 126
    invoke-static {v2}, Lׅ/u31;->g(I)Z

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
    iget-object p4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 139
    .line 140
    if-ne p1, v4, :cond_7

    .line 141
    .line 142
    :try_start_4
    invoke-virtual {p4}, Lׅ/o21;->А()V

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
    iget-boolean v2, p4, Lׅ/o21;->К:Z

    .line 149
    .line 150
    if-eqz v2, :cond_8

    .line 151
    .line 152
    invoke-virtual {p4}, Lׅ/o21;->А()V

    .line 153
    .line 154
    .line 155
    :cond_8
    :goto_4
    invoke-virtual {v5, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->g(I)V

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 159
    .line 160
    invoke-virtual {p1, p5, v3, p3, p3}, Lׅ/p11;->Х(ILׅ/z22;ZZ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, p2, v0}, Lׅ/f11;->А(ILׅ/z22;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :goto_5
    invoke-virtual {v1, p2, v3}, Lׅ/f11;->А(ILׅ/z22;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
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
    if-ne p2, v0, :cond_7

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object p3, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter p3

    .line 21
    :try_start_0
    iget-object p4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    .line 23
    monitor-exit p3

    .line 24
    if-eqz p4, :cond_1

    .line 25
    .line 26
    iput-boolean p1, p4, Lׅ/g30;->s:Z

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const/4 p3, 0x6

    .line 31
    invoke-virtual {p4, p3}, Landroid/os/Handler;->removeMessages(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p4, p3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p4, p3}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    if-nez p1, :cond_2

    .line 42
    .line 43
    sget-object p3, Lׅ/b40;->a2:Lׅ/xu1;

    .line 44
    .line 45
    iget-boolean p3, p3, Lׅ/ih;->А:Z

    .line 46
    .line 47
    if-eqz p3, :cond_2

    .line 48
    .line 49
    const-string p3, "pause_on_screen_off"

    .line 50
    .line 51
    const-string p4, "PAUSE"

    .line 52
    .line 53
    invoke-static {v3, p3, p4, v1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->р:Lcom/auris/widget/MsgBus;

    .line 57
    .line 58
    const/4 v8, 0x0

    .line 59
    const-string v9, "pause_on_screen_off"

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    const v6, 0x7f0d00cc

    .line 63
    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    if-ne p2, v3, :cond_6

    .line 70
    .line 71
    sget-object p2, Lׅ/b40;->j0:Lׅ/xu1;

    .line 72
    .line 73
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 74
    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    iget-object p2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 78
    .line 79
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 80
    .line 81
    const/16 p4, 0x1f

    .line 82
    .line 83
    if-lt p3, p4, :cond_3

    .line 84
    .line 85
    sget p5, Lׅ/nb0;->х:I

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 89
    .line 90
    .line 91
    move-result-wide v0

    .line 92
    sget-wide v4, Lׅ/nb0;->A:J

    .line 93
    .line 94
    sub-long/2addr v0, v4

    .line 95
    const-wide/16 v4, 0x2710

    .line 96
    .line 97
    cmp-long p5, v0, v4

    .line 98
    .line 99
    if-gez p5, :cond_4

    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    :goto_1
    new-instance p5, Landroid/content/Intent;

    .line 103
    .line 104
    const-class v0, Lcom/auris/audioplayer/MainActivity;

    .line 105
    .line 106
    invoke-direct {p5, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 107
    .line 108
    .line 109
    const/high16 v0, 0x34000000

    .line 110
    .line 111
    invoke-virtual {p5, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 112
    .line 113
    .line 114
    const-string v0, "ls"

    .line 115
    .line 116
    invoke-virtual {p5, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    const-string v0, "screen_on"

    .line 120
    .line 121
    invoke-virtual {p5, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 122
    .line 123
    .line 124
    if-lt p3, p4, :cond_5

    .line 125
    .line 126
    const/high16 v2, 0x2000000

    .line 127
    .line 128
    :cond_5
    const/high16 p1, 0x8000000

    .line 129
    .line 130
    or-int/2addr p1, v2

    .line 131
    invoke-static {}, Lׅ/e0;->А()Landroid/os/Bundle;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    const/16 p4, 0x2710

    .line 136
    .line 137
    invoke-static {p2, p4, p5, p1, p3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    :try_start_1
    invoke-virtual {p1}, Landroid/app/PendingIntent;->send()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :catchall_0
    move-exception v0

    .line 146
    move-object p1, v0

    .line 147
    const-string p2, "LockScreenHelper"

    .line 148
    .line 149
    const-string p3, ""

    .line 150
    .line 151
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_6
    :goto_2
    move-object p3, p0

    .line 156
    goto/16 :goto_6

    .line 157
    .line 158
    :catchall_1
    move-exception v0

    .line 159
    move-object p1, v0

    .line 160
    monitor-exit p3

    .line 161
    throw p1

    .line 162
    :cond_7
    const v0, 0x7f0d00e3

    .line 163
    .line 164
    .line 165
    if-ne p2, v0, :cond_8

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_8
    const v0, 0x7f0d00e1

    .line 169
    .line 170
    .line 171
    if-ne p2, v0, :cond_a

    .line 172
    .line 173
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 174
    .line 175
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    instance-of p3, p5, Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 180
    .line 181
    if-eqz p3, :cond_9

    .line 182
    .line 183
    move-object v1, p5

    .line 184
    check-cast v1, Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 185
    .line 186
    :cond_9
    iget-object p3, p1, Lׅ/wv;->O:Lׅ/k21;

    .line 187
    .line 188
    new-instance p5, Lׅ/tv;

    .line 189
    .line 190
    invoke-direct {p5, p1, p2, p4, v1}, Lׅ/tv;-><init>(Lׅ/wv;FILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p3, p5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_a
    const v0, 0x7f0d00e2

    .line 198
    .line 199
    .line 200
    if-ne p2, v0, :cond_c

    .line 201
    .line 202
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 203
    .line 204
    if-ne p3, v3, :cond_b

    .line 205
    .line 206
    const/4 v2, 0x1

    .line 207
    :cond_b
    iget-object p2, p1, Lׅ/wv;->O:Lׅ/k21;

    .line 208
    .line 209
    new-instance p3, Lׅ/pa;

    .line 210
    .line 211
    invoke-direct {p3, p1, v2, p4}, Lׅ/pa;-><init>(Lׅ/wv;ZI)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_c
    const v0, 0x7f0d0305

    .line 219
    .line 220
    .line 221
    if-ne p2, v0, :cond_d

    .line 222
    .line 223
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 224
    .line 225
    invoke-virtual {p1}, Lׅ/wv;->А()V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_d
    const v0, 0x7f0d0048

    .line 230
    .line 231
    .line 232
    const v1, 0x7f0d0046

    .line 233
    .line 234
    .line 235
    if-eq p2, v1, :cond_e

    .line 236
    .line 237
    if-ne p2, v0, :cond_f

    .line 238
    .line 239
    :cond_e
    move v4, p3

    .line 240
    move v5, p4

    .line 241
    move-object p3, p0

    .line 242
    goto/16 :goto_3

    .line 243
    .line 244
    :cond_f
    const v0, 0x7f0d03d8

    .line 245
    .line 246
    .line 247
    if-ne p2, v0, :cond_10

    .line 248
    .line 249
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 250
    .line 251
    const v3, 0x7f0d02c8

    .line 252
    .line 253
    .line 254
    move-object v2, p0

    .line 255
    move v4, p3

    .line 256
    move v5, p4

    .line 257
    move-object v6, p5

    .line 258
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    move-object p3, v2

    .line 262
    iget-object p1, p3, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 263
    .line 264
    invoke-virtual {p1, p2, v4, v5, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :cond_10
    move v4, p3

    .line 273
    move v5, p4

    .line 274
    move-object v6, p5

    .line 275
    move-object p3, p0

    .line 276
    const p4, 0x7f0d054f

    .line 277
    .line 278
    .line 279
    if-ne p2, p4, :cond_11

    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_11
    iget-object p4, p3, Lcom/auris/audioplayer/player/PlayerServiceCore;->р:Lcom/auris/widget/MsgBus;

    .line 283
    .line 284
    if-eq p1, p4, :cond_12

    .line 285
    .line 286
    const p1, 0x7f0d04e5

    .line 287
    .line 288
    .line 289
    if-eq p2, p1, :cond_12

    .line 290
    .line 291
    const p1, 0x7f0d03c4

    .line 292
    .line 293
    .line 294
    if-eq p2, p1, :cond_12

    .line 295
    .line 296
    const p1, 0x7f0d0049

    .line 297
    .line 298
    .line 299
    if-eq p2, p1, :cond_12

    .line 300
    .line 301
    const p1, 0x7f0d0044

    .line 302
    .line 303
    .line 304
    if-eq p2, p1, :cond_12

    .line 305
    .line 306
    const p1, 0x7f0d0043

    .line 307
    .line 308
    .line 309
    if-eq p2, p1, :cond_12

    .line 310
    .line 311
    const p1, 0x7f0d004a

    .line 312
    .line 313
    .line 314
    if-eq p2, p1, :cond_12

    .line 315
    .line 316
    const p1, 0x7f0d0227

    .line 317
    .line 318
    .line 319
    if-eq p2, p1, :cond_12

    .line 320
    .line 321
    const p1, 0x7f0d022f

    .line 322
    .line 323
    .line 324
    if-eq p2, p1, :cond_12

    .line 325
    .line 326
    const p1, 0x7f0d0310

    .line 327
    .line 328
    .line 329
    if-eq p2, p1, :cond_12

    .line 330
    .line 331
    const p1, 0x7f0d03c5

    .line 332
    .line 333
    .line 334
    if-ne p2, p1, :cond_16

    .line 335
    .line 336
    :cond_12
    iget-object p1, p3, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 337
    .line 338
    invoke-virtual {p1, p2, v4, v5, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 343
    .line 344
    .line 345
    return-void

    .line 346
    :goto_3
    iget-object p1, p3, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 347
    .line 348
    iget-boolean p4, p1, Lׅ/p21;->р:Z

    .line 349
    .line 350
    if-eqz p4, :cond_13

    .line 351
    .line 352
    goto :goto_6

    .line 353
    :cond_13
    iget-boolean p4, p1, Lׅ/p21;->P:Z

    .line 354
    .line 355
    xor-int/lit8 p5, p4, 0x1

    .line 356
    .line 357
    if-ne v4, v3, :cond_14

    .line 358
    .line 359
    const/4 v4, 0x1

    .line 360
    goto :goto_4

    .line 361
    :cond_14
    const/4 v4, 0x0

    .line 362
    :goto_4
    const/high16 v6, 0x20000

    .line 363
    .line 364
    and-int/2addr v5, v6

    .line 365
    if-eqz v5, :cond_15

    .line 366
    .line 367
    const/4 v5, 0x1

    .line 368
    goto :goto_5

    .line 369
    :cond_15
    const/4 v5, 0x0

    .line 370
    :goto_5
    if-ne p2, v1, :cond_17

    .line 371
    .line 372
    if-nez p4, :cond_19

    .line 373
    .line 374
    :cond_16
    :goto_6
    return-void

    .line 375
    :cond_17
    if-ne p2, v0, :cond_19

    .line 376
    .line 377
    if-nez v4, :cond_18

    .line 378
    .line 379
    if-eqz v5, :cond_19

    .line 380
    .line 381
    :cond_18
    const/4 v2, 0x1

    .line 382
    :cond_19
    iget-object p4, p1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 383
    .line 384
    iget-object p4, p4, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 385
    .line 386
    invoke-static {p4, p2}, Lׅ/e0;->p(Landroid/content/Context;I)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p2

    .line 390
    invoke-virtual {p1, v2, p5, v2, p2}, Lׅ/p21;->O(ZZZLjava/lang/String;)V

    .line 391
    .line 392
    .line 393
    return-void
.end method

.method public final p(ILandroid/content/Intent;ZLjava/lang/String;)V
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
    iget-object v10, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->q:Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const/4 v11, 0x0

    .line 14
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 15
    .line 16
    .line 17
    const-string v2, "handleauraudioAPICommand "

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
    if-eq v7, v15, :cond_54

    .line 113
    .line 114
    const/16 v15, 0xc8

    .line 115
    .line 116
    const/4 v14, 0x5

    .line 117
    const/4 v5, -0x1

    .line 118
    if-eq v7, v15, :cond_3f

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
    sget-boolean v0, Lׅ/s41;->С:Z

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
    invoke-virtual {v1, v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->Х(I)V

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
    goto/16 :goto_3b

    .line 172
    .line 173
    :pswitch_0
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 174
    .line 175
    invoke-virtual {v2}, Lׅ/v11;->Х()Lׅ/u21;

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
    invoke-virtual {v2, v3}, Lׅ/u21;->V(Z)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v11, v11}, Lׅ/u21;->F(ZZ)V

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
    invoke-virtual {v2, v0}, Lׅ/u21;->i0(Z)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2, v11, v11}, Lׅ/u21;->F(ZZ)V

    .line 224
    .line 225
    .line 226
    const/4 v3, 0x1

    .line 227
    :cond_9
    if-nez v3, :cond_a

    .line 228
    .line 229
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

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
    goto/16 :goto_3a

    .line 255
    .line 256
    :pswitch_1
    if-eqz v0, :cond_c

    .line 257
    .line 258
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 259
    .line 260
    invoke-virtual {v2}, Lׅ/v11;->Х()Lׅ/u21;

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
    invoke-virtual {v2, v0}, Lׅ/u21;->c0(F)Z

    .line 304
    .line 305
    .line 306
    goto :goto_d

    .line 307
    :cond_e
    iget-object v6, v2, Lׅ/u21;->x:Ljava/lang/Object;

    .line 308
    .line 309
    monitor-enter v6

    .line 310
    :try_start_0
    iget-object v8, v2, Lׅ/u21;->P:Lׅ/or;

    .line 311
    .line 312
    iget-object v8, v8, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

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
    iget-object v15, v15, Lcom/auris/dsp/data/Band;->x:Ljava/lang/String;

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
    invoke-virtual {v2, v13, v0}, Lׅ/u21;->Q(IF)Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-eqz v0, :cond_12

    .line 340
    .line 341
    invoke-virtual {v2, v11, v11}, Lׅ/u21;->F(ZZ)V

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
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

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
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 416
    .line 417
    invoke-virtual {v0}, Lׅ/v11;->Х()Lׅ/u21;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    if-eqz v0, :cond_c

    .line 422
    .line 423
    iget-object v0, v0, Lׅ/u21;->Р:Lׅ/s;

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
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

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
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 468
    .line 469
    invoke-virtual {v0}, Lׅ/v11;->Х()Lׅ/u21;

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
    invoke-virtual {v0, v12, v13}, Lׅ/u21;->l(J)V

    .line 480
    .line 481
    .line 482
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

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
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 501
    .line 502
    invoke-virtual {v2}, Lׅ/p21;->Х()Lׅ/z22;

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
    iget-object v2, v2, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 523
    .line 524
    iget-object v2, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 525
    .line 526
    invoke-static {v2, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    iget-wide v12, v3, Lׅ/z22;->В:J

    .line 531
    .line 532
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    invoke-interface {v2, v6, v0, v11, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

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
    invoke-virtual {v1, v0, v11, v4}, Lcom/auris/audioplayer/player/PlayerServiceCore;->О(IZZ)V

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
    invoke-virtual {v1, v0, v4, v4}, Lcom/auris/audioplayer/player/PlayerServiceCore;->О(IZZ)V

    .line 551
    .line 552
    .line 553
    goto/16 :goto_7

    .line 554
    .line 555
    :pswitch_7
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 556
    .line 557
    invoke-virtual {v0}, Lׅ/p21;->Х()Lׅ/z22;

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
    invoke-virtual {v2}, Lׅ/z22;->р()Z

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
    invoke-virtual {v2}, Lׅ/z22;->о()Z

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
    iget-object v0, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 581
    .line 582
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 583
    .line 584
    invoke-static {v0, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    iget-wide v2, v2, Lׅ/z22;->В:J

    .line 589
    .line 590
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-interface {v0, v6, v14, v11, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 595
    .line 596
    .line 597
    goto/16 :goto_7

    .line 598
    .line 599
    :pswitch_8
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->X()Z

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
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 680
    .line 681
    sget-object v5, Lׅ/b40;->V:Lׅ/xu1;

    .line 682
    .line 683
    iget-boolean v5, v5, Lׅ/ih;->А:Z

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
    invoke-virtual/range {v20 .. v27}, Lׅ/p21;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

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
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 744
    .line 745
    invoke-virtual {v0}, Lׅ/p21;->у()V

    .line 746
    .line 747
    .line 748
    goto/16 :goto_7

    .line 749
    .line 750
    :pswitch_a
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 751
    .line 752
    invoke-virtual {v0}, Lׅ/p21;->y()V

    .line 753
    .line 754
    .line 755
    goto/16 :goto_7

    .line 756
    .line 757
    :pswitch_b
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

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
    invoke-virtual {v2, v3, v0}, Lׅ/an;->B(IZ)V

    .line 783
    .line 784
    .line 785
    goto/16 :goto_7

    .line 786
    .line 787
    :pswitch_c
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 788
    .line 789
    if-eqz v0, :cond_b

    .line 790
    .line 791
    invoke-static {v1, v5}, Lׅ/g30;->К(Lcom/auris/audioplayer/player/PlayerServiceCore;I)V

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
    invoke-virtual {v1, v2, v3, v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->О(IZZ)V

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
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 838
    .line 839
    mul-int/lit16 v0, v0, 0x3e8

    .line 840
    .line 841
    invoke-virtual {v2, v0, v4}, Lׅ/v11;->Р(IZ)V

    .line 842
    .line 843
    .line 844
    goto/16 :goto_7

    .line 845
    .line 846
    :pswitch_e
    invoke-virtual {v1, v4}, Lcom/auris/audioplayer/player/PlayerServiceCore;->b(Z)V

    .line 847
    .line 848
    .line 849
    goto/16 :goto_7

    .line 850
    .line 851
    :pswitch_f
    invoke-virtual {v1, v11, v11}, Lcom/auris/audioplayer/player/PlayerServiceCore;->A(II)V

    .line 852
    .line 853
    .line 854
    goto/16 :goto_7

    .line 855
    .line 856
    :pswitch_10
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->o:Lׅ/y01;

    .line 857
    .line 858
    const/4 v5, 0x3

    .line 859
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 860
    .line 861
    .line 862
    iput-wide v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->u:J

    .line 863
    .line 864
    goto/16 :goto_7

    .line 865
    .line 866
    :pswitch_11
    invoke-virtual {v1, v4, v11}, Lcom/auris/audioplayer/player/PlayerServiceCore;->A(II)V

    .line 867
    .line 868
    .line 869
    goto/16 :goto_7

    .line 870
    .line 871
    :pswitch_12
    if-eqz v0, :cond_26

    .line 872
    .line 873
    const-string v2, "shuffle"

    .line 874
    .line 875
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 876
    .line 877
    .line 878
    move-result v0

    .line 879
    goto :goto_1b

    .line 880
    :cond_26
    const/4 v0, -0x1

    .line 881
    :goto_1b
    if-ne v0, v5, :cond_29

    .line 882
    .line 883
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 884
    .line 885
    iget-object v2, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 886
    .line 887
    if-nez v2, :cond_27

    .line 888
    .line 889
    goto/16 :goto_7

    .line 890
    .line 891
    :cond_27
    invoke-virtual {v2}, Lׅ/pi1;->getShuffleMode()I

    .line 892
    .line 893
    .line 894
    move-result v2

    .line 895
    add-int/2addr v2, v4

    .line 896
    const/4 v3, 0x4

    .line 897
    if-le v2, v3, :cond_28

    .line 898
    .line 899
    const/4 v2, 0x0

    .line 900
    :cond_28
    invoke-virtual {v0, v2}, Lׅ/p21;->a(I)V

    .line 901
    .line 902
    .line 903
    goto/16 :goto_7

    .line 904
    .line 905
    :cond_29
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 906
    .line 907
    invoke-virtual {v2, v0}, Lׅ/p21;->a(I)V

    .line 908
    .line 909
    .line 910
    goto/16 :goto_7

    .line 911
    .line 912
    :pswitch_13
    if-eqz v0, :cond_2a

    .line 913
    .line 914
    const-string v2, "repeat"

    .line 915
    .line 916
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 917
    .line 918
    .line 919
    move-result v0

    .line 920
    goto :goto_1c

    .line 921
    :cond_2a
    const/4 v0, -0x1

    .line 922
    :goto_1c
    if-ne v0, v5, :cond_32

    .line 923
    .line 924
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 925
    .line 926
    iget-object v2, v0, Lׅ/p21;->X:Lׅ/pi1;

    .line 927
    .line 928
    if-nez v2, :cond_2b

    .line 929
    .line 930
    goto/16 :goto_7

    .line 931
    .line 932
    :cond_2b
    invoke-virtual {v2}, Lׅ/pi1;->getRepeatMode()I

    .line 933
    .line 934
    .line 935
    move-result v2

    .line 936
    if-eqz v2, :cond_31

    .line 937
    .line 938
    if-eq v2, v4, :cond_30

    .line 939
    .line 940
    const/4 v3, 0x2

    .line 941
    if-eq v2, v3, :cond_2f

    .line 942
    .line 943
    const/4 v5, 0x3

    .line 944
    if-eq v2, v5, :cond_2e

    .line 945
    .line 946
    const/4 v3, 0x4

    .line 947
    if-eq v2, v3, :cond_2c

    .line 948
    .line 949
    if-eq v2, v14, :cond_2d

    .line 950
    .line 951
    :cond_2c
    const/4 v14, 0x0

    .line 952
    goto :goto_1d

    .line 953
    :cond_2d
    const/4 v14, 0x3

    .line 954
    goto :goto_1d

    .line 955
    :cond_2e
    const/4 v14, 0x1

    .line 956
    goto :goto_1d

    .line 957
    :cond_2f
    const/4 v14, 0x4

    .line 958
    goto :goto_1d

    .line 959
    :cond_30
    const/4 v14, 0x2

    .line 960
    :cond_31
    :goto_1d
    invoke-virtual {v0, v14}, Lׅ/p21;->с(I)V

    .line 961
    .line 962
    .line 963
    goto/16 :goto_7

    .line 964
    .line 965
    :cond_32
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 966
    .line 967
    invoke-virtual {v2, v0}, Lׅ/p21;->с(I)V

    .line 968
    .line 969
    .line 970
    goto/16 :goto_7

    .line 971
    .line 972
    :pswitch_14
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->X()Z

    .line 973
    .line 974
    .line 975
    move-result v2

    .line 976
    if-nez v2, :cond_c

    .line 977
    .line 978
    invoke-static {v0}, Lׅ/kc0;->В(Landroid/content/Intent;)I

    .line 979
    .line 980
    .line 981
    move-result v2

    .line 982
    iget-object v3, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 983
    .line 984
    iget-object v5, v3, Lׅ/p21;->X:Lׅ/pi1;

    .line 985
    .line 986
    if-nez v5, :cond_33

    .line 987
    .line 988
    goto :goto_1e

    .line 989
    :cond_33
    invoke-virtual {v5}, Lׅ/pi1;->supportsCategoryNavigation()Z

    .line 990
    .line 991
    .line 992
    move-result v6

    .line 993
    if-eqz v6, :cond_34

    .line 994
    .line 995
    invoke-virtual {v5}, Lׅ/pi1;->prevCategory()I

    .line 996
    .line 997
    .line 998
    move-result v21

    .line 999
    or-int/lit8 v24, v2, 0x4

    .line 1000
    .line 1001
    const/16 v25, 0x0

    .line 1002
    .line 1003
    const-string v26, "playPrevCategory"

    .line 1004
    .line 1005
    const/16 v22, -0x1

    .line 1006
    .line 1007
    const/16 v23, 0x0

    .line 1008
    .line 1009
    move-object/from16 v20, v3

    .line 1010
    .line 1011
    invoke-virtual/range {v20 .. v26}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 1012
    .line 1013
    .line 1014
    :cond_34
    :goto_1e
    const/4 v5, 0x3

    .line 1015
    invoke-virtual {v1, v0, v5, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1016
    .line 1017
    .line 1018
    :goto_1f
    move-object/from16 v25, v10

    .line 1019
    .line 1020
    goto/16 :goto_8

    .line 1021
    .line 1022
    :pswitch_15
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1023
    .line 1024
    .line 1025
    move-result v2

    .line 1026
    if-nez v2, :cond_c

    .line 1027
    .line 1028
    invoke-static {v0}, Lׅ/kc0;->В(Landroid/content/Intent;)I

    .line 1029
    .line 1030
    .line 1031
    move-result v2

    .line 1032
    iget-object v3, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1033
    .line 1034
    invoke-virtual {v3, v2}, Lׅ/p21;->Р(I)V

    .line 1035
    .line 1036
    .line 1037
    const/4 v3, 0x2

    .line 1038
    invoke-virtual {v1, v0, v3, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1039
    .line 1040
    .line 1041
    goto :goto_1f

    .line 1042
    :pswitch_16
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1043
    .line 1044
    .line 1045
    move-result v2

    .line 1046
    if-nez v2, :cond_c

    .line 1047
    .line 1048
    invoke-static {v0}, Lׅ/kc0;->В(Landroid/content/Intent;)I

    .line 1049
    .line 1050
    .line 1051
    move-result v2

    .line 1052
    iget-object v3, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1053
    .line 1054
    invoke-virtual {v3, v5, v2, v11}, Lׅ/p21;->р(IIZ)Z

    .line 1055
    .line 1056
    .line 1057
    const/4 v6, 0x3

    .line 1058
    invoke-virtual {v1, v0, v6, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1059
    .line 1060
    .line 1061
    goto :goto_1f

    .line 1062
    :pswitch_17
    const/4 v6, 0x3

    .line 1063
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->X()Z

    .line 1064
    .line 1065
    .line 1066
    move-result v2

    .line 1067
    if-nez v2, :cond_c

    .line 1068
    .line 1069
    invoke-static {v0}, Lׅ/kc0;->В(Landroid/content/Intent;)I

    .line 1070
    .line 1071
    .line 1072
    move-result v2

    .line 1073
    iget-object v3, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1074
    .line 1075
    invoke-virtual {v3, v2}, Lׅ/p21;->P(I)V

    .line 1076
    .line 1077
    .line 1078
    const/4 v14, 0x2

    .line 1079
    invoke-virtual {v1, v0, v14, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1080
    .line 1081
    .line 1082
    goto :goto_1f

    .line 1083
    :pswitch_18
    const/4 v6, 0x3

    .line 1084
    const/4 v14, 0x2

    .line 1085
    cmp-long v13, v16, v2

    .line 1086
    .line 1087
    if-eqz v13, :cond_35

    .line 1088
    .line 1089
    iget-wide v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->w:J

    .line 1090
    .line 1091
    cmp-long v13, v16, v2

    .line 1092
    .line 1093
    if-gez v13, :cond_35

    .line 1094
    .line 1095
    const-string v0, "PlayerServiceCore"

    .line 1096
    .line 1097
    const-string v2, "RESUME"

    .line 1098
    .line 1099
    const-string v3, "IGNORED prior disconnection"

    .line 1100
    .line 1101
    invoke-static {v4, v0, v2, v3}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1102
    .line 1103
    .line 1104
    goto/16 :goto_9

    .line 1105
    .line 1106
    :cond_35
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 1107
    .line 1108
    invoke-virtual {v2}, Lׅ/c11;->А()Z

    .line 1109
    .line 1110
    .line 1111
    move-result v2

    .line 1112
    if-eqz v2, :cond_36

    .line 1113
    .line 1114
    const-string v0, "in phone"

    .line 1115
    .line 1116
    :goto_20
    move-object v6, v0

    .line 1117
    :goto_21
    move-object/from16 v25, v10

    .line 1118
    .line 1119
    const/4 v2, 0x0

    .line 1120
    const/4 v4, 0x0

    .line 1121
    goto/16 :goto_5

    .line 1122
    .line 1123
    :cond_36
    if-eqz v0, :cond_37

    .line 1124
    .line 1125
    const-string v2, "shuffle"

    .line 1126
    .line 1127
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1128
    .line 1129
    .line 1130
    move-result v2

    .line 1131
    goto :goto_22

    .line 1132
    :cond_37
    const/4 v2, -0x1

    .line 1133
    :goto_22
    if-eq v2, v5, :cond_38

    .line 1134
    .line 1135
    iget-object v3, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1136
    .line 1137
    invoke-virtual {v3, v2}, Lׅ/p21;->a(I)V

    .line 1138
    .line 1139
    .line 1140
    :cond_38
    if-eqz v0, :cond_39

    .line 1141
    .line 1142
    const-string v2, "ips"

    .line 1143
    .line 1144
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1145
    .line 1146
    .line 1147
    move-result v2

    .line 1148
    if-eqz v2, :cond_39

    .line 1149
    .line 1150
    const/4 v2, 0x1

    .line 1151
    goto :goto_23

    .line 1152
    :cond_39
    const/4 v2, 0x0

    .line 1153
    :goto_23
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1154
    .line 1155
    const-string v5, "handleauraudioAPICommand cmd="

    .line 1156
    .line 1157
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1158
    .line 1159
    .line 1160
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1161
    .line 1162
    .line 1163
    const-string v5, " cause="

    .line 1164
    .line 1165
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1169
    .line 1170
    .line 1171
    const-string v5, " source="

    .line 1172
    .line 1173
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1177
    .line 1178
    .line 1179
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v3

    .line 1183
    invoke-virtual {v1, v11, v2, v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->с(ZZLjava/lang/String;)Z

    .line 1184
    .line 1185
    .line 1186
    invoke-virtual {v1, v0, v4, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1187
    .line 1188
    .line 1189
    const-string v0, "resumePlaying"

    .line 1190
    .line 1191
    move-object v6, v0

    .line 1192
    goto/16 :goto_4

    .line 1193
    .line 1194
    :pswitch_19
    const/4 v6, 0x3

    .line 1195
    const/4 v14, 0x2

    .line 1196
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 1197
    .line 1198
    .line 1199
    move-result v5

    .line 1200
    if-ne v5, v4, :cond_c

    .line 1201
    .line 1202
    cmp-long v5, v16, v2

    .line 1203
    .line 1204
    if-eqz v5, :cond_3a

    .line 1205
    .line 1206
    iget-wide v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->w:J

    .line 1207
    .line 1208
    cmp-long v5, v16, v2

    .line 1209
    .line 1210
    if-gez v5, :cond_3a

    .line 1211
    .line 1212
    const-string v0, "prior disconnection"

    .line 1213
    .line 1214
    goto :goto_20

    .line 1215
    :cond_3a
    if-eqz v0, :cond_3b

    .line 1216
    .line 1217
    const-string v2, "keepService"

    .line 1218
    .line 1219
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1220
    .line 1221
    .line 1222
    move-result v2

    .line 1223
    if-eqz v2, :cond_3b

    .line 1224
    .line 1225
    const/4 v3, 0x1

    .line 1226
    goto :goto_24

    .line 1227
    :cond_3b
    const/4 v3, 0x0

    .line 1228
    :goto_24
    const-string v2, "PAUSE  "

    .line 1229
    .line 1230
    const-string v5, " "

    .line 1231
    .line 1232
    invoke-static {v2, v13, v5, v9}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v2

    .line 1236
    move-object v4, v2

    .line 1237
    const/4 v5, 0x1

    .line 1238
    const/4 v2, 0x2

    .line 1239
    const/4 v12, 0x1

    .line 1240
    const/4 v5, 0x1

    .line 1241
    const/16 v19, 0x3

    .line 1242
    .line 1243
    const/4 v6, 0x0

    .line 1244
    const/4 v15, 0x1

    .line 1245
    const/16 v18, 0x2

    .line 1246
    .line 1247
    invoke-virtual/range {v1 .. v6}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 1248
    .line 1249
    .line 1250
    invoke-virtual {v1, v0, v15, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1251
    .line 1252
    .line 1253
    const-string v6, "pausePlaying"

    .line 1254
    .line 1255
    :goto_25
    move-object/from16 v25, v10

    .line 1256
    .line 1257
    const/4 v2, 0x0

    .line 1258
    const/4 v4, 0x1

    .line 1259
    goto/16 :goto_5

    .line 1260
    .line 1261
    :pswitch_1a
    const/4 v15, 0x1

    .line 1262
    const/16 v18, 0x2

    .line 1263
    .line 1264
    const/16 v19, 0x3

    .line 1265
    .line 1266
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 1267
    .line 1268
    .line 1269
    move-result v4

    .line 1270
    cmp-long v5, v16, v2

    .line 1271
    .line 1272
    if-eqz v5, :cond_3c

    .line 1273
    .line 1274
    iget-wide v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->w:J

    .line 1275
    .line 1276
    cmp-long v5, v16, v2

    .line 1277
    .line 1278
    if-gez v5, :cond_3c

    .line 1279
    .line 1280
    const-string v6, "prior disconnection"

    .line 1281
    .line 1282
    goto/16 :goto_21

    .line 1283
    .line 1284
    :cond_3c
    if-ne v4, v15, :cond_3e

    .line 1285
    .line 1286
    if-eqz v0, :cond_3d

    .line 1287
    .line 1288
    const-string v2, "keepService"

    .line 1289
    .line 1290
    invoke-virtual {v0, v2, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v2

    .line 1294
    if-eqz v2, :cond_3d

    .line 1295
    .line 1296
    const/4 v3, 0x1

    .line 1297
    goto :goto_26

    .line 1298
    :cond_3d
    const/4 v3, 0x0

    .line 1299
    :goto_26
    const-string v2, "TOGGLE_PLAY_PAUSE "

    .line 1300
    .line 1301
    invoke-static {v2, v13}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v4

    .line 1305
    const/4 v2, 0x2

    .line 1306
    const/4 v5, 0x1

    .line 1307
    const/4 v6, 0x0

    .line 1308
    invoke-virtual/range {v1 .. v6}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 1309
    .line 1310
    .line 1311
    invoke-virtual {v1, v0, v15, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1312
    .line 1313
    .line 1314
    iget-wide v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->w:J

    .line 1315
    .line 1316
    const-string v0, "pausePlaying lastCD="

    .line 1317
    .line 1318
    invoke-static {v0, v2, v3}, Lׅ/fw1;->X(Ljava/lang/String;J)Ljava/lang/String;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v6

    .line 1322
    goto :goto_25

    .line 1323
    :cond_3e
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 1324
    .line 1325
    invoke-virtual {v2}, Lׅ/c11;->А()Z

    .line 1326
    .line 1327
    .line 1328
    move-result v2

    .line 1329
    if-nez v2, :cond_c

    .line 1330
    .line 1331
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1332
    .line 1333
    const-string v3, "handleauraudioAPICommand cmd="

    .line 1334
    .line 1335
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1336
    .line 1337
    .line 1338
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1339
    .line 1340
    .line 1341
    const-string v3, " cause="

    .line 1342
    .line 1343
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1347
    .line 1348
    .line 1349
    const-string v3, " source="

    .line 1350
    .line 1351
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1352
    .line 1353
    .line 1354
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1355
    .line 1356
    .line 1357
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v2

    .line 1361
    invoke-virtual {v1, v11, v11, v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->с(ZZLjava/lang/String;)Z

    .line 1362
    .line 1363
    .line 1364
    invoke-virtual {v1, v0, v15, v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->А(Landroid/content/Intent;IZ)V

    .line 1365
    .line 1366
    .line 1367
    iget-wide v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->w:J

    .line 1368
    .line 1369
    const-string v0, "resumePlaying lastCD="

    .line 1370
    .line 1371
    invoke-static {v0, v2, v3}, Lׅ/fw1;->X(Ljava/lang/String;J)Ljava/lang/String;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v6

    .line 1375
    goto :goto_25

    .line 1376
    :cond_3f
    const/4 v4, 0x2

    .line 1377
    const/4 v6, 0x3

    .line 1378
    const/4 v15, 0x1

    .line 1379
    if-eqz v0, :cond_c

    .line 1380
    .line 1381
    iget-object v8, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 1382
    .line 1383
    if-eqz v8, :cond_53

    .line 1384
    .line 1385
    iget-object v12, v8, Lׅ/t11;->B:Lׅ/lv0;

    .line 1386
    .line 1387
    const-string v13, ".milk"

    .line 1388
    .line 1389
    const/16 v16, 0x0

    .line 1390
    .line 1391
    const-string v11, "PSMilkHelper"

    .line 1392
    .line 1393
    const-string v14, "id"

    .line 1394
    .line 1395
    invoke-virtual {v0, v14, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 1396
    .line 1397
    .line 1398
    move-result-wide v6

    .line 1399
    cmp-long v14, v6, v2

    .line 1400
    .line 1401
    if-eqz v14, :cond_40

    .line 1402
    .line 1403
    invoke-virtual {v8, v5, v6, v7}, Lׅ/t11;->х(IJ)V

    .line 1404
    .line 1405
    .line 1406
    move-object/from16 v25, v10

    .line 1407
    .line 1408
    goto/16 :goto_38

    .line 1409
    .line 1410
    :cond_40
    const-string v6, "name"

    .line 1411
    .line 1412
    invoke-virtual {v0, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v6

    .line 1416
    if-eqz v6, :cond_41

    .line 1417
    .line 1418
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1419
    .line 1420
    .line 1421
    move-result v7

    .line 1422
    if-nez v7, :cond_42

    .line 1423
    .line 1424
    :cond_41
    move-object/from16 v25, v10

    .line 1425
    .line 1426
    goto/16 :goto_37

    .line 1427
    .line 1428
    :cond_42
    invoke-static {v6, v13}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1429
    .line 1430
    .line 1431
    move-result v7

    .line 1432
    if-nez v7, :cond_43

    .line 1433
    .line 1434
    const-string v7, ".milk"

    .line 1435
    .line 1436
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v6

    .line 1440
    :cond_43
    const-string v7, "data"

    .line 1441
    .line 1442
    invoke-virtual {v0, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v7

    .line 1446
    if-eqz v7, :cond_44

    .line 1447
    .line 1448
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1449
    .line 1450
    .line 1451
    move-result v0

    .line 1452
    if-nez v0, :cond_45

    .line 1453
    .line 1454
    :cond_44
    move-object/from16 v25, v10

    .line 1455
    .line 1456
    goto/16 :goto_35

    .line 1457
    .line 1458
    :cond_45
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1459
    .line 1460
    .line 1461
    const-string v13, " tempFile="

    .line 1462
    .line 1463
    const-string v14, ""

    .line 1464
    .line 1465
    move-wide/from16 v20, v2

    .line 1466
    .line 1467
    const-string v2, "MilkRestNowPlaying"

    .line 1468
    .line 1469
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1470
    .line 1471
    .line 1472
    move-result v0

    .line 1473
    if-eqz v0, :cond_46

    .line 1474
    .line 1475
    :goto_27
    move-object/from16 v25, v10

    .line 1476
    .line 1477
    const/4 v4, -0x1

    .line 1478
    goto/16 :goto_34

    .line 1479
    .line 1480
    :cond_46
    iget-object v0, v12, Lׅ/lv0;->X:Landroid/database/Cursor;

    .line 1481
    .line 1482
    if-nez v0, :cond_47

    .line 1483
    .line 1484
    goto :goto_27

    .line 1485
    :cond_47
    iget-object v0, v12, Lׅ/lv0;->В:Landroid/content/Context;

    .line 1486
    .line 1487
    invoke-static {v0}, Lׅ/yf0;->y(Landroid/content/Context;)Ljava/io/File;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v3

    .line 1491
    invoke-virtual {v12, v6}, Lׅ/lv0;->B(Ljava/lang/String;)J

    .line 1492
    .line 1493
    .line 1494
    move-result-wide v22

    .line 1495
    cmp-long v0, v22, v20

    .line 1496
    .line 1497
    if-nez v0, :cond_4a

    .line 1498
    .line 1499
    iget-object v0, v12, Lׅ/lv0;->H:Ljava/lang/String;

    .line 1500
    .line 1501
    if-nez v0, :cond_48

    .line 1502
    .line 1503
    new-instance v0, Landroid/net/Uri$Builder;

    .line 1504
    .line 1505
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 1506
    .line 1507
    .line 1508
    const-string v5, "dir"

    .line 1509
    .line 1510
    invoke-virtual {v0, v5}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1511
    .line 1512
    .line 1513
    invoke-virtual {v0, v14}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1514
    .line 1515
    .line 1516
    invoke-virtual {v3}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v5

    .line 1520
    invoke-virtual {v0, v5}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1521
    .line 1522
    .line 1523
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v0

    .line 1527
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1528
    .line 1529
    .line 1530
    move-result-object v0

    .line 1531
    iput-object v0, v12, Lׅ/lv0;->H:Ljava/lang/String;

    .line 1532
    .line 1533
    :cond_48
    new-array v0, v4, [Ljava/lang/String;

    .line 1534
    .line 1535
    invoke-static {v6, v0}, Lׅ/yf0;->Х(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1536
    .line 1537
    .line 1538
    aget-object v5, v0, v16

    .line 1539
    .line 1540
    aget-object v0, v0, v15

    .line 1541
    .line 1542
    :try_start_1
    iget-object v4, v12, Lׅ/lv0;->H:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 1543
    .line 1544
    move-object/from16 v25, v10

    .line 1545
    .line 1546
    :try_start_2
    invoke-virtual {v12, v4}, Lׅ/lv0;->В(Ljava/lang/String;)J

    .line 1547
    .line 1548
    .line 1549
    move-result-wide v9

    .line 1550
    cmp-long v4, v9, v20

    .line 1551
    .line 1552
    if-eqz v4, :cond_4b

    .line 1553
    .line 1554
    iget-object v4, v12, Lׅ/lv0;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 1555
    .line 1556
    if-nez v4, :cond_49

    .line 1557
    .line 1558
    iget-object v4, v12, Lׅ/lv0;->B:Lcom/auris/milk/data/MilkRestProvider;

    .line 1559
    .line 1560
    iget-object v4, v4, Lcom/auris/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 1561
    .line 1562
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 1563
    .line 1564
    .line 1565
    move-result-object v4

    .line 1566
    const-string v15, "INSERT INTO milk_presets (parent_id, fragment, author, name, updated_at) VALUES(?, ?, ?, ?, ?)"

    .line 1567
    .line 1568
    invoke-virtual {v4, v15}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v4

    .line 1572
    iput-object v4, v12, Lׅ/lv0;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 1573
    .line 1574
    const/4 v15, 0x1

    .line 1575
    goto :goto_28

    .line 1576
    :catchall_1
    move-exception v0

    .line 1577
    goto :goto_2a

    .line 1578
    :cond_49
    :goto_28
    invoke-virtual {v4, v15, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1579
    .line 1580
    .line 1581
    const/4 v9, 0x2

    .line 1582
    invoke-virtual {v4, v9, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1583
    .line 1584
    .line 1585
    const/4 v9, 0x3

    .line 1586
    invoke-virtual {v4, v9, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1587
    .line 1588
    .line 1589
    const/4 v9, 0x4

    .line 1590
    invoke-virtual {v4, v9, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 1591
    .line 1592
    .line 1593
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1594
    .line 1595
    .line 1596
    move-result-wide v9

    .line 1597
    const-wide/16 v27, 0x3e8

    .line 1598
    .line 1599
    div-long v9, v9, v27

    .line 1600
    .line 1601
    const/4 v0, 0x5

    .line 1602
    invoke-virtual {v4, v0, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1603
    .line 1604
    .line 1605
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 1606
    .line 1607
    .line 1608
    move-result-wide v22
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 1609
    const/4 v4, 0x1

    .line 1610
    :goto_29
    move-wide/from16 v9, v22

    .line 1611
    .line 1612
    goto :goto_2c

    .line 1613
    :catchall_2
    move-exception v0

    .line 1614
    move-object/from16 v25, v10

    .line 1615
    .line 1616
    :goto_2a
    invoke-static {v2, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1617
    .line 1618
    .line 1619
    goto :goto_2b

    .line 1620
    :cond_4a
    move-object/from16 v25, v10

    .line 1621
    .line 1622
    :cond_4b
    :goto_2b
    const/4 v4, 0x0

    .line 1623
    goto :goto_29

    .line 1624
    :goto_2c
    cmp-long v0, v9, v20

    .line 1625
    .line 1626
    if-eqz v0, :cond_4f

    .line 1627
    .line 1628
    new-instance v5, Ljava/io/File;

    .line 1629
    .line 1630
    invoke-direct {v5, v3, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1631
    .line 1632
    .line 1633
    new-instance v3, Ljava/io/File;

    .line 1634
    .line 1635
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1636
    .line 1637
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1638
    .line 1639
    .line 1640
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1641
    .line 1642
    .line 1643
    const-string v15, ".temp"

    .line 1644
    .line 1645
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1646
    .line 1647
    .line 1648
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1649
    .line 1650
    .line 1651
    move-result-object v0

    .line 1652
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1653
    .line 1654
    .line 1655
    :try_start_3
    new-instance v15, Ljava/io/FileOutputStream;

    .line 1656
    .line 1657
    invoke-direct {v15, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_c

    .line 1658
    .line 1659
    .line 1660
    move/from16 p2, v4

    .line 1661
    .line 1662
    :try_start_4
    new-instance v4, Ljava/io/OutputStreamWriter;

    .line 1663
    .line 1664
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1665
    .line 1666
    invoke-direct {v4, v15, v0}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_9

    .line 1667
    .line 1668
    .line 1669
    :try_start_5
    invoke-virtual {v4, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 1670
    .line 1671
    .line 1672
    invoke-virtual {v4}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    .line 1673
    .line 1674
    .line 1675
    :try_start_6
    invoke-virtual {v4}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 1676
    .line 1677
    .line 1678
    :try_start_7
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v0

    .line 1682
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 1683
    .line 1684
    .line 1685
    const/4 v7, 0x0

    .line 1686
    goto :goto_2d

    .line 1687
    :catchall_3
    move-exception v0

    .line 1688
    :try_start_8
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1689
    .line 1690
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1691
    .line 1692
    .line 1693
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1694
    .line 1695
    .line 1696
    move-result-object v0

    .line 1697
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1698
    .line 1699
    .line 1700
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1701
    .line 1702
    .line 1703
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1704
    .line 1705
    .line 1706
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1710
    const/4 v7, 0x0

    .line 1711
    :try_start_9
    invoke-static {v2, v0, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1712
    .line 1713
    .line 1714
    :goto_2d
    :try_start_a
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 1715
    .line 1716
    .line 1717
    const/4 v4, 0x1

    .line 1718
    goto :goto_33

    .line 1719
    :catchall_4
    move-exception v0

    .line 1720
    const/4 v4, 0x1

    .line 1721
    goto :goto_32

    .line 1722
    :catchall_5
    move-exception v0

    .line 1723
    :goto_2e
    move-object v4, v0

    .line 1724
    const/4 v7, 0x1

    .line 1725
    goto :goto_30

    .line 1726
    :catchall_6
    move-exception v0

    .line 1727
    const/4 v7, 0x0

    .line 1728
    goto :goto_2e

    .line 1729
    :catchall_7
    move-exception v0

    .line 1730
    const/4 v7, 0x0

    .line 1731
    move-object v7, v0

    .line 1732
    :try_start_b
    invoke-virtual {v4}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 1733
    .line 1734
    .line 1735
    goto :goto_2f

    .line 1736
    :catchall_8
    move-exception v0

    .line 1737
    :try_start_c
    invoke-virtual {v7, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1738
    .line 1739
    .line 1740
    :goto_2f
    throw v7
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 1741
    :catchall_9
    move-exception v0

    .line 1742
    move-object v4, v0

    .line 1743
    const/4 v7, 0x0

    .line 1744
    :goto_30
    :try_start_d
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 1745
    .line 1746
    .line 1747
    goto :goto_31

    .line 1748
    :catchall_a
    move-exception v0

    .line 1749
    :try_start_e
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1750
    .line 1751
    .line 1752
    :goto_31
    throw v4
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    .line 1753
    :catchall_b
    move-exception v0

    .line 1754
    move v4, v7

    .line 1755
    goto :goto_32

    .line 1756
    :catchall_c
    move-exception v0

    .line 1757
    move/from16 p2, v4

    .line 1758
    .line 1759
    const/4 v4, 0x0

    .line 1760
    :goto_32
    invoke-static {v2, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1761
    .line 1762
    .line 1763
    :goto_33
    if-eqz v4, :cond_4f

    .line 1764
    .line 1765
    invoke-virtual {v3, v5}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 1766
    .line 1767
    .line 1768
    move-result v0

    .line 1769
    if-eqz v0, :cond_4d

    .line 1770
    .line 1771
    sget-object v0, Lׅ/lv0;->О:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1772
    .line 1773
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1774
    .line 1775
    .line 1776
    move-result v0

    .line 1777
    iput v0, v12, Lׅ/lv0;->К:I

    .line 1778
    .line 1779
    if-eqz p2, :cond_4c

    .line 1780
    .line 1781
    iget-object v0, v12, Lׅ/lv0;->у:Landroid/net/Uri;

    .line 1782
    .line 1783
    if-eqz v0, :cond_4e

    .line 1784
    .line 1785
    const-string v2, "mflt"

    .line 1786
    .line 1787
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v2

    .line 1791
    invoke-static {v0, v9, v10, v2}, Lׅ/mi1;->В(Landroid/net/Uri;JLjava/lang/String;)Landroid/net/Uri;

    .line 1792
    .line 1793
    .line 1794
    move-result-object v0

    .line 1795
    const/4 v15, 0x1

    .line 1796
    invoke-virtual {v12, v15, v0}, Lׅ/lv0;->x(ZLandroid/net/Uri;)I

    .line 1797
    .line 1798
    .line 1799
    move-result v4

    .line 1800
    invoke-virtual {v12, v4}, Lׅ/lv0;->y(I)V

    .line 1801
    .line 1802
    .line 1803
    goto :goto_34

    .line 1804
    :cond_4c
    invoke-virtual {v12, v6}, Lׅ/lv0;->B(Ljava/lang/String;)J

    .line 1805
    .line 1806
    .line 1807
    move-result-wide v2

    .line 1808
    const/4 v4, -0x1

    .line 1809
    invoke-virtual {v12, v4, v2, v3}, Lׅ/lv0;->X(IJ)I

    .line 1810
    .line 1811
    .line 1812
    move-result v4

    .line 1813
    goto :goto_34

    .line 1814
    :cond_4d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1815
    .line 1816
    const-string v4, "importPresetAndToIt FAIL to rename presetFile="

    .line 1817
    .line 1818
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1819
    .line 1820
    .line 1821
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1822
    .line 1823
    .line 1824
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1825
    .line 1826
    .line 1827
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1828
    .line 1829
    .line 1830
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1831
    .line 1832
    .line 1833
    move-result-object v0

    .line 1834
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1835
    .line 1836
    .line 1837
    :cond_4e
    const/4 v4, 0x1

    .line 1838
    goto :goto_34

    .line 1839
    :cond_4f
    const/4 v4, -0x6

    .line 1840
    :goto_34
    if-lez v4, :cond_50

    .line 1841
    .line 1842
    const/4 v15, 0x1

    .line 1843
    invoke-virtual {v8, v15}, Lׅ/t11;->A(Z)Z

    .line 1844
    .line 1845
    .line 1846
    goto :goto_38

    .line 1847
    :cond_50
    const-string v0, "handleSetVisPreset FAIL to import name="

    .line 1848
    .line 1849
    invoke-static {v0, v6, v11}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1850
    .line 1851
    .line 1852
    goto :goto_38

    .line 1853
    :goto_35
    iget-object v0, v12, Lׅ/lv0;->X:Landroid/database/Cursor;

    .line 1854
    .line 1855
    if-nez v0, :cond_51

    .line 1856
    .line 1857
    const/4 v5, -0x1

    .line 1858
    goto :goto_36

    .line 1859
    :cond_51
    invoke-virtual {v12, v6}, Lׅ/lv0;->B(Ljava/lang/String;)J

    .line 1860
    .line 1861
    .line 1862
    move-result-wide v2

    .line 1863
    const/4 v4, -0x1

    .line 1864
    invoke-virtual {v12, v4, v2, v3}, Lׅ/lv0;->X(IJ)I

    .line 1865
    .line 1866
    .line 1867
    move-result v5

    .line 1868
    :goto_36
    if-lez v5, :cond_52

    .line 1869
    .line 1870
    const/4 v15, 0x1

    .line 1871
    invoke-virtual {v8, v15}, Lׅ/t11;->A(Z)Z

    .line 1872
    .line 1873
    .line 1874
    goto :goto_38

    .line 1875
    :cond_52
    const-string v0, "handleSetVisPreset FAIL not found name="

    .line 1876
    .line 1877
    invoke-static {v0, v6, v11}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1878
    .line 1879
    .line 1880
    goto :goto_38

    .line 1881
    :goto_37
    const-string v0, "handleSetVisPreset FAIL bad name="

    .line 1882
    .line 1883
    invoke-static {v0, v6, v11}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1884
    .line 1885
    .line 1886
    goto :goto_38

    .line 1887
    :cond_53
    move-object/from16 v25, v10

    .line 1888
    .line 1889
    const/16 v16, 0x0

    .line 1890
    .line 1891
    :goto_38
    const/4 v2, 0x0

    .line 1892
    const/4 v4, 0x1

    .line 1893
    :goto_39
    const/4 v6, 0x0

    .line 1894
    goto :goto_3b

    .line 1895
    :cond_54
    move-object/from16 v25, v10

    .line 1896
    .line 1897
    const/16 v16, 0x0

    .line 1898
    .line 1899
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 1900
    .line 1901
    invoke-virtual {v0}, Lׅ/f11;->Х()V

    .line 1902
    .line 1903
    .line 1904
    goto :goto_38

    .line 1905
    :goto_3a
    const/4 v2, 0x0

    .line 1906
    const/4 v4, 0x0

    .line 1907
    goto :goto_39

    .line 1908
    :goto_3b
    if-eqz v2, :cond_63

    .line 1909
    .line 1910
    const-string v0, "0x"

    .line 1911
    .line 1912
    move-object/from16 v3, v25

    .line 1913
    .line 1914
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1915
    .line 1916
    .line 1917
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 1918
    .line 1919
    .line 1920
    move-result-object v0

    .line 1921
    invoke-static {v2, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 1922
    .line 1923
    .line 1924
    move-result-object v0

    .line 1925
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1926
    .line 1927
    .line 1928
    const/16 v5, 0x20

    .line 1929
    .line 1930
    if-eqz v2, :cond_5f

    .line 1931
    .line 1932
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 1933
    .line 1934
    .line 1935
    and-int/lit8 v0, v2, 0x7

    .line 1936
    .line 1937
    if-eqz v0, :cond_59

    .line 1938
    .line 1939
    const/4 v15, 0x1

    .line 1940
    if-eq v0, v15, :cond_58

    .line 1941
    .line 1942
    const/4 v14, 0x2

    .line 1943
    if-eq v0, v14, :cond_57

    .line 1944
    .line 1945
    const/4 v5, 0x3

    .line 1946
    if-eq v0, v5, :cond_56

    .line 1947
    .line 1948
    const/4 v9, 0x4

    .line 1949
    if-eq v0, v9, :cond_55

    .line 1950
    .line 1951
    const-string v5, "unknown advance="

    .line 1952
    .line 1953
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1954
    .line 1955
    .line 1956
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1957
    .line 1958
    .line 1959
    :goto_3c
    const/16 v5, 0x20

    .line 1960
    .line 1961
    goto :goto_3d

    .line 1962
    :cond_55
    const-string v0, "FLAG_ADVANCE_BACKWARD_CAT"

    .line 1963
    .line 1964
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1965
    .line 1966
    .line 1967
    goto :goto_3c

    .line 1968
    :cond_56
    const-string v0, "FLAG_ADVANCE_FORWARD_CAT"

    .line 1969
    .line 1970
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1971
    .line 1972
    .line 1973
    goto :goto_3c

    .line 1974
    :cond_57
    const-string v0, "FLAG_ADVANCE_BACKWARD"

    .line 1975
    .line 1976
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1977
    .line 1978
    .line 1979
    goto :goto_3c

    .line 1980
    :cond_58
    const-string v0, "FLAG_ADVANCE_FORWARD"

    .line 1981
    .line 1982
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1983
    .line 1984
    .line 1985
    goto :goto_3c

    .line 1986
    :cond_59
    const-string v0, "FLAG_ADVANCE_NONE"

    .line 1987
    .line 1988
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1989
    .line 1990
    .line 1991
    goto :goto_3c

    .line 1992
    :goto_3d
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 1993
    .line 1994
    .line 1995
    and-int/lit8 v0, v2, 0x20

    .line 1996
    .line 1997
    if-eqz v0, :cond_5a

    .line 1998
    .line 1999
    const-string v0, "FLAG_NOTIFICATION_UI"

    .line 2000
    .line 2001
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2002
    .line 2003
    .line 2004
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2005
    .line 2006
    .line 2007
    :cond_5a
    and-int/lit16 v0, v2, 0x100

    .line 2008
    .line 2009
    if-eqz v0, :cond_5b

    .line 2010
    .line 2011
    const-string v0, "FLAG_OPEN_REVERSE"

    .line 2012
    .line 2013
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2014
    .line 2015
    .line 2016
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2017
    .line 2018
    .line 2019
    :cond_5b
    and-int/lit16 v0, v2, 0x400

    .line 2020
    .line 2021
    if-eqz v0, :cond_5c

    .line 2022
    .line 2023
    const-string v0, "FLAG_OPEN_NO_CROSSFADE"

    .line 2024
    .line 2025
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2026
    .line 2027
    .line 2028
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2029
    .line 2030
    .line 2031
    :cond_5c
    and-int/lit16 v0, v2, 0x800

    .line 2032
    .line 2033
    if-eqz v0, :cond_5d

    .line 2034
    .line 2035
    const-string v0, "FLAG_OPEN_FORCE_GAPLESS"

    .line 2036
    .line 2037
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2038
    .line 2039
    .line 2040
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2041
    .line 2042
    .line 2043
    :cond_5d
    and-int/lit16 v0, v2, 0x1000

    .line 2044
    .line 2045
    if-eqz v0, :cond_5e

    .line 2046
    .line 2047
    const-string v0, "FLAG_OPEN_AUTO_ADVANCED"

    .line 2048
    .line 2049
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2050
    .line 2051
    .line 2052
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2053
    .line 2054
    .line 2055
    :cond_5e
    and-int/lit16 v0, v2, 0x2000

    .line 2056
    .line 2057
    if-eqz v0, :cond_5f

    .line 2058
    .line 2059
    const-string v0, "FLAG_OPEN_NO_TOAST"

    .line 2060
    .line 2061
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2062
    .line 2063
    .line 2064
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2065
    .line 2066
    .line 2067
    :cond_5f
    const/high16 v0, 0x20000000

    .line 2068
    .line 2069
    and-int/2addr v0, v2

    .line 2070
    if-eqz v0, :cond_60

    .line 2071
    .line 2072
    const-string v0, "FLAG_CMD_BEEP"

    .line 2073
    .line 2074
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2075
    .line 2076
    .line 2077
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2078
    .line 2079
    .line 2080
    :cond_60
    const/high16 v0, 0x10000

    .line 2081
    .line 2082
    and-int/2addr v0, v2

    .line 2083
    if-eqz v0, :cond_61

    .line 2084
    .line 2085
    const-string v0, "FLAG_OPEN_IS_CUE"

    .line 2086
    .line 2087
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2088
    .line 2089
    .line 2090
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2091
    .line 2092
    .line 2093
    :cond_61
    const/high16 v0, 0x20000

    .line 2094
    .line 2095
    and-int/2addr v0, v2

    .line 2096
    if-eqz v0, :cond_62

    .line 2097
    .line 2098
    const-string v0, "FLAG_OPEN_IS_STREAM"

    .line 2099
    .line 2100
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2101
    .line 2102
    .line 2103
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2104
    .line 2105
    .line 2106
    :cond_62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v6

    .line 2110
    goto :goto_3e

    .line 2111
    :cond_63
    move-object/from16 v3, v25

    .line 2112
    .line 2113
    const/16 v5, 0x20

    .line 2114
    .line 2115
    :goto_3e
    if-eqz v6, :cond_64

    .line 2116
    .line 2117
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2118
    .line 2119
    .line 2120
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2121
    .line 2122
    .line 2123
    :cond_64
    move-object/from16 v9, p4

    .line 2124
    .line 2125
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2126
    .line 2127
    .line 2128
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2129
    .line 2130
    .line 2131
    if-nez v4, :cond_65

    .line 2132
    .line 2133
    const-string v0, "IGNORED"

    .line 2134
    .line 2135
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2136
    .line 2137
    .line 2138
    :cond_65
    const-string v0, "PlayerServiceCore"

    .line 2139
    .line 2140
    invoke-static/range {p1 .. p1}, Lcom/auris/player/player/auraudioAPI$Commands;->cmdToString(I)Ljava/lang/String;

    .line 2141
    .line 2142
    .line 2143
    move-result-object v2

    .line 2144
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2145
    .line 2146
    .line 2147
    move-result-object v3

    .line 2148
    const/4 v4, 0x0

    .line 2149
    invoke-static {v4, v0, v2, v3}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2150
    .line 2151
    .line 2152
    return-void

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

.method public final x(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/p21;->Н:Z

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->d:Lׅ/w11;

    .line 11
    .line 12
    iget-boolean p1, p1, Lׅ/w11;->K:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    sget-object p1, Lׅ/x11;->d:Lׅ/hh;

    .line 19
    .line 20
    iget-boolean p1, p1, Lׅ/ih;->А:Z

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 28
    .line 29
    const-class v1, Lcom/auris/app/base/BaseApplication;

    .line 30
    .line 31
    invoke-static {p1, v1}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/auris/app/base/BaseApplication;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auris/app/base/BaseApplication;->p()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {p1}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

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
    invoke-virtual {p1, v1}, Lcom/auris/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lׅ/w10;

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
    invoke-virtual {p1}, Lׅ/w10;->B()Ljava/lang/String;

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
    new-instance p1, Lׅ/i11;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->Р:Lcom/auris/widget/StateBus;

    .line 112
    .line 113
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->о:Lׅ/h11;

    .line 114
    .line 115
    invoke-direct {p1, v1, v2}, Lׅ/i11;-><init>(Lcom/auris/widget/StateBus;Landroid/os/Handler;)V

    .line 116
    .line 117
    .line 118
    const v3, 0x7f0d015f

    .line 119
    .line 120
    .line 121
    invoke-interface {v1, v3}, Lcom/auris/widget/StateBus;->getIntState(I)I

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
    iput-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->n:Lׅ/i11;

    .line 135
    .line 136
    :cond_8
    :goto_2
    return-void
.end method

.method public final y(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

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
    iget-object v0, v0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 28
    .line 29
    const/16 v2, 0x16

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/auris/audioplayer/plugin/NativePluginManager;->у(ILׅ/g61;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {v1, p1}, Lcom/auris/audioplayer/processing/Pipeline2;->c(Z)V

    .line 35
    .line 36
    .line 37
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
    sget-object p1, Lcom/auris/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/l11;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p1, p2}, Lׅ/l11;->B(Landroid/content/Context;I)V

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
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-boolean v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 47
    .line 48
    iget-object v2, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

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
    invoke-virtual/range {v2 .. v9}, Lcom/auris/audioplayer/processing/Pipeline2;->В(IIIIIII)Z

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
    invoke-static {p1, p2, p3, v2}, Lׅ/qq0;->y(IIII)[I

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
    iget-object p2, v0, Lׅ/v11;->y:Ljava/util/ArrayList;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/v11;->B:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-boolean v2, v0, Lׅ/v11;->A:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;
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
    iget v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

    .line 20
    .line 21
    return v0

    .line 22
    :cond_1
    iget v0, v0, Lcom/auris/audioplayer/processing/Pipeline2;->y:I

    .line 23
    .line 24
    return v0

    .line 25
    :goto_1
    monitor-exit v1

    .line 26
    throw v0
.end method

.method public final Н()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/v11;->Х()Lׅ/u21;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/u21;->x:Ljava/lang/Object;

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
    iget-object v3, v0, Lׅ/u21;->e:Ljava/util/Locale;

    .line 17
    .line 18
    if-eq v3, v2, :cond_1

    .line 19
    .line 20
    iput-object v2, v0, Lׅ/u21;->e:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/u21;->P:Lׅ/or;

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/pr;->К()Z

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
    iget-object v0, v0, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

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
    iget-boolean v6, v5, Lcom/auris/dsp/data/Band;->х:Z

    .line 48
    .line 49
    if-nez v6, :cond_0

    .line 50
    .line 51
    iget-boolean v6, v5, Lcom/auris/dsp/data/Band;->A:Z

    .line 52
    .line 53
    if-eqz v6, :cond_0

    .line 54
    .line 55
    invoke-virtual {v5}, Lcom/auris/dsp/data/Band;->B()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-static {v6, v2}, Lׅ/lc0;->B(ILjava/util/Formatter;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    iput-object v6, v5, Lcom/auris/dsp/data/Band;->x:Ljava/lang/String;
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

.method public final О(IZZ)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lׅ/v11;->х(Lׅ/z22;)I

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/p21;->К:Lׅ/z22;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/z22;->Н()I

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 46
    .line 47
    const/16 p2, 0x4400

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Lׅ/p21;->P(I)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_1
    return-void

    .line 53
    :cond_4
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Lׅ/v11;->Р(IZ)V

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
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lׅ/v11;->Р(IZ)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_6
    if-eqz p3, :cond_7

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 71
    .line 72
    const/16 p2, 0x4500

    .line 73
    .line 74
    const/4 p3, -0x1

    .line 75
    invoke-virtual {p1, p3, p2, v2}, Lׅ/p21;->р(IIZ)Z

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_7
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 80
    .line 81
    invoke-virtual {p1, v1, v1}, Lׅ/v11;->Р(IZ)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final Р(ILjava/lang/Object;)V
    .locals 68

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-boolean v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_c

    .line 10
    .line 11
    :cond_0
    instance-of v2, v0, Lׅ/mf1;

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    if-nez v2, :cond_21

    .line 15
    .line 16
    instance-of v4, v0, Lׅ/gj1;

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    goto/16 :goto_a

    .line 21
    .line 22
    :cond_1
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 23
    .line 24
    iget-object v4, v2, Lׅ/p21;->х:Lׅ/mg1;

    .line 25
    .line 26
    iget-object v5, v2, Lׅ/p21;->X:Lׅ/pi1;

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    goto/16 :goto_c

    .line 31
    .line 32
    :cond_2
    instance-of v6, v0, Lׅ/ji1;

    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    if-eqz v6, :cond_3

    .line 36
    .line 37
    invoke-virtual {v5}, Lׅ/pi1;->reloadCurrentTrack()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v7}, Lׅ/p21;->K(I)Z

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    instance-of v6, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 45
    .line 46
    if-eqz v6, :cond_18

    .line 47
    .line 48
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 49
    .line 50
    iget-object v6, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 51
    .line 52
    array-length v8, v6

    .line 53
    if-ne v8, v3, :cond_17

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/rest/library/UriAndIds;->у(Lׅ/mg1;)Lׅ/lf1;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    instance-of v8, v8, Lׅ/tf1;

    .line 60
    .line 61
    if-eqz v8, :cond_17

    .line 62
    .line 63
    iget-object v5, v2, Lׅ/p21;->X:Lׅ/pi1;

    .line 64
    .line 65
    if-nez v5, :cond_4

    .line 66
    .line 67
    goto/16 :goto_c

    .line 68
    .line 69
    :cond_4
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/rest/library/UriAndIds;->у(Lׅ/mg1;)Lׅ/lf1;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    instance-of v4, v4, Lׅ/tf1;

    .line 74
    .line 75
    if-nez v4, :cond_5

    .line 76
    .line 77
    goto/16 :goto_c

    .line 78
    .line 79
    :cond_5
    iget-object v4, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 80
    .line 81
    if-eqz v4, :cond_24

    .line 82
    .line 83
    invoke-virtual {v4}, Landroid/content/ContentValues;->size()I

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-nez v8, :cond_6

    .line 88
    .line 89
    goto/16 :goto_c

    .line 90
    .line 91
    :cond_6
    array-length v8, v6

    .line 92
    if-eq v8, v3, :cond_7

    .line 93
    .line 94
    goto/16 :goto_c

    .line 95
    .line 96
    :cond_7
    aget-wide v8, v6, v7

    .line 97
    .line 98
    iget-object v3, v2, Lׅ/p21;->y:Lׅ/r21;

    .line 99
    .line 100
    iget-object v6, v2, Lׅ/p21;->у:Lׅ/r21;

    .line 101
    .line 102
    if-eqz v3, :cond_8

    .line 103
    .line 104
    iget-object v3, v3, Lׅ/r21;->В:Lׅ/z22;

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_8
    if-eqz v6, :cond_9

    .line 108
    .line 109
    iget-object v3, v6, Lׅ/r21;->В:Lׅ/z22;

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_9
    const/4 v3, 0x0

    .line 113
    :goto_0
    if-nez v3, :cond_a

    .line 114
    .line 115
    goto/16 :goto_c

    .line 116
    .line 117
    :cond_a
    iget-wide v11, v3, Lׅ/z22;->В:J

    .line 118
    .line 119
    cmp-long v6, v11, v8

    .line 120
    .line 121
    if-eqz v6, :cond_b

    .line 122
    .line 123
    goto/16 :goto_c

    .line 124
    .line 125
    :cond_b
    const-string v6, "title_tag"

    .line 126
    .line 127
    invoke-virtual {v4, v6}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    const-string v8, "album_tag"

    .line 132
    .line 133
    invoke-virtual {v4, v8}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    const-string v9, "artist_tag"

    .line 138
    .line 139
    invoke-virtual {v4, v9}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    if-nez v6, :cond_c

    .line 144
    .line 145
    if-nez v8, :cond_c

    .line 146
    .line 147
    if-nez v4, :cond_c

    .line 148
    .line 149
    goto/16 :goto_c

    .line 150
    .line 151
    :cond_c
    new-instance v11, Lׅ/z22;

    .line 152
    .line 153
    iget-wide v12, v3, Lׅ/z22;->В:J

    .line 154
    .line 155
    iget-wide v14, v3, Lׅ/z22;->B:J

    .line 156
    .line 157
    move-object/from16 p2, v11

    .line 158
    .line 159
    iget-wide v10, v3, Lׅ/z22;->А:J

    .line 160
    .line 161
    const-wide/16 v16, 0x0

    .line 162
    .line 163
    move-object/from16 v18, v8

    .line 164
    .line 165
    if-eqz v4, :cond_d

    .line 166
    .line 167
    move-wide/from16 v7, v16

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_d
    iget-wide v7, v3, Lׅ/z22;->A:J

    .line 171
    .line 172
    :goto_1
    move-wide/from16 v19, v10

    .line 173
    .line 174
    if-eqz v4, :cond_e

    .line 175
    .line 176
    move-wide/from16 v9, v16

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_e
    iget-wide v9, v3, Lׅ/z22;->х:J

    .line 180
    .line 181
    :goto_2
    move-object v11, v6

    .line 182
    if-eqz v18, :cond_f

    .line 183
    .line 184
    move-wide/from16 v22, v16

    .line 185
    .line 186
    move-wide/from16 v16, v7

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_f
    move-wide/from16 v16, v7

    .line 190
    .line 191
    iget-wide v6, v3, Lׅ/z22;->Х:J

    .line 192
    .line 193
    move-wide/from16 v22, v6

    .line 194
    .line 195
    :goto_3
    iget v6, v3, Lׅ/z22;->X:I

    .line 196
    .line 197
    iget v7, v3, Lׅ/z22;->x:I

    .line 198
    .line 199
    iget v8, v3, Lׅ/z22;->y:I

    .line 200
    .line 201
    move-object/from16 v21, v4

    .line 202
    .line 203
    iget-object v4, v3, Lׅ/z22;->у:Ljava/lang/String;

    .line 204
    .line 205
    move/from16 v24, v6

    .line 206
    .line 207
    move/from16 v25, v7

    .line 208
    .line 209
    iget-wide v6, v3, Lׅ/z22;->К:J

    .line 210
    .line 211
    move-object/from16 v27, v4

    .line 212
    .line 213
    iget-object v4, v3, Lׅ/z22;->m:Ljava/lang/String;

    .line 214
    .line 215
    move-object/from16 v30, v4

    .line 216
    .line 217
    iget v4, v3, Lׅ/z22;->K:I

    .line 218
    .line 219
    move/from16 v31, v4

    .line 220
    .line 221
    iget-object v4, v3, Lׅ/z22;->Н:Ljava/lang/String;

    .line 222
    .line 223
    move-object/from16 v32, v4

    .line 224
    .line 225
    iget v4, v3, Lׅ/z22;->H:I

    .line 226
    .line 227
    move/from16 v33, v4

    .line 228
    .line 229
    iget v4, v3, Lׅ/z22;->Р:I

    .line 230
    .line 231
    if-nez v11, :cond_10

    .line 232
    .line 233
    iget-object v11, v3, Lׅ/z22;->P:Ljava/lang/String;

    .line 234
    .line 235
    :cond_10
    move-object/from16 v35, v11

    .line 236
    .line 237
    if-nez v18, :cond_11

    .line 238
    .line 239
    iget-object v11, v3, Lׅ/z22;->р:Ljava/lang/String;

    .line 240
    .line 241
    move-object/from16 v36, v11

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_11
    move-object/from16 v36, v18

    .line 245
    .line 246
    :goto_4
    if-nez v21, :cond_12

    .line 247
    .line 248
    iget-object v11, v3, Lׅ/z22;->p:Ljava/lang/String;

    .line 249
    .line 250
    move-object/from16 v37, v11

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_12
    move-object/from16 v37, v21

    .line 254
    .line 255
    :goto_5
    iget v11, v3, Lׅ/z22;->d:I

    .line 256
    .line 257
    invoke-static {v11}, Lׅ/u31;->g(I)Z

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    if-eqz v11, :cond_13

    .line 262
    .line 263
    if-eqz v18, :cond_13

    .line 264
    .line 265
    move-object/from16 v38, v18

    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_13
    iget-object v11, v3, Lׅ/z22;->О:Ljava/lang/String;

    .line 269
    .line 270
    move-object/from16 v38, v11

    .line 271
    .line 272
    :goto_6
    iget v11, v3, Lׅ/z22;->O:I

    .line 273
    .line 274
    move/from16 v34, v4

    .line 275
    .line 276
    iget v4, v3, Lׅ/z22;->о:I

    .line 277
    .line 278
    move/from16 v40, v4

    .line 279
    .line 280
    iget v4, v3, Lׅ/z22;->o:I

    .line 281
    .line 282
    move/from16 v41, v4

    .line 283
    .line 284
    iget v4, v3, Lׅ/z22;->C:I

    .line 285
    .line 286
    move/from16 v42, v4

    .line 287
    .line 288
    iget v4, v3, Lׅ/z22;->С:I

    .line 289
    .line 290
    move/from16 v43, v4

    .line 291
    .line 292
    iget-object v4, v3, Lׅ/z22;->c:Ljava/lang/String;

    .line 293
    .line 294
    move-object/from16 v44, v4

    .line 295
    .line 296
    iget-object v4, v3, Lׅ/z22;->с:Ljava/lang/String;

    .line 297
    .line 298
    move-object/from16 v45, v4

    .line 299
    .line 300
    iget-object v4, v3, Lׅ/z22;->a:Ljava/lang/String;

    .line 301
    .line 302
    move-object/from16 v46, v4

    .line 303
    .line 304
    iget-boolean v4, v3, Lׅ/z22;->b:Z

    .line 305
    .line 306
    move/from16 v47, v4

    .line 307
    .line 308
    iget-object v4, v3, Lׅ/z22;->r:[F

    .line 309
    .line 310
    move-object/from16 v48, v4

    .line 311
    .line 312
    iget v4, v3, Lׅ/z22;->d:I

    .line 313
    .line 314
    move/from16 v49, v4

    .line 315
    .line 316
    iget-boolean v4, v3, Lׅ/z22;->e:Z

    .line 317
    .line 318
    move/from16 v50, v4

    .line 319
    .line 320
    iget v4, v3, Lׅ/z22;->f:I

    .line 321
    .line 322
    move-wide/from16 v28, v6

    .line 323
    .line 324
    iget-wide v6, v3, Lׅ/z22;->g:J

    .line 325
    .line 326
    move/from16 v51, v4

    .line 327
    .line 328
    iget-object v4, v3, Lׅ/z22;->h:Landroid/net/Uri;

    .line 329
    .line 330
    move-object/from16 v54, v4

    .line 331
    .line 332
    iget-object v4, v3, Lׅ/z22;->i:Landroid/net/Uri;

    .line 333
    .line 334
    move-object/from16 v55, v4

    .line 335
    .line 336
    iget v4, v3, Lׅ/z22;->M:I

    .line 337
    .line 338
    move-wide/from16 v52, v6

    .line 339
    .line 340
    iget v6, v3, Lׅ/z22;->R:F

    .line 341
    .line 342
    iget v7, v3, Lׅ/z22;->S:F

    .line 343
    .line 344
    move/from16 v26, v8

    .line 345
    .line 346
    iget v8, v3, Lׅ/z22;->N:F

    .line 347
    .line 348
    move-wide/from16 v56, v9

    .line 349
    .line 350
    iget v9, v3, Lׅ/z22;->Q:F

    .line 351
    .line 352
    const-string v10, ","

    .line 353
    .line 354
    if-eqz v4, :cond_14

    .line 355
    .line 356
    move/from16 v39, v11

    .line 357
    .line 358
    new-instance v11, Ljava/lang/StringBuilder;

    .line 359
    .line 360
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v10

    .line 394
    goto :goto_7

    .line 395
    :cond_14
    move/from16 v39, v11

    .line 396
    .line 397
    const/4 v10, 0x0

    .line 398
    :goto_7
    iget-boolean v4, v3, Lׅ/z22;->j:Z

    .line 399
    .line 400
    iget v6, v3, Lׅ/z22;->k:I

    .line 401
    .line 402
    iget-boolean v7, v3, Lׅ/z22;->l:Z

    .line 403
    .line 404
    iget-object v8, v3, Lׅ/z22;->W:Lׅ/ci1;

    .line 405
    .line 406
    iget-object v9, v3, Lׅ/z22;->Y:Lׅ/tf1;

    .line 407
    .line 408
    move/from16 v58, v6

    .line 409
    .line 410
    move/from16 v59, v7

    .line 411
    .line 412
    iget-wide v6, v3, Lׅ/z22;->Z:J

    .line 413
    .line 414
    iget-object v11, v3, Lׅ/z22;->a0:Landroid/net/Uri;

    .line 415
    .line 416
    move/from16 v18, v4

    .line 417
    .line 418
    iget-object v4, v3, Lׅ/z22;->b0:Lׅ/ci1;

    .line 419
    .line 420
    move-object/from16 v65, v4

    .line 421
    .line 422
    iget-object v4, v3, Lׅ/z22;->n:Lׅ/iz0;

    .line 423
    .line 424
    iget-object v3, v3, Lׅ/z22;->q:[B

    .line 425
    .line 426
    move-wide/from16 v60, v56

    .line 427
    .line 428
    move/from16 v57, v18

    .line 429
    .line 430
    move-wide/from16 v62, v19

    .line 431
    .line 432
    move-wide/from16 v18, v16

    .line 433
    .line 434
    move-wide/from16 v16, v62

    .line 435
    .line 436
    move-wide/from16 v20, v60

    .line 437
    .line 438
    move-object/from16 v67, v3

    .line 439
    .line 440
    move-object/from16 v66, v4

    .line 441
    .line 442
    move-wide/from16 v62, v6

    .line 443
    .line 444
    move-object/from16 v60, v8

    .line 445
    .line 446
    move-object/from16 v61, v9

    .line 447
    .line 448
    move-object/from16 v56, v10

    .line 449
    .line 450
    move-object/from16 v64, v11

    .line 451
    .line 452
    move-object/from16 v11, p2

    .line 453
    .line 454
    invoke-direct/range {v11 .. v67}, Lׅ/z22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/ci1;Lׅ/tf1;JLandroid/net/Uri;Lׅ/ci1;Lׅ/iz0;[B)V

    .line 455
    .line 456
    .line 457
    iget-object v0, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 458
    .line 459
    iget-object v3, v11, Lׅ/z22;->n:Lׅ/iz0;

    .line 460
    .line 461
    if-nez v3, :cond_15

    .line 462
    .line 463
    new-instance v3, Lׅ/iz0;

    .line 464
    .line 465
    const/16 v4, 0x8

    .line 466
    .line 467
    const/4 v9, 0x0

    .line 468
    invoke-direct {v3, v4, v9}, Lׅ/iz0;-><init>(II)V

    .line 469
    .line 470
    .line 471
    iput-object v3, v11, Lׅ/z22;->n:Lׅ/iz0;

    .line 472
    .line 473
    :cond_15
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 474
    .line 475
    .line 476
    move-result-object v4

    .line 477
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 478
    .line 479
    .line 480
    move-result-object v4

    .line 481
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 482
    .line 483
    .line 484
    move-result v6

    .line 485
    if-eqz v6, :cond_16

    .line 486
    .line 487
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    check-cast v6, Ljava/lang/String;

    .line 492
    .line 493
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v7

    .line 497
    invoke-virtual {v3, v6, v7}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    goto :goto_8

    .line 501
    :cond_16
    invoke-virtual {v5, v11}, Lׅ/pi1;->setCurrentTrack(Lׅ/z22;)V

    .line 502
    .line 503
    .line 504
    const/4 v9, 0x0

    .line 505
    invoke-virtual {v2, v9}, Lׅ/p21;->K(I)Z

    .line 506
    .line 507
    .line 508
    return-void

    .line 509
    :cond_17
    array-length v6, v6

    .line 510
    if-nez v6, :cond_24

    .line 511
    .line 512
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/rest/library/UriAndIds;->у(Lׅ/mg1;)Lׅ/lf1;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    :cond_18
    instance-of v4, v0, Lׅ/wi1;

    .line 517
    .line 518
    if-eqz v4, :cond_1a

    .line 519
    .line 520
    invoke-virtual {v2}, Lׅ/p21;->Х()Lׅ/z22;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    if-eqz v4, :cond_24

    .line 525
    .line 526
    iget-object v6, v4, Lׅ/z22;->Y:Lׅ/tf1;

    .line 527
    .line 528
    iget v4, v4, Lׅ/z22;->Р:I

    .line 529
    .line 530
    invoke-static {v4}, Lׅ/cm2;->A(I)Z

    .line 531
    .line 532
    .line 533
    move-result v4

    .line 534
    if-nez v4, :cond_19

    .line 535
    .line 536
    invoke-virtual {v6}, Lׅ/uf1;->n1()Z

    .line 537
    .line 538
    .line 539
    move-result v4

    .line 540
    if-nez v4, :cond_1a

    .line 541
    .line 542
    :cond_19
    instance-of v4, v6, Lׅ/wi1;

    .line 543
    .line 544
    if-eqz v4, :cond_24

    .line 545
    .line 546
    and-int/lit8 v4, p1, 0x8

    .line 547
    .line 548
    if-eqz v4, :cond_24

    .line 549
    .line 550
    :cond_1a
    instance-of v4, v0, Lׅ/ui1;

    .line 551
    .line 552
    if-nez v4, :cond_24

    .line 553
    .line 554
    instance-of v4, v0, Lׅ/mg1;

    .line 555
    .line 556
    if-eqz v4, :cond_1b

    .line 557
    .line 558
    goto/16 :goto_c

    .line 559
    .line 560
    :cond_1b
    const-string v4, "RestLibraryListMemorizable"

    .line 561
    .line 562
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    if-eqz v4, :cond_1c

    .line 567
    .line 568
    invoke-virtual {v5}, Lׅ/pi1;->reloadListMeta()V

    .line 569
    .line 570
    .line 571
    return-void

    .line 572
    :cond_1c
    if-eqz v0, :cond_1e

    .line 573
    .line 574
    const-string v4, "settings"

    .line 575
    .line 576
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v4

    .line 580
    if-eqz v4, :cond_1d

    .line 581
    .line 582
    goto :goto_9

    .line 583
    :cond_1d
    instance-of v4, v0, Lׅ/ci1;

    .line 584
    .line 585
    if-eqz v4, :cond_24

    .line 586
    .line 587
    and-int/lit8 v4, p1, 0x1

    .line 588
    .line 589
    if-eqz v4, :cond_1e

    .line 590
    .line 591
    move-object v4, v0

    .line 592
    check-cast v4, Lׅ/ci1;

    .line 593
    .line 594
    invoke-virtual {v5, v4}, Lׅ/pi1;->hasEntityLoaded(Lׅ/ci1;)Z

    .line 595
    .line 596
    .line 597
    move-result v4

    .line 598
    if-nez v4, :cond_1e

    .line 599
    .line 600
    goto :goto_c

    .line 601
    :cond_1e
    :goto_9
    instance-of v4, v0, Lׅ/si1;

    .line 602
    .line 603
    if-eqz v4, :cond_1f

    .line 604
    .line 605
    check-cast v0, Lׅ/ci1;

    .line 606
    .line 607
    invoke-virtual {v5, v0}, Lׅ/pi1;->hasEntityLoaded(Lׅ/ci1;)Z

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    if-nez v0, :cond_1f

    .line 612
    .line 613
    invoke-virtual {v5}, Lׅ/pi1;->reloadCurrentTrack()V

    .line 614
    .line 615
    .line 616
    const/4 v9, 0x0

    .line 617
    invoke-virtual {v2, v9}, Lׅ/p21;->K(I)Z

    .line 618
    .line 619
    .line 620
    move-result v0

    .line 621
    if-eqz v0, :cond_20

    .line 622
    .line 623
    goto :goto_c

    .line 624
    :cond_1f
    const/4 v9, 0x0

    .line 625
    :cond_20
    const-string v0, "msg_app_data_changed"

    .line 626
    .line 627
    invoke-virtual {v2, v3, v9, v3, v0}, Lׅ/p21;->O(ZZZLjava/lang/String;)V

    .line 628
    .line 629
    .line 630
    return-void

    .line 631
    :cond_21
    :goto_a
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 632
    .line 633
    invoke-virtual {v4}, Lׅ/v11;->Х()Lׅ/u21;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    if-eqz v6, :cond_24

    .line 638
    .line 639
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->H:Lcom/auris/widget/StateBus;

    .line 640
    .line 641
    const v5, 0x7f0d00bd

    .line 642
    .line 643
    .line 644
    invoke-interface {v4, v5}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v4

    .line 648
    iget-object v5, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 649
    .line 650
    invoke-virtual {v5}, Lׅ/p21;->Х()Lׅ/z22;

    .line 651
    .line 652
    .line 653
    move-result-object v5

    .line 654
    iget-object v7, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 655
    .line 656
    iget v7, v7, Lׅ/c21;->р:I

    .line 657
    .line 658
    if-eqz v2, :cond_22

    .line 659
    .line 660
    invoke-virtual {v6, v5, v7, v4, v3}, Lׅ/u21;->k(Lׅ/z22;ILjava/lang/String;Z)V

    .line 661
    .line 662
    .line 663
    return-void

    .line 664
    :cond_22
    instance-of v0, v0, Lׅ/gj1;

    .line 665
    .line 666
    if-eqz v0, :cond_24

    .line 667
    .line 668
    iget-object v2, v6, Lׅ/u21;->i:Lcom/auris/audioplayer/plugin/reverb/ReverbPluginService;

    .line 669
    .line 670
    iget-object v0, v6, Lׅ/u21;->f:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 671
    .line 672
    monitor-enter v2

    .line 673
    :try_start_0
    iget-object v3, v2, Lcom/auris/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/hk1;

    .line 674
    .line 675
    if-eqz v3, :cond_23

    .line 676
    .line 677
    iget-wide v4, v3, Lׅ/hk1;->B:J

    .line 678
    .line 679
    iget-boolean v3, v3, Lׅ/hk1;->А:Z

    .line 680
    .line 681
    invoke-virtual {v2, v0, v4, v5, v3}, Lcom/auris/audioplayer/plugin/reverb/ReverbPluginService;->О(Lׅ/g61;JZ)V

    .line 682
    .line 683
    .line 684
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 685
    iget-object v5, v6, Lׅ/u21;->A:Lcom/auris/widget/MsgBus;

    .line 686
    .line 687
    const/4 v8, 0x0

    .line 688
    const/4 v9, 0x0

    .line 689
    const v7, 0x7f0d00f5

    .line 690
    .line 691
    .line 692
    move-object v10, v6

    .line 693
    invoke-interface/range {v5 .. v10}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    return-void

    .line 697
    :catchall_0
    move-exception v0

    .line 698
    goto :goto_b

    .line 699
    :cond_23
    :try_start_1
    monitor-exit v2

    .line 700
    return-void

    .line 701
    :goto_b
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 702
    throw v0

    .line 703
    :cond_24
    :goto_c
    return-void
.end method

.method public final С()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->J:Lcom/auris/audioplayer/player/PlayerServiceCore;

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
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/t11;->Х()V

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
    sget-object v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->I:Lׅ/kc0;

    .line 23
    .line 24
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :try_start_1
    sput-object p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->J:Lcom/auris/audioplayer/player/PlayerServiceCore;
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

.method public final Х(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->s:Z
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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/f11;->х()Z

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 21
    .line 22
    const/16 v1, 0xf

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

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

.method public final о(Ljava/lang/String;Z)V
    .locals 10

    .line 1
    iget-object v1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    iget-object v1, v2, Lcom/auris/audioplayer/processing/Pipeline2;->g:Lׅ/t01;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 10
    .line 11
    iget v3, v1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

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
    invoke-virtual/range {v2 .. v9}, Lcom/auris/audioplayer/processing/Pipeline2;->В(IIIIIII)Z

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
    invoke-virtual/range {v0 .. v5}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final р(Lcom/auris/audioplayer/processing/Pipeline2;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->С()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/v11;->B:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    invoke-virtual {v0, p1}, Lׅ/v11;->Н(Lcom/auris/audioplayer/processing/Pipeline2;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    iput-boolean v2, v0, Lׅ/v11;->A:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    monitor-exit v1

    .line 18
    const/4 v1, 0x0

    .line 19
    iput-boolean v1, v0, Lׅ/v11;->K:Z

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lׅ/v11;->К(Lׅ/p41;)Lׅ/q41;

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
    invoke-virtual {v0, v1}, Lׅ/v11;->В(Z)V

    .line 33
    .line 34
    .line 35
    sget-object v3, Lׅ/b40;->s:Lׅ/av1;

    .line 36
    .line 37
    iget v3, v3, Lׅ/qg0;->А:I

    .line 38
    .line 39
    sget-object v4, Lׅ/b40;->t:Lׅ/av1;

    .line 40
    .line 41
    iget v4, v4, Lׅ/qg0;->А:I

    .line 42
    .line 43
    sget-object v5, Lׅ/b40;->q:Lׅ/av1;

    .line 44
    .line 45
    iget v5, v5, Lׅ/qg0;->А:I

    .line 46
    .line 47
    sget-object v6, Lׅ/b40;->r:Lׅ/av1;

    .line 48
    .line 49
    iget v6, v6, Lׅ/qg0;->А:I

    .line 50
    .line 51
    iget-object v7, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 52
    .line 53
    if-eqz v7, :cond_1

    .line 54
    .line 55
    invoke-virtual {v7, v3, v4, v5, v6}, Lcom/auris/audioplayer/processing/Pipeline2;->t(IIII)V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v0, v0, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 61
    .line 62
    const v3, 0x7f0d0092

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v3, v1, v1, p1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->a()V

    .line 69
    .line 70
    .line 71
    iget-object v4, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 72
    .line 73
    iget p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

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
    iget-object v0, v4, Lׅ/p21;->y:Lׅ/r21;

    .line 84
    .line 85
    const/4 v3, 0x2

    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    iget-object v5, v0, Lׅ/r21;->В:Lׅ/z22;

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
    iget v7, v0, Lׅ/r21;->А:I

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
    invoke-virtual/range {v4 .. v11}, Lׅ/p21;->p(Lׅ/z22;IIIIZLjava/lang/String;)I

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_4
    iget-object v0, v4, Lׅ/p21;->у:Lׅ/r21;

    .line 107
    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    iget-object v5, v0, Lׅ/r21;->В:Lׅ/z22;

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
    iget v7, v0, Lׅ/r21;->А:I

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
    invoke-virtual/range {v4 .. v11}, Lׅ/p21;->p(Lׅ/z22;IIIIZLjava/lang/String;)I

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    invoke-virtual {v4, v1}, Lׅ/p21;->A(Z)Z

    .line 129
    .line 130
    .line 131
    :goto_4
    iget-object p1, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 132
    .line 133
    iget-object v0, p1, Lׅ/v11;->x:Lׅ/u11;

    .line 134
    .line 135
    if-eqz v0, :cond_a

    .line 136
    .line 137
    const/4 v2, 0x0

    .line 138
    iput-object v2, p1, Lׅ/v11;->x:Lׅ/u11;

    .line 139
    .line 140
    iget-object p1, p1, Lׅ/v11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 141
    .line 142
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->р:Lcom/auris/widget/MsgBus;

    .line 143
    .line 144
    iget-boolean v2, v0, Lׅ/u11;->А:Z

    .line 145
    .line 146
    iget-boolean v3, v0, Lׅ/u11;->A:Z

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
    iget-boolean v3, v0, Lׅ/u11;->х:Z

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
    iget-object v3, v0, Lׅ/u11;->B:Lׅ/p01;

    .line 165
    .line 166
    if-nez v3, :cond_9

    .line 167
    .line 168
    iget-object v3, v0, Lׅ/u11;->В:Ljava/lang/String;

    .line 169
    .line 170
    :cond_9
    const v0, 0x7f0d00d2

    .line 171
    .line 172
    .line 173
    invoke-interface {p1, v0, v2, v1, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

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

.method public final с(ZZLjava/lang/String;)Z
    .locals 10

    .line 1
    sget-boolean v0, Lׅ/u8;->А:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_c

    .line 5
    .line 6
    sget-boolean v0, Lׅ/u8;->A:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 17
    .line 18
    iput-boolean v1, v2, Lׅ/p21;->Р:Z

    .line 19
    .line 20
    const/4 v9, 0x1

    .line 21
    iput v9, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->t:I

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
    invoke-virtual {p0, p3, p1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->c(Ljava/lang/String;Z)Z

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
    iget-object p2, v2, Lׅ/p21;->B:Lׅ/v11;

    .line 41
    .line 42
    invoke-virtual {p2}, Lׅ/v11;->y()Z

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
    iget-object p3, v2, Lׅ/p21;->X:Lׅ/pi1;

    .line 50
    .line 51
    if-nez p3, :cond_5

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_5
    iget-object v3, v2, Lׅ/p21;->y:Lׅ/r21;

    .line 55
    .line 56
    iget-object v4, v2, Lׅ/p21;->у:Lׅ/r21;

    .line 57
    .line 58
    if-nez v3, :cond_b

    .line 59
    .line 60
    iget-object p2, p2, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 61
    .line 62
    if-eqz p2, :cond_7

    .line 63
    .line 64
    invoke-virtual {p2}, Lcom/auris/audioplayer/processing/Pipeline2;->O()Z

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
    iget-object p2, v4, Lׅ/r21;->В:Lׅ/z22;

    .line 73
    .line 74
    iget-boolean p2, p2, Lׅ/z22;->V:Z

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
    invoke-virtual {v4}, Lׅ/r21;->В()V

    .line 83
    .line 84
    .line 85
    const/4 p2, 0x0

    .line 86
    iput-object p2, v2, Lׅ/p21;->у:Lׅ/r21;

    .line 87
    .line 88
    :cond_8
    invoke-virtual {p3}, Lׅ/pi1;->hasSomething()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-nez p2, :cond_a

    .line 93
    .line 94
    invoke-virtual {v2, v9}, Lׅ/p21;->A(Z)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_9

    .line 99
    .line 100
    iget-object p2, v2, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 101
    .line 102
    const-string p3, "ensurePipelineLoadedResumed"

    .line 103
    .line 104
    invoke-virtual {p2, p3, p1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->c(Ljava/lang/String;Z)Z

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
    invoke-static {v2, v1, v1, p1}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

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
    invoke-virtual/range {v2 .. v8}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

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

.method public final у()I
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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/p21;->Н:Z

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
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->Р:Lcom/auris/widget/StateBus;

    .line 18
    .line 19
    const v1, 0x7f0d015f

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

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

.method public final х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/c11;->X:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Lׅ/b40;->w0:Lׅ/xu1;

    .line 8
    .line 9
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-boolean v0, v0, Lׅ/c11;->y:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    sget-object v0, Lׅ/b40;->h0:Lׅ/xu1;

    .line 18
    .line 19
    iget-boolean v0, v0, Lׅ/ih;->А:Z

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
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->Х(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
