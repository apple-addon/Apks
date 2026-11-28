.class public final Lp1/v;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp1/v$a;
    }
.end annotation


# direct methods
.method public static final a(Lw1/y;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw1/y;->k()Lw1/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lw1/D;->i:Lw1/K;

    .line 6
    .line 7
    iget-object p0, p0, Lw1/q;->a:LF/K;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    xor-int/lit8 p0, p0, 0x1

    .line 14
    .line 15
    return p0
.end method

.method public static final b(Lw1/y;Landroid/content/res/Resources;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-static {p0}, Lp1/v;->f(Lw1/y;)Lz1/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-static {p0, p1}, Lp1/v;->e(Lw1/y;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    invoke-static {p0}, Lp1/v;->d(Lw1/y;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move p1, v2

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    :goto_1
    move p1, v1

    .line 47
    :goto_2
    invoke-static {p0}, Lw1/C;->c(Lw1/y;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_4

    .line 52
    .line 53
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 54
    .line 55
    iget-boolean v0, v0, Lw1/q;->c:Z

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Lw1/y;->o()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_4

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    :cond_3
    return v1

    .line 68
    :cond_4
    return v2
.end method

.method public static final c(Lo1/E;Loi/l;)Lo1/E;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/E;",
            "Loi/l<",
            "-",
            "Lo1/E;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lo1/E;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static final d(Lw1/y;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->J:Lw1/K;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ly1/a;

    .line 10
    .line 11
    sget-object v1, Lw1/D;->y:Lw1/K;

    .line 12
    .line 13
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 14
    .line 15
    invoke-static {p0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lw1/l;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    sget-object v3, Lw1/D;->I:Lw1/K;

    .line 28
    .line 29
    invoke-static {p0, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Ljava/lang/Boolean;

    .line 34
    .line 35
    if-eqz p0, :cond_3

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 p0, 0x4

    .line 41
    iget v1, v1, Lw1/l;->a:I

    .line 42
    .line 43
    if-ne v1, p0, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    :goto_1
    return v2

    .line 47
    :cond_3
    :goto_2
    return v0
.end method

.method public static final e(Lw1/y;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->b:Lw1/K;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lw1/D;->J:Lw1/K;

    .line 10
    .line 11
    iget-object v2, p0, Lw1/y;->d:Lw1/q;

    .line 12
    .line 13
    invoke-static {v2, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ly1/a;

    .line 18
    .line 19
    sget-object v3, Lw1/D;->y:Lw1/K;

    .line 20
    .line 21
    invoke-static {v2, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lw1/l;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    if-eqz v1, :cond_5

    .line 29
    .line 30
    sget-object v5, Lp1/v$a;->a:[I

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    aget v1, v5, v1

    .line 37
    .line 38
    const/4 v5, 0x2

    .line 39
    if-eq v1, v4, :cond_3

    .line 40
    .line 41
    if-eq v1, v5, :cond_1

    .line 42
    .line 43
    const/4 v5, 0x3

    .line 44
    if-ne v1, v5, :cond_0

    .line 45
    .line 46
    if-nez v0, :cond_5

    .line 47
    .line 48
    const v0, 0x7f1405b2

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance p0, Lai/n;

    .line 57
    .line 58
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_1
    if-nez v3, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    iget v1, v3, Lw1/l;->a:I

    .line 66
    .line 67
    if-ne v1, v5, :cond_5

    .line 68
    .line 69
    if-nez v0, :cond_5

    .line 70
    .line 71
    const v0, 0x7f140ace

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    if-nez v3, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    iget v1, v3, Lw1/l;->a:I

    .line 83
    .line 84
    if-ne v1, v5, :cond_5

    .line 85
    .line 86
    if-nez v0, :cond_5

    .line 87
    .line 88
    const v0, 0x7f140acf

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :cond_5
    :goto_0
    sget-object v1, Lw1/D;->I:Lw1/K;

    .line 96
    .line 97
    invoke-static {v2, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Ljava/lang/Boolean;

    .line 102
    .line 103
    if-eqz v1, :cond_9

    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v3, :cond_6

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_6
    const/4 v5, 0x4

    .line 113
    iget v3, v3, Lw1/l;->a:I

    .line 114
    .line 115
    if-ne v3, v5, :cond_7

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_7
    :goto_1
    if-nez v0, :cond_9

    .line 119
    .line 120
    if-eqz v1, :cond_8

    .line 121
    .line 122
    const v0, 0x7f140910

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    goto :goto_2

    .line 130
    :cond_8
    const v0, 0x7f140798

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    :cond_9
    :goto_2
    sget-object v1, Lw1/D;->c:Lw1/K;

    .line 138
    .line 139
    invoke-static {v2, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Lw1/k;

    .line 144
    .line 145
    if-eqz v1, :cond_10

    .line 146
    .line 147
    sget-object v3, Lw1/k;->d:Lw1/k;

    .line 148
    .line 149
    if-eq v1, v3, :cond_f

    .line 150
    .line 151
    if-nez v0, :cond_10

    .line 152
    .line 153
    iget-object v0, v1, Lw1/k;->b:Lui/a;

    .line 154
    .line 155
    iget v3, v0, Lui/a;->b:F

    .line 156
    .line 157
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    iget v5, v0, Lui/a;->a:F

    .line 166
    .line 167
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    sub-float/2addr v3, v6

    .line 176
    const/4 v6, 0x0

    .line 177
    cmpg-float v3, v3, v6

    .line 178
    .line 179
    if-nez v3, :cond_a

    .line 180
    .line 181
    move v1, v6

    .line 182
    goto :goto_3

    .line 183
    :cond_a
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    iget v1, v1, Lw1/k;->a:F

    .line 192
    .line 193
    sub-float/2addr v1, v3

    .line 194
    iget v0, v0, Lui/a;->b:F

    .line 195
    .line 196
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    sub-float/2addr v0, v3

    .line 213
    div-float/2addr v1, v0

    .line 214
    :goto_3
    cmpg-float v0, v1, v6

    .line 215
    .line 216
    if-gez v0, :cond_b

    .line 217
    .line 218
    move v1, v6

    .line 219
    :cond_b
    const/high16 v0, 0x3f800000    # 1.0f

    .line 220
    .line 221
    cmpl-float v3, v1, v0

    .line 222
    .line 223
    if-lez v3, :cond_c

    .line 224
    .line 225
    move v1, v0

    .line 226
    :cond_c
    cmpg-float v3, v1, v6

    .line 227
    .line 228
    if-nez v3, :cond_d

    .line 229
    .line 230
    const/4 v0, 0x0

    .line 231
    goto :goto_4

    .line 232
    :cond_d
    cmpg-float v0, v1, v0

    .line 233
    .line 234
    const/16 v3, 0x64

    .line 235
    .line 236
    if-nez v0, :cond_e

    .line 237
    .line 238
    move v0, v3

    .line 239
    goto :goto_4

    .line 240
    :cond_e
    int-to-float v0, v3

    .line 241
    mul-float/2addr v1, v0

    .line 242
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    const/16 v1, 0x63

    .line 247
    .line 248
    invoke-static {v0, v4, v1}, Lui/j;->h(III)I

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    :goto_4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    const v1, 0x7f140b1a

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1, v1, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    goto :goto_5

    .line 268
    :cond_f
    if-nez v0, :cond_10

    .line 269
    .line 270
    const v0, 0x7f1405b1

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    :cond_10
    :goto_5
    sget-object v1, Lw1/D;->F:Lw1/K;

    .line 278
    .line 279
    iget-object v3, v2, Lw1/q;->a:LF/K;

    .line 280
    .line 281
    invoke-virtual {v3, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v3

    .line 285
    if-eqz v3, :cond_15

    .line 286
    .line 287
    new-instance v0, Lw1/y;

    .line 288
    .line 289
    iget-object v3, p0, Lw1/y;->a:LO0/i$c;

    .line 290
    .line 291
    iget-object p0, p0, Lw1/y;->c:Lo1/E;

    .line 292
    .line 293
    invoke-direct {v0, v3, v4, p0, v2}, Lw1/y;-><init>(LO0/i$c;ZLo1/E;Lw1/q;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0}, Lw1/y;->k()Lw1/q;

    .line 297
    .line 298
    .line 299
    move-result-object p0

    .line 300
    sget-object v0, Lw1/D;->a:Lw1/K;

    .line 301
    .line 302
    invoke-static {p0, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    check-cast v0, Ljava/util/Collection;

    .line 307
    .line 308
    if-eqz v0, :cond_11

    .line 309
    .line 310
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    if-eqz v0, :cond_13

    .line 315
    .line 316
    :cond_11
    sget-object v0, Lw1/D;->B:Lw1/K;

    .line 317
    .line 318
    invoke-static {p0, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    check-cast v0, Ljava/util/Collection;

    .line 323
    .line 324
    if-eqz v0, :cond_12

    .line 325
    .line 326
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_13

    .line 331
    .line 332
    :cond_12
    invoke-static {p0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    check-cast p0, Ljava/lang/CharSequence;

    .line 337
    .line 338
    if-eqz p0, :cond_14

    .line 339
    .line 340
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 341
    .line 342
    .line 343
    move-result p0

    .line 344
    if-nez p0, :cond_13

    .line 345
    .line 346
    goto :goto_7

    .line 347
    :cond_13
    const/4 p0, 0x0

    .line 348
    :goto_6
    move-object v0, p0

    .line 349
    goto :goto_8

    .line 350
    :cond_14
    :goto_7
    const p0, 0x7f140acd

    .line 351
    .line 352
    .line 353
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    goto :goto_6

    .line 358
    :cond_15
    :goto_8
    check-cast v0, Ljava/lang/String;

    .line 359
    .line 360
    return-object v0
.end method

.method public static final f(Lw1/y;)Lz1/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 4
    .line 5
    sget-object v1, Lw1/D;->F:Lw1/K;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lz1/c;

    .line 12
    .line 13
    sget-object v1, Lw1/D;->B:Lw1/K;

    .line 14
    .line 15
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 16
    .line 17
    invoke-static {p0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/util/List;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lz1/c;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    :goto_0
    if-nez v0, :cond_1

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    return-object v0
.end method
