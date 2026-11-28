.class public final LR4/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LO4/w;

.field public final b:LF7/j;

.field public c:LO4/H;

.field public d:Landroid/os/Bundle;

.field public e:[Landroid/os/Bundle;

.field public final f:Lbi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbi/l<",
            "LO4/s;",
            ">;"
        }
    .end annotation
.end field

.field public final g:LQj/y0;

.field public final h:LQj/l0;

.field public final i:LQj/y0;

.field public final j:Ljava/util/LinkedHashMap;

.field public final k:Ljava/util/LinkedHashMap;

.field public final l:Ljava/util/LinkedHashMap;

.field public final m:Ljava/util/LinkedHashMap;

.field public n:Landroidx/lifecycle/C;

.field public o:Landroidx/navigation/NavControllerViewModel;

.field public final p:Ljava/util/ArrayList;

.field public q:Landroidx/lifecycle/u$b;

.field public final r:LR4/g;

.field public final s:LO4/T;

.field public final t:Ljava/util/LinkedHashMap;

.field public u:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LO4/s;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public v:LR4/h;

.field public final w:Ljava/util/LinkedHashMap;

.field public x:I

.field public final y:Ljava/util/ArrayList;

.field public final z:LQj/o0;


# direct methods
.method public constructor <init>(LO4/w;LF7/j;)V
    .locals 2

    .line 1
    const-string v0, "navController"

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
    iput-object p1, p0, LR4/m;->a:LO4/w;

    .line 10
    .line 11
    iput-object p2, p0, LR4/m;->b:LF7/j;

    .line 12
    .line 13
    new-instance p1, Lbi/l;

    .line 14
    .line 15
    invoke-direct {p1}, Lbi/l;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LR4/m;->f:Lbi/l;

    .line 19
    .line 20
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 21
    .line 22
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iput-object p2, p0, LR4/m;->g:LQj/y0;

    .line 27
    .line 28
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iput-object p2, p0, LR4/m;->h:LQj/l0;

    .line 33
    .line 34
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LR4/m;->i:LQj/y0;

    .line 39
    .line 40
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LR4/m;->j:Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, LR4/m;->k:Ljava/util/LinkedHashMap;

    .line 53
    .line 54
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 60
    .line 61
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, LR4/m;->m:Ljava/util/LinkedHashMap;

    .line 67
    .line 68
    new-instance p1, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, LR4/m;->p:Ljava/util/ArrayList;

    .line 74
    .line 75
    sget-object p1, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    .line 76
    .line 77
    iput-object p1, p0, LR4/m;->q:Landroidx/lifecycle/u$b;

    .line 78
    .line 79
    new-instance p1, LR4/g;

    .line 80
    .line 81
    invoke-direct {p1, p0}, LR4/g;-><init>(LR4/m;)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, LR4/m;->r:LR4/g;

    .line 85
    .line 86
    new-instance p1, LO4/T;

    .line 87
    .line 88
    invoke-direct {p1}, LO4/T;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, LR4/m;->s:LO4/T;

    .line 92
    .line 93
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 94
    .line 95
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object p1, p0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 99
    .line 100
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 101
    .line 102
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object p1, p0, LR4/m;->w:Ljava/util/LinkedHashMap;

    .line 106
    .line 107
    new-instance p1, Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object p1, p0, LR4/m;->y:Ljava/util/ArrayList;

    .line 113
    .line 114
    sget-object p1, LPj/a;->DROP_OLDEST:LPj/a;

    .line 115
    .line 116
    const/4 p2, 0x1

    .line 117
    const/4 v0, 0x0

    .line 118
    const/4 v1, 0x2

    .line 119
    invoke-static {p2, v0, p1, v1}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, LR4/m;->z:LQj/o0;

    .line 124
    .line 125
    return-void
.end method

