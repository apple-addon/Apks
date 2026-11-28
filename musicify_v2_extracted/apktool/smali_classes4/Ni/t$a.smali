.class public final LNi/t$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNi/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(LEi/a;LEi/a;)Z
    .locals 4

    .line 1
    const-string v0, "superDescriptor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "subDescriptor"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, LPi/e;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    instance-of v0, p0, LEi/v;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, p1

    .line 21
    check-cast v0, LPi/e;

    .line 22
    .line 23
    invoke-virtual {v0}, LHi/D;->g()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    check-cast p0, LEi/v;

    .line 31
    .line 32
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, LHi/X;->Y0()LEi/a0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "getValueParameters(...)"

    .line 48
    .line 49
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Ljava/lang/Iterable;

    .line 53
    .line 54
    invoke-interface {p0}, LEi/v;->a()LEi/v;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2}, LEi/a;->g()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast v2, Ljava/lang/Iterable;

    .line 66
    .line 67
    invoke-static {v0, v2}, Lbi/v;->U0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lkotlin/Pair;

    .line 86
    .line 87
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, LEi/n0;

    .line 92
    .line 93
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, LEi/n0;

    .line 98
    .line 99
    move-object v3, p1

    .line 100
    check-cast v3, LEi/v;

    .line 101
    .line 102
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v3, v2}, LNi/t$a;->b(LEi/v;LEi/n0;)LWi/q;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    instance-of v2, v2, LWi/q$c;

    .line 110
    .line 111
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p0, v1}, LNi/t$a;->b(LEi/v;LEi/n0;)LWi/q;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    instance-of v1, v1, LWi/q$c;

    .line 119
    .line 120
    if-eq v2, v1, :cond_1

    .line 121
    .line 122
    const/4 p0, 0x1

    .line 123
    return p0

    .line 124
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 125
    return p0
.end method

.method public static b(LEi/v;LEi/n0;)LWi/q;
    .locals 8

    .line 1
    const-string v0, "f"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "remove"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sget-object v1, LDj/c;->a:LDj/c;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const-string v3, "getValueParameters(...)"

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    const-string v5, "getType(...)"

    .line 27
    .line 28
    if-eqz v0, :cond_5

    .line 29
    .line 30
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-ne v0, v4, :cond_5

    .line 39
    .line 40
    invoke-static {p0}, Lkj/d;->k(LEi/b;)LEi/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, LEi/k;->d()LEi/k;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    instance-of v0, v0, LPi/c;

    .line 49
    .line 50
    if-nez v0, :cond_5

    .line 51
    .line 52
    invoke-static {p0}, LBi/m;->A(LEi/k;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_0

    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_0
    invoke-interface {p0}, LEi/v;->a()LEi/v;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v0}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, LEi/n0;

    .line 76
    .line 77
    invoke-interface {v0}, LEi/m0;->getType()Luj/z;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sget-object v6, LWi/D;->k:LWi/D;

    .line 85
    .line 86
    invoke-static {v0, v6, v1}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, LWi/q;

    .line 91
    .line 92
    instance-of v7, v0, LWi/q$c;

    .line 93
    .line 94
    if-eqz v7, :cond_1

    .line 95
    .line 96
    check-cast v0, LWi/q$c;

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    move-object v0, v2

    .line 100
    :goto_0
    if-eqz v0, :cond_2

    .line 101
    .line 102
    iget-object v0, v0, LWi/q$c;->i:Llj/c;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    move-object v0, v2

    .line 106
    :goto_1
    sget-object v7, Llj/c;->INT:Llj/c;

    .line 107
    .line 108
    if-eq v0, v7, :cond_3

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    invoke-static {p0}, LNi/g;->a(LEi/v;)LEi/v;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_4

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    invoke-interface {v0}, LEi/v;->a()LEi/v;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-interface {v7}, LEi/a;->g()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {v7}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    check-cast v7, LEi/n0;

    .line 134
    .line 135
    invoke-interface {v7}, LEi/m0;->getType()Luj/z;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-static {v7, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v7, v6, v1}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    check-cast v6, LWi/q;

    .line 147
    .line 148
    invoke-interface {v0}, LEi/k;->d()LEi/k;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    const-string v7, "getContainingDeclaration(...)"

    .line 153
    .line 154
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v0}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sget-object v7, LBi/s$a;->K:Ldj/c;

    .line 162
    .line 163
    iget-object v7, v7, Ldj/c;->a:Ldj/d;

    .line 164
    .line 165
    invoke-virtual {v0, v7}, Ldj/d;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_5

    .line 170
    .line 171
    instance-of v0, v6, LWi/q$b;

    .line 172
    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    check-cast v6, LWi/q$b;

    .line 176
    .line 177
    iget-object v0, v6, LWi/q$b;->i:Ljava/lang/String;

    .line 178
    .line 179
    const-string v6, "java/lang/Object"

    .line 180
    .line 181
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_5

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_5
    :goto_2
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eq v0, v4, :cond_6

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_6
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    instance-of v4, v0, LEi/e;

    .line 204
    .line 205
    if-eqz v4, :cond_7

    .line 206
    .line 207
    check-cast v0, LEi/e;

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_7
    move-object v0, v2

    .line 211
    :goto_3
    if-nez v0, :cond_8

    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_8
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-static {p0}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    check-cast p0, LEi/n0;

    .line 226
    .line 227
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-interface {p0}, Luj/Y;->d()LEi/h;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    instance-of v3, p0, LEi/e;

    .line 240
    .line 241
    if-eqz v3, :cond_9

    .line 242
    .line 243
    move-object v2, p0

    .line 244
    check-cast v2, LEi/e;

    .line 245
    .line 246
    :cond_9
    if-nez v2, :cond_a

    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_a
    invoke-static {v0}, LBi/m;->u(LEi/e;)LBi/p;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    if-eqz p0, :cond_b

    .line 254
    .line 255
    invoke-static {v0}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-static {v2}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {p0, v0}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result p0

    .line 267
    if-eqz p0, :cond_b

    .line 268
    .line 269
    :goto_4
    invoke-interface {p1}, LEi/m0;->getType()Luj/z;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-static {p0}, LD1/c;->t(Luj/z;)Luj/o0;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    sget-object p1, LWi/D;->k:LWi/D;

    .line 281
    .line 282
    invoke-static {p0, p1, v1}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    check-cast p0, LWi/q;

    .line 287
    .line 288
    return-object p0

    .line 289
    :cond_b
    :goto_5
    invoke-interface {p1}, LEi/m0;->getType()Luj/z;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    sget-object p1, LWi/D;->k:LWi/D;

    .line 297
    .line 298
    invoke-static {p0, p1, v1}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    check-cast p0, LWi/q;

    .line 303
    .line 304
    return-object p0
.end method
