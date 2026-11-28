.class public final LV/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV/n;
.implements LW/Y;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/Object;

.field public final c:Z

.field public final d:I

.field public final e:LO1/n;

.field public final f:I

.field public final g:I

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lm1/y0;",
            ">;"
        }
    .end annotation
.end field

.field public final i:J

.field public final j:Ljava/lang/Object;

.field public final k:LW/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/A<",
            "LV/I;",
            ">;"
        }
    .end annotation
.end field

.field public final l:J

.field public final m:I

.field public final n:I

.field public final o:I

.field public final p:I

.field public q:I

.field public r:I

.field public s:I

.field public final t:J

.field public u:J

.field public v:I

.field public w:I

.field public x:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ILjava/lang/Object;IILO1/n;IILjava/util/List;JLjava/lang/Object;LW/A;JII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LV/I;->a:I

    .line 3
    iput-object p2, p0, LV/I;->b:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LV/I;->c:Z

    .line 5
    iput p3, p0, LV/I;->d:I

    .line 6
    iput-object p5, p0, LV/I;->e:LO1/n;

    .line 7
    iput p6, p0, LV/I;->f:I

    .line 8
    iput p7, p0, LV/I;->g:I

    .line 9
    iput-object p8, p0, LV/I;->h:Ljava/util/List;

    .line 10
    iput-wide p9, p0, LV/I;->i:J

    .line 11
    iput-object p11, p0, LV/I;->j:Ljava/lang/Object;

    .line 12
    iput-object p12, p0, LV/I;->k:LW/A;

    .line 13
    iput-wide p13, p0, LV/I;->l:J

    .line 14
    iput p15, p0, LV/I;->m:I

    move/from16 p1, p16

    .line 15
    iput p1, p0, LV/I;->n:I

    const/high16 p1, -0x80000000

    .line 16
    iput p1, p0, LV/I;->q:I

    .line 17
    move-object p1, p8

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    const/4 p2, 0x0

    move p3, p2

    move p5, p3

    :goto_0
    if-ge p3, p1, :cond_1

    .line 18
    invoke-interface {p8, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p6

    .line 19
    check-cast p6, Lm1/y0;

    .line 20
    iget-boolean p7, p0, LV/I;->c:Z

    if-eqz p7, :cond_0

    .line 21
    iget p6, p6, Lm1/y0;->b:I

    goto :goto_1

    .line 22
    :cond_0
    iget p6, p6, Lm1/y0;->a:I

    .line 23
    :goto_1
    invoke-static {p5, p6}, Ljava/lang/Math;->max(II)I

    move-result p5

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    .line 24
    :cond_1
    iput p5, p0, LV/I;->o:I

    add-int/2addr p4, p5

    if-gez p4, :cond_2

    goto :goto_2

    :cond_2
    move p2, p4

    .line 25
    :goto_2
    iput p2, p0, LV/I;->p:I

    .line 26
    iget-boolean p1, p0, LV/I;->c:Z

    const-wide p2, 0xffffffffL

    const/16 p4, 0x20

    if-eqz p1, :cond_3

    .line 27
    iget p1, p0, LV/I;->d:I

    int-to-long p6, p1

    shl-long/2addr p6, p4

    int-to-long p4, p5

    and-long p1, p4, p2

    or-long/2addr p1, p6

    goto :goto_3

    .line 28
    :cond_3
    iget p1, p0, LV/I;->d:I

    int-to-long p5, p5

    shl-long p4, p5, p4

    int-to-long p6, p1

    and-long p1, p6, p2

    or-long/2addr p1, p4

    .line 29
    :goto_3
    iput-wide p1, p0, LV/I;->t:J

    const-wide/16 p1, 0x0

    .line 30
    iput-wide p1, p0, LV/I;->u:J

    const/4 p1, -0x1

    .line 31
    iput p1, p0, LV/I;->v:I

    .line 32
    iput p1, p0, LV/I;->w:I

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LV/I;->t:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/I;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, LV/I;->l:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, LV/I;->u:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LV/I;->n:I

    .line 2
    .line 3
    return p0
.end method

.method public final f()I
    .locals 0

    .line 1
    iget p0, p0, LV/I;->v:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LV/I;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getIndex()I
    .locals 0

    .line 1
    iget p0, p0, LV/I;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LV/I;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()I
    .locals 0

    .line 1
    iget p0, p0, LV/I;->w:I

    .line 2
    .line 3
    return p0
.end method

.method public final i(IIII)V
    .locals 7

    .line 1
    const/4 v5, -0x1

    .line 2
    const/4 v6, -0x1

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, LV/I;->q(IIIIII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j()I
    .locals 0

    .line 1
    iget p0, p0, LV/I;->p:I

    .line 2
    .line 3
    return p0
.end method

.method public final k(I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LV/I;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/y0;

    .line 8
    .line 9
    invoke-interface {p0}, Lm1/e0;->d()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final l()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LV/I;->x:Z

    .line 3
    .line 4
    return-void
.end method

.method public final m(I)J
    .locals 0

    .line 1
    iget-wide p0, p0, LV/I;->u:J

    .line 2
    .line 3
    return-wide p0
.end method

.method public final n()I
    .locals 0

    .line 1
    iget p0, p0, LV/I;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public final o(J)I
    .locals 2

    .line 1
    iget-boolean p0, p0, LV/I;->c:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-wide v0, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long p0, p1, v0

    .line 11
    .line 12
    :goto_0
    long-to-int p0, p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/16 p0, 0x20

    .line 15
    .line 16
    shr-long p0, p1, p0

    .line 17
    .line 18
    goto :goto_0
.end method

.method public final p(Lm1/y0$a;Z)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LV/I;->q:I

    .line 6
    .line 7
    const/high16 v3, -0x80000000

    .line 8
    .line 9
    if-eq v2, v3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v2, "position() should be called first"

    .line 13
    .line 14
    invoke-static {v2}, LR/d;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object v2, v0, LV/I;->h:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_1
    if-ge v4, v3, :cond_c

    .line 25
    .line 26
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lm1/y0;

    .line 31
    .line 32
    iget v6, v0, LV/I;->r:I

    .line 33
    .line 34
    iget-boolean v7, v0, LV/I;->c:Z

    .line 35
    .line 36
    if-eqz v7, :cond_1

    .line 37
    .line 38
    iget v8, v5, Lm1/y0;->b:I

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    iget v8, v5, Lm1/y0;->a:I

    .line 42
    .line 43
    :goto_2
    sub-int/2addr v6, v8

    .line 44
    iget v8, v0, LV/I;->s:I

    .line 45
    .line 46
    iget-wide v9, v0, LV/I;->u:J

    .line 47
    .line 48
    iget-object v11, v0, LV/I;->k:LW/A;

    .line 49
    .line 50
    iget-object v12, v0, LV/I;->b:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-virtual {v11, v4, v12}, LW/A;->a(ILjava/lang/Object;)LW/s;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    const/4 v12, 0x0

    .line 57
    if-eqz v11, :cond_7

    .line 58
    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    iput-wide v9, v11, LW/s;->r:J

    .line 62
    .line 63
    move-object v15, v2

    .line 64
    move/from16 v16, v3

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_2
    iget-wide v13, v11, LW/s;->r:J

    .line 68
    .line 69
    move-object v15, v2

    .line 70
    move/from16 v16, v3

    .line 71
    .line 72
    sget-wide v2, LW/s;->s:J

    .line 73
    .line 74
    invoke-static {v13, v14, v2, v3}, LO1/j;->b(JJ)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_3

    .line 79
    .line 80
    iget-wide v2, v11, LW/s;->r:J

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    move-wide v2, v9

    .line 84
    :goto_3
    iget-object v13, v11, LW/s;->q:Lz0/C0;

    .line 85
    .line 86
    invoke-virtual {v13}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v13

    .line 90
    check-cast v13, LO1/j;

    .line 91
    .line 92
    iget-wide v13, v13, LO1/j;->a:J

    .line 93
    .line 94
    invoke-static {v2, v3, v13, v14}, LO1/j;->d(JJ)J

    .line 95
    .line 96
    .line 97
    move-result-wide v2

    .line 98
    invoke-virtual {v0, v9, v10}, LV/I;->o(J)I

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-gt v13, v6, :cond_4

    .line 103
    .line 104
    invoke-virtual {v0, v2, v3}, LV/I;->o(J)I

    .line 105
    .line 106
    .line 107
    move-result v13

    .line 108
    if-le v13, v6, :cond_5

    .line 109
    .line 110
    :cond_4
    invoke-virtual {v0, v9, v10}, LV/I;->o(J)I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-lt v6, v8, :cond_6

    .line 115
    .line 116
    invoke-virtual {v0, v2, v3}, LV/I;->o(J)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-lt v6, v8, :cond_6

    .line 121
    .line 122
    :cond_5
    iget-object v6, v11, LW/s;->h:Lz0/C0;

    .line 123
    .line 124
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    check-cast v6, Ljava/lang/Boolean;

    .line 129
    .line 130
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_6

    .line 135
    .line 136
    new-instance v6, LW/y;

    .line 137
    .line 138
    invoke-direct {v6, v11, v12}, LW/y;-><init>(LW/s;Lkotlin/coroutines/Continuation;)V

    .line 139
    .line 140
    .line 141
    const/4 v8, 0x3

    .line 142
    iget-object v9, v11, LW/s;->a:LNj/G;

    .line 143
    .line 144
    invoke-static {v9, v12, v12, v6, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 145
    .line 146
    .line 147
    :cond_6
    move-wide v9, v2

    .line 148
    :goto_4
    iget-object v12, v11, LW/s;->n:LY0/e;

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_7
    move-object v15, v2

    .line 152
    move/from16 v16, v3

    .line 153
    .line 154
    :goto_5
    iget-wide v2, v0, LV/I;->i:J

    .line 155
    .line 156
    invoke-static {v9, v10, v2, v3}, LO1/j;->d(JJ)J

    .line 157
    .line 158
    .line 159
    move-result-wide v2

    .line 160
    if-nez p2, :cond_8

    .line 161
    .line 162
    if-eqz v11, :cond_8

    .line 163
    .line 164
    iput-wide v2, v11, LW/s;->m:J

    .line 165
    .line 166
    :cond_8
    if-eqz v7, :cond_a

    .line 167
    .line 168
    if-eqz v12, :cond_9

    .line 169
    .line 170
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    invoke-static {v1, v5}, Lm1/y0$a;->b(Lm1/y0$a;Lm1/y0;)V

    .line 174
    .line 175
    .line 176
    iget-wide v6, v5, Lm1/y0;->e:J

    .line 177
    .line 178
    invoke-static {v2, v3, v6, v7}, LO1/j;->d(JJ)J

    .line 179
    .line 180
    .line 181
    move-result-wide v2

    .line 182
    const/4 v6, 0x0

    .line 183
    invoke-virtual {v5, v2, v3, v6, v12}, Lm1/y0;->W(JFLY0/e;)V

    .line 184
    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_9
    invoke-static {v1, v5, v2, v3}, Lm1/y0$a;->q(Lm1/y0$a;Lm1/y0;J)V

    .line 188
    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_a
    if-eqz v12, :cond_b

    .line 192
    .line 193
    invoke-static {v1, v5, v2, v3, v12}, Lm1/y0$a;->n(Lm1/y0$a;Lm1/y0;JLY0/e;)V

    .line 194
    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_b
    invoke-static {v1, v5, v2, v3}, Lm1/y0$a;->m(Lm1/y0$a;Lm1/y0;J)V

    .line 198
    .line 199
    .line 200
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 201
    .line 202
    move-object v2, v15

    .line 203
    move/from16 v3, v16

    .line 204
    .line 205
    goto/16 :goto_1

    .line 206
    .line 207
    :cond_c
    return-void
.end method

.method public final q(IIIIII)V
    .locals 5

    .line 1
    iget-boolean v0, p0, LV/I;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move v1, p4

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v1, p3

    .line 8
    :goto_0
    iput v1, p0, LV/I;->q:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    move p3, p4

    .line 14
    :goto_1
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object p4, p0, LV/I;->e:LO1/n;

    .line 17
    .line 18
    sget-object v2, LO1/n;->Rtl:LO1/n;

    .line 19
    .line 20
    if-ne p4, v2, :cond_2

    .line 21
    .line 22
    sub-int/2addr p3, p2

    .line 23
    iget p2, p0, LV/I;->d:I

    .line 24
    .line 25
    sub-int p2, p3, p2

    .line 26
    .line 27
    :cond_2
    const-wide p3, 0xffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    const/16 v2, 0x20

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    int-to-long v3, p2

    .line 37
    shl-long v2, v3, v2

    .line 38
    .line 39
    int-to-long p1, p1

    .line 40
    :goto_2
    and-long/2addr p1, p3

    .line 41
    or-long/2addr p1, v2

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    int-to-long v3, p1

    .line 44
    shl-long v2, v3, v2

    .line 45
    .line 46
    int-to-long p1, p2

    .line 47
    goto :goto_2

    .line 48
    :goto_3
    iput-wide p1, p0, LV/I;->u:J

    .line 49
    .line 50
    iput p5, p0, LV/I;->v:I

    .line 51
    .line 52
    iput p6, p0, LV/I;->w:I

    .line 53
    .line 54
    iget p1, p0, LV/I;->f:I

    .line 55
    .line 56
    neg-int p1, p1

    .line 57
    iput p1, p0, LV/I;->r:I

    .line 58
    .line 59
    iget p1, p0, LV/I;->g:I

    .line 60
    .line 61
    add-int/2addr v1, p1

    .line 62
    iput v1, p0, LV/I;->s:I

    .line 63
    .line 64
    return-void
.end method
