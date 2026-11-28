.class public final LRi/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LRi/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LRi/l;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LRi/l;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    new-instance p0, Lyi/e0;

    .line 10
    .line 11
    check-cast v1, Lyi/p;

    .line 12
    .line 13
    invoke-virtual {v1}, Lyi/p;->r()LEi/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, LEi/a;->getReturnType()Luj/z;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, LBi/q;

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v2, v1, v3}, LBi/q;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, v0, v2}, Lyi/e0;-><init>(Luj/z;Loi/a;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast v1, Lsj/q;

    .line 35
    .line 36
    invoke-virtual {v1}, Lsj/q;->n()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-nez p0, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v1}, Lsj/q;->m()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, v1, Lsj/q;->c:Lsj/q$a;

    .line 48
    .line 49
    invoke-interface {v1}, Lsj/q$a;->e()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/Iterable;

    .line 54
    .line 55
    invoke-static {v0, v1}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast p0, Ljava/lang/Iterable;

    .line 60
    .line 61
    invoke-static {v0, p0}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    :goto_0
    return-object v0

    .line 66
    :pswitch_1
    check-cast v1, Lfj/q;

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    iget-object p0, v1, Lfj/q;->d:Lfj/w;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    new-instance v1, Lfj/w;

    .line 77
    .line 78
    invoke-direct {v1}, Lfj/w;-><init>()V

    .line 79
    .line 80
    .line 81
    const-class v2, Lfj/w;

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-static {v3}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    :cond_1
    :goto_1
    invoke-virtual {v3}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    const/4 v5, 0x1

    .line 96
    if-eqz v4, :cond_5

    .line 97
    .line 98
    invoke-virtual {v3}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Ljava/lang/reflect/Field;

    .line 103
    .line 104
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    and-int/lit8 v6, v6, 0x8

    .line 109
    .line 110
    if-nez v6, :cond_1

    .line 111
    .line 112
    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    instance-of v7, v6, Lri/a;

    .line 120
    .line 121
    if-eqz v7, :cond_2

    .line 122
    .line 123
    check-cast v6, Lri/a;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_2
    move-object v6, v0

    .line 127
    :goto_2
    if-nez v6, :cond_3

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_3
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    const-string v8, "getName(...)"

    .line 135
    .line 136
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string v9, "is"

    .line 140
    .line 141
    const/4 v10, 0x0

    .line 142
    invoke-static {v7, v9, v10}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 143
    .line 144
    .line 145
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 146
    .line 147
    invoke-virtual {v7, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    new-instance v11, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    const-string v12, "get"

    .line 158
    .line 159
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    invoke-static {v12, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-lez v8, :cond_4

    .line 174
    .line 175
    invoke-virtual {v12, v10}, Ljava/lang/String;->charAt(I)C

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    invoke-static {v8}, Ljava/lang/Character;->toUpperCase(C)C

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    invoke-virtual {v12, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    const-string v10, "substring(...)"

    .line 188
    .line 189
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    new-instance v10, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v12

    .line 207
    :cond_4
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    new-instance v8, Lkotlin/jvm/internal/x;

    .line 215
    .line 216
    invoke-direct {v8, v7, v9, v5}, Lkotlin/jvm/internal/x;-><init>(Lvi/f;Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    iget-object v5, v6, Lri/a;->a:Ljava/lang/Object;

    .line 220
    .line 221
    new-instance v6, Lfj/v;

    .line 222
    .line 223
    invoke-direct {v6, v5, v1}, Lfj/v;-><init>(Ljava/lang/Object;Lfj/w;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v1, v6}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    goto/16 :goto_1

    .line 230
    .line 231
    :cond_5
    sget p0, Lfj/q;->f:I

    .line 232
    .line 233
    invoke-interface {v1}, Lfj/s;->h()Ljava/util/Set;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    sget-object v0, LBi/s$a;->p:Ldj/c;

    .line 238
    .line 239
    sget-object v2, LBi/s$a;->q:Ldj/c;

    .line 240
    .line 241
    filled-new-array {v0, v2}, [Ldj/c;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, Ljava/lang/Iterable;

    .line 250
    .line 251
    invoke-static {p0, v0}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-interface {v1, p0}, Lfj/s;->l(Ljava/util/LinkedHashSet;)V

    .line 256
    .line 257
    .line 258
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 259
    .line 260
    iput-boolean v5, v1, Lfj/w;->a:Z

    .line 261
    .line 262
    new-instance p0, Lfj/q;

    .line 263
    .line 264
    invoke-direct {p0, v1}, Lfj/q;-><init>(Lfj/w;)V

    .line 265
    .line 266
    .line 267
    return-object p0

    .line 268
    :pswitch_2
    check-cast v1, LRi/n;

    .line 269
    .line 270
    iget-object p0, v1, LRi/n;->h:LUi/g;

    .line 271
    .line 272
    invoke-interface {p0}, LUi/y;->getTypeParameters()Ljava/util/ArrayList;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    new-instance v0, Ljava/util/ArrayList;

    .line 277
    .line 278
    const/16 v2, 0xa

    .line 279
    .line 280
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 285
    .line 286
    .line 287
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-eqz v2, :cond_7

    .line 296
    .line 297
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    check-cast v2, LUi/x;

    .line 302
    .line 303
    iget-object v3, v1, LRi/n;->k:LQi/i;

    .line 304
    .line 305
    iget-object v3, v3, LQi/i;->b:LQi/k;

    .line 306
    .line 307
    invoke-interface {v3, v2}, LQi/k;->a(LUi/x;)LEi/g0;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    if-eqz v3, :cond_6

    .line 312
    .line 313
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_6
    new-instance p0, Ljava/lang/AssertionError;

    .line 318
    .line 319
    new-instance v0, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    const-string v3, "Parameter "

    .line 322
    .line 323
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    const-string v2, " surely belongs to class "

    .line 330
    .line 331
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    iget-object v1, v1, LRi/n;->h:LUi/g;

    .line 335
    .line 336
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    const-string v1, ", so it must be resolved"

    .line 340
    .line 341
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    throw p0

    .line 352
    :cond_7
    return-object v0

    .line 353
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
