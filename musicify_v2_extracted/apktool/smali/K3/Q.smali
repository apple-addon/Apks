.class public final LK3/Q;
.super LO3/u;
.source "MusicApp"

# interfaces
.implements LI3/c0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/Q$a;
    }
.end annotation


# instance fields
.field public final k1:Landroid/content/Context;

.field public final l1:LK3/q;

.field public final m1:LK3/M;

.field public final n1:LO3/n;

.field public o1:I

.field public p1:Z

.field public q1:Lz3/r;

.field public r1:Lz3/r;

.field public s1:J

.field public t1:Z

.field public u1:Z

.field public v1:Z

.field public w1:Z

.field public x1:I

.field public y1:Z

.field public z1:J


# direct methods
.method public constructor <init>(Landroid/content/Context;LO3/o$b;Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;LK3/M;)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, LO3/n;

    .line 8
    .line 9
    invoke-direct {v0}, LO3/n;-><init>()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x1

    .line 19
    const v3, 0x472c4400    # 44100.0f

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, v1, v2, p2, v3}, LO3/u;-><init>(Landroid/content/Context;ILO3/o$b;F)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LK3/Q;->k1:Landroid/content/Context;

    .line 30
    .line 31
    iput-object p5, p0, LK3/Q;->m1:LK3/M;

    .line 32
    .line 33
    iput-object v0, p0, LK3/Q;->n1:LO3/n;

    .line 34
    .line 35
    const/16 p1, -0x3e8

    .line 36
    .line 37
    iput p1, p0, LK3/Q;->x1:I

    .line 38
    .line 39
    new-instance p1, LK3/q;

    .line 40
    .line 41
    invoke-direct {p1, p3, p4}, LK3/q;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LK3/Q;->l1:LK3/q;

    .line 45
    .line 46
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    iput-wide p1, p0, LK3/Q;->z1:J

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final A0(Lz3/r;)I
    .locals 1

    .line 1
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    iget-boolean v0, p0, LK3/M;->X:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p0, LK3/g;->d:LK3/g;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, LK3/M;->r:LK3/i;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LK3/M;->g(Lz3/r;)LK3/i$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {v0, p0}, LK3/i;->a(LK3/i$b;)LK3/i$c;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance p1, LK3/g$a;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-boolean v0, p0, LK3/i$c;->a:Z

    .line 26
    .line 27
    iput-boolean v0, p1, LK3/g$a;->a:Z

    .line 28
    .line 29
    iget-boolean v0, p0, LK3/i$c;->b:Z

    .line 30
    .line 31
    iput-boolean v0, p1, LK3/g$a;->b:Z

    .line 32
    .line 33
    iget-boolean p0, p0, LK3/i$c;->c:Z

    .line 34
    .line 35
    iput-boolean p0, p1, LK3/g$a;->c:Z

    .line 36
    .line 37
    invoke-virtual {p1}, LK3/g$a;->a()LK3/g;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_0
    iget-boolean p1, p0, LK3/g;->a:Z

    .line 42
    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    return p0

    .line 47
    :cond_1
    iget-boolean p1, p0, LK3/g;->b:Z

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    const/16 p1, 0x600

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/16 p1, 0x200

    .line 55
    .line 56
    :goto_1
    iget-boolean p0, p0, LK3/g;->c:Z

    .line 57
    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    or-int/lit16 p0, p1, 0x800

    .line 61
    .line 62
    return p0

    .line 63
    :cond_3
    return p1
.end method

