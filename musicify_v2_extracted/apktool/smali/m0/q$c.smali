.class public final Lm0/q$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lb0/m1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm0/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:Lb9/i;

.field public b:I

.field public c:J

.field public d:J

.field public e:Lb0/F0;

.field public f:Z

.field public g:Lp0/E;

.field public final synthetic h:Lm0/q;


# direct methods
.method public constructor <init>(Lm0/q;Lb9/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/q$c;->h:Lm0/q;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/q$c;->a:Lb9/i;

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lm0/q$c;->b:I

    .line 10
    .line 11
    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide p1, p0, Lm0/q$c;->c:J

    .line 17
    .line 18
    const-wide/16 p1, 0x0

    .line 19
    .line 20
    iput-wide p1, p0, Lm0/q$c;->d:J

    .line 21
    .line 22
    sget-object p1, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 23
    .line 24
    iput-object p1, p0, Lm0/q$c;->e:Lb0/F0;

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lm0/q$c;->f:Z

    .line 28
    .line 29
    sget-object p1, Lp0/E$a;->a:LJ3/k;

    .line 30
    .line 31
    iput-object p1, p0, Lm0/q$c;->g:Lp0/E;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm0/q$c;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(JLp0/E;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v0, Lm0/q$c;->h:Lm0/q;

    .line 6
    .line 7
    iget-boolean v4, v3, Lm0/q;->j:Z

    .line 8
    .line 9
    if-nez v4, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v4, v0, Lm0/q$c;->e:Lb0/F0;

    .line 13
    .line 14
    invoke-virtual {v3, v4, v1, v2}, Lm0/q;->z(Lb0/F0;J)V

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-virtual {v3, v4}, Lm0/q;->v(Z)V

    .line 19
    .line 20
    .line 21
    sget-object v5, Lm0/q$a;->Touch:Lm0/q$a;

    .line 22
    .line 23
    iget-object v6, v3, Lm0/q;->r:Lz0/C0;

    .line 24
    .line 25
    invoke-virtual {v6, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iput-wide v1, v0, Lm0/q$c;->c:J

    .line 29
    .line 30
    const-wide/16 v5, 0x0

    .line 31
    .line 32
    iput-wide v5, v0, Lm0/q$c;->d:J

    .line 33
    .line 34
    const/4 v5, -0x1

    .line 35
    iput v5, v3, Lm0/q;->w:I

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    iput-boolean v5, v0, Lm0/q$c;->f:Z

    .line 39
    .line 40
    move-object/from16 v6, p3

    .line 41
    .line 42
    iput-object v6, v0, Lm0/q$c;->g:Lp0/E;

    .line 43
    .line 44
    iget-object v6, v3, Lm0/q;->b:Ll0/l1;

    .line 45
    .line 46
    invoke-virtual {v6}, Ll0/l1;->c()Lz1/Q;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    if-nez v7, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v6, v1, v2}, Ll0/l1;->f(J)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    iget-object v9, v3, Lm0/q;->a:Ll0/m1;

    .line 58
    .line 59
    if-nez v7, :cond_3

    .line 60
    .line 61
    invoke-virtual {v6, v1, v2, v5}, Ll0/l1;->d(JZ)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    iget-object v2, v3, Lm0/q;->k:Ld1/a;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    const/16 v6, 0x9

    .line 70
    .line 71
    invoke-interface {v2, v6}, Ld1/a;->a(I)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 78
    .line 79
    .line 80
    move-result-wide v1

    .line 81
    invoke-virtual {v9, v1, v2}, Ll0/m1;->j(J)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3, v5}, Lm0/q;->v(Z)V

    .line 85
    .line 86
    .line 87
    iput-boolean v4, v0, Lm0/q$c;->f:Z

    .line 88
    .line 89
    sget-object v0, Lm0/L;->Cursor:Lm0/L;

    .line 90
    .line 91
    invoke-virtual {v3, v0}, Lm0/q;->w(Lm0/L;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    invoke-virtual {v9}, Ll0/m1;->d()Lk0/b;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    iget-object v4, v4, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 100
    .line 101
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-nez v4, :cond_4

    .line 106
    .line 107
    :goto_0
    return-void

    .line 108
    :cond_4
    invoke-virtual {v6, v1, v2, v5}, Ll0/l1;->d(JZ)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    new-instance v2, Lk0/b;

    .line 113
    .line 114
    iget-object v4, v3, Lm0/q;->a:Ll0/m1;

    .line 115
    .line 116
    invoke-virtual {v4}, Ll0/m1;->d()Lk0/b;

    .line 117
    .line 118
    .line 119
    move-result-object v11

    .line 120
    sget-wide v12, Lz1/W;->b:J

    .line 121
    .line 122
    const/16 v16, 0x0

    .line 123
    .line 124
    const/16 v17, 0x0

    .line 125
    .line 126
    const/4 v14, 0x0

    .line 127
    const/4 v15, 0x0

    .line 128
    const/16 v18, 0x3c

    .line 129
    .line 130
    move-object v10, v2

    .line 131
    invoke-direct/range {v10 .. v18}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 132
    .line 133
    .line 134
    iget-object v6, v0, Lm0/q$c;->g:Lp0/E;

    .line 135
    .line 136
    const/4 v8, 0x0

    .line 137
    const/4 v7, 0x0

    .line 138
    const/4 v5, 0x0

    .line 139
    move v4, v1

    .line 140
    move-object/from16 v19, v3

    .line 141
    .line 142
    move v3, v1

    .line 143
    move-object/from16 v1, v19

    .line 144
    .line 145
    invoke-virtual/range {v1 .. v8}, Lm0/q;->A(Lk0/b;IIZLp0/E;ZZ)J

    .line 146
    .line 147
    .line 148
    move-result-wide v2

    .line 149
    invoke-virtual {v9, v2, v3}, Ll0/m1;->j(J)V

    .line 150
    .line 151
    .line 152
    sget-object v4, Lm0/L;->Selection:Lm0/L;

    .line 153
    .line 154
    invoke-virtual {v1, v4}, Lm0/q;->w(Lm0/L;)V

    .line 155
    .line 156
    .line 157
    const/16 v1, 0x20

    .line 158
    .line 159
    shr-long v1, v2, v1

    .line 160
    .line 161
    long-to-int v1, v1

    .line 162
    iput v1, v0, Lm0/q$c;->b:I

    .line 163
    .line 164
    return-void
.end method

.method public final d()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(J)V
    .locals 15

    .line 1
    iget-object v1, p0, Lm0/q$c;->h:Lm0/q;

    .line 2
    .line 3
    iget-boolean v2, v1, Lm0/q;->j:Z

    .line 4
    .line 5
    if-eqz v2, :cond_e

    .line 6
    .line 7
    iget-object v2, v1, Lm0/q;->b:Ll0/l1;

    .line 8
    .line 9
    invoke-virtual {v2}, Ll0/l1;->c()Lz1/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-eqz v3, :cond_e

    .line 14
    .line 15
    iget-object v9, v1, Lm0/q;->a:Ll0/m1;

    .line 16
    .line 17
    invoke-virtual {v9}, Ll0/m1;->d()Lk0/b;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v3, v3, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 22
    .line 23
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    goto/16 :goto_5

    .line 30
    .line 31
    :cond_0
    iget-wide v3, p0, Lm0/q$c;->d:J

    .line 32
    .line 33
    move-wide/from16 v5, p1

    .line 34
    .line 35
    invoke-static {v3, v4, v5, v6}, LU0/c;->f(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide v3

    .line 39
    iput-wide v3, p0, Lm0/q$c;->d:J

    .line 40
    .line 41
    iget-wide v5, p0, Lm0/q$c;->c:J

    .line 42
    .line 43
    invoke-static {v5, v6, v3, v4}, LU0/c;->f(JJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v10

    .line 47
    iget v3, p0, Lm0/q$c;->b:I

    .line 48
    .line 49
    const/4 v12, 0x0

    .line 50
    if-gez v3, :cond_2

    .line 51
    .line 52
    invoke-virtual {v2, v10, v11}, Ll0/l1;->f(J)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    iget-wide v3, p0, Lm0/q$c;->c:J

    .line 59
    .line 60
    const/4 v5, 0x1

    .line 61
    invoke-virtual {v2, v3, v4, v5}, Ll0/l1;->d(JZ)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {v2, v10, v11, v5}, Ll0/l1;->d(JZ)I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-ne v3, v2, :cond_1

    .line 70
    .line 71
    sget-object v4, Lp0/E$a;->a:LJ3/k;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object v4, p0, Lm0/q$c;->g:Lp0/E;

    .line 75
    .line 76
    :goto_0
    move-object v6, v4

    .line 77
    move v4, v2

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    iget v3, p0, Lm0/q$c;->b:I

    .line 80
    .line 81
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    if-ltz v3, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    const/4 v4, 0x0

    .line 89
    :goto_1
    if-eqz v4, :cond_4

    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    iget-wide v3, p0, Lm0/q$c;->c:J

    .line 97
    .line 98
    invoke-virtual {v2, v3, v4, v12}, Ll0/l1;->d(JZ)I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    :goto_2
    invoke-virtual {v2, v10, v11, v12}, Ll0/l1;->d(JZ)I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    iget v4, p0, Lm0/q$c;->b:I

    .line 107
    .line 108
    if-gez v4, :cond_5

    .line 109
    .line 110
    if-ne v3, v2, :cond_5

    .line 111
    .line 112
    goto/16 :goto_5

    .line 113
    .line 114
    :cond_5
    iget-object v4, p0, Lm0/q$c;->g:Lp0/E;

    .line 115
    .line 116
    sget-object v5, Lm0/L;->Selection:Lm0/L;

    .line 117
    .line 118
    invoke-virtual {v1, v5}, Lm0/q;->w(Lm0/L;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :goto_3
    invoke-virtual {v9}, Ll0/m1;->d()Lk0/b;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iget-wide v13, v2, Lk0/b;->d:J

    .line 127
    .line 128
    iget-object v2, v1, Lm0/q;->a:Ll0/m1;

    .line 129
    .line 130
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    const/4 v8, 0x0

    .line 135
    const/4 v7, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    invoke-virtual/range {v1 .. v8}, Lm0/q;->A(Lk0/b;IIZLp0/E;ZZ)J

    .line 138
    .line 139
    .line 140
    move-result-wide v2

    .line 141
    iget v4, p0, Lm0/q$c;->b:I

    .line 142
    .line 143
    const/4 v5, -0x1

    .line 144
    const/16 v6, 0x20

    .line 145
    .line 146
    if-ne v4, v5, :cond_6

    .line 147
    .line 148
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    if-nez v4, :cond_6

    .line 153
    .line 154
    shr-long v4, v2, v6

    .line 155
    .line 156
    long-to-int v4, v4

    .line 157
    iput v4, p0, Lm0/q$c;->b:I

    .line 158
    .line 159
    :cond_6
    invoke-static {v2, v3}, Lz1/W;->h(J)Z

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    const-wide v7, 0xffffffffL

    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    if-eqz v4, :cond_7

    .line 169
    .line 170
    and-long v4, v2, v7

    .line 171
    .line 172
    long-to-int v4, v4

    .line 173
    shr-long/2addr v2, v6

    .line 174
    long-to-int v2, v2

    .line 175
    invoke-static {v4, v2}, LNj/u0;->d(II)J

    .line 176
    .line 177
    .line 178
    move-result-wide v2

    .line 179
    :cond_7
    invoke-static {v2, v3, v13, v14}, Lz1/W;->c(JJ)Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    if-nez v4, :cond_b

    .line 184
    .line 185
    shr-long v4, v2, v6

    .line 186
    .line 187
    long-to-int v4, v4

    .line 188
    shr-long v5, v13, v6

    .line 189
    .line 190
    long-to-int v5, v5

    .line 191
    move-wide/from16 p1, v7

    .line 192
    .line 193
    if-eq v4, v5, :cond_8

    .line 194
    .line 195
    and-long v7, v2, p1

    .line 196
    .line 197
    long-to-int v6, v7

    .line 198
    and-long v7, v13, p1

    .line 199
    .line 200
    long-to-int v7, v7

    .line 201
    if-ne v6, v7, :cond_8

    .line 202
    .line 203
    sget-object v4, Lb0/F0;->SelectionStart:Lb0/F0;

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_8
    if-ne v4, v5, :cond_9

    .line 207
    .line 208
    and-long v6, v2, p1

    .line 209
    .line 210
    long-to-int v6, v6

    .line 211
    and-long v7, v13, p1

    .line 212
    .line 213
    long-to-int v7, v7

    .line 214
    if-eq v6, v7, :cond_9

    .line 215
    .line 216
    sget-object v4, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_9
    and-long v6, v2, p1

    .line 220
    .line 221
    long-to-int v6, v6

    .line 222
    add-int/2addr v4, v6

    .line 223
    int-to-float v4, v4

    .line 224
    const/high16 v6, 0x40000000    # 2.0f

    .line 225
    .line 226
    div-float/2addr v4, v6

    .line 227
    and-long v7, v13, p1

    .line 228
    .line 229
    long-to-int v7, v7

    .line 230
    add-int/2addr v5, v7

    .line 231
    int-to-float v5, v5

    .line 232
    div-float/2addr v5, v6

    .line 233
    cmpl-float v4, v4, v5

    .line 234
    .line 235
    if-lez v4, :cond_a

    .line 236
    .line 237
    sget-object v4, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_a
    sget-object v4, Lb0/F0;->SelectionStart:Lb0/F0;

    .line 241
    .line 242
    :goto_4
    iput-object v4, p0, Lm0/q$c;->e:Lb0/F0;

    .line 243
    .line 244
    iput-boolean v12, p0, Lm0/q$c;->f:Z

    .line 245
    .line 246
    :cond_b
    invoke-static {v13, v14}, Lz1/W;->d(J)Z

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    if-nez v4, :cond_c

    .line 251
    .line 252
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-nez v4, :cond_d

    .line 257
    .line 258
    :cond_c
    invoke-virtual {v9, v2, v3}, Ll0/m1;->j(J)V

    .line 259
    .line 260
    .line 261
    :cond_d
    iget-object v0, p0, Lm0/q$c;->e:Lb0/F0;

    .line 262
    .line 263
    invoke-virtual {v1, v0, v10, v11}, Lm0/q;->z(Lb0/F0;J)V

    .line 264
    .line 265
    .line 266
    :cond_e
    :goto_5
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lm0/q$c;->c:J

    .line 2
    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lm0/q$c;->h:Lm0/q;

    .line 19
    .line 20
    invoke-virtual {v0}, Lm0/q;->d()V

    .line 21
    .line 22
    .line 23
    const/4 v1, -0x1

    .line 24
    iput v1, p0, Lm0/q$c;->b:I

    .line 25
    .line 26
    iput-wide v2, p0, Lm0/q$c;->c:J

    .line 27
    .line 28
    const-wide/16 v2, 0x0

    .line 29
    .line 30
    iput-wide v2, p0, Lm0/q$c;->d:J

    .line 31
    .line 32
    iput v1, v0, Lm0/q;->w:I

    .line 33
    .line 34
    sget-object v1, Lp0/E$a;->a:LJ3/k;

    .line 35
    .line 36
    iput-object v1, p0, Lm0/q$c;->g:Lp0/E;

    .line 37
    .line 38
    sget-object v1, Lm0/q$a;->None:Lm0/q$a;

    .line 39
    .line 40
    iget-object v2, v0, Lm0/q;->r:Lz0/C0;

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lm0/q$c;->a:Lb9/i;

    .line 46
    .line 47
    invoke-virtual {v1}, Lb9/i;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    iget-boolean p0, p0, Lm0/q$c;->f:Z

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0}, Lm0/q;->r()V

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void
.end method

.method public final onCancel()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm0/q$c;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
