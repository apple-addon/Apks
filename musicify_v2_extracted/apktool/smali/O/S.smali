.class public final LO/S;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/high16 v0, 0x3fc0000000000000L    # 0.125

    .line 2
    .line 3
    double-to-float v0, v0

    .line 4
    const/16 v1, 0x12

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    sput v0, LO/S;->a:F

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Li1/c;JLgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-wide/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    instance-of v3, v2, LO/I;

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    move-object v3, v2

    .line 10
    check-cast v3, LO/I;

    .line 11
    .line 12
    iget v4, v3, LO/I;->d:I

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
    iput v4, v3, LO/I;->d:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, LO/I;

    .line 25
    .line 26
    invoke-direct {v3, v2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v2, v3, LO/I;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v5, v3, LO/I;->d:I

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    const/4 v7, 0x0

    .line 37
    if-eqz v5, :cond_2

    .line 38
    .line 39
    if-ne v5, v6, :cond_1

    .line 40
    .line 41
    iget-object v0, v3, LO/I;->b:Lkotlin/jvm/internal/E;

    .line 42
    .line 43
    iget-object v1, v3, LO/I;->a:Li1/c;

    .line 44
    .line 45
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object/from16 v16, v1

    .line 49
    .line 50
    move-object v1, v0

    .line 51
    move-object/from16 v0, v16

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface/range {p0 .. p0}, Li1/c;->R0()Li1/o;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2, v0, v1}, LO/S;->h(Li1/o;J)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    goto/16 :goto_8

    .line 76
    .line 77
    :cond_3
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 78
    .line 79
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-wide v0, v2, Lkotlin/jvm/internal/E;->a:J

    .line 83
    .line 84
    move-object/from16 v0, p0

    .line 85
    .line 86
    :goto_1
    iput-object v0, v3, LO/I;->a:Li1/c;

    .line 87
    .line 88
    iput-object v2, v3, LO/I;->b:Lkotlin/jvm/internal/E;

    .line 89
    .line 90
    iput v6, v3, LO/I;->d:I

    .line 91
    .line 92
    sget-object v1, Li1/p;->Main:Li1/p;

    .line 93
    .line 94
    invoke-interface {v0, v1, v3}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-ne v1, v4, :cond_4

    .line 99
    .line 100
    return-object v4

    .line 101
    :cond_4
    move-object/from16 v16, v2

    .line 102
    .line 103
    move-object v2, v1

    .line 104
    move-object/from16 v1, v16

    .line 105
    .line 106
    :goto_2
    check-cast v2, Li1/o;

    .line 107
    .line 108
    iget-object v5, v2, Li1/o;->a:Ljava/lang/Object;

    .line 109
    .line 110
    move-object v8, v5

    .line 111
    check-cast v8, Ljava/util/Collection;

    .line 112
    .line 113
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    const/4 v9, 0x0

    .line 118
    move v10, v9

    .line 119
    :goto_3
    if-ge v10, v8, :cond_6

    .line 120
    .line 121
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    move-object v12, v11

    .line 126
    check-cast v12, Li1/x;

    .line 127
    .line 128
    iget-wide v12, v12, Li1/x;->a:J

    .line 129
    .line 130
    iget-wide v14, v1, Lkotlin/jvm/internal/E;->a:J

    .line 131
    .line 132
    invoke-static {v12, v13, v14, v15}, Li1/w;->a(JJ)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_5

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    move-object v11, v7

    .line 143
    :goto_4
    check-cast v11, Li1/x;

    .line 144
    .line 145
    if-nez v11, :cond_7

    .line 146
    .line 147
    move-object v11, v7

    .line 148
    goto :goto_7

    .line 149
    :cond_7
    invoke-static {v11}, LOc/c;->g(Li1/x;)Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-eqz v5, :cond_b

    .line 154
    .line 155
    iget-object v2, v2, Li1/o;->a:Ljava/lang/Object;

    .line 156
    .line 157
    move-object v5, v2

    .line 158
    check-cast v5, Ljava/util/Collection;

    .line 159
    .line 160
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    :goto_5
    if-ge v9, v5, :cond_9

    .line 165
    .line 166
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    move-object v10, v8

    .line 171
    check-cast v10, Li1/x;

    .line 172
    .line 173
    iget-boolean v10, v10, Li1/x;->d:Z

    .line 174
    .line 175
    if-eqz v10, :cond_8

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_9
    move-object v8, v7

    .line 182
    :goto_6
    check-cast v8, Li1/x;

    .line 183
    .line 184
    if-nez v8, :cond_a

    .line 185
    .line 186
    goto :goto_7

    .line 187
    :cond_a
    iget-wide v8, v8, Li1/x;->a:J

    .line 188
    .line 189
    iput-wide v8, v1, Lkotlin/jvm/internal/E;->a:J

    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_b
    invoke-static {v11, v6}, LOc/c;->m(Li1/x;Z)J

    .line 193
    .line 194
    .line 195
    move-result-wide v8

    .line 196
    const-wide/16 v12, 0x0

    .line 197
    .line 198
    invoke-static {v8, v9, v12, v13}, LU0/c;->b(JJ)Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-nez v2, :cond_d

    .line 203
    .line 204
    :goto_7
    if-eqz v11, :cond_c

    .line 205
    .line 206
    invoke-virtual {v11}, Li1/x;->b()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-nez v0, :cond_c

    .line 211
    .line 212
    return-object v11

    .line 213
    :cond_c
    :goto_8
    return-object v7

    .line 214
    :cond_d
    :goto_9
    move-object v2, v1

    .line 215
    goto/16 :goto_1
.end method

