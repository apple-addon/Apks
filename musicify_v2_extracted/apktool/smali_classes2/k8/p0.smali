.class public final Lk8/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/t0;LN8/q;Lj8/x;Loi/l;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "LN8/q;",
            "Lj8/x;",
            "Loi/l<",
            "-",
            "Lj8/x;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x21d855be

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p5, p6, 0x6

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-nez p5, :cond_1

    .line 12
    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p5

    .line 17
    if-eqz p5, :cond_0

    .line 18
    .line 19
    move p5, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p5, 0x2

    .line 22
    :goto_0
    or-int/2addr p5, p6

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move p5, p6

    .line 25
    :goto_1
    and-int/lit8 v1, p6, 0x30

    .line 26
    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr p5, v1

    .line 41
    :cond_3
    and-int/lit16 v1, p6, 0x180

    .line 42
    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const/16 v1, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v1, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr p5, v1

    .line 57
    :cond_5
    and-int/lit16 v1, p6, 0xc00

    .line 58
    .line 59
    if-nez v1, :cond_7

    .line 60
    .line 61
    invoke-virtual {v6, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_6

    .line 66
    .line 67
    const/16 v1, 0x800

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_6
    const/16 v1, 0x400

    .line 71
    .line 72
    :goto_4
    or-int/2addr p5, v1

    .line 73
    :cond_7
    and-int/lit16 v1, p6, 0x6000

    .line 74
    .line 75
    if-nez v1, :cond_9

    .line 76
    .line 77
    invoke-virtual {v6, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_8

    .line 82
    .line 83
    const/16 v1, 0x4000

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_8
    const/16 v1, 0x2000

    .line 87
    .line 88
    :goto_5
    or-int/2addr p5, v1

    .line 89
    :cond_9
    and-int/lit16 v1, p5, 0x2493

    .line 90
    .line 91
    const/16 v2, 0x2492

    .line 92
    .line 93
    if-ne v1, v2, :cond_b

    .line 94
    .line 95
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-nez v1, :cond_a

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_a
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 103
    .line 104
    .line 105
    move-object p5, p4

    .line 106
    goto :goto_8

    .line 107
    :cond_b
    :goto_6
    const v1, -0x1653984e

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 111
    .line 112
    .line 113
    and-int/lit8 v1, p5, 0xe

    .line 114
    .line 115
    const/4 v2, 0x0

    .line 116
    const/4 v3, 0x1

    .line 117
    if-ne v1, v0, :cond_c

    .line 118
    .line 119
    move v0, v3

    .line 120
    goto :goto_7

    .line 121
    :cond_c
    move v0, v2

    .line 122
    :goto_7
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-nez v0, :cond_d

    .line 127
    .line 128
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 129
    .line 130
    if-ne v1, v0, :cond_e

    .line 131
    .line 132
    :cond_d
    new-instance v1, LN5/S;

    .line 133
    .line 134
    const/16 v0, 0xc

    .line 135
    .line 136
    invoke-direct {v1, p0, v0}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_e
    check-cast v1, Loi/a;

    .line 143
    .line 144
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 145
    .line 146
    .line 147
    new-instance v0, Lk8/p0$a;

    .line 148
    .line 149
    invoke-direct {v0, p2, p1, p3}, Lk8/p0$a;-><init>(Lj8/x;LN8/q;Loi/l;)V

    .line 150
    .line 151
    .line 152
    const v2, -0x79be4f2b

    .line 153
    .line 154
    .line 155
    invoke-static {v2, v3, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    shr-int/lit8 p5, p5, 0x9

    .line 160
    .line 161
    and-int/lit8 p5, p5, 0x70

    .line 162
    .line 163
    or-int/lit16 v7, p5, 0xc00

    .line 164
    .line 165
    const-wide/16 v3, 0x0

    .line 166
    .line 167
    move-object v2, p4

    .line 168
    invoke-static/range {v1 .. v7}, LEi/k0;->c(Loi/a;Loi/a;JLH0/h;Lz0/n;I)V

    .line 169
    .line 170
    .line 171
    move-object p5, v2

    .line 172
    :goto_8
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    if-eqz v0, :cond_f

    .line 177
    .line 178
    move-object p4, p3

    .line 179
    move-object p3, p2

    .line 180
    move-object p2, p1

    .line 181
    move-object p1, p0

    .line 182
    new-instance p0, Lk8/l0;

    .line 183
    .line 184
    invoke-direct/range {p0 .. p6}, Lk8/l0;-><init>(Lz0/t0;LN8/q;Lj8/x;Loi/l;Loi/a;I)V

    .line 185
    .line 186
    .line 187
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 188
    .line 189
    :cond_f
    return-void
.end method

.method public static final b(LS/A;Lj8/x;LN8/q;Loi/l;Loi/a;LO1/f;Lz0/n;II)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS/A;",
            "Lj8/x;",
            "LN8/q;",
            "Loi/l<",
            "-",
            "Lj8/x;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO1/f;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v0, p7

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/16 v2, 0x10

    .line 9
    .line 10
    const v5, -0x6f6fd7fc

    .line 11
    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v15

    .line 19
    and-int/lit8 v5, v0, 0x6

    .line 20
    .line 21
    if-nez v5, :cond_1

    .line 22
    .line 23
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    const/4 v5, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v5, 0x2

    .line 32
    :goto_0
    or-int/2addr v5, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v5, v0

    .line 35
    :goto_1
    and-int/lit8 v6, v0, 0x30

    .line 36
    .line 37
    move-object/from16 v9, p1

    .line 38
    .line 39
    if-nez v6, :cond_3

    .line 40
    .line 41
    invoke-virtual {v15, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_2

    .line 46
    .line 47
    const/16 v6, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v6, v2

    .line 51
    :goto_2
    or-int/2addr v5, v6

    .line 52
    :cond_3
    and-int/lit16 v6, v0, 0x180

    .line 53
    .line 54
    if-nez v6, :cond_5

    .line 55
    .line 56
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_4

    .line 61
    .line 62
    const/16 v6, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v6, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v5, v6

    .line 68
    :cond_5
    and-int/lit16 v6, v0, 0xc00

    .line 69
    .line 70
    if-nez v6, :cond_7

    .line 71
    .line 72
    move-object/from16 v6, p3

    .line 73
    .line 74
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-eqz v10, :cond_6

    .line 79
    .line 80
    const/16 v10, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v10, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v5, v10

    .line 86
    goto :goto_5

    .line 87
    :cond_7
    move-object/from16 v6, p3

    .line 88
    .line 89
    :goto_5
    and-int/lit16 v10, v0, 0x6000

    .line 90
    .line 91
    if-nez v10, :cond_9

    .line 92
    .line 93
    move-object/from16 v10, p4

    .line 94
    .line 95
    invoke-virtual {v15, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    if-eqz v12, :cond_8

    .line 100
    .line 101
    const/16 v12, 0x4000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_8
    const/16 v12, 0x2000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v5, v12

    .line 107
    goto :goto_7

    .line 108
    :cond_9
    move-object/from16 v10, p4

    .line 109
    .line 110
    :goto_7
    and-int/lit8 v2, p8, 0x10

    .line 111
    .line 112
    const/high16 v12, 0x30000

    .line 113
    .line 114
    if-eqz v2, :cond_b

    .line 115
    .line 116
    or-int/2addr v5, v12

    .line 117
    :cond_a
    move-object/from16 v12, p5

    .line 118
    .line 119
    :goto_8
    move v13, v5

    .line 120
    goto :goto_a

    .line 121
    :cond_b
    and-int/2addr v12, v0

    .line 122
    if-nez v12, :cond_a

    .line 123
    .line 124
    move-object/from16 v12, p5

    .line 125
    .line 126
    invoke-virtual {v15, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v13

    .line 130
    if-eqz v13, :cond_c

    .line 131
    .line 132
    const/high16 v13, 0x20000

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_c
    const/high16 v13, 0x10000

    .line 136
    .line 137
    :goto_9
    or-int/2addr v5, v13

    .line 138
    goto :goto_8

    .line 139
    :goto_a
    const v5, 0x12493

    .line 140
    .line 141
    .line 142
    and-int/2addr v5, v13

    .line 143
    const v14, 0x12492

    .line 144
    .line 145
    .line 146
    if-ne v5, v14, :cond_e

    .line 147
    .line 148
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-nez v5, :cond_d

    .line 153
    .line 154
    goto :goto_b

    .line 155
    :cond_d
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 156
    .line 157
    .line 158
    move-object v6, v12

    .line 159
    goto/16 :goto_17

    .line 160
    .line 161
    :cond_e
    :goto_b
    if-eqz v2, :cond_f

    .line 162
    .line 163
    const/4 v14, 0x0

    .line 164
    goto :goto_c

    .line 165
    :cond_f
    move-object v14, v12

    .line 166
    :goto_c
    const v2, 0xa60f848

    .line 167
    .line 168
    .line 169
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 177
    .line 178
    if-ne v2, v12, :cond_10

    .line 179
    .line 180
    invoke-static {v9}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_10
    check-cast v2, Lz0/t0;

    .line 188
    .line 189
    invoke-virtual {v15, v8}, Lz0/q;->Y(Z)V

    .line 190
    .line 191
    .line 192
    new-instance v11, Lk8/p0$c;

    .line 193
    .line 194
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v16

    .line 201
    move-object/from16 v7, v16

    .line 202
    .line 203
    check-cast v7, Lj8/x;

    .line 204
    .line 205
    if-eqz v7, :cond_11

    .line 206
    .line 207
    iget-object v7, v7, Lj8/x;->a:Lkotlin/Pair;

    .line 208
    .line 209
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    check-cast v7, Ljava/lang/Long;

    .line 214
    .line 215
    goto :goto_d

    .line 216
    :cond_11
    const/4 v7, 0x0

    .line 217
    :goto_d
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v16

    .line 221
    move-object/from16 v5, v16

    .line 222
    .line 223
    check-cast v5, Lj8/x;

    .line 224
    .line 225
    if-eqz v5, :cond_12

    .line 226
    .line 227
    iget-object v5, v5, Lj8/x;->a:Lkotlin/Pair;

    .line 228
    .line 229
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    check-cast v5, Ljava/lang/Long;

    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_12
    const/4 v5, 0x0

    .line 237
    :goto_e
    sget-object v16, Lw0/h1;->a:LS/T0;

    .line 238
    .line 239
    sget-object v4, Lw0/G0;->a:Lui/f;

    .line 240
    .line 241
    const v8, 0x7c7adbf1

    .line 242
    .line 243
    .line 244
    invoke-virtual {v15, v8}, Lz0/q;->P(I)V

    .line 245
    .line 246
    .line 247
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 248
    .line 249
    invoke-virtual {v15, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    check-cast v8, Landroid/content/res/Configuration;

    .line 254
    .line 255
    invoke-virtual {v8}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    const/4 v0, 0x0

    .line 260
    invoke-virtual {v8, v0}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    invoke-virtual {v15}, Lz0/q;->J()V

    .line 265
    .line 266
    .line 267
    new-array v6, v0, [Ljava/lang/Object;

    .line 268
    .line 269
    new-instance v9, LUj/A;

    .line 270
    .line 271
    const/4 v10, 0x3

    .line 272
    invoke-direct {v9, v10, v0}, LUj/A;-><init>(IB)V

    .line 273
    .line 274
    .line 275
    new-instance v0, LI/G0;

    .line 276
    .line 277
    invoke-direct {v0, v11, v10, v8}, LI/G0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v0, v9}, LL0/a;->q(Loi/l;Loi/p;)LL0/u;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v9

    .line 288
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v10

    .line 292
    or-int/2addr v9, v10

    .line 293
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v10

    .line 297
    or-int/2addr v9, v10

    .line 298
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v10

    .line 302
    or-int/2addr v9, v10

    .line 303
    const/4 v10, 0x0

    .line 304
    invoke-virtual {v15, v10}, Lz0/q;->e(I)Z

    .line 305
    .line 306
    .line 307
    move-result v16

    .line 308
    or-int v9, v9, v16

    .line 309
    .line 310
    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    or-int/2addr v9, v10

    .line 315
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v10

    .line 319
    or-int/2addr v9, v10

    .line 320
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v10

    .line 324
    if-nez v9, :cond_14

    .line 325
    .line 326
    if-ne v10, v12, :cond_13

    .line 327
    .line 328
    goto :goto_f

    .line 329
    :cond_13
    move-object v4, v11

    .line 330
    goto :goto_10

    .line 331
    :cond_14
    :goto_f
    new-instance v16, Lw0/e1;

    .line 332
    .line 333
    move-object/from16 v19, v7

    .line 334
    .line 335
    move-object/from16 v20, v4

    .line 336
    .line 337
    move-object/from16 v18, v5

    .line 338
    .line 339
    move-object/from16 v17, v7

    .line 340
    .line 341
    move-object/from16 v22, v8

    .line 342
    .line 343
    move-object/from16 v21, v11

    .line 344
    .line 345
    invoke-direct/range {v16 .. v22}, Lw0/e1;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lui/f;Lw0/Z3;Ljava/util/Locale;)V

    .line 346
    .line 347
    .line 348
    move-object/from16 v10, v16

    .line 349
    .line 350
    move-object/from16 v4, v21

    .line 351
    .line 352
    invoke-virtual {v15, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :goto_10
    check-cast v10, Loi/a;

    .line 356
    .line 357
    const/4 v5, 0x0

    .line 358
    invoke-static {v6, v0, v10, v15, v5}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    check-cast v0, Lw0/p1;

    .line 363
    .line 364
    iget-object v5, v0, Lw0/p1;->d:Lz0/C0;

    .line 365
    .line 366
    invoke-virtual {v5, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v0}, Lw0/p1;->d()Ljava/lang/Long;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    if-eqz v4, :cond_1b

    .line 374
    .line 375
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 376
    .line 377
    .line 378
    move-result-wide v4

    .line 379
    invoke-virtual {v0}, Lw0/p1;->c()Ljava/lang/Long;

    .line 380
    .line 381
    .line 382
    move-result-object v6

    .line 383
    new-instance v7, Lkotlin/Pair;

    .line 384
    .line 385
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 386
    .line 387
    .line 388
    move-result-object v8

    .line 389
    if-eqz v6, :cond_15

    .line 390
    .line 391
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 392
    .line 393
    .line 394
    move-result-wide v4

    .line 395
    :cond_15
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 396
    .line 397
    .line 398
    move-result-object v4

    .line 399
    invoke-direct {v7, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    invoke-static {}, Lj8/z;->e()Lj8/x;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    invoke-static {}, Lj8/z;->f()Lj8/x;

    .line 407
    .line 408
    .line 409
    move-result-object v5

    .line 410
    invoke-static {}, Lj8/z;->d()Lj8/x;

    .line 411
    .line 412
    .line 413
    move-result-object v6

    .line 414
    invoke-static {}, Lj8/z;->b()Lj8/x;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    invoke-static {}, Lj8/z;->c()Lj8/x;

    .line 419
    .line 420
    .line 421
    move-result-object v9

    .line 422
    new-instance v10, Lkotlin/Pair;

    .line 423
    .line 424
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v11

    .line 428
    check-cast v11, Ljava/lang/Number;

    .line 429
    .line 430
    invoke-virtual {v11}, Ljava/lang/Number;->longValue()J

    .line 431
    .line 432
    .line 433
    move-result-wide v16

    .line 434
    invoke-static/range {v16 .. v17}, Lj8/z;->a(J)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v11

    .line 438
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v16

    .line 442
    check-cast v16, Ljava/lang/Number;

    .line 443
    .line 444
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->longValue()J

    .line 445
    .line 446
    .line 447
    move-result-wide v16

    .line 448
    move-object/from16 p5, v14

    .line 449
    .line 450
    invoke-static/range {v16 .. v17}, Lj8/z;->a(J)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v14

    .line 454
    invoke-direct {v10, v11, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    iget-object v11, v4, Lj8/x;->d:Lkotlin/Pair;

    .line 458
    .line 459
    invoke-virtual {v10, v11}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v11

    .line 463
    if-eqz v11, :cond_16

    .line 464
    .line 465
    goto :goto_11

    .line 466
    :cond_16
    iget-object v4, v5, Lj8/x;->d:Lkotlin/Pair;

    .line 467
    .line 468
    invoke-virtual {v10, v4}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v4

    .line 472
    if-eqz v4, :cond_17

    .line 473
    .line 474
    move-object v4, v5

    .line 475
    goto :goto_11

    .line 476
    :cond_17
    iget-object v4, v6, Lj8/x;->d:Lkotlin/Pair;

    .line 477
    .line 478
    invoke-virtual {v10, v4}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v4

    .line 482
    if-eqz v4, :cond_18

    .line 483
    .line 484
    move-object v4, v6

    .line 485
    goto :goto_11

    .line 486
    :cond_18
    iget-object v4, v8, Lj8/x;->d:Lkotlin/Pair;

    .line 487
    .line 488
    invoke-virtual {v10, v4}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    move-result v4

    .line 492
    if-eqz v4, :cond_19

    .line 493
    .line 494
    move-object v4, v8

    .line 495
    goto :goto_11

    .line 496
    :cond_19
    iget-object v4, v9, Lj8/x;->d:Lkotlin/Pair;

    .line 497
    .line 498
    invoke-virtual {v10, v4}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v4

    .line 502
    if-eqz v4, :cond_1a

    .line 503
    .line 504
    move-object v4, v9

    .line 505
    goto :goto_11

    .line 506
    :cond_1a
    new-instance v4, Lj8/x;

    .line 507
    .line 508
    const/4 v5, 0x0

    .line 509
    invoke-direct {v4, v7, v5}, Lj8/x;-><init>(Lkotlin/Pair;Ljava/lang/Integer;)V

    .line 510
    .line 511
    .line 512
    :goto_11
    invoke-interface {v2, v4}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    :goto_12
    const/4 v5, 0x0

    .line 516
    const/4 v10, 0x3

    .line 517
    goto :goto_13

    .line 518
    :cond_1b
    move-object/from16 p5, v14

    .line 519
    .line 520
    goto :goto_12

    .line 521
    :goto_13
    invoke-static {v5, v15, v10}, LU/O;->a(ILz0/n;I)LU/L;

    .line 522
    .line 523
    .line 524
    move-result-object v8

    .line 525
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    const/4 v5, 0x1

    .line 530
    if-eqz v4, :cond_1c

    .line 531
    .line 532
    move v10, v5

    .line 533
    goto :goto_14

    .line 534
    :cond_1c
    const/4 v10, 0x0

    .line 535
    :goto_14
    new-instance v4, Lk8/p0$b;

    .line 536
    .line 537
    invoke-direct {v4, v1, v2, v0, v8}, Lk8/p0$b;-><init>(LS/A;Lz0/t0;Lw0/p1;LU/L;)V

    .line 538
    .line 539
    .line 540
    const v6, 0x2da5b015

    .line 541
    .line 542
    .line 543
    invoke-static {v6, v5, v4, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 544
    .line 545
    .line 546
    move-result-object v9

    .line 547
    const v4, 0xa617c10

    .line 548
    .line 549
    .line 550
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    move-result v4

    .line 557
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    move-result v6

    .line 561
    or-int/2addr v4, v6

    .line 562
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v6

    .line 566
    if-nez v4, :cond_1d

    .line 567
    .line 568
    if-ne v6, v12, :cond_1e

    .line 569
    .line 570
    :cond_1d
    new-instance v6, Lk8/n0;

    .line 571
    .line 572
    invoke-direct {v6, v2, v0, v3}, Lk8/n0;-><init>(Lz0/t0;Lw0/p1;LN8/q;)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v15, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 576
    .line 577
    .line 578
    :cond_1e
    move-object v11, v6

    .line 579
    check-cast v11, Loi/a;

    .line 580
    .line 581
    const/4 v0, 0x0

    .line 582
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 583
    .line 584
    .line 585
    const v0, 0xa61b649

    .line 586
    .line 587
    .line 588
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 589
    .line 590
    .line 591
    and-int/lit16 v0, v13, 0x1c00

    .line 592
    .line 593
    const/16 v4, 0x800

    .line 594
    .line 595
    if-ne v0, v4, :cond_1f

    .line 596
    .line 597
    move v0, v5

    .line 598
    goto :goto_15

    .line 599
    :cond_1f
    const/4 v0, 0x0

    .line 600
    :goto_15
    const v4, 0xe000

    .line 601
    .line 602
    .line 603
    and-int/2addr v4, v13

    .line 604
    const/16 v6, 0x4000

    .line 605
    .line 606
    if-ne v4, v6, :cond_20

    .line 607
    .line 608
    goto :goto_16

    .line 609
    :cond_20
    const/4 v5, 0x0

    .line 610
    :goto_16
    or-int/2addr v0, v5

    .line 611
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 612
    .line 613
    .line 614
    move-result v4

    .line 615
    or-int/2addr v0, v4

    .line 616
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v4

    .line 620
    if-nez v0, :cond_21

    .line 621
    .line 622
    if-ne v4, v12, :cond_22

    .line 623
    .line 624
    :cond_21
    move-object v4, v2

    .line 625
    new-instance v2, Lk8/o0;

    .line 626
    .line 627
    const/4 v7, 0x0

    .line 628
    move-object/from16 v5, p4

    .line 629
    .line 630
    move-object v6, v3

    .line 631
    move-object/from16 v3, p3

    .line 632
    .line 633
    invoke-direct/range {v2 .. v7}, Lk8/o0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    move-object v4, v2

    .line 640
    :cond_22
    check-cast v4, Loi/a;

    .line 641
    .line 642
    const/4 v0, 0x0

    .line 643
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 644
    .line 645
    .line 646
    const/high16 v0, 0x70000

    .line 647
    .line 648
    and-int/2addr v0, v13

    .line 649
    or-int/lit8 v16, v0, 0x6

    .line 650
    .line 651
    move-object/from16 v14, p5

    .line 652
    .line 653
    move-object v13, v4

    .line 654
    move-object v12, v8

    .line 655
    invoke-static/range {v9 .. v16}, Lk8/g0;->a(LH0/h;ZLoi/a;LU/L;Loi/a;LO1/f;Lz0/n;I)V

    .line 656
    .line 657
    .line 658
    move-object v6, v14

    .line 659
    :goto_17
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 660
    .line 661
    .line 662
    move-result-object v9

    .line 663
    if-eqz v9, :cond_23

    .line 664
    .line 665
    new-instance v0, Lk8/i0;

    .line 666
    .line 667
    move-object/from16 v2, p1

    .line 668
    .line 669
    move-object/from16 v3, p2

    .line 670
    .line 671
    move-object/from16 v4, p3

    .line 672
    .line 673
    move-object/from16 v5, p4

    .line 674
    .line 675
    move/from16 v7, p7

    .line 676
    .line 677
    move/from16 v8, p8

    .line 678
    .line 679
    invoke-direct/range {v0 .. v8}, Lk8/i0;-><init>(LS/A;Lj8/x;LN8/q;Loi/l;Loi/a;LO1/f;II)V

    .line 680
    .line 681
    .line 682
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 683
    .line 684
    :cond_23
    return-void
.end method

.method public static final c(Lz0/t0;LN8/q;Lj8/x;Loi/l;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "LN8/q;",
            "Lj8/x;",
            "Loi/l<",
            "-",
            "Lj8/x;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x24189348

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p5, p6, 0x6

    .line 9
    .line 10
    if-nez p5, :cond_1

    .line 11
    .line 12
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p5

    .line 16
    if-eqz p5, :cond_0

    .line 17
    .line 18
    const/4 p5, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p5, 0x2

    .line 21
    :goto_0
    or-int/2addr p5, p6

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p5, p6

    .line 24
    :goto_1
    and-int/lit8 v0, p6, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p5, v0

    .line 40
    :cond_3
    and-int/lit16 v0, p6, 0x180

    .line 41
    .line 42
    if-nez v0, :cond_5

    .line 43
    .line 44
    invoke-virtual {v5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v0, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v0, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr p5, v0

    .line 56
    :cond_5
    and-int/lit16 v0, p6, 0xc00

    .line 57
    .line 58
    if-nez v0, :cond_7

    .line 59
    .line 60
    invoke-virtual {v5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    const/16 v0, 0x800

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    const/16 v0, 0x400

    .line 70
    .line 71
    :goto_4
    or-int/2addr p5, v0

    .line 72
    :cond_7
    and-int/lit16 v0, p6, 0x6000

    .line 73
    .line 74
    const/16 v1, 0x4000

    .line 75
    .line 76
    if-nez v0, :cond_9

    .line 77
    .line 78
    invoke-virtual {v5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_8

    .line 83
    .line 84
    move v0, v1

    .line 85
    goto :goto_5

    .line 86
    :cond_8
    const/16 v0, 0x2000

    .line 87
    .line 88
    :goto_5
    or-int/2addr p5, v0

    .line 89
    :cond_9
    and-int/lit16 v0, p5, 0x2493

    .line 90
    .line 91
    const/16 v2, 0x2492

    .line 92
    .line 93
    if-ne v0, v2, :cond_b

    .line 94
    .line 95
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_a

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_a
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 103
    .line 104
    .line 105
    goto :goto_8

    .line 106
    :cond_b
    :goto_6
    const v0, 0x2cfe8cf4

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 110
    .line 111
    .line 112
    const v0, 0xe000

    .line 113
    .line 114
    .line 115
    and-int/2addr p5, v0

    .line 116
    const/4 v0, 0x0

    .line 117
    const/4 v2, 0x1

    .line 118
    if-ne p5, v1, :cond_c

    .line 119
    .line 120
    move p5, v2

    .line 121
    goto :goto_7

    .line 122
    :cond_c
    move p5, v0

    .line 123
    :goto_7
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-nez p5, :cond_d

    .line 128
    .line 129
    sget-object p5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 130
    .line 131
    if-ne v1, p5, :cond_e

    .line 132
    .line 133
    :cond_d
    new-instance v1, LFj/m;

    .line 134
    .line 135
    const/16 p5, 0xd

    .line 136
    .line 137
    invoke-direct {v1, p4, p5}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_e
    check-cast v1, Loi/a;

    .line 144
    .line 145
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 146
    .line 147
    .line 148
    new-instance p5, Lk8/p0$d;

    .line 149
    .line 150
    invoke-direct {p5, p2, p1, p3, p0}, Lk8/p0$d;-><init>(Lj8/x;LN8/q;Loi/l;Lz0/t0;)V

    .line 151
    .line 152
    .line 153
    const v0, -0x26ac627e

    .line 154
    .line 155
    .line 156
    invoke-static {v0, v2, p5, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    const/4 v2, 0x0

    .line 161
    const/4 v3, 0x0

    .line 162
    const/16 v6, 0xc00

    .line 163
    .line 164
    const/4 v7, 0x6

    .line 165
    invoke-static/range {v1 .. v7}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 166
    .line 167
    .line 168
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 169
    .line 170
    .line 171
    move-result-object p5

    .line 172
    if-eqz p5, :cond_f

    .line 173
    .line 174
    new-instance v0, Lk8/m0;

    .line 175
    .line 176
    move-object v1, p0

    .line 177
    move-object v2, p1

    .line 178
    move-object v3, p2

    .line 179
    move-object v4, p3

    .line 180
    move-object v5, p4

    .line 181
    move v6, p6

    .line 182
    invoke-direct/range {v0 .. v6}, Lk8/m0;-><init>(Lz0/t0;LN8/q;Lj8/x;Loi/l;Loi/a;I)V

    .line 183
    .line 184
    .line 185
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 186
    .line 187
    :cond_f
    return-void
.end method

.method public static final d(Lz0/t0;Ljava/lang/String;ZLoi/l;Lj8/x;Lz0/n;I)V
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            "Z",
            "Loi/l<",
            "-",
            "Lj8/x;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/x;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v2, p4

    .line 8
    .line 9
    move/from16 v8, p6

    .line 10
    .line 11
    const-string v4, "showSheet"

    .line 12
    .line 13
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v4, "filterLabel"

    .line 17
    .line 18
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v4, "onUpdateSelection"

    .line 22
    .line 23
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const v4, 0xf06af6

    .line 27
    .line 28
    .line 29
    move-object/from16 v5, p5

    .line 30
    .line 31
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    and-int/lit8 v4, v8, 0x6

    .line 36
    .line 37
    if-nez v4, :cond_1

    .line 38
    .line 39
    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    const/4 v4, 0x4

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v4, 0x2

    .line 48
    :goto_0
    or-int/2addr v4, v8

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v4, v8

    .line 51
    :goto_1
    and-int/lit8 v10, v8, 0x30

    .line 52
    .line 53
    if-nez v10, :cond_3

    .line 54
    .line 55
    invoke-virtual {v5, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    if-eqz v10, :cond_2

    .line 60
    .line 61
    const/16 v10, 0x20

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    const/16 v10, 0x10

    .line 65
    .line 66
    :goto_2
    or-int/2addr v4, v10

    .line 67
    :cond_3
    and-int/lit16 v10, v8, 0x180

    .line 68
    .line 69
    if-nez v10, :cond_5

    .line 70
    .line 71
    move/from16 v10, p2

    .line 72
    .line 73
    invoke-virtual {v5, v10}, Lz0/q;->c(Z)Z

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    if-eqz v11, :cond_4

    .line 78
    .line 79
    const/16 v11, 0x100

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    const/16 v11, 0x80

    .line 83
    .line 84
    :goto_3
    or-int/2addr v4, v11

    .line 85
    goto :goto_4

    .line 86
    :cond_5
    move/from16 v10, p2

    .line 87
    .line 88
    :goto_4
    and-int/lit16 v11, v8, 0xc00

    .line 89
    .line 90
    if-nez v11, :cond_7

    .line 91
    .line 92
    invoke-virtual {v5, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    if-eqz v11, :cond_6

    .line 97
    .line 98
    const/16 v11, 0x800

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_6
    const/16 v11, 0x400

    .line 102
    .line 103
    :goto_5
    or-int/2addr v4, v11

    .line 104
    :cond_7
    and-int/lit16 v11, v8, 0x6000

    .line 105
    .line 106
    if-nez v11, :cond_9

    .line 107
    .line 108
    invoke-virtual {v5, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v11

    .line 112
    if-eqz v11, :cond_8

    .line 113
    .line 114
    const/16 v11, 0x4000

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_8
    const/16 v11, 0x2000

    .line 118
    .line 119
    :goto_6
    or-int/2addr v4, v11

    .line 120
    :cond_9
    and-int/lit16 v11, v4, 0x2493

    .line 121
    .line 122
    const/16 v12, 0x2492

    .line 123
    .line 124
    if-ne v11, v12, :cond_b

    .line 125
    .line 126
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    if-nez v11, :cond_a

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_a
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 134
    .line 135
    .line 136
    goto/16 :goto_d

    .line 137
    .line 138
    :cond_b
    :goto_7
    sget-object v11, LRb/n;->i:Lz0/E1;

    .line 139
    .line 140
    invoke-virtual {v5, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    check-cast v11, LN8/q;

    .line 145
    .line 146
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 147
    .line 148
    const-string v13, "concert_hub_date_filter_chip"

    .line 149
    .line 150
    invoke-static {v12, v13, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v24

    .line 154
    if-eqz v2, :cond_c

    .line 155
    .line 156
    const/16 v25, 0x1

    .line 157
    .line 158
    goto :goto_8

    .line 159
    :cond_c
    const/16 v25, 0x0

    .line 160
    .line 161
    :goto_8
    sget v13, Lw0/G1;->a:F

    .line 162
    .line 163
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 164
    .line 165
    invoke-virtual {v5, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v14

    .line 169
    check-cast v14, Lbc/a;

    .line 170
    .line 171
    iget-wide v14, v14, Lbc/a;->l:J

    .line 172
    .line 173
    invoke-virtual {v5, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v16

    .line 177
    move-object/from16 v12, v16

    .line 178
    .line 179
    check-cast v12, Lbc/a;

    .line 180
    .line 181
    iget-wide v9, v12, Lbc/a;->l:J

    .line 182
    .line 183
    invoke-virtual {v5, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    check-cast v12, Lbc/a;

    .line 188
    .line 189
    iget-wide v1, v12, Lbc/a;->J:J

    .line 190
    .line 191
    invoke-virtual {v5, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    check-cast v12, Lbc/a;

    .line 196
    .line 197
    iget-wide v6, v12, Lbc/a;->p:J

    .line 198
    .line 199
    invoke-virtual {v5, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    check-cast v12, Lbc/a;

    .line 204
    .line 205
    iget-wide v12, v12, Lbc/a;->z:J

    .line 206
    .line 207
    const/16 v23, 0x97c

    .line 208
    .line 209
    move-wide/from16 v18, v14

    .line 210
    .line 211
    const-wide/16 v14, 0x0

    .line 212
    .line 213
    move-wide/from16 v16, v1

    .line 214
    .line 215
    move-object/from16 v22, v5

    .line 216
    .line 217
    move-wide/from16 v20, v9

    .line 218
    .line 219
    move-object v2, v11

    .line 220
    const/4 v1, 0x1

    .line 221
    move-wide v10, v6

    .line 222
    invoke-static/range {v10 .. v23}, Lw0/G1;->a(JJJJJJLz0/n;I)Lw0/V3;

    .line 223
    .line 224
    .line 225
    move-result-object v17

    .line 226
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 227
    .line 228
    invoke-virtual {v5, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    check-cast v6, Lbc/f;

    .line 233
    .line 234
    iget-object v6, v6, Lbc/f;->k:La0/g;

    .line 235
    .line 236
    const v7, -0x65412fcf

    .line 237
    .line 238
    .line 239
    invoke-virtual {v5, v7}, Lz0/q;->P(I)V

    .line 240
    .line 241
    .line 242
    and-int/lit8 v7, v4, 0xe

    .line 243
    .line 244
    const/4 v9, 0x4

    .line 245
    if-ne v7, v9, :cond_d

    .line 246
    .line 247
    move v12, v1

    .line 248
    goto :goto_9

    .line 249
    :cond_d
    const/4 v12, 0x0

    .line 250
    :goto_9
    invoke-virtual {v5, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v9

    .line 254
    or-int/2addr v9, v12

    .line 255
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 260
    .line 261
    if-nez v9, :cond_e

    .line 262
    .line 263
    if-ne v10, v11, :cond_f

    .line 264
    .line 265
    :cond_e
    new-instance v10, LSa/a0;

    .line 266
    .line 267
    const/4 v9, 0x2

    .line 268
    invoke-direct {v10, v0, v9, v2}, LSa/a0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v5, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_f
    check-cast v10, Loi/a;

    .line 275
    .line 276
    const/4 v9, 0x0

    .line 277
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 278
    .line 279
    .line 280
    new-instance v9, Lk8/p0$e;

    .line 281
    .line 282
    move-object/from16 v12, p1

    .line 283
    .line 284
    invoke-direct {v9, v12}, Lk8/p0$e;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    const v13, -0x5eab219d

    .line 288
    .line 289
    .line 290
    invoke-static {v13, v1, v9, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    shl-int/lit8 v13, v4, 0x6

    .line 295
    .line 296
    const v14, 0xe000

    .line 297
    .line 298
    .line 299
    and-int/2addr v13, v14

    .line 300
    or-int/lit16 v13, v13, 0x180

    .line 301
    .line 302
    const/16 v18, 0x0

    .line 303
    .line 304
    const/16 v19, 0x0

    .line 305
    .line 306
    const/4 v15, 0x0

    .line 307
    const/16 v22, 0xe60

    .line 308
    .line 309
    move/from16 v14, p2

    .line 310
    .line 311
    move-object/from16 v20, v5

    .line 312
    .line 313
    move-object/from16 v16, v6

    .line 314
    .line 315
    move-object v12, v9

    .line 316
    move-object v5, v11

    .line 317
    move/from16 v21, v13

    .line 318
    .line 319
    move-object/from16 v13, v24

    .line 320
    .line 321
    move-object v11, v10

    .line 322
    move/from16 v10, v25

    .line 323
    .line 324
    invoke-static/range {v10 .. v22}, Lw0/l0;->b(ZLoi/a;LH0/h;LO0/i;ZLH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;Lz0/n;II)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v6, v20

    .line 328
    .line 329
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v9

    .line 333
    check-cast v9, Ljava/lang/Boolean;

    .line 334
    .line 335
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    if-eqz v9, :cond_16

    .line 340
    .line 341
    const v9, -0x6540ace3

    .line 342
    .line 343
    .line 344
    invoke-virtual {v6, v9}, Lz0/q;->P(I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v9

    .line 351
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v10

    .line 355
    if-nez v9, :cond_10

    .line 356
    .line 357
    if-ne v10, v5, :cond_11

    .line 358
    .line 359
    :cond_10
    new-instance v10, LYb/a;

    .line 360
    .line 361
    const/4 v9, 0x4

    .line 362
    invoke-direct {v10, v2, v9}, LYb/a;-><init>(Ljava/lang/Object;I)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v6, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    :cond_11
    check-cast v10, Loi/a;

    .line 369
    .line 370
    const/4 v9, 0x0

    .line 371
    invoke-virtual {v6, v9}, Lz0/q;->Y(Z)V

    .line 372
    .line 373
    .line 374
    invoke-static {v6}, LRb/I;->a(Lz0/n;)Z

    .line 375
    .line 376
    .line 377
    move-result v9

    .line 378
    if-eqz v9, :cond_15

    .line 379
    .line 380
    const v9, -0x42d01f1c

    .line 381
    .line 382
    .line 383
    invoke-virtual {v6, v9}, Lz0/q;->P(I)V

    .line 384
    .line 385
    .line 386
    const v9, -0x654065fc

    .line 387
    .line 388
    .line 389
    invoke-virtual {v6, v9}, Lz0/q;->P(I)V

    .line 390
    .line 391
    .line 392
    const/4 v9, 0x4

    .line 393
    if-ne v7, v9, :cond_12

    .line 394
    .line 395
    move v12, v1

    .line 396
    goto :goto_a

    .line 397
    :cond_12
    const/4 v12, 0x0

    .line 398
    :goto_a
    invoke-virtual {v6, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    or-int/2addr v1, v12

    .line 403
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v9

    .line 407
    if-nez v1, :cond_14

    .line 408
    .line 409
    if-ne v9, v5, :cond_13

    .line 410
    .line 411
    goto :goto_b

    .line 412
    :cond_13
    const/4 v11, 0x0

    .line 413
    goto :goto_c

    .line 414
    :cond_14
    :goto_b
    new-instance v9, Lk8/j0;

    .line 415
    .line 416
    const/4 v11, 0x0

    .line 417
    invoke-direct {v9, v0, v11, v10}, Lk8/j0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v6, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    :goto_c
    check-cast v9, Loi/a;

    .line 424
    .line 425
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 426
    .line 427
    .line 428
    shr-int/lit8 v1, v4, 0x6

    .line 429
    .line 430
    and-int/lit16 v1, v1, 0x380

    .line 431
    .line 432
    or-int/2addr v1, v7

    .line 433
    and-int/lit16 v4, v4, 0x1c00

    .line 434
    .line 435
    or-int/2addr v1, v4

    .line 436
    move-object v5, v6

    .line 437
    move-object v4, v9

    .line 438
    move v6, v1

    .line 439
    move-object v1, v2

    .line 440
    move-object/from16 v2, p4

    .line 441
    .line 442
    invoke-static/range {v0 .. v6}, Lk8/p0;->c(Lz0/t0;LN8/q;Lj8/x;Loi/l;Loi/a;Lz0/n;I)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v5, v11}, Lz0/q;->Y(Z)V

    .line 446
    .line 447
    .line 448
    goto :goto_d

    .line 449
    :cond_15
    move-object v1, v2

    .line 450
    move-object v5, v6

    .line 451
    const v0, -0x42ca4cb0

    .line 452
    .line 453
    .line 454
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 455
    .line 456
    .line 457
    shr-int/lit8 v0, v4, 0x6

    .line 458
    .line 459
    and-int/lit16 v0, v0, 0x380

    .line 460
    .line 461
    or-int/2addr v0, v7

    .line 462
    and-int/lit16 v2, v4, 0x1c00

    .line 463
    .line 464
    or-int v6, v0, v2

    .line 465
    .line 466
    move-object/from16 v0, p0

    .line 467
    .line 468
    move-object/from16 v3, p3

    .line 469
    .line 470
    move-object/from16 v2, p4

    .line 471
    .line 472
    move-object v4, v10

    .line 473
    invoke-static/range {v0 .. v6}, Lk8/p0;->a(Lz0/t0;LN8/q;Lj8/x;Loi/l;Loi/a;Lz0/n;I)V

    .line 474
    .line 475
    .line 476
    const/4 v9, 0x0

    .line 477
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 478
    .line 479
    .line 480
    goto :goto_d

    .line 481
    :cond_16
    move-object v5, v6

    .line 482
    :goto_d
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 483
    .line 484
    .line 485
    move-result-object v7

    .line 486
    if-eqz v7, :cond_17

    .line 487
    .line 488
    new-instance v0, Lk8/k0;

    .line 489
    .line 490
    move-object/from16 v1, p0

    .line 491
    .line 492
    move-object/from16 v2, p1

    .line 493
    .line 494
    move/from16 v3, p2

    .line 495
    .line 496
    move-object/from16 v4, p3

    .line 497
    .line 498
    move-object/from16 v5, p4

    .line 499
    .line 500
    move v6, v8

    .line 501
    invoke-direct/range {v0 .. v6}, Lk8/k0;-><init>(Lz0/t0;Ljava/lang/String;ZLoi/l;Lj8/x;I)V

    .line 502
    .line 503
    .line 504
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 505
    .line 506
    :cond_17
    return-void
.end method
