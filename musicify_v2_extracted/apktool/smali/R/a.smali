.class public final LR/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz1/c;)Lp1/j0;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lp1/j0;

    .line 4
    .line 5
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 6
    .line 7
    iget-object v3, v0, Lz1/c;->c:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    move-object v4, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v4, v3

    .line 14
    :goto_0
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_1
    new-instance v4, Landroid/text/SpannableString;

    .line 25
    .line 26
    invoke-direct {v4, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LR/c;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    iput-object v5, v0, LR/c;->a:Landroid/os/Parcel;

    .line 39
    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object v2, v3

    .line 44
    :goto_1
    move-object v3, v2

    .line 45
    check-cast v3, Ljava/util/Collection;

    .line 46
    .line 47
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    const/4 v6, 0x0

    .line 52
    :goto_2
    if-ge v6, v3, :cond_15

    .line 53
    .line 54
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Lz1/c$d;

    .line 59
    .line 60
    iget-object v8, v7, Lz1/c$d;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v8, Lz1/L;

    .line 63
    .line 64
    iget-object v9, v0, LR/c;->a:Landroid/os/Parcel;

    .line 65
    .line 66
    invoke-virtual {v9}, Landroid/os/Parcel;->recycle()V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    iput-object v9, v0, LR/c;->a:Landroid/os/Parcel;

    .line 74
    .line 75
    iget-object v9, v8, Lz1/L;->a:LK1/k;

    .line 76
    .line 77
    invoke-interface {v9}, LK1/k;->a()J

    .line 78
    .line 79
    .line 80
    move-result-wide v9

    .line 81
    sget-wide v11, LV0/y;->i:J

    .line 82
    .line 83
    invoke-static {v9, v10, v11, v12}, LV0/y;->c(JJ)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    const/4 v10, 0x1

    .line 88
    if-nez v9, :cond_3

    .line 89
    .line 90
    invoke-virtual {v0, v10}, LR/c;->a(B)V

    .line 91
    .line 92
    .line 93
    iget-object v9, v8, Lz1/L;->a:LK1/k;

    .line 94
    .line 95
    invoke-interface {v9}, LK1/k;->a()J

    .line 96
    .line 97
    .line 98
    move-result-wide v13

    .line 99
    iget-object v9, v0, LR/c;->a:Landroid/os/Parcel;

    .line 100
    .line 101
    invoke-virtual {v9, v13, v14}, Landroid/os/Parcel;->writeLong(J)V

    .line 102
    .line 103
    .line 104
    :cond_3
    sget-wide v13, LO1/p;->c:J

    .line 105
    .line 106
    move v9, v6

    .line 107
    iget-wide v5, v8, Lz1/L;->b:J

    .line 108
    .line 109
    invoke-static {v5, v6, v13, v14}, LO1/p;->a(JJ)Z

    .line 110
    .line 111
    .line 112
    move-result v15

    .line 113
    const/4 v10, 0x2

    .line 114
    if-nez v15, :cond_4

    .line 115
    .line 116
    invoke-virtual {v0, v10}, LR/c;->a(B)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v5, v6}, LR/c;->c(J)V

    .line 120
    .line 121
    .line 122
    :cond_4
    const/4 v5, 0x3

    .line 123
    iget-object v6, v8, Lz1/L;->c:LD1/p;

    .line 124
    .line 125
    if-eqz v6, :cond_5

    .line 126
    .line 127
    invoke-virtual {v0, v5}, LR/c;->a(B)V

    .line 128
    .line 129
    .line 130
    iget-object v15, v0, LR/c;->a:Landroid/os/Parcel;

    .line 131
    .line 132
    iget v6, v6, LD1/p;->a:I

    .line 133
    .line 134
    invoke-virtual {v15, v6}, Landroid/os/Parcel;->writeInt(I)V

    .line 135
    .line 136
    .line 137
    :cond_5
    iget-object v6, v8, Lz1/L;->d:LD1/n;

    .line 138
    .line 139
    if-eqz v6, :cond_8

    .line 140
    .line 141
    const/4 v15, 0x4

    .line 142
    invoke-virtual {v0, v15}, LR/c;->a(B)V

    .line 143
    .line 144
    .line 145
    iget v6, v6, LD1/n;->a:I

    .line 146
    .line 147
    if-nez v6, :cond_7

    .line 148
    .line 149
    :cond_6
    const/4 v15, 0x0

    .line 150
    goto :goto_3

    .line 151
    :cond_7
    const/4 v15, 0x1

    .line 152
    if-ne v6, v15, :cond_6

    .line 153
    .line 154
    const/4 v15, 0x1

    .line 155
    :goto_3
    invoke-virtual {v0, v15}, LR/c;->a(B)V

    .line 156
    .line 157
    .line 158
    :cond_8
    iget-object v6, v8, Lz1/L;->e:LD1/o;

    .line 159
    .line 160
    if-eqz v6, :cond_d

    .line 161
    .line 162
    const/4 v15, 0x5

    .line 163
    invoke-virtual {v0, v15}, LR/c;->a(B)V

    .line 164
    .line 165
    .line 166
    iget v6, v6, LD1/o;->a:I

    .line 167
    .line 168
    if-nez v6, :cond_a

    .line 169
    .line 170
    :cond_9
    const/4 v10, 0x0

    .line 171
    goto :goto_4

    .line 172
    :cond_a
    const v15, 0xffff

    .line 173
    .line 174
    .line 175
    if-ne v6, v15, :cond_b

    .line 176
    .line 177
    const/4 v10, 0x1

    .line 178
    goto :goto_4

    .line 179
    :cond_b
    const/4 v15, 0x1

    .line 180
    if-ne v6, v15, :cond_c

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_c
    if-ne v6, v10, :cond_9

    .line 184
    .line 185
    move v10, v5

    .line 186
    :goto_4
    invoke-virtual {v0, v10}, LR/c;->a(B)V

    .line 187
    .line 188
    .line 189
    :cond_d
    iget-object v5, v8, Lz1/L;->g:Ljava/lang/String;

    .line 190
    .line 191
    if-eqz v5, :cond_e

    .line 192
    .line 193
    const/4 v6, 0x6

    .line 194
    invoke-virtual {v0, v6}, LR/c;->a(B)V

    .line 195
    .line 196
    .line 197
    iget-object v6, v0, LR/c;->a:Landroid/os/Parcel;

    .line 198
    .line 199
    invoke-virtual {v6, v5}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    :cond_e
    iget-wide v5, v8, Lz1/L;->h:J

    .line 203
    .line 204
    invoke-static {v5, v6, v13, v14}, LO1/p;->a(JJ)Z

    .line 205
    .line 206
    .line 207
    move-result v10

    .line 208
    if-nez v10, :cond_f

    .line 209
    .line 210
    const/4 v10, 0x7

    .line 211
    invoke-virtual {v0, v10}, LR/c;->a(B)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v5, v6}, LR/c;->c(J)V

    .line 215
    .line 216
    .line 217
    :cond_f
    iget-object v5, v8, Lz1/L;->i:LK1/a;

    .line 218
    .line 219
    if-eqz v5, :cond_10

    .line 220
    .line 221
    const/16 v6, 0x8

    .line 222
    .line 223
    invoke-virtual {v0, v6}, LR/c;->a(B)V

    .line 224
    .line 225
    .line 226
    iget v5, v5, LK1/a;->a:F

    .line 227
    .line 228
    invoke-virtual {v0, v5}, LR/c;->b(F)V

    .line 229
    .line 230
    .line 231
    :cond_10
    iget-object v5, v8, Lz1/L;->j:LK1/l;

    .line 232
    .line 233
    if-eqz v5, :cond_11

    .line 234
    .line 235
    const/16 v6, 0x9

    .line 236
    .line 237
    invoke-virtual {v0, v6}, LR/c;->a(B)V

    .line 238
    .line 239
    .line 240
    iget v6, v5, LK1/l;->a:F

    .line 241
    .line 242
    invoke-virtual {v0, v6}, LR/c;->b(F)V

    .line 243
    .line 244
    .line 245
    iget v5, v5, LK1/l;->b:F

    .line 246
    .line 247
    invoke-virtual {v0, v5}, LR/c;->b(F)V

    .line 248
    .line 249
    .line 250
    :cond_11
    iget-wide v5, v8, Lz1/L;->l:J

    .line 251
    .line 252
    invoke-static {v5, v6, v11, v12}, LV0/y;->c(JJ)Z

    .line 253
    .line 254
    .line 255
    move-result v10

    .line 256
    if-nez v10, :cond_12

    .line 257
    .line 258
    const/16 v10, 0xa

    .line 259
    .line 260
    invoke-virtual {v0, v10}, LR/c;->a(B)V

    .line 261
    .line 262
    .line 263
    iget-object v10, v0, LR/c;->a:Landroid/os/Parcel;

    .line 264
    .line 265
    invoke-virtual {v10, v5, v6}, Landroid/os/Parcel;->writeLong(J)V

    .line 266
    .line 267
    .line 268
    :cond_12
    iget-object v5, v8, Lz1/L;->m:LK1/i;

    .line 269
    .line 270
    if-eqz v5, :cond_13

    .line 271
    .line 272
    const/16 v6, 0xb

    .line 273
    .line 274
    invoke-virtual {v0, v6}, LR/c;->a(B)V

    .line 275
    .line 276
    .line 277
    iget-object v6, v0, LR/c;->a:Landroid/os/Parcel;

    .line 278
    .line 279
    iget v5, v5, LK1/i;->a:I

    .line 280
    .line 281
    invoke-virtual {v6, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 282
    .line 283
    .line 284
    :cond_13
    iget-object v5, v8, Lz1/L;->n:LV0/e0;

    .line 285
    .line 286
    if-eqz v5, :cond_14

    .line 287
    .line 288
    const/16 v6, 0xc

    .line 289
    .line 290
    invoke-virtual {v0, v6}, LR/c;->a(B)V

    .line 291
    .line 292
    .line 293
    iget-object v6, v0, LR/c;->a:Landroid/os/Parcel;

    .line 294
    .line 295
    iget-wide v10, v5, LV0/e0;->a:J

    .line 296
    .line 297
    invoke-virtual {v6, v10, v11}, Landroid/os/Parcel;->writeLong(J)V

    .line 298
    .line 299
    .line 300
    iget-wide v10, v5, LV0/e0;->b:J

    .line 301
    .line 302
    const/16 v6, 0x20

    .line 303
    .line 304
    shr-long v12, v10, v6

    .line 305
    .line 306
    long-to-int v6, v12

    .line 307
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    invoke-virtual {v0, v6}, LR/c;->b(F)V

    .line 312
    .line 313
    .line 314
    const-wide v12, 0xffffffffL

    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    and-long/2addr v10, v12

    .line 320
    long-to-int v6, v10

    .line 321
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 322
    .line 323
    .line 324
    move-result v6

    .line 325
    invoke-virtual {v0, v6}, LR/c;->b(F)V

    .line 326
    .line 327
    .line 328
    iget v5, v5, LV0/e0;->c:F

    .line 329
    .line 330
    invoke-virtual {v0, v5}, LR/c;->b(F)V

    .line 331
    .line 332
    .line 333
    :cond_14
    new-instance v5, Landroid/text/Annotation;

    .line 334
    .line 335
    iget-object v6, v0, LR/c;->a:Landroid/os/Parcel;

    .line 336
    .line 337
    invoke-virtual {v6}, Landroid/os/Parcel;->marshall()[B

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    const/4 v8, 0x0

    .line 342
    invoke-static {v6, v8}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v6

    .line 346
    const-string v10, "androidx.compose.text.SpanStyle"

    .line 347
    .line 348
    invoke-direct {v5, v10, v6}, Landroid/text/Annotation;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    const/16 v6, 0x21

    .line 352
    .line 353
    iget v10, v7, Lz1/c$d;->b:I

    .line 354
    .line 355
    iget v7, v7, Lz1/c$d;->c:I

    .line 356
    .line 357
    invoke-virtual {v4, v5, v10, v7, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 358
    .line 359
    .line 360
    add-int/lit8 v6, v9, 0x1

    .line 361
    .line 362
    goto/16 :goto_2

    .line 363
    .line 364
    :cond_15
    move-object v0, v4

    .line 365
    :goto_5
    const-string v2, "plain text"

    .line 366
    .line 367
    invoke-static {v2, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    invoke-direct {v1, v0}, Lp1/j0;-><init>(Landroid/content/ClipData;)V

    .line 372
    .line 373
    .line 374
    return-object v1
.end method
