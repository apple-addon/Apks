.class public final Ll0/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLE1/q;[Ljava/lang/String;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget v4, v1, LE1/q;->e:I

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    const/4 v6, 0x5

    .line 12
    const/4 v7, 0x7

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x6

    .line 15
    const/4 v10, 0x3

    .line 16
    const/4 v11, 0x2

    .line 17
    iget-boolean v12, v1, LE1/q;->a:Z

    .line 18
    .line 19
    if-ne v4, v3, :cond_1

    .line 20
    .line 21
    if-eqz v12, :cond_0

    .line 22
    .line 23
    :goto_0
    move v4, v9

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v4, v8

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    if-nez v4, :cond_2

    .line 28
    .line 29
    move v4, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    if-ne v4, v11, :cond_3

    .line 32
    .line 33
    move v4, v11

    .line 34
    goto :goto_1

    .line 35
    :cond_3
    if-ne v4, v9, :cond_4

    .line 36
    .line 37
    move v4, v6

    .line 38
    goto :goto_1

    .line 39
    :cond_4
    if-ne v4, v6, :cond_5

    .line 40
    .line 41
    move v4, v7

    .line 42
    goto :goto_1

    .line 43
    :cond_5
    if-ne v4, v10, :cond_6

    .line 44
    .line 45
    move v4, v10

    .line 46
    goto :goto_1

    .line 47
    :cond_6
    if-ne v4, v5, :cond_7

    .line 48
    .line 49
    move v4, v5

    .line 50
    goto :goto_1

    .line 51
    :cond_7
    if-ne v4, v7, :cond_1c

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :goto_1
    iput v4, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 55
    .line 56
    sget-object v4, LG1/c;->c:LG1/c;

    .line 57
    .line 58
    iget-object v13, v1, LE1/q;->f:LG1/c;

    .line 59
    .line 60
    invoke-static {v13, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_8

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    iput-object v4, v0, Landroid/view/inputmethod/EditorInfo;->hintLocales:Landroid/os/LocaleList;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_8
    new-instance v4, Ljava/util/ArrayList;

    .line 71
    .line 72
    const/16 v14, 0xa

    .line 73
    .line 74
    invoke-static {v13, v14}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    invoke-direct {v4, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 79
    .line 80
    .line 81
    iget-object v13, v13, LG1/c;->a:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object v13

    .line 87
    :goto_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v14

    .line 91
    if-eqz v14, :cond_9

    .line 92
    .line 93
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    check-cast v14, LG1/b;

    .line 98
    .line 99
    iget-object v14, v14, LG1/b;->a:Ljava/util/Locale;

    .line 100
    .line 101
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_9
    new-array v13, v8, [Ljava/util/Locale;

    .line 106
    .line 107
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, [Ljava/util/Locale;

    .line 112
    .line 113
    array-length v13, v4

    .line 114
    invoke-static {v4, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    check-cast v4, [Ljava/util/Locale;

    .line 119
    .line 120
    new-instance v13, Landroid/os/LocaleList;

    .line 121
    .line 122
    invoke-direct {v13, v4}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    .line 123
    .line 124
    .line 125
    iput-object v13, v0, Landroid/view/inputmethod/EditorInfo;->hintLocales:Landroid/os/LocaleList;

    .line 126
    .line 127
    :goto_3
    const/16 v4, 0x8

    .line 128
    .line 129
    iget v13, v1, LE1/q;->d:I

    .line 130
    .line 131
    if-ne v13, v3, :cond_a

    .line 132
    .line 133
    :goto_4
    move v5, v3

    .line 134
    goto :goto_5

    .line 135
    :cond_a
    if-ne v13, v11, :cond_b

    .line 136
    .line 137
    iget v5, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 138
    .line 139
    const/high16 v6, -0x80000000

    .line 140
    .line 141
    or-int/2addr v5, v6

    .line 142
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_b
    if-ne v13, v10, :cond_c

    .line 146
    .line 147
    move v5, v11

    .line 148
    goto :goto_5

    .line 149
    :cond_c
    if-ne v13, v5, :cond_d

    .line 150
    .line 151
    move v5, v10

    .line 152
    goto :goto_5

    .line 153
    :cond_d
    if-ne v13, v6, :cond_e

    .line 154
    .line 155
    const/16 v5, 0x11

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_e
    if-ne v13, v9, :cond_f

    .line 159
    .line 160
    const/16 v5, 0x21

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_f
    if-ne v13, v7, :cond_10

    .line 164
    .line 165
    const/16 v5, 0x81

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_10
    if-ne v13, v4, :cond_11

    .line 169
    .line 170
    const/16 v5, 0x12

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_11
    const/16 v5, 0x9

    .line 174
    .line 175
    if-ne v13, v5, :cond_1b

    .line 176
    .line 177
    const/16 v5, 0x2002

    .line 178
    .line 179
    :goto_5
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 180
    .line 181
    if-nez v12, :cond_12

    .line 182
    .line 183
    and-int/lit8 v6, v5, 0x1

    .line 184
    .line 185
    if-ne v6, v3, :cond_12

    .line 186
    .line 187
    const/high16 v6, 0x20000

    .line 188
    .line 189
    or-int/2addr v5, v6

    .line 190
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 191
    .line 192
    iget v5, v1, LE1/q;->e:I

    .line 193
    .line 194
    if-ne v5, v3, :cond_12

    .line 195
    .line 196
    iget v5, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 197
    .line 198
    const/high16 v6, 0x40000000    # 2.0f

    .line 199
    .line 200
    or-int/2addr v5, v6

    .line 201
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 202
    .line 203
    :cond_12
    iget v5, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 204
    .line 205
    and-int/lit8 v6, v5, 0x1

    .line 206
    .line 207
    if-ne v6, v3, :cond_16

    .line 208
    .line 209
    iget v6, v1, LE1/q;->b:I

    .line 210
    .line 211
    if-ne v6, v3, :cond_13

    .line 212
    .line 213
    or-int/lit16 v5, v5, 0x1000

    .line 214
    .line 215
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_13
    if-ne v6, v11, :cond_14

    .line 219
    .line 220
    or-int/lit16 v5, v5, 0x2000

    .line 221
    .line 222
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_14
    if-ne v6, v10, :cond_15

    .line 226
    .line 227
    or-int/lit16 v5, v5, 0x4000

    .line 228
    .line 229
    iput v5, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 230
    .line 231
    :cond_15
    :goto_6
    iget-boolean v1, v1, LE1/q;->c:Z

    .line 232
    .line 233
    if-eqz v1, :cond_16

    .line 234
    .line 235
    iget v1, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 236
    .line 237
    const v5, 0x8000

    .line 238
    .line 239
    .line 240
    or-int/2addr v1, v5

    .line 241
    iput v1, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 242
    .line 243
    :cond_16
    sget v1, Lz1/W;->c:I

    .line 244
    .line 245
    const/16 v1, 0x20

    .line 246
    .line 247
    shr-long v5, p2, v1

    .line 248
    .line 249
    long-to-int v1, v5

    .line 250
    iput v1, v0, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    .line 251
    .line 252
    const-wide v5, 0xffffffffL

    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    and-long v5, p2, v5

    .line 258
    .line 259
    long-to-int v1, v5

    .line 260
    iput v1, v0, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    .line 261
    .line 262
    move-object/from16 v1, p1

    .line 263
    .line 264
    invoke-virtual {v0, v1, v8}, Landroid/view/inputmethod/EditorInfo;->setInitialSurroundingSubText(Ljava/lang/CharSequence;I)V

    .line 265
    .line 266
    .line 267
    if-eqz v2, :cond_17

    .line 268
    .line 269
    iput-object v2, v0, Landroid/view/inputmethod/EditorInfo;->contentMimeTypes:[Ljava/lang/String;

    .line 270
    .line 271
    :cond_17
    iget v1, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 272
    .line 273
    const/high16 v2, 0x2000000

    .line 274
    .line 275
    or-int/2addr v1, v2

    .line 276
    iput v1, v0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 277
    .line 278
    sget-boolean v1, Lj0/d;->a:Z

    .line 279
    .line 280
    if-eqz v1, :cond_1a

    .line 281
    .line 282
    if-ne v13, v7, :cond_18

    .line 283
    .line 284
    goto :goto_7

    .line 285
    :cond_18
    if-ne v13, v4, :cond_19

    .line 286
    .line 287
    goto :goto_7

    .line 288
    :cond_19
    invoke-static {v0, v3}, Lz2/a;->a(Landroid/view/inputmethod/EditorInfo;Z)V

    .line 289
    .line 290
    .line 291
    invoke-static {}, La5/f;->a()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    move-result-object v14

    .line 295
    invoke-static {}, Lee/l;->b()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    move-result-object v15

    .line 299
    invoke-static {}, La5/g;->a()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    move-result-object v16

    .line 303
    invoke-static {}, La5/h;->a()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    move-result-object v17

    .line 307
    invoke-static {}, Lee/m;->b()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    move-result-object v18

    .line 311
    invoke-static {}, Lee/n;->b()Ljava/lang/Class;

    .line 312
    .line 313
    .line 314
    move-result-object v19

    .line 315
    invoke-static {}, Lee/o;->a()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    move-result-object v20

    .line 319
    filled-new-array/range {v14 .. v20}, [Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-static {v0, v1}, LV0/F;->b(Landroid/view/inputmethod/EditorInfo;Ljava/util/List;)V

    .line 328
    .line 329
    .line 330
    invoke-static {}, La5/f;->a()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-static {}, Lee/l;->b()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-static {}, La5/g;->a()Ljava/lang/Class;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    invoke-static {}, La5/h;->a()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    filled-new-array {v1, v2, v3, v4}, [Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-static {v0, v1}, Ll0/F;->a(Landroid/view/inputmethod/EditorInfo;Ljava/util/Set;)V

    .line 355
    .line 356
    .line 357
    return-void

    .line 358
    :cond_1a
    :goto_7
    invoke-static {v0, v8}, Lz2/a;->a(Landroid/view/inputmethod/EditorInfo;Z)V

    .line 359
    .line 360
    .line 361
    return-void

    .line 362
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 363
    .line 364
    const-string v1, "Invalid Keyboard Type"

    .line 365
    .line 366
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    throw v0

    .line 370
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 371
    .line 372
    const-string v1, "invalid ImeAction"

    .line 373
    .line 374
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    throw v0
.end method
