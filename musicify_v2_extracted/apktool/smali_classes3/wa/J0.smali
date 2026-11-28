.class public final Lwa/J0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ILjava/util/List;Lz0/n;I)V
    .locals 16

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const v3, 0x30de96e2

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p3

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v14

    .line 16
    invoke-virtual {v14, v0}, Lz0/q;->e(I)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v3, 0x10

    .line 26
    .line 27
    :goto_0
    or-int/2addr v3, v2

    .line 28
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/16 v4, 0x100

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v4, 0x80

    .line 38
    .line 39
    :goto_1
    or-int/2addr v3, v4

    .line 40
    and-int/lit16 v3, v3, 0x93

    .line 41
    .line 42
    const/16 v4, 0x92

    .line 43
    .line 44
    if-ne v3, v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_3
    :goto_2
    const/4 v3, -0x1

    .line 59
    if-ne v0, v3, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    add-int/lit16 v3, v0, -0x7df

    .line 63
    .line 64
    rem-int/lit8 v3, v3, 0xa

    .line 65
    .line 66
    :goto_3
    invoke-static {v14}, LB3/h;->m(Lz0/n;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_5

    .line 71
    .line 72
    sget-object v4, Lwa/P0;->b:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Ljava/util/List;

    .line 83
    .line 84
    :goto_4
    move-object v5, v3

    .line 85
    goto :goto_5

    .line 86
    :cond_5
    sget-object v4, Lwa/P0;->a:Ljava/lang/Object;

    .line 87
    .line 88
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Ljava/util/List;

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :goto_5
    move-object v3, v5

    .line 100
    check-cast v3, Ljava/util/Collection;

    .line 101
    .line 102
    if-eqz v3, :cond_7

    .line 103
    .line 104
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_6

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_6
    const/4 v3, 0x0

    .line 112
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    move-object v6, v3

    .line 117
    check-cast v6, Landroid/graphics/Bitmap;

    .line 118
    .line 119
    const/4 v3, 0x1

    .line 120
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    move-object v7, v3

    .line 125
    check-cast v7, Landroid/graphics/Bitmap;

    .line 126
    .line 127
    const/4 v3, 0x2

    .line 128
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    move-object v8, v3

    .line 133
    check-cast v8, Landroid/graphics/Bitmap;

    .line 134
    .line 135
    const/4 v3, 0x3

    .line 136
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    move-object v9, v3

    .line 141
    check-cast v9, Landroid/graphics/Bitmap;

    .line 142
    .line 143
    const/4 v3, 0x4

    .line 144
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    move-object v10, v3

    .line 149
    check-cast v10, Landroid/graphics/Bitmap;

    .line 150
    .line 151
    const/4 v3, 0x5

    .line 152
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    move-object v11, v3

    .line 157
    check-cast v11, Landroid/graphics/Bitmap;

    .line 158
    .line 159
    const/4 v3, 0x6

    .line 160
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    move-object v12, v3

    .line 165
    check-cast v12, Landroid/graphics/Bitmap;

    .line 166
    .line 167
    const/4 v3, 0x7

    .line 168
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    move-object v13, v3

    .line 173
    check-cast v13, Landroid/graphics/Bitmap;

    .line 174
    .line 175
    const/4 v15, 0x6

    .line 176
    move-object/from16 v4, p0

    .line 177
    .line 178
    invoke-static/range {v4 .. v15}, Lwa/J0;->b(LO0/i;Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lz0/n;I)V

    .line 179
    .line 180
    .line 181
    :cond_7
    :goto_6
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    if-eqz v3, :cond_8

    .line 186
    .line 187
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/d;

    .line 188
    .line 189
    move-object/from16 v5, p0

    .line 190
    .line 191
    invoke-direct {v4, v5, v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/d;-><init>(LO0/i;ILjava/util/List;I)V

    .line 192
    .line 193
    .line 194
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 195
    .line 196
    :cond_8
    return-void
.end method

.method public static final b(LO0/i;Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move-object/from16 v8, p7

    .line 16
    .line 17
    move-object/from16 v9, p8

    .line 18
    .line 19
    move-object/from16 v10, p9

    .line 20
    .line 21
    move/from16 v11, p11

    .line 22
    .line 23
    const-string v0, "colors"

    .line 24
    .line 25
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x3ce71797

    .line 29
    .line 30
    .line 31
    move-object/from16 v12, p10

    .line 32
    .line 33
    invoke-interface {v12, v0}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    and-int/lit8 v12, v11, 0x6

    .line 38
    .line 39
    if-nez v12, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v12

    .line 45
    if-eqz v12, :cond_0

    .line 46
    .line 47
    const/4 v12, 0x4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v12, 0x2

    .line 50
    :goto_0
    or-int/2addr v12, v11

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move v12, v11

    .line 53
    :goto_1
    and-int/lit8 v14, v11, 0x30

    .line 54
    .line 55
    if-nez v14, :cond_3

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v14

    .line 61
    if-eqz v14, :cond_2

    .line 62
    .line 63
    const/16 v14, 0x20

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    const/16 v14, 0x10

    .line 67
    .line 68
    :goto_2
    or-int/2addr v12, v14

    .line 69
    :cond_3
    and-int/lit16 v14, v11, 0x180

    .line 70
    .line 71
    if-nez v14, :cond_5

    .line 72
    .line 73
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v14

    .line 77
    if-eqz v14, :cond_4

    .line 78
    .line 79
    const/16 v14, 0x100

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    const/16 v14, 0x80

    .line 83
    .line 84
    :goto_3
    or-int/2addr v12, v14

    .line 85
    :cond_5
    and-int/lit16 v14, v11, 0xc00

    .line 86
    .line 87
    if-nez v14, :cond_7

    .line 88
    .line 89
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v14

    .line 93
    if-eqz v14, :cond_6

    .line 94
    .line 95
    const/16 v14, 0x800

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_6
    const/16 v14, 0x400

    .line 99
    .line 100
    :goto_4
    or-int/2addr v12, v14

    .line 101
    :cond_7
    and-int/lit16 v14, v11, 0x6000

    .line 102
    .line 103
    if-nez v14, :cond_9

    .line 104
    .line 105
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    if-eqz v14, :cond_8

    .line 110
    .line 111
    const/16 v14, 0x4000

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_8
    const/16 v14, 0x2000

    .line 115
    .line 116
    :goto_5
    or-int/2addr v12, v14

    .line 117
    :cond_9
    const/high16 v14, 0x30000

    .line 118
    .line 119
    and-int/2addr v14, v11

    .line 120
    if-nez v14, :cond_b

    .line 121
    .line 122
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v14

    .line 126
    if-eqz v14, :cond_a

    .line 127
    .line 128
    const/high16 v14, 0x20000

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_a
    const/high16 v14, 0x10000

    .line 132
    .line 133
    :goto_6
    or-int/2addr v12, v14

    .line 134
    :cond_b
    const/high16 v14, 0x180000

    .line 135
    .line 136
    and-int/2addr v14, v11

    .line 137
    if-nez v14, :cond_d

    .line 138
    .line 139
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v14

    .line 143
    if-eqz v14, :cond_c

    .line 144
    .line 145
    const/high16 v14, 0x100000

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_c
    const/high16 v14, 0x80000

    .line 149
    .line 150
    :goto_7
    or-int/2addr v12, v14

    .line 151
    :cond_d
    const/high16 v14, 0xc00000

    .line 152
    .line 153
    and-int/2addr v14, v11

    .line 154
    if-nez v14, :cond_f

    .line 155
    .line 156
    invoke-virtual {v0, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v14

    .line 160
    if-eqz v14, :cond_e

    .line 161
    .line 162
    const/high16 v14, 0x800000

    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_e
    const/high16 v14, 0x400000

    .line 166
    .line 167
    :goto_8
    or-int/2addr v12, v14

    .line 168
    :cond_f
    const/high16 v14, 0x6000000

    .line 169
    .line 170
    and-int/2addr v14, v11

    .line 171
    if-nez v14, :cond_11

    .line 172
    .line 173
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    if-eqz v14, :cond_10

    .line 178
    .line 179
    const/high16 v14, 0x4000000

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_10
    const/high16 v14, 0x2000000

    .line 183
    .line 184
    :goto_9
    or-int/2addr v12, v14

    .line 185
    :cond_11
    const/high16 v14, 0x30000000

    .line 186
    .line 187
    and-int/2addr v14, v11

    .line 188
    if-nez v14, :cond_13

    .line 189
    .line 190
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v14

    .line 194
    if-eqz v14, :cond_12

    .line 195
    .line 196
    const/high16 v14, 0x20000000

    .line 197
    .line 198
    goto :goto_a

    .line 199
    :cond_12
    const/high16 v14, 0x10000000

    .line 200
    .line 201
    :goto_a
    or-int/2addr v12, v14

    .line 202
    :cond_13
    const v14, 0x12492493

    .line 203
    .line 204
    .line 205
    and-int/2addr v12, v14

    .line 206
    const v14, 0x12492492

    .line 207
    .line 208
    .line 209
    if-ne v12, v14, :cond_15

    .line 210
    .line 211
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-nez v12, :cond_14

    .line 216
    .line 217
    goto :goto_b

    .line 218
    :cond_14
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 219
    .line 220
    .line 221
    move-object v12, v0

    .line 222
    goto/16 :goto_13

    .line 223
    .line 224
    :cond_15
    :goto_b
    sget-object v12, LO0/c$a;->a:LO0/e;

    .line 225
    .line 226
    const/4 v14, 0x0

    .line 227
    invoke-static {v12, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 228
    .line 229
    .line 230
    move-result-object v15

    .line 231
    iget-wide v13, v0, Lz0/q;->T:J

    .line 232
    .line 233
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 234
    .line 235
    .line 236
    move-result v13

    .line 237
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 238
    .line 239
    .line 240
    move-result-object v14

    .line 241
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 242
    .line 243
    .line 244
    move-result-object v11

    .line 245
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 246
    .line 247
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 251
    .line 252
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 253
    .line 254
    .line 255
    move/from16 v17, v13

    .line 256
    .line 257
    iget-boolean v13, v0, Lz0/q;->S:Z

    .line 258
    .line 259
    if-eqz v13, :cond_16

    .line 260
    .line 261
    invoke-virtual {v0, v1}, Lz0/q;->H(Loi/a;)V

    .line 262
    .line 263
    .line 264
    goto :goto_c

    .line 265
    :cond_16
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 266
    .line 267
    .line 268
    :goto_c
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 269
    .line 270
    invoke-static {v15, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 271
    .line 272
    .line 273
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 274
    .line 275
    invoke-static {v14, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 276
    .line 277
    .line 278
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 283
    .line 284
    invoke-static {v0, v1, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 285
    .line 286
    .line 287
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 288
    .line 289
    invoke-static {v0, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 290
    .line 291
    .line 292
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 293
    .line 294
    invoke-static {v11, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 295
    .line 296
    .line 297
    sget-object v1, LS/q;->a:LS/q;

    .line 298
    .line 299
    const/4 v11, 0x0

    .line 300
    invoke-static {v11, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v13

    .line 304
    check-cast v13, LV0/y;

    .line 305
    .line 306
    const v14, 0x1d2d3a67

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v14}, Lz0/q;->P(I)V

    .line 310
    .line 311
    .line 312
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 313
    .line 314
    const/4 v15, 0x0

    .line 315
    if-eqz v3, :cond_17

    .line 316
    .line 317
    if-eqz v13, :cond_17

    .line 318
    .line 319
    invoke-virtual {v1, v14, v12}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 320
    .line 321
    .line 322
    move-result-object v11

    .line 323
    move-object/from16 v17, v0

    .line 324
    .line 325
    sget v0, Lwa/K0;->a:F

    .line 326
    .line 327
    invoke-static {v11, v0, v0, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    move-object v11, v12

    .line 332
    new-instance v12, LV0/g;

    .line 333
    .line 334
    invoke-direct {v12, v3}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 335
    .line 336
    .line 337
    move-object/from16 v16, v17

    .line 338
    .line 339
    const/16 v18, 0x0

    .line 340
    .line 341
    const/16 v17, 0x30

    .line 342
    .line 343
    move-object/from16 v19, v14

    .line 344
    .line 345
    move-object/from16 v20, v15

    .line 346
    .line 347
    iget-wide v14, v13, LV0/y;->a:J

    .line 348
    .line 349
    move-object/from16 v21, v13

    .line 350
    .line 351
    move-object/from16 v22, v19

    .line 352
    .line 353
    move-object v13, v0

    .line 354
    move/from16 v0, v18

    .line 355
    .line 356
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 357
    .line 358
    .line 359
    move-object/from16 v12, v16

    .line 360
    .line 361
    goto :goto_d

    .line 362
    :cond_17
    move-object/from16 v21, v12

    .line 363
    .line 364
    move-object v12, v0

    .line 365
    move v0, v11

    .line 366
    move-object/from16 v11, v21

    .line 367
    .line 368
    move-object/from16 v21, v13

    .line 369
    .line 370
    move-object/from16 v22, v14

    .line 371
    .line 372
    :goto_d
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 373
    .line 374
    .line 375
    const v13, 0x1d2d6de7

    .line 376
    .line 377
    .line 378
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 379
    .line 380
    .line 381
    if-eqz v4, :cond_19

    .line 382
    .line 383
    move-object/from16 v13, v21

    .line 384
    .line 385
    if-eqz v13, :cond_18

    .line 386
    .line 387
    move-object/from16 v14, v22

    .line 388
    .line 389
    invoke-virtual {v1, v14, v11}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 390
    .line 391
    .line 392
    move-result-object v15

    .line 393
    sget v0, Lwa/K0;->b:F

    .line 394
    .line 395
    const/4 v3, 0x0

    .line 396
    invoke-static {v15, v0, v0, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    move-object/from16 v16, v12

    .line 401
    .line 402
    new-instance v12, LV0/g;

    .line 403
    .line 404
    invoke-direct {v12, v4}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 405
    .line 406
    .line 407
    const/16 v17, 0x30

    .line 408
    .line 409
    move-object/from16 v22, v14

    .line 410
    .line 411
    iget-wide v14, v13, LV0/y;->a:J

    .line 412
    .line 413
    move-object v3, v13

    .line 414
    move-object v13, v0

    .line 415
    move-object v0, v3

    .line 416
    move-object/from16 v3, v22

    .line 417
    .line 418
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 419
    .line 420
    .line 421
    move-object/from16 v12, v16

    .line 422
    .line 423
    :goto_e
    const/4 v13, 0x0

    .line 424
    goto :goto_10

    .line 425
    :cond_18
    move-object v0, v13

    .line 426
    :goto_f
    move-object/from16 v3, v22

    .line 427
    .line 428
    goto :goto_e

    .line 429
    :cond_19
    move-object/from16 v0, v21

    .line 430
    .line 431
    goto :goto_f

    .line 432
    :goto_10
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    const v13, 0x1d2da167

    .line 436
    .line 437
    .line 438
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 439
    .line 440
    .line 441
    if-eqz v5, :cond_1a

    .line 442
    .line 443
    if-eqz v0, :cond_1a

    .line 444
    .line 445
    invoke-virtual {v1, v3, v11}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 446
    .line 447
    .line 448
    move-result-object v13

    .line 449
    sget v14, Lwa/K0;->c:F

    .line 450
    .line 451
    const/4 v15, 0x0

    .line 452
    invoke-static {v13, v14, v14, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 453
    .line 454
    .line 455
    move-result-object v13

    .line 456
    move-object/from16 v16, v12

    .line 457
    .line 458
    new-instance v12, LV0/g;

    .line 459
    .line 460
    invoke-direct {v12, v5}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 461
    .line 462
    .line 463
    const/16 v17, 0x30

    .line 464
    .line 465
    iget-wide v14, v0, LV0/y;->a:J

    .line 466
    .line 467
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 468
    .line 469
    .line 470
    move-object/from16 v12, v16

    .line 471
    .line 472
    :cond_1a
    const/4 v13, 0x0

    .line 473
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 474
    .line 475
    .line 476
    const/4 v0, 0x1

    .line 477
    invoke-static {v0, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v13

    .line 481
    check-cast v13, LV0/y;

    .line 482
    .line 483
    const v14, 0x1d2de1ab

    .line 484
    .line 485
    .line 486
    invoke-virtual {v12, v14}, Lz0/q;->P(I)V

    .line 487
    .line 488
    .line 489
    sget-object v14, LO0/c$a;->i:LO0/e;

    .line 490
    .line 491
    const/4 v15, 0x0

    .line 492
    if-eqz v6, :cond_1b

    .line 493
    .line 494
    if-eqz v13, :cond_1b

    .line 495
    .line 496
    invoke-virtual {v1, v3, v14}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    sget v5, Lwa/K0;->i:F

    .line 501
    .line 502
    invoke-static {v4, v15, v5, v0}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 503
    .line 504
    .line 505
    move-result-object v4

    .line 506
    sget v5, Lwa/K0;->d:F

    .line 507
    .line 508
    const/4 v15, 0x0

    .line 509
    invoke-static {v4, v5, v5, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 510
    .line 511
    .line 512
    move-result-object v4

    .line 513
    move-object/from16 v17, v12

    .line 514
    .line 515
    new-instance v12, LV0/g;

    .line 516
    .line 517
    invoke-direct {v12, v6}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 518
    .line 519
    .line 520
    move-object/from16 v16, v17

    .line 521
    .line 522
    const/4 v5, 0x0

    .line 523
    const/16 v17, 0x30

    .line 524
    .line 525
    move-object/from16 v19, v14

    .line 526
    .line 527
    iget-wide v14, v13, LV0/y;->a:J

    .line 528
    .line 529
    move-object v6, v13

    .line 530
    move-object v13, v4

    .line 531
    move-object v4, v6

    .line 532
    move v6, v5

    .line 533
    move-object/from16 v5, v19

    .line 534
    .line 535
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 536
    .line 537
    .line 538
    move-object/from16 v12, v16

    .line 539
    .line 540
    :goto_11
    const/4 v13, 0x0

    .line 541
    goto :goto_12

    .line 542
    :cond_1b
    move-object v4, v13

    .line 543
    move-object v5, v14

    .line 544
    move v6, v15

    .line 545
    goto :goto_11

    .line 546
    :goto_12
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 547
    .line 548
    .line 549
    const v13, 0x1d2e1dcc

    .line 550
    .line 551
    .line 552
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 553
    .line 554
    .line 555
    if-eqz v7, :cond_1c

    .line 556
    .line 557
    if-eqz v4, :cond_1c

    .line 558
    .line 559
    invoke-virtual {v1, v3, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 560
    .line 561
    .line 562
    move-result-object v13

    .line 563
    sget v14, Lwa/K0;->j:F

    .line 564
    .line 565
    invoke-static {v13, v6, v14, v0}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 566
    .line 567
    .line 568
    move-result-object v13

    .line 569
    sget v14, Lwa/K0;->e:F

    .line 570
    .line 571
    const/4 v15, 0x0

    .line 572
    invoke-static {v13, v14, v14, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 573
    .line 574
    .line 575
    move-result-object v13

    .line 576
    move-object/from16 v16, v12

    .line 577
    .line 578
    new-instance v12, LV0/g;

    .line 579
    .line 580
    invoke-direct {v12, v7}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 581
    .line 582
    .line 583
    const/16 v17, 0x30

    .line 584
    .line 585
    iget-wide v14, v4, LV0/y;->a:J

    .line 586
    .line 587
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 588
    .line 589
    .line 590
    move-object/from16 v12, v16

    .line 591
    .line 592
    :cond_1c
    const/4 v13, 0x0

    .line 593
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 594
    .line 595
    .line 596
    const/4 v4, 0x2

    .line 597
    invoke-static {v4, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    check-cast v4, LV0/y;

    .line 602
    .line 603
    const v13, 0x1d2e65aa

    .line 604
    .line 605
    .line 606
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 607
    .line 608
    .line 609
    if-eqz v8, :cond_1d

    .line 610
    .line 611
    if-eqz v4, :cond_1d

    .line 612
    .line 613
    invoke-virtual {v1, v3, v11}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 614
    .line 615
    .line 616
    move-result-object v13

    .line 617
    sget v14, Lwa/K0;->k:F

    .line 618
    .line 619
    invoke-static {v13, v6, v14, v0}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 620
    .line 621
    .line 622
    move-result-object v6

    .line 623
    sget v13, Lwa/K0;->f:F

    .line 624
    .line 625
    const/4 v15, 0x0

    .line 626
    invoke-static {v6, v13, v13, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 627
    .line 628
    .line 629
    move-result-object v13

    .line 630
    move-object/from16 v16, v12

    .line 631
    .line 632
    new-instance v12, LV0/g;

    .line 633
    .line 634
    invoke-direct {v12, v8}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 635
    .line 636
    .line 637
    const/16 v17, 0x30

    .line 638
    .line 639
    iget-wide v14, v4, LV0/y;->a:J

    .line 640
    .line 641
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 642
    .line 643
    .line 644
    move-object/from16 v12, v16

    .line 645
    .line 646
    :cond_1d
    const/4 v13, 0x0

    .line 647
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 648
    .line 649
    .line 650
    const v4, 0x1d2ea43b

    .line 651
    .line 652
    .line 653
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 654
    .line 655
    .line 656
    if-eqz v9, :cond_1e

    .line 657
    .line 658
    invoke-virtual {v1, v3, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 659
    .line 660
    .line 661
    move-result-object v4

    .line 662
    sget v5, Lwa/K0;->g:F

    .line 663
    .line 664
    const/4 v15, 0x0

    .line 665
    invoke-static {v4, v5, v5, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 666
    .line 667
    .line 668
    move-result-object v13

    .line 669
    move-object/from16 v16, v12

    .line 670
    .line 671
    new-instance v12, LV0/g;

    .line 672
    .line 673
    invoke-direct {v12, v9}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 674
    .line 675
    .line 676
    sget-wide v14, LV0/y;->e:J

    .line 677
    .line 678
    const/16 v17, 0xc30

    .line 679
    .line 680
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 681
    .line 682
    .line 683
    move-object/from16 v12, v16

    .line 684
    .line 685
    :cond_1e
    const/4 v13, 0x0

    .line 686
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 687
    .line 688
    .line 689
    const v4, 0x1d2ed63a

    .line 690
    .line 691
    .line 692
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 693
    .line 694
    .line 695
    if-eqz v10, :cond_1f

    .line 696
    .line 697
    invoke-virtual {v1, v3, v11}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 698
    .line 699
    .line 700
    move-result-object v1

    .line 701
    sget v3, Lwa/K0;->h:F

    .line 702
    .line 703
    const/4 v15, 0x0

    .line 704
    invoke-static {v1, v3, v3, v15}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 705
    .line 706
    .line 707
    move-result-object v13

    .line 708
    move-object/from16 v16, v12

    .line 709
    .line 710
    new-instance v12, LV0/g;

    .line 711
    .line 712
    invoke-direct {v12, v10}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 713
    .line 714
    .line 715
    sget-wide v14, LV0/y;->e:J

    .line 716
    .line 717
    const/16 v17, 0xc30

    .line 718
    .line 719
    invoke-static/range {v12 .. v17}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 720
    .line 721
    .line 722
    move-object/from16 v12, v16

    .line 723
    .line 724
    :cond_1f
    const/4 v13, 0x0

    .line 725
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 729
    .line 730
    .line 731
    :goto_13
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 732
    .line 733
    .line 734
    move-result-object v12

    .line 735
    if-eqz v12, :cond_20

    .line 736
    .line 737
    new-instance v0, Lwa/I0;

    .line 738
    .line 739
    move-object/from16 v1, p0

    .line 740
    .line 741
    move-object/from16 v3, p2

    .line 742
    .line 743
    move-object/from16 v4, p3

    .line 744
    .line 745
    move-object/from16 v5, p4

    .line 746
    .line 747
    move-object/from16 v6, p5

    .line 748
    .line 749
    move/from16 v11, p11

    .line 750
    .line 751
    invoke-direct/range {v0 .. v11}, Lwa/I0;-><init>(LO0/i;Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)V

    .line 752
    .line 753
    .line 754
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 755
    .line 756
    :cond_20
    return-void
.end method
