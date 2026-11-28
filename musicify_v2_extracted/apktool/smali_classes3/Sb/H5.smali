.class public final LSb/H5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:LSb/A5;

.field public final synthetic c:F


# direct methods
.method public constructor <init>(FLSb/A5;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/H5;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LSb/H5;->b:LSb/A5;

    .line 7
    .line 8
    iput p3, p0, LSb/H5;->c:F

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Ljava/util/List;LSb/L5;)Lm1/Z;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;",
            "LSb/L5;",
            ")",
            "Lm1/Z;"
        }
    .end annotation

    .line 1
    check-cast p0, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lm1/Z;

    .line 18
    .line 19
    invoke-static {v0}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-ne v1, p1, :cond_0

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 27
    .line 28
    const-string p1, "Collection contains no element matching the predicate."

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "$this$Layout"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "measurables"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v9, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x0

    .line 21
    const/16 v10, 0xa

    .line 22
    .line 23
    move-wide/from16 v4, p3

    .line 24
    .line 25
    invoke-static/range {v4 .. v10}, LO1/a;->a(JIIIII)J

    .line 26
    .line 27
    .line 28
    move-result-wide v11

    .line 29
    sget-object v3, LSb/L5;->Leading:LSb/L5;

    .line 30
    .line 31
    invoke-static {v2, v3}, LSb/H5;->a(Ljava/util/List;LSb/L5;)Lm1/Z;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v3, v11, v12}, Lm1/Z;->z(J)Lm1/y0;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    iget v5, v3, Lm1/y0;->a:I

    .line 44
    .line 45
    sub-int/2addr v4, v5

    .line 46
    const/4 v5, 0x0

    .line 47
    if-gez v4, :cond_0

    .line 48
    .line 49
    move v14, v5

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move v14, v4

    .line 52
    :goto_0
    sget-object v4, LSb/L5;->Trailing:LSb/L5;

    .line 53
    .line 54
    invoke-static {v2, v4}, LSb/H5;->a(Ljava/util/List;LSb/L5;)Lm1/Z;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const/4 v15, 0x0

    .line 59
    const/16 v16, 0x0

    .line 60
    .line 61
    const/4 v13, 0x0

    .line 62
    const/16 v17, 0xd

    .line 63
    .line 64
    invoke-static/range {v11 .. v17}, LO1/a;->a(JIIIII)J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    invoke-interface {v4, v6, v7}, Lm1/Z;->z(J)Lm1/y0;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    iget v7, v3, Lm1/y0;->a:I

    .line 77
    .line 78
    sub-int/2addr v6, v7

    .line 79
    iget v7, v4, Lm1/y0;->a:I

    .line 80
    .line 81
    sub-int/2addr v6, v7

    .line 82
    if-gez v6, :cond_1

    .line 83
    .line 84
    move v13, v5

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move v13, v6

    .line 87
    :goto_1
    sget-object v6, LSb/L5;->Main:LSb/L5;

    .line 88
    .line 89
    invoke-static {v2, v6}, LSb/H5;->a(Ljava/util/List;LSb/L5;)Lm1/Z;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    const/16 v17, 0xc

    .line 97
    .line 98
    move v14, v13

    .line 99
    invoke-static/range {v11 .. v17}, LO1/a;->a(JIIIII)J

    .line 100
    .line 101
    .line 102
    move-result-wide v7

    .line 103
    invoke-interface {v6, v7, v8}, Lm1/Z;->z(J)Lm1/y0;

    .line 104
    .line 105
    .line 106
    move-result-object v15

    .line 107
    iget v6, v0, LSb/H5;->a:F

    .line 108
    .line 109
    invoke-interface {v1, v6}, LO1/c;->x0(F)I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    sget-object v7, LSb/A5$b;->a:LSb/A5$b;

    .line 114
    .line 115
    iget-object v8, v0, LSb/H5;->b:LSb/A5;

    .line 116
    .line 117
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v7, :cond_3

    .line 122
    .line 123
    iget v7, v3, Lm1/y0;->a:I

    .line 124
    .line 125
    if-nez v7, :cond_2

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    move/from16 v22, v7

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_3
    sget-object v7, LSb/A5$a;->a:LSb/A5$a;

    .line 132
    .line 133
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-nez v7, :cond_5

    .line 138
    .line 139
    sget-object v7, LSb/A5$c;->a:LSb/A5$c;

    .line 140
    .line 141
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-eqz v7, :cond_4

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_4
    new-instance v0, Lai/n;

    .line 149
    .line 150
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 151
    .line 152
    .line 153
    throw v0

    .line 154
    :cond_5
    :goto_2
    move/from16 v22, v6

    .line 155
    .line 156
    :goto_3
    sget-object v7, LSb/A5$c;->a:LSb/A5$c;

    .line 157
    .line 158
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-eqz v7, :cond_6

    .line 163
    .line 164
    const/4 v0, 0x0

    .line 165
    goto :goto_6

    .line 166
    :cond_6
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    sub-int v7, v7, v22

    .line 171
    .line 172
    sub-int/2addr v7, v6

    .line 173
    if-gez v7, :cond_7

    .line 174
    .line 175
    move v7, v5

    .line 176
    :cond_7
    sget-object v6, LSb/L5;->Divider:LSb/L5;

    .line 177
    .line 178
    invoke-static {v2, v6}, LSb/H5;->a(Ljava/util/List;LSb/L5;)Lm1/Z;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    iget v0, v0, LSb/H5;->c:F

    .line 183
    .line 184
    invoke-interface {v1, v0}, LO1/c;->x0(F)I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    const/4 v6, 0x1

    .line 189
    if-ge v0, v6, :cond_8

    .line 190
    .line 191
    move v0, v6

    .line 192
    :cond_8
    if-ltz v7, :cond_9

    .line 193
    .line 194
    move v8, v6

    .line 195
    goto :goto_4

    .line 196
    :cond_9
    move v8, v5

    .line 197
    :goto_4
    if-ltz v0, :cond_a

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_a
    move v6, v5

    .line 201
    :goto_5
    and-int/2addr v6, v8

    .line 202
    if-nez v6, :cond_b

    .line 203
    .line 204
    const-string v6, "width and height must be >= 0"

    .line 205
    .line 206
    invoke-static {v6}, LO1/i;->a(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_b
    invoke-static {v7, v7, v0, v0}, LO1/b;->h(IIII)J

    .line 210
    .line 211
    .line 212
    move-result-wide v6

    .line 213
    invoke-interface {v2, v6, v7}, Lm1/Z;->z(J)Lm1/y0;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    :goto_6
    if-eqz v0, :cond_c

    .line 218
    .line 219
    iget v2, v0, Lm1/y0;->b:I

    .line 220
    .line 221
    move/from16 v23, v2

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_c
    move/from16 v23, v5

    .line 225
    .line 226
    :goto_7
    iget v2, v3, Lm1/y0;->b:I

    .line 227
    .line 228
    iget v6, v15, Lm1/y0;->b:I

    .line 229
    .line 230
    iget v7, v4, Lm1/y0;->b:I

    .line 231
    .line 232
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    add-int v2, v2, v23

    .line 241
    .line 242
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    invoke-static/range {p3 .. p4}, LO1/a;->g(J)I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    if-le v2, v6, :cond_d

    .line 255
    .line 256
    move/from16 v17, v6

    .line 257
    .line 258
    goto :goto_8

    .line 259
    :cond_d
    move/from16 v17, v2

    .line 260
    .line 261
    :goto_8
    sub-int v2, v17, v23

    .line 262
    .line 263
    iget v6, v15, Lm1/y0;->b:I

    .line 264
    .line 265
    sub-int/2addr v2, v6

    .line 266
    div-int/lit8 v2, v2, 0x2

    .line 267
    .line 268
    if-gez v2, :cond_e

    .line 269
    .line 270
    move/from16 v16, v5

    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_e
    move/from16 v16, v2

    .line 274
    .line 275
    :goto_9
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    new-instance v13, LSb/G5;

    .line 280
    .line 281
    move-wide/from16 v19, p3

    .line 282
    .line 283
    move-object/from16 v21, v0

    .line 284
    .line 285
    move-object v14, v3

    .line 286
    move-object/from16 v18, v4

    .line 287
    .line 288
    invoke-direct/range {v13 .. v23}, LSb/G5;-><init>(Lm1/y0;Lm1/y0;IILm1/y0;JLm1/y0;II)V

    .line 289
    .line 290
    .line 291
    move/from16 v6, v17

    .line 292
    .line 293
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 294
    .line 295
    invoke-interface {v1, v2, v6, v0, v13}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    return-object v0
.end method
