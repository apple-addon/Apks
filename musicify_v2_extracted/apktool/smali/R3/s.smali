.class public final LR3/s;
.super LR3/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/s$a;,
        LR3/s$b;
    }
.end annotation


# instance fields
.field public final l:Z

.field public final m:Lz3/M$d;

.field public final n:Lz3/M$b;

.field public o:LR3/s$a;

.field public p:LR3/r;

.field public q:Z

.field public r:Z

.field public s:Z


# direct methods
.method public constructor <init>(LR3/v;Z)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LR3/V;-><init>(LR3/v;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LR3/v;->k()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    move p2, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iput-boolean p2, p0, LR3/s;->l:Z

    .line 17
    .line 18
    new-instance p2, Lz3/M$d;

    .line 19
    .line 20
    invoke-direct {p2}, Lz3/M$d;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, LR3/s;->m:Lz3/M$d;

    .line 24
    .line 25
    new-instance p2, Lz3/M$b;

    .line 26
    .line 27
    invoke-direct {p2}, Lz3/M$b;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, LR3/s;->n:Lz3/M$b;

    .line 31
    .line 32
    invoke-interface {p1}, LR3/v;->l()Lz3/M;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    new-instance p1, LR3/s$a;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-direct {p1, p2, v1, v1}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LR3/s;->o:LR3/s$a;

    .line 45
    .line 46
    iput-boolean v0, p0, LR3/s;->s:Z

    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-interface {p1}, LR3/v;->b()Lz3/w;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance p2, LR3/s$a;

    .line 54
    .line 55
    new-instance v0, LR3/s$b;

    .line 56
    .line 57
    invoke-direct {v0, p1}, LR3/s$b;-><init>(Lz3/w;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lz3/M$d;->r:Ljava/lang/Object;

    .line 61
    .line 62
    sget-object v1, LR3/s$a;->h:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-direct {p2, v0, p1, v1}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, LR3/s;->o:LR3/s$a;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final A(Lz3/M;)V
    .locals 14

    .line 1
    iget-boolean v0, p0, LR3/s;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 6
    .line 7
    new-instance v1, LR3/s$a;

    .line 8
    .line 9
    iget-object v2, v0, LR3/s$a;->f:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v0, v0, LR3/s$a;->g:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v1, p1, v2, v0}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LR3/s;->o:LR3/s$a;

    .line 17
    .line 18
    iget-object p1, p0, LR3/s;->p:LR3/r;

    .line 19
    .line 20
    if-eqz p1, :cond_6

    .line 21
    .line 22
    iget-wide v0, p1, LR3/r;->h:J

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, LR3/s;->E(J)Z

    .line 25
    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-boolean v0, p0, LR3/s;->s:Z

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 40
    .line 41
    new-instance v1, LR3/s$a;

    .line 42
    .line 43
    iget-object v2, v0, LR3/s$a;->f:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v0, v0, LR3/s$a;->g:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-direct {v1, p1, v2, v0}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    sget-object v0, Lz3/M$d;->r:Ljava/lang/Object;

    .line 52
    .line 53
    sget-object v1, LR3/s$a;->h:Ljava/lang/Object;

    .line 54
    .line 55
    new-instance v2, LR3/s$a;

    .line 56
    .line 57
    invoke-direct {v2, p1, v0, v1}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move-object v1, v2

    .line 61
    :goto_0
    iput-object v1, p0, LR3/s;->o:LR3/s$a;

    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :cond_2
    const/4 v0, 0x0

    .line 66
    iget-object v1, p0, LR3/s;->m:Lz3/M$d;

    .line 67
    .line 68
    invoke-virtual {p1, v0, v1}, Lz3/M;->n(ILz3/M$d;)V

    .line 69
    .line 70
    .line 71
    iget-wide v2, v1, Lz3/M$d;->m:J

    .line 72
    .line 73
    iget-object v4, v1, Lz3/M$d;->a:Ljava/lang/Object;

    .line 74
    .line 75
    iget-object v5, p0, LR3/s;->p:LR3/r;

    .line 76
    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    iget-object v6, p0, LR3/s;->o:LR3/s$a;

    .line 80
    .line 81
    iget-object v7, v5, LR3/r;->a:LR3/v$b;

    .line 82
    .line 83
    iget-object v7, v7, LR3/v$b;->a:Ljava/lang/Object;

    .line 84
    .line 85
    iget-object v8, p0, LR3/s;->n:Lz3/M$b;

    .line 86
    .line 87
    invoke-virtual {v6, v7, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 88
    .line 89
    .line 90
    iget-wide v6, v8, Lz3/M$b;->e:J

    .line 91
    .line 92
    iget-wide v8, v5, LR3/r;->b:J

    .line 93
    .line 94
    add-long/2addr v6, v8

    .line 95
    iget-object v5, p0, LR3/s;->o:LR3/s$a;

    .line 96
    .line 97
    const-wide/16 v8, 0x0

    .line 98
    .line 99
    invoke-virtual {v5, v0, v1, v8, v9}, LR3/s$a;->m(ILz3/M$d;J)Lz3/M$d;

    .line 100
    .line 101
    .line 102
    iget-wide v0, v1, Lz3/M$d;->m:J

    .line 103
    .line 104
    cmp-long v0, v6, v0

    .line 105
    .line 106
    if-eqz v0, :cond_3

    .line 107
    .line 108
    move-wide v12, v6

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    move-wide v12, v2

    .line 111
    :goto_1
    const/4 v11, 0x0

    .line 112
    iget-object v9, p0, LR3/s;->m:Lz3/M$d;

    .line 113
    .line 114
    iget-object v10, p0, LR3/s;->n:Lz3/M$b;

    .line 115
    .line 116
    move-object v8, p1

    .line 117
    invoke-virtual/range {v8 .. v13}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 122
    .line 123
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p1, Ljava/lang/Long;

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 128
    .line 129
    .line 130
    move-result-wide v1

    .line 131
    iget-boolean p1, p0, LR3/s;->s:Z

    .line 132
    .line 133
    if-eqz p1, :cond_4

    .line 134
    .line 135
    iget-object p1, p0, LR3/s;->o:LR3/s$a;

    .line 136
    .line 137
    new-instance v0, LR3/s$a;

    .line 138
    .line 139
    iget-object v3, p1, LR3/s$a;->f:Ljava/lang/Object;

    .line 140
    .line 141
    iget-object p1, p1, LR3/s$a;->g:Ljava/lang/Object;

    .line 142
    .line 143
    invoke-direct {v0, v8, v3, p1}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_4
    new-instance p1, LR3/s$a;

    .line 148
    .line 149
    invoke-direct {p1, v8, v4, v0}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    move-object v0, p1

    .line 153
    :goto_2
    iput-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 154
    .line 155
    iget-object p1, p0, LR3/s;->p:LR3/r;

    .line 156
    .line 157
    if-eqz p1, :cond_6

    .line 158
    .line 159
    invoke-virtual {p0, v1, v2}, LR3/s;->E(J)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_6

    .line 164
    .line 165
    iget-object p1, p1, LR3/r;->a:LR3/v$b;

    .line 166
    .line 167
    iget-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 168
    .line 169
    iget-object v0, v0, LR3/s$a;->g:Ljava/lang/Object;

    .line 170
    .line 171
    iget-object v1, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 172
    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    sget-object v0, LR3/s$a;->h:Ljava/lang/Object;

    .line 176
    .line 177
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-eqz v0, :cond_5

    .line 182
    .line 183
    iget-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 184
    .line 185
    iget-object v1, v0, LR3/s$a;->g:Ljava/lang/Object;

    .line 186
    .line 187
    :cond_5
    invoke-virtual {p1, v1}, LR3/v$b;->a(Ljava/lang/Object;)LR3/v$b;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    goto :goto_4

    .line 192
    :cond_6
    :goto_3
    const/4 p1, 0x0

    .line 193
    :goto_4
    const/4 v0, 0x1

    .line 194
    iput-boolean v0, p0, LR3/s;->s:Z

    .line 195
    .line 196
    iput-boolean v0, p0, LR3/s;->r:Z

    .line 197
    .line 198
    iget-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 199
    .line 200
    invoke-virtual {p0, v0}, LR3/a;->s(Lz3/M;)V

    .line 201
    .line 202
    .line 203
    if-eqz p1, :cond_7

    .line 204
    .line 205
    iget-object p0, p0, LR3/s;->p:LR3/r;

    .line 206
    .line 207
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0, p1}, LR3/r;->e(LR3/v$b;)V

    .line 211
    .line 212
    .line 213
    :cond_7
    return-void
.end method

.method public final C()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LR3/s;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LR3/s;->q:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LR3/V;->B()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final D(LR3/v$b;LV3/b;J)LR3/r;
    .locals 1

    .line 1
    new-instance v0, LR3/r;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LR3/r;-><init>(LR3/v$b;LV3/b;J)V

    .line 4
    .line 5
    .line 6
    iget-object p2, v0, LR3/r;->d:LR3/v;

    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    move p2, p3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p2, 0x0

    .line 14
    :goto_0
    invoke-static {p2}, LF3/m;->y(Z)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, LR3/V;->k:LR3/v;

    .line 18
    .line 19
    iput-object p2, v0, LR3/r;->d:LR3/v;

    .line 20
    .line 21
    iget-boolean p2, p0, LR3/s;->r:Z

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    iget-object p2, p0, LR3/s;->o:LR3/s$a;

    .line 26
    .line 27
    iget-object p2, p2, LR3/s$a;->g:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object p3, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    sget-object p2, LR3/s$a;->h:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-virtual {p3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    iget-object p0, p0, LR3/s;->o:LR3/s$a;

    .line 42
    .line 43
    iget-object p3, p0, LR3/s$a;->g:Ljava/lang/Object;

    .line 44
    .line 45
    :cond_1
    invoke-virtual {p1, p3}, LR3/v$b;->a(Ljava/lang/Object;)LR3/v$b;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {v0, p0}, LR3/r;->e(LR3/v$b;)V

    .line 50
    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    iput-object v0, p0, LR3/s;->p:LR3/r;

    .line 54
    .line 55
    iget-boolean p1, p0, LR3/s;->q:Z

    .line 56
    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    iput-boolean p3, p0, LR3/s;->q:Z

    .line 60
    .line 61
    invoke-virtual {p0}, LR3/V;->B()V

    .line 62
    .line 63
    .line 64
    :cond_3
    return-object v0
.end method

.method public final E(J)Z
    .locals 5

    .line 1
    iget-object v0, p0, LR3/s;->p:LR3/r;

    .line 2
    .line 3
    iget-object v1, p0, LR3/s;->o:LR3/s$a;

    .line 4
    .line 5
    iget-object v2, v0, LR3/r;->a:LR3/v$b;

    .line 6
    .line 7
    iget-object v2, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, LR3/s$a;->b(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, -0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    return v3

    .line 18
    :cond_0
    iget-object v2, p0, LR3/s;->o:LR3/s$a;

    .line 19
    .line 20
    iget-object p0, p0, LR3/s;->n:Lz3/M$b;

    .line 21
    .line 22
    invoke-virtual {v2, v1, p0, v3}, LR3/s$a;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 23
    .line 24
    .line 25
    iget-wide v1, p0, Lz3/M$b;->d:J

    .line 26
    .line 27
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    cmp-long p0, v1, v3

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    cmp-long p0, p1, v1

    .line 37
    .line 38
    if-ltz p0, :cond_1

    .line 39
    .line 40
    const-wide/16 p0, 0x1

    .line 41
    .line 42
    sub-long/2addr v1, p0

    .line 43
    const-wide/16 p0, 0x0

    .line 44
    .line 45
    invoke-static {p0, p1, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 46
    .line 47
    .line 48
    move-result-wide p1

    .line 49
    :cond_1
    iput-wide p1, v0, LR3/r;->h:J

    .line 50
    .line 51
    const/4 p0, 0x1

    .line 52
    return p0
.end method

.method public final g(Lz3/w;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LR3/v;->g(Lz3/w;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final bridge synthetic h(LR3/v$b;LV3/b;J)LR3/u;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LR3/s;->D(LR3/v$b;LV3/b;J)LR3/r;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final i(Lz3/w;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LR3/s;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 6
    .line 7
    iget-object v1, v0, LR3/o;->e:Lz3/M;

    .line 8
    .line 9
    sget v2, LR3/S;->g:I

    .line 10
    .line 11
    instance-of v2, v1, LR3/S;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    new-instance v2, LR3/S;

    .line 16
    .line 17
    check-cast v1, LR3/S;

    .line 18
    .line 19
    iget-object v1, v1, LR3/o;->e:Lz3/M;

    .line 20
    .line 21
    invoke-direct {v2, v1, p1}, LR3/S;-><init>(Lz3/M;Lz3/w;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v2, LR3/S;

    .line 26
    .line 27
    invoke-direct {v2, v1, p1}, LR3/S;-><init>(Lz3/M;Lz3/w;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    new-instance v1, LR3/s$a;

    .line 31
    .line 32
    iget-object v3, v0, LR3/s$a;->f:Ljava/lang/Object;

    .line 33
    .line 34
    iget-object v0, v0, LR3/s$a;->g:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-direct {v1, v2, v3, v0}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, LR3/s;->o:LR3/s$a;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance v0, LR3/s$a;

    .line 43
    .line 44
    new-instance v1, LR3/s$b;

    .line 45
    .line 46
    invoke-direct {v1, p1}, LR3/s$b;-><init>(Lz3/w;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lz3/M$d;->r:Ljava/lang/Object;

    .line 50
    .line 51
    sget-object v3, LR3/s$a;->h:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-direct {v0, v1, v2, v3}, LR3/s$a;-><init>(Lz3/M;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, LR3/s;->o:LR3/s$a;

    .line 57
    .line 58
    :goto_1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 59
    .line 60
    invoke-interface {p0, p1}, LR3/v;->i(Lz3/w;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final j(LR3/u;)V
    .locals 2

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LR3/r;

    .line 3
    .line 4
    iget-object v1, v0, LR3/r;->e:LR3/u;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v0, LR3/r;->d:LR3/v;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, LR3/r;->e:LR3/u;

    .line 14
    .line 15
    invoke-interface {v1, v0}, LR3/v;->j(LR3/u;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, LR3/s;->p:LR3/r;

    .line 19
    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, LR3/s;->p:LR3/r;

    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final t()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LR3/s;->r:Z

    .line 3
    .line 4
    iput-boolean v0, p0, LR3/s;->q:Z

    .line 5
    .line 6
    invoke-super {p0}, LR3/g;->t()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final z(LR3/v$b;)LR3/v$b;
    .locals 1

    .line 1
    iget-object v0, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object p0, p0, LR3/s;->o:LR3/s$a;

    .line 4
    .line 5
    iget-object p0, p0, LR3/s$a;->g:Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    sget-object v0, LR3/s$a;->h:Ljava/lang/Object;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1, v0}, LR3/v$b;->a(Ljava/lang/Object;)LR3/v$b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
