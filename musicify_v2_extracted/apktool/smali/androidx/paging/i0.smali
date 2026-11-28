.class public final Landroidx/paging/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/i0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        "T::TR;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LT4/y0;

.field public final b:LT4/m0;

.field public final c:Ljava/util/ArrayList;

.field public d:Z

.field public e:Z

.field public final f:Landroidx/paging/B;

.field public g:Landroidx/paging/y;

.field public h:I

.field public i:I

.field public j:Z

.field public k:Z


# direct methods
.method public constructor <init>(LT4/y0;LT4/m0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/paging/i0;->a:LT4/y0;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/paging/i0;->b:LT4/m0;

    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance p1, Landroidx/paging/B;

    .line 16
    .line 17
    invoke-direct {p1}, Landroidx/paging/B;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Landroidx/paging/i0;->f:Landroidx/paging/B;

    .line 21
    .line 22
    return-void
.end method

.method public static d(Landroidx/paging/n0;)Landroidx/paging/n0;
    .locals 5

    .line 1
    new-instance v0, Landroidx/paging/n0;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Ljava/lang/Number;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x0

    .line 37
    :goto_0
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-static {v3}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/lang/Number;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    :goto_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    filled-new-array {v4, v1}, [Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget v3, p0, Landroidx/paging/n0;->c:I

    .line 71
    .line 72
    iget-object p0, p0, Landroidx/paging/n0;->a:[I

    .line 73
    .line 74
    invoke-direct {v0, p0, v2, v3, v1}, Landroidx/paging/n0;-><init>([ILjava/util/List;ILjava/util/List;)V

    .line 75
    .line 76
    .line 77
    return-object v0
.end method


# virtual methods
.method public final a(Landroidx/paging/C;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, LT4/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LT4/k0;

    .line 7
    .line 8
    iget v1, v0, LT4/k0;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LT4/k0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/k0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LT4/k0;-><init>(Landroidx/paging/i0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LT4/k0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/k0;->d:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, LT4/k0;->a:Landroidx/paging/i0;

    .line 43
    .line 44
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LT4/k0;->a:Landroidx/paging/i0;

    .line 58
    .line 59
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_7

    .line 63
    .line 64
    :cond_3
    iget-object p0, v0, LT4/k0;->a:Landroidx/paging/i0;

    .line 65
    .line 66
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    instance-of p2, p1, Landroidx/paging/C$b;

    .line 74
    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    check-cast p1, Landroidx/paging/C$b;

    .line 78
    .line 79
    iput-object p0, v0, LT4/k0;->a:Landroidx/paging/i0;

    .line 80
    .line 81
    iput v5, v0, LT4/k0;->d:I

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Landroidx/paging/i0;->b(Landroidx/paging/C$b;Lgi/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-ne p2, v1, :cond_5

    .line 88
    .line 89
    goto/16 :goto_8

    .line 90
    .line 91
    :cond_5
    :goto_1
    check-cast p2, Landroidx/paging/C;

    .line 92
    .line 93
    goto/16 :goto_a

    .line 94
    .line 95
    :cond_6
    instance-of p2, p1, Landroidx/paging/C$a;

    .line 96
    .line 97
    iget-object v2, p0, Landroidx/paging/i0;->f:Landroidx/paging/B;

    .line 98
    .line 99
    if-eqz p2, :cond_b

    .line 100
    .line 101
    move-object p2, p1

    .line 102
    check-cast p2, Landroidx/paging/C$a;

    .line 103
    .line 104
    const-string p1, "event"

    .line 105
    .line 106
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sget-object p1, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 110
    .line 111
    iget-object v0, p2, Landroidx/paging/C$a;->a:LT4/D;

    .line 112
    .line 113
    invoke-virtual {v2, v0, p1}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 114
    .line 115
    .line 116
    sget-object p1, LT4/D;->PREPEND:LT4/D;

    .line 117
    .line 118
    const/4 v1, 0x0

    .line 119
    iget v2, p2, Landroidx/paging/C$a;->d:I

    .line 120
    .line 121
    if-ne v0, p1, :cond_7

    .line 122
    .line 123
    iput v2, p0, Landroidx/paging/i0;->h:I

    .line 124
    .line 125
    iput-boolean v1, p0, Landroidx/paging/i0;->k:Z

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_7
    sget-object v3, LT4/D;->APPEND:LT4/D;

    .line 129
    .line 130
    if-ne v0, v3, :cond_8

    .line 131
    .line 132
    iput v2, p0, Landroidx/paging/i0;->i:I

    .line 133
    .line 134
    iput-boolean v1, p0, Landroidx/paging/i0;->j:Z

    .line 135
    .line 136
    :cond_8
    :goto_2
    iget-object v2, p0, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_a

    .line 143
    .line 144
    if-ne v0, p1, :cond_9

    .line 145
    .line 146
    iput-boolean v1, p0, Landroidx/paging/i0;->e:Z

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_9
    iput-boolean v1, p0, Landroidx/paging/i0;->d:Z

    .line 150
    .line 151
    :cond_a
    :goto_3
    new-instance p1, Lui/f;

    .line 152
    .line 153
    iget v0, p2, Landroidx/paging/C$a;->b:I

    .line 154
    .line 155
    iget v1, p2, Landroidx/paging/C$a;->c:I

    .line 156
    .line 157
    invoke-direct {p1, v0, v1, v5}, Lui/d;-><init>(III)V

    .line 158
    .line 159
    .line 160
    new-instance v0, Landroidx/paging/j0;

    .line 161
    .line 162
    invoke-direct {v0, p1}, Landroidx/paging/j0;-><init>(Lui/f;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v2, v0}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 166
    .line 167
    .line 168
    goto/16 :goto_a

    .line 169
    .line 170
    :cond_b
    instance-of p2, p1, Landroidx/paging/C$c;

    .line 171
    .line 172
    if-eqz p2, :cond_12

    .line 173
    .line 174
    check-cast p1, Landroidx/paging/C$c;

    .line 175
    .line 176
    iput-object p0, v0, LT4/k0;->a:Landroidx/paging/i0;

    .line 177
    .line 178
    iput v4, v0, LT4/k0;->d:I

    .line 179
    .line 180
    iget-object p2, p0, Landroidx/paging/i0;->g:Landroidx/paging/y;

    .line 181
    .line 182
    invoke-virtual {v2}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    iget-object v4, p1, Landroidx/paging/C$c;->a:Landroidx/paging/y;

    .line 187
    .line 188
    invoke-virtual {v3, v4}, Landroidx/paging/y;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    iget-object v10, p1, Landroidx/paging/C$c;->b:Landroidx/paging/y;

    .line 193
    .line 194
    if-eqz v3, :cond_d

    .line 195
    .line 196
    invoke-static {p2, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-eqz v3, :cond_d

    .line 201
    .line 202
    :cond_c
    :goto_4
    move-object p2, p1

    .line 203
    goto :goto_6

    .line 204
    :cond_d
    iget-object v9, p1, Landroidx/paging/C$c;->a:Landroidx/paging/y;

    .line 205
    .line 206
    invoke-virtual {v2, v9}, Landroidx/paging/B;->c(Landroidx/paging/y;)V

    .line 207
    .line 208
    .line 209
    iput-object v10, p0, Landroidx/paging/i0;->g:Landroidx/paging/y;

    .line 210
    .line 211
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 212
    .line 213
    const/4 v2, 0x0

    .line 214
    if-eqz v10, :cond_f

    .line 215
    .line 216
    iget-object v3, v10, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 217
    .line 218
    iget-boolean v4, v3, Landroidx/paging/x;->a:Z

    .line 219
    .line 220
    if-eqz v4, :cond_f

    .line 221
    .line 222
    if-eqz p2, :cond_e

    .line 223
    .line 224
    iget-object v4, p2, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_e
    move-object v4, v2

    .line 228
    :goto_5
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    if-nez v3, :cond_f

    .line 233
    .line 234
    sget-object p1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 235
    .line 236
    iget v7, p0, Landroidx/paging/i0;->h:I

    .line 237
    .line 238
    new-instance v4, Landroidx/paging/C$b;

    .line 239
    .line 240
    sget-object v5, LT4/D;->PREPEND:LT4/D;

    .line 241
    .line 242
    const/4 v8, -0x1

    .line 243
    invoke-direct/range {v4 .. v10}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, v4, v0}, Landroidx/paging/i0;->b(Landroidx/paging/C$b;Lgi/c;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    goto :goto_4

    .line 251
    :cond_f
    if-eqz v10, :cond_c

    .line 252
    .line 253
    iget-object v3, v10, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 254
    .line 255
    iget-boolean v4, v3, Landroidx/paging/x;->a:Z

    .line 256
    .line 257
    if-eqz v4, :cond_c

    .line 258
    .line 259
    if-eqz p2, :cond_10

    .line 260
    .line 261
    iget-object v2, p2, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 262
    .line 263
    :cond_10
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result p2

    .line 267
    if-nez p2, :cond_c

    .line 268
    .line 269
    sget-object p1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 270
    .line 271
    iget v8, p0, Landroidx/paging/i0;->i:I

    .line 272
    .line 273
    new-instance v4, Landroidx/paging/C$b;

    .line 274
    .line 275
    sget-object v5, LT4/D;->APPEND:LT4/D;

    .line 276
    .line 277
    const/4 v7, -0x1

    .line 278
    invoke-direct/range {v4 .. v10}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v4, v0}, Landroidx/paging/i0;->b(Landroidx/paging/C$b;Lgi/c;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    goto :goto_4

    .line 286
    :goto_6
    if-ne p2, v1, :cond_11

    .line 287
    .line 288
    goto :goto_8

    .line 289
    :cond_11
    :goto_7
    check-cast p2, Landroidx/paging/C;

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_12
    instance-of p2, p1, Landroidx/paging/C$d;

    .line 293
    .line 294
    if-eqz p2, :cond_18

    .line 295
    .line 296
    check-cast p1, Landroidx/paging/C$d;

    .line 297
    .line 298
    iput-object p0, v0, LT4/k0;->a:Landroidx/paging/i0;

    .line 299
    .line 300
    iput v3, v0, LT4/k0;->d:I

    .line 301
    .line 302
    invoke-virtual {p0, p1, v0}, Landroidx/paging/i0;->c(Landroidx/paging/C$d;Lgi/c;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object p2

    .line 306
    if-ne p2, v1, :cond_13

    .line 307
    .line 308
    :goto_8
    return-object v1

    .line 309
    :cond_13
    :goto_9
    check-cast p2, Landroidx/paging/C;

    .line 310
    .line 311
    :goto_a
    iget-boolean p1, p0, Landroidx/paging/i0;->d:Z

    .line 312
    .line 313
    iget-object v0, p0, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 314
    .line 315
    if-eqz p1, :cond_15

    .line 316
    .line 317
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    if-eqz p1, :cond_14

    .line 322
    .line 323
    goto :goto_b

    .line 324
    :cond_14
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 325
    .line 326
    const-string p1, "deferred endTerm, page stash should be empty"

    .line 327
    .line 328
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    throw p0

    .line 332
    :cond_15
    :goto_b
    iget-boolean p0, p0, Landroidx/paging/i0;->e:Z

    .line 333
    .line 334
    if-eqz p0, :cond_17

    .line 335
    .line 336
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 337
    .line 338
    .line 339
    move-result p0

    .line 340
    if-eqz p0, :cond_16

    .line 341
    .line 342
    goto :goto_c

    .line 343
    :cond_16
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 344
    .line 345
    const-string p1, "deferred startTerm, page stash should be empty"

    .line 346
    .line 347
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    throw p0

    .line 351
    :cond_17
    :goto_c
    return-object p2

    .line 352
    :cond_18
    new-instance p0, Lai/n;

    .line 353
    .line 354
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 355
    .line 356
    .line 357
    throw p0
.end method

.method public final b(Landroidx/paging/C$b;Lgi/c;)Ljava/lang/Object;
    .locals 24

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
    instance-of v3, v2, Landroidx/paging/k0;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Landroidx/paging/k0;

    .line 13
    .line 14
    iget v4, v3, Landroidx/paging/k0;->Q:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Landroidx/paging/k0;->Q:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Landroidx/paging/k0;

    .line 27
    .line 28
    invoke-direct {v3, v0, v2}, Landroidx/paging/k0;-><init>(Landroidx/paging/i0;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Landroidx/paging/k0;->L:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Landroidx/paging/k0;->Q:I

    .line 36
    .line 37
    const-string v7, "<this>"

    .line 38
    .line 39
    packed-switch v5, :pswitch_data_0

    .line 40
    .line 41
    .line 42
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0

    .line 50
    :pswitch_0
    iget-object v0, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Ljava/util/List;

    .line 53
    .line 54
    iget-object v1, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Landroidx/paging/n0;

    .line 57
    .line 58
    iget-object v4, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 59
    .line 60
    iget-object v5, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 61
    .line 62
    iget-object v6, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 63
    .line 64
    iget-object v3, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 65
    .line 66
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move-object v11, v0

    .line 70
    move-object v13, v1

    .line 71
    move-object v12, v2

    .line 72
    goto/16 :goto_2c

    .line 73
    .line 74
    :pswitch_1
    iget v0, v3, Landroidx/paging/k0;->H:I

    .line 75
    .line 76
    iget v1, v3, Landroidx/paging/k0;->y:I

    .line 77
    .line 78
    iget v5, v3, Landroidx/paging/k0;->x:I

    .line 79
    .line 80
    iget-boolean v7, v3, Landroidx/paging/k0;->l:Z

    .line 81
    .line 82
    iget-object v10, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v10, Ljava/util/ArrayList;

    .line 85
    .line 86
    iget-object v11, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v11, Landroidx/paging/n0;

    .line 89
    .line 90
    iget-object v12, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 91
    .line 92
    iget-object v13, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 93
    .line 94
    iget-object v14, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 95
    .line 96
    iget-object v15, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 97
    .line 98
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_27

    .line 102
    .line 103
    :pswitch_2
    iget v0, v3, Landroidx/paging/k0;->x:I

    .line 104
    .line 105
    iget-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 106
    .line 107
    iget-object v5, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v5, Landroidx/paging/n0;

    .line 110
    .line 111
    iget-object v7, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v7, Ljava/lang/Integer;

    .line 114
    .line 115
    iget-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v10, Landroidx/paging/n0;

    .line 118
    .line 119
    iget-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 120
    .line 121
    iget-object v12, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 122
    .line 123
    iget-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 124
    .line 125
    iget-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 126
    .line 127
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_1
    move-object v6, v2

    .line 131
    move-object v8, v5

    .line 132
    move-object v2, v7

    .line 133
    move-object v7, v10

    .line 134
    move-object v5, v12

    .line 135
    goto/16 :goto_23

    .line 136
    .line 137
    :pswitch_3
    iget v0, v3, Landroidx/paging/k0;->x:I

    .line 138
    .line 139
    iget-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 140
    .line 141
    iget-object v5, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 142
    .line 143
    iget-object v7, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v7, Landroidx/paging/n0;

    .line 146
    .line 147
    iget-object v10, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v10, Landroidx/paging/n0;

    .line 150
    .line 151
    iget-object v11, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v11, Ljava/util/Iterator;

    .line 154
    .line 155
    iget-object v12, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v12, Ljava/lang/Integer;

    .line 158
    .line 159
    iget-object v13, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v13, Landroidx/paging/n0;

    .line 162
    .line 163
    iget-object v14, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 164
    .line 165
    iget-object v15, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 166
    .line 167
    iget-object v8, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 168
    .line 169
    iget-object v9, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 170
    .line 171
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :goto_1
    move-object v6, v8

    .line 175
    move-object v8, v11

    .line 176
    move-object v11, v14

    .line 177
    move-object v14, v9

    .line 178
    goto/16 :goto_21

    .line 179
    .line 180
    :pswitch_4
    iget v0, v3, Landroidx/paging/k0;->x:I

    .line 181
    .line 182
    iget-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 183
    .line 184
    iget-object v5, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v5, Landroidx/paging/n0;

    .line 187
    .line 188
    iget-object v7, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v7, Landroidx/paging/n0;

    .line 191
    .line 192
    iget-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v8, Ljava/util/Iterator;

    .line 195
    .line 196
    iget-object v9, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v9, Ljava/lang/Integer;

    .line 199
    .line 200
    iget-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v10, Landroidx/paging/n0;

    .line 203
    .line 204
    iget-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 205
    .line 206
    iget-object v12, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 207
    .line 208
    iget-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 209
    .line 210
    iget-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 211
    .line 212
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    move-object v6, v2

    .line 216
    move-object v2, v8

    .line 217
    move-object v15, v14

    .line 218
    move-object v8, v7

    .line 219
    move-object v14, v13

    .line 220
    move-object v13, v11

    .line 221
    move-object v11, v9

    .line 222
    :goto_2
    move-object v7, v5

    .line 223
    move-object v5, v12

    .line 224
    move-object v12, v10

    .line 225
    goto/16 :goto_1c

    .line 226
    .line 227
    :pswitch_5
    iget v0, v3, Landroidx/paging/k0;->x:I

    .line 228
    .line 229
    iget-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 230
    .line 231
    iget-object v5, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v5, Ljava/util/ArrayList;

    .line 234
    .line 235
    iget-object v7, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v7, Ljava/lang/Integer;

    .line 238
    .line 239
    iget-object v8, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast v8, Landroidx/paging/n0;

    .line 242
    .line 243
    iget-object v9, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v9, Ljava/lang/Integer;

    .line 246
    .line 247
    iget-object v10, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 248
    .line 249
    iget-object v11, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 250
    .line 251
    iget-object v12, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 252
    .line 253
    iget-object v13, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 254
    .line 255
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    goto/16 :goto_1a

    .line 259
    .line 260
    :pswitch_6
    iget v0, v3, Landroidx/paging/k0;->x:I

    .line 261
    .line 262
    iget-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 263
    .line 264
    iget-object v5, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v5, Landroidx/paging/n0;

    .line 267
    .line 268
    iget-object v7, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v7, Ljava/lang/Integer;

    .line 271
    .line 272
    iget-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v8, Landroidx/paging/n0;

    .line 275
    .line 276
    iget-object v9, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v9, Ljava/lang/Integer;

    .line 279
    .line 280
    iget-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v10, Landroidx/paging/n0;

    .line 283
    .line 284
    iget-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 285
    .line 286
    iget-object v12, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 287
    .line 288
    iget-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 289
    .line 290
    iget-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 291
    .line 292
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    move-object v6, v2

    .line 296
    move-object v2, v7

    .line 297
    move-object v7, v5

    .line 298
    move-object v5, v12

    .line 299
    :goto_3
    move-object v15, v14

    .line 300
    move-object v14, v13

    .line 301
    move-object v12, v9

    .line 302
    move-object v13, v11

    .line 303
    move-object v11, v8

    .line 304
    move-object v8, v10

    .line 305
    goto/16 :goto_17

    .line 306
    .line 307
    :pswitch_7
    iget v0, v3, Landroidx/paging/k0;->H:I

    .line 308
    .line 309
    iget v1, v3, Landroidx/paging/k0;->y:I

    .line 310
    .line 311
    iget v5, v3, Landroidx/paging/k0;->x:I

    .line 312
    .line 313
    iget-boolean v7, v3, Landroidx/paging/k0;->l:Z

    .line 314
    .line 315
    iget-object v8, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v8, Ljava/util/ArrayList;

    .line 318
    .line 319
    iget-object v9, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v9, Ljava/lang/Integer;

    .line 322
    .line 323
    iget-object v10, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v10, Landroidx/paging/n0;

    .line 326
    .line 327
    iget-object v11, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast v11, Ljava/lang/Integer;

    .line 330
    .line 331
    iget-object v12, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 332
    .line 333
    check-cast v12, Landroidx/paging/n0;

    .line 334
    .line 335
    iget-object v13, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 336
    .line 337
    iget-object v14, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 338
    .line 339
    iget-object v15, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 340
    .line 341
    iget-object v6, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 342
    .line 343
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    move-object/from16 v18, v6

    .line 347
    .line 348
    move v6, v5

    .line 349
    move-object v5, v14

    .line 350
    move-object/from16 v14, v18

    .line 351
    .line 352
    move-object/from16 v18, v9

    .line 353
    .line 354
    move-object v9, v11

    .line 355
    move-object v11, v13

    .line 356
    move-object v13, v15

    .line 357
    goto/16 :goto_16

    .line 358
    .line 359
    :pswitch_8
    iget v0, v3, Landroidx/paging/k0;->x:I

    .line 360
    .line 361
    iget-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 362
    .line 363
    iget-object v5, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 364
    .line 365
    iget-object v6, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v6, Landroidx/paging/n0;

    .line 368
    .line 369
    iget-object v7, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 370
    .line 371
    check-cast v7, Ljava/lang/Integer;

    .line 372
    .line 373
    iget-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 374
    .line 375
    check-cast v8, Landroidx/paging/n0;

    .line 376
    .line 377
    iget-object v9, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 378
    .line 379
    check-cast v9, Ljava/lang/Integer;

    .line 380
    .line 381
    iget-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 382
    .line 383
    check-cast v10, Landroidx/paging/n0;

    .line 384
    .line 385
    iget-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 386
    .line 387
    iget-object v12, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 388
    .line 389
    iget-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 390
    .line 391
    iget-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 392
    .line 393
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    move-object v15, v10

    .line 397
    move-object/from16 v18, v11

    .line 398
    .line 399
    move-object/from16 v19, v12

    .line 400
    .line 401
    move-object v11, v8

    .line 402
    move-object v12, v9

    .line 403
    move-object v8, v6

    .line 404
    move-object v6, v2

    .line 405
    move-object v2, v7

    .line 406
    goto/16 :goto_12

    .line 407
    .line 408
    :pswitch_9
    iget-object v0, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 409
    .line 410
    iget-object v1, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 411
    .line 412
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    move-object v3, v1

    .line 416
    move-object v1, v0

    .line 417
    move-object v0, v3

    .line 418
    const/4 v11, 0x1

    .line 419
    :cond_2
    const/4 v3, 0x0

    .line 420
    goto/16 :goto_b

    .line 421
    .line 422
    :pswitch_a
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    iget-object v2, v0, Landroidx/paging/i0;->a:LT4/y0;

    .line 429
    .line 430
    sget-object v5, LT4/D;->APPEND:LT4/D;

    .line 431
    .line 432
    const/4 v6, 0x2

    .line 433
    iget-object v8, v1, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 434
    .line 435
    iget-object v9, v1, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 436
    .line 437
    iget-object v10, v1, Landroidx/paging/C$b;->a:LT4/D;

    .line 438
    .line 439
    if-ne v10, v5, :cond_3

    .line 440
    .line 441
    iget-boolean v5, v0, Landroidx/paging/i0;->e:Z

    .line 442
    .line 443
    goto :goto_5

    .line 444
    :cond_3
    sget-object v5, Landroidx/paging/i0$a;->a:[I

    .line 445
    .line 446
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 447
    .line 448
    .line 449
    move-result v11

    .line 450
    aget v5, v5, v11

    .line 451
    .line 452
    const/4 v11, 0x1

    .line 453
    if-eq v5, v11, :cond_5

    .line 454
    .line 455
    if-ne v5, v6, :cond_4

    .line 456
    .line 457
    iget-object v5, v9, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 458
    .line 459
    iget-boolean v5, v5, Landroidx/paging/x;->a:Z

    .line 460
    .line 461
    goto :goto_5

    .line 462
    :cond_4
    new-instance v0, Lai/n;

    .line 463
    .line 464
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 465
    .line 466
    .line 467
    throw v0

    .line 468
    :cond_5
    iget-object v5, v9, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 469
    .line 470
    iget-boolean v5, v5, Landroidx/paging/x;->a:Z

    .line 471
    .line 472
    if-eqz v5, :cond_7

    .line 473
    .line 474
    if-eqz v8, :cond_6

    .line 475
    .line 476
    iget-object v5, v8, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 477
    .line 478
    if-eqz v5, :cond_6

    .line 479
    .line 480
    iget-boolean v5, v5, Landroidx/paging/x;->a:Z

    .line 481
    .line 482
    if-nez v5, :cond_6

    .line 483
    .line 484
    goto :goto_4

    .line 485
    :cond_6
    const/4 v5, 0x1

    .line 486
    goto :goto_5

    .line 487
    :cond_7
    :goto_4
    const/4 v5, 0x0

    .line 488
    :goto_5
    sget-object v11, LT4/D;->PREPEND:LT4/D;

    .line 489
    .line 490
    if-ne v10, v11, :cond_8

    .line 491
    .line 492
    iget-boolean v2, v0, Landroidx/paging/i0;->d:Z

    .line 493
    .line 494
    goto :goto_7

    .line 495
    :cond_8
    sget-object v11, Landroidx/paging/i0$a;->a:[I

    .line 496
    .line 497
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 498
    .line 499
    .line 500
    move-result v2

    .line 501
    aget v2, v11, v2

    .line 502
    .line 503
    const/4 v11, 0x1

    .line 504
    if-eq v2, v11, :cond_a

    .line 505
    .line 506
    if-ne v2, v6, :cond_9

    .line 507
    .line 508
    iget-object v2, v9, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 509
    .line 510
    iget-boolean v2, v2, Landroidx/paging/x;->a:Z

    .line 511
    .line 512
    goto :goto_7

    .line 513
    :cond_9
    new-instance v0, Lai/n;

    .line 514
    .line 515
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 516
    .line 517
    .line 518
    throw v0

    .line 519
    :cond_a
    iget-object v2, v9, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 520
    .line 521
    iget-boolean v2, v2, Landroidx/paging/x;->a:Z

    .line 522
    .line 523
    if-eqz v2, :cond_c

    .line 524
    .line 525
    if-eqz v8, :cond_b

    .line 526
    .line 527
    iget-object v2, v8, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 528
    .line 529
    if-eqz v2, :cond_b

    .line 530
    .line 531
    iget-boolean v2, v2, Landroidx/paging/x;->a:Z

    .line 532
    .line 533
    if-nez v2, :cond_b

    .line 534
    .line 535
    goto :goto_6

    .line 536
    :cond_b
    const/4 v2, 0x1

    .line 537
    goto :goto_7

    .line 538
    :cond_c
    :goto_6
    const/4 v2, 0x0

    .line 539
    :goto_7
    iget-object v11, v1, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 540
    .line 541
    move-object v12, v11

    .line 542
    check-cast v12, Ljava/lang/Iterable;

    .line 543
    .line 544
    instance-of v13, v12, Ljava/util/Collection;

    .line 545
    .line 546
    if-eqz v13, :cond_e

    .line 547
    .line 548
    move-object v13, v12

    .line 549
    check-cast v13, Ljava/util/Collection;

    .line 550
    .line 551
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 552
    .line 553
    .line 554
    move-result v13

    .line 555
    if-eqz v13, :cond_e

    .line 556
    .line 557
    :cond_d
    const/4 v12, 0x1

    .line 558
    goto :goto_8

    .line 559
    :cond_e
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 560
    .line 561
    .line 562
    move-result-object v12

    .line 563
    :cond_f
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 564
    .line 565
    .line 566
    move-result v13

    .line 567
    if-eqz v13, :cond_d

    .line 568
    .line 569
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v13

    .line 573
    check-cast v13, Landroidx/paging/n0;

    .line 574
    .line 575
    iget-object v13, v13, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 576
    .line 577
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 578
    .line 579
    .line 580
    move-result v13

    .line 581
    if-nez v13, :cond_f

    .line 582
    .line 583
    const/4 v12, 0x0

    .line 584
    :goto_8
    iget-boolean v13, v0, Landroidx/paging/i0;->k:Z

    .line 585
    .line 586
    if-eqz v13, :cond_11

    .line 587
    .line 588
    sget-object v13, LT4/D;->PREPEND:LT4/D;

    .line 589
    .line 590
    if-ne v10, v13, :cond_11

    .line 591
    .line 592
    if-eqz v12, :cond_10

    .line 593
    .line 594
    goto :goto_9

    .line 595
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 596
    .line 597
    const-string v1, "Additional prepend event after prepend state is done"

    .line 598
    .line 599
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    throw v0

    .line 603
    :cond_11
    :goto_9
    iget-boolean v13, v0, Landroidx/paging/i0;->j:Z

    .line 604
    .line 605
    if-eqz v13, :cond_13

    .line 606
    .line 607
    sget-object v13, LT4/D;->APPEND:LT4/D;

    .line 608
    .line 609
    if-ne v10, v13, :cond_13

    .line 610
    .line 611
    if-eqz v12, :cond_12

    .line 612
    .line 613
    goto :goto_a

    .line 614
    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 615
    .line 616
    const-string v1, "Additional append event after append state is done"

    .line 617
    .line 618
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    throw v0

    .line 622
    :cond_13
    :goto_a
    iget-object v13, v0, Landroidx/paging/i0;->f:Landroidx/paging/B;

    .line 623
    .line 624
    invoke-virtual {v13, v9}, Landroidx/paging/B;->c(Landroidx/paging/y;)V

    .line 625
    .line 626
    .line 627
    iput-object v8, v0, Landroidx/paging/i0;->g:Landroidx/paging/y;

    .line 628
    .line 629
    sget-object v8, LT4/D;->APPEND:LT4/D;

    .line 630
    .line 631
    if-eq v10, v8, :cond_14

    .line 632
    .line 633
    iget v8, v1, Landroidx/paging/C$b;->c:I

    .line 634
    .line 635
    iput v8, v0, Landroidx/paging/i0;->h:I

    .line 636
    .line 637
    :cond_14
    sget-object v8, LT4/D;->PREPEND:LT4/D;

    .line 638
    .line 639
    if-eq v10, v8, :cond_15

    .line 640
    .line 641
    iget v8, v1, Landroidx/paging/C$b;->d:I

    .line 642
    .line 643
    iput v8, v0, Landroidx/paging/i0;->i:I

    .line 644
    .line 645
    :cond_15
    iget-object v8, v0, Landroidx/paging/i0;->b:LT4/m0;

    .line 646
    .line 647
    iget-object v9, v0, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 648
    .line 649
    if-eqz v12, :cond_1c

    .line 650
    .line 651
    if-nez v5, :cond_16

    .line 652
    .line 653
    if-nez v2, :cond_16

    .line 654
    .line 655
    goto/16 :goto_d

    .line 656
    .line 657
    :cond_16
    iget-boolean v10, v0, Landroidx/paging/i0;->k:Z

    .line 658
    .line 659
    if-eqz v10, :cond_17

    .line 660
    .line 661
    iget-boolean v10, v0, Landroidx/paging/i0;->j:Z

    .line 662
    .line 663
    if-eqz v10, :cond_17

    .line 664
    .line 665
    goto/16 :goto_d

    .line 666
    .line 667
    :cond_17
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 668
    .line 669
    .line 670
    move-result v10

    .line 671
    if-eqz v10, :cond_1c

    .line 672
    .line 673
    if-eqz v5, :cond_19

    .line 674
    .line 675
    if-eqz v2, :cond_19

    .line 676
    .line 677
    iget-boolean v6, v0, Landroidx/paging/i0;->k:Z

    .line 678
    .line 679
    if-nez v6, :cond_19

    .line 680
    .line 681
    iget-boolean v6, v0, Landroidx/paging/i0;->j:Z

    .line 682
    .line 683
    if-nez v6, :cond_19

    .line 684
    .line 685
    iput-object v0, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 686
    .line 687
    iput-object v1, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 688
    .line 689
    const/4 v11, 0x1

    .line 690
    iput v11, v3, Landroidx/paging/k0;->Q:I

    .line 691
    .line 692
    const/4 v2, 0x0

    .line 693
    invoke-virtual {v8, v2, v2, v3}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    if-ne v2, v4, :cond_2

    .line 698
    .line 699
    goto/16 :goto_2b

    .line 700
    .line 701
    :goto_b
    iput-boolean v3, v0, Landroidx/paging/i0;->d:Z

    .line 702
    .line 703
    iput-boolean v3, v0, Landroidx/paging/i0;->e:Z

    .line 704
    .line 705
    iput-boolean v11, v0, Landroidx/paging/i0;->k:Z

    .line 706
    .line 707
    iput-boolean v11, v0, Landroidx/paging/i0;->j:Z

    .line 708
    .line 709
    if-nez v2, :cond_18

    .line 710
    .line 711
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 712
    .line 713
    .line 714
    return-object v1

    .line 715
    :cond_18
    iget-object v13, v1, Landroidx/paging/C$b;->a:LT4/D;

    .line 716
    .line 717
    filled-new-array {v3}, [I

    .line 718
    .line 719
    .line 720
    move-result-object v0

    .line 721
    new-instance v4, Landroidx/paging/n0;

    .line 722
    .line 723
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 724
    .line 725
    .line 726
    move-result-object v2

    .line 727
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 732
    .line 733
    .line 734
    move-result-object v5

    .line 735
    invoke-direct {v4, v0, v2, v3, v5}, Landroidx/paging/n0;-><init>([ILjava/util/List;ILjava/util/List;)V

    .line 736
    .line 737
    .line 738
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 739
    .line 740
    .line 741
    move-result-object v14

    .line 742
    new-instance v12, Landroidx/paging/C$b;

    .line 743
    .line 744
    iget-object v0, v1, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 745
    .line 746
    iget-object v2, v1, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 747
    .line 748
    iget v15, v1, Landroidx/paging/C$b;->c:I

    .line 749
    .line 750
    iget v1, v1, Landroidx/paging/C$b;->d:I

    .line 751
    .line 752
    move-object/from16 v17, v0

    .line 753
    .line 754
    move/from16 v16, v1

    .line 755
    .line 756
    move-object/from16 v18, v2

    .line 757
    .line 758
    invoke-direct/range {v12 .. v18}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 759
    .line 760
    .line 761
    return-object v12

    .line 762
    :cond_19
    if-eqz v2, :cond_1a

    .line 763
    .line 764
    iget-boolean v2, v0, Landroidx/paging/i0;->j:Z

    .line 765
    .line 766
    if-nez v2, :cond_1a

    .line 767
    .line 768
    const/4 v11, 0x1

    .line 769
    iput-boolean v11, v0, Landroidx/paging/i0;->d:Z

    .line 770
    .line 771
    goto :goto_c

    .line 772
    :cond_1a
    const/4 v11, 0x1

    .line 773
    :goto_c
    if-eqz v5, :cond_1b

    .line 774
    .line 775
    iget-boolean v2, v0, Landroidx/paging/i0;->k:Z

    .line 776
    .line 777
    if-nez v2, :cond_1b

    .line 778
    .line 779
    iput-boolean v11, v0, Landroidx/paging/i0;->e:Z

    .line 780
    .line 781
    :cond_1b
    :goto_d
    return-object v1

    .line 782
    :cond_1c
    new-instance v7, Ljava/util/ArrayList;

    .line 783
    .line 784
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 785
    .line 786
    .line 787
    move-result v10

    .line 788
    invoke-direct {v7, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 789
    .line 790
    .line 791
    new-instance v10, Ljava/util/ArrayList;

    .line 792
    .line 793
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 794
    .line 795
    .line 796
    move-result v13

    .line 797
    invoke-direct {v10, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 798
    .line 799
    .line 800
    if-nez v12, :cond_1f

    .line 801
    .line 802
    const/4 v13, 0x0

    .line 803
    :goto_e
    invoke-static {v11}, Lbi/o;->s(Ljava/util/List;)I

    .line 804
    .line 805
    .line 806
    move-result v14

    .line 807
    if-ge v13, v14, :cond_1d

    .line 808
    .line 809
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    move-result-object v14

    .line 813
    check-cast v14, Landroidx/paging/n0;

    .line 814
    .line 815
    iget-object v14, v14, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 816
    .line 817
    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    .line 818
    .line 819
    .line 820
    move-result v14

    .line 821
    if-eqz v14, :cond_1d

    .line 822
    .line 823
    add-int/lit8 v13, v13, 0x1

    .line 824
    .line 825
    goto :goto_e

    .line 826
    :cond_1d
    new-instance v14, Ljava/lang/Integer;

    .line 827
    .line 828
    invoke-direct {v14, v13}, Ljava/lang/Integer;-><init>(I)V

    .line 829
    .line 830
    .line 831
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v13

    .line 835
    check-cast v13, Landroidx/paging/n0;

    .line 836
    .line 837
    invoke-static {v11}, Lbi/o;->s(Ljava/util/List;)I

    .line 838
    .line 839
    .line 840
    move-result v15

    .line 841
    :goto_f
    if-lez v15, :cond_1e

    .line 842
    .line 843
    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 844
    .line 845
    .line 846
    move-result-object v18

    .line 847
    move-object/from16 v6, v18

    .line 848
    .line 849
    check-cast v6, Landroidx/paging/n0;

    .line 850
    .line 851
    iget-object v6, v6, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 852
    .line 853
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 854
    .line 855
    .line 856
    move-result v6

    .line 857
    if-eqz v6, :cond_1e

    .line 858
    .line 859
    add-int/lit8 v15, v15, -0x1

    .line 860
    .line 861
    const/4 v6, 0x2

    .line 862
    goto :goto_f

    .line 863
    :cond_1e
    new-instance v6, Ljava/lang/Integer;

    .line 864
    .line 865
    invoke-direct {v6, v15}, Ljava/lang/Integer;-><init>(I)V

    .line 866
    .line 867
    .line 868
    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v11

    .line 872
    check-cast v11, Landroidx/paging/n0;

    .line 873
    .line 874
    goto :goto_10

    .line 875
    :cond_1f
    const/4 v6, 0x0

    .line 876
    const/4 v11, 0x0

    .line 877
    const/4 v13, 0x0

    .line 878
    const/4 v14, 0x0

    .line 879
    :goto_10
    if-eqz v5, :cond_23

    .line 880
    .line 881
    iget-boolean v5, v0, Landroidx/paging/i0;->k:Z

    .line 882
    .line 883
    if-nez v5, :cond_23

    .line 884
    .line 885
    const/4 v5, 0x1

    .line 886
    iput-boolean v5, v0, Landroidx/paging/i0;->k:Z

    .line 887
    .line 888
    if-eqz v12, :cond_20

    .line 889
    .line 890
    invoke-static {v9}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v5

    .line 894
    check-cast v5, Landroidx/paging/n0;

    .line 895
    .line 896
    goto :goto_11

    .line 897
    :cond_20
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 898
    .line 899
    .line 900
    move-object v5, v13

    .line 901
    :goto_11
    iget-object v9, v5, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 902
    .line 903
    invoke-static {v9}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 904
    .line 905
    .line 906
    move-result-object v9

    .line 907
    iput-object v0, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 908
    .line 909
    iput-object v1, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 910
    .line 911
    iput-object v7, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 912
    .line 913
    iput-object v10, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 914
    .line 915
    iput-object v13, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 916
    .line 917
    iput-object v14, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 918
    .line 919
    iput-object v11, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 920
    .line 921
    iput-object v6, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 922
    .line 923
    iput-object v5, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 924
    .line 925
    iput-object v7, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 926
    .line 927
    iput-boolean v2, v3, Landroidx/paging/k0;->l:Z

    .line 928
    .line 929
    iput v12, v3, Landroidx/paging/k0;->x:I

    .line 930
    .line 931
    const/4 v15, 0x2

    .line 932
    iput v15, v3, Landroidx/paging/k0;->Q:I

    .line 933
    .line 934
    const/4 v15, 0x0

    .line 935
    invoke-virtual {v8, v15, v9, v3}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object v8

    .line 939
    if-ne v8, v4, :cond_21

    .line 940
    .line 941
    goto/16 :goto_2b

    .line 942
    .line 943
    :cond_21
    move-object v15, v14

    .line 944
    move-object v14, v0

    .line 945
    move v0, v12

    .line 946
    move-object v12, v15

    .line 947
    move-object/from16 v19, v7

    .line 948
    .line 949
    move-object/from16 v18, v10

    .line 950
    .line 951
    move-object v15, v13

    .line 952
    move-object v13, v1

    .line 953
    move v1, v2

    .line 954
    move-object v2, v6

    .line 955
    move-object v6, v8

    .line 956
    move-object v8, v5

    .line 957
    move-object/from16 v5, v19

    .line 958
    .line 959
    :goto_12
    iget v9, v8, Landroidx/paging/n0;->c:I

    .line 960
    .line 961
    iget-object v7, v8, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 962
    .line 963
    if-eqz v7, :cond_22

    .line 964
    .line 965
    invoke-static {v7}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v7

    .line 969
    check-cast v7, Ljava/lang/Number;

    .line 970
    .line 971
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 972
    .line 973
    .line 974
    move-result v7

    .line 975
    move v10, v7

    .line 976
    goto :goto_13

    .line 977
    :cond_22
    const/4 v10, 0x0

    .line 978
    :goto_13
    const/4 v7, 0x0

    .line 979
    invoke-static/range {v5 .. v10}, LBi/e;->b(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/n0;Landroidx/paging/n0;II)V

    .line 980
    .line 981
    .line 982
    move-object v6, v12

    .line 983
    move v12, v0

    .line 984
    move-object v0, v6

    .line 985
    move-object v6, v2

    .line 986
    move-object/from16 v10, v18

    .line 987
    .line 988
    move-object/from16 v7, v19

    .line 989
    .line 990
    move v2, v1

    .line 991
    goto :goto_14

    .line 992
    :cond_23
    move-object v15, v14

    .line 993
    move-object v14, v0

    .line 994
    move-object v0, v15

    .line 995
    move-object v15, v13

    .line 996
    move-object v13, v1

    .line 997
    :goto_14
    if-nez v12, :cond_3a

    .line 998
    .line 999
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1000
    .line 1001
    .line 1002
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1003
    .line 1004
    .line 1005
    move-result v1

    .line 1006
    move-object v9, v0

    .line 1007
    move v0, v1

    .line 1008
    move-object v5, v7

    .line 1009
    move-object v8, v11

    .line 1010
    const/4 v1, 0x0

    .line 1011
    move-object v7, v6

    .line 1012
    move-object v11, v10

    .line 1013
    move-object v10, v15

    .line 1014
    :goto_15
    if-ge v1, v0, :cond_25

    .line 1015
    .line 1016
    iget-object v6, v13, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 1017
    .line 1018
    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v6

    .line 1022
    check-cast v6, Landroidx/paging/n0;

    .line 1023
    .line 1024
    iget-object v15, v14, Landroidx/paging/i0;->b:LT4/m0;

    .line 1025
    .line 1026
    iput-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1027
    .line 1028
    iput-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1029
    .line 1030
    iput-object v5, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1031
    .line 1032
    iput-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1033
    .line 1034
    iput-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1035
    .line 1036
    iput-object v9, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1037
    .line 1038
    iput-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1039
    .line 1040
    iput-object v7, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1041
    .line 1042
    iput-object v5, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1043
    .line 1044
    move-object/from16 v18, v7

    .line 1045
    .line 1046
    const/4 v7, 0x0

    .line 1047
    iput-object v7, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1048
    .line 1049
    iput-boolean v2, v3, Landroidx/paging/k0;->l:Z

    .line 1050
    .line 1051
    iput v12, v3, Landroidx/paging/k0;->x:I

    .line 1052
    .line 1053
    iput v1, v3, Landroidx/paging/k0;->y:I

    .line 1054
    .line 1055
    iput v0, v3, Landroidx/paging/k0;->H:I

    .line 1056
    .line 1057
    const/4 v7, 0x3

    .line 1058
    iput v7, v3, Landroidx/paging/k0;->Q:I

    .line 1059
    .line 1060
    invoke-static {v6, v15, v3}, LBi/e;->h(Landroidx/paging/n0;LT4/m0;Lgi/c;)Ljava/lang/Object;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v6

    .line 1064
    if-ne v6, v4, :cond_24

    .line 1065
    .line 1066
    goto/16 :goto_2b

    .line 1067
    .line 1068
    :cond_24
    move v7, v2

    .line 1069
    move-object v2, v6

    .line 1070
    move v6, v12

    .line 1071
    move-object v12, v10

    .line 1072
    move-object v10, v8

    .line 1073
    move-object v8, v5

    .line 1074
    :goto_16
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1075
    .line 1076
    .line 1077
    const/16 v17, 0x1

    .line 1078
    .line 1079
    add-int/lit8 v1, v1, 0x1

    .line 1080
    .line 1081
    move v2, v7

    .line 1082
    move-object v8, v10

    .line 1083
    move-object v10, v12

    .line 1084
    move-object/from16 v7, v18

    .line 1085
    .line 1086
    move v12, v6

    .line 1087
    goto :goto_15

    .line 1088
    :cond_25
    move-object/from16 v18, v7

    .line 1089
    .line 1090
    iget-object v0, v13, Landroidx/paging/C$b;->a:LT4/D;

    .line 1091
    .line 1092
    sget-object v1, LT4/D;->APPEND:LT4/D;

    .line 1093
    .line 1094
    if-ne v0, v1, :cond_28

    .line 1095
    .line 1096
    iget-object v0, v14, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 1097
    .line 1098
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1099
    .line 1100
    .line 1101
    move-result v0

    .line 1102
    if-nez v0, :cond_28

    .line 1103
    .line 1104
    iget-object v0, v14, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 1105
    .line 1106
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v0

    .line 1110
    check-cast v0, Landroidx/paging/n0;

    .line 1111
    .line 1112
    iget-object v1, v0, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1113
    .line 1114
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v1

    .line 1118
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1119
    .line 1120
    .line 1121
    iget-object v6, v10, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1122
    .line 1123
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v6

    .line 1127
    iput-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1128
    .line 1129
    iput-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1130
    .line 1131
    iput-object v5, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1132
    .line 1133
    iput-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1134
    .line 1135
    iput-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1136
    .line 1137
    iput-object v9, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1138
    .line 1139
    iput-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1140
    .line 1141
    move-object/from16 v7, v18

    .line 1142
    .line 1143
    iput-object v7, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1144
    .line 1145
    iput-object v0, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1146
    .line 1147
    const/4 v15, 0x0

    .line 1148
    iput-object v15, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1149
    .line 1150
    iput-boolean v2, v3, Landroidx/paging/k0;->l:Z

    .line 1151
    .line 1152
    iput v12, v3, Landroidx/paging/k0;->x:I

    .line 1153
    .line 1154
    const/4 v15, 0x4

    .line 1155
    iput v15, v3, Landroidx/paging/k0;->Q:I

    .line 1156
    .line 1157
    iget-object v15, v14, Landroidx/paging/i0;->b:LT4/m0;

    .line 1158
    .line 1159
    invoke-virtual {v15, v1, v6, v3}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v1

    .line 1163
    if-ne v1, v4, :cond_26

    .line 1164
    .line 1165
    goto/16 :goto_2b

    .line 1166
    .line 1167
    :cond_26
    move-object v6, v1

    .line 1168
    move v1, v2

    .line 1169
    move-object v2, v7

    .line 1170
    move-object v7, v0

    .line 1171
    move v0, v12

    .line 1172
    goto/16 :goto_3

    .line 1173
    .line 1174
    :goto_17
    iget v9, v8, Landroidx/paging/n0;->c:I

    .line 1175
    .line 1176
    iget-object v10, v8, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 1177
    .line 1178
    if-eqz v10, :cond_27

    .line 1179
    .line 1180
    invoke-static {v10}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v10

    .line 1184
    check-cast v10, Ljava/lang/Number;

    .line 1185
    .line 1186
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 1187
    .line 1188
    .line 1189
    move-result v10

    .line 1190
    goto :goto_18

    .line 1191
    :cond_27
    const/4 v10, 0x0

    .line 1192
    :goto_18
    invoke-static/range {v5 .. v10}, LBi/e;->b(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/n0;Landroidx/paging/n0;II)V

    .line 1193
    .line 1194
    .line 1195
    move-object v7, v2

    .line 1196
    move-object v2, v8

    .line 1197
    move-object v8, v11

    .line 1198
    move-object v9, v12

    .line 1199
    move-object v10, v13

    .line 1200
    move-object v12, v14

    .line 1201
    move-object v13, v15

    .line 1202
    goto :goto_19

    .line 1203
    :cond_28
    move-object/from16 v7, v18

    .line 1204
    .line 1205
    move v1, v2

    .line 1206
    move-object v2, v10

    .line 1207
    move-object v10, v11

    .line 1208
    move v0, v12

    .line 1209
    move-object v12, v13

    .line 1210
    move-object v13, v14

    .line 1211
    :goto_19
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1212
    .line 1213
    .line 1214
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1215
    .line 1216
    .line 1217
    invoke-static {v2}, Landroidx/paging/i0;->d(Landroidx/paging/n0;)Landroidx/paging/n0;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v6

    .line 1221
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1222
    .line 1223
    .line 1224
    iput-object v13, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1225
    .line 1226
    iput-object v12, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1227
    .line 1228
    iput-object v5, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1229
    .line 1230
    iput-object v10, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1231
    .line 1232
    iput-object v9, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1233
    .line 1234
    iput-object v8, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1235
    .line 1236
    iput-object v7, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1237
    .line 1238
    iput-object v5, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1239
    .line 1240
    const/4 v15, 0x0

    .line 1241
    iput-object v15, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1242
    .line 1243
    iput-object v15, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1244
    .line 1245
    iput-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 1246
    .line 1247
    iput v0, v3, Landroidx/paging/k0;->x:I

    .line 1248
    .line 1249
    const/4 v6, 0x5

    .line 1250
    iput v6, v3, Landroidx/paging/k0;->Q:I

    .line 1251
    .line 1252
    iget-object v6, v13, Landroidx/paging/i0;->b:LT4/m0;

    .line 1253
    .line 1254
    invoke-static {v2, v6, v3}, LBi/e;->h(Landroidx/paging/n0;LT4/m0;Lgi/c;)Ljava/lang/Object;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v2

    .line 1258
    if-ne v2, v4, :cond_29

    .line 1259
    .line 1260
    goto/16 :goto_2b

    .line 1261
    .line 1262
    :cond_29
    move-object v11, v5

    .line 1263
    :goto_1a
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1264
    .line 1265
    .line 1266
    iget-object v2, v12, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 1267
    .line 1268
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 1269
    .line 1270
    .line 1271
    move-result v5

    .line 1272
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1273
    .line 1274
    .line 1275
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1276
    .line 1277
    .line 1278
    move-result v6

    .line 1279
    const/16 v17, 0x1

    .line 1280
    .line 1281
    add-int/lit8 v6, v6, 0x1

    .line 1282
    .line 1283
    invoke-interface {v2, v5, v6}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v2

    .line 1287
    check-cast v2, Ljava/lang/Iterable;

    .line 1288
    .line 1289
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v2

    .line 1293
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1294
    .line 1295
    .line 1296
    move-result v5

    .line 1297
    if-eqz v5, :cond_39

    .line 1298
    .line 1299
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v5

    .line 1303
    move-object v14, v13

    .line 1304
    move-object v13, v12

    .line 1305
    move-object v12, v11

    .line 1306
    move-object v11, v10

    .line 1307
    move-object v10, v8

    .line 1308
    move-object v8, v2

    .line 1309
    :goto_1b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1310
    .line 1311
    .line 1312
    move-result v2

    .line 1313
    if-eqz v2, :cond_33

    .line 1314
    .line 1315
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v2

    .line 1319
    check-cast v2, Landroidx/paging/n0;

    .line 1320
    .line 1321
    check-cast v5, Landroidx/paging/n0;

    .line 1322
    .line 1323
    iget-object v6, v2, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1324
    .line 1325
    check-cast v6, Ljava/util/Collection;

    .line 1326
    .line 1327
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 1328
    .line 1329
    .line 1330
    move-result v6

    .line 1331
    if-nez v6, :cond_2f

    .line 1332
    .line 1333
    iget-object v6, v14, Landroidx/paging/i0;->b:LT4/m0;

    .line 1334
    .line 1335
    iget-object v9, v5, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1336
    .line 1337
    invoke-static {v9}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v9

    .line 1341
    iget-object v15, v2, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1342
    .line 1343
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v15

    .line 1347
    iput-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1348
    .line 1349
    iput-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1350
    .line 1351
    iput-object v12, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1352
    .line 1353
    iput-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1354
    .line 1355
    iput-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1356
    .line 1357
    iput-object v7, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1358
    .line 1359
    iput-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1360
    .line 1361
    iput-object v2, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1362
    .line 1363
    iput-object v5, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1364
    .line 1365
    move-object/from16 p0, v2

    .line 1366
    .line 1367
    const/4 v2, 0x0

    .line 1368
    iput-object v2, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1369
    .line 1370
    iput-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 1371
    .line 1372
    iput v0, v3, Landroidx/paging/k0;->x:I

    .line 1373
    .line 1374
    const/4 v2, 0x6

    .line 1375
    iput v2, v3, Landroidx/paging/k0;->Q:I

    .line 1376
    .line 1377
    invoke-virtual {v6, v9, v15, v3}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v2

    .line 1381
    if-ne v2, v4, :cond_2a

    .line 1382
    .line 1383
    goto/16 :goto_2b

    .line 1384
    .line 1385
    :cond_2a
    move-object v6, v2

    .line 1386
    move-object v2, v8

    .line 1387
    move-object v15, v14

    .line 1388
    move-object/from16 v8, p0

    .line 1389
    .line 1390
    move-object v14, v13

    .line 1391
    move-object v13, v11

    .line 1392
    move-object v11, v7

    .line 1393
    goto/16 :goto_2

    .line 1394
    .line 1395
    :goto_1c
    iget-object v9, v14, Landroidx/paging/C$b;->a:LT4/D;

    .line 1396
    .line 1397
    sget-object v10, LT4/D;->PREPEND:LT4/D;

    .line 1398
    .line 1399
    if-ne v9, v10, :cond_2b

    .line 1400
    .line 1401
    move/from16 p0, v0

    .line 1402
    .line 1403
    iget v0, v7, Landroidx/paging/n0;->c:I

    .line 1404
    .line 1405
    goto :goto_1d

    .line 1406
    :cond_2b
    move/from16 p0, v0

    .line 1407
    .line 1408
    iget v0, v8, Landroidx/paging/n0;->c:I

    .line 1409
    .line 1410
    :goto_1d
    if-ne v9, v10, :cond_2d

    .line 1411
    .line 1412
    iget-object v9, v7, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 1413
    .line 1414
    if-eqz v9, :cond_2c

    .line 1415
    .line 1416
    invoke-static {v9}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v9

    .line 1420
    check-cast v9, Ljava/lang/Number;

    .line 1421
    .line 1422
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 1423
    .line 1424
    .line 1425
    move-result v9

    .line 1426
    :goto_1e
    move v10, v9

    .line 1427
    move v9, v0

    .line 1428
    goto :goto_1f

    .line 1429
    :cond_2c
    iget-object v9, v7, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1430
    .line 1431
    invoke-static {v9}, Lbi/o;->s(Ljava/util/List;)I

    .line 1432
    .line 1433
    .line 1434
    move-result v9

    .line 1435
    goto :goto_1e

    .line 1436
    :cond_2d
    iget-object v9, v8, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 1437
    .line 1438
    if-eqz v9, :cond_2e

    .line 1439
    .line 1440
    invoke-static {v9}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v9

    .line 1444
    check-cast v9, Ljava/lang/Number;

    .line 1445
    .line 1446
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 1447
    .line 1448
    .line 1449
    move-result v9

    .line 1450
    goto :goto_1e

    .line 1451
    :cond_2e
    move v9, v0

    .line 1452
    const/4 v10, 0x0

    .line 1453
    :goto_1f
    invoke-static/range {v5 .. v10}, LBi/e;->b(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/n0;Landroidx/paging/n0;II)V

    .line 1454
    .line 1455
    .line 1456
    move/from16 v0, p0

    .line 1457
    .line 1458
    move-object v10, v8

    .line 1459
    move-object v8, v14

    .line 1460
    move-object v9, v15

    .line 1461
    move-object v14, v13

    .line 1462
    move-object v13, v12

    .line 1463
    move-object v12, v11

    .line 1464
    move-object v11, v2

    .line 1465
    goto :goto_20

    .line 1466
    :cond_2f
    move-object/from16 p0, v2

    .line 1467
    .line 1468
    move-object v9, v7

    .line 1469
    move-object v7, v5

    .line 1470
    move-object v5, v12

    .line 1471
    move-object v12, v9

    .line 1472
    move-object v9, v14

    .line 1473
    move-object v14, v11

    .line 1474
    move-object v11, v8

    .line 1475
    move-object v8, v13

    .line 1476
    move-object v13, v10

    .line 1477
    move-object/from16 v10, p0

    .line 1478
    .line 1479
    :goto_20
    iget-object v2, v10, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1480
    .line 1481
    check-cast v2, Ljava/util/Collection;

    .line 1482
    .line 1483
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1484
    .line 1485
    .line 1486
    move-result v2

    .line 1487
    if-nez v2, :cond_30

    .line 1488
    .line 1489
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1490
    .line 1491
    .line 1492
    invoke-static {v10}, Landroidx/paging/i0;->d(Landroidx/paging/n0;)Landroidx/paging/n0;

    .line 1493
    .line 1494
    .line 1495
    move-result-object v2

    .line 1496
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1497
    .line 1498
    .line 1499
    :cond_30
    iget-object v2, v9, Landroidx/paging/i0;->b:LT4/m0;

    .line 1500
    .line 1501
    iput-object v9, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1502
    .line 1503
    iput-object v8, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1504
    .line 1505
    iput-object v5, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1506
    .line 1507
    iput-object v14, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1508
    .line 1509
    iput-object v13, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1510
    .line 1511
    iput-object v12, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1512
    .line 1513
    iput-object v11, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1514
    .line 1515
    iput-object v10, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1516
    .line 1517
    iput-object v7, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1518
    .line 1519
    iput-object v5, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1520
    .line 1521
    iput-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 1522
    .line 1523
    iput v0, v3, Landroidx/paging/k0;->x:I

    .line 1524
    .line 1525
    const/4 v6, 0x7

    .line 1526
    iput v6, v3, Landroidx/paging/k0;->Q:I

    .line 1527
    .line 1528
    invoke-static {v10, v2, v3}, LBi/e;->h(Landroidx/paging/n0;LT4/m0;Lgi/c;)Ljava/lang/Object;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v2

    .line 1532
    if-ne v2, v4, :cond_31

    .line 1533
    .line 1534
    goto/16 :goto_2b

    .line 1535
    .line 1536
    :cond_31
    move-object v15, v5

    .line 1537
    goto/16 :goto_1

    .line 1538
    .line 1539
    :goto_21
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1540
    .line 1541
    .line 1542
    iget-object v2, v10, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1543
    .line 1544
    check-cast v2, Ljava/util/Collection;

    .line 1545
    .line 1546
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1547
    .line 1548
    .line 1549
    move-result v2

    .line 1550
    if-nez v2, :cond_32

    .line 1551
    .line 1552
    move-object v5, v10

    .line 1553
    goto :goto_22

    .line 1554
    :cond_32
    move-object v5, v7

    .line 1555
    :goto_22
    move-object v7, v12

    .line 1556
    move-object v10, v13

    .line 1557
    move-object v12, v15

    .line 1558
    move-object v13, v6

    .line 1559
    goto/16 :goto_1b

    .line 1560
    .line 1561
    :cond_33
    iget-object v2, v13, Landroidx/paging/C$b;->a:LT4/D;

    .line 1562
    .line 1563
    sget-object v5, LT4/D;->PREPEND:LT4/D;

    .line 1564
    .line 1565
    if-ne v2, v5, :cond_35

    .line 1566
    .line 1567
    iget-object v2, v14, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 1568
    .line 1569
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1570
    .line 1571
    .line 1572
    move-result v2

    .line 1573
    if-nez v2, :cond_35

    .line 1574
    .line 1575
    iget-object v2, v14, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 1576
    .line 1577
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v2

    .line 1581
    move-object v5, v2

    .line 1582
    check-cast v5, Landroidx/paging/n0;

    .line 1583
    .line 1584
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1585
    .line 1586
    .line 1587
    iget-object v2, v10, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1588
    .line 1589
    invoke-static {v2}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1590
    .line 1591
    .line 1592
    move-result-object v2

    .line 1593
    iget-object v6, v5, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1594
    .line 1595
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1596
    .line 1597
    .line 1598
    move-result-object v6

    .line 1599
    iput-object v14, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1600
    .line 1601
    iput-object v13, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1602
    .line 1603
    iput-object v12, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1604
    .line 1605
    iput-object v11, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1606
    .line 1607
    iput-object v10, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1608
    .line 1609
    iput-object v7, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1610
    .line 1611
    iput-object v5, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1612
    .line 1613
    const/4 v15, 0x0

    .line 1614
    iput-object v15, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1615
    .line 1616
    iput-object v15, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1617
    .line 1618
    iput-object v15, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1619
    .line 1620
    iput-boolean v1, v3, Landroidx/paging/k0;->l:Z

    .line 1621
    .line 1622
    iput v0, v3, Landroidx/paging/k0;->x:I

    .line 1623
    .line 1624
    const/16 v8, 0x8

    .line 1625
    .line 1626
    iput v8, v3, Landroidx/paging/k0;->Q:I

    .line 1627
    .line 1628
    iget-object v8, v14, Landroidx/paging/i0;->b:LT4/m0;

    .line 1629
    .line 1630
    invoke-virtual {v8, v2, v6, v3}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v2

    .line 1634
    if-ne v2, v4, :cond_1

    .line 1635
    .line 1636
    goto/16 :goto_2b

    .line 1637
    .line 1638
    :goto_23
    iget v9, v7, Landroidx/paging/n0;->c:I

    .line 1639
    .line 1640
    iget-object v10, v7, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 1641
    .line 1642
    if-eqz v10, :cond_34

    .line 1643
    .line 1644
    invoke-static {v10}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1645
    .line 1646
    .line 1647
    move-result-object v10

    .line 1648
    check-cast v10, Ljava/lang/Number;

    .line 1649
    .line 1650
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 1651
    .line 1652
    .line 1653
    move-result v10

    .line 1654
    goto :goto_24

    .line 1655
    :cond_34
    iget-object v10, v7, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1656
    .line 1657
    invoke-static {v10}, Lbi/o;->s(Ljava/util/List;)I

    .line 1658
    .line 1659
    .line 1660
    move-result v10

    .line 1661
    :goto_24
    invoke-static/range {v5 .. v10}, LBi/e;->b(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/n0;Landroidx/paging/n0;II)V

    .line 1662
    .line 1663
    .line 1664
    move-object v10, v7

    .line 1665
    move-object v7, v2

    .line 1666
    move v12, v0

    .line 1667
    move v2, v1

    .line 1668
    goto :goto_25

    .line 1669
    :cond_35
    move-object v5, v12

    .line 1670
    move v2, v1

    .line 1671
    move v12, v0

    .line 1672
    :goto_25
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1673
    .line 1674
    .line 1675
    move-result v0

    .line 1676
    const/16 v17, 0x1

    .line 1677
    .line 1678
    add-int/lit8 v0, v0, 0x1

    .line 1679
    .line 1680
    iget-object v1, v13, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 1681
    .line 1682
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 1683
    .line 1684
    .line 1685
    move-result v1

    .line 1686
    if-gt v0, v1, :cond_38

    .line 1687
    .line 1688
    move v7, v1

    .line 1689
    move v1, v0

    .line 1690
    move v0, v7

    .line 1691
    move-object v7, v10

    .line 1692
    move-object v10, v5

    .line 1693
    move v5, v12

    .line 1694
    move-object v12, v11

    .line 1695
    move-object v11, v7

    .line 1696
    move v7, v2

    .line 1697
    move-object v15, v14

    .line 1698
    move-object v14, v13

    .line 1699
    :goto_26
    iget-object v2, v14, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 1700
    .line 1701
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v2

    .line 1705
    check-cast v2, Landroidx/paging/n0;

    .line 1706
    .line 1707
    iget-object v6, v15, Landroidx/paging/i0;->b:LT4/m0;

    .line 1708
    .line 1709
    iput-object v15, v3, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1710
    .line 1711
    iput-object v14, v3, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1712
    .line 1713
    iput-object v10, v3, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1714
    .line 1715
    iput-object v12, v3, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1716
    .line 1717
    iput-object v11, v3, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1718
    .line 1719
    iput-object v10, v3, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1720
    .line 1721
    const/4 v8, 0x0

    .line 1722
    iput-object v8, v3, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1723
    .line 1724
    iput-object v8, v3, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1725
    .line 1726
    iput-object v8, v3, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1727
    .line 1728
    iput-object v8, v3, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1729
    .line 1730
    iput-boolean v7, v3, Landroidx/paging/k0;->l:Z

    .line 1731
    .line 1732
    iput v5, v3, Landroidx/paging/k0;->x:I

    .line 1733
    .line 1734
    iput v1, v3, Landroidx/paging/k0;->y:I

    .line 1735
    .line 1736
    iput v0, v3, Landroidx/paging/k0;->H:I

    .line 1737
    .line 1738
    const/16 v8, 0x9

    .line 1739
    .line 1740
    iput v8, v3, Landroidx/paging/k0;->Q:I

    .line 1741
    .line 1742
    invoke-static {v2, v6, v3}, LBi/e;->h(Landroidx/paging/n0;LT4/m0;Lgi/c;)Ljava/lang/Object;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v2

    .line 1746
    if-ne v2, v4, :cond_36

    .line 1747
    .line 1748
    goto/16 :goto_2b

    .line 1749
    .line 1750
    :cond_36
    move-object v13, v10

    .line 1751
    :goto_27
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1752
    .line 1753
    .line 1754
    if-eq v1, v0, :cond_37

    .line 1755
    .line 1756
    add-int/lit8 v1, v1, 0x1

    .line 1757
    .line 1758
    move-object v10, v13

    .line 1759
    goto :goto_26

    .line 1760
    :cond_37
    move-object v1, v3

    .line 1761
    move v2, v7

    .line 1762
    move-object v10, v12

    .line 1763
    move-object v0, v13

    .line 1764
    move-object v6, v14

    .line 1765
    move-object v3, v15

    .line 1766
    move v12, v5

    .line 1767
    goto :goto_29

    .line 1768
    :cond_38
    move-object v0, v11

    .line 1769
    move-object v11, v10

    .line 1770
    move-object v10, v0

    .line 1771
    move-object v1, v3

    .line 1772
    move-object v0, v5

    .line 1773
    :goto_28
    move-object v6, v13

    .line 1774
    move-object v3, v14

    .line 1775
    goto :goto_29

    .line 1776
    :cond_39
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 1777
    .line 1778
    const-string v1, "Empty collection can\'t be reduced."

    .line 1779
    .line 1780
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1781
    .line 1782
    .line 1783
    throw v0

    .line 1784
    :cond_3a
    move-object v1, v3

    .line 1785
    move-object v0, v7

    .line 1786
    goto :goto_28

    .line 1787
    :goto_29
    if-eqz v2, :cond_3e

    .line 1788
    .line 1789
    iget-boolean v2, v3, Landroidx/paging/i0;->j:Z

    .line 1790
    .line 1791
    if-nez v2, :cond_3e

    .line 1792
    .line 1793
    const/4 v5, 0x1

    .line 1794
    iput-boolean v5, v3, Landroidx/paging/i0;->j:Z

    .line 1795
    .line 1796
    if-eqz v12, :cond_3b

    .line 1797
    .line 1798
    iget-object v2, v3, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 1799
    .line 1800
    invoke-static {v2}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1801
    .line 1802
    .line 1803
    move-result-object v2

    .line 1804
    check-cast v2, Landroidx/paging/n0;

    .line 1805
    .line 1806
    goto :goto_2a

    .line 1807
    :cond_3b
    invoke-static {v11}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1808
    .line 1809
    .line 1810
    move-object v2, v11

    .line 1811
    :goto_2a
    iget-object v5, v2, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1812
    .line 1813
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v5

    .line 1817
    iput-object v3, v1, Landroidx/paging/k0;->a:Landroidx/paging/i0;

    .line 1818
    .line 1819
    iput-object v6, v1, Landroidx/paging/k0;->b:Landroidx/paging/C$b;

    .line 1820
    .line 1821
    iput-object v0, v1, Landroidx/paging/k0;->c:Ljava/util/ArrayList;

    .line 1822
    .line 1823
    iput-object v10, v1, Landroidx/paging/k0;->d:Ljava/util/ArrayList;

    .line 1824
    .line 1825
    iput-object v2, v1, Landroidx/paging/k0;->e:Ljava/lang/Object;

    .line 1826
    .line 1827
    iput-object v0, v1, Landroidx/paging/k0;->f:Ljava/lang/Object;

    .line 1828
    .line 1829
    const/4 v15, 0x0

    .line 1830
    iput-object v15, v1, Landroidx/paging/k0;->g:Ljava/lang/Object;

    .line 1831
    .line 1832
    iput-object v15, v1, Landroidx/paging/k0;->h:Ljava/lang/Object;

    .line 1833
    .line 1834
    iput-object v15, v1, Landroidx/paging/k0;->j:Ljava/lang/Object;

    .line 1835
    .line 1836
    iput-object v15, v1, Landroidx/paging/k0;->k:Ljava/util/ArrayList;

    .line 1837
    .line 1838
    const/16 v7, 0xa

    .line 1839
    .line 1840
    iput v7, v1, Landroidx/paging/k0;->Q:I

    .line 1841
    .line 1842
    iget-object v7, v3, Landroidx/paging/i0;->b:LT4/m0;

    .line 1843
    .line 1844
    invoke-virtual {v7, v5, v15, v1}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v1

    .line 1848
    if-ne v1, v4, :cond_3c

    .line 1849
    .line 1850
    :goto_2b
    return-object v4

    .line 1851
    :cond_3c
    move-object v5, v0

    .line 1852
    move-object v11, v5

    .line 1853
    move-object v12, v1

    .line 1854
    move-object v13, v2

    .line 1855
    move-object v4, v10

    .line 1856
    :goto_2c
    iget v15, v13, Landroidx/paging/n0;->c:I

    .line 1857
    .line 1858
    iget-object v0, v13, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 1859
    .line 1860
    if-eqz v0, :cond_3d

    .line 1861
    .line 1862
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1863
    .line 1864
    .line 1865
    move-result-object v0

    .line 1866
    check-cast v0, Ljava/lang/Number;

    .line 1867
    .line 1868
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1869
    .line 1870
    .line 1871
    move-result v0

    .line 1872
    :goto_2d
    move/from16 v16, v0

    .line 1873
    .line 1874
    goto :goto_2e

    .line 1875
    :cond_3d
    iget-object v0, v13, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 1876
    .line 1877
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 1878
    .line 1879
    .line 1880
    move-result v0

    .line 1881
    goto :goto_2d

    .line 1882
    :goto_2e
    const/4 v14, 0x0

    .line 1883
    invoke-static/range {v11 .. v16}, LBi/e;->b(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/n0;Landroidx/paging/n0;II)V

    .line 1884
    .line 1885
    .line 1886
    move-object v10, v4

    .line 1887
    move-object/from16 v19, v5

    .line 1888
    .line 1889
    :goto_2f
    const/4 v0, 0x0

    .line 1890
    goto :goto_30

    .line 1891
    :cond_3e
    move-object/from16 v19, v0

    .line 1892
    .line 1893
    goto :goto_2f

    .line 1894
    :goto_30
    iput-boolean v0, v3, Landroidx/paging/i0;->d:Z

    .line 1895
    .line 1896
    iput-boolean v0, v3, Landroidx/paging/i0;->e:Z

    .line 1897
    .line 1898
    iget-object v1, v6, Landroidx/paging/C$b;->a:LT4/D;

    .line 1899
    .line 1900
    sget-object v2, LT4/D;->APPEND:LT4/D;

    .line 1901
    .line 1902
    iget-object v3, v3, Landroidx/paging/i0;->c:Ljava/util/ArrayList;

    .line 1903
    .line 1904
    if-ne v1, v2, :cond_3f

    .line 1905
    .line 1906
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1907
    .line 1908
    .line 1909
    goto :goto_31

    .line 1910
    :cond_3f
    invoke-virtual {v3, v0, v10}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 1911
    .line 1912
    .line 1913
    :goto_31
    new-instance v17, Landroidx/paging/C$b;

    .line 1914
    .line 1915
    iget-object v0, v6, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 1916
    .line 1917
    iget-object v1, v6, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 1918
    .line 1919
    iget-object v2, v6, Landroidx/paging/C$b;->a:LT4/D;

    .line 1920
    .line 1921
    iget v3, v6, Landroidx/paging/C$b;->c:I

    .line 1922
    .line 1923
    iget v4, v6, Landroidx/paging/C$b;->d:I

    .line 1924
    .line 1925
    move-object/from16 v22, v0

    .line 1926
    .line 1927
    move-object/from16 v23, v1

    .line 1928
    .line 1929
    move-object/from16 v18, v2

    .line 1930
    .line 1931
    move/from16 v20, v3

    .line 1932
    .line 1933
    move/from16 v21, v4

    .line 1934
    .line 1935
    invoke-direct/range {v17 .. v23}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 1936
    .line 1937
    .line 1938
    return-object v17

    .line 1939
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Landroidx/paging/C$d;Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p2, Landroidx/paging/l0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/l0;

    .line 7
    .line 8
    iget v1, v0, Landroidx/paging/l0;->j:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/l0;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/l0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/l0;-><init>(Landroidx/paging/i0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/l0;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Landroidx/paging/l0;->j:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget p0, v0, Landroidx/paging/l0;->f:I

    .line 37
    .line 38
    iget p1, v0, Landroidx/paging/l0;->e:I

    .line 39
    .line 40
    iget-object v2, v0, Landroidx/paging/l0;->d:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v4, v0, Landroidx/paging/l0;->c:Ljava/util/List;

    .line 43
    .line 44
    check-cast v4, Ljava/util/List;

    .line 45
    .line 46
    iget-object v5, v0, Landroidx/paging/l0;->b:Landroidx/paging/C$d;

    .line 47
    .line 48
    iget-object v6, v0, Landroidx/paging/l0;->a:Landroidx/paging/i0;

    .line 49
    .line 50
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object v9, v6

    .line 54
    move v6, p0

    .line 55
    move-object p0, v9

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v2, p1, Landroidx/paging/C$d;->a:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-ltz v2, :cond_7

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    :goto_1
    iget-object v5, p1, Landroidx/paging/C$d;->a:Ljava/util/List;

    .line 83
    .line 84
    add-int/lit8 v6, v4, -0x1

    .line 85
    .line 86
    invoke-static {v6, v5}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    iget-object v6, p1, Landroidx/paging/C$d;->a:Ljava/util/List;

    .line 91
    .line 92
    invoke-static {v4, v6}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    iget-object v7, p0, Landroidx/paging/i0;->b:LT4/m0;

    .line 97
    .line 98
    iput-object p0, v0, Landroidx/paging/l0;->a:Landroidx/paging/i0;

    .line 99
    .line 100
    iput-object p1, v0, Landroidx/paging/l0;->b:Landroidx/paging/C$d;

    .line 101
    .line 102
    move-object v8, p2

    .line 103
    check-cast v8, Ljava/util/List;

    .line 104
    .line 105
    iput-object v8, v0, Landroidx/paging/l0;->c:Ljava/util/List;

    .line 106
    .line 107
    iput-object v6, v0, Landroidx/paging/l0;->d:Ljava/lang/Object;

    .line 108
    .line 109
    iput v4, v0, Landroidx/paging/l0;->e:I

    .line 110
    .line 111
    iput v2, v0, Landroidx/paging/l0;->f:I

    .line 112
    .line 113
    iput v3, v0, Landroidx/paging/l0;->j:I

    .line 114
    .line 115
    invoke-virtual {v7, v5, v6, v0}, LT4/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    if-ne v5, v1, :cond_3

    .line 120
    .line 121
    return-object v1

    .line 122
    :cond_3
    move-object v9, v5

    .line 123
    move-object v5, p1

    .line 124
    move p1, v4

    .line 125
    move-object v4, p2

    .line 126
    move-object p2, v9

    .line 127
    move-object v9, v6

    .line 128
    move v6, v2

    .line 129
    move-object v2, v9

    .line 130
    :goto_2
    if-eqz p2, :cond_4

    .line 131
    .line 132
    invoke-interface {v4, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v2, :cond_5

    .line 136
    .line 137
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    :cond_5
    if-eq p1, v6, :cond_6

    .line 141
    .line 142
    add-int/lit8 p1, p1, 0x1

    .line 143
    .line 144
    move-object p2, v4

    .line 145
    move v2, v6

    .line 146
    move v4, p1

    .line 147
    move-object p1, v5

    .line 148
    goto :goto_1

    .line 149
    :cond_6
    move-object p2, v4

    .line 150
    move-object p1, v5

    .line 151
    :cond_7
    new-instance p0, Landroidx/paging/C$d;

    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    invoke-direct {p0, p2}, Landroidx/paging/C$d;-><init>(Ljava/util/List;)V

    .line 157
    .line 158
    .line 159
    return-object p0
.end method
