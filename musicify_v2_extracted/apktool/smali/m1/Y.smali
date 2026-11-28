.class public final Lm1/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/A;


# instance fields
.field public final a:Lo1/N;


# direct methods
.method public constructor <init>(Lo1/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/Y;->a:Lo1/N;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final E()Lm1/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/Y;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lm1/Y;->a:Lo1/N;

    .line 13
    .line 14
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 15
    .line 16
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 17
    .line 18
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 19
    .line 20
    iget-object p0, p0, Lo1/b0;->d:Lo1/d0;

    .line 21
    .line 22
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    iget-object p0, p0, Lo1/N;->U:Lm1/Y;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    return-object p0
.end method

.method public final G(Lm1/A;[F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo1/d0;->G(Lm1/A;[F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final H(Lm1/A;J)J
    .locals 9

    .line 1
    instance-of v0, p1, Lm1/Y;

    .line 2
    .line 3
    iget-object v1, p0, Lm1/Y;->a:Lo1/N;

    .line 4
    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/16 v4, 0x20

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    check-cast p1, Lm1/Y;

    .line 15
    .line 16
    iget-object p0, p1, Lm1/Y;->a:Lo1/N;

    .line 17
    .line 18
    iget-object p1, p0, Lo1/N;->M:Lo1/d0;

    .line 19
    .line 20
    invoke-virtual {p1}, Lo1/d0;->F1()V

    .line 21
    .line 22
    .line 23
    iget-object p1, v1, Lo1/N;->M:Lo1/d0;

    .line 24
    .line 25
    iget-object v0, p0, Lo1/N;->M:Lo1/d0;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lo1/d0;->i1(Lo1/d0;)Lo1/d0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lo1/d0;->l1()Lo1/N;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/4 v0, 0x0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Lo1/N;->Y0(Lo1/N;Z)J

    .line 39
    .line 40
    .line 41
    move-result-wide v5

    .line 42
    invoke-static {p2, p3}, LE1/M;->s(J)J

    .line 43
    .line 44
    .line 45
    move-result-wide p2

    .line 46
    invoke-static {v5, v6, p2, p3}, LO1/j;->d(JJ)J

    .line 47
    .line 48
    .line 49
    move-result-wide p2

    .line 50
    invoke-virtual {v1, p1, v0}, Lo1/N;->Y0(Lo1/N;Z)J

    .line 51
    .line 52
    .line 53
    move-result-wide p0

    .line 54
    invoke-static {p2, p3, p0, p1}, LO1/j;->c(JJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    shr-long p2, p0, v4

    .line 59
    .line 60
    long-to-int p2, p2

    .line 61
    int-to-float p2, p2

    .line 62
    and-long/2addr p0, v2

    .line 63
    long-to-int p0, p0

    .line 64
    int-to-float p0, p0

    .line 65
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    int-to-long p1, p1

    .line 70
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    int-to-long v0, p0

    .line 75
    shl-long p0, p1, v4

    .line 76
    .line 77
    and-long p2, v0, v2

    .line 78
    .line 79
    or-long/2addr p0, p2

    .line 80
    return-wide p0

    .line 81
    :cond_0
    invoke-static {p0}, LGj/r;->g(Lo1/N;)Lo1/N;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1, v0}, Lo1/N;->Y0(Lo1/N;Z)J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    iget-wide v7, p1, Lo1/N;->Q:J

    .line 90
    .line 91
    invoke-static {v5, v6, v7, v8}, LO1/j;->d(JJ)J

    .line 92
    .line 93
    .line 94
    move-result-wide v5

    .line 95
    invoke-static {p2, p3}, LE1/M;->s(J)J

    .line 96
    .line 97
    .line 98
    move-result-wide p2

    .line 99
    invoke-static {v5, v6, p2, p3}, LO1/j;->d(JJ)J

    .line 100
    .line 101
    .line 102
    move-result-wide p2

    .line 103
    invoke-static {v1}, LGj/r;->g(Lo1/N;)Lo1/N;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {v1, p0, v0}, Lo1/N;->Y0(Lo1/N;Z)J

    .line 108
    .line 109
    .line 110
    move-result-wide v0

    .line 111
    iget-wide v5, p0, Lo1/N;->Q:J

    .line 112
    .line 113
    invoke-static {v0, v1, v5, v6}, LO1/j;->d(JJ)J

    .line 114
    .line 115
    .line 116
    move-result-wide v0

    .line 117
    invoke-static {p2, p3, v0, v1}, LO1/j;->c(JJ)J

    .line 118
    .line 119
    .line 120
    move-result-wide p2

    .line 121
    shr-long v0, p2, v4

    .line 122
    .line 123
    long-to-int v0, v0

    .line 124
    int-to-float v0, v0

    .line 125
    and-long/2addr p2, v2

    .line 126
    long-to-int p2, p2

    .line 127
    int-to-float p2, p2

    .line 128
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    .line 130
    .line 131
    move-result p3

    .line 132
    int-to-long v0, p3

    .line 133
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    int-to-long p2, p2

    .line 138
    shl-long/2addr v0, v4

    .line 139
    and-long/2addr p2, v2

    .line 140
    or-long/2addr p2, v0

    .line 141
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 142
    .line 143
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 144
    .line 145
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object p1, p1, Lo1/N;->M:Lo1/d0;

    .line 149
    .line 150
    iget-object p1, p1, Lo1/d0;->V:Lo1/d0;

    .line 151
    .line 152
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, p1, p2, p3}, Lo1/d0;->H(Lm1/A;J)J

    .line 156
    .line 157
    .line 158
    move-result-wide p0

    .line 159
    return-wide p0

    .line 160
    :cond_1
    invoke-static {v1}, LGj/r;->g(Lo1/N;)Lo1/N;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v1, v0, Lo1/N;->U:Lm1/Y;

    .line 165
    .line 166
    invoke-virtual {p0, v1, p2, p3}, Lm1/Y;->H(Lm1/A;J)J

    .line 167
    .line 168
    .line 169
    move-result-wide p2

    .line 170
    iget-wide v5, v0, Lo1/N;->Q:J

    .line 171
    .line 172
    shr-long v7, v5, v4

    .line 173
    .line 174
    long-to-int p0, v7

    .line 175
    int-to-float p0, p0

    .line 176
    and-long/2addr v5, v2

    .line 177
    long-to-int v1, v5

    .line 178
    int-to-float v1, v1

    .line 179
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    int-to-long v5, p0

    .line 184
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    int-to-long v7, p0

    .line 189
    shl-long v4, v5, v4

    .line 190
    .line 191
    and-long v1, v7, v2

    .line 192
    .line 193
    or-long/2addr v1, v4

    .line 194
    invoke-static {p2, p3, v1, v2}, LU0/c;->e(JJ)J

    .line 195
    .line 196
    .line 197
    move-result-wide p2

    .line 198
    iget-object p0, v0, Lo1/N;->M:Lo1/d0;

    .line 199
    .line 200
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 205
    .line 206
    if-nez v0, :cond_2

    .line 207
    .line 208
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 209
    .line 210
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    :cond_2
    invoke-virtual {p0}, Lo1/d0;->F1()V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lo1/d0;->V:Lo1/d0;

    .line 217
    .line 218
    if-nez v0, :cond_3

    .line 219
    .line 220
    goto :goto_0

    .line 221
    :cond_3
    move-object p0, v0

    .line 222
    :goto_0
    const-wide/16 v0, 0x0

    .line 223
    .line 224
    invoke-virtual {p0, p1, v0, v1}, Lo1/d0;->H(Lm1/A;J)J

    .line 225
    .line 226
    .line 227
    move-result-wide p0

    .line 228
    invoke-static {p2, p3, p0, p1}, LU0/c;->f(JJ)J

    .line 229
    .line 230
    .line 231
    move-result-wide p0

    .line 232
    return-wide p0
.end method

.method public final I(J)J
    .locals 3

    .line 1
    iget-object v0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lm1/Y;->c()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-static {p1, p2, v1, v2}, LU0/c;->f(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    invoke-virtual {v0, p0, p1}, Lo1/d0;->I(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public final N(Lm1/A;Z)LU0/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo1/d0;->N(Lm1/A;Z)LU0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final a()J
    .locals 6

    .line 1
    iget-object p0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget v0, p0, Lm1/y0;->a:I

    .line 4
    .line 5
    iget p0, p0, Lm1/y0;->b:I

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    const/16 v2, 0x20

    .line 9
    .line 10
    shl-long/2addr v0, v2

    .line 11
    int-to-long v2, p0

    .line 12
    const-wide v4, 0xffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    and-long/2addr v2, v4

    .line 18
    or-long/2addr v0, v2

    .line 19
    return-wide v0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 10
    .line 11
    return p0
.end method

.method public final c()J
    .locals 7

    .line 1
    iget-object v0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    invoke-static {v0}, LGj/r;->g(Lo1/N;)Lo1/N;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v1, Lo1/N;->U:Lm1/Y;

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    invoke-virtual {p0, v2, v3, v4}, Lm1/Y;->H(Lm1/A;J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v5

    .line 15
    iget-object p0, v1, Lo1/N;->M:Lo1/d0;

    .line 16
    .line 17
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 18
    .line 19
    invoke-virtual {v0, p0, v3, v4}, Lo1/d0;->H(Lm1/A;J)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    invoke-static {v5, v6, v0, v1}, LU0/c;->e(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    return-wide v0
.end method

.method public final i(J)J
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lo1/d0;->i(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    invoke-virtual {p0}, Lm1/Y;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {p1, p2, v0, v1}, LU0/c;->f(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public final m(J)J
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lo1/d0;->m(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    invoke-virtual {p0}, Lm1/Y;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {p1, p2, v0, v1}, LU0/c;->f(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public final p(J)J
    .locals 3

    .line 1
    iget-object v0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lm1/Y;->c()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-static {p1, p2, v1, v2}, LU0/c;->f(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    invoke-virtual {v0, p0, p1}, Lo1/d0;->p(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public final q(Lm1/A;J)J
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lm1/Y;->H(Lm1/A;J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public final u([F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lo1/d0;->u([F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final y(J)J
    .locals 4

    .line 1
    iget-object p1, p0, Lm1/Y;->a:Lo1/N;

    .line 2
    .line 3
    iget-object p1, p1, Lo1/N;->M:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lm1/Y;->c()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    invoke-static {v2, v3, v0, v1}, LU0/c;->f(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-virtual {p1, v0, v1}, Lo1/d0;->y(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0
.end method