.method public static final b(Li1/c;JLoi/p;Lgi/a;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-wide/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    instance-of v3, v2, LO/J;

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    move-object v3, v2

    .line 10
    check-cast v3, LO/J;

    .line 11
    .line 12
    iget v4, v3, LO/J;->h:I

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
    iput v4, v3, LO/J;->h:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, LO/J;

    .line 25
    .line 26
    invoke-direct {v3, v2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v2, v3, LO/J;->g:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v5, v3, LO/J;->h:I

    .line 34
    .line 35
    const-wide/16 v6, 0x0

    .line 36
    .line 37
    const/4 v8, 0x1

    .line 38
    const/4 v9, 0x2

    .line 39
    const/4 v10, 0x0

    .line 40
    if-eqz v5, :cond_3

    .line 41
    .line 42
    if-eq v5, v8, :cond_2

    .line 43
    .line 44
    if-ne v5, v9, :cond_1

    .line 45
    .line 46
    iget v0, v3, LO/J;->f:F

    .line 47
    .line 48
    iget-object v1, v3, LO/J;->e:Li1/x;

    .line 49
    .line 50
    iget-object v5, v3, LO/J;->d:LO/x1;

    .line 51
    .line 52
    iget-object v11, v3, LO/J;->c:Lkotlin/jvm/internal/E;

    .line 53
    .line 54
    iget-object v12, v3, LO/J;->b:Li1/c;

    .line 55
    .line 56
    iget-object v13, v3, LO/J;->a:Loi/p;

    .line 57
    .line 58
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object v2, v5

    .line 62
    move v8, v9

    .line 63
    move-object/from16 v19, v10

    .line 64
    .line 65
    move v5, v0

    .line 66
    move-object v0, v12

    .line 67
    goto/16 :goto_9

    .line 68
    .line 69
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :cond_2
    iget v0, v3, LO/J;->f:F

    .line 78
    .line 79
    iget-object v1, v3, LO/J;->d:LO/x1;

    .line 80
    .line 81
    iget-object v5, v3, LO/J;->c:Lkotlin/jvm/internal/E;

    .line 82
    .line 83
    iget-object v11, v3, LO/J;->b:Li1/c;

    .line 84
    .line 85
    iget-object v12, v3, LO/J;->a:Loi/p;

    .line 86
    .line 87
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    move/from16 v18, v0

    .line 91
    .line 92
    move-object v13, v1

    .line 93
    move-object v0, v11

    .line 94
    move-object v1, v12

    .line 95
    move-object v11, v5

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    sget-object v2, LO/D0;->Horizontal:LO/D0;

    .line 101
    .line 102
    invoke-interface/range {p0 .. p0}, Li1/c;->R0()Li1/o;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-static {v5, v0, v1}, LO/S;->h(Li1/o;J)Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_4

    .line 111
    .line 112
    move-object/from16 v19, v10

    .line 113
    .line 114
    goto/16 :goto_a

    .line 115
    .line 116
    :cond_4
    invoke-interface/range {p0 .. p0}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-interface {v5}, Lp1/p1;->g()F

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    new-instance v11, Lkotlin/jvm/internal/E;

    .line 125
    .line 126
    invoke-direct {v11}, Lkotlin/jvm/internal/E;-><init>()V

    .line 127
    .line 128
    .line 129
    iput-wide v0, v11, Lkotlin/jvm/internal/E;->a:J

    .line 130
    .line 131
    new-instance v0, LO/x1;

    .line 132
    .line 133
    invoke-direct {v0, v6, v7, v2}, LO/x1;-><init>(JLO/D0;)V

    .line 134
    .line 135
    .line 136
    move-object/from16 v1, p3

    .line 137
    .line 138
    move-object v2, v0

    .line 139
    move-object/from16 v0, p0

    .line 140
    .line 141
    :goto_1
    iput-object v1, v3, LO/J;->a:Loi/p;

    .line 142
    .line 143
    iput-object v0, v3, LO/J;->b:Li1/c;

    .line 144
    .line 145
    iput-object v11, v3, LO/J;->c:Lkotlin/jvm/internal/E;

    .line 146
    .line 147
    iput-object v2, v3, LO/J;->d:LO/x1;

    .line 148
    .line 149
    iput-object v10, v3, LO/J;->e:Li1/x;

    .line 150
    .line 151
    iput v5, v3, LO/J;->f:F

    .line 152
    .line 153
    iput v8, v3, LO/J;->h:I

    .line 154
    .line 155
    sget-object v12, Li1/p;->Main:Li1/p;

    .line 156
    .line 157
    invoke-interface {v0, v12, v3}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v12

    .line 161
    if-ne v12, v4, :cond_5

    .line 162
    .line 163
    goto/16 :goto_8

    .line 164
    .line 165
    :cond_5
    move-object v13, v2

    .line 166
    move/from16 v18, v5

    .line 167
    .line 168
    move-object v2, v12

    .line 169
    :goto_2
    check-cast v2, Li1/o;

    .line 170
    .line 171
    iget-object v5, v2, Li1/o;->a:Ljava/lang/Object;

    .line 172
    .line 173
    move-object v12, v5

    .line 174
    check-cast v12, Ljava/util/Collection;

    .line 175
    .line 176
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    const/4 v15, 0x0

    .line 181
    :goto_3
    if-ge v15, v12, :cond_7

    .line 182
    .line 183
    invoke-interface {v5, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v16

    .line 187
    move-object/from16 v8, v16

    .line 188
    .line 189
    check-cast v8, Li1/x;

    .line 190
    .line 191
    move/from16 v17, v15

    .line 192
    .line 193
    iget-wide v14, v8, Li1/x;->a:J

    .line 194
    .line 195
    move-object/from16 v19, v10

    .line 196
    .line 197
    iget-wide v9, v11, Lkotlin/jvm/internal/E;->a:J

    .line 198
    .line 199
    invoke-static {v14, v15, v9, v10}, Li1/w;->a(JJ)Z

    .line 200
    .line 201
    .line 202
    move-result v9

    .line 203
    if-eqz v9, :cond_6

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_6
    add-int/lit8 v15, v17, 0x1

    .line 207
    .line 208
    move-object/from16 v10, v19

    .line 209
    .line 210
    const/4 v8, 0x1

    .line 211
    const/4 v9, 0x2

    .line 212
    goto :goto_3

    .line 213
    :cond_7
    move-object/from16 v19, v10

    .line 214
    .line 215
    move-object/from16 v16, v19

    .line 216
    .line 217
    :goto_4
    move-object/from16 v5, v16

    .line 218
    .line 219
    check-cast v5, Li1/x;

    .line 220
    .line 221
    if-nez v5, :cond_8

    .line 222
    .line 223
    goto/16 :goto_a

    .line 224
    .line 225
    :cond_8
    invoke-virtual {v5}, Li1/x;->b()Z

    .line 226
    .line 227
    .line 228
    move-result v9

    .line 229
    if-eqz v9, :cond_9

    .line 230
    .line 231
    goto/16 :goto_a

    .line 232
    .line 233
    :cond_9
    invoke-static {v5}, LOc/c;->g(Li1/x;)Z

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    if-eqz v9, :cond_d

    .line 238
    .line 239
    iget-object v2, v2, Li1/o;->a:Ljava/lang/Object;

    .line 240
    .line 241
    move-object v5, v2

    .line 242
    check-cast v5, Ljava/util/Collection;

    .line 243
    .line 244
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    const/4 v14, 0x0

    .line 249
    :goto_5
    if-ge v14, v5, :cond_b

    .line 250
    .line 251
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v9

    .line 255
    move-object v10, v9

    .line 256
    check-cast v10, Li1/x;

    .line 257
    .line 258
    iget-boolean v10, v10, Li1/x;->d:Z

    .line 259
    .line 260
    if-eqz v10, :cond_a

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_a
    add-int/lit8 v14, v14, 0x1

    .line 264
    .line 265
    goto :goto_5

    .line 266
    :cond_b
    move-object/from16 v9, v19

    .line 267
    .line 268
    :goto_6
    check-cast v9, Li1/x;

    .line 269
    .line 270
    if-nez v9, :cond_c

    .line 271
    .line 272
    goto/16 :goto_a

    .line 273
    .line 274
    :cond_c
    iget-wide v9, v9, Li1/x;->a:J

    .line 275
    .line 276
    iput-wide v9, v11, Lkotlin/jvm/internal/E;->a:J

    .line 277
    .line 278
    move/from16 v2, v18

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_d
    iget-wide v14, v5, Li1/x;->c:J

    .line 282
    .line 283
    iget-wide v9, v5, Li1/x;->g:J

    .line 284
    .line 285
    move-wide/from16 v16, v9

    .line 286
    .line 287
    invoke-virtual/range {v13 .. v18}, LO/x1;->a(JJF)J

    .line 288
    .line 289
    .line 290
    move-result-wide v9

    .line 291
    move/from16 v2, v18

    .line 292
    .line 293
    const-wide v14, 0x7fffffff7fffffffL

    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    and-long/2addr v14, v9

    .line 299
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    cmp-long v12, v14, v16

    .line 305
    .line 306
    if-eqz v12, :cond_f

    .line 307
    .line 308
    const/16 v12, 0x20

    .line 309
    .line 310
    shr-long/2addr v9, v12

    .line 311
    long-to-int v9, v9

    .line 312
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 313
    .line 314
    .line 315
    move-result v9

    .line 316
    new-instance v10, Ljava/lang/Float;

    .line 317
    .line 318
    invoke-direct {v10, v9}, Ljava/lang/Float;-><init>(F)V

    .line 319
    .line 320
    .line 321
    invoke-interface {v1, v5, v10}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v5}, Li1/x;->b()Z

    .line 325
    .line 326
    .line 327
    move-result v9

    .line 328
    if-eqz v9, :cond_e

    .line 329
    .line 330
    return-object v5

    .line 331
    :cond_e
    iput-wide v6, v13, LO/x1;->b:J

    .line 332
    .line 333
    :goto_7
    move v5, v2

    .line 334
    move-object v2, v13

    .line 335
    move-object/from16 v10, v19

    .line 336
    .line 337
    const/4 v8, 0x1

    .line 338
    const/4 v9, 0x2

    .line 339
    goto/16 :goto_1

    .line 340
    .line 341
    :cond_f
    sget-object v9, Li1/p;->Final:Li1/p;

    .line 342
    .line 343
    iput-object v1, v3, LO/J;->a:Loi/p;

    .line 344
    .line 345
    iput-object v0, v3, LO/J;->b:Li1/c;

    .line 346
    .line 347
    iput-object v11, v3, LO/J;->c:Lkotlin/jvm/internal/E;

    .line 348
    .line 349
    iput-object v13, v3, LO/J;->d:LO/x1;

    .line 350
    .line 351
    iput-object v5, v3, LO/J;->e:Li1/x;

    .line 352
    .line 353
    iput v2, v3, LO/J;->f:F

    .line 354
    .line 355
    const/4 v8, 0x2

    .line 356
    iput v8, v3, LO/J;->h:I

    .line 357
    .line 358
    invoke-interface {v0, v9, v3}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    if-ne v9, v4, :cond_10

    .line 363
    .line 364
    :goto_8
    return-object v4

    .line 365
    :cond_10
    move-object/from16 v20, v13

    .line 366
    .line 367
    move-object v13, v1

    .line 368
    move-object v1, v5

    .line 369
    move v5, v2

    .line 370
    move-object/from16 v2, v20

    .line 371
    .line 372
    :goto_9
    invoke-virtual {v1}, Li1/x;->b()Z

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    if-eqz v1, :cond_11

    .line 377
    .line 378
    :goto_a
    return-object v19

    .line 379
    :cond_11
    move v9, v8

    .line 380
    move-object v1, v13

    .line 381
    move-object/from16 v10, v19

    .line 382
    .line 383
    const/4 v8, 0x1

    .line 384
    goto/16 :goto_1
.end method

.method public static final c(Li1/c;JLgi/a;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p3, LO/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LO/K;

    .line 7
    .line 8
    iget v1, v0, LO/K;->e:I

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
    iput v1, v0, LO/K;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/K;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LO/K;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/K;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, LO/K;->c:Lkotlin/jvm/internal/B;

    .line 38
    .line 39
    iget-object p1, v0, LO/K;->b:Lkotlin/jvm/internal/F;

    .line 40
    .line 41
    iget-object p2, v0, LO/K;->a:Li1/x;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Li1/q; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-static {p3, p1, p2}, LO/S;->h(Li1/o;J)Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-eqz p3, :cond_3

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_3
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    iget-object p3, p3, Li1/o;->a:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v2, p3

    .line 77
    check-cast v2, Ljava/util/Collection;

    .line 78
    .line 79
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const/4 v5, 0x0

    .line 84
    :goto_1
    if-ge v5, v2, :cond_5

    .line 85
    .line 86
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    move-object v7, v6

    .line 91
    check-cast v7, Li1/x;

    .line 92
    .line 93
    iget-wide v7, v7, Li1/x;->a:J

    .line 94
    .line 95
    invoke-static {v7, v8, p1, p2}, Li1/w;->a(JJ)Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_4

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_5
    move-object v6, v4

    .line 106
    :goto_2
    move-object p2, v6

    .line 107
    check-cast p2, Li1/x;

    .line 108
    .line 109
    if-nez p2, :cond_6

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_6
    new-instance p1, Lkotlin/jvm/internal/F;

    .line 113
    .line 114
    invoke-direct {p1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 115
    .line 116
    .line 117
    new-instance p3, Lkotlin/jvm/internal/F;

    .line 118
    .line 119
    invoke-direct {p3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 120
    .line 121
    .line 122
    iput-object p2, p3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 123
    .line 124
    invoke-interface {p0}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-interface {v2}, Lp1/p1;->b()J

    .line 129
    .line 130
    .line 131
    move-result-wide v5

    .line 132
    :try_start_1
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 133
    .line 134
    invoke-direct {v2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 135
    .line 136
    .line 137
    new-instance v7, LO/L;

    .line 138
    .line 139
    invoke-direct {v7, v2, p3, p1, v4}, LO/L;-><init>(Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 140
    .line 141
    .line 142
    iput-object p2, v0, LO/K;->a:Li1/x;

    .line 143
    .line 144
    iput-object p1, v0, LO/K;->b:Lkotlin/jvm/internal/F;

    .line 145
    .line 146
    iput-object v2, v0, LO/K;->c:Lkotlin/jvm/internal/B;

    .line 147
    .line 148
    iput v3, v0, LO/K;->e:I

    .line 149
    .line 150
    invoke-interface {p0, v5, v6, v7, v0}, Li1/c;->c1(JLoi/p;Lgi/a;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    if-ne p0, v1, :cond_7

    .line 155
    .line 156
    return-object v1

    .line 157
    :cond_7
    move-object p0, v2

    .line 158
    :goto_3
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 159
    .line 160
    if-eqz p0, :cond_9

    .line 161
    .line 162
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast p0, Li1/x;
    :try_end_1
    .catch Li1/q; {:try_start_1 .. :try_end_1} :catch_0

    .line 165
    .line 166
    if-nez p0, :cond_8

    .line 167
    .line 168
    return-object p2

    .line 169
    :cond_8
    return-object p0

    .line 170
    :cond_9
    :goto_4
    return-object v4

    .line 171
    :catch_0
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast p0, Li1/x;

    .line 174
    .line 175
    if-nez p0, :cond_a

    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_a
    move-object p2, p0

    .line 179
    :goto_5
    return-object p2
.end method

.method public static final d(Li1/c;JLl0/W0;Lgi/a;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-wide/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    instance-of v3, v2, LO/M;

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    move-object v3, v2

    .line 10
    check-cast v3, LO/M;

    .line 11
    .line 12
    iget v4, v3, LO/M;->h:I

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
    iput v4, v3, LO/M;->h:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, LO/M;

    .line 25
    .line 26
    invoke-direct {v3, v2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v2, v3, LO/M;->g:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v5, v3, LO/M;->h:I

    .line 34
    .line 35
    const-wide/16 v6, 0x0

    .line 36
    .line 37
    const/4 v8, 0x1

    .line 38
    const/4 v9, 0x2

    .line 39
    const/4 v10, 0x0

    .line 40
    if-eqz v5, :cond_3

    .line 41
    .line 42
    if-eq v5, v8, :cond_2

    .line 43
    .line 44
    if-ne v5, v9, :cond_1

    .line 45
    .line 46
    iget v0, v3, LO/M;->f:F

    .line 47
    .line 48
    iget-object v1, v3, LO/M;->e:Li1/x;

    .line 49
    .line 50
    iget-object v5, v3, LO/M;->d:LO/x1;

    .line 51
    .line 52
    iget-object v11, v3, LO/M;->c:Lkotlin/jvm/internal/E;

    .line 53
    .line 54
    iget-object v12, v3, LO/M;->b:Li1/c;

    .line 55
    .line 56
    iget-object v13, v3, LO/M;->a:Loi/p;

    .line 57
    .line 58
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object v2, v5

    .line 62
    move-object v5, v3

    .line 63
    move-object v3, v2

    .line 64
    move v2, v0

    .line 65
    move v8, v9

    .line 66
    move-object/from16 v19, v10

    .line 67
    .line 68
    move-object v0, v12

    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    iget v0, v3, LO/M;->f:F

    .line 80
    .line 81
    iget-object v1, v3, LO/M;->d:LO/x1;

    .line 82
    .line 83
    iget-object v5, v3, LO/M;->c:Lkotlin/jvm/internal/E;

    .line 84
    .line 85
    iget-object v11, v3, LO/M;->b:Li1/c;

    .line 86
    .line 87
    iget-object v12, v3, LO/M;->a:Loi/p;

    .line 88
    .line 89
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    move/from16 v18, v0

    .line 93
    .line 94
    move-object v13, v1

    .line 95
    move-object v0, v11

    .line 96
    move-object v1, v12

    .line 97
    move-object v11, v5

    .line 98
    move-object v5, v3

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-interface/range {p0 .. p0}, Li1/c;->R0()Li1/o;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-static {v2, v0, v1}, LO/S;->h(Li1/o;J)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_4

    .line 112
    .line 113
    move-object/from16 v19, v10

    .line 114
    .line 115
    goto/16 :goto_a

    .line 116
    .line 117
    :cond_4
    invoke-interface/range {p0 .. p0}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v2}, Lp1/p1;->g()F

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    new-instance v5, Lkotlin/jvm/internal/E;

    .line 126
    .line 127
    invoke-direct {v5}, Lkotlin/jvm/internal/E;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-wide v0, v5, Lkotlin/jvm/internal/E;->a:J

    .line 131
    .line 132
    new-instance v0, LO/x1;

    .line 133
    .line 134
    invoke-direct {v0, v6, v7, v10}, LO/x1;-><init>(JLO/D0;)V

    .line 135
    .line 136
    .line 137
    move-object/from16 v1, p3

    .line 138
    .line 139
    move-object v11, v5

    .line 140
    move-object v5, v3

    .line 141
    move-object v3, v0

    .line 142
    move-object/from16 v0, p0

    .line 143
    .line 144
    :goto_1
    iput-object v1, v5, LO/M;->a:Loi/p;

    .line 145
    .line 146
    iput-object v0, v5, LO/M;->b:Li1/c;

    .line 147
    .line 148
    iput-object v11, v5, LO/M;->c:Lkotlin/jvm/internal/E;

    .line 149
    .line 150
    iput-object v3, v5, LO/M;->d:LO/x1;

    .line 151
    .line 152
    iput-object v10, v5, LO/M;->e:Li1/x;

    .line 153
    .line 154
    iput v2, v5, LO/M;->f:F

    .line 155
    .line 156
    iput v8, v5, LO/M;->h:I

    .line 157
    .line 158
    sget-object v12, Li1/p;->Main:Li1/p;

    .line 159
    .line 160
    invoke-interface {v0, v12, v5}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v12

    .line 164
    if-ne v12, v4, :cond_5

    .line 165
    .line 166
    goto/16 :goto_8

    .line 167
    .line 168
    :cond_5
    move/from16 v18, v2

    .line 169
    .line 170
    move-object v13, v3

    .line 171
    move-object v2, v12

    .line 172
    :goto_2
    check-cast v2, Li1/o;

    .line 173
    .line 174
    iget-object v3, v2, Li1/o;->a:Ljava/lang/Object;

    .line 175
    .line 176
    move-object v12, v3

    .line 177
    check-cast v12, Ljava/util/Collection;

    .line 178
    .line 179
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    const/4 v15, 0x0

    .line 184
    :goto_3
    if-ge v15, v12, :cond_7

    .line 185
    .line 186
    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v16

    .line 190
    move-object/from16 v8, v16

    .line 191
    .line 192
    check-cast v8, Li1/x;

    .line 193
    .line 194
    move/from16 v17, v15

    .line 195
    .line 196
    iget-wide v14, v8, Li1/x;->a:J

    .line 197
    .line 198
    move-object/from16 v19, v10

    .line 199
    .line 200
    iget-wide v9, v11, Lkotlin/jvm/internal/E;->a:J

    .line 201
    .line 202
    invoke-static {v14, v15, v9, v10}, Li1/w;->a(JJ)Z

    .line 203
    .line 204
    .line 205
    move-result v9

    .line 206
    if-eqz v9, :cond_6

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_6
    add-int/lit8 v15, v17, 0x1

    .line 210
    .line 211
    move-object/from16 v10, v19

    .line 212
    .line 213
    const/4 v8, 0x1

    .line 214
    const/4 v9, 0x2

    .line 215
    goto :goto_3

    .line 216
    :cond_7
    move-object/from16 v19, v10

    .line 217
    .line 218
    move-object/from16 v16, v19

    .line 219
    .line 220
    :goto_4
    move-object/from16 v3, v16

    .line 221
    .line 222
    check-cast v3, Li1/x;

    .line 223
    .line 224
    if-nez v3, :cond_8

    .line 225
    .line 226
    goto/16 :goto_a

    .line 227
    .line 228
    :cond_8
    invoke-virtual {v3}, Li1/x;->b()Z

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    if-eqz v9, :cond_9

    .line 233
    .line 234
    goto/16 :goto_a

    .line 235
    .line 236
    :cond_9
    invoke-static {v3}, LOc/c;->g(Li1/x;)Z

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    if-eqz v9, :cond_d

    .line 241
    .line 242
    iget-object v2, v2, Li1/o;->a:Ljava/lang/Object;

    .line 243
    .line 244
    move-object v3, v2

    .line 245
    check-cast v3, Ljava/util/Collection;

    .line 246
    .line 247
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    const/4 v14, 0x0

    .line 252
    :goto_5
    if-ge v14, v3, :cond_b

    .line 253
    .line 254
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v9

    .line 258
    move-object v10, v9

    .line 259
    check-cast v10, Li1/x;

    .line 260
    .line 261
    iget-boolean v10, v10, Li1/x;->d:Z

    .line 262
    .line 263
    if-eqz v10, :cond_a

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_a
    add-int/lit8 v14, v14, 0x1

    .line 267
    .line 268
    goto :goto_5

    .line 269
    :cond_b
    move-object/from16 v9, v19

    .line 270
    .line 271
    :goto_6
    check-cast v9, Li1/x;

    .line 272
    .line 273
    if-nez v9, :cond_c

    .line 274
    .line 275
    goto :goto_a

    .line 276
    :cond_c
    iget-wide v2, v9, Li1/x;->a:J

    .line 277
    .line 278
    iput-wide v2, v11, Lkotlin/jvm/internal/E;->a:J

    .line 279
    .line 280
    move/from16 v2, v18

    .line 281
    .line 282
    goto :goto_7

    .line 283
    :cond_d
    iget-wide v14, v3, Li1/x;->c:J

    .line 284
    .line 285
    iget-wide v9, v3, Li1/x;->g:J

    .line 286
    .line 287
    move-wide/from16 v16, v9

    .line 288
    .line 289
    invoke-virtual/range {v13 .. v18}, LO/x1;->a(JJF)J

    .line 290
    .line 291
    .line 292
    move-result-wide v9

    .line 293
    move/from16 v2, v18

    .line 294
    .line 295
    const-wide v14, 0x7fffffff7fffffffL

    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    and-long/2addr v14, v9

    .line 301
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    cmp-long v12, v14, v16

    .line 307
    .line 308
    if-eqz v12, :cond_f

    .line 309
    .line 310
    new-instance v12, LU0/c;

    .line 311
    .line 312
    invoke-direct {v12, v9, v10}, LU0/c;-><init>(J)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v1, v3, v12}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3}, Li1/x;->b()Z

    .line 319
    .line 320
    .line 321
    move-result v9

    .line 322
    if-eqz v9, :cond_e

    .line 323
    .line 324
    return-object v3

    .line 325
    :cond_e
    iput-wide v6, v13, LO/x1;->b:J

    .line 326
    .line 327
    :goto_7
    move-object v3, v13

    .line 328
    move-object/from16 v10, v19

    .line 329
    .line 330
    const/4 v8, 0x1

    .line 331
    const/4 v9, 0x2

    .line 332
    goto/16 :goto_1

    .line 333
    .line 334
    :cond_f
    sget-object v9, Li1/p;->Final:Li1/p;

    .line 335
    .line 336
    iput-object v1, v5, LO/M;->a:Loi/p;

    .line 337
    .line 338
    iput-object v0, v5, LO/M;->b:Li1/c;

    .line 339
    .line 340
    iput-object v11, v5, LO/M;->c:Lkotlin/jvm/internal/E;

    .line 341
    .line 342
    iput-object v13, v5, LO/M;->d:LO/x1;

    .line 343
    .line 344
    iput-object v3, v5, LO/M;->e:Li1/x;

    .line 345
    .line 346
    iput v2, v5, LO/M;->f:F

    .line 347
    .line 348
    const/4 v8, 0x2

    .line 349
    iput v8, v5, LO/M;->h:I

    .line 350
    .line 351
    invoke-interface {v0, v9, v5}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    if-ne v9, v4, :cond_10

    .line 356
    .line 357
    :goto_8
    return-object v4

    .line 358
    :cond_10
    move-object/from16 v20, v13

    .line 359
    .line 360
    move-object v13, v1

    .line 361
    move-object v1, v3

    .line 362
    move-object/from16 v3, v20

    .line 363
    .line 364
    :goto_9
    invoke-virtual {v1}, Li1/x;->b()Z

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    if-eqz v1, :cond_11

    .line 369
    .line 370
    :goto_a
    return-object v19

    .line 371
    :cond_11
    move v9, v8

    .line 372
    move-object v1, v13

    .line 373
    move-object/from16 v10, v19

    .line 374
    .line 375
    const/4 v8, 0x1

    .line 376
    goto/16 :goto_1
.end method

.method public static final e(Li1/E;Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/E;",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Li1/x;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v4, LO/G;

    .line 2
    .line 3
    invoke-direct {v4, p1}, LO/G;-><init>(Loi/l;)V

    .line 4
    .line 5
    .line 6
    new-instance v7, LK/P;

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-direct {v7, p2, p1}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, LO/H;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-direct {v1, p1}, LO/H;-><init>(I)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 19
    .line 20
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v0, LO/N;

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    move-object v6, p3

    .line 28
    move-object v5, p4

    .line 29
    invoke-direct/range {v0 .. v8}, LO/N;-><init>(Loi/a;Lkotlin/jvm/internal/E;LO/D0;Loi/q;Loi/p;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p0, v0, p5}, LO/i0;->b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    if-ne p0, p1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    :goto_0
    if-ne p0, p1, :cond_1

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method

.method public static final f(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p4, LO/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LO/P;

    .line 7
    .line 8
    iget v1, v0, LO/P;->d:I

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
    iput v1, v0, LO/P;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/P;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LO/P;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/P;->d:I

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
    iget-object p0, v0, LO/P;->b:Loi/l;

    .line 37
    .line 38
    iget-object p1, v0, LO/P;->a:Li1/c;

    .line 39
    .line 40
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object p3, p0

    .line 44
    move-object p0, p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    iput-object p0, v0, LO/P;->a:Li1/c;

    .line 58
    .line 59
    iput-object p3, v0, LO/P;->b:Loi/l;

    .line 60
    .line 61
    iput v3, v0, LO/P;->d:I

    .line 62
    .line 63
    invoke-static {p0, p1, p2, v0}, LO/S;->a(Li1/c;JLgi/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p4

    .line 67
    if-ne p4, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    :goto_2
    check-cast p4, Li1/x;

    .line 71
    .line 72
    if-nez p4, :cond_4

    .line 73
    .line 74
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_4
    invoke-static {p4}, LOc/c;->g(Li1/x;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_5

    .line 82
    .line 83
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_5
    invoke-interface {p3, p4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    iget-wide p1, p4, Li1/x;->a:J

    .line 90
    .line 91
    goto :goto_1
.end method

.method public static final g(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    instance-of v1, v0, LO/Q;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LO/Q;

    .line 9
    .line 10
    iget v2, v1, LO/Q;->g:I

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
    iput v2, v1, LO/Q;->g:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LO/Q;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, LO/Q;->f:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, LO/Q;->g:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object v3, v1, LO/Q;->e:Lkotlin/jvm/internal/E;

    .line 39
    .line 40
    iget-object v7, v1, LO/Q;->d:Li1/c;

    .line 41
    .line 42
    iget-object v8, v1, LO/Q;->c:LO/D0;

    .line 43
    .line 44
    iget-object v9, v1, LO/Q;->b:Li1/c;

    .line 45
    .line 46
    iget-object v10, v1, LO/Q;->a:Loi/l;

    .line 47
    .line 48
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object/from16 v16, v10

    .line 52
    .line 53
    move-object v10, v1

    .line 54
    move-object/from16 v1, v16

    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 69
    .line 70
    invoke-interface/range {p0 .. p0}, Li1/c;->R0()Li1/o;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    move-wide/from16 v7, p1

    .line 75
    .line 76
    invoke-static {v3, v7, v8}, LO/S;->h(Li1/o;J)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    :goto_1
    const/4 v6, 0x0

    .line 83
    goto/16 :goto_d

    .line 84
    .line 85
    :cond_3
    move-object v3, v0

    .line 86
    move-object v9, v1

    .line 87
    move-object/from16 v1, p3

    .line 88
    .line 89
    :goto_2
    move-object/from16 v0, p0

    .line 90
    .line 91
    new-instance v10, Lkotlin/jvm/internal/E;

    .line 92
    .line 93
    invoke-direct {v10}, Lkotlin/jvm/internal/E;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-wide v7, v10, Lkotlin/jvm/internal/E;->a:J

    .line 97
    .line 98
    move-object v7, v0

    .line 99
    move-object v8, v3

    .line 100
    move-object v3, v10

    .line 101
    :goto_3
    iput-object v1, v9, LO/Q;->a:Loi/l;

    .line 102
    .line 103
    iput-object v0, v9, LO/Q;->b:Li1/c;

    .line 104
    .line 105
    iput-object v8, v9, LO/Q;->c:LO/D0;

    .line 106
    .line 107
    iput-object v7, v9, LO/Q;->d:Li1/c;

    .line 108
    .line 109
    iput-object v3, v9, LO/Q;->e:Lkotlin/jvm/internal/E;

    .line 110
    .line 111
    iput v4, v9, LO/Q;->g:I

    .line 112
    .line 113
    sget-object v10, Li1/p;->Main:Li1/p;

    .line 114
    .line 115
    invoke-interface {v7, v10, v9}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    if-ne v10, v2, :cond_4

    .line 120
    .line 121
    return-object v2

    .line 122
    :cond_4
    move-object/from16 v16, v9

    .line 123
    .line 124
    move-object v9, v0

    .line 125
    move-object v0, v10

    .line 126
    move-object/from16 v10, v16

    .line 127
    .line 128
    :goto_4
    check-cast v0, Li1/o;

    .line 129
    .line 130
    iget-object v11, v0, Li1/o;->a:Ljava/lang/Object;

    .line 131
    .line 132
    move-object v12, v11

    .line 133
    check-cast v12, Ljava/util/Collection;

    .line 134
    .line 135
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 136
    .line 137
    .line 138
    move-result v12

    .line 139
    const/4 v13, 0x0

    .line 140
    :goto_5
    if-ge v13, v12, :cond_6

    .line 141
    .line 142
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v14

    .line 146
    move-object v15, v14

    .line 147
    check-cast v15, Li1/x;

    .line 148
    .line 149
    iget-wide v5, v15, Li1/x;->a:J

    .line 150
    .line 151
    move-object/from16 p0, v9

    .line 152
    .line 153
    move-object/from16 p1, v10

    .line 154
    .line 155
    iget-wide v9, v3, Lkotlin/jvm/internal/E;->a:J

    .line 156
    .line 157
    invoke-static {v5, v6, v9, v10}, Li1/w;->a(JJ)Z

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-eqz v5, :cond_5

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_5
    add-int/lit8 v13, v13, 0x1

    .line 165
    .line 166
    move-object/from16 v9, p0

    .line 167
    .line 168
    move-object/from16 v10, p1

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_6
    move-object/from16 p0, v9

    .line 172
    .line 173
    move-object/from16 p1, v10

    .line 174
    .line 175
    const/4 v14, 0x0

    .line 176
    :goto_6
    check-cast v14, Li1/x;

    .line 177
    .line 178
    if-nez v14, :cond_7

    .line 179
    .line 180
    const/4 v14, 0x0

    .line 181
    goto :goto_c

    .line 182
    :cond_7
    invoke-static {v14}, LOc/c;->g(Li1/x;)Z

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    if-eqz v5, :cond_b

    .line 187
    .line 188
    iget-object v0, v0, Li1/o;->a:Ljava/lang/Object;

    .line 189
    .line 190
    move-object v5, v0

    .line 191
    check-cast v5, Ljava/util/Collection;

    .line 192
    .line 193
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    const/4 v6, 0x0

    .line 198
    :goto_7
    if-ge v6, v5, :cond_9

    .line 199
    .line 200
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    move-object v10, v9

    .line 205
    check-cast v10, Li1/x;

    .line 206
    .line 207
    iget-boolean v10, v10, Li1/x;->d:Z

    .line 208
    .line 209
    if-eqz v10, :cond_8

    .line 210
    .line 211
    goto :goto_8

    .line 212
    :cond_8
    add-int/lit8 v6, v6, 0x1

    .line 213
    .line 214
    goto :goto_7

    .line 215
    :cond_9
    const/4 v9, 0x0

    .line 216
    :goto_8
    check-cast v9, Li1/x;

    .line 217
    .line 218
    if-nez v9, :cond_a

    .line 219
    .line 220
    goto :goto_c

    .line 221
    :cond_a
    iget-wide v5, v9, Li1/x;->a:J

    .line 222
    .line 223
    iput-wide v5, v3, Lkotlin/jvm/internal/E;->a:J

    .line 224
    .line 225
    goto :goto_b

    .line 226
    :cond_b
    invoke-static {v14, v4}, LOc/c;->m(Li1/x;Z)J

    .line 227
    .line 228
    .line 229
    move-result-wide v5

    .line 230
    if-nez v8, :cond_c

    .line 231
    .line 232
    invoke-static {v5, v6}, LU0/c;->c(J)F

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    goto :goto_a

    .line 237
    :cond_c
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 238
    .line 239
    if-ne v8, v0, :cond_d

    .line 240
    .line 241
    const-wide v9, 0xffffffffL

    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    and-long/2addr v5, v9

    .line 247
    :goto_9
    long-to-int v0, v5

    .line 248
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    goto :goto_a

    .line 253
    :cond_d
    const/16 v0, 0x20

    .line 254
    .line 255
    shr-long/2addr v5, v0

    .line 256
    goto :goto_9

    .line 257
    :goto_a
    const/4 v5, 0x0

    .line 258
    cmpg-float v0, v0, v5

    .line 259
    .line 260
    if-nez v0, :cond_e

    .line 261
    .line 262
    :goto_b
    move-object/from16 v0, p0

    .line 263
    .line 264
    move-object/from16 v9, p1

    .line 265
    .line 266
    goto/16 :goto_3

    .line 267
    .line 268
    :cond_e
    :goto_c
    if-nez v14, :cond_f

    .line 269
    .line 270
    goto/16 :goto_1

    .line 271
    .line 272
    :cond_f
    invoke-virtual {v14}, Li1/x;->b()Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_10

    .line 277
    .line 278
    goto/16 :goto_1

    .line 279
    .line 280
    :cond_10
    invoke-static {v14}, LOc/c;->g(Li1/x;)Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_12

    .line 285
    .line 286
    move-object v6, v14

    .line 287
    :goto_d
    if-eqz v6, :cond_11

    .line 288
    .line 289
    goto :goto_e

    .line 290
    :cond_11
    const/4 v4, 0x0

    .line 291
    :goto_e
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    return-object v0

    .line 296
    :cond_12
    invoke-interface {v1, v14}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    iget-wide v5, v14, Li1/x;->a:J

    .line 300
    .line 301
    move-object/from16 v9, p1

    .line 302
    .line 303
    move-object v3, v8

    .line 304
    move-wide v7, v5

    .line 305
    goto/16 :goto_2
.end method

.method public static final h(Li1/o;J)Z
    .locals 6

    .line 1
    iget-object p0, p0, Li1/o;->a:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, Ljava/util/Collection;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    move-object v4, v3

    .line 19
    check-cast v4, Li1/x;

    .line 20
    .line 21
    iget-wide v4, v4, Li1/x;->a:J

    .line 22
    .line 23
    invoke-static {v4, v5, p1, p2}, Li1/w;->a(JJ)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v3, 0x0

    .line 34
    :goto_1
    check-cast v3, Li1/x;

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    iget-boolean p1, v3, Li1/x;->d:Z

    .line 40
    .line 41
    if-ne p1, p0, :cond_2

    .line 42
    .line 43
    move v1, p0

    .line 44
    :cond_2
    xor-int/2addr p0, v1

    .line 45
    return p0
.end method

.method public static final i(Lp1/p1;I)F
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    invoke-interface {p0}, Lp1/p1;->g()F

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    sget p1, LO/S;->a:F

    .line 9
    .line 10
    mul-float/2addr p0, p1

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-interface {p0}, Lp1/p1;->g()F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method
