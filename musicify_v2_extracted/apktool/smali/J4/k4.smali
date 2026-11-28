.class public final LJ4/k4;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LK4/g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LK4/g$b;

    .line 2
    .line 3
    const-string v1, "androidx.media3.session.MediaLibraryService"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LK4/g$b;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LJ4/k4;->a:LK4/g$b;

    .line 10
    .line 11
    return-void
.end method

.method public static a(LJ4/u4;LJ4/u4;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/u4;->a:Lz3/F$d;

    .line 2
    .line 3
    iget v0, p0, Lz3/F$d;->b:I

    .line 4
    .line 5
    iget-object p1, p1, LJ4/u4;->a:Lz3/F$d;

    .line 6
    .line 7
    iget v1, p1, Lz3/F$d;->b:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lz3/F$d;->e:I

    .line 12
    .line 13
    iget v1, p1, Lz3/F$d;->e:I

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget v0, p0, Lz3/F$d;->h:I

    .line 18
    .line 19
    iget v1, p1, Lz3/F$d;->h:I

    .line 20
    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    iget p0, p0, Lz3/F$d;->i:I

    .line 24
    .line 25
    iget p1, p1, Lz3/F$d;->i:I

    .line 26
    .line 27
    if-ne p0, p1, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static b(JJ)I
    .locals 4

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v2, p0, v0

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v2, :cond_2

    .line 10
    .line 11
    cmp-long v0, p2, v0

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    cmp-long v0, p2, v0

    .line 19
    .line 20
    const/16 v1, 0x64

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    invoke-static {p0, p1, p2, p3}, LC3/d0;->R(JJ)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p0, v3, v1}, LC3/d0;->j(III)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_2
    :goto_0
    return v3
.end method

.method public static c(LJ4/m4;JJJ)J
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/m4;->c:LJ4/u4;

    .line 2
    .line 3
    sget-object v1, LJ4/u4;->l:LJ4/u4;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LJ4/u4;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, LJ4/m4;->c:LJ4/u4;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-wide v2, v1, LJ4/u4;->c:J

    .line 14
    .line 15
    cmp-long p3, p3, v2

    .line 16
    .line 17
    if-gez p3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 p3, 0x1

    .line 23
    :goto_1
    iget-boolean p4, p0, LJ4/m4;->x:Z

    .line 24
    .line 25
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    if-nez p4, :cond_3

    .line 31
    .line 32
    if-nez p3, :cond_2

    .line 33
    .line 34
    cmp-long p0, p1, v2

    .line 35
    .line 36
    if-nez p0, :cond_4

    .line 37
    .line 38
    :cond_2
    iget-object p0, v1, LJ4/u4;->a:Lz3/F$d;

    .line 39
    .line 40
    iget-wide p0, p0, Lz3/F$d;->f:J

    .line 41
    .line 42
    return-wide p0

    .line 43
    :cond_3
    if-nez p3, :cond_5

    .line 44
    .line 45
    cmp-long p3, p1, v2

    .line 46
    .line 47
    if-eqz p3, :cond_5

    .line 48
    .line 49
    :cond_4
    return-wide p1

    .line 50
    :cond_5
    cmp-long p1, p5, v2

    .line 51
    .line 52
    if-eqz p1, :cond_6

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 56
    .line 57
    .line 58
    move-result-wide p1

    .line 59
    iget-wide p3, v1, LJ4/u4;->c:J

    .line 60
    .line 61
    sub-long p5, p1, p3

    .line 62
    .line 63
    :goto_2
    iget-object p1, v1, LJ4/u4;->a:Lz3/F$d;

    .line 64
    .line 65
    iget-wide p1, p1, Lz3/F$d;->f:J

    .line 66
    .line 67
    long-to-float p3, p5

    .line 68
    iget-object p0, p0, LJ4/m4;->g:Lz3/E;

    .line 69
    .line 70
    iget p0, p0, Lz3/E;->a:F

    .line 71
    .line 72
    mul-float/2addr p3, p0

    .line 73
    float-to-long p3, p3

    .line 74
    add-long/2addr p1, p3

    .line 75
    iget-wide p3, v1, LJ4/u4;->d:J

    .line 76
    .line 77
    cmp-long p0, p3, v2

    .line 78
    .line 79
    if-eqz p0, :cond_7

    .line 80
    .line 81
    invoke-static {p1, p2, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 82
    .line 83
    .line 84
    move-result-wide p0

    .line 85
    return-wide p0

    .line 86
    :cond_7
    return-wide p1
.end method

.method public static d(Lz3/F$a;Lz3/F$a;)Lz3/F$a;
    .locals 6

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    new-instance v0, Landroid/util/SparseBooleanArray;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    iget-object v3, p0, Lz3/F$a;->a:Lz3/q;

    .line 14
    .line 15
    iget-object v4, v3, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 16
    .line 17
    invoke-virtual {v4}, Landroid/util/SparseBooleanArray;->size()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x1

    .line 22
    if-ge v2, v4, :cond_2

    .line 23
    .line 24
    invoke-virtual {v3, v2}, Lz3/q;->b(I)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    invoke-virtual {p1, v4}, Lz3/F$a;->a(I)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3, v2}, Lz3/q;->b(I)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    xor-int/2addr v4, v5

    .line 40
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v3, v5}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 44
    .line 45
    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    new-instance p0, Lz3/F$a;

    .line 50
    .line 51
    xor-int/lit8 p1, v1, 0x1

    .line 52
    .line 53
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance p1, Lz3/q;

    .line 57
    .line 58
    invoke-direct {p1, v0}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p0, p1}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 62
    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    :goto_1
    sget-object p0, Lz3/F$a;->b:Lz3/F$a;

    .line 66
    .line 67
    return-object p0
