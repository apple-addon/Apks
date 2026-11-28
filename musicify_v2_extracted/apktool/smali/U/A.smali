.class public final LU/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU/l;
.implements LW/Y;


# instance fields
.field public final a:I

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lm1/y0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final d:LO0/e$a;

.field public final e:LO0/e$b;

.field public final f:LO1/n;

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:J

.field public final k:Ljava/lang/Object;

.field public final l:Ljava/lang/Object;

.field public final m:LW/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/A<",
            "LU/A;",
            ">;"
        }
    .end annotation
.end field

.field public final n:J

.field public o:I

.field public final p:I

.field public final q:I

.field public final r:I

.field public final s:I

.field public t:Z

.field public u:I

.field public v:I

.field public w:I

.field public final x:[I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ILjava/util/List;ZLO0/e$a;LO0/e$b;LO1/n;IIIJLjava/lang/Object;Ljava/lang/Object;LW/A;J)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LU/A;->a:I

    .line 3
    iput-object p2, p0, LU/A;->b:Ljava/util/List;

    .line 4
    iput-boolean p3, p0, LU/A;->c:Z

    .line 5
    iput-object p4, p0, LU/A;->d:LO0/e$a;

    .line 6
    iput-object p5, p0, LU/A;->e:LO0/e$b;

    .line 7
    iput-object p6, p0, LU/A;->f:LO1/n;

    .line 8
    iput p7, p0, LU/A;->g:I

    .line 9
    iput p8, p0, LU/A;->h:I

    .line 10
    iput p9, p0, LU/A;->i:I

    .line 11
    iput-wide p10, p0, LU/A;->j:J

    .line 12
    iput-object p12, p0, LU/A;->k:Ljava/lang/Object;

    move-object/from16 p1, p13

    .line 13
    iput-object p1, p0, LU/A;->l:Ljava/lang/Object;

    move-object/from16 p1, p14

    .line 14
    iput-object p1, p0, LU/A;->m:LW/A;

    move-wide/from16 p3, p15

    .line 15
    iput-wide p3, p0, LU/A;->n:J

    const/4 p1, 0x1

    .line 16
    iput p1, p0, LU/A;->q:I

    const/high16 p1, -0x80000000

    .line 17
    iput p1, p0, LU/A;->u:I

    .line 18
    move-object p1, p2

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    const/4 p3, 0x0

    move p4, p3

    move p5, p4

    move p6, p5

    :goto_0
    if-ge p4, p1, :cond_2

    .line 19
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    .line 20
    check-cast v0, Lm1/y0;

    .line 21
    iget-boolean v1, p0, LU/A;->c:Z

    if-eqz v1, :cond_0

    .line 22
    iget v2, v0, Lm1/y0;->b:I

    goto :goto_1

    .line 23
    :cond_0
    iget v2, v0, Lm1/y0;->a:I

    :goto_1
    add-int/2addr p5, v2

    if-nez v1, :cond_1

    .line 24
    iget v0, v0, Lm1/y0;->b:I

    goto :goto_2

    .line 25
    :cond_1
    iget v0, v0, Lm1/y0;->a:I

    .line 26
    :goto_2
    invoke-static {p6, v0}, Ljava/lang/Math;->max(II)I

    move-result p6

    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    .line 27
    :cond_2
    iput p5, p0, LU/A;->p:I

    .line 28
    iget p1, p0, LU/A;->i:I

    add-int/2addr p5, p1

    if-gez p5, :cond_3

    goto :goto_3

    :cond_3
    move p3, p5

    :goto_3
    iput p3, p0, LU/A;->r:I

    .line 29
    iput p6, p0, LU/A;->s:I

    .line 30
    iget-object p1, p0, LU/A;->b:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    mul-int/lit8 p1, p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, LU/A;->x:[I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LU/A;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/A;->b:Ljava/util/List;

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
    iget-wide v0, p0, LU/A;->n:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d(J)I
    .locals 2

    .line 1
    iget-boolean p0, p0, LU/A;->c:Z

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

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LU/A;->q:I

    .line 2
    .line 3
    return p0
.end method

.method public final f(Lm1/y0$a;Z)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LU/A;->u:I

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
    iget-object v2, v0, LU/A;->b:Ljava/util/List;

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
    iget v6, v0, LU/A;->v:I

    .line 33
    .line 34
    iget-boolean v7, v0, LU/A;->c:Z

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
    iget v8, v0, LU/A;->w:I

    .line 45
    .line 46
    invoke-virtual {v0, v4}, LU/A;->m(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v9

    .line 50
    iget-object v11, v0, LU/A;->m:LW/A;

    .line 51
    .line 52
    iget-object v12, v0, LU/A;->k:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-virtual {v11, v4, v12}, LW/A;->a(ILjava/lang/Object;)LW/s;

    .line 55
    .line 56
    .line 57
    move-result-object v11

    .line 58
    const/4 v12, 0x0

    .line 59
    if-eqz v11, :cond_7

    .line 60
    .line 61
    if-eqz p2, :cond_2

    .line 62
    .line 63
    iput-wide v9, v11, LW/s;->r:J

    .line 64
    .line 65
    move-object v15, v2

    .line 66
    move/from16 v16, v3

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_2
    iget-wide v13, v11, LW/s;->r:J

    .line 70
    .line 71
    move-object v15, v2

    .line 72
    move/from16 v16, v3

    .line 73
    .line 74
    sget-wide v2, LW/s;->s:J

    .line 75
    .line 76
    invoke-static {v13, v14, v2, v3}, LO1/j;->b(JJ)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_3

    .line 81
    .line 82
    iget-wide v9, v11, LW/s;->r:J

    .line 83
    .line 84
    :cond_3
    iget-object v2, v11, LW/s;->q:Lz0/C0;

    .line 85
    .line 86
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, LO1/j;

    .line 91
    .line 92
    iget-wide v2, v2, LO1/j;->a:J

    .line 93
    .line 94
    invoke-static {v9, v10, v2, v3}, LO1/j;->d(JJ)J

    .line 95
    .line 96
    .line 97
    move-result-wide v2

    .line 98
    invoke-virtual {v0, v9, v10}, LU/A;->d(J)I

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-gt v13, v6, :cond_4

    .line 103
    .line 104
    invoke-virtual {v0, v2, v3}, LU/A;->d(J)I

    .line 105
    .line 106
    .line 107
    move-result v13

    .line 108
    if-le v13, v6, :cond_5

    .line 109
    .line 110
    :cond_4
    invoke-virtual {v0, v9, v10}, LU/A;->d(J)I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-lt v6, v8, :cond_6

    .line 115
    .line 116
    invoke-virtual {v0, v2, v3}, LU/A;->d(J)I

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
    :goto_3
    iget-object v12, v11, LW/s;->n:LY0/e;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_7
    move-object v15, v2

    .line 152
    move/from16 v16, v3

    .line 153
    .line 154
    :goto_4
    iget-wide v2, v0, LU/A;->j:J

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
    goto :goto_5

    .line 187
    :cond_9
    invoke-static {v1, v5, v2, v3}, Lm1/y0$a;->q(Lm1/y0$a;Lm1/y0;J)V

    .line 188
    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_a
    if-eqz v12, :cond_b

    .line 192
    .line 193
    invoke-static {v1, v5, v2, v3, v12}, Lm1/y0$a;->n(Lm1/y0$a;Lm1/y0;JLY0/e;)V

    .line 194
    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_b
    invoke-static {v1, v5, v2, v3}, Lm1/y0$a;->m(Lm1/y0$a;Lm1/y0;J)V

    .line 198
    .line 199
    .line 200
    :goto_5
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

.method public final g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU/A;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getIndex()I
    .locals 0

    .line 1
    iget p0, p0, LU/A;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU/A;->k:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSize()I
    .locals 0

    .line 1
    iget p0, p0, LU/A;->p:I

    .line 2
    .line 3
    return p0
.end method

.method public final h(III)V
    .locals 10

    .line 1
    iput p1, p0, LU/A;->o:I

    .line 2
    .line 3
    iget-boolean v0, p0, LU/A;->c:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v1, p3

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, p2

    .line 10
    :goto_0
    iput v1, p0, LU/A;->u:I

    .line 11
    .line 12
    iget-object v1, p0, LU/A;->b:Ljava/util/List;

    .line 13
    .line 14
    move-object v2, v1

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_1
    if-ge v3, v2, :cond_4

    .line 23
    .line 24
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lm1/y0;

    .line 29
    .line 30
    mul-int/lit8 v5, v3, 0x2

    .line 31
    .line 32
    iget-object v6, p0, LU/A;->x:[I

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v7, p0, LU/A;->d:LO0/e$a;

    .line 37
    .line 38
    if-eqz v7, :cond_1

    .line 39
    .line 40
    iget v8, v4, Lm1/y0;->a:I

    .line 41
    .line 42
    iget-object v9, p0, LU/A;->f:LO1/n;

    .line 43
    .line 44
    invoke-virtual {v7, v8, p2, v9}, LO0/e$a;->a(IILO1/n;)I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    aput v7, v6, v5

    .line 49
    .line 50
    add-int/lit8 v5, v5, 0x1

    .line 51
    .line 52
    aput p1, v6, v5

    .line 53
    .line 54
    iget v4, v4, Lm1/y0;->b:I

    .line 55
    .line 56
    :goto_2
    add-int/2addr p1, v4

    .line 57
    goto :goto_3

    .line 58
    :cond_1
    const-string p0, "null horizontalAlignment when isVertical == true"

    .line 59
    .line 60
    invoke-static {p0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 61
    .line 62
    .line 63
    new-instance p0, Lai/h;

    .line 64
    .line 65
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    aput p1, v6, v5

    .line 70
    .line 71
    add-int/lit8 v5, v5, 0x1

    .line 72
    .line 73
    iget-object v7, p0, LU/A;->e:LO0/e$b;

    .line 74
    .line 75
    if-eqz v7, :cond_3

    .line 76
    .line 77
    iget v8, v4, Lm1/y0;->b:I

    .line 78
    .line 79
    invoke-virtual {v7, v8, p3}, LO0/e$b;->a(II)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    aput v7, v6, v5

    .line 84
    .line 85
    iget v4, v4, Lm1/y0;->a:I

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    const-string p0, "null verticalAlignment when isVertical == false"

    .line 92
    .line 93
    invoke-static {p0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 94
    .line 95
    .line 96
    new-instance p0, Lai/h;

    .line 97
    .line 98
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_4
    iget p1, p0, LU/A;->g:I

    .line 103
    .line 104
    neg-int p1, p1

    .line 105
    iput p1, p0, LU/A;->v:I

    .line 106
    .line 107
    iget p1, p0, LU/A;->u:I

    .line 108
    .line 109
    iget p2, p0, LU/A;->h:I

    .line 110
    .line 111
    add-int/2addr p1, p2

    .line 112
    iput p1, p0, LU/A;->w:I

    .line 113
    .line 114
    return-void
.end method

.method public final i(IIII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p3, p4}, LU/A;->h(III)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final j()I
    .locals 0

    .line 1
    iget p0, p0, LU/A;->r:I

    .line 2
    .line 3
    return p0
.end method

.method public final k(I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU/A;->b:Ljava/util/List;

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
    iput-boolean v0, p0, LU/A;->t:Z

    .line 3
    .line 4
    return-void
.end method

.method public final m(I)J
    .locals 5

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const/16 v2, 0x20

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    iget-object v3, p0, LU/A;->b:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    iget-boolean p1, p0, LU/A;->c:Z

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget p0, p0, LU/A;->o:I

    .line 24
    .line 25
    int-to-long v3, v3

    .line 26
    shl-long v2, v3, v2

    .line 27
    .line 28
    int-to-long p0, p0

    .line 29
    and-long/2addr p0, v0

    .line 30
    or-long/2addr p0, v2

    .line 31
    return-wide p0

    .line 32
    :cond_0
    iget p0, p0, LU/A;->o:I

    .line 33
    .line 34
    int-to-long p0, p0

    .line 35
    shl-long/2addr p0, v2

    .line 36
    int-to-long v2, v3

    .line 37
    and-long/2addr v0, v2

    .line 38
    or-long/2addr p0, v0

    .line 39
    return-wide p0

    .line 40
    :cond_1
    mul-int/lit8 p1, p1, 0x2

    .line 41
    .line 42
    iget-object p0, p0, LU/A;->x:[I

    .line 43
    .line 44
    aget v3, p0, p1

    .line 45
    .line 46
    add-int/lit8 p1, p1, 0x1

    .line 47
    .line 48
    aget p0, p0, p1

    .line 49
    .line 50
    int-to-long v3, v3

    .line 51
    shl-long v2, v3, v2

    .line 52
    .line 53
    int-to-long p0, p0

    .line 54
    and-long/2addr p0, v0

    .line 55
    or-long/2addr p0, v2

    .line 56
    return-wide p0
.end method

.method public final n()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
