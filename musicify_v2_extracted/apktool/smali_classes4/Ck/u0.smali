.class public final LCk/u0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCk/u0$a;,
        LCk/u0$b;,
        LCk/u0$c;
    }
.end annotation


# instance fields
.field public final a:LO/e1;

.field public final b:LNj/G;

.field public final c:LCk/z0;

.field public d:LNj/J0;

.field public final e:LPj/c;


# direct methods
.method public constructor <init>(LO/e1;LNj/G;LCk/z0;)V
    .locals 1

    .line 1
    const-string v0, "scrollableState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LCk/u0;->a:LO/e1;

    .line 15
    .line 16
    iput-object p2, p0, LCk/u0;->b:LNj/G;

    .line 17
    .line 18
    iput-object p3, p0, LCk/u0;->c:LCk/z0;

    .line 19
    .line 20
    const/4 p1, 0x6

    .line 21
    const/4 p2, -0x1

    .line 22
    const/4 p3, 0x0

    .line 23
    invoke-static {p2, p1, p3}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LCk/u0;->e:LPj/c;

    .line 28
    .line 29
    return-void
.end method

.method public static final a(LCk/u0;Lgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of v1, v0, LCk/w0;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, LCk/w0;

    .line 12
    .line 13
    iget v2, v1, LCk/w0;->h:I

    .line 14
    .line 15
    const/high16 v3, -0x80000000

    .line 16
    .line 17
    and-int v4, v2, v3

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    sub-int/2addr v2, v3

    .line 22
    iput v2, v1, LCk/w0;->h:I

    .line 23
    .line 24
    move-object/from16 v2, p0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v1, LCk/w0;

    .line 28
    .line 29
    move-object/from16 v2, p0

    .line 30
    .line 31
    invoke-direct {v1, v2, v0}, LCk/w0;-><init>(LCk/u0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object v0, v1, LCk/w0;->f:Ljava/lang/Object;

    .line 35
    .line 36
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    iget v4, v1, LCk/w0;->h:I

    .line 39
    .line 40
    const/4 v5, 0x3

    .line 41
    const/4 v6, 0x1

    .line 42
    const/4 v7, 0x2

    .line 43
    const/4 v8, 0x0

    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    if-eq v4, v6, :cond_3

    .line 47
    .line 48
    if-eq v4, v7, :cond_2

    .line 49
    .line 50
    if-ne v4, v5, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_2
    :goto_1
    iget-object v2, v1, LCk/w0;->b:LCk/u0$b;

    .line 62
    .line 63
    iget-object v4, v1, LCk/w0;->a:LCk/u0;

    .line 64
    .line 65
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v0, v2

    .line 69
    move-object v2, v4

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget v2, v1, LCk/w0;->e:F

    .line 72
    .line 73
    iget-object v4, v1, LCk/w0;->d:Loi/a;

    .line 74
    .line 75
    iget-object v9, v1, LCk/w0;->c:LCk/u0$a;

    .line 76
    .line 77
    iget-object v10, v1, LCk/w0;->b:LCk/u0$b;

    .line 78
    .line 79
    iget-object v11, v1, LCk/w0;->a:LCk/u0;

    .line 80
    .line 81
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object v0, v10

    .line 85
    goto :goto_4

    .line 86
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object v0, v8

    .line 90
    :goto_2
    iget-object v4, v2, LCk/u0;->e:LPj/c;

    .line 91
    .line 92
    invoke-virtual {v4}, LPj/c;->B()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-static {v4}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    check-cast v4, LCk/u0$b;

    .line 101
    .line 102
    if-nez v4, :cond_5

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_5
    move-object v0, v4

    .line 106
    :goto_3
    if-eqz v0, :cond_c

    .line 107
    .line 108
    sget-object v4, LCk/u0$b;->e:LCk/u0$b;

    .line 109
    .line 110
    invoke-virtual {v0, v4}, LCk/u0$b;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_6

    .line 115
    .line 116
    goto/16 :goto_7

    .line 117
    .line 118
    :cond_6
    iget-object v4, v2, LCk/u0;->c:LCk/z0;

    .line 119
    .line 120
    invoke-virtual {v4}, LCk/z0;->invoke()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Ljava/lang/Number;

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    iget v9, v0, LCk/u0$b;->b:F

    .line 131
    .line 132
    mul-float/2addr v4, v9

    .line 133
    const/high16 v9, 0x447a0000    # 1000.0f

    .line 134
    .line 135
    div-float/2addr v4, v9

    .line 136
    iput-object v2, v1, LCk/w0;->a:LCk/u0;

    .line 137
    .line 138
    iput-object v0, v1, LCk/w0;->b:LCk/u0$b;

    .line 139
    .line 140
    iget-object v9, v0, LCk/u0$b;->a:LCk/u0$a;

    .line 141
    .line 142
    iput-object v9, v1, LCk/w0;->c:LCk/u0$a;

    .line 143
    .line 144
    iget-object v10, v0, LCk/u0$b;->c:Loi/a;

    .line 145
    .line 146
    iput-object v10, v1, LCk/w0;->d:Loi/a;

    .line 147
    .line 148
    iput v4, v1, LCk/w0;->e:F

    .line 149
    .line 150
    iput v6, v1, LCk/w0;->h:I

    .line 151
    .line 152
    iget-object v11, v0, LCk/u0$b;->d:Lgi/i;

    .line 153
    .line 154
    invoke-interface {v11, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    if-ne v11, v3, :cond_7

    .line 159
    .line 160
    goto/16 :goto_6

    .line 161
    .line 162
    :cond_7
    move-object v11, v2

    .line 163
    move v2, v4

    .line 164
    move-object v4, v10

    .line 165
    :goto_4
    invoke-virtual {v11, v9}, LCk/u0;->b(LCk/u0$a;)Z

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    if-eqz v10, :cond_c

    .line 170
    .line 171
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    check-cast v4, Ljava/lang/Number;

    .line 176
    .line 177
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    const/4 v10, 0x0

    .line 182
    cmpg-float v10, v4, v10

    .line 183
    .line 184
    if-gtz v10, :cond_9

    .line 185
    .line 186
    iput-object v11, v1, LCk/w0;->a:LCk/u0;

    .line 187
    .line 188
    iput-object v0, v1, LCk/w0;->b:LCk/u0$b;

    .line 189
    .line 190
    iput-object v8, v1, LCk/w0;->c:LCk/u0$a;

    .line 191
    .line 192
    iput-object v8, v1, LCk/w0;->d:Loi/a;

    .line 193
    .line 194
    iput v7, v1, LCk/w0;->h:I

    .line 195
    .line 196
    const-wide/16 v9, 0x64

    .line 197
    .line 198
    invoke-static {v9, v10, v1}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    if-ne v2, v3, :cond_8

    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_8
    move-object v2, v11

    .line 206
    goto :goto_2

    .line 207
    :cond_9
    div-float v2, v4, v2

    .line 208
    .line 209
    float-to-long v12, v2

    .line 210
    const-wide/16 v14, 0x1

    .line 211
    .line 212
    const-wide/16 v16, 0x64

    .line 213
    .line 214
    invoke-static/range {v12 .. v17}, Lui/j;->j(JJJ)J

    .line 215
    .line 216
    .line 217
    move-result-wide v12

    .line 218
    long-to-float v10, v12

    .line 219
    div-float/2addr v10, v2

    .line 220
    mul-float/2addr v10, v4

    .line 221
    sget-object v2, LCk/u0$c;->a:[I

    .line 222
    .line 223
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    aget v2, v2, v4

    .line 228
    .line 229
    if-eq v2, v6, :cond_b

    .line 230
    .line 231
    if-ne v2, v7, :cond_a

    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_a
    new-instance v0, Lai/n;

    .line 235
    .line 236
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 237
    .line 238
    .line 239
    throw v0

    .line 240
    :cond_b
    neg-float v10, v10

    .line 241
    :goto_5
    long-to-int v2, v12

    .line 242
    sget-object v4, LI/D;->d:LI/C;

    .line 243
    .line 244
    const/4 v9, 0x0

    .line 245
    invoke-static {v2, v9, v4, v7}, LI/m;->f(IILI/B;I)LI/R0;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    iput-object v11, v1, LCk/w0;->a:LCk/u0;

    .line 250
    .line 251
    iput-object v0, v1, LCk/w0;->b:LCk/u0$b;

    .line 252
    .line 253
    iput-object v8, v1, LCk/w0;->c:LCk/u0$a;

    .line 254
    .line 255
    iput-object v8, v1, LCk/w0;->d:Loi/a;

    .line 256
    .line 257
    iput v5, v1, LCk/w0;->h:I

    .line 258
    .line 259
    iget-object v4, v11, LCk/u0;->a:LO/e1;

    .line 260
    .line 261
    invoke-static {v4, v10, v2, v1}, LD1/c;->c(LO/e1;FLI/E;Lgi/c;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    if-ne v2, v3, :cond_8

    .line 266
    .line 267
    :goto_6
    return-object v3

    .line 268
    :cond_c
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object v0
.end method


# virtual methods
.method public final b(LCk/u0$a;)Z
    .locals 1

    .line 1
    sget-object v0, LCk/u0$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iget-object p0, p0, LCk/u0;->a:LO/e1;

    .line 11
    .line 12
    if-eq p1, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, LO/e1;->d()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    new-instance p0, Lai/n;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-interface {p0}, LO/e1;->c()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final c(LCk/u0$a;FLoi/a;Loi/l;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCk/u0$a;",
            "F",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "direction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LCk/u0;->b(LCk/u0$a;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_0
    iget-object v0, p0, LCk/u0;->d:LNj/J0;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    new-instance v0, LCk/u0$d;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, p0, v1}, LCk/u0$d;-><init>(LCk/u0;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    iget-object v3, p0, LCk/u0;->b:LNj/G;

    .line 26
    .line 27
    invoke-static {v3, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, LCk/u0;->d:LNj/J0;

    .line 32
    .line 33
    :cond_1
    new-instance v0, LCk/u0$b;

    .line 34
    .line 35
    invoke-direct {v0, p1, p2, p3, p4}, LCk/u0$b;-><init>(LCk/u0$a;FLoi/a;Loi/l;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, LCk/u0;->e:LPj/c;

    .line 39
    .line 40
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    return p0
.end method

.method public final d(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LCk/x0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LCk/x0;

    .line 7
    .line 8
    iget v1, v0, LCk/x0;->d:I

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
    iput v1, v0, LCk/x0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LCk/x0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LCk/x0;-><init>(LCk/u0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LCk/x0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LCk/x0;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LCk/x0;->a:LCk/u0;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, LCk/x0;->a:LCk/u0;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, LCk/u0;->e:LPj/c;

    .line 63
    .line 64
    sget-object v2, LCk/u0$b;->e:LCk/u0$b;

    .line 65
    .line 66
    iput-object p0, v0, LCk/x0;->a:LCk/u0;

    .line 67
    .line 68
    iput v4, v0, LCk/x0;->d:I

    .line 69
    .line 70
    invoke-interface {p1, v2, v0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_4

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    :goto_1
    iget-object p1, p0, LCk/u0;->d:LNj/J0;

    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    iput-object p0, v0, LCk/x0;->a:LCk/u0;

    .line 82
    .line 83
    iput v3, v0, LCk/x0;->d:I

    .line 84
    .line 85
    invoke-static {p1, v0}, LNj/u0;->g(LNj/r0;Lgi/c;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v1, :cond_5

    .line 90
    .line 91
    :goto_2
    return-object v1

    .line 92
    :cond_5
    :goto_3
    const/4 p1, 0x0

    .line 93
    iput-object p1, p0, LCk/u0;->d:LNj/J0;

    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
