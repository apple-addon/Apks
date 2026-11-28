.class public final LTc/H;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(JJLTc/G;Ljc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LTc/H;->c(JJLTc/G;Ljc/d;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(JJLTc/G;Ljc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LTc/H;->d(JJLTc/G;Ljc/d;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(JJLTc/G;Ljc/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "LTc/G<",
            "-",
            "Lac/T0;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, LTc/H$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, LTc/H$a;

    .line 7
    .line 8
    iget v1, v0, LTc/H$a;->d:I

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
    iput v1, v0, LTc/H$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTc/H$a;

    .line 21
    .line 22
    invoke-direct {v0, p5}, LTc/H$a;-><init>(Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, LTc/H$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LTc/H$a;->d:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_5

    .line 37
    .line 38
    if-eq v2, v5, :cond_4

    .line 39
    .line 40
    if-eq v2, v4, :cond_3

    .line 41
    .line 42
    if-ne v2, v3, :cond_2

    .line 43
    .line 44
    iget-wide p0, v0, LTc/H$a;->a:J

    .line 45
    .line 46
    iget-object p2, v0, LTc/H$a;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p2, LTc/G;

    .line 49
    .line 50
    invoke-static {p5}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    move-object p4, p2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_3
    iget-wide p0, v0, LTc/H$a;->a:J

    .line 64
    .line 65
    iget-object p2, v0, LTc/H$a;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p2, LTc/G;

    .line 68
    .line 69
    invoke-static {p5}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    iget-wide p0, v0, LTc/H$a;->a:J

    .line 74
    .line 75
    iget-object p2, v0, LTc/H$a;->b:Ljava/lang/Object;

    .line 76
    .line 77
    move-object p4, p2

    .line 78
    check-cast p4, LTc/G;

    .line 79
    .line 80
    invoke-static {p5}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_5
    invoke-static {p5}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iput-object p4, v0, LTc/H$a;->b:Ljava/lang/Object;

    .line 88
    .line 89
    iput-wide p0, v0, LTc/H$a;->a:J

    .line 90
    .line 91
    iput v5, v0, LTc/H$a;->d:I

    .line 92
    .line 93
    invoke-static {p2, p3, v0}, LRc/e0;->b(JLjc/d;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-ne p2, v1, :cond_6

    .line 98
    .line 99
    return-object v1

    .line 100
    :cond_6
    :goto_1
    sget-object p2, Lac/T0;->a:Lac/T0;

    .line 101
    .line 102
    iput-object p4, v0, LTc/H$a;->b:Ljava/lang/Object;

    .line 103
    .line 104
    iput-wide p0, v0, LTc/H$a;->a:J

    .line 105
    .line 106
    iput v4, v0, LTc/H$a;->d:I

    .line 107
    .line 108
    invoke-interface {p4, p2, v0}, LTc/G;->b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-ne p2, v1, :cond_7

    .line 113
    .line 114
    return-object v1

    .line 115
    :cond_7
    move-object p2, p4

    .line 116
    :goto_2
    iput-object p2, v0, LTc/H$a;->b:Ljava/lang/Object;

    .line 117
    .line 118
    iput-wide p0, v0, LTc/H$a;->a:J

    .line 119
    .line 120
    iput v3, v0, LTc/H$a;->d:I

    .line 121
    .line 122
    invoke-static {p0, p1, v0}, LRc/e0;->b(JLjc/d;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    if-ne p3, v1, :cond_1

    .line 127
    .line 128
    return-object v1
.end method

.method public static final d(JJLTc/G;Ljc/d;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "LTc/G<",
            "-",
            "Lac/T0;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    instance-of v1, v0, LTc/H$b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LTc/H$b;

    .line 9
    .line 10
    iget v2, v1, LTc/H$b;->e:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, LTc/H$b;->e:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LTc/H$b;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LTc/H$b;-><init>(Ljc/d;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, LTc/H$b;->d:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget v3, v1, LTc/H$b;->e:I

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    const/4 v5, 0x3

    .line 37
    const/4 v6, 0x2

    .line 38
    const/4 v7, 0x1

    .line 39
    if-eqz v3, :cond_6

    .line 40
    .line 41
    if-eq v3, v7, :cond_5

    .line 42
    .line 43
    if-eq v3, v6, :cond_4

    .line 44
    .line 45
    if-eq v3, v5, :cond_2

    .line 46
    .line 47
    if-ne v3, v4, :cond_1

    .line 48
    .line 49
    iget-wide v7, v1, LTc/H$b;->b:J

    .line 50
    .line 51
    iget-wide v9, v1, LTc/H$b;->a:J

    .line 52
    .line 53
    iget-object v3, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v3, LTc/G;

    .line 56
    .line 57
    invoke-static {v0}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 v0, 0x3

    .line 61
    const/4 v11, 0x4

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_2
    iget-wide v7, v1, LTc/H$b;->b:J

    .line 72
    .line 73
    iget-wide v9, v1, LTc/H$b;->a:J

    .line 74
    .line 75
    iget-object v3, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v3, LTc/G;

    .line 78
    .line 79
    invoke-static {v0}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 v0, 0x3

    .line 83
    :cond_3
    :goto_1
    move-wide/from16 v16, v7

    .line 84
    .line 85
    move-wide v7, v9

    .line 86
    move-wide/from16 v9, v16

    .line 87
    .line 88
    goto/16 :goto_7

    .line 89
    .line 90
    :cond_4
    iget-wide v7, v1, LTc/H$b;->b:J

    .line 91
    .line 92
    iget-wide v9, v1, LTc/H$b;->a:J

    .line 93
    .line 94
    iget-object v3, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v3, LTc/G;

    .line 97
    .line 98
    invoke-static {v0}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_5
    iget-wide v7, v1, LTc/H$b;->b:J

    .line 103
    .line 104
    iget-wide v9, v1, LTc/H$b;->a:J

    .line 105
    .line 106
    iget-object v3, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v3, LTc/G;

    .line 109
    .line 110
    invoke-static {v0}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    move-object v0, v3

    .line 114
    move-wide v10, v9

    .line 115
    goto :goto_3

    .line 116
    :cond_6
    invoke-static {v0}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-static {}, LRc/c;->b()LRc/b;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-eqz v0, :cond_7

    .line 124
    .line 125
    invoke-virtual {v0}, LRc/b;->b()J

    .line 126
    .line 127
    .line 128
    move-result-wide v8

    .line 129
    goto :goto_2

    .line 130
    :cond_7
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 131
    .line 132
    .line 133
    move-result-wide v8

    .line 134
    :goto_2
    invoke-static/range {p2 .. p3}, LRc/w0;->d(J)J

    .line 135
    .line 136
    .line 137
    move-result-wide v10

    .line 138
    add-long/2addr v8, v10

    .line 139
    move-object/from16 v0, p4

    .line 140
    .line 141
    iput-object v0, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 142
    .line 143
    move-wide/from16 v10, p0

    .line 144
    .line 145
    iput-wide v10, v1, LTc/H$b;->a:J

    .line 146
    .line 147
    iput-wide v8, v1, LTc/H$b;->b:J

    .line 148
    .line 149
    iput v7, v1, LTc/H$b;->e:I

    .line 150
    .line 151
    move-wide/from16 v12, p2

    .line 152
    .line 153
    invoke-static {v12, v13, v1}, LRc/e0;->b(JLjc/d;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    if-ne v3, v2, :cond_8

    .line 158
    .line 159
    return-object v2

    .line 160
    :cond_8
    move-wide v7, v8

    .line 161
    :goto_3
    invoke-static {v10, v11}, LRc/w0;->d(J)J

    .line 162
    .line 163
    .line 164
    move-result-wide v9

    .line 165
    :goto_4
    add-long/2addr v7, v9

    .line 166
    sget-object v3, Lac/T0;->a:Lac/T0;

    .line 167
    .line 168
    iput-object v0, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 169
    .line 170
    iput-wide v7, v1, LTc/H$b;->a:J

    .line 171
    .line 172
    iput-wide v9, v1, LTc/H$b;->b:J

    .line 173
    .line 174
    iput v6, v1, LTc/H$b;->e:I

    .line 175
    .line 176
    invoke-interface {v0, v3, v1}, LTc/G;->b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    if-ne v3, v2, :cond_9

    .line 181
    .line 182
    return-object v2

    .line 183
    :cond_9
    move-object v3, v0

    .line 184
    move-wide/from16 v16, v7

    .line 185
    .line 186
    move-wide v7, v9

    .line 187
    move-wide/from16 v9, v16

    .line 188
    .line 189
    :goto_5
    invoke-static {}, LRc/c;->b()LRc/b;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-eqz v0, :cond_a

    .line 194
    .line 195
    invoke-virtual {v0}, LRc/b;->b()J

    .line 196
    .line 197
    .line 198
    move-result-wide v11

    .line 199
    goto :goto_6

    .line 200
    :cond_a
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 201
    .line 202
    .line 203
    move-result-wide v11

    .line 204
    :goto_6
    sub-long v13, v9, v11

    .line 205
    .line 206
    const-wide/16 v4, 0x0

    .line 207
    .line 208
    invoke-static {v13, v14, v4, v5}, LIc/s;->v(JJ)J

    .line 209
    .line 210
    .line 211
    move-result-wide v13

    .line 212
    cmp-long v15, v13, v4

    .line 213
    .line 214
    if-nez v15, :cond_b

    .line 215
    .line 216
    cmp-long v15, v7, v4

    .line 217
    .line 218
    if-eqz v15, :cond_b

    .line 219
    .line 220
    sub-long v4, v11, v9

    .line 221
    .line 222
    rem-long/2addr v4, v7

    .line 223
    sub-long v4, v7, v4

    .line 224
    .line 225
    add-long v9, v11, v4

    .line 226
    .line 227
    invoke-static {v4, v5}, LRc/w0;->c(J)J

    .line 228
    .line 229
    .line 230
    move-result-wide v4

    .line 231
    iput-object v3, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 232
    .line 233
    iput-wide v9, v1, LTc/H$b;->a:J

    .line 234
    .line 235
    iput-wide v7, v1, LTc/H$b;->b:J

    .line 236
    .line 237
    const/4 v0, 0x3

    .line 238
    iput v0, v1, LTc/H$b;->e:I

    .line 239
    .line 240
    invoke-static {v4, v5, v1}, LRc/e0;->b(JLjc/d;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    if-ne v4, v2, :cond_3

    .line 245
    .line 246
    return-object v2

    .line 247
    :goto_7
    move-object v0, v3

    .line 248
    const/4 v4, 0x4

    .line 249
    const/4 v5, 0x3

    .line 250
    goto :goto_4

    .line 251
    :cond_b
    const/4 v0, 0x3

    .line 252
    invoke-static {v13, v14}, LRc/w0;->c(J)J

    .line 253
    .line 254
    .line 255
    move-result-wide v4

    .line 256
    iput-object v3, v1, LTc/H$b;->c:Ljava/lang/Object;

    .line 257
    .line 258
    iput-wide v9, v1, LTc/H$b;->a:J

    .line 259
    .line 260
    iput-wide v7, v1, LTc/H$b;->b:J

    .line 261
    .line 262
    const/4 v11, 0x4

    .line 263
    iput v11, v1, LTc/H$b;->e:I

    .line 264
    .line 265
    invoke-static {v4, v5, v1}, LRc/e0;->b(JLjc/d;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    if-ne v4, v2, :cond_3

    .line 270
    .line 271
    return-object v2
.end method

.method public static final e(JJLjc/g;LTc/I;)LTc/F;
    .locals 9
    .param p4    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # LTc/I;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/d1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljc/g;",
            "LTc/I;",
            ")",
            "LTc/F<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, " ms"

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    cmp-long v3, p0, v1

    .line 6
    .line 7
    if-ltz v3, :cond_1

    .line 8
    .line 9
    cmp-long v3, p2, v1

    .line 10
    .line 11
    if-ltz v3, :cond_0

    .line 12
    .line 13
    sget-object v0, LRc/D0;->a:LRc/D0;

    .line 14
    .line 15
    invoke-static {}, LRc/l0;->g()LRc/N;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, p4}, Ljc/a;->y1(Ljc/g;)Ljc/g;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    new-instance v8, LTc/H$c;

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    move-object v1, v8

    .line 27
    move-object v2, p5

    .line 28
    move-wide v3, p0

    .line 29
    move-wide v5, p2

    .line 30
    invoke-direct/range {v1 .. v7}, LTc/H$c;-><init>(LTc/I;JJLjc/d;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    invoke-static {v0, p4, p0, v8}, LTc/B;->e(LRc/T;Ljc/g;ILyc/p;)LTc/F;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string p1, "Expected non-negative initial delay, but has "

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string p3, "Expected non-negative delay, but has "

    .line 75
    .line 76
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p1
.end method

.method public static synthetic f(JJLjc/g;LTc/I;ILjava/lang/Object;)LTc/F;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    move-wide p2, p0

    .line 6
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 7
    .line 8
    if-eqz p7, :cond_1

    .line 9
    .line 10
    sget-object p4, Ljc/i;->a:Ljc/i;

    .line 11
    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 13
    .line 14
    if-eqz p6, :cond_2

    .line 15
    .line 16
    sget-object p5, LTc/I;->a:LTc/I;

    .line 17
    .line 18
    :cond_2
    invoke-static/range {p0 .. p5}, LTc/H;->e(JJLjc/g;LTc/I;)LTc/F;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
