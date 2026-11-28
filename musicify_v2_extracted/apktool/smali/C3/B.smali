.class public final synthetic LC3/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC3/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/B;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 42

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LC3/B;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LC3/B;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lq8/Oe;

    .line 11
    .line 12
    iget-object v2, v1, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/widget/TextView;->getLineCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v0, v0, LC3/B;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;

    .line 25
    .line 26
    iput-object v2, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->a:Ljava/lang/Integer;

    .line 27
    .line 28
    iget-object v2, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->b:Ljava/lang/Integer;

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->a(Lq8/Oe;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    :pswitch_0
    iget-object v1, v0, LC3/B;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, LJ4/G2;

    .line 39
    .line 40
    iget-object v2, v1, LJ4/G2;->h:LJ4/a3;

    .line 41
    .line 42
    iget-object v0, v0, LC3/B;->c:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v3, v0

    .line 45
    check-cast v3, LJ4/n4;

    .line 46
    .line 47
    iput-object v3, v1, LJ4/G2;->t:LJ4/n4;

    .line 48
    .line 49
    new-instance v0, LJ4/G2$d;

    .line 50
    .line 51
    invoke-direct {v0, v1, v3}, LJ4/G2$d;-><init>(LJ4/G2;LJ4/n4;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v0}, LJ4/n4;->Y(Lz3/F$c;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, v1, LJ4/G2;->v:LJ4/G2$d;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    :try_start_0
    iget-object v0, v2, LJ4/a3;->h:LJ4/a3$d;

    .line 61
    .line 62
    invoke-virtual {v0, v4, v3}, LJ4/a3$d;->o(ILJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception v0

    .line 67
    const-string v5, "Exception in using media1 API"

    .line 68
    .line 69
    invoke-static {v5, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    iget-object v0, v2, LJ4/a3;->l:LK4/A;

    .line 73
    .line 74
    iget-object v0, v0, LK4/A;->a:LK4/A$f;

    .line 75
    .line 76
    iget-object v0, v0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 77
    .line 78
    const/4 v2, 0x1

    .line 79
    invoke-virtual {v0, v2}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 80
    .line 81
    .line 82
    new-instance v5, LJ4/m4;

    .line 83
    .line 84
    invoke-virtual {v3}, LJ4/n4;->a()Lz3/D;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v3}, LJ4/n4;->g()LJ4/u4;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    invoke-virtual {v3}, LJ4/n4;->d()Lz3/F$d;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    invoke-virtual {v3}, LJ4/n4;->d()Lz3/F$d;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    invoke-virtual {v3}, LJ4/n4;->getPlaybackParameters()Lz3/E;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    invoke-virtual {v3}, LJ4/n4;->getRepeatMode()I

    .line 105
    .line 106
    .line 107
    move-result v13

    .line 108
    invoke-virtual {v3}, LJ4/n4;->getShuffleModeEnabled()Z

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    invoke-virtual {v3}, LJ4/n4;->O()Lz3/W;

    .line 113
    .line 114
    .line 115
    move-result-object v15

    .line 116
    invoke-virtual {v3}, LJ4/n4;->n0()Lz3/M;

    .line 117
    .line 118
    .line 119
    move-result-object v16

    .line 120
    const/16 v0, 0x12

    .line 121
    .line 122
    invoke-virtual {v3, v0}, LJ4/n4;->h(I)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_1

    .line 127
    .line 128
    invoke-virtual {v3}, LJ4/n4;->X()Lz3/y;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    :goto_1
    move-object/from16 v18, v0

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_1
    sget-object v0, Lz3/y;->L:Lz3/y;

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :goto_2
    const/16 v0, 0x16

    .line 139
    .line 140
    invoke-virtual {v3, v0}, LJ4/n4;->h(I)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_2

    .line 145
    .line 146
    invoke-virtual {v3}, LJ4/n4;->getVolume()F

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    :goto_3
    move/from16 v19, v0

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :goto_4
    const/16 v0, 0x15

    .line 157
    .line 158
    invoke-virtual {v3, v0}, LJ4/n4;->h(I)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_3

    .line 163
    .line 164
    invoke-virtual {v3}, LJ4/n4;->getAudioAttributes()Lz3/f;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    :goto_5
    move-object/from16 v21, v0

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_3
    sget-object v0, Lz3/f;->i:Lz3/f;

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :goto_6
    const/16 v0, 0x1c

    .line 175
    .line 176
    invoke-virtual {v3, v0}, LJ4/n4;->h(I)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_4

    .line 181
    .line 182
    invoke-virtual {v3}, LJ4/n4;->C()LB3/c;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    :goto_7
    move-object/from16 v23, v0

    .line 187
    .line 188
    goto :goto_8

    .line 189
    :cond_4
    sget-object v0, LB3/c;->d:LB3/c;

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :goto_8
    invoke-virtual {v3}, LJ4/n4;->Q()Lz3/o;

    .line 193
    .line 194
    .line 195
    move-result-object v24

    .line 196
    const/16 v0, 0x17

    .line 197
    .line 198
    invoke-virtual {v3, v0}, LJ4/n4;->h(I)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_5

    .line 203
    .line 204
    invoke-virtual {v3}, LJ4/n4;->J()I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    :cond_5
    move/from16 v25, v4

    .line 209
    .line 210
    invoke-virtual {v3}, LJ4/n4;->p0()Z

    .line 211
    .line 212
    .line 213
    move-result v26

    .line 214
    invoke-virtual {v3}, LJ4/n4;->getPlayWhenReady()Z

    .line 215
    .line 216
    .line 217
    move-result v27

    .line 218
    invoke-virtual {v3}, LJ4/n4;->getPlaybackSuppressionReason()I

    .line 219
    .line 220
    .line 221
    move-result v29

    .line 222
    invoke-virtual {v3}, LJ4/n4;->getPlaybackState()I

    .line 223
    .line 224
    .line 225
    move-result v30

    .line 226
    invoke-virtual {v3}, LJ4/n4;->isPlaying()Z

    .line 227
    .line 228
    .line 229
    move-result v31

    .line 230
    invoke-virtual {v3}, LJ4/n4;->isLoading()Z

    .line 231
    .line 232
    .line 233
    move-result v32

    .line 234
    invoke-virtual {v3}, LJ4/n4;->o0()Lz3/y;

    .line 235
    .line 236
    .line 237
    move-result-object v33

    .line 238
    invoke-virtual {v3}, LJ4/n4;->k0()J

    .line 239
    .line 240
    .line 241
    move-result-wide v34

    .line 242
    invoke-virtual {v3}, LJ4/n4;->U()J

    .line 243
    .line 244
    .line 245
    move-result-wide v36

    .line 246
    invoke-virtual {v3}, LJ4/n4;->N()J

    .line 247
    .line 248
    .line 249
    move-result-wide v38

    .line 250
    const/16 v0, 0x1e

    .line 251
    .line 252
    invoke-virtual {v3, v0}, LJ4/n4;->h(I)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_6

    .line 257
    .line 258
    invoke-virtual {v3}, LJ4/n4;->A()Lz3/Q;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    :goto_9
    move-object/from16 v40, v0

    .line 263
    .line 264
    goto :goto_a

    .line 265
    :cond_6
    sget-object v0, Lz3/Q;->b:Lz3/Q;

    .line 266
    .line 267
    goto :goto_9

    .line 268
    :goto_a
    invoke-virtual {v3}, LJ4/n4;->H()Lz3/P;

    .line 269
    .line 270
    .line 271
    move-result-object v41

    .line 272
    const/16 v22, 0x0

    .line 273
    .line 274
    const/16 v28, 0x1

    .line 275
    .line 276
    const/4 v7, 0x0

    .line 277
    const/4 v11, 0x0

    .line 278
    const/16 v17, 0x0

    .line 279
    .line 280
    const/high16 v20, 0x3f800000    # 1.0f

    .line 281
    .line 282
    invoke-direct/range {v5 .. v41}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 283
    .line 284
    .line 285
    iput-object v5, v1, LJ4/G2;->s:LJ4/m4;

    .line 286
    .line 287
    invoke-virtual {v3}, LJ4/n4;->L()Lz3/F$a;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-virtual {v1, v0}, LJ4/G2;->l(Lz3/F$a;)V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :pswitch_1
    iget-object v1, v0, LC3/B;->b:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v1, LC3/F;

    .line 298
    .line 299
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    new-instance v2, Landroid/content/IntentFilter;

    .line 303
    .line 304
    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    .line 305
    .line 306
    .line 307
    const-string v3, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 308
    .line 309
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    new-instance v3, LC3/F$c;

    .line 313
    .line 314
    invoke-direct {v3, v1}, LC3/F$c;-><init>(LC3/F;)V

    .line 315
    .line 316
    .line 317
    iget-object v0, v0, LC3/B;->c:Ljava/lang/Object;

    .line 318
    .line 319
    check-cast v0, Landroid/content/Context;

    .line 320
    .line 321
    invoke-virtual {v0, v3, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 322
    .line 323
    .line 324
    return-void

    .line 325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
