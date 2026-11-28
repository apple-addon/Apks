.class public final LHi/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LHi/a0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/a0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LHi/a0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, "getKind(...)"

    .line 2
    .line 3
    iget-object v1, p0, LHi/a0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LHi/a0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LHi/a0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Lyi/y$a;

    .line 13
    .line 14
    invoke-virtual {v2}, Lyi/y$a;->b()LEi/e;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, LEi/h;->i()Luj/Y;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Luj/Y;->b()Ljava/util/Collection;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v3, "getSupertypes(...)"

    .line 27
    .line 28
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    check-cast p0, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Luj/z;

    .line 57
    .line 58
    new-instance v5, Lyi/e0;

    .line 59
    .line 60
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance v6, Lyi/s;

    .line 64
    .line 65
    move-object v7, v1

    .line 66
    check-cast v7, Lyi/y;

    .line 67
    .line 68
    invoke-direct {v6, v4, v2, v7}, Lyi/s;-><init>(Luj/z;Lyi/y$a;Lyi/y;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {v5, v4, v6}, Lyi/e0;-><init>(Luj/z;Loi/a;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {v2}, Lyi/y$a;->b()LEi/e;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    sget-object v1, LBi/m;->e:Ldj/f;

    .line 83
    .line 84
    sget-object v1, LBi/s$a;->a:Ldj/d;

    .line 85
    .line 86
    invoke-static {p0, v1}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_5

    .line 91
    .line 92
    sget-object v1, LBi/s$a;->b:Ldj/d;

    .line 93
    .line 94
    invoke-static {p0, v1}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_1

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-eqz p0, :cond_2

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_4

    .line 117
    .line 118
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lyi/e0;

    .line 123
    .line 124
    iget-object v1, v1, Lyi/e0;->a:Luj/z;

    .line 125
    .line 126
    invoke-static {v1}, Lgj/h;->c(Luj/z;)LEi/e;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-interface {v1}, LEi/e;->getKind()LEi/f;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sget-object v4, LEi/f;->INTERFACE:LEi/f;

    .line 138
    .line 139
    if-eq v1, v4, :cond_3

    .line 140
    .line 141
    sget-object v4, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 142
    .line 143
    if-ne v1, v4, :cond_5

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_4
    :goto_2
    new-instance p0, Lyi/e0;

    .line 147
    .line 148
    invoke-virtual {v2}, Lyi/y$a;->b()LEi/e;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-static {v0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, LBi/m;->e()Luj/H;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    sget-object v1, Lyi/t;->a:Lyi/t;

    .line 161
    .line 162
    invoke-direct {p0, v0, v1}, Lyi/e0;-><init>(Luj/z;Loi/a;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    :cond_5
    :goto_3
    invoke-static {v3}, LB3/h;->h(Ljava/util/ArrayList;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    return-object p0

    .line 173
    :pswitch_0
    move-object p0, v0

    .line 174
    new-instance v0, LHi/b0;

    .line 175
    .line 176
    move-object v4, v2

    .line 177
    check-cast v4, LHi/b0;

    .line 178
    .line 179
    move-object v2, v1

    .line 180
    iget-object v1, v4, LHi/b0;->g0:Ltj/l;

    .line 181
    .line 182
    move-object v3, v2

    .line 183
    check-cast v3, LEi/d;

    .line 184
    .line 185
    invoke-interface {v3}, LFi/a;->getAnnotations()LFi/g;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    invoke-interface {v3}, LEi/b;->getKind()LEi/b$a;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-static {v6, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object p0, v4, LHi/b0;->h0:LEi/f0;

    .line 197
    .line 198
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    const-string v2, "getSource(...)"

    .line 203
    .line 204
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    iget-object v2, v4, LHi/b0;->h0:LEi/f0;

    .line 208
    .line 209
    invoke-direct/range {v0 .. v7}, LHi/b0;-><init>(Ltj/l;LEi/f0;LEi/d;LHi/Z;LFi/g;LEi/b$a;LEi/b0;)V

    .line 210
    .line 211
    .line 212
    sget-object v1, LHi/b0;->k0:LHi/b0$a;

    .line 213
    .line 214
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    invoke-interface {p0}, LEi/f0;->r()LEi/e;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const/4 v2, 0x0

    .line 222
    if-nez v1, :cond_6

    .line 223
    .line 224
    move-object v1, v2

    .line 225
    goto :goto_4

    .line 226
    :cond_6
    invoke-interface {p0}, LEi/f0;->H()Luj/H;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-static {v1}, Luj/k0;->d(Luj/z;)Luj/k0;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    :goto_4
    if-nez v1, :cond_7

    .line 235
    .line 236
    move-object v0, v2

    .line 237
    goto :goto_6

    .line 238
    :cond_7
    invoke-interface {v3}, LEi/a;->L()LEi/X;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    if-eqz v5, :cond_8

    .line 243
    .line 244
    invoke-interface {v5, v1}, LEi/X;->b(Luj/k0;)LHi/f;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    :cond_8
    invoke-interface {v3}, LEi/a;->w0()Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    const-string v5, "getContextReceiverParameters(...)"

    .line 253
    .line 254
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    check-cast v3, Ljava/lang/Iterable;

    .line 258
    .line 259
    move-object v5, v3

    .line 260
    new-instance v3, Ljava/util/ArrayList;

    .line 261
    .line 262
    const/16 v6, 0xa

    .line 263
    .line 264
    invoke-static {v5, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    if-eqz v6, :cond_9

    .line 280
    .line 281
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    check-cast v6, LEi/X;

    .line 286
    .line 287
    invoke-interface {v6, v1}, LEi/X;->b(Luj/k0;)LHi/f;

    .line 288
    .line 289
    .line 290
    move-result-object v6

    .line 291
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_9
    invoke-interface {p0}, LEi/i;->n()Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v4}, LHi/D;->g()Ljava/util/List;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    iget-object v6, v4, LHi/D;->g:Luj/z;

    .line 304
    .line 305
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    sget-object v7, LEi/B;->FINAL:LEi/B;

    .line 309
    .line 310
    invoke-interface {p0}, LEi/A;->getVisibility()LEi/r;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    move-object v4, v1

    .line 315
    const/4 v1, 0x0

    .line 316
    invoke-virtual/range {v0 .. v8}, LHi/D;->Q0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)V

    .line 317
    .line 318
    .line 319
    :goto_6
    return-object v0

    .line 320
    nop

    .line 321
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
