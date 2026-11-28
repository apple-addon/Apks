.class public Lyi/k0;
.super Lkotlin/jvm/internal/H;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/H;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static k(Lkotlin/jvm/internal/c;)Lyi/E;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/c;->getOwner()Lvi/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lyi/E;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lyi/E;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lyi/h;->b:Lyi/h;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public final a(Lkotlin/jvm/internal/j;)Lvi/g;
    .locals 6

    .line 1
    new-instance v0, Lyi/H;

    .line 2
    .line 3
    invoke-static {p1}, Lyi/k0;->k(Lkotlin/jvm/internal/c;)Lyi/E;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-string p0, "container"

    .line 20
    .line 21
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p0, "name"

    .line 25
    .line 26
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string p0, "signature"

    .line 30
    .line 31
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct/range {v0 .. v5}, Lyi/H;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;LEi/v;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final b(Ljava/lang/Class;)Lvi/d;
    .locals 0

    .line 1
    invoke-static {p1}, Lyi/g;->a(Ljava/lang/Class;)Lyi/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c(Ljava/lang/Class;)Lvi/f;
    .locals 2

    .line 1
    sget-object p0, Lyi/g;->a:Lge/o;

    .line 2
    .line 3
    const-string p0, "jClass"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lyi/g;->b:Lge/o;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lge/o;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, Lge/o;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Loi/l;

    .line 26
    .line 27
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v1, p0

    .line 39
    :cond_1
    :goto_0
    check-cast v1, Lvi/f;

    .line 40
    .line 41
    return-object v1
.end method

