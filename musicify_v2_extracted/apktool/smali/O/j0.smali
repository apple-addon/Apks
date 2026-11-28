.class public final LO/j0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/j0$a;,
        LO/j0$b;
    }
.end annotation


# instance fields
.field public final a:LO/T;

.field public b:LO/j0$a$a;

.field public c:LO/j0$a$d;

.field public d:LO/j0$a$c;

.field public e:LO/j0$a$b;

.field public f:LO/j0$a;

.field public g:LWi/v;

.field public h:J

.field public i:LO/x1;

.field public final j:LO/k0;

.field public final k:LO/C0;

.field public l:J


# direct methods
.method public constructor <init>(LO/T;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/j0;->a:LO/T;

    .line 5
    .line 6
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, LO/j0;->h:J

    .line 12
    .line 13
    new-instance p1, LO/k0;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p1, LO/k0;->b:Ljava/util/ArrayList;

    .line 24
    .line 25
    iput-object p1, p0, LO/j0;->j:LO/k0;

    .line 26
    .line 27
    new-instance p1, LO/C0;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p1, LO/C0;->b:Ljava/util/ArrayList;

    .line 38
    .line 39
    iput-object p1, p0, LO/j0;->k:LO/C0;

    .line 40
    .line 41
    const-wide/16 v0, 0x0

    .line 42
    .line 43
    iput-wide v0, p0, LO/j0;->l:J

    .line 44
    .line 45
    return-void
.end method

.method public static c(LO/j0;Lf1/c;JJI)V
    .locals 3

    .line 1
    and-int/lit8 p6, p6, 0x4

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const-wide/16 p4, 0x0

    .line 6
    .line 7
    :cond_0
    iget-object p6, p0, LO/j0;->d:LO/j0$a$c;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p6, :cond_1

    .line 11
    .line 12
    new-instance p6, LO/j0$a$c;

    .line 13
    .line 14
    invoke-direct {p6}, LO/j0$a;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-object v1, p6, LO/j0$a$c;->a:Lf1/c;

    .line 19
    .line 20
    const-wide v1, 0x7fffffffffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iput-wide v1, p6, LO/j0$a$c;->b:J

    .line 26
    .line 27
    iput-boolean v0, p6, LO/j0$a$c;->c:Z

    .line 28
    .line 29
    iput-object p6, p0, LO/j0;->d:LO/j0$a$c;

    .line 30
    .line 31
    :cond_1
    iput-object p1, p6, LO/j0$a$c;->a:Lf1/c;

    .line 32
    .line 33
    iput-wide p2, p6, LO/j0$a$c;->b:J

    .line 34
    .line 35
    iget-object p1, p0, LO/j0;->i:LO/x1;

    .line 36
    .line 37
    iget-object p2, p0, LO/j0;->a:LO/T;

    .line 38
    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    new-instance p1, LO/x1;

    .line 42
    .line 43
    iget-object p2, p2, LO/T;->Q:LO/D0;

    .line 44
    .line 45
    invoke-direct {p1, p2}, LO/x1;-><init>(LO/D0;)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, LO/j0;->i:LO/x1;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object p2, p2, LO/T;->Q:LO/D0;

    .line 52
    .line 53
    iput-object p2, p1, LO/x1;->a:LO/D0;

    .line 54
    .line 55
    iput-wide p4, p1, LO/x1;->b:J

    .line 56
    .line 57
    :goto_0
    iput-boolean v0, p6, LO/j0$a$c;->c:Z

    .line 58
    .line 59
    iput-object p6, p0, LO/j0;->f:LO/j0$a;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LO/j0;->b:LO/j0$a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, LO/j0$a$a;

    .line 7
    .line 8
    invoke-direct {v0, v1}, LO/j0$a$a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LO/j0;->b:LO/j0$a$a;

    .line 12
    .line 13
    :cond_0
    sget-object v2, LO/j0$a$a$a;->NotInitialized:LO/j0$a$a$a;

    .line 14
    .line 15
    iput-object v2, v0, LO/j0$a$a;->a:LO/j0$a$a$a;

    .line 16
    .line 17
    iput-boolean v1, v0, LO/j0$a$a;->b:Z

    .line 18
    .line 19
    iput-object v0, p0, LO/j0;->f:LO/j0$a;

    .line 20
    .line 21
    return-void
.end method

.method public final b(Lf1/c;JLO/x1;)V
    .locals 3

    .line 1
    iget-object v0, p0, LO/j0;->e:LO/j0$a$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LO/j0$a$b;

    .line 6
    .line 7
    invoke-direct {v0}, LO/j0$a;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, LO/j0$a$b;->a:Lf1/c;

    .line 12
    .line 13
    const-wide v1, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iput-wide v1, v0, LO/j0$a$b;->b:J

    .line 19
    .line 20
    iput-object v0, p0, LO/j0;->e:LO/j0$a$b;

    .line 21
    .line 22
    :cond_0
    iput-object p1, v0, LO/j0$a$b;->a:Lf1/c;

    .line 23
    .line 24
    iput-wide p2, v0, LO/j0$a$b;->b:J

    .line 25
    .line 26
    const-wide/16 p1, 0x0

    .line 27
    .line 28
    iput-wide p1, p4, LO/x1;->b:J

    .line 29
    .line 30
    iput-object v0, p0, LO/j0;->f:LO/j0$a;

    .line 31
    .line 32
    return-void
.end method

.method public final d()LWi/v;
    .locals 1

    .line 1
    iget-object p0, p0, LO/j0;->g:LWi/v;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Velocity Tracker not initialized."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final e(Lf1/c;Lf1/b;J)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p3

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    iget-object v4, v0, LO/j0;->a:LO/T;

    .line 7
    .line 8
    invoke-static {v4}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    const-wide/16 v6, 0x0

    .line 13
    .line 14
    invoke-virtual {v5, v6, v7}, Lo1/d0;->y(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide v5

    .line 18
    iget-wide v7, v0, LO/j0;->h:J

    .line 19
    .line 20
    const-wide v9, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    invoke-static {v7, v8, v9, v10}, LU0/c;->b(JJ)Z

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    if-nez v7, :cond_0

    .line 30
    .line 31
    iget-wide v7, v0, LO/j0;->h:J

    .line 32
    .line 33
    invoke-static {v5, v6, v7, v8}, LU0/c;->b(JJ)Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-nez v7, :cond_0

    .line 38
    .line 39
    iget-wide v7, v0, LO/j0;->h:J

    .line 40
    .line 41
    invoke-static {v5, v6, v7, v8}, LU0/c;->e(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v7

    .line 45
    iget-wide v9, v0, LO/j0;->l:J

    .line 46
    .line 47
    invoke-static {v9, v10, v7, v8}, LU0/c;->f(JJ)J

    .line 48
    .line 49
    .line 50
    move-result-wide v7

    .line 51
    iput-wide v7, v0, LO/j0;->l:J

    .line 52
    .line 53
    :cond_0
    iput-wide v5, v0, LO/j0;->h:J

    .line 54
    .line 55
    iget-object v5, v4, LO/T;->Q:LO/D0;

    .line 56
    .line 57
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v6, LO/a0;->a:LO/a0$a;

    .line 61
    .line 62
    sget-object v6, LO/D0;->Vertical:LO/D0;

    .line 63
    .line 64
    const/16 v7, 0x20

    .line 65
    .line 66
    const-wide v8, 0xffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    if-ne v5, v6, :cond_1

    .line 72
    .line 73
    and-long v5, v1, v8

    .line 74
    .line 75
    :goto_0
    long-to-int v5, v5

    .line 76
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    shr-long v5, v1, v7

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :goto_1
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    const/high16 v6, 0x40000000    # 2.0f

    .line 89
    .line 90
    cmpl-float v5, v5, v6

    .line 91
    .line 92
    if-lez v5, :cond_6

    .line 93
    .line 94
    invoke-virtual {v0}, LO/j0;->d()LWi/v;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    iget-object v12, v4, LO/T;->Q:LO/D0;

    .line 99
    .line 100
    iget-object v14, v0, LO/j0;->j:LO/k0;

    .line 101
    .line 102
    iget-wide v5, v0, LO/j0;->l:J

    .line 103
    .line 104
    move-object/from16 v11, p1

    .line 105
    .line 106
    move-object/from16 v13, p2

    .line 107
    .line 108
    move-wide v15, v5

    .line 109
    invoke-static/range {v10 .. v16}, LB3/h;->c(LWi/v;Lf1/c;LO/D0;Lf1/b;LO/k0;J)V

    .line 110
    .line 111
    .line 112
    new-instance v5, LO/F$b;

    .line 113
    .line 114
    iget-object v0, v0, LO/j0;->k:LO/C0;

    .line 115
    .line 116
    iget-object v6, v0, LO/C0;->b:Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    const/4 v11, 0x3

    .line 123
    if-ne v10, v11, :cond_2

    .line 124
    .line 125
    iget v10, v0, LO/C0;->a:I

    .line 126
    .line 127
    add-int/lit8 v12, v10, 0x1

    .line 128
    .line 129
    iput v12, v0, LO/C0;->a:I

    .line 130
    .line 131
    new-instance v12, LU0/c;

    .line 132
    .line 133
    invoke-direct {v12, v1, v2}, LU0/c;-><init>(J)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6, v10, v12}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_2
    new-instance v10, LU0/c;

    .line 141
    .line 142
    invoke-direct {v10, v1, v2}, LU0/c;-><init>(J)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :goto_2
    iget v1, v0, LO/C0;->a:I

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    if-ne v1, v11, :cond_3

    .line 152
    .line 153
    iput v2, v0, LO/C0;->a:I

    .line 154
    .line 155
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    move v10, v2

    .line 169
    :goto_3
    if-ge v10, v1, :cond_4

    .line 170
    .line 171
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    check-cast v11, LU0/c;

    .line 176
    .line 177
    iget-wide v11, v11, LU0/c;->a:J

    .line 178
    .line 179
    shr-long/2addr v11, v7

    .line 180
    long-to-int v11, v11

    .line 181
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 182
    .line 183
    .line 184
    move-result v11

    .line 185
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    add-int/2addr v10, v3

    .line 193
    goto :goto_3

    .line 194
    :cond_4
    invoke-static {v0}, Lbi/v;->R(Ljava/util/ArrayList;)D

    .line 195
    .line 196
    .line 197
    move-result-wide v0

    .line 198
    double-to-float v0, v0

    .line 199
    new-instance v1, Ljava/util/ArrayList;

    .line 200
    .line 201
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 202
    .line 203
    .line 204
    move-result v10

    .line 205
    invoke-direct {v1, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 209
    .line 210
    .line 211
    move-result v10

    .line 212
    :goto_4
    if-ge v2, v10, :cond_5

    .line 213
    .line 214
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    check-cast v11, LU0/c;

    .line 219
    .line 220
    iget-wide v11, v11, LU0/c;->a:J

    .line 221
    .line 222
    and-long/2addr v11, v8

    .line 223
    long-to-int v11, v11

    .line 224
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 225
    .line 226
    .line 227
    move-result v11

    .line 228
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 229
    .line 230
    .line 231
    move-result-object v11

    .line 232
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    add-int/2addr v2, v3

    .line 236
    goto :goto_4

    .line 237
    :cond_5
    invoke-static {v1}, Lbi/v;->R(Ljava/util/ArrayList;)D

    .line 238
    .line 239
    .line 240
    move-result-wide v1

    .line 241
    double-to-float v1, v1

    .line 242
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    int-to-long v10, v0

    .line 247
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    int-to-long v0, v0

    .line 252
    shl-long v6, v10, v7

    .line 253
    .line 254
    and-long/2addr v0, v8

    .line 255
    or-long/2addr v0, v6

    .line 256
    invoke-direct {v5, v0, v1, v3}, LO/F$b;-><init>(JZ)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v4, v5}, LO/T;->C2(LO/F;)V

    .line 260
    .line 261
    .line 262
    :cond_6
    return-void
.end method

.method public final f(Lf1/c;Lf1/c;Lf1/b;J)V
    .locals 10

    .line 1
    iget-object v0, p0, LO/j0;->g:LWi/v;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LWi/v;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1}, LWi/v;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LO/j0;->g:LWi/v;

    .line 12
    .line 13
    :cond_0
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    iput-wide v0, p0, LO/j0;->l:J

    .line 16
    .line 17
    invoke-virtual {p0}, LO/j0;->d()LWi/v;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v9, p0, LO/j0;->a:LO/T;

    .line 22
    .line 23
    iget-object v4, v9, LO/T;->Q:LO/D0;

    .line 24
    .line 25
    iget-object v6, p0, LO/j0;->j:LO/k0;

    .line 26
    .line 27
    iget-wide v7, p0, LO/j0;->l:J

    .line 28
    .line 29
    move-object v3, p1

    .line 30
    move-object v5, p3

    .line 31
    invoke-static/range {v2 .. v8}, LB3/h;->c(LWi/v;Lf1/c;LO/D0;Lf1/b;LO/k0;J)V

    .line 32
    .line 33
    .line 34
    iget-object p1, v9, LO/T;->Q:LO/D0;

    .line 35
    .line 36
    invoke-static {p2, p1, v5}, LB3/h;->o(Lf1/c;LO/D0;Lf1/b;)J

    .line 37
    .line 38
    .line 39
    move-result-wide p1

    .line 40
    invoke-static {p1, p2, p4, p5}, LU0/c;->e(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide p1

    .line 44
    iget-object p3, v9, LO/T;->T:Loi/l;

    .line 45
    .line 46
    new-instance p4, Li1/I;

    .line 47
    .line 48
    const/4 p5, 0x1

    .line 49
    invoke-direct {p4, p5}, Li1/I;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p3, p4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    if-eqz p3, :cond_1

    .line 63
    .line 64
    invoke-static {v9}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    invoke-virtual {p3, v0, v1}, Lo1/d0;->y(J)J

    .line 69
    .line 70
    .line 71
    move-result-wide p3

    .line 72
    iput-wide p3, p0, LO/j0;->h:J

    .line 73
    .line 74
    new-instance p3, LO/F$c;

    .line 75
    .line 76
    invoke-direct {p3, p1, p2}, LO/F$c;-><init>(J)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v9, p3}, LO/T;->C2(LO/F;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    const/4 p1, 0x0

    .line 83
    iget-object p0, p0, LO/j0;->k:LO/C0;

    .line 84
    .line 85
    iput p1, p0, LO/C0;->a:I

    .line 86
    .line 87
    iget-object p0, p0, LO/C0;->b:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 90
    .line 91
    .line 92
    return-void
.end method