.method public final B(LO3/r;Lz3/r;Lz3/r;Z)LI3/f;
    .locals 9

    .line 1
    invoke-virtual {p1, p2, p3}, LO3/r;->b(Lz3/r;Lz3/r;)LI3/f;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    iget-object v0, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p3}, LK3/Q;->v0(Lz3/r;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    iget v2, p4, LI3/f;->e:I

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const v0, 0x8000

    .line 24
    .line 25
    .line 26
    or-int/2addr v2, v0

    .line 27
    :cond_1
    const-string v0, "OMX.google.raw.decoder"

    .line 28
    .line 29
    iget-object v3, p1, LO3/r;->a:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget p0, p0, LK3/Q;->o1:I

    .line 35
    .line 36
    iget v0, p3, Lz3/r;->p:I

    .line 37
    .line 38
    if-le v0, p0, :cond_2

    .line 39
    .line 40
    or-int/lit8 v2, v2, 0x40

    .line 41
    .line 42
    :cond_2
    move v8, v2

    .line 43
    new-instance v3, LI3/f;

    .line 44
    .line 45
    if-eqz v8, :cond_3

    .line 46
    .line 47
    :goto_1
    move v7, v1

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    iget v1, p4, LI3/f;->d:I

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :goto_2
    iget-object v4, p1, LO3/r;->a:Ljava/lang/String;

    .line 53
    .line 54
    move-object v5, p2

    .line 55
    move-object v6, p3

    .line 56
    invoke-direct/range {v3 .. v8}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 57
    .line 58
    .line 59
    return-object v3
.end method

.method public final B0()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, LK3/Q;->isEnded()Z

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, LK3/Q;->m1:LK3/M;

    .line 7
    .line 8
    invoke-virtual {v1}, LK3/M;->n()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const-wide/high16 v3, -0x8000000000000000L

    .line 13
    .line 14
    if-eqz v2, :cond_7

    .line 15
    .line 16
    iget-boolean v2, v1, LK3/M;->F:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_3

    .line 21
    .line 22
    :cond_0
    iget-object v2, v1, LK3/M;->t:LK3/h;

    .line 23
    .line 24
    invoke-interface {v2}, LK3/h;->getPositionUs()J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    iget-object v2, v1, LK3/M;->p:LK3/M$d;

    .line 29
    .line 30
    invoke-virtual {v1}, LK3/M;->j()J

    .line 31
    .line 32
    .line 33
    move-result-wide v7

    .line 34
    iget-object v2, v2, LK3/M$d;->e:LK3/i$f;

    .line 35
    .line 36
    iget v2, v2, LK3/i$f;->b:I

    .line 37
    .line 38
    invoke-static {v2, v7, v8}, LC3/d0;->T(IJ)J

    .line 39
    .line 40
    .line 41
    move-result-wide v7

    .line 42
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    :goto_0
    iget-object v2, v1, LK3/M;->h:Ljava/util/ArrayDeque;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    check-cast v7, LK3/M$f;

    .line 59
    .line 60
    iget-wide v7, v7, LK3/M$f;->c:J

    .line 61
    .line 62
    cmp-long v7, v5, v7

    .line 63
    .line 64
    if-ltz v7, :cond_1

    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, LK3/M$f;

    .line 71
    .line 72
    iput-object v2, v1, LK3/M;->w:LK3/M$f;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    iget-object v7, v1, LK3/M;->w:LK3/M$f;

    .line 76
    .line 77
    iget-wide v8, v7, LK3/M$f;->c:J

    .line 78
    .line 79
    sub-long v10, v5, v8

    .line 80
    .line 81
    iget-object v5, v7, LK3/M$f;->a:Lz3/E;

    .line 82
    .line 83
    iget v5, v5, Lz3/E;->a:F

    .line 84
    .line 85
    invoke-static {v10, v11, v5}, LC3/d0;->y(JF)J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    iget-object v7, v1, LK3/M;->b:LK3/M$e;

    .line 94
    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    iget-object v2, v7, LK3/M$e;->c:LA3/o;

    .line 98
    .line 99
    invoke-virtual {v2}, LA3/o;->isActive()Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_4

    .line 104
    .line 105
    iget-wide v8, v2, LA3/o;->n:J

    .line 106
    .line 107
    const-wide/16 v12, 0x400

    .line 108
    .line 109
    cmp-long v8, v8, v12

    .line 110
    .line 111
    if-ltz v8, :cond_3

    .line 112
    .line 113
    iget-wide v8, v2, LA3/o;->m:J

    .line 114
    .line 115
    iget-object v12, v2, LA3/o;->j:LA3/n;

    .line 116
    .line 117
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    iget v13, v12, LA3/n;->j:I

    .line 121
    .line 122
    iget v14, v12, LA3/n;->b:I

    .line 123
    .line 124
    mul-int/2addr v13, v14

    .line 125
    iget-object v12, v12, LA3/n;->i:LA3/n$b;

    .line 126
    .line 127
    invoke-interface {v12}, LA3/n$b;->q()I

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    mul-int/2addr v12, v13

    .line 132
    int-to-long v12, v12

    .line 133
    sub-long v12, v8, v12

    .line 134
    .line 135
    iget-object v8, v2, LA3/o;->h:LA3/l$a;

    .line 136
    .line 137
    iget v8, v8, LA3/l$a;->a:I

    .line 138
    .line 139
    iget-object v9, v2, LA3/o;->g:LA3/l$a;

    .line 140
    .line 141
    iget v9, v9, LA3/l$a;->a:I

    .line 142
    .line 143
    if-ne v8, v9, :cond_2

    .line 144
    .line 145
    iget-wide v14, v2, LA3/o;->n:J

    .line 146
    .line 147
    sget-object v16, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 148
    .line 149
    invoke-static/range {v10 .. v16}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 150
    .line 151
    .line 152
    move-result-wide v10

    .line 153
    goto :goto_1

    .line 154
    :cond_2
    int-to-long v14, v8

    .line 155
    mul-long/2addr v12, v14

    .line 156
    iget-wide v14, v2, LA3/o;->n:J

    .line 157
    .line 158
    int-to-long v8, v9

    .line 159
    mul-long/2addr v14, v8

    .line 160
    sget-object v16, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 161
    .line 162
    invoke-static/range {v10 .. v16}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 163
    .line 164
    .line 165
    move-result-wide v10

    .line 166
    goto :goto_1

    .line 167
    :cond_3
    iget v2, v2, LA3/o;->c:F

    .line 168
    .line 169
    float-to-double v8, v2

    .line 170
    long-to-double v10, v10

    .line 171
    mul-double/2addr v8, v10

    .line 172
    double-to-long v10, v8

    .line 173
    :cond_4
    :goto_1
    iget-object v2, v1, LK3/M;->w:LK3/M$f;

    .line 174
    .line 175
    iget-wide v8, v2, LK3/M$f;->b:J

    .line 176
    .line 177
    add-long/2addr v8, v10

    .line 178
    sub-long/2addr v10, v5

    .line 179
    iput-wide v10, v2, LK3/M$f;->d:J

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_5
    iget-object v2, v1, LK3/M;->w:LK3/M$f;

    .line 183
    .line 184
    iget-wide v8, v2, LK3/M$f;->b:J

    .line 185
    .line 186
    add-long/2addr v8, v5

    .line 187
    iget-wide v5, v2, LK3/M$f;->d:J

    .line 188
    .line 189
    add-long/2addr v8, v5

    .line 190
    :goto_2
    iget-object v2, v7, LK3/M$e;->b:LK3/T;

    .line 191
    .line 192
    iget-wide v5, v2, LK3/T;->q:J

    .line 193
    .line 194
    iget-object v2, v1, LK3/M;->p:LK3/M$d;

    .line 195
    .line 196
    iget-object v2, v2, LK3/M$d;->e:LK3/i$f;

    .line 197
    .line 198
    iget v2, v2, LK3/i$f;->b:I

    .line 199
    .line 200
    invoke-static {v2, v5, v6}, LC3/d0;->T(IJ)J

    .line 201
    .line 202
    .line 203
    move-result-wide v10

    .line 204
    add-long/2addr v10, v8

    .line 205
    iget-wide v7, v1, LK3/M;->Z:J

    .line 206
    .line 207
    cmp-long v2, v5, v7

    .line 208
    .line 209
    if-lez v2, :cond_8

    .line 210
    .line 211
    iget-object v2, v1, LK3/M;->p:LK3/M$d;

    .line 212
    .line 213
    sub-long v7, v5, v7

    .line 214
    .line 215
    iget-object v2, v2, LK3/M$d;->e:LK3/i$f;

    .line 216
    .line 217
    iget v2, v2, LK3/i$f;->b:I

    .line 218
    .line 219
    invoke-static {v2, v7, v8}, LC3/d0;->T(IJ)J

    .line 220
    .line 221
    .line 222
    move-result-wide v7

    .line 223
    iput-wide v5, v1, LK3/M;->Z:J

    .line 224
    .line 225
    iget-wide v5, v1, LK3/M;->a0:J

    .line 226
    .line 227
    add-long/2addr v5, v7

    .line 228
    iput-wide v5, v1, LK3/M;->a0:J

    .line 229
    .line 230
    iget-object v2, v1, LK3/M;->b0:Landroid/os/Handler;

    .line 231
    .line 232
    if-nez v2, :cond_6

    .line 233
    .line 234
    new-instance v2, Landroid/os/Handler;

    .line 235
    .line 236
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    invoke-direct {v2, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 241
    .line 242
    .line 243
    iput-object v2, v1, LK3/M;->b0:Landroid/os/Handler;

    .line 244
    .line 245
    :cond_6
    iget-object v2, v1, LK3/M;->b0:Landroid/os/Handler;

    .line 246
    .line 247
    const/4 v5, 0x0

    .line 248
    invoke-virtual {v2, v5}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    iget-object v2, v1, LK3/M;->b0:Landroid/os/Handler;

    .line 252
    .line 253
    new-instance v5, LK3/L;

    .line 254
    .line 255
    const/4 v6, 0x0

    .line 256
    invoke-direct {v5, v1, v6}, LK3/L;-><init>(Ljava/lang/Object;I)V

    .line 257
    .line 258
    .line 259
    const-wide/16 v6, 0x64

    .line 260
    .line 261
    invoke-virtual {v2, v5, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 262
    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_7
    :goto_3
    move-wide v10, v3

    .line 266
    :cond_8
    :goto_4
    cmp-long v1, v10, v3

    .line 267
    .line 268
    if-eqz v1, :cond_a

    .line 269
    .line 270
    iget-boolean v1, v0, LK3/Q;->t1:Z

    .line 271
    .line 272
    if-eqz v1, :cond_9

    .line 273
    .line 274
    goto :goto_5

    .line 275
    :cond_9
    iget-wide v1, v0, LK3/Q;->s1:J

    .line 276
    .line 277
    invoke-static {v1, v2, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 278
    .line 279
    .line 280
    move-result-wide v10

    .line 281
    :goto_5
    iput-wide v10, v0, LK3/Q;->s1:J

    .line 282
    .line 283
    const/4 v1, 0x0

    .line 284
    iput-boolean v1, v0, LK3/Q;->t1:Z

    .line 285
    .line 286
    :cond_a
    return-void
.end method

.method public final L(FLz3/r;[Lz3/r;)F
    .locals 3

    .line 1
    array-length p0, p3

    .line 2
    const/4 p2, -0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    move v1, p2

    .line 5
    :goto_0
    if-ge v0, p0, :cond_1

    .line 6
    .line 7
    aget-object v2, p3, v0

    .line 8
    .line 9
    iget v2, v2, Lz3/r;->H:I

    .line 10
    .line 11
    if-eq v2, p2, :cond_0

    .line 12
    .line 13
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-ne v1, p2, :cond_2

    .line 21
    .line 22
    const/high16 p0, -0x40800000    # -1.0f

    .line 23
    .line 24
    return p0

    .line 25
    :cond_2
    int-to-float p0, v1

    .line 26
    mul-float/2addr p0, p1

    .line 27
    return p0
.end method

.method public final M(LI/W;Lz3/r;Z)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation

    .line 1
    iget-object v0, p2, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, LK3/Q;->m1:LK3/M;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, LK3/M;->h(Lz3/r;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const-string v0, "audio/raw"

    .line 18
    .line 19
    invoke-static {v0, v1, v1}, LO3/y;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LO3/r;

    .line 36
    .line 37
    :goto_0
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-static {v0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {p1, p2, p3, v1}, LO3/y;->g(LI/W;Lz3/r;ZZ)LUf/l0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    sget-object p3, LO3/y;->a:Ljava/util/HashMap;

    .line 49
    .line 50
    new-instance p3, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, LO3/w;

    .line 56
    .line 57
    iget-object p0, p0, LK3/Q;->k1:Landroid/content/Context;

    .line 58
    .line 59
    invoke-direct {p1, p0, p2}, LO3/w;-><init>(Landroid/content/Context;Lz3/r;)V

    .line 60
    .line 61
    .line 62
    new-instance p0, LO3/x;

    .line 63
    .line 64
    invoke-direct {p0, p1}, LO3/x;-><init>(LO3/y$d;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p3, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 68
    .line 69
    .line 70
    return-object p3
.end method

.method public final N(JJZ)J
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LK3/Q;->m1:LK3/M;

    .line 4
    .line 5
    invoke-virtual {v1}, LK3/M;->l()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget-wide v7, v0, LK3/Q;->z1:J

    .line 19
    .line 20
    cmp-long v2, v7, v5

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    move v2, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, v3

    .line 27
    :goto_0
    iget-boolean v7, v0, LK3/Q;->y1:Z

    .line 28
    .line 29
    const-wide/16 v8, 0x2710

    .line 30
    .line 31
    if-nez v7, :cond_2

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    iget-boolean v0, v0, LO3/u;->V0:Z

    .line 36
    .line 37
    if-eqz v0, :cond_8

    .line 38
    .line 39
    :cond_1
    const-wide/32 v0, 0xf4240

    .line 40
    .line 41
    .line 42
    return-wide v0

    .line 43
    :cond_2
    invoke-virtual {v1}, LK3/M;->n()Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-nez v7, :cond_3

    .line 48
    .line 49
    move-wide v3, v5

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-object v7, v1, LK3/M;->p:LK3/M$d;

    .line 52
    .line 53
    invoke-static {v7}, LK3/M$d;->a(LK3/M$d;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_4

    .line 58
    .line 59
    iget-object v3, v1, LK3/M;->p:LK3/M$d;

    .line 60
    .line 61
    iget-object v4, v1, LK3/M;->t:LK3/h;

    .line 62
    .line 63
    invoke-interface {v4}, LK3/h;->i()J

    .line 64
    .line 65
    .line 66
    move-result-wide v10

    .line 67
    iget-object v3, v3, LK3/M$d;->e:LK3/i$f;

    .line 68
    .line 69
    iget v3, v3, LK3/i$f;->b:I

    .line 70
    .line 71
    invoke-static {v3, v10, v11}, LC3/d0;->T(IJ)J

    .line 72
    .line 73
    .line 74
    move-result-wide v3

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    iget-object v7, v1, LK3/M;->t:LK3/h;

    .line 77
    .line 78
    invoke-interface {v7}, LK3/h;->i()J

    .line 79
    .line 80
    .line 81
    move-result-wide v10

    .line 82
    iget-object v7, v1, LK3/M;->p:LK3/M$d;

    .line 83
    .line 84
    iget-object v7, v7, LK3/M$d;->e:LK3/i$f;

    .line 85
    .line 86
    iget v7, v7, LK3/i$f;->a:I

    .line 87
    .line 88
    invoke-static {v7}, LZ3/q;->b(I)I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    const v12, -0x7fffffff

    .line 93
    .line 94
    .line 95
    if-eq v7, v12, :cond_5

    .line 96
    .line 97
    move v3, v4

    .line 98
    :cond_5
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 99
    .line 100
    .line 101
    int-to-long v14, v7

    .line 102
    sget-object v16, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 103
    .line 104
    const-wide/32 v12, 0xf4240

    .line 105
    .line 106
    .line 107
    invoke-static/range {v10 .. v16}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 108
    .line 109
    .line 110
    move-result-wide v3

    .line 111
    :goto_1
    iget-boolean v7, v0, LK3/Q;->w1:Z

    .line 112
    .line 113
    if-eqz v7, :cond_8

    .line 114
    .line 115
    if-eqz v2, :cond_8

    .line 116
    .line 117
    cmp-long v2, v3, v5

    .line 118
    .line 119
    if-nez v2, :cond_6

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_6
    iget-wide v5, v0, LK3/Q;->z1:J

    .line 123
    .line 124
    sub-long v5, v5, p1

    .line 125
    .line 126
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 127
    .line 128
    .line 129
    move-result-wide v2

    .line 130
    long-to-float v0, v2

    .line 131
    iget-object v1, v1, LK3/M;->x:Lz3/E;

    .line 132
    .line 133
    if-eqz v1, :cond_7

    .line 134
    .line 135
    iget v1, v1, Lz3/E;->a:F

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 139
    .line 140
    :goto_2
    div-float/2addr v0, v1

    .line 141
    const/high16 v1, 0x40000000    # 2.0f

    .line 142
    .line 143
    div-float/2addr v0, v1

    .line 144
    float-to-long v0, v0

    .line 145
    invoke-static {v8, v9, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 146
    .line 147
    .line 148
    move-result-wide v0

    .line 149
    return-wide v0

    .line 150
    :cond_8
    :goto_3
    return-wide v8
.end method

.method public final P(LO3/r;Lz3/r;Landroid/media/MediaCrypto;F)LO3/o$a;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v2, p4

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    iget-object v5, v0, Landroidx/media3/exoplayer/a;->k:[Lz3/r;

    .line 11
    .line 12
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const-string v6, "OMX.google.raw.decoder"

    .line 16
    .line 17
    iget-object v7, v1, LO3/r;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget v8, v3, Lz3/r;->p:I

    .line 23
    .line 24
    array-length v9, v5

    .line 25
    const/4 v10, 0x0

    .line 26
    if-ne v9, v4, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    array-length v9, v5

    .line 30
    move v11, v10

    .line 31
    :goto_0
    if-ge v11, v9, :cond_2

    .line 32
    .line 33
    aget-object v12, v5, v11

    .line 34
    .line 35
    invoke-virtual {v1, v3, v12}, LO3/r;->b(Lz3/r;Lz3/r;)LI3/f;

    .line 36
    .line 37
    .line 38
    move-result-object v13

    .line 39
    iget v13, v13, LI3/f;->d:I

    .line 40
    .line 41
    if-eqz v13, :cond_1

    .line 42
    .line 43
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget v12, v12, Lz3/r;->p:I

    .line 47
    .line 48
    invoke-static {v8, v12}, Ljava/lang/Math;->max(II)I

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    :cond_1
    add-int/2addr v11, v4

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    :goto_1
    iput v8, v0, LK3/Q;->o1:I

    .line 55
    .line 56
    const-string v5, "OMX.google.opus.decoder"

    .line 57
    .line 58
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-nez v5, :cond_4

    .line 63
    .line 64
    const-string v5, "c2.android.opus.decoder"

    .line 65
    .line 66
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-nez v5, :cond_4

    .line 71
    .line 72
    const-string v5, "OMX.google.vorbis.decoder"

    .line 73
    .line 74
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_4

    .line 79
    .line 80
    const-string v5, "c2.android.vorbis.decoder"

    .line 81
    .line 82
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_3

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    move v4, v10

    .line 90
    :cond_4
    :goto_2
    iput-boolean v4, v0, LK3/Q;->p1:Z

    .line 91
    .line 92
    iget v4, v0, LK3/Q;->o1:I

    .line 93
    .line 94
    new-instance v5, Landroid/media/MediaFormat;

    .line 95
    .line 96
    invoke-direct {v5}, Landroid/media/MediaFormat;-><init>()V

    .line 97
    .line 98
    .line 99
    iget-object v6, v1, LO3/r;->c:Ljava/lang/String;

    .line 100
    .line 101
    const-string v7, "mime"

    .line 102
    .line 103
    invoke-virtual {v5, v7, v6}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string v6, "channel-count"

    .line 107
    .line 108
    iget v7, v3, Lz3/r;->G:I

    .line 109
    .line 110
    invoke-virtual {v5, v6, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 111
    .line 112
    .line 113
    const-string v6, "sample-rate"

    .line 114
    .line 115
    iget v8, v3, Lz3/r;->H:I

    .line 116
    .line 117
    invoke-virtual {v5, v6, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    iget-object v6, v3, Lz3/r;->r:Ljava/util/List;

    .line 121
    .line 122
    invoke-static {v5, v6}, LC3/A;->b(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 123
    .line 124
    .line 125
    const-string v6, "max-input-size"

    .line 126
    .line 127
    invoke-static {v5, v6, v4}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    const-string v4, "priority"

    .line 131
    .line 132
    invoke-virtual {v5, v4, v10}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    const/high16 v4, -0x40800000    # -1.0f

    .line 136
    .line 137
    cmpl-float v4, v2, v4

    .line 138
    .line 139
    if-eqz v4, :cond_5

    .line 140
    .line 141
    const-string v4, "operating-rate"

    .line 142
    .line 143
    invoke-virtual {v5, v4, v2}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 144
    .line 145
    .line 146
    :cond_5
    const-string v2, "audio/ac4"

    .line 147
    .line 148
    iget-object v4, v3, Lz3/r;->o:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-eqz v2, :cond_6

    .line 155
    .line 156
    invoke-static {v3}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    if-eqz v2, :cond_6

    .line 161
    .line 162
    iget-object v6, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v6, Ljava/lang/Integer;

    .line 165
    .line 166
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    const-string v9, "profile"

    .line 171
    .line 172
    invoke-static {v5, v9, v6}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v2, Ljava/lang/Integer;

    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    const-string v6, "level"

    .line 184
    .line 185
    invoke-static {v5, v6, v2}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 186
    .line 187
    .line 188
    :cond_6
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 189
    .line 190
    new-instance v6, Lz3/r$a;

    .line 191
    .line 192
    invoke-direct {v6}, Lz3/r$a;-><init>()V

    .line 193
    .line 194
    .line 195
    const-string v9, "audio/raw"

    .line 196
    .line 197
    invoke-static {v9}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    iput-object v11, v6, Lz3/r$a;->n:Ljava/lang/String;

    .line 202
    .line 203
    iput v7, v6, Lz3/r$a;->F:I

    .line 204
    .line 205
    iput v8, v6, Lz3/r$a;->G:I

    .line 206
    .line 207
    const/4 v7, 0x4

    .line 208
    iput v7, v6, Lz3/r$a;->H:I

    .line 209
    .line 210
    new-instance v8, Lz3/r;

    .line 211
    .line 212
    invoke-direct {v8, v6}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 213
    .line 214
    .line 215
    iget-object v6, v0, LK3/Q;->m1:LK3/M;

    .line 216
    .line 217
    invoke-virtual {v6, v8}, LK3/M;->h(Lz3/r;)I

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    const/4 v11, 0x2

    .line 222
    if-ne v8, v11, :cond_7

    .line 223
    .line 224
    const-string v8, "pcm-encoding"

    .line 225
    .line 226
    invoke-virtual {v5, v8, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 227
    .line 228
    .line 229
    :cond_7
    const/16 v7, 0x20

    .line 230
    .line 231
    const-string v8, "max-output-channel-count"

    .line 232
    .line 233
    if-lt v2, v7, :cond_8

    .line 234
    .line 235
    const/16 v7, 0x63

    .line 236
    .line 237
    invoke-virtual {v5, v8, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 238
    .line 239
    .line 240
    :cond_8
    const/16 v7, 0x23

    .line 241
    .line 242
    if-lt v2, v7, :cond_9

    .line 243
    .line 244
    iget v2, v0, LK3/Q;->x1:I

    .line 245
    .line 246
    neg-int v2, v2

    .line 247
    invoke-static {v10, v2}, Ljava/lang/Math;->max(II)I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    const-string v7, "importance"

    .line 252
    .line 253
    invoke-virtual {v5, v7, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 254
    .line 255
    .line 256
    :cond_9
    const-string v2, "audio/iamf"

    .line 257
    .line 258
    invoke-static {v4, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    const/4 v7, 0x0

    .line 263
    if-eqz v2, :cond_12

    .line 264
    .line 265
    iget-object v2, v6, LK3/M;->r:LK3/i;

    .line 266
    .line 267
    instance-of v6, v2, LK3/E;

    .line 268
    .line 269
    if-eqz v6, :cond_a

    .line 270
    .line 271
    check-cast v2, LK3/E;

    .line 272
    .line 273
    iget-object v2, v2, LK3/E;->h:LK3/a;

    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_a
    move-object v2, v7

    .line 277
    :goto_3
    const/16 v6, 0xc

    .line 278
    .line 279
    const-string v12, "channel-mask"

    .line 280
    .line 281
    if-nez v2, :cond_b

    .line 282
    .line 283
    const-string v2, "AudioCapabilities from the AudioSink are null, using default stereo output layout."

    .line 284
    .line 285
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v5, v12, v6}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v5, v8, v11}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 292
    .line 293
    .line 294
    goto :goto_6

    .line 295
    :cond_b
    sget-object v11, LK3/P;->a:LUf/L;

    .line 296
    .line 297
    iget-object v11, v2, LK3/a;->d:LUf/E;

    .line 298
    .line 299
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v11

    .line 303
    :cond_c
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v13

    .line 307
    if-eqz v13, :cond_d

    .line 308
    .line 309
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v13

    .line 313
    check-cast v13, Ljava/lang/Integer;

    .line 314
    .line 315
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 316
    .line 317
    .line 318
    move-result v14

    .line 319
    sget-object v15, LK3/P;->a:LUf/L;

    .line 320
    .line 321
    invoke-virtual {v15, v13}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v13

    .line 325
    if-eqz v13, :cond_c

    .line 326
    .line 327
    goto :goto_4

    .line 328
    :cond_d
    move v14, v10

    .line 329
    :goto_4
    if-eqz v14, :cond_e

    .line 330
    .line 331
    move v6, v14

    .line 332
    goto :goto_5

    .line 333
    :cond_e
    iget-object v2, v2, LK3/a;->c:LUf/E;

    .line 334
    .line 335
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 340
    .line 341
    .line 342
    move-result v11

    .line 343
    if-eqz v11, :cond_10

    .line 344
    .line 345
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    check-cast v11, Ljava/lang/Integer;

    .line 350
    .line 351
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 352
    .line 353
    .line 354
    move-result v13

    .line 355
    sget-object v14, LK3/P;->a:LUf/L;

    .line 356
    .line 357
    invoke-virtual {v14, v11}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v11

    .line 361
    if-eqz v11, :cond_f

    .line 362
    .line 363
    move v10, v13

    .line 364
    :cond_10
    if-eqz v10, :cond_11

    .line 365
    .line 366
    move v6, v10

    .line 367
    :cond_11
    :goto_5
    invoke-static {v6}, Ljava/lang/Integer;->bitCount(I)I

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    invoke-virtual {v5, v12, v6}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v5, v8, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 375
    .line 376
    .line 377
    :cond_12
    :goto_6
    invoke-virtual {v0, v5}, LO3/u;->z(Landroid/media/MediaFormat;)V

    .line 378
    .line 379
    .line 380
    iget-object v2, v1, LO3/r;->b:Ljava/lang/String;

    .line 381
    .line 382
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-eqz v2, :cond_13

    .line 387
    .line 388
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    if-nez v2, :cond_13

    .line 393
    .line 394
    move-object v7, v3

    .line 395
    :cond_13
    iput-object v7, v0, LK3/Q;->r1:Lz3/r;

    .line 396
    .line 397
    new-instance v2, LO3/o$a;

    .line 398
    .line 399
    const/4 v4, 0x0

    .line 400
    iget-object v6, v0, LK3/Q;->n1:LO3/n;

    .line 401
    .line 402
    move-object v0, v2

    .line 403
    move-object v2, v5

    .line 404
    move-object/from16 v5, p3

    .line 405
    .line 406
    invoke-direct/range {v0 .. v6}, LO3/o$a;-><init>(LO3/r;Landroid/media/MediaFormat;Lz3/r;Landroid/view/Surface;Landroid/media/MediaCrypto;LO3/n;)V

    .line 407
    .line 408
    .line 409
    return-object v0
.end method

.method public final Q(LH3/f;)V
    .locals 4

    .line 1
    iget-object v0, p1, LH3/f;->b:Lz3/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 6
    .line 7
    const-string v1, "audio/opus"

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, LO3/u;->J0:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p1, LH3/f;->g:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object p1, p1, LH3/f;->b:Lz3/r;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v2, 0x8

    .line 34
    .line 35
    if-ne v1, v2, :cond_0

    .line 36
    .line 37
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    const-wide/32 v2, 0xbb80

    .line 48
    .line 49
    .line 50
    mul-long/2addr v0, v2

    .line 51
    const-wide/32 v2, 0x3b9aca00

    .line 52
    .line 53
    .line 54
    div-long/2addr v0, v2

    .line 55
    long-to-int v0, v0

    .line 56
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 57
    .line 58
    iget-object v1, p0, LK3/M;->t:LK3/h;

    .line 59
    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    invoke-interface {v1}, LK3/h;->g()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_0

    .line 67
    .line 68
    iget-object v1, p0, LK3/M;->p:LK3/M$d;

    .line 69
    .line 70
    if-eqz v1, :cond_0

    .line 71
    .line 72
    iget-object v1, v1, LK3/M$d;->e:LK3/i$f;

    .line 73
    .line 74
    iget-boolean v1, v1, LK3/i$f;->k:Z

    .line 75
    .line 76
    if-eqz v1, :cond_0

    .line 77
    .line 78
    iget-object p0, p0, LK3/M;->t:LK3/h;

    .line 79
    .line 80
    iget p1, p1, Lz3/r;->J:I

    .line 81
    .line 82
    invoke-interface {p0, p1, v0}, LK3/h;->f(II)V

    .line 83
    .line 84
    .line 85
    :cond_0
    return-void
.end method

.method public final W(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const-string v0, "Audio codec error"

    .line 2
    .line 3
    invoke-static {v0, p1}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK3/Q;->l1:LK3/q;

    .line 7
    .line 8
    iget-object v0, p0, LK3/q;->a:Landroid/os/Handler;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v1, LJ4/D1;

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-direct {v1, p0, v2, p1}, LJ4/D1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final X(Ljava/lang/String;JJ)V
    .locals 7

    .line 1
    iget-object v1, p0, LK3/Q;->l1:LK3/q;

    .line 2
    .line 3
    iget-object p0, v1, LK3/q;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance v0, LK3/m;

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    move-wide v3, p2

    .line 11
    move-wide v5, p4

    .line 12
    invoke-direct/range {v0 .. v6}, LK3/m;-><init>(LK3/q;Ljava/lang/String;JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final Y(LI3/b;)V
    .locals 3

    .line 1
    iget-object p0, p0, LK3/Q;->l1:LK3/q;

    .line 2
    .line 3
    iget-object v0, p0, LK3/q;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LJ4/P1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, p0, v2, p1}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final Z(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object p0, p0, LK3/Q;->l1:LK3/q;

    .line 2
    .line 3
    iget-object v0, p0, LK3/q;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LC3/f0;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, p0, v2, p1}, LC3/f0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final a0(LI3/b0;)LI3/f;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p1, LI3/b0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz3/r;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, LK3/Q;->q1:Lz3/r;

    .line 9
    .line 10
    invoke-super {p0, p1}, LO3/u;->a0(LI3/b0;)LI3/f;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, LK3/Q;->l1:LK3/q;

    .line 15
    .line 16
    iget-object v1, p0, LK3/q;->a:Landroid/os/Handler;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v2, LJ4/N1;

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-direct {v2, p0, v0, p1, v3}, LJ4/N1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-object p1
.end method

.method public final b(Lz3/E;)V
    .locals 6

    .line 1
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    invoke-virtual {p0}, LK3/M;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, LK3/M;->x:Lz3/E;

    .line 10
    .line 11
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LK3/M;->t:LK3/h;

    .line 18
    .line 19
    iget-object v0, p0, LK3/M;->x:Lz3/E;

    .line 20
    .line 21
    invoke-interface {p1, v0}, LK3/h;->b(Lz3/E;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LK3/M;->t:LK3/h;

    .line 25
    .line 26
    invoke-interface {p1}, LK3/h;->getPlaybackParameters()Lz3/E;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LK3/M;->x:Lz3/E;

    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :cond_1
    new-instance v1, Lz3/E;

    .line 34
    .line 35
    iget v0, p1, Lz3/E;->a:F

    .line 36
    .line 37
    const v2, 0x3dcccccd    # 0.1f

    .line 38
    .line 39
    .line 40
    const/high16 v3, 0x41000000    # 8.0f

    .line 41
    .line 42
    invoke-static {v0, v2, v3}, LC3/d0;->i(FFF)F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget p1, p1, Lz3/E;->b:F

    .line 47
    .line 48
    invoke-static {p1, v2, v3}, LC3/d0;->i(FFF)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-direct {v1, v0, p1}, Lz3/E;-><init>(FF)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, LK3/M;->x:Lz3/E;

    .line 56
    .line 57
    new-instance v0, LK3/M$f;

    .line 58
    .line 59
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    invoke-direct/range {v0 .. v5}, LK3/M$f;-><init>(Lz3/E;JJ)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    iput-object v0, p0, LK3/M;->v:LK3/M$f;

    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    iput-object v0, p0, LK3/M;->w:LK3/M$f;

    .line 82
    .line 83
    return-void
.end method

.method public final b0(Lz3/r;Landroid/media/MediaFormat;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x6

    .line 6
    const/4 v4, 0x5

    .line 7
    const/4 v5, 0x3

    .line 8
    const/4 v6, 0x1

    .line 9
    const/4 v7, 0x2

    .line 10
    iget-object v8, p0, LK3/Q;->r1:Lz3/r;

    .line 11
    .line 12
    const/4 v9, 0x0

    .line 13
    const/4 v10, 0x0

    .line 14
    if-eqz v8, :cond_0

    .line 15
    .line 16
    move-object p1, v8

    .line 17
    goto/16 :goto_1

    .line 18
    .line 19
    :cond_0
    iget-object v8, p0, LO3/u;->p0:LO3/o;

    .line 20
    .line 21
    if-nez v8, :cond_1

    .line 22
    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object v8, p1, Lz3/r;->o:Ljava/lang/String;

    .line 29
    .line 30
    const-string v11, "audio/raw"

    .line 31
    .line 32
    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    if-eqz v8, :cond_2

    .line 37
    .line 38
    iget v8, p1, Lz3/r;->I:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const-string v8, "pcm-encoding"

    .line 42
    .line 43
    invoke-virtual {p2, v8}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v12

    .line 47
    if-eqz v12, :cond_3

    .line 48
    .line 49
    invoke-virtual {p2, v8}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const-string v8, "v-bits-per-sample"

    .line 55
    .line 56
    invoke-virtual {p2, v8}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    if-eqz v12, :cond_4

    .line 61
    .line 62
    invoke-virtual {p2, v8}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    sget-object v12, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 67
    .line 68
    invoke-static {v8, v12}, LC3/d0;->A(ILjava/nio/ByteOrder;)I

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    move v8, v7

    .line 74
    :goto_0
    new-instance v12, Lz3/r$a;

    .line 75
    .line 76
    invoke-direct {v12}, Lz3/r$a;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    iput-object v11, v12, Lz3/r$a;->n:Ljava/lang/String;

    .line 84
    .line 85
    iput v8, v12, Lz3/r$a;->H:I

    .line 86
    .line 87
    iget v8, p1, Lz3/r;->J:I

    .line 88
    .line 89
    iput v8, v12, Lz3/r$a;->I:I

    .line 90
    .line 91
    iget v8, p1, Lz3/r;->K:I

    .line 92
    .line 93
    iput v8, v12, Lz3/r$a;->J:I

    .line 94
    .line 95
    iget-object v8, p1, Lz3/r;->l:Lz3/z;

    .line 96
    .line 97
    iput-object v8, v12, Lz3/r$a;->k:Lz3/z;

    .line 98
    .line 99
    iget-object v8, p1, Lz3/r;->a:Ljava/lang/String;

    .line 100
    .line 101
    iput-object v8, v12, Lz3/r$a;->a:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v8, p1, Lz3/r;->b:Ljava/lang/String;

    .line 104
    .line 105
    iput-object v8, v12, Lz3/r$a;->b:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v8, p1, Lz3/r;->c:LUf/E;

    .line 108
    .line 109
    invoke-static {v8}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    iput-object v8, v12, Lz3/r$a;->c:LUf/E;

    .line 114
    .line 115
    iget-object v8, p1, Lz3/r;->d:Ljava/lang/String;

    .line 116
    .line 117
    iput-object v8, v12, Lz3/r$a;->d:Ljava/lang/String;

    .line 118
    .line 119
    iget v8, p1, Lz3/r;->e:I

    .line 120
    .line 121
    iput v8, v12, Lz3/r$a;->e:I

    .line 122
    .line 123
    iget p1, p1, Lz3/r;->f:I

    .line 124
    .line 125
    iput p1, v12, Lz3/r$a;->f:I

    .line 126
    .line 127
    const-string p1, "channel-count"

    .line 128
    .line 129
    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    iput p1, v12, Lz3/r$a;->F:I

    .line 134
    .line 135
    const-string p1, "sample-rate"

    .line 136
    .line 137
    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    iput p1, v12, Lz3/r$a;->G:I

    .line 142
    .line 143
    new-instance p1, Lz3/r;

    .line 144
    .line 145
    invoke-direct {p1, v12}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 146
    .line 147
    .line 148
    iget-boolean p2, p0, LK3/Q;->p1:Z

    .line 149
    .line 150
    if-eqz p2, :cond_a

    .line 151
    .line 152
    iget p2, p1, Lz3/r;->G:I

    .line 153
    .line 154
    if-eq p2, v5, :cond_9

    .line 155
    .line 156
    if-eq p2, v4, :cond_8

    .line 157
    .line 158
    if-eq p2, v3, :cond_7

    .line 159
    .line 160
    if-eq p2, v1, :cond_6

    .line 161
    .line 162
    if-eq p2, v0, :cond_5

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_5
    new-array v10, v0, [I

    .line 166
    .line 167
    fill-array-data v10, :array_0

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_6
    new-array v10, v1, [I

    .line 172
    .line 173
    fill-array-data v10, :array_1

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_7
    new-array v10, v3, [I

    .line 178
    .line 179
    fill-array-data v10, :array_2

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_8
    filled-new-array {v9, v7, v6, v5, v2}, [I

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    goto :goto_1

    .line 188
    :cond_9
    filled-new-array {v9, v7, v6}, [I

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    :cond_a
    :goto_1
    :try_start_0
    iget-boolean p2, p0, LO3/u;->J0:Z
    :try_end_0
    .catch LK3/r; {:try_start_0 .. :try_end_0} :catch_0

    .line 193
    .line 194
    iget-object v0, p0, LK3/Q;->m1:LK3/M;

    .line 195
    .line 196
    if-eqz p2, :cond_b

    .line 197
    .line 198
    :try_start_1
    iget-object p2, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 199
    .line 200
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    iget p2, p2, LI3/w0;->a:I

    .line 204
    .line 205
    if-eqz p2, :cond_b

    .line 206
    .line 207
    iget-object p2, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 208
    .line 209
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    iget p2, p2, LI3/w0;->a:I

    .line 213
    .line 214
    iput p2, v0, LK3/M;->i:I

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :catch_0
    move-exception p1

    .line 218
    goto :goto_3

    .line 219
    :cond_b
    iput v9, v0, LK3/M;->i:I

    .line 220
    .line 221
    :goto_2
    invoke-virtual {v0, p1, v10}, LK3/M;->c(Lz3/r;[I)V
    :try_end_1
    .catch LK3/r; {:try_start_1 .. :try_end_1} :catch_0

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :goto_3
    iget-object p2, p1, LK3/r;->a:Lz3/r;

    .line 226
    .line 227
    const/16 v0, 0x1389

    .line 228
    .line 229
    invoke-virtual {p0, p1, p2, v9, v0}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    throw p0

    .line 234
    nop

    .line 235
    :array_0
    .array-data 4
        0x0
        0x2
        0x1
        0x7
        0x5
        0x6
        0x3
        0x4
    .end array-data

    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    :array_1
    .array-data 4
        0x0
        0x2
        0x1
        0x6
        0x5
        0x3
        0x4
    .end array-data

    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    :array_2
    .array-data 4
        0x0
        0x2
        0x1
        0x5
        0x3
        0x4
    .end array-data
.end method

.method public final c0(J)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 3
    .line 4
    iput-boolean v0, p0, LK3/M;->E:Z

    .line 5
    .line 6
    return-void
.end method

.method public final g()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LK3/Q;->v1:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, LK3/Q;->v1:Z

    .line 5
    .line 6
    return v0
.end method

.method public final getMediaClock()LI3/c0;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "MediaCodecAudioRenderer"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 0

    .line 1
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    iget-object p0, p0, LK3/M;->x:Lz3/E;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getPositionUs()J
    .locals 2

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LK3/Q;->B0()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-wide v0, p0, LK3/Q;->s1:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final h0(JJLO3/o;Ljava/nio/ByteBuffer;IIIJZZLz3/r;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, LK3/Q;->z1:J

    .line 10
    .line 11
    iget-object p1, p0, LK3/Q;->r1:Lz3/r;

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    and-int/lit8 p1, p8, 0x2

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-interface {p5, p7}, LO3/o;->j(I)V

    .line 24
    .line 25
    .line 26
    return p2

    .line 27
    :cond_0
    iget-object p1, p0, LK3/Q;->m1:LK3/M;

    .line 28
    .line 29
    if-eqz p12, :cond_2

    .line 30
    .line 31
    if-eqz p5, :cond_1

    .line 32
    .line 33
    invoke-interface {p5, p7}, LO3/o;->j(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 37
    .line 38
    iget p3, p0, LI3/e;->f:I

    .line 39
    .line 40
    add-int/2addr p3, p9

    .line 41
    iput p3, p0, LI3/e;->f:I

    .line 42
    .line 43
    iput-boolean p2, p1, LK3/M;->E:Z

    .line 44
    .line 45
    return p2

    .line 46
    :cond_2
    :try_start_0
    invoke-virtual {p1, p10, p11, p9, p6}, LK3/M;->k(JILjava/nio/ByteBuffer;)Z

    .line 47
    .line 48
    .line 49
    move-result p1
    :try_end_0
    .catch LK3/s; {:try_start_0 .. :try_end_0} :catch_1
    .catch LK3/u; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    if-eqz p5, :cond_3

    .line 53
    .line 54
    invoke-interface {p5, p7}, LO3/o;->j(I)V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 58
    .line 59
    iget p1, p0, LI3/e;->e:I

    .line 60
    .line 61
    add-int/2addr p1, p9

    .line 62
    iput p1, p0, LI3/e;->e:I

    .line 63
    .line 64
    return p2

    .line 65
    :cond_4
    iput-wide p10, p0, LK3/Q;->z1:J

    .line 66
    .line 67
    const/4 p0, 0x0

    .line 68
    return p0

    .line 69
    :catch_0
    move-exception p1

    .line 70
    iget-boolean p2, p0, LO3/u;->J0:Z

    .line 71
    .line 72
    if-eqz p2, :cond_5

    .line 73
    .line 74
    iget-object p2, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    iget p2, p2, LI3/w0;->a:I

    .line 80
    .line 81
    if-eqz p2, :cond_5

    .line 82
    .line 83
    const/16 p2, 0x138b

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    const/16 p2, 0x138a

    .line 87
    .line 88
    :goto_0
    iget-boolean p3, p1, LK3/u;->b:Z

    .line 89
    .line 90
    invoke-virtual {p0, p1, p14, p3, p2}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    throw p0

    .line 95
    :catch_1
    move-exception p1

    .line 96
    iget-object p2, p0, LK3/Q;->q1:Lz3/r;

    .line 97
    .line 98
    iget-boolean p3, p0, LO3/u;->J0:Z

    .line 99
    .line 100
    if-eqz p3, :cond_6

    .line 101
    .line 102
    iget-object p3, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 103
    .line 104
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget p3, p3, LI3/w0;->a:I

    .line 108
    .line 109
    if-eqz p3, :cond_6

    .line 110
    .line 111
    const/16 p3, 0x138c

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_6
    const/16 p3, 0x1389

    .line 115
    .line 116
    :goto_1
    iget-boolean p4, p1, LK3/s;->a:Z

    .line 117
    .line 118
    invoke-virtual {p0, p1, p2, p4, p3}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    throw p0
.end method

.method public final handleMessage(ILjava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, LK3/Q;->m1:LK3/M;

    .line 3
    .line 4
    if-eq p1, v0, :cond_16

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    if-eq p1, v0, :cond_13

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    if-eq p1, v0, :cond_10

    .line 11
    .line 12
    const/16 v0, 0xc

    .line 13
    .line 14
    if-eq p1, v0, :cond_f

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    const/16 v2, 0x10

    .line 18
    .line 19
    const/16 v3, 0x23

    .line 20
    .line 21
    if-eq p1, v2, :cond_d

    .line 22
    .line 23
    const/16 v2, 0x9

    .line 24
    .line 25
    if-eq p1, v2, :cond_a

    .line 26
    .line 27
    const/16 v2, 0xa

    .line 28
    .line 29
    if-eq p1, v2, :cond_6

    .line 30
    .line 31
    const/16 v0, 0x13

    .line 32
    .line 33
    if-eq p1, v0, :cond_3

    .line 34
    .line 35
    const/16 v0, 0x14

    .line 36
    .line 37
    if-eq p1, v0, :cond_0

    .line 38
    .line 39
    invoke-super {p0, p1, p2}, LO3/u;->handleMessage(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    check-cast p2, LK3/i;

    .line 47
    .line 48
    iget-object p0, v1, LK3/M;->r:LK3/i;

    .line 49
    .line 50
    invoke-virtual {p2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_1
    iget-object p0, v1, LK3/M;->r:LK3/i;

    .line 59
    .line 60
    invoke-interface {p0}, LK3/i;->release()V

    .line 61
    .line 62
    .line 63
    iput-object p2, v1, LK3/M;->r:LK3/i;

    .line 64
    .line 65
    iget-object p0, v1, LK3/M;->s:LK3/K;

    .line 66
    .line 67
    if-eqz p0, :cond_2

    .line 68
    .line 69
    invoke-interface {p2, p0}, LK3/i;->b(LK3/K;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    invoke-virtual {v1}, LK3/M;->q()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    check-cast p2, Ljava/lang/Integer;

    .line 80
    .line 81
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    const/4 p1, -0x1

    .line 89
    if-eqz p0, :cond_4

    .line 90
    .line 91
    if-eq p0, p1, :cond_4

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    move p0, p1

    .line 95
    :goto_0
    iget p1, v1, LK3/M;->U:I

    .line 96
    .line 97
    if-ne p1, p0, :cond_5

    .line 98
    .line 99
    goto/16 :goto_3

    .line 100
    .line 101
    :cond_5
    iput p0, v1, LK3/M;->U:I

    .line 102
    .line 103
    invoke-virtual {v1}, LK3/M;->q()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    check-cast p2, Ljava/lang/Integer;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    iget-boolean p2, v1, LK3/M;->R:Z

    .line 117
    .line 118
    if-eqz p2, :cond_7

    .line 119
    .line 120
    iget p2, v1, LK3/M;->Q:I

    .line 121
    .line 122
    if-ne p2, p1, :cond_9

    .line 123
    .line 124
    iput-boolean v0, v1, LK3/M;->R:Z

    .line 125
    .line 126
    :cond_7
    iget p2, v1, LK3/M;->Q:I

    .line 127
    .line 128
    if-eq p2, p1, :cond_9

    .line 129
    .line 130
    iput p1, v1, LK3/M;->Q:I

    .line 131
    .line 132
    if-eqz p1, :cond_8

    .line 133
    .line 134
    const/4 v0, 0x1

    .line 135
    :cond_8
    iput-boolean v0, v1, LK3/M;->P:Z

    .line 136
    .line 137
    invoke-virtual {v1}, LK3/M;->q()V

    .line 138
    .line 139
    .line 140
    :cond_9
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 141
    .line 142
    if-lt p2, v3, :cond_17

    .line 143
    .line 144
    iget-object p0, p0, LK3/Q;->n1:LO3/n;

    .line 145
    .line 146
    if-eqz p0, :cond_17

    .line 147
    .line 148
    invoke-virtual {p0, p1}, LO3/n;->b(I)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_a
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    check-cast p2, Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    iput-boolean p0, v1, LK3/M;->y:Z

    .line 162
    .line 163
    invoke-virtual {v1}, LK3/M;->t()Z

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    if-eqz p0, :cond_b

    .line 168
    .line 169
    sget-object p0, Lz3/E;->d:Lz3/E;

    .line 170
    .line 171
    :goto_1
    move-object v3, p0

    .line 172
    goto :goto_2

    .line 173
    :cond_b
    iget-object p0, v1, LK3/M;->x:Lz3/E;

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :goto_2
    new-instance v2, LK3/M$f;

    .line 177
    .line 178
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    invoke-direct/range {v2 .. v7}, LK3/M$f;-><init>(Lz3/E;JJ)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1}, LK3/M;->n()Z

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    if-eqz p0, :cond_c

    .line 196
    .line 197
    iput-object v2, v1, LK3/M;->v:LK3/M$f;

    .line 198
    .line 199
    return-void

    .line 200
    :cond_c
    iput-object v2, v1, LK3/M;->w:LK3/M$f;

    .line 201
    .line 202
    return-void

    .line 203
    :cond_d
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    check-cast p2, Ljava/lang/Integer;

    .line 207
    .line 208
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    iput p1, p0, LK3/Q;->x1:I

    .line 213
    .line 214
    iget-object p1, p0, LO3/u;->p0:LO3/o;

    .line 215
    .line 216
    if-nez p1, :cond_e

    .line 217
    .line 218
    goto/16 :goto_3

    .line 219
    .line 220
    :cond_e
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 221
    .line 222
    if-lt p2, v3, :cond_17

    .line 223
    .line 224
    new-instance p2, Landroid/os/Bundle;

    .line 225
    .line 226
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 227
    .line 228
    .line 229
    iget p0, p0, LK3/Q;->x1:I

    .line 230
    .line 231
    neg-int p0, p0

    .line 232
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 233
    .line 234
    .line 235
    move-result p0

    .line 236
    const-string v0, "importance"

    .line 237
    .line 238
    invoke-virtual {p2, v0, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    invoke-interface {p1, p2}, LO3/o;->b(Landroid/os/Bundle;)V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_f
    check-cast p2, Landroid/media/AudioDeviceInfo;

    .line 246
    .line 247
    iput-object p2, v1, LK3/M;->T:Landroid/media/AudioDeviceInfo;

    .line 248
    .line 249
    iget-object p0, v1, LK3/M;->t:LK3/h;

    .line 250
    .line 251
    if-eqz p0, :cond_17

    .line 252
    .line 253
    invoke-interface {p0, p2}, LK3/h;->a(Landroid/media/AudioDeviceInfo;)V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :cond_10
    check-cast p2, Lz3/g;

    .line 258
    .line 259
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    iget-object p0, v1, LK3/M;->S:Lz3/g;

    .line 263
    .line 264
    invoke-virtual {p0, p2}, Lz3/g;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    if-eqz p0, :cond_11

    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_11
    iget-object p0, v1, LK3/M;->t:LK3/h;

    .line 272
    .line 273
    if-eqz p0, :cond_12

    .line 274
    .line 275
    iget-object p0, v1, LK3/M;->S:Lz3/g;

    .line 276
    .line 277
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    :cond_12
    iput-object p2, v1, LK3/M;->S:Lz3/g;

    .line 281
    .line 282
    return-void

    .line 283
    :cond_13
    check-cast p2, Lz3/f;

    .line 284
    .line 285
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    iget-object p0, v1, LK3/M;->u:Lz3/f;

    .line 289
    .line 290
    invoke-virtual {p0, p2}, Lz3/f;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result p0

    .line 294
    if-eqz p0, :cond_14

    .line 295
    .line 296
    goto :goto_3

    .line 297
    :cond_14
    iput-object p2, v1, LK3/M;->u:Lz3/f;

    .line 298
    .line 299
    iget-boolean p0, v1, LK3/M;->V:Z

    .line 300
    .line 301
    if-eqz p0, :cond_15

    .line 302
    .line 303
    goto :goto_3

    .line 304
    :cond_15
    invoke-virtual {v1}, LK3/M;->q()V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :cond_16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    check-cast p2, Ljava/lang/Float;

    .line 312
    .line 313
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 314
    .line 315
    .line 316
    move-result p0

    .line 317
    iget p1, v1, LK3/M;->H:F

    .line 318
    .line 319
    cmpl-float p1, p1, p0

    .line 320
    .line 321
    if-eqz p1, :cond_17

    .line 322
    .line 323
    iput p0, v1, LK3/M;->H:F

    .line 324
    .line 325
    invoke-virtual {v1}, LK3/M;->n()Z

    .line 326
    .line 327
    .line 328
    move-result p0

    .line 329
    if-eqz p0, :cond_17

    .line 330
    .line 331
    iget-object p0, v1, LK3/M;->t:LK3/h;

    .line 332
    .line 333
    iget p1, v1, LK3/M;->H:F

    .line 334
    .line 335
    invoke-interface {p0, p1}, LK3/h;->setVolume(F)V

    .line 336
    .line 337
    .line 338
    :cond_17
    :goto_3
    return-void
.end method

.method public final isEnded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO3/u;->V0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 6
    .line 7
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, LK3/M;->L:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LK3/M;->l()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final isReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    invoke-virtual {p0}, LK3/M;->l()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final k0()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    iget-boolean v1, v0, LK3/M;->L:Z

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {v0}, LK3/M;->n()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, LK3/M;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget-boolean v1, v0, LK3/M;->M:Z

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iput-boolean v2, v0, LK3/M;->M:Z

    .line 25
    .line 26
    iget-object v1, v0, LK3/M;->t:LK3/h;

    .line 27
    .line 28
    invoke-interface {v1}, LK3/h;->g()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    iput-boolean v1, v0, LK3/M;->N:Z

    .line 36
    .line 37
    :cond_0
    iget-object v1, v0, LK3/M;->t:LK3/h;

    .line 38
    .line 39
    invoke-interface {v1}, LK3/h;->stop()V

    .line 40
    .line 41
    .line 42
    :cond_1
    iput-boolean v2, v0, LK3/M;->L:Z

    .line 43
    .line 44
    :cond_2
    iget-object v0, p0, LO3/u;->a1:LO3/u$c;

    .line 45
    .line 46
    iget-wide v0, v0, LO3/u$c;->f:J

    .line 47
    .line 48
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    cmp-long v2, v0, v2

    .line 54
    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iput-wide v0, p0, LK3/Q;->z1:J
    :try_end_0
    .catch LK3/u; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    return-void

    .line 60
    :catch_0
    move-exception v0

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    return-void

    .line 63
    :goto_0
    iget-boolean v1, p0, LO3/u;->J0:Z

    .line 64
    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    const/16 v1, 0x138b

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    const/16 v1, 0x138a

    .line 71
    .line 72
    :goto_1
    iget-object v2, v0, LK3/u;->c:Lz3/r;

    .line 73
    .line 74
    iget-boolean v3, v0, LK3/u;->b:Z

    .line 75
    .line 76
    invoke-virtual {p0, v0, v2, v3, v1}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    throw p0
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-object v0, p0, LK3/Q;->l1:LK3/q;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, LK3/Q;->u1:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, LK3/Q;->q1:Lz3/r;

    .line 8
    .line 9
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iput-wide v1, p0, LK3/Q;->z1:J

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, LK3/Q;->w1:Z

    .line 18
    .line 19
    :try_start_0
    iget-object v1, p0, LK3/Q;->m1:LK3/M;

    .line 20
    .line 21
    invoke-virtual {v1}, LK3/M;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    .line 23
    .line 24
    :try_start_1
    invoke-super {p0}, LO3/u;->p()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, LK3/q;->a(LI3/e;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, LK3/q;->a(LI3/e;)V

    .line 37
    .line 38
    .line 39
    throw v1

    .line 40
    :catchall_1
    move-exception v1

    .line 41
    :try_start_2
    invoke-super {p0}, LO3/u;->p()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, LK3/q;->a(LI3/e;)V

    .line 47
    .line 48
    .line 49
    throw v1

    .line 50
    :catchall_2
    move-exception v1

    .line 51
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 52
    .line 53
    invoke-virtual {v0, p0}, LK3/q;->a(LI3/e;)V

    .line 54
    .line 55
    .line 56
    throw v1
.end method

.method public final q(ZZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    new-instance p1, LI3/e;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 7
    .line 8
    iget-object p2, p0, LK3/Q;->l1:LK3/q;

    .line 9
    .line 10
    iget-object v0, p2, LK3/q;->a:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v1, LK3/n;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p2, v2, p1}, LK3/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-boolean p1, p1, LI3/w0;->b:Z

    .line 29
    .line 30
    iget-object p2, p0, LK3/Q;->m1:LK3/M;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-boolean p1, p2, LK3/M;->P:Z

    .line 35
    .line 36
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p2, LK3/M;->V:Z

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p2, LK3/M;->V:Z

    .line 45
    .line 46
    invoke-virtual {p2}, LK3/M;->q()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-boolean p1, p2, LK3/M;->V:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p2, LK3/M;->V:Z

    .line 56
    .line 57
    invoke-virtual {p2}, LK3/M;->q()V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/a;->f:LJ3/R0;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iput-object p1, p2, LK3/M;->m:LJ3/R0;

    .line 66
    .line 67
    iget-object p1, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object v0, p2, LK3/M;->r:LK3/i;

    .line 73
    .line 74
    invoke-interface {v0, p1}, LK3/i;->e(LC3/Q;)V

    .line 75
    .line 76
    .line 77
    new-instance p1, LK3/Q$a;

    .line 78
    .line 79
    invoke-direct {p1, p0}, LK3/Q$a;-><init>(LK3/Q;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p2, LK3/M;->n:LK3/Q$a;

    .line 83
    .line 84
    return-void
.end method

.method public final r(JZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LO3/u;->r(JZZ)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, LK3/Q;->m1:LK3/M;

    .line 5
    .line 6
    invoke-virtual {p3}, LK3/M;->f()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, LK3/Q;->s1:J

    .line 10
    .line 11
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide p1, p0, LK3/Q;->z1:J

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput-boolean p1, p0, LK3/Q;->v1:Z

    .line 20
    .line 21
    iput-boolean p1, p0, LK3/Q;->w1:Z

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, LK3/Q;->t1:Z

    .line 25
    .line 26
    return-void
.end method

.method public final s()V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    iget-object v0, v0, LK3/M;->r:LK3/i;

    .line 4
    .line 5
    invoke-interface {v0}, LK3/i;->release()V

    .line 6
    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x23

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LK3/Q;->n1:LO3/n;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, LO3/n;->a:Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, LO3/n;->c:Landroid/media/LoudnessCodecController;

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-static {p0}, LO3/l;->a(Landroid/media/LoudnessCodecController;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 4

    .line 1
    iget-object v0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, LK3/Q;->v1:Z

    .line 5
    .line 6
    iput-boolean v1, p0, LK3/Q;->w1:Z

    .line 7
    .line 8
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v2, p0, LK3/Q;->z1:J

    .line 14
    .line 15
    :try_start_0
    const-string v2, "onReset()"

    .line 16
    .line 17
    invoke-static {v2}, LC3/x;->b(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    :try_start_1
    iput-boolean v1, p0, LO3/u;->J0:Z

    .line 22
    .line 23
    invoke-virtual {p0}, LO3/u;->l0()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LO3/u;->j0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    :try_start_2
    invoke-virtual {p0, v2}, LO3/u;->q0(Landroidx/media3/exoplayer/drm/f;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 30
    .line 31
    .line 32
    iget-boolean v2, p0, LK3/Q;->u1:Z

    .line 33
    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    iput-boolean v1, p0, LK3/Q;->u1:Z

    .line 37
    .line 38
    invoke-virtual {v0}, LK3/M;->r()V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void

    .line 42
    :catchall_0
    move-exception v3

    .line 43
    :try_start_3
    invoke-virtual {p0, v2}, LO3/u;->q0(Landroidx/media3/exoplayer/drm/f;)V

    .line 44
    .line 45
    .line 46
    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 47
    :catchall_1
    move-exception v2

    .line 48
    iget-boolean v3, p0, LK3/Q;->u1:Z

    .line 49
    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    iput-boolean v1, p0, LK3/Q;->u1:Z

    .line 53
    .line 54
    invoke-virtual {v0}, LK3/M;->r()V

    .line 55
    .line 56
    .line 57
    :cond_1
    throw v2
.end method

.method public final u()V
    .locals 1

    .line 1
    iget-object v0, p0, LK3/Q;->m1:LK3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, LK3/M;->o()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LK3/Q;->y1:Z

    .line 8
    .line 9
    return-void
.end method

.method public final v()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LK3/Q;->B0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LK3/Q;->y1:Z

    .line 6
    .line 7
    iget-object v1, p0, LK3/Q;->m1:LK3/M;

    .line 8
    .line 9
    iput-boolean v0, v1, LK3/M;->O:Z

    .line 10
    .line 11
    invoke-virtual {v1}, LK3/M;->n()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object v1, v1, LK3/M;->t:LK3/h;

    .line 18
    .line 19
    invoke-interface {v1}, LK3/h;->pause()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-boolean v0, p0, LK3/Q;->w1:Z

    .line 23
    .line 24
    return-void
.end method

.method public final v0(Lz3/r;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, v0, LI3/w0;->a:I

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LK3/Q;->A0(Lz3/r;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    and-int/lit16 v1, v0, 0x200

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget v1, v1, LI3/w0;->a:I

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    if-eq v1, v2, :cond_0

    .line 27
    .line 28
    and-int/lit16 v0, v0, 0x400

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    iget v0, p1, Lz3/r;->J:I

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    iget v0, p1, Lz3/r;->K:I

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    :cond_0
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :cond_1
    iget-object p0, p0, LK3/Q;->m1:LK3/M;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, LK3/M;->h(Lz3/r;)I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 p0, 0x0

    .line 53
    :goto_0
    return p0
.end method

.method public final w0(LI/W;Lz3/r;)I
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v1, Lz3/r;->o:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v2}, Lz3/A;->i(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-static {v3, v3, v3, v3}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v2, 0x1

    .line 20
    iget v4, v1, Lz3/r;->P:I

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    move v5, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v5, v3

    .line 27
    :goto_0
    const/4 v6, 0x2

    .line 28
    if-eqz v4, :cond_3

    .line 29
    .line 30
    if-ne v4, v6, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move v4, v3

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    :goto_1
    move v4, v2

    .line 36
    :goto_2
    const/16 v7, 0x20

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const-string v9, "audio/raw"

    .line 40
    .line 41
    const/16 v10, 0x8

    .line 42
    .line 43
    const/4 v11, 0x4

    .line 44
    iget-object v12, v0, LK3/Q;->m1:LK3/M;

    .line 45
    .line 46
    if-eqz v4, :cond_6

    .line 47
    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    invoke-static {v9, v3, v3}, LO3/y;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    if-eqz v13, :cond_4

    .line 59
    .line 60
    move-object v5, v8

    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, LO3/r;

    .line 67
    .line 68
    :goto_3
    if-eqz v5, :cond_6

    .line 69
    .line 70
    :cond_5
    invoke-virtual {v0, v1}, LK3/Q;->A0(Lz3/r;)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    invoke-virtual {v12, v1}, LK3/M;->h(Lz3/r;)I

    .line 75
    .line 76
    .line 77
    move-result v13

    .line 78
    if-eqz v13, :cond_7

    .line 79
    .line 80
    invoke-static {v11, v10, v7, v5}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    return v0

    .line 85
    :cond_6
    move v5, v3

    .line 86
    :cond_7
    iget-object v13, v1, Lz3/r;->o:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v14

    .line 92
    if-eqz v14, :cond_9

    .line 93
    .line 94
    invoke-virtual {v12, v1}, LK3/M;->h(Lz3/r;)I

    .line 95
    .line 96
    .line 97
    move-result v14

    .line 98
    if-eqz v14, :cond_8

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_8
    invoke-static {v2, v3, v3, v3}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    return v0

    .line 106
    :cond_9
    :goto_4
    new-instance v14, Lz3/r$a;

    .line 107
    .line 108
    invoke-direct {v14}, Lz3/r$a;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-static {v9}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v15

    .line 115
    iput-object v15, v14, Lz3/r$a;->n:Ljava/lang/String;

    .line 116
    .line 117
    iget v15, v1, Lz3/r;->G:I

    .line 118
    .line 119
    iput v15, v14, Lz3/r$a;->F:I

    .line 120
    .line 121
    iget v15, v1, Lz3/r;->H:I

    .line 122
    .line 123
    iput v15, v14, Lz3/r$a;->G:I

    .line 124
    .line 125
    iput v6, v14, Lz3/r$a;->H:I

    .line 126
    .line 127
    new-instance v15, Lz3/r;

    .line 128
    .line 129
    invoke-direct {v15, v14}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v12, v15}, LK3/M;->h(Lz3/r;)I

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    if-eqz v14, :cond_15

    .line 137
    .line 138
    if-nez v13, :cond_a

    .line 139
    .line 140
    sget-object v8, LUf/l0;->e:LUf/l0;

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_a
    invoke-virtual {v12, v1}, LK3/M;->h(Lz3/r;)I

    .line 144
    .line 145
    .line 146
    move-result v12

    .line 147
    if-eqz v12, :cond_c

    .line 148
    .line 149
    invoke-static {v9, v3, v3}, LO3/y;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result v12

    .line 157
    if-eqz v12, :cond_b

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_b
    invoke-interface {v9, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    check-cast v8, LO3/r;

    .line 165
    .line 166
    :goto_5
    if-eqz v8, :cond_c

    .line 167
    .line 168
    invoke-static {v8}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    goto :goto_6

    .line 173
    :cond_c
    move-object/from16 v8, p1

    .line 174
    .line 175
    invoke-static {v8, v1, v3, v3}, LO3/y;->g(LI/W;Lz3/r;ZZ)LUf/l0;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    :goto_6
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 180
    .line 181
    .line 182
    move-result v9

    .line 183
    if-eqz v9, :cond_d

    .line 184
    .line 185
    invoke-static {v2, v3, v3, v3}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    return v0

    .line 190
    :cond_d
    if-nez v4, :cond_e

    .line 191
    .line 192
    invoke-static {v6, v3, v3, v3}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    return v0

    .line 197
    :cond_e
    invoke-virtual {v8, v3}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    check-cast v4, LO3/r;

    .line 202
    .line 203
    iget-object v0, v0, LK3/Q;->k1:Landroid/content/Context;

    .line 204
    .line 205
    invoke-virtual {v4, v0, v1}, LO3/r;->e(Landroid/content/Context;Lz3/r;)Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-nez v6, :cond_10

    .line 210
    .line 211
    move v9, v2

    .line 212
    :goto_7
    iget v12, v8, LUf/l0;->d:I

    .line 213
    .line 214
    if-ge v9, v12, :cond_10

    .line 215
    .line 216
    invoke-virtual {v8, v9}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v12

    .line 220
    check-cast v12, LO3/r;

    .line 221
    .line 222
    invoke-virtual {v12, v0, v1}, LO3/r;->e(Landroid/content/Context;Lz3/r;)Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    if-eqz v13, :cond_f

    .line 227
    .line 228
    move v0, v3

    .line 229
    move-object v4, v12

    .line 230
    goto :goto_8

    .line 231
    :cond_f
    add-int/lit8 v9, v9, 0x1

    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_10
    move v0, v2

    .line 235
    move v2, v6

    .line 236
    :goto_8
    if-eqz v2, :cond_11

    .line 237
    .line 238
    goto :goto_9

    .line 239
    :cond_11
    const/4 v11, 0x3

    .line 240
    :goto_9
    if-eqz v2, :cond_12

    .line 241
    .line 242
    invoke-virtual {v4, v1}, LO3/r;->f(Lz3/r;)Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_12

    .line 247
    .line 248
    const/16 v10, 0x10

    .line 249
    .line 250
    :cond_12
    iget-boolean v1, v4, LO3/r;->g:Z

    .line 251
    .line 252
    if-eqz v1, :cond_13

    .line 253
    .line 254
    const/16 v1, 0x40

    .line 255
    .line 256
    goto :goto_a

    .line 257
    :cond_13
    move v1, v3

    .line 258
    :goto_a
    if-eqz v0, :cond_14

    .line 259
    .line 260
    const/16 v3, 0x80

    .line 261
    .line 262
    :cond_14
    or-int v0, v11, v10

    .line 263
    .line 264
    or-int/2addr v0, v7

    .line 265
    or-int/2addr v0, v1

    .line 266
    or-int/2addr v0, v3

    .line 267
    or-int/2addr v0, v5

    .line 268
    return v0

    .line 269
    :cond_15
    invoke-static {v2, v3, v3, v3}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    return v0
.end method
