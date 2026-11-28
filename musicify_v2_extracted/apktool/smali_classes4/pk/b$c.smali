.class public final Lpk/b$c;
.super Lpk/b$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lpk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final d:Ljk/u;

.field public e:J

.field public f:Z

.field public final synthetic g:Lpk/b;


# direct methods
.method public constructor <init>(Lpk/b;Ljk/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/u;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lpk/b$c;->g:Lpk/b;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lpk/b$a;-><init>(Lpk/b;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lpk/b$c;->d:Ljk/u;

    .line 12
    .line 13
    const-wide/16 p1, -0x1

    .line 14
    .line 15
    iput-wide p1, p0, Lpk/b$c;->e:J

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lpk/b$c;->f:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpk/b$a;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lpk/b$c;->f:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-static {p0}, Lkk/b;->h(Lwk/I;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lpk/b$c;->g:Lpk/b;

    .line 19
    .line 20
    iget-object v0, v0, Lpk/b;->b:Lnk/g;

    .line 21
    .line 22
    invoke-virtual {v0}, Lnk/g;->k()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lpk/b$a;->a()V

    .line 26
    .line 27
    .line 28
    :cond_1
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Lpk/b$a;->b:Z

    .line 30
    .line 31
    return-void
.end method

.method public final m0(Lwk/f;J)J
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v2, p2

    .line 6
    .line 7
    const-string v4, "sink"

    .line 8
    .line 9
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    cmp-long v6, v2, v4

    .line 15
    .line 16
    if-ltz v6, :cond_10

    .line 17
    .line 18
    iget-boolean v6, v0, Lpk/b$a;->b:Z

    .line 19
    .line 20
    if-nez v6, :cond_f

    .line 21
    .line 22
    iget-boolean v6, v0, Lpk/b$c;->f:Z

    .line 23
    .line 24
    const-wide/16 v7, -0x1

    .line 25
    .line 26
    if-nez v6, :cond_0

    .line 27
    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :cond_0
    iget-wide v9, v0, Lpk/b$c;->e:J

    .line 31
    .line 32
    cmp-long v6, v9, v4

    .line 33
    .line 34
    iget-object v11, v0, Lpk/b$c;->g:Lpk/b;

    .line 35
    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    cmp-long v6, v9, v7

    .line 39
    .line 40
    if-nez v6, :cond_c

    .line 41
    .line 42
    :cond_1
    const-string v6, "expected chunk size and optional extensions but was \""

    .line 43
    .line 44
    cmp-long v9, v9, v7

    .line 45
    .line 46
    if-eqz v9, :cond_2

    .line 47
    .line 48
    iget-object v9, v11, Lpk/b;->c:Lwk/C;

    .line 49
    .line 50
    const-wide v12, 0x7fffffffffffffffL

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    invoke-virtual {v9, v12, v13}, Lwk/C;->o(J)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    :cond_2
    :try_start_0
    iget-object v9, v11, Lpk/b;->c:Lwk/C;

    .line 59
    .line 60
    const-wide/16 v12, 0x1

    .line 61
    .line 62
    invoke-virtual {v9, v12, v13}, Lwk/C;->p(J)V

    .line 63
    .line 64
    .line 65
    const/4 v10, 0x0

    .line 66
    move v12, v10

    .line 67
    :goto_0
    add-int/lit8 v13, v12, 0x1

    .line 68
    .line 69
    int-to-long v14, v13

    .line 70
    invoke-virtual {v9, v14, v15}, Lwk/C;->s(J)Z

    .line 71
    .line 72
    .line 73
    move-result v14

    .line 74
    iget-object v15, v9, Lwk/C;->b:Lwk/f;

    .line 75
    .line 76
    if-eqz v14, :cond_8

    .line 77
    .line 78
    move-wide/from16 v16, v4

    .line 79
    .line 80
    int-to-long v4, v12

    .line 81
    invoke-virtual {v15, v4, v5}, Lwk/f;->i(J)B

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    const/16 v5, 0x30

    .line 86
    .line 87
    if-lt v4, v5, :cond_3

    .line 88
    .line 89
    const/16 v5, 0x39

    .line 90
    .line 91
    if-le v4, v5, :cond_5

    .line 92
    .line 93
    :cond_3
    const/16 v5, 0x61

    .line 94
    .line 95
    if-lt v4, v5, :cond_4

    .line 96
    .line 97
    const/16 v5, 0x66

    .line 98
    .line 99
    if-le v4, v5, :cond_5

    .line 100
    .line 101
    :cond_4
    const/16 v5, 0x41

    .line 102
    .line 103
    if-lt v4, v5, :cond_6

    .line 104
    .line 105
    const/16 v5, 0x46

    .line 106
    .line 107
    if-le v4, v5, :cond_5

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_5
    move v12, v13

    .line 111
    move-wide/from16 v4, v16

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_6
    :goto_1
    if-eqz v12, :cond_7

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_7
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 118
    .line 119
    const/16 v1, 0x10

    .line 120
    .line 121
    invoke-static {v1}, LGj/a;->h(I)V

    .line 122
    .line 123
    .line 124
    invoke-static {v4, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    const-string v2, "toString(...)"

    .line 129
    .line 130
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v2, "Expected leading [0-9a-fA-F] character but was 0x"

    .line 134
    .line 135
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_8
    move-wide/from16 v16, v4

    .line 144
    .line 145
    :goto_2
    invoke-virtual {v15}, Lwk/f;->r()J

    .line 146
    .line 147
    .line 148
    move-result-wide v4

    .line 149
    iput-wide v4, v0, Lpk/b$c;->e:J

    .line 150
    .line 151
    iget-object v4, v11, Lpk/b;->c:Lwk/C;

    .line 152
    .line 153
    const-wide v12, 0x7fffffffffffffffL

    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    invoke-virtual {v4, v12, v13}, Lwk/C;->o(J)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-static {v4}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    iget-wide v12, v0, Lpk/b$c;->e:J

    .line 171
    .line 172
    cmp-long v5, v12, v16

    .line 173
    .line 174
    if-ltz v5, :cond_e

    .line 175
    .line 176
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-lez v5, :cond_9

    .line 181
    .line 182
    const-string v5, ";"

    .line 183
    .line 184
    invoke-static {v4, v5, v10}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 185
    .line 186
    .line 187
    move-result v5
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 188
    if-eqz v5, :cond_e

    .line 189
    .line 190
    :cond_9
    iget-wide v4, v0, Lpk/b$c;->e:J

    .line 191
    .line 192
    cmp-long v4, v4, v16

    .line 193
    .line 194
    if-nez v4, :cond_b

    .line 195
    .line 196
    iput-boolean v10, v0, Lpk/b$c;->f:Z

    .line 197
    .line 198
    iget-object v4, v11, Lpk/b;->f:Lpk/a;

    .line 199
    .line 200
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    new-instance v5, Ljk/t$a;

    .line 204
    .line 205
    invoke-direct {v5}, Ljk/t$a;-><init>()V

    .line 206
    .line 207
    .line 208
    :goto_3
    iget-object v6, v4, Lpk/a;->a:Lwk/C;

    .line 209
    .line 210
    iget-wide v9, v4, Lpk/a;->b:J

    .line 211
    .line 212
    invoke-virtual {v6, v9, v10}, Lwk/C;->o(J)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    iget-wide v9, v4, Lpk/a;->b:J

    .line 217
    .line 218
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 219
    .line 220
    .line 221
    move-result v12

    .line 222
    int-to-long v12, v12

    .line 223
    sub-long/2addr v9, v12

    .line 224
    iput-wide v9, v4, Lpk/a;->b:J

    .line 225
    .line 226
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 227
    .line 228
    .line 229
    move-result v9

    .line 230
    if-nez v9, :cond_a

    .line 231
    .line 232
    invoke-virtual {v5}, Ljk/t$a;->e()Ljk/t;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    iput-object v4, v11, Lpk/b;->g:Ljk/t;

    .line 237
    .line 238
    iget-object v4, v11, Lpk/b;->a:Ljk/y;

    .line 239
    .line 240
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    iget-object v5, v11, Lpk/b;->g:Ljk/t;

    .line 244
    .line 245
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    iget-object v4, v4, Ljk/y;->k:Ljk/m;

    .line 249
    .line 250
    iget-object v6, v0, Lpk/b$c;->d:Ljk/u;

    .line 251
    .line 252
    invoke-static {v4, v6, v5}, Lok/e;->b(Ljk/m;Ljk/u;Ljk/t;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0}, Lpk/b$a;->a()V

    .line 256
    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_a
    invoke-virtual {v5, v6}, Ljk/t$a;->b(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    goto :goto_3

    .line 263
    :cond_b
    :goto_4
    iget-boolean v4, v0, Lpk/b$c;->f:Z

    .line 264
    .line 265
    if-nez v4, :cond_c

    .line 266
    .line 267
    :goto_5
    return-wide v7

    .line 268
    :cond_c
    iget-wide v4, v0, Lpk/b$c;->e:J

    .line 269
    .line 270
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 271
    .line 272
    .line 273
    move-result-wide v2

    .line 274
    invoke-super {v0, v1, v2, v3}, Lpk/b$a;->m0(Lwk/f;J)J

    .line 275
    .line 276
    .line 277
    move-result-wide v1

    .line 278
    cmp-long v3, v1, v7

    .line 279
    .line 280
    if-eqz v3, :cond_d

    .line 281
    .line 282
    iget-wide v3, v0, Lpk/b$c;->e:J

    .line 283
    .line 284
    sub-long/2addr v3, v1

    .line 285
    iput-wide v3, v0, Lpk/b$c;->e:J

    .line 286
    .line 287
    return-wide v1

    .line 288
    :cond_d
    iget-object v1, v11, Lpk/b;->b:Lnk/g;

    .line 289
    .line 290
    invoke-virtual {v1}, Lnk/g;->k()V

    .line 291
    .line 292
    .line 293
    new-instance v1, Ljava/net/ProtocolException;

    .line 294
    .line 295
    const-string v2, "unexpected end of stream"

    .line 296
    .line 297
    invoke-direct {v1, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0}, Lpk/b$a;->a()V

    .line 301
    .line 302
    .line 303
    throw v1

    .line 304
    :cond_e
    :try_start_1
    new-instance v1, Ljava/net/ProtocolException;

    .line 305
    .line 306
    new-instance v2, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    iget-wide v5, v0, Lpk/b$c;->e:J

    .line 312
    .line 313
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const/16 v0, 0x22

    .line 320
    .line 321
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    throw v1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 332
    :catch_0
    move-exception v0

    .line 333
    new-instance v1, Ljava/net/ProtocolException;

    .line 334
    .line 335
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw v1

    .line 343
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 344
    .line 345
    const-string v1, "closed"

    .line 346
    .line 347
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    throw v0

    .line 351
    :cond_10
    const-string v0, "byteCount < 0: "

    .line 352
    .line 353
    invoke-static {v2, v3, v0}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v1
.end method
