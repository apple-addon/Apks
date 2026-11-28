.class public final Lo0/q;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/r;
.implements Lo1/G0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/q$a;
    }
.end annotation


# instance fields
.field public L:Ljava/lang/String;

.field public M:Lz1/X;

.field public Q:LD1/f$a;

.field public T:I

.field public U:Z

.field public V:I

.field public W:I

.field public X:LV0/C;

.field public Y:Ljava/util/HashMap;

.field public Z:Lo0/f;

.field public a0:LD1/g;

.field public b0:Lo0/q$a;


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 7

    .line 1
    const/4 v0, 0x7

    .line 2
    iget-object v1, p0, Lo0/q;->a0:LD1/g;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    new-instance v1, LD1/g;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, LD1/g;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lo0/q;->a0:LD1/g;

    .line 12
    .line 13
    :cond_0
    new-instance v2, Lz1/c;

    .line 14
    .line 15
    iget-object v3, p0, Lo0/q;->L:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {v2, v3}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v3, Lw1/H;->a:[Lvi/l;

    .line 21
    .line 22
    sget-object v3, Lw1/D;->B:Lw1/K;

    .line 23
    .line 24
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {p1, v3, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lo0/q;->b0:Lo0/q$a;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iget-boolean v3, v2, Lo0/q$a;->c:Z

    .line 36
    .line 37
    sget-object v4, Lw1/D;->D:Lw1/K;

    .line 38
    .line 39
    sget-object v5, Lw1/H;->a:[Lvi/l;

    .line 40
    .line 41
    const/16 v6, 0x11

    .line 42
    .line 43
    aget-object v6, v5, v6

    .line 44
    .line 45
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-interface {p1, v4, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance v3, Lz1/c;

    .line 53
    .line 54
    iget-object v2, v2, Lo0/q$a;->b:Ljava/lang/String;

    .line 55
    .line 56
    invoke-direct {v3, v2}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v2, Lw1/D;->C:Lw1/K;

    .line 60
    .line 61
    const/16 v4, 0x10

    .line 62
    .line 63
    aget-object v4, v5, v4

    .line 64
    .line 65
    invoke-interface {p1, v2, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    new-instance v2, LS/g0;

    .line 69
    .line 70
    invoke-direct {v2, p0, v0}, LS/g0;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lw1/p;->l:Lw1/K;

    .line 74
    .line 75
    new-instance v3, Lw1/a;

    .line 76
    .line 77
    const/4 v4, 0x0

    .line 78
    invoke-direct {v3, v4, v2}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, v0, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance v0, LU5/G;

    .line 85
    .line 86
    const/16 v2, 0xb

    .line 87
    .line 88
    invoke-direct {v0, p0, v2}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    sget-object v2, Lw1/p;->m:Lw1/K;

    .line 92
    .line 93
    new-instance v3, Lw1/a;

    .line 94
    .line 95
    invoke-direct {v3, v4, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p1, v2, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    new-instance v0, LF7/m;

    .line 102
    .line 103
    const/16 v2, 0xd

    .line 104
    .line 105
    invoke-direct {v0, p0, v2}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lw1/p;->n:Lw1/K;

    .line 109
    .line 110
    new-instance v2, Lw1/a;

    .line 111
    .line 112
    invoke-direct {v2, v4, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p1, p0, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p1, v1}, Lw1/H;->b(Lw1/L;Loi/l;)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-object p2, p0, Lo0/q;->b0:Lo0/q$a;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    iget-boolean p3, p2, Lo0/q$a;->c:Z

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p2, p2, Lo0/q$a;->d:Lo0/f;

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Lo0/q;->r2()Lo0/f;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_2
    invoke-virtual {p2, p1}, Lo0/f;->d(Lm1/v;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p2, p0}, Lo0/f;->e(LO1/n;)Lz1/w;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Lz1/w;->c()F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0}, Lb0/l1;->a(F)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 10

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_5

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lo0/q;->b0:Lo0/q$a;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-boolean v1, v0, Lo0/q$a;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, v0, Lo0/q$a;->d:Lo0/f;

    .line 20
    .line 21
    if-nez v0, :cond_3

    .line 22
    .line 23
    :cond_2
    invoke-virtual {p0}, Lo0/q;->r2()Lo0/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_3
    iget-object v1, v0, Lo0/f;->j:Lz1/b;

    .line 28
    .line 29
    if-eqz v1, :cond_e

    .line 30
    .line 31
    iget-object p1, p1, Lo1/H;->a:LX0/a;

    .line 32
    .line 33
    iget-object p1, p1, LX0/a;->b:LX0/a$b;

    .line 34
    .line 35
    invoke-virtual {p1}, LX0/a$b;->a()LV0/x;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-boolean p1, v0, Lo0/f;->k:Z

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    iget-wide v3, v0, Lo0/f;->l:J

    .line 44
    .line 45
    const/16 v0, 0x20

    .line 46
    .line 47
    shr-long v5, v3, v0

    .line 48
    .line 49
    long-to-int v0, v5

    .line 50
    int-to-float v5, v0

    .line 51
    const-wide v6, 0xffffffffL

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    and-long/2addr v3, v6

    .line 57
    long-to-int v0, v3

    .line 58
    int-to-float v6, v0

    .line 59
    invoke-interface {v2}, LV0/x;->save()V

    .line 60
    .line 61
    .line 62
    const/4 v7, 0x1

    .line 63
    const/4 v3, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-interface/range {v2 .. v7}, LV0/x;->f(FFFFI)V

    .line 66
    .line 67
    .line 68
    :cond_4
    :try_start_0
    iget-object v0, p0, Lo0/q;->M:Lz1/X;

    .line 69
    .line 70
    iget-object v0, v0, Lz1/X;->a:Lz1/L;

    .line 71
    .line 72
    iget-object v3, v0, Lz1/L;->m:LK1/i;

    .line 73
    .line 74
    if-nez v3, :cond_5

    .line 75
    .line 76
    sget-object v3, LK1/i;->b:LK1/i;

    .line 77
    .line 78
    :cond_5
    move-object v6, v3

    .line 79
    iget-object v3, v0, Lz1/L;->n:LV0/e0;

    .line 80
    .line 81
    if-nez v3, :cond_6

    .line 82
    .line 83
    sget-object v3, LV0/e0;->d:LV0/e0;

    .line 84
    .line 85
    :cond_6
    move-object v5, v3

    .line 86
    iget-object v3, v0, Lz1/L;->p:LX0/f;

    .line 87
    .line 88
    if-nez v3, :cond_7

    .line 89
    .line 90
    sget-object v3, LX0/i;->a:LX0/i;

    .line 91
    .line 92
    :cond_7
    move-object v7, v3

    .line 93
    goto :goto_1

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    move-object p0, v0

    .line 96
    goto :goto_6

    .line 97
    :goto_1
    iget-object v0, v0, Lz1/L;->a:LK1/k;

    .line 98
    .line 99
    invoke-interface {v0}, LK1/k;->d()LV0/v;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    if-eqz v3, :cond_8

    .line 104
    .line 105
    iget-object p0, p0, Lo0/q;->M:Lz1/X;

    .line 106
    .line 107
    iget-object p0, p0, Lz1/X;->a:Lz1/L;

    .line 108
    .line 109
    iget-object p0, p0, Lz1/L;->a:LK1/k;

    .line 110
    .line 111
    invoke-interface {p0}, LK1/k;->getAlpha()F

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    invoke-virtual/range {v1 .. v7}, Lz1/b;->l(LV0/x;LV0/v;FLV0/e0;LK1/i;LX0/f;)V

    .line 116
    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_8
    iget-object v0, p0, Lo0/q;->X:LV0/C;

    .line 120
    .line 121
    if-eqz v0, :cond_9

    .line 122
    .line 123
    invoke-interface {v0}, LV0/C;->a()J

    .line 124
    .line 125
    .line 126
    move-result-wide v3

    .line 127
    goto :goto_2

    .line 128
    :cond_9
    sget-wide v3, LV0/y;->i:J

    .line 129
    .line 130
    :goto_2
    const-wide/16 v8, 0x10

    .line 131
    .line 132
    cmp-long v0, v3, v8

    .line 133
    .line 134
    if-eqz v0, :cond_a

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_a
    iget-object v0, p0, Lo0/q;->M:Lz1/X;

    .line 138
    .line 139
    invoke-virtual {v0}, Lz1/X;->b()J

    .line 140
    .line 141
    .line 142
    move-result-wide v3

    .line 143
    cmp-long v0, v3, v8

    .line 144
    .line 145
    if-eqz v0, :cond_b

    .line 146
    .line 147
    iget-object p0, p0, Lo0/q;->M:Lz1/X;

    .line 148
    .line 149
    invoke-virtual {p0}, Lz1/X;->b()J

    .line 150
    .line 151
    .line 152
    move-result-wide v3

    .line 153
    goto :goto_3

    .line 154
    :cond_b
    sget-wide v3, LV0/y;->b:J

    .line 155
    .line 156
    :goto_3
    invoke-virtual/range {v1 .. v7}, Lz1/b;->k(LV0/x;JLV0/e0;LK1/i;LX0/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    :goto_4
    if-eqz p1, :cond_c

    .line 160
    .line 161
    invoke-interface {v2}, LV0/x;->g()V

    .line 162
    .line 163
    .line 164
    :cond_c
    :goto_5
    return-void

    .line 165
    :goto_6
    if-eqz p1, :cond_d

    .line 166
    .line 167
    invoke-interface {v2}, LV0/x;->g()V

    .line 168
    .line 169
    .line 170
    :cond_d
    throw p0

    .line 171
    :cond_e
    new-instance p1, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    const-string v0, "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="

    .line 174
    .line 175
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lo0/q;->Z:Lo0/f;

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v0, ", textSubstitution="

    .line 184
    .line 185
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object p0, p0, Lo0/q;->b0:Lo0/q$a;

    .line 189
    .line 190
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const/16 p0, 0x29

    .line 194
    .line 195
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-static {p0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 203
    .line 204
    .line 205
    new-instance p0, Lai/h;

    .line 206
    .line 207
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 208
    .line 209
    .line 210
    throw p0
.end method

.method public final k(Lo1/L;Lm1/u;I)I
    .locals 1

    .line 1
    iget-object p2, p0, Lo0/q;->b0:Lo0/q$a;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p2, Lo0/q$a;->c:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p2, p2, Lo0/q$a;->d:Lo0/f;

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Lo0/q;->r2()Lo0/f;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_2
    invoke-virtual {p2, p1}, Lo0/f;->d(Lm1/v;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p2, p3, p0}, Lo0/f;->a(ILO1/n;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final n(Lo1/L;Lm1/u;I)I
    .locals 1

    .line 1
    iget-object p2, p0, Lo0/q;->b0:Lo0/q$a;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p2, Lo0/q$a;->c:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p2, p2, Lo0/q$a;->d:Lo0/f;

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Lo0/q;->r2()Lo0/f;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_2
    invoke-virtual {p2, p1}, Lo0/f;->d(Lm1/v;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p2, p3, p0}, Lo0/f;->a(ILO1/n;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 4

    .line 1
    const-string v0, "TextStringSimpleNode::measure"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lo0/q;->b0:Lo0/q$a;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-boolean v1, v0, Lo0/q$a;->c:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, v0, Lo0/q$a;->d:Lo0/f;

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    :cond_1
    invoke-virtual {p0}, Lo0/q;->r2()Lo0/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_2
    invoke-virtual {v0, p1}, Lo0/f;->d(Lm1/v;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, p3, p4, v1}, Lo0/f;->b(JLO1/n;)Z

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    iget-object p4, v0, Lo0/f;->n:Lz1/w;

    .line 38
    .line 39
    if-eqz p4, :cond_3

    .line 40
    .line 41
    invoke-interface {p4}, Lz1/w;->a()Z

    .line 42
    .line 43
    .line 44
    :cond_3
    sget-object p4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    iget-object p4, v0, Lo0/f;->j:Lz1/b;

    .line 47
    .line 48
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-wide v0, v0, Lo0/f;->l:J

    .line 52
    .line 53
    if-eqz p3, :cond_5

    .line 54
    .line 55
    const/4 p3, 0x2

    .line 56
    invoke-static {p0, p3}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2}, Lo1/d0;->C1()V

    .line 61
    .line 62
    .line 63
    iget-object v2, p0, Lo0/q;->Y:Ljava/util/HashMap;

    .line 64
    .line 65
    if-nez v2, :cond_4

    .line 66
    .line 67
    new-instance v2, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-direct {v2, p3}, Ljava/util/HashMap;-><init>(I)V

    .line 70
    .line 71
    .line 72
    iput-object v2, p0, Lo0/q;->Y:Ljava/util/HashMap;

    .line 73
    .line 74
    :cond_4
    sget-object p3, Lm1/b;->a:Lm1/o;

    .line 75
    .line 76
    invoke-virtual {p4}, Lz1/b;->c()F

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-interface {v2, p3, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    sget-object p3, Lm1/b;->b:Lm1/o;

    .line 92
    .line 93
    invoke-virtual {p4}, Lz1/b;->f()F

    .line 94
    .line 95
    .line 96
    move-result p4

    .line 97
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    .line 98
    .line 99
    .line 100
    move-result p4

    .line 101
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p4

    .line 105
    invoke-interface {v2, p3, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    :cond_5
    const/16 p3, 0x20

    .line 109
    .line 110
    shr-long p3, v0, p3

    .line 111
    .line 112
    long-to-int p3, p3

    .line 113
    const-wide v2, 0xffffffffL

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    and-long/2addr v0, v2

    .line 119
    long-to-int p4, v0

    .line 120
    invoke-static {p3, p3, p4, p4}, LO1/a$a;->b(IIII)J

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    iget-object p0, p0, Lo0/q;->Y:Ljava/util/HashMap;

    .line 129
    .line 130
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    new-instance v0, LS/s0;

    .line 134
    .line 135
    const/4 v1, 0x1

    .line 136
    invoke-direct {v0, v1, p2}, LS/s0;-><init>(ILm1/y0;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 140
    .line 141
    .line 142
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 144
    .line 145
    .line 146
    return-object p0

    .line 147
    :catchall_0
    move-exception p0

    .line 148
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 149
    .line 150
    .line 151
    throw p0
.end method

.method public final r2()Lo0/f;
    .locals 9

    .line 1
    iget-object v0, p0, Lo0/q;->Z:Lo0/f;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lo0/f;

    .line 6
    .line 7
    iget-object v2, p0, Lo0/q;->L:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lo0/q;->M:Lz1/X;

    .line 10
    .line 11
    iget-object v4, p0, Lo0/q;->Q:LD1/f$a;

    .line 12
    .line 13
    iget v5, p0, Lo0/q;->T:I

    .line 14
    .line 15
    iget-boolean v6, p0, Lo0/q;->U:Z

    .line 16
    .line 17
    iget v7, p0, Lo0/q;->V:I

    .line 18
    .line 19
    iget v8, p0, Lo0/q;->W:I

    .line 20
    .line 21
    invoke-direct/range {v1 .. v8}, Lo0/f;-><init>(Ljava/lang/String;Lz1/X;LD1/f$a;IZII)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lo0/q;->Z:Lo0/f;

    .line 25
    .line 26
    :cond_0
    iget-object p0, p0, Lo0/q;->Z:Lo0/f;

    .line 27
    .line 28
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method public final s(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-object p2, p0, Lo0/q;->b0:Lo0/q$a;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    iget-boolean p3, p2, Lo0/q$a;->c:Z

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p2, p2, Lo0/q$a;->d:Lo0/f;

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Lo0/q;->r2()Lo0/f;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_2
    invoke-virtual {p2, p1}, Lo0/f;->d(Lm1/v;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p2, p0}, Lo0/f;->e(LO1/n;)Lz1/w;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Lz1/w;->b()F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0}, Lb0/l1;->a(F)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method
