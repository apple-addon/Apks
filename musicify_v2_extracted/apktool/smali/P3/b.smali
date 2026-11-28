.class public final LP3/b;
.super Landroidx/media3/exoplayer/a;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final U:LP3/a$a;

.field public final V:Landroidx/media3/exoplayer/c$b;

.field public final W:Landroid/os/Handler;

.field public final X:Li4/a;

.field public Y:Lde/f;

.field public Z:Z

.field public a0:Z

.field public b0:J

.field public c0:Lz3/z;

.field public d0:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/c$b;Landroid/os/Looper;)V
    .locals 2

    .line 1
    sget-object v0, LP3/a;->a:LP3/a$a;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LP3/b;->V:Landroidx/media3/exoplayer/c$b;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget p1, LC3/d0;->a:I

    .line 14
    .line 15
    new-instance p1, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iput-object p1, p0, LP3/b;->W:Landroid/os/Handler;

    .line 21
    .line 22
    iput-object v0, p0, LP3/b;->U:LP3/a$a;

    .line 23
    .line 24
    new-instance p1, Li4/a;

    .line 25
    .line 26
    const/4 p2, 0x1

    .line 27
    invoke-direct {p1, p2}, LH3/f;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LP3/b;->X:Li4/a;

    .line 31
    .line 32
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    iput-wide p1, p0, LP3/b;->d0:J

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final A(J)J
    .locals 7

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v2, p1, v0

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move v2, v4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v3

    .line 15
    :goto_0
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 16
    .line 17
    .line 18
    iget-wide v5, p0, LP3/b;->d0:J

    .line 19
    .line 20
    cmp-long v0, v5, v0

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    move v3, v4

    .line 25
    :cond_1
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 26
    .line 27
    .line 28
    iget-wide v0, p0, LP3/b;->d0:J

    .line 29
    .line 30
    sub-long/2addr p1, v0

    .line 31
    return-wide p1
.end method

