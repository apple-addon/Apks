.class public final Lq0/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 14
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
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Ljava/util/Collection;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    const-string v4, "Collection contains no element matching the predicate."

    .line 13
    .line 14
    if-ge v3, v1, :cond_9

    .line 15
    .line 16
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    check-cast v5, Lm1/Z;

    .line 21
    .line 22
    invoke-static {v5}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const-string v7, "action"

    .line 27
    .line 28
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_8

    .line 33
    .line 34
    move-wide/from16 v7, p3

    .line 35
    .line 36
    invoke-interface {v5, v7, v8}, Lm1/Z;->z(J)Lm1/y0;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v7, v8}, LO1/a;->h(J)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    iget v5, v1, Lm1/y0;->a:I

    .line 45
    .line 46
    sub-int/2addr v3, v5

    .line 47
    sget v5, Lq0/W0;->e:F

    .line 48
    .line 49
    invoke-interface {p1, v5}, LO1/c;->x0(F)I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    sub-int/2addr v3, v5

    .line 54
    invoke-static {v7, v8}, LO1/a;->j(J)I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-ge v3, v5, :cond_0

    .line 59
    .line 60
    move v10, v5

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    move v10, v3

    .line 63
    :goto_1
    move-object v3, v0

    .line 64
    check-cast v3, Ljava/util/Collection;

    .line 65
    .line 66
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    move v5, v2

    .line 71
    :goto_2
    if-ge v5, v3, :cond_7

    .line 72
    .line 73
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Lm1/Z;

    .line 78
    .line 79
    invoke-static {v6}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v9

    .line 83
    const-string v11, "text"

    .line 84
    .line 85
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_6

    .line 90
    .line 91
    const/4 v11, 0x0

    .line 92
    const/4 v12, 0x0

    .line 93
    const/4 v9, 0x0

    .line 94
    const/16 v13, 0x9

    .line 95
    .line 96
    invoke-static/range {v7 .. v13}, LO1/a;->a(JIIIII)J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    invoke-interface {v6, v3, v4}, Lm1/Z;->z(J)Lm1/y0;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    sget-object v0, Lm1/b;->a:Lm1/o;

    .line 105
    .line 106
    invoke-interface {v7, v0}, Lm1/e0;->h(Lm1/a;)I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    sget-object v4, Lm1/b;->b:Lm1/o;

    .line 111
    .line 112
    invoke-interface {v7, v4}, Lm1/e0;->h(Lm1/a;)I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    const/4 v5, 0x1

    .line 117
    const/high16 v6, -0x80000000

    .line 118
    .line 119
    if-eq v3, v6, :cond_1

    .line 120
    .line 121
    if-eq v4, v6, :cond_1

    .line 122
    .line 123
    move v8, v5

    .line 124
    goto :goto_3

    .line 125
    :cond_1
    move v8, v2

    .line 126
    :goto_3
    if-eq v3, v4, :cond_3

    .line 127
    .line 128
    if-nez v8, :cond_2

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_2
    move v5, v2

    .line 132
    :cond_3
    :goto_4
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    iget v8, v1, Lm1/y0;->a:I

    .line 137
    .line 138
    sub-int v10, v4, v8

    .line 139
    .line 140
    if-eqz v5, :cond_5

    .line 141
    .line 142
    sget v4, Lq0/W0;->f:F

    .line 143
    .line 144
    invoke-interface {p1, v4}, LO1/c;->x0(F)I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    iget v5, v1, Lm1/y0;->b:I

    .line 149
    .line 150
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    iget v5, v7, Lm1/y0;->b:I

    .line 155
    .line 156
    sub-int v5, v4, v5

    .line 157
    .line 158
    div-int/lit8 v5, v5, 0x2

    .line 159
    .line 160
    invoke-interface {v1, v0}, Lm1/e0;->h(Lm1/a;)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eq v0, v6, :cond_4

    .line 165
    .line 166
    add-int/2addr v3, v5

    .line 167
    sub-int v2, v3, v0

    .line 168
    .line 169
    :cond_4
    :goto_5
    move v11, v2

    .line 170
    move v8, v5

    .line 171
    goto :goto_6

    .line 172
    :cond_5
    sget v0, Lq0/W0;->a:F

    .line 173
    .line 174
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    sub-int v5, v0, v3

    .line 179
    .line 180
    sget v0, Lq0/W0;->g:F

    .line 181
    .line 182
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    iget v2, v7, Lm1/y0;->b:I

    .line 187
    .line 188
    add-int/2addr v2, v5

    .line 189
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    iget v0, v1, Lm1/y0;->b:I

    .line 194
    .line 195
    sub-int v0, v4, v0

    .line 196
    .line 197
    div-int/lit8 v2, v0, 0x2

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :goto_6
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    new-instance v6, Lq0/S0;

    .line 205
    .line 206
    move-object v9, v1

    .line 207
    invoke-direct/range {v6 .. v11}, Lq0/S0;-><init>(Lm1/y0;ILm1/y0;II)V

    .line 208
    .line 209
    .line 210
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 211
    .line 212
    invoke-interface {p1, v0, v4, v1, v6}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    return-object p0

    .line 217
    :cond_6
    move-object v9, v1

    .line 218
    add-int/lit8 v5, v5, 0x1

    .line 219
    .line 220
    move-wide/from16 v7, p3

    .line 221
    .line 222
    goto/16 :goto_2

    .line 223
    .line 224
    :cond_7
    invoke-static {v4}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 225
    .line 226
    .line 227
    new-instance p0, Lai/h;

    .line 228
    .line 229
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 230
    .line 231
    .line 232
    throw p0

    .line 233
    :cond_8
    add-int/lit8 v3, v3, 0x1

    .line 234
    .line 235
    goto/16 :goto_0

    .line 236
    .line 237
    :cond_9
    invoke-static {v4}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 238
    .line 239
    .line 240
    new-instance p0, Lai/h;

    .line 241
    .line 242
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 243
    .line 244
    .line 245
    throw p0
.end method
