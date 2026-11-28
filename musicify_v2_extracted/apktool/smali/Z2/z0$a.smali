.class public final LZ2/z0$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ2/z0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Landroid/content/Context;ILgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, LZ2/y0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LZ2/y0;

    .line 7
    .line 8
    iget v1, v0, LZ2/y0;->e:I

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
    iput v1, v0, LZ2/y0;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/y0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LZ2/y0;-><init>(LZ2/z0$a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LZ2/y0;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LZ2/y0;->e:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget p2, v0, LZ2/y0;->b:I

    .line 37
    .line 38
    iget-object p1, v0, LZ2/y0;->a:Landroid/content/Context;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LK2/b; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_1
    sget-object p0, Lk3/f;->a:Lk3/f;

    .line 56
    .line 57
    sget-object v1, LZ2/F0;->a:LZ2/F0;

    .line 58
    .line 59
    invoke-static {p2}, LZ2/q1;->b(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    iput-object p1, v0, LZ2/y0;->a:Landroid/content/Context;

    .line 64
    .line 65
    iput p2, v0, LZ2/y0;->b:I

    .line 66
    .line 67
    iput v2, v0, LZ2/y0;->e:I

    .line 68
    .line 69
    invoke-virtual {p0, p1, v1, v3, v0}, Lk3/f;->a(Landroid/content/Context;Lk3/g;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-ne p0, p3, :cond_3

    .line 74
    .line 75
    return-object p3

    .line 76
    :cond_3
    :goto_1
    check-cast p0, Lc3/f;
    :try_end_1
    .catch LK2/b; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    .line 78
    :goto_2
    move-object v1, p1

    .line 79
    move v4, p2

    .line 80
    goto :goto_3

    .line 81
    :catch_0
    invoke-static {}, Lc3/f;->u()Lc3/f;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    goto :goto_2

    .line 86
    :catch_1
    invoke-static {}, Lc3/f;->u()Lc3/f;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    goto :goto_2

    .line 91
    :goto_3
    invoke-virtual {p0}, Lc3/f;->v()Landroidx/glance/appwidget/protobuf/z$e;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const/16 p2, 0xa

    .line 96
    .line 97
    invoke-static {p1, p2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    invoke-static {p2}, Lbi/G;->n(I)I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    const/16 p3, 0x10

    .line 106
    .line 107
    if-ge p2, p3, :cond_4

    .line 108
    .line 109
    move p2, p3

    .line 110
    :cond_4
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 111
    .line 112
    invoke-direct {p3, p2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    if-eqz p2, :cond_5

    .line 124
    .line 125
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Lc3/g;

    .line 130
    .line 131
    invoke-virtual {p2}, Lc3/g;->t()Lc3/h;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p2}, Lc3/g;->u()I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    new-instance v2, Ljava/lang/Integer;

    .line 140
    .line 141
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 142
    .line 143
    .line 144
    new-instance p2, Lkotlin/Pair;

    .line 145
    .line 146
    invoke-direct {p2, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-interface {p3, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_5
    invoke-static {p3}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    new-instance v0, LZ2/z0;

    .line 166
    .line 167
    invoke-virtual {p0}, Lc3/f;->w()I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    check-cast p0, Ljava/lang/Iterable;

    .line 176
    .line 177
    invoke-static {p0}, Lbi/v;->Q0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    invoke-direct/range {v0 .. v5}, LZ2/z0;-><init>(Landroid/content/Context;Ljava/util/LinkedHashMap;IILjava/util/Set;)V

    .line 182
    .line 183
    .line 184
    return-object v0
.end method
