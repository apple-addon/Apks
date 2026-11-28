.class public final Lru/rustore/sdk/pay/internal/gh;
.super Lׅ/s72;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/internal/gh$a;
    }
.end annotation


# static fields
.field public static final h:Ljava/util/Set;


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;

.field public final b:Lkotlin/Lazy;

.field public final c:Ljava/util/ArrayList;

.field public final d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final e:Lru/rustore/sdk/reactive/subject/StateSubject;

.field public final f:Lru/rustore/sdk/reactive/subject/MutableSubject;

.field public final g:Lru/rustore/sdk/reactive/subject/Subject;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Lru/rustore/sdk/pay/internal/ue;

    .line 3
    .line 4
    sget-object v1, Lru/rustore/sdk/pay/internal/ue;->b:Lru/rustore/sdk/pay/internal/ue;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lru/rustore/sdk/pay/internal/ue;->c:Lru/rustore/sdk/pay/internal/ue;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    invoke-static {v0}, Lkotlin/collections/SetsKt;->В([Ljava/lang/Object;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 14

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 11
    .line 12
    new-instance v3, Lru/rustore/sdk/pay/internal/vh;

    .line 13
    .line 14
    invoke-direct {v3, p0}, Lru/rustore/sdk/pay/internal/vh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v3}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iput-object v3, p0, Lru/rustore/sdk/pay/internal/gh;->b:Lkotlin/Lazy;

    .line 22
    .line 23
    new-instance v4, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v4, p0, Lru/rustore/sdk/pay/internal/gh;->c:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v5, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 31
    .line 32
    sget-object v6, Lru/rustore/sdk/pay/internal/fh$c;->a:Lru/rustore/sdk/pay/internal/fh$c;

    .line 33
    .line 34
    invoke-direct {v5, v6}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iput-object v5, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 38
    .line 39
    invoke-static {v5}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asStateSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/StateSubject;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    iput-object v5, p0, Lru/rustore/sdk/pay/internal/gh;->e:Lru/rustore/sdk/reactive/subject/StateSubject;

    .line 44
    .line 45
    new-instance v5, Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 46
    .line 47
    const/4 v6, 0x3

    .line 48
    const/4 v7, 0x0

    .line 49
    invoke-direct {v5, v7, v7, v6, v2}, Lru/rustore/sdk/reactive/subject/MutableSubject;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 50
    .line 51
    .line 52
    iput-object v5, p0, Lru/rustore/sdk/pay/internal/gh;->f:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 53
    .line 54
    invoke-static {v5}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    iput-object v5, p0, Lru/rustore/sdk/pay/internal/gh;->g:Lru/rustore/sdk/reactive/subject/Subject;

    .line 59
    .line 60
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 61
    .line 62
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Lru/rustore/sdk/pay/internal/h7;

    .line 67
    .line 68
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 69
    .line 70
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 71
    .line 72
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 73
    .line 74
    instance-of v6, v5, Lru/rustore/sdk/pay/internal/j$a;

    .line 75
    .line 76
    if-eqz v6, :cond_0

    .line 77
    .line 78
    check-cast v5, Lru/rustore/sdk/pay/internal/j$a;

    .line 79
    .line 80
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->t2:Lkotlin/Lazy;

    .line 81
    .line 82
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Lru/rustore/sdk/pay/internal/j5;

    .line 87
    .line 88
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/j$a;->a:Lru/rustore/sdk/pay/model/PackageName;

    .line 89
    .line 90
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    const-string v7, "packageName"

    .line 104
    .line 105
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/j5;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 109
    .line 110
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iget-object v7, v6, Lru/rustore/sdk/pay/internal/e1;->a:Lru/rustore/sdk/pay/internal/h9;

    .line 114
    .line 115
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/h9;->a:Lru/rustore/sdk/pay/internal/a1;

    .line 119
    .line 120
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget-object v9, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 124
    .line 125
    new-instance v10, Lru/rustore/sdk/pay/internal/z0;

    .line 126
    .line 127
    invoke-direct {v10, v5, v3}, Lru/rustore/sdk/pay/internal/z0;-><init>(Lru/rustore/sdk/pay/model/PackageName;Z)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v9, v10}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 135
    .line 136
    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    invoke-static {v3, v9}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    new-instance v9, Lru/rustore/sdk/pay/internal/y0;

    .line 145
    .line 146
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/a1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 147
    .line 148
    invoke-direct {v9, v8}, Lru/rustore/sdk/pay/internal/y0;-><init>(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v3, v9}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    new-instance v8, Lru/rustore/sdk/pay/internal/g9;

    .line 156
    .line 157
    invoke-direct {v8, v7}, Lru/rustore/sdk/pay/internal/g9;-><init>(Lru/rustore/sdk/pay/internal/h9;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v3, v8}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    new-instance v7, Lru/rustore/sdk/pay/internal/c1;

    .line 165
    .line 166
    invoke-direct {v7, v6}, Lru/rustore/sdk/pay/internal/c1;-><init>(Lru/rustore/sdk/pay/internal/e1;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    new-instance v7, Lru/rustore/sdk/pay/internal/d1;

    .line 174
    .line 175
    invoke-direct {v7, v6}, Lru/rustore/sdk/pay/internal/d1;-><init>(Lru/rustore/sdk/pay/internal/e1;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    new-instance v6, Lru/rustore/sdk/pay/internal/oh;

    .line 183
    .line 184
    invoke-direct {v6, p0}, Lru/rustore/sdk/pay/internal/oh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v3, v6}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    new-instance v5, Lru/rustore/sdk/pay/internal/ph;

    .line 200
    .line 201
    invoke-direct {v5, p0}, Lru/rustore/sdk/pay/internal/ph;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 202
    .line 203
    .line 204
    new-instance v6, Lru/rustore/sdk/pay/internal/qh;

    .line 205
    .line 206
    invoke-direct {v6, p0}, Lru/rustore/sdk/pay/internal/qh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 207
    .line 208
    .line 209
    invoke-static {v3, v6, v5}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    goto/16 :goto_1

    .line 217
    .line 218
    :cond_0
    instance-of v6, v5, Lru/rustore/sdk/pay/internal/j$b;

    .line 219
    .line 220
    if-eqz v6, :cond_3

    .line 221
    .line 222
    check-cast v5, Lru/rustore/sdk/pay/internal/j$b;

    .line 223
    .line 224
    iget-object v6, v5, Lru/rustore/sdk/pay/internal/j$b;->b:Lru/rustore/sdk/pay/internal/p;

    .line 225
    .line 226
    instance-of v7, v6, Lru/rustore/sdk/pay/internal/p$a;

    .line 227
    .line 228
    if-eqz v7, :cond_1

    .line 229
    .line 230
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/hp;->g2:Lkotlin/Lazy;

    .line 231
    .line 232
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    check-cast v7, Lru/rustore/sdk/pay/internal/zd;

    .line 237
    .line 238
    iget-object v8, v5, Lru/rustore/sdk/pay/internal/j$b;->a:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 239
    .line 240
    check-cast v6, Lru/rustore/sdk/pay/internal/p$a;

    .line 241
    .line 242
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    check-cast v3, Ljava/lang/Boolean;

    .line 247
    .line 248
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    invoke-virtual {v7, v8, v6, v3}, Lru/rustore/sdk/pay/internal/zd;->a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p$a;Z)Lru/rustore/sdk/reactive/single/Single;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    goto :goto_0

    .line 257
    :cond_1
    instance-of v6, v6, Lru/rustore/sdk/pay/internal/o;

    .line 258
    .line 259
    if-eqz v6, :cond_2

    .line 260
    .line 261
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->j2:Lkotlin/Lazy;

    .line 262
    .line 263
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    check-cast v6, Lru/rustore/sdk/pay/internal/ys;

    .line 268
    .line 269
    iget-object v7, v5, Lru/rustore/sdk/pay/internal/j$b;->a:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 270
    .line 271
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    check-cast v3, Ljava/lang/Boolean;

    .line 276
    .line 277
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 282
    .line 283
    .line 284
    const-string v8, "params"

    .line 285
    .line 286
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    iget-object v8, v6, Lru/rustore/sdk/pay/internal/ys;->a:Lru/rustore/sdk/pay/internal/ks;

    .line 290
    .line 291
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    iget-object v9, v8, Lru/rustore/sdk/pay/internal/ks;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 295
    .line 296
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    sget-object v10, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 300
    .line 301
    new-instance v11, Lru/rustore/sdk/pay/internal/qs;

    .line 302
    .line 303
    invoke-direct {v11, v9, v7, v3}, Lru/rustore/sdk/pay/internal/qs;-><init>(Lru/rustore/sdk/pay/internal/rs;Lru/rustore/sdk/pay/model/ProductPurchaseParams;Z)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v10, v11}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    sget-object v7, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 311
    .line 312
    invoke-virtual {v7}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    new-instance v7, Lru/rustore/sdk/pay/internal/ns;

    .line 321
    .line 322
    iget-object v9, v9, Lru/rustore/sdk/pay/internal/rs;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 323
    .line 324
    invoke-direct {v7, v9}, Lru/rustore/sdk/pay/internal/ns;-><init>(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    new-instance v7, Lru/rustore/sdk/pay/internal/js;

    .line 332
    .line 333
    invoke-direct {v7, v8}, Lru/rustore/sdk/pay/internal/js;-><init>(Lru/rustore/sdk/pay/internal/ks;)V

    .line 334
    .line 335
    .line 336
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    new-instance v7, Lru/rustore/sdk/pay/internal/us;

    .line 341
    .line 342
    invoke-direct {v7, v6}, Lru/rustore/sdk/pay/internal/us;-><init>(Lru/rustore/sdk/pay/internal/ys;)V

    .line 343
    .line 344
    .line 345
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    new-instance v7, Lru/rustore/sdk/pay/internal/vs;

    .line 350
    .line 351
    invoke-direct {v7, v6}, Lru/rustore/sdk/pay/internal/vs;-><init>(Lru/rustore/sdk/pay/internal/ys;)V

    .line 352
    .line 353
    .line 354
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    new-instance v7, Lru/rustore/sdk/pay/internal/ws;

    .line 359
    .line 360
    invoke-direct {v7, v6}, Lru/rustore/sdk/pay/internal/ws;-><init>(Lru/rustore/sdk/pay/internal/ys;)V

    .line 361
    .line 362
    .line 363
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    new-instance v7, Lru/rustore/sdk/pay/internal/xs;

    .line 368
    .line 369
    invoke-direct {v7, v6}, Lru/rustore/sdk/pay/internal/xs;-><init>(Lru/rustore/sdk/pay/internal/ys;)V

    .line 370
    .line 371
    .line 372
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/single/SingleMapErrorKt;->mapError(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    :goto_0
    new-instance v6, Lru/rustore/sdk/pay/internal/sh;

    .line 377
    .line 378
    invoke-direct {v6, p0, v5}, Lru/rustore/sdk/pay/internal/sh;-><init>(Lru/rustore/sdk/pay/internal/gh;Lru/rustore/sdk/pay/internal/j$b;)V

    .line 379
    .line 380
    .line 381
    invoke-static {v3, v6}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 386
    .line 387
    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 388
    .line 389
    .line 390
    move-result-object v5

    .line 391
    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    new-instance v5, Lru/rustore/sdk/pay/internal/th;

    .line 396
    .line 397
    invoke-direct {v5, p0}, Lru/rustore/sdk/pay/internal/th;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 398
    .line 399
    .line 400
    new-instance v6, Lru/rustore/sdk/pay/internal/uh;

    .line 401
    .line 402
    invoke-direct {v6, p0}, Lru/rustore/sdk/pay/internal/uh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 403
    .line 404
    .line 405
    invoke-static {v3, v6, v5}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    goto :goto_1

    .line 413
    :cond_2
    new-instance v0, Lׅ/zm;

    .line 414
    .line 415
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 416
    .line 417
    .line 418
    throw v0

    .line 419
    :cond_3
    instance-of v3, v5, Lru/rustore/sdk/pay/internal/j$c;

    .line 420
    .line 421
    if-eqz v3, :cond_4

    .line 422
    .line 423
    new-instance v3, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 424
    .line 425
    const-string v5, "Update subscription is not supported on purchase creation screen yet"

    .line 426
    .line 427
    invoke-direct {v3, v5, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 428
    .line 429
    .line 430
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 431
    .line 432
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    check-cast v5, Lru/rustore/sdk/pay/internal/r9;

    .line 437
    .line 438
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 439
    .line 440
    .line 441
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 442
    .line 443
    invoke-static {v5, v3}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {p0, v3}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/lang/Throwable;)V

    .line 447
    .line 448
    .line 449
    goto :goto_1

    .line 450
    :cond_4
    new-instance v3, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 451
    .line 452
    const-string v5, "No active purchase found on purchase creation screen"

    .line 453
    .line 454
    invoke-direct {v3, v5, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 455
    .line 456
    .line 457
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 458
    .line 459
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    check-cast v5, Lru/rustore/sdk/pay/internal/r9;

    .line 464
    .line 465
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 466
    .line 467
    .line 468
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 469
    .line 470
    invoke-static {v5, v3}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {p0, v3}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/lang/Throwable;)V

    .line 474
    .line 475
    .line 476
    :goto_1
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->o2:Lkotlin/Lazy;

    .line 477
    .line 478
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    check-cast v3, Lru/rustore/sdk/pay/internal/h6;

    .line 483
    .line 484
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 485
    .line 486
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 487
    .line 488
    const/4 v5, 0x1

    .line 489
    invoke-static {v3, v2, v5, v2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    sget-object v6, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 494
    .line 495
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 496
    .line 497
    .line 498
    move-result-object v7

    .line 499
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 504
    .line 505
    .line 506
    move-result-object v7

    .line 507
    invoke-static {v3, v7, v2, v1, v2}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 508
    .line 509
    .line 510
    move-result-object v8

    .line 511
    new-instance v9, Lru/rustore/sdk/pay/internal/wh;

    .line 512
    .line 513
    invoke-direct {v9, p0}, Lru/rustore/sdk/pay/internal/wh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 514
    .line 515
    .line 516
    new-instance v11, Lru/rustore/sdk/pay/internal/xh;

    .line 517
    .line 518
    invoke-direct {v11, p0}, Lru/rustore/sdk/pay/internal/xh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 519
    .line 520
    .line 521
    const/4 v12, 0x2

    .line 522
    const/4 v13, 0x0

    .line 523
    const/4 v10, 0x0

    .line 524
    invoke-static/range {v8 .. v13}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 532
    .line 533
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    check-cast v3, Lru/rustore/sdk/pay/internal/t8;

    .line 538
    .line 539
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 540
    .line 541
    invoke-static {v3, v2, v5, v2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 546
    .line 547
    .line 548
    move-result-object v7

    .line 549
    invoke-static {v3, v7}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 550
    .line 551
    .line 552
    move-result-object v3

    .line 553
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 554
    .line 555
    .line 556
    move-result-object v7

    .line 557
    invoke-static {v3, v7, v2, v1, v2}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 558
    .line 559
    .line 560
    move-result-object v8

    .line 561
    new-instance v11, Lru/rustore/sdk/pay/internal/zh;

    .line 562
    .line 563
    invoke-direct {v11, p0}, Lru/rustore/sdk/pay/internal/zh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 564
    .line 565
    .line 566
    const/4 v12, 0x3

    .line 567
    const/4 v9, 0x0

    .line 568
    invoke-static/range {v8 .. v13}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->q2:Lkotlin/Lazy;

    .line 576
    .line 577
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    check-cast v0, Lru/rustore/sdk/pay/internal/cb;

    .line 582
    .line 583
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/cb;->b:Lru/rustore/sdk/pay/internal/y3;

    .line 584
    .line 585
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 586
    .line 587
    invoke-static {v0, v2, v5, v2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 592
    .line 593
    .line 594
    move-result-object v3

    .line 595
    invoke-static {v0, v3}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    invoke-static {v0, v3, v2, v1, v2}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 604
    .line 605
    .line 606
    move-result-object v5

    .line 607
    new-instance v8, Lru/rustore/sdk/pay/internal/yh;

    .line 608
    .line 609
    invoke-direct {v8, p0}, Lru/rustore/sdk/pay/internal/yh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 610
    .line 611
    .line 612
    const/4 v9, 0x3

    .line 613
    const/4 v6, 0x0

    .line 614
    const/4 v7, 0x0

    .line 615
    invoke-static/range {v5 .. v10}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    return-void

    .line 623
    :cond_5
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 624
    .line 625
    const-string v3, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 626
    .line 627
    invoke-direct {v0, v3, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 628
    .line 629
    .line 630
    throw v0
.end method

.method public static a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)Ljava/util/ArrayList;
    .locals 5

    .line 355
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 356
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 357
    check-cast v1, Lru/rustore/sdk/pay/internal/ct;

    .line 358
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 359
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    iget-boolean v1, v1, Lru/rustore/sdk/pay/internal/ct;->c:Z

    .line 360
    const-string v4, "paymentMethod"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lru/rustore/sdk/pay/internal/ct;

    invoke-direct {v4, v3, v2, v1}, Lru/rustore/sdk/pay/internal/ct;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 361
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/gh;Ljava/lang/Throwable;)V
    .locals 4

    .line 291
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 292
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 293
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lru/rustore/sdk/pay/internal/fh$a;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 294
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_2

    .line 295
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_2

    :cond_2
    move-object v1, v2

    :goto_2
    if-eqz v0, :cond_3

    .line 296
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_3

    :cond_3
    move-object v3, v2

    :goto_3
    if-eqz v0, :cond_4

    .line 297
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 298
    :cond_4
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {v0, v1, v3, v2, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 299
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 300
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 301
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/eh;

    .line 302
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 p1, 0x0

    .line 304
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;
    .locals 6

    .line 120
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->b:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 121
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 122
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->K1:Lkotlin/Lazy;

    .line 123
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/u3;

    .line 124
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    .line 125
    sget-object p1, Lru/rustore/sdk/pay/internal/t3$c$b;->a:Lru/rustore/sdk/pay/internal/t3$c$b;

    return-object p1

    .line 126
    :cond_0
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/q5;->b:Lru/rustore/sdk/pay/internal/n3;

    .line 127
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/n3$d;

    if-eqz v0, :cond_1

    check-cast p1, Lru/rustore/sdk/pay/internal/n3$d;

    .line 128
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$d;

    .line 129
    iget v1, p1, Lru/rustore/sdk/pay/internal/n3$d;->a:I

    .line 130
    iget v2, p1, Lru/rustore/sdk/pay/internal/n3$d;->b:I

    .line 131
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$d;->c:I

    .line 132
    invoke-direct {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/t3$d;-><init>(III)V

    return-object v0

    .line 133
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/n3$a;

    if-eqz v0, :cond_2

    check-cast p1, Lru/rustore/sdk/pay/internal/n3$a;

    .line 134
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$a;

    .line 135
    iget v1, p1, Lru/rustore/sdk/pay/internal/n3$a;->a:I

    .line 136
    iget v2, p1, Lru/rustore/sdk/pay/internal/n3$a;->b:I

    .line 137
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$a;->c:I

    .line 138
    invoke-direct {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/t3$a;-><init>(III)V

    return-object v0

    .line 139
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/n3$e;

    const/4 v1, 0x4

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v0, :cond_8

    check-cast p1, Lru/rustore/sdk/pay/internal/n3$e;

    .line 140
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/n3$e;->d:Lru/rustore/sdk/pay/internal/q3;

    .line 141
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_7

    if-eq v0, v4, :cond_6

    if-eq v0, v3, :cond_5

    if-eq v0, v2, :cond_4

    if-ne v0, v1, :cond_3

    .line 142
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$a;

    .line 143
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$e;->c:I

    .line 144
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/t3$c$a;-><init>(I)V

    return-object v0

    .line 145
    :cond_3
    new-instance p1, Lׅ/zm;

    .line 146
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 147
    throw p1

    .line 148
    :cond_4
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$f;

    .line 149
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$e;->c:I

    .line 150
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/t3$c$f;-><init>(I)V

    return-object v0

    .line 151
    :cond_5
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 152
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$e;->c:I

    .line 153
    invoke-direct {v0, v4, v5, p1}, Lru/rustore/sdk/pay/internal/t3$c$d;-><init>(ZZI)V

    return-object v0

    .line 154
    :cond_6
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 155
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$e;->c:I

    .line 156
    invoke-direct {v0, v4, v5, p1}, Lru/rustore/sdk/pay/internal/t3$c$c;-><init>(ZZI)V

    return-object v0

    .line 157
    :cond_7
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 158
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$e;->c:I

    .line 159
    invoke-direct {v0, v4, v5, p1}, Lru/rustore/sdk/pay/internal/t3$c$e;-><init>(ZZI)V

    return-object v0

    .line 160
    :cond_8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/n3$b;

    if-eqz v0, :cond_e

    check-cast p1, Lru/rustore/sdk/pay/internal/n3$b;

    .line 161
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/n3$b;->d:Lru/rustore/sdk/pay/internal/q3;

    .line 162
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_d

    if-eq v0, v4, :cond_c

    if-eq v0, v3, :cond_b

    if-eq v0, v2, :cond_a

    if-ne v0, v1, :cond_9

    .line 163
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$a;

    .line 164
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$b;->c:I

    .line 165
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/t3$c$a;-><init>(I)V

    return-object v0

    .line 166
    :cond_9
    new-instance p1, Lׅ/zm;

    .line 167
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 168
    throw p1

    .line 169
    :cond_a
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$f;

    .line 170
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$b;->c:I

    .line 171
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/t3$c$f;-><init>(I)V

    return-object v0

    .line 172
    :cond_b
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 173
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$b;->c:I

    .line 174
    invoke-direct {v0, v5, v5, p1}, Lru/rustore/sdk/pay/internal/t3$c$d;-><init>(ZZI)V

    return-object v0

    .line 175
    :cond_c
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 176
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$b;->c:I

    .line 177
    invoke-direct {v0, v5, v5, p1}, Lru/rustore/sdk/pay/internal/t3$c$c;-><init>(ZZI)V

    return-object v0

    .line 178
    :cond_d
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 179
    iget p1, p1, Lru/rustore/sdk/pay/internal/n3$b;->c:I

    .line 180
    invoke-direct {v0, v5, v5, p1}, Lru/rustore/sdk/pay/internal/t3$c$e;-><init>(ZZI)V

    return-object v0

    .line 181
    :cond_e
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/n3$c;

    if-eqz p1, :cond_f

    sget-object p1, Lru/rustore/sdk/pay/internal/t3$c$b;->a:Lru/rustore/sdk/pay/internal/t3$c$b;

    return-object p1

    :cond_f
    new-instance p1, Lׅ/zm;

    .line 182
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 183
    throw p1

    .line 184
    :cond_10
    sget-object p1, Lru/rustore/sdk/pay/internal/t3$c$b;->a:Lru/rustore/sdk/pay/internal/t3$c$b;

    return-object p1
.end method

.method public final a()V
    .locals 4

    .line 104
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 105
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->y3:Lkotlin/Lazy;

    .line 106
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/b9;

    .line 107
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/b9;->a()Lru/rustore/sdk/pay/model/Url;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 108
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 109
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 110
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/eh;

    .line 111
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v1, v0}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/Url;)V

    return-void

    .line 113
    :cond_0
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    const-string v1, "Auth url is null on purchase creation screen"

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 114
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 115
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 116
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/r9;

    .line 117
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 119
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 11

    .line 305
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/et;

    if-eqz v0, :cond_0

    .line 306
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 307
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 308
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/eh;

    .line 309
    move-object v1, p1

    check-cast v1, Lru/rustore/sdk/pay/internal/et;

    .line 310
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/et;->a:Lru/rustore/sdk/pay/model/Url;

    .line 311
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    const-string v2, "url"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 313
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/Url;)V

    return-void

    .line 314
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/vo;

    const/4 v10, 0x0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    .line 315
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 316
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 317
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/eh;

    .line 318
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/vo;

    .line 319
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/vo;->a:Lru/rustore/sdk/pay/model/Url;

    .line 320
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    const-string v3, "securityCheckUrl"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    new-instance v4, Lru/rustore/sdk/pay/internal/to;

    invoke-direct {v4}, Lru/rustore/sdk/pay/internal/to;-><init>()V

    .line 324
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    new-array v1, v1, [Lkotlin/Pair;

    aput-object v5, v1, v10

    invoke-static {v1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 326
    new-instance v1, Lru/rustore/sdk/pay/internal/hn;

    invoke-direct {v1, v0, v4}, Lru/rustore/sdk/pay/internal/hn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/to;)V

    invoke-virtual {v0, v4, v1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 327
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 328
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 329
    check-cast v0, Lru/rustore/sdk/pay/internal/fh;

    .line 330
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/fh$b;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    check-cast v0, Lru/rustore/sdk/pay/internal/fh$b;

    .line 331
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    goto :goto_1

    .line 332
    :cond_2
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/fh$d;

    if-eqz v2, :cond_3

    check-cast v0, Lru/rustore/sdk/pay/internal/fh$d;

    .line 333
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    goto :goto_1

    .line 334
    :cond_3
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/fh$a;

    if-eqz v2, :cond_4

    goto :goto_0

    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$c;

    :goto_0
    if-eqz v1, :cond_d

    move-object v0, v3

    :goto_1
    if-eqz v0, :cond_5

    .line 335
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    move-object v2, v1

    goto :goto_2

    :cond_5
    move-object v2, v3

    :goto_2
    if-eqz v0, :cond_6

    .line 336
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v4, v1

    goto :goto_3

    :cond_6
    move-object v4, v3

    :goto_3
    if-eqz v0, :cond_7

    .line 337
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    goto :goto_4

    :cond_7
    move-object v1, v3

    :goto_4
    if-eqz v0, :cond_8

    .line 338
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v5, :cond_8

    .line 339
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v5

    goto :goto_5

    :cond_8
    move-object v5, v3

    :goto_5
    if-eqz v0, :cond_9

    .line 340
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    goto :goto_6

    :cond_9
    move-object v6, v3

    :goto_6
    if-eqz v0, :cond_a

    .line 341
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_7

    :cond_a
    move-object v7, v3

    :goto_7
    if-eqz v0, :cond_b

    .line 342
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    goto :goto_8

    :cond_b
    move-object v8, v3

    :goto_8
    if-eqz v0, :cond_c

    .line 343
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 344
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    .line 345
    :cond_c
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$b$b;

    move-object v9, v7

    move-object v7, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, p1

    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 346
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 347
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 348
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/eh;

    .line 349
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 350
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 351
    invoke-virtual {v1, v0, v10}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 352
    :cond_d
    new-instance v0, Lׅ/zm;

    .line 353
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 354
    throw v0
.end method

.method public final a(Lru/rustore/sdk/pay/internal/qb;)V
    .locals 11

    const-string v0, "method"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$d;

    if-eqz v0, :cond_4

    .line 186
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 187
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 188
    check-cast p1, Lru/rustore/sdk/pay/internal/fh;

    .line 189
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    check-cast p1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 190
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 191
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$b;->l:Lru/rustore/sdk/pay/internal/ue;

    .line 192
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 193
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$d;

    if-eqz v0, :cond_1

    check-cast p1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 194
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 195
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$d;->l:Lru/rustore/sdk/pay/internal/ue;

    .line 196
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    :goto_0
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/rd;

    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/ue;

    .line 198
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 199
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 200
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lru/rustore/sdk/pay/internal/sf;

    .line 201
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 202
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v3

    .line 203
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 204
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 205
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    const-string v6, "analyticsProductType"

    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "invoiceId"

    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "purchaseId"

    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    new-instance v8, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v8}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 208
    iget-object v9, v2, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v9}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v9

    .line 209
    invoke-virtual {v8, v9}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 210
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 211
    const-string v9, "rustore_payment"

    invoke-static {v8, v9, v3, v4, v6}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 212
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v7, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    invoke-virtual {v8}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v3

    .line 214
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v4, "PaySheetPaymentPSPCardsClick"

    invoke-virtual {v2, v4, v3}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 215
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 216
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 217
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lru/rustore/sdk/pay/internal/eh;

    .line 218
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 219
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    const-string v3, "consentStatus"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    new-instance v4, Lru/rustore/sdk/pay/internal/je;

    invoke-direct {v4}, Lru/rustore/sdk/pay/internal/je;-><init>()V

    .line 223
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v7, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x2

    .line 225
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v3, 0x0

    aput-object v5, p1, v3

    aput-object v0, p1, v1

    .line 226
    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v4, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 227
    new-instance p1, Lru/rustore/sdk/pay/internal/cn;

    invoke-direct {p1, v2, v4}, Lru/rustore/sdk/pay/internal/cn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/je;)V

    invoke-virtual {v2, v4, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 228
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$a;

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/fh$c;

    :goto_1
    if-eqz v1, :cond_3

    return-void

    :cond_3
    new-instance p1, Lׅ/zm;

    .line 229
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 230
    throw p1

    .line 231
    :cond_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 232
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 233
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/t8;

    .line 234
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 235
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    .line 236
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 237
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 238
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/t8;

    .line 239
    iput-object p1, v0, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 240
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 241
    :cond_5
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 242
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 243
    check-cast v0, Lru/rustore/sdk/pay/internal/fh;

    .line 244
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$a;

    if-eqz v1, :cond_6

    .line 245
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    move-object v2, v0

    check-cast v2, Lru/rustore/sdk/pay/internal/fh$a;

    .line 246
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$a;->a:Ljava/util/List;

    .line 247
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)Ljava/util/ArrayList;

    move-result-object v3

    const/4 v6, 0x0

    const/16 v8, 0xbe

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v7, p1

    .line 248
    invoke-static/range {v2 .. v8}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    move-result-object p1

    .line 249
    invoke-virtual {v1, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 250
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 251
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 252
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 253
    sget-object v0, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 254
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 255
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 256
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 257
    invoke-virtual {p1, v0, v2, v1, v7}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;)V

    return-void

    :cond_6
    move-object v7, p1

    .line 258
    instance-of p1, v0, Lru/rustore/sdk/pay/internal/fh$b;

    if-eqz p1, :cond_7

    .line 259
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    move-object v3, v0

    check-cast v3, Lru/rustore/sdk/pay/internal/fh$b;

    .line 260
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/fh$b;->a:Ljava/util/List;

    .line 261
    invoke-static {v0, v7}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)Ljava/util/ArrayList;

    move-result-object v4

    const/4 v9, 0x0

    const/16 v10, 0xfbe

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    .line 262
    invoke-static/range {v3 .. v10}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    move-result-object v0

    move-object v7, v8

    .line 263
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 264
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 265
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 266
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 267
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 268
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 269
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v0

    .line 270
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 271
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 272
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 273
    invoke-virtual {p1, v0, v2, v1, v7}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;)V

    return-void

    .line 274
    :cond_7
    instance-of p1, v0, Lru/rustore/sdk/pay/internal/fh$d;

    if-eqz p1, :cond_8

    .line 275
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    move-object v3, v0

    check-cast v3, Lru/rustore/sdk/pay/internal/fh$d;

    .line 276
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/fh$d;->a:Ljava/util/List;

    .line 277
    invoke-static {v0, v7}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)Ljava/util/ArrayList;

    move-result-object v4

    const/4 v9, 0x0

    const/16 v10, 0xfee

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    .line 278
    invoke-static/range {v3 .. v10}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    move-result-object v0

    .line 279
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 280
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 281
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 282
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 283
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 284
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 285
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v0

    .line 286
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 287
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 288
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 289
    invoke-virtual {p1, v0, v2, v1, v7}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;)V

    return-void

    .line 290
    :cond_8
    sget-object p1, Lru/rustore/sdk/pay/internal/fh$c;->a:Lru/rustore/sdk/pay/internal/fh$c;

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/internal/rd;Z)V
    .locals 13

    move-object v4, p2

    .line 1
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->b:Lru/rustore/sdk/pay/internal/qb;

    if-nez v1, :cond_0

    .line 2
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 3
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/qb;

    :cond_0
    move-object v5, v1

    .line 4
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 5
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 6
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/mf;

    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 8
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 9
    iget-boolean v7, v1, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 10
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 11
    sget-object v2, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    const/4 v3, 0x0

    const/4 v6, 0x1

    if-ne v1, v2, :cond_1

    .line 12
    sget-object v1, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 13
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 14
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 15
    :goto_0
    iget-object v2, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 16
    instance-of v8, v2, Lru/rustore/sdk/pay/internal/wi$a;

    if-eqz v8, :cond_3

    new-instance v2, Lru/rustore/sdk/pay/internal/fh$b;

    .line 17
    iget-object v8, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 18
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/hp;->z3:Lkotlin/Lazy;

    .line 19
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lru/rustore/sdk/pay/internal/dt;

    .line 20
    iget-object v9, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 21
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9, v5, v7, v1}, Lru/rustore/sdk/pay/internal/dt;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)Ljava/util/List;

    move-result-object v1

    .line 22
    iget-object v8, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 23
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/hp;->J1:Lkotlin/Lazy;

    .line 24
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lru/rustore/sdk/pay/internal/w4;

    .line 25
    iget-object v9, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 26
    sget-object v10, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    invoke-virtual {v8, v9, v10}, Lru/rustore/sdk/pay/internal/w4;->a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    move-result-object v8

    .line 27
    iget-object v9, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 28
    invoke-virtual {p0, v9}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;

    move-result-object v9

    .line 29
    iget-object v10, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 30
    iget-object v10, v10, Lru/rustore/sdk/pay/internal/hp;->L1:Lkotlin/Lazy;

    .line 31
    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lru/rustore/sdk/pay/internal/ed;

    .line 32
    iget-object v11, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 33
    invoke-interface {v11}, Lru/rustore/sdk/pay/internal/wi;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    move-result-object v11

    .line 34
    invoke-virtual {v10, p1, v11}, Lru/rustore/sdk/pay/internal/ed;->a(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/model/AmountLabel;)Lru/rustore/sdk/pay/internal/dd;

    move-result-object v10

    .line 35
    iget-object v11, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 36
    check-cast v11, Lru/rustore/sdk/pay/internal/wi$a;

    .line 37
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/wi$a;->d:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 38
    sget-object v12, Lru/rustore/sdk/pay/model/ProductPurchaseStatus;->PROCESSING:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    if-ne v11, v12, :cond_2

    const/4 v3, 0x1

    .line 39
    :cond_2
    iget-object v11, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 40
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/hp;->h3:Lkotlin/Lazy;

    .line 41
    invoke-interface {v11}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lru/rustore/sdk/pay/internal/w7;

    .line 42
    invoke-virtual {v11}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    move-result-object v11

    .line 43
    iget-boolean v11, v11, Lru/rustore/sdk/pay/internal/nn;->a:Z

    move-object v4, v10

    xor-int/lit8 v10, p3, 0x1

    .line 44
    iget-object v6, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 45
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 46
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lru/rustore/sdk/pay/internal/tt;

    .line 47
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    move-result-object v6

    .line 48
    iget-object v12, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    move-object v0, v5

    move v5, v3

    move-object v3, v9

    move v9, v7

    move-object v7, v0

    move-object v0, v2

    move-object v2, v8

    move v8, v11

    move-object v11, v6

    move-object v6, p2

    .line 49
    invoke-direct/range {v0 .. v12}, Lru/rustore/sdk/pay/internal/fh$b;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;ZLru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/qb;ZZZLru/rustore/sdk/pay/internal/nt;Lru/rustore/sdk/pay/internal/ue;)V

    move-object v4, v6

    :goto_1
    move-object v2, v0

    goto/16 :goto_2

    .line 50
    :cond_3
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/wi$b;

    if-eqz v2, :cond_4

    new-instance v2, Lru/rustore/sdk/pay/internal/fh$d;

    .line 51
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 52
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->z3:Lkotlin/Lazy;

    .line 53
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lru/rustore/sdk/pay/internal/dt;

    .line 54
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 55
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v5, v7, v1}, Lru/rustore/sdk/pay/internal/dt;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)Ljava/util/List;

    move-result-object v1

    .line 56
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 57
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->J1:Lkotlin/Lazy;

    .line 58
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lru/rustore/sdk/pay/internal/w4;

    .line 59
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 60
    sget-object v9, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    invoke-virtual {v3, v8, v9}, Lru/rustore/sdk/pay/internal/w4;->a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    move-result-object v3

    .line 61
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 62
    invoke-virtual {p0, v8}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;

    move-result-object v8

    .line 63
    iget-object v9, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 64
    iget-object v9, v9, Lru/rustore/sdk/pay/internal/hp;->h3:Lkotlin/Lazy;

    .line 65
    invoke-interface {v9}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lru/rustore/sdk/pay/internal/w7;

    .line 66
    invoke-virtual {v9}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    move-result-object v9

    .line 67
    iget-boolean v9, v9, Lru/rustore/sdk/pay/internal/nn;->a:Z

    xor-int/lit8 v6, p3, 0x1

    .line 68
    iget-object v10, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 69
    iget-object v10, v10, Lru/rustore/sdk/pay/internal/hp;->M1:Lkotlin/Lazy;

    .line 70
    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lru/rustore/sdk/pay/internal/cr;

    .line 71
    iget-object v11, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 72
    check-cast v11, Lru/rustore/sdk/pay/internal/wi$b;

    .line 73
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 74
    invoke-virtual {v10, v11}, Lru/rustore/sdk/pay/internal/cr;->a(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v10

    .line 75
    iget-object v11, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 76
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 77
    invoke-interface {v11}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lru/rustore/sdk/pay/internal/tt;

    .line 78
    invoke-virtual {v11}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    move-result-object v11

    .line 79
    iget-object v12, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    move-object v0, v2

    move-object v2, v3

    move-object v3, v8

    move v8, v6

    move v6, v9

    move-object v9, v10

    const/4 v10, 0x0

    .line 80
    invoke-direct/range {v0 .. v12}, Lru/rustore/sdk/pay/internal/fh$d;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/qb;ZZZLjava/util/ArrayList;ZLru/rustore/sdk/pay/internal/nt;Lru/rustore/sdk/pay/internal/ue;)V

    goto :goto_1

    .line 81
    :goto_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 82
    invoke-virtual {v0, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 83
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 84
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 85
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/sf;

    .line 86
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 87
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v1

    .line 88
    iget-object v2, v4, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 89
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 90
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    const-string v4, "analyticsProductType"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "invoiceId"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "purchaseId"

    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 93
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v7

    .line 94
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 95
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 96
    const-string v7, "rustore_payment"

    invoke-static {v6, v7, v1, v2, v4}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 97
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v5, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v1

    .line 99
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v2, "PaySheetLoaded"

    invoke-virtual {v0, v2, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 100
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->d()V

    return-void

    .line 101
    :cond_4
    new-instance v0, Lׅ/zm;

    .line 102
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 103
    throw v0
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/eh;

    .line 10
    .line 11
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 12
    .line 13
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lru/rustore/sdk/pay/internal/fh;

    .line 16
    .line 17
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    move-object v4, v1

    .line 23
    check-cast v4, Lru/rustore/sdk/pay/internal/fh$b;

    .line 24
    .line 25
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 26
    .line 27
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 28
    .line 29
    sget-object v5, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 30
    .line 31
    if-ne v4, v5, :cond_3

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    move-object v4, v1

    .line 39
    check-cast v4, Lru/rustore/sdk/pay/internal/fh$d;

    .line 40
    .line 41
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 42
    .line 43
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 44
    .line 45
    sget-object v5, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 46
    .line 47
    if-ne v4, v5, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 51
    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/fh$c;

    .line 56
    .line 57
    :goto_0
    if-eqz v3, :cond_a

    .line 58
    .line 59
    :cond_3
    const/4 v3, 0x0

    .line 60
    :goto_1
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 61
    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 65
    .line 66
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$a;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    if-eqz v2, :cond_5

    .line 70
    .line 71
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 72
    .line 73
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$b;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_5
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 77
    .line 78
    if-eqz v2, :cond_6

    .line 79
    .line 80
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 81
    .line 82
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$d;->e:Lru/rustore/sdk/pay/internal/qb;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_6
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/fh$c;

    .line 86
    .line 87
    if-eqz v1, :cond_9

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    :goto_2
    if-eqz v3, :cond_7

    .line 91
    .line 92
    const-string v1, "https://money.mail.ru/oferta/dmr_psp_apps"

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_7
    sget-object v2, Lru/rustore/sdk/pay/internal/qb$b;->a:Lru/rustore/sdk/pay/internal/qb$b;

    .line 96
    .line 97
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_8

    .line 102
    .line 103
    const-string v1, "https://money.mail.ru/img/oferta_mobile.pdf"

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_8
    const-string v1, "https://money.mail.ru/img/cards_conditions.pdf"

    .line 107
    .line 108
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_9
    new-instance v0, Lׅ/zm;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw v0

    .line 123
    :cond_a
    new-instance v0, Lׅ/zm;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 126
    .line 127
    .line 128
    throw v0
.end method

.method public final c()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->D3:Lkotlin/Lazy;

    .line 6
    .line 7
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Lru/rustore/sdk/pay/internal/dh;

    .line 13
    .line 14
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 15
    .line 16
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lru/rustore/sdk/pay/internal/fh;

    .line 19
    .line 20
    new-instance v8, Lru/rustore/sdk/pay/internal/gh$b;

    .line 21
    .line 22
    invoke-direct {v8, v0}, Lru/rustore/sdk/pay/internal/gh$b;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lru/rustore/sdk/pay/internal/gh$c;

    .line 26
    .line 27
    invoke-direct {v3, v0}, Lru/rustore/sdk/pay/internal/gh$c;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 28
    .line 29
    .line 30
    new-instance v9, Lru/rustore/sdk/pay/internal/gh$d;

    .line 31
    .line 32
    invoke-direct {v9, v0}, Lru/rustore/sdk/pay/internal/gh$d;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const-string v4, "state"

    .line 39
    .line 40
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    if-eqz v4, :cond_b

    .line 47
    .line 48
    move-object v4, v1

    .line 49
    check-cast v4, Lru/rustore/sdk/pay/internal/fh$a;

    .line 50
    .line 51
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 52
    .line 53
    instance-of v7, v6, Lru/rustore/sdk/pay/internal/v4$c;

    .line 54
    .line 55
    if-nez v7, :cond_b

    .line 56
    .line 57
    iget-object v14, v4, Lru/rustore/sdk/pay/internal/fh$a;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 58
    .line 59
    if-nez v14, :cond_0

    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :cond_0
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 64
    .line 65
    iget-object v13, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 66
    .line 67
    iget-object v10, v2, Lru/rustore/sdk/pay/internal/dh;->h:Lru/rustore/sdk/pay/internal/sf;

    .line 68
    .line 69
    sget-object v11, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 70
    .line 71
    iget-object v12, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 72
    .line 73
    instance-of v1, v6, Lru/rustore/sdk/pay/internal/v4$d;

    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    check-cast v6, Lru/rustore/sdk/pay/internal/v4$d;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    move-object v6, v5

    .line 81
    :goto_0
    if-eqz v6, :cond_2

    .line 82
    .line 83
    iget-object v1, v6, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 84
    .line 85
    if-eqz v1, :cond_2

    .line 86
    .line 87
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 88
    .line 89
    move-object v15, v1

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    move-object v15, v5

    .line 92
    :goto_1
    invoke-virtual/range {v10 .. v15}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/b5;)V

    .line 93
    .line 94
    .line 95
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$c;

    .line 96
    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/gh$b;->invoke()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->a:Lru/rustore/sdk/pay/internal/ok;

    .line 103
    .line 104
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 105
    .line 106
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 107
    .line 108
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 109
    .line 110
    invoke-virtual {v1, v5, v4}, Lru/rustore/sdk/pay/internal/ok;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 115
    .line 116
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-static {v1, v4}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    new-instance v4, Lru/rustore/sdk/pay/internal/xg;

    .line 125
    .line 126
    invoke-direct {v4, v3}, Lru/rustore/sdk/pay/internal/xg;-><init>(Lru/rustore/sdk/pay/internal/gh$c;)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Lru/rustore/sdk/pay/internal/yg;

    .line 130
    .line 131
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/yg;-><init>(Lru/rustore/sdk/pay/internal/dh;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v1, v4, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v9, v1}, Lru/rustore/sdk/pay/internal/gh$d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_3
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$e;

    .line 143
    .line 144
    const-string v6, "bindingId"

    .line 145
    .line 146
    if-eqz v1, :cond_4

    .line 147
    .line 148
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 149
    .line 150
    check-cast v14, Lru/rustore/sdk/pay/internal/qb$e;

    .line 151
    .line 152
    iget-object v2, v14, Lru/rustore/sdk/pay/internal/qb$e;->a:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 161
    .line 162
    invoke-virtual {v1, v2}, Lru/rustore/sdk/pay/internal/an;->b(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_4
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$g;

    .line 167
    .line 168
    if-eqz v1, :cond_5

    .line 169
    .line 170
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 176
    .line 177
    invoke-virtual {v1, v13}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_5
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$h;

    .line 182
    .line 183
    if-eqz v1, :cond_6

    .line 184
    .line 185
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 186
    .line 187
    check-cast v14, Lru/rustore/sdk/pay/internal/qb$h;

    .line 188
    .line 189
    iget-object v2, v14, Lru/rustore/sdk/pay/internal/qb$h;->a:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 198
    .line 199
    invoke-virtual {v1, v2, v13}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_6
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$f;

    .line 204
    .line 205
    if-eqz v1, :cond_7

    .line 206
    .line 207
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 208
    .line 209
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 213
    .line 214
    invoke-virtual {v1, v13}, Lru/rustore/sdk/pay/internal/an;->d(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_7
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$b;

    .line 219
    .line 220
    if-eqz v1, :cond_8

    .line 221
    .line 222
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/gh$b;->invoke()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->b:Lru/rustore/sdk/pay/internal/hk;

    .line 226
    .line 227
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 228
    .line 229
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 230
    .line 231
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 232
    .line 233
    invoke-virtual {v1, v5, v4}, Lru/rustore/sdk/pay/internal/hk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 238
    .line 239
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    invoke-static {v1, v4}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    new-instance v4, Lru/rustore/sdk/pay/internal/vg;

    .line 248
    .line 249
    invoke-direct {v4, v3}, Lru/rustore/sdk/pay/internal/vg;-><init>(Lru/rustore/sdk/pay/internal/gh$c;)V

    .line 250
    .line 251
    .line 252
    new-instance v3, Lru/rustore/sdk/pay/internal/wg;

    .line 253
    .line 254
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/wg;-><init>(Lru/rustore/sdk/pay/internal/dh;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v1, v4, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {v9, v1}, Lru/rustore/sdk/pay/internal/gh$d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    return-void

    .line 265
    :cond_8
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$a;

    .line 266
    .line 267
    if-eqz v1, :cond_9

    .line 268
    .line 269
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 270
    .line 271
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 275
    .line 276
    invoke-virtual {v1, v13}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :cond_9
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$d;

    .line 281
    .line 282
    if-eqz v1, :cond_a

    .line 283
    .line 284
    const/4 v1, 0x1

    .line 285
    goto :goto_2

    .line 286
    :cond_a
    instance-of v1, v14, Lru/rustore/sdk/pay/internal/qb$i;

    .line 287
    .line 288
    :goto_2
    if-eqz v1, :cond_11

    .line 289
    .line 290
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 291
    .line 292
    new-instance v4, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    const-string v6, "Unsupported payment method: "

    .line 295
    .line 296
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    const/4 v6, 0x2

    .line 307
    invoke-direct {v1, v4, v5, v6, v5}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 308
    .line 309
    .line 310
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/dh;->i:Lru/rustore/sdk/pay/internal/r9;

    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 316
    .line 317
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v3, v1}, Lru/rustore/sdk/pay/internal/gh$c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_b
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 325
    .line 326
    if-eqz v3, :cond_e

    .line 327
    .line 328
    move-object v3, v1

    .line 329
    check-cast v3, Lru/rustore/sdk/pay/internal/fh$b;

    .line 330
    .line 331
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 332
    .line 333
    instance-of v6, v4, Lru/rustore/sdk/pay/internal/v4$c;

    .line 334
    .line 335
    if-nez v6, :cond_e

    .line 336
    .line 337
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/fh$b;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 338
    .line 339
    if-eqz v6, :cond_e

    .line 340
    .line 341
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 342
    .line 343
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 344
    .line 345
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 346
    .line 347
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 348
    .line 349
    instance-of v10, v4, Lru/rustore/sdk/pay/internal/v4$d;

    .line 350
    .line 351
    if-eqz v10, :cond_c

    .line 352
    .line 353
    check-cast v4, Lru/rustore/sdk/pay/internal/v4$d;

    .line 354
    .line 355
    goto :goto_3

    .line 356
    :cond_c
    move-object v4, v5

    .line 357
    :goto_3
    if-eqz v4, :cond_d

    .line 358
    .line 359
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 360
    .line 361
    if-eqz v4, :cond_d

    .line 362
    .line 363
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 364
    .line 365
    :cond_d
    move-object v4, v7

    .line 366
    move-object v7, v5

    .line 367
    move-object v5, v1

    .line 368
    invoke-virtual/range {v2 .. v9}, Lru/rustore/sdk/pay/internal/dh;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/gh$b;Lru/rustore/sdk/pay/internal/gh$d;)V

    .line 369
    .line 370
    .line 371
    return-void

    .line 372
    :cond_e
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 373
    .line 374
    if-eqz v3, :cond_11

    .line 375
    .line 376
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 377
    .line 378
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/fh$d;->e:Lru/rustore/sdk/pay/internal/qb;

    .line 379
    .line 380
    if-eqz v6, :cond_11

    .line 381
    .line 382
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 383
    .line 384
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 385
    .line 386
    move-object v7, v4

    .line 387
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 388
    .line 389
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 390
    .line 391
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 392
    .line 393
    instance-of v10, v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 394
    .line 395
    if-eqz v10, :cond_f

    .line 396
    .line 397
    check-cast v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 398
    .line 399
    goto :goto_4

    .line 400
    :cond_f
    move-object v1, v5

    .line 401
    :goto_4
    if-eqz v1, :cond_10

    .line 402
    .line 403
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 404
    .line 405
    if-eqz v1, :cond_10

    .line 406
    .line 407
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 408
    .line 409
    :cond_10
    move-object/from16 v16, v5

    .line 410
    .line 411
    move-object v5, v3

    .line 412
    move-object v3, v7

    .line 413
    move-object/from16 v7, v16

    .line 414
    .line 415
    invoke-virtual/range {v2 .. v9}, Lru/rustore/sdk/pay/internal/dh;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/gh$b;Lru/rustore/sdk/pay/internal/gh$d;)V

    .line 416
    .line 417
    .line 418
    :cond_11
    :goto_5
    return-void
.end method

.method public final d()V
    .locals 10

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lru/rustore/sdk/pay/internal/fh;

    .line 6
    .line 7
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_5

    .line 11
    .line 12
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 13
    .line 14
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 15
    .line 16
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    move-object v3, v1

    .line 21
    check-cast v3, Lru/rustore/sdk/pay/internal/sf;

    .line 22
    .line 23
    check-cast v0, Lru/rustore/sdk/pay/internal/fh$a;

    .line 24
    .line 25
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 26
    .line 27
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 28
    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    move-object v5, v1

    .line 32
    check-cast v5, Lru/rustore/sdk/pay/internal/v4$d;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v5, v2

    .line 36
    :goto_0
    if-eqz v5, :cond_1

    .line 37
    .line 38
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 39
    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object v5, v2

    .line 46
    :goto_1
    if-eqz v4, :cond_2

    .line 47
    .line 48
    check-cast v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-object v1, v2

    .line 52
    :goto_2
    if-eqz v1, :cond_3

    .line 53
    .line 54
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 55
    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 59
    .line 60
    :cond_3
    move-object v9, v2

    .line 61
    move-object v4, v5

    .line 62
    sget-object v5, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 63
    .line 64
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 65
    .line 66
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 67
    .line 68
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 69
    .line 70
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fh$a;->a:Ljava/util/List;

    .line 71
    .line 72
    new-instance v8, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-direct {v8, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_4

    .line 90
    .line 91
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Lru/rustore/sdk/pay/internal/ct;

    .line 96
    .line 97
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 98
    .line 99
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_4
    invoke-virtual/range {v3 .. v9}, Lru/rustore/sdk/pay/internal/sf;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/ArrayList;Lru/rustore/sdk/pay/internal/b5;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_5
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$b;

    .line 108
    .line 109
    if-eqz v1, :cond_b

    .line 110
    .line 111
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 112
    .line 113
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 114
    .line 115
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    move-object v3, v1

    .line 120
    check-cast v3, Lru/rustore/sdk/pay/internal/sf;

    .line 121
    .line 122
    check-cast v0, Lru/rustore/sdk/pay/internal/fh$b;

    .line 123
    .line 124
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 125
    .line 126
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 127
    .line 128
    if-eqz v4, :cond_6

    .line 129
    .line 130
    move-object v5, v1

    .line 131
    check-cast v5, Lru/rustore/sdk/pay/internal/v4$d;

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_6
    move-object v5, v2

    .line 135
    :goto_4
    if-eqz v5, :cond_7

    .line 136
    .line 137
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 138
    .line 139
    if-eqz v5, :cond_7

    .line 140
    .line 141
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_7
    move-object v5, v2

    .line 145
    :goto_5
    if-eqz v4, :cond_8

    .line 146
    .line 147
    check-cast v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_8
    move-object v1, v2

    .line 151
    :goto_6
    if-eqz v1, :cond_9

    .line 152
    .line 153
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 154
    .line 155
    if-eqz v1, :cond_9

    .line 156
    .line 157
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 158
    .line 159
    :cond_9
    move-object v9, v2

    .line 160
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 161
    .line 162
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 163
    .line 164
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 169
    .line 170
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 171
    .line 172
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 173
    .line 174
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fh$b;->a:Ljava/util/List;

    .line 175
    .line 176
    new-instance v8, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    invoke-direct {v8, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_a

    .line 194
    .line 195
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    check-cast v2, Lru/rustore/sdk/pay/internal/ct;

    .line 200
    .line 201
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 202
    .line 203
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_a
    move-object v4, v5

    .line 208
    move-object v5, v1

    .line 209
    invoke-virtual/range {v3 .. v9}, Lru/rustore/sdk/pay/internal/sf;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/ArrayList;Lru/rustore/sdk/pay/internal/b5;)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :cond_b
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$d;

    .line 214
    .line 215
    if-eqz v1, :cond_11

    .line 216
    .line 217
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 218
    .line 219
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 220
    .line 221
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    move-object v3, v1

    .line 226
    check-cast v3, Lru/rustore/sdk/pay/internal/sf;

    .line 227
    .line 228
    check-cast v0, Lru/rustore/sdk/pay/internal/fh$d;

    .line 229
    .line 230
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 231
    .line 232
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 233
    .line 234
    if-eqz v4, :cond_c

    .line 235
    .line 236
    move-object v5, v1

    .line 237
    check-cast v5, Lru/rustore/sdk/pay/internal/v4$d;

    .line 238
    .line 239
    goto :goto_8

    .line 240
    :cond_c
    move-object v5, v2

    .line 241
    :goto_8
    if-eqz v5, :cond_d

    .line 242
    .line 243
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 244
    .line 245
    if-eqz v5, :cond_d

    .line 246
    .line 247
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_d
    move-object v5, v2

    .line 251
    :goto_9
    if-eqz v4, :cond_e

    .line 252
    .line 253
    check-cast v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 254
    .line 255
    goto :goto_a

    .line 256
    :cond_e
    move-object v1, v2

    .line 257
    :goto_a
    if-eqz v1, :cond_f

    .line 258
    .line 259
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 260
    .line 261
    if-eqz v1, :cond_f

    .line 262
    .line 263
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 264
    .line 265
    :cond_f
    move-object v9, v2

    .line 266
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 267
    .line 268
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 269
    .line 270
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 275
    .line 276
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 277
    .line 278
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 279
    .line 280
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fh$d;->a:Ljava/util/List;

    .line 281
    .line 282
    new-instance v8, Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 285
    .line 286
    .line 287
    move-result v2

    .line 288
    invoke-direct {v8, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_10

    .line 300
    .line 301
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Lru/rustore/sdk/pay/internal/ct;

    .line 306
    .line 307
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 308
    .line 309
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    goto :goto_b

    .line 313
    :cond_10
    move-object v4, v5

    .line 314
    move-object v5, v1

    .line 315
    invoke-virtual/range {v3 .. v9}, Lru/rustore/sdk/pay/internal/sf;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/ArrayList;Lru/rustore/sdk/pay/internal/b5;)V

    .line 316
    .line 317
    .line 318
    :cond_11
    return-void
.end method

.method public final onCleared()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 17
    .line 18
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method