.end method

.method public static e(LJ4/m4;LJ4/m4;LJ4/m4$a;Lz3/F$a;ZLJ4/w4;)LJ4/m4;
    .locals 45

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
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    iget-boolean v5, v2, LJ4/m4$a;->a:Z

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const/4 v7, 0x0

    .line 15
    if-eqz v5, :cond_2

    .line 16
    .line 17
    const/16 v5, 0x11

    .line 18
    .line 19
    invoke-virtual {v3, v5}, Lz3/F$a;->a(I)Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_2

    .line 24
    .line 25
    iget-object v5, v0, LJ4/m4;->j:Lz3/M;

    .line 26
    .line 27
    invoke-virtual {v5}, Lz3/M;->p()Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    iget-object v8, v0, LJ4/m4;->j:Lz3/M;

    .line 32
    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    iget-object v5, v5, LJ4/u4;->a:Lz3/F$d;

    .line 38
    .line 39
    iget v5, v5, Lz3/F$d;->b:I

    .line 40
    .line 41
    invoke-virtual {v8}, Lz3/M;->o()I

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    if-ge v5, v9, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v5, v7

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    move v5, v6

    .line 51
    :goto_1
    new-instance v9, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v10, "Invalid PlayerInfo update, old index: "

    .line 54
    .line 55
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v10, v0, LJ4/m4;->c:LJ4/u4;

    .line 59
    .line 60
    iget-object v10, v10, LJ4/u4;->a:Lz3/F$d;

    .line 61
    .line 62
    iget v10, v10, Lz3/F$d;->b:I

    .line 63
    .line 64
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v10, " (count="

    .line 68
    .line 69
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v8}, Lz3/M;->o()I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v10, "), new index = "

    .line 80
    .line 81
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-object v10, v1, LJ4/m4;->c:LJ4/u4;

    .line 85
    .line 86
    iget-object v10, v10, LJ4/u4;->a:Lz3/F$d;

    .line 87
    .line 88
    iget v10, v10, Lz3/F$d;->b:I

    .line 89
    .line 90
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v10, ", sent from "

    .line 94
    .line 95
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v10, v4, LJ4/w4;->a:LJ4/w4$a;

    .line 99
    .line 100
    invoke-interface {v10}, LJ4/w4$a;->v()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v10, ", interface version="

    .line 108
    .line 109
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    iget-object v4, v4, LJ4/w4;->a:LJ4/w4$a;

    .line 113
    .line 114
    invoke-interface {v4}, LJ4/w4$a;->y()I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-static {v4, v5}, Lg1/c;->g(Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v8}, LJ4/m4;->l(Lz3/M;)LJ4/m4;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    goto :goto_2

    .line 133
    :cond_2
    move-object v4, v1

    .line 134
    :goto_2
    iget-boolean v2, v2, LJ4/m4$a;->b:Z

    .line 135
    .line 136
    if-eqz v2, :cond_3

    .line 137
    .line 138
    const/16 v2, 0x1e

    .line 139
    .line 140
    invoke-virtual {v3, v2}, Lz3/F$a;->a(I)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_3

    .line 145
    .line 146
    iget-object v2, v0, LJ4/m4;->F:Lz3/Q;

    .line 147
    .line 148
    invoke-virtual {v4, v2}, LJ4/m4;->b(Lz3/Q;)LJ4/m4;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    :cond_3
    if-eqz p4, :cond_6

    .line 153
    .line 154
    iget v1, v1, LJ4/m4;->n:F

    .line 155
    .line 156
    const/4 v2, 0x0

    .line 157
    cmpl-float v1, v1, v2

    .line 158
    .line 159
    if-nez v1, :cond_6

    .line 160
    .line 161
    iget v0, v0, LJ4/m4;->o:F

    .line 162
    .line 163
    iget-object v1, v4, LJ4/m4;->j:Lz3/M;

    .line 164
    .line 165
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    iget-object v11, v4, LJ4/m4;->c:LJ4/u4;

    .line 170
    .line 171
    if-nez v2, :cond_5

    .line 172
    .line 173
    iget-object v2, v11, LJ4/u4;->a:Lz3/F$d;

    .line 174
    .line 175
    iget v2, v2, Lz3/F$d;->b:I

    .line 176
    .line 177
    invoke-virtual {v1}, Lz3/M;->o()I

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-ge v2, v3, :cond_4

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_4
    move v6, v7

    .line 185
    :cond_5
    :goto_3
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 186
    .line 187
    .line 188
    new-instance v8, LJ4/m4;

    .line 189
    .line 190
    iget-wide v2, v4, LJ4/m4;->D:J

    .line 191
    .line 192
    iget-wide v5, v4, LJ4/m4;->E:J

    .line 193
    .line 194
    iget-object v9, v4, LJ4/m4;->a:Lz3/D;

    .line 195
    .line 196
    iget v10, v4, LJ4/m4;->b:I

    .line 197
    .line 198
    iget-object v12, v4, LJ4/m4;->d:Lz3/F$d;

    .line 199
    .line 200
    iget-object v13, v4, LJ4/m4;->e:Lz3/F$d;

    .line 201
    .line 202
    iget v14, v4, LJ4/m4;->f:I

    .line 203
    .line 204
    iget-object v15, v4, LJ4/m4;->g:Lz3/E;

    .line 205
    .line 206
    iget v7, v4, LJ4/m4;->h:I

    .line 207
    .line 208
    move/from16 v23, v0

    .line 209
    .line 210
    iget-boolean v0, v4, LJ4/m4;->i:Z

    .line 211
    .line 212
    move/from16 v17, v0

    .line 213
    .line 214
    iget-object v0, v4, LJ4/m4;->l:Lz3/W;

    .line 215
    .line 216
    move-object/from16 v18, v0

    .line 217
    .line 218
    iget v0, v4, LJ4/m4;->k:I

    .line 219
    .line 220
    move/from16 v20, v0

    .line 221
    .line 222
    iget-object v0, v4, LJ4/m4;->m:Lz3/y;

    .line 223
    .line 224
    move-object/from16 v21, v0

    .line 225
    .line 226
    iget v0, v4, LJ4/m4;->n:F

    .line 227
    .line 228
    move/from16 v22, v0

    .line 229
    .line 230
    iget-object v0, v4, LJ4/m4;->q:Lz3/f;

    .line 231
    .line 232
    move-object/from16 v24, v0

    .line 233
    .line 234
    iget v0, v4, LJ4/m4;->p:I

    .line 235
    .line 236
    move/from16 v25, v0

    .line 237
    .line 238
    iget-object v0, v4, LJ4/m4;->r:LB3/c;

    .line 239
    .line 240
    move-object/from16 v26, v0

    .line 241
    .line 242
    iget-object v0, v4, LJ4/m4;->s:Lz3/o;

    .line 243
    .line 244
    move-object/from16 v27, v0

    .line 245
    .line 246
    iget v0, v4, LJ4/m4;->t:I

    .line 247
    .line 248
    move/from16 v28, v0

    .line 249
    .line 250
    iget-boolean v0, v4, LJ4/m4;->u:Z

    .line 251
    .line 252
    move/from16 v29, v0

    .line 253
    .line 254
    iget-boolean v0, v4, LJ4/m4;->v:Z

    .line 255
    .line 256
    move/from16 v30, v0

    .line 257
    .line 258
    iget v0, v4, LJ4/m4;->w:I

    .line 259
    .line 260
    move/from16 v31, v0

    .line 261
    .line 262
    iget v0, v4, LJ4/m4;->z:I

    .line 263
    .line 264
    move/from16 v32, v0

    .line 265
    .line 266
    iget v0, v4, LJ4/m4;->A:I

    .line 267
    .line 268
    move/from16 v33, v0

    .line 269
    .line 270
    iget-boolean v0, v4, LJ4/m4;->x:Z

    .line 271
    .line 272
    move/from16 v34, v0

    .line 273
    .line 274
    iget-boolean v0, v4, LJ4/m4;->y:Z

    .line 275
    .line 276
    move/from16 v35, v0

    .line 277
    .line 278
    iget-object v0, v4, LJ4/m4;->B:Lz3/y;

    .line 279
    .line 280
    move-object/from16 v36, v0

    .line 281
    .line 282
    move-object/from16 v19, v1

    .line 283
    .line 284
    iget-wide v0, v4, LJ4/m4;->C:J

    .line 285
    .line 286
    move-wide/from16 v37, v0

    .line 287
    .line 288
    iget-object v0, v4, LJ4/m4;->F:Lz3/Q;

    .line 289
    .line 290
    iget-object v1, v4, LJ4/m4;->G:Lz3/P;

    .line 291
    .line 292
    move-object/from16 v43, v0

    .line 293
    .line 294
    move-object/from16 v44, v1

    .line 295
    .line 296
    move-wide/from16 v39, v2

    .line 297
    .line 298
    move-wide/from16 v41, v5

    .line 299
    .line 300
    move/from16 v16, v7

    .line 301
    .line 302
    invoke-direct/range {v8 .. v44}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 303
    .line 304
    .line 305
    return-object v8

    .line 306
    :cond_6
    return-object v4
