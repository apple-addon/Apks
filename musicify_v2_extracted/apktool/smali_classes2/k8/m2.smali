.class public final Lk8/m2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/l;Lz0/n;II)V
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const-string v0, "onVendorFootnoteClicked"

    .line 8
    .line 9
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, -0x6e98e41a

    .line 13
    .line 14
    .line 15
    move-object/from16 v1, p4

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    and-int/lit8 v1, p6, 0x1

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    or-int/lit8 v2, v5, 0x6

    .line 26
    .line 27
    move v6, v2

    .line 28
    move-object/from16 v2, p0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    and-int/lit8 v2, v5, 0x6

    .line 32
    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    move-object/from16 v2, p0

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    const/4 v6, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v6, 0x2

    .line 46
    :goto_0
    or-int/2addr v6, v5

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object/from16 v2, p0

    .line 49
    .line 50
    move v6, v5

    .line 51
    :goto_1
    and-int/lit8 v7, v5, 0x30

    .line 52
    .line 53
    if-nez v7, :cond_4

    .line 54
    .line 55
    move-object/from16 v7, p1

    .line 56
    .line 57
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_3

    .line 62
    .line 63
    const/16 v8, 0x20

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    const/16 v8, 0x10

    .line 67
    .line 68
    :goto_2
    or-int/2addr v6, v8

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move-object/from16 v7, p1

    .line 71
    .line 72
    :goto_3
    and-int/lit16 v8, v5, 0x180

    .line 73
    .line 74
    const/16 v9, 0x100

    .line 75
    .line 76
    if-nez v8, :cond_6

    .line 77
    .line 78
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-eqz v8, :cond_5

    .line 83
    .line 84
    move v8, v9

    .line 85
    goto :goto_4

    .line 86
    :cond_5
    const/16 v8, 0x80

    .line 87
    .line 88
    :goto_4
    or-int/2addr v6, v8

    .line 89
    :cond_6
    and-int/lit16 v8, v5, 0xc00

    .line 90
    .line 91
    const/16 v10, 0x800

    .line 92
    .line 93
    if-nez v8, :cond_8

    .line 94
    .line 95
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_7

    .line 100
    .line 101
    move v8, v10

    .line 102
    goto :goto_5

    .line 103
    :cond_7
    const/16 v8, 0x400

    .line 104
    .line 105
    :goto_5
    or-int/2addr v6, v8

    .line 106
    :cond_8
    and-int/lit16 v8, v6, 0x493

    .line 107
    .line 108
    const/16 v11, 0x492

    .line 109
    .line 110
    if-ne v8, v11, :cond_a

    .line 111
    .line 112
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-nez v8, :cond_9

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 120
    .line 121
    .line 122
    move-object/from16 v27, v0

    .line 123
    .line 124
    :goto_6
    move-object v1, v2

    .line 125
    goto/16 :goto_b

    .line 126
    .line 127
    :cond_a
    :goto_7
    if-eqz v1, :cond_b

    .line 128
    .line 129
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 130
    .line 131
    move-object v11, v1

    .line 132
    goto :goto_8

    .line 133
    :cond_b
    move-object v11, v2

    .line 134
    :goto_8
    const v1, 0x6fc8d1eb

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 138
    .line 139
    .line 140
    and-int/lit16 v1, v6, 0x1c00

    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    const/4 v8, 0x1

    .line 144
    if-ne v1, v10, :cond_c

    .line 145
    .line 146
    move v1, v8

    .line 147
    goto :goto_9

    .line 148
    :cond_c
    move v1, v2

    .line 149
    :goto_9
    and-int/lit16 v6, v6, 0x380

    .line 150
    .line 151
    if-ne v6, v9, :cond_d

    .line 152
    .line 153
    goto :goto_a

    .line 154
    :cond_d
    move v8, v2

    .line 155
    :goto_a
    or-int/2addr v1, v8

    .line 156
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    if-nez v1, :cond_e

    .line 161
    .line 162
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 163
    .line 164
    if-ne v6, v1, :cond_f

    .line 165
    .line 166
    :cond_e
    new-instance v6, Lb9/M;

    .line 167
    .line 168
    const/4 v1, 0x1

    .line 169
    invoke-direct {v6, v4, v1, v3}, Lb9/M;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_f
    move-object v15, v6

    .line 176
    check-cast v15, Loi/a;

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 179
    .line 180
    .line 181
    const/4 v13, 0x0

    .line 182
    const/4 v14, 0x0

    .line 183
    const/4 v12, 0x0

    .line 184
    const/16 v16, 0xf

    .line 185
    .line 186
    invoke-static/range {v11 .. v16}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    move-object v2, v11

    .line 191
    const-string v6, "vendor_footnote"

    .line 192
    .line 193
    invoke-static {v1, v6, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    const v6, 0x7f140371

    .line 198
    .line 199
    .line 200
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    invoke-static {v6, v8, v0}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 209
    .line 210
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    check-cast v8, Lbc/g;

    .line 215
    .line 216
    iget-object v8, v8, Lbc/g;->w:Lg8/a;

    .line 217
    .line 218
    invoke-virtual {v8, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 219
    .line 220
    .line 221
    move-result-object v26

    .line 222
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 223
    .line 224
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    check-cast v8, Lbc/a;

    .line 229
    .line 230
    iget-wide v8, v8, Lbc/a;->B:J

    .line 231
    .line 232
    const/16 v25, 0x0

    .line 233
    .line 234
    const/16 v28, 0x0

    .line 235
    .line 236
    const-wide/16 v10, 0x0

    .line 237
    .line 238
    const/4 v12, 0x0

    .line 239
    const/4 v13, 0x0

    .line 240
    const/4 v14, 0x0

    .line 241
    const-wide/16 v15, 0x0

    .line 242
    .line 243
    const/16 v17, 0x0

    .line 244
    .line 245
    const/16 v18, 0x0

    .line 246
    .line 247
    const-wide/16 v19, 0x0

    .line 248
    .line 249
    const/16 v21, 0x0

    .line 250
    .line 251
    const/16 v22, 0x0

    .line 252
    .line 253
    const/16 v23, 0x0

    .line 254
    .line 255
    const/16 v24, 0x0

    .line 256
    .line 257
    const/16 v29, 0x0

    .line 258
    .line 259
    const v30, 0x1fff8

    .line 260
    .line 261
    .line 262
    move-object/from16 v27, v0

    .line 263
    .line 264
    move-object v7, v1

    .line 265
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 266
    .line 267
    .line 268
    goto/16 :goto_6

    .line 269
    .line 270
    :goto_b
    invoke-virtual/range {v27 .. v27}, Lz0/q;->a0()Lz0/S0;

    .line 271
    .line 272
    .line 273
    move-result-object v7

    .line 274
    if-eqz v7, :cond_10

    .line 275
    .line 276
    new-instance v0, Lk8/l2;

    .line 277
    .line 278
    move-object/from16 v2, p1

    .line 279
    .line 280
    move/from16 v6, p6

    .line 281
    .line 282
    invoke-direct/range {v0 .. v6}, Lk8/l2;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/l;II)V

    .line 283
    .line 284
    .line 285
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 286
    .line 287
    :cond_10
    return-void
.end method
