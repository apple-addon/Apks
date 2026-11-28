.class public final LVi/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LVi/U;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/U;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, LVi/U;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LVi/U;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Luj/c0$a;

    .line 9
    .line 10
    iget-object p0, p1, Luj/c0$a;->a:LEi/g0;

    .line 11
    .line 12
    check-cast v0, Luj/c0;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object v1, p1, Luj/c0$a;->b:LSi/a;

    .line 18
    .line 19
    invoke-virtual {v1}, LSi/a;->b()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-interface {p0}, LEi/g0;->a()LEi/g0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {p1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Luj/c0;->a(LSi/a;)Luj/o0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :cond_0
    invoke-interface {p0}, LEi/h;->m()Luj/H;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v3, "getDefaultType(...)"

    .line 46
    .line 47
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 51
    .line 52
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-static {v2, v2, v3, p1}, LD1/c;->l(Luj/z;Luj/H;Ljava/util/LinkedHashSet;Ljava/util/Set;)V

    .line 56
    .line 57
    .line 58
    const/16 v2, 0xa

    .line 59
    .line 60
    invoke-static {v3, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-static {v2}, Lbi/G;->n(I)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    const/16 v4, 0x10

    .line 69
    .line 70
    if-ge v2, v4, :cond_1

    .line 71
    .line 72
    move v2, v4

    .line 73
    :cond_1
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 74
    .line 75
    invoke-direct {v7, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    move-object v9, v2

    .line 93
    check-cast v9, LEi/g0;

    .line 94
    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    invoke-interface {p1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_2

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-static {v9, v1}, Luj/m0;->k(LEi/g0;LSi/a;)Luj/e0;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    goto :goto_4

    .line 109
    :cond_3
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    const-string v2, "typeParameter"

    .line 113
    .line 114
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object v2, v1, LSi/a;->f:Ljava/util/Set;

    .line 118
    .line 119
    if-eqz v2, :cond_4

    .line 120
    .line 121
    invoke-static {v2, p0}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    :goto_2
    move-object v4, v2

    .line 126
    goto :goto_3

    .line 127
    :cond_4
    invoke-static {p0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    goto :goto_2

    .line 132
    :goto_3
    const/4 v3, 0x0

    .line 133
    const/16 v6, 0x2f

    .line 134
    .line 135
    const/4 v2, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    invoke-static/range {v1 .. v6}, LSi/a;->a(LSi/a;LSi/b;ZLjava/util/Set;Luj/H;I)LSi/a;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v0, v9, v2}, Luj/c0;->b(LEi/g0;LSi/a;)Luj/z;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iget-object v3, v0, Luj/c0;->a:LSi/f;

    .line 146
    .line 147
    invoke-virtual {v3, v9, v1, v0, v2}, LSi/f;->d(LEi/g0;LSi/a;Luj/c0;Luj/z;)Luj/d0;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    :goto_4
    invoke-interface {v9}, LEi/g0;->i()Luj/Y;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    new-instance v4, Lkotlin/Pair;

    .line 156
    .line 157
    invoke-direct {v4, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-interface {v7, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_5
    sget-object p1, Luj/a0;->b:Luj/a0$a;

    .line 173
    .line 174
    new-instance p1, Luj/Z;

    .line 175
    .line 176
    invoke-direct {p1, v7}, Luj/Z;-><init>(Ljava/util/Map;)V

    .line 177
    .line 178
    .line 179
    invoke-static {p1}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-interface {p0}, LEi/g0;->getUpperBounds()Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    const-string v2, "getUpperBounds(...)"

    .line 188
    .line 189
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, p1, p0, v1}, Luj/c0;->c(Luj/k0;Ljava/util/List;LSi/a;)Lci/i;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    iget-object p1, p0, Lci/i;->a:Lci/c;

    .line 197
    .line 198
    invoke-virtual {p1}, Lci/c;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-nez p1, :cond_7

    .line 203
    .line 204
    iget-object p1, p0, Lci/i;->a:Lci/c;

    .line 205
    .line 206
    iget p1, p1, Lci/c;->j:I

    .line 207
    .line 208
    const/4 v0, 0x1

    .line 209
    if-ne p1, v0, :cond_6

    .line 210
    .line 211
    invoke-static {p0}, Lbi/v;->y0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    check-cast p0, Luj/z;

    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 219
    .line 220
    const-string p1, "Should only be one computed upper bound if no need to intersect all bounds"

    .line 221
    .line 222
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw p0

    .line 226
    :cond_7
    invoke-virtual {v0, v1}, Luj/c0;->a(LSi/a;)Luj/o0;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    :goto_5
    return-object p0

    .line 231
    :pswitch_0
    check-cast p1, LEi/b;

    .line 232
    .line 233
    const-string p0, "it"

    .line 234
    .line 235
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-interface {p1}, LEi/a;->g()Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    check-cast v0, LEi/n0;

    .line 243
    .line 244
    invoke-interface {v0}, LEi/n0;->getIndex()I

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    check-cast p0, LEi/n0;

    .line 253
    .line 254
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    const-string p1, "getType(...)"

    .line 259
    .line 260
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    return-object p0

    .line 264
    nop

    .line 265
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
