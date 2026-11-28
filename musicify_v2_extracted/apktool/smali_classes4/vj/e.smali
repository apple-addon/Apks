.class public abstract Lvj/e;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvj/e$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x1d

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static i1(Luj/H;)Luj/H;
    .locals 11

    .line 1
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lhj/c;

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    check-cast v0, Lhj/c;

    .line 13
    .line 14
    iget-object v1, v0, Lhj/c;->a:Luj/d0;

    .line 15
    .line 16
    invoke-interface {v1}, Luj/d0;->c()Luj/p0;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    sget-object v5, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 21
    .line 22
    if-ne v4, v5, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v1, v3

    .line 26
    :goto_0
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Luj/d0;->getType()Luj/z;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Luj/z;->K0()Luj/o0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    move-object v7, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v7, v3

    .line 41
    :goto_1
    iget-object v1, v0, Lhj/c;->b:Lvj/m;

    .line 42
    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Lhj/c;->b()Ljava/util/Collection;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Ljava/lang/Iterable;

    .line 50
    .line 51
    new-instance v4, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Luj/z;

    .line 75
    .line 76
    invoke-virtual {v2}, Luj/z;->K0()Luj/o0;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_2
    new-instance v1, Lvj/m;

    .line 85
    .line 86
    const-string v2, "projection"

    .line 87
    .line 88
    iget-object v5, v0, Lhj/c;->a:Luj/d0;

    .line 89
    .line 90
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v2, Lvj/k;

    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    invoke-direct {v2, v4, v6}, Lvj/k;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    const/16 v4, 0x8

    .line 100
    .line 101
    invoke-direct {v1, v5, v2, v3, v4}, Lvj/m;-><init>(Luj/d0;Lvj/k;LEi/g0;I)V

    .line 102
    .line 103
    .line 104
    iput-object v1, v0, Lhj/c;->b:Lvj/m;

    .line 105
    .line 106
    :cond_3
    new-instance v4, Lvj/i;

    .line 107
    .line 108
    sget-object v5, Lxj/b;->FOR_SUBTYPING:Lxj/b;

    .line 109
    .line 110
    iget-object v6, v0, Lhj/c;->b:Lvj/m;

    .line 111
    .line 112
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Luj/z;->U()Luj/W;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    const/16 v10, 0x20

    .line 124
    .line 125
    invoke-direct/range {v4 .. v10}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZI)V

    .line 126
    .line 127
    .line 128
    return-object v4

    .line 129
    :cond_4
    instance-of v1, v0, Lij/s;

    .line 130
    .line 131
    if-nez v1, :cond_a

    .line 132
    .line 133
    instance-of v1, v0, Luj/y;

    .line 134
    .line 135
    if-eqz v1, :cond_9

    .line 136
    .line 137
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_9

    .line 142
    .line 143
    check-cast v0, Luj/y;

    .line 144
    .line 145
    iget-object p0, v0, Luj/y;->b:Ljava/util/LinkedHashSet;

    .line 146
    .line 147
    new-instance v1, Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 154
    .line 155
    .line 156
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    const/4 v2, 0x0

    .line 161
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-eqz v4, :cond_5

    .line 166
    .line 167
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    check-cast v2, Luj/z;

    .line 172
    .line 173
    invoke-static {v2}, LD1/c;->t(Luj/z;)Luj/o0;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    const/4 v2, 0x1

    .line 181
    goto :goto_3

    .line 182
    :cond_5
    if-nez v2, :cond_6

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_6
    iget-object p0, v0, Luj/y;->a:Luj/z;

    .line 186
    .line 187
    if-eqz p0, :cond_7

    .line 188
    .line 189
    invoke-static {p0}, LD1/c;->t(Luj/z;)Luj/o0;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    :cond_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 194
    .line 195
    .line 196
    new-instance p0, Ljava/util/LinkedHashSet;

    .line 197
    .line 198
    invoke-direct {p0, v1}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 202
    .line 203
    .line 204
    new-instance v1, Luj/y;

    .line 205
    .line 206
    invoke-direct {v1, p0}, Luj/y;-><init>(Ljava/util/AbstractCollection;)V

    .line 207
    .line 208
    .line 209
    iput-object v3, v1, Luj/y;->a:Luj/z;

    .line 210
    .line 211
    move-object v3, v1

    .line 212
    :goto_4
    if-nez v3, :cond_8

    .line 213
    .line 214
    goto :goto_5

    .line 215
    :cond_8
    move-object v0, v3

    .line 216
    :goto_5
    invoke-virtual {v0}, Luj/y;->f()Luj/H;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    :cond_9
    return-object p0

    .line 221
    :cond_a
    check-cast v0, Lij/s;

    .line 222
    .line 223
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    new-instance p0, Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-static {v3, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 229
    .line 230
    .line 231
    throw v3
.end method


# virtual methods
.method public final h1(Lxj/f;)Luj/o0;
    .locals 8

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Luj/z;

    .line 7
    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    check-cast p1, Luj/z;

    .line 11
    .line 12
    invoke-virtual {p1}, Luj/z;->K0()Luj/o0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    instance-of v0, p1, Luj/H;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    move-object v0, p1

    .line 21
    check-cast v0, Luj/H;

    .line 22
    .line 23
    invoke-static {v0}, Lvj/e;->i1(Luj/H;)Luj/H;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    instance-of v0, p1, Luj/t;

    .line 29
    .line 30
    if-eqz v0, :cond_4

    .line 31
    .line 32
    move-object v0, p1

    .line 33
    check-cast v0, Luj/t;

    .line 34
    .line 35
    iget-object v1, v0, Luj/t;->b:Luj/H;

    .line 36
    .line 37
    invoke-static {v1}, Lvj/e;->i1(Luj/H;)Luj/H;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget-object v0, v0, Luj/t;->c:Luj/H;

    .line 42
    .line 43
    invoke-static {v0}, Lvj/e;->i1(Luj/H;)Luj/H;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-ne v2, v1, :cond_2

    .line 48
    .line 49
    if-eq v3, v0, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    move-object v0, p1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    :goto_0
    invoke-static {v2, v3}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_1
    new-instance v1, Lvj/f;

    .line 59
    .line 60
    const-string v6, "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;"

    .line 61
    .line 62
    const/4 v7, 0x0

    .line 63
    const/4 v2, 0x1

    .line 64
    const-class v4, Lvj/e;

    .line 65
    .line 66
    const-string v5, "prepareType"

    .line 67
    .line 68
    move-object v3, p0

    .line 69
    invoke-direct/range {v1 .. v7}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    invoke-static {p1}, LP0/o;->j(Luj/z;)Luj/z;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    invoke-virtual {v1, p0}, Lvj/f;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Luj/z;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    const/4 p0, 0x0

    .line 86
    :goto_2
    invoke-static {v0, p0}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_4
    new-instance p0, Lai/n;

    .line 92
    .line 93
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 98
    .line 99
    const-string p1, "Failed requirement."

    .line 100
    .line 101
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p0
.end method
