.class public final LH/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final a:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/r<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/l;->a:LH/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final g(Lm1/v;Ljava/util/List;I)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lm1/u;

    .line 15
    .line 16
    invoke-interface {p0, p3}, Lm1/u;->v(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-gt v1, v0, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lm1/u;

    .line 36
    .line 37
    invoke-interface {v2, p3}, Lm1/u;->v(I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2, p0}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-lez v3, :cond_1

    .line 50
    .line 51
    move-object p0, v2

    .line 52
    :cond_1
    if-eq v1, v0, :cond_2

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_3
    return p1
.end method

.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 21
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
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-wide/from16 v2, p3

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v5

    .line 12
    new-array v6, v5, [Lm1/y0;

    .line 13
    .line 14
    move-object v7, v1

    .line 15
    check-cast v7, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v8

    .line 21
    const-wide/16 v9, 0x0

    .line 22
    .line 23
    const/4 v12, 0x0

    .line 24
    :goto_0
    const/16 v15, 0x20

    .line 25
    .line 26
    const/16 v16, 0x0

    .line 27
    .line 28
    if-ge v12, v8, :cond_2

    .line 29
    .line 30
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v17

    .line 34
    const/16 v18, 0x0

    .line 35
    .line 36
    move-object/from16 v11, v17

    .line 37
    .line 38
    check-cast v11, Lm1/Z;

    .line 39
    .line 40
    const-wide v19, 0xffffffffL

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    invoke-interface {v11}, Lm1/u;->d()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v13

    .line 49
    instance-of v14, v13, LH/r$a;

    .line 50
    .line 51
    if-eqz v14, :cond_0

    .line 52
    .line 53
    move-object/from16 v16, v13

    .line 54
    .line 55
    check-cast v16, LH/r$a;

    .line 56
    .line 57
    :cond_0
    move-object/from16 v13, v16

    .line 58
    .line 59
    if-eqz v13, :cond_1

    .line 60
    .line 61
    iget-object v13, v13, LH/r$a;->a:Lz0/C0;

    .line 62
    .line 63
    invoke-virtual {v13}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    check-cast v13, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v13

    .line 73
    if-ne v13, v4, :cond_1

    .line 74
    .line 75
    invoke-interface {v11, v2, v3}, Lm1/Z;->z(J)Lm1/y0;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    iget v10, v9, Lm1/y0;->a:I

    .line 80
    .line 81
    iget v11, v9, Lm1/y0;->b:I

    .line 82
    .line 83
    int-to-long v13, v10

    .line 84
    shl-long/2addr v13, v15

    .line 85
    int-to-long v10, v11

    .line 86
    and-long v10, v10, v19

    .line 87
    .line 88
    or-long/2addr v10, v13

    .line 89
    sget-object v13, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    aput-object v9, v6, v12

    .line 92
    .line 93
    move-wide v9, v10

    .line 94
    :cond_1
    add-int/2addr v12, v4

    .line 95
    goto :goto_0

    .line 96
    :cond_2
    const/16 v18, 0x0

    .line 97
    .line 98
    const-wide v19, 0xffffffffL

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    move/from16 v8, v18

    .line 108
    .line 109
    :goto_1
    if-ge v8, v7, :cond_4

    .line 110
    .line 111
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    check-cast v11, Lm1/Z;

    .line 116
    .line 117
    aget-object v12, v6, v8

    .line 118
    .line 119
    if-nez v12, :cond_3

    .line 120
    .line 121
    invoke-interface {v11, v2, v3}, Lm1/Z;->z(J)Lm1/y0;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    aput-object v11, v6, v8

    .line 126
    .line 127
    :cond_3
    add-int/2addr v8, v4

    .line 128
    goto :goto_1

    .line 129
    :cond_4
    invoke-interface/range {p1 .. p1}, Lm1/v;->k0()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_5

    .line 134
    .line 135
    shr-long v1, v9, v15

    .line 136
    .line 137
    long-to-int v1, v1

    .line 138
    goto :goto_6

    .line 139
    :cond_5
    if-nez v5, :cond_6

    .line 140
    .line 141
    move-object/from16 v1, v16

    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_6
    aget-object v1, v6, v18

    .line 145
    .line 146
    add-int/lit8 v2, v5, -0x1

    .line 147
    .line 148
    if-nez v2, :cond_7

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_7
    if-eqz v1, :cond_8

    .line 152
    .line 153
    iget v3, v1, Lm1/y0;->a:I

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_8
    move/from16 v3, v18

    .line 157
    .line 158
    :goto_2
    if-gt v4, v2, :cond_b

    .line 159
    .line 160
    move v7, v4

    .line 161
    :goto_3
    aget-object v8, v6, v7

    .line 162
    .line 163
    if-eqz v8, :cond_9

    .line 164
    .line 165
    iget v11, v8, Lm1/y0;->a:I

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_9
    move/from16 v11, v18

    .line 169
    .line 170
    :goto_4
    if-ge v3, v11, :cond_a

    .line 171
    .line 172
    move-object v1, v8

    .line 173
    move v3, v11

    .line 174
    :cond_a
    if-eq v7, v2, :cond_b

    .line 175
    .line 176
    add-int/2addr v7, v4

    .line 177
    goto :goto_3

    .line 178
    :cond_b
    :goto_5
    if-eqz v1, :cond_c

    .line 179
    .line 180
    iget v1, v1, Lm1/y0;->a:I

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_c
    move/from16 v1, v18

    .line 184
    .line 185
    :goto_6
    invoke-interface/range {p1 .. p1}, Lm1/v;->k0()Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    if-eqz v2, :cond_d

    .line 190
    .line 191
    and-long v2, v9, v19

    .line 192
    .line 193
    long-to-int v11, v2

    .line 194
    goto :goto_c

    .line 195
    :cond_d
    if-nez v5, :cond_e

    .line 196
    .line 197
    :goto_7
    move-object/from16 v2, v16

    .line 198
    .line 199
    goto :goto_b

    .line 200
    :cond_e
    aget-object v2, v6, v18

    .line 201
    .line 202
    sub-int/2addr v5, v4

    .line 203
    if-nez v5, :cond_f

    .line 204
    .line 205
    goto :goto_b

    .line 206
    :cond_f
    if-eqz v2, :cond_10

    .line 207
    .line 208
    iget v3, v2, Lm1/y0;->b:I

    .line 209
    .line 210
    goto :goto_8

    .line 211
    :cond_10
    move/from16 v3, v18

    .line 212
    .line 213
    :goto_8
    if-gt v4, v5, :cond_13

    .line 214
    .line 215
    move v7, v4

    .line 216
    :goto_9
    aget-object v8, v6, v7

    .line 217
    .line 218
    if-eqz v8, :cond_11

    .line 219
    .line 220
    iget v9, v8, Lm1/y0;->b:I

    .line 221
    .line 222
    goto :goto_a

    .line 223
    :cond_11
    move/from16 v9, v18

    .line 224
    .line 225
    :goto_a
    if-ge v3, v9, :cond_12

    .line 226
    .line 227
    move-object v2, v8

    .line 228
    move v3, v9

    .line 229
    :cond_12
    if-eq v7, v5, :cond_13

    .line 230
    .line 231
    add-int/2addr v7, v4

    .line 232
    goto :goto_9

    .line 233
    :cond_13
    move-object/from16 v16, v2

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :goto_b
    if-eqz v2, :cond_14

    .line 237
    .line 238
    iget v11, v2, Lm1/y0;->b:I

    .line 239
    .line 240
    goto :goto_c

    .line 241
    :cond_14
    move/from16 v11, v18

    .line 242
    .line 243
    :goto_c
    invoke-interface/range {p1 .. p1}, Lm1/v;->k0()Z

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    if-nez v2, :cond_15

    .line 248
    .line 249
    int-to-long v2, v1

    .line 250
    shl-long/2addr v2, v15

    .line 251
    int-to-long v4, v11

    .line 252
    and-long v4, v4, v19

    .line 253
    .line 254
    or-long/2addr v2, v4

    .line 255
    iget-object v4, v0, LH/l;->a:LH/r;

    .line 256
    .line 257
    new-instance v5, LO1/l;

    .line 258
    .line 259
    invoke-direct {v5, v2, v3}, LO1/l;-><init>(J)V

    .line 260
    .line 261
    .line 262
    iget-object v2, v4, LH/r;->d:Lz0/C0;

    .line 263
    .line 264
    invoke-virtual {v2, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :cond_15
    new-instance v2, LH/l$a;

    .line 268
    .line 269
    invoke-direct {v2, v6, v0, v1, v11}, LH/l$a;-><init>([Lm1/y0;LH/l;II)V

    .line 270
    .line 271
    .line 272
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 273
    .line 274
    move-object/from16 v3, p1

    .line 275
    .line 276
    invoke-interface {v3, v1, v11, v0, v2}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    return-object v0
.end method

.method public final j(Lm1/v;Ljava/util/List;I)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lm1/u;

    .line 15
    .line 16
    invoke-interface {p0, p3}, Lm1/u;->o(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-gt v1, v0, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lm1/u;

    .line 36
    .line 37
    invoke-interface {v2, p3}, Lm1/u;->o(I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2, p0}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-lez v3, :cond_1

    .line 50
    .line 51
    move-object p0, v2

    .line 52
    :cond_1
    if-eq v1, v0, :cond_2

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_3
    return p1
.end method

.method public final k(Lm1/v;Ljava/util/List;I)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lm1/u;

    .line 15
    .line 16
    invoke-interface {p0, p3}, Lm1/u;->f(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-gt v1, v0, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lm1/u;

    .line 36
    .line 37
    invoke-interface {v2, p3}, Lm1/u;->f(I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2, p0}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-lez v3, :cond_1

    .line 50
    .line 51
    move-object p0, v2

    .line 52
    :cond_1
    if-eq v1, v0, :cond_2

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_3
    return p1
.end method

.method public final l(Lm1/v;Ljava/util/List;I)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lm1/u;

    .line 15
    .line 16
    invoke-interface {p0, p3}, Lm1/u;->x(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-gt v1, v0, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lm1/u;

    .line 36
    .line 37
    invoke-interface {v2, p3}, Lm1/u;->x(I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2, p0}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-lez v3, :cond_1

    .line 50
    .line 51
    move-object p0, v2

    .line 52
    :cond_1
    if-eq v1, v0, :cond_2

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_3
    return p1
.end method