.method public static d(ILO4/G;LO4/G;Z)LO4/G;
    .locals 2

    .line 1
    iget-object v0, p1, LO4/G;->b:LR4/o;

    .line 2
    .line 3
    iget v0, v0, LR4/o;->e:I

    .line 4
    .line 5
    if-ne v0, p0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LO4/G;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p1, LO4/G;->c:LO4/H;

    .line 16
    .line 17
    iget-object v1, p2, LO4/G;->c:LO4/H;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :cond_0
    return-object p1

    .line 26
    :cond_1
    instance-of v0, p1, LO4/H;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, LO4/H;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-nez v0, :cond_3

    .line 36
    .line 37
    iget-object v0, p1, LO4/G;->c:LO4/H;

    .line 38
    .line 39
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    iget-object p1, v0, LO4/H;->g:LR4/q;

    .line 43
    .line 44
    invoke-virtual {p1, p0, v0, p2, p3}, LR4/q;->b(ILO4/G;LO4/G;Z)LO4/G;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static synthetic o(LR4/m;LO4/s;)V
    .locals 2

    .line 1
    new-instance v0, Lbi/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lbi/l;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, p1, v1, v0}, LR4/m;->n(LO4/s;ZLbi/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LO4/G;Landroid/os/Bundle;LO4/s;Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO4/G;",
            "Landroid/os/Bundle;",
            "LO4/s;",
            "Ljava/util/List<",
            "LO4/s;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p3, LO4/s;->b:LO4/G;

    .line 2
    .line 3
    instance-of v1, v0, LO4/j;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, LR4/m;->f:Lbi/l;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    :cond_0
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LO4/s;

    .line 21
    .line 22
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 23
    .line 24
    instance-of v1, v1, LO4/j;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, LO4/s;

    .line 33
    .line 34
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 35
    .line 36
    iget-object v1, v1, LO4/G;->b:LR4/o;

    .line 37
    .line 38
    iget v1, v1, LR4/o;->e:I

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {p0, v1, v2, v4}, LR4/m;->m(IZZ)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    :cond_1
    new-instance v1, Lbi/l;

    .line 48
    .line 49
    invoke-direct {v1}, Lbi/l;-><init>()V

    .line 50
    .line 51
    .line 52
    instance-of v4, p1, LO4/H;

    .line 53
    .line 54
    iget-object v5, p0, LR4/m;->a:LO4/w;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    if-eqz v4, :cond_7

    .line 58
    .line 59
    move-object v4, v0

    .line 60
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object v4, v4, LO4/G;->c:LO4/H;

    .line 64
    .line 65
    if-eqz v4, :cond_6

    .line 66
    .line 67
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-interface {p4, v7}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    :cond_3
    invoke-interface {v7}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_4

    .line 80
    .line 81
    invoke-interface {v7}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    move-object v9, v8

    .line 86
    check-cast v9, LO4/s;

    .line 87
    .line 88
    iget-object v9, v9, LO4/s;->b:LO4/G;

    .line 89
    .line 90
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-eqz v9, :cond_3

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    move-object v8, v6

    .line 98
    :goto_0
    check-cast v8, LO4/s;

    .line 99
    .line 100
    if-nez v8, :cond_5

    .line 101
    .line 102
    iget-object v7, v5, LO4/w;->c:LR4/e;

    .line 103
    .line 104
    invoke-virtual {p0}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    iget-object v9, p0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 109
    .line 110
    invoke-static {v7, v4, p2, v8, v9}, LO4/s$a;->a(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;)LO4/s;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    :cond_5
    invoke-virtual {v1, v8}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-nez v7, :cond_6

    .line 122
    .line 123
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    check-cast v7, LO4/s;

    .line 128
    .line 129
    iget-object v7, v7, LO4/s;->b:LO4/G;

    .line 130
    .line 131
    if-ne v7, v4, :cond_6

    .line 132
    .line 133
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    check-cast v7, LO4/s;

    .line 138
    .line 139
    invoke-static {p0, v7}, LR4/m;->o(LR4/m;LO4/s;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    if-eqz v4, :cond_7

    .line 143
    .line 144
    if-ne v4, p1, :cond_2

    .line 145
    .line 146
    :cond_7
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-eqz v4, :cond_8

    .line 151
    .line 152
    move-object v4, v0

    .line 153
    goto :goto_1

    .line 154
    :cond_8
    invoke-virtual {v1}, Lbi/l;->first()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    check-cast v4, LO4/s;

    .line 159
    .line 160
    iget-object v4, v4, LO4/s;->b:LO4/G;

    .line 161
    .line 162
    :cond_9
    :goto_1
    if-eqz v4, :cond_e

    .line 163
    .line 164
    iget-object v7, v4, LO4/G;->b:LR4/o;

    .line 165
    .line 166
    iget v7, v7, LR4/o;->e:I

    .line 167
    .line 168
    invoke-virtual {p0, v7, v4}, LR4/m;->c(ILO4/G;)LO4/G;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    if-eq v7, v4, :cond_e

    .line 173
    .line 174
    iget-object v4, v4, LO4/G;->c:LO4/H;

    .line 175
    .line 176
    if-eqz v4, :cond_9

    .line 177
    .line 178
    if-eqz p2, :cond_a

    .line 179
    .line 180
    invoke-virtual {p2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    if-ne v7, v2, :cond_a

    .line 185
    .line 186
    move-object v7, v6

    .line 187
    goto :goto_2

    .line 188
    :cond_a
    move-object v7, p2

    .line 189
    :goto_2
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    invoke-interface {p4, v8}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    :cond_b
    invoke-interface {v8}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 198
    .line 199
    .line 200
    move-result v9

    .line 201
    if-eqz v9, :cond_c

    .line 202
    .line 203
    invoke-interface {v8}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    move-object v10, v9

    .line 208
    check-cast v10, LO4/s;

    .line 209
    .line 210
    iget-object v10, v10, LO4/s;->b:LO4/G;

    .line 211
    .line 212
    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    if-eqz v10, :cond_b

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_c
    move-object v9, v6

    .line 220
    :goto_3
    check-cast v9, LO4/s;

    .line 221
    .line 222
    if-nez v9, :cond_d

    .line 223
    .line 224
    iget-object v8, v5, LO4/w;->c:LR4/e;

    .line 225
    .line 226
    invoke-virtual {v4, v7}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    invoke-virtual {p0}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    iget-object v10, p0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 235
    .line 236
    invoke-static {v8, v4, v7, v9, v10}, LO4/s$a;->a(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;)LO4/s;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    :cond_d
    invoke-virtual {v1, v9}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_e
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_f

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_f
    invoke-virtual {v1}, Lbi/l;->first()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    check-cast v0, LO4/s;

    .line 256
    .line 257
    iget-object v0, v0, LO4/s;->b:LO4/G;

    .line 258
    .line 259
    :goto_4
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    if-nez v2, :cond_10

    .line 264
    .line 265
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    check-cast v2, LO4/s;

    .line 270
    .line 271
    iget-object v2, v2, LO4/s;->b:LO4/G;

    .line 272
    .line 273
    instance-of v2, v2, LO4/H;

    .line 274
    .line 275
    if-eqz v2, :cond_10

    .line 276
    .line 277
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    check-cast v2, LO4/s;

    .line 282
    .line 283
    iget-object v2, v2, LO4/s;->b:LO4/G;

    .line 284
    .line 285
    const-string v4, "null cannot be cast to non-null type androidx.navigation.NavGraph"

    .line 286
    .line 287
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    check-cast v2, LO4/H;

    .line 291
    .line 292
    iget-object v2, v2, LO4/H;->g:LR4/q;

    .line 293
    .line 294
    iget-object v2, v2, LR4/q;->b:LF/c0;

    .line 295
    .line 296
    iget-object v4, v0, LO4/G;->b:LR4/o;

    .line 297
    .line 298
    iget v4, v4, LR4/o;->e:I

    .line 299
    .line 300
    invoke-virtual {v2, v4}, LF/c0;->e(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    if-nez v2, :cond_10

    .line 305
    .line 306
    invoke-virtual {v3}, Lbi/l;->last()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    check-cast v2, LO4/s;

    .line 311
    .line 312
    invoke-static {p0, v2}, LR4/m;->o(LR4/m;LO4/s;)V

    .line 313
    .line 314
    .line 315
    goto :goto_4

    .line 316
    :cond_10
    invoke-virtual {v3}, Lbi/l;->q()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    check-cast v0, LO4/s;

    .line 321
    .line 322
    if-nez v0, :cond_11

    .line 323
    .line 324
    invoke-virtual {v1}, Lbi/l;->q()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    check-cast v0, LO4/s;

    .line 329
    .line 330
    :cond_11
    if-eqz v0, :cond_12

    .line 331
    .line 332
    iget-object v0, v0, LO4/s;->b:LO4/G;

    .line 333
    .line 334
    goto :goto_5

    .line 335
    :cond_12
    move-object v0, v6

    .line 336
    :goto_5
    iget-object v2, p0, LR4/m;->c:LO4/H;

    .line 337
    .line 338
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    if-nez v0, :cond_16

    .line 343
    .line 344
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    invoke-interface {p4, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 349
    .line 350
    .line 351
    move-result-object p4

    .line 352
    :cond_13
    invoke-interface {p4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_14

    .line 357
    .line 358
    invoke-interface {p4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    move-object v2, v0

    .line 363
    check-cast v2, LO4/s;

    .line 364
    .line 365
    iget-object v2, v2, LO4/s;->b:LO4/G;

    .line 366
    .line 367
    iget-object v4, p0, LR4/m;->c:LO4/H;

    .line 368
    .line 369
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    if-eqz v2, :cond_13

    .line 377
    .line 378
    move-object v6, v0

    .line 379
    :cond_14
    check-cast v6, LO4/s;

    .line 380
    .line 381
    if-nez v6, :cond_15

    .line 382
    .line 383
    iget-object p4, v5, LO4/w;->c:LR4/e;

    .line 384
    .line 385
    iget-object v0, p0, LR4/m;->c:LO4/H;

    .line 386
    .line 387
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    iget-object v2, p0, LR4/m;->c:LO4/H;

    .line 391
    .line 392
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v2, p2}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 396
    .line 397
    .line 398
    move-result-object p2

    .line 399
    invoke-virtual {p0}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    iget-object v4, p0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 404
    .line 405
    invoke-static {p4, v0, p2, v2, v4}, LO4/s$a;->a(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;)LO4/s;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    :cond_15
    invoke-virtual {v1, v6}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    :cond_16
    invoke-virtual {v1}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 413
    .line 414
    .line 415
    move-result-object p2

    .line 416
    :goto_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 417
    .line 418
    .line 419
    move-result p4

    .line 420
    if-eqz p4, :cond_18

    .line 421
    .line 422
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object p4

    .line 426
    check-cast p4, LO4/s;

    .line 427
    .line 428
    iget-object v0, p4, LO4/s;->b:LO4/G;

    .line 429
    .line 430
    iget-object v0, v0, LO4/G;->a:Ljava/lang/String;

    .line 431
    .line 432
    iget-object v2, p0, LR4/m;->s:LO4/T;

    .line 433
    .line 434
    invoke-virtual {v2, v0}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    iget-object v2, p0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 439
    .line 440
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    if-eqz v0, :cond_17

    .line 445
    .line 446
    check-cast v0, LO4/w$a;

    .line 447
    .line 448
    invoke-virtual {v0, p4}, LO4/w$a;->j(LO4/s;)V

    .line 449
    .line 450
    .line 451
    goto :goto_6

    .line 452
    :cond_17
    new-instance p0, Ljava/lang/StringBuilder;

    .line 453
    .line 454
    const-string p2, "NavigatorBackStack for "

    .line 455
    .line 456
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    iget-object p1, p1, LO4/G;->a:Ljava/lang/String;

    .line 460
    .line 461
    const-string p2, " should already be created"

    .line 462
    .line 463
    invoke-static {p0, p1, p2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object p0

    .line 467
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 468
    .line 469
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object p0

    .line 473
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    throw p1

    .line 477
    :cond_18
    invoke-virtual {v3, v1}, Lbi/l;->addAll(Ljava/util/Collection;)Z

    .line 478
    .line 479
    .line 480
    invoke-virtual {v3, p3}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    invoke-static {p3, v1}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    :cond_19
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 492
    .line 493
    .line 494
    move-result p2

    .line 495
    if-eqz p2, :cond_1a

    .line 496
    .line 497
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object p2

    .line 501
    check-cast p2, LO4/s;

    .line 502
    .line 503
    iget-object p3, p2, LO4/s;->b:LO4/G;

    .line 504
    .line 505
    iget-object p3, p3, LO4/G;->c:LO4/H;

    .line 506
    .line 507
    if-eqz p3, :cond_19

    .line 508
    .line 509
    iget-object p3, p3, LO4/G;->b:LR4/o;

    .line 510
    .line 511
    iget p3, p3, LR4/o;->e:I

    .line 512
    .line 513
    invoke-virtual {p0, p3}, LR4/m;->e(I)LO4/s;

    .line 514
    .line 515
    .line 516
    move-result-object p3

    .line 517
    invoke-virtual {p0, p2, p3}, LR4/m;->j(LO4/s;LO4/s;)V

    .line 518
    .line 519
    .line 520
    goto :goto_7

    .line 521
    :cond_1a
    return-void
.end method

.method public final b()Z
    .locals 10

    .line 1
    :goto_0
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbi/l;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lbi/l;->last()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LO4/s;

    .line 14
    .line 15
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 16
    .line 17
    instance-of v1, v1, LO4/H;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lbi/l;->last()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LO4/s;

    .line 26
    .line 27
    invoke-static {p0, v0}, LR4/m;->o(LR4/m;LO4/s;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v0}, Lbi/l;->u()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, LO4/s;

    .line 36
    .line 37
    iget-object v2, p0, LR4/m;->y:Ljava/util/ArrayList;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    iget v3, p0, LR4/m;->x:I

    .line 45
    .line 46
    const/4 v4, 0x1

    .line 47
    add-int/2addr v3, v4

    .line 48
    iput v3, p0, LR4/m;->x:I

    .line 49
    .line 50
    invoke-virtual {p0}, LR4/m;->t()V

    .line 51
    .line 52
    .line 53
    iget v3, p0, LR4/m;->x:I

    .line 54
    .line 55
    add-int/lit8 v3, v3, -0x1

    .line 56
    .line 57
    iput v3, p0, LR4/m;->x:I

    .line 58
    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    invoke-static {v2}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_3

    .line 77
    .line 78
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, LO4/s;

    .line 83
    .line 84
    iget-object v5, p0, LR4/m;->p:Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-static {v5}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_2

    .line 99
    .line 100
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    check-cast v6, LO4/w$b;

    .line 105
    .line 106
    iget-object v7, v3, LO4/s;->b:LO4/G;

    .line 107
    .line 108
    iget-object v8, v3, LO4/s;->h:LR4/c;

    .line 109
    .line 110
    invoke-virtual {v8}, LR4/c;->a()Landroid/os/Bundle;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    iget-object v9, p0, LR4/m;->a:LO4/w;

    .line 115
    .line 116
    invoke-interface {v6, v9, v7, v8}, LO4/w$b;->a(LO4/w;LO4/G;Landroid/os/Bundle;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_2
    iget-object v5, p0, LR4/m;->z:LQj/o0;

    .line 121
    .line 122
    invoke-virtual {v5, v3}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iget-object v2, p0, LR4/m;->g:LQj/y0;

    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    const/4 v3, 0x0

    .line 136
    invoke-virtual {v2, v3, v0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, LR4/m;->p()Ljava/util/ArrayList;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object p0, p0, LR4/m;->i:LQj/y0;

    .line 144
    .line 145
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v3, v0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    :cond_4
    if-eqz v1, :cond_5

    .line 152
    .line 153
    return v4

    .line 154
    :cond_5
    const/4 p0, 0x0

    .line 155
    return p0
.end method

.method public final c(ILO4/G;)LO4/G;
    .locals 2

    .line 1
    iget-object v0, p0, LR4/m;->c:LO4/H;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget-object v1, v0, LO4/G;->b:LR4/o;

    .line 8
    .line 9
    iget v1, v1, LR4/o;->e:I

    .line 10
    .line 11
    if-ne v1, p1, :cond_2

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p2, LO4/G;->c:LO4/H;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-object p0, p0, LR4/m;->c:LO4/H;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    return-object v0

    .line 29
    :cond_2
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 30
    .line 31
    invoke-virtual {v0}, Lbi/l;->u()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LO4/s;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v0, v0, LO4/s;->b:LO4/G;

    .line 40
    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    :cond_3
    iget-object v0, p0, LR4/m;->c:LO4/H;

    .line 44
    .line 45
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_4
    const/4 p0, 0x0

    .line 49
    invoke-static {p1, v0, p2, p0}, LR4/m;->d(ILO4/G;LO4/G;Z)LO4/G;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method

.method public final e(I)LO4/s;
    .locals 3

    .line 1
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-object v2, v1

    .line 22
    check-cast v2, LO4/s;

    .line 23
    .line 24
    iget-object v2, v2, LO4/s;->b:LO4/G;

    .line 25
    .line 26
    iget-object v2, v2, LO4/G;->b:LR4/o;

    .line 27
    .line 28
    iget v2, v2, LR4/o;->e:I

    .line 29
    .line 30
    if-ne v2, p1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    check-cast v1, LO4/s;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    return-object v1

    .line 39
    :cond_2
    const-string v0, "No destination with ID "

    .line 40
    .line 41
    const-string v1, " is on the NavController\'s back stack. The current destination is "

    .line 42
    .line 43
    invoke-static {p1, v0, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0}, LR4/m;->f()LO4/G;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method public final f()LO4/G;
    .locals 0

    .line 1
    iget-object p0, p0, LR4/m;->f:Lbi/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbi/l;->u()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO4/s;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LO4/s;->b:LO4/G;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final g()LO4/H;
    .locals 1

    .line 1
    iget-object p0, p0, LR4/m;->c:LO4/H;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "null cannot be cast to non-null type androidx.navigation.NavGraph"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v0, "You must call setGraph() before calling getGraph()"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method

.method public final h()Landroidx/lifecycle/u$b;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/m;->n:Landroidx/lifecycle/C;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object p0, p0, LR4/m;->q:Landroidx/lifecycle/u$b;

    .line 9
    .line 10
    return-object p0
.end method

.method public final i()LO4/H;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbi/l;->u()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LO4/s;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, LO4/s;->b:LO4/G;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LR4/m;->c:LO4/H;

    .line 16
    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    instance-of p0, v0, LO4/H;

    .line 21
    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    move-object p0, v0

    .line 25
    check-cast p0, LO4/H;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    :goto_0
    if-nez p0, :cond_3

    .line 30
    .line 31
    iget-object p0, v0, LO4/G;->c:LO4/H;

    .line 32
    .line 33
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_3
    return-object p0
.end method

.method public final j(LO4/s;LO4/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR4/m;->j:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LR4/m;->k:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance p1, LR4/a;

    .line 15
    .line 16
    invoke-direct {p1}, LR4/a;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    check-cast p0, LR4/a;

    .line 30
    .line 31
    iget-object p0, p0, LR4/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final k(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)V
    .locals 25

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v6, p3

    .line 6
    .line 7
    move-object/from16 v7, p4

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const-string v1, "node"

    .line 11
    .line 12
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v8, v2, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    invoke-virtual {v8}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Iterable;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, LO4/w$a;

    .line 38
    .line 39
    iput-boolean v0, v4, LO4/U;->d:Z

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 43
    .line 44
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v4, -0x1

    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    iget v5, v6, LO4/L;->c:I

    .line 51
    .line 52
    if-eq v5, v4, :cond_1

    .line 53
    .line 54
    iget-boolean v10, v6, LO4/L;->d:Z

    .line 55
    .line 56
    iget-boolean v11, v6, LO4/L;->e:Z

    .line 57
    .line 58
    invoke-virtual {v2, v5, v10, v11}, LR4/m;->m(IZZ)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    move v10, v5

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v10, 0x0

    .line 65
    :goto_1
    invoke-virtual/range {p1 .. p2}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    iget-object v11, v3, LO4/G;->b:LR4/o;

    .line 70
    .line 71
    if-eqz v6, :cond_2

    .line 72
    .line 73
    iget-boolean v12, v6, LO4/L;->b:Z

    .line 74
    .line 75
    if-ne v12, v0, :cond_2

    .line 76
    .line 77
    iget-object v12, v2, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 78
    .line 79
    iget v13, v11, LR4/o;->e:I

    .line 80
    .line 81
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    invoke-interface {v12, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_2

    .line 90
    .line 91
    iget v0, v11, LR4/o;->e:I

    .line 92
    .line 93
    invoke-virtual {v2, v0, v5, v6, v7}, LR4/m;->q(ILandroid/os/Bundle;LO4/L;LO4/S$a;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    iput-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 98
    .line 99
    move-object/from16 v18, v8

    .line 100
    .line 101
    const/16 v16, 0x0

    .line 102
    .line 103
    goto/16 :goto_9

    .line 104
    .line 105
    :cond_2
    iget-object v12, v2, LR4/m;->s:LO4/T;

    .line 106
    .line 107
    if-eqz v6, :cond_e

    .line 108
    .line 109
    iget-boolean v13, v6, LO4/L;->a:Z

    .line 110
    .line 111
    if-ne v13, v0, :cond_e

    .line 112
    .line 113
    iget-object v13, v2, LR4/m;->f:Lbi/l;

    .line 114
    .line 115
    invoke-virtual {v13}, Lbi/l;->u()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v14

    .line 119
    check-cast v14, LO4/s;

    .line 120
    .line 121
    invoke-virtual {v13}, Lbi/l;->d()I

    .line 122
    .line 123
    .line 124
    move-result v15

    .line 125
    invoke-virtual {v13, v15}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    .line 126
    .line 127
    .line 128
    move-result-object v15

    .line 129
    :cond_3
    invoke-interface {v15}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 130
    .line 131
    .line 132
    move-result v16

    .line 133
    if-eqz v16, :cond_4

    .line 134
    .line 135
    invoke-interface {v15}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v16

    .line 139
    move-object/from16 v9, v16

    .line 140
    .line 141
    check-cast v9, LO4/s;

    .line 142
    .line 143
    iget-object v9, v9, LO4/s;->b:LO4/G;

    .line 144
    .line 145
    if-ne v9, v3, :cond_3

    .line 146
    .line 147
    invoke-interface {v15}, Ljava/util/ListIterator;->nextIndex()I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    goto :goto_2

    .line 152
    :cond_4
    move v9, v4

    .line 153
    :goto_2
    if-ne v9, v4, :cond_5

    .line 154
    .line 155
    goto/16 :goto_7

    .line 156
    .line 157
    :cond_5
    instance-of v4, v3, LO4/H;

    .line 158
    .line 159
    if-eqz v4, :cond_8

    .line 160
    .line 161
    sget v4, LO4/H;->h:I

    .line 162
    .line 163
    move-object v4, v3

    .line 164
    check-cast v4, LO4/H;

    .line 165
    .line 166
    new-instance v11, LI/a1;

    .line 167
    .line 168
    invoke-direct {v11, v0}, LI/a1;-><init>(I)V

    .line 169
    .line 170
    .line 171
    invoke-static {v11, v4}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    new-instance v11, LI/e1;

    .line 176
    .line 177
    invoke-direct {v11, v0}, LI/e1;-><init>(I)V

    .line 178
    .line 179
    .line 180
    invoke-static {v4, v11}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-static {v4}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    iget v11, v13, Lbi/l;->c:I

    .line 189
    .line 190
    sub-int/2addr v11, v9

    .line 191
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 192
    .line 193
    .line 194
    move-result v14

    .line 195
    if-eq v11, v14, :cond_6

    .line 196
    .line 197
    goto/16 :goto_7

    .line 198
    .line 199
    :cond_6
    iget v11, v13, Lbi/l;->c:I

    .line 200
    .line 201
    invoke-virtual {v13, v9, v11}, Ljava/util/AbstractList;->subList(II)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v11

    .line 205
    check-cast v11, Ljava/lang/Iterable;

    .line 206
    .line 207
    new-instance v14, Ljava/util/ArrayList;

    .line 208
    .line 209
    const/16 v15, 0xa

    .line 210
    .line 211
    invoke-static {v11, v15}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 212
    .line 213
    .line 214
    move-result v15

    .line 215
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v11

    .line 222
    :goto_3
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v15

    .line 226
    if-eqz v15, :cond_7

    .line 227
    .line 228
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v15

    .line 232
    check-cast v15, LO4/s;

    .line 233
    .line 234
    iget-object v15, v15, LO4/s;->b:LO4/G;

    .line 235
    .line 236
    iget-object v15, v15, LO4/G;->b:LR4/o;

    .line 237
    .line 238
    iget v15, v15, LR4/o;->e:I

    .line 239
    .line 240
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v15

    .line 244
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_7
    invoke-virtual {v14, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    if-nez v4, :cond_9

    .line 253
    .line 254
    goto/16 :goto_7

    .line 255
    .line 256
    :cond_8
    if-eqz v14, :cond_e

    .line 257
    .line 258
    iget-object v4, v14, LO4/s;->b:LO4/G;

    .line 259
    .line 260
    if-eqz v4, :cond_e

    .line 261
    .line 262
    iget v11, v11, LR4/o;->e:I

    .line 263
    .line 264
    iget-object v4, v4, LO4/G;->b:LR4/o;

    .line 265
    .line 266
    iget v4, v4, LR4/o;->e:I

    .line 267
    .line 268
    if-ne v11, v4, :cond_e

    .line 269
    .line 270
    :cond_9
    new-instance v4, Lbi/l;

    .line 271
    .line 272
    invoke-direct {v4}, Lbi/l;-><init>()V

    .line 273
    .line 274
    .line 275
    :goto_4
    invoke-static {v13}, Lbi/o;->s(Ljava/util/List;)I

    .line 276
    .line 277
    .line 278
    move-result v11

    .line 279
    if-lt v11, v9, :cond_a

    .line 280
    .line 281
    invoke-static {v13}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v11

    .line 285
    check-cast v11, LO4/s;

    .line 286
    .line 287
    invoke-virtual {v2, v11}, LR4/m;->s(LO4/s;)V

    .line 288
    .line 289
    .line 290
    new-instance v17, LO4/s;

    .line 291
    .line 292
    iget-object v14, v11, LO4/s;->b:LO4/G;

    .line 293
    .line 294
    move-object/from16 v15, p2

    .line 295
    .line 296
    invoke-virtual {v14, v15}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 297
    .line 298
    .line 299
    move-result-object v20

    .line 300
    iget-object v14, v11, LO4/s;->b:LO4/G;

    .line 301
    .line 302
    iget-object v0, v11, LO4/s;->d:Landroidx/lifecycle/u$b;

    .line 303
    .line 304
    move-object/from16 v21, v0

    .line 305
    .line 306
    iget-object v0, v11, LO4/s;->f:Ljava/lang/String;

    .line 307
    .line 308
    move-object/from16 v23, v0

    .line 309
    .line 310
    iget-object v0, v11, LO4/s;->g:Landroid/os/Bundle;

    .line 311
    .line 312
    move-object/from16 v24, v0

    .line 313
    .line 314
    iget-object v0, v11, LO4/s;->a:LR4/e;

    .line 315
    .line 316
    move-object/from16 v18, v0

    .line 317
    .line 318
    iget-object v0, v11, LO4/s;->e:LO4/P;

    .line 319
    .line 320
    move-object/from16 v22, v0

    .line 321
    .line 322
    move-object/from16 v19, v14

    .line 323
    .line 324
    invoke-direct/range {v17 .. v24}, LO4/s;-><init>(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v0, v17

    .line 328
    .line 329
    iget-object v14, v11, LO4/s;->d:Landroidx/lifecycle/u$b;

    .line 330
    .line 331
    move-object/from16 v17, v1

    .line 332
    .line 333
    iget-object v1, v0, LO4/s;->h:LR4/c;

    .line 334
    .line 335
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    .line 337
    .line 338
    move-object/from16 v18, v8

    .line 339
    .line 340
    const-string v8, "<set-?>"

    .line 341
    .line 342
    invoke-static {v14, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    iput-object v14, v1, LR4/c;->d:Landroidx/lifecycle/u$b;

    .line 346
    .line 347
    iget-object v8, v11, LO4/s;->h:LR4/c;

    .line 348
    .line 349
    iget-object v8, v8, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 350
    .line 351
    const-string v11, "maxState"

    .line 352
    .line 353
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    iput-object v8, v1, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 357
    .line 358
    invoke-virtual {v1}, LR4/c;->b()V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v4, v0}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    move-object/from16 v1, v17

    .line 365
    .line 366
    move-object/from16 v8, v18

    .line 367
    .line 368
    const/4 v0, 0x1

    .line 369
    goto :goto_4

    .line 370
    :cond_a
    move-object/from16 v17, v1

    .line 371
    .line 372
    move-object/from16 v18, v8

    .line 373
    .line 374
    invoke-virtual {v4}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    if-eqz v1, :cond_c

    .line 383
    .line 384
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    check-cast v1, LO4/s;

    .line 389
    .line 390
    iget-object v8, v1, LO4/s;->b:LO4/G;

    .line 391
    .line 392
    iget-object v8, v8, LO4/G;->c:LO4/H;

    .line 393
    .line 394
    if-eqz v8, :cond_b

    .line 395
    .line 396
    iget-object v8, v8, LO4/G;->b:LR4/o;

    .line 397
    .line 398
    iget v8, v8, LR4/o;->e:I

    .line 399
    .line 400
    invoke-virtual {v2, v8}, LR4/m;->e(I)LO4/s;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    invoke-virtual {v2, v1, v8}, LR4/m;->j(LO4/s;LO4/s;)V

    .line 405
    .line 406
    .line 407
    :cond_b
    invoke-virtual {v13, v1}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    goto :goto_5

    .line 411
    :cond_c
    invoke-virtual {v4}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    if-eqz v1, :cond_d

    .line 420
    .line 421
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    check-cast v1, LO4/s;

    .line 426
    .line 427
    iget-object v4, v1, LO4/s;->b:LO4/G;

    .line 428
    .line 429
    iget-object v4, v4, LO4/G;->a:Ljava/lang/String;

    .line 430
    .line 431
    invoke-virtual {v12, v4}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    invoke-virtual {v4, v1}, LO4/S;->f(LO4/s;)V

    .line 436
    .line 437
    .line 438
    goto :goto_6

    .line 439
    :cond_d
    const/16 v16, 0x1

    .line 440
    .line 441
    goto :goto_8

    .line 442
    :cond_e
    :goto_7
    move-object/from16 v17, v1

    .line 443
    .line 444
    move-object/from16 v18, v8

    .line 445
    .line 446
    const/16 v16, 0x0

    .line 447
    .line 448
    :goto_8
    if-nez v16, :cond_f

    .line 449
    .line 450
    iget-object v0, v2, LR4/m;->a:LO4/w;

    .line 451
    .line 452
    iget-object v0, v0, LO4/w;->c:LR4/e;

    .line 453
    .line 454
    invoke-virtual {v2}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    iget-object v4, v2, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 459
    .line 460
    invoke-static {v0, v3, v5, v1, v4}, LO4/s$a;->a(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;)LO4/s;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    iget-object v1, v3, LO4/G;->a:Ljava/lang/String;

    .line 465
    .line 466
    invoke-virtual {v12, v1}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 467
    .line 468
    .line 469
    move-result-object v8

    .line 470
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 471
    .line 472
    .line 473
    move-result-object v9

    .line 474
    new-instance v0, LR4/f;

    .line 475
    .line 476
    move-object v4, v5

    .line 477
    const/4 v5, 0x0

    .line 478
    move-object/from16 v1, v17

    .line 479
    .line 480
    invoke-direct/range {v0 .. v5}, LR4/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 481
    .line 482
    .line 483
    iput-object v0, v2, LR4/m;->u:Loi/l;

    .line 484
    .line 485
    invoke-virtual {v8, v9, v6, v7}, LO4/S;->d(Ljava/util/List;LO4/L;LO4/S$a;)V

    .line 486
    .line 487
    .line 488
    const/4 v0, 0x0

    .line 489
    iput-object v0, v2, LR4/m;->u:Loi/l;

    .line 490
    .line 491
    goto :goto_9

    .line 492
    :cond_f
    move-object/from16 v1, v17

    .line 493
    .line 494
    :goto_9
    iget-object v0, v2, LR4/m;->b:LF7/j;

    .line 495
    .line 496
    invoke-virtual {v0}, LF7/j;->invoke()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    invoke-virtual/range {v18 .. v18}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    check-cast v0, Ljava/lang/Iterable;

    .line 504
    .line 505
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 510
    .line 511
    .line 512
    move-result v3

    .line 513
    if-eqz v3, :cond_10

    .line 514
    .line 515
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v3

    .line 519
    check-cast v3, LO4/w$a;

    .line 520
    .line 521
    const/4 v4, 0x0

    .line 522
    iput-boolean v4, v3, LO4/U;->d:Z

    .line 523
    .line 524
    goto :goto_a

    .line 525
    :cond_10
    if-nez v10, :cond_12

    .line 526
    .line 527
    iget-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 528
    .line 529
    if-nez v0, :cond_12

    .line 530
    .line 531
    if-eqz v16, :cond_11

    .line 532
    .line 533
    goto :goto_b

    .line 534
    :cond_11
    invoke-virtual {v2}, LR4/m;->t()V

    .line 535
    .line 536
    .line 537
    return-void

    .line 538
    :cond_12
    :goto_b
    invoke-virtual {v2}, LR4/m;->b()Z

    .line 539
    .line 540
    .line 541
    return-void
.end method

.method public final l(IZ)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LR4/m;->m(IZZ)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LR4/m;->b()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    return v0
.end method

.method public final m(IZZ)Z
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LR4/m;->f:Lbi/l;

    .line 3
    .line 4
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    return v3

    .line 12
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v1}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_4

    .line 30
    .line 31
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    check-cast v5, LO4/s;

    .line 36
    .line 37
    iget-object v5, v5, LO4/s;->b:LO4/G;

    .line 38
    .line 39
    iget-object v6, v5, LO4/G;->a:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v7, p0, LR4/m;->s:LO4/T;

    .line 42
    .line 43
    invoke-virtual {v7, v6}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    iget-object v7, v5, LO4/G;->b:LR4/o;

    .line 48
    .line 49
    if-nez p2, :cond_2

    .line 50
    .line 51
    iget v8, v7, LR4/o;->e:I

    .line 52
    .line 53
    if-eq v8, p1, :cond_3

    .line 54
    .line 55
    :cond_2
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    iget v6, v7, LR4/o;->e:I

    .line 59
    .line 60
    if-ne v6, p1, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    move-object v5, v0

    .line 64
    :goto_0
    if-nez v5, :cond_5

    .line 65
    .line 66
    sget p2, LO4/G;->f:I

    .line 67
    .line 68
    iget-object p0, p0, LR4/m;->a:LO4/w;

    .line 69
    .line 70
    iget-object p0, p0, LO4/w;->c:LR4/e;

    .line 71
    .line 72
    invoke-static {p0, p1}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance p1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string p2, "Ignoring popBackStack to destination "

    .line 79
    .line 80
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p0, " as it was not found on the current back stack"

    .line 87
    .line 88
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const-string p1, "message"

    .line 96
    .line 97
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return v3

    .line 101
    :cond_5
    new-instance v8, Lkotlin/jvm/internal/B;

    .line 102
    .line 103
    invoke-direct {v8}, Lkotlin/jvm/internal/B;-><init>()V

    .line 104
    .line 105
    .line 106
    new-instance v11, Lbi/l;

    .line 107
    .line 108
    invoke-direct {v11}, Lbi/l;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_7

    .line 120
    .line 121
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    check-cast v2, LO4/S;

    .line 126
    .line 127
    new-instance v7, Lkotlin/jvm/internal/B;

    .line 128
    .line 129
    invoke-direct {v7}, Lkotlin/jvm/internal/B;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Lbi/l;->last()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    check-cast v4, LO4/s;

    .line 137
    .line 138
    new-instance v6, LR4/h;

    .line 139
    .line 140
    move-object v9, p0

    .line 141
    move v10, p3

    .line 142
    invoke-direct/range {v6 .. v11}, LR4/h;-><init>(Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/B;LR4/m;ZLbi/l;)V

    .line 143
    .line 144
    .line 145
    const-string p0, "navigator"

    .line 146
    .line 147
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    const-string p0, "popUpTo"

    .line 151
    .line 152
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iput-object v6, v9, LR4/m;->v:LR4/h;

    .line 156
    .line 157
    invoke-virtual {v2, v4, v10}, LO4/S;->i(LO4/s;Z)V

    .line 158
    .line 159
    .line 160
    iput-object v0, v9, LR4/m;->v:LR4/h;

    .line 161
    .line 162
    iget-boolean p0, v7, Lkotlin/jvm/internal/B;->a:Z

    .line 163
    .line 164
    if-nez p0, :cond_6

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_6
    move-object p0, v9

    .line 168
    move p3, v10

    .line 169
    goto :goto_1

    .line 170
    :cond_7
    move-object v9, p0

    .line 171
    move v10, p3

    .line 172
    :goto_2
    if-eqz v10, :cond_b

    .line 173
    .line 174
    iget-object p0, v9, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 175
    .line 176
    if-nez p2, :cond_9

    .line 177
    .line 178
    new-instance p1, LI/a1;

    .line 179
    .line 180
    const/4 p2, 0x2

    .line 181
    invoke-direct {p1, p2}, LI/a1;-><init>(I)V

    .line 182
    .line 183
    .line 184
    invoke-static {p1, v5}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    new-instance p2, LR4/i;

    .line 189
    .line 190
    invoke-direct {p2, v9, v3}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 191
    .line 192
    .line 193
    new-instance p3, LFj/w;

    .line 194
    .line 195
    invoke-direct {p3, p1, p2}, LFj/w;-><init>(LFj/i;Loi/l;)V

    .line 196
    .line 197
    .line 198
    new-instance p1, LFj/w$a;

    .line 199
    .line 200
    invoke-direct {p1, p3}, LFj/w$a;-><init>(LFj/w;)V

    .line 201
    .line 202
    .line 203
    :goto_3
    invoke-virtual {p1}, LFj/w$a;->hasNext()Z

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    if-eqz p2, :cond_9

    .line 208
    .line 209
    invoke-virtual {p1}, LFj/w$a;->next()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    check-cast p2, LO4/G;

    .line 214
    .line 215
    iget-object p2, p2, LO4/G;->b:LR4/o;

    .line 216
    .line 217
    iget p2, p2, LR4/o;->e:I

    .line 218
    .line 219
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-virtual {v11}, Lbi/l;->q()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p3

    .line 227
    check-cast p3, LO4/t;

    .line 228
    .line 229
    if-eqz p3, :cond_8

    .line 230
    .line 231
    iget-object p3, p3, LO4/t;->a:LR4/d;

    .line 232
    .line 233
    iget-object p3, p3, LR4/d;->a:Ljava/lang/String;

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_8
    move-object p3, v0

    .line 237
    :goto_4
    invoke-interface {p0, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_9
    invoke-virtual {v11}, Lbi/l;->isEmpty()Z

    .line 242
    .line 243
    .line 244
    move-result p1

    .line 245
    if-nez p1, :cond_b

    .line 246
    .line 247
    invoke-virtual {v11}, Lbi/l;->first()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p1, LO4/t;

    .line 252
    .line 253
    iget-object p2, p1, LO4/t;->a:LR4/d;

    .line 254
    .line 255
    iget p2, p2, LR4/d;->b:I

    .line 256
    .line 257
    invoke-virtual {v9, p2, v0}, LR4/m;->c(ILO4/G;)LO4/G;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    new-instance p3, LI/c1;

    .line 262
    .line 263
    const/4 v0, 0x1

    .line 264
    invoke-direct {p3, v0}, LI/c1;-><init>(I)V

    .line 265
    .line 266
    .line 267
    invoke-static {p3, p2}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    new-instance p3, LR4/j;

    .line 272
    .line 273
    invoke-direct {p3, v9, v3}, LR4/j;-><init>(Ljava/lang/Object;I)V

    .line 274
    .line 275
    .line 276
    new-instance v0, LFj/w;

    .line 277
    .line 278
    invoke-direct {v0, p2, p3}, LFj/w;-><init>(LFj/i;Loi/l;)V

    .line 279
    .line 280
    .line 281
    new-instance p2, LFj/w$a;

    .line 282
    .line 283
    invoke-direct {p2, v0}, LFj/w$a;-><init>(LFj/w;)V

    .line 284
    .line 285
    .line 286
    :goto_5
    invoke-virtual {p2}, LFj/w$a;->hasNext()Z

    .line 287
    .line 288
    .line 289
    move-result p3

    .line 290
    iget-object v0, p1, LO4/t;->a:LR4/d;

    .line 291
    .line 292
    if-eqz p3, :cond_a

    .line 293
    .line 294
    invoke-virtual {p2}, LFj/w$a;->next()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p3

    .line 298
    check-cast p3, LO4/G;

    .line 299
    .line 300
    iget-object p3, p3, LO4/G;->b:LR4/o;

    .line 301
    .line 302
    iget p3, p3, LR4/o;->e:I

    .line 303
    .line 304
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 305
    .line 306
    .line 307
    move-result-object p3

    .line 308
    iget-object v0, v0, LR4/d;->a:Ljava/lang/String;

    .line 309
    .line 310
    invoke-interface {p0, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    goto :goto_5

    .line 314
    :cond_a
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 315
    .line 316
    .line 317
    move-result-object p0

    .line 318
    iget-object p1, v0, LR4/d;->a:Ljava/lang/String;

    .line 319
    .line 320
    invoke-interface {p0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result p0

    .line 324
    if-eqz p0, :cond_b

    .line 325
    .line 326
    iget-object p0, v9, LR4/m;->m:Ljava/util/LinkedHashMap;

    .line 327
    .line 328
    iget-object p1, v0, LR4/d;->a:Ljava/lang/String;

    .line 329
    .line 330
    invoke-interface {p0, p1, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    :cond_b
    iget-object p0, v9, LR4/m;->b:LF7/j;

    .line 334
    .line 335
    invoke-virtual {p0}, LF7/j;->invoke()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    iget-boolean p0, v8, Lkotlin/jvm/internal/B;->a:Z

    .line 339
    .line 340
    return p0
.end method

.method public final n(LO4/s;ZLbi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO4/s;",
            "Z",
            "Lbi/l<",
            "LO4/t;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "popUpTo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 7
    .line 8
    invoke-virtual {v0}, Lbi/l;->last()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LO4/s;

    .line 13
    .line 14
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_6

    .line 19
    .line 20
    invoke-static {v0}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    iget-object p1, v1, LO4/s;->b:LO4/G;

    .line 24
    .line 25
    iget-object p1, p1, LO4/G;->a:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v0, p0, LR4/m;->s:LO4/T;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, LO4/w$a;

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p1, LO4/U;->f:LQj/l0;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    iget-object p1, p1, LQj/l0;->a:LQj/j0;

    .line 49
    .line 50
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Ljava/util/Set;

    .line 55
    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-ne p1, v0, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object p1, p0, LR4/m;->k:Ljava/util/LinkedHashMap;

    .line 66
    .line 67
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const/4 v0, 0x0

    .line 75
    :goto_0
    iget-object p1, v1, LO4/s;->h:LR4/c;

    .line 76
    .line 77
    iget-object p1, p1, LR4/c;->j:Landroidx/lifecycle/D;

    .line 78
    .line 79
    iget-object p1, p1, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 80
    .line 81
    sget-object v2, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 82
    .line 83
    invoke-virtual {p1, v2}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    if-eqz p2, :cond_2

    .line 90
    .line 91
    invoke-virtual {v1, v2}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 92
    .line 93
    .line 94
    new-instance p1, LO4/t;

    .line 95
    .line 96
    invoke-direct {p1, v1}, LO4/t;-><init>(LO4/s;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p3, p1}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    if-nez v0, :cond_3

    .line 103
    .line 104
    sget-object p1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v1}, LR4/m;->s(LO4/s;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-virtual {v1, v2}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    :goto_1
    if-nez p2, :cond_5

    .line 117
    .line 118
    if-nez v0, :cond_5

    .line 119
    .line 120
    iget-object p0, p0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 121
    .line 122
    if-eqz p0, :cond_5

    .line 123
    .line 124
    iget-object p1, v1, LO4/s;->f:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Landroidx/navigation/NavControllerViewModel;->clear(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_5
    return-void

    .line 130
    :cond_6
    new-instance p0, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const-string p2, "Attempted to pop "

    .line 133
    .line 134
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p1, LO4/s;->b:LO4/G;

    .line 138
    .line 139
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string p1, ", which is not the top of the back stack ("

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-object p1, v1, LO4/s;->b:LO4/G;

    .line 148
    .line 149
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const/16 p1, 0x29

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 162
    .line 163
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method

.method public final p()Ljava/util/ArrayList;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, LO4/w$a;

    .line 29
    .line 30
    iget-object v2, v2, LO4/U;->f:LQj/l0;

    .line 31
    .line 32
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 33
    .line 34
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/Iterable;

    .line 39
    .line 40
    new-instance v3, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :cond_0
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    move-object v5, v4

    .line 60
    check-cast v5, LO4/s;

    .line 61
    .line 62
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-nez v6, :cond_0

    .line 67
    .line 68
    iget-object v5, v5, LO4/s;->h:LR4/c;

    .line 69
    .line 70
    iget-object v5, v5, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 71
    .line 72
    sget-object v6, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 73
    .line 74
    invoke-virtual {v5, v6}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_0

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    invoke-static {v3, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, LR4/m;->f:Lbi/l;

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    :cond_3
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    move-object v3, v2

    .line 110
    check-cast v3, LO4/s;

    .line 111
    .line 112
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-nez v4, :cond_3

    .line 117
    .line 118
    iget-object v3, v3, LO4/s;->h:LR4/c;

    .line 119
    .line 120
    iget-object v3, v3, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 121
    .line 122
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 123
    .line 124
    invoke-virtual {v3, v4}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eqz v3, :cond_3

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_4
    invoke-static {v1, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 135
    .line 136
    .line 137
    new-instance p0, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    :cond_5
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_6

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    move-object v2, v1

    .line 157
    check-cast v2, LO4/s;

    .line 158
    .line 159
    iget-object v2, v2, LO4/s;->b:LO4/G;

    .line 160
    .line 161
    instance-of v2, v2, LO4/H;

    .line 162
    .line 163
    if-nez v2, :cond_5

    .line 164
    .line 165
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    return-object p0
.end method

.method public final q(ILandroid/os/Bundle;LO4/L;LO4/S$a;)Z
    .locals 16

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, v4, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Iterable;

    .line 32
    .line 33
    new-instance v3, LR4/k;

    .line 34
    .line 35
    invoke-direct {v3, v2, v0}, LR4/k;-><init>(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1, v3}, Lbi/s;->J(Ljava/lang/Iterable;Loi/l;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v4, LR4/m;->m:Ljava/util/LinkedHashMap;

    .line 42
    .line 43
    invoke-static {v0}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lbi/l;

    .line 52
    .line 53
    new-instance v2, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object v1, v4, LR4/m;->f:Lbi/l;

    .line 59
    .line 60
    invoke-virtual {v1}, Lbi/l;->u()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, LO4/s;

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 69
    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    :cond_1
    invoke-virtual {v4}, LR4/m;->g()LO4/H;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :cond_2
    const/4 v6, 0x0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_5

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, LO4/t;

    .line 94
    .line 95
    iget-object v5, v3, LO4/t;->a:LR4/d;

    .line 96
    .line 97
    iget v5, v5, LR4/d;->b:I

    .line 98
    .line 99
    const/4 v7, 0x1

    .line 100
    invoke-static {v5, v1, v6, v7}, LR4/m;->d(ILO4/G;LO4/G;Z)LO4/G;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    iget-object v3, v3, LO4/t;->a:LR4/d;

    .line 105
    .line 106
    iget-object v5, v4, LR4/m;->a:LO4/w;

    .line 107
    .line 108
    if-eqz v10, :cond_4

    .line 109
    .line 110
    iget-object v9, v5, LO4/w;->c:LR4/e;

    .line 111
    .line 112
    invoke-virtual {v4}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 113
    .line 114
    .line 115
    move-result-object v12

    .line 116
    iget-object v13, v4, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 117
    .line 118
    const-string v1, "context"

    .line 119
    .line 120
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v1, "hostLifecycleState"

    .line 124
    .line 125
    invoke-static {v12, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object v1, v3, LR4/d;->c:Landroid/os/Bundle;

    .line 129
    .line 130
    if-eqz v1, :cond_3

    .line 131
    .line 132
    iget-object v5, v9, LR4/e;->a:Landroid/content/Context;

    .line 133
    .line 134
    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {v1, v5}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 139
    .line 140
    .line 141
    move-object v11, v1

    .line 142
    goto :goto_1

    .line 143
    :cond_3
    move-object v11, v6

    .line 144
    :goto_1
    iget-object v14, v3, LR4/d;->a:Ljava/lang/String;

    .line 145
    .line 146
    const-string v1, "id"

    .line 147
    .line 148
    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    new-instance v8, LO4/s;

    .line 152
    .line 153
    iget-object v15, v3, LR4/d;->d:Landroid/os/Bundle;

    .line 154
    .line 155
    invoke-direct/range {v8 .. v15}, LO4/s;-><init>(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-object v1, v10

    .line 162
    goto :goto_0

    .line 163
    :cond_4
    sget v0, LO4/G;->f:I

    .line 164
    .line 165
    iget-object v0, v5, LO4/w;->c:LR4/e;

    .line 166
    .line 167
    iget v2, v3, LR4/d;->b:I

    .line 168
    .line 169
    invoke-static {v0, v2}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    new-instance v2, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    const-string v3, "Restore State failed: destination "

    .line 176
    .line 177
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v0, " cannot be found from the current destination "

    .line 184
    .line 185
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw v1

    .line 205
    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    .line 206
    .line 207
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 208
    .line 209
    .line 210
    new-instance v1, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    :cond_6
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    if-eqz v5, :cond_7

    .line 224
    .line 225
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    move-object v7, v5

    .line 230
    check-cast v7, LO4/s;

    .line 231
    .line 232
    iget-object v7, v7, LO4/s;->b:LO4/G;

    .line 233
    .line 234
    instance-of v7, v7, LO4/H;

    .line 235
    .line 236
    if-nez v7, :cond_6

    .line 237
    .line 238
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    if-eqz v3, :cond_a

    .line 251
    .line 252
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    check-cast v3, LO4/s;

    .line 257
    .line 258
    invoke-static {v0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    check-cast v5, Ljava/util/List;

    .line 263
    .line 264
    if-eqz v5, :cond_8

    .line 265
    .line 266
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    check-cast v7, LO4/s;

    .line 271
    .line 272
    if-eqz v7, :cond_8

    .line 273
    .line 274
    iget-object v7, v7, LO4/s;->b:LO4/G;

    .line 275
    .line 276
    if-eqz v7, :cond_8

    .line 277
    .line 278
    iget-object v7, v7, LO4/G;->a:Ljava/lang/String;

    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_8
    move-object v7, v6

    .line 282
    :goto_4
    iget-object v8, v3, LO4/s;->b:LO4/G;

    .line 283
    .line 284
    iget-object v8, v8, LO4/G;->a:Ljava/lang/String;

    .line 285
    .line 286
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v7

    .line 290
    if-eqz v7, :cond_9

    .line 291
    .line 292
    check-cast v5, Ljava/util/Collection;

    .line 293
    .line 294
    invoke-interface {v5, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    goto :goto_3

    .line 298
    :cond_9
    filled-new-array {v3}, [LO4/s;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-static {v3}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    goto :goto_3

    .line 310
    :cond_a
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 311
    .line 312
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    if-eqz v0, :cond_b

    .line 324
    .line 325
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    move-object v8, v0

    .line 330
    check-cast v8, Ljava/util/List;

    .line 331
    .line 332
    invoke-static {v8}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    check-cast v0, LO4/s;

    .line 337
    .line 338
    iget-object v0, v0, LO4/s;->b:LO4/G;

    .line 339
    .line 340
    iget-object v0, v0, LO4/G;->a:Ljava/lang/String;

    .line 341
    .line 342
    iget-object v3, v4, LR4/m;->s:LO4/T;

    .line 343
    .line 344
    invoke-virtual {v3, v0}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 345
    .line 346
    .line 347
    move-result-object v9

    .line 348
    new-instance v3, Lkotlin/jvm/internal/D;

    .line 349
    .line 350
    invoke-direct {v3}, Lkotlin/jvm/internal/D;-><init>()V

    .line 351
    .line 352
    .line 353
    new-instance v0, LR4/l;

    .line 354
    .line 355
    move-object/from16 v5, p2

    .line 356
    .line 357
    invoke-direct/range {v0 .. v5}, LR4/l;-><init>(Lkotlin/jvm/internal/B;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;LR4/m;Landroid/os/Bundle;)V

    .line 358
    .line 359
    .line 360
    iput-object v0, v4, LR4/m;->u:Loi/l;

    .line 361
    .line 362
    move-object/from16 v0, p3

    .line 363
    .line 364
    move-object/from16 v3, p4

    .line 365
    .line 366
    invoke-virtual {v9, v8, v0, v3}, LO4/S;->d(Ljava/util/List;LO4/L;LO4/S$a;)V

    .line 367
    .line 368
    .line 369
    iput-object v6, v4, LR4/m;->u:Loi/l;

    .line 370
    .line 371
    goto :goto_5

    .line 372
    :cond_b
    iget-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 373
    .line 374
    return v0
.end method

.method public final r(LO4/H;Landroid/os/Bundle;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, v0, LR4/m;->f:Lbi/l;

    .line 7
    .line 8
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    if-nez v4, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    sget-object v5, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 19
    .line 20
    if-eq v4, v5, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v1, "You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController."

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0

    .line 31
    :cond_1
    :goto_0
    iget-object v4, v0, LR4/m;->c:LO4/H;

    .line 32
    .line 33
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x0

    .line 38
    if-nez v4, :cond_16

    .line 39
    .line 40
    iget-object v4, v0, LR4/m;->c:LO4/H;

    .line 41
    .line 42
    iget-object v6, v0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    if-eqz v4, :cond_6

    .line 46
    .line 47
    new-instance v8, Ljava/util/ArrayList;

    .line 48
    .line 49
    iget-object v9, v0, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 50
    .line 51
    invoke-virtual {v9}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    check-cast v9, Ljava/util/Collection;

    .line 56
    .line 57
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    :cond_2
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-eqz v9, :cond_5

    .line 69
    .line 70
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    check-cast v9, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    check-cast v10, Ljava/lang/Iterable;

    .line 88
    .line 89
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    :goto_2
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_3

    .line 98
    .line 99
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    check-cast v11, LO4/w$a;

    .line 104
    .line 105
    iput-boolean v2, v11, LO4/U;->d:Z

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_3
    new-instance v10, LO4/M;

    .line 109
    .line 110
    invoke-direct {v10}, LO4/M;-><init>()V

    .line 111
    .line 112
    .line 113
    iput-boolean v2, v10, LO4/M;->c:Z

    .line 114
    .line 115
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    iget-boolean v11, v10, LO4/M;->b:Z

    .line 118
    .line 119
    iget-object v12, v10, LO4/M;->a:LO4/L$a;

    .line 120
    .line 121
    iput-boolean v11, v12, LO4/L$a;->a:Z

    .line 122
    .line 123
    iget-boolean v11, v10, LO4/M;->c:Z

    .line 124
    .line 125
    iput-boolean v11, v12, LO4/L$a;->b:Z

    .line 126
    .line 127
    iget v11, v10, LO4/M;->d:I

    .line 128
    .line 129
    iget-boolean v10, v10, LO4/M;->e:Z

    .line 130
    .line 131
    iput v11, v12, LO4/L$a;->c:I

    .line 132
    .line 133
    iput-boolean v5, v12, LO4/L$a;->d:Z

    .line 134
    .line 135
    iput-boolean v10, v12, LO4/L$a;->e:Z

    .line 136
    .line 137
    invoke-virtual {v12}, LO4/L$a;->a()LO4/L;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-virtual {v0, v9, v7, v10, v7}, LR4/m;->q(ILandroid/os/Bundle;LO4/L;LO4/S$a;)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 146
    .line 147
    .line 148
    move-result-object v11

    .line 149
    check-cast v11, Ljava/lang/Iterable;

    .line 150
    .line 151
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    :goto_3
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    if-eqz v12, :cond_4

    .line 160
    .line 161
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v12

    .line 165
    check-cast v12, LO4/w$a;

    .line 166
    .line 167
    iput-boolean v5, v12, LO4/U;->d:Z

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_4
    if-eqz v10, :cond_2

    .line 171
    .line 172
    invoke-virtual {v0, v9, v2, v5}, LR4/m;->m(IZZ)Z

    .line 173
    .line 174
    .line 175
    move-result v9

    .line 176
    goto :goto_1

    .line 177
    :cond_5
    iget-object v4, v4, LO4/G;->b:LR4/o;

    .line 178
    .line 179
    iget v4, v4, LR4/o;->e:I

    .line 180
    .line 181
    invoke-virtual {v0, v4, v2, v5}, LR4/m;->m(IZZ)Z

    .line 182
    .line 183
    .line 184
    :cond_6
    iput-object v1, v0, LR4/m;->c:LO4/H;

    .line 185
    .line 186
    iget-object v1, v0, LR4/m;->d:Landroid/os/Bundle;

    .line 187
    .line 188
    iget-object v4, v0, LR4/m;->s:LO4/T;

    .line 189
    .line 190
    if-eqz v1, :cond_9

    .line 191
    .line 192
    const-string v8, "android-support-nav:controller:navigatorState:names"

    .line 193
    .line 194
    invoke-virtual {v1, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    if-eqz v9, :cond_9

    .line 199
    .line 200
    invoke-virtual {v1, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    if-eqz v9, :cond_8

    .line 205
    .line 206
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    :cond_7
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    if-eqz v9, :cond_9

    .line 215
    .line 216
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v9

    .line 220
    check-cast v9, Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v4, v9}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    invoke-virtual {v1, v9}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 227
    .line 228
    .line 229
    move-result v11

    .line 230
    if-eqz v11, :cond_7

    .line 231
    .line 232
    invoke-static {v9, v1}, Lk5/b;->b(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    invoke-virtual {v10, v9}, LO4/S;->g(Landroid/os/Bundle;)V

    .line 237
    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_8
    invoke-static {v8}, LB3/h;->n(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw v7

    .line 244
    :cond_9
    iget-object v1, v0, LR4/m;->e:[Landroid/os/Bundle;

    .line 245
    .line 246
    iget-object v8, v0, LR4/m;->a:LO4/w;

    .line 247
    .line 248
    if-eqz v1, :cond_f

    .line 249
    .line 250
    array-length v9, v1

    .line 251
    :goto_5
    if-ge v5, v9, :cond_e

    .line 252
    .line 253
    aget-object v10, v1, v5

    .line 254
    .line 255
    const-string v11, "state"

    .line 256
    .line 257
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    const-class v11, LO4/t;

    .line 261
    .line 262
    invoke-virtual {v11}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    invoke-virtual {v10, v11}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 267
    .line 268
    .line 269
    const-string v11, "nav-entry-state:id"

    .line 270
    .line 271
    invoke-virtual {v10, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v18

    .line 275
    if-eqz v18, :cond_d

    .line 276
    .line 277
    const-string v11, "nav-entry-state:destination-id"

    .line 278
    .line 279
    invoke-static {v11, v10}, Lk5/b;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 280
    .line 281
    .line 282
    move-result v11

    .line 283
    const-string v12, "nav-entry-state:args"

    .line 284
    .line 285
    invoke-static {v12, v10}, Lk5/b;->b(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 286
    .line 287
    .line 288
    move-result-object v15

    .line 289
    const-string v12, "nav-entry-state:saved-state"

    .line 290
    .line 291
    invoke-static {v12, v10}, Lk5/b;->b(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 292
    .line 293
    .line 294
    move-result-object v19

    .line 295
    invoke-virtual {v0, v11, v7}, LR4/m;->c(ILO4/G;)LO4/G;

    .line 296
    .line 297
    .line 298
    move-result-object v14

    .line 299
    if-eqz v14, :cond_c

    .line 300
    .line 301
    iget-object v13, v8, LO4/w;->c:LR4/e;

    .line 302
    .line 303
    invoke-virtual {v0}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    iget-object v11, v0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 308
    .line 309
    const-string v12, "context"

    .line 310
    .line 311
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    const-string v12, "hostLifecycleState"

    .line 315
    .line 316
    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    iget-object v12, v13, LR4/e;->a:Landroid/content/Context;

    .line 320
    .line 321
    invoke-virtual {v12}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 322
    .line 323
    .line 324
    move-result-object v12

    .line 325
    invoke-virtual {v15, v12}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 326
    .line 327
    .line 328
    new-instance v12, LO4/s;

    .line 329
    .line 330
    move-object/from16 v16, v10

    .line 331
    .line 332
    move-object/from16 v17, v11

    .line 333
    .line 334
    invoke-direct/range {v12 .. v19}, LO4/s;-><init>(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 335
    .line 336
    .line 337
    iget-object v10, v14, LO4/G;->a:Ljava/lang/String;

    .line 338
    .line 339
    invoke-virtual {v4, v10}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    invoke-virtual {v6, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    if-nez v11, :cond_a

    .line 348
    .line 349
    new-instance v11, LO4/w$a;

    .line 350
    .line 351
    invoke-direct {v11, v8, v10}, LO4/w$a;-><init>(LO4/w;LO4/S;)V

    .line 352
    .line 353
    .line 354
    invoke-interface {v6, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    :cond_a
    check-cast v11, LO4/w$a;

    .line 358
    .line 359
    invoke-virtual {v3, v12}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v11, v12}, LO4/w$a;->j(LO4/s;)V

    .line 363
    .line 364
    .line 365
    iget-object v10, v12, LO4/s;->b:LO4/G;

    .line 366
    .line 367
    iget-object v10, v10, LO4/G;->c:LO4/H;

    .line 368
    .line 369
    if-eqz v10, :cond_b

    .line 370
    .line 371
    iget-object v10, v10, LO4/G;->b:LR4/o;

    .line 372
    .line 373
    iget v10, v10, LR4/o;->e:I

    .line 374
    .line 375
    invoke-virtual {v0, v10}, LR4/m;->e(I)LO4/s;

    .line 376
    .line 377
    .line 378
    move-result-object v10

    .line 379
    invoke-virtual {v0, v12, v10}, LR4/m;->j(LO4/s;LO4/s;)V

    .line 380
    .line 381
    .line 382
    :cond_b
    add-int/2addr v5, v2

    .line 383
    goto/16 :goto_5

    .line 384
    .line 385
    :cond_c
    sget v1, LO4/G;->f:I

    .line 386
    .line 387
    iget-object v1, v8, LO4/w;->c:LR4/e;

    .line 388
    .line 389
    invoke-static {v1, v11}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 394
    .line 395
    const-string v3, "Restoring the Navigation back stack failed: destination "

    .line 396
    .line 397
    const-string v4, " cannot be found from the current destination "

    .line 398
    .line 399
    invoke-static {v3, v1, v4}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-virtual {v0}, LR4/m;->f()LO4/G;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v2

    .line 418
    :cond_d
    invoke-static {v11}, LB3/h;->n(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    throw v7

    .line 422
    :cond_e
    iget-object v1, v0, LR4/m;->b:LF7/j;

    .line 423
    .line 424
    invoke-virtual {v1}, LF7/j;->invoke()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    iput-object v7, v0, LR4/m;->e:[Landroid/os/Bundle;

    .line 428
    .line 429
    :cond_f
    iget-object v1, v4, LO4/T;->a:Ljava/util/LinkedHashMap;

    .line 430
    .line 431
    invoke-static {v1}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    check-cast v1, Ljava/lang/Iterable;

    .line 440
    .line 441
    new-instance v2, Ljava/util/ArrayList;

    .line 442
    .line 443
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 444
    .line 445
    .line 446
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    :cond_10
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    if-eqz v4, :cond_11

    .line 455
    .line 456
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    move-object v5, v4

    .line 461
    check-cast v5, LO4/S;

    .line 462
    .line 463
    iget-boolean v5, v5, LO4/S;->b:Z

    .line 464
    .line 465
    if-nez v5, :cond_10

    .line 466
    .line 467
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    goto :goto_6

    .line 471
    :cond_11
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    if-eqz v2, :cond_13

    .line 480
    .line 481
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    check-cast v2, LO4/S;

    .line 486
    .line 487
    invoke-virtual {v6, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    if-nez v4, :cond_12

    .line 492
    .line 493
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 494
    .line 495
    .line 496
    const-string v4, "navigator"

    .line 497
    .line 498
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    new-instance v4, LO4/w$a;

    .line 502
    .line 503
    invoke-direct {v4, v8, v2}, LO4/w$a;-><init>(LO4/w;LO4/S;)V

    .line 504
    .line 505
    .line 506
    invoke-interface {v6, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    :cond_12
    check-cast v4, LO4/w$a;

    .line 510
    .line 511
    invoke-virtual {v2, v4}, LO4/S;->e(LO4/w$a;)V

    .line 512
    .line 513
    .line 514
    goto :goto_7

    .line 515
    :cond_13
    iget-object v1, v0, LR4/m;->c:LO4/H;

    .line 516
    .line 517
    if-eqz v1, :cond_15

    .line 518
    .line 519
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 520
    .line 521
    .line 522
    move-result v1

    .line 523
    if-eqz v1, :cond_15

    .line 524
    .line 525
    iget-boolean v1, v8, LO4/w;->e:Z

    .line 526
    .line 527
    if-nez v1, :cond_14

    .line 528
    .line 529
    iget-object v1, v8, LO4/w;->d:Landroid/app/Activity;

    .line 530
    .line 531
    if-eqz v1, :cond_14

    .line 532
    .line 533
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 534
    .line 535
    .line 536
    move-result-object v1

    .line 537
    invoke-virtual {v8, v1}, LO4/w;->d(Landroid/content/Intent;)Z

    .line 538
    .line 539
    .line 540
    move-result v1

    .line 541
    if-eqz v1, :cond_14

    .line 542
    .line 543
    goto/16 :goto_b

    .line 544
    .line 545
    :cond_14
    iget-object v1, v0, LR4/m;->c:LO4/H;

    .line 546
    .line 547
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 548
    .line 549
    .line 550
    move-object/from16 v2, p2

    .line 551
    .line 552
    invoke-virtual {v0, v1, v2, v7, v7}, LR4/m;->k(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 553
    .line 554
    .line 555
    return-void

    .line 556
    :cond_15
    invoke-virtual {v0}, LR4/m;->b()Z

    .line 557
    .line 558
    .line 559
    return-void

    .line 560
    :cond_16
    iget-object v4, v1, LO4/H;->g:LR4/q;

    .line 561
    .line 562
    iget-object v6, v4, LR4/q;->b:LF/c0;

    .line 563
    .line 564
    invoke-virtual {v6}, LF/c0;->h()I

    .line 565
    .line 566
    .line 567
    move-result v6

    .line 568
    :goto_8
    if-ge v5, v6, :cond_19

    .line 569
    .line 570
    iget-object v7, v4, LR4/q;->b:LF/c0;

    .line 571
    .line 572
    invoke-virtual {v7, v5}, LF/c0;->i(I)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v7

    .line 576
    check-cast v7, LO4/G;

    .line 577
    .line 578
    iget-object v8, v0, LR4/m;->c:LO4/H;

    .line 579
    .line 580
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    iget-object v8, v8, LO4/H;->g:LR4/q;

    .line 584
    .line 585
    iget-object v8, v8, LR4/q;->b:LF/c0;

    .line 586
    .line 587
    invoke-virtual {v8, v5}, LF/c0;->f(I)I

    .line 588
    .line 589
    .line 590
    move-result v8

    .line 591
    iget-object v9, v0, LR4/m;->c:LO4/H;

    .line 592
    .line 593
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 594
    .line 595
    .line 596
    iget-object v9, v9, LO4/H;->g:LR4/q;

    .line 597
    .line 598
    iget-object v9, v9, LR4/q;->b:LF/c0;

    .line 599
    .line 600
    iget-boolean v10, v9, LF/c0;->a:Z

    .line 601
    .line 602
    if-eqz v10, :cond_17

    .line 603
    .line 604
    invoke-static {v9}, LF/d0;->a(LF/c0;)V

    .line 605
    .line 606
    .line 607
    :cond_17
    iget-object v10, v9, LF/c0;->b:[I

    .line 608
    .line 609
    iget v11, v9, LF/c0;->d:I

    .line 610
    .line 611
    invoke-static {v11, v8, v10}, LG/a;->a(II[I)I

    .line 612
    .line 613
    .line 614
    move-result v8

    .line 615
    if-ltz v8, :cond_18

    .line 616
    .line 617
    iget-object v9, v9, LF/c0;->c:[Ljava/lang/Object;

    .line 618
    .line 619
    aget-object v10, v9, v8

    .line 620
    .line 621
    aput-object v7, v9, v8

    .line 622
    .line 623
    :cond_18
    add-int/2addr v5, v2

    .line 624
    goto :goto_8

    .line 625
    :cond_19
    invoke-virtual {v3}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 626
    .line 627
    .line 628
    move-result-object v2

    .line 629
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    if-eqz v3, :cond_1d

    .line 634
    .line 635
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v3

    .line 639
    check-cast v3, LO4/s;

    .line 640
    .line 641
    sget v4, LO4/G;->f:I

    .line 642
    .line 643
    iget-object v4, v3, LO4/s;->b:LO4/G;

    .line 644
    .line 645
    invoke-static {v4}, LO4/G$a;->b(LO4/G;)LFj/i;

    .line 646
    .line 647
    .line 648
    move-result-object v4

    .line 649
    invoke-static {v4}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    invoke-static {v4}, Lbi/s;->F(Ljava/util/List;)Lbi/J;

    .line 654
    .line 655
    .line 656
    move-result-object v4

    .line 657
    iget-object v5, v0, LR4/m;->c:LO4/H;

    .line 658
    .line 659
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v4}, Lbi/J;->iterator()Ljava/util/Iterator;

    .line 663
    .line 664
    .line 665
    move-result-object v4

    .line 666
    :cond_1a
    :goto_a
    move-object v6, v4

    .line 667
    check-cast v6, Lbi/J$a;

    .line 668
    .line 669
    iget-object v6, v6, Lbi/J$a;->a:Ljava/util/ListIterator;

    .line 670
    .line 671
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 672
    .line 673
    .line 674
    move-result v7

    .line 675
    if-eqz v7, :cond_1c

    .line 676
    .line 677
    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v6

    .line 681
    check-cast v6, LO4/G;

    .line 682
    .line 683
    iget-object v7, v0, LR4/m;->c:LO4/H;

    .line 684
    .line 685
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 686
    .line 687
    .line 688
    move-result v7

    .line 689
    if-eqz v7, :cond_1b

    .line 690
    .line 691
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    move-result v7

    .line 695
    if-eqz v7, :cond_1b

    .line 696
    .line 697
    goto :goto_a

    .line 698
    :cond_1b
    instance-of v7, v5, LO4/H;

    .line 699
    .line 700
    if-eqz v7, :cond_1a

    .line 701
    .line 702
    check-cast v5, LO4/H;

    .line 703
    .line 704
    iget-object v6, v6, LO4/G;->b:LR4/o;

    .line 705
    .line 706
    iget v6, v6, LR4/o;->e:I

    .line 707
    .line 708
    invoke-virtual {v5, v6}, LO4/H;->y(I)LO4/G;

    .line 709
    .line 710
    .line 711
    move-result-object v5

    .line 712
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    goto :goto_a

    .line 716
    :cond_1c
    const-string v4, "<set-?>"

    .line 717
    .line 718
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 719
    .line 720
    .line 721
    iput-object v5, v3, LO4/s;->b:LO4/G;

    .line 722
    .line 723
    goto :goto_9

    .line 724
    :cond_1d
    :goto_b
    return-void
.end method

.method public final s(LO4/s;)V
    .locals 3

    .line 1
    const-string v0, "child"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR4/m;->j:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LO4/s;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, p0, LR4/m;->k:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, LR4/a;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object v1, v1, LR4/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    :goto_0
    if-nez v1, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_4

    .line 47
    .line 48
    iget-object v1, p1, LO4/s;->b:LO4/G;

    .line 49
    .line 50
    iget-object v1, v1, LO4/G;->a:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v2, p0, LR4/m;->s:LO4/T;

    .line 53
    .line 54
    invoke-virtual {v2, v1}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-object p0, p0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, LO4/w$a;

    .line 65
    .line 66
    if-eqz p0, :cond_3

    .line 67
    .line 68
    invoke-virtual {p0, p1}, LO4/w$a;->b(LO4/s;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_4
    :goto_1
    return-void
.end method

.method public final t()V
    .locals 10

    .line 1
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 2
    .line 3
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_6

    .line 14
    .line 15
    :cond_0
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LO4/s;

    .line 20
    .line 21
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 22
    .line 23
    filled-new-array {v1}, [LO4/G;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    instance-of v3, v3, LO4/j;

    .line 41
    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    invoke-static {v0}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, LO4/s;

    .line 63
    .line 64
    iget-object v4, v4, LO4/s;->b:LO4/G;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    instance-of v5, v4, LO4/j;

    .line 70
    .line 71
    if-nez v5, :cond_1

    .line 72
    .line 73
    instance-of v4, v4, LO4/H;

    .line 74
    .line 75
    if-nez v4, :cond_1

    .line 76
    .line 77
    :cond_2
    new-instance v3, Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v0}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    :cond_3
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_d

    .line 95
    .line 96
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, LO4/s;

    .line 101
    .line 102
    iget-object v6, v5, LO4/s;->h:LR4/c;

    .line 103
    .line 104
    iget-object v6, v6, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 105
    .line 106
    iget-object v7, v5, LO4/s;->b:LO4/G;

    .line 107
    .line 108
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    check-cast v8, LO4/G;

    .line 113
    .line 114
    if-eqz v8, :cond_9

    .line 115
    .line 116
    iget-object v8, v8, LO4/G;->b:LR4/o;

    .line 117
    .line 118
    iget v8, v8, LR4/o;->e:I

    .line 119
    .line 120
    iget-object v9, v7, LO4/G;->b:LR4/o;

    .line 121
    .line 122
    iget v9, v9, LR4/o;->e:I

    .line 123
    .line 124
    if-ne v8, v9, :cond_9

    .line 125
    .line 126
    sget-object v8, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    .line 127
    .line 128
    if-eq v6, v8, :cond_7

    .line 129
    .line 130
    iget-object v6, v5, LO4/s;->b:LO4/G;

    .line 131
    .line 132
    iget-object v6, v6, LO4/G;->a:Ljava/lang/String;

    .line 133
    .line 134
    iget-object v9, p0, LR4/m;->s:LO4/T;

    .line 135
    .line 136
    invoke-virtual {v9, v6}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    iget-object v9, p0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 141
    .line 142
    invoke-virtual {v9, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    check-cast v6, LO4/w$a;

    .line 147
    .line 148
    if-eqz v6, :cond_4

    .line 149
    .line 150
    iget-object v6, v6, LO4/U;->f:LQj/l0;

    .line 151
    .line 152
    if-eqz v6, :cond_4

    .line 153
    .line 154
    iget-object v6, v6, LQj/l0;->a:LQj/j0;

    .line 155
    .line 156
    invoke-interface {v6}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    check-cast v6, Ljava/util/Set;

    .line 161
    .line 162
    if-eqz v6, :cond_4

    .line 163
    .line 164
    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    goto :goto_1

    .line 173
    :cond_4
    const/4 v6, 0x0

    .line 174
    :goto_1
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    if-nez v6, :cond_6

    .line 181
    .line 182
    iget-object v6, p0, LR4/m;->k:Ljava/util/LinkedHashMap;

    .line 183
    .line 184
    invoke-virtual {v6, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    check-cast v6, LR4/a;

    .line 189
    .line 190
    if-eqz v6, :cond_5

    .line 191
    .line 192
    iget-object v6, v6, LR4/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 193
    .line 194
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    if-nez v6, :cond_5

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_5
    invoke-virtual {v3, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_6
    :goto_2
    sget-object v6, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 206
    .line 207
    invoke-virtual {v3, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_7
    :goto_3
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    check-cast v5, LO4/G;

    .line 215
    .line 216
    if-eqz v5, :cond_8

    .line 217
    .line 218
    iget-object v5, v5, LO4/G;->b:LR4/o;

    .line 219
    .line 220
    iget v5, v5, LR4/o;->e:I

    .line 221
    .line 222
    iget-object v6, v7, LO4/G;->b:LR4/o;

    .line 223
    .line 224
    iget v6, v6, LR4/o;->e:I

    .line 225
    .line 226
    if-ne v5, v6, :cond_8

    .line 227
    .line 228
    invoke-static {v2}, Lbi/s;->L(Ljava/util/List;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    :cond_8
    invoke-static {v1}, Lbi/s;->L(Ljava/util/List;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    iget-object v5, v7, LO4/G;->c:LO4/H;

    .line 235
    .line 236
    if-eqz v5, :cond_3

    .line 237
    .line 238
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_9
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 244
    .line 245
    .line 246
    move-result v8

    .line 247
    if-nez v8, :cond_c

    .line 248
    .line 249
    iget-object v7, v7, LO4/G;->b:LR4/o;

    .line 250
    .line 251
    iget v7, v7, LR4/o;->e:I

    .line 252
    .line 253
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    check-cast v8, LO4/G;

    .line 258
    .line 259
    iget-object v8, v8, LO4/G;->b:LR4/o;

    .line 260
    .line 261
    iget v8, v8, LR4/o;->e:I

    .line 262
    .line 263
    if-ne v7, v8, :cond_c

    .line 264
    .line 265
    invoke-static {v2}, Lbi/s;->L(Ljava/util/List;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    check-cast v7, LO4/G;

    .line 270
    .line 271
    sget-object v8, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    .line 272
    .line 273
    if-ne v6, v8, :cond_a

    .line 274
    .line 275
    sget-object v6, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 276
    .line 277
    invoke-virtual {v5, v6}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 278
    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_a
    sget-object v8, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 282
    .line 283
    if-eq v6, v8, :cond_b

    .line 284
    .line 285
    invoke-virtual {v3, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    :cond_b
    :goto_4
    iget-object v5, v7, LO4/G;->c:LO4/H;

    .line 289
    .line 290
    if-eqz v5, :cond_3

    .line 291
    .line 292
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    if-nez v6, :cond_3

    .line 297
    .line 298
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    goto/16 :goto_0

    .line 302
    .line 303
    :cond_c
    sget-object v6, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 304
    .line 305
    invoke-virtual {v5, v6}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 306
    .line 307
    .line 308
    goto/16 :goto_0

    .line 309
    .line 310
    :cond_d
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-eqz v0, :cond_f

    .line 319
    .line 320
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    check-cast v0, LO4/s;

    .line 325
    .line 326
    invoke-virtual {v3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    check-cast v1, Landroidx/lifecycle/u$b;

    .line 331
    .line 332
    if-eqz v1, :cond_e

    .line 333
    .line 334
    invoke-virtual {v0, v1}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 335
    .line 336
    .line 337
    goto :goto_5

    .line 338
    :cond_e
    iget-object v0, v0, LO4/s;->h:LR4/c;

    .line 339
    .line 340
    invoke-virtual {v0}, LR4/c;->b()V

    .line 341
    .line 342
    .line 343
    goto :goto_5

    .line 344
    :cond_f
    :goto_6
    return-void
.end method
