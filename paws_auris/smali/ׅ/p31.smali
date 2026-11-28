.class public final Lׅ/p31;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/h31;
.implements Lׅ/w21;
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lcom/auris/audioplayer/list/ListWidget;

.field public final B:Landroid/content/Context;

.field public C:Z

.field public D:[I

.field public E:[I

.field public F:I

.field public G:Z

.field public final H:Lcom/auris/widget/StateBus;

.field public I:Lׅ/u70;

.field public J:Z

.field public final K:Lcom/auris/widget/MsgBus;

.field public final L:Lׅ/x8;

.field public O:Lׅ/sd;

.field public final P:Ljava/lang/String;

.field public final X:Lׅ/i;

.field public a:Z

.field public b:I

.field public final c:Lׅ/oy;

.field public d:Z

.field public e:I

.field public f:Landroid/net/Uri;

.field public g:Z

.field public h:I

.field public i:Landroid/net/Uri;

.field public j:Z

.field public k:I

.field public l:I

.field public m:I

.field public n:Z

.field public o:Lׅ/С;

.field public p:Lׅ/e72;

.field public final q:[F

.field public r:Landroid/net/Uri;

.field public final s:Lׅ/d;

.field public final t:Lׅ/d;

.field public u:Z

.field public v:Z

.field public final w:Lׅ/xn0;

.field public final x:Lׅ/mg1;

.field public final y:Lׅ/xp;

.field public z:J

.field public О:Lcom/auris/widget/StateBus;

.field public Р:Lcom/auris/widget/MsgBus;

.field public final С:Lׅ/iz0;

.field public о:Lׅ/sd;

.field public final р:Lcom/auris/widget/MsgBus;

.field public final с:Lׅ/yf0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auris/audioplayer/list/ListWidget;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 7
    .line 8
    sget-boolean p2, Lׅ/i;->i:Z

    .line 9
    .line 10
    instance-of p2, p1, Landroid/app/Application;

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, p1

    .line 20
    :goto_0
    const-string v1, "__AAProvider"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lׅ/i;

    .line 27
    .line 28
    if-eqz v0, :cond_4

    .line 29
    .line 30
    iput-object v0, p0, Lׅ/p31;->X:Lׅ/i;

    .line 31
    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object p2, p1

    .line 40
    :goto_1
    const-string v0, "RestLibrary"

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Lׅ/mg1;

    .line 47
    .line 48
    if-eqz p2, :cond_3

    .line 49
    .line 50
    iput-object p2, p0, Lׅ/p31;->x:Lׅ/mg1;

    .line 51
    .line 52
    new-instance p2, Lׅ/xp;

    .line 53
    .line 54
    invoke-direct {p2, p1}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    iput-object p2, p0, Lׅ/p31;->y:Lׅ/xp;

    .line 58
    .line 59
    const p2, 0x7f0d0034

    .line 60
    .line 61
    .line 62
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iput-object p2, p0, Lׅ/p31;->K:Lcom/auris/widget/MsgBus;

    .line 67
    .line 68
    const p2, 0x7f0d0033

    .line 69
    .line 70
    .line 71
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iput-object p2, p0, Lׅ/p31;->H:Lcom/auris/widget/StateBus;

    .line 76
    .line 77
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 78
    .line 79
    iput-object v0, p0, Lׅ/p31;->Р:Lcom/auris/widget/MsgBus;

    .line 80
    .line 81
    sget-object v0, Lׅ/c40;->e0:Lׅ/xu1;

    .line 82
    .line 83
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 84
    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    const v0, 0x7f08030e

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    const v0, 0x7f0800a0

    .line 92
    .line 93
    .line 94
    :goto_2
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Lׅ/p31;->P:Ljava/lang/String;

    .line 99
    .line 100
    invoke-interface {p2}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Lׅ/p31;->р:Lcom/auris/widget/MsgBus;

    .line 105
    .line 106
    sget-object p1, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 107
    .line 108
    iput-object p1, p0, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 109
    .line 110
    new-instance p1, Lׅ/iz0;

    .line 111
    .line 112
    const/16 p2, 0x10

    .line 113
    .line 114
    const/4 v0, 0x0

    .line 115
    invoke-direct {p1, p2, v0}, Lׅ/iz0;-><init>(II)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Lׅ/p31;->С:Lׅ/iz0;

    .line 119
    .line 120
    new-instance v1, Lׅ/oy;

    .line 121
    .line 122
    const-class v2, Lׅ/sd;

    .line 123
    .line 124
    const/4 v3, 0x1

    .line 125
    const/4 v4, 0x7

    .line 126
    invoke-direct {v1, v3, v4, v2}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 127
    .line 128
    .line 129
    iput-object v1, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 130
    .line 131
    new-instance v1, Lׅ/yf0;

    .line 132
    .line 133
    const/16 v2, 0x16

    .line 134
    .line 135
    invoke-direct {v1, v2, p0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iput-object v1, p0, Lׅ/p31;->с:Lׅ/yf0;

    .line 139
    .line 140
    new-array v1, v3, [F

    .line 141
    .line 142
    iput-object v1, p0, Lׅ/p31;->q:[F

    .line 143
    .line 144
    new-instance v1, Lׅ/xn0;

    .line 145
    .line 146
    const/16 v2, 0x20

    .line 147
    .line 148
    invoke-direct {v1, v2, v0}, Lׅ/xn0;-><init>(II)V

    .line 149
    .line 150
    .line 151
    iput-object v1, p0, Lׅ/p31;->w:Lׅ/xn0;

    .line 152
    .line 153
    iput-boolean v3, p0, Lׅ/p31;->G:Z

    .line 154
    .line 155
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    new-instance v2, Lׅ/x8;

    .line 160
    .line 161
    invoke-direct {v2, p0, v1, p2}, Lׅ/x8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 162
    .line 163
    .line 164
    iput-object v2, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 165
    .line 166
    new-instance v1, Lׅ/d;

    .line 167
    .line 168
    invoke-direct {v1, v0}, Lׅ/d;-><init>(I)V

    .line 169
    .line 170
    .line 171
    iput-object v1, p0, Lׅ/p31;->s:Lׅ/d;

    .line 172
    .line 173
    new-instance v0, Lׅ/d;

    .line 174
    .line 175
    const/16 v1, 0xe

    .line 176
    .line 177
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 178
    .line 179
    .line 180
    iput-object v0, p0, Lׅ/p31;->t:Lׅ/d;

    .line 181
    .line 182
    new-instance v0, Lׅ/d;

    .line 183
    .line 184
    const/16 v1, 0x8

    .line 185
    .line 186
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 187
    .line 188
    .line 189
    const-string v1, ""

    .line 190
    .line 191
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    new-instance v0, Lׅ/d;

    .line 195
    .line 196
    const/16 v1, 0xf

    .line 197
    .line 198
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 199
    .line 200
    .line 201
    const-string v1, "files"

    .line 202
    .line 203
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    new-instance v0, Lׅ/d;

    .line 207
    .line 208
    const/16 v1, 0xc

    .line 209
    .line 210
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 211
    .line 212
    .line 213
    const-string v1, "queue"

    .line 214
    .line 215
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    new-instance v0, Lׅ/d;

    .line 219
    .line 220
    const/4 v1, 0x3

    .line 221
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 222
    .line 223
    .line 224
    const-string v1, "bookmarks"

    .line 225
    .line 226
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    new-instance v0, Lׅ/d;

    .line 230
    .line 231
    invoke-direct {v0, v3}, Lׅ/d;-><init>(I)V

    .line 232
    .line 233
    .line 234
    const-string v1, "albums"

    .line 235
    .line 236
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    const-string v0, "search"

    .line 240
    .line 241
    iget-object v1, p0, Lׅ/p31;->t:Lׅ/d;

    .line 242
    .line 243
    invoke-virtual {p1, v0, v1}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    new-instance v0, Lׅ/d;

    .line 247
    .line 248
    const/4 v1, 0x6

    .line 249
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 250
    .line 251
    .line 252
    const-string v1, "folders"

    .line 253
    .line 254
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    new-instance v0, Lׅ/d;

    .line 258
    .line 259
    const/4 v1, 0x5

    .line 260
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 261
    .line 262
    .line 263
    const-string v1, "folders_hier"

    .line 264
    .line 265
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    new-instance v0, Lׅ/d;

    .line 269
    .line 270
    const/4 v1, 0x2

    .line 271
    invoke-direct {v0, v1}, Lׅ/d;-><init>(I)V

    .line 272
    .line 273
    .line 274
    const-string v1, "artists"

    .line 275
    .line 276
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    new-instance v0, Lׅ/d;

    .line 280
    .line 281
    invoke-direct {v0, v4}, Lׅ/d;-><init>(I)V

    .line 282
    .line 283
    .line 284
    const-string v1, "genres"

    .line 285
    .line 286
    invoke-virtual {p1, v1, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    new-instance v0, Lׅ/d;

    .line 290
    .line 291
    invoke-direct {v0, p2}, Lׅ/d;-><init>(I)V

    .line 292
    .line 293
    .line 294
    const-string p2, "years"

    .line 295
    .line 296
    invoke-virtual {p1, p2, v0}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    new-instance p2, Lׅ/d;

    .line 300
    .line 301
    const/4 v0, 0x4

    .line 302
    invoke-direct {p2, v0}, Lׅ/d;-><init>(I)V

    .line 303
    .line 304
    .line 305
    const-string v0, "composers"

    .line 306
    .line 307
    invoke-virtual {p1, v0, p2}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    new-instance p2, Lׅ/d;

    .line 311
    .line 312
    const/16 v0, 0xb

    .line 313
    .line 314
    invoke-direct {p2, v0}, Lׅ/d;-><init>(I)V

    .line 315
    .line 316
    .line 317
    const-string v0, "playlists"

    .line 318
    .line 319
    invoke-virtual {p1, v0, p2}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    new-instance p2, Lׅ/d;

    .line 323
    .line 324
    const/16 v0, 0xd

    .line 325
    .line 326
    invoke-direct {p2, v0}, Lׅ/d;-><init>(I)V

    .line 327
    .line 328
    .line 329
    const-string v0, "rated_files"

    .line 330
    .line 331
    invoke-virtual {p1, v0, p2}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    new-instance p2, Lׅ/d;

    .line 335
    .line 336
    const/16 v0, 0xa

    .line 337
    .line 338
    invoke-direct {p2, v0}, Lׅ/d;-><init>(I)V

    .line 339
    .line 340
    .line 341
    const-string v0, "played_files"

    .line 342
    .line 343
    invoke-virtual {p1, v0, p2}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    new-instance p2, Lׅ/d;

    .line 347
    .line 348
    const/16 v0, 0x9

    .line 349
    .line 350
    invoke-direct {p2, v0}, Lׅ/d;-><init>(I)V

    .line 351
    .line 352
    .line 353
    const-string v0, "lyrics"

    .line 354
    .line 355
    invoke-virtual {p1, v0, p2}, Lׅ/iz0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    return-void

    .line 359
    :cond_3
    new-instance p1, Ljava/lang/AssertionError;

    .line 360
    .line 361
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 362
    .line 363
    .line 364
    throw p1

    .line 365
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 366
    .line 367
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 368
    .line 369
    .line 370
    throw p1
.end method

.method public static A(Lׅ/С;Lׅ/sd;Z[I)Z
    .locals 10

    .line 1
    invoke-virtual {p0, p1}, Lׅ/С;->y0(Lׅ/sd;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, -0x1

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 11
    .line 12
    check-cast v0, Lׅ/P;

    .line 13
    .line 14
    iget v7, v0, Lׅ/P;->q:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/С;->x()J

    .line 17
    .line 18
    .line 19
    move-result-wide v5

    .line 20
    const/4 v9, 0x0

    .line 21
    move-object v8, p0

    .line 22
    move-object v4, p1

    .line 23
    invoke-virtual/range {v4 .. v9}, Lׅ/sd;->n0(JILׅ/sd;Z)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eq p0, v3, :cond_2

    .line 28
    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    move p1, v7

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move p1, p0

    .line 34
    :goto_0
    aput p1, p3, v2

    .line 35
    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    move v7, p0

    .line 39
    :cond_1
    aput v7, p3, v1

    .line 40
    .line 41
    return v1

    .line 42
    :cond_2
    aput v3, p3, v2

    .line 43
    .line 44
    aput v3, p3, v1

    .line 45
    .line 46
    return v2
.end method

.method public static В(Lׅ/sd;Lׅ/sd;[I)Z
    .locals 14

    .line 1
    move-object/from16 v6, p2

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/sd;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v7, 0x1

    .line 8
    const/4 v8, 0x0

    .line 9
    const/4 v9, -0x1

    .line 10
    if-eqz v1, :cond_d

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/sd;->Q()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    instance-of v1, p0, Lׅ/С;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    move-object v1, p0

    .line 25
    check-cast v1, Lׅ/С;

    .line 26
    .line 27
    invoke-static {v1, p1, v7, v6}, Lׅ/p31;->A(Lׅ/С;Lׅ/sd;Z[I)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0

    .line 32
    :cond_1
    instance-of v1, p1, Lׅ/С;

    .line 33
    .line 34
    const-string v2, "pos"

    .line 35
    .line 36
    const-wide/16 v10, 0x0

    .line 37
    .line 38
    if-eqz v1, :cond_5

    .line 39
    .line 40
    move-object v1, p1

    .line 41
    check-cast v1, Lׅ/С;

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Lׅ/С;->y0(Lׅ/sd;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    invoke-virtual {v1}, Lׅ/С;->x()J

    .line 50
    .line 51
    .line 52
    move-result-wide v12

    .line 53
    iget-object v3, v1, Lׅ/sd;->р:Lׅ/rj0;

    .line 54
    .line 55
    check-cast v3, Lׅ/P;

    .line 56
    .line 57
    iget v3, v3, Lׅ/P;->q:I

    .line 58
    .line 59
    aput v3, v6, v7

    .line 60
    .line 61
    cmp-long v3, v12, v10

    .line 62
    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    iget-object v1, v1, Lׅ/sd;->H:Lׅ/tj1;

    .line 66
    .line 67
    iget-object v1, v1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 68
    .line 69
    invoke-static {v1, v2}, Lׅ/n12;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-ne v1, v9, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0}, Lׅ/sd;->D()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    :cond_2
    move v3, v1

    .line 80
    const/4 v5, 0x1

    .line 81
    move-object v0, p0

    .line 82
    move-object v4, p1

    .line 83
    move-wide v1, v12

    .line 84
    invoke-virtual/range {v0 .. v5}, Lׅ/sd;->n0(JILׅ/sd;Z)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    aput v0, v6, v8

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    const/4 v0, -0x1

    .line 92
    :goto_0
    if-eq v0, v9, :cond_4

    .line 93
    .line 94
    goto/16 :goto_1

    .line 95
    .line 96
    :cond_4
    aput v9, v6, v8

    .line 97
    .line 98
    aput v9, v6, v7

    .line 99
    .line 100
    return v8

    .line 101
    :cond_5
    instance-of v1, p0, Lׅ/fp0;

    .line 102
    .line 103
    if-eqz v1, :cond_6

    .line 104
    .line 105
    instance-of v1, p1, Lׅ/af;

    .line 106
    .line 107
    if-eqz v1, :cond_6

    .line 108
    .line 109
    move-object v0, p1

    .line 110
    check-cast v0, Lׅ/af;

    .line 111
    .line 112
    move-object v1, p0

    .line 113
    check-cast v1, Lׅ/fp0;

    .line 114
    .line 115
    invoke-virtual {v1}, Lׅ/fp0;->U0()J

    .line 116
    .line 117
    .line 118
    move-result-wide v1

    .line 119
    const/4 v3, -0x1

    .line 120
    const/4 v5, 0x1

    .line 121
    move-object v4, p0

    .line 122
    invoke-virtual/range {v0 .. v5}, Lׅ/yc;->n0(JILׅ/sd;Z)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eq v0, v9, :cond_c

    .line 127
    .line 128
    aput v0, v6, v7

    .line 129
    .line 130
    return v7

    .line 131
    :cond_6
    instance-of v1, p0, Lׅ/bk0;

    .line 132
    .line 133
    if-eqz v1, :cond_7

    .line 134
    .line 135
    iget-object v1, p1, Lׅ/sd;->H:Lׅ/tj1;

    .line 136
    .line 137
    iget-object v1, v1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 138
    .line 139
    invoke-static {v1, v2}, Lׅ/n12;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    move-object v0, p0

    .line 144
    check-cast v0, Lׅ/bk0;

    .line 145
    .line 146
    invoke-virtual {p1}, Lׅ/sd;->a()Lׅ/ci1;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-interface {v1}, Lׅ/ci1;->k()I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    int-to-long v1, v1

    .line 155
    const/4 v5, 0x1

    .line 156
    move-object v4, p1

    .line 157
    invoke-virtual/range {v0 .. v5}, Lׅ/yc;->n0(JILׅ/sd;Z)I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    aput v0, v6, v8

    .line 162
    .line 163
    if-eq v0, v9, :cond_c

    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :cond_7
    instance-of v1, p1, Lׅ/bk0;

    .line 168
    .line 169
    if-eqz v1, :cond_9

    .line 170
    .line 171
    aput v9, v6, v8

    .line 172
    .line 173
    move-object v0, p1

    .line 174
    check-cast v0, Lׅ/bk0;

    .line 175
    .line 176
    iget-object v1, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 177
    .line 178
    iget-object v1, v1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 179
    .line 180
    invoke-virtual {v1}, Landroid/net/Uri;->getEncodedFragment()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    if-nez v1, :cond_8

    .line 185
    .line 186
    const-string v1, ""

    .line 187
    .line 188
    :cond_8
    invoke-static {v1}, Lcom/auris/utils/ParseUtils;->х(Ljava/lang/String;)J

    .line 189
    .line 190
    .line 191
    move-result-wide v12

    .line 192
    cmp-long v1, v12, v10

    .line 193
    .line 194
    if-eqz v1, :cond_9

    .line 195
    .line 196
    const/4 v3, -0x1

    .line 197
    const/4 v5, 0x1

    .line 198
    move-object v4, p0

    .line 199
    move-wide v1, v12

    .line 200
    invoke-virtual/range {v0 .. v5}, Lׅ/yc;->n0(JILׅ/sd;Z)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    aput v0, v6, v7

    .line 205
    .line 206
    if-eq v0, v9, :cond_c

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_9
    invoke-virtual/range {p0 .. p1}, Lׅ/sd;->K(Lׅ/sd;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_a

    .line 214
    .line 215
    invoke-virtual {p1}, Lׅ/sd;->l()J

    .line 216
    .line 217
    .line 218
    move-result-wide v0

    .line 219
    cmp-long v3, v0, v10

    .line 220
    .line 221
    if-eqz v3, :cond_c

    .line 222
    .line 223
    iget-object v3, p1, Lׅ/sd;->H:Lׅ/tj1;

    .line 224
    .line 225
    iget-object v3, v3, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 226
    .line 227
    invoke-static {v3, v2}, Lׅ/n12;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    const/4 v5, 0x1

    .line 232
    move-object v4, p1

    .line 233
    move-wide v1, v0

    .line 234
    move-object v0, p0

    .line 235
    invoke-virtual/range {v0 .. v5}, Lׅ/sd;->n0(JILׅ/sd;Z)I

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    aput v0, v6, v8

    .line 240
    .line 241
    aput v8, v6, v7

    .line 242
    .line 243
    if-eq v0, v9, :cond_c

    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_a
    invoke-virtual {p1, p0}, Lׅ/sd;->K(Lׅ/sd;)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-eqz v1, :cond_b

    .line 251
    .line 252
    invoke-virtual {p0}, Lׅ/sd;->l()J

    .line 253
    .line 254
    .line 255
    move-result-wide v12

    .line 256
    cmp-long v1, v12, v10

    .line 257
    .line 258
    if-eqz v1, :cond_c

    .line 259
    .line 260
    iget-object v1, p1, Lׅ/sd;->H:Lׅ/tj1;

    .line 261
    .line 262
    iget-object v1, v1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 263
    .line 264
    invoke-static {v1, v2}, Lׅ/n12;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    const/4 v5, 0x0

    .line 269
    move-object v4, p0

    .line 270
    move-object v0, p1

    .line 271
    move-wide v1, v12

    .line 272
    invoke-virtual/range {v0 .. v5}, Lׅ/sd;->n0(JILׅ/sd;Z)I

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    aput v0, v6, v7

    .line 277
    .line 278
    aput v9, v6, v8

    .line 279
    .line 280
    if-eq v0, v9, :cond_c

    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_b
    instance-of v0, p0, Lׅ/vo1;

    .line 284
    .line 285
    if-eqz v0, :cond_c

    .line 286
    .line 287
    :goto_1
    return v7

    .line 288
    :cond_c
    return v8

    .line 289
    :cond_d
    :goto_2
    aput v9, v6, v8

    .line 290
    .line 291
    aput v9, v6, v7

    .line 292
    .line 293
    return v8
.end method


# virtual methods
.method public final B(Lׅ/d;Lׅ/tj1;ZILׅ/z22;IIZ)Lׅ/sd;
    .locals 13

    .line 1
    move/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v7, p5

    .line 4
    .line 5
    move/from16 v8, p6

    .line 6
    .line 7
    move/from16 v9, p7

    .line 8
    .line 9
    move/from16 v10, p8

    .line 10
    .line 11
    const/4 v3, -0x1

    .line 12
    const/4 v11, 0x0

    .line 13
    const/4 v12, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v4, p0, Lׅ/p31;->o:Lׅ/С;

    .line 17
    .line 18
    if-eqz v4, :cond_3

    .line 19
    .line 20
    if-eq v0, v12, :cond_3

    .line 21
    .line 22
    const/4 v5, 0x3

    .line 23
    if-eq v0, v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {v4, p2}, Lׅ/sd;->q0(Lׅ/tj1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4}, Lׅ/sd;->l0()V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move-object v4, v11

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v0, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 35
    .line 36
    iget-object v4, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v4, [Lׅ/sd;

    .line 39
    .line 40
    iget v0, v0, Lׅ/oy;->A:I

    .line 41
    .line 42
    sub-int/2addr v0, v12

    .line 43
    :goto_0
    if-ge v3, v0, :cond_0

    .line 44
    .line 45
    aget-object v5, v4, v0

    .line 46
    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    instance-of v6, v5, Lׅ/С;

    .line 50
    .line 51
    if-nez v6, :cond_2

    .line 52
    .line 53
    invoke-virtual {v5, p2}, Lׅ/sd;->T(Lׅ/tj1;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    invoke-virtual {v5, p2}, Lׅ/sd;->q0(Lׅ/tj1;)V

    .line 60
    .line 61
    .line 62
    move-object v4, v5

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    add-int/lit8 v0, v0, -0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    :goto_1
    if-eqz v4, :cond_9

    .line 68
    .line 69
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 70
    .line 71
    if-ne v4, v0, :cond_7

    .line 72
    .line 73
    if-eqz v7, :cond_6

    .line 74
    .line 75
    iget-object v2, p0, Lׅ/p31;->o:Lׅ/С;

    .line 76
    .line 77
    if-ne v0, v2, :cond_4

    .line 78
    .line 79
    invoke-virtual {v4, v7, v10}, Lׅ/sd;->t0(Lׅ/z22;Z)V

    .line 80
    .line 81
    .line 82
    return-object v4

    .line 83
    :cond_4
    if-eqz p3, :cond_6

    .line 84
    .line 85
    if-eq v8, v3, :cond_5

    .line 86
    .line 87
    iget-object v0, v4, Lׅ/sd;->B:Lׅ/h31;

    .line 88
    .line 89
    invoke-interface {v0}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0, v8}, Lcom/auris/widget/list/PowerList;->Z(I)V

    .line 94
    .line 95
    .line 96
    :cond_5
    invoke-virtual {p0, v4, v10}, Lׅ/p31;->f(Lׅ/sd;Z)V

    .line 97
    .line 98
    .line 99
    :cond_6
    return-object v4

    .line 100
    :cond_7
    instance-of v0, v4, Lׅ/fp0;

    .line 101
    .line 102
    if-eqz v0, :cond_8

    .line 103
    .line 104
    move-object v0, v4

    .line 105
    check-cast v0, Lׅ/fp0;

    .line 106
    .line 107
    check-cast v0, Lׅ/sd;

    .line 108
    .line 109
    iput-object v7, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 110
    .line 111
    :cond_8
    invoke-virtual {v4, v9}, Lׅ/sd;->I(I)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_4

    .line 115
    .line 116
    :cond_9
    iget v0, p1, Lׅ/d;->В:I

    .line 117
    .line 118
    packed-switch v0, :pswitch_data_0

    .line 119
    .line 120
    .line 121
    new-instance v0, Lׅ/ub2;

    .line 122
    .line 123
    const/4 v4, 0x1

    .line 124
    const/4 v5, 0x1

    .line 125
    move-object v3, p0

    .line 126
    move-object v1, p0

    .line 127
    move-object v2, p2

    .line 128
    invoke-direct/range {v0 .. v5}, Lׅ/kc;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;II)V

    .line 129
    .line 130
    .line 131
    :goto_2
    move-object v4, v0

    .line 132
    goto/16 :goto_3

    .line 133
    .line 134
    :pswitch_0
    iget-object v0, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 135
    .line 136
    invoke-interface {v0}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 141
    .line 142
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    check-cast v3, Lׅ/bh1;

    .line 146
    .line 147
    invoke-interface {v0}, Lׅ/lf1;->d()Lׅ/mg1;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-interface {v3, v4}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-eqz v4, :cond_a

    .line 156
    .line 157
    new-instance v0, Lׅ/f32;

    .line 158
    .line 159
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 160
    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_a
    instance-of v0, v0, Lׅ/wg1;

    .line 164
    .line 165
    if-eqz v0, :cond_b

    .line 166
    .line 167
    new-instance v0, Lׅ/e32;

    .line 168
    .line 169
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_b
    new-instance v0, Lׅ/c32;

    .line 174
    .line 175
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :pswitch_1
    new-instance v0, Lׅ/vo1;

    .line 180
    .line 181
    invoke-direct {v0, p0, p2, p0}, Lׅ/pd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :pswitch_2
    new-instance v0, Lׅ/bb1;

    .line 186
    .line 187
    iget-object v3, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 188
    .line 189
    invoke-interface {v3}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 194
    .line 195
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    check-cast v3, Lׅ/bh1;

    .line 199
    .line 200
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 201
    .line 202
    .line 203
    goto :goto_2

    .line 204
    :pswitch_3
    new-instance v0, Lׅ/ja1;

    .line 205
    .line 206
    iget-object v3, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 207
    .line 208
    invoke-interface {v3}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 213
    .line 214
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    check-cast v3, Lׅ/bh1;

    .line 218
    .line 219
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 220
    .line 221
    .line 222
    goto :goto_2

    .line 223
    :pswitch_4
    new-instance v0, Lׅ/d61;

    .line 224
    .line 225
    const/4 v4, 0x1

    .line 226
    const/4 v5, 0x1

    .line 227
    move-object v3, p0

    .line 228
    move-object v1, p0

    .line 229
    move-object v2, p2

    .line 230
    invoke-direct/range {v0 .. v5}, Lׅ/kc;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;II)V

    .line 231
    .line 232
    .line 233
    goto :goto_2

    .line 234
    :pswitch_5
    iget-object v0, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 235
    .line 236
    invoke-interface {v0}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 241
    .line 242
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    check-cast v3, Lׅ/bh1;

    .line 246
    .line 247
    instance-of v4, v0, Lׅ/oi1;

    .line 248
    .line 249
    if-eqz v4, :cond_c

    .line 250
    .line 251
    new-instance v0, Lׅ/tv0;

    .line 252
    .line 253
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_c
    instance-of v0, v0, Lׅ/zi1;

    .line 258
    .line 259
    if-eqz v0, :cond_d

    .line 260
    .line 261
    new-instance v0, Lׅ/xb1;

    .line 262
    .line 263
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_2

    .line 267
    .line 268
    :cond_d
    const/4 v0, 0x0

    .line 269
    goto/16 :goto_2

    .line 270
    .line 271
    :pswitch_6
    new-instance v0, Lׅ/fp0;

    .line 272
    .line 273
    invoke-direct {v0, p0, p2, p0}, Lׅ/fp0;-><init>(Lׅ/p31;Lׅ/tj1;Lׅ/p31;)V

    .line 274
    .line 275
    .line 276
    goto/16 :goto_2

    .line 277
    .line 278
    :pswitch_7
    new-instance v0, Lׅ/bk0;

    .line 279
    .line 280
    invoke-direct {v0, p0, p2, p0}, Lׅ/pd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_2

    .line 284
    .line 285
    :pswitch_8
    new-instance v0, Lׅ/o9;

    .line 286
    .line 287
    const/4 v5, 0x1

    .line 288
    const/4 v6, 0x2

    .line 289
    const/4 v4, 0x1

    .line 290
    move-object v3, p0

    .line 291
    move-object v1, p0

    .line 292
    move-object v2, p2

    .line 293
    invoke-direct/range {v0 .. v6}, Lׅ/o9;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;III)V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_2

    .line 297
    .line 298
    :pswitch_9
    new-instance v0, Lׅ/k60;

    .line 299
    .line 300
    invoke-direct {v0, p0, p2, p0}, Lׅ/pd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 301
    .line 302
    .line 303
    goto/16 :goto_2

    .line 304
    .line 305
    :pswitch_a
    new-instance v0, Lׅ/h60;

    .line 306
    .line 307
    invoke-direct {v0, p0, p2, p0}, Lׅ/pd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_2

    .line 311
    .line 312
    :pswitch_b
    new-instance v0, Lׅ/o9;

    .line 313
    .line 314
    const/4 v5, 0x2

    .line 315
    const/4 v6, 0x1

    .line 316
    const/4 v4, 0x2

    .line 317
    move-object v3, p0

    .line 318
    move-object v1, p0

    .line 319
    move-object v2, p2

    .line 320
    invoke-direct/range {v0 .. v6}, Lׅ/o9;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;III)V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_2

    .line 324
    .line 325
    :pswitch_c
    new-instance v0, Lׅ/gh;

    .line 326
    .line 327
    iget-object v3, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 328
    .line 329
    invoke-interface {v3}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 334
    .line 335
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    check-cast v3, Lׅ/bh1;

    .line 339
    .line 340
    invoke-direct {v0, p0, p2, p0, v3}, Lׅ/g32;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;Lׅ/bh1;)V

    .line 341
    .line 342
    .line 343
    goto/16 :goto_2

    .line 344
    .line 345
    :pswitch_d
    new-instance v0, Lׅ/o9;

    .line 346
    .line 347
    const/4 v5, 0x2

    .line 348
    const/4 v6, 0x0

    .line 349
    const/4 v4, 0x2

    .line 350
    move-object v3, p0

    .line 351
    move-object v1, p0

    .line 352
    move-object v2, p2

    .line 353
    invoke-direct/range {v0 .. v6}, Lׅ/o9;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;III)V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_2

    .line 357
    .line 358
    :pswitch_e
    iget-object v0, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 359
    .line 360
    instance-of v0, v0, Lׅ/th1;

    .line 361
    .line 362
    if-eqz v0, :cond_e

    .line 363
    .line 364
    new-instance v0, Lׅ/t3;

    .line 365
    .line 366
    invoke-direct {v0, p0, p2, p0}, Lׅ/pd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 367
    .line 368
    .line 369
    goto/16 :goto_2

    .line 370
    .line 371
    :cond_e
    new-instance v0, Lׅ/u3;

    .line 372
    .line 373
    invoke-direct {v0, p0, p2, p0}, Lׅ/pd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 374
    .line 375
    .line 376
    goto/16 :goto_2

    .line 377
    .line 378
    :pswitch_f
    iget-object v0, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 379
    .line 380
    instance-of v0, v0, Lׅ/tf1;

    .line 381
    .line 382
    if-eqz v0, :cond_d

    .line 383
    .line 384
    new-instance v0, Lׅ/С;

    .line 385
    .line 386
    invoke-direct {v0, p0, p2, p0}, Lׅ/sd;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V

    .line 387
    .line 388
    .line 389
    goto/16 :goto_2

    .line 390
    .line 391
    :goto_3
    if-nez v4, :cond_f

    .line 392
    .line 393
    return-object v11

    .line 394
    :cond_f
    instance-of v0, v4, Lׅ/fp0;

    .line 395
    .line 396
    if-eqz v0, :cond_10

    .line 397
    .line 398
    move-object v0, v4

    .line 399
    check-cast v0, Lׅ/fp0;

    .line 400
    .line 401
    check-cast v0, Lׅ/sd;

    .line 402
    .line 403
    iput-object v7, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 404
    .line 405
    :cond_10
    move-object v0, v4

    .line 406
    check-cast v0, Lׅ/sd;

    .line 407
    .line 408
    invoke-virtual {v0, v9}, Lׅ/sd;->I(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {p0, v4}, Lׅ/p31;->p(Lׅ/sd;)V

    .line 412
    .line 413
    .line 414
    :goto_4
    iput v8, p0, Lׅ/p31;->F:I

    .line 415
    .line 416
    iput-boolean v10, p0, Lׅ/p31;->C:Z

    .line 417
    .line 418
    if-eqz v7, :cond_11

    .line 419
    .line 420
    invoke-virtual {v4, v7, v12}, Lׅ/sd;->t0(Lׅ/z22;Z)V

    .line 421
    .line 422
    .line 423
    :cond_11
    if-eqz p3, :cond_12

    .line 424
    .line 425
    invoke-virtual {p0, v4}, Lׅ/p31;->g(Lׅ/sd;)V

    .line 426
    .line 427
    .line 428
    :cond_12
    invoke-virtual {v4}, Lׅ/sd;->Q()Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_13

    .line 433
    .line 434
    invoke-virtual {p0, v4}, Lׅ/p31;->Z(Lׅ/sd;)V

    .line 435
    .line 436
    .line 437
    :cond_13
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 438
    .line 439
    iget-object v0, v0, Lׅ/om0;->D:Lׅ/ol0;

    .line 440
    .line 441
    if-eqz v0, :cond_14

    .line 442
    .line 443
    invoke-virtual {v0, v12}, Lׅ/ol0;->X(Z)V

    .line 444
    .line 445
    .line 446
    :cond_14
    return-object v4

    .line 447
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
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
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final B0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->P:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final C(ZZZ)Lׅ/sd;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lׅ/p31;->e:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-object v3, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v3, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 19
    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    if-nez p3, :cond_1

    .line 23
    .line 24
    iget-object p3, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 25
    .line 26
    iget-boolean p3, p3, Lcom/auris/widget/list/PowerList;->x:Z

    .line 27
    .line 28
    if-nez p3, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p3, p0, Lׅ/p31;->H:Lcom/auris/widget/StateBus;

    .line 32
    .line 33
    const v1, 0x7f0d00a2

    .line 34
    .line 35
    .line 36
    invoke-interface {p3, v1}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    check-cast p3, Lׅ/z22;

    .line 41
    .line 42
    invoke-virtual {p0, p1, p3, v0, p2}, Lׅ/p31;->С(ZLׅ/z22;ZZ)Lׅ/sd;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_2
    :goto_0
    if-eqz p1, :cond_3

    .line 48
    .line 49
    iput v1, p0, Lׅ/p31;->e:I

    .line 50
    .line 51
    iput-boolean p2, p0, Lׅ/p31;->g:Z

    .line 52
    .line 53
    const/4 p1, -0x1

    .line 54
    iput p1, p0, Lׅ/p31;->h:I

    .line 55
    .line 56
    :cond_3
    :goto_1
    return-object v2
.end method

.method public final F0(Z)[I
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/p31;->E:[I

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lׅ/c40;->c:Lׅ/av1;

    .line 8
    .line 9
    iget p1, p1, Lׅ/qg0;->А:I

    .line 10
    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-virtual {p0, p1}, Lׅ/p31;->о(I)[I

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lׅ/p31;->E:[I

    .line 19
    .line 20
    :cond_0
    return-object p1

    .line 21
    :cond_1
    iget-object p1, p0, Lׅ/p31;->D:[I

    .line 22
    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    sget-object p1, Lׅ/c40;->c:Lׅ/av1;

    .line 26
    .line 27
    iget p1, p1, Lׅ/qg0;->А:I

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lׅ/p31;->о(I)[I

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lׅ/p31;->D:[I

    .line 34
    .line 35
    iput-object p1, p0, Lׅ/p31;->E:[I

    .line 36
    .line 37
    :cond_2
    return-object p1
.end method

.method public final H(IZZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/p31;->H:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00a2

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move-object v2, v0

    .line 11
    check-cast v2, Lׅ/z22;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move v4, p1

    .line 16
    move v3, p2

    .line 17
    move v6, p3

    .line 18
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->Н(Lׅ/z22;ZIZZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final K(Lׅ/x61;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 9
    .line 10
    iget v3, v2, Lcom/auris/widget/list/PowerList;->A:I

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v3, v4, :cond_2

    .line 14
    .line 15
    instance-of v0, v1, Lׅ/i5;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast v1, Lׅ/i5;

    .line 20
    .line 21
    invoke-interface {v1}, Lׅ/i5;->w0()V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, v2, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, p1, v1, v4, v1}, Lׅ/jp1;->A(Lׅ/x61;ZZZ)Z

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    iget p1, p1, Lׅ/x61;->В:I

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lׅ/sd;->f(I)Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 38
    .line 39
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    instance-of p1, v1, Lׅ/i5;

    .line 46
    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    check-cast v1, Lׅ/i5;

    .line 50
    .line 51
    invoke-interface {v1}, Lׅ/i5;->w0()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    if-nez v3, :cond_5

    .line 56
    .line 57
    :cond_4
    :goto_0
    return-void

    .line 58
    :cond_5
    const/4 v6, -0x1

    .line 59
    const/4 v7, 0x1

    .line 60
    const/4 v4, 0x1

    .line 61
    const/4 v5, 0x0

    .line 62
    move-object v2, p0

    .line 63
    invoke-virtual/range {v2 .. v7}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/p31;->I:Lׅ/u70;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/p31;->I:Lׅ/u70;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final P(IZ)V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/sd;->Q()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v1, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 13
    .line 14
    iget-boolean v2, v1, Lcom/auris/widget/list/PowerList;->x:Z

    .line 15
    .line 16
    iget-object v3, v1, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 17
    .line 18
    const/4 v12, 0x1

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    iget-boolean v2, v3, Lׅ/x32;->х:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0}, Lׅ/sd;->E()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v2}, Lׅ/sd;->w0(I)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_5

    .line 35
    .line 36
    if-nez p2, :cond_2

    .line 37
    .line 38
    iget p2, v0, Lׅ/sd;->O:I

    .line 39
    .line 40
    if-ne v2, p2, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-virtual {p0, v0, p1}, Lׅ/p31;->О(Lׅ/sd;I)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    iput p1, p0, Lׅ/p31;->k:I

    .line 48
    .line 49
    iput p1, p0, Lׅ/p31;->l:I

    .line 50
    .line 51
    new-instance v5, Lcom/auris/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;

    .line 52
    .line 53
    invoke-direct {v5, v2}, Lcom/auris/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;-><init>(I)V

    .line 54
    .line 55
    .line 56
    const/4 v11, 0x0

    .line 57
    const-class v4, Lcom/auris/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, -0x1

    .line 61
    const/4 v8, -0x1

    .line 62
    const/4 v9, 0x0

    .line 63
    const/4 v10, 0x1

    .line 64
    invoke-virtual/range {v3 .. v11}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_5

    .line 69
    .line 70
    iget-object p2, v1, Lׅ/om0;->T:Lׅ/hl0;

    .line 71
    .line 72
    iget p2, p2, Lׅ/hl0;->W:F

    .line 73
    .line 74
    invoke-virtual {v3, v12, v12, p1, p2}, Lׅ/x32;->A(ZZZF)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    :goto_0
    if-eqz p2, :cond_4

    .line 79
    .line 80
    const/4 v12, 0x2

    .line 81
    :cond_4
    iput v12, p0, Lׅ/p31;->k:I

    .line 82
    .line 83
    iput p1, p0, Lׅ/p31;->l:I

    .line 84
    .line 85
    :cond_5
    :goto_1
    return-void
.end method

.method public final U0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/o2;->В(Landroid/content/Context;)Lׅ/o2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x80

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    iget p1, v0, Lׅ/o2;->A:I

    .line 15
    .line 16
    add-int/2addr p1, v2

    .line 17
    iput p1, v0, Lׅ/o2;->A:I

    .line 18
    .line 19
    if-ne p1, v2, :cond_3

    .line 20
    .line 21
    iget-object p1, v0, Lׅ/o2;->В:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v1}, Landroid/view/Window;->addFlags(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget p1, v0, Lׅ/o2;->A:I

    .line 34
    .line 35
    if-ne p1, v2, :cond_1

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput p1, v0, Lׅ/o2;->A:I

    .line 39
    .line 40
    iget-object p1, v0, Lׅ/o2;->В:Landroid/app/Activity;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, v1}, Landroid/view/Window;->clearFlags(I)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    if-gtz p1, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sub-int/2addr p1, v2

    .line 54
    iput p1, v0, Lׅ/o2;->A:I

    .line 55
    .line 56
    :cond_3
    :goto_0
    return-void
.end method

.method public final X(Z)Z
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 2
    .line 3
    const/4 v6, 0x1

    .line 4
    if-nez v0, :cond_e

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 7
    .line 8
    iget-boolean v1, v1, Lcom/auris/widget/list/PowerList;->x:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_2

    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 15
    .line 16
    sget-object v2, Lׅ/c40;->о:Lׅ/xu1;

    .line 17
    .line 18
    iget-boolean v3, v2, Lׅ/ih;->А:Z

    .line 19
    .line 20
    if-eqz v3, :cond_4

    .line 21
    .line 22
    instance-of v3, v1, Lׅ/С;

    .line 23
    .line 24
    if-eqz v3, :cond_4

    .line 25
    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    check-cast v1, Lׅ/С;

    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/С;->D()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 35
    .line 36
    instance-of v1, v0, Lׅ/С;

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    check-cast v0, Lׅ/С;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lׅ/С;->f(I)Landroid/net/Uri;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 47
    .line 48
    if-ne v8, p1, :cond_1

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_1
    if-nez v8, :cond_2

    .line 53
    .line 54
    goto/16 :goto_2

    .line 55
    .line 56
    :cond_2
    const/4 v11, -0x1

    .line 57
    const/4 v12, 0x1

    .line 58
    const/4 v9, 0x1

    .line 59
    const/4 v10, 0x0

    .line 60
    move-object v7, p0

    .line 61
    invoke-virtual/range {v7 .. v12}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 62
    .line 63
    .line 64
    return v6

    .line 65
    :cond_3
    move-object v7, p0

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    move-object v7, p0

    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_5
    if-nez v1, :cond_6

    .line 72
    .line 73
    :goto_0
    const/4 v0, 0x0

    .line 74
    goto :goto_1

    .line 75
    :cond_6
    invoke-virtual {v1}, Lׅ/sd;->m()Landroid/net/Uri;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    :goto_1
    const/4 v8, 0x0

    .line 80
    if-nez v0, :cond_b

    .line 81
    .line 82
    instance-of v0, v1, Lׅ/fp0;

    .line 83
    .line 84
    if-eqz v0, :cond_8

    .line 85
    .line 86
    if-eqz p1, :cond_7

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_7
    invoke-virtual {p0, v6, v6, v8}, Lׅ/p31;->C(ZZZ)Lׅ/sd;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_8

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_8
    iget-boolean v0, v2, Lׅ/ih;->А:Z

    .line 97
    .line 98
    if-eqz v0, :cond_9

    .line 99
    .line 100
    instance-of v0, v1, Lׅ/bk0;

    .line 101
    .line 102
    if-nez v0, :cond_d

    .line 103
    .line 104
    if-nez p1, :cond_e

    .line 105
    .line 106
    iget-object p1, v7, Lׅ/p31;->x:Lׅ/mg1;

    .line 107
    .line 108
    iget-object v2, p1, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    const/4 v5, -0x1

    .line 112
    const/4 v3, 0x1

    .line 113
    move-object v1, v7

    .line 114
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 115
    .line 116
    .line 117
    return v6

    .line 118
    :cond_9
    instance-of v0, v1, Lׅ/С;

    .line 119
    .line 120
    if-nez v0, :cond_d

    .line 121
    .line 122
    if-eqz p1, :cond_a

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_a
    invoke-virtual {p0, v6, v6, v8}, Lׅ/p31;->C(ZZZ)Lׅ/sd;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_d

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_b
    if-eqz p1, :cond_c

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_c
    const/4 v4, -0x1

    .line 136
    const/4 v5, 0x1

    .line 137
    const/4 v2, 0x1

    .line 138
    const/4 v3, 0x0

    .line 139
    move-object v1, v0

    .line 140
    move-object v0, v7

    .line 141
    invoke-virtual/range {v0 .. v5}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_d

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_d
    return v8

    .line 149
    :cond_e
    :goto_2
    return v6
.end method

.method public final Z(Lׅ/sd;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/p31;->w:Lׅ/xn0;

    .line 8
    .line 9
    iget v4, v3, Lׅ/xn0;->B:I

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-lez v4, :cond_2

    .line 13
    .line 14
    iget-object v4, v1, Lׅ/p31;->c:Lׅ/oy;

    .line 15
    .line 16
    iget v6, v4, Lׅ/oy;->A:I

    .line 17
    .line 18
    iget-object v4, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, [Lׅ/sd;

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    :goto_0
    if-ge v7, v6, :cond_1

    .line 24
    .line 25
    aget-object v8, v4, v7

    .line 26
    .line 27
    if-eqz v8, :cond_0

    .line 28
    .line 29
    invoke-virtual {v8}, Lׅ/sd;->Q()Z

    .line 30
    .line 31
    .line 32
    move-result v9

    .line 33
    if-eqz v9, :cond_0

    .line 34
    .line 35
    iget-wide v8, v8, Lׅ/sd;->o:J

    .line 36
    .line 37
    iget-wide v10, v1, Lׅ/p31;->z:J

    .line 38
    .line 39
    cmp-long v12, v8, v10

    .line 40
    .line 41
    if-gez v12, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v3}, Lׅ/xn0;->clear()V

    .line 48
    .line 49
    .line 50
    const-wide/16 v3, 0x0

    .line 51
    .line 52
    iput-wide v3, v1, Lׅ/p31;->z:J

    .line 53
    .line 54
    :cond_2
    :goto_1
    move-object/from16 v3, p1

    .line 55
    .line 56
    if-ne v2, v3, :cond_37

    .line 57
    .line 58
    iget-object v3, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 59
    .line 60
    iget-boolean v4, v3, Lcom/auris/widget/list/PowerList;->x:Z

    .line 61
    .line 62
    if-nez v4, :cond_3

    .line 63
    .line 64
    goto/16 :goto_17

    .line 65
    .line 66
    :cond_3
    sget-object v4, Lׅ/rx1;->х:[I

    .line 67
    .line 68
    const/4 v6, -0x1

    .line 69
    aput v6, v4, v5

    .line 70
    .line 71
    iget-object v7, v2, Lׅ/sd;->О:Lׅ/em0;

    .line 72
    .line 73
    if-eqz v7, :cond_4

    .line 74
    .line 75
    iget v7, v7, Lׅ/em0;->Р:I

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    const/4 v7, -0x1

    .line 79
    :goto_2
    const/4 v8, 0x1

    .line 80
    aput v7, v4, v8

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    invoke-static {v0, v2, v4}, Lׅ/p31;->В(Lׅ/sd;Lׅ/sd;[I)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    goto :goto_3

    .line 89
    :cond_5
    const/4 v0, 0x0

    .line 90
    :goto_3
    aget v13, v4, v5

    .line 91
    .line 92
    aget v14, v4, v8

    .line 93
    .line 94
    iget-object v4, v1, Lׅ/p31;->q:[F

    .line 95
    .line 96
    invoke-virtual {v2}, Lׅ/sd;->v()Lׅ/l22;

    .line 97
    .line 98
    .line 99
    move-result-object v12

    .line 100
    iget-object v7, v3, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 101
    .line 102
    iget-object v9, v3, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 103
    .line 104
    iget-object v10, v12, Lׅ/l22;->A:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v10, Lׅ/rj0;

    .line 107
    .line 108
    invoke-virtual {v7}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    if-ne v10, v11, :cond_7

    .line 113
    .line 114
    :cond_6
    :goto_4
    const/4 v4, 0x1

    .line 115
    goto/16 :goto_15

    .line 116
    .line 117
    :cond_7
    iget-object v11, v7, Lׅ/vj0;->А:Lׅ/ev;

    .line 118
    .line 119
    iget-object v11, v11, Lׅ/ev;->X:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v11, Lׅ/rj0;

    .line 122
    .line 123
    if-ne v10, v11, :cond_8

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_8
    iget-boolean v11, v3, Lcom/auris/widget/list/PowerList;->x:Z

    .line 127
    .line 128
    if-nez v11, :cond_9

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_9
    iget-object v11, v1, Lׅ/p31;->o:Lׅ/С;

    .line 132
    .line 133
    if-eq v2, v11, :cond_a

    .line 134
    .line 135
    iget v11, v1, Lׅ/p31;->F:I

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_a
    const/4 v11, -0x1

    .line 139
    :goto_5
    invoke-virtual {v7}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    instance-of v7, v7, Lׅ/vy0;

    .line 144
    .line 145
    if-eqz v7, :cond_c

    .line 146
    .line 147
    invoke-virtual {v1, v2, v5}, Lׅ/p31;->f(Lׅ/sd;Z)V

    .line 148
    .line 149
    .line 150
    iget-object v0, v12, Lׅ/l22;->X:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v0, Lׅ/f71;

    .line 153
    .line 154
    iget-object v3, v12, Lׅ/l22;->x:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v3, Lׅ/c81;

    .line 157
    .line 158
    invoke-virtual {v9, v10, v0, v3}, Lׅ/x32;->Х(Lׅ/rj0;Lׅ/f71;Lׅ/c81;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, v1, Lׅ/p31;->o:Lׅ/С;

    .line 162
    .line 163
    if-eq v2, v0, :cond_b

    .line 164
    .line 165
    if-eq v11, v6, :cond_b

    .line 166
    .line 167
    if-eqz v11, :cond_b

    .line 168
    .line 169
    invoke-static {v10}, Lׅ/yu0;->О(Lׅ/rj0;)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    invoke-virtual {v10, v11, v0, v8}, Lׅ/rj0;->a(IIZ)V

    .line 174
    .line 175
    .line 176
    :cond_b
    invoke-virtual {v1, v5}, Lׅ/p31;->р(Z)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_c
    iget-object v7, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 181
    .line 182
    iget-boolean v15, v1, Lׅ/p31;->C:Z

    .line 183
    .line 184
    const/16 v18, 0x0

    .line 185
    .line 186
    iget-object v5, v3, Lׅ/om0;->T:Lׅ/hl0;

    .line 187
    .line 188
    iget-object v8, v1, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 189
    .line 190
    const v6, 0x7f0d06d0

    .line 191
    .line 192
    .line 193
    invoke-interface {v8, v6}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    const/16 v16, 0x0

    .line 198
    .line 199
    :try_start_0
    iget v8, v5, Lׅ/hl0;->V:F

    .line 200
    .line 201
    move/from16 v17, v0

    .line 202
    .line 203
    iget v0, v5, Lׅ/hl0;->b0:F

    .line 204
    .line 205
    aput v8, v4, v18
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 206
    .line 207
    const-class v19, Lcom/auris/widget/list/PowerListGenericFadeTransition;

    .line 208
    .line 209
    if-nez v7, :cond_d

    .line 210
    .line 211
    if-nez v6, :cond_30

    .line 212
    .line 213
    aput v16, v4, v18

    .line 214
    .line 215
    goto/16 :goto_f

    .line 216
    .line 217
    :cond_d
    if-nez v15, :cond_e

    .line 218
    .line 219
    if-nez v6, :cond_30

    .line 220
    .line 221
    aput v16, v4, v18

    .line 222
    .line 223
    goto/16 :goto_f

    .line 224
    .line 225
    :cond_e
    :try_start_1
    invoke-virtual {v7}, Lׅ/sd;->R()Z

    .line 226
    .line 227
    .line 228
    move-result v15
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 229
    const-class v20, Lcom/auris/widget/list/PowerListSharedItemTransition;

    .line 230
    .line 231
    const-class v21, Lcom/auris/widget/list/PowerListGenericPivotTransitionBase$PowerListForwardGenericPivotTransition;

    .line 232
    .line 233
    if-eqz v15, :cond_18

    .line 234
    .line 235
    :try_start_2
    invoke-virtual {v2}, Lׅ/sd;->R()Z

    .line 236
    .line 237
    .line 238
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 239
    if-eqz v0, :cond_10

    .line 240
    .line 241
    if-nez v6, :cond_f

    .line 242
    .line 243
    aput v16, v4, v18

    .line 244
    .line 245
    :cond_f
    :goto_6
    move-object/from16 v19, v21

    .line 246
    .line 247
    goto/16 :goto_f

    .line 248
    .line 249
    :cond_10
    :try_start_3
    instance-of v0, v2, Lׅ/fp0;

    .line 250
    .line 251
    if-eqz v0, :cond_12

    .line 252
    .line 253
    iget v0, v5, Lׅ/hl0;->g0:F

    .line 254
    .line 255
    aput v0, v4, v18

    .line 256
    .line 257
    if-eqz v17, :cond_11

    .line 258
    .line 259
    const-class v19, Lcom/auris/widget/list/PowerListSharedItemTransition$PowerListSharedMoveUpItemTransition;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :catchall_0
    move-exception v0

    .line 263
    goto/16 :goto_16

    .line 264
    .line 265
    :cond_11
    :goto_7
    if-nez v6, :cond_30

    .line 266
    .line 267
    aput v16, v4, v18

    .line 268
    .line 269
    goto/16 :goto_f

    .line 270
    .line 271
    :cond_12
    if-nez v6, :cond_13

    .line 272
    .line 273
    goto :goto_8

    .line 274
    :cond_13
    :try_start_4
    instance-of v0, v2, Lׅ/vo1;

    .line 275
    .line 276
    if-eqz v0, :cond_14

    .line 277
    .line 278
    if-nez v17, :cond_15

    .line 279
    .line 280
    iget v0, v5, Lׅ/hl0;->e0:F

    .line 281
    .line 282
    aput v0, v4, v18

    .line 283
    .line 284
    goto :goto_8

    .line 285
    :cond_14
    instance-of v0, v2, Lׅ/bk0;

    .line 286
    .line 287
    if-eqz v0, :cond_15

    .line 288
    .line 289
    iget v0, v5, Lׅ/hl0;->c0:F

    .line 290
    .line 291
    aput v0, v4, v18
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 292
    .line 293
    :cond_15
    :goto_8
    if-nez v17, :cond_16

    .line 294
    .line 295
    if-nez v6, :cond_f

    .line 296
    .line 297
    aput v16, v4, v18

    .line 298
    .line 299
    goto :goto_6

    .line 300
    :cond_16
    :try_start_5
    invoke-virtual {v7, v2, v13}, Lׅ/sd;->f0(Lׅ/sd;I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 301
    .line 302
    .line 303
    if-nez v6, :cond_17

    .line 304
    .line 305
    aput v16, v4, v18

    .line 306
    .line 307
    :cond_17
    :goto_9
    move-object/from16 v19, v20

    .line 308
    .line 309
    goto/16 :goto_f

    .line 310
    .line 311
    :cond_18
    :try_start_6
    instance-of v15, v2, Lׅ/С;

    .line 312
    .line 313
    if-eqz v15, :cond_1c

    .line 314
    .line 315
    instance-of v15, v7, Lׅ/fp0;

    .line 316
    .line 317
    if-eqz v15, :cond_19

    .line 318
    .line 319
    iget v5, v5, Lׅ/hl0;->h0:F

    .line 320
    .line 321
    aput v5, v4, v18

    .line 322
    .line 323
    goto :goto_b

    .line 324
    :cond_19
    instance-of v15, v7, Lׅ/vo1;

    .line 325
    .line 326
    if-eqz v15, :cond_1a

    .line 327
    .line 328
    iget v5, v5, Lׅ/hl0;->f0:F

    .line 329
    .line 330
    aput v5, v4, v18

    .line 331
    .line 332
    goto :goto_b

    .line 333
    :cond_1a
    if-nez v17, :cond_1f

    .line 334
    .line 335
    iget-object v7, v1, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 336
    .line 337
    const v8, 0x7f0d0039

    .line 338
    .line 339
    .line 340
    invoke-interface {v7, v8}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    const v8, 0x7f0d0055

    .line 345
    .line 346
    .line 347
    if-ne v7, v8, :cond_1b

    .line 348
    .line 349
    aput v0, v4, v18

    .line 350
    .line 351
    goto :goto_a

    .line 352
    :cond_1b
    iget v0, v5, Lׅ/hl0;->d0:F

    .line 353
    .line 354
    aput v0, v4, v18
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 355
    .line 356
    :goto_a
    if-nez v6, :cond_f

    .line 357
    .line 358
    aput v16, v4, v18

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_1c
    :try_start_7
    instance-of v5, v2, Lׅ/vo1;

    .line 362
    .line 363
    if-eqz v5, :cond_1d

    .line 364
    .line 365
    instance-of v5, v7, Lׅ/bk0;

    .line 366
    .line 367
    if-nez v5, :cond_1e

    .line 368
    .line 369
    :cond_1d
    instance-of v5, v2, Lׅ/bk0;

    .line 370
    .line 371
    if-eqz v5, :cond_1f

    .line 372
    .line 373
    instance-of v5, v7, Lׅ/vo1;

    .line 374
    .line 375
    if-eqz v5, :cond_1f

    .line 376
    .line 377
    :cond_1e
    aput v0, v4, v18
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 378
    .line 379
    :cond_1f
    :goto_b
    const-class v19, Lcom/auris/widget/list/PowerListGenericPivotTransitionBase$PowerListBackGenericPivotTransition;

    .line 380
    .line 381
    if-eqz v17, :cond_27

    .line 382
    .line 383
    :try_start_8
    invoke-virtual {v2}, Lׅ/sd;->R()Z

    .line 384
    .line 385
    .line 386
    move-result v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 387
    const-class v15, Lcom/auris/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListForwardHeaderToItemTransition;

    .line 388
    .line 389
    if-eqz v5, :cond_21

    .line 390
    .line 391
    :try_start_9
    instance-of v5, v7, Lׅ/fp0;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 392
    .line 393
    if-eqz v5, :cond_21

    .line 394
    .line 395
    if-nez v6, :cond_20

    .line 396
    .line 397
    aput v16, v4, v18

    .line 398
    .line 399
    :cond_20
    :goto_c
    move-object/from16 v19, v15

    .line 400
    .line 401
    goto/16 :goto_f

    .line 402
    .line 403
    :cond_21
    :try_start_a
    invoke-virtual {v2}, Lׅ/sd;->R()Z

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    if-eqz v5, :cond_22

    .line 408
    .line 409
    invoke-virtual {v7, v2, v13}, Lׅ/sd;->f0(Lׅ/sd;I)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 410
    .line 411
    .line 412
    if-nez v6, :cond_17

    .line 413
    .line 414
    aput v16, v4, v18

    .line 415
    .line 416
    goto :goto_9

    .line 417
    :cond_22
    :try_start_b
    instance-of v5, v7, Lׅ/fp0;

    .line 418
    .line 419
    if-eqz v5, :cond_23

    .line 420
    .line 421
    instance-of v5, v2, Lׅ/af;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 422
    .line 423
    if-eqz v5, :cond_23

    .line 424
    .line 425
    if-nez v6, :cond_20

    .line 426
    .line 427
    aput v16, v4, v18

    .line 428
    .line 429
    goto :goto_c

    .line 430
    :cond_23
    :try_start_c
    invoke-virtual {v2, v7}, Lׅ/sd;->K(Lׅ/sd;)Z

    .line 431
    .line 432
    .line 433
    move-result v5
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 434
    if-eqz v5, :cond_24

    .line 435
    .line 436
    if-nez v6, :cond_20

    .line 437
    .line 438
    aput v16, v4, v18

    .line 439
    .line 440
    goto :goto_c

    .line 441
    :cond_24
    :try_start_d
    invoke-virtual {v7, v2}, Lׅ/sd;->K(Lׅ/sd;)Z

    .line 442
    .line 443
    .line 444
    move-result v5

    .line 445
    if-eqz v5, :cond_25

    .line 446
    .line 447
    if-gtz v11, :cond_25

    .line 448
    .line 449
    const-class v19, Lcom/auris/widget/list/PowerListItemToHeaderTransition;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 450
    .line 451
    if-nez v6, :cond_30

    .line 452
    .line 453
    aput v16, v4, v18

    .line 454
    .line 455
    goto/16 :goto_f

    .line 456
    .line 457
    :cond_25
    :try_start_e
    instance-of v5, v7, Lׅ/vo1;

    .line 458
    .line 459
    if-eqz v5, :cond_2e

    .line 460
    .line 461
    move-object v5, v7

    .line 462
    check-cast v5, Lׅ/vo1;

    .line 463
    .line 464
    invoke-virtual {v5}, Lׅ/vo1;->V0()Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-eqz v5, :cond_26

    .line 469
    .line 470
    aput v8, v4, v18

    .line 471
    .line 472
    goto/16 :goto_e

    .line 473
    .line 474
    :cond_26
    aput v0, v4, v18

    .line 475
    .line 476
    goto/16 :goto_e

    .line 477
    .line 478
    :cond_27
    instance-of v5, v2, Lׅ/vo1;

    .line 479
    .line 480
    if-eqz v5, :cond_29

    .line 481
    .line 482
    instance-of v5, v7, Lׅ/g32;

    .line 483
    .line 484
    if-eqz v5, :cond_29

    .line 485
    .line 486
    move-object v5, v7

    .line 487
    check-cast v5, Lׅ/g32;

    .line 488
    .line 489
    iget-object v5, v5, Lׅ/pd;->j:Landroid/net/Uri;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 490
    .line 491
    if-eqz v5, :cond_28

    .line 492
    .line 493
    const/4 v5, 0x1

    .line 494
    goto :goto_d

    .line 495
    :cond_28
    const/4 v5, 0x0

    .line 496
    :goto_d
    if-eqz v5, :cond_29

    .line 497
    .line 498
    if-nez v6, :cond_30

    .line 499
    .line 500
    aput v16, v4, v18

    .line 501
    .line 502
    goto :goto_f

    .line 503
    :cond_29
    :try_start_f
    instance-of v5, v7, Lׅ/fp0;

    .line 504
    .line 505
    if-eqz v5, :cond_2a

    .line 506
    .line 507
    instance-of v5, v2, Lׅ/g32;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 508
    .line 509
    if-eqz v5, :cond_2a

    .line 510
    .line 511
    if-nez v6, :cond_30

    .line 512
    .line 513
    aput v16, v4, v18

    .line 514
    .line 515
    goto :goto_f

    .line 516
    :cond_2a
    :try_start_10
    instance-of v5, v2, Lׅ/g32;

    .line 517
    .line 518
    if-eqz v5, :cond_2b

    .line 519
    .line 520
    const/4 v5, -0x1

    .line 521
    if-eq v11, v5, :cond_2b

    .line 522
    .line 523
    aput v8, v4, v18
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 524
    .line 525
    if-nez v6, :cond_f

    .line 526
    .line 527
    aput v16, v4, v18

    .line 528
    .line 529
    goto/16 :goto_6

    .line 530
    .line 531
    :cond_2b
    :try_start_11
    instance-of v5, v2, Lׅ/vo1;

    .line 532
    .line 533
    if-eqz v5, :cond_2c

    .line 534
    .line 535
    move-object v5, v2

    .line 536
    check-cast v5, Lׅ/vo1;

    .line 537
    .line 538
    invoke-virtual {v5}, Lׅ/vo1;->V0()Z

    .line 539
    .line 540
    .line 541
    move-result v5

    .line 542
    if-eqz v5, :cond_2c

    .line 543
    .line 544
    aput v8, v4, v18
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    .line 545
    .line 546
    if-nez v6, :cond_f

    .line 547
    .line 548
    aput v16, v4, v18

    .line 549
    .line 550
    goto/16 :goto_6

    .line 551
    .line 552
    :cond_2c
    :try_start_12
    instance-of v5, v7, Lׅ/vo1;

    .line 553
    .line 554
    if-eqz v5, :cond_2d

    .line 555
    .line 556
    move-object v5, v7

    .line 557
    check-cast v5, Lׅ/vo1;

    .line 558
    .line 559
    invoke-virtual {v5}, Lׅ/vo1;->V0()Z

    .line 560
    .line 561
    .line 562
    move-result v5

    .line 563
    if-eqz v5, :cond_2d

    .line 564
    .line 565
    aput v8, v4, v18
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 566
    .line 567
    if-nez v6, :cond_30

    .line 568
    .line 569
    aput v16, v4, v18

    .line 570
    .line 571
    goto :goto_f

    .line 572
    :cond_2d
    :try_start_13
    instance-of v5, v2, Lׅ/С;

    .line 573
    .line 574
    if-nez v5, :cond_2e

    .line 575
    .line 576
    aput v0, v4, v18

    .line 577
    .line 578
    :cond_2e
    :goto_e
    invoke-virtual {v7, v2}, Lׅ/sd;->K(Lׅ/sd;)Z

    .line 579
    .line 580
    .line 581
    move-result v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    .line 582
    if-eqz v0, :cond_2f

    .line 583
    .line 584
    if-nez v6, :cond_f

    .line 585
    .line 586
    aput v16, v4, v18

    .line 587
    .line 588
    goto/16 :goto_6

    .line 589
    .line 590
    :cond_2f
    if-nez v6, :cond_30

    .line 591
    .line 592
    aput v16, v4, v18

    .line 593
    .line 594
    :cond_30
    :goto_f
    aget v0, v4, v18

    .line 595
    .line 596
    const/4 v4, 0x1

    .line 597
    invoke-static {v0, v4}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    cmpg-float v4, v0, v16

    .line 602
    .line 603
    if-nez v4, :cond_31

    .line 604
    .line 605
    goto :goto_10

    .line 606
    :cond_31
    iget-boolean v4, v1, Lׅ/p31;->C:Z

    .line 607
    .line 608
    if-eqz v4, :cond_32

    .line 609
    .line 610
    const/4 v4, 0x1

    .line 611
    goto :goto_11

    .line 612
    :cond_32
    :goto_10
    const/4 v4, 0x0

    .line 613
    :goto_11
    invoke-virtual {v1, v2, v4}, Lׅ/p31;->f(Lׅ/sd;Z)V

    .line 614
    .line 615
    .line 616
    iget-object v2, v3, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 617
    .line 618
    const/16 v17, 0x0

    .line 619
    .line 620
    move v6, v11

    .line 621
    const/4 v11, 0x0

    .line 622
    const/4 v15, 0x0

    .line 623
    move-object v3, v9

    .line 624
    move-object v9, v2

    .line 625
    move-object v2, v3

    .line 626
    move/from16 v16, v4

    .line 627
    .line 628
    move-object v3, v10

    .line 629
    move-object/from16 v10, v19

    .line 630
    .line 631
    invoke-virtual/range {v9 .. v17}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 632
    .line 633
    .line 634
    move-result v4

    .line 635
    move/from16 v5, v16

    .line 636
    .line 637
    if-eqz v4, :cond_6

    .line 638
    .line 639
    iget-object v4, v2, Lׅ/x32;->у:Lׅ/k32;

    .line 640
    .line 641
    const/4 v7, -0x1

    .line 642
    if-eq v6, v7, :cond_35

    .line 643
    .line 644
    if-eqz v6, :cond_35

    .line 645
    .line 646
    instance-of v7, v4, Lׅ/i32;

    .line 647
    .line 648
    if-eqz v7, :cond_34

    .line 649
    .line 650
    check-cast v4, Lׅ/i32;

    .line 651
    .line 652
    invoke-interface {v4}, Lׅ/i32;->B()Z

    .line 653
    .line 654
    .line 655
    move-result v4

    .line 656
    if-nez v4, :cond_33

    .line 657
    .line 658
    goto :goto_12

    .line 659
    :cond_33
    const/4 v4, 0x1

    .line 660
    const/4 v7, 0x0

    .line 661
    goto :goto_14

    .line 662
    :cond_34
    :goto_12
    invoke-static {v3}, Lׅ/yu0;->О(Lׅ/rj0;)I

    .line 663
    .line 664
    .line 665
    move-result v4

    .line 666
    const/4 v7, 0x0

    .line 667
    invoke-virtual {v3, v6, v4, v7}, Lׅ/rj0;->a(IIZ)V

    .line 668
    .line 669
    .line 670
    :goto_13
    const/4 v4, 0x1

    .line 671
    goto :goto_14

    .line 672
    :cond_35
    const/4 v7, 0x0

    .line 673
    goto :goto_13

    .line 674
    :goto_14
    invoke-virtual {v2, v4, v5, v7, v0}, Lׅ/x32;->A(ZZZF)V

    .line 675
    .line 676
    .line 677
    return-void

    .line 678
    :goto_15
    invoke-virtual {v1, v4}, Lׅ/p31;->р(Z)V

    .line 679
    .line 680
    .line 681
    return-void

    .line 682
    :goto_16
    if-nez v6, :cond_36

    .line 683
    .line 684
    const/16 v18, 0x0

    .line 685
    .line 686
    aput v16, v4, v18

    .line 687
    .line 688
    :cond_36
    throw v0

    .line 689
    :cond_37
    :goto_17
    return-void
.end method

.method public final a(Landroid/net/Uri;ZZIZ)Lׅ/sd;
    .locals 9

    .line 1
    iget-object v2, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 2
    .line 3
    const/4 v3, 0x1

    .line 4
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 8
    .line 9
    iget-object v3, v2, Lcom/auris/widget/list/PowerList;->о:Lׅ/km0;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez p3, :cond_2

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    iput v5, p0, Lׅ/p31;->e:I

    .line 16
    .line 17
    iput-object v4, p0, Lׅ/p31;->f:Landroid/net/Uri;

    .line 18
    .line 19
    iput-boolean v5, p0, Lׅ/p31;->g:Z

    .line 20
    .line 21
    const/4 v5, -0x1

    .line 22
    iput v5, p0, Lׅ/p31;->h:I

    .line 23
    .line 24
    iput-object v4, p0, Lׅ/p31;->i:Landroid/net/Uri;

    .line 25
    .line 26
    if-nez p2, :cond_0

    .line 27
    .line 28
    iget-object v5, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v5, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 34
    .line 35
    if-nez v5, :cond_1

    .line 36
    .line 37
    iget-boolean v2, v2, Lcom/auris/widget/list/PowerList;->x:Z

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    iget-boolean v2, v3, Lׅ/km0;->B:Z

    .line 44
    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    :cond_1
    if-eqz p2, :cond_4

    .line 48
    .line 49
    const/4 v2, 0x2

    .line 50
    iput v2, p0, Lׅ/p31;->e:I

    .line 51
    .line 52
    iput-object p1, p0, Lׅ/p31;->f:Landroid/net/Uri;

    .line 53
    .line 54
    iput-boolean p5, p0, Lׅ/p31;->g:Z

    .line 55
    .line 56
    iput p4, p0, Lׅ/p31;->h:I

    .line 57
    .line 58
    return-object v4

    .line 59
    :cond_2
    iget-object v2, p0, Lׅ/p31;->x:Lׅ/mg1;

    .line 60
    .line 61
    invoke-virtual {v2, p1}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    new-instance v3, Lׅ/tj1;

    .line 68
    .line 69
    invoke-direct {v3, v2, p1}, Lׅ/tj1;-><init>(Lׅ/ci1;Landroid/net/Uri;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move-object v3, v4

    .line 74
    :goto_0
    if-eqz v3, :cond_4

    .line 75
    .line 76
    iget-object v1, v3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 77
    .line 78
    iget-object v2, p0, Lׅ/p31;->с:Lׅ/yf0;

    .line 79
    .line 80
    invoke-interface {v1, v2, v3}, Lׅ/ci1;->e0(Lׅ/yf0;Lׅ/tj1;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    move-object v2, v1

    .line 85
    check-cast v2, Lׅ/tj1;

    .line 86
    .line 87
    if-eqz v2, :cond_4

    .line 88
    .line 89
    iget-object v1, v2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 90
    .line 91
    invoke-interface {v1}, Lׅ/ci1;->n()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v3, p0, Lׅ/p31;->С:Lׅ/iz0;

    .line 96
    .line 97
    invoke-virtual {v3, v1}, Lׅ/iz0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Lׅ/d;

    .line 102
    .line 103
    if-eqz v1, :cond_4

    .line 104
    .line 105
    iget-object v3, p0, Lׅ/p31;->H:Lcom/auris/widget/StateBus;

    .line 106
    .line 107
    const v4, 0x7f0d00a2

    .line 108
    .line 109
    .line 110
    invoke-interface {v3, v4}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    move-object v5, v3

    .line 115
    check-cast v5, Lׅ/z22;

    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    const/4 v7, -0x1

    .line 119
    move-object v0, p0

    .line 120
    move v3, p2

    .line 121
    move v6, p4

    .line 122
    move v8, p5

    .line 123
    invoke-virtual/range {v0 .. v8}, Lׅ/p31;->B(Lׅ/d;Lׅ/tj1;ZILׅ/z22;IIZ)Lׅ/sd;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    return-object v1

    .line 128
    :cond_4
    :goto_1
    return-object v4
.end method

.method public final b()Lcom/auris/widget/StateBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->H:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(ZZZ)Lׅ/sd;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/p31;->o:Lׅ/С;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    if-eqz p2, :cond_2

    .line 12
    .line 13
    iget-boolean p2, v0, Lׅ/z22;->j:Z

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    sget-object p2, Lׅ/c40;->f0:Lׅ/av1;

    .line 18
    .line 19
    iget p2, p2, Lׅ/qg0;->А:I

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-ne p2, v1, :cond_2

    .line 23
    .line 24
    :goto_0
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_2
    iget-object p2, p0, Lׅ/p31;->x:Lׅ/mg1;

    .line 27
    .line 28
    invoke-virtual {p2}, Lׅ/mg1;->getLyrics()Lׅ/ji1;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {v0}, Lׅ/z22;->X()J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    const/4 v3, -0x1

    .line 37
    invoke-virtual {p2, v3, v1, v2}, Lׅ/ge;->n0(IJ)Landroid/net/Uri$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iget-object v0, v0, Lׅ/z22;->i:Landroid/net/Uri;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "entity"

    .line 48
    .line 49
    invoke-virtual {p2, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v6, -0x1

    .line 58
    move-object v2, p0

    .line 59
    move v4, p1

    .line 60
    move v7, p3

    .line 61
    invoke-virtual/range {v2 .. v7}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method

.method public final d(ZLandroid/net/Uri;Z)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lׅ/p31;->e:I

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 8
    .line 9
    .line 10
    iput-boolean p3, p0, Lׅ/p31;->j:Z

    .line 11
    .line 12
    iget-object p3, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 13
    .line 14
    instance-of v0, p3, Lׅ/vo1;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p3, Lׅ/vo1;

    .line 19
    .line 20
    invoke-virtual {p3}, Lׅ/vo1;->V0()Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-nez p3, :cond_0

    .line 25
    .line 26
    const-string p3, "ste"

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    if-eqz p3, :cond_3

    .line 33
    .line 34
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    if-nez p3, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget-object p3, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 42
    .line 43
    if-nez p3, :cond_1

    .line 44
    .line 45
    iget-object p3, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 46
    .line 47
    iget-boolean p3, p3, Lcom/auris/widget/list/PowerList;->x:Z

    .line 48
    .line 49
    if-nez p3, :cond_2

    .line 50
    .line 51
    :cond_1
    move-object v0, p0

    .line 52
    move v8, p1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iget-object v1, p0, Lׅ/p31;->t:Lׅ/d;

    .line 55
    .line 56
    if-nez v1, :cond_4

    .line 57
    .line 58
    :cond_3
    :goto_0
    return-void

    .line 59
    :cond_4
    iget-object p3, p0, Lׅ/p31;->H:Lcom/auris/widget/StateBus;

    .line 60
    .line 61
    const v0, 0x7f0d00a2

    .line 62
    .line 63
    .line 64
    invoke-interface {p3, v0}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    move-object v5, p3

    .line 69
    check-cast v5, Lׅ/z22;

    .line 70
    .line 71
    new-instance v2, Lׅ/tj1;

    .line 72
    .line 73
    iget-object p3, p0, Lׅ/p31;->x:Lׅ/mg1;

    .line 74
    .line 75
    invoke-virtual {p3}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    invoke-direct {v2, p3, p2}, Lׅ/tj1;-><init>(Lׅ/ci1;Landroid/net/Uri;)V

    .line 80
    .line 81
    .line 82
    const/4 v6, -0x1

    .line 83
    const/4 v7, -0x1

    .line 84
    const/4 v3, 0x1

    .line 85
    const/4 v4, 0x0

    .line 86
    move-object v0, p0

    .line 87
    move v8, p1

    .line 88
    invoke-virtual/range {v0 .. v8}, Lׅ/p31;->B(Lׅ/d;Lׅ/tj1;ZILׅ/z22;IIZ)Lׅ/sd;

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :goto_1
    const/4 p1, 0x3

    .line 93
    iput p1, v0, Lׅ/p31;->e:I

    .line 94
    .line 95
    iput-object p2, v0, Lׅ/p31;->i:Landroid/net/Uri;

    .line 96
    .line 97
    iput-boolean v8, v0, Lׅ/p31;->g:Z

    .line 98
    .line 99
    const/4 p1, -0x1

    .line 100
    iput p1, v0, Lׅ/p31;->h:I

    .line 101
    .line 102
    return-void
.end method

.method public final e()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auris/widget/list/PowerList;->x:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    :cond_0
    move-object v5, p0

    .line 12
    goto/16 :goto_5

    .line 13
    .line 14
    :cond_1
    iget-boolean v2, p0, Lׅ/p31;->v:Z

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x1

    .line 18
    if-eqz v2, :cond_5

    .line 19
    .line 20
    if-eqz v1, :cond_4

    .line 21
    .line 22
    iput-boolean v3, p0, Lׅ/p31;->v:Z

    .line 23
    .line 24
    iget-object v1, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 25
    .line 26
    iget v2, v1, Lׅ/oy;->A:I

    .line 27
    .line 28
    iget-object v1, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, [Lׅ/sd;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    :goto_0
    if-ge v5, v2, :cond_3

    .line 34
    .line 35
    aget-object v6, v1, v5

    .line 36
    .line 37
    if-eqz v6, :cond_2

    .line 38
    .line 39
    iget-object v6, v6, Lׅ/sd;->X:Lׅ/j;

    .line 40
    .line 41
    invoke-virtual {v6}, Lׅ/j;->В()V

    .line 42
    .line 43
    .line 44
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    invoke-virtual {v0}, Lcom/auris/widget/list/PowerList;->Р()V

    .line 48
    .line 49
    .line 50
    iget-object v1, v0, Lׅ/om0;->D:Lׅ/ol0;

    .line 51
    .line 52
    if-eqz v1, :cond_5

    .line 53
    .line 54
    iget-object v2, v1, Lׅ/ol0;->P:Lׅ/uu0;

    .line 55
    .line 56
    invoke-virtual {v2, v4}, Lׅ/uu0;->B(Z)V

    .line 57
    .line 58
    .line 59
    iput-boolean v3, v1, Lׅ/ol0;->О:Z

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    iput-object v2, v1, Lׅ/ol0;->O:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v2, v1, Lׅ/ol0;->о:Lׅ/wu0;

    .line 65
    .line 66
    invoke-virtual {v1, v4}, Lׅ/ol0;->B(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v4}, Lׅ/ol0;->X(Z)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    iput-boolean v4, p0, Lׅ/p31;->v:Z

    .line 74
    .line 75
    :cond_5
    :goto_1
    iget v1, p0, Lׅ/p31;->e:I

    .line 76
    .line 77
    const/4 v2, 0x2

    .line 78
    if-eqz v1, :cond_a

    .line 79
    .line 80
    if-eq v1, v4, :cond_9

    .line 81
    .line 82
    if-eq v1, v2, :cond_8

    .line 83
    .line 84
    const/4 v0, 0x3

    .line 85
    if-ne v1, v0, :cond_7

    .line 86
    .line 87
    iget-object v0, p0, Lׅ/p31;->i:Landroid/net/Uri;

    .line 88
    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    iget-boolean v1, p0, Lׅ/p31;->g:Z

    .line 92
    .line 93
    iget-boolean v2, p0, Lׅ/p31;->j:Z

    .line 94
    .line 95
    invoke-virtual {p0, v1, v0, v2}, Lׅ/p31;->d(ZLandroid/net/Uri;Z)V

    .line 96
    .line 97
    .line 98
    :cond_6
    move-object v5, p0

    .line 99
    goto :goto_3

    .line 100
    :cond_7
    new-instance v0, Ljava/lang/AssertionError;

    .line 101
    .line 102
    iget v1, p0, Lׅ/p31;->e:I

    .line 103
    .line 104
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(I)V

    .line 105
    .line 106
    .line 107
    throw v0

    .line 108
    :cond_8
    iget-object v6, p0, Lׅ/p31;->f:Landroid/net/Uri;

    .line 109
    .line 110
    if-eqz v6, :cond_6

    .line 111
    .line 112
    iget v9, p0, Lׅ/p31;->h:I

    .line 113
    .line 114
    iget-boolean v10, p0, Lׅ/p31;->g:Z

    .line 115
    .line 116
    const/4 v7, 0x1

    .line 117
    const/4 v8, 0x0

    .line 118
    move-object v5, p0

    .line 119
    invoke-virtual/range {v5 .. v10}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_9
    move-object v5, p0

    .line 124
    iget-boolean v0, v5, Lׅ/p31;->g:Z

    .line 125
    .line 126
    invoke-virtual {p0, v4, v0, v3}, Lׅ/p31;->C(ZZZ)Lׅ/sd;

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_a
    move-object v5, p0

    .line 131
    iget v1, v5, Lׅ/p31;->k:I

    .line 132
    .line 133
    if-eqz v1, :cond_e

    .line 134
    .line 135
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 136
    .line 137
    iget-boolean v0, v0, Lׅ/x32;->х:Z

    .line 138
    .line 139
    if-eqz v0, :cond_c

    .line 140
    .line 141
    iget v0, v5, Lׅ/p31;->l:I

    .line 142
    .line 143
    if-ne v1, v2, :cond_b

    .line 144
    .line 145
    const/4 v3, 0x1

    .line 146
    :cond_b
    iget-object v1, v5, Lׅ/p31;->L:Lׅ/x8;

    .line 147
    .line 148
    invoke-virtual {v1, v2, v0, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_c
    iget v0, v5, Lׅ/p31;->l:I

    .line 157
    .line 158
    if-ne v1, v2, :cond_d

    .line 159
    .line 160
    const/4 v1, 0x1

    .line 161
    goto :goto_2

    .line 162
    :cond_d
    const/4 v1, 0x0

    .line 163
    :goto_2
    invoke-virtual {p0, v0, v1}, Lׅ/p31;->P(IZ)V

    .line 164
    .line 165
    .line 166
    :cond_e
    :goto_3
    iput v3, v5, Lׅ/p31;->k:I

    .line 167
    .line 168
    iput v3, v5, Lׅ/p31;->l:I

    .line 169
    .line 170
    :goto_4
    iget-boolean v0, v5, Lׅ/p31;->a:Z

    .line 171
    .line 172
    if-eqz v0, :cond_f

    .line 173
    .line 174
    iget-boolean v0, v5, Lׅ/p31;->d:Z

    .line 175
    .line 176
    iget v1, v5, Lׅ/p31;->b:I

    .line 177
    .line 178
    invoke-virtual {p0, v1, v0, v4}, Lׅ/p31;->H(IZZ)V

    .line 179
    .line 180
    .line 181
    :cond_f
    :goto_5
    return-void
.end method

.method public final f(Lׅ/sd;Z)V
    .locals 8

    .line 1
    instance-of v2, p1, Lׅ/vo1;

    .line 2
    .line 3
    const/high16 v3, 0x40000000    # 2.0f

    .line 4
    .line 5
    const/high16 v4, 0x10000000

    .line 6
    .line 7
    const v5, 0x7f0d0038

    .line 8
    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 14
    .line 15
    invoke-interface {v0, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const v2, 0x7f0d0054

    .line 20
    .line 21
    .line 22
    if-eq v0, v2, :cond_5

    .line 23
    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 28
    .line 29
    instance-of v2, v0, Lׅ/pd;

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    check-cast v0, Lׅ/pd;

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const/high16 v4, 0x40000000    # 2.0f

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v4, 0x0

    .line 43
    :goto_0
    iget-object v0, p0, Lׅ/p31;->Р:Lcom/auris/widget/MsgBus;

    .line 44
    .line 45
    iget-boolean v3, p0, Lׅ/p31;->j:Z

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    const v2, 0x7f0d0054

    .line 49
    .line 50
    .line 51
    move-object v1, p0

    .line 52
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-boolean v6, p0, Lׅ/p31;->j:Z

    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-virtual {p1}, Lׅ/sd;->R()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_5

    .line 63
    .line 64
    invoke-virtual {p1}, Lׅ/sd;->j()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iget-object v7, p0, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 69
    .line 70
    invoke-interface {v7, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eq v5, v2, :cond_5

    .line 75
    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    iget-object v4, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 80
    .line 81
    instance-of v4, v4, Lׅ/vo1;

    .line 82
    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    instance-of v4, p1, Lׅ/pd;

    .line 86
    .line 87
    if-eqz v4, :cond_4

    .line 88
    .line 89
    move-object v0, p1

    .line 90
    check-cast v0, Lׅ/pd;

    .line 91
    .line 92
    iget-object v0, v0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    const/high16 v4, 0x40000000    # 2.0f

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    const/4 v4, 0x0

    .line 100
    :goto_1
    iget-object v0, p0, Lׅ/p31;->Р:Lcom/auris/widget/MsgBus;

    .line 101
    .line 102
    const/4 v3, 0x0

    .line 103
    const/4 v5, 0x0

    .line 104
    move-object v1, p0

    .line 105
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public final g(Lׅ/sd;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/b31;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lׅ/b31;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/p31;->w:Lׅ/xn0;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lׅ/b31;->Х(Lׅ/xn0;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Lׅ/sd;->Z()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 17
    .line 18
    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getViewCache()Lׅ/e72;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->p:Lׅ/e72;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final h(Lׅ/sd;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 4
    .line 5
    const-string v2, " nextPage="

    .line 6
    .line 7
    const-string v3, " currentPage="

    .line 8
    .line 9
    const-string v4, "Pages"

    .line 10
    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v6, "onPageLoadFailed action=stale-ignore page="

    .line 16
    .line 17
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    iget-object v5, p1, Lׅ/sd;->р:Lׅ/rj0;

    .line 44
    .line 45
    iget-object v6, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 46
    .line 47
    iget-object v7, v6, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 48
    .line 49
    invoke-virtual {v7}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    iget-object v9, v7, Lׅ/vj0;->А:Lׅ/ev;

    .line 54
    .line 55
    iget-object v9, v9, Lׅ/ev;->X:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v9, Lׅ/rj0;

    .line 58
    .line 59
    iget v7, v7, Lׅ/vj0;->x:I

    .line 60
    .line 61
    iget-object v6, v6, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 62
    .line 63
    iget-object v6, v6, Lׅ/x32;->у:Lׅ/k32;

    .line 64
    .line 65
    if-ne v5, v8, :cond_1

    .line 66
    .line 67
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 68
    .line 69
    const-string v11, "current-engine-reconcile"

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    if-ne v5, v9, :cond_2

    .line 73
    .line 74
    const-string v11, "transition-owned-ignore"

    .line 75
    .line 76
    const/4 v10, 0x0

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 79
    .line 80
    const-string v11, "pre-transition-rollback"

    .line 81
    .line 82
    :goto_0
    new-instance v12, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const-string v13, "onPageLoadFailed action="

    .line 85
    .line 86
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v11, " page="

    .line 93
    .line 94
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string p1, " pageLE="

    .line 113
    .line 114
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string p1, " currentLE="

    .line 121
    .line 122
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string p1, " nextLE="

    .line 129
    .line 130
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p1, " transitionState="

    .line 137
    .line 138
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string p1, " transition="

    .line 145
    .line 146
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    if-eqz v10, :cond_3

    .line 160
    .line 161
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    invoke-virtual {p0, p1}, Lׅ/p31;->x(Z)V

    .line 166
    .line 167
    .line 168
    :cond_3
    return-void
.end method

.method public final k()Lׅ/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->X:Lׅ/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Lcom/auris/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->Р:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v5, p5

    .line 8
    .line 9
    const v2, 0x7f0d008e

    .line 10
    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, v4, v4, v4}, Lׅ/p31;->H(IZZ)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const v2, 0x7f0d0186

    .line 20
    .line 21
    .line 22
    if-ne v0, v2, :cond_2

    .line 23
    .line 24
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 25
    .line 26
    if-eq v5, v0, :cond_1

    .line 27
    .line 28
    goto/16 :goto_26

    .line 29
    .line 30
    :cond_1
    invoke-virtual {v1}, Lׅ/p31;->e()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    const v2, 0x7f0d0188

    .line 35
    .line 36
    .line 37
    if-ne v0, v2, :cond_5

    .line 38
    .line 39
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 40
    .line 41
    if-eq v5, v0, :cond_3

    .line 42
    .line 43
    goto/16 :goto_26

    .line 44
    .line 45
    :cond_3
    iget-object v0, v1, Lׅ/p31;->c:Lׅ/oy;

    .line 46
    .line 47
    iget v2, v0, Lׅ/oy;->A:I

    .line 48
    .line 49
    iget-object v0, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, [Lׅ/sd;

    .line 52
    .line 53
    :goto_0
    if-ge v4, v2, :cond_a2

    .line 54
    .line 55
    aget-object v3, v0, v4

    .line 56
    .line 57
    if-eqz v3, :cond_4

    .line 58
    .line 59
    invoke-virtual {v3}, Lׅ/sd;->U()V

    .line 60
    .line 61
    .line 62
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_5
    const v2, 0x7f0d0096

    .line 66
    .line 67
    .line 68
    const/4 v6, 0x1

    .line 69
    if-ne v0, v2, :cond_7

    .line 70
    .line 71
    if-ne v3, v6, :cond_6

    .line 72
    .line 73
    const/4 v3, 0x1

    .line 74
    goto :goto_1

    .line 75
    :cond_6
    const/4 v3, 0x0

    .line 76
    :goto_1
    move-object v2, v5

    .line 77
    check-cast v2, Lׅ/z22;

    .line 78
    .line 79
    const/4 v5, 0x1

    .line 80
    const/4 v6, 0x1

    .line 81
    move/from16 v4, p4

    .line 82
    .line 83
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->Н(Lׅ/z22;ZIZZ)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_7
    move/from16 v2, p4

    .line 88
    .line 89
    const v7, 0x7f0d0044

    .line 90
    .line 91
    .line 92
    const/4 v8, 0x0

    .line 93
    const/4 v9, 0x0

    .line 94
    if-ne v0, v7, :cond_b

    .line 95
    .line 96
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 97
    .line 98
    iget-boolean v2, v0, Lcom/auris/widget/list/PowerList;->x:Z

    .line 99
    .line 100
    if-eqz v2, :cond_a

    .line 101
    .line 102
    iput-boolean v8, v1, Lׅ/p31;->v:Z

    .line 103
    .line 104
    iget-object v2, v1, Lׅ/p31;->c:Lׅ/oy;

    .line 105
    .line 106
    iget v3, v2, Lׅ/oy;->A:I

    .line 107
    .line 108
    iget-object v2, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v2, [Lׅ/sd;

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    :goto_2
    if-ge v4, v3, :cond_9

    .line 114
    .line 115
    aget-object v5, v2, v4

    .line 116
    .line 117
    if-eqz v5, :cond_8

    .line 118
    .line 119
    iget-object v5, v5, Lׅ/sd;->X:Lׅ/j;

    .line 120
    .line 121
    invoke-virtual {v5}, Lׅ/j;->В()V

    .line 122
    .line 123
    .line 124
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_9
    invoke-virtual {v0}, Lcom/auris/widget/list/PowerList;->Р()V

    .line 128
    .line 129
    .line 130
    iget-object v0, v0, Lׅ/om0;->D:Lׅ/ol0;

    .line 131
    .line 132
    if-eqz v0, :cond_a2

    .line 133
    .line 134
    iget-object v2, v0, Lׅ/ol0;->P:Lׅ/uu0;

    .line 135
    .line 136
    invoke-virtual {v2, v6}, Lׅ/uu0;->B(Z)V

    .line 137
    .line 138
    .line 139
    iput-boolean v8, v0, Lׅ/ol0;->О:Z

    .line 140
    .line 141
    iput-object v9, v0, Lׅ/ol0;->O:Ljava/lang/String;

    .line 142
    .line 143
    iput-object v9, v0, Lׅ/ol0;->о:Lׅ/wu0;

    .line 144
    .line 145
    invoke-virtual {v0, v6}, Lׅ/ol0;->B(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v6}, Lׅ/ol0;->X(Z)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_a
    iput-boolean v6, v1, Lׅ/p31;->v:Z

    .line 153
    .line 154
    return-void

    .line 155
    :cond_b
    const v7, 0x7f0d0046

    .line 156
    .line 157
    .line 158
    if-ne v0, v7, :cond_f

    .line 159
    .line 160
    iget-object v0, v1, Lׅ/p31;->o:Lׅ/С;

    .line 161
    .line 162
    if-eqz v0, :cond_c

    .line 163
    .line 164
    invoke-virtual {v0}, Lׅ/sd;->b()Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_a2

    .line 169
    .line 170
    :cond_c
    iget-object v0, v1, Lׅ/p31;->o:Lׅ/С;

    .line 171
    .line 172
    if-eqz v0, :cond_e

    .line 173
    .line 174
    invoke-virtual {v0}, Lׅ/sd;->b()Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-nez v0, :cond_d

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_d
    const/4 v6, 0x0

    .line 182
    :cond_e
    :goto_3
    invoke-virtual {v1, v6, v9, v4, v8}, Lׅ/p31;->у(ZLjava/lang/Object;II)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_f
    const v7, 0x7f0d0048

    .line 187
    .line 188
    .line 189
    if-ne v0, v7, :cond_16

    .line 190
    .line 191
    if-ne v3, v6, :cond_10

    .line 192
    .line 193
    const/4 v0, 0x1

    .line 194
    goto :goto_4

    .line 195
    :cond_10
    const/4 v0, 0x0

    .line 196
    :goto_4
    const/high16 v3, 0x20000

    .line 197
    .line 198
    and-int/2addr v3, v2

    .line 199
    if-eqz v3, :cond_11

    .line 200
    .line 201
    const/4 v3, 0x1

    .line 202
    goto :goto_5

    .line 203
    :cond_11
    const/4 v3, 0x0

    .line 204
    :goto_5
    and-int/lit8 v5, v2, 0x10

    .line 205
    .line 206
    if-eqz v5, :cond_12

    .line 207
    .line 208
    const/4 v4, 0x1

    .line 209
    :cond_12
    iget-object v5, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 210
    .line 211
    if-nez v0, :cond_13

    .line 212
    .line 213
    if-nez v3, :cond_13

    .line 214
    .line 215
    if-eqz v5, :cond_13

    .line 216
    .line 217
    if-eqz v4, :cond_a2

    .line 218
    .line 219
    :cond_13
    iget-object v0, v1, Lׅ/p31;->o:Lׅ/С;

    .line 220
    .line 221
    if-eqz v0, :cond_15

    .line 222
    .line 223
    invoke-virtual {v0}, Lׅ/sd;->b()Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-nez v0, :cond_14

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_14
    const/4 v6, 0x0

    .line 231
    :cond_15
    :goto_6
    invoke-virtual {v1, v6, v9, v2, v8}, Lׅ/p31;->у(ZLjava/lang/Object;II)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_16
    const v7, 0x7f0d0049

    .line 236
    .line 237
    .line 238
    if-ne v0, v7, :cond_17

    .line 239
    .line 240
    invoke-virtual {v1, v4, v5, v3, v2}, Lׅ/p31;->у(ZLjava/lang/Object;II)V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :cond_17
    const v7, 0x7f0d0314

    .line 245
    .line 246
    .line 247
    const/16 v10, 0xb

    .line 248
    .line 249
    const/4 v11, -0x1

    .line 250
    if-ne v0, v7, :cond_19

    .line 251
    .line 252
    instance-of v0, v5, Lׅ/qh1;

    .line 253
    .line 254
    if-eqz v0, :cond_a2

    .line 255
    .line 256
    iget-object v0, v1, Lׅ/p31;->c:Lׅ/oy;

    .line 257
    .line 258
    iget-object v2, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v2, [Lׅ/sd;

    .line 261
    .line 262
    iget v0, v0, Lׅ/oy;->A:I

    .line 263
    .line 264
    :goto_7
    if-ge v4, v0, :cond_a2

    .line 265
    .line 266
    aget-object v3, v2, v4

    .line 267
    .line 268
    if-eqz v3, :cond_18

    .line 269
    .line 270
    iget-object v6, v1, Lׅ/p31;->o:Lׅ/С;

    .line 271
    .line 272
    if-eq v3, v6, :cond_18

    .line 273
    .line 274
    instance-of v6, v5, Lׅ/ci1;

    .line 275
    .line 276
    if-eqz v6, :cond_18

    .line 277
    .line 278
    invoke-virtual {v3}, Lׅ/sd;->a()Lׅ/ci1;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    move-object v7, v5

    .line 283
    check-cast v7, Lׅ/ci1;

    .line 284
    .line 285
    invoke-interface {v6, v7}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 286
    .line 287
    .line 288
    move-result v6

    .line 289
    if-eqz v6, :cond_18

    .line 290
    .line 291
    move-object v6, v5

    .line 292
    check-cast v6, Lׅ/qh1;

    .line 293
    .line 294
    check-cast v6, Lׅ/uf1;

    .line 295
    .line 296
    invoke-virtual {v6}, Lׅ/uf1;->b()I

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    if-eq v6, v11, :cond_18

    .line 301
    .line 302
    const v7, -0x40000001    # -1.9999999f

    .line 303
    .line 304
    .line 305
    and-int/2addr v6, v7

    .line 306
    if-ne v6, v10, :cond_18

    .line 307
    .line 308
    invoke-virtual {v3}, Lׅ/sd;->l0()V

    .line 309
    .line 310
    .line 311
    :cond_18
    add-int/lit8 v4, v4, 0x1

    .line 312
    .line 313
    goto :goto_7

    .line 314
    :cond_19
    const v7, 0x7f0d0043

    .line 315
    .line 316
    .line 317
    if-ne v0, v7, :cond_1e

    .line 318
    .line 319
    iget-object v0, v1, Lׅ/p31;->c:Lׅ/oy;

    .line 320
    .line 321
    iget-object v2, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v2, [Lׅ/sd;

    .line 324
    .line 325
    iget v0, v0, Lׅ/oy;->A:I

    .line 326
    .line 327
    :goto_8
    if-ge v4, v0, :cond_a2

    .line 328
    .line 329
    aget-object v3, v2, v4

    .line 330
    .line 331
    instance-of v5, v3, Lׅ/c32;

    .line 332
    .line 333
    if-eqz v5, :cond_1d

    .line 334
    .line 335
    check-cast v3, Lׅ/c32;

    .line 336
    .line 337
    iget-object v5, v3, Lׅ/sd;->О:Lׅ/em0;

    .line 338
    .line 339
    instance-of v7, v5, Lׅ/d32;

    .line 340
    .line 341
    if-eqz v7, :cond_1a

    .line 342
    .line 343
    check-cast v5, Lׅ/d32;

    .line 344
    .line 345
    goto :goto_9

    .line 346
    :cond_1a
    move-object v5, v9

    .line 347
    :goto_9
    if-eqz v5, :cond_1d

    .line 348
    .line 349
    iget-object v3, v3, Lׅ/sd;->A:Landroid/content/Context;

    .line 350
    .line 351
    iget-object v7, v5, Lׅ/d32;->с:Ljava/lang/String;

    .line 352
    .line 353
    if-eqz v7, :cond_1c

    .line 354
    .line 355
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 356
    .line 357
    .line 358
    move-result v10

    .line 359
    if-nez v10, :cond_1b

    .line 360
    .line 361
    goto :goto_a

    .line 362
    :cond_1b
    invoke-static {v3, v7}, Lׅ/rl1;->А(Landroid/content/Context;Ljava/lang/String;)Z

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    if-nez v3, :cond_1c

    .line 367
    .line 368
    iput-boolean v6, v5, Lׅ/d32;->c:Z

    .line 369
    .line 370
    goto :goto_b

    .line 371
    :cond_1c
    :goto_a
    iput-boolean v8, v5, Lׅ/d32;->c:Z

    .line 372
    .line 373
    :cond_1d
    :goto_b
    add-int/lit8 v4, v4, 0x1

    .line 374
    .line 375
    goto :goto_8

    .line 376
    :cond_1e
    const v7, 0x7f0d0079

    .line 377
    .line 378
    .line 379
    if-ne v0, v7, :cond_20

    .line 380
    .line 381
    if-ne v3, v6, :cond_1f

    .line 382
    .line 383
    const/4 v4, 0x1

    .line 384
    :cond_1f
    invoke-virtual {v1, v2, v4}, Lׅ/p31;->P(IZ)V

    .line 385
    .line 386
    .line 387
    return-void

    .line 388
    :cond_20
    const v7, 0x7f0d0053

    .line 389
    .line 390
    .line 391
    const/high16 v12, 0x10000000

    .line 392
    .line 393
    if-ne v0, v7, :cond_22

    .line 394
    .line 395
    and-int v0, v2, v12

    .line 396
    .line 397
    if-nez v0, :cond_21

    .line 398
    .line 399
    const/4 v4, 0x1

    .line 400
    :cond_21
    invoke-virtual {v1, v6, v4, v8}, Lׅ/p31;->C(ZZZ)Lׅ/sd;

    .line 401
    .line 402
    .line 403
    return-void

    .line 404
    :cond_22
    const v7, 0x7f0d004d

    .line 405
    .line 406
    .line 407
    const v13, 0x7f0d0089

    .line 408
    .line 409
    .line 410
    if-ne v0, v7, :cond_2c

    .line 411
    .line 412
    iget-object v0, v1, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 413
    .line 414
    invoke-interface {v0, v13}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    if-nez v0, :cond_23

    .line 419
    .line 420
    goto/16 :goto_26

    .line 421
    .line 422
    :cond_23
    and-int v0, v2, v12

    .line 423
    .line 424
    if-nez v0, :cond_24

    .line 425
    .line 426
    goto :goto_c

    .line 427
    :cond_24
    const/4 v6, 0x0

    .line 428
    :goto_c
    instance-of v0, v5, Landroid/net/Uri;

    .line 429
    .line 430
    if-eqz v0, :cond_26

    .line 431
    .line 432
    const/high16 v0, 0x20000000

    .line 433
    .line 434
    and-int/2addr v0, v2

    .line 435
    move-object v7, v5

    .line 436
    if-eqz v0, :cond_25

    .line 437
    .line 438
    move v5, v3

    .line 439
    goto :goto_d

    .line 440
    :cond_25
    const/4 v5, -0x1

    .line 441
    :goto_d
    move-object v2, v7

    .line 442
    check-cast v2, Landroid/net/Uri;

    .line 443
    .line 444
    const/4 v3, 0x1

    .line 445
    const/4 v4, 0x0

    .line 446
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 447
    .line 448
    .line 449
    return-void

    .line 450
    :cond_26
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 451
    .line 452
    instance-of v2, v0, Lׅ/bk0;

    .line 453
    .line 454
    if-eqz v2, :cond_27

    .line 455
    .line 456
    sget-object v2, Lׅ/b40;->I0:Lׅ/ti0;

    .line 457
    .line 458
    iget v2, v2, Lׅ/qg0;->А:I

    .line 459
    .line 460
    if-ne v2, v11, :cond_27

    .line 461
    .line 462
    invoke-virtual {v1, v0, v6}, Lׅ/p31;->f(Lׅ/sd;Z)V

    .line 463
    .line 464
    .line 465
    return-void

    .line 466
    :cond_27
    iget-object v2, v1, Lׅ/p31;->r:Landroid/net/Uri;

    .line 467
    .line 468
    if-eqz v2, :cond_28

    .line 469
    .line 470
    if-eqz v0, :cond_28

    .line 471
    .line 472
    iget-object v0, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 473
    .line 474
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 475
    .line 476
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v0

    .line 480
    if-nez v0, :cond_28

    .line 481
    .line 482
    const/4 v4, 0x0

    .line 483
    const/4 v5, -0x1

    .line 484
    const/4 v3, 0x1

    .line 485
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 486
    .line 487
    .line 488
    return-void

    .line 489
    :cond_28
    iget-object v0, v1, Lׅ/p31;->x:Lׅ/mg1;

    .line 490
    .line 491
    iget-object v0, v0, Lׅ/mg1;->k:Lkotlin/Lazy;

    .line 492
    .line 493
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    check-cast v0, Lׅ/gi1;

    .line 498
    .line 499
    sget-object v2, Lׅ/b40;->I0:Lׅ/ti0;

    .line 500
    .line 501
    iget v2, v2, Lׅ/qg0;->А:I

    .line 502
    .line 503
    iget-object v0, v0, Lׅ/gi1;->В:[Lׅ/fi1;

    .line 504
    .line 505
    if-ltz v2, :cond_2a

    .line 506
    .line 507
    array-length v3, v0

    .line 508
    if-ge v2, v3, :cond_2a

    .line 509
    .line 510
    array-length v3, v0

    .line 511
    :goto_e
    if-ge v4, v3, :cond_2a

    .line 512
    .line 513
    aget-object v5, v0, v4

    .line 514
    .line 515
    iget v7, v5, Lׅ/fi1;->В:I

    .line 516
    .line 517
    if-ne v7, v2, :cond_29

    .line 518
    .line 519
    move-object v9, v5

    .line 520
    goto :goto_f

    .line 521
    :cond_29
    add-int/lit8 v4, v4, 0x1

    .line 522
    .line 523
    goto :goto_e

    .line 524
    :cond_2a
    :goto_f
    if-nez v9, :cond_2b

    .line 525
    .line 526
    iget-object v0, v1, Lׅ/p31;->x:Lׅ/mg1;

    .line 527
    .line 528
    iget-object v2, v0, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 529
    .line 530
    const/4 v4, 0x0

    .line 531
    const/4 v5, -0x1

    .line 532
    const/4 v3, 0x1

    .line 533
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 534
    .line 535
    .line 536
    return-void

    .line 537
    :cond_2b
    iget-object v0, v9, Lׅ/fi1;->А:Ljava/util/function/Supplier;

    .line 538
    .line 539
    invoke-interface {v0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    check-cast v0, Lׅ/th1;

    .line 544
    .line 545
    invoke-interface {v0}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    const/4 v4, 0x0

    .line 550
    const/4 v5, -0x1

    .line 551
    const/4 v3, 0x1

    .line 552
    move-object/from16 v1, p0

    .line 553
    .line 554
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 555
    .line 556
    .line 557
    return-void

    .line 558
    :cond_2c
    move-object v7, v5

    .line 559
    const v5, 0x7f0d004f

    .line 560
    .line 561
    .line 562
    if-ne v0, v5, :cond_33

    .line 563
    .line 564
    iget-object v0, v1, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 565
    .line 566
    invoke-interface {v0, v13}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-nez v0, :cond_2d

    .line 571
    .line 572
    goto/16 :goto_26

    .line 573
    .line 574
    :cond_2d
    instance-of v0, v7, Ljava/lang/String;

    .line 575
    .line 576
    if-eqz v0, :cond_2e

    .line 577
    .line 578
    move-object v9, v7

    .line 579
    check-cast v9, Ljava/lang/String;

    .line 580
    .line 581
    :cond_2e
    and-int v0, v2, v12

    .line 582
    .line 583
    if-nez v0, :cond_2f

    .line 584
    .line 585
    const/4 v4, 0x1

    .line 586
    :cond_2f
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 587
    .line 588
    instance-of v2, v0, Lׅ/vo1;

    .line 589
    .line 590
    if-eqz v2, :cond_31

    .line 591
    .line 592
    if-eqz v9, :cond_30

    .line 593
    .line 594
    move-object v2, v0

    .line 595
    check-cast v2, Lׅ/vo1;

    .line 596
    .line 597
    invoke-virtual {v2, v9}, Lׅ/vo1;->X0(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    :cond_30
    invoke-virtual {v1, v0, v4}, Lׅ/p31;->f(Lׅ/sd;Z)V

    .line 601
    .line 602
    .line 603
    return-void

    .line 604
    :cond_31
    iget-object v0, v1, Lׅ/p31;->x:Lׅ/mg1;

    .line 605
    .line 606
    invoke-virtual {v0}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    if-eqz v9, :cond_32

    .line 615
    .line 616
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    const-string v2, "s"

    .line 621
    .line 622
    invoke-virtual {v0, v2, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    :cond_32
    invoke-virtual {v1, v4, v0, v8}, Lׅ/p31;->d(ZLandroid/net/Uri;Z)V

    .line 631
    .line 632
    .line 633
    return-void

    .line 634
    :cond_33
    const v5, 0x7f0d053c

    .line 635
    .line 636
    .line 637
    if-ne v0, v5, :cond_35

    .line 638
    .line 639
    and-int v0, v2, v12

    .line 640
    .line 641
    if-nez v0, :cond_34

    .line 642
    .line 643
    const/4 v0, 0x1

    .line 644
    goto :goto_10

    .line 645
    :cond_34
    const/4 v0, 0x0

    .line 646
    :goto_10
    invoke-virtual {v1, v6, v4, v0}, Lׅ/p31;->c(ZZZ)Lׅ/sd;

    .line 647
    .line 648
    .line 649
    return-void

    .line 650
    :cond_35
    const v5, 0x7f0d045c

    .line 651
    .line 652
    .line 653
    const v13, 0x7f0d0037

    .line 654
    .line 655
    .line 656
    if-ne v0, v5, :cond_38

    .line 657
    .line 658
    and-int v0, v2, v12

    .line 659
    .line 660
    if-nez v0, :cond_36

    .line 661
    .line 662
    const/4 v0, 0x1

    .line 663
    goto :goto_11

    .line 664
    :cond_36
    const/4 v0, 0x0

    .line 665
    :goto_11
    sget-object v2, Lׅ/c40;->k0:Lׅ/av1;

    .line 666
    .line 667
    iget v2, v2, Lׅ/qg0;->А:I

    .line 668
    .line 669
    if-ne v2, v6, :cond_37

    .line 670
    .line 671
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 672
    .line 673
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 674
    .line 675
    .line 676
    move-result-object v0

    .line 677
    const/4 v4, 0x0

    .line 678
    const/4 v5, 0x0

    .line 679
    const v2, 0x7f0d0060

    .line 680
    .line 681
    .line 682
    const/4 v3, 0x0

    .line 683
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 684
    .line 685
    .line 686
    return-void

    .line 687
    :cond_37
    invoke-virtual {v1, v6, v4, v0}, Lׅ/p31;->c(ZZZ)Lׅ/sd;

    .line 688
    .line 689
    .line 690
    return-void

    .line 691
    :cond_38
    const v5, 0x7f0d0178

    .line 692
    .line 693
    .line 694
    if-ne v0, v5, :cond_39

    .line 695
    .line 696
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 697
    .line 698
    if-eqz v0, :cond_a2

    .line 699
    .line 700
    invoke-virtual {v0}, Lׅ/sd;->Q()Z

    .line 701
    .line 702
    .line 703
    move-result v2

    .line 704
    if-eqz v2, :cond_a2

    .line 705
    .line 706
    instance-of v2, v0, Lׅ/С;

    .line 707
    .line 708
    if-nez v2, :cond_a2

    .line 709
    .line 710
    invoke-virtual {v0, v4}, Lׅ/sd;->g0(I)V

    .line 711
    .line 712
    .line 713
    return-void

    .line 714
    :cond_39
    const v5, 0x7f0d0179

    .line 715
    .line 716
    .line 717
    const/4 v12, 0x4

    .line 718
    if-ne v0, v5, :cond_3a

    .line 719
    .line 720
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 721
    .line 722
    if-eqz v0, :cond_a2

    .line 723
    .line 724
    invoke-virtual {v0}, Lׅ/sd;->Q()Z

    .line 725
    .line 726
    .line 727
    move-result v2

    .line 728
    if-eqz v2, :cond_a2

    .line 729
    .line 730
    instance-of v2, v0, Lׅ/С;

    .line 731
    .line 732
    if-nez v2, :cond_a2

    .line 733
    .line 734
    invoke-virtual {v0, v12}, Lׅ/sd;->g0(I)V

    .line 735
    .line 736
    .line 737
    return-void

    .line 738
    :cond_3a
    const v5, 0x7f0d0084

    .line 739
    .line 740
    .line 741
    if-ne v0, v5, :cond_3b

    .line 742
    .line 743
    invoke-virtual {v1}, Lׅ/p31;->Р()V

    .line 744
    .line 745
    .line 746
    return-void

    .line 747
    :cond_3b
    const v5, 0x7f0d0085

    .line 748
    .line 749
    .line 750
    if-ne v0, v5, :cond_3e

    .line 751
    .line 752
    const-class v0, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 753
    .line 754
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 755
    .line 756
    instance-of v3, v2, Lׅ/fp0;

    .line 757
    .line 758
    if-eqz v3, :cond_3c

    .line 759
    .line 760
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.list.Page.PageEmptyDialogButtonSupport"

    .line 761
    .line 762
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    check-cast v2, Lׅ/fp0;

    .line 766
    .line 767
    iget-object v2, v2, Lׅ/sd;->B:Lׅ/h31;

    .line 768
    .line 769
    invoke-interface {v2}, Lׅ/h31;->getContext()Landroid/content/Context;

    .line 770
    .line 771
    .line 772
    move-result-object v2

    .line 773
    const-string v3, "ui_lyrics"

    .line 774
    .line 775
    invoke-static {v2, v0, v4, v3}, Lcom/auris/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 776
    .line 777
    .line 778
    return-void

    .line 779
    :cond_3c
    instance-of v2, v2, Lׅ/bk0;

    .line 780
    .line 781
    if-eqz v2, :cond_3d

    .line 782
    .line 783
    invoke-virtual {v1}, Lׅ/p31;->Р()V

    .line 784
    .line 785
    .line 786
    return-void

    .line 787
    :cond_3d
    iget-object v2, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 788
    .line 789
    const-string v3, "library/music_folders_button"

    .line 790
    .line 791
    invoke-static {v2, v0, v4, v3}, Lcom/auris/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 792
    .line 793
    .line 794
    return-void

    .line 795
    :cond_3e
    const v5, 0x7f0d0061

    .line 796
    .line 797
    .line 798
    if-ne v0, v5, :cond_3f

    .line 799
    .line 800
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 801
    .line 802
    if-eqz v0, :cond_a2

    .line 803
    .line 804
    instance-of v2, v0, Lׅ/c31;

    .line 805
    .line 806
    if-eqz v2, :cond_a2

    .line 807
    .line 808
    check-cast v0, Lׅ/c31;

    .line 809
    .line 810
    invoke-interface {v0}, Lׅ/c31;->А()Landroid/net/Uri;

    .line 811
    .line 812
    .line 813
    move-result-object v5

    .line 814
    if-eqz v5, :cond_a2

    .line 815
    .line 816
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 817
    .line 818
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 819
    .line 820
    .line 821
    move-result-object v0

    .line 822
    const/4 v3, 0x0

    .line 823
    const/4 v4, 0x0

    .line 824
    const v2, 0x7f0d0062

    .line 825
    .line 826
    .line 827
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 828
    .line 829
    .line 830
    return-void

    .line 831
    :cond_3f
    const v5, 0x7f0d0068

    .line 832
    .line 833
    .line 834
    if-ne v0, v5, :cond_40

    .line 835
    .line 836
    invoke-virtual {v1, v4}, Lׅ/p31;->К(Z)V

    .line 837
    .line 838
    .line 839
    return-void

    .line 840
    :cond_40
    const v5, 0x7f0d006a

    .line 841
    .line 842
    .line 843
    if-ne v0, v5, :cond_48

    .line 844
    .line 845
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 846
    .line 847
    iget-object v2, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 848
    .line 849
    iget-object v3, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 850
    .line 851
    if-nez v3, :cond_41

    .line 852
    .line 853
    goto/16 :goto_26

    .line 854
    .line 855
    :cond_41
    iget-object v5, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 856
    .line 857
    if-eqz v5, :cond_42

    .line 858
    .line 859
    goto/16 :goto_26

    .line 860
    .line 861
    :cond_42
    iget-object v5, v2, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 862
    .line 863
    invoke-virtual {v5}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 864
    .line 865
    .line 866
    move-result-object v5

    .line 867
    instance-of v5, v5, Lׅ/lj0;

    .line 868
    .line 869
    if-eqz v5, :cond_43

    .line 870
    .line 871
    goto/16 :goto_26

    .line 872
    .line 873
    :cond_43
    iget v5, v2, Lcom/auris/widget/list/PowerList;->A:I

    .line 874
    .line 875
    if-ne v5, v6, :cond_a2

    .line 876
    .line 877
    iget-object v5, v2, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 878
    .line 879
    iget v7, v5, Lׅ/jp1;->B:I

    .line 880
    .line 881
    if-lez v7, :cond_a2

    .line 882
    .line 883
    invoke-virtual {v5}, Lׅ/jp1;->X()[J

    .line 884
    .line 885
    .line 886
    move-result-object v5

    .line 887
    if-eqz v5, :cond_a2

    .line 888
    .line 889
    array-length v7, v5

    .line 890
    if-nez v7, :cond_44

    .line 891
    .line 892
    goto/16 :goto_26

    .line 893
    .line 894
    :cond_44
    invoke-virtual {v3, v4, v5}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 895
    .line 896
    .line 897
    move-result-object v7

    .line 898
    if-nez v7, :cond_45

    .line 899
    .line 900
    goto/16 :goto_26

    .line 901
    .line 902
    :cond_45
    array-length v5, v5

    .line 903
    const/16 v8, 0x258

    .line 904
    .line 905
    if-ge v5, v8, :cond_47

    .line 906
    .line 907
    invoke-virtual {v3}, Lׅ/sd;->a()Lׅ/ci1;

    .line 908
    .line 909
    .line 910
    move-result-object v3

    .line 911
    instance-of v3, v3, Lׅ/tf1;

    .line 912
    .line 913
    if-nez v3, :cond_46

    .line 914
    .line 915
    goto :goto_12

    .line 916
    :cond_46
    iget-object v2, v2, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 917
    .line 918
    invoke-virtual {v2, v6}, Lׅ/jp1;->х(Z)V

    .line 919
    .line 920
    .line 921
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    const v2, 0x7f0d006b

    .line 926
    .line 927
    .line 928
    invoke-interface {v0, v2, v4, v4, v7}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 929
    .line 930
    .line 931
    return-void

    .line 932
    :cond_47
    :goto_12
    new-instance v2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 933
    .line 934
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 935
    .line 936
    .line 937
    move-result-object v3

    .line 938
    check-cast v3, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 939
    .line 940
    invoke-direct {v2, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 941
    .line 942
    .line 943
    const v3, 0x7f0808b4

    .line 944
    .line 945
    .line 946
    invoke-virtual {v2, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 947
    .line 948
    .line 949
    move-result-object v2

    .line 950
    const v4, 0x7f0808b6

    .line 951
    .line 952
    .line 953
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object v0

    .line 957
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 958
    .line 959
    .line 960
    move-result-object v4

    .line 961
    invoke-static {v4, v0}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    invoke-virtual {v2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 966
    .line 967
    .line 968
    move-result-object v0

    .line 969
    new-instance v2, Lׅ/c3;

    .line 970
    .line 971
    invoke-direct {v2, v1, v10, v7}, Lׅ/c3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 972
    .line 973
    .line 974
    invoke-virtual {v0, v3, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 975
    .line 976
    .line 977
    move-result-object v0

    .line 978
    invoke-virtual {v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 979
    .line 980
    .line 981
    return-void

    .line 982
    :cond_48
    const v5, 0x7f0d0177

    .line 983
    .line 984
    .line 985
    if-ne v0, v5, :cond_4f

    .line 986
    .line 987
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 988
    .line 989
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 990
    .line 991
    if-nez v2, :cond_49

    .line 992
    .line 993
    goto :goto_13

    .line 994
    :cond_49
    iget-object v3, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 995
    .line 996
    if-eqz v3, :cond_4a

    .line 997
    .line 998
    goto :goto_13

    .line 999
    :cond_4a
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 1000
    .line 1001
    invoke-virtual {v3}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v3

    .line 1005
    instance-of v3, v3, Lׅ/lj0;

    .line 1006
    .line 1007
    if-eqz v3, :cond_4b

    .line 1008
    .line 1009
    goto :goto_13

    .line 1010
    :cond_4b
    iget v3, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 1011
    .line 1012
    if-ne v3, v6, :cond_4e

    .line 1013
    .line 1014
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1015
    .line 1016
    iget v5, v3, Lׅ/jp1;->B:I

    .line 1017
    .line 1018
    if-ne v5, v6, :cond_4e

    .line 1019
    .line 1020
    invoke-virtual {v3}, Lׅ/jp1;->X()[J

    .line 1021
    .line 1022
    .line 1023
    move-result-object v3

    .line 1024
    if-eqz v3, :cond_4e

    .line 1025
    .line 1026
    array-length v5, v3

    .line 1027
    if-nez v5, :cond_4c

    .line 1028
    .line 1029
    goto :goto_13

    .line 1030
    :cond_4c
    invoke-virtual {v2, v4, v3}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v2

    .line 1034
    if-nez v2, :cond_4d

    .line 1035
    .line 1036
    goto :goto_13

    .line 1037
    :cond_4d
    move-object v9, v2

    .line 1038
    :cond_4e
    :goto_13
    if-eqz v9, :cond_a2

    .line 1039
    .line 1040
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1041
    .line 1042
    invoke-virtual {v0, v6}, Lׅ/jp1;->х(Z)V

    .line 1043
    .line 1044
    .line 1045
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1046
    .line 1047
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v0

    .line 1051
    const v2, 0x7f0d005e

    .line 1052
    .line 1053
    .line 1054
    invoke-interface {v0, v2, v4, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1055
    .line 1056
    .line 1057
    return-void

    .line 1058
    :cond_4f
    const v5, 0x7f0d030d

    .line 1059
    .line 1060
    .line 1061
    const/4 v10, 0x2

    .line 1062
    const-wide/16 v14, 0x0

    .line 1063
    .line 1064
    if-ne v0, v5, :cond_56

    .line 1065
    .line 1066
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1067
    .line 1068
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1069
    .line 1070
    if-nez v2, :cond_50

    .line 1071
    .line 1072
    new-array v2, v10, [J

    .line 1073
    .line 1074
    fill-array-data v2, :array_0

    .line 1075
    .line 1076
    .line 1077
    goto :goto_15

    .line 1078
    :cond_50
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 1079
    .line 1080
    if-eqz v2, :cond_51

    .line 1081
    .line 1082
    new-array v2, v10, [J

    .line 1083
    .line 1084
    fill-array-data v2, :array_1

    .line 1085
    .line 1086
    .line 1087
    goto :goto_15

    .line 1088
    :cond_51
    iget-object v2, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 1089
    .line 1090
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1091
    .line 1092
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v2

    .line 1096
    instance-of v2, v2, Lׅ/lj0;

    .line 1097
    .line 1098
    if-eqz v2, :cond_52

    .line 1099
    .line 1100
    new-array v2, v10, [J

    .line 1101
    .line 1102
    fill-array-data v2, :array_2

    .line 1103
    .line 1104
    .line 1105
    goto :goto_15

    .line 1106
    :cond_52
    iget v2, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 1107
    .line 1108
    if-ne v2, v6, :cond_55

    .line 1109
    .line 1110
    iget v2, v3, Lׅ/jp1;->B:I

    .line 1111
    .line 1112
    if-ne v2, v6, :cond_55

    .line 1113
    .line 1114
    invoke-virtual {v3}, Lׅ/jp1;->X()[J

    .line 1115
    .line 1116
    .line 1117
    move-result-object v2

    .line 1118
    invoke-virtual {v3}, Lׅ/jp1;->x()[I

    .line 1119
    .line 1120
    .line 1121
    move-result-object v3

    .line 1122
    if-eqz v2, :cond_54

    .line 1123
    .line 1124
    array-length v5, v2

    .line 1125
    if-eqz v5, :cond_54

    .line 1126
    .line 1127
    if-eqz v3, :cond_54

    .line 1128
    .line 1129
    array-length v5, v3

    .line 1130
    if-nez v5, :cond_53

    .line 1131
    .line 1132
    goto :goto_14

    .line 1133
    :cond_53
    aget-wide v11, v2, v4

    .line 1134
    .line 1135
    aget v2, v3, v4

    .line 1136
    .line 1137
    int-to-long v2, v2

    .line 1138
    new-array v5, v10, [J

    .line 1139
    .line 1140
    aput-wide v11, v5, v8

    .line 1141
    .line 1142
    aput-wide v2, v5, v6

    .line 1143
    .line 1144
    move-object v2, v5

    .line 1145
    goto :goto_15

    .line 1146
    :cond_54
    :goto_14
    new-array v2, v10, [J

    .line 1147
    .line 1148
    fill-array-data v2, :array_3

    .line 1149
    .line 1150
    .line 1151
    goto :goto_15

    .line 1152
    :cond_55
    new-array v2, v10, [J

    .line 1153
    .line 1154
    fill-array-data v2, :array_4

    .line 1155
    .line 1156
    .line 1157
    :goto_15
    aget-wide v7, v2, v4

    .line 1158
    .line 1159
    cmp-long v3, v7, v14

    .line 1160
    .line 1161
    if-eqz v3, :cond_a2

    .line 1162
    .line 1163
    aget-wide v7, v2, v6

    .line 1164
    .line 1165
    const-wide/16 v9, -0x1

    .line 1166
    .line 1167
    cmp-long v3, v7, v9

    .line 1168
    .line 1169
    if-eqz v3, :cond_a2

    .line 1170
    .line 1171
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1172
    .line 1173
    invoke-virtual {v0, v6}, Lׅ/jp1;->х(Z)V

    .line 1174
    .line 1175
    .line 1176
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1177
    .line 1178
    instance-of v3, v0, Lׅ/d31;

    .line 1179
    .line 1180
    if-eqz v3, :cond_a2

    .line 1181
    .line 1182
    check-cast v0, Lׅ/d31;

    .line 1183
    .line 1184
    aget-wide v3, v2, v4

    .line 1185
    .line 1186
    aget-wide v5, v2, v6

    .line 1187
    .line 1188
    long-to-int v2, v5

    .line 1189
    invoke-interface {v0, v2, v3, v4}, Lׅ/d31;->В(IJ)Landroid/net/Uri;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v5

    .line 1193
    if-eqz v5, :cond_a2

    .line 1194
    .line 1195
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1196
    .line 1197
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v0

    .line 1201
    const/4 v3, 0x0

    .line 1202
    const/4 v4, 0x0

    .line 1203
    const v2, 0x7f0d0062

    .line 1204
    .line 1205
    .line 1206
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1207
    .line 1208
    .line 1209
    return-void

    .line 1210
    :cond_56
    const v5, 0x7f0d006c

    .line 1211
    .line 1212
    .line 1213
    if-ne v0, v5, :cond_62

    .line 1214
    .line 1215
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1216
    .line 1217
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1218
    .line 1219
    if-nez v2, :cond_57

    .line 1220
    .line 1221
    goto/16 :goto_26

    .line 1222
    .line 1223
    :cond_57
    iget-object v3, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 1224
    .line 1225
    if-eqz v3, :cond_58

    .line 1226
    .line 1227
    goto/16 :goto_26

    .line 1228
    .line 1229
    :cond_58
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 1230
    .line 1231
    invoke-virtual {v3}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v3

    .line 1235
    instance-of v3, v3, Lׅ/lj0;

    .line 1236
    .line 1237
    if-eqz v3, :cond_59

    .line 1238
    .line 1239
    goto/16 :goto_26

    .line 1240
    .line 1241
    :cond_59
    iget v3, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 1242
    .line 1243
    if-ne v3, v6, :cond_a2

    .line 1244
    .line 1245
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1246
    .line 1247
    iget v5, v3, Lׅ/jp1;->B:I

    .line 1248
    .line 1249
    if-ne v5, v6, :cond_a2

    .line 1250
    .line 1251
    invoke-virtual {v3}, Lׅ/jp1;->x()[I

    .line 1252
    .line 1253
    .line 1254
    move-result-object v3

    .line 1255
    if-eqz v3, :cond_a2

    .line 1256
    .line 1257
    array-length v5, v3

    .line 1258
    if-eq v5, v6, :cond_5a

    .line 1259
    .line 1260
    goto/16 :goto_26

    .line 1261
    .line 1262
    :cond_5a
    instance-of v5, v2, Lׅ/d61;

    .line 1263
    .line 1264
    if-nez v5, :cond_5b

    .line 1265
    .line 1266
    goto/16 :goto_26

    .line 1267
    .line 1268
    :cond_5b
    check-cast v2, Lׅ/d61;

    .line 1269
    .line 1270
    aget v3, v3, v4

    .line 1271
    .line 1272
    iget-object v5, v2, Lׅ/sd;->P:Lׅ/md;

    .line 1273
    .line 1274
    check-cast v5, Lׅ/ic;

    .line 1275
    .line 1276
    iget-object v5, v5, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 1277
    .line 1278
    if-nez v5, :cond_5d

    .line 1279
    .line 1280
    :cond_5c
    :goto_16
    move-object v7, v9

    .line 1281
    goto :goto_17

    .line 1282
    :cond_5d
    invoke-interface {v5, v3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 1283
    .line 1284
    .line 1285
    move-result v3

    .line 1286
    if-nez v3, :cond_5e

    .line 1287
    .line 1288
    goto :goto_16

    .line 1289
    :cond_5e
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 1290
    .line 1291
    .line 1292
    move-result-wide v10

    .line 1293
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v3

    .line 1297
    cmp-long v7, v10, v14

    .line 1298
    .line 1299
    if-eqz v7, :cond_5c

    .line 1300
    .line 1301
    if-eqz v3, :cond_5c

    .line 1302
    .line 1303
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1304
    .line 1305
    .line 1306
    move-result v7

    .line 1307
    if-nez v7, :cond_5f

    .line 1308
    .line 1309
    goto :goto_16

    .line 1310
    :cond_5f
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 1311
    .line 1312
    .line 1313
    move-result v5

    .line 1314
    if-eqz v5, :cond_60

    .line 1315
    .line 1316
    invoke-static {v3}, Lׅ/uh;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v3

    .line 1320
    :cond_60
    new-instance v5, Landroid/os/Bundle;

    .line 1321
    .line 1322
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 1323
    .line 1324
    .line 1325
    const-string v7, "dialog_edit_mode"

    .line 1326
    .line 1327
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1328
    .line 1329
    .line 1330
    const-string v7, "dialog_default_text"

    .line 1331
    .line 1332
    invoke-virtual {v5, v7, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1333
    .line 1334
    .line 1335
    const-string v3, "dialog_title"

    .line 1336
    .line 1337
    iget-object v7, v2, Lׅ/sd;->A:Landroid/content/Context;

    .line 1338
    .line 1339
    const v9, 0x7f0807d2

    .line 1340
    .line 1341
    .line 1342
    invoke-virtual {v7, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v7

    .line 1346
    invoke-virtual {v5, v3, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1347
    .line 1348
    .line 1349
    const-string v3, "dialog_edit_field"

    .line 1350
    .line 1351
    iget-object v7, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 1352
    .line 1353
    iget-object v7, v7, Lׅ/tj1;->В:Lׅ/ci1;

    .line 1354
    .line 1355
    invoke-interface {v7}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v7

    .line 1359
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v7

    .line 1363
    invoke-virtual {v5, v3, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1364
    .line 1365
    .line 1366
    new-instance v12, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1367
    .line 1368
    iget-object v2, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 1369
    .line 1370
    iget-object v13, v2, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 1371
    .line 1372
    new-array v14, v6, [J

    .line 1373
    .line 1374
    aput-wide v10, v14, v8

    .line 1375
    .line 1376
    const/4 v15, 0x0

    .line 1377
    const/16 v17, 0x10

    .line 1378
    .line 1379
    move-object/from16 v16, v5

    .line 1380
    .line 1381
    invoke-direct/range {v12 .. v17}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 1382
    .line 1383
    .line 1384
    move-object v7, v12

    .line 1385
    :goto_17
    if-nez v7, :cond_61

    .line 1386
    .line 1387
    goto/16 :goto_26

    .line 1388
    .line 1389
    :cond_61
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1390
    .line 1391
    invoke-virtual {v0, v6}, Lׅ/jp1;->х(Z)V

    .line 1392
    .line 1393
    .line 1394
    iget-object v3, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1395
    .line 1396
    const/4 v5, 0x0

    .line 1397
    const-string v4, "dialogs.EditNameActivity"

    .line 1398
    .line 1399
    const/4 v8, 0x0

    .line 1400
    const/4 v9, 0x0

    .line 1401
    const/4 v6, 0x0

    .line 1402
    invoke-static/range {v3 .. v9}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 1403
    .line 1404
    .line 1405
    return-void

    .line 1406
    :cond_62
    const/4 v5, 0x0

    .line 1407
    const v4, 0x7f0d0071

    .line 1408
    .line 1409
    .line 1410
    const/16 p1, 0x4

    .line 1411
    .line 1412
    const v12, 0x7f0800f9

    .line 1413
    .line 1414
    .line 1415
    if-ne v0, v4, :cond_66

    .line 1416
    .line 1417
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1418
    .line 1419
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1420
    .line 1421
    if-eqz v2, :cond_a2

    .line 1422
    .line 1423
    invoke-virtual {v2}, Lׅ/sd;->a()Lׅ/ci1;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v3

    .line 1427
    instance-of v3, v3, Lׅ/si1;

    .line 1428
    .line 1429
    if-nez v3, :cond_63

    .line 1430
    .line 1431
    goto/16 :goto_26

    .line 1432
    .line 1433
    :cond_63
    iget-object v3, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 1434
    .line 1435
    if-eqz v3, :cond_64

    .line 1436
    .line 1437
    goto/16 :goto_26

    .line 1438
    .line 1439
    :cond_64
    instance-of v3, v2, Lׅ/c32;

    .line 1440
    .line 1441
    if-eqz v3, :cond_65

    .line 1442
    .line 1443
    move-object v3, v2

    .line 1444
    check-cast v3, Lׅ/c32;

    .line 1445
    .line 1446
    invoke-virtual {v3}, Lׅ/c32;->W0()Z

    .line 1447
    .line 1448
    .line 1449
    move-result v3

    .line 1450
    if-eqz v3, :cond_65

    .line 1451
    .line 1452
    goto/16 :goto_26

    .line 1453
    .line 1454
    :cond_65
    iget-object v2, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 1455
    .line 1456
    iget-object v3, v2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 1457
    .line 1458
    iget-object v2, v2, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 1459
    .line 1460
    invoke-interface {v3, v2}, Lׅ/ci1;->х(Landroid/net/Uri;)J

    .line 1461
    .line 1462
    .line 1463
    move-result-wide v2

    .line 1464
    cmp-long v4, v2, v14

    .line 1465
    .line 1466
    if-eqz v4, :cond_a2

    .line 1467
    .line 1468
    new-instance v4, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1469
    .line 1470
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v6

    .line 1474
    check-cast v6, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 1475
    .line 1476
    invoke-direct {v4, v6}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 1477
    .line 1478
    .line 1479
    const v6, 0x7f080194

    .line 1480
    .line 1481
    .line 1482
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v6

    .line 1486
    invoke-virtual {v4, v6}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v4

    .line 1490
    const v6, 0x7f0801c8

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v0

    .line 1497
    invoke-virtual {v4, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v0

    .line 1501
    invoke-virtual {v0, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v0

    .line 1505
    new-instance v4, Lׅ/o31;

    .line 1506
    .line 1507
    invoke-direct {v4, v1, v2, v3}, Lׅ/o31;-><init>(Lׅ/p31;J)V

    .line 1508
    .line 1509
    .line 1510
    const v2, 0x7f080192

    .line 1511
    .line 1512
    .line 1513
    invoke-virtual {v0, v2, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v0

    .line 1517
    invoke-virtual {v0, v12, v9}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1518
    .line 1519
    .line 1520
    move-result-object v0

    .line 1521
    invoke-virtual {v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 1522
    .line 1523
    .line 1524
    return-void

    .line 1525
    :cond_66
    const v4, 0x7f0d0073

    .line 1526
    .line 1527
    .line 1528
    if-ne v0, v4, :cond_6a

    .line 1529
    .line 1530
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1531
    .line 1532
    if-eqz v0, :cond_a2

    .line 1533
    .line 1534
    invoke-virtual {v0}, Lׅ/sd;->a()Lׅ/ci1;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v2

    .line 1538
    instance-of v2, v2, Lׅ/bi1;

    .line 1539
    .line 1540
    if-nez v2, :cond_67

    .line 1541
    .line 1542
    goto/16 :goto_26

    .line 1543
    .line 1544
    :cond_67
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 1545
    .line 1546
    if-eqz v2, :cond_68

    .line 1547
    .line 1548
    goto/16 :goto_26

    .line 1549
    .line 1550
    :cond_68
    instance-of v2, v0, Lׅ/c32;

    .line 1551
    .line 1552
    if-eqz v2, :cond_69

    .line 1553
    .line 1554
    move-object v2, v0

    .line 1555
    check-cast v2, Lׅ/c32;

    .line 1556
    .line 1557
    invoke-virtual {v2}, Lׅ/c32;->W0()Z

    .line 1558
    .line 1559
    .line 1560
    move-result v2

    .line 1561
    if-eqz v2, :cond_69

    .line 1562
    .line 1563
    goto/16 :goto_26

    .line 1564
    .line 1565
    :cond_69
    iget-object v0, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 1566
    .line 1567
    iget-object v2, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1568
    .line 1569
    invoke-static {v2}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 1570
    .line 1571
    .line 1572
    move-result-object v2

    .line 1573
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 1574
    .line 1575
    invoke-static {v2, v0}, Lcom/auris/audioplayer/dialogs/PlaylistSortActivity;->show(Landroid/content/Context;Landroid/net/Uri;)V

    .line 1576
    .line 1577
    .line 1578
    return-void

    .line 1579
    :cond_6a
    const v4, 0x7f0d0077

    .line 1580
    .line 1581
    .line 1582
    if-ne v0, v4, :cond_6c

    .line 1583
    .line 1584
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1585
    .line 1586
    if-nez v0, :cond_6b

    .line 1587
    .line 1588
    goto/16 :goto_26

    .line 1589
    .line 1590
    :cond_6b
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1591
    .line 1592
    iget v4, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 1593
    .line 1594
    if-ne v4, v6, :cond_a2

    .line 1595
    .line 1596
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1597
    .line 1598
    invoke-virtual {v0, v6}, Lׅ/jp1;->х(Z)V

    .line 1599
    .line 1600
    .line 1601
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1602
    .line 1603
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1604
    .line 1605
    .line 1606
    move-result-object v0

    .line 1607
    const v2, 0x7f0d0078

    .line 1608
    .line 1609
    .line 1610
    move/from16 v4, p4

    .line 1611
    .line 1612
    move-object v5, v7

    .line 1613
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1614
    .line 1615
    .line 1616
    return-void

    .line 1617
    :cond_6c
    const v2, 0x7f0d050a

    .line 1618
    .line 1619
    .line 1620
    const v4, 0x7f080036

    .line 1621
    .line 1622
    .line 1623
    if-ne v0, v2, :cond_6f

    .line 1624
    .line 1625
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1626
    .line 1627
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1628
    .line 1629
    if-nez v2, :cond_6d

    .line 1630
    .line 1631
    goto/16 :goto_26

    .line 1632
    .line 1633
    :cond_6d
    iget-object v3, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 1634
    .line 1635
    iget-object v7, v3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 1636
    .line 1637
    invoke-virtual {v2}, Lׅ/sd;->i()Ljava/lang/String;

    .line 1638
    .line 1639
    .line 1640
    move-result-object v2

    .line 1641
    if-eqz v2, :cond_a2

    .line 1642
    .line 1643
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1644
    .line 1645
    .line 1646
    move-result v7

    .line 1647
    if-nez v7, :cond_6e

    .line 1648
    .line 1649
    goto/16 :goto_26

    .line 1650
    .line 1651
    :cond_6e
    iget-object v3, v3, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 1652
    .line 1653
    const/4 v7, 0x3

    .line 1654
    new-array v7, v7, [Z

    .line 1655
    .line 1656
    fill-array-data v7, :array_5

    .line 1657
    .line 1658
    .line 1659
    new-instance v10, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1660
    .line 1661
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 1662
    .line 1663
    .line 1664
    move-result-object v11

    .line 1665
    check-cast v11, Lׅ/t91;

    .line 1666
    .line 1667
    invoke-direct {v10, v11}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 1668
    .line 1669
    .line 1670
    const v11, 0x7f08003e

    .line 1671
    .line 1672
    .line 1673
    invoke-virtual {v0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1674
    .line 1675
    .line 1676
    move-result-object v11

    .line 1677
    invoke-virtual {v10, v11}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1678
    .line 1679
    .line 1680
    move-result-object v13

    .line 1681
    const v10, 0x7f0808c6

    .line 1682
    .line 1683
    .line 1684
    invoke-virtual {v0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v10

    .line 1688
    const v11, 0x7f0808c5

    .line 1689
    .line 1690
    .line 1691
    invoke-virtual {v0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1692
    .line 1693
    .line 1694
    move-result-object v11

    .line 1695
    const v14, 0x7f0808cd

    .line 1696
    .line 1697
    .line 1698
    invoke-virtual {v0, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1699
    .line 1700
    .line 1701
    move-result-object v14

    .line 1702
    filled-new-array {v10, v11, v14}, [Ljava/lang/String;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v10

    .line 1706
    move-object v14, v10

    .line 1707
    check-cast v14, [Ljava/lang/CharSequence;

    .line 1708
    .line 1709
    const v10, 0x7f0808c7

    .line 1710
    .line 1711
    .line 1712
    invoke-virtual {v0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1713
    .line 1714
    .line 1715
    move-result-object v10

    .line 1716
    const v11, 0x7f080308

    .line 1717
    .line 1718
    .line 1719
    invoke-virtual {v0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v0

    .line 1723
    filled-new-array {v10, v9, v0}, [Ljava/lang/String;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v0

    .line 1727
    move-object v15, v0

    .line 1728
    check-cast v15, [Ljava/lang/CharSequence;

    .line 1729
    .line 1730
    new-instance v0, Lׅ/k31;

    .line 1731
    .line 1732
    invoke-direct {v0, v7, v8}, Lׅ/k31;-><init>([ZI)V

    .line 1733
    .line 1734
    .line 1735
    const/16 v16, 0x0

    .line 1736
    .line 1737
    const/16 v18, 0x0

    .line 1738
    .line 1739
    move-object/from16 v19, v0

    .line 1740
    .line 1741
    move-object/from16 v17, v7

    .line 1742
    .line 1743
    invoke-virtual/range {v13 .. v19}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMultiChoiceItems([Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[Z[ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1744
    .line 1745
    .line 1746
    move-result-object v0

    .line 1747
    invoke-virtual {v0, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1748
    .line 1749
    .line 1750
    move-result-object v0

    .line 1751
    invoke-virtual {v0, v6}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setListHeightSmall(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1752
    .line 1753
    .line 1754
    move-result-object v0

    .line 1755
    new-instance v5, Lׅ/l31;

    .line 1756
    .line 1757
    invoke-direct {v5, v1, v7, v3, v2}, Lׅ/l31;-><init>(Lׅ/p31;[ZLandroid/net/Uri;Ljava/lang/String;)V

    .line 1758
    .line 1759
    .line 1760
    invoke-virtual {v0, v4, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1761
    .line 1762
    .line 1763
    move-result-object v0

    .line 1764
    invoke-virtual {v0, v12, v9}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v0

    .line 1768
    invoke-virtual {v0, v6}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v0

    .line 1772
    invoke-virtual {v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 1773
    .line 1774
    .line 1775
    return-void

    .line 1776
    :cond_6f
    const v2, 0x7f0d0228

    .line 1777
    .line 1778
    .line 1779
    if-ne v0, v2, :cond_71

    .line 1780
    .line 1781
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1782
    .line 1783
    if-nez v0, :cond_70

    .line 1784
    .line 1785
    goto/16 :goto_26

    .line 1786
    .line 1787
    :cond_70
    invoke-virtual {v0}, Lׅ/sd;->a()Lׅ/ci1;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v2

    .line 1791
    iget-object v3, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1792
    .line 1793
    iget v3, v3, Lcom/auris/widget/list/PowerList;->A:I

    .line 1794
    .line 1795
    if-eq v3, v6, :cond_a2

    .line 1796
    .line 1797
    instance-of v2, v2, Lׅ/ch1;

    .line 1798
    .line 1799
    if-eqz v2, :cond_a2

    .line 1800
    .line 1801
    iget-object v2, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1802
    .line 1803
    invoke-static {v2, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1804
    .line 1805
    .line 1806
    move-result-object v2

    .line 1807
    const/4 v4, 0x0

    .line 1808
    iget-object v5, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 1809
    .line 1810
    move-object v0, v2

    .line 1811
    const v2, 0x7f0d0229

    .line 1812
    .line 1813
    .line 1814
    const/4 v3, 0x0

    .line 1815
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1816
    .line 1817
    .line 1818
    return-void

    .line 1819
    :cond_71
    const v2, 0x7f0d0380

    .line 1820
    .line 1821
    .line 1822
    if-ne v0, v2, :cond_73

    .line 1823
    .line 1824
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1825
    .line 1826
    if-nez v0, :cond_72

    .line 1827
    .line 1828
    goto/16 :goto_26

    .line 1829
    .line 1830
    :cond_72
    invoke-virtual {v0}, Lׅ/sd;->a()Lׅ/ci1;

    .line 1831
    .line 1832
    .line 1833
    move-result-object v2

    .line 1834
    iget-object v3, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1835
    .line 1836
    iget v3, v3, Lcom/auris/widget/list/PowerList;->A:I

    .line 1837
    .line 1838
    if-eq v3, v6, :cond_a2

    .line 1839
    .line 1840
    instance-of v2, v2, Lׅ/ch1;

    .line 1841
    .line 1842
    if-eqz v2, :cond_a2

    .line 1843
    .line 1844
    iget-object v2, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1845
    .line 1846
    invoke-static {v2, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1847
    .line 1848
    .line 1849
    move-result-object v2

    .line 1850
    const/4 v4, 0x0

    .line 1851
    iget-object v5, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 1852
    .line 1853
    move-object v0, v2

    .line 1854
    const v2, 0x7f0d0388

    .line 1855
    .line 1856
    .line 1857
    const/4 v3, 0x0

    .line 1858
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1859
    .line 1860
    .line 1861
    return-void

    .line 1862
    :cond_73
    const v2, 0x7f0d0075

    .line 1863
    .line 1864
    .line 1865
    if-ne v0, v2, :cond_78

    .line 1866
    .line 1867
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 1868
    .line 1869
    if-nez v0, :cond_74

    .line 1870
    .line 1871
    goto/16 :goto_26

    .line 1872
    .line 1873
    :cond_74
    iget-object v2, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1874
    .line 1875
    iget-object v2, v2, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 1876
    .line 1877
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v2

    .line 1881
    instance-of v2, v2, Lׅ/lj0;

    .line 1882
    .line 1883
    if-eqz v2, :cond_75

    .line 1884
    .line 1885
    instance-of v2, v0, Lׅ/g31;

    .line 1886
    .line 1887
    if-eqz v2, :cond_75

    .line 1888
    .line 1889
    move-object v2, v0

    .line 1890
    check-cast v2, Lׅ/g31;

    .line 1891
    .line 1892
    invoke-interface {v2}, Lׅ/g31;->x()J

    .line 1893
    .line 1894
    .line 1895
    move-result-wide v2

    .line 1896
    cmp-long v4, v2, v14

    .line 1897
    .line 1898
    if-eqz v4, :cond_77

    .line 1899
    .line 1900
    new-array v4, v6, [J

    .line 1901
    .line 1902
    aput-wide v2, v4, v8

    .line 1903
    .line 1904
    invoke-virtual {v0, v5, v4}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1905
    .line 1906
    .line 1907
    move-result-object v9

    .line 1908
    goto :goto_18

    .line 1909
    :cond_75
    iget-object v2, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1910
    .line 1911
    iget v3, v2, Lcom/auris/widget/list/PowerList;->A:I

    .line 1912
    .line 1913
    if-ne v3, v6, :cond_77

    .line 1914
    .line 1915
    iget-object v2, v2, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1916
    .line 1917
    iget v3, v2, Lׅ/jp1;->B:I

    .line 1918
    .line 1919
    if-lez v3, :cond_77

    .line 1920
    .line 1921
    invoke-virtual {v2}, Lׅ/jp1;->X()[J

    .line 1922
    .line 1923
    .line 1924
    move-result-object v2

    .line 1925
    if-eqz v2, :cond_a2

    .line 1926
    .line 1927
    array-length v3, v2

    .line 1928
    if-nez v3, :cond_76

    .line 1929
    .line 1930
    goto/16 :goto_26

    .line 1931
    .line 1932
    :cond_76
    invoke-virtual {v0, v5, v2}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1933
    .line 1934
    .line 1935
    move-result-object v9

    .line 1936
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 1937
    .line 1938
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 1939
    .line 1940
    invoke-virtual {v0, v6}, Lׅ/jp1;->х(Z)V

    .line 1941
    .line 1942
    .line 1943
    :cond_77
    :goto_18
    if-eqz v9, :cond_a2

    .line 1944
    .line 1945
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 1946
    .line 1947
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 1948
    .line 1949
    .line 1950
    move-result-object v0

    .line 1951
    const-class v2, Lcom/auris/audioplayer/dialogs/PlaylistSelectActivity;

    .line 1952
    .line 1953
    new-instance v3, Lcom/auris/audioplayer/rest/library/UriAndIdsCookie;

    .line 1954
    .line 1955
    sget-object v4, Lׅ/p52;->В:Lׅ/p52;

    .line 1956
    .line 1957
    monitor-enter v4

    .line 1958
    :try_start_0
    sput-object v9, Lׅ/p52;->А:Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1959
    .line 1960
    sget-wide v6, Lׅ/p52;->B:J

    .line 1961
    .line 1962
    const-wide/16 v8, 0x1

    .line 1963
    .line 1964
    add-long/2addr v6, v8

    .line 1965
    sput-wide v6, Lׅ/p52;->B:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1966
    .line 1967
    monitor-exit v4

    .line 1968
    invoke-direct {v3, v6, v7}, Lcom/auris/audioplayer/rest/library/UriAndIdsCookie;-><init>(J)V

    .line 1969
    .line 1970
    .line 1971
    invoke-static {v0, v2, v5, v3}, Lcom/auris/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 1972
    .line 1973
    .line 1974
    return-void

    .line 1975
    :catchall_0
    move-exception v0

    .line 1976
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1977
    throw v0

    .line 1978
    :cond_78
    const v2, 0x7f0d0175

    .line 1979
    .line 1980
    .line 1981
    if-ne v0, v2, :cond_79

    .line 1982
    .line 1983
    invoke-virtual {v1, v5}, Lׅ/p31;->y(Z)V

    .line 1984
    .line 1985
    .line 1986
    return-void

    .line 1987
    :cond_79
    const v2, 0x7f0d0422

    .line 1988
    .line 1989
    .line 1990
    if-ne v0, v2, :cond_7a

    .line 1991
    .line 1992
    invoke-virtual {v1, v6}, Lׅ/p31;->y(Z)V

    .line 1993
    .line 1994
    .line 1995
    return-void

    .line 1996
    :cond_7a
    const v2, 0x7f0d007a

    .line 1997
    .line 1998
    .line 1999
    if-ne v0, v2, :cond_7f

    .line 2000
    .line 2001
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2002
    .line 2003
    instance-of v2, v0, Lׅ/e31;

    .line 2004
    .line 2005
    if-eqz v2, :cond_a2

    .line 2006
    .line 2007
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 2008
    .line 2009
    if-nez v2, :cond_a2

    .line 2010
    .line 2011
    check-cast v0, Lׅ/e31;

    .line 2012
    .line 2013
    instance-of v2, v7, Ljava/lang/Long;

    .line 2014
    .line 2015
    if-eqz v2, :cond_7b

    .line 2016
    .line 2017
    move-object v2, v7

    .line 2018
    check-cast v2, Ljava/lang/Number;

    .line 2019
    .line 2020
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 2021
    .line 2022
    .line 2023
    move-result-wide v2

    .line 2024
    goto :goto_19

    .line 2025
    :cond_7b
    move-wide v2, v14

    .line 2026
    :goto_19
    check-cast v0, Lׅ/sd;

    .line 2027
    .line 2028
    iget-object v4, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 2029
    .line 2030
    if-eqz v4, :cond_7e

    .line 2031
    .line 2032
    invoke-virtual {v4}, Lׅ/z22;->p()Z

    .line 2033
    .line 2034
    .line 2035
    move-result v5

    .line 2036
    if-eqz v5, :cond_7c

    .line 2037
    .line 2038
    goto :goto_1c

    .line 2039
    :cond_7c
    iget-object v0, v0, Lׅ/sd;->K:Lׅ/mg1;

    .line 2040
    .line 2041
    invoke-virtual {v0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 2042
    .line 2043
    .line 2044
    move-result-object v5

    .line 2045
    cmp-long v0, v2, v14

    .line 2046
    .line 2047
    if-eqz v0, :cond_7d

    .line 2048
    .line 2049
    :goto_1a
    move-wide v6, v2

    .line 2050
    goto :goto_1b

    .line 2051
    :cond_7d
    iget-wide v2, v4, Lׅ/z22;->A:J

    .line 2052
    .line 2053
    goto :goto_1a

    .line 2054
    :goto_1b
    const-wide/16 v8, 0x0

    .line 2055
    .line 2056
    const/4 v10, -0x1

    .line 2057
    invoke-virtual/range {v5 .. v10}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 2058
    .line 2059
    .line 2060
    move-result-object v0

    .line 2061
    iget-wide v2, v4, Lׅ/z22;->В:J

    .line 2062
    .line 2063
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2064
    .line 2065
    .line 2066
    move-result-object v2

    .line 2067
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v0

    .line 2071
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2072
    .line 2073
    .line 2074
    move-result-object v9

    .line 2075
    :cond_7e
    :goto_1c
    move-object v2, v9

    .line 2076
    if-eqz v2, :cond_a2

    .line 2077
    .line 2078
    const/4 v5, -0x1

    .line 2079
    const/4 v6, 0x1

    .line 2080
    const/4 v3, 0x1

    .line 2081
    const/4 v4, 0x0

    .line 2082
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 2083
    .line 2084
    .line 2085
    return-void

    .line 2086
    :cond_7f
    const v2, 0x7f0d007b

    .line 2087
    .line 2088
    .line 2089
    if-ne v0, v2, :cond_82

    .line 2090
    .line 2091
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2092
    .line 2093
    instance-of v2, v0, Lׅ/e31;

    .line 2094
    .line 2095
    if-eqz v2, :cond_a2

    .line 2096
    .line 2097
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 2098
    .line 2099
    if-nez v2, :cond_a2

    .line 2100
    .line 2101
    check-cast v0, Lׅ/e31;

    .line 2102
    .line 2103
    check-cast v0, Lׅ/sd;

    .line 2104
    .line 2105
    iget-object v2, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 2106
    .line 2107
    if-eqz v2, :cond_81

    .line 2108
    .line 2109
    invoke-virtual {v2}, Lׅ/z22;->p()Z

    .line 2110
    .line 2111
    .line 2112
    move-result v3

    .line 2113
    if-eqz v3, :cond_80

    .line 2114
    .line 2115
    goto :goto_1d

    .line 2116
    :cond_80
    iget-object v0, v0, Lׅ/sd;->K:Lׅ/mg1;

    .line 2117
    .line 2118
    invoke-virtual {v0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v3

    .line 2122
    iget-wide v4, v2, Lׅ/z22;->Х:J

    .line 2123
    .line 2124
    const-wide/16 v6, 0x0

    .line 2125
    .line 2126
    const/4 v8, -0x1

    .line 2127
    invoke-virtual/range {v3 .. v8}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 2128
    .line 2129
    .line 2130
    move-result-object v0

    .line 2131
    iget-wide v2, v2, Lׅ/z22;->В:J

    .line 2132
    .line 2133
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2134
    .line 2135
    .line 2136
    move-result-object v2

    .line 2137
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2138
    .line 2139
    .line 2140
    move-result-object v0

    .line 2141
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2142
    .line 2143
    .line 2144
    move-result-object v9

    .line 2145
    :cond_81
    :goto_1d
    move-object v2, v9

    .line 2146
    if-eqz v2, :cond_a2

    .line 2147
    .line 2148
    const/4 v5, -0x1

    .line 2149
    const/4 v6, 0x1

    .line 2150
    const/4 v3, 0x1

    .line 2151
    const/4 v4, 0x0

    .line 2152
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 2153
    .line 2154
    .line 2155
    return-void

    .line 2156
    :cond_82
    const v2, 0x7f0d007c

    .line 2157
    .line 2158
    .line 2159
    if-ne v0, v2, :cond_86

    .line 2160
    .line 2161
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2162
    .line 2163
    instance-of v2, v0, Lׅ/e31;

    .line 2164
    .line 2165
    if-eqz v2, :cond_a2

    .line 2166
    .line 2167
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 2168
    .line 2169
    if-nez v2, :cond_a2

    .line 2170
    .line 2171
    check-cast v0, Lׅ/e31;

    .line 2172
    .line 2173
    check-cast v0, Lׅ/sd;

    .line 2174
    .line 2175
    iget-object v2, v0, Lׅ/sd;->K:Lׅ/mg1;

    .line 2176
    .line 2177
    iget-object v0, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 2178
    .line 2179
    if-eqz v0, :cond_84

    .line 2180
    .line 2181
    iget-wide v3, v0, Lׅ/z22;->В:J

    .line 2182
    .line 2183
    invoke-virtual {v0}, Lׅ/z22;->p()Z

    .line 2184
    .line 2185
    .line 2186
    move-result v5

    .line 2187
    if-eqz v5, :cond_83

    .line 2188
    .line 2189
    goto :goto_1e

    .line 2190
    :cond_83
    sget-object v5, Lׅ/b40;->H0:Lׅ/ti0;

    .line 2191
    .line 2192
    iget v5, v5, Lׅ/qg0;->А:I

    .line 2193
    .line 2194
    and-int/lit8 v5, v5, 0x4

    .line 2195
    .line 2196
    if-eqz v5, :cond_85

    .line 2197
    .line 2198
    sget-object v5, Lׅ/b40;->J0:Lׅ/xu1;

    .line 2199
    .line 2200
    iget-boolean v5, v5, Lׅ/ih;->А:Z

    .line 2201
    .line 2202
    if-nez v5, :cond_85

    .line 2203
    .line 2204
    invoke-virtual {v2}, Lׅ/mg1;->getFoldersHier()Lׅ/cg1;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v6

    .line 2208
    iget-wide v7, v0, Lׅ/z22;->А:J

    .line 2209
    .line 2210
    const-wide/16 v9, 0x0

    .line 2211
    .line 2212
    const/4 v11, -0x1

    .line 2213
    invoke-virtual/range {v6 .. v11}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 2214
    .line 2215
    .line 2216
    move-result-object v0

    .line 2217
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2218
    .line 2219
    .line 2220
    move-result-object v2

    .line 2221
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2222
    .line 2223
    .line 2224
    move-result-object v0

    .line 2225
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2226
    .line 2227
    .line 2228
    move-result-object v9

    .line 2229
    :cond_84
    :goto_1e
    move-object v2, v9

    .line 2230
    goto :goto_1f

    .line 2231
    :cond_85
    invoke-virtual {v2}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 2232
    .line 2233
    .line 2234
    move-result-object v10

    .line 2235
    iget-wide v11, v0, Lׅ/z22;->А:J

    .line 2236
    .line 2237
    const-wide/16 v13, 0x0

    .line 2238
    .line 2239
    const/4 v15, -0x1

    .line 2240
    invoke-virtual/range {v10 .. v15}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 2241
    .line 2242
    .line 2243
    move-result-object v0

    .line 2244
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2245
    .line 2246
    .line 2247
    move-result-object v2

    .line 2248
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2249
    .line 2250
    .line 2251
    move-result-object v0

    .line 2252
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2253
    .line 2254
    .line 2255
    move-result-object v9

    .line 2256
    goto :goto_1e

    .line 2257
    :goto_1f
    if-eqz v2, :cond_a2

    .line 2258
    .line 2259
    const/4 v5, -0x1

    .line 2260
    const/4 v6, 0x1

    .line 2261
    const/4 v3, 0x1

    .line 2262
    const/4 v4, 0x0

    .line 2263
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 2264
    .line 2265
    .line 2266
    return-void

    .line 2267
    :cond_86
    const v2, 0x7f0d007d

    .line 2268
    .line 2269
    .line 2270
    if-ne v0, v2, :cond_89

    .line 2271
    .line 2272
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2273
    .line 2274
    instance-of v2, v0, Lׅ/e31;

    .line 2275
    .line 2276
    if-eqz v2, :cond_a2

    .line 2277
    .line 2278
    iget-object v2, v1, Lׅ/p31;->O:Lׅ/sd;

    .line 2279
    .line 2280
    if-nez v2, :cond_a2

    .line 2281
    .line 2282
    instance-of v2, v7, Ljava/lang/Long;

    .line 2283
    .line 2284
    if-eqz v2, :cond_a2

    .line 2285
    .line 2286
    check-cast v0, Lׅ/e31;

    .line 2287
    .line 2288
    move-object v2, v7

    .line 2289
    check-cast v2, Ljava/lang/Number;

    .line 2290
    .line 2291
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 2292
    .line 2293
    .line 2294
    move-result-wide v4

    .line 2295
    check-cast v0, Lׅ/sd;

    .line 2296
    .line 2297
    iget-object v2, v0, Lׅ/sd;->C:Lׅ/z22;

    .line 2298
    .line 2299
    if-eqz v2, :cond_88

    .line 2300
    .line 2301
    invoke-virtual {v2}, Lׅ/z22;->p()Z

    .line 2302
    .line 2303
    .line 2304
    move-result v3

    .line 2305
    if-eqz v3, :cond_87

    .line 2306
    .line 2307
    goto :goto_20

    .line 2308
    :cond_87
    iget-object v0, v0, Lׅ/sd;->K:Lׅ/mg1;

    .line 2309
    .line 2310
    invoke-virtual {v0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 2311
    .line 2312
    .line 2313
    move-result-object v3

    .line 2314
    const-wide/16 v6, 0x0

    .line 2315
    .line 2316
    const/4 v8, -0x1

    .line 2317
    invoke-virtual/range {v3 .. v8}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 2318
    .line 2319
    .line 2320
    move-result-object v0

    .line 2321
    iget-wide v2, v2, Lׅ/z22;->В:J

    .line 2322
    .line 2323
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2324
    .line 2325
    .line 2326
    move-result-object v2

    .line 2327
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2328
    .line 2329
    .line 2330
    move-result-object v0

    .line 2331
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2332
    .line 2333
    .line 2334
    move-result-object v9

    .line 2335
    :cond_88
    :goto_20
    move-object v2, v9

    .line 2336
    if-eqz v2, :cond_a2

    .line 2337
    .line 2338
    const/4 v5, -0x1

    .line 2339
    const/4 v6, 0x1

    .line 2340
    const/4 v3, 0x1

    .line 2341
    const/4 v4, 0x0

    .line 2342
    invoke-virtual/range {v1 .. v6}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 2343
    .line 2344
    .line 2345
    return-void

    .line 2346
    :cond_89
    const v2, 0x7f0d0307

    .line 2347
    .line 2348
    .line 2349
    if-ne v0, v2, :cond_8b

    .line 2350
    .line 2351
    if-ne v3, v6, :cond_8a

    .line 2352
    .line 2353
    const/4 v4, 0x1

    .line 2354
    goto :goto_21

    .line 2355
    :cond_8a
    const/4 v4, 0x0

    .line 2356
    :goto_21
    iput-boolean v4, v1, Lׅ/p31;->G:Z

    .line 2357
    .line 2358
    return-void

    .line 2359
    :cond_8b
    const v2, 0x7f0d022f

    .line 2360
    .line 2361
    .line 2362
    if-ne v0, v2, :cond_8e

    .line 2363
    .line 2364
    instance-of v0, v7, Ljava/lang/Long;

    .line 2365
    .line 2366
    if-eqz v0, :cond_a2

    .line 2367
    .line 2368
    move-object v0, v7

    .line 2369
    check-cast v0, Ljava/lang/Number;

    .line 2370
    .line 2371
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 2372
    .line 2373
    .line 2374
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 2375
    .line 2376
    .line 2377
    move-result-wide v4

    .line 2378
    iget-object v0, v1, Lׅ/p31;->w:Lׅ/xn0;

    .line 2379
    .line 2380
    if-ne v3, v11, :cond_8c

    .line 2381
    .line 2382
    goto :goto_22

    .line 2383
    :cond_8c
    invoke-virtual {v0, v4, v5}, Lׅ/xn0;->B(J)Ljava/lang/Object;

    .line 2384
    .line 2385
    .line 2386
    move-result-object v2

    .line 2387
    check-cast v2, Lׅ/mh0;

    .line 2388
    .line 2389
    if-nez v2, :cond_8d

    .line 2390
    .line 2391
    new-instance v2, Lׅ/mh0;

    .line 2392
    .line 2393
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 2394
    .line 2395
    .line 2396
    invoke-virtual {v0, v4, v5, v2}, Lׅ/xn0;->Х(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2397
    .line 2398
    .line 2399
    :cond_8d
    iget v0, v2, Lׅ/mh0;->В:I

    .line 2400
    .line 2401
    and-int/lit8 v0, v0, -0x8

    .line 2402
    .line 2403
    and-int/lit8 v3, v3, 0x7

    .line 2404
    .line 2405
    or-int/2addr v0, v3

    .line 2406
    or-int/lit8 v0, v0, 0x8

    .line 2407
    .line 2408
    iput v0, v2, Lׅ/mh0;->В:I

    .line 2409
    .line 2410
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2411
    .line 2412
    .line 2413
    move-result-wide v2

    .line 2414
    iput-wide v2, v1, Lׅ/p31;->z:J

    .line 2415
    .line 2416
    :goto_22
    invoke-virtual {v1}, Lׅ/p31;->А()V

    .line 2417
    .line 2418
    .line 2419
    return-void

    .line 2420
    :cond_8e
    const v2, 0x7f0d03b9

    .line 2421
    .line 2422
    .line 2423
    if-ne v0, v2, :cond_92

    .line 2424
    .line 2425
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2426
    .line 2427
    instance-of v2, v0, Lׅ/f31;

    .line 2428
    .line 2429
    if-eqz v2, :cond_91

    .line 2430
    .line 2431
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.list.Page.PageTargetedSearchSupport"

    .line 2432
    .line 2433
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2434
    .line 2435
    .line 2436
    check-cast v0, Lׅ/f31;

    .line 2437
    .line 2438
    check-cast v0, Lׅ/pd;

    .line 2439
    .line 2440
    iget-object v2, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2441
    .line 2442
    iget-object v2, v2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 2443
    .line 2444
    instance-of v2, v2, Lׅ/lj1;

    .line 2445
    .line 2446
    if-eqz v2, :cond_90

    .line 2447
    .line 2448
    iget-object v2, v0, Lׅ/sd;->K:Lׅ/mg1;

    .line 2449
    .line 2450
    invoke-virtual {v2}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 2451
    .line 2452
    .line 2453
    move-result-object v2

    .line 2454
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 2455
    .line 2456
    .line 2457
    move-result-object v2

    .line 2458
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2459
    .line 2460
    .line 2461
    move-result-object v2

    .line 2462
    const-string v3, "ste"

    .line 2463
    .line 2464
    iget-object v4, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2465
    .line 2466
    iget-object v4, v4, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 2467
    .line 2468
    invoke-virtual {v4}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2469
    .line 2470
    .line 2471
    move-result-object v4

    .line 2472
    invoke-virtual {v2, v3, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2473
    .line 2474
    .line 2475
    invoke-virtual {v0}, Lׅ/pd;->I0()Ljava/lang/String;

    .line 2476
    .line 2477
    .line 2478
    move-result-object v0

    .line 2479
    if-eqz v0, :cond_8f

    .line 2480
    .line 2481
    const-string v3, "fpt"

    .line 2482
    .line 2483
    invoke-virtual {v2, v3, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2484
    .line 2485
    .line 2486
    :cond_8f
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2487
    .line 2488
    .line 2489
    move-result-object v9

    .line 2490
    :cond_90
    if-eqz v9, :cond_91

    .line 2491
    .line 2492
    invoke-virtual {v1, v6, v9, v6}, Lׅ/p31;->d(ZLandroid/net/Uri;Z)V

    .line 2493
    .line 2494
    .line 2495
    return-void

    .line 2496
    :cond_91
    iget-object v0, v1, Lׅ/p31;->x:Lׅ/mg1;

    .line 2497
    .line 2498
    invoke-virtual {v0}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 2499
    .line 2500
    .line 2501
    move-result-object v0

    .line 2502
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 2503
    .line 2504
    .line 2505
    move-result-object v0

    .line 2506
    invoke-virtual {v1, v6, v0, v8}, Lׅ/p31;->d(ZLandroid/net/Uri;Z)V

    .line 2507
    .line 2508
    .line 2509
    return-void

    .line 2510
    :cond_92
    const v2, 0x7f0d03bc

    .line 2511
    .line 2512
    .line 2513
    if-ne v0, v2, :cond_94

    .line 2514
    .line 2515
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2516
    .line 2517
    instance-of v2, v0, Lׅ/vo1;

    .line 2518
    .line 2519
    if-eqz v2, :cond_a2

    .line 2520
    .line 2521
    check-cast v0, Lׅ/vo1;

    .line 2522
    .line 2523
    invoke-virtual {v0}, Lׅ/vo1;->V0()Z

    .line 2524
    .line 2525
    .line 2526
    move-result v2

    .line 2527
    if-eqz v2, :cond_a2

    .line 2528
    .line 2529
    iget-object v2, v1, Lׅ/p31;->x:Lׅ/mg1;

    .line 2530
    .line 2531
    invoke-virtual {v2}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 2532
    .line 2533
    .line 2534
    move-result-object v2

    .line 2535
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 2536
    .line 2537
    .line 2538
    move-result-object v2

    .line 2539
    iget-object v0, v0, Lׅ/vo1;->k:Ljava/lang/String;

    .line 2540
    .line 2541
    if-nez v0, :cond_93

    .line 2542
    .line 2543
    const-string v0, ""

    .line 2544
    .line 2545
    :cond_93
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2546
    .line 2547
    .line 2548
    move-result-object v2

    .line 2549
    const-string v3, "s"

    .line 2550
    .line 2551
    invoke-virtual {v2, v3, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2552
    .line 2553
    .line 2554
    move-result-object v0

    .line 2555
    const-string v2, "fnst"

    .line 2556
    .line 2557
    const-string v3, "1"

    .line 2558
    .line 2559
    invoke-virtual {v0, v2, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2560
    .line 2561
    .line 2562
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2563
    .line 2564
    .line 2565
    move-result-object v0

    .line 2566
    iget-object v8, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2567
    .line 2568
    iget-object v7, v8, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 2569
    .line 2570
    const/4 v11, 0x0

    .line 2571
    const/4 v12, 0x0

    .line 2572
    const v9, 0x7f0d04ef

    .line 2573
    .line 2574
    .line 2575
    const/4 v10, 0x0

    .line 2576
    invoke-interface/range {v7 .. v12}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 2577
    .line 2578
    .line 2579
    invoke-virtual {v1, v6, v0, v5}, Lׅ/p31;->d(ZLandroid/net/Uri;Z)V

    .line 2580
    .line 2581
    .line 2582
    return-void

    .line 2583
    :cond_94
    const v2, 0x7f0d03cd

    .line 2584
    .line 2585
    .line 2586
    if-ne v0, v2, :cond_96

    .line 2587
    .line 2588
    const-string v0, "dialog_edit_field"

    .line 2589
    .line 2590
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2591
    .line 2592
    instance-of v3, v2, Lׅ/x21;

    .line 2593
    .line 2594
    if-eqz v3, :cond_a2

    .line 2595
    .line 2596
    check-cast v2, Lׅ/x21;

    .line 2597
    .line 2598
    check-cast v2, Lׅ/g32;

    .line 2599
    .line 2600
    iget-object v3, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 2601
    .line 2602
    iget-object v3, v3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 2603
    .line 2604
    instance-of v3, v3, Lׅ/pg1;

    .line 2605
    .line 2606
    if-eqz v3, :cond_a2

    .line 2607
    .line 2608
    iget-object v10, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 2609
    .line 2610
    new-instance v15, Landroid/os/Bundle;

    .line 2611
    .line 2612
    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    .line 2613
    .line 2614
    .line 2615
    const-string v3, "dialog_title"

    .line 2616
    .line 2617
    const v6, 0x7f080042

    .line 2618
    .line 2619
    .line 2620
    invoke-virtual {v10, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2621
    .line 2622
    .line 2623
    move-result-object v6

    .line 2624
    invoke-virtual {v15, v3, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 2625
    .line 2626
    .line 2627
    const-string v3, "dialog_default_text"

    .line 2628
    .line 2629
    const-string v6, "http://"

    .line 2630
    .line 2631
    invoke-virtual {v15, v3, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 2632
    .line 2633
    .line 2634
    const-string v3, "dialog_text_regex"

    .line 2635
    .line 2636
    const-string v6, "^http[s]?://[\\w\\d.-]{2,}.*"

    .line 2637
    .line 2638
    invoke-virtual {v15, v3, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 2639
    .line 2640
    .line 2641
    const-string v3, "dialog_check_exists"

    .line 2642
    .line 2643
    invoke-virtual {v15, v3, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 2644
    .line 2645
    .line 2646
    const-string v3, "dialog_default_text_versioning"

    .line 2647
    .line 2648
    invoke-virtual {v15, v3, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 2649
    .line 2650
    .line 2651
    const-string v3, "dialog_ok_button"

    .line 2652
    .line 2653
    invoke-virtual {v10, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2654
    .line 2655
    .line 2656
    move-result-object v4

    .line 2657
    invoke-virtual {v15, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 2658
    .line 2659
    .line 2660
    const-string v3, "dialog_input_type"

    .line 2661
    .line 2662
    const/16 v4, 0x10

    .line 2663
    .line 2664
    invoke-virtual {v15, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 2665
    .line 2666
    .line 2667
    iget-object v3, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 2668
    .line 2669
    iget-object v3, v3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 2670
    .line 2671
    instance-of v4, v3, Lׅ/pg1;

    .line 2672
    .line 2673
    if-eqz v4, :cond_95

    .line 2674
    .line 2675
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestEntityAddUrlSupport"

    .line 2676
    .line 2677
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2678
    .line 2679
    .line 2680
    check-cast v3, Lׅ/pg1;

    .line 2681
    .line 2682
    invoke-interface {v3}, Lׅ/pg1;->I0()Ljava/lang/String;

    .line 2683
    .line 2684
    .line 2685
    move-result-object v3

    .line 2686
    invoke-virtual {v15, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 2687
    .line 2688
    .line 2689
    iget-object v2, v2, Lׅ/sd;->H:Lׅ/tj1;

    .line 2690
    .line 2691
    iget-object v9, v2, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 2692
    .line 2693
    :cond_95
    move-object v12, v9

    .line 2694
    if-eqz v12, :cond_a2

    .line 2695
    .line 2696
    invoke-virtual {v15, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 2697
    .line 2698
    .line 2699
    move-result v0

    .line 2700
    if-eqz v0, :cond_a2

    .line 2701
    .line 2702
    new-instance v14, Landroid/content/ContentValues;

    .line 2703
    .line 2704
    invoke-direct {v14}, Landroid/content/ContentValues;-><init>()V

    .line 2705
    .line 2706
    .line 2707
    new-instance v11, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2708
    .line 2709
    sget-object v13, Lׅ/rx1;->X:[J

    .line 2710
    .line 2711
    const/16 v16, 0x10

    .line 2712
    .line 2713
    invoke-direct/range {v11 .. v16}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 2714
    .line 2715
    .line 2716
    const-string v0, "dialogs.EditNameActivity"

    .line 2717
    .line 2718
    const/4 v15, 0x0

    .line 2719
    const/16 v16, 0x0

    .line 2720
    .line 2721
    const/4 v12, 0x0

    .line 2722
    const/4 v13, 0x0

    .line 2723
    move-object v14, v11

    .line 2724
    move-object v11, v0

    .line 2725
    invoke-static/range {v10 .. v16}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 2726
    .line 2727
    .line 2728
    return-void

    .line 2729
    :cond_96
    const v2, 0x7f0d03f1

    .line 2730
    .line 2731
    .line 2732
    if-ne v0, v2, :cond_98

    .line 2733
    .line 2734
    iget-object v0, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2735
    .line 2736
    instance-of v2, v0, Lׅ/af;

    .line 2737
    .line 2738
    if-eqz v2, :cond_97

    .line 2739
    .line 2740
    check-cast v0, Lׅ/af;

    .line 2741
    .line 2742
    iget-object v0, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2743
    .line 2744
    iget-object v9, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 2745
    .line 2746
    :cond_97
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 2747
    .line 2748
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2749
    .line 2750
    .line 2751
    move-result-object v0

    .line 2752
    new-array v5, v10, [Ljava/lang/Object;

    .line 2753
    .line 2754
    aput-object v9, v5, v8

    .line 2755
    .line 2756
    aput-object v7, v5, v6

    .line 2757
    .line 2758
    const v2, 0x7f0d03f2

    .line 2759
    .line 2760
    .line 2761
    move/from16 v4, p4

    .line 2762
    .line 2763
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 2764
    .line 2765
    .line 2766
    return-void

    .line 2767
    :cond_98
    const v2, 0x7f0d0466

    .line 2768
    .line 2769
    .line 2770
    if-ne v0, v2, :cond_9d

    .line 2771
    .line 2772
    iget-object v0, v1, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2773
    .line 2774
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2775
    .line 2776
    if-nez v2, :cond_99

    .line 2777
    .line 2778
    goto/16 :goto_26

    .line 2779
    .line 2780
    :cond_99
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 2781
    .line 2782
    invoke-virtual {v3}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 2783
    .line 2784
    .line 2785
    move-result-object v3

    .line 2786
    instance-of v3, v3, Lׅ/lj0;

    .line 2787
    .line 2788
    if-eqz v3, :cond_9a

    .line 2789
    .line 2790
    instance-of v3, v2, Lׅ/g31;

    .line 2791
    .line 2792
    if-eqz v3, :cond_9a

    .line 2793
    .line 2794
    move-object v0, v2

    .line 2795
    check-cast v0, Lׅ/g31;

    .line 2796
    .line 2797
    invoke-interface {v0}, Lׅ/g31;->x()J

    .line 2798
    .line 2799
    .line 2800
    move-result-wide v3

    .line 2801
    cmp-long v0, v3, v14

    .line 2802
    .line 2803
    if-eqz v0, :cond_9c

    .line 2804
    .line 2805
    new-array v0, v6, [J

    .line 2806
    .line 2807
    aput-wide v3, v0, v8

    .line 2808
    .line 2809
    invoke-virtual {v2, v5, v0}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2810
    .line 2811
    .line 2812
    move-result-object v9

    .line 2813
    goto :goto_23

    .line 2814
    :cond_9a
    iget v3, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 2815
    .line 2816
    if-ne v3, v6, :cond_9c

    .line 2817
    .line 2818
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 2819
    .line 2820
    iget v4, v3, Lׅ/jp1;->B:I

    .line 2821
    .line 2822
    if-lez v4, :cond_9c

    .line 2823
    .line 2824
    invoke-virtual {v3}, Lׅ/jp1;->X()[J

    .line 2825
    .line 2826
    .line 2827
    move-result-object v3

    .line 2828
    if-eqz v3, :cond_a2

    .line 2829
    .line 2830
    array-length v4, v3

    .line 2831
    if-nez v4, :cond_9b

    .line 2832
    .line 2833
    goto/16 :goto_26

    .line 2834
    .line 2835
    :cond_9b
    invoke-virtual {v2, v5, v3}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2836
    .line 2837
    .line 2838
    move-result-object v9

    .line 2839
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 2840
    .line 2841
    invoke-virtual {v0, v6}, Lׅ/jp1;->х(Z)V

    .line 2842
    .line 2843
    .line 2844
    :cond_9c
    :goto_23
    if-eqz v9, :cond_a2

    .line 2845
    .line 2846
    iget-object v0, v1, Lׅ/p31;->B:Landroid/content/Context;

    .line 2847
    .line 2848
    invoke-static {v0, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2849
    .line 2850
    .line 2851
    move-result-object v0

    .line 2852
    const v2, 0x7f0d0467

    .line 2853
    .line 2854
    .line 2855
    invoke-interface {v0, v2, v5, v5, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2856
    .line 2857
    .line 2858
    return-void

    .line 2859
    :cond_9d
    const v2, 0x7f0d052b

    .line 2860
    .line 2861
    .line 2862
    if-ne v0, v2, :cond_a2

    .line 2863
    .line 2864
    if-ne v3, v6, :cond_9e

    .line 2865
    .line 2866
    const/4 v4, 0x1

    .line 2867
    goto :goto_24

    .line 2868
    :cond_9e
    const/4 v4, 0x0

    .line 2869
    :goto_24
    iget-object v0, v1, Lׅ/p31;->o:Lׅ/С;

    .line 2870
    .line 2871
    iget-object v2, v1, Lׅ/p31;->о:Lׅ/sd;

    .line 2872
    .line 2873
    if-ne v2, v0, :cond_a2

    .line 2874
    .line 2875
    if-eqz v0, :cond_a2

    .line 2876
    .line 2877
    if-eqz v4, :cond_9f

    .line 2878
    .line 2879
    invoke-virtual {v0}, Lׅ/С;->B0()Z

    .line 2880
    .line 2881
    .line 2882
    move-result v2

    .line 2883
    if-eqz v2, :cond_9f

    .line 2884
    .line 2885
    goto :goto_26

    .line 2886
    :cond_9f
    new-instance v2, Lׅ/О;

    .line 2887
    .line 2888
    invoke-direct {v2, v8, v0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 2889
    .line 2890
    .line 2891
    iget-object v3, v0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2892
    .line 2893
    check-cast v3, Lׅ/P;

    .line 2894
    .line 2895
    iget v3, v3, Lׅ/P;->n:F

    .line 2896
    .line 2897
    const v4, 0x3c23d70a    # 0.01f

    .line 2898
    .line 2899
    .line 2900
    cmpl-float v4, v3, v4

    .line 2901
    .line 2902
    if-gtz v4, :cond_a1

    .line 2903
    .line 2904
    const v4, -0x43dc28f6    # -0.01f

    .line 2905
    .line 2906
    .line 2907
    cmpg-float v3, v3, v4

    .line 2908
    .line 2909
    if-gez v3, :cond_a0

    .line 2910
    .line 2911
    goto :goto_25

    .line 2912
    :cond_a0
    invoke-virtual {v2}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 2913
    .line 2914
    .line 2915
    return-void

    .line 2916
    :cond_a1
    :goto_25
    iget-object v3, v0, Lׅ/sd;->p:Lׅ/c81;

    .line 2917
    .line 2918
    check-cast v3, Lׅ/a0;

    .line 2919
    .line 2920
    const-string v4, "null cannot be cast to non-null type com.auris.widget.base.PowerTouchHandler.TouchScrollerSupport"

    .line 2921
    .line 2922
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2923
    .line 2924
    .line 2925
    iget-object v3, v3, Lׅ/j0;->B:Lׅ/w71;

    .line 2926
    .line 2927
    invoke-interface {v3}, Lׅ/w71;->f()V

    .line 2928
    .line 2929
    .line 2930
    sget-object v4, Lׅ/q71;->A:Lׅ/q71;

    .line 2931
    .line 2932
    invoke-interface {v3, v4}, Lׅ/w71;->А(Lׅ/q71;)V

    .line 2933
    .line 2934
    .line 2935
    iget-object v0, v0, Lׅ/sd;->B:Lׅ/h31;

    .line 2936
    .line 2937
    invoke-interface {v0}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 2938
    .line 2939
    .line 2940
    move-result-object v0

    .line 2941
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 2942
    .line 2943
    new-instance v3, Lׅ/Н;

    .line 2944
    .line 2945
    invoke-direct {v3, v6, v2}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 2946
    .line 2947
    .line 2948
    const-wide/16 v4, 0x64

    .line 2949
    .line 2950
    invoke-virtual {v0, v3, v4, v5}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 2951
    .line 2952
    .line 2953
    :cond_a2
    :goto_26
    return-void

    .line 2954
    nop

    :array_0
    .array-data 8
        0x0
        -0x1
    .end array-data

    :array_1
    .array-data 8
        0x0
        -0x1
    .end array-data

    :array_2
    .array-data 8
        0x0
        -0x1
    .end array-data

    :array_3
    .array-data 8
        0x0
        -0x1
    .end array-data

    :array_4
    .array-data 8
        0x0
        -0x1
    .end array-data

    :array_5
    .array-data 1
        0x1t
        0x1t
        0x0t
    .end array-data
.end method

.method public final p(Lׅ/sd;)V
    .locals 6

    .line 1
    instance-of v0, p1, Lׅ/С;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/p31;->o:Lׅ/С;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    if-eq v0, p1, :cond_0

    .line 13
    .line 14
    iget-object v3, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 15
    .line 16
    if-eq v0, v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2, v0, v1}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/С;->j0()V

    .line 22
    .line 23
    .line 24
    :cond_0
    move-object v0, p1

    .line 25
    check-cast v0, Lׅ/С;

    .line 26
    .line 27
    iput-object v0, p0, Lׅ/p31;->o:Lׅ/С;

    .line 28
    .line 29
    invoke-virtual {v2, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v2, p1, v1}, Lׅ/oy;->A(Ljava/lang/Object;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v2, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    iget v0, v2, Lׅ/oy;->A:I

    .line 43
    .line 44
    const/4 v3, 0x5

    .line 45
    if-le v0, v3, :cond_4

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    :goto_1
    if-ge v3, v0, :cond_4

    .line 49
    .line 50
    iget-object v4, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v4, [Lׅ/sd;

    .line 53
    .line 54
    aget-object v4, v4, v3

    .line 55
    .line 56
    if-eqz v4, :cond_3

    .line 57
    .line 58
    iget-object v5, p0, Lׅ/p31;->o:Lׅ/С;

    .line 59
    .line 60
    if-eq v4, v5, :cond_3

    .line 61
    .line 62
    iget-object v5, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 63
    .line 64
    if-eq v4, v5, :cond_3

    .line 65
    .line 66
    iget-object v5, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 67
    .line 68
    if-eq v4, v5, :cond_3

    .line 69
    .line 70
    if-eq v4, p1, :cond_3

    .line 71
    .line 72
    invoke-virtual {v2, v4, v1}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Lׅ/sd;->j0()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    return-void
.end method

.method public final x(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iget-object v3, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 11
    .line 12
    iget-object v4, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 13
    .line 14
    if-eqz p1, :cond_5

    .line 15
    .line 16
    iget-object p1, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 17
    .line 18
    iput-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, Lׅ/sd;->a0()V

    .line 23
    .line 24
    .line 25
    iget-boolean v5, p0, Lׅ/p31;->n:Z

    .line 26
    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    instance-of v5, p1, Lׅ/v21;

    .line 30
    .line 31
    if-eqz v5, :cond_2

    .line 32
    .line 33
    move-object v5, p1

    .line 34
    check-cast v5, Lׅ/v21;

    .line 35
    .line 36
    invoke-interface {v5}, Lׅ/v21;->X()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    :cond_1
    invoke-virtual {v3, p1, v2}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/sd;->j0()V

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object p1, v4, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 49
    .line 50
    iget-object p1, p1, Lׅ/x32;->у:Lׅ/k32;

    .line 51
    .line 52
    instance-of p1, p1, Lcom/auris/widget/list/TransType$TransTypeZoomBase;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lׅ/sd;->F()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {p0, v0, p1}, Lׅ/p31;->О(Lׅ/sd;I)V

    .line 61
    .line 62
    .line 63
    :cond_3
    invoke-virtual {v0}, Lׅ/sd;->Y()V

    .line 64
    .line 65
    .line 66
    instance-of p1, v0, Lׅ/z21;

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    move-object p1, v0

    .line 71
    check-cast p1, Lׅ/z21;

    .line 72
    .line 73
    check-cast p1, Lׅ/pd;

    .line 74
    .line 75
    iget-object p1, p1, Lׅ/pd;->j:Landroid/net/Uri;

    .line 76
    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    iget-object p1, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 80
    .line 81
    iget-object p1, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 82
    .line 83
    iput-object p1, p0, Lׅ/p31;->r:Landroid/net/Uri;

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    instance-of p1, v0, Lׅ/С;

    .line 87
    .line 88
    if-eqz p1, :cond_7

    .line 89
    .line 90
    iput-object v1, p0, Lׅ/p31;->r:Landroid/net/Uri;

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    invoke-virtual {v0}, Lׅ/sd;->a0()V

    .line 94
    .line 95
    .line 96
    iget-boolean p1, p0, Lׅ/p31;->n:Z

    .line 97
    .line 98
    if-nez p1, :cond_6

    .line 99
    .line 100
    instance-of p1, v0, Lׅ/v21;

    .line 101
    .line 102
    if-eqz p1, :cond_7

    .line 103
    .line 104
    move-object p1, v0

    .line 105
    check-cast p1, Lׅ/v21;

    .line 106
    .line 107
    invoke-interface {p1}, Lׅ/v21;->X()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_7

    .line 112
    .line 113
    :cond_6
    invoke-virtual {v3, v0, v2}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Lׅ/sd;->j0()V

    .line 117
    .line 118
    .line 119
    :cond_7
    :goto_0
    const/4 p1, 0x0

    .line 120
    iput-boolean p1, p0, Lׅ/p31;->n:Z

    .line 121
    .line 122
    invoke-virtual {p0}, Lׅ/p31;->e()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4}, Lcom/auris/audioplayer/list/ListWidget;->w0()V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public final y(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 11
    .line 12
    invoke-virtual {v3}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    instance-of v3, v3, Lׅ/lj0;

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    iget v0, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    if-ne v0, v3, :cond_3

    .line 25
    .line 26
    iget v0, v1, Lׅ/jp1;->B:I

    .line 27
    .line 28
    if-lez v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/jp1;->X()[J

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    array-length v4, v0

    .line 37
    if-nez v4, :cond_2

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/4 v4, 0x0

    .line 41
    invoke-virtual {v2, v4, v0}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v1, v3}, Lׅ/jp1;->х(Z)V

    .line 46
    .line 47
    .line 48
    :goto_0
    move-object v6, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 v0, 0x0

    .line 51
    goto :goto_0

    .line 52
    :goto_1
    if-eqz v6, :cond_4

    .line 53
    .line 54
    iget-object v0, v6, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 55
    .line 56
    const-string v1, "as_next"

    .line 57
    .line 58
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 59
    .line 60
    .line 61
    sget-object p1, Lׅ/c40;->a0:Lׅ/av1;

    .line 62
    .line 63
    iget v4, p1, Lׅ/qg0;->А:I

    .line 64
    .line 65
    iget-object p1, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 66
    .line 67
    const v0, 0x7f0d0037

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const v3, 0x7f0d007e

    .line 75
    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    move-object v2, p0

    .line 79
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_2
    return-void
.end method

.method public final z0()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/om0;->T:Lׅ/hl0;

    .line 4
    .line 5
    return-object v0
.end method

.method public final А()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, [Lׅ/sd;

    .line 6
    .line 7
    iget v0, v0, Lׅ/oy;->A:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    .line 12
    aget-object v3, v1, v2

    .line 13
    .line 14
    instance-of v4, v3, Lׅ/b31;

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3}, Lׅ/sd;->Q()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    iget-object v4, v3, Lׅ/sd;->р:Lׅ/rj0;

    .line 25
    .line 26
    invoke-virtual {v4}, Lׅ/rj0;->g()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    check-cast v3, Lׅ/b31;

    .line 33
    .line 34
    invoke-interface {v3}, Lׅ/b31;->A()V

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-void
.end method

.method public final К(Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/om0;->k0()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    iget-object v2, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_1
    iget-object v2, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 19
    .line 20
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    instance-of v2, v2, Lׅ/lj0;

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    instance-of v0, v1, Lׅ/g31;

    .line 32
    .line 33
    if-eqz v0, :cond_5

    .line 34
    .line 35
    move-object v0, v1

    .line 36
    check-cast v0, Lׅ/g31;

    .line 37
    .line 38
    invoke-interface {v0}, Lׅ/g31;->x()J

    .line 39
    .line 40
    .line 41
    move-result-wide v6

    .line 42
    const-wide/16 v8, 0x0

    .line 43
    .line 44
    cmp-long v0, v6, v8

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    new-array v0, v3, [J

    .line 49
    .line 50
    aput-wide v6, v0, v5

    .line 51
    .line 52
    invoke-virtual {v1, p1, v0}, Lׅ/sd;->с(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_2
    :goto_0
    const/4 v3, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    iget v2, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 63
    .line 64
    if-ne v2, v3, :cond_5

    .line 65
    .line 66
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 67
    .line 68
    iget v2, v0, Lׅ/jp1;->B:I

    .line 69
    .line 70
    if-lez v2, :cond_5

    .line 71
    .line 72
    invoke-virtual {v0}, Lׅ/jp1;->X()[J

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_9

    .line 77
    .line 78
    array-length v2, v0

    .line 79
    if-nez v2, :cond_4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    invoke-virtual {v1, p1, v0}, Lׅ/sd;->с(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-nez p1, :cond_6

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_5
    move-object p1, v4

    .line 90
    goto :goto_0

    .line 91
    :cond_6
    :goto_1
    if-eqz p1, :cond_9

    .line 92
    .line 93
    iget-object v0, p1, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 94
    .line 95
    const-string v1, "dialog_title"

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_8

    .line 102
    .line 103
    const-string v2, "dialog_message"

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-nez v2, :cond_7

    .line 110
    .line 111
    const-string v2, ""

    .line 112
    .line 113
    :cond_7
    iget-object v6, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 114
    .line 115
    invoke-static {v6, v2, v5, v4, v4}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const-string v7, "dialog_neutral_button"

    .line 120
    .line 121
    invoke-virtual {v0, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    new-instance v8, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 126
    .line 127
    invoke-static {v6}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    check-cast v6, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 132
    .line 133
    invoke-direct {v8, v6}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v8, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    new-instance v1, Lׅ/n31;

    .line 153
    .line 154
    invoke-direct {v1, v3, p0, p1}, Lׅ/n31;-><init>(ZLׅ/p31;Lcom/auris/audioplayer/rest/library/UriAndIds;)V

    .line 155
    .line 156
    .line 157
    const p1, 0x7f080192

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    const v0, 0x7f0800f9

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v0, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    new-instance v0, Lׅ/xf;

    .line 172
    .line 173
    const/16 v1, 0x8

    .line 174
    .line 175
    invoke-direct {v0, v1, p0}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v7, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_8
    new-instance p1, Ljava/lang/AssertionError;

    .line 187
    .line 188
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 189
    .line 190
    .line 191
    throw p1

    .line 192
    :cond_9
    :goto_2
    return-void
.end method

.method public final Н(Lׅ/z22;ZIZZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->isActivityStarted()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-nez v1, :cond_14

    .line 19
    .line 20
    iget-boolean v4, v2, Lcom/auris/widget/list/PowerList;->x:Z

    .line 21
    .line 22
    if-eqz v4, :cond_14

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto/16 :goto_d

    .line 27
    .line 28
    :cond_0
    const/4 v4, 0x0

    .line 29
    iput-boolean v4, p0, Lׅ/p31;->a:Z

    .line 30
    .line 31
    iget-object v5, p0, Lׅ/p31;->o:Lׅ/С;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget v6, p1, Lׅ/z22;->X:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v6, 0x0

    .line 39
    :goto_0
    if-eq p3, v3, :cond_3

    .line 40
    .line 41
    if-nez v5, :cond_2

    .line 42
    .line 43
    iget-object p3, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 44
    .line 45
    if-nez p3, :cond_2

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 p3, 0x0

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    :goto_1
    const/4 p3, 0x1

    .line 53
    :goto_2
    iget-object v1, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 54
    .line 55
    instance-of v1, v1, Lׅ/С;

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    invoke-virtual {p1}, Lׅ/z22;->х()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const/4 v7, 0x3

    .line 66
    if-eq v1, v7, :cond_4

    .line 67
    .line 68
    const/4 v7, 0x4

    .line 69
    if-eq v1, v7, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    iget-object v1, p0, Lׅ/p31;->О:Lcom/auris/widget/StateBus;

    .line 73
    .line 74
    const v7, 0x7f0d0038

    .line 75
    .line 76
    .line 77
    invoke-interface {v1, v7}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    const v7, 0x7f0d0053

    .line 82
    .line 83
    .line 84
    if-ne v1, v7, :cond_5

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    goto :goto_4

    .line 88
    :cond_5
    :goto_3
    const/4 v1, 0x0

    .line 89
    :goto_4
    iget v7, p0, Lׅ/p31;->m:I

    .line 90
    .line 91
    if-eq v6, v7, :cond_6

    .line 92
    .line 93
    const/4 v6, 0x1

    .line 94
    goto :goto_5

    .line 95
    :cond_6
    const/4 v6, 0x0

    .line 96
    :goto_5
    if-eqz p1, :cond_7

    .line 97
    .line 98
    iget-boolean v7, p1, Lׅ/z22;->b:Z

    .line 99
    .line 100
    if-eqz v7, :cond_7

    .line 101
    .line 102
    const/4 v7, 0x1

    .line 103
    goto :goto_6

    .line 104
    :cond_7
    const/4 v7, 0x0

    .line 105
    :goto_6
    iput-boolean v7, p0, Lׅ/p31;->u:Z

    .line 106
    .line 107
    if-eqz v0, :cond_8

    .line 108
    .line 109
    iget-boolean v0, p0, Lׅ/p31;->G:Z

    .line 110
    .line 111
    if-nez v0, :cond_9

    .line 112
    .line 113
    :cond_8
    const/4 p5, 0x0

    .line 114
    :cond_9
    if-nez p3, :cond_a

    .line 115
    .line 116
    if-nez v1, :cond_a

    .line 117
    .line 118
    if-eqz v6, :cond_a

    .line 119
    .line 120
    if-eqz v5, :cond_a

    .line 121
    .line 122
    invoke-virtual {p0, v4, p1, v3, p5}, Lׅ/p31;->С(ZLׅ/z22;ZZ)Lׅ/sd;

    .line 123
    .line 124
    .line 125
    goto :goto_b

    .line 126
    :cond_a
    if-eqz v5, :cond_d

    .line 127
    .line 128
    if-nez v1, :cond_d

    .line 129
    .line 130
    if-nez p3, :cond_d

    .line 131
    .line 132
    if-eqz v6, :cond_b

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_b
    invoke-virtual {v5, p1, p5}, Lׅ/С;->t0(Lׅ/z22;Z)V

    .line 136
    .line 137
    .line 138
    if-eqz p2, :cond_11

    .line 139
    .line 140
    invoke-virtual {v2}, Lcom/auris/widget/list/PowerList;->o()V

    .line 141
    .line 142
    .line 143
    iget-object p2, v2, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 144
    .line 145
    iget-object p3, p2, Lׅ/vj0;->B:Lׅ/ev;

    .line 146
    .line 147
    invoke-static {p3, v4}, Lׅ/cy0;->В(Lׅ/ev;Z)V

    .line 148
    .line 149
    .line 150
    iget-object p3, p2, Lׅ/vj0;->А:Lׅ/ev;

    .line 151
    .line 152
    iget-object p4, p2, Lׅ/vj0;->B:Lׅ/ev;

    .line 153
    .line 154
    iget-object p4, p4, Lׅ/ev;->х:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast p4, Lׅ/n82;

    .line 157
    .line 158
    iget-object v0, p3, Lׅ/ev;->х:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v0, Lׅ/n82;

    .line 161
    .line 162
    if-ne p4, v0, :cond_c

    .line 163
    .line 164
    const/4 p4, 0x1

    .line 165
    goto :goto_7

    .line 166
    :cond_c
    const/4 p4, 0x0

    .line 167
    :goto_7
    invoke-static {p3, p4}, Lׅ/cy0;->В(Lׅ/ev;Z)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p2}, Lׅ/vj0;->B()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2}, Lcom/auris/widget/list/PowerList;->C()V

    .line 174
    .line 175
    .line 176
    goto :goto_b

    .line 177
    :cond_d
    :goto_8
    if-eqz p4, :cond_e

    .line 178
    .line 179
    if-eqz p3, :cond_e

    .line 180
    .line 181
    iget-object p2, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 182
    .line 183
    invoke-virtual {p2, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p2, v3}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p2}, Landroid/os/Message;->sendToTarget()V

    .line 191
    .line 192
    .line 193
    goto :goto_b

    .line 194
    :cond_e
    if-nez p3, :cond_10

    .line 195
    .line 196
    if-eqz v1, :cond_f

    .line 197
    .line 198
    goto :goto_9

    .line 199
    :cond_f
    const/4 p2, 0x0

    .line 200
    goto :goto_a

    .line 201
    :cond_10
    :goto_9
    const/4 p2, 0x1

    .line 202
    :goto_a
    invoke-virtual {p0, p2, p1, v4, p5}, Lׅ/p31;->С(ZLׅ/z22;ZZ)Lׅ/sd;

    .line 203
    .line 204
    .line 205
    :cond_11
    :goto_b
    iget-object p2, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 206
    .line 207
    iget-object p3, p2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 208
    .line 209
    check-cast p3, [Lׅ/sd;

    .line 210
    .line 211
    iget p2, p2, Lׅ/oy;->A:I

    .line 212
    .line 213
    :goto_c
    if-ge v4, p2, :cond_13

    .line 214
    .line 215
    aget-object p4, p3, v4

    .line 216
    .line 217
    if-eqz p4, :cond_12

    .line 218
    .line 219
    if-eq p4, v5, :cond_12

    .line 220
    .line 221
    invoke-virtual {p4, p1, p5}, Lׅ/sd;->t0(Lׅ/z22;Z)V

    .line 222
    .line 223
    .line 224
    :cond_12
    add-int/lit8 v4, v4, 0x1

    .line 225
    .line 226
    goto :goto_c

    .line 227
    :cond_13
    iget-object p1, v2, Lׅ/om0;->D:Lׅ/ol0;

    .line 228
    .line 229
    if-eqz p1, :cond_17

    .line 230
    .line 231
    invoke-virtual {p1, v3}, Lׅ/ol0;->X(Z)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_14
    :goto_d
    iput-boolean v3, p0, Lׅ/p31;->a:Z

    .line 236
    .line 237
    iput-boolean p2, p0, Lׅ/p31;->d:Z

    .line 238
    .line 239
    iput p3, p0, Lׅ/p31;->b:I

    .line 240
    .line 241
    if-nez p2, :cond_17

    .line 242
    .line 243
    iget p1, v2, Lcom/auris/widget/list/PowerList;->A:I

    .line 244
    .line 245
    const/4 p2, 0x2

    .line 246
    if-ne p1, p2, :cond_17

    .line 247
    .line 248
    iget-object p3, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 249
    .line 250
    instance-of p3, p3, Lׅ/g31;

    .line 251
    .line 252
    if-eqz p3, :cond_17

    .line 253
    .line 254
    if-ne p1, p2, :cond_17

    .line 255
    .line 256
    iget-object p1, v2, Lׅ/om0;->u:Lׅ/nm0;

    .line 257
    .line 258
    if-nez p1, :cond_15

    .line 259
    .line 260
    goto :goto_e

    .line 261
    :cond_15
    invoke-virtual {v2}, Lׅ/om0;->n0()Lׅ/t61;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    if-nez p1, :cond_16

    .line 266
    .line 267
    goto :goto_e

    .line 268
    :cond_16
    invoke-virtual {p1, v0}, Lׅ/t61;->B(Z)V

    .line 269
    .line 270
    .line 271
    :cond_17
    :goto_e
    return-void
.end method

.method public final О(Lׅ/sd;I)V
    .locals 10

    .line 1
    if-eqz p2, :cond_5

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/p31;->c:Lׅ/oy;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, [Lׅ/sd;

    .line 8
    .line 9
    iget v2, v0, Lׅ/oy;->A:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lׅ/sd;->a()Lׅ/ci1;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    :goto_0
    if-ge v6, v2, :cond_3

    .line 19
    .line 20
    aget-object v7, v1, v6

    .line 21
    .line 22
    if-eqz v7, :cond_2

    .line 23
    .line 24
    if-eq v7, p1, :cond_2

    .line 25
    .line 26
    iget-object v8, v7, Lׅ/sd;->р:Lׅ/rj0;

    .line 27
    .line 28
    invoke-virtual {v8}, Lׅ/rj0;->g()Z

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    if-nez v8, :cond_2

    .line 33
    .line 34
    invoke-virtual {v7}, Lׅ/sd;->F()I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    if-eqz v8, :cond_2

    .line 39
    .line 40
    invoke-virtual {v7}, Lׅ/sd;->a()Lׅ/ci1;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    instance-of v9, v8, Lׅ/wh1;

    .line 45
    .line 46
    if-eqz v9, :cond_2

    .line 47
    .line 48
    invoke-interface {v3, v8}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-nez v8, :cond_0

    .line 53
    .line 54
    invoke-virtual {v7}, Lׅ/sd;->F()I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-ne v8, p2, :cond_2

    .line 59
    .line 60
    :cond_0
    if-nez v5, :cond_1

    .line 61
    .line 62
    new-instance v5, Lׅ/oy;

    .line 63
    .line 64
    invoke-direct {v5, v2, v4}, Lׅ/oy;-><init>(IZ)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {v5, v7}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    if-eqz v5, :cond_5

    .line 74
    .line 75
    iget p1, v5, Lׅ/oy;->A:I

    .line 76
    .line 77
    const/4 p2, 0x1

    .line 78
    sub-int/2addr p1, p2

    .line 79
    :goto_1
    const/4 v1, -0x1

    .line 80
    if-ge v1, p1, :cond_5

    .line 81
    .line 82
    iget-object v1, v5, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 83
    .line 84
    aget-object v1, v1, p1

    .line 85
    .line 86
    check-cast v1, Lׅ/sd;

    .line 87
    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    invoke-virtual {v0, v1, p2}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Lׅ/sd;->j0()V

    .line 94
    .line 95
    .line 96
    :cond_4
    add-int/lit8 p1, p1, -0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_5
    return-void
.end method

.method public final Р()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/sd;->w()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    instance-of v0, v0, Lׅ/vo1;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    :try_start_0
    const-string v0, "input_method"

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v4, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 25
    .line 26
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 30
    .line 31
    iget-object v4, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 32
    .line 33
    invoke-virtual {v4}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v0, v4, v3}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    :catchall_0
    :cond_0
    const-class v0, Lcom/auris/audioplayer/dialogs/ListOptsActivity;

    .line 41
    .line 42
    invoke-static {v2, v0, v3, v1}, Lcom/auris/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final С(ZLׅ/z22;ZZ)Lׅ/sd;
    .locals 12

    .line 1
    const/4 v9, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v10, 0x0

    .line 4
    if-eqz p2, :cond_b

    .line 5
    .line 6
    iget v11, p2, Lׅ/z22;->X:I

    .line 7
    .line 8
    iput-boolean v1, p0, Lׅ/p31;->J:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/p31;->O()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    if-nez p3, :cond_1

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/p31;->o:Lׅ/С;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, Lׅ/z22;->х()I

    .line 23
    .line 24
    .line 25
    iget v3, p0, Lׅ/p31;->m:I

    .line 26
    .line 27
    if-eq v3, v11, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Lׅ/z22;->х()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eq v3, v2, :cond_0

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    if-eq v3, v4, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v3, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const/4 v3, 0x0

    .line 42
    :goto_1
    if-nez v3, :cond_2

    .line 43
    .line 44
    if-nez p3, :cond_2

    .line 45
    .line 46
    iget-object v4, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 47
    .line 48
    instance-of v4, v4, Lׅ/С;

    .line 49
    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    goto/16 :goto_7

    .line 53
    .line 54
    :cond_2
    const/4 v4, 0x3

    .line 55
    new-instance v2, Lׅ/tj1;

    .line 56
    .line 57
    iget-object v6, p2, Lׅ/z22;->Y:Lׅ/tf1;

    .line 58
    .line 59
    iget-object v7, p2, Lׅ/z22;->i:Landroid/net/Uri;

    .line 60
    .line 61
    invoke-direct {v2, v6, v7}, Lׅ/tj1;-><init>(Lׅ/ci1;Landroid/net/Uri;)V

    .line 62
    .line 63
    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    :goto_2
    const/4 v3, 0x1

    .line 67
    goto :goto_4

    .line 68
    :cond_3
    iget v3, p0, Lׅ/p31;->m:I

    .line 69
    .line 70
    if-eq v3, v11, :cond_4

    .line 71
    .line 72
    const/4 v3, 0x2

    .line 73
    goto :goto_3

    .line 74
    :cond_4
    const/4 v3, 0x1

    .line 75
    :goto_3
    move v4, v3

    .line 76
    goto :goto_2

    .line 77
    :goto_4
    iget-object v1, p0, Lׅ/p31;->s:Lׅ/d;

    .line 78
    .line 79
    if-nez v1, :cond_5

    .line 80
    .line 81
    goto/16 :goto_7

    .line 82
    .line 83
    :cond_5
    if-eqz p4, :cond_6

    .line 84
    .line 85
    iget-boolean v6, p0, Lׅ/p31;->G:Z

    .line 86
    .line 87
    if-eqz v6, :cond_6

    .line 88
    .line 89
    iget-object v6, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {v6}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    check-cast v6, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 96
    .line 97
    invoke-virtual {v6}, Lcom/auris/widget/app/BasePowerWidgetActivity;->isActivityStarted()Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-eqz v6, :cond_6

    .line 102
    .line 103
    const/4 v8, 0x1

    .line 104
    goto :goto_5

    .line 105
    :cond_6
    const/4 v8, 0x0

    .line 106
    :goto_5
    const/4 v6, -0x1

    .line 107
    iget v7, p2, Lׅ/z22;->y:I

    .line 108
    .line 109
    move-object v0, p0

    .line 110
    move v3, p1

    .line 111
    move-object v5, p2

    .line 112
    invoke-virtual/range {v0 .. v8}, Lׅ/p31;->B(Lׅ/d;Lׅ/tj1;ZILׅ/z22;IIZ)Lׅ/sd;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    if-eqz v6, :cond_f

    .line 117
    .line 118
    iget-object v1, p0, Lׅ/p31;->o:Lׅ/С;

    .line 119
    .line 120
    if-nez v1, :cond_7

    .line 121
    .line 122
    goto/16 :goto_7

    .line 123
    .line 124
    :cond_7
    iput-object p2, v1, Lׅ/sd;->C:Lׅ/z22;

    .line 125
    .line 126
    iput v11, p0, Lׅ/p31;->m:I

    .line 127
    .line 128
    invoke-virtual {p2}, Lׅ/z22;->X()J

    .line 129
    .line 130
    .line 131
    move-result-wide v2

    .line 132
    iget v4, p2, Lׅ/z22;->y:I

    .line 133
    .line 134
    invoke-virtual {v1, v4, v2, v3}, Lׅ/С;->z0(IJ)Landroid/net/Uri;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    if-nez v2, :cond_9

    .line 139
    .line 140
    iget-object v1, v1, Lׅ/sd;->C:Lׅ/z22;

    .line 141
    .line 142
    if-eqz v1, :cond_8

    .line 143
    .line 144
    iget-object v1, v1, Lׅ/z22;->h:Landroid/net/Uri;

    .line 145
    .line 146
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    const-string v2, ""

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    :cond_8
    move-object v1, v10

    .line 165
    goto :goto_6

    .line 166
    :cond_9
    move-object v1, v2

    .line 167
    :goto_6
    if-eqz v1, :cond_a

    .line 168
    .line 169
    const/4 v4, -0x1

    .line 170
    const/4 v5, 0x1

    .line 171
    const/4 v2, 0x0

    .line 172
    const/4 v3, 0x1

    .line 173
    move-object v0, p0

    .line 174
    invoke-virtual/range {v0 .. v5}, Lׅ/p31;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 175
    .line 176
    .line 177
    :cond_a
    return-object v6

    .line 178
    :cond_b
    const/4 v3, 0x1

    .line 179
    iget-boolean v1, p0, Lׅ/p31;->J:Z

    .line 180
    .line 181
    if-nez v1, :cond_c

    .line 182
    .line 183
    iget-object v1, p0, Lׅ/p31;->I:Lׅ/u70;

    .line 184
    .line 185
    if-nez v1, :cond_f

    .line 186
    .line 187
    new-instance v1, Lׅ/u70;

    .line 188
    .line 189
    const/16 v2, 0x17

    .line 190
    .line 191
    invoke-direct {v1, v2, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object v2, p0, Lׅ/p31;->L:Lׅ/x8;

    .line 195
    .line 196
    const-wide/16 v3, 0x5dc

    .line 197
    .line 198
    invoke-virtual {v2, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 199
    .line 200
    .line 201
    iput-object v1, p0, Lׅ/p31;->I:Lׅ/u70;

    .line 202
    .line 203
    return-object v10

    .line 204
    :cond_c
    invoke-virtual {p0}, Lׅ/p31;->O()V

    .line 205
    .line 206
    .line 207
    iput-boolean v3, p0, Lׅ/p31;->J:Z

    .line 208
    .line 209
    iget-object v1, p0, Lׅ/p31;->s:Lׅ/d;

    .line 210
    .line 211
    if-nez v1, :cond_d

    .line 212
    .line 213
    goto :goto_7

    .line 214
    :cond_d
    new-instance v2, Lׅ/tj1;

    .line 215
    .line 216
    iget-object v3, p0, Lׅ/p31;->x:Lׅ/mg1;

    .line 217
    .line 218
    invoke-virtual {v3}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-virtual {v3}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v3}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-direct {v2, v4, v3}, Lׅ/tj1;-><init>(Lׅ/ci1;Landroid/net/Uri;)V

    .line 231
    .line 232
    .line 233
    const/4 v7, -0x1

    .line 234
    const/4 v8, 0x0

    .line 235
    const/4 v4, 0x2

    .line 236
    const/4 v5, 0x0

    .line 237
    const/4 v6, 0x0

    .line 238
    move-object v0, p0

    .line 239
    move v3, p1

    .line 240
    invoke-virtual/range {v0 .. v8}, Lׅ/p31;->B(Lׅ/d;Lׅ/tj1;ZILׅ/z22;IIZ)Lׅ/sd;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    if-eqz v1, :cond_f

    .line 245
    .line 246
    iget-object v2, p0, Lׅ/p31;->o:Lׅ/С;

    .line 247
    .line 248
    if-nez v2, :cond_e

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_e
    iput-object v10, v2, Lׅ/sd;->C:Lׅ/z22;

    .line 252
    .line 253
    iput v9, p0, Lׅ/p31;->m:I

    .line 254
    .line 255
    return-object v1

    .line 256
    :cond_f
    :goto_7
    return-object v10
.end method

.method public final bridge synthetic Х()Lcom/auris/widget/list/PowerList;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 2
    .line 3
    return-object v0
.end method

.method public final о(I)[I
    .locals 7

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    iget-object v1, p0, Lׅ/p31;->B:Landroid/content/Context;

    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eq p1, v5, :cond_1

    .line 12
    .line 13
    if-eq p1, v4, :cond_0

    .line 14
    .line 15
    if-eq p1, v3, :cond_0

    .line 16
    .line 17
    sget-object p1, Lׅ/rx1;->x:[I

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lׅ/wa1;->m0:[I

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-array v0, v0, [I

    .line 27
    .line 28
    invoke-virtual {p1, v6, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    aput v1, v0, v6

    .line 33
    .line 34
    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    aput v1, v0, v5

    .line 39
    .line 40
    invoke-virtual {p1, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    aput v1, v0, v4

    .line 45
    .line 46
    invoke-virtual {p1, v3, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    aput v1, v0, v3

    .line 51
    .line 52
    invoke-virtual {p1, v2, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    aput v1, v0, v2

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_1
    sget-object p1, Lׅ/wa1;->n0:[I

    .line 63
    .line 64
    invoke-virtual {v1, p1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-array v0, v0, [I

    .line 69
    .line 70
    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    aput v1, v0, v6

    .line 75
    .line 76
    aput v6, v0, v5

    .line 77
    .line 78
    aput v6, v0, v4

    .line 79
    .line 80
    aput v6, v0, v3

    .line 81
    .line 82
    invoke-virtual {p1, v6, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    aput v1, v0, v2

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 89
    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_2
    sget-object p1, Lׅ/rx1;->x:[I

    .line 93
    .line 94
    return-object p1
.end method

.method public final р(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->O:Lׅ/sd;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/p31;->о:Lׅ/sd;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/x32;->у:Lׅ/k32;

    .line 14
    .line 15
    instance-of v0, v0, Lcom/auris/widget/player/list/AASmallTransition;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    xor-int/lit8 p1, p1, 0x1

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lׅ/p31;->x(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public final с()Lcom/auris/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->K:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final у(ZLjava/lang/Object;II)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const-string v4, "settings"

    .line 10
    .line 11
    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    and-int/lit8 v5, v2, 0x10

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x1

    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v5, 0x0

    .line 24
    :goto_0
    instance-of v8, v1, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 25
    .line 26
    iget-object v9, v0, Lׅ/p31;->w:Lׅ/xn0;

    .line 27
    .line 28
    if-eqz v8, :cond_a

    .line 29
    .line 30
    check-cast v1, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 31
    .line 32
    iget-object v8, v1, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 33
    .line 34
    array-length v10, v8

    .line 35
    iget-object v11, v0, Lׅ/p31;->x:Lׅ/mg1;

    .line 36
    .line 37
    if-ne v10, v7, :cond_9

    .line 38
    .line 39
    invoke-virtual {v1, v11}, Lcom/auris/audioplayer/rest/library/UriAndIds;->у(Lׅ/mg1;)Lׅ/lf1;

    .line 40
    .line 41
    .line 42
    move-result-object v10

    .line 43
    instance-of v10, v10, Lׅ/tf1;

    .line 44
    .line 45
    if-eqz v10, :cond_9

    .line 46
    .line 47
    invoke-virtual {v1, v11}, Lcom/auris/audioplayer/rest/library/UriAndIds;->у(Lׅ/mg1;)Lׅ/lf1;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    instance-of v2, v2, Lׅ/tf1;

    .line 52
    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_1
    iget-object v1, v1, Lcom/auris/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 58
    .line 59
    if-eqz v1, :cond_c

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/content/ContentValues;->size()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    goto/16 :goto_3

    .line 68
    .line 69
    :cond_2
    array-length v2, v8

    .line 70
    if-eq v2, v7, :cond_3

    .line 71
    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :cond_3
    aget-wide v2, v8, v6

    .line 75
    .line 76
    invoke-virtual {v9, v2, v3}, Lׅ/xn0;->B(J)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    check-cast v4, Lׅ/mh0;

    .line 81
    .line 82
    if-nez v4, :cond_4

    .line 83
    .line 84
    new-instance v4, Lׅ/mh0;

    .line 85
    .line 86
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v9, v2, v3, v4}, Lׅ/xn0;->Х(JLjava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    :cond_4
    const-string v2, "title_tag"

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iput-object v2, v4, Lׅ/mh0;->B:Ljava/lang/String;

    .line 99
    .line 100
    const-string v2, "album_tag"

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    const-string v3, "artist_tag"

    .line 107
    .line 108
    invoke-virtual {v1, v3}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    if-nez v2, :cond_5

    .line 113
    .line 114
    if-eqz v1, :cond_8

    .line 115
    .line 116
    :cond_5
    if-nez v2, :cond_6

    .line 117
    .line 118
    iput-object v1, v4, Lׅ/mh0;->А:Ljava/lang/String;

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_6
    if-eqz v1, :cond_7

    .line 122
    .line 123
    const-string v3, " - "

    .line 124
    .line 125
    invoke-static {v1, v3, v2}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    iput-object v1, v4, Lׅ/mh0;->А:Ljava/lang/String;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_7
    iput-object v2, v4, Lׅ/mh0;->А:Ljava/lang/String;

    .line 133
    .line 134
    :cond_8
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 135
    .line 136
    .line 137
    move-result-wide v1

    .line 138
    iput-wide v1, v0, Lׅ/p31;->z:J

    .line 139
    .line 140
    invoke-virtual {v0}, Lׅ/p31;->А()V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_9
    array-length v8, v8

    .line 145
    if-nez v8, :cond_c

    .line 146
    .line 147
    invoke-virtual {v1, v11}, Lcom/auris/audioplayer/rest/library/UriAndIds;->у(Lׅ/mg1;)Lׅ/lf1;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    iget-object v1, v1, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 152
    .line 153
    move-object/from16 v16, v8

    .line 154
    .line 155
    move-object v8, v1

    .line 156
    move-object/from16 v1, v16

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_a
    const/4 v8, 0x0

    .line 160
    :goto_2
    if-eqz v1, :cond_d

    .line 161
    .line 162
    if-nez v4, :cond_d

    .line 163
    .line 164
    instance-of v10, v1, Lׅ/ci1;

    .line 165
    .line 166
    if-eqz v10, :cond_b

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_b
    const-string v10, "eq_preset_song_bind_data"

    .line 170
    .line 171
    invoke-virtual {v10, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    if-nez v10, :cond_d

    .line 176
    .line 177
    const-string v10, "RestLibraryListMemorizable"

    .line 178
    .line 179
    invoke-virtual {v10, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-nez v10, :cond_d

    .line 184
    .line 185
    :cond_c
    :goto_3
    return-void

    .line 186
    :cond_d
    :goto_4
    if-nez v4, :cond_f

    .line 187
    .line 188
    and-int/lit8 v10, v2, 0x5

    .line 189
    .line 190
    if-eqz v10, :cond_e

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_e
    const/4 v10, 0x0

    .line 194
    goto :goto_6

    .line 195
    :cond_f
    :goto_5
    const/4 v10, 0x1

    .line 196
    :goto_6
    iget-object v11, v0, Lׅ/p31;->c:Lׅ/oy;

    .line 197
    .line 198
    iget-object v12, v11, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 199
    .line 200
    move-object v13, v12

    .line 201
    check-cast v13, [Lׅ/sd;

    .line 202
    .line 203
    iget v11, v11, Lׅ/oy;->A:I

    .line 204
    .line 205
    iget-object v14, v0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 206
    .line 207
    iget-object v15, v14, Lׅ/om0;->D:Lׅ/ol0;

    .line 208
    .line 209
    if-eqz v15, :cond_10

    .line 210
    .line 211
    iput-boolean v7, v15, Lׅ/ol0;->b:Z

    .line 212
    .line 213
    :cond_10
    instance-of v15, v1, Lׅ/lf1;

    .line 214
    .line 215
    if-eqz v15, :cond_15

    .line 216
    .line 217
    instance-of v15, v1, Lׅ/wi1;

    .line 218
    .line 219
    if-nez v15, :cond_11

    .line 220
    .line 221
    instance-of v15, v1, Lׅ/bi1;

    .line 222
    .line 223
    if-nez v15, :cond_11

    .line 224
    .line 225
    instance-of v15, v1, Lׅ/jj1;

    .line 226
    .line 227
    if-eqz v15, :cond_15

    .line 228
    .line 229
    :cond_11
    const/4 v4, 0x0

    .line 230
    :goto_7
    if-ge v4, v11, :cond_14

    .line 231
    .line 232
    aget-object v7, v13, v4

    .line 233
    .line 234
    if-eqz v7, :cond_13

    .line 235
    .line 236
    iget-object v12, v0, Lׅ/p31;->o:Lׅ/С;

    .line 237
    .line 238
    if-eq v7, v12, :cond_13

    .line 239
    .line 240
    move-object v12, v1

    .line 241
    check-cast v12, Lׅ/lf1;

    .line 242
    .line 243
    invoke-virtual {v7, v12, v2, v8}, Lׅ/sd;->W(Lׅ/lf1;ILandroid/net/Uri;)Z

    .line 244
    .line 245
    .line 246
    move-result v12

    .line 247
    if-eqz v12, :cond_13

    .line 248
    .line 249
    if-eqz v10, :cond_12

    .line 250
    .line 251
    invoke-virtual {v7}, Lׅ/sd;->G()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v7}, Lׅ/sd;->l0()V

    .line 255
    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_12
    invoke-virtual {v7, v3, v1}, Lׅ/sd;->m0(ILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    :cond_13
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 262
    .line 263
    goto :goto_7

    .line 264
    :cond_14
    move v7, v5

    .line 265
    goto :goto_d

    .line 266
    :cond_15
    check-cast v12, [Lׅ/sd;

    .line 267
    .line 268
    const/4 v2, 0x0

    .line 269
    :goto_9
    if-ge v2, v11, :cond_17

    .line 270
    .line 271
    aget-object v8, v12, v2

    .line 272
    .line 273
    if-eqz v8, :cond_16

    .line 274
    .line 275
    iget-object v8, v8, Lׅ/sd;->X:Lׅ/j;

    .line 276
    .line 277
    invoke-virtual {v8}, Lׅ/j;->В()V

    .line 278
    .line 279
    .line 280
    :cond_16
    add-int/lit8 v2, v2, 0x1

    .line 281
    .line 282
    goto :goto_9

    .line 283
    :cond_17
    instance-of v2, v1, Lׅ/ji1;

    .line 284
    .line 285
    if-eqz v2, :cond_18

    .line 286
    .line 287
    const/4 v2, 0x1

    .line 288
    goto :goto_a

    .line 289
    :cond_18
    move/from16 v2, p1

    .line 290
    .line 291
    :goto_a
    if-ge v6, v11, :cond_1c

    .line 292
    .line 293
    aget-object v8, v13, v6

    .line 294
    .line 295
    if-eqz v8, :cond_1b

    .line 296
    .line 297
    iget-object v12, v0, Lׅ/p31;->o:Lׅ/С;

    .line 298
    .line 299
    if-ne v8, v12, :cond_19

    .line 300
    .line 301
    if-nez v2, :cond_19

    .line 302
    .line 303
    goto :goto_b

    .line 304
    :cond_19
    if-eqz v10, :cond_1a

    .line 305
    .line 306
    invoke-virtual {v8}, Lׅ/sd;->G()V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v8}, Lׅ/sd;->l0()V

    .line 310
    .line 311
    .line 312
    goto :goto_b

    .line 313
    :cond_1a
    invoke-virtual {v8, v3, v1}, Lׅ/sd;->m0(ILjava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    :cond_1b
    :goto_b
    add-int/lit8 v6, v6, 0x1

    .line 317
    .line 318
    goto :goto_a

    .line 319
    :cond_1c
    if-eqz v4, :cond_1d

    .line 320
    .line 321
    :goto_c
    const/4 v6, 0x1

    .line 322
    goto :goto_d

    .line 323
    :cond_1d
    move v7, v5

    .line 324
    goto :goto_c

    .line 325
    :goto_d
    if-eqz v7, :cond_1e

    .line 326
    .line 327
    invoke-virtual {v14}, Lcom/auris/widget/list/PowerList;->j0()V

    .line 328
    .line 329
    .line 330
    :cond_1e
    if-eqz v6, :cond_1f

    .line 331
    .line 332
    invoke-virtual {v9}, Lׅ/xn0;->clear()V

    .line 333
    .line 334
    .line 335
    const-wide/16 v1, 0x0

    .line 336
    .line 337
    iput-wide v1, v0, Lׅ/p31;->z:J

    .line 338
    .line 339
    :cond_1f
    iget-object v1, v14, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 340
    .line 341
    invoke-virtual {v1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    invoke-virtual {v14, v1}, Lcom/auris/audioplayer/list/ListWidget;->b0(Lׅ/rj0;)V

    .line 346
    .line 347
    .line 348
    return-void
.end method

.method public final х()Lׅ/xp;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p31;->y:Lׅ/xp;

    .line 2
    .line 3
    return-object v0
.end method
