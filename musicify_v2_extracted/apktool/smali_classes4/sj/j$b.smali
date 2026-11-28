.class public final Lsj/j$b;
.super Luj/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsj/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final c:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic d:Lsj/j;


# direct methods
.method public constructor <init>(Lsj/j;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lsj/j$b;->d:Lsj/j;

    .line 2
    .line 3
    iget-object v0, p1, Lsj/j;->x:Lqj/n;

    .line 4
    .line 5
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v0, v0, Lqj/l;->a:Ltj/c;

    .line 8
    .line 9
    invoke-direct {p0, v0}, Luj/b;-><init>(Ltj/c;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lsj/j;->x:Lqj/n;

    .line 13
    .line 14
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 15
    .line 16
    iget-object v0, v0, Lqj/l;->a:Ltj/c;

    .line 17
    .line 18
    new-instance v1, LRi/d;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v1, p1, v2}, LRi/d;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance p1, Ltj/c$h;

    .line 28
    .line 29
    invoke-direct {p1, v0, v1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lsj/j$b;->c:Ltj/i;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final d()LEi/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j$b;->d:Lsj/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final g()Ljava/util/Collection;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j$b;->d:Lsj/j;

    .line 2
    .line 3
    iget-object v0, p0, Lsj/j;->e:LYi/b;

    .line 4
    .line 5
    iget-object v1, p0, Lsj/j;->x:Lqj/n;

    .line 6
    .line 7
    iget-object v2, v1, Lqj/n;->d:Laj/g;

    .line 8
    .line 9
    const-string v3, "<this>"

    .line 10
    .line 11
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, v0, LYi/b;->h:Ljava/util/List;

    .line 15
    .line 16
    move-object v4, v3

    .line 17
    check-cast v4, Ljava/util/Collection;

    .line 18
    .line 19
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/4 v5, 0x0

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v3, v5

    .line 28
    :goto_0
    const/16 v4, 0xa

    .line 29
    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    iget-object v0, v0, LYi/b;->j:Ljava/util/List;

    .line 33
    .line 34
    const-string v3, "getSupertypeIdList(...)"

    .line 35
    .line 36
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v0, Ljava/lang/Iterable;

    .line 40
    .line 41
    new-instance v3, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-static {v0, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_1

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    check-cast v6, Ljava/lang/Integer;

    .line 65
    .line 66
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-virtual {v2, v6}, Laj/g;->a(I)LYi/p;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    check-cast v3, Ljava/lang/Iterable;

    .line 82
    .line 83
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-static {v3, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_2

    .line 101
    .line 102
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    check-cast v3, LYi/p;

    .line 107
    .line 108
    iget-object v6, v1, Lqj/n;->h:Lqj/N;

    .line 109
    .line 110
    invoke-virtual {v6, v3}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_2
    iget-object v2, v1, Lqj/n;->a:Lqj/l;

    .line 119
    .line 120
    iget-object v2, v2, Lqj/l;->n:LGi/a;

    .line 121
    .line 122
    invoke-interface {v2, p0}, LGi/a;->b(LEi/e;)Ljava/util/Collection;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Ljava/lang/Iterable;

    .line 127
    .line 128
    invoke-static {v2, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    new-instance v2, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    :cond_3
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-eqz v6, :cond_5

    .line 146
    .line 147
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    check-cast v6, Luj/z;

    .line 152
    .line 153
    invoke-virtual {v6}, Luj/z;->n0()Luj/Y;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    invoke-interface {v6}, Luj/Y;->d()LEi/h;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    instance-of v7, v6, LEi/H$b;

    .line 162
    .line 163
    if-eqz v7, :cond_4

    .line 164
    .line 165
    check-cast v6, LEi/H$b;

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_4
    move-object v6, v5

    .line 169
    :goto_4
    if-eqz v6, :cond_3

    .line 170
    .line 171
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-nez v3, :cond_9

    .line 180
    .line 181
    iget-object v1, v1, Lqj/n;->a:Lqj/l;

    .line 182
    .line 183
    iget-object v1, v1, Lqj/l;->h:Lqj/r;

    .line 184
    .line 185
    new-instance v3, Ljava/util/ArrayList;

    .line 186
    .line 187
    invoke-static {v2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    if-eqz v4, :cond_8

    .line 203
    .line 204
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    check-cast v4, LEi/H$b;

    .line 209
    .line 210
    invoke-static {v4}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    if-eqz v5, :cond_6

    .line 215
    .line 216
    invoke-virtual {v5}, Ldj/b;->a()Ldj/c;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    if-eqz v5, :cond_6

    .line 221
    .line 222
    iget-object v5, v5, Ldj/c;->a:Ldj/d;

    .line 223
    .line 224
    iget-object v5, v5, Ldj/d;->a:Ljava/lang/String;

    .line 225
    .line 226
    if-nez v5, :cond_7

    .line 227
    .line 228
    :cond_6
    invoke-virtual {v4}, LHi/d;->getName()Ldj/f;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    invoke-virtual {v4}, Ldj/f;->e()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    const-string v4, "asString(...)"

    .line 237
    .line 238
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    :cond_7
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_8
    invoke-interface {v1, p0, v3}, Lqj/r;->b(LEi/e;Ljava/util/ArrayList;)V

    .line 246
    .line 247
    .line 248
    :cond_9
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    check-cast p0, Ljava/util/Collection;

    .line 253
    .line 254
    return-object p0
.end method

.method public final getParameters()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j$b;->c:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final k()LEi/e0;
    .locals 0

    .line 1
    sget-object p0, LEi/e0$a;->a:LEi/e0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()LEi/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/j$b;->d:Lsj/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lsj/j$b;->d:Lsj/j;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/d;->getName()Ldj/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Ldj/f;->a:Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "toString(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
