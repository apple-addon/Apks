.class public final Lp0/J;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Li1/c;Lgi/a;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lp0/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lp0/I;

    .line 7
    .line 8
    iget v1, v0, Lp0/I;->c:I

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
    iput v1, v0, Lp0/I;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp0/I;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lp0/I;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp0/I;->c:I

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
    iget-object p0, v0, Lp0/I;->a:Li1/c;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 54
    .line 55
    iput-object p0, v0, Lp0/I;->a:Li1/c;

    .line 56
    .line 57
    iput v3, v0, Lp0/I;->c:I

    .line 58
    .line 59
    invoke-interface {p0, p1, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v1, :cond_3

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_3
    :goto_2
    check-cast p1, Li1/o;

    .line 67
    .line 68
    iget-object v2, p1, Li1/o;->a:Ljava/lang/Object;

    .line 69
    .line 70
    move-object v4, v2

    .line 71
    check-cast v4, Ljava/util/Collection;

    .line 72
    .line 73
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const/4 v5, 0x0

    .line 78
    :goto_3
    if-ge v5, v4, :cond_5

    .line 79
    .line 80
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    check-cast v6, Li1/x;

    .line 85
    .line 86
    invoke-static {v6}, LOc/c;->d(Li1/x;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-nez v6, :cond_4

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    return-object p1
.end method

.method public static final b(Li1/c;Lb0/m1;Li1/o;ILgi/a;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p4, Lp0/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lp0/M;

    .line 7
    .line 8
    iget v1, v0, Lp0/M;->f:I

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
    iput v1, v0, Lp0/M;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp0/M;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lp0/M;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp0/M;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v3, :cond_2

    .line 37
    .line 38
    if-ne v2, v5, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, Lp0/M;->b:Lb0/m1;

    .line 41
    .line 42
    iget-object p0, v0, Lp0/M;->a:Li1/c;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :catch_0
    move-exception p0

    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-wide p0, v0, Lp0/M;->d:J

    .line 61
    .line 62
    iget-object p2, v0, Lp0/M;->c:Lkotlin/jvm/internal/E;

    .line 63
    .line 64
    iget-object p3, v0, Lp0/M;->b:Lb0/m1;

    .line 65
    .line 66
    iget-object v2, v0, Lp0/M;->a:Li1/c;

    .line 67
    .line 68
    :try_start_1
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 69
    .line 70
    .line 71
    move-wide v6, p0

    .line 72
    move-object p1, p3

    .line 73
    move-object p0, v2

    .line 74
    goto :goto_2

    .line 75
    :catch_1
    move-exception p0

    .line 76
    move-object p1, p3

    .line 77
    goto/16 :goto_7

    .line 78
    .line 79
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :try_start_2
    iget-object p2, p2, Li1/o;->a:Ljava/lang/Object;

    .line 83
    .line 84
    invoke-static {p2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Li1/x;

    .line 89
    .line 90
    iget-wide v6, p2, Li1/x;->a:J

    .line 91
    .line 92
    iget-wide v8, p2, Li1/x;->c:J

    .line 93
    .line 94
    if-le p3, v5, :cond_4

    .line 95
    .line 96
    sget-object p2, Lp0/E$a;->d:LJ4/w1;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    sget-object p2, Lp0/E$a;->c:LJ3/m;

    .line 100
    .line 101
    :goto_1
    invoke-interface {p1, v8, v9, p2}, Lb0/m1;->c(JLp0/E;)V

    .line 102
    .line 103
    .line 104
    new-instance p2, Lkotlin/jvm/internal/E;

    .line 105
    .line 106
    invoke-direct {p2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 107
    .line 108
    .line 109
    const-wide p3, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    iput-wide p3, p2, Lkotlin/jvm/internal/E;->a:J

    .line 115
    .line 116
    invoke-interface {p0}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    invoke-interface {p3}, Lp1/p1;->b()J

    .line 121
    .line 122
    .line 123
    move-result-wide p3

    .line 124
    new-instance v2, Lp0/N;

    .line 125
    .line 126
    invoke-direct {v2, v6, v7, p2, v4}, Lp0/N;-><init>(JLkotlin/jvm/internal/E;Lkotlin/coroutines/Continuation;)V

    .line 127
    .line 128
    .line 129
    iput-object p0, v0, Lp0/M;->a:Li1/c;

    .line 130
    .line 131
    iput-object p1, v0, Lp0/M;->b:Lb0/m1;

    .line 132
    .line 133
    iput-object p2, v0, Lp0/M;->c:Lkotlin/jvm/internal/E;

    .line 134
    .line 135
    iput-wide v6, v0, Lp0/M;->d:J

    .line 136
    .line 137
    iput v3, v0, Lp0/M;->f:I

    .line 138
    .line 139
    invoke-interface {p0, p3, p4, v2, v0}, Li1/c;->J(JLoi/p;Lgi/a;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    if-ne p4, v1, :cond_5

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_5
    :goto_2
    check-cast p4, Lp0/o;

    .line 147
    .line 148
    if-nez p4, :cond_6

    .line 149
    .line 150
    sget-object p4, Lp0/o;->Timeout:Lp0/o;

    .line 151
    .line 152
    :cond_6
    sget-object p3, Lp0/o;->Cancel:Lp0/o;

    .line 153
    .line 154
    if-ne p4, p3, :cond_7

    .line 155
    .line 156
    invoke-interface {p1}, Lb0/m1;->onCancel()V

    .line 157
    .line 158
    .line 159
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_7
    sget-object p3, Lp0/o;->Up:Lp0/o;

    .line 163
    .line 164
    if-ne p4, p3, :cond_8

    .line 165
    .line 166
    invoke-interface {p1}, Lb0/m1;->a()V

    .line 167
    .line 168
    .line 169
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    return-object p0

    .line 172
    :cond_8
    sget-object p3, Lp0/o;->Drag:Lp0/o;

    .line 173
    .line 174
    if-ne p4, p3, :cond_9

    .line 175
    .line 176
    iget-wide p2, p2, Lkotlin/jvm/internal/E;->a:J

    .line 177
    .line 178
    invoke-interface {p1, p2, p3}, Lb0/m1;->e(J)V

    .line 179
    .line 180
    .line 181
    :cond_9
    new-instance p2, LCk/k0;

    .line 182
    .line 183
    const/4 p3, 0x7

    .line 184
    invoke-direct {p2, p1, p3}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 185
    .line 186
    .line 187
    iput-object p0, v0, Lp0/M;->a:Li1/c;

    .line 188
    .line 189
    iput-object p1, v0, Lp0/M;->b:Lb0/m1;

    .line 190
    .line 191
    iput-object v4, v0, Lp0/M;->c:Lkotlin/jvm/internal/E;

    .line 192
    .line 193
    iput v5, v0, Lp0/M;->f:I

    .line 194
    .line 195
    invoke-static {p0, v6, v7, p2, v0}, LO/S;->f(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p4

    .line 199
    if-ne p4, v1, :cond_a

    .line 200
    .line 201
    :goto_3
    return-object v1

    .line 202
    :cond_a
    :goto_4
    check-cast p4, Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    if-eqz p2, :cond_d

    .line 209
    .line 210
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    iget-object p0, p0, Li1/o;->a:Ljava/lang/Object;

    .line 215
    .line 216
    move-object p2, p0

    .line 217
    check-cast p2, Ljava/util/Collection;

    .line 218
    .line 219
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 220
    .line 221
    .line 222
    move-result p2

    .line 223
    const/4 p3, 0x0

    .line 224
    :goto_5
    if-ge p3, p2, :cond_c

    .line 225
    .line 226
    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p4

    .line 230
    check-cast p4, Li1/x;

    .line 231
    .line 232
    invoke-static {p4}, LOc/c;->f(Li1/x;)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_b

    .line 237
    .line 238
    invoke-virtual {p4}, Li1/x;->a()V

    .line 239
    .line 240
    .line 241
    :cond_b
    add-int/lit8 p3, p3, 0x1

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_c
    invoke-interface {p1}, Lb0/m1;->a()V

    .line 245
    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_d
    invoke-interface {p1}, Lb0/m1;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 249
    .line 250
    .line 251
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :goto_7
    invoke-interface {p1}, Lb0/m1;->onCancel()V

    .line 255
    .line 256
    .line 257
    throw p0
.end method

.method public static final c(Li1/E;Lp0/q;Lb0/m1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/E;",
            "Lp0/q;",
            "Lb0/m1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lp0/m;

    .line 2
    .line 3
    invoke-interface {p0}, Li1/E;->getViewConfiguration()Lp1/p1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lp0/m;-><init>(Lp1/p1;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lp0/J$a;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v0, p1, p2, v2}, Lp0/J$a;-><init>(Lp0/m;Lp0/q;Lb0/m1;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, v1, p3}, LO/i0;->b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 21
    .line 22
    if-ne p0, p1, :cond_0

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method

.method public static final d(Li1/c;Lp0/q;Lp0/m;Li1/o;Lgi/a;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p4, Lp0/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lp0/K;

    .line 7
    .line 8
    iget v1, v0, Lp0/K;->e:I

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
    iput v1, v0, Lp0/K;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp0/K;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lp0/K;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp0/K;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v3, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lp0/K;->c:Lkotlin/jvm/internal/B;

    .line 41
    .line 42
    iget-object p1, v0, Lp0/K;->b:Lp0/q;

    .line 43
    .line 44
    iget-object p2, v0, Lp0/K;->a:Li1/c;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto/16 :goto_6

    .line 50
    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p1, v0, Lp0/K;->b:Lp0/q;

    .line 63
    .line 64
    iget-object p0, v0, Lp0/K;->a:Li1/c;

    .line 65
    .line 66
    :try_start_1
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catchall_1
    move-exception p0

    .line 71
    goto :goto_3

    .line 72
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p4, p3, Li1/o;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-interface {p4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p4

    .line 81
    check-cast p4, Li1/x;

    .line 82
    .line 83
    iget p3, p3, Li1/o;->e:I

    .line 84
    .line 85
    and-int/2addr p3, v3

    .line 86
    if-eqz p3, :cond_7

    .line 87
    .line 88
    iget-wide p2, p4, Li1/x;->c:J

    .line 89
    .line 90
    invoke-interface {p1, p2, p3}, Lp0/q;->e(J)Z

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    if-eqz p2, :cond_d

    .line 95
    .line 96
    :try_start_2
    invoke-virtual {p4}, Li1/x;->a()V

    .line 97
    .line 98
    .line 99
    iget-wide p2, p4, Li1/x;->a:J

    .line 100
    .line 101
    new-instance p4, LW/n;

    .line 102
    .line 103
    const/16 v2, 0xc

    .line 104
    .line 105
    invoke-direct {p4, p1, v2}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    iput-object p0, v0, Lp0/K;->a:Li1/c;

    .line 109
    .line 110
    iput-object p1, v0, Lp0/K;->b:Lp0/q;

    .line 111
    .line 112
    iput v3, v0, Lp0/K;->e:I

    .line 113
    .line 114
    invoke-static {p0, p2, p3, p4, v0}, LO/S;->f(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    if-ne p4, v1, :cond_4

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_4
    :goto_1
    check-cast p4, Ljava/lang/Boolean;

    .line 122
    .line 123
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-eqz p2, :cond_6

    .line 128
    .line 129
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    iget-object p0, p0, Li1/o;->a:Ljava/lang/Object;

    .line 134
    .line 135
    move-object p2, p0

    .line 136
    check-cast p2, Ljava/util/Collection;

    .line 137
    .line 138
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    :goto_2
    if-ge v5, p2, :cond_6

    .line 143
    .line 144
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    check-cast p3, Li1/x;

    .line 149
    .line 150
    invoke-static {p3}, LOc/c;->f(Li1/x;)Z

    .line 151
    .line 152
    .line 153
    move-result p4

    .line 154
    if-eqz p4, :cond_5

    .line 155
    .line 156
    invoke-virtual {p3}, Li1/x;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 157
    .line 158
    .line 159
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_6
    invoke-interface {p1}, Lp0/q;->a()V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_9

    .line 166
    .line 167
    :goto_3
    invoke-interface {p1}, Lp0/q;->a()V

    .line 168
    .line 169
    .line 170
    throw p0

    .line 171
    :cond_7
    iget p2, p2, Lp0/m;->b:I

    .line 172
    .line 173
    sget-object p3, Lp0/E$a;->a:LJ3/k;

    .line 174
    .line 175
    if-eq p2, v3, :cond_9

    .line 176
    .line 177
    if-eq p2, v4, :cond_8

    .line 178
    .line 179
    sget-object v2, Lp0/E$a;->d:LJ4/w1;

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_8
    sget-object v2, Lp0/E$a;->c:LJ3/m;

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_9
    move-object v2, p3

    .line 186
    :goto_4
    iget-wide v6, p4, Li1/x;->c:J

    .line 187
    .line 188
    invoke-interface {p1, v6, v7, v2, p2}, Lp0/q;->c(JLp0/E;I)Z

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    if-eqz p2, :cond_d

    .line 193
    .line 194
    :try_start_3
    new-instance p2, Lkotlin/jvm/internal/B;

    .line 195
    .line 196
    invoke-direct {p2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p3

    .line 203
    xor-int/2addr p3, v3

    .line 204
    iput-boolean p3, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 205
    .line 206
    iget-wide p3, p4, Li1/x;->a:J

    .line 207
    .line 208
    new-instance v3, LO/x;

    .line 209
    .line 210
    invoke-direct {v3, p1, v2, p2}, LO/x;-><init>(Lp0/q;Lp0/E;Lkotlin/jvm/internal/B;)V

    .line 211
    .line 212
    .line 213
    iput-object p0, v0, Lp0/K;->a:Li1/c;

    .line 214
    .line 215
    iput-object p1, v0, Lp0/K;->b:Lp0/q;

    .line 216
    .line 217
    iput-object p2, v0, Lp0/K;->c:Lkotlin/jvm/internal/B;

    .line 218
    .line 219
    iput v4, v0, Lp0/K;->e:I

    .line 220
    .line 221
    invoke-static {p0, p3, p4, v3, v0}, LO/S;->f(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p4

    .line 225
    if-ne p4, v1, :cond_a

    .line 226
    .line 227
    :goto_5
    return-object v1

    .line 228
    :cond_a
    move-object v8, p2

    .line 229
    move-object p2, p0

    .line 230
    move-object p0, v8

    .line 231
    :goto_6
    check-cast p4, Ljava/lang/Boolean;

    .line 232
    .line 233
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 234
    .line 235
    .line 236
    move-result p3

    .line 237
    if-eqz p3, :cond_c

    .line 238
    .line 239
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 240
    .line 241
    if-eqz p0, :cond_c

    .line 242
    .line 243
    invoke-interface {p2}, Li1/c;->R0()Li1/o;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    iget-object p0, p0, Li1/o;->a:Ljava/lang/Object;

    .line 248
    .line 249
    move-object p2, p0

    .line 250
    check-cast p2, Ljava/util/Collection;

    .line 251
    .line 252
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    :goto_7
    if-ge v5, p2, :cond_c

    .line 257
    .line 258
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p3

    .line 262
    check-cast p3, Li1/x;

    .line 263
    .line 264
    invoke-static {p3}, LOc/c;->f(Li1/x;)Z

    .line 265
    .line 266
    .line 267
    move-result p4

    .line 268
    if-eqz p4, :cond_b

    .line 269
    .line 270
    invoke-virtual {p3}, Li1/x;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 271
    .line 272
    .line 273
    :cond_b
    add-int/lit8 v5, v5, 0x1

    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_c
    invoke-interface {p1}, Lp0/q;->a()V

    .line 277
    .line 278
    .line 279
    goto :goto_9

    .line 280
    :goto_8
    invoke-interface {p1}, Lp0/q;->a()V

    .line 281
    .line 282
    .line 283
    throw p0

    .line 284
    :cond_d
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0
.end method

.method public static final e(Li1/c;Lb0/m1;Li1/o;Lgi/a;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, Lp0/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lp0/L;

    .line 7
    .line 8
    iget v1, v0, Lp0/L;->e:I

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
    iput v1, v0, Lp0/L;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp0/L;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lp0/L;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp0/L;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v5, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, Lp0/L;->b:Lb0/m1;

    .line 41
    .line 42
    iget-object p0, v0, Lp0/L;->a:Li1/c;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :catch_0
    move-exception p0

    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v0, Lp0/L;->c:Li1/x;

    .line 61
    .line 62
    iget-object p1, v0, Lp0/L;->b:Lb0/m1;

    .line 63
    .line 64
    iget-object p2, v0, Lp0/L;->a:Li1/c;

    .line 65
    .line 66
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 67
    .line 68
    .line 69
    move-object v10, p2

    .line 70
    move-object p2, p0

    .line 71
    move-object p0, v10

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :try_start_2
    iget-object p2, p2, Li1/o;->a:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {p2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Li1/x;

    .line 83
    .line 84
    iget-wide v6, p2, Li1/x;->a:J

    .line 85
    .line 86
    iput-object p0, v0, Lp0/L;->a:Li1/c;

    .line 87
    .line 88
    iput-object p1, v0, Lp0/L;->b:Lb0/m1;

    .line 89
    .line 90
    iput-object p2, v0, Lp0/L;->c:Li1/x;

    .line 91
    .line 92
    iput v4, v0, Lp0/L;->e:I

    .line 93
    .line 94
    invoke-static {p0, v6, v7, v0}, LO/S;->c(Li1/c;JLgi/a;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    if-ne p3, v1, :cond_4

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    :goto_1
    check-cast p3, Li1/x;

    .line 102
    .line 103
    if-eqz p3, :cond_a

    .line 104
    .line 105
    iget-wide v6, p3, Li1/x;->c:J

    .line 106
    .line 107
    invoke-interface {p0}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    iget v8, p2, Li1/x;->i:I

    .line 112
    .line 113
    invoke-static {v2, v8}, LO/S;->i(Lp1/p1;I)F

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    iget-wide v8, p2, Li1/x;->c:J

    .line 118
    .line 119
    invoke-static {v8, v9, v6, v7}, LU0/c;->e(JJ)J

    .line 120
    .line 121
    .line 122
    move-result-wide v8

    .line 123
    invoke-static {v8, v9}, LU0/c;->c(J)F

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    cmpg-float p2, p2, v2

    .line 128
    .line 129
    if-gez p2, :cond_5

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_5
    move v4, v3

    .line 133
    :goto_2
    if-eqz v4, :cond_a

    .line 134
    .line 135
    sget-object p2, Lp0/E$a;->c:LJ3/m;

    .line 136
    .line 137
    invoke-interface {p1, v6, v7, p2}, Lb0/m1;->c(JLp0/E;)V

    .line 138
    .line 139
    .line 140
    iget-wide p2, p3, Li1/x;->a:J

    .line 141
    .line 142
    new-instance v2, LCk/j0;

    .line 143
    .line 144
    const/4 v4, 0x4

    .line 145
    invoke-direct {v2, p1, v4}, LCk/j0;-><init>(Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    iput-object p0, v0, Lp0/L;->a:Li1/c;

    .line 149
    .line 150
    iput-object p1, v0, Lp0/L;->b:Lb0/m1;

    .line 151
    .line 152
    const/4 v4, 0x0

    .line 153
    iput-object v4, v0, Lp0/L;->c:Li1/x;

    .line 154
    .line 155
    iput v5, v0, Lp0/L;->e:I

    .line 156
    .line 157
    invoke-static {p0, p2, p3, v2, v0}, LO/S;->f(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    if-ne p3, v1, :cond_6

    .line 162
    .line 163
    :goto_3
    return-object v1

    .line 164
    :cond_6
    :goto_4
    check-cast p3, Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-eqz p2, :cond_9

    .line 171
    .line 172
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    iget-object p0, p0, Li1/o;->a:Ljava/lang/Object;

    .line 177
    .line 178
    move-object p2, p0

    .line 179
    check-cast p2, Ljava/util/Collection;

    .line 180
    .line 181
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    :goto_5
    if-ge v3, p2, :cond_8

    .line 186
    .line 187
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    check-cast p3, Li1/x;

    .line 192
    .line 193
    invoke-static {p3}, LOc/c;->f(Li1/x;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_7

    .line 198
    .line 199
    invoke-virtual {p3}, Li1/x;->a()V

    .line 200
    .line 201
    .line 202
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_8
    invoke-interface {p1}, Lb0/m1;->a()V

    .line 206
    .line 207
    .line 208
    goto :goto_6

    .line 209
    :cond_9
    invoke-interface {p1}, Lb0/m1;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 210
    .line 211
    .line 212
    :cond_a
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0

    .line 215
    :goto_7
    invoke-interface {p1}, Lb0/m1;->onCancel()V

    .line 216
    .line 217
    .line 218
    throw p0
.end method
