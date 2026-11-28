.class public final Lqj/E;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lqj/n;

.field public final b:Lqj/f;


# direct methods
.method public constructor <init>(Lqj/n;)V
    .locals 2

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lqj/E;->a:Lqj/n;

    .line 10
    .line 11
    new-instance v0, Lqj/f;

    .line 12
    .line 13
    iget-object p1, p1, Lqj/n;->a:Lqj/l;

    .line 14
    .line 15
    iget-object v1, p1, Lqj/l;->b:LEi/D;

    .line 16
    .line 17
    iget-object p1, p1, Lqj/l;->l:LEi/H;

    .line 18
    .line 19
    invoke-direct {v0, v1, p1}, Lqj/f;-><init>(LEi/D;LEi/H;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lqj/E;->b:Lqj/f;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(LEi/k;)Lqj/H;
    .locals 3

    .line 1
    instance-of v0, p1, LEi/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lqj/H$b;

    .line 6
    .line 7
    check-cast p1, LEi/I;

    .line 8
    .line 9
    invoke-interface {p1}, LEi/I;->c()Ldj/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, Lqj/E;->a:Lqj/n;

    .line 14
    .line 15
    iget-object v1, p0, Lqj/n;->b:Laj/c;

    .line 16
    .line 17
    iget-object v2, p0, Lqj/n;->d:Laj/g;

    .line 18
    .line 19
    iget-object p0, p0, Lqj/n;->g:LWi/p;

    .line 20
    .line 21
    invoke-direct {v0, p1, v1, v2, p0}, Lqj/H$b;-><init>(Ldj/c;Laj/c;Laj/g;LWi/p;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    instance-of p0, p1, Lsj/j;

    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    check-cast p1, Lsj/j;

    .line 30
    .line 31
    iget-object p0, p1, Lsj/j;->Y:Lqj/H$a;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    return-object p0
.end method

.method public final b(Lej/h$d;ILqj/c;)LFi/g;
    .locals 2

    .line 1
    sget-object v0, Laj/b;->c:Laj/b$a;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p2, Lsj/y;

    .line 17
    .line 18
    iget-object v0, p0, Lqj/E;->a:Lqj/n;

    .line 19
    .line 20
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 21
    .line 22
    iget-object v0, v0, Lqj/l;->a:Ltj/c;

    .line 23
    .line 24
    new-instance v1, Lqj/y;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1, p3}, Lqj/y;-><init>(Lqj/E;Lej/h$d;Lqj/c;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p2, v0, v1}, Lsj/y;-><init>(Ltj/c;Loi/a;)V

    .line 30
    .line 31
    .line 32
    return-object p2
.end method

.method public final c(LYi/m;Z)LFi/g;
    .locals 3

    .line 1
    sget-object v0, Laj/b;->c:Laj/b$a;

    .line 2
    .line 3
    iget v1, p1, LYi/m;->d:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v0, Lsj/y;

    .line 19
    .line 20
    iget-object v1, p0, Lqj/E;->a:Lqj/n;

    .line 21
    .line 22
    iget-object v1, v1, Lqj/n;->a:Lqj/l;

    .line 23
    .line 24
    iget-object v1, v1, Lqj/l;->a:Ltj/c;

    .line 25
    .line 26
    new-instance v2, Lqj/z;

    .line 27
    .line 28
    invoke-direct {v2, p0, p2, p1}, Lqj/z;-><init>(Lqj/E;ZLYi/m;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, v1, v2}, Lsj/y;-><init>(Ltj/c;Loi/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final d(LYi/c;Z)Lsj/c;
    .locals 14

    .line 1
    iget-object v12, p0, Lqj/E;->a:Lqj/n;

    .line 2
    .line 3
    iget-object v1, v12, Lqj/n;->c:LEi/k;

    .line 4
    .line 5
    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v1, LEi/e;

    .line 11
    .line 12
    new-instance v2, Lsj/c;

    .line 13
    .line 14
    iget v3, p1, LYi/c;->d:I

    .line 15
    .line 16
    sget-object v13, Lqj/c;->FUNCTION:Lqj/c;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v3, v13}, Lqj/E;->b(Lej/h$d;ILqj/c;)LFi/g;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    sget-object v5, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 23
    .line 24
    iget-object v8, v12, Lqj/n;->d:Laj/g;

    .line 25
    .line 26
    move-object v0, v2

    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v11, 0x0

    .line 29
    iget-object v7, v12, Lqj/n;->b:Laj/c;

    .line 30
    .line 31
    iget-object v9, v12, Lqj/n;->e:Laj/h;

    .line 32
    .line 33
    iget-object v10, v12, Lqj/n;->g:LWi/p;

    .line 34
    .line 35
    move-object v6, p1

    .line 36
    move/from16 v4, p2

    .line 37
    .line 38
    invoke-direct/range {v0 .. v11}, Lsj/c;-><init>(LEi/e;LEi/j;LFi/g;ZLEi/b$a;LYi/c;Laj/c;Laj/g;Laj/h;LWi/p;LEi/b0;)V

    .line 39
    .line 40
    .line 41
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 42
    .line 43
    invoke-static {v12, v0, v2}, Lqj/n;->b(Lqj/n;LHi/t;Ljava/util/List;)Lqj/n;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget-object v3, p1, LYi/c;->e:Ljava/util/List;

    .line 48
    .line 49
    const-string v4, "getValueParameterList(...)"

    .line 50
    .line 51
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v2, v2, Lqj/n;->i:Lqj/E;

    .line 55
    .line 56
    invoke-virtual {v2, v3, p1, v13}, Lqj/E;->g(Ljava/util/List;Lej/h$d;Lqj/c;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    sget-object v3, Laj/b;->d:Laj/b$b;

    .line 61
    .line 62
    iget v4, p1, LYi/c;->d:I

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, LYi/w;

    .line 69
    .line 70
    invoke-static {v3}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v0, v2, v3}, LHi/o;->Y0(Ljava/util/List;LEi/r;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v1}, LEi/e;->m()Luj/H;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v0, v2}, LHi/D;->V0(Luj/H;)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v1}, LEi/A;->h0()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    iput-boolean v1, v0, LHi/D;->T:Z

    .line 89
    .line 90
    sget-object v1, Laj/b;->o:Laj/b$a;

    .line 91
    .line 92
    iget v2, p1, LYi/c;->d:I

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    xor-int/lit8 v1, v1, 0x1

    .line 103
    .line 104
    iput-boolean v1, v0, LHi/D;->Y:Z

    .line 105
    .line 106
    return-object v0
.end method

