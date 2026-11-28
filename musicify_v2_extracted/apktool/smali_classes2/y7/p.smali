.class public final synthetic Ly7/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:Loi/p;

.field public final synthetic L:Lz0/t0;

.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LU4/e;

.field public final synthetic c:Loi/p;

.field public final synthetic d:LH0/h;

.field public final synthetic e:Loi/l;

.field public final synthetic f:LWb/s;

.field public final synthetic g:LSb/z5;

.field public final synthetic h:LSb/B5;

.field public final synthetic j:Z

.field public final synthetic k:LD7/q;

.field public final synthetic l:LD7/r;

.field public final synthetic x:Loi/l;

.field public final synthetic y:Loi/p;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LU4/e;Loi/p;LH0/h;Loi/l;LWb/s;LSb/z5;LSb/B5;ZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/p;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/p;->b:LU4/e;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/p;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/p;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/p;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Ly7/p;->f:LWb/s;

    .line 15
    .line 16
    iput-object p7, p0, Ly7/p;->g:LSb/z5;

    .line 17
    .line 18
    iput-object p8, p0, Ly7/p;->h:LSb/B5;

    .line 19
    .line 20
    iput-boolean p9, p0, Ly7/p;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Ly7/p;->k:LD7/q;

    .line 23
    .line 24
    iput-object p11, p0, Ly7/p;->l:LD7/r;

    .line 25
    .line 26
    iput-object p12, p0, Ly7/p;->x:Loi/l;

    .line 27
    .line 28
    iput-object p13, p0, Ly7/p;->y:Loi/p;

    .line 29
    .line 30
    iput-object p14, p0, Ly7/p;->H:Loi/p;

    .line 31
    .line 32
    iput-object p15, p0, Ly7/p;->L:Lz0/t0;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/E;

    .line 6
    .line 7
    const-string v2, "$this$LazyColumn"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Ly7/p;->a:Ljava/util/List;

    .line 13
    .line 14
    check-cast v2, Ljava/lang/Iterable;

    .line 15
    .line 16
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x2

    .line 25
    const/4 v5, 0x1

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lkotlin/Pair;

    .line 33
    .line 34
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v6, Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Loi/p;

    .line 45
    .line 46
    new-instance v7, Lw7/w;

    .line 47
    .line 48
    const/4 v8, 0x1

    .line 49
    invoke-direct {v7, v8, v3}, Lw7/w;-><init>(ILoi/p;)V

    .line 50
    .line 51
    .line 52
    new-instance v3, LH0/h;

    .line 53
    .line 54
    const v8, -0x1f94eef8

    .line 55
    .line 56
    .line 57
    invoke-direct {v3, v8, v7, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 58
    .line 59
    .line 60
    invoke-static {v1, v6, v3, v4}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v10, v0, Ly7/p;->b:LU4/e;

    .line 65
    .line 66
    iget-object v2, v10, LU4/e;->d:Lz0/C0;

    .line 67
    .line 68
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, LT4/B;

    .line 73
    .line 74
    invoke-virtual {v2}, LT4/B;->d()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    new-instance v3, LO/p0;

    .line 79
    .line 80
    const/16 v6, 0x8

    .line 81
    .line 82
    invoke-direct {v3, v6}, LO/p0;-><init>(I)V

    .line 83
    .line 84
    .line 85
    new-instance v6, LU4/b;

    .line 86
    .line 87
    invoke-direct {v6, v3, v10}, LU4/b;-><init>(LO/p0;LU4/e;)V

    .line 88
    .line 89
    .line 90
    new-instance v3, LK/y0;

    .line 91
    .line 92
    const/16 v7, 0x8

    .line 93
    .line 94
    invoke-direct {v3, v7}, LK/y0;-><init>(I)V

    .line 95
    .line 96
    .line 97
    new-instance v7, LU4/a;

    .line 98
    .line 99
    invoke-direct {v7, v3, v10}, LU4/a;-><init>(LK/y0;LU4/e;)V

    .line 100
    .line 101
    .line 102
    new-instance v9, Ly7/q;

    .line 103
    .line 104
    iget-object v15, v0, Ly7/p;->k:LD7/q;

    .line 105
    .line 106
    iget-object v3, v0, Ly7/p;->l:LD7/r;

    .line 107
    .line 108
    iget-object v8, v0, Ly7/p;->H:Loi/p;

    .line 109
    .line 110
    iget-object v11, v0, Ly7/p;->L:Lz0/t0;

    .line 111
    .line 112
    move-object/from16 v20, v11

    .line 113
    .line 114
    iget-object v11, v0, Ly7/p;->f:LWb/s;

    .line 115
    .line 116
    iget-object v12, v0, Ly7/p;->g:LSb/z5;

    .line 117
    .line 118
    iget-object v13, v0, Ly7/p;->h:LSb/B5;

    .line 119
    .line 120
    iget-boolean v14, v0, Ly7/p;->j:Z

    .line 121
    .line 122
    iget-object v4, v0, Ly7/p;->x:Loi/l;

    .line 123
    .line 124
    iget-object v5, v0, Ly7/p;->y:Loi/p;

    .line 125
    .line 126
    move-object/from16 v16, v3

    .line 127
    .line 128
    move-object/from16 v17, v4

    .line 129
    .line 130
    move-object/from16 v18, v5

    .line 131
    .line 132
    move-object/from16 v19, v8

    .line 133
    .line 134
    invoke-direct/range {v9 .. v20}, Ly7/q;-><init>(LU4/e;LWb/s;LSb/z5;LSb/B5;ZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/t0;)V

    .line 135
    .line 136
    .line 137
    new-instance v3, LH0/h;

    .line 138
    .line 139
    const v4, -0xacc51ca

    .line 140
    .line 141
    .line 142
    const/4 v5, 0x1

    .line 143
    invoke-direct {v3, v4, v9, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v1, v2, v6, v7, v3}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 147
    .line 148
    .line 149
    iget-object v2, v0, Ly7/p;->c:Loi/p;

    .line 150
    .line 151
    if-eqz v2, :cond_1

    .line 152
    .line 153
    new-instance v3, Ly7/r;

    .line 154
    .line 155
    invoke-direct {v3, v2}, Ly7/r;-><init>(Loi/p;)V

    .line 156
    .line 157
    .line 158
    new-instance v2, LH0/h;

    .line 159
    .line 160
    const v4, 0x59426b64

    .line 161
    .line 162
    .line 163
    invoke-direct {v2, v4, v3, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 164
    .line 165
    .line 166
    const-string v3, "footer"

    .line 167
    .line 168
    const/4 v4, 0x2

    .line 169
    invoke-static {v1, v3, v2, v4}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 170
    .line 171
    .line 172
    :cond_1
    iget-object v2, v0, Ly7/p;->d:LH0/h;

    .line 173
    .line 174
    if-eqz v2, :cond_2

    .line 175
    .line 176
    new-instance v3, Ly7/s;

    .line 177
    .line 178
    invoke-direct {v3, v2}, Ly7/s;-><init>(LH0/h;)V

    .line 179
    .line 180
    .line 181
    new-instance v2, LH0/h;

    .line 182
    .line 183
    const v4, -0x65368433

    .line 184
    .line 185
    .line 186
    const/4 v5, 0x1

    .line 187
    invoke-direct {v2, v4, v3, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 188
    .line 189
    .line 190
    const-string v3, "show_complete_album"

    .line 191
    .line 192
    const/4 v4, 0x2

    .line 193
    invoke-static {v1, v3, v2, v4}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 194
    .line 195
    .line 196
    :cond_2
    iget-object v0, v0, Ly7/p;->e:Loi/l;

    .line 197
    .line 198
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object v0
.end method
