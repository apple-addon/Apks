.class public LCk/K;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCk/K$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LCk/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LCk/n<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:LNj/G;

.field public final c:Lz0/t0;

.field public final d:F

.field public final e:LCk/a;

.field public final f:LCk/u0;

.field public final g:LCk/t0;

.field public final h:LO1/n;

.field public final i:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LU0/d;",
            "LU0/d;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LZj/c;

.field public final k:Lz0/C0;

.field public final l:Lz0/M;

.field public final m:Lz0/C0;

.field public final n:Lz0/C0;

.field public final o:Lz0/C0;

.field public final p:Lz0/C0;

.field public q:J

.field public final r:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Lz0/C0;

.field public final t:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LU0/c;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final u:LQj/m0;


# direct methods
.method public constructor <init>(LCk/n;LNj/G;Lz0/t0;FLCk/a;LCk/u0;LCk/t0;LO1/n;Loi/p;I)V
    .locals 1

    .line 1
    and-int/lit8 v0, p10, 0x40

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p7, LCk/t0;->SWAP:LCk/t0;

    .line 6
    .line 7
    :cond_0
    and-int/lit16 p10, p10, 0x200

    .line 8
    .line 9
    if-eqz p10, :cond_1

    .line 10
    .line 11
    new-instance p9, LCk/B;

    .line 12
    .line 13
    const/4 p10, 0x0

    .line 14
    invoke-direct {p9, p10}, LCk/B;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    const-string p10, "scrollMoveMode"

    .line 18
    .line 19
    invoke-static {p7, p10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LCk/K;->a:LCk/n;

    .line 26
    .line 27
    iput-object p2, p0, LCk/K;->b:LNj/G;

    .line 28
    .line 29
    iput-object p3, p0, LCk/K;->c:Lz0/t0;

    .line 30
    .line 31
    iput p4, p0, LCk/K;->d:F

    .line 32
    .line 33
    iput-object p5, p0, LCk/K;->e:LCk/a;

    .line 34
    .line 35
    iput-object p6, p0, LCk/K;->f:LCk/u0;

    .line 36
    .line 37
    iput-object p7, p0, LCk/K;->g:LCk/t0;

    .line 38
    .line 39
    iput-object p8, p0, LCk/K;->h:LO1/n;

    .line 40
    .line 41
    iput-object p9, p0, LCk/K;->i:Loi/p;

    .line 42
    .line 43
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, LCk/K;->j:LZj/c;

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p0, LCk/K;->k:Lz0/C0;

    .line 55
    .line 56
    new-instance p2, LCk/C;

    .line 57
    .line 58
    const/4 p3, 0x0

    .line 59
    invoke-direct {p2, p0, p3}, LCk/C;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    invoke-static {p2}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iput-object p2, p0, LCk/K;->l:Lz0/M;

    .line 67
    .line 68
    new-instance p2, LU0/c;

    .line 69
    .line 70
    const-wide/16 p3, 0x0

    .line 71
    .line 72
    invoke-direct {p2, p3, p4}, LU0/c;-><init>(J)V

    .line 73
    .line 74
    .line 75
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    iput-object p2, p0, LCk/K;->m:Lz0/C0;

    .line 80
    .line 81
    new-instance p2, LO1/j;

    .line 82
    .line 83
    invoke-direct {p2, p3, p4}, LO1/j;-><init>(J)V

    .line 84
    .line 85
    .line 86
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    iput-object p2, p0, LCk/K;->n:Lz0/C0;

    .line 91
    .line 92
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    iput-object p2, p0, LCk/K;->o:Lz0/C0;

    .line 97
    .line 98
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    iput-object p2, p0, LCk/K;->p:Lz0/C0;

    .line 103
    .line 104
    iput-wide p3, p0, LCk/K;->q:J

    .line 105
    .line 106
    new-instance p2, Ljava/util/HashSet;

    .line 107
    .line 108
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, LCk/K;->r:Ljava/util/HashSet;

    .line 112
    .line 113
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    iput-object p2, p0, LCk/K;->s:Lz0/C0;

    .line 118
    .line 119
    new-instance p2, LI/c;

    .line 120
    .line 121
    new-instance p5, LU0/c;

    .line 122
    .line 123
    invoke-direct {p5, p3, p4}, LU0/c;-><init>(J)V

    .line 124
    .line 125
    .line 126
    sget-object p3, LI/i1;->f:LI/T0;

    .line 127
    .line 128
    const/16 p4, 0xc

    .line 129
    .line 130
    invoke-direct {p2, p5, p3, p1, p4}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 131
    .line 132
    .line 133
    iput-object p2, p0, LCk/K;->t:LI/c;

    .line 134
    .line 135
    new-instance p1, LCk/D;

    .line 136
    .line 137
    const/4 p2, 0x0

    .line 138
    invoke-direct {p1, p0, p2}, LCk/D;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    invoke-static {p1}, LC4/f;->l(Loi/a;)LQj/m0;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, LCk/K;->u:LQj/m0;

    .line 146
    .line 147
    return-void
.end method

.method public static final a(LCk/K;LCk/u0$a;Lgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    instance-of v2, v1, LCk/L;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, LCk/L;

    .line 14
    .line 15
    iget v3, v2, LCk/L;->e:I

    .line 16
    .line 17
    const/high16 v4, -0x80000000

    .line 18
    .line 19
    and-int v5, v3, v4

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    sub-int/2addr v3, v4

    .line 24
    iput v3, v2, LCk/L;->e:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v2, LCk/L;

    .line 28
    .line 29
    invoke-direct {v2, v0, v1}, LCk/L;-><init>(LCk/K;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v1, v2, LCk/L;->c:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v4, v2, LCk/L;->e:I

    .line 37
    .line 38
    const/4 v5, 0x2

    .line 39
    const/4 v6, 0x1

    .line 40
    if-eqz v4, :cond_3

    .line 41
    .line 42
    if-eq v4, v6, :cond_2

    .line 43
    .line 44
    if-ne v4, v5, :cond_1

    .line 45
    .line 46
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_e

    .line 50
    .line 51
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0

    .line 59
    :cond_2
    iget-object v0, v2, LCk/L;->b:LCk/u0$a;

    .line 60
    .line 61
    iget-object v4, v2, LCk/L;->a:LCk/K;

    .line 62
    .line 63
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object v7, v4

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, v2, LCk/L;->a:LCk/K;

    .line 72
    .line 73
    move-object/from16 v1, p1

    .line 74
    .line 75
    iput-object v1, v2, LCk/L;->b:LCk/u0$a;

    .line 76
    .line 77
    iput v6, v2, LCk/L;->e:I

    .line 78
    .line 79
    iget-object v4, v0, LCk/K;->j:LZj/c;

    .line 80
    .line 81
    invoke-virtual {v4, v2}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    if-ne v4, v3, :cond_4

    .line 86
    .line 87
    goto/16 :goto_d

    .line 88
    .line 89
    :cond_4
    move-object v7, v0

    .line 90
    move-object v0, v1

    .line 91
    :goto_1
    invoke-virtual {v7}, LCk/K;->d()LCk/l;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const/4 v4, 0x0

    .line 96
    iget-object v13, v7, LCk/K;->j:LZj/c;

    .line 97
    .line 98
    if-nez v1, :cond_5

    .line 99
    .line 100
    invoke-virtual {v13, v4}, LZj/c;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_5
    sget-object v14, LCk/K$a;->c:[I

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    aget v8, v14, v8

    .line 113
    .line 114
    iget-object v9, v7, LCk/K;->a:LCk/n;

    .line 115
    .line 116
    if-eq v8, v6, :cond_7

    .line 117
    .line 118
    if-ne v8, v5, :cond_6

    .line 119
    .line 120
    invoke-interface {v1}, LCk/l;->getIndex()I

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    invoke-interface {v9}, LCk/n;->u()I

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    if-ne v8, v10, :cond_8

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    new-instance v0, Lai/n;

    .line 132
    .line 133
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 134
    .line 135
    .line 136
    throw v0

    .line 137
    :cond_7
    invoke-interface {v9}, LCk/n;->n0()LCk/m;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    invoke-interface {v8}, LCk/m;->h()Ljava/util/ArrayList;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    invoke-static {v8}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    check-cast v8, LCk/l;

    .line 150
    .line 151
    if-eqz v8, :cond_8

    .line 152
    .line 153
    invoke-interface {v1}, LCk/l;->getIndex()I

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    invoke-interface {v8}, LCk/l;->getIndex()I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-ne v10, v8, :cond_8

    .line 162
    .line 163
    :goto_2
    invoke-virtual {v13, v4}, LZj/c;->b(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object v0

    .line 169
    :cond_8
    invoke-virtual {v7}, LCk/K;->e()J

    .line 170
    .line 171
    .line 172
    move-result-wide v10

    .line 173
    invoke-virtual {v7, v10, v11}, LCk/K;->h(J)J

    .line 174
    .line 175
    .line 176
    move-result-wide v10

    .line 177
    invoke-virtual {v7, v10, v11}, LCk/K;->i(J)J

    .line 178
    .line 179
    .line 180
    invoke-interface {v1}, LCk/l;->d()J

    .line 181
    .line 182
    .line 183
    move-result-wide v15

    .line 184
    move-object v12, v9

    .line 185
    const/16 p0, 0x20

    .line 186
    .line 187
    shr-long v8, v15, p0

    .line 188
    .line 189
    long-to-int v8, v8

    .line 190
    int-to-float v8, v8

    .line 191
    const-wide v17, 0xffffffffL

    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    and-long v4, v15, v17

    .line 197
    .line 198
    long-to-int v4, v4

    .line 199
    int-to-float v4, v4

    .line 200
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    int-to-long v8, v5

    .line 205
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    int-to-long v4, v4

    .line 210
    shl-long v8, v8, p0

    .line 211
    .line 212
    and-long v4, v4, v17

    .line 213
    .line 214
    or-long/2addr v4, v8

    .line 215
    invoke-static {v4, v5, v10, v11}, LU0/c;->f(JJ)J

    .line 216
    .line 217
    .line 218
    move-result-wide v4

    .line 219
    invoke-interface {v1}, LCk/l;->a()J

    .line 220
    .line 221
    .line 222
    move-result-wide v8

    .line 223
    invoke-static {v8, v9}, LO1/m;->c(J)J

    .line 224
    .line 225
    .line 226
    move-result-wide v8

    .line 227
    invoke-static {v4, v5, v8, v9}, LCk/A0;->c(JJ)J

    .line 228
    .line 229
    .line 230
    move-result-wide v8

    .line 231
    invoke-static {v4, v5, v8, v9}, LL0/a;->d(JJ)LU0/d;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    sget-object v5, LCk/K$a;->d:[I

    .line 236
    .line 237
    iget-object v8, v7, LCk/K;->g:LCk/t0;

    .line 238
    .line 239
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    aget v5, v5, v8

    .line 244
    .line 245
    if-eq v5, v6, :cond_d

    .line 246
    .line 247
    const/4 v8, 0x2

    .line 248
    if-ne v5, v8, :cond_e

    .line 249
    .line 250
    invoke-virtual {v7}, LCk/K;->f()LO/D0;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    const-string v9, "<this>"

    .line 255
    .line 256
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    sget-object v9, LCk/A0$a;->a:[I

    .line 260
    .line 261
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    aget v5, v9, v5

    .line 266
    .line 267
    if-eq v5, v6, :cond_a

    .line 268
    .line 269
    if-ne v5, v8, :cond_9

    .line 270
    .line 271
    sget-object v5, LO/D0;->Vertical:LO/D0;

    .line 272
    .line 273
    goto :goto_3

    .line 274
    :cond_9
    new-instance v0, Lai/n;

    .line 275
    .line 276
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 277
    .line 278
    .line 279
    throw v0

    .line 280
    :cond_a
    sget-object v5, LO/D0;->Horizontal:LO/D0;

    .line 281
    .line 282
    :goto_3
    sget-object v8, LCk/K$a;->a:[I

    .line 283
    .line 284
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    aget v5, v8, v5

    .line 289
    .line 290
    if-eq v5, v6, :cond_c

    .line 291
    .line 292
    const/4 v8, 0x2

    .line 293
    if-ne v5, v8, :cond_b

    .line 294
    .line 295
    const/high16 v5, -0x800000    # Float.NEGATIVE_INFINITY

    .line 296
    .line 297
    const/high16 v8, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 298
    .line 299
    const/16 v9, 0xa

    .line 300
    .line 301
    invoke-static {v4, v5, v8, v9}, LU0/d;->b(LU0/d;FFI)LU0/d;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    goto :goto_4

    .line 306
    :cond_b
    new-instance v0, Lai/n;

    .line 307
    .line 308
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 309
    .line 310
    .line 311
    throw v0

    .line 312
    :cond_c
    const/4 v5, 0x5

    .line 313
    const/4 v8, 0x0

    .line 314
    invoke-static {v4, v8, v8, v5}, LU0/d;->b(LU0/d;FFI)LU0/d;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    :cond_d
    :goto_4
    move-object v8, v4

    .line 319
    goto :goto_5

    .line 320
    :cond_e
    new-instance v0, Lai/n;

    .line 321
    .line 322
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 323
    .line 324
    .line 325
    throw v0

    .line 326
    :goto_5
    invoke-interface {v12}, LCk/n;->n0()LCk/m;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    iget-object v5, v7, LCk/K;->e:LCk/a;

    .line 331
    .line 332
    invoke-interface {v4, v5}, LCk/m;->i(LCk/a;)Ljava/util/List;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    check-cast v4, Ljava/util/Collection;

    .line 337
    .line 338
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 339
    .line 340
    .line 341
    move-result v5

    .line 342
    if-eqz v5, :cond_f

    .line 343
    .line 344
    invoke-interface {v12}, LCk/n;->n0()LCk/m;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    invoke-interface {v4}, LCk/m;->h()Ljava/util/ArrayList;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    :cond_f
    move-object v9, v4

    .line 353
    check-cast v9, Ljava/util/List;

    .line 354
    .line 355
    sget-object v4, LCk/u0$a$a;->a:[I

    .line 356
    .line 357
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    aget v4, v4, v5

    .line 362
    .line 363
    if-eq v4, v6, :cond_11

    .line 364
    .line 365
    const/4 v5, 0x2

    .line 366
    if-ne v4, v5, :cond_10

    .line 367
    .line 368
    sget-object v4, LCk/u0$a;->BACKWARD:LCk/u0$a;

    .line 369
    .line 370
    :goto_6
    move-object v10, v4

    .line 371
    goto :goto_7

    .line 372
    :cond_10
    new-instance v0, Lai/n;

    .line 373
    .line 374
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 375
    .line 376
    .line 377
    throw v0

    .line 378
    :cond_11
    sget-object v4, LCk/u0$a;->FORWARD:LCk/u0$a;

    .line 379
    .line 380
    goto :goto_6

    .line 381
    :goto_7
    const/4 v11, 0x0

    .line 382
    const/16 v12, 0x8

    .line 383
    .line 384
    invoke-static/range {v7 .. v12}, LCk/K;->c(LCk/K;LU0/d;Ljava/util/List;LCk/u0$a;LCk/H;I)LCk/l;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    if-nez v4, :cond_18

    .line 389
    .line 390
    new-instance v4, LCk/I;

    .line 391
    .line 392
    const/4 v5, 0x0

    .line 393
    invoke-direct {v4, v7, v5, v1}, LCk/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    aget v5, v14, v5

    .line 401
    .line 402
    if-eq v5, v6, :cond_15

    .line 403
    .line 404
    const/4 v8, 0x2

    .line 405
    if-ne v5, v8, :cond_14

    .line 406
    .line 407
    check-cast v9, Ljava/lang/Iterable;

    .line 408
    .line 409
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 410
    .line 411
    .line 412
    move-result-object v5

    .line 413
    :cond_12
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 414
    .line 415
    .line 416
    move-result v8

    .line 417
    if-eqz v8, :cond_13

    .line 418
    .line 419
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v8

    .line 423
    invoke-virtual {v4, v8}, LCk/I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v9

    .line 427
    check-cast v9, Ljava/lang/Boolean;

    .line 428
    .line 429
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 430
    .line 431
    .line 432
    move-result v9

    .line 433
    if-eqz v9, :cond_12

    .line 434
    .line 435
    goto :goto_8

    .line 436
    :cond_13
    const/4 v8, 0x0

    .line 437
    :goto_8
    check-cast v8, LCk/l;

    .line 438
    .line 439
    :goto_9
    move-object v4, v8

    .line 440
    goto :goto_b

    .line 441
    :cond_14
    new-instance v0, Lai/n;

    .line 442
    .line 443
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 444
    .line 445
    .line 446
    throw v0

    .line 447
    :cond_15
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 448
    .line 449
    .line 450
    move-result v5

    .line 451
    invoke-interface {v9, v5}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    :cond_16
    invoke-interface {v5}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 456
    .line 457
    .line 458
    move-result v8

    .line 459
    if-eqz v8, :cond_17

    .line 460
    .line 461
    invoke-interface {v5}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v8

    .line 465
    invoke-virtual {v4, v8}, LCk/I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v9

    .line 469
    check-cast v9, Ljava/lang/Boolean;

    .line 470
    .line 471
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 472
    .line 473
    .line 474
    move-result v9

    .line 475
    if-eqz v9, :cond_16

    .line 476
    .line 477
    goto :goto_a

    .line 478
    :cond_17
    const/4 v8, 0x0

    .line 479
    :goto_a
    check-cast v8, LCk/l;

    .line 480
    .line 481
    goto :goto_9

    .line 482
    :cond_18
    :goto_b
    if-nez v4, :cond_19

    .line 483
    .line 484
    const/4 v5, 0x0

    .line 485
    invoke-virtual {v13, v5}, LZj/c;->b(Ljava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 489
    .line 490
    return-object v0

    .line 491
    :cond_19
    sget-object v5, LCk/K$a;->c:[I

    .line 492
    .line 493
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    aget v0, v5, v0

    .line 498
    .line 499
    if-eq v0, v6, :cond_1c

    .line 500
    .line 501
    const/4 v8, 0x2

    .line 502
    if-ne v0, v8, :cond_1b

    .line 503
    .line 504
    invoke-interface {v4}, LCk/l;->getIndex()I

    .line 505
    .line 506
    .line 507
    move-result v0

    .line 508
    invoke-interface {v1}, LCk/l;->getIndex()I

    .line 509
    .line 510
    .line 511
    move-result v5

    .line 512
    if-ge v0, v5, :cond_1a

    .line 513
    .line 514
    goto :goto_c

    .line 515
    :cond_1a
    const/4 v5, 0x0

    .line 516
    goto :goto_f

    .line 517
    :cond_1b
    new-instance v0, Lai/n;

    .line 518
    .line 519
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 520
    .line 521
    .line 522
    throw v0

    .line 523
    :cond_1c
    invoke-interface {v4}, LCk/l;->getIndex()I

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    invoke-interface {v1}, LCk/l;->getIndex()I

    .line 528
    .line 529
    .line 530
    move-result v5

    .line 531
    if-le v0, v5, :cond_1a

    .line 532
    .line 533
    :goto_c
    new-instance v0, LCk/M;

    .line 534
    .line 535
    const/4 v5, 0x0

    .line 536
    invoke-direct {v0, v7, v1, v4, v5}, LCk/M;-><init>(LCk/K;LCk/l;LCk/l;Lkotlin/coroutines/Continuation;)V

    .line 537
    .line 538
    .line 539
    iget-object v1, v7, LCk/K;->b:LNj/G;

    .line 540
    .line 541
    const/4 v4, 0x3

    .line 542
    invoke-static {v1, v5, v5, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    invoke-virtual {v13, v5}, LZj/c;->b(Ljava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    iput-object v5, v2, LCk/L;->a:LCk/K;

    .line 550
    .line 551
    iput-object v5, v2, LCk/L;->b:LCk/u0$a;

    .line 552
    .line 553
    const/4 v8, 0x2

    .line 554
    iput v8, v2, LCk/L;->e:I

    .line 555
    .line 556
    invoke-virtual {v0, v2}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    if-ne v0, v3, :cond_1d

    .line 561
    .line 562
    :goto_d
    return-object v3

    .line 563
    :cond_1d
    :goto_e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 564
    .line 565
    return-object v0

    .line 566
    :goto_f
    invoke-virtual {v13, v5}, LZj/c;->b(Ljava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 570
    .line 571
    return-object v0
.end method

.method public static final b(LCk/K;LCk/l;LCk/l;Lgi/c;)Ljava/lang/Object;
    .locals 15

    .line 1
    move-object/from16 v1, p3

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of v2, v1, LCk/N;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    move-object v2, v1

    .line 11
    check-cast v2, LCk/N;

    .line 12
    .line 13
    iget v3, v2, LCk/N;->g:I

    .line 14
    .line 15
    const/high16 v4, -0x80000000

    .line 16
    .line 17
    and-int v5, v3, v4

    .line 18
    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    sub-int/2addr v3, v4

    .line 22
    iput v3, v2, LCk/N;->g:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v2, LCk/N;

    .line 26
    .line 27
    invoke-direct {v2, p0, v1}, LCk/N;-><init>(LCk/K;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v1, v2, LCk/N;->e:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v4, v2, LCk/N;->g:I

    .line 35
    .line 36
    const/4 v5, 0x4

    .line 37
    const/4 v6, 0x3

    .line 38
    const/4 v7, 0x2

    .line 39
    const/4 v8, 0x1

    .line 40
    const/4 v9, 0x0

    .line 41
    if-eqz v4, :cond_5

    .line 42
    .line 43
    if-eq v4, v8, :cond_4

    .line 44
    .line 45
    if-eq v4, v7, :cond_3

    .line 46
    .line 47
    if-eq v4, v6, :cond_2

    .line 48
    .line 49
    if-ne v4, v5, :cond_1

    .line 50
    .line 51
    iget-object v0, v2, LCk/N;->b:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v3, v0

    .line 54
    check-cast v3, LZj/a;

    .line 55
    .line 56
    iget-object v0, v2, LCk/N;->a:LCk/K;

    .line 57
    .line 58
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :catchall_0
    move-exception v0

    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :cond_2
    iget-object v4, v2, LCk/N;->d:LZj/a;

    .line 75
    .line 76
    iget-object v0, v2, LCk/N;->c:LCk/l;

    .line 77
    .line 78
    iget-object v6, v2, LCk/N;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v6, LCk/l;

    .line 81
    .line 82
    iget-object v7, v2, LCk/N;->a:LCk/K;

    .line 83
    .line 84
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    .line 87
    move-object v10, v0

    .line 88
    move-object v1, v4

    .line 89
    move-object v0, v7

    .line 90
    goto/16 :goto_3

    .line 91
    .line 92
    :catchall_1
    move-exception v0

    .line 93
    move-object v3, v4

    .line 94
    goto/16 :goto_7

    .line 95
    .line 96
    :cond_3
    iget-object v4, v2, LCk/N;->d:LZj/a;

    .line 97
    .line 98
    iget-object v0, v2, LCk/N;->c:LCk/l;

    .line 99
    .line 100
    iget-object v7, v2, LCk/N;->b:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v7, LCk/l;

    .line 103
    .line 104
    iget-object v8, v2, LCk/N;->a:LCk/K;

    .line 105
    .line 106
    :try_start_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 107
    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :cond_4
    iget-object v0, v2, LCk/N;->d:LZj/a;

    .line 112
    .line 113
    iget-object v4, v2, LCk/N;->c:LCk/l;

    .line 114
    .line 115
    iget-object v8, v2, LCk/N;->b:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v8, LCk/l;

    .line 118
    .line 119
    iget-object v10, v2, LCk/N;->a:LCk/K;

    .line 120
    .line 121
    :try_start_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0

    .line 122
    .line 123
    .line 124
    move-object v1, v0

    .line 125
    move-object v0, v10

    .line 126
    move-object v10, v4

    .line 127
    move-object v4, v8

    .line 128
    goto :goto_1

    .line 129
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-interface/range {p1 .. p1}, LCk/l;->getIndex()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    invoke-interface/range {p2 .. p2}, LCk/l;->getIndex()I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-ne v1, v4, :cond_6

    .line 141
    .line 142
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    return-object v0

    .line 145
    :cond_6
    :try_start_4
    iget-object v1, p0, LCk/K;->j:LZj/c;

    .line 146
    .line 147
    iput-object p0, v2, LCk/N;->a:LCk/K;

    .line 148
    .line 149
    move-object/from16 v4, p1

    .line 150
    .line 151
    iput-object v4, v2, LCk/N;->b:Ljava/lang/Object;

    .line 152
    .line 153
    move-object/from16 v10, p2

    .line 154
    .line 155
    iput-object v10, v2, LCk/N;->c:LCk/l;

    .line 156
    .line 157
    iput-object v1, v2, LCk/N;->d:LZj/a;

    .line 158
    .line 159
    iput v8, v2, LCk/N;->g:I

    .line 160
    .line 161
    invoke-virtual {v1, v2}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v8
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_0

    .line 165
    if-ne v8, v3, :cond_7

    .line 166
    .line 167
    goto/16 :goto_5

    .line 168
    .line 169
    :cond_7
    move-object v0, p0

    .line 170
    :goto_1
    :try_start_5
    iget-object v8, v0, LCk/K;->l:Lz0/M;

    .line 171
    .line 172
    invoke-virtual {v8}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    check-cast v8, Ljava/lang/Boolean;

    .line 177
    .line 178
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 179
    .line 180
    .line 181
    move-result v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 182
    iget-object v11, v0, LCk/K;->a:LCk/n;

    .line 183
    .line 184
    if-nez v8, :cond_8

    .line 185
    .line 186
    :try_start_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 187
    .line 188
    :try_start_7
    invoke-interface {v1, v9}, LZj/a;->b(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_0

    .line 189
    .line 190
    .line 191
    return-object v0

    .line 192
    :catchall_2
    move-exception v0

    .line 193
    move-object v3, v1

    .line 194
    goto/16 :goto_7

    .line 195
    .line 196
    :cond_8
    :try_start_8
    invoke-interface {v4}, LCk/l;->getIndex()I

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    invoke-interface {v11}, LCk/n;->u()I

    .line 201
    .line 202
    .line 203
    move-result v12

    .line 204
    if-eq v8, v12, :cond_9

    .line 205
    .line 206
    invoke-interface {v10}, LCk/l;->getIndex()I

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    invoke-interface {v11}, LCk/n;->u()I

    .line 211
    .line 212
    .line 213
    move-result v12

    .line 214
    if-ne v8, v12, :cond_b

    .line 215
    .line 216
    :cond_9
    invoke-interface {v11}, LCk/n;->u()I

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    invoke-interface {v11}, LCk/n;->t()I

    .line 221
    .line 222
    .line 223
    move-result v12

    .line 224
    iput-object v0, v2, LCk/N;->a:LCk/K;

    .line 225
    .line 226
    iput-object v4, v2, LCk/N;->b:Ljava/lang/Object;

    .line 227
    .line 228
    iput-object v10, v2, LCk/N;->c:LCk/l;

    .line 229
    .line 230
    iput-object v1, v2, LCk/N;->d:LZj/a;

    .line 231
    .line 232
    iput v7, v2, LCk/N;->g:I

    .line 233
    .line 234
    invoke-interface {v11, v8, v12}, LCk/n;->y(II)Lkotlin/Unit;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    if-ne v7, v3, :cond_a

    .line 239
    .line 240
    goto/16 :goto_5

    .line 241
    .line 242
    :cond_a
    move-object v8, v0

    .line 243
    move-object v7, v4

    .line 244
    move-object v0, v10

    .line 245
    move-object v4, v1

    .line 246
    :goto_2
    move-object v10, v0

    .line 247
    move-object v1, v4

    .line 248
    move-object v4, v7

    .line 249
    move-object v0, v8

    .line 250
    :cond_b
    invoke-interface {v4}, LCk/l;->getIndex()I

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    new-instance v8, Ljava/lang/Integer;

    .line 255
    .line 256
    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 257
    .line 258
    .line 259
    iget-object v7, v0, LCk/K;->o:Lz0/C0;

    .line 260
    .line 261
    invoke-virtual {v7, v8}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    iget-object v7, v0, LCk/K;->c:Lz0/t0;

    .line 265
    .line 266
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    check-cast v7, Loi/r;

    .line 271
    .line 272
    iget-object v8, v0, LCk/K;->b:LNj/G;

    .line 273
    .line 274
    invoke-interface {v4}, LCk/l;->getData()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    invoke-interface {v10}, LCk/l;->getData()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v12

    .line 282
    iput-object v0, v2, LCk/N;->a:LCk/K;

    .line 283
    .line 284
    iput-object v4, v2, LCk/N;->b:Ljava/lang/Object;

    .line 285
    .line 286
    iput-object v10, v2, LCk/N;->c:LCk/l;

    .line 287
    .line 288
    iput-object v1, v2, LCk/N;->d:LZj/a;

    .line 289
    .line 290
    iput v6, v2, LCk/N;->g:I

    .line 291
    .line 292
    invoke-interface {v7, v8, v11, v12, v2}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    if-ne v6, v3, :cond_c

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_c
    move-object v6, v4

    .line 300
    :goto_3
    invoke-interface {v10}, LCk/l;->getIndex()I

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    invoke-interface {v6}, LCk/l;->getIndex()I

    .line 305
    .line 306
    .line 307
    move-result v7

    .line 308
    if-le v4, v7, :cond_d

    .line 309
    .line 310
    invoke-interface {v10}, LCk/l;->d()J

    .line 311
    .line 312
    .line 313
    move-result-wide v7

    .line 314
    invoke-interface {v10}, LCk/l;->a()J

    .line 315
    .line 316
    .line 317
    move-result-wide v10

    .line 318
    const/16 v4, 0x20

    .line 319
    .line 320
    shr-long v12, v7, v4

    .line 321
    .line 322
    long-to-int v12, v12

    .line 323
    shr-long v13, v10, v4

    .line 324
    .line 325
    long-to-int v13, v13

    .line 326
    add-int/2addr v12, v13

    .line 327
    const-wide v13, 0xffffffffL

    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    and-long/2addr v7, v13

    .line 333
    long-to-int v7, v7

    .line 334
    and-long/2addr v10, v13

    .line 335
    long-to-int v8, v10

    .line 336
    add-int/2addr v7, v8

    .line 337
    int-to-long v10, v12

    .line 338
    shl-long/2addr v10, v4

    .line 339
    int-to-long v7, v7

    .line 340
    and-long/2addr v7, v13

    .line 341
    or-long/2addr v7, v10

    .line 342
    invoke-interface {v6}, LCk/l;->a()J

    .line 343
    .line 344
    .line 345
    move-result-wide v10

    .line 346
    move-wide p0, v13

    .line 347
    shr-long v13, v7, v4

    .line 348
    .line 349
    long-to-int v6, v13

    .line 350
    shr-long v12, v10, v4

    .line 351
    .line 352
    long-to-int v12, v12

    .line 353
    sub-int/2addr v6, v12

    .line 354
    and-long/2addr v7, p0

    .line 355
    long-to-int v7, v7

    .line 356
    and-long/2addr v10, p0

    .line 357
    long-to-int v8, v10

    .line 358
    sub-int/2addr v7, v8

    .line 359
    int-to-long v10, v6

    .line 360
    shl-long/2addr v10, v4

    .line 361
    int-to-long v6, v7

    .line 362
    and-long/2addr v6, p0

    .line 363
    or-long/2addr v6, v10

    .line 364
    new-instance v4, LO1/j;

    .line 365
    .line 366
    invoke-direct {v4, v6, v7}, LO1/j;-><init>(J)V

    .line 367
    .line 368
    .line 369
    goto :goto_4

    .line 370
    :cond_d
    invoke-interface {v10}, LCk/l;->d()J

    .line 371
    .line 372
    .line 373
    move-result-wide v6

    .line 374
    new-instance v4, LO1/j;

    .line 375
    .line 376
    invoke-direct {v4, v6, v7}, LO1/j;-><init>(J)V

    .line 377
    .line 378
    .line 379
    :goto_4
    iget-object v6, v0, LCk/K;->p:Lz0/C0;

    .line 380
    .line 381
    invoke-virtual {v6, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    new-instance v4, LCk/O;

    .line 385
    .line 386
    invoke-direct {v4, v0, v9}, LCk/O;-><init>(LCk/K;Lkotlin/coroutines/Continuation;)V

    .line 387
    .line 388
    .line 389
    iput-object v0, v2, LCk/N;->a:LCk/K;

    .line 390
    .line 391
    iput-object v1, v2, LCk/N;->b:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v9, v2, LCk/N;->c:LCk/l;

    .line 394
    .line 395
    iput-object v9, v2, LCk/N;->d:LZj/a;

    .line 396
    .line 397
    iput v5, v2, LCk/N;->g:I

    .line 398
    .line 399
    const-wide/16 v5, 0x3e8

    .line 400
    .line 401
    invoke-static {v5, v6, v4, v2}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 405
    if-ne v2, v3, :cond_e

    .line 406
    .line 407
    :goto_5
    return-object v3

    .line 408
    :cond_e
    move-object v3, v1

    .line 409
    :goto_6
    :try_start_9
    iget-object v1, v0, LCk/K;->o:Lz0/C0;

    .line 410
    .line 411
    invoke-virtual {v1, v9}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    iget-object v0, v0, LCk/K;->p:Lz0/C0;

    .line 415
    .line 416
    invoke-virtual {v0, v9}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 420
    .line 421
    :try_start_a
    invoke-interface {v3, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    goto :goto_8

    .line 425
    :goto_7
    invoke-interface {v3, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    throw v0
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_0

    .line 429
    :catch_0
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 430
    .line 431
    return-object v0
.end method

.method public static c(LCk/K;LU0/d;Ljava/util/List;LCk/u0$a;LCk/H;I)LCk/l;
    .locals 1

    .line 1
    and-int/lit8 v0, p5, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p3, LCk/u0$a;->FORWARD:LCk/u0$a;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    new-instance p4, LCk/J;

    .line 12
    .line 13
    const/4 p5, 0x0

    .line 14
    invoke-direct {p4, p5}, LCk/J;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    new-instance p5, LCk/A;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-direct {p5, p0, p1, p4, v0}, LCk/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, LCk/K$a;->c:[I

    .line 27
    .line 28
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    aget p0, p0, p1

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    const/4 p3, 0x0

    .line 36
    if-eq p0, p1, :cond_5

    .line 37
    .line 38
    const/4 p1, 0x2

    .line 39
    if-ne p0, p1, :cond_4

    .line 40
    .line 41
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-interface {p2, p0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :cond_2
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p5, p1}, LCk/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_2

    .line 70
    .line 71
    move-object p3, p1

    .line 72
    :cond_3
    check-cast p3, LCk/l;

    .line 73
    .line 74
    return-object p3

    .line 75
    :cond_4
    new-instance p0, Lai/n;

    .line 76
    .line 77
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 78
    .line 79
    .line 80
    throw p0

    .line 81
    :cond_5
    check-cast p2, Ljava/lang/Iterable;

    .line 82
    .line 83
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_7

    .line 92
    .line 93
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p5, p1}, LCk/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    check-cast p2, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-eqz p2, :cond_6

    .line 108
    .line 109
    move-object p3, p1

    .line 110
    :cond_7
    check-cast p3, LCk/l;

    .line 111
    .line 112
    return-object p3
.end method


# virtual methods
.method public final d()LCk/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LCk/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCk/K;->k:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object p0, p0, LCk/K;->a:LCk/n;

    .line 11
    .line 12
    invoke-interface {p0}, LCk/n;->n0()LCk/m;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, LCk/m;->h()Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    move-object v3, v2

    .line 35
    check-cast v3, LCk/l;

    .line 36
    .line 37
    invoke-interface {v3}, LCk/l;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    move-object v1, v2

    .line 48
    :cond_1
    check-cast v1, LCk/l;

    .line 49
    .line 50
    :cond_2
    return-object v1
.end method

.method public final e()J
    .locals 12

    .line 1
    invoke-virtual {p0}, LCk/K;->d()LCk/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-interface {v0}, LCk/l;->getIndex()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, LCk/K;->o:Lz0/C0;

    .line 12
    .line 13
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v4, p0, LCk/K;->p:Lz0/C0;

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-ne v1, v3, :cond_3

    .line 29
    .line 30
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/Integer;

    .line 35
    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LO1/j;

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    iget-wide v0, v1, LO1/j;->a:J

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {v0}, LCk/l;->d()J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    const/4 v1, 0x0

    .line 56
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0}, LCk/l;->d()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    :goto_1
    iget-object v2, p0, LCk/K;->m:Lz0/C0;

    .line 67
    .line 68
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, LU0/c;

    .line 73
    .line 74
    iget-wide v2, v2, LU0/c;->a:J

    .line 75
    .line 76
    iget-object v4, p0, LCk/K;->n:Lz0/C0;

    .line 77
    .line 78
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, LO1/j;

    .line 83
    .line 84
    iget-wide v4, v4, LO1/j;->a:J

    .line 85
    .line 86
    const/16 v6, 0x20

    .line 87
    .line 88
    shr-long v7, v4, v6

    .line 89
    .line 90
    long-to-int v7, v7

    .line 91
    int-to-float v7, v7

    .line 92
    const-wide v8, 0xffffffffL

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    and-long/2addr v4, v8

    .line 98
    long-to-int v4, v4

    .line 99
    int-to-float v4, v4

    .line 100
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    int-to-long v10, v5

    .line 105
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    int-to-long v4, v4

    .line 110
    shl-long/2addr v10, v6

    .line 111
    and-long/2addr v4, v8

    .line 112
    or-long/2addr v4, v10

    .line 113
    shr-long v10, v0, v6

    .line 114
    .line 115
    long-to-int v7, v10

    .line 116
    int-to-float v7, v7

    .line 117
    and-long/2addr v0, v8

    .line 118
    long-to-int v0, v0

    .line 119
    int-to-float v0, v0

    .line 120
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    int-to-long v10, v1

    .line 125
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    int-to-long v0, v0

    .line 130
    shl-long v6, v10, v6

    .line 131
    .line 132
    and-long/2addr v0, v8

    .line 133
    or-long/2addr v0, v6

    .line 134
    invoke-static {v4, v5, v0, v1}, LU0/c;->e(JJ)J

    .line 135
    .line 136
    .line 137
    move-result-wide v0

    .line 138
    invoke-virtual {p0, v0, v1}, LCk/K;->h(J)J

    .line 139
    .line 140
    .line 141
    move-result-wide v0

    .line 142
    invoke-virtual {p0, v0, v1}, LCk/K;->i(J)J

    .line 143
    .line 144
    .line 145
    invoke-static {v2, v3, v0, v1}, LU0/c;->f(JJ)J

    .line 146
    .line 147
    .line 148
    move-result-wide v0

    .line 149
    return-wide v0

    .line 150
    :cond_4
    const-wide/16 v0, 0x0

    .line 151
    .line 152
    return-wide v0
.end method

.method public final f()LO/D0;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/K;->a:LCk/n;

    .line 2
    .line 3
    invoke-interface {p0}, LCk/n;->n0()LCk/m;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LCk/m;->a()LO/D0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final g(Ljava/lang/Object;JLgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p4, LCk/T;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LCk/T;

    .line 7
    .line 8
    iget v1, v0, LCk/T;->h:I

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
    iput v1, v0, LCk/T;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LCk/T;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LCk/T;-><init>(LCk/K;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LCk/T;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LCk/T;->h:I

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
    iget-wide p2, v0, LCk/T;->e:J

    .line 37
    .line 38
    iget-object p0, v0, LCk/T;->d:LCk/l;

    .line 39
    .line 40
    iget-object p1, v0, LCk/T;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v0, v0, LCk/T;->a:LCk/K;

    .line 43
    .line 44
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object v2, p0

    .line 48
    move-object p0, v0

    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p4, p0, LCk/K;->a:LCk/n;

    .line 63
    .line 64
    invoke-interface {p4}, LCk/n;->n0()LCk/m;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v2}, LCk/m;->h()Ljava/util/ArrayList;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    const/4 v5, 0x0

    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    move-object v6, v4

    .line 88
    check-cast v6, LCk/l;

    .line 89
    .line 90
    invoke-interface {v6}, LCk/l;->getKey()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    move-object v4, v5

    .line 102
    :goto_1
    move-object v2, v4

    .line 103
    check-cast v2, LCk/l;

    .line 104
    .line 105
    if-eqz v2, :cond_8

    .line 106
    .line 107
    invoke-interface {v2}, LCk/l;->d()J

    .line 108
    .line 109
    .line 110
    move-result-wide v6

    .line 111
    invoke-virtual {p0}, LCk/K;->f()LO/D0;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    const-string v8, "orientation"

    .line 116
    .line 117
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object v8, LCk/A0$a;->a:[I

    .line 121
    .line 122
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    aget v4, v8, v4

    .line 127
    .line 128
    if-eq v4, v3, :cond_6

    .line 129
    .line 130
    const/4 v8, 0x2

    .line 131
    if-ne v4, v8, :cond_5

    .line 132
    .line 133
    const/16 v4, 0x20

    .line 134
    .line 135
    shr-long/2addr v6, v4

    .line 136
    :goto_2
    long-to-int v4, v6

    .line 137
    goto :goto_3

    .line 138
    :cond_5
    new-instance p0, Lai/n;

    .line 139
    .line 140
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_6
    const-wide v8, 0xffffffffL

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    and-long/2addr v6, v8

    .line 150
    goto :goto_2

    .line 151
    :goto_3
    if-gez v4, :cond_7

    .line 152
    .line 153
    int-to-float v4, v4

    .line 154
    const/4 v6, 0x7

    .line 155
    const/4 v7, 0x0

    .line 156
    invoke-static {v7, v7, v5, v6}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    iput-object p0, v0, LCk/T;->a:LCk/K;

    .line 161
    .line 162
    iput-object p1, v0, LCk/T;->b:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object v2, v0, LCk/T;->c:LCk/l;

    .line 165
    .line 166
    iput-object v2, v0, LCk/T;->d:LCk/l;

    .line 167
    .line 168
    iput-wide p2, v0, LCk/T;->e:J

    .line 169
    .line 170
    iput v3, v0, LCk/T;->h:I

    .line 171
    .line 172
    invoke-interface {p4, v4, v5, v0}, LCk/n;->U(FLI/l0;LCk/T;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p4

    .line 176
    if-ne p4, v1, :cond_7

    .line 177
    .line 178
    return-object v1

    .line 179
    :cond_7
    :goto_4
    iget-object p4, p0, LCk/K;->k:Lz0/C0;

    .line 180
    .line 181
    invoke-virtual {p4, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v2}, LCk/l;->d()J

    .line 185
    .line 186
    .line 187
    move-result-wide v0

    .line 188
    new-instance p1, LO1/j;

    .line 189
    .line 190
    invoke-direct {p1, v0, v1}, LO1/j;-><init>(J)V

    .line 191
    .line 192
    .line 193
    iget-object p4, p0, LCk/K;->n:Lz0/C0;

    .line 194
    .line 195
    invoke-virtual {p4, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    iput-wide p2, p0, LCk/K;->q:J

    .line 199
    .line 200
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    return-object p0
.end method

.method public final h(J)J
    .locals 3

    .line 1
    iget-object v0, p0, LCk/K;->a:LCk/n;

    .line 2
    .line 3
    invoke-interface {v0}, LCk/n;->n0()LCk/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LCk/m;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LCk/K;->f()LO/D0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, p2, v0}, LCk/A0;->d(JLO/D0;)J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-nez v0, :cond_4

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0}, LCk/K;->f()LO/D0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v2, LCk/K$a;->a:[I

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    aget v0, v2, v0

    .line 36
    .line 37
    if-eq v0, v1, :cond_3

    .line 38
    .line 39
    const/4 v2, 0x2

    .line 40
    if-ne v0, v2, :cond_2

    .line 41
    .line 42
    sget-object v0, LCk/K$a;->b:[I

    .line 43
    .line 44
    iget-object p0, p0, LCk/K;->h:LO1/n;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    aget p0, v0, p0

    .line 51
    .line 52
    if-eq p0, v1, :cond_3

    .line 53
    .line 54
    if-ne p0, v2, :cond_1

    .line 55
    .line 56
    sget-object p0, LO/D0;->Horizontal:LO/D0;

    .line 57
    .line 58
    invoke-static {p1, p2, p0}, LCk/A0;->d(JLO/D0;)J

    .line 59
    .line 60
    .line 61
    move-result-wide p0

    .line 62
    return-wide p0

    .line 63
    :cond_1
    new-instance p0, Lai/n;

    .line 64
    .line 65
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    new-instance p0, Lai/n;

    .line 70
    .line 71
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_3
    return-wide p1

    .line 76
    :cond_4
    new-instance p0, Lai/n;

    .line 77
    .line 78
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 79
    .line 80
    .line 81
    throw p0
.end method

.method public final i(J)J
    .locals 1

    .line 1
    sget-object v0, LCk/K$a;->b:[I

    .line 2
    .line 3
    iget-object p0, p0, LCk/K;->h:LO1/n;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    aget p0, v0, p0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    return-wide p1

    .line 18
    :cond_0
    new-instance p0, Lai/n;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    return-wide p1
.end method