.end method

.method public static f(Lz3/F;LJ4/q2$f;)V
    .locals 7

    .line 1
    iget v0, p1, LJ4/q2$f;->b:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/16 v3, 0x14

    .line 6
    .line 7
    iget-object v4, p1, LJ4/q2$f;->a:LUf/E;

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-interface {p0, v3}, Lz3/F;->h(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p0, v4}, Lz3/F;->j0(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_3

    .line 26
    .line 27
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lz3/w;

    .line 32
    .line 33
    invoke-interface {p0, p1}, Lz3/F;->S(Lz3/w;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-interface {p0, v3}, Lz3/F;->h(I)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget-wide v5, p1, LJ4/q2$f;->c:J

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget p1, p1, LJ4/q2$f;->b:I

    .line 46
    .line 47
    invoke-interface {p0, v4, p1, v5, v6}, Lz3/F;->T(Ljava/util/List;IJ)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_3

    .line 56
    .line 57
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lz3/w;

    .line 62
    .line 63
    invoke-interface {p0, p1, v5, v6}, Lz3/F;->W(Lz3/w;J)V

    .line 64
    .line 65
    .line 66
    :cond_3
    return-void
.end method

.method public static g(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    :try_start_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-ge v3, v4, :cond_0

    .line 17
    .line 18
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Landroid/os/Parcelable;

    .line 23
    .line 24
    invoke-virtual {v1, v4, v2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/os/Parcel;->dataSize()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/high16 v6, 0x40000

    .line 32
    .line 33
    if-ge v5, v6, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 48
    .line 49
    .line 50
    throw p0
.end method
