.class public final LNd/l;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LId/e;

.field public final c:LOd/d;

.field public final d:LNd/q;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:LPd/b;

.field public final g:LQd/a;

.field public final h:LQd/a;

.field public final i:LOd/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;LId/e;LOd/d;LNd/q;Ljava/util/concurrent/Executor;LPd/b;LQd/a;LQd/a;LOd/c;)V
    .locals 0
    .annotation runtime Ljavax/inject/Inject;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/l;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LNd/l;->b:LId/e;

    .line 7
    .line 8
    iput-object p3, p0, LNd/l;->c:LOd/d;

    .line 9
    .line 10
    iput-object p4, p0, LNd/l;->d:LNd/q;

    .line 11
    .line 12
    iput-object p5, p0, LNd/l;->e:Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    iput-object p6, p0, LNd/l;->f:LPd/b;

    .line 15
    .line 16
    iput-object p7, p0, LNd/l;->g:LQd/a;

    .line 17
    .line 18
    iput-object p8, p0, LNd/l;->h:LQd/a;

    .line 19
    .line 20
    iput-object p9, p0, LNd/l;->i:LOd/c;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(LHd/l;I)V
    .locals 12

    .line 1
    iget-object v0, p0, LNd/l;->b:LId/e;

    .line 2
    .line 3
    iget-object v1, p1, LHd/l;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LId/e;->v(Ljava/lang/String;)LId/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LId/b;

    .line 10
    .line 11
    sget-object v2, LId/g$a;->OK:LId/g$a;

    .line 12
    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    invoke-direct {v1, v2, v3, v4}, LId/b;-><init>(LId/g$a;J)V

    .line 16
    .line 17
    .line 18
    move-wide v9, v3

    .line 19
    :goto_0
    new-instance v1, LNd/h;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1}, LNd/h;-><init>(LNd/l;LHd/l;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, LNd/l;->f:LPd/b;

    .line 25
    .line 26
    invoke-interface {v2, v1}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_a

    .line 37
    .line 38
    new-instance v1, LJ4/E0;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, LJ4/E0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v2, v1}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    move-object v7, v1

    .line 48
    check-cast v7, Ljava/lang/Iterable;

    .line 49
    .line 50
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    if-nez v0, :cond_1

    .line 62
    .line 63
    const-string v1, "Uploader"

    .line 64
    .line 65
    const-string v3, "Unknown backend for %s, deleting event batch for it..."

    .line 66
    .line 67
    invoke-static {v1, v3, p1}, LLd/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance v1, LId/b;

    .line 71
    .line 72
    sget-object v3, LId/g$a;->FATAL_ERROR:LId/g$a;

    .line 73
    .line 74
    const-wide/16 v4, -0x1

    .line 75
    .line 76
    invoke-direct {v1, v3, v4, v5}, LId/b;-><init>(LId/g$a;J)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_2

    .line 80
    .line 81
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_2

    .line 95
    .line 96
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    check-cast v4, LOd/f;

    .line 101
    .line 102
    invoke-virtual {v4}, LOd/f;->a()LHd/p;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    invoke-virtual {p1}, LHd/l;->c()[B

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-eqz v3, :cond_3

    .line 115
    .line 116
    iget-object v3, p0, LNd/l;->i:LOd/c;

    .line 117
    .line 118
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    new-instance v4, LJ4/m1;

    .line 122
    .line 123
    const/4 v5, 0x1

    .line 124
    invoke-direct {v4, v3, v5}, LJ4/m1;-><init>(Ljava/lang/Object;I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v2, v4}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    check-cast v3, LKd/a;

    .line 132
    .line 133
    new-instance v4, LHd/j$a;

    .line 134
    .line 135
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    new-instance v5, Ljava/util/HashMap;

    .line 139
    .line 140
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 141
    .line 142
    .line 143
    iput-object v5, v4, LHd/j$a;->f:Ljava/util/HashMap;

    .line 144
    .line 145
    iget-object v5, p0, LNd/l;->g:LQd/a;

    .line 146
    .line 147
    invoke-interface {v5}, LQd/a;->b()J

    .line 148
    .line 149
    .line 150
    move-result-wide v5

    .line 151
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    iput-object v5, v4, LHd/j$a;->d:Ljava/lang/Long;

    .line 156
    .line 157
    iget-object v5, p0, LNd/l;->h:LQd/a;

    .line 158
    .line 159
    invoke-interface {v5}, LQd/a;->b()J

    .line 160
    .line 161
    .line 162
    move-result-wide v5

    .line 163
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    iput-object v5, v4, LHd/j$a;->e:Ljava/lang/Long;

    .line 168
    .line 169
    const-string v5, "GDT_CLIENT_METRICS"

    .line 170
    .line 171
    iput-object v5, v4, LHd/j$a;->a:Ljava/lang/String;

    .line 172
    .line 173
    new-instance v5, LHd/o;

    .line 174
    .line 175
    new-instance v6, LEd/c;

    .line 176
    .line 177
    const-string v8, "proto"

    .line 178
    .line 179
    invoke-direct {v6, v8}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    sget-object v8, LHd/r;->a:LLg/h;

    .line 186
    .line 187
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    new-instance v11, Ljava/io/ByteArrayOutputStream;

    .line 191
    .line 192
    invoke-direct {v11}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 193
    .line 194
    .line 195
    :try_start_0
    invoke-virtual {v8, v3, v11}, LLg/h;->a(Ljava/lang/Object;Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 196
    .line 197
    .line 198
    :catch_0
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-direct {v5, v6, v3}, LHd/o;-><init>(LEd/c;[B)V

    .line 203
    .line 204
    .line 205
    iput-object v5, v4, LHd/j$a;->c:LHd/o;

    .line 206
    .line 207
    invoke-virtual {v4}, LHd/j$a;->b()LHd/j;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-interface {v0, v3}, LId/m;->a(LHd/j;)LHd/j;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :cond_3
    new-instance v3, LId/a;

    .line 219
    .line 220
    iget-object v4, p1, LHd/l;->b:[B

    .line 221
    .line 222
    invoke-direct {v3, v1, v4}, LId/a;-><init>(Ljava/util/ArrayList;[B)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v0, v3}, LId/m;->b(LId/a;)LId/b;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    :goto_2
    sget-object v3, LId/g$a;->TRANSIENT_ERROR:LId/g$a;

    .line 230
    .line 231
    iget-object v4, v1, LId/b;->a:LId/g$a;

    .line 232
    .line 233
    const/4 v11, 0x1

    .line 234
    if-ne v4, v3, :cond_4

    .line 235
    .line 236
    new-instance v5, LNd/i;

    .line 237
    .line 238
    move-object v6, p0

    .line 239
    move-object v8, p1

    .line 240
    invoke-direct/range {v5 .. v10}, LNd/i;-><init>(LNd/l;Ljava/lang/Iterable;LHd/l;J)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v2, v5}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    iget-object p0, v6, LNd/l;->d:LNd/q;

    .line 247
    .line 248
    add-int/2addr p2, v11

    .line 249
    invoke-interface {p0, v8, p2, v11}, LNd/q;->a(LHd/u;IZ)V

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :cond_4
    move-object v6, p0

    .line 254
    move-object v8, p1

    .line 255
    new-instance p0, LNd/j;

    .line 256
    .line 257
    invoke-direct {p0, v6, v7}, LNd/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v2, p0}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    sget-object p0, LId/g$a;->OK:LId/g$a;

    .line 264
    .line 265
    if-ne v4, p0, :cond_6

    .line 266
    .line 267
    iget-wide p0, v1, LId/b;->b:J

    .line 268
    .line 269
    invoke-static {v9, v10, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 270
    .line 271
    .line 272
    move-result-wide p0

    .line 273
    invoke-virtual {v8}, LHd/l;->c()[B

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    if-eqz v1, :cond_5

    .line 278
    .line 279
    new-instance v1, LJ4/H0;

    .line 280
    .line 281
    invoke-direct {v1, v6}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v2, v1}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    :cond_5
    move-wide v9, p0

    .line 288
    goto :goto_4

    .line 289
    :cond_6
    sget-object p0, LId/g$a;->INVALID_PAYLOAD:LId/g$a;

    .line 290
    .line 291
    if-ne v4, p0, :cond_9

    .line 292
    .line 293
    new-instance p0, Ljava/util/HashMap;

    .line 294
    .line 295
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 296
    .line 297
    .line 298
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_8

    .line 307
    .line 308
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    check-cast v1, LOd/f;

    .line 313
    .line 314
    invoke-virtual {v1}, LOd/f;->a()LHd/p;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v1}, LHd/p;->k()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-virtual {p0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v3

    .line 326
    if-nez v3, :cond_7

    .line 327
    .line 328
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-virtual {p0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    goto :goto_3

    .line 336
    :cond_7
    invoke-virtual {p0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    check-cast v3, Ljava/lang/Integer;

    .line 341
    .line 342
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    add-int/2addr v3, v11

    .line 347
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    invoke-virtual {p0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    goto :goto_3

    .line 355
    :cond_8
    new-instance p1, LJ4/H;

    .line 356
    .line 357
    invoke-direct {p1, v6, p0}, LJ4/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    invoke-interface {v2, p1}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    :cond_9
    :goto_4
    move-object p0, v6

    .line 364
    move-object p1, v8

    .line 365
    goto/16 :goto_0

    .line 366
    .line 367
    :cond_a
    move-object v6, p0

    .line 368
    move-object v8, p1

    .line 369
    new-instance p0, LNd/k;

    .line 370
    .line 371
    invoke-direct {p0, v6, v8, v9, v10}, LNd/k;-><init>(LNd/l;LHd/l;J)V

    .line 372
    .line 373
    .line 374
    invoke-interface {v2, p0}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    return-void
.end method
