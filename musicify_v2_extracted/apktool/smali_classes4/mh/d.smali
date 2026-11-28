.class public final Lmh/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX0/c;Lmh/k;FJJ)LY0/e;
    .locals 2

    .line 1
    const-string v0, "node"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3, p4, p2}, LU0/f;->f(JF)J

    .line 7
    .line 8
    .line 9
    move-result-wide p3

    .line 10
    invoke-static {p3, p4}, LO1/m;->a(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p3

    .line 14
    const/16 v0, 0x20

    .line 15
    .line 16
    shr-long v0, p3, v0

    .line 17
    .line 18
    long-to-int v0, v0

    .line 19
    if-lez v0, :cond_1

    .line 20
    .line 21
    const-wide v0, 0xffffffffL

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    and-long/2addr v0, p3

    .line 27
    long-to-int v0, v0

    .line 28
    if-gtz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object v0, Lp1/o0;->g:Lz0/E1;

    .line 32
    .line 33
    invoke-static {p1, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, LV0/I;

    .line 38
    .line 39
    invoke-interface {v0}, LV0/I;->c()LY0/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lmh/c;

    .line 44
    .line 45
    invoke-direct {v1, p1, p2, p5, p6}, Lmh/c;-><init>(Lmh/k;FJ)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, p3, p4, v0, v1}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 53
    return-object p0
.end method

.method public static final b(LX0/e;JJZLoi/l;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX0/e;",
            "JJZ",
            "Loi/l<",
            "-",
            "LX0/e;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p6

    .line 6
    .line 7
    const-string v4, "$this$drawScaledContent"

    .line 8
    .line 9
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1}, LX0/e;->c()J

    .line 13
    .line 14
    .line 15
    move-result-wide v4

    .line 16
    const/16 v6, 0x20

    .line 17
    .line 18
    shr-long/2addr v4, v6

    .line 19
    long-to-int v4, v4

    .line 20
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    shr-long v7, p3, v6

    .line 25
    .line 26
    long-to-int v5, v7

    .line 27
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    div-float/2addr v4, v5

    .line 32
    invoke-interface {v1}, LX0/e;->c()J

    .line 33
    .line 34
    .line 35
    move-result-wide v7

    .line 36
    const-wide v9, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long/2addr v7, v9

    .line 42
    long-to-int v5, v7

    .line 43
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    and-long v7, p3, v9

    .line 48
    .line 49
    long-to-int v7, v7

    .line 50
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    div-float/2addr v5, v7

    .line 55
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-interface {v1}, LX0/e;->c()J

    .line 60
    .line 61
    .line 62
    move-result-wide v7

    .line 63
    shr-long/2addr v7, v6

    .line 64
    long-to-int v5, v7

    .line 65
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 66
    .line 67
    .line 68
    move-result v14

    .line 69
    invoke-interface {v1}, LX0/e;->c()J

    .line 70
    .line 71
    .line 72
    move-result-wide v7

    .line 73
    and-long/2addr v7, v9

    .line 74
    long-to-int v5, v7

    .line 75
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    .line 77
    .line 78
    move-result v15

    .line 79
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v5}, LX0/a$b;->d()J

    .line 84
    .line 85
    .line 86
    move-result-wide v7

    .line 87
    invoke-virtual {v5}, LX0/a$b;->a()LV0/x;

    .line 88
    .line 89
    .line 90
    move-result-object v11

    .line 91
    invoke-interface {v11}, LV0/x;->save()V

    .line 92
    .line 93
    .line 94
    :try_start_0
    iget-object v11, v5, LX0/a$b;->a:LX0/b;

    .line 95
    .line 96
    if-eqz p5, :cond_0

    .line 97
    .line 98
    const/4 v13, 0x0

    .line 99
    const/16 v16, 0x1

    .line 100
    .line 101
    const/4 v12, 0x0

    .line 102
    invoke-virtual/range {v11 .. v16}, LX0/b;->g(FFFFI)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    goto/16 :goto_3

    .line 108
    .line 109
    :cond_0
    :goto_0
    const-wide v11, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    and-long v13, v2, v11

    .line 115
    .line 116
    xor-long/2addr v11, v13

    .line 117
    const-wide v13, 0x100000001L

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    sub-long/2addr v11, v13

    .line 123
    const-wide v13, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    and-long/2addr v11, v13

    .line 129
    const-wide/16 v13, 0x0

    .line 130
    .line 131
    cmp-long v11, v11, v13

    .line 132
    .line 133
    if-nez v11, :cond_1

    .line 134
    .line 135
    invoke-static {v2, v3, v13, v14}, LU0/c;->b(JJ)Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-nez v11, :cond_1

    .line 140
    .line 141
    shr-long v11, v2, v6

    .line 142
    .line 143
    long-to-int v6, v11

    .line 144
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    and-long/2addr v2, v9

    .line 149
    long-to-int v2, v2

    .line 150
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    iget-object v3, v3, LX0/a$b;->a:LX0/b;

    .line 159
    .line 160
    invoke-virtual {v3, v6, v2}, LX0/b;->a(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 161
    .line 162
    .line 163
    :try_start_1
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {v3}, LX0/a$b;->d()J

    .line 168
    .line 169
    .line 170
    move-result-wide v9

    .line 171
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-interface {v11}, LV0/x;->save()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 176
    .line 177
    .line 178
    :try_start_2
    iget-object v11, v3, LX0/a$b;->a:LX0/b;

    .line 179
    .line 180
    invoke-virtual {v11, v4, v4, v13, v14}, LX0/b;->b(FFJ)V

    .line 181
    .line 182
    .line 183
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 184
    .line 185
    .line 186
    :try_start_3
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-interface {v0}, LV0/x;->g()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v3, v9, v10}, LX0/a$b;->h(J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 194
    .line 195
    .line 196
    :try_start_4
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 201
    .line 202
    neg-float v1, v6

    .line 203
    neg-float v2, v2

    .line 204
    invoke-virtual {v0, v1, v2}, LX0/b;->a(FF)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :catchall_1
    move-exception v0

    .line 209
    goto :goto_1

    .line 210
    :catchall_2
    move-exception v0

    .line 211
    :try_start_5
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    invoke-interface {v4}, LV0/x;->g()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3, v9, v10}, LX0/a$b;->h(J)V

    .line 219
    .line 220
    .line 221
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 222
    :goto_1
    :try_start_6
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 227
    .line 228
    neg-float v3, v6

    .line 229
    neg-float v2, v2

    .line 230
    invoke-virtual {v1, v3, v2}, LX0/b;->a(FF)V

    .line 231
    .line 232
    .line 233
    throw v0

    .line 234
    :cond_1
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v2}, LX0/a$b;->d()J

    .line 239
    .line 240
    .line 241
    move-result-wide v9

    .line 242
    invoke-virtual {v2}, LX0/a$b;->a()LV0/x;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-interface {v3}, LV0/x;->save()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 247
    .line 248
    .line 249
    :try_start_7
    iget-object v3, v2, LX0/a$b;->a:LX0/b;

    .line 250
    .line 251
    invoke-virtual {v3, v4, v4, v13, v14}, LX0/b;->b(FFJ)V

    .line 252
    .line 253
    .line 254
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 255
    .line 256
    .line 257
    :try_start_8
    invoke-virtual {v2}, LX0/a$b;->a()LV0/x;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-interface {v0}, LV0/x;->g()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v2, v9, v10}, LX0/a$b;->h(J)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 265
    .line 266
    .line 267
    :goto_2
    invoke-static {v5, v7, v8}, LH/a;->i(LX0/a$b;J)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :catchall_3
    move-exception v0

    .line 272
    :try_start_9
    invoke-virtual {v2}, LX0/a$b;->a()LV0/x;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-interface {v1}, LV0/x;->g()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v2, v9, v10}, LX0/a$b;->h(J)V

    .line 280
    .line 281
    .line 282
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 283
    :goto_3
    invoke-static {v5, v7, v8}, LH/a;->i(LX0/a$b;J)V

    .line 284
    .line 285
    .line 286
    throw v0
