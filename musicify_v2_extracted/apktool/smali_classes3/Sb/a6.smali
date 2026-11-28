.class public final LSb/a6;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;JLg8/a;Ljava/lang/String;ILoi/a;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v7, p6

    .line 4
    .line 5
    const-string v1, "buttonText"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "onButtonClicked"

    .line 11
    .line 12
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x3e6b4463

    .line 16
    .line 17
    .line 18
    move-object/from16 v2, p7

    .line 19
    .line 20
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v10

    .line 24
    or-int/lit8 v1, p8, 0x6

    .line 25
    .line 26
    move-wide/from16 v2, p1

    .line 27
    .line 28
    invoke-virtual {v10, v2, v3}, Lz0/q;->f(J)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    const/16 v4, 0x20

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 v4, 0x10

    .line 38
    .line 39
    :goto_0
    or-int/2addr v1, v4

    .line 40
    move-object/from16 v8, p3

    .line 41
    .line 42
    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    const/16 v4, 0x100

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/16 v4, 0x80

    .line 52
    .line 53
    :goto_1
    or-int/2addr v1, v4

    .line 54
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    const/16 v4, 0x800

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    const/16 v4, 0x400

    .line 64
    .line 65
    :goto_2
    or-int/2addr v1, v4

    .line 66
    invoke-virtual {v10, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_3

    .line 71
    .line 72
    const/high16 v4, 0x20000

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    const/high16 v4, 0x10000

    .line 76
    .line 77
    :goto_3
    or-int/2addr v1, v4

    .line 78
    const v4, 0x12493

    .line 79
    .line 80
    .line 81
    and-int/2addr v4, v1

    .line 82
    const v5, 0x12492

    .line 83
    .line 84
    .line 85
    if-ne v4, v5, :cond_5

    .line 86
    .line 87
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-nez v4, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    move-object/from16 v1, p0

    .line 98
    .line 99
    goto/16 :goto_8

    .line 100
    .line 101
    :cond_5
    :goto_4
    invoke-virtual {v10}, Lz0/q;->z0()V

    .line 102
    .line 103
    .line 104
    and-int/lit8 v4, p8, 0x1

    .line 105
    .line 106
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 107
    .line 108
    if-eqz v4, :cond_7

    .line 109
    .line 110
    invoke-virtual {v10}, Lz0/q;->g0()Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_6

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_6
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    move-object/from16 v13, p0

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_7
    :goto_5
    move-object v13, v5

    .line 124
    :goto_6
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 125
    .line 126
    .line 127
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 128
    .line 129
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, Landroid/content/res/Configuration;

    .line 134
    .line 135
    iget v4, v4, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 136
    .line 137
    int-to-float v4, v4

    .line 138
    sget-object v6, LRb/n;->c:Lz0/E1;

    .line 139
    .line 140
    invoke-virtual {v10, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    check-cast v6, Lbc/l;

    .line 145
    .line 146
    iget v6, v6, Lbc/l;->b:F

    .line 147
    .line 148
    const/4 v9, 0x2

    .line 149
    int-to-float v9, v9

    .line 150
    mul-float/2addr v6, v9

    .line 151
    sub-float/2addr v4, v6

    .line 152
    sget v6, LSb/b6;->a:F

    .line 153
    .line 154
    sub-float/2addr v4, v6

    .line 155
    div-float/2addr v4, v9

    .line 156
    const/high16 v6, 0x3f800000    # 1.0f

    .line 157
    .line 158
    invoke-static {v13, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    sget-object v9, LO0/c$a;->e:LO0/e;

    .line 163
    .line 164
    const/4 v11, 0x0

    .line 165
    invoke-static {v9, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    iget-wide v11, v10, Lz0/q;->T:J

    .line 170
    .line 171
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 172
    .line 173
    .line 174
    move-result v11

    .line 175
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    invoke-static {v6, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 184
    .line 185
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 189
    .line 190
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 191
    .line 192
    .line 193
    iget-boolean v15, v10, Lz0/q;->S:Z

    .line 194
    .line 195
    if-eqz v15, :cond_8

    .line 196
    .line 197
    invoke-virtual {v10, v14}, Lz0/q;->H(Loi/a;)V

    .line 198
    .line 199
    .line 200
    goto :goto_7

    .line 201
    :cond_8
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 202
    .line 203
    .line 204
    :goto_7
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 205
    .line 206
    invoke-static {v9, v14, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 207
    .line 208
    .line 209
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 210
    .line 211
    invoke-static {v12, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 219
    .line 220
    invoke-static {v10, v9, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 221
    .line 222
    .line 223
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 224
    .line 225
    invoke-static {v10, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 226
    .line 227
    .line 228
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 229
    .line 230
    invoke-static {v6, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 231
    .line 232
    .line 233
    invoke-static {v5, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    shr-int/lit8 v2, v1, 0x9

    .line 242
    .line 243
    and-int/lit8 v2, v2, 0xe

    .line 244
    .line 245
    shr-int/lit8 v5, v1, 0xc

    .line 246
    .line 247
    and-int/lit8 v5, v5, 0x70

    .line 248
    .line 249
    or-int/2addr v2, v5

    .line 250
    or-int/lit16 v2, v2, 0xc00

    .line 251
    .line 252
    shl-int/lit8 v1, v1, 0xc

    .line 253
    .line 254
    const/high16 v5, 0x70000

    .line 255
    .line 256
    and-int/2addr v5, v1

    .line 257
    or-int/2addr v2, v5

    .line 258
    const/high16 v5, 0x380000

    .line 259
    .line 260
    and-int/2addr v1, v5

    .line 261
    or-int v11, v2, v1

    .line 262
    .line 263
    move-object v2, v4

    .line 264
    const-wide/16 v4, 0x0

    .line 265
    .line 266
    const/4 v9, 0x0

    .line 267
    const/16 v12, 0x90

    .line 268
    .line 269
    move-object v1, v7

    .line 270
    move-wide/from16 v6, p1

    .line 271
    .line 272
    invoke-static/range {v0 .. v12}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 273
    .line 274
    .line 275
    const/4 v0, 0x1

    .line 276
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 277
    .line 278
    .line 279
    move-object v1, v13

    .line 280
    :goto_8
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 281
    .line 282
    .line 283
    move-result-object v9

    .line 284
    if-eqz v9, :cond_9

    .line 285
    .line 286
    new-instance v0, LSb/Z5;

    .line 287
    .line 288
    move-wide/from16 v2, p1

    .line 289
    .line 290
    move-object/from16 v4, p3

    .line 291
    .line 292
    move-object/from16 v5, p4

    .line 293
    .line 294
    move/from16 v6, p5

    .line 295
    .line 296
    move-object/from16 v7, p6

    .line 297
    .line 298
    move/from16 v8, p8

    .line 299
    .line 300
    invoke-direct/range {v0 .. v8}, LSb/Z5;-><init>(LO0/i$a;JLg8/a;Ljava/lang/String;ILoi/a;I)V

    .line 301
    .line 302
    .line 303
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 304
    .line 305
    :cond_9
    return-void
.end method

.method public static final b(LO0/i;JLg8/a;Ljava/lang/String;Ljava/lang/String;IILoi/a;Loi/a;Lz0/n;II)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "J",
            "Lg8/a;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v5, p4

    .line 2
    .line 3
    move-object/from16 v13, p5

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    move-object/from16 v14, p9

    .line 8
    .line 9
    const-string v0, "leftButtonText"

    .line 10
    .line 11
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "rightButtonText"

    .line 15
    .line 16
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "onLeftButtonClicked"

    .line 20
    .line 21
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "onRightButtonClicked"

    .line 25
    .line 26
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const v0, 0x42e93a2b

    .line 30
    .line 31
    .line 32
    move-object/from16 v1, p10

    .line 33
    .line 34
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    and-int/lit8 v0, p12, 0x1

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    or-int/lit8 v1, p11, 0x6

    .line 43
    .line 44
    move v2, v1

    .line 45
    move-object/from16 v1, p0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    move-object/from16 v1, p0

    .line 49
    .line 50
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    const/4 v2, 0x4

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v2, 0x2

    .line 59
    :goto_0
    or-int v2, p11, v2

    .line 60
    .line 61
    :goto_1
    and-int/lit8 v3, p12, 0x2

    .line 62
    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    move-wide/from16 v3, p1

    .line 66
    .line 67
    invoke-virtual {v10, v3, v4}, Lz0/q;->f(J)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_3

    .line 72
    .line 73
    const/16 v6, 0x20

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    move-wide/from16 v3, p1

    .line 77
    .line 78
    :cond_3
    const/16 v6, 0x10

    .line 79
    .line 80
    :goto_2
    or-int/2addr v2, v6

    .line 81
    and-int/lit8 v6, p12, 0x4

    .line 82
    .line 83
    if-nez v6, :cond_4

    .line 84
    .line 85
    move-object/from16 v6, p3

    .line 86
    .line 87
    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-eqz v7, :cond_5

    .line 92
    .line 93
    const/16 v7, 0x100

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_4
    move-object/from16 v6, p3

    .line 97
    .line 98
    :cond_5
    const/16 v7, 0x80

    .line 99
    .line 100
    :goto_3
    or-int/2addr v2, v7

    .line 101
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_6

    .line 106
    .line 107
    const/16 v7, 0x800

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_6
    const/16 v7, 0x400

    .line 111
    .line 112
    :goto_4
    or-int/2addr v2, v7

    .line 113
    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    if-eqz v7, :cond_7

    .line 118
    .line 119
    const/16 v7, 0x4000

    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_7
    const/16 v7, 0x2000

    .line 123
    .line 124
    :goto_5
    or-int/2addr v2, v7

    .line 125
    invoke-virtual {v10, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_8

    .line 130
    .line 131
    const/high16 v7, 0x800000

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_8
    const/high16 v7, 0x400000

    .line 135
    .line 136
    :goto_6
    or-int/2addr v2, v7

    .line 137
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_9

    .line 142
    .line 143
    const/high16 v7, 0x4000000

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_9
    const/high16 v7, 0x2000000

    .line 147
    .line 148
    :goto_7
    or-int/2addr v2, v7

    .line 149
    const v7, 0x2492493

    .line 150
    .line 151
    .line 152
    and-int/2addr v7, v2

    .line 153
    const v8, 0x2492492

    .line 154
    .line 155
    .line 156
    if-ne v7, v8, :cond_b

    .line 157
    .line 158
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-nez v7, :cond_a

    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_a
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 166
    .line 167
    .line 168
    move-wide v2, v3

    .line 169
    move-object v4, v6

    .line 170
    goto/16 :goto_12

    .line 171
    .line 172
    :cond_b
    :goto_8
    invoke-virtual {v10}, Lz0/q;->z0()V

    .line 173
    .line 174
    .line 175
    and-int/lit8 v7, p11, 0x1

    .line 176
    .line 177
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 178
    .line 179
    if-eqz v7, :cond_f

    .line 180
    .line 181
    invoke-virtual {v10}, Lz0/q;->g0()Z

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    if-eqz v7, :cond_c

    .line 186
    .line 187
    goto :goto_a

    .line 188
    :cond_c
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 189
    .line 190
    .line 191
    and-int/lit8 v0, p12, 0x2

    .line 192
    .line 193
    if-eqz v0, :cond_d

    .line 194
    .line 195
    and-int/lit8 v2, v2, -0x71

    .line 196
    .line 197
    :cond_d
    and-int/lit8 v0, p12, 0x4

    .line 198
    .line 199
    if-eqz v0, :cond_e

    .line 200
    .line 201
    and-int/lit16 v2, v2, -0x381

    .line 202
    .line 203
    :cond_e
    :goto_9
    move-object v0, v1

    .line 204
    move/from16 v16, v2

    .line 205
    .line 206
    move-object v8, v6

    .line 207
    move-wide v6, v3

    .line 208
    goto :goto_b

    .line 209
    :cond_f
    :goto_a
    if-eqz v0, :cond_10

    .line 210
    .line 211
    move-object v1, v15

    .line 212
    :cond_10
    and-int/lit8 v0, p12, 0x2

    .line 213
    .line 214
    if-eqz v0, :cond_11

    .line 215
    .line 216
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 217
    .line 218
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Lbc/a;

    .line 223
    .line 224
    iget-wide v3, v0, Lbc/a;->x:J

    .line 225
    .line 226
    and-int/lit8 v2, v2, -0x71

    .line 227
    .line 228
    :cond_11
    and-int/lit8 v0, p12, 0x4

    .line 229
    .line 230
    if-eqz v0, :cond_e

    .line 231
    .line 232
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 233
    .line 234
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    check-cast v0, Lbc/g;

    .line 239
    .line 240
    iget-object v0, v0, Lbc/g;->u:Lg8/a;

    .line 241
    .line 242
    and-int/lit16 v2, v2, -0x381

    .line 243
    .line 244
    move-object v6, v0

    .line 245
    goto :goto_9

    .line 246
    :goto_b
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 247
    .line 248
    .line 249
    sget-object v1, LS/e;->a:LS/e$k;

    .line 250
    .line 251
    sget-object v2, LO0/c$a;->j:LO0/e$b;

    .line 252
    .line 253
    const/4 v3, 0x0

    .line 254
    invoke-static {v1, v2, v10, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    iget-wide v2, v10, Lz0/q;->T:J

    .line 259
    .line 260
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-static {v0, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 273
    .line 274
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 278
    .line 279
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 280
    .line 281
    .line 282
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 283
    .line 284
    if-eqz v12, :cond_12

    .line 285
    .line 286
    invoke-virtual {v10, v11}, Lz0/q;->H(Loi/a;)V

    .line 287
    .line 288
    .line 289
    goto :goto_c

    .line 290
    :cond_12
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 291
    .line 292
    .line 293
    :goto_c
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 294
    .line 295
    invoke-static {v1, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 296
    .line 297
    .line 298
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 299
    .line 300
    invoke-static {v3, v1, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 301
    .line 302
    .line 303
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 308
    .line 309
    invoke-static {v10, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 310
    .line 311
    .line 312
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 313
    .line 314
    invoke-static {v10, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 315
    .line 316
    .line 317
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 318
    .line 319
    invoke-static {v4, v1, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 320
    .line 321
    .line 322
    const/high16 v1, 0x3f800000    # 1.0f

    .line 323
    .line 324
    float-to-double v2, v1

    .line 325
    const-wide/16 v17, 0x0

    .line 326
    .line 327
    cmpl-double v2, v2, v17

    .line 328
    .line 329
    const-string v19, "invalid weight; must be greater than zero"

    .line 330
    .line 331
    if-lez v2, :cond_13

    .line 332
    .line 333
    goto :goto_d

    .line 334
    :cond_13
    invoke-static/range {v19 .. v19}, LT/a;->a(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    :goto_d
    new-instance v2, LS/x0;

    .line 338
    .line 339
    const v20, 0x7f7fffff    # Float.MAX_VALUE

    .line 340
    .line 341
    .line 342
    cmpl-float v3, v1, v20

    .line 343
    .line 344
    if-lez v3, :cond_14

    .line 345
    .line 346
    move/from16 v3, v20

    .line 347
    .line 348
    goto :goto_e

    .line 349
    :cond_14
    move v3, v1

    .line 350
    :goto_e
    const/4 v4, 0x1

    .line 351
    invoke-direct {v2, v3, v4}, LS/x0;-><init>(FZ)V

    .line 352
    .line 353
    .line 354
    invoke-static/range {p6 .. p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    shr-int/lit8 v11, v16, 0x9

    .line 359
    .line 360
    and-int/lit8 v11, v11, 0xe

    .line 361
    .line 362
    shr-int/lit8 v12, v16, 0x12

    .line 363
    .line 364
    and-int/lit8 v12, v12, 0x70

    .line 365
    .line 366
    or-int/2addr v11, v12

    .line 367
    or-int/lit16 v11, v11, 0xc00

    .line 368
    .line 369
    shl-int/lit8 v12, v16, 0xc

    .line 370
    .line 371
    const/high16 v21, 0x70000

    .line 372
    .line 373
    and-int v21, v12, v21

    .line 374
    .line 375
    or-int v11, v11, v21

    .line 376
    .line 377
    const/high16 v22, 0x380000

    .line 378
    .line 379
    and-int v22, v12, v22

    .line 380
    .line 381
    or-int v11, v11, v22

    .line 382
    .line 383
    move v12, v4

    .line 384
    const-wide/16 v4, 0x0

    .line 385
    .line 386
    const/4 v9, 0x0

    .line 387
    move/from16 v23, v12

    .line 388
    .line 389
    const/16 v12, 0x90

    .line 390
    .line 391
    move-object/from16 v23, v0

    .line 392
    .line 393
    move v13, v1

    .line 394
    move-object/from16 v0, p4

    .line 395
    .line 396
    move-object/from16 v1, p8

    .line 397
    .line 398
    invoke-static/range {v0 .. v12}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 399
    .line 400
    .line 401
    sget v0, LSb/b6;->a:F

    .line 402
    .line 403
    invoke-static {v15, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-static {v0, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 408
    .line 409
    .line 410
    float-to-double v0, v13

    .line 411
    cmpl-double v0, v0, v17

    .line 412
    .line 413
    if-lez v0, :cond_15

    .line 414
    .line 415
    goto :goto_f

    .line 416
    :cond_15
    invoke-static/range {v19 .. v19}, LT/a;->a(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    :goto_f
    new-instance v2, LS/x0;

    .line 420
    .line 421
    cmpl-float v0, v13, v20

    .line 422
    .line 423
    if-lez v0, :cond_16

    .line 424
    .line 425
    move/from16 v1, v20

    .line 426
    .line 427
    :goto_10
    const/4 v13, 0x1

    .line 428
    goto :goto_11

    .line 429
    :cond_16
    move v1, v13

    .line 430
    goto :goto_10

    .line 431
    :goto_11
    invoke-direct {v2, v1, v13}, LS/x0;-><init>(FZ)V

    .line 432
    .line 433
    .line 434
    invoke-static/range {p7 .. p7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    shr-int/lit8 v0, v16, 0xc

    .line 439
    .line 440
    and-int/lit8 v0, v0, 0xe

    .line 441
    .line 442
    shr-int/lit8 v1, v16, 0x15

    .line 443
    .line 444
    and-int/lit8 v1, v1, 0x70

    .line 445
    .line 446
    or-int/2addr v0, v1

    .line 447
    or-int/lit16 v0, v0, 0xc00

    .line 448
    .line 449
    or-int v0, v0, v21

    .line 450
    .line 451
    or-int v11, v0, v22

    .line 452
    .line 453
    const-wide/16 v4, 0x0

    .line 454
    .line 455
    const/4 v9, 0x0

    .line 456
    const/16 v12, 0x90

    .line 457
    .line 458
    move-object/from16 v0, p5

    .line 459
    .line 460
    move-object v1, v14

    .line 461
    invoke-static/range {v0 .. v12}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v10, v13}, Lz0/q;->Y(Z)V

    .line 465
    .line 466
    .line 467
    move-wide v2, v6

    .line 468
    move-object v4, v8

    .line 469
    move-object/from16 v1, v23

    .line 470
    .line 471
    :goto_12
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 472
    .line 473
    .line 474
    move-result-object v13

    .line 475
    if-eqz v13, :cond_17

    .line 476
    .line 477
    new-instance v0, LSb/Y5;

    .line 478
    .line 479
    move-object/from16 v5, p4

    .line 480
    .line 481
    move-object/from16 v6, p5

    .line 482
    .line 483
    move/from16 v7, p6

    .line 484
    .line 485
    move/from16 v8, p7

    .line 486
    .line 487
    move-object/from16 v9, p8

    .line 488
    .line 489
    move-object/from16 v10, p9

    .line 490
    .line 491
    move/from16 v11, p11

    .line 492
    .line 493
    move/from16 v12, p12

    .line 494
    .line 495
    invoke-direct/range {v0 .. v12}, LSb/Y5;-><init>(LO0/i;JLg8/a;Ljava/lang/String;Ljava/lang/String;IILoi/a;Loi/a;II)V

    .line 496
    .line 497
    .line 498
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 499
    .line 500
    :cond_17
    return-void
.end method