.method public final a(Lz3/r;)I
    .locals 1

    .line 1
    iget-object p0, p0, LP3/b;->U:LP3/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP3/a$a;->b(Lz3/r;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    iget p0, p1, Lz3/r;->P:I

    .line 11
    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x2

    .line 17
    :goto_0
    invoke-static {p0, v0, v0, v0}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_1
    invoke-static {v0, v0, v0, v0}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "MetadataRenderer"

    .line 2
    .line 3
    return-object p0
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_2

    .line 5
    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lz3/z;

    .line 9
    .line 10
    iget-object p0, p0, LP3/b;->V:Landroidx/media3/exoplayer/c$b;

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 13
    .line 14
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 15
    .line 16
    invoke-virtual {v2}, Lz3/y;->a()Lz3/y$a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    iget-object v4, p1, Lz3/z;->a:[Lz3/z$a;

    .line 22
    .line 23
    array-length v5, v4

    .line 24
    if-ge v3, v5, :cond_0

    .line 25
    .line 26
    aget-object v4, v4, v3

    .line 27
    .line 28
    invoke-interface {v4, v2}, Lz3/z$a;->a(Lz3/y$a;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v3, v3, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v3, Lz3/y;

    .line 35
    .line 36
    invoke-direct {v3, v2}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 37
    .line 38
    .line 39
    iput-object v3, v0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->q0()Lz3/y;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v3, v0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    iget-object v4, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 52
    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    iput-object v2, v0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 56
    .line 57
    new-instance v0, LI3/M;

    .line 58
    .line 59
    invoke-direct {v0, p0}, LI3/M;-><init>(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/16 p0, 0xe

    .line 63
    .line 64
    invoke-virtual {v4, p0, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    new-instance p0, LC2/a;

    .line 68
    .line 69
    const/4 v0, 0x3

    .line 70
    invoke-direct {p0, p1, v0}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    const/16 p1, 0x1c

    .line 74
    .line 75
    invoke-virtual {v4, p1, p0}, LC3/w;->c(ILC3/w$a;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, LC3/w;->b()V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 85
    .line 86
    .line 87
    throw p0
.end method

.method public final isEnded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP3/b;->a0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isReady()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final p()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LP3/b;->c0:Lz3/z;

    .line 3
    .line 4
    iput-object v0, p0, LP3/b;->Y:Lde/f;

    .line 5
    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, LP3/b;->d0:J

    .line 12
    .line 13
    return-void
.end method

.method public final r(JZZ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LP3/b;->c0:Lz3/z;

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, LP3/b;->Z:Z

    .line 6
    .line 7
    iput-boolean p1, p0, LP3/b;->a0:Z

    .line 8
    .line 9
    return-void
.end method

.method public final render(JJ)V
    .locals 6

    .line 1
    const/4 p3, 0x1

    .line 2
    move p4, p3

    .line 3
    :cond_0
    :goto_0
    if-eqz p4, :cond_8

    .line 4
    .line 5
    iget-boolean p4, p0, LP3/b;->Z:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p4, :cond_3

    .line 9
    .line 10
    iget-object p4, p0, LP3/b;->c0:Lz3/z;

    .line 11
    .line 12
    if-nez p4, :cond_3

    .line 13
    .line 14
    iget-object p4, p0, LP3/b;->X:Li4/a;

    .line 15
    .line 16
    invoke-virtual {p4}, LH3/f;->g()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 20
    .line 21
    invoke-virtual {v1}, LI3/b0;->a()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1, p4, v0}, Landroidx/media3/exoplayer/a;->y(LI3/b0;LH3/f;I)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, -0x4

    .line 29
    if-ne v2, v3, :cond_2

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    invoke-virtual {p4, v1}, LH3/a;->e(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iput-boolean p3, p0, LP3/b;->Z:Z

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-wide v1, p4, LH3/f;->f:J

    .line 42
    .line 43
    iget-wide v3, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 44
    .line 45
    cmp-long v1, v1, v3

    .line 46
    .line 47
    if-ltz v1, :cond_3

    .line 48
    .line 49
    iget-wide v1, p0, LP3/b;->b0:J

    .line 50
    .line 51
    iput-wide v1, p4, Li4/a;->j:J

    .line 52
    .line 53
    invoke-virtual {p4}, LH3/f;->p()V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, LP3/b;->Y:Lde/f;

    .line 57
    .line 58
    sget v2, LC3/d0;->a:I

    .line 59
    .line 60
    invoke-virtual {v1, p4}, Lde/f;->J0(Li4/a;)Lz3/z;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    new-instance v2, Ljava/util/ArrayList;

    .line 67
    .line 68
    iget-object v3, v1, Lz3/z;->a:[Lz3/z$a;

    .line 69
    .line 70
    array-length v3, v3

    .line 71
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1, v2}, LP3/b;->z(Lz3/z;Ljava/util/ArrayList;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_3

    .line 82
    .line 83
    new-instance v1, Lz3/z;

    .line 84
    .line 85
    iget-wide v3, p4, LH3/f;->f:J

    .line 86
    .line 87
    invoke-virtual {p0, v3, v4}, LP3/b;->A(J)J

    .line 88
    .line 89
    .line 90
    move-result-wide v3

    .line 91
    new-array p4, v0, [Lz3/z$a;

    .line 92
    .line 93
    invoke-virtual {v2, p4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p4

    .line 97
    check-cast p4, [Lz3/z$a;

    .line 98
    .line 99
    invoke-direct {v1, v3, v4, p4}, Lz3/z;-><init>(J[Lz3/z$a;)V

    .line 100
    .line 101
    .line 102
    iput-object v1, p0, LP3/b;->c0:Lz3/z;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    const/4 p4, -0x5

    .line 106
    if-ne v2, p4, :cond_3

    .line 107
    .line 108
    iget-object p4, v1, LI3/b0;->b:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p4, Lz3/r;

    .line 111
    .line 112
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    iget-wide v1, p4, Lz3/r;->t:J

    .line 116
    .line 117
    iput-wide v1, p0, LP3/b;->b0:J

    .line 118
    .line 119
    :cond_3
    :goto_1
    iget-object p4, p0, LP3/b;->c0:Lz3/z;

    .line 120
    .line 121
    if-eqz p4, :cond_7

    .line 122
    .line 123
    iget-wide v1, p4, Lz3/z;->b:J

    .line 124
    .line 125
    invoke-virtual {p0, p1, p2}, LP3/b;->A(J)J

    .line 126
    .line 127
    .line 128
    move-result-wide v3

    .line 129
    cmp-long p4, v1, v3

    .line 130
    .line 131
    if-gtz p4, :cond_7

    .line 132
    .line 133
    iget-object p4, p0, LP3/b;->c0:Lz3/z;

    .line 134
    .line 135
    iget-object v1, p0, LP3/b;->W:Landroid/os/Handler;

    .line 136
    .line 137
    if-eqz v1, :cond_4

    .line 138
    .line 139
    invoke-virtual {v1, p3, p4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    invoke-virtual {p4}, Landroid/os/Message;->sendToTarget()V

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_4
    iget-object v1, p0, LP3/b;->V:Landroidx/media3/exoplayer/c$b;

    .line 148
    .line 149
    iget-object v2, v1, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 150
    .line 151
    iget-object v3, v2, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 152
    .line 153
    invoke-virtual {v3}, Lz3/y;->a()Lz3/y$a;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    :goto_2
    iget-object v4, p4, Lz3/z;->a:[Lz3/z$a;

    .line 158
    .line 159
    array-length v5, v4

    .line 160
    if-ge v0, v5, :cond_5

    .line 161
    .line 162
    aget-object v4, v4, v0

    .line 163
    .line 164
    invoke-interface {v4, v3}, Lz3/z$a;->a(Lz3/y$a;)V

    .line 165
    .line 166
    .line 167
    add-int/2addr v0, p3

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    new-instance v0, Lz3/y;

    .line 170
    .line 171
    invoke-direct {v0, v3}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 172
    .line 173
    .line 174
    iput-object v0, v2, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 175
    .line 176
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->q0()Lz3/y;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iget-object v3, v2, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 181
    .line 182
    invoke-virtual {v0, v3}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    iget-object v4, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 187
    .line 188
    if-nez v3, :cond_6

    .line 189
    .line 190
    iput-object v0, v2, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 191
    .line 192
    new-instance v0, LI3/M;

    .line 193
    .line 194
    invoke-direct {v0, v1}, LI3/M;-><init>(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    const/16 v1, 0xe

    .line 198
    .line 199
    invoke-virtual {v4, v1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 200
    .line 201
    .line 202
    :cond_6
    new-instance v0, LC2/a;

    .line 203
    .line 204
    const/4 v1, 0x3

    .line 205
    invoke-direct {v0, p4, v1}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 206
    .line 207
    .line 208
    const/16 p4, 0x1c

    .line 209
    .line 210
    invoke-virtual {v4, p4, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v4}, LC3/w;->b()V

    .line 214
    .line 215
    .line 216
    :goto_3
    const/4 p4, 0x0

    .line 217
    iput-object p4, p0, LP3/b;->c0:Lz3/z;

    .line 218
    .line 219
    move p4, p3

    .line 220
    goto :goto_4

    .line 221
    :cond_7
    move p4, v0

    .line 222
    :goto_4
    iget-boolean v0, p0, LP3/b;->Z:Z

    .line 223
    .line 224
    if-eqz v0, :cond_0

    .line 225
    .line 226
    iget-object v0, p0, LP3/b;->c0:Lz3/z;

    .line 227
    .line 228
    if-nez v0, :cond_0

    .line 229
    .line 230
    iput-boolean p3, p0, LP3/b;->a0:Z

    .line 231
    .line 232
    goto/16 :goto_0

    .line 233
    .line 234
    :cond_8
    return-void
.end method

.method public final w([Lz3/r;JJLR3/v$b;)V
    .locals 2

    .line 1
    const/4 p2, 0x0

    .line 2
    aget-object p1, p1, p2

    .line 3
    .line 4
    iget-object p2, p0, LP3/b;->U:LP3/a$a;

    .line 5
    .line 6
    invoke-virtual {p2, p1}, LP3/a$a;->a(Lz3/r;)Lde/f;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LP3/b;->Y:Lde/f;

    .line 11
    .line 12
    iget-object p1, p0, LP3/b;->c0:Lz3/z;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-wide p2, p0, LP3/b;->d0:J

    .line 17
    .line 18
    iget-wide v0, p1, Lz3/z;->b:J

    .line 19
    .line 20
    add-long/2addr p2, v0

    .line 21
    sub-long/2addr p2, p4

    .line 22
    cmp-long p6, v0, p2

    .line 23
    .line 24
    if-nez p6, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p6, Lz3/z;

    .line 28
    .line 29
    iget-object p1, p1, Lz3/z;->a:[Lz3/z$a;

    .line 30
    .line 31
    invoke-direct {p6, p2, p3, p1}, Lz3/z;-><init>(J[Lz3/z$a;)V

    .line 32
    .line 33
    .line 34
    move-object p1, p6

    .line 35
    :goto_0
    iput-object p1, p0, LP3/b;->c0:Lz3/z;

    .line 36
    .line 37
    :cond_1
    iput-wide p4, p0, LP3/b;->d0:J

    .line 38
    .line 39
    return-void
.end method

.method public final z(Lz3/z;Ljava/util/ArrayList;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p1, Lz3/z;->a:[Lz3/z$a;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_2

    .line 6
    .line 7
    aget-object v2, v1, v0

    .line 8
    .line 9
    invoke-interface {v2}, Lz3/z$a;->getWrappedMetadataFormat()Lz3/r;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    iget-object v3, p0, LP3/b;->U:LP3/a$a;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, LP3/a$a;->b(Lz3/r;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {v3, v2}, LP3/a$a;->a(Lz3/r;)Lde/f;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    aget-object v1, v1, v0

    .line 28
    .line 29
    invoke-interface {v1}, Lz3/z$a;->getWrappedMetadataBytes()[B

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, LP3/b;->X:Li4/a;

    .line 37
    .line 38
    invoke-virtual {v3}, LH3/f;->g()V

    .line 39
    .line 40
    .line 41
    array-length v4, v1

    .line 42
    invoke-virtual {v3, v4}, LH3/f;->o(I)V

    .line 43
    .line 44
    .line 45
    iget-object v4, v3, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    sget v5, LC3/d0;->a:I

    .line 48
    .line 49
    invoke-virtual {v4, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, LH3/f;->p()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Lde/f;->J0(Li4/a;)Lz3/z;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0, v1, p2}, LP3/b;->z(Lz3/z;Ljava/util/ArrayList;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    aget-object v1, v1, v0

    .line 66
    .line 67
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    return-void
.end method
