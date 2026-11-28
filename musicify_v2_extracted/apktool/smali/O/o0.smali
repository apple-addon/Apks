.class public final LO/o0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/o0$a;
    }
.end annotation


# instance fields
.field public final a:LO/m1;

.field public final b:LO/q;

.field public final c:LO/Z0;

.field public d:LO1/c;

.field public final e:LPj/c;

.field public f:Z

.field public g:LNj/J0;

.field public final h:LO/A0;


# direct methods
.method public constructor <init>(LO/m1;LO/q;LO/Z0;LO1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/o0;->a:LO/m1;

    .line 5
    .line 6
    iput-object p2, p0, LO/o0;->b:LO/q;

    .line 7
    .line 8
    iput-object p3, p0, LO/o0;->c:LO/Z0;

    .line 9
    .line 10
    iput-object p4, p0, LO/o0;->d:LO1/c;

    .line 11
    .line 12
    const/4 p1, 0x6

    .line 13
    const p2, 0x7fffffff

    .line 14
    .line 15
    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-static {p2, p1, p3}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, LO/o0;->e:LPj/c;

    .line 22
    .line 23
    new-instance p1, LO/A0;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance p2, Lj1/d;

    .line 29
    .line 30
    invoke-direct {p2}, Lj1/d;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p2, p1, LO/A0;->a:Ljava/lang/Object;

    .line 34
    .line 35
    new-instance p2, Lj1/d;

    .line 36
    .line 37
    invoke-direct {p2}, Lj1/d;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p2, p1, LO/A0;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iput-object p1, p0, LO/o0;->h:LO/A0;

    .line 43
    .line 44
    return-void
.end method

.method public static final a(LO/o0;LO/m1;LO/o0$a;FFLgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v1, p5

    .line 8
    .line 9
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    instance-of v2, v1, LO/r0;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    move-object v2, v1

    .line 17
    check-cast v2, LO/r0;

    .line 18
    .line 19
    iget v3, v2, LO/r0;->f:I

    .line 20
    .line 21
    const/high16 v4, -0x80000000

    .line 22
    .line 23
    and-int v6, v3, v4

    .line 24
    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    sub-int/2addr v3, v4

    .line 28
    iput v3, v2, LO/r0;->f:I

    .line 29
    .line 30
    :goto_0
    move-object v9, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    new-instance v2, LO/r0;

    .line 33
    .line 34
    invoke-direct {v2, v5, v1}, LO/r0;-><init>(LO/o0;Lgi/c;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :goto_1
    iget-object v1, v9, LO/r0;->d:Ljava/lang/Object;

    .line 39
    .line 40
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 41
    .line 42
    iget v2, v9, LO/r0;->f:I

    .line 43
    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x2

    .line 46
    const/4 v13, 0x1

    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    if-eq v2, v13, :cond_2

    .line 50
    .line 51
    if-ne v2, v12, :cond_1

    .line 52
    .line 53
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_2
    iget v0, v9, LO/r0;->c:F

    .line 67
    .line 68
    iget-object v2, v9, LO/r0;->b:Lkotlin/jvm/internal/C;

    .line 69
    .line 70
    iget-object v3, v9, LO/r0;->a:LO/m1;

    .line 71
    .line 72
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-static {v1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iput-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-virtual {v5, v0}, LO/o0;->f(LO/o0$a;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, v5, LO/o0;->e:LPj/c;

    .line 86
    .line 87
    invoke-static {v0}, LO/o0;->e(LPj/c;)LO/o0$a;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v5, v0}, LO/o0;->f(LO/o0$a;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v1, LO/o0$a;

    .line 99
    .line 100
    invoke-virtual {v1, v0}, LO/o0$a;->a(LO/o0$a;)LO/o0$a;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iput-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 105
    .line 106
    :cond_4
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 107
    .line 108
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 109
    .line 110
    .line 111
    iget-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, LO/o0$a;

    .line 114
    .line 115
    iget-wide v14, v0, LO/o0$a;->a:J

    .line 116
    .line 117
    invoke-virtual {v7, v14, v15}, LO/m1;->e(J)J

    .line 118
    .line 119
    .line 120
    move-result-wide v14

    .line 121
    invoke-virtual {v7, v14, v15}, LO/m1;->g(J)F

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    iput v0, v1, Lkotlin/jvm/internal/C;->a:F

    .line 126
    .line 127
    invoke-static {v0}, LO/m0;->a(F)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object v0

    .line 136
    :cond_5
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 137
    .line 138
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 139
    .line 140
    .line 141
    const/16 v0, 0x1e

    .line 142
    .line 143
    invoke-static {v11, v11, v0}, LGj/p;->b(FFI)LI/n;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iput-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 148
    .line 149
    new-instance v0, LO/t0;

    .line 150
    .line 151
    const/4 v8, 0x0

    .line 152
    move/from16 v4, p3

    .line 153
    .line 154
    move/from16 v6, p4

    .line 155
    .line 156
    invoke-direct/range {v0 .. v8}, LO/t0;-><init>(Lkotlin/jvm/internal/C;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;FLO/o0;FLO/m1;Lkotlin/coroutines/Continuation;)V

    .line 157
    .line 158
    .line 159
    iput-object v7, v9, LO/r0;->a:LO/m1;

    .line 160
    .line 161
    iput-object v1, v9, LO/r0;->b:Lkotlin/jvm/internal/C;

    .line 162
    .line 163
    iput v6, v9, LO/r0;->c:F

    .line 164
    .line 165
    iput v13, v9, LO/r0;->f:I

    .line 166
    .line 167
    invoke-virtual {v5, v7, v0, v9}, LO/o0;->g(LO/m1;LO/t0;Lgi/c;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-ne v0, v10, :cond_6

    .line 172
    .line 173
    goto/16 :goto_5

    .line 174
    .line 175
    :cond_6
    move-object v2, v1

    .line 176
    move v0, v6

    .line 177
    move-object v3, v7

    .line 178
    :goto_2
    iget-object v1, v5, LO/o0;->h:LO/A0;

    .line 179
    .line 180
    iget-object v4, v1, LO/A0;->a:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v4, Lj1/d;

    .line 183
    .line 184
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 185
    .line 186
    .line 187
    invoke-virtual {v4, v6}, Lj1/d;->b(F)F

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    iget-object v1, v1, LO/A0;->b:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v1, Lj1/d;

    .line 194
    .line 195
    invoke-virtual {v1, v6}, Lj1/d;->b(F)F

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    invoke-static {v4, v1}, LJi/e;->b(FF)J

    .line 200
    .line 201
    .line 202
    move-result-wide v6

    .line 203
    const-wide/16 v13, 0x0

    .line 204
    .line 205
    cmp-long v1, v6, v13

    .line 206
    .line 207
    if-nez v1, :cond_9

    .line 208
    .line 209
    iget v1, v2, Lkotlin/jvm/internal/C;->a:F

    .line 210
    .line 211
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    const/16 v4, 0x64

    .line 216
    .line 217
    int-to-float v4, v4

    .line 218
    div-float/2addr v1, v4

    .line 219
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    iget v1, v2, Lkotlin/jvm/internal/C;->a:F

    .line 224
    .line 225
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    invoke-virtual {v3, v1}, LO/m1;->d(F)F

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    mul-float/2addr v1, v0

    .line 234
    const/16 v0, 0x3e8

    .line 235
    .line 236
    int-to-float v0, v0

    .line 237
    mul-float/2addr v1, v0

    .line 238
    cmpg-float v0, v1, v11

    .line 239
    .line 240
    if-nez v0, :cond_7

    .line 241
    .line 242
    move-wide v6, v13

    .line 243
    goto :goto_4

    .line 244
    :cond_7
    iget-object v0, v3, LO/m1;->d:LO/D0;

    .line 245
    .line 246
    sget-object v2, LO/D0;->Horizontal:LO/D0;

    .line 247
    .line 248
    if-ne v0, v2, :cond_8

    .line 249
    .line 250
    invoke-static {v1, v11}, LJi/e;->b(FF)J

    .line 251
    .line 252
    .line 253
    move-result-wide v0

    .line 254
    :goto_3
    move-wide v6, v0

    .line 255
    goto :goto_4

    .line 256
    :cond_8
    invoke-static {v11, v1}, LJi/e;->b(FF)J

    .line 257
    .line 258
    .line 259
    move-result-wide v0

    .line 260
    goto :goto_3

    .line 261
    :cond_9
    :goto_4
    const/4 v0, 0x0

    .line 262
    iput-object v0, v9, LO/r0;->a:LO/m1;

    .line 263
    .line 264
    iput-object v0, v9, LO/r0;->b:Lkotlin/jvm/internal/C;

    .line 265
    .line 266
    iput v12, v9, LO/r0;->f:I

    .line 267
    .line 268
    iget-object v1, v5, LO/o0;->c:LO/Z0;

    .line 269
    .line 270
    iget-object v1, v1, Lkotlin/jvm/internal/a;->a:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v1, LO/a1;

    .line 273
    .line 274
    iget-object v2, v1, LO/a1;->m0:Lh1/b;

    .line 275
    .line 276
    invoke-virtual {v2}, Lh1/b;->c()LNj/G;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    new-instance v3, LO/b1;

    .line 281
    .line 282
    invoke-direct {v3, v1, v6, v7, v0}, LO/b1;-><init>(LO/a1;JLkotlin/coroutines/Continuation;)V

    .line 283
    .line 284
    .line 285
    const/4 v1, 0x3

    .line 286
    invoke-static {v2, v0, v0, v3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 287
    .line 288
    .line 289
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 290
    .line 291
    if-ne v0, v10, :cond_a

    .line 292
    .line 293
    :goto_5
    return-object v10

    .line 294
    :cond_a
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 295
    .line 296
    return-object v0
.end method

.method public static final b(LO/o0;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/C;LO/m1;Lkotlin/jvm/internal/F;JLgi/c;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-wide/from16 v0, p5

    .line 2
    .line 3
    move-object/from16 v2, p7

    .line 4
    .line 5
    instance-of v3, v2, LO/u0;

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    move-object v3, v2

    .line 10
    check-cast v3, LO/u0;

    .line 11
    .line 12
    iget v4, v3, LO/u0;->g:I

    .line 13
    .line 14
    const/high16 v5, -0x80000000

    .line 15
    .line 16
    and-int v6, v4, v5

    .line 17
    .line 18
    if-eqz v6, :cond_0

    .line 19
    .line 20
    sub-int/2addr v4, v5

    .line 21
    iput v4, v3, LO/u0;->g:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, LO/u0;

    .line 25
    .line 26
    invoke-direct {v3, v2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v2, v3, LO/u0;->f:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v5, v3, LO/u0;->g:I

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v5, :cond_2

    .line 37
    .line 38
    if-ne v5, v6, :cond_1

    .line 39
    .line 40
    iget-object p0, v3, LO/u0;->e:Lkotlin/jvm/internal/F;

    .line 41
    .line 42
    iget-object v0, v3, LO/u0;->d:LO/m1;

    .line 43
    .line 44
    iget-object v1, v3, LO/u0;->c:Lkotlin/jvm/internal/C;

    .line 45
    .line 46
    iget-object v4, v3, LO/u0;->b:Lkotlin/jvm/internal/F;

    .line 47
    .line 48
    iget-object v3, v3, LO/u0;->a:LO/o0;

    .line 49
    .line 50
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object v9, p0

    .line 54
    move-object v8, v0

    .line 55
    move-object p0, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    const-wide/16 v7, 0x0

    .line 69
    .line 70
    cmp-long v2, v0, v7

    .line 71
    .line 72
    if-gez v2, :cond_3

    .line 73
    .line 74
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_3
    new-instance v2, LO/v0;

    .line 78
    .line 79
    const/4 v5, 0x0

    .line 80
    invoke-direct {v2, p0, v5}, LO/v0;-><init>(LO/o0;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    iput-object p0, v3, LO/u0;->a:LO/o0;

    .line 84
    .line 85
    iput-object p1, v3, LO/u0;->b:Lkotlin/jvm/internal/F;

    .line 86
    .line 87
    move-object/from16 v7, p2

    .line 88
    .line 89
    iput-object v7, v3, LO/u0;->c:Lkotlin/jvm/internal/C;

    .line 90
    .line 91
    move-object/from16 v8, p3

    .line 92
    .line 93
    iput-object v8, v3, LO/u0;->d:LO/m1;

    .line 94
    .line 95
    move-object/from16 v9, p4

    .line 96
    .line 97
    iput-object v9, v3, LO/u0;->e:Lkotlin/jvm/internal/F;

    .line 98
    .line 99
    iput v6, v3, LO/u0;->g:I

    .line 100
    .line 101
    invoke-static {v0, v1, v2, v3}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-ne v2, v4, :cond_4

    .line 106
    .line 107
    return-object v4

    .line 108
    :cond_4
    move-object v4, p1

    .line 109
    move-object v1, v7

    .line 110
    :goto_1
    check-cast v2, LO/o0$a;

    .line 111
    .line 112
    if-eqz v2, :cond_5

    .line 113
    .line 114
    iget-object v0, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v0, LO/o0$a;

    .line 117
    .line 118
    iget-boolean v0, v0, LO/o0$a;->c:Z

    .line 119
    .line 120
    new-instance v3, LO/o0$a;

    .line 121
    .line 122
    iget-wide v10, v2, LO/o0$a;->a:J

    .line 123
    .line 124
    iget-wide v12, v2, LO/o0$a;->b:J

    .line 125
    .line 126
    move/from16 p6, v0

    .line 127
    .line 128
    move-object p1, v3

    .line 129
    move-wide/from16 p2, v10

    .line 130
    .line 131
    move-wide/from16 p4, v12

    .line 132
    .line 133
    invoke-direct/range {p1 .. p6}, LO/o0$a;-><init>(JJZ)V

    .line 134
    .line 135
    .line 136
    move-object v0, p1

    .line 137
    iput-object v0, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 138
    .line 139
    invoke-virtual {v8, v10, v11}, LO/m1;->e(J)J

    .line 140
    .line 141
    .line 142
    move-result-wide v3

    .line 143
    invoke-virtual {v8, v3, v4}, LO/m1;->i(J)F

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    iput v0, v1, Lkotlin/jvm/internal/C;->a:F

    .line 148
    .line 149
    const/16 v0, 0x1e

    .line 150
    .line 151
    const/4 v3, 0x0

    .line 152
    invoke-static {v3, v3, v0}, LGj/p;->b(FFI)LI/n;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iput-object v0, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 157
    .line 158
    invoke-virtual {p0, v2}, LO/o0;->f(LO/o0$a;)V

    .line 159
    .line 160
    .line 161
    iget p0, v1, Lkotlin/jvm/internal/C;->a:F

    .line 162
    .line 163
    invoke-static {p0}, LO/m0;->a(F)Z

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    xor-int/2addr p0, v6

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    const/4 p0, 0x0

    .line 170
    :goto_2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    return-object p0
.end method

.method public static e(LPj/c;)LO/o0$a;
    .locals 2

    .line 1
    new-instance v0, LI/x0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LO/x0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p0, v0, v1}, LO/x0;-><init>(LI/x0;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/q;->l(Loi/p;)LFj/j;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :goto_0
    invoke-virtual {p0}, LFj/j;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, LFj/j;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LO/o0$a;

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    :goto_1
    move-object v1, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v1, v0}, LO/o0$a;->a(LO/o0$a;)LO/o0$a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    return-object v1
.end method


# virtual methods
.method public final c(LO/B0;F)F
    .locals 2

    .line 1
    iget-object p0, p0, LO/o0;->a:LO/m1;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LO/m1;->d(F)F

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p2}, LO/m1;->h(F)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-interface {p1, v0, v1}, LO/B0;->a(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {p0, p1, p2}, LO/m1;->e(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    invoke-virtual {p0, p1, p2}, LO/m1;->g(J)F

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final d(Li1/o;J)Z
    .locals 10

    .line 1
    iget-object p2, p0, LO/o0;->b:LO/q;

    .line 2
    .line 3
    iget-object p2, p2, LO/q;->a:Landroid/view/ViewConfiguration;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledVerticalScrollFactor()F

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    neg-float p3, p3

    .line 10
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledHorizontalScrollFactor()F

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    neg-float p2, p2

    .line 15
    iget-object v0, p1, Li1/o;->a:Ljava/lang/Object;

    .line 16
    .line 17
    new-instance v1, LU0/c;

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    invoke-direct {v1, v2, v3}, LU0/c;-><init>(J)V

    .line 22
    .line 23
    .line 24
    move-object v2, v0

    .line 25
    check-cast v2, Ljava/util/Collection;

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x0

    .line 32
    move v4, v3

    .line 33
    :goto_0
    iget-wide v5, v1, LU0/c;->a:J

    .line 34
    .line 35
    if-ge v4, v2, :cond_0

    .line 36
    .line 37
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Li1/x;

    .line 42
    .line 43
    iget-wide v7, v1, Li1/x;->j:J

    .line 44
    .line 45
    invoke-static {v5, v6, v7, v8}, LU0/c;->f(JJ)J

    .line 46
    .line 47
    .line 48
    move-result-wide v5

    .line 49
    new-instance v1, LU0/c;

    .line 50
    .line 51
    invoke-direct {v1, v5, v6}, LU0/c;-><init>(J)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v4, v4, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/16 v0, 0x20

    .line 58
    .line 59
    shr-long v1, v5, v0

    .line 60
    .line 61
    long-to-int v1, v1

    .line 62
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    mul-float/2addr v1, p2

    .line 67
    const-wide v7, 0xffffffffL

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    and-long v4, v5, v7

    .line 73
    .line 74
    long-to-int p2, v4

    .line 75
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    mul-float/2addr p2, p3

    .line 80
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    int-to-long v1, p3

    .line 85
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    int-to-long p2, p2

    .line 90
    shl-long v0, v1, v0

    .line 91
    .line 92
    and-long/2addr p2, v7

    .line 93
    or-long v5, v0, p2

    .line 94
    .line 95
    iget-object p2, p0, LO/o0;->a:LO/m1;

    .line 96
    .line 97
    invoke-virtual {p2, v5, v6}, LO/m1;->e(J)J

    .line 98
    .line 99
    .line 100
    move-result-wide v0

    .line 101
    invoke-virtual {p2, v0, v1}, LO/m1;->i(J)F

    .line 102
    .line 103
    .line 104
    move-result p3

    .line 105
    const/4 v0, 0x0

    .line 106
    cmpg-float v1, p3, v0

    .line 107
    .line 108
    if-nez v1, :cond_1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    cmpl-float p3, p3, v0

    .line 112
    .line 113
    if-lez p3, :cond_2

    .line 114
    .line 115
    iget-object p2, p2, LO/m1;->a:LO/e1;

    .line 116
    .line 117
    invoke-interface {p2}, LO/e1;->d()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    goto :goto_1

    .line 122
    :cond_2
    iget-object p2, p2, LO/m1;->a:LO/e1;

    .line 123
    .line 124
    invoke-interface {p2}, LO/e1;->c()Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    :goto_1
    if-eqz v3, :cond_3

    .line 129
    .line 130
    iget-object p0, p0, LO/o0;->e:LPj/c;

    .line 131
    .line 132
    new-instance v4, LO/o0$a;

    .line 133
    .line 134
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 135
    .line 136
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Li1/x;

    .line 141
    .line 142
    iget-wide v7, p1, Li1/x;->b:J

    .line 143
    .line 144
    const/4 v9, 0x0

    .line 145
    invoke-direct/range {v4 .. v9}, LO/o0$a;-><init>(JJZ)V

    .line 146
    .line 147
    .line 148
    invoke-interface {p0, v4}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    instance-of p0, p0, LPj/l$b;

    .line 153
    .line 154
    xor-int/lit8 p0, p0, 0x1

    .line 155
    .line 156
    return p0

    .line 157
    :cond_3
    iget-boolean p0, p0, LO/o0;->f:Z

    .line 158
    .line 159
    return p0
.end method

.method public final f(LO/o0$a;)V
    .locals 7

    .line 1
    iget-wide v0, p1, LO/o0$a;->b:J

    .line 2
    .line 3
    iget-object p0, p0, LO/o0;->h:LO/A0;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x20

    .line 9
    .line 10
    iget-wide v3, p1, LO/o0$a;->a:J

    .line 11
    .line 12
    shr-long v5, v3, v2

    .line 13
    .line 14
    long-to-int p1, v5

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget-object v2, p0, LO/A0;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lj1/d;

    .line 22
    .line 23
    invoke-virtual {v2, v0, v1, p1}, Lj1/d;->a(JF)V

    .line 24
    .line 25
    .line 26
    const-wide v5, 0xffffffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    and-long v2, v3, v5

    .line 32
    .line 33
    long-to-int p1, v2

    .line 34
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget-object p0, p0, LO/A0;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lj1/d;

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1, p1}, Lj1/d;->a(JF)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final g(LO/m1;LO/t0;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, LO/y0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LO/y0;

    .line 7
    .line 8
    iget v1, v0, LO/y0;->c:I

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
    iput v1, v0, LO/y0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/y0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LO/y0;-><init>(LO/o0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LO/y0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/y0;->c:I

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-boolean v3, p0, LO/o0;->f:Z

    .line 52
    .line 53
    new-instance p3, LO/z0;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {p3, p1, p2, v2}, LO/z0;-><init>(LO/m1;LO/t0;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    iput v3, v0, LO/y0;->c:I

    .line 60
    .line 61
    new-instance p1, LNj/K0;

    .line 62
    .line 63
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-direct {p1, v0, p2}, LUj/u;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v3, p1, p3}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 78
    iput-boolean p1, p0, LO/o0;->f:Z

    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
