.class public final LO/m1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:LO/e1;

.field public b:LK/X0;

.field public c:LO/f0;

.field public d:LO/D0;

.field public e:Z

.field public f:Lh1/b;

.field public final g:LO/a1;

.field public final h:LF7/l;

.field public i:Z

.field public j:I

.field public k:LO/O0;

.field public final l:LO/j1;

.field public final m:LO/g1;


# direct methods
.method public constructor <init>(LO/e1;LK/X0;LO/f0;LO/D0;ZLh1/b;LO/a1;LF7/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/m1;->a:LO/e1;

    .line 5
    .line 6
    iput-object p2, p0, LO/m1;->b:LK/X0;

    .line 7
    .line 8
    iput-object p3, p0, LO/m1;->c:LO/f0;

    .line 9
    .line 10
    iput-object p4, p0, LO/m1;->d:LO/D0;

    .line 11
    .line 12
    iput-boolean p5, p0, LO/m1;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, LO/m1;->f:Lh1/b;

    .line 15
    .line 16
    iput-object p7, p0, LO/m1;->g:LO/a1;

    .line 17
    .line 18
    iput-object p8, p0, LO/m1;->h:LF7/l;

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    iput p1, p0, LO/m1;->j:I

    .line 22
    .line 23
    sget-object p1, LO/R0;->b:LO/R0$b;

    .line 24
    .line 25
    iput-object p1, p0, LO/m1;->k:LO/O0;

    .line 26
    .line 27
    new-instance p1, LO/j1;

    .line 28
    .line 29
    invoke-direct {p1, p0}, LO/j1;-><init>(LO/m1;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LO/m1;->l:LO/j1;

    .line 33
    .line 34
    new-instance p1, LO/g1;

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-direct {p1, p0, p2}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LO/m1;->m:LO/g1;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(JLgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, LO/h1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LO/h1;

    .line 7
    .line 8
    iget v1, v0, LO/h1;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LO/h1;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/h1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LO/h1;-><init>(LO/m1;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LO/h1;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/h1;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p1, v0, LO/h1;->a:Lkotlin/jvm/internal/E;

    .line 38
    .line 39
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    move-object v6, p0

    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    move-object v6, p0

    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance v7, Lkotlin/jvm/internal/E;

    .line 60
    .line 61
    invoke-direct {v7}, Lkotlin/jvm/internal/E;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-wide p1, v7, Lkotlin/jvm/internal/E;->a:J

    .line 65
    .line 66
    iput-boolean v4, p0, LO/m1;->i:Z

    .line 67
    .line 68
    :try_start_1
    sget-object p3, LK/O0;->Default:LK/O0;

    .line 69
    .line 70
    new-instance v5, LO/i1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 71
    .line 72
    const/4 v10, 0x0

    .line 73
    move-object v6, p0

    .line 74
    move-wide v8, p1

    .line 75
    :try_start_2
    invoke-direct/range {v5 .. v10}, LO/i1;-><init>(LO/m1;Lkotlin/jvm/internal/E;JLkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    iput-object v7, v0, LO/h1;->a:Lkotlin/jvm/internal/E;

    .line 79
    .line 80
    iput v4, v0, LO/h1;->d:I

    .line 81
    .line 82
    invoke-virtual {v6, p3, v5, v0}, LO/m1;->f(LK/O0;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 86
    if-ne p0, v1, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    move-object p1, v7

    .line 90
    :goto_1
    iput-boolean v3, v6, LO/m1;->i:Z

    .line 91
    .line 92
    iget-wide p0, p1, Lkotlin/jvm/internal/E;->a:J

    .line 93
    .line 94
    new-instance p2, LO1/s;

    .line 95
    .line 96
    invoke-direct {p2, p0, p1}, LO1/s;-><init>(J)V

    .line 97
    .line 98
    .line 99
    return-object p2

    .line 100
    :catchall_1
    move-exception v0

    .line 101
    :goto_2
    move-object p1, v0

    .line 102
    goto :goto_3

    .line 103
    :catchall_2
    move-exception v0

    .line 104
    move-object v6, p0

    .line 105
    goto :goto_2

    .line 106
    :goto_3
    iput-boolean v3, v6, LO/m1;->i:Z

    .line 107
    .line 108
    throw p1
.end method

.method public final b(JZLgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, LO/m1;->c:LO/f0;

    .line 4
    .line 5
    sget-object v0, LO/R0;->a:LCc/a;

    .line 6
    .line 7
    instance-of p3, p3, LO/C;

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p3, p0, LO/m1;->d:LO/D0;

    .line 15
    .line 16
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-ne p3, v0, :cond_1

    .line 20
    .line 21
    const/4 p3, 0x1

    .line 22
    :goto_0
    invoke-static {v1, v1, p3, p1, p2}, LO1/s;->a(FFIJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 p3, 0x2

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    new-instance p3, LO/k1;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p3, p0, v0}, LO/k1;-><init>(LO/m1;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LO/m1;->b:LK/X0;

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-object v1, p0, LO/m1;->a:LO/e1;

    .line 40
    .line 41
    invoke-interface {v1}, LO/e1;->d()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    iget-object p0, p0, LO/m1;->a:LO/e1;

    .line 48
    .line 49
    invoke-interface {p0}, LO/e1;->c()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_4

    .line 54
    .line 55
    :cond_2
    invoke-interface {v0, p1, p2, p3, p4}, LK/X0;->j(JLO/k1;Lgi/c;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 60
    .line 61
    if-ne p0, p1, :cond_3

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    new-instance p0, LO/k1;

    .line 68
    .line 69
    iget-object p3, p3, LO/k1;->d:LO/m1;

    .line 70
    .line 71
    invoke-direct {p0, p3, p4}, LO/k1;-><init>(LO/m1;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    iput-wide p1, p0, LO/k1;->c:J

    .line 75
    .line 76
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    invoke-virtual {p0, p1}, LO/k1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 83
    .line 84
    if-ne p0, p1, :cond_5

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method

.method public final c(LO/O0;JI)J
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p2

    .line 4
    .line 5
    iget-object v3, v0, LO/m1;->f:Lh1/b;

    .line 6
    .line 7
    iget-object v3, v3, Lh1/b;->a:Lh1/g;

    .line 8
    .line 9
    const/16 v4, 0x10

    .line 10
    .line 11
    const-class v5, Lh1/g;

    .line 12
    .line 13
    const/high16 v6, 0x40000

    .line 14
    .line 15
    const-string v7, "visitAncestors called on an unattached node"

    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, 0x1

    .line 19
    if-eqz v3, :cond_c

    .line 20
    .line 21
    iget-boolean v11, v3, LO0/i$c;->H:Z

    .line 22
    .line 23
    if-eqz v11, :cond_c

    .line 24
    .line 25
    iget-object v11, v3, LO0/i$c;->a:LO0/i$c;

    .line 26
    .line 27
    iget-boolean v11, v11, LO0/i$c;->H:Z

    .line 28
    .line 29
    if-nez v11, :cond_0

    .line 30
    .line 31
    invoke-static {v7}, Ll1/a;->b(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v11, v3, LO0/i$c;->a:LO0/i$c;

    .line 35
    .line 36
    iget-object v11, v11, LO0/i$c;->e:LO0/i$c;

    .line 37
    .line 38
    invoke-static {v3}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 39
    .line 40
    .line 41
    move-result-object v12

    .line 42
    :goto_0
    if-eqz v12, :cond_b

    .line 43
    .line 44
    iget-object v13, v12, Lo1/E;->i0:Lo1/b0;

    .line 45
    .line 46
    iget-object v13, v13, Lo1/b0;->f:LO0/i$c;

    .line 47
    .line 48
    iget v13, v13, LO0/i$c;->d:I

    .line 49
    .line 50
    and-int/2addr v13, v6

    .line 51
    if-eqz v13, :cond_9

    .line 52
    .line 53
    :goto_1
    if-eqz v11, :cond_9

    .line 54
    .line 55
    iget v13, v11, LO0/i$c;->c:I

    .line 56
    .line 57
    and-int/2addr v13, v6

    .line 58
    if-eqz v13, :cond_8

    .line 59
    .line 60
    move-object v13, v11

    .line 61
    const/4 v14, 0x0

    .line 62
    :goto_2
    if-eqz v13, :cond_8

    .line 63
    .line 64
    instance-of v15, v13, Lo1/L0;

    .line 65
    .line 66
    if-eqz v15, :cond_1

    .line 67
    .line 68
    check-cast v13, Lo1/L0;

    .line 69
    .line 70
    invoke-virtual {v3}, Lh1/g;->x()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v15

    .line 74
    move/from16 v16, v6

    .line 75
    .line 76
    invoke-interface {v13}, Lo1/L0;->x()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    invoke-static {v15, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_7

    .line 85
    .line 86
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    if-ne v5, v6, :cond_7

    .line 91
    .line 92
    goto/16 :goto_7

    .line 93
    .line 94
    :cond_1
    move/from16 v16, v6

    .line 95
    .line 96
    iget v6, v13, LO0/i$c;->c:I

    .line 97
    .line 98
    and-int v6, v6, v16

    .line 99
    .line 100
    if-eqz v6, :cond_7

    .line 101
    .line 102
    instance-of v6, v13, Lo1/m;

    .line 103
    .line 104
    if-eqz v6, :cond_7

    .line 105
    .line 106
    move-object v6, v13

    .line 107
    check-cast v6, Lo1/m;

    .line 108
    .line 109
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 110
    .line 111
    move v15, v9

    .line 112
    :goto_3
    if-eqz v6, :cond_6

    .line 113
    .line 114
    iget v8, v6, LO0/i$c;->c:I

    .line 115
    .line 116
    and-int v8, v8, v16

    .line 117
    .line 118
    if-eqz v8, :cond_5

    .line 119
    .line 120
    add-int/lit8 v15, v15, 0x1

    .line 121
    .line 122
    if-ne v15, v10, :cond_2

    .line 123
    .line 124
    move-object v13, v6

    .line 125
    goto :goto_4

    .line 126
    :cond_2
    if-nez v14, :cond_3

    .line 127
    .line 128
    new-instance v14, LB0/c;

    .line 129
    .line 130
    new-array v8, v4, [LO0/i$c;

    .line 131
    .line 132
    invoke-direct {v14, v9, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_3
    if-eqz v13, :cond_4

    .line 136
    .line 137
    invoke-virtual {v14, v13}, LB0/c;->e(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    const/4 v13, 0x0

    .line 141
    :cond_4
    invoke-virtual {v14, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    :goto_4
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_6
    if-ne v15, v10, :cond_7

    .line 148
    .line 149
    :goto_5
    move/from16 v6, v16

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_7
    invoke-static {v14}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    goto :goto_5

    .line 157
    :cond_8
    move/from16 v16, v6

    .line 158
    .line 159
    iget-object v11, v11, LO0/i$c;->e:LO0/i$c;

    .line 160
    .line 161
    move/from16 v6, v16

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_9
    move/from16 v16, v6

    .line 165
    .line 166
    invoke-virtual {v12}, Lo1/E;->H()Lo1/E;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    if-eqz v12, :cond_a

    .line 171
    .line 172
    iget-object v6, v12, Lo1/E;->i0:Lo1/b0;

    .line 173
    .line 174
    if-eqz v6, :cond_a

    .line 175
    .line 176
    iget-object v6, v6, Lo1/b0;->e:Lo1/I0;

    .line 177
    .line 178
    move-object v11, v6

    .line 179
    goto :goto_6

    .line 180
    :cond_a
    const/4 v11, 0x0

    .line 181
    :goto_6
    move/from16 v6, v16

    .line 182
    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_b
    move/from16 v16, v6

    .line 186
    .line 187
    const/4 v13, 0x0

    .line 188
    :goto_7
    check-cast v13, Lh1/g;

    .line 189
    .line 190
    goto :goto_8

    .line 191
    :cond_c
    move/from16 v16, v6

    .line 192
    .line 193
    const/4 v13, 0x0

    .line 194
    :goto_8
    move/from16 v3, p4

    .line 195
    .line 196
    if-eqz v13, :cond_d

    .line 197
    .line 198
    invoke-virtual {v13, v3, v1, v2}, Lh1/g;->V(IJ)J

    .line 199
    .line 200
    .line 201
    move-result-wide v13

    .line 202
    goto :goto_9

    .line 203
    :cond_d
    const-wide/16 v13, 0x0

    .line 204
    .line 205
    :goto_9
    invoke-static {v1, v2, v13, v14}, LU0/c;->e(JJ)J

    .line 206
    .line 207
    .line 208
    move-result-wide v1

    .line 209
    iget-object v6, v0, LO/m1;->d:LO/D0;

    .line 210
    .line 211
    sget-object v8, LO/D0;->Horizontal:LO/D0;

    .line 212
    .line 213
    const/4 v15, 0x0

    .line 214
    if-ne v6, v8, :cond_e

    .line 215
    .line 216
    invoke-static {v1, v2, v15, v10}, LU0/c;->a(JFI)J

    .line 217
    .line 218
    .line 219
    move-result-wide v17

    .line 220
    :goto_a
    move-wide/from16 v11, v17

    .line 221
    .line 222
    goto :goto_b

    .line 223
    :cond_e
    const/4 v6, 0x2

    .line 224
    invoke-static {v1, v2, v15, v6}, LU0/c;->a(JFI)J

    .line 225
    .line 226
    .line 227
    move-result-wide v17

    .line 228
    goto :goto_a

    .line 229
    :goto_b
    invoke-virtual {v0, v11, v12}, LO/m1;->e(J)J

    .line 230
    .line 231
    .line 232
    move-result-wide v11

    .line 233
    invoke-virtual {v0, v11, v12}, LO/m1;->g(J)F

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    move-object/from16 v8, p1

    .line 238
    .line 239
    invoke-interface {v8, v6}, LO/O0;->c(F)F

    .line 240
    .line 241
    .line 242
    move-result v6

    .line 243
    invoke-virtual {v0, v6}, LO/m1;->h(F)J

    .line 244
    .line 245
    .line 246
    move-result-wide v11

    .line 247
    invoke-virtual {v0, v11, v12}, LO/m1;->e(J)J

    .line 248
    .line 249
    .line 250
    move-result-wide v11

    .line 251
    iget-object v6, v0, LO/m1;->g:LO/a1;

    .line 252
    .line 253
    iget-boolean v8, v6, LO0/i$c;->H:Z

    .line 254
    .line 255
    if-nez v8, :cond_f

    .line 256
    .line 257
    goto :goto_c

    .line 258
    :cond_f
    invoke-static {v6}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    check-cast v6, Landroidx/compose/ui/platform/a;

    .line 263
    .line 264
    invoke-virtual {v6}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    :try_start_0
    sget-object v8, Landroidx/compose/ui/platform/a;->p1:Ljava/lang/reflect/Method;

    .line 269
    .line 270
    if-nez v8, :cond_10

    .line 271
    .line 272
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    move-result-object v8

    .line 276
    const-string v15, "dispatchOnScrollChanged"

    .line 277
    .line 278
    new-array v4, v9, [Ljava/lang/Class;

    .line 279
    .line 280
    invoke-virtual {v8, v15, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    invoke-virtual {v4, v10}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 285
    .line 286
    .line 287
    sput-object v4, Landroidx/compose/ui/platform/a;->p1:Ljava/lang/reflect/Method;

    .line 288
    .line 289
    :cond_10
    sget-object v4, Landroidx/compose/ui/platform/a;->p1:Ljava/lang/reflect/Method;

    .line 290
    .line 291
    if-eqz v4, :cond_11

    .line 292
    .line 293
    new-array v8, v9, [Ljava/lang/Object;

    .line 294
    .line 295
    invoke-virtual {v4, v6, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 296
    .line 297
    .line 298
    :catch_0
    :cond_11
    :goto_c
    invoke-static {v1, v2, v11, v12}, LU0/c;->e(JJ)J

    .line 299
    .line 300
    .line 301
    move-result-wide v21

    .line 302
    iget-object v0, v0, LO/m1;->f:Lh1/b;

    .line 303
    .line 304
    iget-object v0, v0, Lh1/b;->a:Lh1/g;

    .line 305
    .line 306
    if-eqz v0, :cond_1f

    .line 307
    .line 308
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 309
    .line 310
    if-eqz v1, :cond_1f

    .line 311
    .line 312
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 313
    .line 314
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 315
    .line 316
    if-nez v1, :cond_12

    .line 317
    .line 318
    invoke-static {v7}, Ll1/a;->b(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_12
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 322
    .line 323
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 324
    .line 325
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    :goto_d
    if-eqz v2, :cond_1e

    .line 330
    .line 331
    iget-object v4, v2, Lo1/E;->i0:Lo1/b0;

    .line 332
    .line 333
    iget-object v4, v4, Lo1/b0;->f:LO0/i$c;

    .line 334
    .line 335
    iget v4, v4, LO0/i$c;->d:I

    .line 336
    .line 337
    and-int v4, v4, v16

    .line 338
    .line 339
    if-eqz v4, :cond_1c

    .line 340
    .line 341
    :goto_e
    if-eqz v1, :cond_1c

    .line 342
    .line 343
    iget v4, v1, LO0/i$c;->c:I

    .line 344
    .line 345
    and-int v4, v4, v16

    .line 346
    .line 347
    if-eqz v4, :cond_1b

    .line 348
    .line 349
    move-object v4, v1

    .line 350
    const/4 v6, 0x0

    .line 351
    :goto_f
    if-eqz v4, :cond_1b

    .line 352
    .line 353
    instance-of v7, v4, Lo1/L0;

    .line 354
    .line 355
    if-eqz v7, :cond_14

    .line 356
    .line 357
    check-cast v4, Lo1/L0;

    .line 358
    .line 359
    invoke-virtual {v0}, Lh1/g;->x()Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    invoke-interface {v4}, Lo1/L0;->x()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v7

    .line 371
    if-eqz v7, :cond_13

    .line 372
    .line 373
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    if-ne v5, v7, :cond_13

    .line 378
    .line 379
    move-object v8, v4

    .line 380
    goto/16 :goto_16

    .line 381
    .line 382
    :cond_13
    move v7, v10

    .line 383
    const/16 v15, 0x10

    .line 384
    .line 385
    goto :goto_14

    .line 386
    :cond_14
    iget v7, v4, LO0/i$c;->c:I

    .line 387
    .line 388
    and-int v7, v7, v16

    .line 389
    .line 390
    if-eqz v7, :cond_13

    .line 391
    .line 392
    instance-of v7, v4, Lo1/m;

    .line 393
    .line 394
    if-eqz v7, :cond_13

    .line 395
    .line 396
    move-object v7, v4

    .line 397
    check-cast v7, Lo1/m;

    .line 398
    .line 399
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 400
    .line 401
    move v8, v9

    .line 402
    :goto_10
    if-eqz v7, :cond_19

    .line 403
    .line 404
    iget v15, v7, LO0/i$c;->c:I

    .line 405
    .line 406
    and-int v15, v15, v16

    .line 407
    .line 408
    if-eqz v15, :cond_15

    .line 409
    .line 410
    add-int/lit8 v8, v8, 0x1

    .line 411
    .line 412
    if-ne v8, v10, :cond_16

    .line 413
    .line 414
    move-object v4, v7

    .line 415
    :cond_15
    const/16 v15, 0x10

    .line 416
    .line 417
    goto :goto_12

    .line 418
    :cond_16
    if-nez v6, :cond_17

    .line 419
    .line 420
    new-instance v6, LB0/c;

    .line 421
    .line 422
    const/16 v15, 0x10

    .line 423
    .line 424
    new-array v10, v15, [LO0/i$c;

    .line 425
    .line 426
    invoke-direct {v6, v9, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    goto :goto_11

    .line 430
    :cond_17
    const/16 v15, 0x10

    .line 431
    .line 432
    :goto_11
    if-eqz v4, :cond_18

    .line 433
    .line 434
    invoke-virtual {v6, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    const/4 v4, 0x0

    .line 438
    :cond_18
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    :goto_12
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 442
    .line 443
    const/4 v10, 0x1

    .line 444
    goto :goto_10

    .line 445
    :cond_19
    move v7, v10

    .line 446
    const/16 v15, 0x10

    .line 447
    .line 448
    if-ne v8, v7, :cond_1a

    .line 449
    .line 450
    :goto_13
    move v10, v7

    .line 451
    goto :goto_f

    .line 452
    :cond_1a
    :goto_14
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 453
    .line 454
    .line 455
    move-result-object v4

    .line 456
    goto :goto_13

    .line 457
    :cond_1b
    move v7, v10

    .line 458
    const/16 v15, 0x10

    .line 459
    .line 460
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 461
    .line 462
    move v10, v7

    .line 463
    goto :goto_e

    .line 464
    :cond_1c
    move v7, v10

    .line 465
    const/16 v15, 0x10

    .line 466
    .line 467
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    if-eqz v2, :cond_1d

    .line 472
    .line 473
    iget-object v1, v2, Lo1/E;->i0:Lo1/b0;

    .line 474
    .line 475
    if-eqz v1, :cond_1d

    .line 476
    .line 477
    iget-object v1, v1, Lo1/b0;->e:Lo1/I0;

    .line 478
    .line 479
    goto :goto_15

    .line 480
    :cond_1d
    const/4 v1, 0x0

    .line 481
    :goto_15
    move v10, v7

    .line 482
    goto/16 :goto_d

    .line 483
    .line 484
    :cond_1e
    const/4 v8, 0x0

    .line 485
    :goto_16
    check-cast v8, Lh1/g;

    .line 486
    .line 487
    move-object/from16 v17, v8

    .line 488
    .line 489
    goto :goto_17

    .line 490
    :cond_1f
    const/16 v17, 0x0

    .line 491
    .line 492
    :goto_17
    if-eqz v17, :cond_20

    .line 493
    .line 494
    move/from16 v18, v3

    .line 495
    .line 496
    move-wide/from16 v19, v11

    .line 497
    .line 498
    invoke-virtual/range {v17 .. v22}, Lh1/g;->w0(IJJ)J

    .line 499
    .line 500
    .line 501
    move-result-wide v11

    .line 502
    move-wide/from16 v0, v19

    .line 503
    .line 504
    goto :goto_18

    .line 505
    :cond_20
    move-wide v0, v11

    .line 506
    const-wide/16 v11, 0x0

    .line 507
    .line 508
    :goto_18
    invoke-static {v13, v14, v0, v1}, LU0/c;->f(JJ)J

    .line 509
    .line 510
    .line 511
    move-result-wide v0

    .line 512
    invoke-static {v0, v1, v11, v12}, LU0/c;->f(JJ)J

    .line 513
    .line 514
    .line 515
    move-result-wide v0

    .line 516
    return-wide v0
.end method

.method public final d(F)F
    .locals 0

    .line 1
    iget-boolean p0, p0, LO/m1;->e:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    int-to-float p0, p0

    .line 7
    mul-float/2addr p1, p0

    .line 8
    :cond_0
    return p1
.end method

.method public final e(J)J
    .locals 0

    .line 1
    iget-boolean p0, p0, LO/m1;->e:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/high16 p0, -0x40800000    # -1.0f

    .line 6
    .line 7
    invoke-static {p1, p2, p0}, LU0/c;->g(JF)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0

    .line 12
    :cond_0
    return-wide p1
.end method

.method public final f(LK/O0;Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO/m1;->a:LO/e1;

    .line 2
    .line 3
    new-instance v1, LO/l1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p2, v2}, LO/l1;-><init>(LO/m1;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, p1, v1, p3}, LO/e1;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method public final g(J)F
    .locals 2

    .line 1
    iget-object p0, p0, LO/m1;->d:LO/D0;

    .line 2
    .line 3
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x20

    .line 8
    .line 9
    shr-long p0, p1, p0

    .line 10
    .line 11
    :goto_0
    long-to-int p0, p0

    .line 12
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const-wide v0, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long p0, p1, v0

    .line 23
    .line 24
    goto :goto_0
.end method

.method public final h(F)J
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    const-wide/16 p0, 0x0

    .line 7
    .line 8
    return-wide p0

    .line 9
    :cond_0
    iget-object p0, p0, LO/m1;->d:LO/D0;

    .line 10
    .line 11
    sget-object v1, LO/D0;->Horizontal:LO/D0;

    .line 12
    .line 13
    const-wide v2, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const/16 v4, 0x20

    .line 19
    .line 20
    if-ne p0, v1, :cond_1

    .line 21
    .line 22
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    int-to-long p0, p0

    .line 27
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    shl-long/2addr p0, v4

    .line 33
    and-long/2addr v0, v2

    .line 34
    or-long/2addr p0, v0

    .line 35
    return-wide p0

    .line 36
    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    int-to-long v0, p0

    .line 41
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    int-to-long p0, p0

    .line 46
    shl-long/2addr v0, v4

    .line 47
    and-long/2addr p0, v2

    .line 48
    or-long/2addr p0, v0

    .line 49
    return-wide p0
.end method

.method public final i(J)F
    .locals 5

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr v0, p1

    .line 7
    long-to-int v0, v0

    .line 8
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x20

    .line 17
    .line 18
    shr-long/2addr p1, v2

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    float-to-double v1, v1

    .line 29
    float-to-double v3, p2

    .line 30
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->atan2(DD)D

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    double-to-float p2, v1

    .line 35
    float-to-double v1, p2

    .line 36
    const-wide v3, 0x3fe921fb54442d18L    # 0.7853981633974483

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    cmpl-double p2, v1, v3

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    if-ltz p2, :cond_1

    .line 45
    .line 46
    iget-object p0, p0, LO/m1;->d:LO/D0;

    .line 47
    .line 48
    sget-object p1, LO/D0;->Vertical:LO/D0;

    .line 49
    .line 50
    if-ne p0, p1, :cond_0

    .line 51
    .line 52
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0

    .line 57
    :cond_0
    return v1

    .line 58
    :cond_1
    iget-object p0, p0, LO/m1;->d:LO/D0;

    .line 59
    .line 60
    sget-object p2, LO/D0;->Horizontal:LO/D0;

    .line 61
    .line 62
    if-ne p0, p2, :cond_2

    .line 63
    .line 64
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    return p0

    .line 69
    :cond_2
    return v1
.end method
