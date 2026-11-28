.class public final LO2/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK2/d0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO2/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LK2/d0<",
        "LO2/e;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LO2/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO2/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO2/g;->a:LO2/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LK2/o0;)Lkotlin/Unit;
    .locals 5

    .line 1
    check-cast p1, LO2/e;

    .line 2
    .line 3
    invoke-virtual {p1}, LO2/e;->a()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, LN2/e;->q()LN2/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_8

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/util/Map$Entry;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, LO2/e$a;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, v1, LO2/e$a;->a:Ljava/lang/String;

    .line 42
    .line 43
    instance-of v2, v0, Ljava/lang/Boolean;

    .line 44
    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v0, Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 58
    .line 59
    .line 60
    iget-object v3, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 61
    .line 62
    check-cast v3, LN2/g;

    .line 63
    .line 64
    invoke-static {v3, v0}, LN2/g;->t(LN2/g;Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, LN2/g;

    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_0
    instance-of v2, v0, Ljava/lang/Float;

    .line 76
    .line 77
    if-eqz v2, :cond_1

    .line 78
    .line 79
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v0, Ljava/lang/Number;

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 90
    .line 91
    .line 92
    iget-object v3, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 93
    .line 94
    check-cast v3, LN2/g;

    .line 95
    .line 96
    invoke-static {v3, v0}, LN2/g;->u(LN2/g;F)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, LN2/g;

    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_1
    instance-of v2, v0, Ljava/lang/Double;

    .line 108
    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v0, Ljava/lang/Number;

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 118
    .line 119
    .line 120
    move-result-wide v3

    .line 121
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 122
    .line 123
    .line 124
    iget-object v0, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 125
    .line 126
    check-cast v0, LN2/g;

    .line 127
    .line 128
    invoke-static {v0, v3, v4}, LN2/g;->q(LN2/g;D)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, LN2/g;

    .line 136
    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :cond_2
    instance-of v2, v0, Ljava/lang/Integer;

    .line 140
    .line 141
    if-eqz v2, :cond_3

    .line 142
    .line 143
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    check-cast v0, Ljava/lang/Number;

    .line 148
    .line 149
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 154
    .line 155
    .line 156
    iget-object v3, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 157
    .line 158
    check-cast v3, LN2/g;

    .line 159
    .line 160
    invoke-static {v3, v0}, LN2/g;->v(LN2/g;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, LN2/g;

    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :cond_3
    instance-of v2, v0, Ljava/lang/Long;

    .line 172
    .line 173
    if-eqz v2, :cond_4

    .line 174
    .line 175
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v0, Ljava/lang/Number;

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 182
    .line 183
    .line 184
    move-result-wide v3

    .line 185
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 186
    .line 187
    .line 188
    iget-object v0, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 189
    .line 190
    check-cast v0, LN2/g;

    .line 191
    .line 192
    invoke-static {v0, v3, v4}, LN2/g;->n(LN2/g;J)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, LN2/g;

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_4
    instance-of v2, v0, Ljava/lang/String;

    .line 203
    .line 204
    if-eqz v2, :cond_5

    .line 205
    .line 206
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    check-cast v0, Ljava/lang/String;

    .line 211
    .line 212
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 213
    .line 214
    .line 215
    iget-object v3, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 216
    .line 217
    check-cast v3, LN2/g;

    .line 218
    .line 219
    invoke-static {v3, v0}, LN2/g;->o(LN2/g;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    check-cast v0, LN2/g;

    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_5
    instance-of v2, v0, Ljava/util/Set;

    .line 230
    .line 231
    if-eqz v2, :cond_6

    .line 232
    .line 233
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-static {}, LN2/f;->r()LN2/f$a;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    const-string v4, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>"

    .line 242
    .line 243
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    check-cast v0, Ljava/util/Set;

    .line 247
    .line 248
    check-cast v0, Ljava/lang/Iterable;

    .line 249
    .line 250
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 251
    .line 252
    .line 253
    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 254
    .line 255
    check-cast v4, LN2/f;

    .line 256
    .line 257
    invoke-static {v4, v0}, LN2/f;->o(LN2/f;Ljava/lang/Iterable;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 261
    .line 262
    .line 263
    iget-object v0, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 264
    .line 265
    check-cast v0, LN2/g;

    .line 266
    .line 267
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    check-cast v3, LN2/f;

    .line 272
    .line 273
    invoke-static {v0, v3}, LN2/g;->p(LN2/g;LN2/f;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    check-cast v0, LN2/g;

    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_6
    instance-of v2, v0, [B

    .line 284
    .line 285
    if-eqz v2, :cond_7

    .line 286
    .line 287
    invoke-static {}, LN2/g;->G()LN2/g$a;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    check-cast v0, [B

    .line 292
    .line 293
    sget-object v3, Landroidx/datastore/preferences/protobuf/h;->b:Landroidx/datastore/preferences/protobuf/h$f;

    .line 294
    .line 295
    array-length v3, v0

    .line 296
    const/4 v4, 0x0

    .line 297
    invoke-static {v0, v4, v3}, Landroidx/datastore/preferences/protobuf/h;->f([BII)Landroidx/datastore/preferences/protobuf/h$f;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 302
    .line 303
    .line 304
    iget-object v3, v2, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 305
    .line 306
    check-cast v3, LN2/g;

    .line 307
    .line 308
    invoke-static {v3, v0}, LN2/g;->r(LN2/g;Landroidx/datastore/preferences/protobuf/h$f;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    check-cast v0, LN2/g;

    .line 316
    .line 317
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/w$a;->f()V

    .line 324
    .line 325
    .line 326
    iget-object v2, p1, Landroidx/datastore/preferences/protobuf/w$a;->b:Landroidx/datastore/preferences/protobuf/w;

    .line 327
    .line 328
    check-cast v2, LN2/e;

    .line 329
    .line 330
    invoke-static {v2}, LN2/e;->o(LN2/e;)Landroidx/datastore/preferences/protobuf/K;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-virtual {v2, v1, v0}, Landroidx/datastore/preferences/protobuf/K;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    goto/16 :goto_0

    .line 338
    .line 339
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 340
    .line 341
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    const-string p2, "PreferencesSerializer does not support type: "

    .line 350
    .line 351
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw p0

    .line 359
    :cond_8
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/w$a;->c()Landroidx/datastore/preferences/protobuf/w;

    .line 360
    .line 361
    .line 362
    move-result-object p0

    .line 363
    check-cast p0, LN2/e;

    .line 364
    .line 365
    const/4 p1, 0x0

    .line 366
    invoke-virtual {p0, p1}, Landroidx/datastore/preferences/protobuf/w;->d(Landroidx/datastore/preferences/protobuf/f0;)I

    .line 367
    .line 368
    .line 369
    move-result p1

    .line 370
    sget-object v0, Landroidx/datastore/preferences/protobuf/k;->b:Ljava/util/logging/Logger;

    .line 371
    .line 372
    const/16 v0, 0x1000

    .line 373
    .line 374
    if-le p1, v0, :cond_9

    .line 375
    .line 376
    move p1, v0

    .line 377
    :cond_9
    new-instance v0, Landroidx/datastore/preferences/protobuf/k$d;

    .line 378
    .line 379
    invoke-direct {v0, p2, p1}, Landroidx/datastore/preferences/protobuf/k$d;-><init>(LK2/o0;I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {p0, v0}, Landroidx/datastore/preferences/protobuf/w;->b(Landroidx/datastore/preferences/protobuf/k;)V

    .line 383
    .line 384
    .line 385
    iget p0, v0, Landroidx/datastore/preferences/protobuf/k$a;->f:I

    .line 386
    .line 387
    if-lez p0, :cond_a

    .line 388
    .line 389
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/k$d;->M()V

    .line 390
    .line 391
    .line 392
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 393
    .line 394
    return-object p0
.end method

.method public final b()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {}, LO2/f;->a()LO2/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c(Ljava/io/FileInputStream;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            LK2/b;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p1}, LN2/e;->r(Ljava/io/FileInputStream;)LN2/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Landroidx/datastore/preferences/protobuf/z; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    const/4 p1, 0x0

    .line 6
    new-array v0, p1, [LO2/e$b;

    .line 7
    .line 8
    new-instance v1, LO2/a;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, p1, v2}, LO2/a;-><init>(ZI)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, [LO2/e$b;

    .line 19
    .line 20
    const-string v2, "pairs"

    .line 21
    .line 22
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, LO2/a;->f()V

    .line 26
    .line 27
    .line 28
    array-length v2, v0

    .line 29
    const/4 v3, 0x0

    .line 30
    if-gtz v2, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, LN2/e;->p()Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string p1, "preferencesProto.preferencesMap"

    .line 37
    .line 38
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Ljava/util/Map$Entry;

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Ljava/lang/String;

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, LN2/g;

    .line 72
    .line 73
    const-string v2, "name"

    .line 74
    .line 75
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v2, "value"

    .line 79
    .line 80
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, LN2/g;->F()LN2/g$b;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-nez v2, :cond_0

    .line 88
    .line 89
    const/4 v2, -0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_0
    sget-object v4, LO2/g$a;->a:[I

    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    aget v2, v4, v2

    .line 98
    .line 99
    :goto_1
    packed-switch v2, :pswitch_data_0

    .line 100
    .line 101
    .line 102
    :pswitch_0
    new-instance p0, Lai/n;

    .line 103
    .line 104
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 105
    .line 106
    .line 107
    throw p0

    .line 108
    :pswitch_1
    new-instance p0, LK2/b;

    .line 109
    .line 110
    const-string p1, "Value not set."

    .line 111
    .line 112
    invoke-direct {p0, p1, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw p0

    .line 116
    :pswitch_2
    new-instance v2, LO2/e$a;

    .line 117
    .line 118
    invoke-direct {v2, v0}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, LN2/g;->x()Landroidx/datastore/preferences/protobuf/h;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/h;->size()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_1

    .line 130
    .line 131
    sget-object p1, Landroidx/datastore/preferences/protobuf/y;->b:[B

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_1
    new-array v4, v0, [B

    .line 135
    .line 136
    invoke-virtual {p1, v0, v4}, Landroidx/datastore/preferences/protobuf/h;->g(I[B)V

    .line 137
    .line 138
    .line 139
    move-object p1, v4

    .line 140
    :goto_2
    const-string v0, "value.bytes.toByteArray()"

    .line 141
    .line 142
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v2, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :pswitch_3
    invoke-static {v0}, LO2/h;->e(Ljava/lang/String;)LO2/e$a;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p1}, LN2/g;->E()LN2/f;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, LN2/f;->q()Landroidx/datastore/preferences/protobuf/y$c;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string v2, "value.stringSet.stringsList"

    .line 162
    .line 163
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-static {p1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {v1, v0, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :pswitch_4
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {p1}, LN2/g;->D()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    const-string v2, "value.string"

    .line 183
    .line 184
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1, v0, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :pswitch_5
    invoke-static {v0}, LO2/h;->c(Ljava/lang/String;)LO2/e$a;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {p1}, LN2/g;->C()J

    .line 197
    .line 198
    .line 199
    move-result-wide v4

    .line 200
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {v1, v0, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :pswitch_6
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {p1}, LN2/g;->B()I

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {v1, v0, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :pswitch_7
    new-instance v2, LO2/e$a;

    .line 227
    .line 228
    invoke-direct {v2, v0}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, LN2/g;->z()D

    .line 232
    .line 233
    .line 234
    move-result-wide v4

    .line 235
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {v1, v2, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_0

    .line 243
    .line 244
    :pswitch_8
    new-instance v2, LO2/e$a;

    .line 245
    .line 246
    invoke-direct {v2, v0}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1}, LN2/g;->A()F

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-virtual {v1, v2, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    goto/16 :goto_0

    .line 261
    .line 262
    :pswitch_9
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-virtual {p1}, LN2/g;->w()Z

    .line 267
    .line 268
    .line 269
    move-result p1

    .line 270
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    invoke-virtual {v1, v0, p1}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_0

    .line 278
    .line 279
    :pswitch_a
    new-instance p0, LK2/b;

    .line 280
    .line 281
    const-string p1, "Value case is null."

    .line 282
    .line 283
    invoke-direct {p0, p1, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 284
    .line 285
    .line 286
    throw p0

    .line 287
    :cond_2
    invoke-virtual {v1}, LO2/e;->e()LO2/a;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    return-object p0

    .line 292
    :cond_3
    aget-object p0, v0, p1

    .line 293
    .line 294
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1, v3, v3}, LO2/a;->i(LO2/e$a;Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    throw v3

    .line 301
    :catch_0
    move-exception p0

    .line 302
    new-instance p1, LK2/b;

    .line 303
    .line 304
    const-string v0, "Unable to parse preferences proto."

    .line 305
    .line 306
    invoke-direct {p1, v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    throw p1

    .line 310
    nop

    .line 311
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
