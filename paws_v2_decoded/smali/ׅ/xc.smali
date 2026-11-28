.class public abstract Lׅ/xc;
.super Lׅ/md;
.source "_"

# interfaces
.implements Lׅ/v51;
.implements Lׅ/y51;
.implements Lׅ/w51;


# static fields
.field public static final i:Ljava/lang/Object;


# instance fields
.field public C:Landroid/database/Cursor;

.field public a:I

.field public b:Z

.field public c:I

.field public d:I

.field public e:Lׅ/z4;

.field public f:I

.field public g:I

.field public h:I

.field public С:J

.field public с:Lׅ/en0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/xc;->i:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public B([J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/c4;->C([JLandroid/database/Cursor;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final D(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/md;->O:Lׅ/ld;

    .line 2
    .line 3
    check-cast v0, Lׅ/tc;

    .line 4
    .line 5
    iget v1, v0, Lׅ/ld;->A:I

    .line 6
    .line 7
    not-int p2, p2

    .line 8
    and-int/2addr p2, v1

    .line 9
    or-int/2addr p1, p2

    .line 10
    iput p1, v0, Lׅ/ld;->A:I

    .line 11
    .line 12
    return-void
.end method

.method public E(Lׅ/en0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/xc;->с:Lׅ/en0;

    .line 2
    .line 3
    return-void
.end method

.method public a(Lׅ/kl0;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 6
    .line 7
    iget v0, p1, Lׅ/kl0;->y:I

    .line 8
    .line 9
    iput v0, p0, Lׅ/xc;->d:I

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/kl0;->О:[Lׅ/jl0;

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/c4;->K:[Lׅ/jl0;

    .line 14
    .line 15
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/md;->d()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 6
    .line 7
    return-void
.end method

.method public e(Lׅ/s51;ILandroid/database/Cursor;Landroid/view/View;)Z
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    instance-of v3, v2, Lׅ/b61;

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v8, v2

    .line 14
    check-cast v8, Lׅ/b61;

    .line 15
    .line 16
    move/from16 v15, p2

    .line 17
    .line 18
    invoke-interface {v1, v15}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    :goto_0
    return v7

    .line 25
    :cond_1
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v13

    .line 29
    iget v2, v0, Lׅ/xc;->c:I

    .line 30
    .line 31
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 32
    .line 33
    .line 34
    move-result-wide v11

    .line 35
    iget-object v2, v0, Lׅ/xc;->с:Lׅ/en0;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    iget v4, v2, Lׅ/en0;->B:I

    .line 41
    .line 42
    if-lez v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2, v11, v12}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lׅ/vg0;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-object v2, v3

    .line 52
    :goto_1
    invoke-virtual {v0, v1, v2}, Lׅ/xc;->q(Landroid/database/Cursor;Lׅ/vg0;)I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    invoke-virtual {v0, v1, v2}, Lׅ/xc;->r(Landroid/database/Cursor;Lׅ/vg0;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v16

    .line 60
    invoke-virtual {v0, v1, v2}, Lׅ/xc;->l(Landroid/database/Cursor;Lׅ/vg0;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v17

    .line 64
    invoke-virtual {v0, v1}, Lׅ/xc;->g(Landroid/database/Cursor;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v24

    .line 68
    if-eqz v17, :cond_4

    .line 69
    .line 70
    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_3

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    :goto_2
    move-object/from16 v2, p1

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    :goto_3
    sget-object v3, Lׅ/xc;->i:Ljava/lang/Object;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :goto_4
    iget-object v2, v2, Lׅ/s51;->х:Lׅ/bx;

    .line 84
    .line 85
    iget v4, v2, Lׅ/bx;->A:I

    .line 86
    .line 87
    const/4 v9, 0x1

    .line 88
    if-lt v9, v4, :cond_6

    .line 89
    .line 90
    iget-object v4, v2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 91
    .line 92
    array-length v4, v4

    .line 93
    if-le v9, v4, :cond_5

    .line 94
    .line 95
    const/16 v4, 0x8

    .line 96
    .line 97
    const/16 v5, 0x9

    .line 98
    .line 99
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    invoke-virtual {v2, v4}, Lׅ/bx;->x(I)[Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_5
    iput v9, v2, Lׅ/bx;->A:I

    .line 107
    .line 108
    :cond_6
    iget-object v2, v2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 109
    .line 110
    aput-object v3, v2, v7

    .line 111
    .line 112
    iget-object v2, v0, Lׅ/md;->O:Lׅ/ld;

    .line 113
    .line 114
    check-cast v2, Lׅ/tc;

    .line 115
    .line 116
    iget v3, v2, Lׅ/tc;->P:I

    .line 117
    .line 118
    const/4 v4, 0x3

    .line 119
    if-eq v3, v9, :cond_9

    .line 120
    .line 121
    const/4 v5, 0x2

    .line 122
    if-eq v3, v5, :cond_8

    .line 123
    .line 124
    if-eq v3, v4, :cond_7

    .line 125
    .line 126
    const/16 v25, 0x0

    .line 127
    .line 128
    const/16 v26, 0x0

    .line 129
    .line 130
    const/16 v27, 0x0

    .line 131
    .line 132
    const/16 v28, 0x0

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_7
    invoke-virtual {v0, v1}, Lׅ/xc;->k(Landroid/database/Cursor;)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    invoke-virtual {v0, v1}, Lׅ/xc;->i(Landroid/database/Cursor;)I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    move/from16 v26, v3

    .line 144
    .line 145
    move/from16 v28, v5

    .line 146
    .line 147
    const/16 v25, 0x0

    .line 148
    .line 149
    :goto_5
    const/16 v27, 0x0

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_8
    invoke-virtual {v0, v1}, Lׅ/xc;->k(Landroid/database/Cursor;)I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    invoke-virtual {v0, v1}, Lׅ/xc;->i(Landroid/database/Cursor;)I

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    move/from16 v27, v3

    .line 161
    .line 162
    move/from16 v28, v5

    .line 163
    .line 164
    const/16 v25, 0x0

    .line 165
    .line 166
    const/16 v26, 0x0

    .line 167
    .line 168
    goto :goto_7

    .line 169
    :cond_9
    invoke-virtual {v0, v1}, Lׅ/xc;->k(Landroid/database/Cursor;)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    invoke-virtual {v0, v1}, Lׅ/xc;->i(Landroid/database/Cursor;)I

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    if-nez v3, :cond_a

    .line 178
    .line 179
    const/4 v3, -0x1

    .line 180
    move/from16 v28, v5

    .line 181
    .line 182
    const/16 v25, -0x1

    .line 183
    .line 184
    :goto_6
    const/16 v26, 0x0

    .line 185
    .line 186
    goto :goto_5

    .line 187
    :cond_a
    move/from16 v25, v3

    .line 188
    .line 189
    move/from16 v28, v5

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :goto_7
    iget v10, v2, Lׅ/tc;->y:I

    .line 193
    .line 194
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v18

    .line 198
    invoke-virtual {v0, v1}, Lׅ/xc;->m(Landroid/database/Cursor;)I

    .line 199
    .line 200
    .line 201
    move-result v19

    .line 202
    iget v3, v2, Lׅ/ld;->X:I

    .line 203
    .line 204
    iget-boolean v2, v2, Lׅ/tc;->Н:Z

    .line 205
    .line 206
    move/from16 v21, v2

    .line 207
    .line 208
    move/from16 v20, v3

    .line 209
    .line 210
    move-wide v4, v11

    .line 211
    move-wide v2, v13

    .line 212
    invoke-virtual/range {v0 .. v6}, Lׅ/xc;->f(Landroid/database/Cursor;JJI)I

    .line 213
    .line 214
    .line 215
    move-result v23

    .line 216
    iget-wide v1, v0, Lׅ/xc;->С:J

    .line 217
    .line 218
    cmp-long v3, v13, v1

    .line 219
    .line 220
    if-nez v3, :cond_b

    .line 221
    .line 222
    const/16 v29, 0x1

    .line 223
    .line 224
    :goto_8
    const/4 v1, 0x1

    .line 225
    goto :goto_9

    .line 226
    :cond_b
    const/16 v29, 0x0

    .line 227
    .line 228
    goto :goto_8

    .line 229
    :goto_9
    iget-object v9, v0, Lׅ/md;->О:Lׅ/j;

    .line 230
    .line 231
    move/from16 v22, v6

    .line 232
    .line 233
    invoke-interface/range {v8 .. v29}, Lׅ/b61;->m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V

    .line 234
    .line 235
    .line 236
    return v1
.end method

.method public f(Landroid/database/Cursor;JJI)I
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 2
    .line 3
    check-cast p1, Lׅ/tc;

    .line 4
    .line 5
    iget p1, p1, Lׅ/tc;->К:I

    .line 6
    .line 7
    return p1
.end method

.method public g(Landroid/database/Cursor;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public h()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lׅ/xc;->С:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public i(Landroid/database/Cursor;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public j(Lׅ/qd;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget p1, p1, Lׅ/qd;->O:I

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq p1, v1, :cond_3

    .line 9
    .line 10
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget v0, p0, Lׅ/xc;->a:I

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eq p1, v1, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-eq p1, v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-eq p1, v1, :cond_0

    .line 24
    .line 25
    return v0

    .line 26
    :cond_0
    iget p1, p0, Lׅ/xc;->h:I

    .line 27
    .line 28
    return p1

    .line 29
    :cond_1
    iget p1, p0, Lׅ/xc;->g:I

    .line 30
    .line 31
    return p1

    .line 32
    :cond_2
    iget p1, p0, Lׅ/xc;->f:I

    .line 33
    .line 34
    return p1

    .line 35
    :cond_3
    iget p1, p0, Lׅ/xc;->a:I

    .line 36
    .line 37
    return p1
.end method

.method public k(Landroid/database/Cursor;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public l(Landroid/database/Cursor;Lׅ/vg0;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p2, 0x2

    .line 2
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public m(Landroid/database/Cursor;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/md;->O:Lׅ/ld;

    .line 2
    .line 3
    check-cast v0, Lׅ/tc;

    .line 4
    .line 5
    iget v0, v0, Lׅ/tc;->H:I

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lׅ/xc;->a:I

    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget v0, p0, Lׅ/xc;->a:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq p1, v1, :cond_3

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq p1, v1, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq p1, v1, :cond_1

    .line 27
    .line 28
    return v0

    .line 29
    :cond_1
    iget p1, p0, Lׅ/xc;->h:I

    .line 30
    .line 31
    return p1

    .line 32
    :cond_2
    iget p1, p0, Lׅ/xc;->g:I

    .line 33
    .line 34
    return p1

    .line 35
    :cond_3
    iget p1, p0, Lׅ/xc;->f:I

    .line 36
    .line 37
    return p1
.end method

.method public n(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, v0, Lׅ/kl0;->р:[I

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    array-length v2, v0

    .line 12
    if-gt v2, p1, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    aget p1, v0, p1

    .line 16
    .line 17
    return p1

    .line 18
    :cond_2
    return v1
.end method

.method public q(Landroid/database/Cursor;Lׅ/vg0;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public r(Landroid/database/Cursor;Lׅ/vg0;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p2, 0x1

    .line 2
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public s(I)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lׅ/a61;->x:I

    .line 6
    .line 7
    if-ge p1, v1, :cond_0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public final t(ILׅ/pt0;)I
    .locals 4

    .line 1
    const/4 v0, -0x2

    .line 2
    iget-object v1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/16 v0, -0xa

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-ltz p1, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 14
    .line 15
    instance-of v2, v0, Lׅ/qd;

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-interface {v2, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    check-cast v0, Lׅ/qd;

    .line 32
    .line 33
    iget v0, v0, Lׅ/qd;->о:I

    .line 34
    .line 35
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    iput-wide v2, p2, Lׅ/pt0;->В:J

    .line 40
    .line 41
    iput p1, p2, Lׅ/pt0;->А:I

    .line 42
    .line 43
    check-cast v1, Lׅ/tc;

    .line 44
    .line 45
    iget p1, v1, Lׅ/tc;->y:I

    .line 46
    .line 47
    iput p1, p2, Lׅ/pt0;->B:I

    .line 48
    .line 49
    return p1

    .line 50
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 51
    .line 52
    instance-of v2, v0, Lׅ/qd;

    .line 53
    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    check-cast v0, Lׅ/qd;

    .line 57
    .line 58
    iget-object v2, v0, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 59
    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    iget v0, v0, Lׅ/qd;->o:I

    .line 63
    .line 64
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    iput-wide v2, p2, Lׅ/pt0;->В:J

    .line 69
    .line 70
    iput p1, p2, Lׅ/pt0;->А:I

    .line 71
    .line 72
    check-cast v1, Lׅ/tc;

    .line 73
    .line 74
    iget p1, v1, Lׅ/tc;->у:I

    .line 75
    .line 76
    iput p1, p2, Lׅ/pt0;->B:I

    .line 77
    .line 78
    return p1

    .line 79
    :cond_2
    const/4 p1, 0x0

    .line 80
    iput p1, p2, Lׅ/pt0;->B:I

    .line 81
    .line 82
    const/4 v0, -0x1

    .line 83
    iput v0, p2, Lׅ/pt0;->А:I

    .line 84
    .line 85
    return p1
.end method

.method public final u(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 2
    .line 3
    instance-of v1, p1, Lׅ/b61;

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    instance-of v1, v0, Lׅ/qd;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    check-cast v0, Lׅ/qd;

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 14
    .line 15
    iget-object v2, v0, Lׅ/qd;->С:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lׅ/xc;->j(Lׅ/qd;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    check-cast p1, Lׅ/b61;

    .line 33
    .line 34
    check-cast p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/maxmpz/widget/player/list/AAItemView;->F:Lcom/maxmpz/widget/base/FastTextView;

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->e0(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public v(ILׅ/s51;Lׅ/b61;Lׅ/vg0;)V
    .locals 2

    .line 1
    iget-object p2, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p2, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    check-cast p3, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 12
    .line 13
    iget-wide v0, p3, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 14
    .line 15
    iget-object p1, p3, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2, p4}, Lׅ/xc;->q(Landroid/database/Cursor;Lׅ/vg0;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p3, Lcom/maxmpz/widget/player/list/AAItemView;->b0:I

    .line 25
    .line 26
    iget-object p2, p3, Lcom/maxmpz/widget/player/list/AAItemView;->M:Lׅ/v91;

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    const/4 p3, 0x1

    .line 31
    invoke-interface {p2, p1, p3}, Lׅ/v91;->n(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public w(Landroid/content/res/TypedArray;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iput v1, p0, Lׅ/xc;->a:I

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 9
    .line 10
    check-cast v1, Lׅ/tc;

    .line 11
    .line 12
    iget v2, v1, Lׅ/tc;->H:I

    .line 13
    .line 14
    const/4 v3, -0x1

    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    iget-boolean v1, v1, Lׅ/tc;->Р:Z

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iput v0, p0, Lׅ/xc;->f:I

    .line 23
    .line 24
    iput v0, p0, Lׅ/xc;->g:I

    .line 25
    .line 26
    iput v0, p0, Lׅ/xc;->h:I

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 30
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iput v1, p0, Lׅ/xc;->f:I

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iput v1, p0, Lׅ/xc;->g:I

    .line 42
    .line 43
    const/4 v1, 0x3

    .line 44
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iput p1, p0, Lׅ/xc;->h:I

    .line 49
    .line 50
    return-void
.end method

.method public z(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lׅ/xc;->С:J

    .line 2
    .line 3
    return-void
.end method

.method public В(JIIIZ)I
    .locals 8

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move-wide v2, p1

    .line 20
    move v4, p3

    .line 21
    move v5, p4

    .line 22
    move v6, p5

    .line 23
    move v7, p6

    .line 24
    invoke-static/range {v1 .. v7}, Lׅ/i2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    return v1

    .line 29
    :cond_2
    :goto_0
    const/4 v1, -0x1

    .line 30
    return v1
.end method

.method public О(Lׅ/s51;Landroid/view/View;II)V
    .locals 0

    .line 1
    if-ltz p4, :cond_1

    .line 2
    .line 3
    iget-object p3, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p4, p3, p2}, Lׅ/xc;->e(Lׅ/s51;ILandroid/database/Cursor;Landroid/view/View;)Z

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public Р()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/xc;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    sget-object v1, Lׅ/m91;->Q:[I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lׅ/xc;->w(Landroid/content/res/TypedArray;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lׅ/xc;->b:Z

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public С(Lׅ/s51;Landroid/view/View;I)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 6
    .line 7
    instance-of v3, v2, Lׅ/qd;

    .line 8
    .line 9
    if-eqz v3, :cond_5

    .line 10
    .line 11
    instance-of v3, v1, Lׅ/i61;

    .line 12
    .line 13
    if-nez v3, :cond_5

    .line 14
    .line 15
    check-cast v2, Lׅ/qd;

    .line 16
    .line 17
    iget-object v3, v2, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz v3, :cond_2

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    iget-object v7, v2, Lׅ/qd;->C:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v7, :cond_0

    .line 30
    .line 31
    const/4 v7, 0x1

    .line 32
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    :cond_0
    const/4 v8, 0x2

    .line 37
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    iget-object v9, v2, Lׅ/qd;->С:Ljava/lang/String;

    .line 42
    .line 43
    if-nez v9, :cond_1

    .line 44
    .line 45
    const/4 v9, 0x3

    .line 46
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    :cond_1
    iget v10, v2, Lׅ/qd;->o:I

    .line 51
    .line 52
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    move-wide v12, v5

    .line 57
    move-object v15, v7

    .line 58
    move-object/from16 v16, v8

    .line 59
    .line 60
    move-object/from16 v17, v9

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const-wide/16 v5, 0x0

    .line 64
    .line 65
    move-object v15, v4

    .line 66
    move-object/from16 v16, v15

    .line 67
    .line 68
    move-object/from16 v17, v16

    .line 69
    .line 70
    move-wide v10, v5

    .line 71
    move-wide v12, v10

    .line 72
    :goto_0
    invoke-virtual {v0, v2}, Lׅ/xc;->j(Lׅ/qd;)I

    .line 73
    .line 74
    .line 75
    move-result v18

    .line 76
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.list.PowerListItemProviderWithTypes.AAItemTrackViewType"

    .line 77
    .line 78
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    move-object v7, v1

    .line 82
    check-cast v7, Lׅ/b61;

    .line 83
    .line 84
    iget-object v2, v0, Lׅ/md;->O:Lׅ/ld;

    .line 85
    .line 86
    check-cast v2, Lׅ/tc;

    .line 87
    .line 88
    iget v9, v2, Lׅ/tc;->у:I

    .line 89
    .line 90
    iget v3, v2, Lׅ/ld;->Х:I

    .line 91
    .line 92
    iget v5, v2, Lׅ/tc;->K:I

    .line 93
    .line 94
    const/16 v27, 0x0

    .line 95
    .line 96
    const/16 v28, 0x0

    .line 97
    .line 98
    iget-object v8, v0, Lׅ/md;->О:Lׅ/j;

    .line 99
    .line 100
    const/16 v20, 0x0

    .line 101
    .line 102
    const/16 v21, 0x0

    .line 103
    .line 104
    const/16 v23, 0x0

    .line 105
    .line 106
    const/16 v24, 0x0

    .line 107
    .line 108
    const/16 v25, 0x0

    .line 109
    .line 110
    const/16 v26, 0x0

    .line 111
    .line 112
    move/from16 v14, p3

    .line 113
    .line 114
    move/from16 v19, v3

    .line 115
    .line 116
    move/from16 v22, v5

    .line 117
    .line 118
    invoke-interface/range {v7 .. v28}, Lׅ/b61;->m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V

    .line 119
    .line 120
    .line 121
    instance-of v3, v1, Lׅ/f61;

    .line 122
    .line 123
    if-eqz v3, :cond_3

    .line 124
    .line 125
    move-object v4, v1

    .line 126
    check-cast v4, Lׅ/f61;

    .line 127
    .line 128
    :cond_3
    if-eqz v4, :cond_4

    .line 129
    .line 130
    iget v1, v2, Lׅ/ld;->A:I

    .line 131
    .line 132
    iget v2, v2, Lׅ/ld;->х:F

    .line 133
    .line 134
    check-cast v4, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 135
    .line 136
    iput v1, v4, Lcom/maxmpz/widget/player/list/AAItemView;->g0:I

    .line 137
    .line 138
    iput v2, v4, Lcom/maxmpz/widget/player/list/AAItemView;->h0:F

    .line 139
    .line 140
    :cond_4
    return-void

    .line 141
    :cond_5
    invoke-super/range {p0 .. p3}, Lׅ/md;->С(Lׅ/s51;Landroid/view/View;I)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public х(I)J
    .locals 4

    .line 1
    const/16 v0, -0xa

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, -0x2

    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-ltz p1, :cond_1

    .line 15
    .line 16
    iget v3, p0, Lׅ/a61;->x:I

    .line 17
    .line 18
    if-lt p1, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    return-wide v0

    .line 33
    :cond_1
    :goto_0
    return-wide v1
.end method
