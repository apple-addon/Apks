.class public final Lׅ/hy0;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/hy0;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/hy0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lׅ/hy0;->B:I

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "FragmentManager"

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const-string v5, "backEvent"

    .line 10
    .line 11
    iget-object v6, p0, Lׅ/hy0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast p1, Ljava/util/Map$Entry;

    .line 17
    .line 18
    const-string v0, "entry"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast v6, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroid/view/View;

    .line 30
    .line 31
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 32
    .line 33
    invoke-static {p1}, Lׅ/a72;->Х(Landroid/view/View;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {v6, p1}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :pswitch_0
    check-cast p1, Lׅ/ac;

    .line 47
    .line 48
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast v6, Lׅ/py0;

    .line 52
    .line 53
    iget-object v0, v6, Lׅ/py0;->А:Lׅ/k60;

    .line 54
    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    iget-object v0, v6, Lׅ/py0;->B:Lkotlin/collections/ArrayDeque;

    .line 58
    .line 59
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->getSize()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    invoke-virtual {v0, v5}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_1

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    move-object v6, v5

    .line 78
    check-cast v6, Lׅ/k60;

    .line 79
    .line 80
    iget-boolean v6, v6, Lׅ/k60;->В:Z

    .line 81
    .line 82
    if-eqz v6, :cond_0

    .line 83
    .line 84
    move-object v4, v5

    .line 85
    :cond_1
    move-object v0, v4

    .line 86
    check-cast v0, Lׅ/k60;

    .line 87
    .line 88
    :cond_2
    if-eqz v0, :cond_8

    .line 89
    .line 90
    iget-object v0, v0, Lׅ/k60;->A:Landroidx/fragment/app/A;

    .line 91
    .line 92
    const/4 v4, 0x2

    .line 93
    invoke-static {v4}, Landroidx/fragment/app/A;->l(I)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_3

    .line 98
    .line 99
    new-instance v5, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v6, "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager "

    .line 102
    .line 103
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-static {v3, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    :cond_3
    iget-object v5, v0, Landroidx/fragment/app/A;->x:Lׅ/bc;

    .line 117
    .line 118
    if-eqz v5, :cond_8

    .line 119
    .line 120
    new-instance v5, Ljava/util/ArrayList;

    .line 121
    .line 122
    iget-object v6, v0, Landroidx/fragment/app/A;->x:Lׅ/bc;

    .line 123
    .line 124
    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 129
    .line 130
    .line 131
    const/4 v6, 0x1

    .line 132
    invoke-virtual {v0, v5, v2, v6}, Landroidx/fragment/app/A;->Х(Ljava/util/ArrayList;II)Ljava/util/HashSet;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    :cond_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    if-eqz v6, :cond_7

    .line 145
    .line 146
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    check-cast v6, Lׅ/ts;

    .line 151
    .line 152
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    invoke-static {v4}, Landroidx/fragment/app/A;->l(I)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-eqz v7, :cond_5

    .line 160
    .line 161
    new-instance v7, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v8, "SpecialEffectsController: Processing Progress "

    .line 164
    .line 165
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget v8, p1, Lׅ/ac;->А:F

    .line 169
    .line 170
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-static {v3, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    :cond_5
    iget-object v7, v6, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 181
    .line 182
    new-instance v8, Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 188
    .line 189
    .line 190
    move-result v9

    .line 191
    const/4 v10, 0x0

    .line 192
    :goto_0
    if-ge v10, v9, :cond_6

    .line 193
    .line 194
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    add-int/lit8 v10, v10, 0x1

    .line 199
    .line 200
    check-cast v11, Lׅ/gw1;

    .line 201
    .line 202
    iget-object v11, v11, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-static {v8, v11}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_6
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    const/4 v9, 0x0

    .line 221
    :goto_1
    if-ge v9, v8, :cond_4

    .line 222
    .line 223
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    check-cast v10, Lׅ/fw1;

    .line 228
    .line 229
    iget-object v11, v6, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 230
    .line 231
    invoke-virtual {v10, p1, v11}, Lׅ/fw1;->A(Lׅ/ac;Landroid/view/ViewGroup;)V

    .line 232
    .line 233
    .line 234
    add-int/lit8 v9, v9, 0x1

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_7
    iget-object p1, v0, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    :goto_2
    if-ge v2, v0, :cond_8

    .line 244
    .line 245
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    add-int/lit8 v2, v2, 0x1

    .line 250
    .line 251
    check-cast v3, Lׅ/o60;

    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_8
    return-object v1

    .line 258
    :pswitch_1
    check-cast p1, Lׅ/ac;

    .line 259
    .line 260
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    check-cast v6, Lׅ/py0;

    .line 264
    .line 265
    iget-object p1, v6, Lׅ/py0;->B:Lkotlin/collections/ArrayDeque;

    .line 266
    .line 267
    invoke-virtual {p1}, Lkotlin/collections/ArrayDeque;->getSize()I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    invoke-virtual {p1, v0}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    :cond_9
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_a

    .line 280
    .line 281
    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    move-object v5, v0

    .line 286
    check-cast v5, Lׅ/k60;

    .line 287
    .line 288
    iget-boolean v5, v5, Lׅ/k60;->В:Z

    .line 289
    .line 290
    if-eqz v5, :cond_9

    .line 291
    .line 292
    move-object v4, v0

    .line 293
    :cond_a
    check-cast v4, Lׅ/k60;

    .line 294
    .line 295
    iput-object v4, v6, Lׅ/py0;->А:Lׅ/k60;

    .line 296
    .line 297
    if-eqz v4, :cond_c

    .line 298
    .line 299
    iget-object p1, v4, Lׅ/k60;->A:Landroidx/fragment/app/A;

    .line 300
    .line 301
    const/4 v0, 0x3

    .line 302
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    if-eqz v0, :cond_b

    .line 307
    .line 308
    new-instance v0, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    const-string v4, "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager "

    .line 311
    .line 312
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 323
    .line 324
    .line 325
    :cond_b
    invoke-virtual {p1}, Landroidx/fragment/app/A;->C()V

    .line 326
    .line 327
    .line 328
    new-instance v0, Lׅ/r60;

    .line 329
    .line 330
    invoke-direct {v0, p1}, Lׅ/r60;-><init>(Landroidx/fragment/app/A;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {p1, v0, v2}, Landroidx/fragment/app/A;->С(Lׅ/p60;Z)V

    .line 334
    .line 335
    .line 336
    :cond_c
    return-object v1

    .line 337
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
