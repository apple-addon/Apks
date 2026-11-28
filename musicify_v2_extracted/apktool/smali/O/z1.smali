.class public final synthetic LO/z1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LO/z1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/z1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LO/z1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, LO/z1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "<set-?>"

    .line 7
    .line 8
    iget-object v1, p0, LO/z1;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/String;

    .line 11
    .line 12
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Ljava/lang/String;

    .line 15
    .line 16
    check-cast p1, Lo5/a;

    .line 17
    .line 18
    const-string v2, "_connection"

    .line 19
    .line 20
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "SELECT * FROM cached_recommendation WHERE id = ? AND parentId = ?"

    .line 24
    .line 25
    invoke-interface {p1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v2, 0x1

    .line 30
    :try_start_0
    invoke-interface {p1, v2, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    invoke-interface {p1, v1, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p0, "id"

    .line 38
    .line 39
    invoke-static {p1, p0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    const-string v1, "type"

    .line 44
    .line 45
    invoke-static {p1, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const-string v2, "parentId"

    .line 50
    .line 51
    invoke-static {p1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    const-string v3, "index"

    .line 56
    .line 57
    invoke-static {p1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const-string v4, "urlParamsHash"

    .line 62
    .line 63
    invoke-static {p1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    const-string v5, "expiration"

    .line 68
    .line 69
    invoke-static {p1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    const-string v6, "parentExpiration"

    .line 74
    .line 75
    invoke-static {p1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    const-string v7, "parentMeta"

    .line 80
    .line 81
    invoke-static {p1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    const-string v8, "data"

    .line 86
    .line 87
    invoke-static {p1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    const-string v9, "dataSize"

    .line 92
    .line 93
    invoke-static {p1, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    const/4 v11, 0x0

    .line 102
    if-eqz v10, :cond_5

    .line 103
    .line 104
    new-instance v10, Lp9/b;

    .line 105
    .line 106
    invoke-direct {v10}, Lp9/b;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-interface {p1, p0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iput-object p0, v10, Lp9/b;->a:Ljava/lang/String;

    .line 117
    .line 118
    invoke-interface {p1, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iput-object p0, v10, Lp9/b;->b:Ljava/lang/String;

    .line 126
    .line 127
    invoke-interface {p1, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iput-object p0, v10, Lp9/b;->c:Ljava/lang/String;

    .line 135
    .line 136
    invoke-interface {p1, v3}, Lo5/c;->n0(I)J

    .line 137
    .line 138
    .line 139
    move-result-wide v0

    .line 140
    long-to-int p0, v0

    .line 141
    iput p0, v10, Lp9/b;->d:I

    .line 142
    .line 143
    invoke-interface {p1, v4}, Lo5/c;->n0(I)J

    .line 144
    .line 145
    .line 146
    move-result-wide v0

    .line 147
    long-to-int p0, v0

    .line 148
    iput p0, v10, Lp9/b;->e:I

    .line 149
    .line 150
    invoke-interface {p1, v5}, Lo5/c;->N(I)Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_0

    .line 155
    .line 156
    iput-object v11, v10, Lp9/b;->f:Ljava/lang/Long;

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_0
    invoke-interface {p1, v5}, Lo5/c;->n0(I)J

    .line 160
    .line 161
    .line 162
    move-result-wide v0

    .line 163
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    iput-object p0, v10, Lp9/b;->f:Ljava/lang/Long;

    .line 168
    .line 169
    :goto_0
    invoke-interface {p1, v6}, Lo5/c;->N(I)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_1

    .line 174
    .line 175
    iput-object v11, v10, Lp9/b;->g:Ljava/lang/Long;

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_1
    invoke-interface {p1, v6}, Lo5/c;->n0(I)J

    .line 179
    .line 180
    .line 181
    move-result-wide v0

    .line 182
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    iput-object p0, v10, Lp9/b;->g:Ljava/lang/Long;

    .line 187
    .line 188
    :goto_1
    invoke-interface {p1, v7}, Lo5/c;->N(I)Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-eqz p0, :cond_2

    .line 193
    .line 194
    iput-object v11, v10, Lp9/b;->h:Ljava/lang/String;

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_2
    invoke-interface {p1, v7}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    iput-object p0, v10, Lp9/b;->h:Ljava/lang/String;

    .line 202
    .line 203
    :goto_2
    invoke-interface {p1, v8}, Lo5/c;->N(I)Z

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    if-eqz p0, :cond_3

    .line 208
    .line 209
    iput-object v11, v10, Lp9/b;->i:Ljava/lang/String;

    .line 210
    .line 211
    goto :goto_3

    .line 212
    :cond_3
    invoke-interface {p1, v8}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    iput-object p0, v10, Lp9/b;->i:Ljava/lang/String;

    .line 217
    .line 218
    :goto_3
    invoke-interface {p1, v9}, Lo5/c;->N(I)Z

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    if-eqz p0, :cond_4

    .line 223
    .line 224
    iput-object v11, v10, Lp9/b;->j:Ljava/lang/Integer;

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_4
    invoke-interface {p1, v9}, Lo5/c;->n0(I)J

    .line 228
    .line 229
    .line 230
    move-result-wide v0

    .line 231
    long-to-int p0, v0

    .line 232
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    iput-object p0, v10, Lp9/b;->j:Ljava/lang/Integer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 237
    .line 238
    :goto_4
    move-object v11, v10

    .line 239
    goto :goto_5

    .line 240
    :catchall_0
    move-exception p0

    .line 241
    goto :goto_6

    .line 242
    :cond_5
    :goto_5
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 243
    .line 244
    .line 245
    return-object v11

    .line 246
    :goto_6
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 251
    .line 252
    iget-object v0, p0, LO/z1;->b:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;

    .line 255
    .line 256
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 259
    .line 260
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->d(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    return-object p0

    .line 265
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 266
    .line 267
    iget-object p1, p0, LO/z1;->b:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast p1, Lb0/T1;

    .line 270
    .line 271
    iget-object v0, p1, Lb0/T1;->c:LM0/q;

    .line 272
    .line 273
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast p0, Loi/l;

    .line 276
    .line 277
    invoke-virtual {v0, p0}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    new-instance v0, Lb0/T1$b;

    .line 281
    .line 282
    invoke-direct {v0, p1, p0}, Lb0/T1$b;-><init>(Lb0/T1;Loi/l;)V

    .line 283
    .line 284
    .line 285
    return-object v0

    .line 286
    :pswitch_2
    check-cast p1, Lz0/S;

    .line 287
    .line 288
    const-string p1, "show_password"

    .line 289
    .line 290
    invoke-static {p1}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    iget-object v0, p0, LO/z1;->b:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v0, Lb0/d0;

    .line 297
    .line 298
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast p0, Lb0/u;

    .line 301
    .line 302
    invoke-interface {v0, p1, p0}, Lb0/d0;->c(Landroid/net/Uri;Landroid/database/ContentObserver;)V

    .line 303
    .line 304
    .line 305
    new-instance p1, Lb0/t;

    .line 306
    .line 307
    invoke-direct {p1, v0, p0}, Lb0/t;-><init>(Lb0/d0;Lb0/u;)V

    .line 308
    .line 309
    .line 310
    return-object p1

    .line 311
    :pswitch_3
    check-cast p1, Lz0/S;

    .line 312
    .line 313
    iget-object p1, p0, LO/z1;->b:Ljava/lang/Object;

    .line 314
    .line 315
    check-cast p1, LW/v0;

    .line 316
    .line 317
    iget-object v0, p1, LW/v0;->c:LF/L;

    .line 318
    .line 319
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 320
    .line 321
    invoke-virtual {v0, p0}, LF/L;->i(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    new-instance v0, LW/u0;

    .line 325
    .line 326
    invoke-direct {v0, p1, p0}, LW/u0;-><init>(LW/v0;Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    return-object v0

    .line 330
    :pswitch_4
    check-cast p1, LF/a;

    .line 331
    .line 332
    const-string v0, "_tmpMap"

    .line 333
    .line 334
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    iget-object v0, p0, LO/z1;->b:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v0, LU5/S;

    .line 340
    .line 341
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast p0, Lo5/a;

    .line 344
    .line 345
    invoke-virtual {v0, p0, p1}, LU5/S;->C(Lo5/a;LF/a;)V

    .line 346
    .line 347
    .line 348
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 349
    .line 350
    return-object p0

    .line 351
    :pswitch_5
    check-cast p1, Ljava/lang/Boolean;

    .line 352
    .line 353
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 354
    .line 355
    .line 356
    move-result p1

    .line 357
    iget-object v0, p0, LO/z1;->b:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 360
    .line 361
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 362
    .line 363
    check-cast p0, Loi/a;

    .line 364
    .line 365
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;Z)Lkotlin/Unit;

    .line 366
    .line 367
    .line 368
    move-result-object p0

    .line 369
    return-object p0

    .line 370
    :pswitch_6
    check-cast p1, Ljava/lang/Long;

    .line 371
    .line 372
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 373
    .line 374
    .line 375
    iget-object p1, p0, LO/z1;->b:Ljava/lang/Object;

    .line 376
    .line 377
    check-cast p1, LO/B1;

    .line 378
    .line 379
    iget v0, p1, LO/B1;->e:F

    .line 380
    .line 381
    const/4 v1, 0x0

    .line 382
    iput v1, p1, LO/B1;->e:F

    .line 383
    .line 384
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    iget-object p0, p0, LO/z1;->c:Ljava/lang/Object;

    .line 389
    .line 390
    check-cast p0, Loi/l;

    .line 391
    .line 392
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 396
    .line 397
    return-object p0

    .line 398
    nop

    .line 399
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
