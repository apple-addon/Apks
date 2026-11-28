.class public final synthetic LG5/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LG5/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG5/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LG5/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, LG5/k;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lla/d;

    .line 9
    .line 10
    iget-object v0, v0, Lla/d;->f:LU5/V;

    .line 11
    .line 12
    iget-object p0, p0, LG5/k;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object v0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Loi/l;

    .line 25
    .line 26
    iget-object p0, p0, LG5/k;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LG5/k;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Lgk/c;

    .line 44
    .line 45
    iget-object v2, v1, Lgk/c;->a:Lgk/i;

    .line 46
    .line 47
    iget-object p0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Ldk/e;

    .line 50
    .line 51
    invoke-static {p0, v1}, Lhk/B;->d(Ldk/e;Lgk/c;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p0}, Ldk/e;->d()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const/4 v2, 0x0

    .line 59
    move v3, v2

    .line 60
    :goto_0
    if-ge v3, v1, :cond_5

    .line 61
    .line 62
    invoke-interface {p0, v3}, Ldk/e;->f(I)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Ljava/lang/Iterable;

    .line 67
    .line 68
    new-instance v5, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    :cond_0
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_1

    .line 82
    .line 83
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    instance-of v7, v6, Lgk/v;

    .line 88
    .line 89
    if-eqz v7, :cond_0

    .line 90
    .line 91
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    invoke-static {v5}, Lbi/v;->B0(Ljava/util/List;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Lgk/v;

    .line 100
    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    invoke-interface {v4}, Lgk/v;->names()[Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    if-eqz v4, :cond_4

    .line 108
    .line 109
    array-length v5, v4

    .line 110
    move v6, v2

    .line 111
    :goto_2
    if-ge v6, v5, :cond_4

    .line 112
    .line 113
    aget-object v7, v4, v6

    .line 114
    .line 115
    invoke-interface {p0}, Ldk/e;->getKind()Ldk/i;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    sget-object v9, Ldk/i$b;->a:Ldk/i$b;

    .line 120
    .line 121
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-eqz v8, :cond_2

    .line 126
    .line 127
    const-string v8, "enum value"

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_2
    const-string v8, "property"

    .line 131
    .line 132
    :goto_3
    invoke-interface {v0, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    if-nez v9, :cond_3

    .line 137
    .line 138
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-interface {v0, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    add-int/lit8 v6, v6, 0x1

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_3
    new-instance v1, Lhk/x;

    .line 149
    .line 150
    new-instance v2, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v4, "The suggested name \'"

    .line 153
    .line 154
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v4, "\' for "

    .line 161
    .line 162
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const/16 v4, 0x20

    .line 169
    .line 170
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-interface {p0, v3}, Ldk/e;->e(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v3, " is already one of the names for "

    .line 181
    .line 182
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-static {v7, v0}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Ljava/lang/Number;

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    invoke-interface {p0, v0}, Ldk/e;->e(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string v0, " in "

    .line 209
    .line 210
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    const-string v0, "message"

    .line 221
    .line 222
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v1

    .line 229
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 230
    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    if-eqz p0, :cond_6

    .line 238
    .line 239
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 240
    .line 241
    :cond_6
    return-object v0

    .line 242
    :pswitch_2
    iget-object v0, p0, LG5/k;->c:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v0, Lz0/t0;

    .line 245
    .line 246
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    check-cast v0, Ljava/lang/String;

    .line 251
    .line 252
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-nez v0, :cond_7

    .line 257
    .line 258
    iget-object p0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast p0, Loi/a;

    .line 261
    .line 262
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 266
    .line 267
    return-object p0

    .line 268
    :pswitch_3
    iget-object v0, p0, LG5/k;->c:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v0, Lz0/t0;

    .line 271
    .line 272
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Ljava/lang/String;

    .line 277
    .line 278
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    iget-object p0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast p0, Loi/l;

    .line 289
    .line 290
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 294
    .line 295
    return-object p0

    .line 296
    :pswitch_4
    iget-object v0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 297
    .line 298
    check-cast v0, Loi/l;

    .line 299
    .line 300
    iget-object p0, p0, LG5/k;->c:Ljava/lang/Object;

    .line 301
    .line 302
    check-cast p0, Lyb/b;

    .line 303
    .line 304
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object p0

    .line 310
    :pswitch_5
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 320
    .line 321
    sget-object v2, Lja/Y;->g:LO2/e$a;

    .line 322
    .line 323
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    sget-object v0, LSb/T4;->NONE:LSb/T4;

    .line 327
    .line 328
    iget-object v1, p0, LG5/k;->c:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v1, Lz0/t0;

    .line 331
    .line 332
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->bubbleTip:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 336
    .line 337
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 338
    .line 339
    iget-object p0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 340
    .line 341
    move-object v2, p0

    .line 342
    check-cast v2, LN8/q;

    .line 343
    .line 344
    if-eqz v2, :cond_8

    .line 345
    .line 346
    new-instance v7, Ljava/util/ArrayList;

    .line 347
    .line 348
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 349
    .line 350
    .line 351
    new-instance p0, Ljava/util/HashMap;

    .line 352
    .line 353
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 354
    .line 355
    .line 356
    const-string v0, "id"

    .line 357
    .line 358
    const-string v1, "PinYourGoToMusic"

    .line 359
    .line 360
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    const-string v0, "locationType"

    .line 364
    .line 365
    invoke-virtual {p0, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    const/4 v0, 0x0

    .line 369
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    const-string v5, "locationPosition"

    .line 374
    .line 375
    invoke-virtual {p0, v5, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    const-string v0, "name"

    .line 379
    .line 380
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v7, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    const/4 v10, 0x0

    .line 387
    const/4 v11, 0x0

    .line 388
    const-string v5, "Close"

    .line 389
    .line 390
    const/4 v6, 0x0

    .line 391
    const/4 v8, 0x0

    .line 392
    const/4 v9, 0x0

    .line 393
    const/16 v12, 0x200

    .line 394
    .line 395
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 396
    .line 397
    .line 398
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 399
    .line 400
    return-object p0

    .line 401
    :pswitch_6
    iget-object v0, p0, LG5/k;->b:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v0, LG5/m;

    .line 404
    .line 405
    iget-object v0, v0, LG5/m;->a:Ljava/lang/Object;

    .line 406
    .line 407
    check-cast v0, LH5/a;

    .line 408
    .line 409
    iget-object p0, p0, LG5/k;->c:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast p0, LG5/j;

    .line 412
    .line 413
    invoke-interface {v0, p0}, LH5/a;->b(LG5/j;)V

    .line 414
    .line 415
    .line 416
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 417
    .line 418
    return-object p0

    .line 419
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
