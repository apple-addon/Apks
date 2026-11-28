.class public final Lk8/B;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/time/LocalDateTime;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/a;Loi/l;Loi/l;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v6, p5

    .line 10
    .line 11
    move-object/from16 v7, p6

    .line 12
    .line 13
    const-string v0, "onAddToCalendarClicked"

    .line 14
    .line 15
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "onVenueLocationClicked"

    .line 19
    .line 20
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "onVendorFootnoteClicked"

    .line 24
    .line 25
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x33ee1ca9

    .line 29
    .line 30
    .line 31
    move-object/from16 v1, p7

    .line 32
    .line 33
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    or-int/lit8 v0, p8, 0x6

    .line 38
    .line 39
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    const/16 v1, 0x20

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/16 v1, 0x10

    .line 49
    .line 50
    :goto_0
    or-int/2addr v0, v1

    .line 51
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    const/16 v1, 0x100

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/16 v1, 0x80

    .line 61
    .line 62
    :goto_1
    or-int/2addr v0, v1

    .line 63
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    const/16 v1, 0x800

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    const/16 v1, 0x400

    .line 73
    .line 74
    :goto_2
    or-int/2addr v0, v1

    .line 75
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    const/16 v1, 0x4000

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_3
    const/16 v1, 0x2000

    .line 85
    .line 86
    :goto_3
    or-int/2addr v0, v1

    .line 87
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    const/high16 v1, 0x20000

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    const/high16 v1, 0x10000

    .line 97
    .line 98
    :goto_4
    or-int/2addr v0, v1

    .line 99
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    const/high16 v1, 0x100000

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_5
    const/high16 v1, 0x80000

    .line 109
    .line 110
    :goto_5
    or-int/2addr v0, v1

    .line 111
    const v1, 0x92493

    .line 112
    .line 113
    .line 114
    and-int/2addr v1, v0

    .line 115
    const v8, 0x92492

    .line 116
    .line 117
    .line 118
    if-ne v1, v8, :cond_7

    .line 119
    .line 120
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-nez v1, :cond_6

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 128
    .line 129
    .line 130
    move-object/from16 v1, p0

    .line 131
    .line 132
    goto/16 :goto_a

    .line 133
    .line 134
    :cond_7
    :goto_6
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 135
    .line 136
    sget-object v8, LO0/c$a;->n:LO0/e$a;

    .line 137
    .line 138
    sget-object v9, LS/e;->c:LS/e$l;

    .line 139
    .line 140
    const/16 v10, 0x30

    .line 141
    .line 142
    invoke-static {v9, v8, v11, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    iget-wide v9, v11, Lz0/q;->T:J

    .line 147
    .line 148
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 157
    .line 158
    .line 159
    move-result-object v12

    .line 160
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 161
    .line 162
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 166
    .line 167
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 168
    .line 169
    .line 170
    iget-boolean v14, v11, Lz0/q;->S:Z

    .line 171
    .line 172
    if-eqz v14, :cond_8

    .line 173
    .line 174
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 175
    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_8
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 179
    .line 180
    .line 181
    :goto_7
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 182
    .line 183
    invoke-static {v8, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 184
    .line 185
    .line 186
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 187
    .line 188
    invoke-static {v10, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 189
    .line 190
    .line 191
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 196
    .line 197
    invoke-static {v11, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 198
    .line 199
    .line 200
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 201
    .line 202
    invoke-static {v11, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 203
    .line 204
    .line 205
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 206
    .line 207
    invoke-static {v12, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    const-string v8, "concert_details_info_card"

    .line 211
    .line 212
    invoke-static {v1, v8, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    new-instance v9, Lk8/A;

    .line 217
    .line 218
    invoke-direct {v9, v2, v5, v3, v6}, Lk8/A;-><init>(Ljava/time/LocalDateTime;Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)V

    .line 219
    .line 220
    .line 221
    const v10, 0x47f1f552

    .line 222
    .line 223
    .line 224
    const/4 v12, 0x1

    .line 225
    invoke-static {v10, v12, v9, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 230
    .line 231
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v10

    .line 235
    check-cast v10, Lbc/a;

    .line 236
    .line 237
    iget-wide v13, v10, Lbc/a;->a0:J

    .line 238
    .line 239
    const/4 v10, 0x0

    .line 240
    move v15, v12

    .line 241
    move-wide v12, v13

    .line 242
    const/4 v14, 0x1

    .line 243
    move/from16 v16, v15

    .line 244
    .line 245
    move-object v15, v11

    .line 246
    move-object v11, v9

    .line 247
    const/4 v9, 0x0

    .line 248
    move/from16 v17, v16

    .line 249
    .line 250
    const v16, 0x30c00

    .line 251
    .line 252
    .line 253
    move/from16 v18, v17

    .line 254
    .line 255
    const/16 v17, 0x6

    .line 256
    .line 257
    move/from16 p7, v0

    .line 258
    .line 259
    move/from16 v0, v18

    .line 260
    .line 261
    invoke-static/range {v8 .. v17}, LSb/K2;->a(LO0/i;Loi/p;Loi/p;LH0/h;JZLz0/n;II)V

    .line 262
    .line 263
    .line 264
    move-object v11, v15

    .line 265
    const/4 v8, 0x0

    .line 266
    if-eqz v4, :cond_9

    .line 267
    .line 268
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/DataProvider;->getName()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v9

    .line 272
    goto :goto_8

    .line 273
    :cond_9
    move-object v9, v8

    .line 274
    :goto_8
    if-eqz v4, :cond_a

    .line 275
    .line 276
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/DataProvider;->getUrl()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    :cond_a
    const v10, -0x2c1a6364

    .line 281
    .line 282
    .line 283
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 284
    .line 285
    .line 286
    if-eqz v9, :cond_b

    .line 287
    .line 288
    if-eqz v8, :cond_b

    .line 289
    .line 290
    sget v14, Lk8/C;->c:F

    .line 291
    .line 292
    const/4 v15, 0x0

    .line 293
    const/16 v16, 0x0

    .line 294
    .line 295
    const/4 v13, 0x0

    .line 296
    const/16 v17, 0xd

    .line 297
    .line 298
    move-object v12, v1

    .line 299
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    move-object v14, v12

    .line 304
    shr-int/lit8 v10, p7, 0x9

    .line 305
    .line 306
    and-int/lit16 v10, v10, 0x1c00

    .line 307
    .line 308
    or-int/lit8 v12, v10, 0x6

    .line 309
    .line 310
    const/4 v13, 0x0

    .line 311
    move-object v10, v9

    .line 312
    move-object v9, v8

    .line 313
    move-object v8, v10

    .line 314
    move-object v10, v7

    .line 315
    move-object v7, v1

    .line 316
    invoke-static/range {v7 .. v13}, Lk8/m2;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/l;Lz0/n;II)V

    .line 317
    .line 318
    .line 319
    goto :goto_9

    .line 320
    :cond_b
    move-object v14, v1

    .line 321
    :goto_9
    const/4 v1, 0x0

    .line 322
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 326
    .line 327
    .line 328
    move-object v1, v14

    .line 329
    :goto_a
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 330
    .line 331
    .line 332
    move-result-object v9

    .line 333
    if-eqz v9, :cond_c

    .line 334
    .line 335
    new-instance v0, Lk8/y;

    .line 336
    .line 337
    move-object/from16 v7, p6

    .line 338
    .line 339
    move/from16 v8, p8

    .line 340
    .line 341
    invoke-direct/range {v0 .. v8}, Lk8/y;-><init>(LO0/i;Ljava/time/LocalDateTime;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/a;Loi/l;Loi/l;I)V

    .line 342
    .line 343
    .line 344
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 345
    .line 346
    :cond_c
    return-void
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/String;ILoi/a;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x18d39ed1

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p6

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    invoke-virtual {v9, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x2

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    const/4 v3, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v3, v4

    .line 26
    :goto_0
    or-int v3, p7, v3

    .line 27
    .line 28
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_1

    .line 33
    .line 34
    const/16 v5, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v5, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v3, v5

    .line 40
    invoke-virtual {v9, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x800

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x400

    .line 50
    .line 51
    :goto_2
    or-int/2addr v3, v5

    .line 52
    move-object/from16 v5, p4

    .line 53
    .line 54
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_3

    .line 59
    .line 60
    const/16 v7, 0x4000

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v7, 0x2000

    .line 64
    .line 65
    :goto_3
    or-int/2addr v3, v7

    .line 66
    const v7, 0x12493

    .line 67
    .line 68
    .line 69
    and-int/2addr v7, v3

    .line 70
    const v8, 0x12492

    .line 71
    .line 72
    .line 73
    if-ne v7, v8, :cond_5

    .line 74
    .line 75
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_4

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 83
    .line 84
    .line 85
    move/from16 v3, p2

    .line 86
    .line 87
    goto/16 :goto_f

    .line 88
    .line 89
    :cond_5
    :goto_4
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 90
    .line 91
    if-nez p5, :cond_6

    .line 92
    .line 93
    const-string v8, "concert_info_cell"

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_6
    move-object/from16 v8, p5

    .line 97
    .line 98
    :goto_5
    invoke-static {v7, v8, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    sget v10, Lk8/C;->a:F

    .line 103
    .line 104
    const/4 v11, 0x0

    .line 105
    invoke-static {v8, v10, v11, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    sget v10, Lk8/C;->b:F

    .line 110
    .line 111
    invoke-static {v8, v10, v11, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    sget-object v8, LO0/c$a;->k:LO0/e$b;

    .line 116
    .line 117
    sget-object v10, LS/e;->a:LS/e$k;

    .line 118
    .line 119
    const/16 v11, 0x30

    .line 120
    .line 121
    invoke-static {v10, v8, v9, v11}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    iget-wide v10, v9, Lz0/q;->T:J

    .line 126
    .line 127
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    invoke-static {v4, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 140
    .line 141
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 145
    .line 146
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 147
    .line 148
    .line 149
    iget-boolean v13, v9, Lz0/q;->S:Z

    .line 150
    .line 151
    if-eqz v13, :cond_7

    .line 152
    .line 153
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 154
    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_7
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 158
    .line 159
    .line 160
    :goto_6
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 161
    .line 162
    invoke-static {v8, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 166
    .line 167
    invoke-static {v11, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 175
    .line 176
    invoke-static {v9, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 177
    .line 178
    .line 179
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 180
    .line 181
    invoke-static {v9, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 182
    .line 183
    .line 184
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 185
    .line 186
    invoke-static {v4, v14, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    const/high16 v4, 0x3f800000    # 1.0f

    .line 190
    .line 191
    move-object v15, v7

    .line 192
    float-to-double v6, v4

    .line 193
    const-wide/16 v16, 0x0

    .line 194
    .line 195
    cmpl-double v6, v6, v16

    .line 196
    .line 197
    if-lez v6, :cond_8

    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_8
    const-string v6, "invalid weight; must be greater than zero"

    .line 201
    .line 202
    invoke-static {v6}, LT/a;->a(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :goto_7
    new-instance v6, LS/x0;

    .line 206
    .line 207
    const/4 v7, 0x1

    .line 208
    invoke-direct {v6, v4, v7}, LS/x0;-><init>(FZ)V

    .line 209
    .line 210
    .line 211
    sget-object v4, LS/e;->c:LS/e$l;

    .line 212
    .line 213
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 214
    .line 215
    const/4 v1, 0x0

    .line 216
    invoke-static {v4, v7, v9, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    iget-wide v1, v9, Lz0/q;->T:J

    .line 221
    .line 222
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-static {v6, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 235
    .line 236
    .line 237
    iget-boolean v7, v9, Lz0/q;->S:Z

    .line 238
    .line 239
    if-eqz v7, :cond_9

    .line 240
    .line 241
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 242
    .line 243
    .line 244
    goto :goto_8

    .line 245
    :cond_9
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 246
    .line 247
    .line 248
    :goto_8
    invoke-static {v4, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    invoke-static {v2, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v1, v9, v11, v9, v10}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v6, v14, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 258
    .line 259
    .line 260
    const v1, 0x1b75daf6

    .line 261
    .line 262
    .line 263
    invoke-virtual {v9, v1}, Lz0/q;->P(I)V

    .line 264
    .line 265
    .line 266
    if-eqz v0, :cond_a

    .line 267
    .line 268
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 269
    .line 270
    invoke-virtual {v9, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    check-cast v1, Lbc/a;

    .line 275
    .line 276
    iget-wide v1, v1, Lbc/a;->z:J

    .line 277
    .line 278
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 279
    .line 280
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    check-cast v4, Lbc/g;

    .line 285
    .line 286
    iget-object v4, v4, Lbc/g;->s:Lg8/a;

    .line 287
    .line 288
    invoke-virtual {v4, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 289
    .line 290
    .line 291
    move-result-object v20

    .line 292
    and-int/lit8 v22, v3, 0xe

    .line 293
    .line 294
    const/16 v18, 0x0

    .line 295
    .line 296
    const/16 v19, 0x0

    .line 297
    .line 298
    move v4, v3

    .line 299
    move-wide v2, v1

    .line 300
    const/4 v1, 0x0

    .line 301
    move v6, v4

    .line 302
    const-wide/16 v4, 0x0

    .line 303
    .line 304
    move v7, v6

    .line 305
    const/4 v6, 0x0

    .line 306
    move v8, v7

    .line 307
    const/4 v7, 0x0

    .line 308
    move v10, v8

    .line 309
    const/4 v8, 0x0

    .line 310
    move-object/from16 v21, v9

    .line 311
    .line 312
    move v11, v10

    .line 313
    const-wide/16 v9, 0x0

    .line 314
    .line 315
    move v12, v11

    .line 316
    const/4 v11, 0x0

    .line 317
    move v13, v12

    .line 318
    const/4 v12, 0x0

    .line 319
    move/from16 v23, v13

    .line 320
    .line 321
    const-wide/16 v13, 0x0

    .line 322
    .line 323
    move-object/from16 v24, v15

    .line 324
    .line 325
    const/4 v15, 0x0

    .line 326
    const/16 v25, 0x1

    .line 327
    .line 328
    const/16 v16, 0x0

    .line 329
    .line 330
    const/16 v26, 0x0

    .line 331
    .line 332
    const/16 v17, 0x0

    .line 333
    .line 334
    move/from16 v27, v23

    .line 335
    .line 336
    const/16 v23, 0x0

    .line 337
    .line 338
    move-object/from16 v28, v24

    .line 339
    .line 340
    const v24, 0x1fffa

    .line 341
    .line 342
    .line 343
    move/from16 v29, v27

    .line 344
    .line 345
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 346
    .line 347
    .line 348
    move-object/from16 v9, v21

    .line 349
    .line 350
    :goto_9
    const/4 v0, 0x0

    .line 351
    goto :goto_a

    .line 352
    :cond_a
    move/from16 v29, v3

    .line 353
    .line 354
    move-object/from16 v28, v15

    .line 355
    .line 356
    goto :goto_9

    .line 357
    :goto_a
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    const v1, 0x1b75fd08

    .line 361
    .line 362
    .line 363
    invoke-virtual {v9, v1}, Lz0/q;->P(I)V

    .line 364
    .line 365
    .line 366
    if-eqz p1, :cond_b

    .line 367
    .line 368
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 369
    .line 370
    invoke-virtual {v9, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    check-cast v1, Lbc/a;

    .line 375
    .line 376
    iget-wide v2, v1, Lbc/a;->B:J

    .line 377
    .line 378
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 379
    .line 380
    invoke-virtual {v9, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    check-cast v1, Lbc/g;

    .line 385
    .line 386
    iget-object v1, v1, Lbc/g;->t:Lg8/a;

    .line 387
    .line 388
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 389
    .line 390
    .line 391
    move-result-object v20

    .line 392
    move/from16 v8, v29

    .line 393
    .line 394
    shr-int/lit8 v1, v8, 0x3

    .line 395
    .line 396
    and-int/lit8 v22, v1, 0xe

    .line 397
    .line 398
    const/16 v18, 0x0

    .line 399
    .line 400
    const/16 v19, 0x0

    .line 401
    .line 402
    const/4 v1, 0x0

    .line 403
    const-wide/16 v4, 0x0

    .line 404
    .line 405
    const/4 v6, 0x0

    .line 406
    const/4 v7, 0x0

    .line 407
    move v10, v8

    .line 408
    const/4 v8, 0x0

    .line 409
    move-object/from16 v21, v9

    .line 410
    .line 411
    move v11, v10

    .line 412
    const-wide/16 v9, 0x0

    .line 413
    .line 414
    move/from16 v27, v11

    .line 415
    .line 416
    const/4 v11, 0x0

    .line 417
    const/4 v12, 0x0

    .line 418
    const-wide/16 v13, 0x0

    .line 419
    .line 420
    const/4 v15, 0x0

    .line 421
    const/16 v16, 0x0

    .line 422
    .line 423
    const/16 v17, 0x0

    .line 424
    .line 425
    const/16 v23, 0x0

    .line 426
    .line 427
    const v24, 0x1fffa

    .line 428
    .line 429
    .line 430
    move-object/from16 v0, p1

    .line 431
    .line 432
    move/from16 v30, v27

    .line 433
    .line 434
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 435
    .line 436
    .line 437
    move-object/from16 v9, v21

    .line 438
    .line 439
    const/4 v0, 0x0

    .line 440
    goto :goto_b

    .line 441
    :cond_b
    move/from16 v30, v29

    .line 442
    .line 443
    :goto_b
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 444
    .line 445
    .line 446
    const/4 v1, 0x1

    .line 447
    invoke-virtual {v9, v1}, Lz0/q;->Y(Z)V

    .line 448
    .line 449
    .line 450
    const v2, 0x214ae7f6

    .line 451
    .line 452
    .line 453
    invoke-virtual {v9, v2}, Lz0/q;->P(I)V

    .line 454
    .line 455
    .line 456
    const/4 v2, -0x1

    .line 457
    move/from16 v3, p2

    .line 458
    .line 459
    if-eq v3, v2, :cond_f

    .line 460
    .line 461
    const v2, 0x214af436

    .line 462
    .line 463
    .line 464
    invoke-virtual {v9, v2}, Lz0/q;->P(I)V

    .line 465
    .line 466
    .line 467
    move/from16 v8, v30

    .line 468
    .line 469
    and-int/lit16 v2, v8, 0x1c00

    .line 470
    .line 471
    const/16 v4, 0x800

    .line 472
    .line 473
    if-ne v2, v4, :cond_c

    .line 474
    .line 475
    move v7, v1

    .line 476
    goto :goto_c

    .line 477
    :cond_c
    move v7, v0

    .line 478
    :goto_c
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    if-nez v7, :cond_e

    .line 483
    .line 484
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 485
    .line 486
    if-ne v2, v4, :cond_d

    .line 487
    .line 488
    goto :goto_d

    .line 489
    :cond_d
    move-object/from16 v5, p3

    .line 490
    .line 491
    goto :goto_e

    .line 492
    :cond_e
    :goto_d
    new-instance v2, LVb/z0;

    .line 493
    .line 494
    const/4 v4, 0x1

    .line 495
    move-object/from16 v5, p3

    .line 496
    .line 497
    invoke-direct {v2, v4, v5}, LVb/z0;-><init>(ILoi/a;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v9, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    :goto_e
    move-object v14, v2

    .line 504
    check-cast v14, Loi/a;

    .line 505
    .line 506
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 507
    .line 508
    .line 509
    const/4 v12, 0x0

    .line 510
    const/4 v13, 0x0

    .line 511
    const/4 v11, 0x0

    .line 512
    const/16 v15, 0xf

    .line 513
    .line 514
    move-object/from16 v10, v28

    .line 515
    .line 516
    invoke-static/range {v10 .. v15}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    const/16 v2, 0x36

    .line 521
    .line 522
    invoke-static {v3, v9, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 523
    .line 524
    .line 525
    move-result-object v4

    .line 526
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 527
    .line 528
    invoke-virtual {v9, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    check-cast v2, Lbc/a;

    .line 533
    .line 534
    iget-wide v10, v2, Lbc/a;->z:J

    .line 535
    .line 536
    shr-int/lit8 v2, v8, 0x9

    .line 537
    .line 538
    and-int/lit8 v2, v2, 0x70

    .line 539
    .line 540
    move-wide v7, v10

    .line 541
    const/4 v11, 0x0

    .line 542
    move-object/from16 v5, p4

    .line 543
    .line 544
    move v10, v2

    .line 545
    invoke-static/range {v4 .. v11}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 546
    .line 547
    .line 548
    :cond_f
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v9, v1}, Lz0/q;->Y(Z)V

    .line 552
    .line 553
    .line 554
    :goto_f
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 555
    .line 556
    .line 557
    move-result-object v8

    .line 558
    if-eqz v8, :cond_10

    .line 559
    .line 560
    new-instance v0, Lk8/z;

    .line 561
    .line 562
    move-object/from16 v1, p0

    .line 563
    .line 564
    move-object/from16 v2, p1

    .line 565
    .line 566
    move-object/from16 v4, p3

    .line 567
    .line 568
    move-object/from16 v5, p4

    .line 569
    .line 570
    move-object/from16 v6, p5

    .line 571
    .line 572
    move/from16 v7, p7

    .line 573
    .line 574
    invoke-direct/range {v0 .. v7}, Lk8/z;-><init>(Ljava/lang/String;Ljava/lang/String;ILoi/a;Ljava/lang/String;Ljava/lang/String;I)V

    .line 575
    .line 576
    .line 577
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 578
    .line 579
    :cond_10
    return-void
.end method
