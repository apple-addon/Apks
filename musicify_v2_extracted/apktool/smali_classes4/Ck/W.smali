.class public final synthetic LCk/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LCk/W;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/W;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LCk/W;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LCk/W;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lz0/u0;

    .line 10
    .line 11
    iget-object p0, p1, Lz0/u0;->b:Lz0/p0;

    .line 12
    .line 13
    check-cast v1, Lz0/p0;

    .line 14
    .line 15
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 25
    .line 26
    new-instance p0, Lx0/C;

    .line 27
    .line 28
    check-cast v1, Lw0/i6;

    .line 29
    .line 30
    invoke-direct {p0, v1}, Lx0/C;-><init>(Lw0/i6;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_1
    check-cast v1, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 35
    .line 36
    check-cast p1, Ljava/io/File;

    .line 37
    .line 38
    invoke-static {v1, p1}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->G1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;Ljava/io/File;)Lkotlin/Unit;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :pswitch_2
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    check-cast p1, Lo5/a;

    .line 46
    .line 47
    const-string p0, "_connection"

    .line 48
    .line 49
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string p0, "SELECT * FROM cachedaudioanalysis WHERE id IN (?)"

    .line 53
    .line 54
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const/4 p1, 0x1

    .line 59
    :try_start_0
    invoke-interface {p0, p1, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string p1, "id"

    .line 63
    .line 64
    invoke-static {p0, p1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const-string v1, "json_value"

    .line 69
    .line 70
    invoke-static {p0, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    const-string v2, "source"

    .line 75
    .line 76
    invoke-static {p0, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    const-string v3, "timestamp"

    .line 81
    .line 82
    invoke-static {p0, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const-string v4, "hasFades"

    .line 87
    .line 88
    invoke-static {p0, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_0

    .line 97
    .line 98
    invoke-interface {p0, p1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-interface {p0, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-interface {p0, v2}, Lo5/c;->n0(I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v0

    .line 110
    long-to-int v9, v0

    .line 111
    invoke-interface {p0, v3}, Lo5/c;->n0(I)J

    .line 112
    .line 113
    .line 114
    move-result-wide v10

    .line 115
    invoke-interface {p0, v4}, Lo5/c;->n0(I)J

    .line 116
    .line 117
    .line 118
    move-result-wide v0

    .line 119
    long-to-int v12, v0

    .line 120
    new-instance v6, Lo9/f;

    .line 121
    .line 122
    invoke-direct/range {v6 .. v12}, Lo9/f;-><init>(Ljava/lang/String;Ljava/lang/String;IJI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    .line 124
    .line 125
    move-object v0, v6

    .line 126
    goto :goto_0

    .line 127
    :catchall_0
    move-exception v0

    .line 128
    move-object p1, v0

    .line 129
    goto :goto_1

    .line 130
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 131
    .line 132
    .line 133
    return-object v0

    .line 134
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 135
    .line 136
    .line 137
    throw p1

    .line 138
    :pswitch_3
    check-cast p1, Ld0/a;

    .line 139
    .line 140
    check-cast v1, Lh0/c;

    .line 141
    .line 142
    iget-object p0, v1, Lh0/c;->Q:Loi/p;

    .line 143
    .line 144
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 145
    .line 146
    invoke-static {v1, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-interface {p0, p1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0

    .line 156
    :pswitch_4
    check-cast p1, Lgk/e;

    .line 157
    .line 158
    const-string p0, "$this$putJsonArray"

    .line 159
    .line 160
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    check-cast v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    .line 164
    .line 165
    invoke-virtual {v1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getPushNotificationSettings()Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    if-eqz p0, :cond_1

    .line 170
    .line 171
    check-cast p0, Ljava/lang/Iterable;

    .line 172
    .line 173
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-eqz v0, :cond_1

    .line 182
    .line 183
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 188
    .line 189
    new-instance v1, Lgk/z;

    .line 190
    .line 191
    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    const-string v3, "name"

    .line 199
    .line 200
    invoke-static {v1, v3, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    const-string v2, "isEnabled"

    .line 204
    .line 205
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v1, v2, v0}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 210
    .line 211
    .line 212
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {p1, v0}, Lgk/e;->a(Lgk/l;)V

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 226
    .line 227
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 228
    .line 229
    .line 230
    move-result p0

    .line 231
    check-cast v1, [Lcom/apple/android/music/player2/m;

    .line 232
    .line 233
    aget-object p0, v1, p0

    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/apple/android/music/player2/m;->getId()I

    .line 236
    .line 237
    .line 238
    move-result p0

    .line 239
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    return-object p0

    .line 244
    :pswitch_6
    check-cast p1, Ljava/lang/Throwable;

    .line 245
    .line 246
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 247
    .line 248
    iput-object v0, v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x:LNj/J0;

    .line 249
    .line 250
    if-nez p1, :cond_3

    .line 251
    .line 252
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    check-cast p0, Landroidx/lifecycle/C;

    .line 261
    .line 262
    if-nez p0, :cond_2

    .line 263
    .line 264
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 265
    .line 266
    goto :goto_4

    .line 267
    :cond_2
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    new-instance v2, Lcom/apple/android/music/library3/z;

    .line 272
    .line 273
    invoke-direct {v2, v1, p0}, Lcom/apple/android/music/library3/z;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Landroidx/lifecycle/C;)V

    .line 274
    .line 275
    .line 276
    new-instance p0, Lcom/apple/android/music/library3/y;

    .line 277
    .line 278
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/library3/y;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 279
    .line 280
    .line 281
    const/4 v1, 0x2

    .line 282
    invoke-static {p1, v2, v0, p0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 283
    .line 284
    .line 285
    goto :goto_3

    .line 286
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 290
    .line 291
    :goto_4
    return-object p0

    .line 292
    :pswitch_7
    check-cast p1, Ljava/util/List;

    .line 293
    .line 294
    check-cast v1, Ljava/util/Collection;

    .line 295
    .line 296
    invoke-interface {p1, v1}, Ljava/util/List;->retainAll(Ljava/util/Collection;)Z

    .line 297
    .line 298
    .line 299
    move-result p0

    .line 300
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    return-object p0

    .line 305
    :pswitch_8
    check-cast p1, LV0/M;

    .line 306
    .line 307
    const-string p0, "$this$graphicsLayer"

    .line 308
    .line 309
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    check-cast v1, LCk/c0;

    .line 313
    .line 314
    iget-object p0, v1, LCk/K;->t:LI/c;

    .line 315
    .line 316
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    check-cast p0, LU0/c;

    .line 321
    .line 322
    iget-wide v2, p0, LU0/c;->a:J

    .line 323
    .line 324
    const-wide v4, 0xffffffffL

    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    and-long/2addr v2, v4

    .line 330
    long-to-int p0, v2

    .line 331
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 332
    .line 333
    .line 334
    move-result p0

    .line 335
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 336
    .line 337
    .line 338
    iget-object p0, v1, LCk/K;->t:LI/c;

    .line 339
    .line 340
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    check-cast p0, LU0/c;

    .line 345
    .line 346
    iget-wide v0, p0, LU0/c;->a:J

    .line 347
    .line 348
    const/16 p0, 0x20

    .line 349
    .line 350
    shr-long/2addr v0, p0

    .line 351
    long-to-int p0, v0

    .line 352
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 353
    .line 354
    .line 355
    move-result p0

    .line 356
    invoke-interface {p1, p0}, LV0/M;->L1(F)V

    .line 357
    .line 358
    .line 359
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 360
    .line 361
    return-object p0

    .line 362
    nop

    .line 363
    :pswitch_data_0
    .packed-switch 0x0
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
