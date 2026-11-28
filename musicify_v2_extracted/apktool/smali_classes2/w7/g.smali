.class public final Lw7/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;Lz0/n;I)V
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "onClickAddSong"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, -0x68ed47d3

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p1

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x4

    .line 24
    const/4 v11, 0x2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    move v2, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v2, v11

    .line 30
    :goto_0
    or-int/2addr v2, v1

    .line 31
    and-int/lit8 v4, v2, 0x3

    .line 32
    .line 33
    if-ne v4, v11, :cond_2

    .line 34
    .line 35
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_2
    :goto_1
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 48
    .line 49
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    move-object v12, v4

    .line 54
    check-cast v12, Landroid/content/Context;

    .line 55
    .line 56
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 57
    .line 58
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 59
    .line 60
    sget v5, Lw7/e;->a:F

    .line 61
    .line 62
    invoke-static {v13, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const/high16 v6, 0x3f800000    # 1.0f

    .line 67
    .line 68
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v14

    .line 72
    const v5, -0x29b1a0ce

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 76
    .line 77
    .line 78
    and-int/lit8 v2, v2, 0xe

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    const/4 v6, 0x1

    .line 82
    if-ne v2, v3, :cond_3

    .line 83
    .line 84
    move v2, v6

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    move v2, v5

    .line 87
    :goto_2
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-nez v2, :cond_4

    .line 92
    .line 93
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 94
    .line 95
    if-ne v3, v2, :cond_5

    .line 96
    .line 97
    :cond_4
    new-instance v3, Lcb/s;

    .line 98
    .line 99
    const/4 v2, 0x1

    .line 100
    invoke-direct {v3, v2, v0}, Lcb/s;-><init>(ILoi/a;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_5
    move-object/from16 v18, v3

    .line 107
    .line 108
    check-cast v18, Loi/a;

    .line 109
    .line 110
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 111
    .line 112
    .line 113
    const/16 v16, 0x0

    .line 114
    .line 115
    const/16 v17, 0x0

    .line 116
    .line 117
    const/4 v15, 0x0

    .line 118
    const/16 v19, 0xf

    .line 119
    .line 120
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v20

    .line 124
    sget v21, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 125
    .line 126
    const/16 v22, 0x0

    .line 127
    .line 128
    const/16 v24, 0x0

    .line 129
    .line 130
    const/16 v25, 0xa

    .line 131
    .line 132
    move/from16 v23, v21

    .line 133
    .line 134
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->u(LO0/i;)LO0/i;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    sget-object v3, LS/e;->a:LS/e$k;

    .line 143
    .line 144
    const/16 v7, 0x30

    .line 145
    .line 146
    invoke-static {v3, v4, v8, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    iget-wide v9, v8, Lz0/q;->T:J

    .line 151
    .line 152
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    invoke-static {v2, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 165
    .line 166
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 170
    .line 171
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 172
    .line 173
    .line 174
    iget-boolean v14, v8, Lz0/q;->S:Z

    .line 175
    .line 176
    if-eqz v14, :cond_6

    .line 177
    .line 178
    invoke-virtual {v8, v10}, Lz0/q;->H(Loi/a;)V

    .line 179
    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_6
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 183
    .line 184
    .line 185
    :goto_3
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 186
    .line 187
    invoke-static {v3, v10, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 188
    .line 189
    .line 190
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 191
    .line 192
    invoke-static {v9, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 193
    .line 194
    .line 195
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 200
    .line 201
    invoke-static {v8, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 202
    .line 203
    .line 204
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 205
    .line 206
    invoke-static {v8, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 207
    .line 208
    .line 209
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 210
    .line 211
    invoke-static {v2, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 215
    .line 216
    invoke-static {v13, v2, v11}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    int-to-float v3, v7

    .line 221
    invoke-static {v2, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    const v3, 0x7f08079c

    .line 226
    .line 227
    .line 228
    const/16 v4, 0x36

    .line 229
    .line 230
    invoke-static {v3, v8, v4}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    move v4, v6

    .line 235
    sget-wide v6, LV0/y;->i:J

    .line 236
    .line 237
    const/4 v10, 0x0

    .line 238
    move v9, v4

    .line 239
    const/4 v4, 0x0

    .line 240
    move v14, v9

    .line 241
    const/16 v9, 0xdb0

    .line 242
    .line 243
    move/from16 v28, v5

    .line 244
    .line 245
    move-object v5, v2

    .line 246
    move/from16 v2, v28

    .line 247
    .line 248
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 249
    .line 250
    .line 251
    const v3, 0x7f1407ef

    .line 252
    .line 253
    .line 254
    invoke-virtual {v12, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    const-string v4, "getString(...)"

    .line 259
    .line 260
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    sget-object v4, LO0/c$a;->d:LO0/e;

    .line 264
    .line 265
    invoke-static {v13, v4, v11}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    const/16 v5, 0xc

    .line 270
    .line 271
    int-to-float v5, v5

    .line 272
    int-to-float v2, v2

    .line 273
    invoke-static {v4, v5, v2}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 278
    .line 279
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    check-cast v2, Lbc/g;

    .line 284
    .line 285
    iget-object v2, v2, Lbc/g;->q:Lg8/a;

    .line 286
    .line 287
    invoke-virtual {v2, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 288
    .line 289
    .line 290
    move-result-object v23

    .line 291
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 292
    .line 293
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    check-cast v2, Lbc/a;

    .line 298
    .line 299
    iget-wide v5, v2, Lbc/a;->l:J

    .line 300
    .line 301
    const/16 v22, 0x0

    .line 302
    .line 303
    const/16 v25, 0x30

    .line 304
    .line 305
    move-object/from16 v24, v8

    .line 306
    .line 307
    const-wide/16 v7, 0x0

    .line 308
    .line 309
    const/4 v9, 0x0

    .line 310
    const/4 v10, 0x0

    .line 311
    const/4 v11, 0x0

    .line 312
    const-wide/16 v12, 0x0

    .line 313
    .line 314
    move v2, v14

    .line 315
    const/4 v14, 0x0

    .line 316
    const/4 v15, 0x0

    .line 317
    const-wide/16 v16, 0x0

    .line 318
    .line 319
    const/16 v18, 0x0

    .line 320
    .line 321
    const/16 v19, 0x0

    .line 322
    .line 323
    const/16 v20, 0x0

    .line 324
    .line 325
    const/16 v21, 0x0

    .line 326
    .line 327
    const/16 v26, 0x0

    .line 328
    .line 329
    const v27, 0x1fff8

    .line 330
    .line 331
    .line 332
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 333
    .line 334
    .line 335
    move-object/from16 v8, v24

    .line 336
    .line 337
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    :goto_4
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    if-eqz v2, :cond_7

    .line 345
    .line 346
    new-instance v3, LBa/Z;

    .line 347
    .line 348
    const/4 v4, 0x2

    .line 349
    invoke-direct {v3, v1, v4, v0}, LBa/Z;-><init>(IILjava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 353
    .line 354
    :cond_7
    return-void
.end method
