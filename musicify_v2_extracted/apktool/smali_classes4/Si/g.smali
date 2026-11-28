.class public final LSi/g;
.super Luj/g0;
.source "MusicApp"


# static fields
.field public static final d:LSi/a;

.field public static final e:LSi/a;


# instance fields
.field public final b:LSi/f;

.field public final c:Luj/c0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, Luj/l0;->COMMON:Luj/l0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x5

    .line 6
    invoke-static {v0, v1, v2, v3}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    sget-object v5, LSi/b;->FLEXIBLE_LOWER_BOUND:LSi/b;

    .line 11
    .line 12
    invoke-virtual {v4, v5}, LSi/a;->c(LSi/b;)LSi/a;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    sput-object v4, LSi/g;->d:LSi/a;

    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, LSi/b;->FLEXIBLE_UPPER_BOUND:LSi/b;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, LSi/a;->c(LSi/b;)LSi/a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, LSi/g;->e:LSi/a;

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Luj/g0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LSi/f;

    .line 5
    .line 6
    invoke-direct {v0}, LRe/e;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LSi/g;->b:LSi/f;

    .line 10
    .line 11
    new-instance v1, Luj/c0;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Luj/c0;-><init>(LSi/f;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LSi/g;->c:Luj/c0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d(Luj/z;)Luj/d0;
    .locals 7

    .line 1
    new-instance v0, Luj/f0;

    .line 2
    .line 3
    new-instance v1, LSi/a;

    .line 4
    .line 5
    sget-object v2, Luj/l0;->COMMON:Luj/l0;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/16 v6, 0x3e

    .line 11
    .line 12
    invoke-direct/range {v1 .. v6}, LSi/a;-><init>(Luj/l0;ZZLjava/util/Set;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v1}, LSi/g;->h(Luj/z;LSi/a;)Luj/z;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-direct {v0, p0}, Luj/f0;-><init>(Luj/z;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final g(Luj/H;LEi/e;LSi/a;)Lkotlin/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Luj/H;",
            "LEi/e;",
            "LSi/a;",
            ")",
            "Lkotlin/Pair<",
            "Luj/H;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    new-instance p2, Lkotlin/Pair;

    .line 18
    .line 19
    invoke-direct {p2, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p2

    .line 23
    :cond_0
    invoke-static {p1}, LBi/m;->z(Luj/z;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Luj/z;->y()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Luj/d0;

    .line 39
    .line 40
    new-instance v0, Luj/f0;

    .line 41
    .line 42
    invoke-interface {p2}, Luj/d0;->c()Luj/p0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {p2}, Luj/d0;->getType()Luj/z;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const-string v2, "getType(...)"

    .line 51
    .line 52
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p2, p3}, LSi/g;->h(Luj/z;LSi/a;)Luj/z;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {v0, p0, v1}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p1}, Luj/z;->U()Luj/W;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-virtual {p1}, Luj/z;->I0()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    const/4 v0, 0x0

    .line 79
    invoke-static {p2, p3, p0, p1, v0}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 84
    .line 85
    new-instance p2, Lkotlin/Pair;

    .line 86
    .line 87
    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-object p2

    .line 91
    :cond_1
    invoke-static {p1}, Lg1/c;->l(Luj/z;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    sget-object p0, Lwj/k;->ERROR_RAW_TYPE:Lwj/k;

    .line 98
    .line 99
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    filled-new-array {p1}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-static {p0, p1}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 116
    .line 117
    new-instance p2, Lkotlin/Pair;

    .line 118
    .line 119
    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    return-object p2

    .line 123
    :cond_2
    invoke-interface {p2, p0}, LEi/e;->K(Luj/g0;)Lnj/l;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const-string v0, "getMemberScope(...)"

    .line 128
    .line 129
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Luj/z;->U()Luj/W;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-interface {p2}, LEi/h;->i()Luj/Y;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "getTypeConstructor(...)"

    .line 141
    .line 142
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p2}, LEi/h;->i()Luj/Y;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-interface {v2}, Luj/Y;->getParameters()Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    const-string v3, "getParameters(...)"

    .line 154
    .line 155
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    check-cast v2, Ljava/lang/Iterable;

    .line 159
    .line 160
    move-object v3, v2

    .line 161
    new-instance v2, Ljava/util/ArrayList;

    .line 162
    .line 163
    const/16 v5, 0xa

    .line 164
    .line 165
    invoke-static {v3, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-eqz v5, :cond_3

    .line 181
    .line 182
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    check-cast v5, LEi/g0;

    .line 187
    .line 188
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    iget-object v6, p0, LSi/g;->c:Luj/c0;

    .line 192
    .line 193
    invoke-virtual {v6, v5, p3}, Luj/c0;->b(LEi/g0;LSi/a;)Luj/z;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    iget-object v8, p0, LSi/g;->b:LSi/f;

    .line 198
    .line 199
    invoke-virtual {v8, v5, p3, v6, v7}, LSi/f;->d(LEi/g0;LSi/a;Luj/c0;Luj/z;)Luj/d0;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    goto :goto_0

    .line 207
    :cond_3
    invoke-virtual {p1}, Luj/z;->I0()Z

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    new-instance v5, LRi/F;

    .line 212
    .line 213
    invoke-direct {v5, p2, p0, p1, p3}, LRi/F;-><init>(LEi/e;LSi/g;Luj/H;LSi/a;)V

    .line 214
    .line 215
    .line 216
    invoke-static/range {v0 .. v5}, Luj/C;->e(Luj/W;Luj/Y;Ljava/util/List;ZLnj/l;Loi/l;)Luj/H;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 221
    .line 222
    new-instance p2, Lkotlin/Pair;

    .line 223
    .line 224
    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    return-object p2
.end method

.method public final h(Luj/z;LSi/a;)Luj/z;
    .locals 7

    .line 1
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Luj/Y;->d()LEi/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, LEi/g0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, LEi/g0;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/16 v6, 0x3b

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    move-object v1, p2

    .line 25
    invoke-static/range {v1 .. v6}, LSi/a;->a(LSi/a;LSi/b;ZLjava/util/Set;Luj/H;I)LSi/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, LSi/g;->c:Luj/c0;

    .line 30
    .line 31
    invoke-virtual {p2, v0, p1}, Luj/c0;->b(LEi/g0;LSi/a;)Luj/z;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1, v1}, LSi/g;->h(Luj/z;LSi/a;)Luj/z;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    instance-of p2, v0, LEi/e;

    .line 41
    .line 42
    if-eqz p2, :cond_4

    .line 43
    .line 44
    invoke-static {p1}, LL0/a;->x(Luj/z;)Luj/H;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Luj/z;->n0()Luj/Y;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-interface {p2}, Luj/Y;->d()LEi/h;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    instance-of v1, p2, LEi/e;

    .line 57
    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-static {p1}, LL0/a;->r(Luj/z;)Luj/H;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v0, LEi/e;

    .line 65
    .line 66
    sget-object v2, LSi/g;->d:LSi/a;

    .line 67
    .line 68
    invoke-virtual {p0, v1, v0, v2}, LSi/g;->g(Luj/H;LEi/e;LSi/a;)Lkotlin/Pair;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Luj/H;

    .line 77
    .line 78
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-static {p1}, LL0/a;->x(Luj/z;)Luj/H;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p2, LEi/e;

    .line 93
    .line 94
    sget-object v2, LSi/g;->e:LSi/a;

    .line 95
    .line 96
    invoke-virtual {p0, p1, p2, v2}, LSi/g;->g(Luj/H;LEi/e;LSi/a;)Lkotlin/Pair;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Luj/H;

    .line 105
    .line 106
    invoke-virtual {p0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-nez v0, :cond_2

    .line 117
    .line 118
    if-eqz p0, :cond_1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    invoke-static {v1, p1}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_2
    :goto_0
    new-instance p0, LSi/i;

    .line 127
    .line 128
    invoke-direct {p0, v1, p1}, LSi/i;-><init>(Luj/H;Luj/H;)V

    .line 129
    .line 130
    .line 131
    return-object p0

    .line 132
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    const-string p1, "For some reason declaration for upper bound is not a class but \""

    .line 135
    .line 136
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string p1, "\" while for lower it\'s \""

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const/16 p1, 0x22

    .line 151
    .line 152
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 160
    .line 161
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p1

    .line 169
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 170
    .line 171
    new-instance p1, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    const-string p2, "Unexpected declaration kind: "

    .line 174
    .line 175
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p0
.end method