.method public final e(LYi/h;)Lsj/v;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    const-string v1, "proto"

    .line 6
    .line 7
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v1, v6, LYi/h;->c:I

    .line 11
    .line 12
    const/4 v12, 0x1

    .line 13
    and-int/2addr v1, v12

    .line 14
    if-ne v1, v12, :cond_0

    .line 15
    .line 16
    iget v1, v6, LYi/h;->d:I

    .line 17
    .line 18
    :goto_0
    move v13, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget v1, v6, LYi/h;->e:I

    .line 21
    .line 22
    and-int/lit8 v2, v1, 0x3f

    .line 23
    .line 24
    shr-int/lit8 v1, v1, 0x8

    .line 25
    .line 26
    shl-int/lit8 v1, v1, 0x6

    .line 27
    .line 28
    add-int/2addr v1, v2

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    sget-object v1, Lqj/c;->FUNCTION:Lqj/c;

    .line 31
    .line 32
    invoke-virtual {v0, v6, v13, v1}, Lqj/E;->b(Lej/h$d;ILqj/c;)LFi/g;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget v2, v6, LYi/h;->c:I

    .line 37
    .line 38
    and-int/lit8 v4, v2, 0x20

    .line 39
    .line 40
    sget-object v14, LFi/g$a;->a:LFi/g$a$a;

    .line 41
    .line 42
    const/16 v5, 0x20

    .line 43
    .line 44
    iget-object v15, v0, Lqj/E;->a:Lqj/n;

    .line 45
    .line 46
    if-ne v4, v5, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    const/16 v4, 0x40

    .line 50
    .line 51
    and-int/2addr v2, v4

    .line 52
    if-ne v2, v4, :cond_2

    .line 53
    .line 54
    :goto_2
    new-instance v2, Lsj/a;

    .line 55
    .line 56
    iget-object v4, v15, Lqj/n;->a:Lqj/l;

    .line 57
    .line 58
    iget-object v4, v4, Lqj/l;->a:Ltj/c;

    .line 59
    .line 60
    new-instance v5, Lqj/A;

    .line 61
    .line 62
    invoke-direct {v5, v0, v6, v1}, Lqj/A;-><init>(Lqj/E;Lej/h$d;Lqj/c;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {v2, v4, v5}, Lsj/a;-><init>(Ltj/c;Loi/a;)V

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_2
    move-object v2, v14

    .line 70
    :goto_3
    iget-object v0, v15, Lqj/n;->c:LEi/k;

    .line 71
    .line 72
    invoke-static {v0}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget v1, v6, LYi/h;->f:I

    .line 77
    .line 78
    iget-object v4, v15, Lqj/n;->b:Laj/c;

    .line 79
    .line 80
    invoke-static {v4, v1}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0, v1}, Ldj/c;->a(Ldj/f;)Ldj/c;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sget-object v1, Lqj/K;->a:Ldj/c;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_3

    .line 95
    .line 96
    sget-object v0, Laj/h;->b:Laj/h;

    .line 97
    .line 98
    :goto_4
    move-object v9, v0

    .line 99
    goto :goto_5

    .line 100
    :cond_3
    iget-object v0, v15, Lqj/n;->e:Laj/h;

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :goto_5
    new-instance v0, Lsj/v;

    .line 104
    .line 105
    iget v1, v6, LYi/h;->f:I

    .line 106
    .line 107
    invoke-static {v4, v1}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    sget-object v1, Laj/b;->p:Laj/b$b;

    .line 112
    .line 113
    invoke-virtual {v1, v13}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, LYi/i;

    .line 118
    .line 119
    invoke-static {v1}, Lqj/J;->b(LYi/i;)LEi/b$a;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    iget-object v8, v15, Lqj/n;->d:Laj/g;

    .line 124
    .line 125
    move-object v1, v2

    .line 126
    const/4 v2, 0x0

    .line 127
    const/4 v11, 0x0

    .line 128
    move-object v7, v1

    .line 129
    iget-object v1, v15, Lqj/n;->c:LEi/k;

    .line 130
    .line 131
    move-object v10, v7

    .line 132
    iget-object v7, v15, Lqj/n;->b:Laj/c;

    .line 133
    .line 134
    move-object/from16 v16, v10

    .line 135
    .line 136
    iget-object v10, v15, Lqj/n;->g:LWi/p;

    .line 137
    .line 138
    move/from16 v26, v12

    .line 139
    .line 140
    move-object/from16 v12, v16

    .line 141
    .line 142
    invoke-direct/range {v0 .. v11}, Lsj/v;-><init>(LEi/k;LEi/a0;LFi/g;Ldj/f;LEi/b$a;LYi/h;Laj/c;Laj/g;Laj/h;LWi/p;LEi/b0;)V

    .line 143
    .line 144
    .line 145
    iget-object v1, v6, LYi/h;->j:Ljava/util/List;

    .line 146
    .line 147
    const-string v2, "getTypeParameterList(...)"

    .line 148
    .line 149
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v15, v0, v1}, Lqj/n;->b(Lqj/n;LHi/t;Ljava/util/List;)Lqj/n;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-static {v6, v8}, Laj/f;->b(LYi/h;Laj/g;)LYi/p;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    const/4 v3, 0x0

    .line 161
    iget-object v4, v1, Lqj/n;->h:Lqj/N;

    .line 162
    .line 163
    if-eqz v2, :cond_4

    .line 164
    .line 165
    invoke-virtual {v4, v2}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    if-eqz v2, :cond_4

    .line 170
    .line 171
    invoke-static {v0, v2, v12}, Lgj/g;->h(LEi/a;Luj/z;LFi/g;)LHi/W;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    move-object/from16 v17, v2

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_4
    move-object/from16 v17, v3

    .line 179
    .line 180
    :goto_6
    iget-object v2, v15, Lqj/n;->c:LEi/k;

    .line 181
    .line 182
    instance-of v5, v2, LEi/e;

    .line 183
    .line 184
    if-eqz v5, :cond_5

    .line 185
    .line 186
    check-cast v2, LEi/e;

    .line 187
    .line 188
    goto :goto_7

    .line 189
    :cond_5
    move-object v2, v3

    .line 190
    :goto_7
    if-eqz v2, :cond_6

    .line 191
    .line 192
    invoke-interface {v2}, LEi/e;->H0()LEi/X;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    move-object/from16 v18, v2

    .line 197
    .line 198
    goto :goto_8

    .line 199
    :cond_6
    move-object/from16 v18, v3

    .line 200
    .line 201
    :goto_8
    iget-object v2, v6, LYi/h;->x:Ljava/util/List;

    .line 202
    .line 203
    move-object v5, v2

    .line 204
    check-cast v5, Ljava/util/Collection;

    .line 205
    .line 206
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    if-nez v5, :cond_7

    .line 211
    .line 212
    goto :goto_9

    .line 213
    :cond_7
    move-object v2, v3

    .line 214
    :goto_9
    if-nez v2, :cond_9

    .line 215
    .line 216
    iget-object v2, v6, LYi/h;->y:Ljava/util/List;

    .line 217
    .line 218
    const-string v5, "getContextReceiverTypeIdList(...)"

    .line 219
    .line 220
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    check-cast v2, Ljava/lang/Iterable;

    .line 224
    .line 225
    new-instance v5, Ljava/util/ArrayList;

    .line 226
    .line 227
    const/16 v7, 0xa

    .line 228
    .line 229
    invoke-static {v2, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 230
    .line 231
    .line 232
    move-result v7

    .line 233
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    if-eqz v7, :cond_8

    .line 245
    .line 246
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    check-cast v7, Ljava/lang/Integer;

    .line 251
    .line 252
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    invoke-virtual {v8, v7}, Laj/g;->a(I)LYi/p;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    goto :goto_a

    .line 267
    :cond_8
    move-object v2, v5

    .line 268
    :cond_9
    check-cast v2, Ljava/lang/Iterable;

    .line 269
    .line 270
    new-instance v5, Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 273
    .line 274
    .line 275
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    const/4 v7, 0x0

    .line 280
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    if-eqz v9, :cond_c

    .line 285
    .line 286
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    add-int/lit8 v10, v7, 0x1

    .line 291
    .line 292
    if-ltz v7, :cond_b

    .line 293
    .line 294
    check-cast v9, LYi/p;

    .line 295
    .line 296
    invoke-virtual {v4, v9}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 297
    .line 298
    .line 299
    move-result-object v9

    .line 300
    invoke-static {v0, v9, v3, v14, v7}, Lgj/g;->b(LEi/a;Luj/z;Ldj/f;LFi/g;I)LHi/W;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    if-eqz v7, :cond_a

    .line 305
    .line 306
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    :cond_a
    move v7, v10

    .line 310
    goto :goto_b

    .line 311
    :cond_b
    invoke-static {}, Lbi/o;->z()V

    .line 312
    .line 313
    .line 314
    throw v3

    .line 315
    :cond_c
    invoke-virtual {v4}, Lqj/N;->b()Ljava/util/List;

    .line 316
    .line 317
    .line 318
    move-result-object v20

    .line 319
    iget-object v2, v6, LYi/h;->L:Ljava/util/List;

    .line 320
    .line 321
    const-string v3, "getValueParameterList(...)"

    .line 322
    .line 323
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    sget-object v3, Lqj/c;->FUNCTION:Lqj/c;

    .line 327
    .line 328
    iget-object v1, v1, Lqj/n;->i:Lqj/E;

    .line 329
    .line 330
    invoke-virtual {v1, v2, v6, v3}, Lqj/E;->g(Ljava/util/List;Lej/h$d;Lqj/c;)Ljava/util/List;

    .line 331
    .line 332
    .line 333
    move-result-object v21

    .line 334
    invoke-static {v6, v8}, Laj/f;->c(LYi/h;Laj/g;)LYi/p;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {v4, v1}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 339
    .line 340
    .line 341
    move-result-object v22

    .line 342
    sget-object v1, Laj/b;->e:Laj/b$b;

    .line 343
    .line 344
    invoke-virtual {v1, v13}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    check-cast v1, LYi/j;

    .line 349
    .line 350
    invoke-static {v1}, Lqj/I;->a(LYi/j;)LEi/B;

    .line 351
    .line 352
    .line 353
    move-result-object v23

    .line 354
    sget-object v1, Laj/b;->d:Laj/b$b;

    .line 355
    .line 356
    invoke-virtual {v1, v13}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    check-cast v1, LYi/w;

    .line 361
    .line 362
    invoke-static {v1}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 363
    .line 364
    .line 365
    move-result-object v24

    .line 366
    sget-object v25, Lbi/y;->a:Lbi/y;

    .line 367
    .line 368
    move-object/from16 v16, v0

    .line 369
    .line 370
    move-object/from16 v19, v5

    .line 371
    .line 372
    invoke-virtual/range {v16 .. v25}, LHi/X;->a1(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;Ljava/util/Map;)LHi/X;

    .line 373
    .line 374
    .line 375
    move-object/from16 v0, v16

    .line 376
    .line 377
    sget-object v1, Laj/b;->q:Laj/b$a;

    .line 378
    .line 379
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    iput-boolean v1, v0, LHi/D;->y:Z

    .line 388
    .line 389
    sget-object v1, Laj/b;->r:Laj/b$a;

    .line 390
    .line 391
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    iput-boolean v1, v0, LHi/D;->H:Z

    .line 400
    .line 401
    sget-object v1, Laj/b;->u:Laj/b$a;

    .line 402
    .line 403
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    iput-boolean v1, v0, LHi/D;->L:Z

    .line 412
    .line 413
    sget-object v1, Laj/b;->s:Laj/b$a;

    .line 414
    .line 415
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    iput-boolean v1, v0, LHi/D;->M:Z

    .line 424
    .line 425
    sget-object v1, Laj/b;->t:Laj/b$a;

    .line 426
    .line 427
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    iput-boolean v1, v0, LHi/D;->Q:Z

    .line 436
    .line 437
    sget-object v1, Laj/b;->v:Laj/b$a;

    .line 438
    .line 439
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    iput-boolean v1, v0, LHi/D;->X:Z

    .line 448
    .line 449
    sget-object v1, Laj/b;->w:Laj/b$a;

    .line 450
    .line 451
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 456
    .line 457
    .line 458
    move-result v1

    .line 459
    iput-boolean v1, v0, LHi/D;->T:Z

    .line 460
    .line 461
    sget-object v1, Laj/b;->x:Laj/b$a;

    .line 462
    .line 463
    invoke-virtual {v1, v13}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 468
    .line 469
    .line 470
    move-result v1

    .line 471
    xor-int/lit8 v1, v1, 0x1

    .line 472
    .line 473
    iput-boolean v1, v0, LHi/D;->Y:Z

    .line 474
    .line 475
    iget-object v1, v15, Lqj/n;->a:Lqj/l;

    .line 476
    .line 477
    iget-object v1, v1, Lqj/l;->m:Lqj/k$a;

    .line 478
    .line 479
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 480
    .line 481
    .line 482
    return-object v0
.end method

.method public final f(LYi/m;)Lsj/u;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    const-string v1, "proto"

    .line 6
    .line 7
    invoke-static {v15, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v1, v15, LYi/m;->c:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    and-int/2addr v1, v2

    .line 14
    const/16 v20, 0x6

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    iget v1, v15, LYi/m;->d:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget v1, v15, LYi/m;->e:I

    .line 22
    .line 23
    and-int/lit8 v3, v1, 0x3f

    .line 24
    .line 25
    shr-int/lit8 v1, v1, 0x8

    .line 26
    .line 27
    shl-int/lit8 v1, v1, 0x6

    .line 28
    .line 29
    add-int/2addr v1, v3

    .line 30
    :goto_0
    new-instance v4, Lsj/u;

    .line 31
    .line 32
    iget-object v3, v0, Lqj/E;->a:Lqj/n;

    .line 33
    .line 34
    move v5, v2

    .line 35
    iget-object v2, v3, Lqj/n;->c:LEi/k;

    .line 36
    .line 37
    sget-object v6, Lqj/c;->PROPERTY:Lqj/c;

    .line 38
    .line 39
    invoke-virtual {v0, v15, v1, v6}, Lqj/E;->b(Lej/h$d;ILqj/c;)LFi/g;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    sget-object v7, Laj/b;->e:Laj/b$b;

    .line 44
    .line 45
    invoke-virtual {v7, v1}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    check-cast v7, LYi/j;

    .line 50
    .line 51
    invoke-static {v7}, Lqj/I;->a(LYi/j;)LEi/B;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    sget-object v8, Laj/b;->d:Laj/b$b;

    .line 56
    .line 57
    invoke-virtual {v8, v1}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    check-cast v8, LYi/w;

    .line 62
    .line 63
    invoke-static {v8}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    sget-object v9, Laj/b;->y:Laj/b$a;

    .line 68
    .line 69
    invoke-virtual {v9, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    iget v10, v15, LYi/m;->f:I

    .line 78
    .line 79
    iget-object v11, v3, Lqj/n;->b:Laj/c;

    .line 80
    .line 81
    invoke-static {v11, v10}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    sget-object v11, Laj/b;->p:Laj/b$b;

    .line 86
    .line 87
    invoke-virtual {v11, v1}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v11

    .line 91
    check-cast v11, LYi/i;

    .line 92
    .line 93
    invoke-static {v11}, Lqj/J;->b(LYi/i;)LEi/b$a;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    sget-object v12, Laj/b;->C:Laj/b$a;

    .line 98
    .line 99
    invoke-virtual {v12, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    sget-object v13, Laj/b;->B:Laj/b$a;

    .line 108
    .line 109
    invoke-virtual {v13, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 110
    .line 111
    .line 112
    move-result-object v13

    .line 113
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    sget-object v14, Laj/b;->E:Laj/b$a;

    .line 118
    .line 119
    invoke-virtual {v14, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    .line 125
    .line 126
    move-result v14

    .line 127
    sget-object v5, Laj/b;->F:Laj/b$a;

    .line 128
    .line 129
    invoke-virtual {v5, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    move-object/from16 v17, v2

    .line 138
    .line 139
    sget-object v2, Laj/b;->G:Laj/b$a;

    .line 140
    .line 141
    invoke-virtual {v2, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    move/from16 v18, v1

    .line 150
    .line 151
    iget-object v1, v3, Lqj/n;->d:Laj/g;

    .line 152
    .line 153
    const/16 v19, 0x0

    .line 154
    .line 155
    move-object/from16 v21, v1

    .line 156
    .line 157
    iget-object v1, v3, Lqj/n;->b:Laj/c;

    .line 158
    .line 159
    move-object/from16 v22, v1

    .line 160
    .line 161
    iget-object v1, v3, Lqj/n;->e:Laj/h;

    .line 162
    .line 163
    move-object/from16 v23, v1

    .line 164
    .line 165
    iget-object v1, v3, Lqj/n;->g:LWi/p;

    .line 166
    .line 167
    move v0, v13

    .line 168
    move v13, v5

    .line 169
    move-object v5, v7

    .line 170
    move v7, v9

    .line 171
    move-object v9, v11

    .line 172
    move v11, v0

    .line 173
    move-object v0, v3

    .line 174
    move-object/from16 v3, v19

    .line 175
    .line 176
    move-object/from16 v16, v22

    .line 177
    .line 178
    move-object/from16 v19, v1

    .line 179
    .line 180
    move-object v1, v4

    .line 181
    move-object v4, v6

    .line 182
    move-object v6, v8

    .line 183
    move-object v8, v10

    .line 184
    move v10, v12

    .line 185
    move v12, v14

    .line 186
    move v14, v2

    .line 187
    move-object/from16 v2, v17

    .line 188
    .line 189
    move-object/from16 v17, v21

    .line 190
    .line 191
    move/from16 v21, v18

    .line 192
    .line 193
    move-object/from16 v18, v23

    .line 194
    .line 195
    invoke-direct/range {v1 .. v19}, Lsj/u;-><init>(LEi/k;LEi/U;LFi/g;LEi/B;LEi/r;ZLdj/f;LEi/b$a;ZZZZZLYi/m;Laj/c;Laj/g;Laj/h;LWi/p;)V

    .line 196
    .line 197
    .line 198
    move-object v4, v1

    .line 199
    move-object/from16 v1, v17

    .line 200
    .line 201
    iget-object v2, v15, LYi/m;->j:Ljava/util/List;

    .line 202
    .line 203
    const-string v3, "getTypeParameterList(...)"

    .line 204
    .line 205
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-static {v0, v4, v2}, Lqj/n;->b(Lqj/n;LHi/t;Ljava/util/List;)Lqj/n;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    sget-object v3, Laj/b;->z:Laj/b$a;

    .line 213
    .line 214
    move/from16 v14, v21

    .line 215
    .line 216
    invoke-virtual {v3, v14}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 221
    .line 222
    .line 223
    move-result v9

    .line 224
    sget-object v3, LFi/g$a;->a:LFi/g$a$a;

    .line 225
    .line 226
    const/16 v5, 0x40

    .line 227
    .line 228
    const/16 v6, 0x20

    .line 229
    .line 230
    if-eqz v9, :cond_2

    .line 231
    .line 232
    iget v7, v15, LYi/m;->c:I

    .line 233
    .line 234
    and-int/lit8 v8, v7, 0x20

    .line 235
    .line 236
    if-ne v8, v6, :cond_1

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_1
    and-int/2addr v7, v5

    .line 240
    if-ne v7, v5, :cond_2

    .line 241
    .line 242
    :goto_1
    sget-object v7, Lqj/c;->PROPERTY_GETTER:Lqj/c;

    .line 243
    .line 244
    new-instance v8, Lsj/a;

    .line 245
    .line 246
    iget-object v10, v0, Lqj/n;->a:Lqj/l;

    .line 247
    .line 248
    iget-object v10, v10, Lqj/l;->a:Ltj/c;

    .line 249
    .line 250
    new-instance v11, Lqj/A;

    .line 251
    .line 252
    move-object/from16 v12, p0

    .line 253
    .line 254
    invoke-direct {v11, v12, v15, v7}, Lqj/A;-><init>(Lqj/E;Lej/h$d;Lqj/c;)V

    .line 255
    .line 256
    .line 257
    invoke-direct {v8, v10, v11}, Lsj/a;-><init>(Ltj/c;Loi/a;)V

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_2
    move-object/from16 v12, p0

    .line 262
    .line 263
    move-object v8, v3

    .line 264
    :goto_2
    invoke-static {v15, v1}, Laj/f;->d(LYi/m;Laj/g;)LYi/p;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    iget-object v10, v2, Lqj/n;->h:Lqj/N;

    .line 269
    .line 270
    invoke-virtual {v10, v7}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 271
    .line 272
    .line 273
    move-result-object v7

    .line 274
    invoke-virtual {v10}, Lqj/N;->b()Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    iget-object v13, v0, Lqj/n;->c:LEi/k;

    .line 279
    .line 280
    move/from16 v16, v5

    .line 281
    .line 282
    instance-of v5, v13, LEi/e;

    .line 283
    .line 284
    if-eqz v5, :cond_3

    .line 285
    .line 286
    check-cast v13, LEi/e;

    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_3
    const/4 v13, 0x0

    .line 290
    :goto_3
    if-eqz v13, :cond_4

    .line 291
    .line 292
    invoke-interface {v13}, LEi/e;->H0()LEi/X;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    goto :goto_4

    .line 297
    :cond_4
    const/4 v5, 0x0

    .line 298
    :goto_4
    iget v13, v15, LYi/m;->c:I

    .line 299
    .line 300
    and-int/lit8 v6, v13, 0x20

    .line 301
    .line 302
    move-object/from16 v19, v0

    .line 303
    .line 304
    const/16 v0, 0x20

    .line 305
    .line 306
    if-ne v6, v0, :cond_5

    .line 307
    .line 308
    const/4 v0, 0x1

    .line 309
    goto :goto_5

    .line 310
    :cond_5
    const/4 v0, 0x0

    .line 311
    :goto_5
    if-eqz v0, :cond_6

    .line 312
    .line 313
    iget-object v0, v15, LYi/m;->k:LYi/p;

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_6
    and-int/lit8 v0, v13, 0x40

    .line 317
    .line 318
    move/from16 v6, v16

    .line 319
    .line 320
    if-ne v0, v6, :cond_7

    .line 321
    .line 322
    iget v0, v15, LYi/m;->l:I

    .line 323
    .line 324
    invoke-virtual {v1, v0}, Laj/g;->a(I)LYi/p;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    goto :goto_6

    .line 329
    :cond_7
    const/4 v0, 0x0

    .line 330
    :goto_6
    if-eqz v0, :cond_8

    .line 331
    .line 332
    invoke-virtual {v10, v0}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    if-eqz v0, :cond_8

    .line 337
    .line 338
    invoke-static {v4, v0, v8}, Lgj/g;->h(LEi/a;Luj/z;LFi/g;)LHi/W;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    goto :goto_7

    .line 343
    :cond_8
    const/4 v0, 0x0

    .line 344
    :goto_7
    iget-object v6, v15, LYi/m;->x:Ljava/util/List;

    .line 345
    .line 346
    move-object v8, v6

    .line 347
    check-cast v8, Ljava/util/Collection;

    .line 348
    .line 349
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 350
    .line 351
    .line 352
    move-result v8

    .line 353
    if-nez v8, :cond_9

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_9
    const/4 v6, 0x0

    .line 357
    :goto_8
    const/16 v13, 0xa

    .line 358
    .line 359
    if-nez v6, :cond_b

    .line 360
    .line 361
    iget-object v6, v15, LYi/m;->y:Ljava/util/List;

    .line 362
    .line 363
    const-string v8, "getContextReceiverTypeIdList(...)"

    .line 364
    .line 365
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    check-cast v6, Ljava/lang/Iterable;

    .line 369
    .line 370
    new-instance v8, Ljava/util/ArrayList;

    .line 371
    .line 372
    move-object/from16 v16, v0

    .line 373
    .line 374
    invoke-static {v6, v13}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 379
    .line 380
    .line 381
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 386
    .line 387
    .line 388
    move-result v6

    .line 389
    if-eqz v6, :cond_a

    .line 390
    .line 391
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v6

    .line 395
    check-cast v6, Ljava/lang/Integer;

    .line 396
    .line 397
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 401
    .line 402
    .line 403
    move-result v6

    .line 404
    invoke-virtual {v1, v6}, Laj/g;->a(I)LYi/p;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    goto :goto_9

    .line 412
    :cond_a
    move-object v6, v8

    .line 413
    goto :goto_a

    .line 414
    :cond_b
    move-object/from16 v16, v0

    .line 415
    .line 416
    :goto_a
    check-cast v6, Ljava/lang/Iterable;

    .line 417
    .line 418
    new-instance v8, Ljava/util/ArrayList;

    .line 419
    .line 420
    invoke-static {v6, v13}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 425
    .line 426
    .line 427
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    const/4 v1, 0x0

    .line 432
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 433
    .line 434
    .line 435
    move-result v6

    .line 436
    if-eqz v6, :cond_d

    .line 437
    .line 438
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v6

    .line 442
    add-int/lit8 v17, v1, 0x1

    .line 443
    .line 444
    if-ltz v1, :cond_c

    .line 445
    .line 446
    check-cast v6, LYi/p;

    .line 447
    .line 448
    invoke-virtual {v10, v6}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 449
    .line 450
    .line 451
    move-result-object v6

    .line 452
    move/from16 v22, v13

    .line 453
    .line 454
    const/4 v13, 0x0

    .line 455
    invoke-static {v4, v6, v13, v3, v1}, Lgj/g;->b(LEi/a;Luj/z;Ldj/f;LFi/g;I)LHi/W;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move/from16 v1, v17

    .line 463
    .line 464
    move/from16 v13, v22

    .line 465
    .line 466
    goto :goto_b

    .line 467
    :cond_c
    const/4 v13, 0x0

    .line 468
    invoke-static {}, Lbi/o;->z()V

    .line 469
    .line 470
    .line 471
    throw v13

    .line 472
    :cond_d
    move-object v3, v4

    .line 473
    move-object v6, v5

    .line 474
    move-object v4, v7

    .line 475
    move-object v5, v11

    .line 476
    move/from16 v22, v13

    .line 477
    .line 478
    move-object/from16 v7, v16

    .line 479
    .line 480
    const/4 v0, 0x0

    .line 481
    invoke-virtual/range {v3 .. v8}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 482
    .line 483
    .line 484
    move-object v4, v3

    .line 485
    sget-object v1, Laj/b;->c:Laj/b$a;

    .line 486
    .line 487
    invoke-virtual {v1, v14}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 488
    .line 489
    .line 490
    move-result-object v3

    .line 491
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 492
    .line 493
    .line 494
    move-result v3

    .line 495
    sget-object v5, Laj/b;->d:Laj/b$b;

    .line 496
    .line 497
    invoke-virtual {v5, v14}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    check-cast v6, LYi/w;

    .line 502
    .line 503
    sget-object v7, Laj/b;->e:Laj/b$b;

    .line 504
    .line 505
    invoke-virtual {v7, v14}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v8

    .line 509
    check-cast v8, LYi/j;

    .line 510
    .line 511
    if-eqz v6, :cond_1b

    .line 512
    .line 513
    if-eqz v8, :cond_1a

    .line 514
    .line 515
    if-eqz v3, :cond_e

    .line 516
    .line 517
    iget v1, v1, Laj/b$c;->a:I

    .line 518
    .line 519
    const/16 v16, 0x1

    .line 520
    .line 521
    shl-int v1, v16, v1

    .line 522
    .line 523
    goto :goto_c

    .line 524
    :cond_e
    const/16 v16, 0x1

    .line 525
    .line 526
    const/4 v1, 0x0

    .line 527
    :goto_c
    invoke-interface {v8}, Lej/i$a;->getNumber()I

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    iget v8, v7, Laj/b$c;->a:I

    .line 532
    .line 533
    shl-int/2addr v3, v8

    .line 534
    or-int/2addr v1, v3

    .line 535
    invoke-interface {v6}, Lej/i$a;->getNumber()I

    .line 536
    .line 537
    .line 538
    move-result v3

    .line 539
    iget v6, v5, Laj/b$c;->a:I

    .line 540
    .line 541
    shl-int/2addr v3, v6

    .line 542
    or-int/2addr v1, v3

    .line 543
    sget-object v3, Laj/b;->K:Laj/b$a;

    .line 544
    .line 545
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 546
    .line 547
    .line 548
    sget-object v6, Laj/b;->L:Laj/b$a;

    .line 549
    .line 550
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 551
    .line 552
    .line 553
    sget-object v8, Laj/b;->M:Laj/b$a;

    .line 554
    .line 555
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 556
    .line 557
    .line 558
    sget-object v13, LEi/b0;->a:LEi/b0$a;

    .line 559
    .line 560
    if-eqz v9, :cond_11

    .line 561
    .line 562
    iget v9, v15, LYi/m;->c:I

    .line 563
    .line 564
    const/16 v10, 0x100

    .line 565
    .line 566
    and-int/2addr v9, v10

    .line 567
    if-ne v9, v10, :cond_f

    .line 568
    .line 569
    iget v9, v15, LYi/m;->M:I

    .line 570
    .line 571
    goto :goto_d

    .line 572
    :cond_f
    move v9, v1

    .line 573
    :goto_d
    invoke-virtual {v3, v9}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 574
    .line 575
    .line 576
    move-result-object v10

    .line 577
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 578
    .line 579
    .line 580
    move-result v10

    .line 581
    invoke-virtual {v6, v9}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 582
    .line 583
    .line 584
    move-result-object v11

    .line 585
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 586
    .line 587
    .line 588
    move-result v11

    .line 589
    invoke-virtual {v8, v9}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 590
    .line 591
    .line 592
    move-result-object v17

    .line 593
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Boolean;->booleanValue()Z

    .line 594
    .line 595
    .line 596
    move-result v17

    .line 597
    move-object/from16 v18, v0

    .line 598
    .line 599
    sget-object v0, Lqj/c;->PROPERTY_GETTER:Lqj/c;

    .line 600
    .line 601
    invoke-virtual {v12, v15, v9, v0}, Lqj/E;->b(Lej/h$d;ILqj/c;)LFi/g;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    if-eqz v10, :cond_10

    .line 606
    .line 607
    move-object/from16 v22, v3

    .line 608
    .line 609
    new-instance v3, LHi/U;

    .line 610
    .line 611
    invoke-virtual {v7, v9}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    move-result-object v23

    .line 615
    check-cast v23, LYi/j;

    .line 616
    .line 617
    invoke-static/range {v23 .. v23}, Lqj/I;->a(LYi/j;)LEi/B;

    .line 618
    .line 619
    .line 620
    move-result-object v23

    .line 621
    invoke-virtual {v5, v9}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v9

    .line 625
    check-cast v9, LYi/w;

    .line 626
    .line 627
    invoke-static {v9}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 628
    .line 629
    .line 630
    move-result-object v9

    .line 631
    xor-int/lit8 v10, v10, 0x1

    .line 632
    .line 633
    move-object/from16 v24, v7

    .line 634
    .line 635
    move-object v7, v9

    .line 636
    move v9, v11

    .line 637
    invoke-virtual {v4}, LHi/T;->getKind()LEi/b$a;

    .line 638
    .line 639
    .line 640
    move-result-object v11

    .line 641
    const/4 v12, 0x0

    .line 642
    move-object/from16 v25, v5

    .line 643
    .line 644
    move-object v5, v0

    .line 645
    move-object v0, v8

    .line 646
    move v8, v10

    .line 647
    move/from16 v10, v17

    .line 648
    .line 649
    move-object/from16 v17, v2

    .line 650
    .line 651
    move-object v2, v6

    .line 652
    move-object/from16 v6, v23

    .line 653
    .line 654
    move-object/from16 v23, v24

    .line 655
    .line 656
    move/from16 v24, v16

    .line 657
    .line 658
    move/from16 v16, v1

    .line 659
    .line 660
    move-object/from16 v1, v22

    .line 661
    .line 662
    move-object/from16 v22, v25

    .line 663
    .line 664
    invoke-direct/range {v3 .. v13}, LHi/U;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/V;LEi/b0;)V

    .line 665
    .line 666
    .line 667
    :goto_e
    move-object v6, v3

    .line 668
    goto :goto_f

    .line 669
    :cond_10
    move-object/from16 v17, v2

    .line 670
    .line 671
    move-object/from16 v22, v5

    .line 672
    .line 673
    move-object v2, v6

    .line 674
    move-object/from16 v23, v7

    .line 675
    .line 676
    move/from16 v24, v16

    .line 677
    .line 678
    move-object v5, v0

    .line 679
    move/from16 v16, v1

    .line 680
    .line 681
    move-object v1, v3

    .line 682
    move-object v0, v8

    .line 683
    invoke-static {v4, v5}, Lgj/g;->c(LEi/U;LFi/g;)LHi/U;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    goto :goto_e

    .line 688
    :goto_f
    invoke-virtual {v4}, LHi/T;->getReturnType()Luj/z;

    .line 689
    .line 690
    .line 691
    move-result-object v3

    .line 692
    invoke-virtual {v6, v3}, LHi/U;->P0(Luj/z;)V

    .line 693
    .line 694
    .line 695
    goto :goto_10

    .line 696
    :cond_11
    move-object/from16 v18, v0

    .line 697
    .line 698
    move-object/from16 v17, v2

    .line 699
    .line 700
    move-object/from16 v22, v5

    .line 701
    .line 702
    move-object v2, v6

    .line 703
    move-object/from16 v23, v7

    .line 704
    .line 705
    move-object v0, v8

    .line 706
    move/from16 v24, v16

    .line 707
    .line 708
    move/from16 v16, v1

    .line 709
    .line 710
    move-object v1, v3

    .line 711
    move-object/from16 v6, v18

    .line 712
    .line 713
    :goto_10
    sget-object v3, Laj/b;->A:Laj/b$a;

    .line 714
    .line 715
    invoke-virtual {v3, v14}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 716
    .line 717
    .line 718
    move-result-object v3

    .line 719
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 720
    .line 721
    .line 722
    move-result v3

    .line 723
    if-eqz v3, :cond_15

    .line 724
    .line 725
    iget v3, v15, LYi/m;->c:I

    .line 726
    .line 727
    const/16 v5, 0x200

    .line 728
    .line 729
    and-int/2addr v3, v5

    .line 730
    if-ne v3, v5, :cond_12

    .line 731
    .line 732
    iget v3, v15, LYi/m;->Q:I

    .line 733
    .line 734
    goto :goto_11

    .line 735
    :cond_12
    move/from16 v3, v16

    .line 736
    .line 737
    :goto_11
    invoke-virtual {v1, v3}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 738
    .line 739
    .line 740
    move-result-object v1

    .line 741
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 742
    .line 743
    .line 744
    move-result v1

    .line 745
    invoke-virtual {v2, v3}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 746
    .line 747
    .line 748
    move-result-object v2

    .line 749
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 750
    .line 751
    .line 752
    move-result v9

    .line 753
    invoke-virtual {v0, v3}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 754
    .line 755
    .line 756
    move-result-object v0

    .line 757
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 758
    .line 759
    .line 760
    move-result v10

    .line 761
    sget-object v0, Lqj/c;->PROPERTY_SETTER:Lqj/c;

    .line 762
    .line 763
    move-object/from16 v2, p0

    .line 764
    .line 765
    invoke-virtual {v2, v15, v3, v0}, Lqj/E;->b(Lej/h$d;ILqj/c;)LFi/g;

    .line 766
    .line 767
    .line 768
    move-result-object v5

    .line 769
    if-eqz v1, :cond_14

    .line 770
    .line 771
    new-instance v7, LHi/V;

    .line 772
    .line 773
    move-object/from16 v8, v23

    .line 774
    .line 775
    invoke-virtual {v8, v3}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v8

    .line 779
    check-cast v8, LYi/j;

    .line 780
    .line 781
    invoke-static {v8}, Lqj/I;->a(LYi/j;)LEi/B;

    .line 782
    .line 783
    .line 784
    move-result-object v8

    .line 785
    move-object/from16 v11, v22

    .line 786
    .line 787
    invoke-virtual {v11, v3}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v3

    .line 791
    check-cast v3, LYi/w;

    .line 792
    .line 793
    invoke-static {v3}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 794
    .line 795
    .line 796
    move-result-object v3

    .line 797
    xor-int/lit8 v1, v1, 0x1

    .line 798
    .line 799
    invoke-virtual {v4}, LHi/T;->getKind()LEi/b$a;

    .line 800
    .line 801
    .line 802
    move-result-object v11

    .line 803
    const/4 v12, 0x0

    .line 804
    move-object/from16 v25, v8

    .line 805
    .line 806
    move v8, v1

    .line 807
    move-object v1, v6

    .line 808
    move-object/from16 v6, v25

    .line 809
    .line 810
    move-object/from16 v25, v7

    .line 811
    .line 812
    move-object v7, v3

    .line 813
    move-object/from16 v3, v25

    .line 814
    .line 815
    invoke-direct/range {v3 .. v13}, LHi/V;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/W;LEi/b0;)V

    .line 816
    .line 817
    .line 818
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 819
    .line 820
    move-object/from16 v6, v17

    .line 821
    .line 822
    invoke-static {v6, v3, v5}, Lqj/n;->b(Lqj/n;LHi/t;Ljava/util/List;)Lqj/n;

    .line 823
    .line 824
    .line 825
    move-result-object v5

    .line 826
    iget-object v6, v15, LYi/m;->L:LYi/t;

    .line 827
    .line 828
    invoke-static {v6}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 829
    .line 830
    .line 831
    move-result-object v6

    .line 832
    iget-object v5, v5, Lqj/n;->i:Lqj/E;

    .line 833
    .line 834
    invoke-virtual {v5, v6, v15, v0}, Lqj/E;->g(Ljava/util/List;Lej/h$d;Lqj/c;)Ljava/util/List;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    invoke-static {v0}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    check-cast v0, LEi/n0;

    .line 843
    .line 844
    if-eqz v0, :cond_13

    .line 845
    .line 846
    iput-object v0, v3, LHi/V;->y:LEi/n0;

    .line 847
    .line 848
    move-object v6, v3

    .line 849
    goto :goto_12

    .line 850
    :cond_13
    invoke-static/range {v20 .. v20}, LHi/V;->I0(I)V

    .line 851
    .line 852
    .line 853
    throw v18

    .line 854
    :cond_14
    move-object v1, v6

    .line 855
    invoke-static {v4, v5}, Lgj/g;->d(LEi/U;LFi/g;)LHi/V;

    .line 856
    .line 857
    .line 858
    move-result-object v6

    .line 859
    goto :goto_12

    .line 860
    :cond_15
    move-object/from16 v2, p0

    .line 861
    .line 862
    move-object v1, v6

    .line 863
    move-object/from16 v6, v18

    .line 864
    .line 865
    :goto_12
    sget-object v0, Laj/b;->D:Laj/b$a;

    .line 866
    .line 867
    invoke-virtual {v0, v14}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 872
    .line 873
    .line 874
    move-result v0

    .line 875
    if-eqz v0, :cond_16

    .line 876
    .line 877
    new-instance v0, Lqj/w;

    .line 878
    .line 879
    invoke-direct {v0, v2, v15, v4}, Lqj/w;-><init>(Lqj/E;LYi/m;Lsj/u;)V

    .line 880
    .line 881
    .line 882
    move-object/from16 v13, v18

    .line 883
    .line 884
    invoke-virtual {v4, v13, v0}, LHi/g0;->M0(Ltj/j;Loi/a;)V

    .line 885
    .line 886
    .line 887
    :cond_16
    move-object/from16 v0, v19

    .line 888
    .line 889
    iget-object v0, v0, Lqj/n;->c:LEi/k;

    .line 890
    .line 891
    instance-of v3, v0, LEi/e;

    .line 892
    .line 893
    if-eqz v3, :cond_17

    .line 894
    .line 895
    check-cast v0, LEi/e;

    .line 896
    .line 897
    goto :goto_13

    .line 898
    :cond_17
    const/4 v0, 0x0

    .line 899
    :goto_13
    if-eqz v0, :cond_18

    .line 900
    .line 901
    invoke-interface {v0}, LEi/e;->getKind()LEi/f;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    goto :goto_14

    .line 906
    :cond_18
    const/4 v0, 0x0

    .line 907
    :goto_14
    sget-object v3, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 908
    .line 909
    if-ne v0, v3, :cond_19

    .line 910
    .line 911
    new-instance v0, Lqj/x;

    .line 912
    .line 913
    invoke-direct {v0, v2, v15, v4}, Lqj/x;-><init>(Lqj/E;LYi/m;Lsj/u;)V

    .line 914
    .line 915
    .line 916
    const/4 v13, 0x0

    .line 917
    invoke-virtual {v4, v13, v0}, LHi/g0;->M0(Ltj/j;Loi/a;)V

    .line 918
    .line 919
    .line 920
    :cond_19
    new-instance v0, LHi/A;

    .line 921
    .line 922
    const/4 v3, 0x0

    .line 923
    invoke-virtual {v2, v15, v3}, Lqj/E;->c(LYi/m;Z)LFi/g;

    .line 924
    .line 925
    .line 926
    move-result-object v3

    .line 927
    invoke-direct {v0, v3, v4}, LHi/A;-><init>(LFi/g;LHi/T;)V

    .line 928
    .line 929
    .line 930
    new-instance v3, LHi/A;

    .line 931
    .line 932
    move/from16 v5, v24

    .line 933
    .line 934
    invoke-virtual {v2, v15, v5}, Lqj/E;->c(LYi/m;Z)LFi/g;

    .line 935
    .line 936
    .line 937
    move-result-object v2

    .line 938
    invoke-direct {v3, v2, v4}, LHi/A;-><init>(LFi/g;LHi/T;)V

    .line 939
    .line 940
    .line 941
    invoke-virtual {v4, v1, v6, v0, v3}, LHi/T;->Q0(LHi/U;LHi/V;LHi/A;LHi/A;)V

    .line 942
    .line 943
    .line 944
    return-object v4

    .line 945
    :cond_1a
    const/16 v0, 0xb

    .line 946
    .line 947
    invoke-static {v0}, Laj/b;->a(I)V

    .line 948
    .line 949
    .line 950
    const/16 v18, 0x0

    .line 951
    .line 952
    throw v18

    .line 953
    :cond_1b
    move-object/from16 v18, v0

    .line 954
    .line 955
    invoke-static/range {v22 .. v22}, Laj/b;->a(I)V

    .line 956
    .line 957
    .line 958
    throw v18
.end method

.method public final g(Ljava/util/List;Lej/h$d;Lqj/c;)Ljava/util/List;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v7, v1, Lqj/E;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v0, v7, Lqj/n;->c:LEi/k;

    .line 6
    .line 7
    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"

    .line 8
    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    move-object v9, v0

    .line 13
    check-cast v9, LEi/a;

    .line 14
    .line 15
    invoke-interface {v9}, LEi/k;->d()LEi/k;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "getContainingDeclaration(...)"

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lqj/E;->a(LEi/k;)Lqj/H;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    move-object/from16 v0, p1

    .line 29
    .line 30
    check-cast v0, Ljava/lang/Iterable;

    .line 31
    .line 32
    new-instance v8, Ljava/util/ArrayList;

    .line 33
    .line 34
    const/16 v3, 0xa

    .line 35
    .line 36
    invoke-static {v0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-direct {v8, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v20

    .line 47
    const/16 v21, 0x0

    .line 48
    .line 49
    move/from16 v5, v21

    .line 50
    .line 51
    :goto_0
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_6

    .line 56
    .line 57
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    add-int/lit8 v22, v5, 0x1

    .line 62
    .line 63
    const/4 v10, 0x0

    .line 64
    if-ltz v5, :cond_5

    .line 65
    .line 66
    move-object v6, v0

    .line 67
    check-cast v6, LYi/t;

    .line 68
    .line 69
    iget v0, v6, LYi/t;->c:I

    .line 70
    .line 71
    const/4 v3, 0x1

    .line 72
    and-int/2addr v0, v3

    .line 73
    if-ne v0, v3, :cond_0

    .line 74
    .line 75
    iget v0, v6, LYi/t;->d:I

    .line 76
    .line 77
    move v11, v0

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    move/from16 v11, v21

    .line 80
    .line 81
    :goto_1
    if-eqz v2, :cond_1

    .line 82
    .line 83
    sget-object v0, Laj/b;->c:Laj/b$a;

    .line 84
    .line 85
    invoke-virtual {v0, v11}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    new-instance v12, Lsj/y;

    .line 96
    .line 97
    iget-object v0, v7, Lqj/n;->a:Lqj/l;

    .line 98
    .line 99
    iget-object v13, v0, Lqj/l;->a:Ltj/c;

    .line 100
    .line 101
    new-instance v0, Lqj/B;

    .line 102
    .line 103
    move-object/from16 v3, p2

    .line 104
    .line 105
    move-object/from16 v4, p3

    .line 106
    .line 107
    invoke-direct/range {v0 .. v6}, Lqj/B;-><init>(Lqj/E;Lqj/H;Lej/h$d;Lqj/c;ILYi/t;)V

    .line 108
    .line 109
    .line 110
    invoke-direct {v12, v13, v0}, Lsj/y;-><init>(Ltj/c;Loi/a;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_1
    sget-object v12, LFi/g$a;->a:LFi/g$a$a;

    .line 115
    .line 116
    :goto_2
    iget v0, v6, LYi/t;->e:I

    .line 117
    .line 118
    iget-object v1, v7, Lqj/n;->b:Laj/c;

    .line 119
    .line 120
    invoke-static {v1, v0}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 121
    .line 122
    .line 123
    move-result-object v13

    .line 124
    iget-object v0, v7, Lqj/n;->d:Laj/g;

    .line 125
    .line 126
    invoke-static {v6, v0}, Laj/f;->e(LYi/t;Laj/g;)LYi/p;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iget-object v3, v7, Lqj/n;->h:Lqj/N;

    .line 131
    .line 132
    invoke-virtual {v3, v1}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    sget-object v1, Laj/b;->H:Laj/b$a;

    .line 137
    .line 138
    invoke-virtual {v1, v11}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 143
    .line 144
    .line 145
    move-result v15

    .line 146
    sget-object v1, Laj/b;->I:Laj/b$a;

    .line 147
    .line 148
    invoke-virtual {v1, v11}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 153
    .line 154
    .line 155
    move-result v16

    .line 156
    sget-object v1, Laj/b;->J:Laj/b$a;

    .line 157
    .line 158
    invoke-virtual {v1, v11}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 163
    .line 164
    .line 165
    move-result v17

    .line 166
    iget v1, v6, LYi/t;->c:I

    .line 167
    .line 168
    and-int/lit8 v4, v1, 0x10

    .line 169
    .line 170
    const/16 v11, 0x10

    .line 171
    .line 172
    if-ne v4, v11, :cond_2

    .line 173
    .line 174
    iget-object v0, v6, LYi/t;->h:LYi/p;

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_2
    and-int/lit8 v1, v1, 0x20

    .line 178
    .line 179
    const/16 v4, 0x20

    .line 180
    .line 181
    if-ne v1, v4, :cond_3

    .line 182
    .line 183
    iget v1, v6, LYi/t;->j:I

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Laj/g;->a(I)LYi/p;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    goto :goto_3

    .line 190
    :cond_3
    move-object v0, v10

    .line 191
    :goto_3
    if-eqz v0, :cond_4

    .line 192
    .line 193
    invoke-virtual {v3, v0}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 194
    .line 195
    .line 196
    move-result-object v10

    .line 197
    :cond_4
    move-object/from16 v18, v10

    .line 198
    .line 199
    sget-object v19, LEi/b0;->a:LEi/b0$a;

    .line 200
    .line 201
    move-object v0, v8

    .line 202
    new-instance v8, LHi/e0;

    .line 203
    .line 204
    const/4 v10, 0x0

    .line 205
    move v11, v5

    .line 206
    invoke-direct/range {v8 .. v19}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-object/from16 v1, p0

    .line 213
    .line 214
    move-object v8, v0

    .line 215
    move/from16 v5, v22

    .line 216
    .line 217
    goto/16 :goto_0

    .line 218
    .line 219
    :cond_5
    invoke-static {}, Lbi/o;->z()V

    .line 220
    .line 221
    .line 222
    throw v10

    .line 223
    :cond_6
    move-object v0, v8

    .line 224
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    return-object v0
.end method