.method public final d(Lkotlin/jvm/internal/o;)Lvi/i;
    .locals 3

    .line 1
    new-instance p0, Lyi/J;

    .line 2
    .line 3
    invoke-static {p1}, Lyi/k0;->k(Lkotlin/jvm/internal/c;)Lyi/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, Lyi/J;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final e(Lkotlin/jvm/internal/q;)Lvi/j;
    .locals 3

    .line 1
    new-instance p0, Lyi/L;

    .line 2
    .line 3
    invoke-static {p1}, Lyi/k0;->k(Lkotlin/jvm/internal/c;)Lyi/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, Lyi/L;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final f(Lkotlin/jvm/internal/u;)Lvi/m;
    .locals 3

    .line 1
    new-instance p0, Lyi/X;

    .line 2
    .line 3
    invoke-static {p1}, Lyi/k0;->k(Lkotlin/jvm/internal/c;)Lyi/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, Lyi/X;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final g(Lkotlin/jvm/internal/w;)Lvi/n;
    .locals 3

    .line 1
    new-instance p0, Lyi/Y;

    .line 2
    .line 3
    invoke-static {p1}, Lyi/k0;->k(Lkotlin/jvm/internal/c;)Lyi/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, Lyi/Y;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final h(Lkotlin/jvm/internal/y;)Lvi/o;
    .locals 2

    .line 1
    new-instance p0, Lyi/Z;

    .line 2
    .line 3
    invoke-static {p1}, Lyi/k0;->k(Lkotlin/jvm/internal/c;)Lyi/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/c;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, v0, v1, p1}, Lyi/Z;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final i(Lkotlin/jvm/internal/i;)Ljava/lang/String;
    .locals 11

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lkotlin/Metadata;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lkotlin/Metadata;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :cond_0
    invoke-interface {v0}, Lkotlin/Metadata;->d1()[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    array-length v3, v2

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    move-object v2, v1

    .line 26
    :cond_1
    if-nez v2, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-interface {v0}, Lkotlin/Metadata;->d2()[Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v3, Lcj/h;->a:Lej/f;

    .line 34
    .line 35
    const-string v3, "strings"

    .line 36
    .line 37
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Ljava/io/ByteArrayInputStream;

    .line 41
    .line 42
    invoke-static {v2}, Lcj/a;->a([Ljava/lang/String;)[B

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v3, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lkotlin/Pair;

    .line 50
    .line 51
    sget-object v4, Lcj/h;->a:Lej/f;

    .line 52
    .line 53
    invoke-static {v3, v1}, Lcj/h;->g(Ljava/io/ByteArrayInputStream;[Ljava/lang/String;)Lcj/f;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v4, LYi/h;->X:LYi/h$a;

    .line 58
    .line 59
    sget-object v5, Lcj/h;->a:Lej/f;

    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    new-instance v6, Lej/d;

    .line 65
    .line 66
    invoke-direct {v6, v3}, Lej/d;-><init>(Ljava/io/InputStream;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v4, v6, v5}, Lej/r;->a(Lej/d;Lej/f;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Lej/p;

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    :try_start_0
    invoke-virtual {v6, v4}, Lej/d;->a(I)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    invoke-static {v3}, Lej/b;->b(Lej/p;)V

    .line 80
    .line 81
    .line 82
    check-cast v3, LYi/h;

    .line 83
    .line 84
    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    move-object v7, v1

    .line 92
    check-cast v7, Lcj/f;

    .line 93
    .line 94
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    move-object v6, v1

    .line 99
    check-cast v6, LYi/h;

    .line 100
    .line 101
    new-instance v9, Lcj/e;

    .line 102
    .line 103
    invoke-interface {v0}, Lkotlin/Metadata;->mv()[I

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v0}, Lkotlin/Metadata;->xi()I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    and-int/lit8 v0, v0, 0x8

    .line 112
    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    const/4 v4, 0x1

    .line 116
    :cond_3
    invoke-direct {v9, v1, v4}, Lcj/e;-><init>([IZ)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    new-instance v8, Laj/g;

    .line 124
    .line 125
    iget-object v0, v6, LYi/h;->M:LYi/s;

    .line 126
    .line 127
    const-string v1, "getTypeTable(...)"

    .line 128
    .line 129
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-direct {v8, v0}, Laj/g;-><init>(LYi/s;)V

    .line 133
    .line 134
    .line 135
    sget-object v10, Lxi/c;->a:Lxi/c;

    .line 136
    .line 137
    invoke-static/range {v5 .. v10}, Lyi/p0;->f(Ljava/lang/Class;Lej/h$d;Laj/c;Laj/g;Laj/a;Loi/p;)LEi/a;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, LEi/a0;

    .line 142
    .line 143
    new-instance v1, Lyi/H;

    .line 144
    .line 145
    sget-object v2, Lyi/h;->b:Lyi/h;

    .line 146
    .line 147
    invoke-direct {v1, v2, v0}, Lyi/H;-><init>(Lyi/E;LEi/v;)V

    .line 148
    .line 149
    .line 150
    :goto_0
    if-eqz v1, :cond_4

    .line 151
    .line 152
    invoke-static {v1}, Lyi/p0;->b(Ljava/lang/Object;)Lyi/H;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_4

    .line 157
    .line 158
    sget-object p0, Lyi/m0;->a:Lfj/q;

    .line 159
    .line 160
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    new-instance v1, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-static {p0, v1}, Lyi/m0;->a(LEi/b;Ljava/lang/StringBuilder;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    const-string v0, "getValueParameters(...)"

    .line 177
    .line 178
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    move-object v0, p1

    .line 182
    check-cast v0, Ljava/lang/Iterable;

    .line 183
    .line 184
    sget-object v5, Lyi/l0;->a:Lyi/l0;

    .line 185
    .line 186
    const-string v4, ")"

    .line 187
    .line 188
    const/16 v6, 0x30

    .line 189
    .line 190
    const-string v2, ", "

    .line 191
    .line 192
    const-string v3, "("

    .line 193
    .line 194
    invoke-static/range {v0 .. v6}, Lbi/v;->h0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 195
    .line 196
    .line 197
    const-string p1, " -> "

    .line 198
    .line 199
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-interface {p0}, LEi/a;->getReturnType()Luj/z;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    invoke-static {p0}, Lyi/m0;->d(Luj/z;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    return-object p0

    .line 221
    :cond_4
    invoke-super {p0, p1}, Lkotlin/jvm/internal/H;->i(Lkotlin/jvm/internal/i;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    return-object p0

    .line 226
    :catch_0
    move-exception v0

    .line 227
    move-object p0, v0

    .line 228
    iput-object v3, p0, Lej/j;->a:Lej/p;

    .line 229
    .line 230
    throw p0
.end method

.method public final j(Lkotlin/jvm/internal/n;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lyi/k0;->i(Lkotlin/jvm/internal/i;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
