.class public final Li1/f;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lm1/A;

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public final f:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "LO0/i$c;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Li1/n;

.field public final h:LF/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/E<",
            "LF/H<",
            "Li1/m;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lm1/A;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/f;->a:Lm1/A;

    .line 5
    .line 6
    new-instance p1, LF/H;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Li1/f;->f:LF/H;

    .line 13
    .line 14
    new-instance p1, Li1/n;

    .line 15
    .line 16
    invoke-direct {p1}, Li1/n;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Li1/f;->g:Li1/n;

    .line 20
    .line 21
    new-instance p1, LF/E;

    .line 22
    .line 23
    const/16 v0, 0xa

    .line 24
    .line 25
    invoke-direct {p1, v0}, LF/E;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Li1/f;->h:LF/E;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(JLjava/util/List;Z)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "LO0/i$c;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    iget-object v4, v0, Li1/f;->g:Li1/n;

    .line 8
    .line 9
    move-object v5, v3

    .line 10
    check-cast v5, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    const/4 v6, 0x1

    .line 17
    move-object v10, v4

    .line 18
    move v9, v6

    .line 19
    const/4 v8, 0x0

    .line 20
    :goto_0
    iget-object v11, v0, Li1/f;->h:LF/E;

    .line 21
    .line 22
    if-ge v8, v5, :cond_9

    .line 23
    .line 24
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v12

    .line 28
    check-cast v12, LO0/i$c;

    .line 29
    .line 30
    iget-boolean v13, v12, LO0/i$c;->H:Z

    .line 31
    .line 32
    if-eqz v13, :cond_8

    .line 33
    .line 34
    new-instance v13, Li1/f$a;

    .line 35
    .line 36
    invoke-direct {v13, v0, v12}, Li1/f$a;-><init>(Li1/f;LO0/i$c;)V

    .line 37
    .line 38
    .line 39
    iput-object v13, v12, LO0/i$c;->y:Li1/f$a;

    .line 40
    .line 41
    if-eqz v9, :cond_5

    .line 42
    .line 43
    iget-object v14, v10, Li1/n;->a:LB0/c;

    .line 44
    .line 45
    iget-object v15, v14, LB0/c;->a:[Ljava/lang/Object;

    .line 46
    .line 47
    iget v14, v14, LB0/c;->c:I

    .line 48
    .line 49
    const/4 v7, 0x0

    .line 50
    :goto_1
    if-ge v7, v14, :cond_1

    .line 51
    .line 52
    aget-object v16, v15, v7

    .line 53
    .line 54
    move-object/from16 v13, v16

    .line 55
    .line 56
    check-cast v13, Li1/m;

    .line 57
    .line 58
    iget-object v13, v13, Li1/m;->c:LO0/i$c;

    .line 59
    .line 60
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v13

    .line 64
    if-eqz v13, :cond_0

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    const/16 v16, 0x0

    .line 71
    .line 72
    :goto_2
    move-object/from16 v7, v16

    .line 73
    .line 74
    check-cast v7, Li1/m;

    .line 75
    .line 76
    if-eqz v7, :cond_4

    .line 77
    .line 78
    iput-boolean v6, v7, Li1/m;->i:Z

    .line 79
    .line 80
    iget-object v10, v7, Li1/m;->d:Lj1/c;

    .line 81
    .line 82
    invoke-virtual {v10, v1, v2}, Lj1/c;->a(J)V

    .line 83
    .line 84
    .line 85
    if-eqz p4, :cond_3

    .line 86
    .line 87
    invoke-virtual {v11, v1, v2}, LF/q;->b(J)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    if-nez v10, :cond_2

    .line 92
    .line 93
    new-instance v10, LF/H;

    .line 94
    .line 95
    const/4 v12, 0x0

    .line 96
    invoke-direct {v10, v12}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v11, v1, v2, v10}, LF/E;->g(JLjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    check-cast v10, LF/H;

    .line 103
    .line 104
    invoke-virtual {v10, v7}, LF/H;->g(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    :goto_3
    move-object v10, v7

    .line 108
    goto :goto_4

    .line 109
    :cond_4
    const/4 v9, 0x0

    .line 110
    :cond_5
    new-instance v7, Li1/m;

    .line 111
    .line 112
    invoke-direct {v7, v12}, Li1/m;-><init>(LO0/i$c;)V

    .line 113
    .line 114
    .line 115
    iget-object v12, v7, Li1/m;->d:Lj1/c;

    .line 116
    .line 117
    invoke-virtual {v12, v1, v2}, Lj1/c;->a(J)V

    .line 118
    .line 119
    .line 120
    if-eqz p4, :cond_7

    .line 121
    .line 122
    invoke-virtual {v11, v1, v2}, LF/q;->b(J)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v12

    .line 126
    if-nez v12, :cond_6

    .line 127
    .line 128
    new-instance v12, LF/H;

    .line 129
    .line 130
    const/4 v13, 0x0

    .line 131
    invoke-direct {v12, v13}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v11, v1, v2, v12}, LF/E;->g(JLjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_6
    check-cast v12, LF/H;

    .line 138
    .line 139
    invoke-virtual {v12, v7}, LF/H;->g(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_7
    iget-object v10, v10, Li1/n;->a:LB0/c;

    .line 143
    .line 144
    invoke-virtual {v10, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_8
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_9
    if-eqz p4, :cond_e

    .line 153
    .line 154
    iget-object v0, v11, LF/q;->b:[J

    .line 155
    .line 156
    iget-object v1, v11, LF/q;->c:[Ljava/lang/Object;

    .line 157
    .line 158
    iget-object v2, v11, LF/q;->a:[J

    .line 159
    .line 160
    array-length v3, v2

    .line 161
    add-int/lit8 v3, v3, -0x2

    .line 162
    .line 163
    if-ltz v3, :cond_e

    .line 164
    .line 165
    const/4 v5, 0x0

    .line 166
    :goto_5
    aget-wide v6, v2, v5

    .line 167
    .line 168
    not-long v8, v6

    .line 169
    const/4 v10, 0x7

    .line 170
    shl-long/2addr v8, v10

    .line 171
    and-long/2addr v8, v6

    .line 172
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    and-long/2addr v8, v12

    .line 178
    cmp-long v8, v8, v12

    .line 179
    .line 180
    if-eqz v8, :cond_d

    .line 181
    .line 182
    sub-int v8, v5, v3

    .line 183
    .line 184
    not-int v8, v8

    .line 185
    ushr-int/lit8 v8, v8, 0x1f

    .line 186
    .line 187
    const/16 v9, 0x8

    .line 188
    .line 189
    rsub-int/lit8 v8, v8, 0x8

    .line 190
    .line 191
    const/4 v10, 0x0

    .line 192
    :goto_6
    if-ge v10, v8, :cond_c

    .line 193
    .line 194
    const-wide/16 v12, 0xff

    .line 195
    .line 196
    and-long/2addr v12, v6

    .line 197
    const-wide/16 v14, 0x80

    .line 198
    .line 199
    cmp-long v12, v12, v14

    .line 200
    .line 201
    if-gez v12, :cond_a

    .line 202
    .line 203
    shl-int/lit8 v12, v5, 0x3

    .line 204
    .line 205
    add-int/2addr v12, v10

    .line 206
    aget-wide v13, v0, v12

    .line 207
    .line 208
    aget-object v12, v1, v12

    .line 209
    .line 210
    check-cast v12, LF/H;

    .line 211
    .line 212
    iget-object v15, v4, Li1/n;->a:LB0/c;

    .line 213
    .line 214
    move/from16 p0, v9

    .line 215
    .line 216
    iget-object v9, v15, LB0/c;->a:[Ljava/lang/Object;

    .line 217
    .line 218
    iget v15, v15, LB0/c;->c:I

    .line 219
    .line 220
    move-object/from16 v16, v0

    .line 221
    .line 222
    const/4 v0, 0x0

    .line 223
    :goto_7
    if-ge v0, v15, :cond_b

    .line 224
    .line 225
    aget-object v17, v9, v0

    .line 226
    .line 227
    move/from16 p1, v0

    .line 228
    .line 229
    move-object/from16 v0, v17

    .line 230
    .line 231
    check-cast v0, Li1/m;

    .line 232
    .line 233
    invoke-virtual {v0, v13, v14, v12}, Li1/m;->f(JLF/H;)V

    .line 234
    .line 235
    .line 236
    add-int/lit8 v0, p1, 0x1

    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_a
    move-object/from16 v16, v0

    .line 240
    .line 241
    move/from16 p0, v9

    .line 242
    .line 243
    :cond_b
    shr-long v6, v6, p0

    .line 244
    .line 245
    add-int/lit8 v10, v10, 0x1

    .line 246
    .line 247
    move/from16 v9, p0

    .line 248
    .line 249
    move-object/from16 v0, v16

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_c
    move-object/from16 v16, v0

    .line 253
    .line 254
    move v0, v9

    .line 255
    if-ne v8, v0, :cond_e

    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_d
    move-object/from16 v16, v0

    .line 259
    .line 260
    :goto_8
    if-eq v5, v3, :cond_e

    .line 261
    .line 262
    add-int/lit8 v5, v5, 0x1

    .line 263
    .line 264
    move-object/from16 v0, v16

    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_e
    invoke-virtual {v11}, LF/E;->c()V

    .line 268
    .line 269
    .line 270
    return-void
.end method

.method public final b(Li1/j;Z)Z
    .locals 9

    .line 1
    iget-object v0, p0, Li1/f;->g:Li1/n;

    .line 2
    .line 3
    iget-object v1, p1, Li1/j;->a:LF/u;

    .line 4
    .line 5
    iget-object v2, p0, Li1/f;->a:Lm1/A;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2, p1, p2}, Li1/n;->a(LF/u;Lm1/A;Li1/j;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p0, Li1/f;->b:Z

    .line 17
    .line 18
    iget-object v3, v0, Li1/n;->a:LB0/c;

    .line 19
    .line 20
    iget-object v4, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 21
    .line 22
    iget v5, v3, LB0/c;->c:I

    .line 23
    .line 24
    move v6, v2

    .line 25
    move v7, v6

    .line 26
    :goto_0
    if-ge v6, v5, :cond_3

    .line 27
    .line 28
    aget-object v8, v4, v6

    .line 29
    .line 30
    check-cast v8, Li1/m;

    .line 31
    .line 32
    invoke-virtual {v8, p1, p2}, Li1/m;->e(Li1/j;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    if-nez v8, :cond_2

    .line 37
    .line 38
    if-eqz v7, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v7, v2

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    move v7, v1

    .line 44
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget-object p2, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 48
    .line 49
    iget v3, v3, LB0/c;->c:I

    .line 50
    .line 51
    move v4, v2

    .line 52
    move v5, v4

    .line 53
    :goto_3
    if-ge v4, v3, :cond_6

    .line 54
    .line 55
    aget-object v6, p2, v4

    .line 56
    .line 57
    check-cast v6, Li1/m;

    .line 58
    .line 59
    invoke-virtual {v6, p1}, Li1/m;->d(Li1/j;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-nez v6, :cond_5

    .line 64
    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    move v5, v2

    .line 69
    goto :goto_5

    .line 70
    :cond_5
    :goto_4
    move v5, v1

    .line 71
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_6
    invoke-virtual {v0, p1}, Li1/n;->b(Li1/j;)V

    .line 75
    .line 76
    .line 77
    if-nez v5, :cond_8

    .line 78
    .line 79
    if-eqz v7, :cond_7

    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_7
    move v1, v2

    .line 83
    :cond_8
    :goto_6
    iput-boolean v2, p0, Li1/f;->b:Z

    .line 84
    .line 85
    iget-boolean p1, p0, Li1/f;->e:Z

    .line 86
    .line 87
    if-eqz p1, :cond_a

    .line 88
    .line 89
    iput-boolean v2, p0, Li1/f;->e:Z

    .line 90
    .line 91
    iget-object p1, p0, Li1/f;->f:LF/H;

    .line 92
    .line 93
    iget p2, p1, LF/P;->b:I

    .line 94
    .line 95
    move v3, v2

    .line 96
    :goto_7
    if-ge v3, p2, :cond_9

    .line 97
    .line 98
    invoke-virtual {p1, v3}, LF/P;->b(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, LO0/i$c;

    .line 103
    .line 104
    invoke-virtual {p0, v4}, Li1/f;->d(LO0/i$c;)V

    .line 105
    .line 106
    .line 107
    add-int/lit8 v3, v3, 0x1

    .line 108
    .line 109
    goto :goto_7

    .line 110
    :cond_9
    invoke-virtual {p1}, LF/H;->j()V

    .line 111
    .line 112
    .line 113
    :cond_a
    iget-boolean p1, p0, Li1/f;->c:Z

    .line 114
    .line 115
    if-eqz p1, :cond_b

    .line 116
    .line 117
    iput-boolean v2, p0, Li1/f;->c:Z

    .line 118
    .line 119
    invoke-virtual {p0}, Li1/f;->c()V

    .line 120
    .line 121
    .line 122
    :cond_b
    iget-boolean p1, p0, Li1/f;->d:Z

    .line 123
    .line 124
    if-eqz p1, :cond_c

    .line 125
    .line 126
    iput-boolean v2, p0, Li1/f;->d:Z

    .line 127
    .line 128
    iget-object p0, v0, Li1/n;->a:LB0/c;

    .line 129
    .line 130
    invoke-virtual {p0}, LB0/c;->o()V

    .line 131
    .line 132
    .line 133
    :cond_c
    return v1
.end method

.method public final c()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Li1/f;->b:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Li1/f;->c:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Li1/f;->g:Li1/n;

    .line 10
    .line 11
    iget-object v2, v0, Li1/n;->a:LB0/c;

    .line 12
    .line 13
    iget-object v3, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    iget v2, v2, LB0/c;->c:I

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 19
    .line 20
    aget-object v5, v3, v4

    .line 21
    .line 22
    check-cast v5, Li1/m;

    .line 23
    .line 24
    invoke-virtual {v5}, Li1/m;->c()V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-boolean v2, p0, Li1/f;->d:Z

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iput-boolean v1, p0, Li1/f;->d:Z

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    iget-object p0, v0, Li1/n;->a:LB0/c;

    .line 38
    .line 39
    invoke-virtual {p0}, LB0/c;->o()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final d(LO0/i$c;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Li1/f;->b:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Li1/f;->e:Z

    .line 7
    .line 8
    iget-object p0, p0, Li1/f;->f:LF/H;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LF/H;->g(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p0, Li1/f;->g:Li1/n;

    .line 15
    .line 16
    iget-object v0, p0, Li1/n;->b:LF/H;

    .line 17
    .line 18
    invoke-virtual {v0}, LF/H;->j()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, LF/H;->g(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {v0}, LF/P;->e()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    iget p0, v0, LF/P;->b:I

    .line 31
    .line 32
    sub-int/2addr p0, v1

    .line 33
    invoke-virtual {v0, p0}, LF/H;->l(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Li1/n;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    :goto_0
    iget-object v3, p0, Li1/n;->a:LB0/c;

    .line 41
    .line 42
    iget v4, v3, LB0/c;->c:I

    .line 43
    .line 44
    if-ge v2, v4, :cond_1

    .line 45
    .line 46
    iget-object v3, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 47
    .line 48
    aget-object v3, v3, v2

    .line 49
    .line 50
    check-cast v3, Li1/m;

    .line 51
    .line 52
    iget-object v4, v3, Li1/m;->c:LO0/i$c;

    .line 53
    .line 54
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    iget-object v4, p0, Li1/n;->a:LB0/c;

    .line 61
    .line 62
    invoke-virtual {v4, v3}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Li1/m;->c()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {v0, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    add-int/lit8 v2, v2, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    return-void
.end method
