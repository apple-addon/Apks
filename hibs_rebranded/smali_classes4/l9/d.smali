.class public Ll9/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll9/m;


# static fields
.field public static final r:[C

.field public static s:I

.field public static t:I

.field public static u:I

.field public static v:Z


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:I

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljavax/mail/internet/ParameterList;

.field public m:Ljavax/mail/internet/ParameterList;

.field public n:[Ljava/lang/String;

.field public o:[Ll9/d;

.field public p:Ll9/e;

.field public q:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ll9/d;->r:[C

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    sput v0, Ll9/d;->s:I

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    sput v1, Ll9/d;->t:I

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    sput v1, Ll9/d;->u:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    sput-boolean v1, Ll9/d;->v:Z

    .line 21
    .line 22
    :try_start_0
    const-string v2, "mail.imap.parse.debug"

    .line 23
    .line 24
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const-string v3, "true"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    sput-boolean v0, Ll9/d;->v:Z
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    :catch_0
    return-void

    .line 43
    :array_0
    .array-data 2
        0x42s
        0x4fs
        0x44s
        0x59s
        0x53s
        0x54s
        0x52s
        0x55s
        0x43s
        0x54s
        0x55s
        0x52s
        0x45s
    .end array-data
.end method

.method public constructor <init>(Ll9/g;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    iput v3, v0, Ll9/d;->e:I

    .line 11
    .line 12
    iput v3, v0, Ll9/d;->f:I

    .line 13
    .line 14
    sget-boolean v3, Ll9/d;->v:Z

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 19
    .line 20
    const-string v4, "DEBUG IMAP: parsing BODYSTRUCTURE"

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual/range {p1 .. p1}, Ll9/j;->F()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iput v3, v0, Ll9/d;->a:I

    .line 30
    .line 31
    sget-boolean v3, Ll9/d;->v:Z

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 36
    .line 37
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v5, "DEBUG IMAP: msgno "

    .line 40
    .line 41
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v5, v0, Ll9/d;->a:I

    .line 45
    .line 46
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lj9/m;->C()V

    .line 57
    .line 58
    .line 59
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const/16 v4, 0x28

    .line 64
    .line 65
    if-ne v3, v4, :cond_3b

    .line 66
    .line 67
    invoke-virtual/range {p1 .. p1}, Lj9/m;->o()B

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const-string v5, "DEBUG IMAP: language "

    .line 72
    .line 73
    const-string v6, "DEBUG IMAP: language len "

    .line 74
    .line 75
    const-string v7, "DEBUG IMAP: disposition DONE"

    .line 76
    .line 77
    const-string v8, "DEBUG IMAP: disposition "

    .line 78
    .line 79
    const-string v9, ": "

    .line 80
    .line 81
    const-string v10, "BODYSTRUCTURE parse error: "

    .line 82
    .line 83
    const-string v11, "DEBUG IMAP: disposition NIL"

    .line 84
    .line 85
    const-string v15, "DEBUG IMAP: parse DONE"

    .line 86
    .line 87
    const-string v12, "DEBUG IMAP: subtype "

    .line 88
    .line 89
    const-string v13, "/"

    .line 90
    .line 91
    if-ne v3, v4, :cond_18

    .line 92
    .line 93
    sget-boolean v3, Ll9/d;->v:Z

    .line 94
    .line 95
    if-eqz v3, :cond_2

    .line 96
    .line 97
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 98
    .line 99
    const-string v14, "DEBUG IMAP: parsing multipart"

    .line 100
    .line 101
    invoke-virtual {v3, v14}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    const-string v3, "multipart"

    .line 105
    .line 106
    iput-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 107
    .line 108
    sget v3, Ll9/d;->t:I

    .line 109
    .line 110
    iput v3, v0, Ll9/d;->q:I

    .line 111
    .line 112
    new-instance v3, Ljava/util/Vector;

    .line 113
    .line 114
    invoke-direct {v3, v2}, Ljava/util/Vector;-><init>(I)V

    .line 115
    .line 116
    .line 117
    :cond_3
    new-instance v2, Ll9/d;

    .line 118
    .line 119
    invoke-direct {v2, v1}, Ll9/d;-><init>(Ll9/g;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3, v2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual/range {p1 .. p1}, Lj9/m;->C()V

    .line 126
    .line 127
    .line 128
    invoke-virtual/range {p1 .. p1}, Lj9/m;->o()B

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eq v2, v4, :cond_3

    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    new-array v2, v2, [Ll9/d;

    .line 139
    .line 140
    iput-object v2, v0, Ll9/d;->o:[Ll9/d;

    .line 141
    .line 142
    invoke-virtual {v3, v2}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    iput-object v2, v0, Ll9/d;->c:Ljava/lang/String;

    .line 150
    .line 151
    sget-boolean v2, Ll9/d;->v:Z

    .line 152
    .line 153
    if-eqz v2, :cond_4

    .line 154
    .line 155
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 156
    .line 157
    new-instance v3, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iget-object v12, v0, Ll9/d;->c:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    const/16 v3, 0x29

    .line 179
    .line 180
    if-ne v2, v3, :cond_6

    .line 181
    .line 182
    sget-boolean v1, Ll9/d;->v:Z

    .line 183
    .line 184
    if-eqz v1, :cond_5

    .line 185
    .line 186
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 187
    .line 188
    invoke-virtual {v1, v15}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :cond_5
    return-void

    .line 192
    :cond_6
    sget-boolean v2, Ll9/d;->v:Z

    .line 193
    .line 194
    if-eqz v2, :cond_7

    .line 195
    .line 196
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 197
    .line 198
    const-string v3, "DEBUG IMAP: parsing extension data"

    .line 199
    .line 200
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    :cond_7
    invoke-virtual/range {p0 .. p1}, Ll9/d;->e(Lj9/m;)Ljavax/mail/internet/ParameterList;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    iput-object v2, v0, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 208
    .line 209
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    const/16 v3, 0x29

    .line 214
    .line 215
    if-ne v2, v3, :cond_9

    .line 216
    .line 217
    sget-boolean v1, Ll9/d;->v:Z

    .line 218
    .line 219
    if-eqz v1, :cond_8

    .line 220
    .line 221
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 222
    .line 223
    const-string v2, "DEBUG IMAP: body parameters DONE"

    .line 224
    .line 225
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    :cond_8
    return-void

    .line 229
    :cond_9
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    if-ne v2, v4, :cond_d

    .line 234
    .line 235
    sget-boolean v2, Ll9/d;->v:Z

    .line 236
    .line 237
    if-eqz v2, :cond_a

    .line 238
    .line 239
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 240
    .line 241
    const-string v3, "DEBUG IMAP: parse disposition"

    .line 242
    .line 243
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :cond_a
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    iput-object v2, v0, Ll9/d;->g:Ljava/lang/String;

    .line 251
    .line 252
    sget-boolean v2, Ll9/d;->v:Z

    .line 253
    .line 254
    if-eqz v2, :cond_b

    .line 255
    .line 256
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 257
    .line 258
    new-instance v3, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    iget-object v8, v0, Ll9/d;->g:Ljava/lang/String;

    .line 264
    .line 265
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_b
    invoke-virtual/range {p0 .. p1}, Ll9/d;->e(Lj9/m;)Ljavax/mail/internet/ParameterList;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    iput-object v2, v0, Ll9/d;->m:Ljavax/mail/internet/ParameterList;

    .line 280
    .line 281
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    const/16 v3, 0x29

    .line 286
    .line 287
    if-ne v2, v3, :cond_c

    .line 288
    .line 289
    sget-boolean v2, Ll9/d;->v:Z

    .line 290
    .line 291
    if-eqz v2, :cond_11

    .line 292
    .line 293
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 294
    .line 295
    invoke-virtual {v2, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    goto :goto_1

    .line 299
    :cond_c
    new-instance v1, Lj9/j;

    .line 300
    .line 301
    const-string v2, "BODYSTRUCTURE parse error: missing ``)\'\' at end of disposition in multipart"

    .line 302
    .line 303
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw v1

    .line 307
    :cond_d
    const/16 v3, 0x4e

    .line 308
    .line 309
    if-eq v2, v3, :cond_f

    .line 310
    .line 311
    const/16 v3, 0x6e

    .line 312
    .line 313
    if-ne v2, v3, :cond_e

    .line 314
    .line 315
    goto :goto_0

    .line 316
    :cond_e
    new-instance v1, Lj9/j;

    .line 317
    .line 318
    new-instance v3, Ljava/lang/StringBuilder;

    .line 319
    .line 320
    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    iget-object v4, v0, Ll9/d;->b:Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    iget-object v4, v0, Ll9/d;->c:Ljava/lang/String;

    .line 332
    .line 333
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    const-string v4, "bad multipart disposition, b "

    .line 340
    .line 341
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    throw v1

    .line 355
    :cond_f
    :goto_0
    sget-boolean v2, Ll9/d;->v:Z

    .line 356
    .line 357
    if-eqz v2, :cond_10

    .line 358
    .line 359
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 360
    .line 361
    invoke-virtual {v2, v11}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    :cond_10
    const/4 v2, 0x2

    .line 365
    invoke-virtual {v1, v2}, Lj9/m;->B(I)V

    .line 366
    .line 367
    .line 368
    :cond_11
    :goto_1
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    const/16 v3, 0x29

    .line 373
    .line 374
    if-ne v2, v3, :cond_13

    .line 375
    .line 376
    sget-boolean v1, Ll9/d;->v:Z

    .line 377
    .line 378
    if-eqz v1, :cond_12

    .line 379
    .line 380
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 381
    .line 382
    const-string v2, "DEBUG IMAP: no body-fld-lang"

    .line 383
    .line 384
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    :cond_12
    return-void

    .line 388
    :cond_13
    const/16 v3, 0x20

    .line 389
    .line 390
    if-ne v2, v3, :cond_17

    .line 391
    .line 392
    invoke-virtual/range {p1 .. p1}, Lj9/m;->o()B

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-ne v2, v4, :cond_14

    .line 397
    .line 398
    invoke-virtual/range {p1 .. p1}, Lj9/m;->z()[Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    iput-object v2, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 403
    .line 404
    sget-boolean v2, Ll9/d;->v:Z

    .line 405
    .line 406
    if-eqz v2, :cond_15

    .line 407
    .line 408
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 409
    .line 410
    new-instance v3, Ljava/lang/StringBuilder;

    .line 411
    .line 412
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    iget-object v4, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 416
    .line 417
    array-length v4, v4

    .line 418
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    goto :goto_2

    .line 429
    :cond_14
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v2

    .line 433
    if-eqz v2, :cond_15

    .line 434
    .line 435
    filled-new-array {v2}, [Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    iput-object v3, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 440
    .line 441
    sget-boolean v3, Ll9/d;->v:Z

    .line 442
    .line 443
    if-eqz v3, :cond_15

    .line 444
    .line 445
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 446
    .line 447
    new-instance v4, Ljava/lang/StringBuilder;

    .line 448
    .line 449
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-virtual {v3, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    :cond_15
    :goto_2
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 463
    .line 464
    .line 465
    move-result v2

    .line 466
    const/16 v3, 0x20

    .line 467
    .line 468
    if-eq v2, v3, :cond_16

    .line 469
    .line 470
    goto/16 :goto_7

    .line 471
    .line 472
    :cond_16
    invoke-virtual/range {p0 .. p1}, Ll9/d;->d(Lj9/m;)V

    .line 473
    .line 474
    .line 475
    goto :goto_2

    .line 476
    :cond_17
    new-instance v1, Lj9/j;

    .line 477
    .line 478
    const-string v2, "BODYSTRUCTURE parse error: missing space after disposition"

    .line 479
    .line 480
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw v1

    .line 484
    :cond_18
    sget-boolean v3, Ll9/d;->v:Z

    .line 485
    .line 486
    if-eqz v3, :cond_19

    .line 487
    .line 488
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 489
    .line 490
    const-string v14, "DEBUG IMAP: single part"

    .line 491
    .line 492
    invoke-virtual {v3, v14}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    :cond_19
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v3

    .line 499
    iput-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 500
    .line 501
    sget-boolean v3, Ll9/d;->v:Z

    .line 502
    .line 503
    if-eqz v3, :cond_1a

    .line 504
    .line 505
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 506
    .line 507
    new-instance v14, Ljava/lang/StringBuilder;

    .line 508
    .line 509
    const-string v4, "DEBUG IMAP: type "

    .line 510
    .line 511
    invoke-direct {v14, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    iget-object v4, v0, Ll9/d;->b:Ljava/lang/String;

    .line 515
    .line 516
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    :cond_1a
    sget v3, Ll9/d;->s:I

    .line 527
    .line 528
    iput v3, v0, Ll9/d;->q:I

    .line 529
    .line 530
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    iput-object v3, v0, Ll9/d;->c:Ljava/lang/String;

    .line 535
    .line 536
    sget-boolean v3, Ll9/d;->v:Z

    .line 537
    .line 538
    if-eqz v3, :cond_1b

    .line 539
    .line 540
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 541
    .line 542
    new-instance v4, Ljava/lang/StringBuilder;

    .line 543
    .line 544
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    iget-object v12, v0, Ll9/d;->c:Ljava/lang/String;

    .line 548
    .line 549
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v4

    .line 556
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    :cond_1b
    iget-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 560
    .line 561
    if-nez v3, :cond_1c

    .line 562
    .line 563
    const-string v3, "application"

    .line 564
    .line 565
    iput-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 566
    .line 567
    const-string v3, "octet-stream"

    .line 568
    .line 569
    iput-object v3, v0, Ll9/d;->c:Ljava/lang/String;

    .line 570
    .line 571
    :cond_1c
    invoke-virtual/range {p0 .. p1}, Ll9/d;->e(Lj9/m;)Ljavax/mail/internet/ParameterList;

    .line 572
    .line 573
    .line 574
    move-result-object v3

    .line 575
    iput-object v3, v0, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 576
    .line 577
    sget-boolean v3, Ll9/d;->v:Z

    .line 578
    .line 579
    if-eqz v3, :cond_1d

    .line 580
    .line 581
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 582
    .line 583
    new-instance v4, Ljava/lang/StringBuilder;

    .line 584
    .line 585
    const-string v12, "DEBUG IMAP: cParams "

    .line 586
    .line 587
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    iget-object v12, v0, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 591
    .line 592
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v4

    .line 599
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    :cond_1d
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v3

    .line 606
    iput-object v3, v0, Ll9/d;->h:Ljava/lang/String;

    .line 607
    .line 608
    sget-boolean v3, Ll9/d;->v:Z

    .line 609
    .line 610
    if-eqz v3, :cond_1e

    .line 611
    .line 612
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 613
    .line 614
    new-instance v4, Ljava/lang/StringBuilder;

    .line 615
    .line 616
    const-string v12, "DEBUG IMAP: id "

    .line 617
    .line 618
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    iget-object v12, v0, Ll9/d;->h:Ljava/lang/String;

    .line 622
    .line 623
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v4

    .line 630
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    :cond_1e
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object v3

    .line 637
    iput-object v3, v0, Ll9/d;->i:Ljava/lang/String;

    .line 638
    .line 639
    sget-boolean v3, Ll9/d;->v:Z

    .line 640
    .line 641
    if-eqz v3, :cond_1f

    .line 642
    .line 643
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 644
    .line 645
    new-instance v4, Ljava/lang/StringBuilder;

    .line 646
    .line 647
    const-string v12, "DEBUG IMAP: description "

    .line 648
    .line 649
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 650
    .line 651
    .line 652
    iget-object v12, v0, Ll9/d;->i:Ljava/lang/String;

    .line 653
    .line 654
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v4

    .line 661
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    :cond_1f
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    iput-object v3, v0, Ll9/d;->d:Ljava/lang/String;

    .line 669
    .line 670
    sget-boolean v3, Ll9/d;->v:Z

    .line 671
    .line 672
    if-eqz v3, :cond_20

    .line 673
    .line 674
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 675
    .line 676
    new-instance v4, Ljava/lang/StringBuilder;

    .line 677
    .line 678
    const-string v12, "DEBUG IMAP: encoding "

    .line 679
    .line 680
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    iget-object v12, v0, Ll9/d;->d:Ljava/lang/String;

    .line 684
    .line 685
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v4

    .line 692
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    :cond_20
    invoke-virtual/range {p1 .. p1}, Lj9/m;->w()I

    .line 696
    .line 697
    .line 698
    move-result v3

    .line 699
    iput v3, v0, Ll9/d;->f:I

    .line 700
    .line 701
    sget-boolean v3, Ll9/d;->v:Z

    .line 702
    .line 703
    if-eqz v3, :cond_21

    .line 704
    .line 705
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 706
    .line 707
    new-instance v4, Ljava/lang/StringBuilder;

    .line 708
    .line 709
    const-string v12, "DEBUG IMAP: size "

    .line 710
    .line 711
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 712
    .line 713
    .line 714
    iget v12, v0, Ll9/d;->f:I

    .line 715
    .line 716
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v4

    .line 723
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    :cond_21
    iget v3, v0, Ll9/d;->f:I

    .line 727
    .line 728
    if-ltz v3, :cond_3a

    .line 729
    .line 730
    iget-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 731
    .line 732
    const-string v4, "text"

    .line 733
    .line 734
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 735
    .line 736
    .line 737
    move-result v3

    .line 738
    const-string v4, "BODYSTRUCTURE parse error: bad ``lines\'\' element"

    .line 739
    .line 740
    const-string v12, "DEBUG IMAP: lines "

    .line 741
    .line 742
    if-eqz v3, :cond_24

    .line 743
    .line 744
    invoke-virtual/range {p1 .. p1}, Lj9/m;->w()I

    .line 745
    .line 746
    .line 747
    move-result v2

    .line 748
    iput v2, v0, Ll9/d;->e:I

    .line 749
    .line 750
    sget-boolean v2, Ll9/d;->v:Z

    .line 751
    .line 752
    if-eqz v2, :cond_22

    .line 753
    .line 754
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 755
    .line 756
    new-instance v3, Ljava/lang/StringBuilder;

    .line 757
    .line 758
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 759
    .line 760
    .line 761
    iget v12, v0, Ll9/d;->e:I

    .line 762
    .line 763
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 764
    .line 765
    .line 766
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v3

    .line 770
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    :cond_22
    iget v2, v0, Ll9/d;->e:I

    .line 774
    .line 775
    if-ltz v2, :cond_23

    .line 776
    .line 777
    goto :goto_3

    .line 778
    :cond_23
    new-instance v1, Lj9/j;

    .line 779
    .line 780
    invoke-direct {v1, v4}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    throw v1

    .line 784
    :cond_24
    iget-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 785
    .line 786
    const-string v14, "message"

    .line 787
    .line 788
    invoke-virtual {v3, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 789
    .line 790
    .line 791
    move-result v3

    .line 792
    if-eqz v3, :cond_27

    .line 793
    .line 794
    iget-object v3, v0, Ll9/d;->c:Ljava/lang/String;

    .line 795
    .line 796
    const-string v14, "rfc822"

    .line 797
    .line 798
    invoke-virtual {v3, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 799
    .line 800
    .line 801
    move-result v3

    .line 802
    if-eqz v3, :cond_27

    .line 803
    .line 804
    sget v3, Ll9/d;->u:I

    .line 805
    .line 806
    iput v3, v0, Ll9/d;->q:I

    .line 807
    .line 808
    new-instance v3, Ll9/e;

    .line 809
    .line 810
    invoke-direct {v3, v1}, Ll9/e;-><init>(Ll9/g;)V

    .line 811
    .line 812
    .line 813
    iput-object v3, v0, Ll9/d;->p:Ll9/e;

    .line 814
    .line 815
    new-instance v3, Ll9/d;

    .line 816
    .line 817
    invoke-direct {v3, v1}, Ll9/d;-><init>(Ll9/g;)V

    .line 818
    .line 819
    .line 820
    new-array v2, v2, [Ll9/d;

    .line 821
    .line 822
    const/4 v14, 0x0

    .line 823
    aput-object v3, v2, v14

    .line 824
    .line 825
    iput-object v2, v0, Ll9/d;->o:[Ll9/d;

    .line 826
    .line 827
    invoke-virtual/range {p1 .. p1}, Lj9/m;->w()I

    .line 828
    .line 829
    .line 830
    move-result v2

    .line 831
    iput v2, v0, Ll9/d;->e:I

    .line 832
    .line 833
    sget-boolean v2, Ll9/d;->v:Z

    .line 834
    .line 835
    if-eqz v2, :cond_25

    .line 836
    .line 837
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 838
    .line 839
    new-instance v3, Ljava/lang/StringBuilder;

    .line 840
    .line 841
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    iget v12, v0, Ll9/d;->e:I

    .line 845
    .line 846
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 847
    .line 848
    .line 849
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 854
    .line 855
    .line 856
    :cond_25
    iget v2, v0, Ll9/d;->e:I

    .line 857
    .line 858
    if-ltz v2, :cond_26

    .line 859
    .line 860
    goto :goto_3

    .line 861
    :cond_26
    new-instance v1, Lj9/j;

    .line 862
    .line 863
    invoke-direct {v1, v4}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    throw v1

    .line 867
    :cond_27
    invoke-virtual/range {p1 .. p1}, Lj9/m;->C()V

    .line 868
    .line 869
    .line 870
    invoke-virtual/range {p1 .. p1}, Lj9/m;->o()B

    .line 871
    .line 872
    .line 873
    move-result v2

    .line 874
    int-to-char v2, v2

    .line 875
    invoke-static {v2}, Ljava/lang/Character;->isDigit(C)Z

    .line 876
    .line 877
    .line 878
    move-result v2

    .line 879
    if-nez v2, :cond_39

    .line 880
    .line 881
    :goto_3
    invoke-virtual/range {p1 .. p1}, Lj9/m;->o()B

    .line 882
    .line 883
    .line 884
    move-result v2

    .line 885
    const/16 v3, 0x29

    .line 886
    .line 887
    if-ne v2, v3, :cond_29

    .line 888
    .line 889
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 890
    .line 891
    .line 892
    sget-boolean v1, Ll9/d;->v:Z

    .line 893
    .line 894
    if-eqz v1, :cond_28

    .line 895
    .line 896
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 897
    .line 898
    invoke-virtual {v1, v15}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 899
    .line 900
    .line 901
    :cond_28
    return-void

    .line 902
    :cond_29
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 903
    .line 904
    .line 905
    move-result-object v2

    .line 906
    iput-object v2, v0, Ll9/d;->j:Ljava/lang/String;

    .line 907
    .line 908
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 909
    .line 910
    .line 911
    move-result v2

    .line 912
    const/16 v3, 0x29

    .line 913
    .line 914
    if-ne v2, v3, :cond_2b

    .line 915
    .line 916
    sget-boolean v1, Ll9/d;->v:Z

    .line 917
    .line 918
    if-eqz v1, :cond_2a

    .line 919
    .line 920
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 921
    .line 922
    const-string v2, "DEBUG IMAP: no MD5 DONE"

    .line 923
    .line 924
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 925
    .line 926
    .line 927
    :cond_2a
    return-void

    .line 928
    :cond_2b
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 929
    .line 930
    .line 931
    move-result v2

    .line 932
    const/16 v3, 0x28

    .line 933
    .line 934
    if-ne v2, v3, :cond_2f

    .line 935
    .line 936
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    iput-object v2, v0, Ll9/d;->g:Ljava/lang/String;

    .line 941
    .line 942
    sget-boolean v2, Ll9/d;->v:Z

    .line 943
    .line 944
    if-eqz v2, :cond_2c

    .line 945
    .line 946
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 947
    .line 948
    new-instance v3, Ljava/lang/StringBuilder;

    .line 949
    .line 950
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 951
    .line 952
    .line 953
    iget-object v4, v0, Ll9/d;->g:Ljava/lang/String;

    .line 954
    .line 955
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 956
    .line 957
    .line 958
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v3

    .line 962
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 963
    .line 964
    .line 965
    :cond_2c
    invoke-virtual/range {p0 .. p1}, Ll9/d;->e(Lj9/m;)Ljavax/mail/internet/ParameterList;

    .line 966
    .line 967
    .line 968
    move-result-object v2

    .line 969
    iput-object v2, v0, Ll9/d;->m:Ljavax/mail/internet/ParameterList;

    .line 970
    .line 971
    sget-boolean v2, Ll9/d;->v:Z

    .line 972
    .line 973
    if-eqz v2, :cond_2d

    .line 974
    .line 975
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 976
    .line 977
    new-instance v3, Ljava/lang/StringBuilder;

    .line 978
    .line 979
    const-string v4, "DEBUG IMAP: dParams "

    .line 980
    .line 981
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 982
    .line 983
    .line 984
    iget-object v4, v0, Ll9/d;->m:Ljavax/mail/internet/ParameterList;

    .line 985
    .line 986
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 987
    .line 988
    .line 989
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 990
    .line 991
    .line 992
    move-result-object v3

    .line 993
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 994
    .line 995
    .line 996
    :cond_2d
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 997
    .line 998
    .line 999
    move-result v2

    .line 1000
    const/16 v3, 0x29

    .line 1001
    .line 1002
    if-ne v2, v3, :cond_2e

    .line 1003
    .line 1004
    goto :goto_5

    .line 1005
    :cond_2e
    new-instance v1, Lj9/j;

    .line 1006
    .line 1007
    const-string v2, "BODYSTRUCTURE parse error: missing ``)\'\' at end of disposition"

    .line 1008
    .line 1009
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 1010
    .line 1011
    .line 1012
    throw v1

    .line 1013
    :cond_2f
    const/16 v3, 0x4e

    .line 1014
    .line 1015
    if-eq v2, v3, :cond_31

    .line 1016
    .line 1017
    const/16 v3, 0x6e

    .line 1018
    .line 1019
    if-ne v2, v3, :cond_30

    .line 1020
    .line 1021
    goto :goto_4

    .line 1022
    :cond_30
    new-instance v1, Lj9/j;

    .line 1023
    .line 1024
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1025
    .line 1026
    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    iget-object v4, v0, Ll9/d;->b:Ljava/lang/String;

    .line 1030
    .line 1031
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1032
    .line 1033
    .line 1034
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1035
    .line 1036
    .line 1037
    iget-object v4, v0, Ll9/d;->c:Ljava/lang/String;

    .line 1038
    .line 1039
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    .line 1045
    const-string v4, "bad single part disposition, b "

    .line 1046
    .line 1047
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1048
    .line 1049
    .line 1050
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1051
    .line 1052
    .line 1053
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v2

    .line 1057
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 1058
    .line 1059
    .line 1060
    throw v1

    .line 1061
    :cond_31
    :goto_4
    sget-boolean v2, Ll9/d;->v:Z

    .line 1062
    .line 1063
    if-eqz v2, :cond_32

    .line 1064
    .line 1065
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 1066
    .line 1067
    invoke-virtual {v2, v11}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 1068
    .line 1069
    .line 1070
    :cond_32
    const/4 v2, 0x2

    .line 1071
    invoke-virtual {v1, v2}, Lj9/m;->B(I)V

    .line 1072
    .line 1073
    .line 1074
    :goto_5
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 1075
    .line 1076
    .line 1077
    move-result v2

    .line 1078
    const/16 v3, 0x29

    .line 1079
    .line 1080
    if-ne v2, v3, :cond_34

    .line 1081
    .line 1082
    sget-boolean v1, Ll9/d;->v:Z

    .line 1083
    .line 1084
    if-eqz v1, :cond_33

    .line 1085
    .line 1086
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 1087
    .line 1088
    invoke-virtual {v1, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 1089
    .line 1090
    .line 1091
    :cond_33
    return-void

    .line 1092
    :cond_34
    invoke-virtual/range {p1 .. p1}, Lj9/m;->o()B

    .line 1093
    .line 1094
    .line 1095
    move-result v2

    .line 1096
    const/16 v3, 0x28

    .line 1097
    .line 1098
    if-ne v2, v3, :cond_35

    .line 1099
    .line 1100
    invoke-virtual/range {p1 .. p1}, Lj9/m;->z()[Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v2

    .line 1104
    iput-object v2, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 1105
    .line 1106
    sget-boolean v2, Ll9/d;->v:Z

    .line 1107
    .line 1108
    if-eqz v2, :cond_36

    .line 1109
    .line 1110
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 1111
    .line 1112
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1113
    .line 1114
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1115
    .line 1116
    .line 1117
    iget-object v4, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 1118
    .line 1119
    array-length v4, v4

    .line 1120
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v3

    .line 1127
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 1128
    .line 1129
    .line 1130
    goto :goto_6

    .line 1131
    :cond_35
    invoke-virtual/range {p1 .. p1}, Lj9/m;->x()Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v2

    .line 1135
    if-eqz v2, :cond_36

    .line 1136
    .line 1137
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v3

    .line 1141
    iput-object v3, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 1142
    .line 1143
    sget-boolean v3, Ll9/d;->v:Z

    .line 1144
    .line 1145
    if-eqz v3, :cond_36

    .line 1146
    .line 1147
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 1148
    .line 1149
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1150
    .line 1151
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v2

    .line 1161
    invoke-virtual {v3, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 1162
    .line 1163
    .line 1164
    :cond_36
    :goto_6
    invoke-virtual/range {p1 .. p1}, Lj9/m;->s()B

    .line 1165
    .line 1166
    .line 1167
    move-result v2

    .line 1168
    const/16 v3, 0x20

    .line 1169
    .line 1170
    if-eq v2, v3, :cond_38

    .line 1171
    .line 1172
    sget-boolean v1, Ll9/d;->v:Z

    .line 1173
    .line 1174
    if-eqz v1, :cond_37

    .line 1175
    .line 1176
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 1177
    .line 1178
    const-string v2, "DEBUG IMAP: all DONE"

    .line 1179
    .line 1180
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 1181
    .line 1182
    .line 1183
    :cond_37
    :goto_7
    return-void

    .line 1184
    :cond_38
    invoke-virtual/range {p0 .. p1}, Ll9/d;->d(Lj9/m;)V

    .line 1185
    .line 1186
    .line 1187
    goto :goto_6

    .line 1188
    :cond_39
    new-instance v1, Lj9/j;

    .line 1189
    .line 1190
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1191
    .line 1192
    const-string v3, "BODYSTRUCTURE parse error: server erroneously included ``lines\'\' element with type "

    .line 1193
    .line 1194
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1195
    .line 1196
    .line 1197
    iget-object v3, v0, Ll9/d;->b:Ljava/lang/String;

    .line 1198
    .line 1199
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1200
    .line 1201
    .line 1202
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1203
    .line 1204
    .line 1205
    iget-object v3, v0, Ll9/d;->c:Ljava/lang/String;

    .line 1206
    .line 1207
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1208
    .line 1209
    .line 1210
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v2

    .line 1214
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 1215
    .line 1216
    .line 1217
    throw v1

    .line 1218
    :cond_3a
    new-instance v1, Lj9/j;

    .line 1219
    .line 1220
    const-string v2, "BODYSTRUCTURE parse error: bad ``size\'\' element"

    .line 1221
    .line 1222
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 1223
    .line 1224
    .line 1225
    throw v1

    .line 1226
    :cond_3b
    new-instance v1, Lj9/j;

    .line 1227
    .line 1228
    const-string v2, "BODYSTRUCTURE parse error: missing ``(\'\' at start"

    .line 1229
    .line 1230
    invoke-direct {v1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 1231
    .line 1232
    .line 1233
    throw v1
.end method


# virtual methods
.method public a()Z
    .locals 2

    .line 1
    iget v0, p0, Ll9/d;->q:I

    .line 2
    .line 3
    sget v1, Ll9/d;->t:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public b()Z
    .locals 2

    .line 1
    iget v0, p0, Ll9/d;->q:I

    .line 2
    .line 3
    sget v1, Ll9/d;->u:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public c()Z
    .locals 2

    .line 1
    iget v0, p0, Ll9/d;->q:I

    .line 2
    .line 3
    sget v1, Ll9/d;->s:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final d(Lj9/m;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x28

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Lj9/m;->B(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Ll9/d;->d(Lj9/m;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v1, 0x29

    .line 24
    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    int-to-char v0, v0

    .line 29
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lj9/m;->w()I

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public final e(Lj9/m;)Ljavax/mail/internet/ParameterList;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x28

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne v0, v1, :cond_4

    .line 12
    .line 13
    new-instance v0, Ljavax/mail/internet/ParameterList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljavax/mail/internet/ParameterList;-><init>()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-boolean v3, Ll9/d;->v:Z

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 27
    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v5, "DEBUG IMAP: parameter name "

    .line 31
    .line 32
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    if-eqz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    sget-boolean v4, Ll9/d;->v:Z

    .line 52
    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 56
    .line 57
    new-instance v5, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v6, "DEBUG IMAP: parameter value "

    .line 60
    .line 61
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {v0, v1, v3}, Ljavax/mail/internet/ParameterList;->set(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    const/16 v3, 0x29

    .line 82
    .line 83
    if-ne v1, v3, :cond_0

    .line 84
    .line 85
    const-string p1, "DONE"

    .line 86
    .line 87
    invoke-virtual {v0, v2, p1}, Ljavax/mail/internet/ParameterList;->set(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    move-object v2, v0

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    new-instance p1, Lj9/j;

    .line 93
    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v1, "BODYSTRUCTURE parse error: "

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Ll9/d;->b:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v1, "/"

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, Ll9/d;->c:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, ": "

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v1, "null name in parameter list"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-direct {p1, v0}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1

    .line 134
    :cond_4
    const/16 v1, 0x4e

    .line 135
    .line 136
    if-eq v0, v1, :cond_6

    .line 137
    .line 138
    const/16 v1, 0x6e

    .line 139
    .line 140
    if-ne v0, v1, :cond_5

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    new-instance p1, Lj9/j;

    .line 144
    .line 145
    const-string v0, "Parameter list parse error"

    .line 146
    .line 147
    invoke-direct {p1, v0}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p1

    .line 151
    :cond_6
    :goto_0
    sget-boolean v0, Ll9/d;->v:Z

    .line 152
    .line 153
    if-eqz v0, :cond_7

    .line 154
    .line 155
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 156
    .line 157
    const-string v1, "DEBUG IMAP: parameter list NIL"

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    :cond_7
    const/4 v0, 0x2

    .line 163
    invoke-virtual {p1, v0}, Lj9/m;->B(I)V

    .line 164
    .line 165
    .line 166
    :goto_1
    return-object v2
.end method