.end method

.method public static final c(LX0/e;Lmh/z;Lo1/h;JJLV0/v;)V
    .locals 12

    .line 1
    const-string v0, "$this$drawScrim"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tint"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "node"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p1, Lmh/z;->c:LV0/v;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    if-eqz p7, :cond_0

    .line 21
    .line 22
    new-instance v0, Lmh/b;

    .line 23
    .line 24
    move-object v1, p0

    .line 25
    move-object v4, p1

    .line 26
    move-wide v2, p3

    .line 27
    move-object/from16 v5, p7

    .line 28
    .line 29
    invoke-direct/range {v0 .. v5}, Lmh/b;-><init>(LX0/e;JLmh/z;LV0/v;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2, v0}, Lg1/c;->m(Lo1/h;Loi/l;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-interface {p0}, LX0/e;->c()J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    const/4 v9, 0x0

    .line 41
    iget v10, p1, Lmh/z;->b:I

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/16 v11, 0x38

    .line 46
    .line 47
    move-object v1, p0

    .line 48
    move-wide v3, p3

    .line 49
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    if-eqz p7, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, LX0/e;->c()J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    new-instance v9, LV0/r;

    .line 60
    .line 61
    iget-wide v0, p1, Lmh/z;->a:J

    .line 62
    .line 63
    const/4 v2, 0x5

    .line 64
    invoke-direct {v9, v0, v1, v2}, LV0/r;-><init>(JI)V

    .line 65
    .line 66
    .line 67
    const/4 v8, 0x0

    .line 68
    const/4 v10, 0x0

    .line 69
    const/4 v7, 0x0

    .line 70
    const/16 v11, 0x58

    .line 71
    .line 72
    move-object v1, p0

    .line 73
    move-wide v3, p3

    .line 74
    move-object/from16 v2, p7

    .line 75
    .line 76
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    const/4 v8, 0x0

    .line 81
    iget v9, p1, Lmh/z;->b:I

    .line 82
    .line 83
    iget-wide v2, p1, Lmh/z;->a:J

    .line 84
    .line 85
    const-wide/16 v4, 0x0

    .line 86
    .line 87
    const/16 v10, 0x3a

    .line 88
    .line 89
    move-object v1, p0

    .line 90
    move-wide/from16 v6, p5

    .line 91
    .line 92
    invoke-static/range {v1 .. v10}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
